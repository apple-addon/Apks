.class public final synthetic Lcom/apple/android/music/common/activity/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/l;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    sget p1, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/activity/l;->a:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->G0(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
