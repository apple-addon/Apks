.class public Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final SECONDS_MS:I = 0x3e8


# instance fields
.field private mExpiresIn:J

.field private mRawAccessToken:Ljava/lang/String;

.field private final mTokenExpiredBuffer:J

.field private mTokenReceivedTime:J

.field private mTokenType:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/providers/oauth2/TokenResponse;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/32 v0, 0x927c0

    .line 5
    .line 6
    .line 7
    iput-wide v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenExpiredBuffer:J

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/providers/oauth2/TokenResponse;->getExpiresIn()Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mExpiresIn:J

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/providers/oauth2/TokenResponse;->getResponseReceivedTime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenReceivedTime:J

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/providers/oauth2/TokenResponse;->getTokenType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenType:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/providers/oauth2/TokenResponse;->getAccessToken()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mRawAccessToken:Ljava/lang/String;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public getAccessToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mRawAccessToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getExpiresIn()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mExpiresIn:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRawAccessToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mRawAccessToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenExpiredBuffer()J
    .locals 2

    const-wide/32 v0, 0x927c0

    return-wide v0
.end method

.method public getTokenReceivedTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenReceivedTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTokenType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExpired()Z
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/32 v2, 0x927c0

    .line 6
    .line 7
    .line 8
    add-long/2addr v0, v2

    .line 9
    iget-wide v2, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenReceivedTime:J

    .line 10
    .line 11
    iget-wide v4, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mExpiresIn:J

    .line 12
    .line 13
    const-wide/16 v6, 0x3e8

    .line 14
    .line 15
    mul-long v4, v4, v6

    .line 16
    .line 17
    add-long/2addr v2, v4

    .line 18
    cmp-long v4, v2, v0

    .line 19
    .line 20
    if-lez v4, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    return v0
.end method

.method public setExpiresIn(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mExpiresIn:J

    .line 2
    .line 3
    return-void
.end method

.method public setRawAccessToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mRawAccessToken:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTokenReceivedTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenReceivedTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setTokenType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/providers/oauth2/AccessToken;->mTokenType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
