# **FOOTBALL-DATA.ORG**

## **Index**

- [URLS](#urls)
- [API responses](#api-responses)
- [Teams IDs]()

## **URLS**

### **Documentation**

```http
https://www.football-data.org/documentation/api
```

### **BASE URL**

```http
https://api.football-data.org/v4
```

### **Get team competitions**

- `Scheduled` -> indicates the ones that are confirmed

```http
https://api.football-data.org/v4/teams/78/matches?status=SCHEDULED
```

### **Get All teams**

```http
https://api.football-data.org/v4/teams?limit=100
```

## **API Responses**

### **Api response for matches**

- **competition**: `match` -> `competition` -> `name`
- **teams**: `homeTeam` / `awayTeam` -> `name`
- **dates**: `match` -> `utcDate` (because has the hours)
- **venue**: `match` -> `venue` (for validating, only the venue interested)

---

```json
{
  "filters": {
    "competitions": "PD,CL",
    "permission": "TIER_ONE",
    "status": ["SCHEDULED"],
    "limit": 1
  },
  "resultSet": {
    "count": 1,
    "competitions": "CL",
    "first": "2026-12-09",
    "last": "2026-12-09",
    "played": 0,
    "wins": 0,
    "draws": 1,
    "losses": 0
  },
  "matches": [
    {
      "area": {
        "id": 2077,
        "name": "Europe",
        "code": "EUR",
        "flag": "https://crests.football-data.org/EUR.svg"
      },
      "competition": {
        "id": 2001,
        "name": "UEFA Champions League",
        "code": "CL",
        "type": "CUP",
        "emblem": "https://crests.football-data.org/CL.png"
      },
      "season": {
        "id": 2557,
        "startDate": "2026-09-08",
        "endDate": "2027-01-27",
        "currentMatchday": 6,
        "winner": null
      },
      "id": 575290,
      "utcDate": "2026-12-09T20:00:00Z",
      "status": "TIMED",
      "matchday": 6,
      "stage": "LEAGUE_STAGE",
      "group": null,
      "lastUpdated": "2026-12-08T15:20:32Z",
      "homeTeam": {
        "id": 674,
        "name": "PSV",
        "shortName": "PSV",
        "tla": "PSV",
        "crest": "https://crests.football-data.org/674.png"
      },
      "awayTeam": {
        "id": 78,
        "name": "Club Atlético de Madrid",
        "shortName": "Atleti",
        "tla": "ATL",
        "crest": "https://crests.football-data.org/78.png"
      },
      "score": {
        "winner": null,
        "duration": "REGULAR",
        "fullTime": {
          "home": null,
          "away": null
        },
        "halfTime": {
          "home": null,
          "away": null
        }
      },
      "odds": {
        "msg": "Activate Odds-Package in User-Panel to retrieve odds."
      },
      "referees": []
    }
  ]
}
```

## **Teams IDs**

| Team               | ID  |
| ------------------ | --- |
| Atletico de madrid | 78  |
| Real Madrid        | 86  |
