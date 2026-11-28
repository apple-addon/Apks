.class public final LE1/r;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Ljava/lang/Object;

.field public final c:Lx2/v;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE1/r;->a:Landroid/view/View;

    .line 5
    .line 6
    sget-object v0, Lai/m;->NONE:Lai/m;

    .line 7
    .line 8
    new-instance v1, LE1/r$a;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LE1/r$a;-><init>(LE1/r;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LE1/r;->b:Ljava/lang/Object;

    .line 18
    .line 19
    new-instance v0, Lx2/v;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LE1/r;->c:Lx2/v;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a(IIII)V
    .locals 7

    .line 1
    iget-object v0, p0, LE1/r;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 9
    .line 10
    iget-object v2, p0, LE1/r;->a:Landroid/view/View;

    .line 11
    .line 12
    move v3, p1

    .line 13
    move v4, p2

    .line 14
    move v5, p3

    .line 15
    move v6, p4

    .line 16
    invoke-virtual/range {v1 .. v6}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
