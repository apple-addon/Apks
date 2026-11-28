.class public final synthetic Lcom/apple/android/music/common/views/I;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static bridge synthetic a(Lcom/apple/android/music/common/views/CustomTextView;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getLineBreakStyle()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static bridge synthetic b(Landroid/os/PowerManager;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/os/PowerManager;->isDeviceLightIdleMode()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
