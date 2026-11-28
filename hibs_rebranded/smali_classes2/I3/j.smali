.class public abstract LI3/j;
.super LI3/i;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<CFG::",
        "LI3/b;",
        "T:",
        "LI3/j<",
        "TCFG;TT;>;>",
        "LI3/i<",
        "TT;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final l:LI3/c;

.field public static final m:I

.field public static final n:I


# instance fields
.field public final e:LO3/C;

.field public final f:LS3/d;

.field public final g:LG3/y;

.field public final h:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final i:LI3/e;

.field public final j:La4/x;

.field public final k:LI3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, LI3/c;->a()LI3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LI3/j;->l:LI3/c;

    .line 6
    .line 7
    const-class v0, LG3/q;

    .line 8
    .line 9
    invoke-static {v0}, LI3/i;->c(Ljava/lang/Class;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sput v0, LI3/j;->m:I

    .line 14
    .line 15
    sget-object v0, LG3/q;->g:LG3/q;

    .line 16
    .line 17
    invoke-virtual {v0}, LG3/q;->a()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sget-object v1, LG3/q;->h:LG3/q;

    .line 22
    .line 23
    invoke-virtual {v1}, LG3/q;->a()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    or-int/2addr v0, v1

    .line 28
    sget-object v1, LG3/q;->i:LG3/q;

    .line 29
    .line 30
    invoke-virtual {v1}, LG3/q;->a()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    or-int/2addr v0, v1

    .line 35
    sget-object v1, LG3/q;->j:LG3/q;

    .line 36
    .line 37
    invoke-virtual {v1}, LG3/q;->a()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    or-int/2addr v0, v1

    .line 42
    sget-object v1, LG3/q;->f:LG3/q;

    .line 43
    .line 44
    invoke-virtual {v1}, LG3/q;->a()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    or-int/2addr v0, v1

    .line 49
    sput v0, LI3/j;->n:I

    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>(LI3/a;LS3/d;LO3/C;La4/x;LI3/d;)V
    .locals 1

    .line 1
    sget v0, LI3/j;->m:I

    invoke-direct {p0, p1, v0}, LI3/i;-><init>(LI3/a;I)V

    .line 2
    iput-object p3, p0, LI3/j;->e:LO3/C;

    .line 3
    iput-object p2, p0, LI3/j;->f:LS3/d;

    .line 4
    iput-object p4, p0, LI3/j;->j:La4/x;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LI3/j;->g:LG3/y;

    .line 6
    iput-object p1, p0, LI3/j;->h:Ljava/lang/Class;

    .line 7
    invoke-static {}, LI3/e;->b()LI3/e;

    move-result-object p1

    iput-object p1, p0, LI3/j;->i:LI3/e;

    .line 8
    iput-object p5, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;)V"
        }
    .end annotation

    .line 17
    invoke-direct {p0, p1}, LI3/i;-><init>(LI3/i;)V

    .line 18
    iget-object v0, p1, LI3/j;->e:LO3/C;

    iput-object v0, p0, LI3/j;->e:LO3/C;

    .line 19
    iget-object v0, p1, LI3/j;->f:LS3/d;

    iput-object v0, p0, LI3/j;->f:LS3/d;

    .line 20
    iget-object v0, p1, LI3/j;->j:La4/x;

    iput-object v0, p0, LI3/j;->j:La4/x;

    .line 21
    iget-object v0, p1, LI3/j;->g:LG3/y;

    iput-object v0, p0, LI3/j;->g:LG3/y;

    .line 22
    iget-object v0, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object v0, p0, LI3/j;->h:Ljava/lang/Class;

    .line 23
    iget-object v0, p1, LI3/j;->i:LI3/e;

    iput-object v0, p0, LI3/j;->i:LI3/e;

    .line 24
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;I)V"
        }
    .end annotation

    .line 33
    invoke-direct {p0, p1, p2}, LI3/i;-><init>(LI3/i;I)V

    .line 34
    iget-object p2, p1, LI3/j;->e:LO3/C;

    iput-object p2, p0, LI3/j;->e:LO3/C;

    .line 35
    iget-object p2, p1, LI3/j;->f:LS3/d;

    iput-object p2, p0, LI3/j;->f:LS3/d;

    .line 36
    iget-object p2, p1, LI3/j;->j:La4/x;

    iput-object p2, p0, LI3/j;->j:La4/x;

    .line 37
    iget-object p2, p1, LI3/j;->g:LG3/y;

    iput-object p2, p0, LI3/j;->g:LG3/y;

    .line 38
    iget-object p2, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 39
    iget-object p2, p1, LI3/j;->i:LI3/e;

    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 40
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;LG3/y;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "LG3/y;",
            ")V"
        }
    .end annotation

    .line 49
    invoke-direct {p0, p1}, LI3/i;-><init>(LI3/i;)V

    .line 50
    iget-object v0, p1, LI3/j;->e:LO3/C;

    iput-object v0, p0, LI3/j;->e:LO3/C;

    .line 51
    iget-object v0, p1, LI3/j;->f:LS3/d;

    iput-object v0, p0, LI3/j;->f:LS3/d;

    .line 52
    iget-object v0, p1, LI3/j;->j:La4/x;

    iput-object v0, p0, LI3/j;->j:La4/x;

    .line 53
    iput-object p2, p0, LI3/j;->g:LG3/y;

    .line 54
    iget-object p2, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 55
    iget-object p2, p1, LI3/j;->i:LI3/e;

    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 56
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;LI3/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "LI3/a;",
            ")V"
        }
    .end annotation

    .line 25
    invoke-direct {p0, p1, p2}, LI3/i;-><init>(LI3/i;LI3/a;)V

    .line 26
    iget-object p2, p1, LI3/j;->e:LO3/C;

    iput-object p2, p0, LI3/j;->e:LO3/C;

    .line 27
    iget-object p2, p1, LI3/j;->f:LS3/d;

    iput-object p2, p0, LI3/j;->f:LS3/d;

    .line 28
    iget-object p2, p1, LI3/j;->j:La4/x;

    iput-object p2, p0, LI3/j;->j:La4/x;

    .line 29
    iget-object p2, p1, LI3/j;->g:LG3/y;

    iput-object p2, p0, LI3/j;->g:LG3/y;

    .line 30
    iget-object p2, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 31
    iget-object p2, p1, LI3/j;->i:LI3/e;

    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 32
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;LI3/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "LI3/e;",
            ")V"
        }
    .end annotation

    .line 73
    invoke-direct {p0, p1}, LI3/i;-><init>(LI3/i;)V

    .line 74
    iget-object v0, p1, LI3/j;->e:LO3/C;

    iput-object v0, p0, LI3/j;->e:LO3/C;

    .line 75
    iget-object v0, p1, LI3/j;->f:LS3/d;

    iput-object v0, p0, LI3/j;->f:LS3/d;

    .line 76
    iget-object v0, p1, LI3/j;->j:La4/x;

    iput-object v0, p0, LI3/j;->j:La4/x;

    .line 77
    iget-object v0, p1, LI3/j;->g:LG3/y;

    iput-object v0, p0, LI3/j;->g:LG3/y;

    .line 78
    iget-object v0, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object v0, p0, LI3/j;->h:Ljava/lang/Class;

    .line 79
    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 80
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;LO3/C;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "LO3/C;",
            ")V"
        }
    .end annotation

    .line 65
    invoke-direct {p0, p1}, LI3/i;-><init>(LI3/i;)V

    .line 66
    iput-object p2, p0, LI3/j;->e:LO3/C;

    .line 67
    iget-object p2, p1, LI3/j;->f:LS3/d;

    iput-object p2, p0, LI3/j;->f:LS3/d;

    .line 68
    iget-object p2, p1, LI3/j;->j:La4/x;

    iput-object p2, p0, LI3/j;->j:La4/x;

    .line 69
    iget-object p2, p1, LI3/j;->g:LG3/y;

    iput-object p2, p0, LI3/j;->g:LG3/y;

    .line 70
    iget-object p2, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 71
    iget-object p2, p1, LI3/j;->i:LI3/e;

    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 72
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;LO3/C;La4/x;LI3/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "LO3/C;",
            "La4/x;",
            "LI3/d;",
            ")V"
        }
    .end annotation

    .line 9
    iget-object v0, p1, LI3/i;->b:LI3/a;

    invoke-virtual {v0}, LI3/a;->b()LI3/a;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LI3/i;-><init>(LI3/i;LI3/a;)V

    .line 10
    iput-object p2, p0, LI3/j;->e:LO3/C;

    .line 11
    iget-object p2, p1, LI3/j;->f:LS3/d;

    iput-object p2, p0, LI3/j;->f:LS3/d;

    .line 12
    iput-object p3, p0, LI3/j;->j:La4/x;

    .line 13
    iget-object p2, p1, LI3/j;->g:LG3/y;

    iput-object p2, p0, LI3/j;->g:LG3/y;

    .line 14
    iget-object p2, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 15
    iget-object p1, p1, LI3/j;->i:LI3/e;

    iput-object p1, p0, LI3/j;->i:LI3/e;

    .line 16
    iput-object p4, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;LS3/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "LS3/d;",
            ")V"
        }
    .end annotation

    .line 41
    invoke-direct {p0, p1}, LI3/i;-><init>(LI3/i;)V

    .line 42
    iget-object v0, p1, LI3/j;->e:LO3/C;

    iput-object v0, p0, LI3/j;->e:LO3/C;

    .line 43
    iput-object p2, p0, LI3/j;->f:LS3/d;

    .line 44
    iget-object p2, p1, LI3/j;->j:La4/x;

    iput-object p2, p0, LI3/j;->j:La4/x;

    .line 45
    iget-object p2, p1, LI3/j;->g:LG3/y;

    iput-object p2, p0, LI3/j;->g:LG3/y;

    .line 46
    iget-object p2, p1, LI3/j;->h:Ljava/lang/Class;

    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 47
    iget-object p2, p1, LI3/j;->i:LI3/e;

    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 48
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method

