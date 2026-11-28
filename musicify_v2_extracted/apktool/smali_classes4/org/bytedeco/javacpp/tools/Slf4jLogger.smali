.class public Lorg/bytedeco/javacpp/tools/Slf4jLogger;
.super Lorg/bytedeco/javacpp/tools/Logger;
.source "MusicApp"


# instance fields
.field final logger:Lorg/slf4j/Logger;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/tools/Logger;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public debug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public error(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public info(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->info(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isDebugEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isErrorEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0}, Lorg/slf4j/Logger;->isErrorEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isInfoEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0}, Lorg/slf4j/Logger;->isInfoEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isWarnEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0}, Lorg/slf4j/Logger;->isWarnEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public warn(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Slf4jLogger;->logger:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
