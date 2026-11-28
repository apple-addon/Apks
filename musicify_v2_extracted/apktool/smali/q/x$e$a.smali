.class public final Lq/x$e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq/x$e;-><init>(Lq/x;Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq/x$e;


# direct methods
.method public constructor <init>(Lq/x$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq/x$e$a;->a:Lq/x$e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lq/x$e$a;->a:Lq/x$e;

    .line 2
    .line 3
    iget-object p1, p0, Lq/x$e;->g0:Lq/x;

    .line 4
    .line 5
    invoke-virtual {p1, p3}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lq/x$e;->g0:Lq/x;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getOnItemClickListener()Landroid/widget/AdapterView$OnItemClickListener;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    iget-object p4, p0, Lq/x$e;->d0:Lq/x$d;

    .line 17
    .line 18
    invoke-virtual {p4, p3}, Lq/x$d;->getItemId(I)J

    .line 19
    .line 20
    .line 21
    move-result-wide p4

    .line 22
    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/widget/AdapterView;->performItemClick(Landroid/view/View;IJ)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lq/K;->dismiss()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
