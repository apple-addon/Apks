.class public final enum Ldb/n;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ldb/n;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum c:Ldb/n;

.field public static final enum d:Ldb/n;

.field public static final enum e:Ldb/n;

.field public static final enum f:Ldb/n;

.field public static final enum g:Ldb/n;

.field public static final enum h:Ldb/n;

.field public static final synthetic i:[Ldb/n;


# instance fields
.field public final a:Z

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Ldb/n;

    .line 2
    .line 3
    const-string v1, "SMB1"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ldb/n;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ldb/n;->c:Ldb/n;

    .line 10
    .line 11
    new-instance v1, Ldb/n;

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    const/16 v4, 0x202

    .line 15
    .line 16
    const-string v5, "SMB202"

    .line 17
    .line 18
    invoke-direct {v1, v5, v3, v4}, Ldb/n;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Ldb/n;->d:Ldb/n;

    .line 22
    .line 23
    new-instance v4, Ldb/n;

    .line 24
    .line 25
    const/4 v5, 0x2

    .line 26
    const/16 v6, 0x210

    .line 27
    .line 28
    const-string v7, "SMB210"

    .line 29
    .line 30
    invoke-direct {v4, v7, v5, v6}, Ldb/n;-><init>(Ljava/lang/String;II)V

    .line 31
    .line 32
    .line 33
    sput-object v4, Ldb/n;->e:Ldb/n;

    .line 34
    .line 35
    new-instance v6, Ldb/n;

    .line 36
    .line 37
    const/4 v7, 0x3

    .line 38
    const/16 v8, 0x300

    .line 39
    .line 40
    const-string v9, "SMB300"

    .line 41
    .line 42
    invoke-direct {v6, v9, v7, v8}, Ldb/n;-><init>(Ljava/lang/String;II)V

    .line 43
    .line 44
    .line 45
    sput-object v6, Ldb/n;->f:Ldb/n;

    .line 46
    .line 47
    new-instance v8, Ldb/n;

    .line 48
    .line 49
    const/4 v9, 0x4

    .line 50
    const/16 v10, 0x302

    .line 51
    .line 52
    const-string v11, "SMB302"

    .line 53
    .line 54
    invoke-direct {v8, v11, v9, v10}, Ldb/n;-><init>(Ljava/lang/String;II)V

    .line 55
    .line 56
    .line 57
    sput-object v8, Ldb/n;->g:Ldb/n;

    .line 58
    .line 59
    new-instance v10, Ldb/n;

    .line 60
    .line 61
    const/4 v11, 0x5

    .line 62
    const/16 v12, 0x311

    .line 63
    .line 64
    const-string v13, "SMB311"

    .line 65
    .line 66
    invoke-direct {v10, v13, v11, v12}, Ldb/n;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v10, Ldb/n;->h:Ldb/n;

    .line 70
    .line 71
    const/4 v12, 0x6

    .line 72
    new-array v12, v12, [Ldb/n;

    .line 73
    .line 74
    aput-object v0, v12, v2

    .line 75
    .line 76
    aput-object v1, v12, v3

    .line 77
    .line 78
    aput-object v4, v12, v5

    .line 79
    .line 80
    aput-object v6, v12, v7

    .line 81
    .line 82
    aput-object v8, v12, v9

    .line 83
    .line 84
    aput-object v10, v12, v11

    .line 85
    .line 86
    sput-object v12, Ldb/n;->i:[Ldb/n;

    .line 87
    .line 88
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Ldb/n;->a:Z

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Ldb/n;->b:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Ldb/n;->a:Z

    .line 6
    iput p3, p0, Ldb/n;->b:I

    return-void
.end method

.method public static e(Ldb/n;Ldb/n;)Ldb/n;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Ldb/n;->a(Ldb/n;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object p1
.end method

.method public static f(Ldb/n;Ldb/n;)Ldb/n;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Ldb/n;->b(Ldb/n;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object p1
.end method

.method public static g(Ldb/n;Ldb/n;)Ljava/util/Set;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/n;",
            "Ldb/n;",
            ")",
            "Ljava/util/Set<",
            "Ldb/n;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ldb/n;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ldb/n;->values()[Ldb/n;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v4, p0}, Ldb/n;->a(Ldb/n;)Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-nez v5, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4, p1}, Ldb/n;->b(Ldb/n;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-nez v5, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ldb/n;
    .locals 1

    .line 1
    const-class v0, Ldb/n;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ldb/n;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ldb/n;
    .locals 1

    .line 1
    sget-object v0, Ldb/n;->i:[Ldb/n;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ldb/n;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ldb/n;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Ldb/n;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-lt v0, p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public b(Ldb/n;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-gt v0, p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public final c()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldb/n;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Ldb/n;->b:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldb/n;->a:Z

    .line 2
    .line 3
    return v0
.end method
