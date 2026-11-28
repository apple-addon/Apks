.class public final LZ/l;
.super LK/V;
.source "MusicApp"


# instance fields
.field public p0:Ly1/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final u2(Lw1/L;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ/l;->p0:Ly1/a;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lw1/H;->q(Lw1/L;Ly1/a;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LP0/m$a;->b:LP0/e;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lw1/H;->g(Lw1/L;LP0/e;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LZ/l;->p0:Ly1/a;

    .line 12
    .line 13
    sget-object v0, Ly1/a;->Indeterminate:Ly1/a;

    .line 14
    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    new-instance v0, LP0/g;

    .line 21
    .line 22
    invoke-static {p0}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v0, p0}, LP0/g;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, Lw1/H;->j(Lw1/L;LP0/g;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LZ/k;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-direct {p0, p1, v0}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, p0}, Lw1/H;->d(Lw1/L;Loi/l;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
