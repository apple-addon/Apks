.class public final synthetic Lcom/apple/android/music/common/actionsheet/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/y;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/y;->b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/y;->b:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/y;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->c(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
