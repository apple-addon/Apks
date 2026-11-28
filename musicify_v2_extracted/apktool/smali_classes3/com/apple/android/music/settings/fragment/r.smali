.class public final Lcom/apple/android/music/settings/fragment/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/preference/Preference$d;


# instance fields
.field public final synthetic a:Landroidx/preference/Preference;

.field public final synthetic b:Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;Landroidx/preference/Preference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/r;->b:Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/r;->a:Landroidx/preference/Preference;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/preference/Preference;)Z
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/r;->b:Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/r;->a:Landroidx/preference/Preference;

    .line 8
    .line 9
    iput-object p0, p1, Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;->k:Landroidx/preference/Preference;

    .line 10
    .line 11
    const-string p0, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 12
    .line 13
    invoke-static {v0, p0}, Ll2/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    filled-new-array {p0}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/16 v0, 0x23

    .line 24
    .line 25
    invoke-virtual {p1, p0, v0}, Landroidx/fragment/app/o;->requestPermissions([Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;->k:Landroidx/preference/Preference;

    .line 30
    .line 31
    invoke-static {v0, p0}, Lcom/apple/android/music/settings/fragment/UserDebugSettingsFragment;->e1(Landroidx/fragment/app/t;Landroidx/preference/Preference;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method
