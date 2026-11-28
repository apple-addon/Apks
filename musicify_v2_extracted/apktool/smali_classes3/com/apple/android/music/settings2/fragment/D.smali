.class public final synthetic Lcom/apple/android/music/settings2/fragment/D;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;

    .line 4
    .line 5
    sget v0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->b:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lb9/m;

    .line 12
    .line 13
    const/4 v2, 0x6

    .line 14
    invoke-direct {v1, p0, v2}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->revokeSelectedApps(Loi/l;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
