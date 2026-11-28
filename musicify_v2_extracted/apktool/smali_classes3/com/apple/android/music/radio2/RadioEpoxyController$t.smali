.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildGalileoRadioStations(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/C0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/RadioStation;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/EditorialElement;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$t;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$t;->b:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$t;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/C0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_5

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$t;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMSocialBadging$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)LXa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$t;->b:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 14
    .line 15
    invoke-virtual {p3, v0}, LXa/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 16
    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object p2, p3

    .line 25
    :goto_0
    instance-of v1, p2, Lq8/ia;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    check-cast p2, Lq8/ia;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object p2, p3

    .line 33
    :goto_1
    if-eqz p2, :cond_5

    .line 34
    .line 35
    const v1, 0x7f0a0786

    .line 36
    .line 37
    .line 38
    iget-object v2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    instance-of v2, v1, Ljava/lang/Integer;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    move-object p3, v1

    .line 49
    check-cast p3, Ljava/lang/Integer;

    .line 50
    .line 51
    :cond_2
    if-eqz p3, :cond_3

    .line 52
    .line 53
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    :goto_2
    move v2, p3

    .line 58
    goto :goto_3

    .line 59
    :cond_3
    const/4 p3, -0x1

    .line 60
    goto :goto_2

    .line 61
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$t;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const-string v3, "PowerSwooshItem"

    .line 68
    .line 69
    const/16 v6, 0x60

    .line 70
    .line 71
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    iput-object p3, p2, LN8/c$b;->j:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getTagline()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getSubtitle()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :cond_4
    const-string v0, " "

    .line 99
    .line 100
    invoke-static {p3, v0, v1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    iput-object p3, p2, LN8/c$b;->k:Ljava/lang/String;

    .line 105
    .line 106
    const/4 p3, 0x0

    .line 107
    iput-boolean p3, p2, LN8/c$b;->l:Z

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-eqz p1, :cond_5

    .line 114
    .line 115
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {p1, p2, p0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_5
    return-void
.end method
