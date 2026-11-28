.class public final synthetic Lcom/apple/android/music/common/actionsheet/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/actionsheet/P;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/P;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/P;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/actionsheet/P;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/P;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lcom/apple/android/music/common/S0;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/P;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 14
    .line 15
    invoke-interface {v1, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/P;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lcom/apple/android/music/common/actionsheet/M$a;

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/P;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;

    .line 26
    .line 27
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->b(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
