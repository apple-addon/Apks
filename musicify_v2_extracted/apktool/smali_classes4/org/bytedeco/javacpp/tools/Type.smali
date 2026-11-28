.class Lorg/bytedeco/javacpp/tools/Type;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field annotations:Ljava/lang/String;

.field anonymous:Z

.field arguments:[Lorg/bytedeco/javacpp/tools/Type;

.field attributes:[Lorg/bytedeco/javacpp/tools/Attribute;

.field constExpr:Z

.field constPointer:Z

.field constValue:Z

.field constructor:Z

.field cppName:Ljava/lang/String;

.field destructor:Z

.field friend:Z

.field indirections:I

.field javaName:Ljava/lang/String;

.field javaNames:[Ljava/lang/String;

.field operator:Z

.field reference:Z

.field rvalue:Z

.field simple:Z

.field staticMember:Z

.field typedef:Z

.field using:Z

.field value:Z

.field virtual:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Type;->indirections:I

    .line 3
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->anonymous:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constExpr:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constPointer:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constValue:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constructor:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->destructor:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->operator:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->simple:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->staticMember:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->using:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->reference:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->rvalue:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->value:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->friend:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->typedef:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->virtual:Z

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->annotations:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->javaNames:[Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->arguments:[Lorg/bytedeco/javacpp/tools/Type;

    .line 6
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->attributes:[Lorg/bytedeco/javacpp/tools/Attribute;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lorg/bytedeco/javacpp/tools/Type;->indirections:I

    .line 9
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->anonymous:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constExpr:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constPointer:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constValue:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->constructor:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->destructor:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->operator:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->simple:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->staticMember:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->using:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->reference:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->rvalue:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->value:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->friend:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->typedef:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Type;->virtual:Z

    .line 10
    const-string v0, ""

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->annotations:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->javaNames:[Ljava/lang/String;

    .line 11
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->arguments:[Lorg/bytedeco/javacpp/tools/Type;

    .line 12
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->attributes:[Lorg/bytedeco/javacpp/tools/Attribute;

    .line 13
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-ne v2, v3, :cond_2

    .line 18
    .line 19
    check-cast p1, Lorg/bytedeco/javacpp/tools/Type;

    .line 20
    .line 21
    iget-object v2, p0, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v3, p1, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    .line 32
    .line 33
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    return v0

    .line 42
    :cond_2
    return v1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    xor-int/2addr p0, v0

    .line 14
    return p0
.end method

.method public signature()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    array-length v0, p0

    .line 20
    const-string v1, ""

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-ge v2, v0, :cond_1

    .line 24
    .line 25
    aget-char v3, p0, v2

    .line 26
    .line 27
    invoke-static {v1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v3}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const/16 v3, 0x5f

    .line 39
    .line 40
    :goto_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v1
.end method
