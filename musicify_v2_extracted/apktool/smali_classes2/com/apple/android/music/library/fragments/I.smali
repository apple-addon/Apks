.class public final Lcom/apple/android/music/library/fragments/I;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# instance fields
.field public final synthetic T:Lcom/apple/android/music/common/g;

.field public final synthetic U:Lcom/apple/android/music/library/fragments/LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/common/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/I;->U:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/apple/android/music/library/fragments/I;->T:Lcom/apple/android/music/common/g;

    .line 4
    .line 5
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/I;->T:Lcom/apple/android/music/common/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/g;->f(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x34

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, p3, p2, p1, v0}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object p1, LQb/a;->a:LQb/a;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {}, LQb/a;->k()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 28
    .line 29
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/I;->U:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    sget-object p2, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 47
    .line 48
    iget-object p1, p1, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 49
    .line 50
    new-instance p2, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->x0()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string p3, "LibraryCTA"

    .line 61
    .line 62
    const-string v0, "subscriptionoffers"

    .line 63
    .line 64
    invoke-direct {p2, v0, p0, p3}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/16 p0, 0xf

    .line 68
    .line 69
    invoke-interface {p1, p0, p2}, Lcom/apple/android/music/viewmodel/c;->notifyEvent(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    iget-object p0, p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
