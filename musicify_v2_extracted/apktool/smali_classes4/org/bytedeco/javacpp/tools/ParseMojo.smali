.class public Lorg/bytedeco/javacpp/tools/ParseMojo;
.super Lorg/bytedeco/javacpp/tools/BuildMojo;
.source "MusicApp"


# annotations
.annotation build Lorg/apache/maven/plugins/annotations/Mojo;
    defaultPhase = .enum Lorg/apache/maven/plugins/annotations/LifecyclePhase;->GENERATE_SOURCES:Lorg/apache/maven/plugins/annotations/LifecyclePhase;
    name = "parse"
    threadSafe = true
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/tools/BuildMojo;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public execute()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/apache/maven/plugin/MojoExecutionException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->generate:Z

    .line 3
    .line 4
    invoke-super {p0}, Lorg/bytedeco/javacpp/tools/BuildMojo;->execute()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
