.class public final LG3/C;
.super LI3/j;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI3/j<",
        "LG3/D;",
        "LG3/C;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L

.field public static final v:Lcom/fasterxml/jackson/core/t;

.field public static final w:I


# instance fields
.field public final o:LW3/l;

.field public final p:Lcom/fasterxml/jackson/core/t;

.field public final q:I

.field public final r:I

.field public final s:I

.field public final t:I

.field public final u:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF3/e;

    .line 2
    .line 3
    invoke-direct {v0}, LF3/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG3/C;->v:Lcom/fasterxml/jackson/core/t;

    .line 7
    .line 8
    const-class v0, LG3/D;

    .line 9
    .line 10
    invoke-static {v0}, LI3/i;->c(Ljava/lang/Class;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sput v0, LG3/C;->w:I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(LG3/C;IIIIII)V
    .locals 0

    .line 25
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;I)V

    .line 26
    iput p3, p0, LG3/C;->q:I

    .line 27
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 28
    iget-object p1, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p1, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 29
    iput p4, p0, LG3/C;->r:I

    .line 30
    iput p5, p0, LG3/C;->s:I

    .line 31
    iput p6, p0, LG3/C;->t:I

    .line 32
    iput p7, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LG3/y;)V
    .locals 0

    .line 57
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;LG3/y;)V

    .line 58
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 59
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 60
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 61
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 62
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 63
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 64
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LI3/a;)V
    .locals 0

    .line 33
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;LI3/a;)V

    .line 34
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 35
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 36
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 37
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 38
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 39
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 40
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LI3/e;)V
    .locals 0

    .line 65
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;LI3/e;)V

    .line 66
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 67
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 68
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 69
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 70
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 71
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 72
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LO3/C;)V
    .locals 0

    .line 73
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;LO3/C;)V

    .line 74
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 75
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 76
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 77
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 78
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 79
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 80
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LO3/C;La4/x;LI3/d;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2, p3, p4}, LI3/j;-><init>(LI3/j;LO3/C;La4/x;LI3/d;)V

    .line 10
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 11
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 12
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 13
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 14
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 15
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 16
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LS3/d;)V
    .locals 0

    .line 17
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;LS3/d;)V

    .line 18
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 19
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 20
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 21
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 22
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 23
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 24
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;LW3/l;)V
    .locals 1

    .line 41
    invoke-direct {p0, p1}, LI3/j;-><init>(LI3/j;)V

    .line 42
    iget v0, p1, LG3/C;->q:I

    iput v0, p0, LG3/C;->q:I

    .line 43
    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 44
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 45
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 46
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 47
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 48
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;Lcom/fasterxml/jackson/core/t;)V
    .locals 1

    .line 81
    invoke-direct {p0, p1}, LI3/j;-><init>(LI3/j;)V

    .line 82
    iget v0, p1, LG3/C;->q:I

    iput v0, p0, LG3/C;->q:I

    .line 83
    iget-object v0, p1, LG3/C;->o:LW3/l;

    iput-object v0, p0, LG3/C;->o:LW3/l;

    .line 84
    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 85
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 86
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 87
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 88
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LG3/C;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/C;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 49
    invoke-direct {p0, p1, p2}, LI3/j;-><init>(LI3/j;Ljava/lang/Class;)V

    .line 50
    iget p2, p1, LG3/C;->q:I

    iput p2, p0, LG3/C;->q:I

    .line 51
    iget-object p2, p1, LG3/C;->o:LW3/l;

    iput-object p2, p0, LG3/C;->o:LW3/l;

    .line 52
    iget-object p2, p1, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    iput-object p2, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 53
    iget p2, p1, LG3/C;->r:I

    iput p2, p0, LG3/C;->r:I

    .line 54
    iget p2, p1, LG3/C;->s:I

    iput p2, p0, LG3/C;->s:I

    .line 55
    iget p2, p1, LG3/C;->t:I

    iput p2, p0, LG3/C;->t:I

    .line 56
    iget p1, p1, LG3/C;->u:I

    iput p1, p0, LG3/C;->u:I

    return-void
.end method

