.class Lorg/bytedeco/javacpp/tools/Declarator;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field constPointer:Z

.field cppName:Ljava/lang/String;

.field definition:Lorg/bytedeco/javacpp/tools/Declaration;

.field indices:I

.field indirections:I

.field infoNumber:I

.field javaName:Ljava/lang/String;

.field operator:Z

.field parameters:Lorg/bytedeco/javacpp/tools/Parameters;

.field reference:Z

.field rvalue:Z

.field signature:Ljava/lang/String;

.field type:Lorg/bytedeco/javacpp/tools/Type;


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
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->type:Lorg/bytedeco/javacpp/tools/Type;

    .line 6
    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->parameters:Lorg/bytedeco/javacpp/tools/Parameters;

    .line 8
    .line 9
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->definition:Lorg/bytedeco/javacpp/tools/Declaration;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->infoNumber:I

    .line 13
    .line 14
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->indices:I

    .line 15
    .line 16
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->indirections:I

    .line 17
    .line 18
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->constPointer:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->operator:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->reference:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->rvalue:Z

    .line 25
    .line 26
    const-string v0, ""

    .line 27
    .line 28
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->cppName:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->javaName:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Declarator;->signature:Ljava/lang/String;

    .line 33
    .line 34
    return-void
.end method
