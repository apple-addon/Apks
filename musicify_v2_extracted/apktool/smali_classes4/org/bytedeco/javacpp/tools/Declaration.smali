.class Lorg/bytedeco/javacpp/tools/Declaration;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field abstractMember:Z

.field comment:Z

.field constMember:Z

.field custom:Z

.field declarator:Lorg/bytedeco/javacpp/tools/Declarator;

.field function:Z

.field inaccessible:Z

.field incomplete:Z

.field signature:Ljava/lang/String;

.field text:Ljava/lang/String;

.field type:Lorg/bytedeco/javacpp/tools/Type;

.field variable:Z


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
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->type:Lorg/bytedeco/javacpp/tools/Type;

    .line 6
    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->abstractMember:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->constMember:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->inaccessible:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->incomplete:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->function:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->variable:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->comment:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->custom:Z

    .line 25
    .line 26
    const-string v0, ""

    .line 27
    .line 28
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->text:Ljava/lang/String;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Declaration;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
