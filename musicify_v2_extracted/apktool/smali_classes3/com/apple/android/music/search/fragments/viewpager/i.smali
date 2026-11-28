.class public final Lcom/apple/android/music/search/fragments/viewpager/i;
.super Landroid/text/style/ClickableSpan;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/i;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    const-string v0, "widget"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/i;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 9
    .line 10
    iget-object p1, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 11
    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    iget-object p1, p1, Lcom/apple/android/music/search/SearchViewModel;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 15
    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->link:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 35
    .line 36
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 37
    .line 38
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 43
    .line 44
    const/4 v10, 0x0

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getUrl()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    move-object v5, v0

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-object v5, v10

    .line 54
    :goto_0
    const/4 v8, 0x0

    .line 55
    const-string v9, "searchQueryContext"

    .line 56
    .line 57
    const-string v4, "Source"

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Lu/a$d;

    .line 65
    .line 66
    invoke-direct {v0}, Lu/a$d;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Lu/a$d;->a()Lu/a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 82
    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getUrl()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    :cond_1
    invoke-static {v10}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {v0, p0, p1}, Lu/a;->a(Landroid/content/Context;Landroid/net/Uri;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    return-void
.end method

.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    .line 1
    const-string v0, "ds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/text/style/ClickableSpan;->updateDrawState(Landroid/text/TextPaint;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    invoke-virtual {p1, p0}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
