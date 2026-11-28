.class public final enum LNc/q;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LNc/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LNc/q;",
        ">;",
        "LNc/i;"
    }
.end annotation


# static fields
.field public static final enum c:LNc/q;

.field public static final enum d:LNc/q;

.field public static final enum e:LNc/q;

.field public static final enum f:LNc/q;

.field public static final enum g:LNc/q;

.field public static final enum h:LNc/q;

.field public static final enum i:LNc/q;

.field public static final synthetic j:[LNc/q;


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v7, LNc/q;

    .line 2
    .line 3
    const/4 v5, 0x2

    .line 4
    const/4 v6, 0x0

    .line 5
    const-string v1, "IGNORE_CASE"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v0, v7

    .line 11
    invoke-direct/range {v0 .. v6}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 12
    .line 13
    .line 14
    sput-object v7, LNc/q;->c:LNc/q;

    .line 15
    .line 16
    new-instance v0, LNc/q;

    .line 17
    .line 18
    const/4 v13, 0x2

    .line 19
    const/4 v14, 0x0

    .line 20
    const-string v9, "MULTILINE"

    .line 21
    .line 22
    const/4 v10, 0x1

    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    move-object v8, v0

    .line 27
    invoke-direct/range {v8 .. v14}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LNc/q;->d:LNc/q;

    .line 31
    .line 32
    new-instance v0, LNc/q;

    .line 33
    .line 34
    const/4 v6, 0x2

    .line 35
    const/4 v7, 0x0

    .line 36
    const-string v2, "LITERAL"

    .line 37
    .line 38
    const/16 v4, 0x10

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v1, v0

    .line 42
    invoke-direct/range {v1 .. v7}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, LNc/q;->e:LNc/q;

    .line 46
    .line 47
    new-instance v0, LNc/q;

    .line 48
    .line 49
    const-string v9, "UNIX_LINES"

    .line 50
    .line 51
    const/4 v10, 0x3

    .line 52
    const/4 v11, 0x1

    .line 53
    move-object v8, v0

    .line 54
    invoke-direct/range {v8 .. v14}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 55
    .line 56
    .line 57
    sput-object v0, LNc/q;->f:LNc/q;

    .line 58
    .line 59
    new-instance v0, LNc/q;

    .line 60
    .line 61
    const-string v2, "COMMENTS"

    .line 62
    .line 63
    const/4 v3, 0x4

    .line 64
    const/4 v4, 0x4

    .line 65
    move-object v1, v0

    .line 66
    invoke-direct/range {v1 .. v7}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LNc/q;->g:LNc/q;

    .line 70
    .line 71
    new-instance v0, LNc/q;

    .line 72
    .line 73
    const-string v9, "DOT_MATCHES_ALL"

    .line 74
    .line 75
    const/4 v10, 0x5

    .line 76
    const/16 v11, 0x20

    .line 77
    .line 78
    move-object v8, v0

    .line 79
    invoke-direct/range {v8 .. v14}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 80
    .line 81
    .line 82
    sput-object v0, LNc/q;->h:LNc/q;

    .line 83
    .line 84
    new-instance v0, LNc/q;

    .line 85
    .line 86
    const-string v2, "CANON_EQ"

    .line 87
    .line 88
    const/4 v3, 0x6

    .line 89
    const/16 v4, 0x80

    .line 90
    .line 91
    move-object v1, v0

    .line 92
    invoke-direct/range {v1 .. v7}, LNc/q;-><init>(Ljava/lang/String;IIIILzc/w;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, LNc/q;->i:LNc/q;

    .line 96
    .line 97
    invoke-static {}, LNc/q;->b()[LNc/q;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sput-object v0, LNc/q;->j:[LNc/q;

    .line 102
    .line 103
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LNc/q;->a:I

    iput p4, p0, LNc/q;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;IIIILzc/w;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_0

    move p4, p3

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LNc/q;-><init>(Ljava/lang/String;III)V

    return-void
.end method

.method public static final synthetic b()[LNc/q;
    .locals 3

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [LNc/q;

    .line 3
    .line 4
    sget-object v1, LNc/q;->c:LNc/q;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, LNc/q;->d:LNc/q;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, LNc/q;->e:LNc/q;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, LNc/q;->f:LNc/q;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    sget-object v1, LNc/q;->g:LNc/q;

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    sget-object v1, LNc/q;->h:LNc/q;

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    aput-object v1, v0, v2

    .line 33
    .line 34
    sget-object v1, LNc/q;->i:LNc/q;

    .line 35
    .line 36
    const/4 v2, 0x6

    .line 37
    aput-object v1, v0, v2

    .line 38
    .line 39
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LNc/q;
    .locals 1

    .line 1
    const-class v0, LNc/q;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNc/q;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LNc/q;
    .locals 1

    .line 1
    sget-object v0, LNc/q;->j:[LNc/q;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LNc/q;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LNc/q;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public getValue()I
    .locals 1

    .line 1
    iget v0, p0, LNc/q;->a:I

    .line 2
    .line 3
    return v0
.end method
