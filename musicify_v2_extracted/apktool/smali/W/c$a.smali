.class public final LW/c$a;
.super LO0/i$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public L:Lx1/f$a;

.field public final synthetic M:LW/c;


# direct methods
.method public constructor <init>(LW/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LW/c$a;->M:LW/c;

    .line 2
    .line 3
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final j2()V
    .locals 1

    .line 1
    iget-object v0, p0, LW/c$a;->M:LW/c;

    .line 2
    .line 3
    iput-object p0, v0, LW/c;->a:LW/c$a;

    .line 4
    .line 5
    iget-object v0, v0, LW/c;->b:LNj/s;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LW/c$a;->r2()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final k2()V
    .locals 3

    .line 1
    iget-object v0, p0, LW/c$a;->M:LW/c;

    .line 2
    .line 3
    iget-object v1, v0, LW/c;->a:LW/c$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v1, p0, :cond_0

    .line 7
    .line 8
    iput-object v2, v0, LW/c;->a:LW/c$a;

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LW/c$a;->L:Lx1/f$a;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Lx1/f$a;->b()V

    .line 15
    .line 16
    .line 17
    :cond_1
    iput-object v2, p0, LW/c$a;->L:Lx1/f$a;

    .line 18
    .line 19
    return-void
.end method

.method public final r2()V
    .locals 5

    .line 1
    new-instance v0, LK/I;

    .line 2
    .line 3
    iget-object v1, p0, LW/c$a;->M:LW/c;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, p0, v2, v1}, LK/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, v1, Lo1/E;->b:I

    .line 14
    .line 15
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v3, v1, Lx1/d;->b:Lx1/f;

    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    new-instance v4, Lx1/f$a;

    .line 29
    .line 30
    invoke-direct {v4, v3, v2, p0, v0}, Lx1/f$a;-><init>(Lx1/f;ILW/c$a;LK/I;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v3, Lx1/f;->a:LF/B;

    .line 34
    .line 35
    invoke-virtual {v0, v2}, LF/k;->b(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0, v2, v4}, LF/B;->i(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object v3, v4

    .line 45
    :cond_0
    check-cast v3, Lx1/f$a;

    .line 46
    .line 47
    if-eq v3, v4, :cond_2

    .line 48
    .line 49
    :goto_0
    iget-object v0, v3, Lx1/f$a;->d:Lx1/f$a;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    move-object v3, v0

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iput-object v4, v3, Lx1/f$a;->d:Lx1/f$a;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 58
    .line 59
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-boolean v0, v0, Lo1/E;->h:Z

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget-object v0, v1, Lx1/d;->a:Lx1/a;

    .line 69
    .line 70
    invoke-virtual {v0, v2, v3}, Lx1/a;->c(IZ)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iput-boolean v3, v1, Lx1/d;->d:Z

    .line 74
    .line 75
    invoke-virtual {v1}, Lx1/d;->i()V

    .line 76
    .line 77
    .line 78
    iput-object v4, p0, LW/c$a;->L:Lx1/f$a;

    .line 79
    .line 80
    return-void
.end method
