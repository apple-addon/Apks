.class public final Lq/K$d;
.super Landroid/database/DataSetObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lq/K;


# direct methods
.method public constructor <init>(Lq/K;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/K$d;->a:Lq/K;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lq/K$d;->a:Lq/K;

    .line 2
    .line 3
    iget-object v0, p0, Lq/K;->b0:Lq/q;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lq/K;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onInvalidated()V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/K$d;->a:Lq/K;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq/K;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
