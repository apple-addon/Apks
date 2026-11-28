.class public final synthetic LX8/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LX8/m;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX8/m;->d:Ljava/lang/Object;

    iput-object p2, p0, LX8/m;->e:Ljava/lang/Object;

    iput p3, p0, LX8/m;->b:I

    iput-object p4, p0, LX8/m;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lp7/a;ILcom/apple/android/music/groupings/EditorialGroupingEpoxyController;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LX8/m;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX8/m;->d:Ljava/lang/Object;

    iput p2, p0, LX8/m;->b:I

    iput-object p3, p0, LX8/m;->e:Ljava/lang/Object;

    iput-object p4, p0, LX8/m;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 10

    .line 1
    iget-object v0, p0, LX8/m;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LX8/m;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LX8/m;->e:Ljava/lang/Object;

    .line 6
    .line 7
    iget v3, p0, LX8/m;->a:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, LA/b;->b(Landroid/view/View;)Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-string v4, "KEY_RECOMMENDATION_ID"

    .line 17
    .line 18
    iget-object p0, p0, LX8/m;->c:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v3, v4, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/common/t0;

    .line 28
    .line 29
    invoke-virtual {v0, v2, p1, v1, v3}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    move-object v4, v0

    .line 34
    check-cast v4, Lp7/a;

    .line 35
    .line 36
    invoke-virtual {v4, v1}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    check-cast v2, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->access$getContext$p(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    const/4 p1, 0x0

    .line 47
    new-array v8, p1, [Landroid/util/Pair;

    .line 48
    .line 49
    const/16 v9, 0x10

    .line 50
    .line 51
    iget-object v7, p0, LX8/m;->c:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/player/L0;->x(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;[Landroid/util/Pair;I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
