.class public final synthetic LX8/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/S0;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I

.field public final synthetic e:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p5, p0, LX8/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX8/i;->b:Lcom/apple/android/music/common/S0;

    .line 4
    .line 5
    iput-object p2, p0, LX8/i;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput p3, p0, LX8/i;->d:I

    .line 8
    .line 9
    iput-object p4, p0, LX8/i;->e:Ljava/io/Serializable;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object v0, p0, LX8/i;->b:Lcom/apple/android/music/common/S0;

    .line 2
    .line 3
    iget v1, p0, LX8/i;->d:I

    .line 4
    .line 5
    iget-object v2, p0, LX8/i;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    const-string v3, "KEY_RECOMMENDATION_ID"

    .line 8
    .line 9
    iget-object v4, p0, LX8/i;->e:Ljava/io/Serializable;

    .line 10
    .line 11
    iget p0, p0, LX8/i;->a:I

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance p0, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 19
    .line 20
    .line 21
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 22
    .line 23
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {p0, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v2, p1, v1, p0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    invoke-static {p1}, LA/b;->b(Landroid/view/View;)Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast v4, Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p0, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    invoke-interface {v0, v2, p1, v1, p0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
