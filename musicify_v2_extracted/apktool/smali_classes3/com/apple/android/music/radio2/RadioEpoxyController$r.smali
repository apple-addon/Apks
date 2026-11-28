.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$r;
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

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/StationEvent;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->b:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->d:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 11
    .line 12
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/C0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_6

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->a:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMSocialBadging$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)LXa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->b:Lcom/apple/android/music/mediaapi/models/RadioStation;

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
    if-eqz p2, :cond_6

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
    check-cast v1, Ljava/lang/Integer;

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-object v1, p3

    .line 52
    :goto_2
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    :goto_3
    move v2, v1

    .line 59
    goto :goto_4

    .line 60
    :cond_3
    const/4 v1, -0x1

    .line 61
    goto :goto_3

    .line 62
    :goto_4
    iget-object v7, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 63
    .line 64
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    const-string v3, "PowerSwooshItem"

    .line 69
    .line 70
    const/16 v6, 0x60

    .line 71
    .line 72
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p2, LN8/c$b;->j:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->d:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v2, " "

    .line 96
    .line 97
    invoke-static {v1, v2, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p2, LN8/c$b;->k:Ljava/lang/String;

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 104
    .line 105
    if-eqz p0, :cond_4

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    :cond_4
    if-eqz p3, :cond_5

    .line 112
    .line 113
    const/4 p0, 0x1

    .line 114
    goto :goto_5

    .line 115
    :cond_5
    const/4 p0, 0x0

    .line 116
    :goto_5
    iput-boolean p0, p2, LN8/c$b;->l:Z

    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-eqz p0, :cond_6

    .line 123
    .line 124
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_6
    return-void
.end method
