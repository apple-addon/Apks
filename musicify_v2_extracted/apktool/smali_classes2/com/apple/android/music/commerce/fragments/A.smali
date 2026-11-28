.class public final synthetic Lcom/apple/android/music/commerce/fragments/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/commerce/fragments/A;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/A;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/A;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/commerce/fragments/A;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Landroidx/paging/T;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->j:I

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;

    .line 13
    .line 14
    iget-object p0, v0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 15
    .line 16
    check-cast p0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->submitList(Landroidx/paging/T;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iput-object p1, v0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->g:Landroidx/paging/T;

    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    invoke-virtual {v0, p0, p0}, Lcom/apple/android/music/commerce/fragments/p;->j1(ZZ)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
