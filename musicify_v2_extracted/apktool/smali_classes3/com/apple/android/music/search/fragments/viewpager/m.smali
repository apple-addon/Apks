.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/search/fragments/viewpager/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/m;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/m;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 9
    .line 10
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->e(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/m;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-boolean p2, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->h:Z

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->section:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 30
    .line 31
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTIVATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 32
    .line 33
    const-string v2, "searchField"

    .line 34
    .line 35
    invoke-static {p1, p2, v1, v2, v0}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    iput-boolean p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->h:Z

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move-object p1, v0

    .line 52
    :goto_0
    if-eqz p1, :cond_4

    .line 53
    .line 54
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 55
    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    :cond_3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_5

    .line 71
    .line 72
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->w1()V

    .line 79
    .line 80
    .line 81
    :cond_5
    :goto_1
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
