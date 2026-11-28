.class public Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project;,
        Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;
    }
.end annotation


# static fields
.field public static final EncryptionSeparator:Ljava/lang/String; = ":"

.field public static final PROTOCOL:Ljava/lang/String; = "hiby"

.field public static final ProjectSeparator:Ljava/lang/String; = ":"

.field public static final ProtocolSeparator:Ljava/lang/String; = ":?"

.field public static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private encryptedContent:Ljava/lang/String;

.field private encryption:Ljava/lang/String;

.field private invalid:Z

.field private project:Ljava/lang/String;

.field private uri:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->invalid:Z

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->uri:Ljava/lang/String;

    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->parse(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->project:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->encryption:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->encryptedContent:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    :cond_1
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->invalid:Z

    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->project:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->encryption:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->encryptedContent:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static create(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "index="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "startlocation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    filled-new-array {p0, p1, p2}, [Ljava/lang/String;

    move-result-object p0

    const-string p1, "alpha"

    const-string p2, "base64"

    invoke-static {p1, p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->createImpl(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    move-result-object p0

    return-object p0
.end method

.method public static varargs create([Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 2

    .line 2
    const-string v0, "alpha"

    const-string v1, "base64"

    invoke-static {v0, v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->createImpl(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    move-result-object p0

    return-object p0
.end method

.method public static varargs createImpl(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 3

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object v1

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "hiby"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, ":?"

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, ":"

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, "alpha"

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;->buildEncryptedContent([Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_1
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    new-instance p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_2
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->logger:Lorg/apache/log4j/Logger;

    .line 68
    .line 69
    new-instance p2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v0, "unsupported project : "

    .line 75
    .line 76
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p1, p0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-object v1
.end method

.method public static ofString(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public getEncryptedContent()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->encryptedContent:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEncryption()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->encryption:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProject()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->project:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isInvalid()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->invalid:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
