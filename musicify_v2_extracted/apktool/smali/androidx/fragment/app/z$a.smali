.class public final Landroidx/fragment/app/z$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/z;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/O;

.field public final synthetic b:Landroidx/fragment/app/z;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/z;Landroidx/fragment/app/O;)V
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
    iput-object p1, p0, Landroidx/fragment/app/z$a;->b:Landroidx/fragment/app/z;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/z$a;->a:Landroidx/fragment/app/O;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/fragment/app/z$a;->a:Landroidx/fragment/app/O;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/O;->i()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Landroidx/fragment/app/O;->c:Landroidx/fragment/app/o;

    .line 7
    .line 8
    iget-object p1, p1, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroid/view/ViewGroup;

    .line 15
    .line 16
    iget-object p0, p0, Landroidx/fragment/app/z$a;->b:Landroidx/fragment/app/z;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/fragment/app/z;->a:Landroidx/fragment/app/G;

    .line 19
    .line 20
    invoke-static {p1, p0}, Landroidx/fragment/app/d0;->f(Landroid/view/ViewGroup;Landroidx/fragment/app/G;)Landroidx/fragment/app/d0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/d0;->e()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method
