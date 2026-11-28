.class public final Lcom/apple/android/music/common/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO4/w$b;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/common/MainContentActivity;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/k0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/k0;->b:Lcom/apple/android/music/common/MainContentActivity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LO4/w;LO4/G;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string p3, "controller"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "destination"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p0}, LO4/w;->h(LO4/w$b;)V

    .line 12
    .line 13
    .line 14
    instance-of p1, p2, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    check-cast p2, Landroidx/navigation/fragment/FragmentNavigator$a;

    .line 19
    .line 20
    invoke-virtual {p2}, Landroidx/navigation/fragment/FragmentNavigator$a;->u()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Lcom/apple/android/music/common/k0;->a:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    const-string p3, "search"

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    const-string p2, "SearchActivityBaseFragment"

    .line 37
    .line 38
    const/4 p3, 0x0

    .line 39
    invoke-static {p1, p2, p3}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    const-string p2, "Search2ResultsPagerFragment"

    .line 46
    .line 47
    invoke-static {p1, p2, p3}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    :cond_0
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 54
    .line 55
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 56
    .line 57
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->BACK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 58
    .line 59
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->BACK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getActionDetail()Ljava/util/HashMap;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    iget-object v0, p0, Lcom/apple/android/music/common/k0;->b:Lcom/apple/android/music/common/MainContentActivity;

    .line 66
    .line 67
    const-string v3, "search"

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    const/4 v5, 0x0

    .line 71
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    return-void
.end method
