.class public final synthetic LX8/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/common/S0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V
    .locals 0

    .line 1
    iput p5, p0, LX8/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX8/f;->e:Lcom/apple/android/music/common/S0;

    .line 4
    .line 5
    iput-object p2, p0, LX8/f;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput p3, p0, LX8/f;->c:I

    .line 8
    .line 9
    iput-object p4, p0, LX8/f;->d:Ljava/lang/String;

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
    iget-object v0, p0, LX8/f;->e:Lcom/apple/android/music/common/S0;

    .line 2
    .line 3
    iget v1, p0, LX8/f;->c:I

    .line 4
    .line 5
    iget-object v2, p0, LX8/f;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iget-object v3, p0, LX8/f;->d:Ljava/lang/String;

    .line 8
    .line 9
    const-string v4, "KEY_RECOMMENDATION_ID"

    .line 10
    .line 11
    iget p0, p0, LX8/f;->a:I

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, LA/b;->b(Landroid/view/View;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/common/t0;

    .line 26
    .line 27
    invoke-virtual {v0, v2, p1, v1, p0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_0
    invoke-static {p1}, LA/b;->b(Landroid/view/View;)Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    invoke-interface {v0, v2, p1, v1, p0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
