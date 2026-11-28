.class Lorg/bytedeco/javacpp/tools/BuildMojo$1;
.super Lorg/bytedeco/javacpp/tools/Logger;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/bytedeco/javacpp/tools/BuildMojo;->execute()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/bytedeco/javacpp/tools/BuildMojo;

.field final synthetic val$log:Lorg/apache/maven/plugin/logging/Log;


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/tools/BuildMojo;Lorg/apache/maven/plugin/logging/Log;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/BuildMojo$1;->this$0:Lorg/bytedeco/javacpp/tools/BuildMojo;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/BuildMojo$1;->val$log:Lorg/apache/maven/plugin/logging/Log;

    .line 4
    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/tools/Logger;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public debug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo$1;->val$log:Lorg/apache/maven/plugin/logging/Log;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public error(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo$1;->val$log:Lorg/apache/maven/plugin/logging/Log;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/apache/maven/plugin/logging/Log;->error(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public info(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo$1;->val$log:Lorg/apache/maven/plugin/logging/Log;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/apache/maven/plugin/logging/Log;->info(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public warn(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo$1;->val$log:Lorg/apache/maven/plugin/logging/Log;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lorg/apache/maven/plugin/logging/Log;->warn(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
