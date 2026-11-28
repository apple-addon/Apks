.class public Lcom/auraudio/music/helpers/lastfm/Session;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private apiKey:Ljava/lang/String;

.field private key:Ljava/lang/String;

.field private secret:Ljava/lang/String;

.field private subscriber:Z

.field private username:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static createSession(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Session;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-static {p0, p1, p2, v0, v1}, Lcom/auraudio/music/helpers/lastfm/Session;->createSession(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/auraudio/music/helpers/lastfm/Session;

    move-result-object p0

    return-object p0
.end method

.method public static createSession(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/auraudio/music/helpers/lastfm/Session;
    .locals 1

    .line 2
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Session;

    invoke-direct {v0}, Lcom/auraudio/music/helpers/lastfm/Session;-><init>()V

    .line 3
    iput-object p0, v0, Lcom/auraudio/music/helpers/lastfm/Session;->apiKey:Ljava/lang/String;

    .line 4
    iput-object p1, v0, Lcom/auraudio/music/helpers/lastfm/Session;->secret:Ljava/lang/String;

    .line 5
    iput-object p2, v0, Lcom/auraudio/music/helpers/lastfm/Session;->key:Ljava/lang/String;

    .line 6
    iput-object p3, v0, Lcom/auraudio/music/helpers/lastfm/Session;->username:Ljava/lang/String;

    .line 7
    iput-boolean p4, v0, Lcom/auraudio/music/helpers/lastfm/Session;->subscriber:Z

    return-object v0
.end method

.method public static sessionFromElement(Lcom/auraudio/music/helpers/DomElement;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Session;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string v0, "name"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/helpers/DomElement;->getChildText(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "key"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/helpers/DomElement;->getChildText(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "subscriber"

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lcom/auraudio/music/helpers/DomElement;->getChildText(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v2, "1"

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-static {p1, p2, v1, v0, p0}, Lcom/auraudio/music/helpers/lastfm/Session;->createSession(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/auraudio/music/helpers/lastfm/Session;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method


# virtual methods
.method public getApiKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Session;->apiKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Session;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSecret()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Session;->secret:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUsername()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Session;->username:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isSubscriber()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/helpers/lastfm/Session;->subscriber:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Session[apiKey="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Session;->apiKey:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", secret="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Session;->secret:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", username="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Session;->username:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", key="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/helpers/lastfm/Session;->key:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", subscriber="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-boolean v1, p0, Lcom/auraudio/music/helpers/lastfm/Session;->subscriber:Z

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const/16 v1, 0x5d

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method
