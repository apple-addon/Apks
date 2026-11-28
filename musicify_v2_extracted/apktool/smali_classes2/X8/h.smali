.class public final synthetic LX8/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Link;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/Link;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/h;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, LX8/h;->b:Lcom/apple/android/music/mediaapi/models/Link;

    .line 7
    .line 8
    iput p3, p0, LX8/h;->c:I

    .line 9
    .line 10
    iput p4, p0, LX8/h;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LX8/h;->b:Lcom/apple/android/music/mediaapi/models/Link;

    .line 4
    .line 5
    invoke-static {v2, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/Link;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/Link;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, p0, LX8/h;->c:I

    .line 10
    .line 11
    iget v2, p0, LX8/h;->d:I

    .line 12
    .line 13
    add-int/2addr v1, v2

    .line 14
    iget-object p0, p0, LX8/h;->a:Lcom/apple/android/music/common/S0;

    .line 15
    .line 16
    invoke-interface {p0, v1, p1, v0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
