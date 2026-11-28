.class public final Lq/w;
.super Lq/I;
.source "MusicApp"


# instance fields
.field public final synthetic k:Lq/x$e;

.field public final synthetic l:Lq/x;


# direct methods
.method public constructor <init>(Lq/x;Lq/x;Lq/x$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/w;->l:Lq/x;

    .line 2
    .line 3
    iput-object p3, p0, Lq/w;->k:Lq/x$e;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lq/I;-><init>(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()Lp/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/w;->k:Lq/x$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lq/w;->l:Lq/x;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq/x;->getInternalPopup()Lq/x$g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lq/x$g;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getTextDirection()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getTextAlignment()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object p0, p0, Lq/x;->f:Lq/x$g;

    .line 22
    .line 23
    invoke-interface {p0, v0, v1}, Lq/x$g;->k(II)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method
