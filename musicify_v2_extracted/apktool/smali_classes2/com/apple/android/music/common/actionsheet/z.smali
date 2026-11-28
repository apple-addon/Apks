.class public final synthetic Lcom/apple/android/music/common/actionsheet/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/R0$a;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/R0$a;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/apple/android/music/common/actionsheet/z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/z;->b:Lcom/apple/android/music/common/R0$a;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/z;->c:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/actionsheet/z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/z;->b:Lcom/apple/android/music/common/R0$a;

    .line 10
    .line 11
    check-cast v0, Lcom/apple/android/music/common/t0;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/z;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 16
    .line 17
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/common/t0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/z;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/z;->b:Lcom/apple/android/music/common/R0$a;

    .line 26
    .line 27
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 28
    .line 29
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->a(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V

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
