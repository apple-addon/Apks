.class public final LD8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LD8/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LD8/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LD8/a;->a:LD8/a;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/Long;
    .locals 3

    .line 1
    sget v0, LHj/a;->d:I

    .line 2
    .line 3
    const-string v0, "value"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :try_start_0
    invoke-static {p0}, LGj/a;->d(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    new-instance p0, LHj/a;

    .line 14
    .line 15
    invoke-direct {p0, v1, v2}, LHj/a;-><init>(J)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-object p0, v0

    .line 20
    :goto_0
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-wide v0, p0, LHj/a;->a:J

    .line 23
    .line 24
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_0
    return-object v0
.end method

.method public static b(Ljava/lang/String;)J
    .locals 6

    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/time/Period;->parse(Ljava/lang/CharSequence;)Ljava/time/Period;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    sget-object p0, Ljava/time/Period;->ZERO:Ljava/time/Period;

    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Ljava/time/Period;->getYears()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    int-to-long v0, v0

    .line 17
    sget-object v2, Ljava/time/temporal/ChronoUnit;->YEARS:Ljava/time/temporal/ChronoUnit;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/time/temporal/ChronoUnit;->getDuration()Ljava/time/Duration;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Ljava/time/Duration;->toMillis()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    mul-long/2addr v2, v0

    .line 28
    invoke-virtual {p0}, Ljava/time/Period;->getMonths()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    int-to-long v0, v0

    .line 33
    sget-object v4, Ljava/time/temporal/ChronoUnit;->MONTHS:Ljava/time/temporal/ChronoUnit;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/time/temporal/ChronoUnit;->getDuration()Ljava/time/Duration;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Ljava/time/Duration;->toMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    mul-long/2addr v4, v0

    .line 44
    add-long/2addr v4, v2

    .line 45
    invoke-virtual {p0}, Ljava/time/Period;->getDays()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    int-to-long v0, p0

    .line 50
    sget-object p0, Ljava/time/temporal/ChronoUnit;->DAYS:Ljava/time/temporal/ChronoUnit;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/time/temporal/ChronoUnit;->getDuration()Ljava/time/Duration;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Ljava/time/Duration;->toMillis()J

    .line 57
    .line 58
    .line 59
    move-result-wide v2

    .line 60
    mul-long/2addr v2, v0

    .line 61
    add-long/2addr v2, v4

    .line 62
    return-wide v2
.end method
