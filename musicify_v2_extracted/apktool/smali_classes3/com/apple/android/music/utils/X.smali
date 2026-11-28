.class public final synthetic Lcom/apple/android/music/utils/X;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static bridge synthetic a(Landroid/os/Bundle;)[Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "entries"

    .line 2
    .line 3
    const-class v1, LSa/Q;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;Ljava/lang/Class;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
