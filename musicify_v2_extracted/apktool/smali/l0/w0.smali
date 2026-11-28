.class public final Ll0/w0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lp1/Q0;
.implements Lo1/h;
.implements Lo1/t;


# instance fields
.field public L:Ll0/A0;

.field public M:Lb0/U0;

.field public Q:Lp0/p0;

.field public final T:Lz0/C0;


# direct methods
.method public constructor <init>(Ll0/A0;Lb0/U0;Lp0/p0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/w0;->L:Ll0/A0;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/w0;->M:Lb0/U0;

    .line 7
    .line 8
    iput-object p3, p0, Ll0/w0;->Q:Lp0/p0;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Ll0/w0;->T:Lz0/C0;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final j2()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll0/w0;->L:Ll0/A0;

    .line 2
    .line 3
    iget-object v1, v0, Ll0/A0;->a:Ll0/w0;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v1, "Expected textInputModifierNode to be null"

    .line 9
    .line 10
    invoke-static {v1}, LR/d;->c(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    iput-object p0, v0, Ll0/A0;->a:Ll0/w0;

    .line 14
    .line 15
    return-void
.end method

.method public final k2()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/w0;->L:Ll0/A0;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ll0/A0;->j(Ll0/w0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/w0;->T:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r2()Lp1/a1;
    .locals 1

    .line 1
    sget-object v0, Lp1/o0;->p:Lz0/E1;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lp1/a1;

    .line 8
    .line 9
    return-object p0
.end method
