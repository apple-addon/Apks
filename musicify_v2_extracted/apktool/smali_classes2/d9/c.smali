.class public final Ld9/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:LZ6/d$b;

.field public final synthetic b:Ld9/d;


# direct methods
.method public constructor <init>(Ld9/d;LZ6/d$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld9/c;->b:Ld9/d;

    .line 5
    .line 6
    iput-object p2, p0, Ld9/c;->a:LZ6/d$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Ld9/c;->b:Ld9/d;

    .line 8
    .line 9
    iget-object p1, p1, Ld9/d;->t:Ld9/h;

    .line 10
    .line 11
    iget-object p0, p0, Ld9/c;->a:LZ6/d$b;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Ld9/h;->L0(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method
