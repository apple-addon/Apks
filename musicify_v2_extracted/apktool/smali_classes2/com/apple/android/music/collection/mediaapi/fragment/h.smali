.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h;->a:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    sget v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h;->a:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v2, Lk7/f;->a:Ljava/lang/String;

    .line 20
    .line 21
    const-string v3, "id"

    .line 22
    .line 23
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v3, "locationType"

    .line 27
    .line 28
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->bubbleTip:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 29
    .line 30
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    const-string v3, "name"

    .line 34
    .line 35
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0}, Lcom/apple/android/music/metrics/b;->x(Landroid/content/Context;Ljava/util/List;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    const/16 v0, 0x8

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lja/c;->i()V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, LN8/d;->l(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    const-string p0, "classicalPrestoTooltipViewLayout"

    .line 63
    .line 64
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 p0, 0x0

    .line 68
    throw p0
.end method