.method public constructor <init>(LI3/a;LS3/d;LO3/C;La4/x;LI3/d;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LI3/j;-><init>(LI3/a;LS3/d;LO3/C;La4/x;LI3/d;)V

    .line 2
    sget p1, LG3/C;->w:I

    iput p1, p0, LG3/C;->q:I

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, LG3/C;->o:LW3/l;

    .line 4
    sget-object p1, LG3/C;->v:Lcom/fasterxml/jackson/core/t;

    iput-object p1, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, LG3/C;->r:I

    .line 6
    iput p1, p0, LG3/C;->s:I

    .line 7
    iput p1, p0, LG3/C;->t:I

    .line 8
    iput p1, p0, LG3/C;->u:I

    return-void
.end method


# virtual methods
.method public bridge synthetic C0(LG3/y;)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->j1(LG3/y;)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic E0(Ljava/lang/Class;)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->k1(Ljava/lang/Class;)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final H0(LI3/a;)LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;LI3/a;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public final varargs I0([Lcom/fasterxml/jackson/core/c;)LG3/C;
    .locals 14

    .line 1
    iget v0, p0, LG3/C;->r:I

    .line 2
    .line 3
    iget v1, p0, LG3/C;->s:I

    .line 4
    .line 5
    iget v2, p0, LG3/C;->t:I

    .line 6
    .line 7
    iget v3, p0, LG3/C;->u:I

    .line 8
    .line 9
    array-length v4, p1

    .line 10
    const/4 v5, 0x0

    .line 11
    move v10, v0

    .line 12
    move v11, v1

    .line 13
    move v12, v2

    .line 14
    move v13, v3

    .line 15
    :goto_0
    if-ge v5, v4, :cond_1

    .line 16
    .line 17
    aget-object v0, p1, v5

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    or-int/2addr v12, v1

    .line 24
    or-int/2addr v13, v1

    .line 25
    instance-of v1, v0, LB3/g;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    check-cast v0, LB3/g;

    .line 30
    .line 31
    invoke-virtual {v0}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    or-int v1, v10, v0

    .line 42
    .line 43
    or-int/2addr v0, v11

    .line 44
    move v11, v0

    .line 45
    move v10, v1

    .line 46
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iget p1, p0, LG3/C;->t:I

    .line 50
    .line 51
    if-ne p1, v12, :cond_2

    .line 52
    .line 53
    iget p1, p0, LG3/C;->u:I

    .line 54
    .line 55
    if-ne p1, v13, :cond_2

    .line 56
    .line 57
    iget p1, p0, LG3/C;->r:I

    .line 58
    .line 59
    if-ne p1, v10, :cond_2

    .line 60
    .line 61
    iget p1, p0, LG3/C;->s:I

    .line 62
    .line 63
    if-ne p1, v11, :cond_2

    .line 64
    .line 65
    move-object p1, p0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    new-instance p1, LG3/C;

    .line 68
    .line 69
    iget v8, p0, LI3/i;->a:I

    .line 70
    .line 71
    iget v9, p0, LG3/C;->q:I

    .line 72
    .line 73
    move-object v6, p1

    .line 74
    move-object v7, p0

    .line 75
    invoke-direct/range {v6 .. v13}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 76
    .line 77
    .line 78
    :goto_1
    return-object p1
.end method

.method public final J0(I)LG3/C;
    .locals 9

    .line 1
    new-instance v8, LG3/C;

    .line 2
    .line 3
    iget v3, p0, LG3/C;->q:I

    .line 4
    .line 5
    iget v4, p0, LG3/C;->r:I

    .line 6
    .line 7
    iget v5, p0, LG3/C;->s:I

    .line 8
    .line 9
    iget v6, p0, LG3/C;->t:I

    .line 10
    .line 11
    iget v7, p0, LG3/C;->u:I

    .line 12
    .line 13
    move-object v0, v8

    .line 14
    move-object v1, p0

    .line 15
    move v2, p1

    .line 16
    invoke-direct/range {v0 .. v7}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 17
    .line 18
    .line 19
    return-object v8
.end method

.method public final varargs K0([Lcom/fasterxml/jackson/core/c;)LG3/C;
    .locals 14

    .line 1
    iget v0, p0, LG3/C;->r:I

    .line 2
    .line 3
    iget v1, p0, LG3/C;->s:I

    .line 4
    .line 5
    iget v2, p0, LG3/C;->t:I

    .line 6
    .line 7
    iget v3, p0, LG3/C;->u:I

    .line 8
    .line 9
    array-length v4, p1

    .line 10
    const/4 v5, 0x0

    .line 11
    move v10, v0

    .line 12
    move v11, v1

    .line 13
    move v12, v2

    .line 14
    move v13, v3

    .line 15
    :goto_0
    if-ge v5, v4, :cond_1

    .line 16
    .line 17
    aget-object v0, p1, v5

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    not-int v2, v1

    .line 24
    and-int/2addr v12, v2

    .line 25
    or-int/2addr v13, v1

    .line 26
    instance-of v1, v0, LB3/g;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    check-cast v0, LB3/g;

    .line 31
    .line 32
    invoke-virtual {v0}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    not-int v1, v0

    .line 43
    and-int/2addr v1, v10

    .line 44
    or-int/2addr v0, v11

    .line 45
    move v11, v0

    .line 46
    move v10, v1

    .line 47
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget p1, p0, LG3/C;->t:I

    .line 51
    .line 52
    if-ne p1, v12, :cond_2

    .line 53
    .line 54
    iget p1, p0, LG3/C;->u:I

    .line 55
    .line 56
    if-ne p1, v13, :cond_2

    .line 57
    .line 58
    iget p1, p0, LG3/C;->r:I

    .line 59
    .line 60
    if-ne p1, v10, :cond_2

    .line 61
    .line 62
    iget p1, p0, LG3/C;->s:I

    .line 63
    .line 64
    if-ne p1, v11, :cond_2

    .line 65
    .line 66
    move-object p1, p0

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    new-instance p1, LG3/C;

    .line 69
    .line 70
    iget v8, p0, LI3/i;->a:I

    .line 71
    .line 72
    iget v9, p0, LG3/C;->q:I

    .line 73
    .line 74
    move-object v6, p1

    .line 75
    move-object v7, p0

    .line 76
    invoke-direct/range {v6 .. v13}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 77
    .line 78
    .line 79
    :goto_1
    return-object p1
.end method

.method public L0()Lcom/fasterxml/jackson/core/t;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 2
    .line 3
    instance-of v1, v0, LF3/f;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LF3/f;

    .line 8
    .line 9
    invoke-interface {v0}, LF3/f;->i()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/fasterxml/jackson/core/t;

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public M0()Lcom/fasterxml/jackson/core/t;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public N0()LW3/l;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/C;->o:LW3/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final O0()I
    .locals 1

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    return v0
.end method

.method public P0()Lv3/u$a;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/j;->y()Lv3/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lv3/u$b;->i()Lv3/u$a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lv3/u$a;->g:Lv3/u$a;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    sget-object v0, Lv3/u$a;->a:Lv3/u$a;

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public final Q0(I)Z
    .locals 1

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public R0(Lcom/fasterxml/jackson/core/i;)V
    .locals 3

    .line 1
    sget-object v0, LG3/D;->d:LG3/D;

    .line 2
    .line 3
    iget v1, p0, LG3/C;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LG3/D;->c(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->S0()Lcom/fasterxml/jackson/core/t;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, LG3/C;->L0()Lcom/fasterxml/jackson/core/t;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->P1(Lcom/fasterxml/jackson/core/t;)Lcom/fasterxml/jackson/core/i;

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object v0, LG3/D;->v:LG3/D;

    .line 27
    .line 28
    iget v1, p0, LG3/C;->q:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, LG3/D;->c(I)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v1, p0, LG3/C;->s:I

    .line 35
    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    :cond_1
    iget v2, p0, LG3/C;->r:I

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    sget-object v0, Lcom/fasterxml/jackson/core/i$b;->j:Lcom/fasterxml/jackson/core/i$b;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    or-int/2addr v2, v0

    .line 51
    or-int/2addr v1, v0

    .line 52
    :cond_2
    invoke-virtual {p1, v2, v1}, Lcom/fasterxml/jackson/core/i;->y1(II)Lcom/fasterxml/jackson/core/i;

    .line 53
    .line 54
    .line 55
    :cond_3
    iget v0, p0, LG3/C;->u:I

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    iget v1, p0, LG3/C;->t:I

    .line 60
    .line 61
    invoke-virtual {p1, v1, v0}, Lcom/fasterxml/jackson/core/i;->q1(II)Lcom/fasterxml/jackson/core/i;

    .line 62
    .line 63
    .line 64
    :cond_4
    return-void
.end method

.method public S0(LG3/j;)LG3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LG3/c;",
            ">(",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->o()LO3/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1, p0}, LO3/t;->g(LG3/C;LG3/j;LO3/t$a;)LG3/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final T0(LG3/D;)Z
    .locals 1

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/D;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public final U0(Lcom/fasterxml/jackson/core/i$b;Lcom/fasterxml/jackson/core/f;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, LG3/C;->s:I

    .line 6
    .line 7
    and-int/2addr v0, v1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget p2, p0, LG3/C;->r:I

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    and-int/2addr p1, p2

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return p1

    .line 23
    :cond_1
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->D(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public V0(LG3/D;)LG3/C;
    .locals 9

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/D;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int v4, v0, p1

    .line 8
    .line 9
    iget p1, p0, LG3/C;->q:I

    .line 10
    .line 11
    if-ne v4, p1, :cond_0

    .line 12
    .line 13
    move-object p1, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, LG3/C;

    .line 16
    .line 17
    iget v3, p0, LI3/i;->a:I

    .line 18
    .line 19
    iget v5, p0, LG3/C;->r:I

    .line 20
    .line 21
    iget v6, p0, LG3/C;->s:I

    .line 22
    .line 23
    iget v7, p0, LG3/C;->t:I

    .line 24
    .line 25
    iget v8, p0, LG3/C;->u:I

    .line 26
    .line 27
    move-object v1, p1

    .line 28
    move-object v2, p0

    .line 29
    invoke-direct/range {v1 .. v8}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-object p1
.end method

.method public varargs W0(LG3/D;[LG3/D;)LG3/C;
    .locals 10

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/D;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    or-int/2addr p1, v0

    .line 8
    array-length v0, p2

    .line 9
    const/4 v1, 0x0

    .line 10
    move v5, p1

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    .line 13
    aget-object p1, p2, v1

    .line 14
    .line 15
    invoke-virtual {p1}, LG3/D;->a()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    or-int/2addr v5, p1

    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p1, p0, LG3/C;->q:I

    .line 24
    .line 25
    if-ne v5, p1, :cond_1

    .line 26
    .line 27
    move-object p1, p0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    new-instance p1, LG3/C;

    .line 30
    .line 31
    iget v4, p0, LI3/i;->a:I

    .line 32
    .line 33
    iget v6, p0, LG3/C;->r:I

    .line 34
    .line 35
    iget v7, p0, LG3/C;->s:I

    .line 36
    .line 37
    iget v8, p0, LG3/C;->t:I

    .line 38
    .line 39
    iget v9, p0, LG3/C;->u:I

    .line 40
    .line 41
    move-object v2, p1

    .line 42
    move-object v3, p0

    .line 43
    invoke-direct/range {v2 .. v9}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 44
    .line 45
    .line 46
    :goto_1
    return-object p1
.end method

.method public X()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LG3/y;->i()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    sget-object v0, LG3/D;->c:LG3/D;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LG3/C;->T0(LG3/D;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public X0(LI3/e;)LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->i:LI3/e;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;LI3/e;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public Z0(LS3/d;)LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->f:LS3/d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;LS3/d;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public a1(Lcom/fasterxml/jackson/core/c;)LG3/C;
    .locals 10

    .line 1
    instance-of v0, p1, LB3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [Lcom/fasterxml/jackson/core/c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p1, v0, v1

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LG3/C;->I0([Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget v0, p0, LG3/C;->t:I

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    or-int v8, v0, v1

    .line 23
    .line 24
    iget v0, p0, LG3/C;->u:I

    .line 25
    .line 26
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    or-int v9, v0, p1

    .line 31
    .line 32
    iget p1, p0, LG3/C;->t:I

    .line 33
    .line 34
    if-ne p1, v8, :cond_1

    .line 35
    .line 36
    iget p1, p0, LG3/C;->u:I

    .line 37
    .line 38
    if-ne p1, v9, :cond_1

    .line 39
    .line 40
    move-object p1, p0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p1, LG3/C;

    .line 43
    .line 44
    iget v4, p0, LI3/i;->a:I

    .line 45
    .line 46
    iget v5, p0, LG3/C;->q:I

    .line 47
    .line 48
    iget v6, p0, LG3/C;->r:I

    .line 49
    .line 50
    iget v7, p0, LG3/C;->s:I

    .line 51
    .line 52
    move-object v2, p1

    .line 53
    move-object v3, p0

    .line 54
    invoke-direct/range {v2 .. v9}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-object p1
.end method

.method public b1(Lcom/fasterxml/jackson/core/i$b;)LG3/C;
    .locals 10

    .line 1
    iget v0, p0, LG3/C;->r:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    or-int v6, v0, v1

    .line 8
    .line 9
    iget v0, p0, LG3/C;->s:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    or-int v7, v0, p1

    .line 16
    .line 17
    iget p1, p0, LG3/C;->r:I

    .line 18
    .line 19
    if-ne p1, v6, :cond_0

    .line 20
    .line 21
    iget p1, p0, LG3/C;->s:I

    .line 22
    .line 23
    if-ne p1, v7, :cond_0

    .line 24
    .line 25
    move-object p1, p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, LG3/C;

    .line 28
    .line 29
    iget v4, p0, LI3/i;->a:I

    .line 30
    .line 31
    iget v5, p0, LG3/C;->q:I

    .line 32
    .line 33
    iget v8, p0, LG3/C;->t:I

    .line 34
    .line 35
    iget v9, p0, LG3/C;->u:I

    .line 36
    .line 37
    move-object v2, p1

    .line 38
    move-object v3, p0

    .line 39
    invoke-direct/range {v2 .. v9}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-object p1
.end method

.method public bridge synthetic c0(LI3/a;)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->H0(LI3/a;)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c1(Ljava/text/DateFormat;)LG3/C;
    .locals 1

    .line 1
    invoke-super {p0, p1}, LI3/j;->s0(Ljava/text/DateFormat;)LI3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LG3/C;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, LG3/D;->k:LG3/D;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/C;->V0(LG3/D;)LG3/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, LG3/D;->k:LG3/D;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/C;->l1(LG3/D;)LG3/C;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic d0(I)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->J0(I)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d1(Lcom/fasterxml/jackson/core/t;)LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/C;->p:Lcom/fasterxml/jackson/core/t;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;Lcom/fasterxml/jackson/core/t;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public varargs e1([LG3/D;)LG3/C;
    .locals 11

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    move v6, v0

    .line 6
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    .line 8
    aget-object v0, p1, v2

    .line 9
    .line 10
    invoke-virtual {v0}, LG3/D;->a()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    or-int/2addr v6, v0

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget p1, p0, LG3/C;->q:I

    .line 19
    .line 20
    if-ne v6, p1, :cond_1

    .line 21
    .line 22
    move-object p1, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    new-instance p1, LG3/C;

    .line 25
    .line 26
    iget v5, p0, LI3/i;->a:I

    .line 27
    .line 28
    iget v7, p0, LG3/C;->r:I

    .line 29
    .line 30
    iget v8, p0, LG3/C;->s:I

    .line 31
    .line 32
    iget v9, p0, LG3/C;->t:I

    .line 33
    .line 34
    iget v10, p0, LG3/C;->u:I

    .line 35
    .line 36
    move-object v3, p1

    .line 37
    move-object v4, p0

    .line 38
    invoke-direct/range {v3 .. v10}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 39
    .line 40
    .line 41
    :goto_1
    return-object p1
.end method

.method public varargs f1([Lcom/fasterxml/jackson/core/c;)LG3/C;
    .locals 12

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    aget-object v0, p1, v1

    .line 6
    .line 7
    instance-of v0, v0, LB3/g;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LG3/C;->I0([Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget v0, p0, LG3/C;->t:I

    .line 17
    .line 18
    iget v2, p0, LG3/C;->u:I

    .line 19
    .line 20
    array-length v3, p1

    .line 21
    move v10, v0

    .line 22
    move v11, v2

    .line 23
    :goto_0
    if-ge v1, v3, :cond_1

    .line 24
    .line 25
    aget-object v0, p1, v1

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    or-int/2addr v10, v0

    .line 32
    or-int/2addr v11, v0

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget p1, p0, LG3/C;->t:I

    .line 37
    .line 38
    if-ne p1, v10, :cond_2

    .line 39
    .line 40
    iget p1, p0, LG3/C;->u:I

    .line 41
    .line 42
    if-ne p1, v11, :cond_2

    .line 43
    .line 44
    move-object p1, p0

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    new-instance p1, LG3/C;

    .line 47
    .line 48
    iget v6, p0, LI3/i;->a:I

    .line 49
    .line 50
    iget v7, p0, LG3/C;->q:I

    .line 51
    .line 52
    iget v8, p0, LG3/C;->r:I

    .line 53
    .line 54
    iget v9, p0, LG3/C;->s:I

    .line 55
    .line 56
    move-object v4, p1

    .line 57
    move-object v5, p0

    .line 58
    invoke-direct/range {v4 .. v11}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 59
    .line 60
    .line 61
    :goto_1
    return-object p1
.end method

.method public varargs g1([Lcom/fasterxml/jackson/core/i$b;)LG3/C;
    .locals 12

    .line 1
    iget v0, p0, LG3/C;->r:I

    .line 2
    .line 3
    iget v1, p0, LG3/C;->s:I

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/4 v3, 0x0

    .line 7
    move v8, v0

    .line 8
    move v9, v1

    .line 9
    :goto_0
    if-ge v3, v2, :cond_0

    .line 10
    .line 11
    aget-object v0, p1, v3

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    or-int/2addr v8, v0

    .line 18
    or-int/2addr v9, v0

    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p0, LG3/C;->r:I

    .line 23
    .line 24
    if-ne p1, v8, :cond_1

    .line 25
    .line 26
    iget p1, p0, LG3/C;->s:I

    .line 27
    .line 28
    if-ne p1, v9, :cond_1

    .line 29
    .line 30
    move-object p1, p0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance p1, LG3/C;

    .line 33
    .line 34
    iget v6, p0, LI3/i;->a:I

    .line 35
    .line 36
    iget v7, p0, LG3/C;->q:I

    .line 37
    .line 38
    iget v10, p0, LG3/C;->t:I

    .line 39
    .line 40
    iget v11, p0, LG3/C;->u:I

    .line 41
    .line 42
    move-object v4, p1

    .line 43
    move-object v5, p0

    .line 44
    invoke-direct/range {v4 .. v11}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 45
    .line 46
    .line 47
    :goto_1
    return-object p1
.end method

.method public h1(LW3/l;)LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/C;->o:LW3/l;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;LW3/l;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public i1(Lv3/u$b;)LG3/C;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->k(Lv3/u$b;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public j1(LG3/y;)LG3/C;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LG3/y;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    new-instance v0, LG3/C;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;LG3/y;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public bridge synthetic k0(LI3/e;)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->X0(LI3/e;)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k1(Ljava/lang/Class;)LG3/C;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/C;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->h:Ljava/lang/Class;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/C;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG3/C;-><init>(LG3/C;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public l1(LG3/D;)LG3/C;
    .locals 9

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/D;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int v4, v0, p1

    .line 9
    .line 10
    iget p1, p0, LG3/C;->q:I

    .line 11
    .line 12
    if-ne v4, p1, :cond_0

    .line 13
    .line 14
    move-object p1, p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, LG3/C;

    .line 17
    .line 18
    iget v3, p0, LI3/i;->a:I

    .line 19
    .line 20
    iget v5, p0, LG3/C;->r:I

    .line 21
    .line 22
    iget v6, p0, LG3/C;->s:I

    .line 23
    .line 24
    iget v7, p0, LG3/C;->t:I

    .line 25
    .line 26
    iget v8, p0, LG3/C;->u:I

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    move-object v2, p0

    .line 30
    invoke-direct/range {v1 .. v8}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-object p1
.end method

.method public varargs m1(LG3/D;[LG3/D;)LG3/C;
    .locals 10

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/D;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    not-int p1, p1

    .line 8
    and-int/2addr p1, v0

    .line 9
    array-length v0, p2

    .line 10
    const/4 v1, 0x0

    .line 11
    move v5, p1

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    .line 14
    aget-object p1, p2, v1

    .line 15
    .line 16
    invoke-virtual {p1}, LG3/D;->a()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    not-int p1, p1

    .line 21
    and-int/2addr v5, p1

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget p1, p0, LG3/C;->q:I

    .line 26
    .line 27
    if-ne v5, p1, :cond_1

    .line 28
    .line 29
    move-object p1, p0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    new-instance p1, LG3/C;

    .line 32
    .line 33
    iget v4, p0, LI3/i;->a:I

    .line 34
    .line 35
    iget v6, p0, LG3/C;->r:I

    .line 36
    .line 37
    iget v7, p0, LG3/C;->s:I

    .line 38
    .line 39
    iget v8, p0, LG3/C;->t:I

    .line 40
    .line 41
    iget v9, p0, LG3/C;->u:I

    .line 42
    .line 43
    move-object v2, p1

    .line 44
    move-object v3, p0

    .line 45
    invoke-direct/range {v2 .. v9}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-object p1
.end method

.method public bridge synthetic n0(LS3/d;)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->Z0(LS3/d;)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public n1(Lcom/fasterxml/jackson/core/c;)LG3/C;
    .locals 10

    .line 1
    instance-of v0, p1, LB3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [Lcom/fasterxml/jackson/core/c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p1, v0, v1

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LG3/C;->K0([Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget v0, p0, LG3/C;->t:I

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    not-int v1, v1

    .line 23
    and-int v8, v0, v1

    .line 24
    .line 25
    iget v0, p0, LG3/C;->u:I

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    or-int v9, v0, p1

    .line 32
    .line 33
    iget p1, p0, LG3/C;->t:I

    .line 34
    .line 35
    if-ne p1, v8, :cond_1

    .line 36
    .line 37
    iget p1, p0, LG3/C;->u:I

    .line 38
    .line 39
    if-ne p1, v9, :cond_1

    .line 40
    .line 41
    move-object p1, p0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    new-instance p1, LG3/C;

    .line 44
    .line 45
    iget v4, p0, LI3/i;->a:I

    .line 46
    .line 47
    iget v5, p0, LG3/C;->q:I

    .line 48
    .line 49
    iget v6, p0, LG3/C;->r:I

    .line 50
    .line 51
    iget v7, p0, LG3/C;->s:I

    .line 52
    .line 53
    move-object v2, p1

    .line 54
    move-object v3, p0

    .line 55
    invoke-direct/range {v2 .. v9}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 56
    .line 57
    .line 58
    :goto_0
    return-object p1
.end method

.method public o1(Lcom/fasterxml/jackson/core/i$b;)LG3/C;
    .locals 10

    .line 1
    iget v0, p0, LG3/C;->r:I

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    not-int v1, v1

    .line 8
    and-int v6, v0, v1

    .line 9
    .line 10
    iget v0, p0, LG3/C;->s:I

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    or-int v7, v0, p1

    .line 17
    .line 18
    iget p1, p0, LG3/C;->r:I

    .line 19
    .line 20
    if-ne p1, v6, :cond_0

    .line 21
    .line 22
    iget p1, p0, LG3/C;->s:I

    .line 23
    .line 24
    if-ne p1, v7, :cond_0

    .line 25
    .line 26
    move-object p1, p0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, LG3/C;

    .line 29
    .line 30
    iget v4, p0, LI3/i;->a:I

    .line 31
    .line 32
    iget v5, p0, LG3/C;->q:I

    .line 33
    .line 34
    iget v8, p0, LG3/C;->t:I

    .line 35
    .line 36
    iget v9, p0, LG3/C;->u:I

    .line 37
    .line 38
    move-object v2, p1

    .line 39
    move-object v3, p0

    .line 40
    invoke-direct/range {v2 .. v9}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-object p1
.end method

.method public varargs p1([LG3/D;)LG3/C;
    .locals 11

    .line 1
    iget v0, p0, LG3/C;->q:I

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    move v6, v0

    .line 6
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    .line 8
    aget-object v0, p1, v2

    .line 9
    .line 10
    invoke-virtual {v0}, LG3/D;->a()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    not-int v0, v0

    .line 15
    and-int/2addr v6, v0

    .line 16
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget p1, p0, LG3/C;->q:I

    .line 20
    .line 21
    if-ne v6, p1, :cond_1

    .line 22
    .line 23
    move-object p1, p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    new-instance p1, LG3/C;

    .line 26
    .line 27
    iget v5, p0, LI3/i;->a:I

    .line 28
    .line 29
    iget v7, p0, LG3/C;->r:I

    .line 30
    .line 31
    iget v8, p0, LG3/C;->s:I

    .line 32
    .line 33
    iget v9, p0, LG3/C;->t:I

    .line 34
    .line 35
    iget v10, p0, LG3/C;->u:I

    .line 36
    .line 37
    move-object v3, p1

    .line 38
    move-object v4, p0

    .line 39
    invoke-direct/range {v3 .. v10}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 40
    .line 41
    .line 42
    :goto_1
    return-object p1
.end method

.method public varargs q1([Lcom/fasterxml/jackson/core/c;)LG3/C;
    .locals 12

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    aget-object v0, p1, v1

    .line 6
    .line 7
    instance-of v0, v0, LB3/g;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LG3/C;->K0([Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget v0, p0, LG3/C;->t:I

    .line 17
    .line 18
    iget v2, p0, LG3/C;->u:I

    .line 19
    .line 20
    array-length v3, p1

    .line 21
    move v10, v0

    .line 22
    move v11, v2

    .line 23
    :goto_0
    if-ge v1, v3, :cond_1

    .line 24
    .line 25
    aget-object v0, p1, v1

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/c;->a()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    not-int v2, v0

    .line 32
    and-int/2addr v10, v2

    .line 33
    or-int/2addr v11, v0

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget p1, p0, LG3/C;->t:I

    .line 38
    .line 39
    if-ne p1, v10, :cond_2

    .line 40
    .line 41
    iget p1, p0, LG3/C;->u:I

    .line 42
    .line 43
    if-ne p1, v11, :cond_2

    .line 44
    .line 45
    move-object p1, p0

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    new-instance p1, LG3/C;

    .line 48
    .line 49
    iget v6, p0, LI3/i;->a:I

    .line 50
    .line 51
    iget v7, p0, LG3/C;->q:I

    .line 52
    .line 53
    iget v8, p0, LG3/C;->r:I

    .line 54
    .line 55
    iget v9, p0, LG3/C;->s:I

    .line 56
    .line 57
    move-object v4, p1

    .line 58
    move-object v5, p0

    .line 59
    invoke-direct/range {v4 .. v11}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 60
    .line 61
    .line 62
    :goto_1
    return-object p1
.end method

.method public varargs r1([Lcom/fasterxml/jackson/core/i$b;)LG3/C;
    .locals 12

    .line 1
    iget v0, p0, LG3/C;->r:I

    .line 2
    .line 3
    iget v1, p0, LG3/C;->s:I

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/4 v3, 0x0

    .line 7
    move v8, v0

    .line 8
    move v9, v1

    .line 9
    :goto_0
    if-ge v3, v2, :cond_0

    .line 10
    .line 11
    aget-object v0, p1, v3

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/i$b;->d()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    not-int v1, v0

    .line 18
    and-int/2addr v8, v1

    .line 19
    or-int/2addr v9, v0

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p1, p0, LG3/C;->r:I

    .line 24
    .line 25
    if-ne p1, v8, :cond_1

    .line 26
    .line 27
    iget p1, p0, LG3/C;->s:I

    .line 28
    .line 29
    if-ne p1, v9, :cond_1

    .line 30
    .line 31
    move-object p1, p0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    new-instance p1, LG3/C;

    .line 34
    .line 35
    iget v6, p0, LI3/i;->a:I

    .line 36
    .line 37
    iget v7, p0, LG3/C;->q:I

    .line 38
    .line 39
    iget v10, p0, LG3/C;->t:I

    .line 40
    .line 41
    iget v11, p0, LG3/C;->u:I

    .line 42
    .line 43
    move-object v4, p1

    .line 44
    move-object v5, p0

    .line 45
    invoke-direct/range {v4 .. v11}, LG3/C;-><init>(LG3/C;IIIIII)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-object p1
.end method

.method public bridge synthetic s0(Ljava/text/DateFormat;)LI3/j;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/C;->c1(Ljava/text/DateFormat;)LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
