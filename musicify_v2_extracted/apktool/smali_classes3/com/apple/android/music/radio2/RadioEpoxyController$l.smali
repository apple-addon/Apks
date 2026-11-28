.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$l;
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
        "Lcom/apple/android/music/z0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Lcom/apple/android/music/radio2/RadioEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$l;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$l;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$l;->c:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/z0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_7

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    :goto_0
    instance-of p3, p2, Lq8/X8;

    .line 15
    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    check-cast p2, Lq8/X8;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object p2, p1

    .line 22
    :goto_1
    if-eqz p2, :cond_7

    .line 23
    .line 24
    const p3, 0x7f0a0786

    .line 25
    .line 26
    .line 27
    iget-object v0, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v0, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    instance-of v0, p3, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    check-cast p3, Ljava/lang/Integer;

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move-object p3, p1

    .line 41
    :goto_2
    if-eqz p3, :cond_3

    .line 42
    .line 43
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    :goto_3
    move v2, p3

    .line 48
    goto :goto_4

    .line 49
    :cond_3
    const/4 p3, -0x1

    .line 50
    goto :goto_3

    .line 51
    :goto_4
    iget-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$l;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 52
    .line 53
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$l;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    const-string v3, "PowerSwooshItem"

    .line 60
    .line 61
    const/16 v6, 0x60

    .line 62
    .line 63
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p2, LN8/c$b;->j:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 81
    .line 82
    if-eqz v2, :cond_4

    .line 83
    .line 84
    move-object p1, v0

    .line 85
    check-cast p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 86
    .line 87
    :cond_4
    if-eqz p1, :cond_5

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getTagline()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-nez p1, :cond_6

    .line 94
    .line 95
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :cond_6
    const-string v0, " "

    .line 100
    .line 101
    invoke-static {v1, v0, p1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, p2, LN8/c$b;->k:Ljava/lang/String;

    .line 106
    .line 107
    const/4 p1, 0x0

    .line 108
    iput-boolean p1, p2, LN8/c$b;->l:Z

    .line 109
    .line 110
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$l;->c:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-eqz p0, :cond_7

    .line 117
    .line 118
    invoke-virtual {p2}, LN8/c$b;->a()LN8/c;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_7
    return-void
.end method