.method public constructor <init>(LI3/j;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/j<",
            "TCFG;TT;>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 57
    invoke-direct {p0, p1}, LI3/i;-><init>(LI3/i;)V

    .line 58
    iget-object v0, p1, LI3/j;->e:LO3/C;

    iput-object v0, p0, LI3/j;->e:LO3/C;

    .line 59
    iget-object v0, p1, LI3/j;->f:LS3/d;

    iput-object v0, p0, LI3/j;->f:LS3/d;

    .line 60
    iget-object v0, p1, LI3/j;->j:La4/x;

    iput-object v0, p0, LI3/j;->j:La4/x;

    .line 61
    iget-object v0, p1, LI3/j;->g:LG3/y;

    iput-object v0, p0, LI3/j;->g:LG3/y;

    .line 62
    iput-object p2, p0, LI3/j;->h:Ljava/lang/Class;

    .line 63
    iget-object p2, p1, LI3/j;->i:LI3/e;

    iput-object p2, p0, LI3/j;->i:LI3/e;

    .line 64
    iget-object p1, p1, LI3/j;->k:LI3/d;

    iput-object p1, p0, LI3/j;->k:LI3/d;

    return-void
.end method


# virtual methods
.method public final A0(LG3/b;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/b;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->x(LG3/b;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final B()Lv3/C$a;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/d;->i()Lv3/C$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public abstract C0(LG3/y;)LI3/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/y;",
            ")TT;"
        }
    .end annotation
.end method

.method public final D()LO3/F;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO3/F<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/d;->j()LO3/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, LI3/i;->a:I

    .line 8
    .line 9
    sget v2, LI3/j;->n:I

    .line 10
    .line 11
    and-int/2addr v1, v2

    .line 12
    if-eq v1, v2, :cond_4

    .line 13
    .line 14
    sget-object v1, LG3/q;->g:LG3/q;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, LI3/i;->T(LG3/q;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Lv3/h$c;->e:Lv3/h$c;

    .line 23
    .line 24
    invoke-interface {v0, v1}, LO3/F;->k(Lv3/h$c;)LO3/F;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    sget-object v1, LG3/q;->h:LG3/q;

    .line 29
    .line 30
    invoke-virtual {p0, v1}, LI3/i;->T(LG3/q;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    sget-object v1, Lv3/h$c;->e:Lv3/h$c;

    .line 37
    .line 38
    invoke-interface {v0, v1}, LO3/F;->n(Lv3/h$c;)LO3/F;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :cond_1
    sget-object v1, LG3/q;->i:LG3/q;

    .line 43
    .line 44
    invoke-virtual {p0, v1}, LI3/i;->T(LG3/q;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    sget-object v1, Lv3/h$c;->e:Lv3/h$c;

    .line 51
    .line 52
    invoke-interface {v0, v1}, LO3/F;->d(Lv3/h$c;)LO3/F;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_2
    sget-object v1, LG3/q;->j:LG3/q;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, LI3/i;->T(LG3/q;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_3

    .line 63
    .line 64
    sget-object v1, Lv3/h$c;->e:Lv3/h$c;

    .line 65
    .line 66
    invoke-interface {v0, v1}, LO3/F;->h(Lv3/h$c;)LO3/F;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    :cond_3
    sget-object v1, LG3/q;->f:LG3/q;

    .line 71
    .line 72
    invoke-virtual {p0, v1}, LI3/i;->T(LG3/q;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_4

    .line 77
    .line 78
    sget-object v1, Lv3/h$c;->e:Lv3/h$c;

    .line 79
    .line 80
    invoke-interface {v0, v1}, LO3/F;->c(Lv3/h$c;)LO3/F;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_4
    return-object v0
.end method

.method public D0(Ljava/lang/String;)LI3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, LI3/j;->C0(LG3/y;)LI3/j;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-static {p1}, LG3/y;->a(Ljava/lang/String;)LG3/y;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, LI3/j;->C0(LG3/y;)LI3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final E(Ljava/lang/Class;LO3/b;)LO3/F;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LO3/b;",
            ")",
            "LO3/F<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/j;->D()LO3/F;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LI3/i;->l()LG3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, p2, v0}, LG3/b;->g(LO3/b;LO3/F;)LO3/F;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    iget-object p2, p0, LI3/j;->k:LI3/d;

    .line 16
    .line 17
    invoke-virtual {p2, p1}, LI3/d;->e(Ljava/lang/Class;)LI3/c;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, LI3/c;->i()Lv3/h$b;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {v0, p1}, LO3/F;->o(Lv3/h$b;)LO3/F;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    return-object v0
.end method

.method public abstract E0(Ljava/lang/Class;)LI3/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)TT;"
        }
    .end annotation
.end method

.method public final varargs F0([LG3/q;)LI3/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/q;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget v0, p0, LI3/i;->a:I

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, p1, v2

    .line 8
    .line 9
    invoke-virtual {v3}, LG3/q;->a()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    not-int v3, v3

    .line 14
    and-int/2addr v0, v3

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget p1, p0, LI3/i;->a:I

    .line 19
    .line 20
    if-ne v0, p1, :cond_1

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-virtual {p0, v0}, LI3/j;->d0(I)LI3/j;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public G0(Ljava/lang/Object;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/j;->m()LI3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI3/e;->f(Ljava/lang/Object;)LI3/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LI3/j;->k0(LI3/e;)LI3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final K()LS3/d;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->f:LS3/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic Y(LG3/q;Z)LI3/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI3/j;->i0(LG3/q;Z)LI3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Z([LG3/q;)LI3/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI3/j;->w0([LG3/q;)LI3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final a(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->e:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LO3/C;->a(Ljava/lang/Class;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic b0([LG3/q;)LI3/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI3/j;->F0([LG3/q;)LI3/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract c0(LI3/a;)LI3/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/a;",
            ")TT;"
        }
    .end annotation
.end method

.method public copy()LO3/t$a;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public abstract d0(I)LI3/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation
.end method

.method public final e0()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f0()Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, LG3/y;->d()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final g0()I
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->e:LO3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LO3/C;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h(Ljava/lang/Class;)LI3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->e(Ljava/lang/Class;)LI3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final h0(LG3/b;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/b;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->s(LG3/b;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public i(LG3/j;)LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LI3/j;->j:La4/x;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p0}, La4/x;->a(LG3/j;LI3/i;)LG3/y;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final i0(LG3/q;Z)LI3/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/q;",
            "Z)TT;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget p2, p0, LI3/i;->a:I

    .line 4
    .line 5
    invoke-virtual {p1}, LG3/q;->a()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    or-int/2addr p1, p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget p2, p0, LI3/i;->a:I

    .line 12
    .line 13
    invoke-virtual {p1}, LG3/q;->a()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    not-int p1, p1

    .line 18
    and-int/2addr p1, p2

    .line 19
    :goto_0
    iget p2, p0, LI3/i;->a:I

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-virtual {p0, p1}, LI3/j;->d0(I)LI3/j;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public j(Ljava/lang/Class;)LG3/y;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/y;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->g:LG3/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LI3/j;->j:La4/x;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p0}, La4/x;->b(Ljava/lang/Class;LI3/i;)LG3/y;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final j0(LG3/z;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/z;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->y(LG3/z;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final k()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->h:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract k0(LI3/e;)LI3/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/e;",
            ")TT;"
        }
    .end annotation
.end method

.method public final l0(LI3/g;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/g;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->w(LI3/g;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final m()LI3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->i:LI3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m0(LO3/t;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/t;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->u(LO3/t;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public abstract n0(LS3/d;)LI3/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/d;",
            ")TT;"
        }
    .end annotation
.end method

.method public final o0(LS3/g;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/g<",
            "*>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->A(LS3/g;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final p(Ljava/lang/Class;)LI3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LI3/c;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->e(Ljava/lang/Class;)LI3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, LI3/j;->l:LI3/c;

    .line 10
    .line 11
    :cond_0
    return-object p1
.end method

.method public final q0(LZ3/n;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ3/n;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->z(LZ3/n;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final r(Ljava/lang/Class;Ljava/lang/Class;)Lv3/u$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LI3/j;->p(Ljava/lang/Class;)LI3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, LI3/c;->e()Lv3/u$b;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1}, LI3/j;->z(Ljava/lang/Class;)Lv3/u$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    return-object p2

    .line 16
    :cond_0
    invoke-virtual {p1, p2}, Lv3/u$b;->n(Lv3/u$b;)Lv3/u$b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final r0(Lcom/fasterxml/jackson/core/a;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/a;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->p(Lcom/fasterxml/jackson/core/a;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public s0(Ljava/text/DateFormat;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/text/DateFormat;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->v(Ljava/text/DateFormat;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public t()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/d;->h()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u(Ljava/lang/Class;)Ljava/lang/Boolean;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->e(Ljava/lang/Class;)LI3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, LI3/c;->g()Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object p1, p0, LI3/j;->k:LI3/d;

    .line 17
    .line 18
    invoke-virtual {p1}, LI3/d;->h()Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final u0(Ljava/util/Locale;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Locale;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->q(Ljava/util/Locale;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final v(Ljava/lang/Class;)Lv3/n$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->c(Ljava/lang/Class;)Lv3/n$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final v0(Ljava/util/TimeZone;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/TimeZone;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->r(Ljava/util/TimeZone;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final w(Ljava/lang/Class;)Lv3/s$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/s$a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/d;->e(Ljava/lang/Class;)LI3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, LI3/c;->c()Lv3/s$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public final varargs w0([LG3/q;)LI3/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LG3/q;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget v0, p0, LI3/i;->a:I

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 6
    .line 7
    aget-object v3, p1, v2

    .line 8
    .line 9
    invoke-virtual {v3}, LG3/q;->a()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    or-int/2addr v0, v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget p1, p0, LI3/i;->a:I

    .line 18
    .line 19
    if-ne v0, p1, :cond_1

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_1
    invoke-virtual {p0, v0}, LI3/j;->d0(I)LI3/j;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final x(Ljava/lang/Class;LO3/b;)Lv3/s$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LO3/b;",
            ")",
            "Lv3/s$a;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/i;->l()LG3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {v0, p2}, LG3/b;->U(LO3/a;)Lv3/s$a;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, LI3/j;->w(Ljava/lang/Class;)Lv3/s$a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p2, p1}, Lv3/s$a;->s(Lv3/s$a;Lv3/s$a;)Lv3/s$a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final x0(LG3/b;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/b;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/i;->b:LI3/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/a;->t(LG3/b;)LI3/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/j;->c0(LI3/a;)LI3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final y()Lv3/u$b;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/j;->k:LI3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/d;->f()Lv3/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public y0(Ljava/lang/Object;Ljava/lang/Object;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/j;->m()LI3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, LI3/e;->d(Ljava/lang/Object;Ljava/lang/Object;)LI3/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LI3/j;->k0(LI3/e;)LI3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final z(Ljava/lang/Class;)Lv3/u$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI3/j;->p(Ljava/lang/Class;)LI3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LI3/c;->d()Lv3/u$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, LI3/j;->y()Lv3/u$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lv3/u$b;->n(Lv3/u$b;)Lv3/u$b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public z0(Ljava/util/Map;)LI3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI3/j;->m()LI3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI3/e;->e(Ljava/util/Map;)LI3/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LI3/j;->k0(LI3/e;)LI3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
