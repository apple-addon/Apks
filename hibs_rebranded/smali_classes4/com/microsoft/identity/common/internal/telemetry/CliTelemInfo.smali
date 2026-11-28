.class public Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final TAG:Ljava/lang/String; = "CliTelemInfo"

.field private static final serialVersionUID:J = -0x63edb12793a72ba2L


# instance fields
.field private mRefreshTokenAge:Ljava/lang/String;

.field private mServerErrorCode:Ljava/lang/String;

.field private mServerSubErrorCode:Ljava/lang/String;

.field private mSpeRing:Ljava/lang/String;

.field private mVersion:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p1, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mVersion:Ljava/lang/String;

    iput-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mVersion:Ljava/lang/String;

    .line 4
    iget-object v0, p1, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerErrorCode:Ljava/lang/String;

    iput-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerErrorCode:Ljava/lang/String;

    .line 5
    iget-object v0, p1, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerSubErrorCode:Ljava/lang/String;

    iput-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerSubErrorCode:Ljava/lang/String;

    .line 6
    iget-object v0, p1, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mRefreshTokenAge:Ljava/lang/String;

    iput-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mRefreshTokenAge:Ljava/lang/String;

    .line 7
    iget-object p1, p1, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mSpeRing:Ljava/lang/String;

    iput-object p1, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mSpeRing:Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public static fromXMsCliTelemHeader(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;
    .locals 5
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/microsoft/identity/common/adal/internal/util/StringExtensions;->isNullOrBlank(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    const-string v0, ","

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    array-length v3, v2

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    sget-object p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->TAG:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, "SPE Ring header missing version field."

    .line 21
    .line 22
    invoke-static {p0, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->warn(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    const/4 v3, 0x0

    .line 27
    aget-object v2, v2, v3

    .line 28
    .line 29
    new-instance v3, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;

    .line 30
    .line 31
    invoke-direct {v3}, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->setVersion(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v4, "1"

    .line 38
    .line 39
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    const-string v2, "^[1-9]+\\.?[0-9|\\.]*,[0-9|\\.]*,[0-9|\\.]*,[^,]*[0-9\\.]*,[^,]*$"

    .line 46
    .line 47
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    sget-object p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->TAG:Ljava/lang/String;

    .line 62
    .line 63
    const-string v0, "Malformed x-ms-clitelem header"

    .line 64
    .line 65
    invoke-static {p0, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->warn(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_2
    const/4 v1, 0x5

    .line 70
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const/4 v0, 0x1

    .line 75
    aget-object v0, p0, v0

    .line 76
    .line 77
    invoke-virtual {v3, v0}, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->setServerErrorCode(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x2

    .line 81
    aget-object v0, p0, v0

    .line 82
    .line 83
    invoke-virtual {v3, v0}, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->setServerSubErrorCode(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const/4 v0, 0x3

    .line 87
    aget-object v0, p0, v0

    .line 88
    .line 89
    invoke-virtual {v3, v0}, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->setRefreshTokenAge(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const/4 v0, 0x4

    .line 93
    aget-object p0, p0, v0

    .line 94
    .line 95
    invoke-virtual {v3, p0}, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->setSpeRing(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-object v3

    .line 99
    :cond_3
    sget-object p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->TAG:Ljava/lang/String;

    .line 100
    .line 101
    const-string v0, "Unrecognized x-ms-clitelem header version"

    .line 102
    .line 103
    invoke-static {p0, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->warn(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    return-object v1
.end method


# virtual methods
.method public getRefreshTokenAge()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mRefreshTokenAge:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerErrorCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerErrorCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerSubErrorCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerSubErrorCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSpeRing()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mSpeRing:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setRefreshTokenAge(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mRefreshTokenAge:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setServerErrorCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerErrorCode:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setServerSubErrorCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mServerSubErrorCode:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSpeRing(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mSpeRing:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/telemetry/CliTelemInfo;->mVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
