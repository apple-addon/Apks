.class Lorg/bytedeco/javacpp/tools/Attribute;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field annotation:Z

.field arguments:Ljava/lang/String;

.field cppName:Ljava/lang/String;

.field javaName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Attribute;->annotation:Z

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Attribute;->cppName:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Attribute;->javaName:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Attribute;->arguments:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method
