.class public final synthetic LT4/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LT4/C;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LT4/C;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LT4/C;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LT4/C;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->j:I

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    invoke-virtual {v0, p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->showLoader(Z)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :pswitch_0
    check-cast v0, Landroidx/paging/LivePagedList;

    .line 28
    .line 29
    invoke-static {v0}, Landroidx/paging/LivePagedList;->a(Landroidx/paging/LivePagedList;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
