.class public final Lcom/apple/android/music/browse/d$a;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/browse/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# virtual methods
.method public final x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 7

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "135"

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "with"

    .line 28
    .line 29
    const-string v2, "cityCharts"

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_0
    move-object v5, v0

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const v3, 0x7f0a009c

    .line 49
    .line 50
    .line 51
    move-object v1, p0

    .line 52
    move-object v6, p1

    .line 53
    move-object v4, p2

    .line 54
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    instance-of p1, v4, Lcom/apple/android/music/model/PageModule;

    .line 59
    .line 60
    iget-object v2, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    move-object p2, v4

    .line 65
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getSectionName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string p1, "sectionName"

    .line 72
    .line 73
    invoke-virtual {v2, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    invoke-static {v6}, LHj/d;->b(Landroid/view/View;)LO4/w;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v4, 0x0

    .line 81
    const/16 v5, 0xc

    .line 82
    .line 83
    const v1, 0x7f0a009c

    .line 84
    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 88
    .line 89
    .line 90
    return-void
.end method
