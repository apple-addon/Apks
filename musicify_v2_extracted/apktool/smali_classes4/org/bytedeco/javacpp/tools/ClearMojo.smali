.class public Lorg/bytedeco/javacpp/tools/ClearMojo;
.super Lorg/apache/maven/plugin/AbstractMojo;
.source "MusicApp"


# annotations
.annotation build Lorg/apache/maven/plugins/annotations/Mojo;
    defaultPhase = .enum Lorg/apache/maven/plugins/annotations/LifecyclePhase;->NONE:Lorg/apache/maven/plugins/annotations/LifecyclePhase;
    name = "clear"
    requiresProject = false
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/apache/maven/plugin/AbstractMojo;-><init>()V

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
    :try_start_0
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->clearCacheDir()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p0

    .line 6
    new-instance v0, Lorg/apache/maven/plugin/MojoExecutionException;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Lorg/apache/maven/plugin/MojoExecutionException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method
