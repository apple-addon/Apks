.class public final synthetic Lnh/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic a:Lnh/f;


# direct methods
.method public synthetic constructor <init>(Lnh/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lnh/e;->a:Lnh/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lnh/e;->a:Lnh/f;

    .line 2
    .line 3
    iget-object v0, p0, Lnh/f;->d:Leightbitlab/com/blurview/BlurTarget;

    .line 4
    .line 5
    iget-object v1, p0, Lnh/f;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lnh/f;->b:[I

    .line 11
    .line 12
    iget-object v1, p0, Lnh/f;->c:Leightbitlab/com/blurview/BlurView;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lnh/f;->g()V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0
.end method
