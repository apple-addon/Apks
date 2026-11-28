.class public final Lׅ/s7;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;


# instance fields
.field public final synthetic B:Lׅ/t7;

.field public final synthetic В:Lׅ/n7;


# direct methods
.method public constructor <init>(Lׅ/t7;Lׅ/n7;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/s7;->B:Lׅ/t7;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/s7;->В:Lׅ/n7;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onDismiss()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/s7;->B:Lׅ/t7;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/t7;->l:Landroidx/appcompat/widget/B;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/s7;->В:Lׅ/n7;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
