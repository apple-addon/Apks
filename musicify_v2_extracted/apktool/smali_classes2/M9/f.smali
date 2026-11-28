.class public final LM9/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/H;

.field public final synthetic b:Lcom/apple/android/music/common/MainContentActivity;

.field public final synthetic c:LM9/h;


# direct methods
.method public constructor <init>(LM9/h;Landroidx/fragment/app/H;Lcom/apple/android/music/common/MainContentActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM9/f;->c:LM9/h;

    .line 5
    .line 6
    iput-object p2, p0, LM9/f;->a:Landroidx/fragment/app/H;

    .line 7
    .line 8
    iput-object p3, p0, LM9/f;->b:Lcom/apple/android/music/common/MainContentActivity;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MenuItem;)Z
    .locals 10

    .line 1
    iget-object v0, p0, LM9/f;->a:Landroidx/fragment/app/H;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v2, p0, LM9/f;->c:LM9/h;

    .line 15
    .line 16
    sget-object v3, LM9/h;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v6, v1

    .line 27
    check-cast v6, Ljava/lang/String;

    .line 28
    .line 29
    iget-object v1, v2, LM9/h;->a:Ljava/lang/String;

    .line 30
    .line 31
    if-eq v1, v6, :cond_1

    .line 32
    .line 33
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 34
    .line 35
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->tab:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 36
    .line 37
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 38
    .line 39
    iget-object v3, p0, LM9/f;->b:Lcom/apple/android/music/common/MainContentActivity;

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    const/4 v9, 0x0

    .line 44
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-virtual {v2, v0, p0}, LM9/h;->b(Landroidx/fragment/app/H;I)V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x1

    .line 55
    return p0

    .line 56
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method
