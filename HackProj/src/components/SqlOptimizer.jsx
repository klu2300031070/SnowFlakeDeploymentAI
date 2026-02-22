import { useState } from "react";
import {
  Box,
  Button,
  Card,
  CardContent,
  Container,
  TextField,
  Typography,
  CircularProgress,
  Alert,
  Fade,
} from "@mui/material";
import RocketLaunchIcon from "@mui/icons-material/RocketLaunch";

export default function Optimizer() {
  const [query, setQuery] = useState("");
  const [result, setResult] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const optimizeQuery = async () => {
    if (!query.trim()) {
      setError("Please enter a SQL query.");
      return;
    }

    setLoading(true);
    setError("");
    setResult("");

    try {
      const response = await fetch(
        "http://localhost:2026/api/snowflake/optimize",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({ query }),
        }
      );

      const data = await response.text();
      setResult(data);
    } catch (err) {
      setError("Failed to connect to backend.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <Box
      sx={{
        minHeight: "100vh",
        background: "linear-gradient(135deg, #0f172a, #1e1b4b)",
        display: "flex",
        alignItems: "center",
        justifyContent: "center",
        p: 3,
      }}
    >
      <Container maxWidth="md">
        <Fade in timeout={800}>
          <Card
            elevation={12}
            sx={{
              p: 4,
              borderRadius: 4,
              backdropFilter: "blur(15px)",
              backgroundColor: "rgba(30, 41, 59, 0.85)",
              transition: "0.4s",
              "&:hover": {
                transform: "scale(1.01)",
              },
            }}
          >
            <CardContent>
              <Typography
                variant="h4"
                align="center"
                fontWeight="bold"
                gutterBottom
              >
                ❄ Snowflake Query Optimizer
              </Typography>

              <TextField
                multiline
                rows={6}
                fullWidth
                variant="outlined"
                placeholder="Paste your SQL query here..."
                value={query}
                onChange={(e) => setQuery(e.target.value)}
                sx={{ mt: 2 }}
              />

              <Button
                fullWidth
                variant="contained"
                color="primary"
                startIcon={<RocketLaunchIcon />}
                onClick={optimizeQuery}
                disabled={loading}
                sx={{
                  mt: 3,
                  py: 1.5,
                  fontWeight: "bold",
                  transition: "0.3s",
                  "&:hover": {
                    transform: "scale(1.03)",
                  },
                }}
              >
                {loading ? "Optimizing..." : "Optimize Query"}
              </Button>

              {loading && (
                <Box display="flex" justifyContent="center" mt={3}>
                  <CircularProgress color="secondary" />
                </Box>
              )}

              {error && (
                <Alert severity="error" sx={{ mt: 3 }}>
                  {error}
                </Alert>
              )}

              {result && (
                <Fade in timeout={500}>
                  <Box
                    mt={3}
                    p={2}
                    sx={{
                      backgroundColor: "#0f172a",
                      borderRadius: 2,
                      maxHeight: 250,
                      overflow: "auto",
                    }}
                  >
                    <Typography
                      variant="body2"
                      sx={{
                        whiteSpace: "pre-wrap",
                        color: "#4ade80",
                      }}
                    >
                      {result}
                    </Typography>
                  </Box>
                </Fade>
              )}
            </CardContent>
          </Card>
        </Fade>
      </Container>
    </Box>
  );
}