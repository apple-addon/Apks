.class public final synthetic Lcom/apple/android/music/common/views/h0;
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
    iput p2, p0, Lcom/apple/android/music/common/views/h0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/views/h0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/views/h0;->c:Ljava/lang/Object;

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
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/common/views/h0;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/common/views/h0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/common/views/h0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 12
    .line 13
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-static {v2, v1, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->d(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    sget p0, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->x:I

    .line 20
    .line 21
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    check-cast v2, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;

    .line 25
    .line 26
    iget-boolean p0, v2, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->l:Z

    .line 27
    .line 28
    if-nez p0, :cond_0

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    iget-boolean p0, v2, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->h:Z

    .line 32
    .line 33
    if-nez p0, :cond_3

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v3, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 40
    .line 41
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast p0, Landroid/view/ViewGroup;

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/4 v4, 0x0

    .line 51
    move v5, v4

    .line 52
    :goto_0
    if-ge v5, v3, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    if-eqz v6, :cond_2

    .line 59
    .line 60
    instance-of v7, v6, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;

    .line 61
    .line 62
    if-eqz v7, :cond_2

    .line 63
    .line 64
    if-ne p1, v6, :cond_1

    .line 65
    .line 66
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->setChecked(Z)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    check-cast v6, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;

    .line 71
    .line 72
    invoke-virtual {v6, v4}, Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;->setChecked(Z)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_1
    add-int/2addr v5, v0

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    :goto_2
    check-cast v1, Landroid/view/View$OnClickListener;

    .line 78
    .line 79
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v1, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
