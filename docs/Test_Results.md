# Test Results

| Test | Input / Actions | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| Normal parking | TEST1, entry hour 10, entry point 0, EV preference n | C-1 is assigned | C-1 was assigned | PASS |
| EV preference | EV1, entry hour 10, entry point 0, EV preference y | E-1 is assigned | E-1 was assigned | PASS |
| Duplicate plate | Park DUP1, then try to park DUP1 again | Second request is rejected | Second request was rejected | PASS |
| Full parking lot | C-1, E-1, and C-2 are occupied; try to park FULL1 | Request is rejected because no spot is available | Request was rejected | PASS |
| Overnight parking | NIGHT1 enters at 22 and exits at 2 | Fee is 160.00 TRY | 160.00 TRY | PASS |
| Subscription discount | 34ABC123 parks at 10 and exits at 12 | Fee is 64.00 TRY after 20% discount | 64.00 TRY | PASS |
| Unknown ticket checkout | Try to checkout UNKNOWN at hour 8 | No active ticket is found | No active ticket found | PASS |
