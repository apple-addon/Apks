.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/w1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Recommendation;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/w1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of v0, p2, Lq8/Oe;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/Oe;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object p2, p1

    .line 20
    :goto_1
    if-eqz p2, :cond_8

    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    iget-object v7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 36
    .line 37
    const/4 v1, 0x5

    .line 38
    if-eq p3, v1, :cond_3

    .line 39
    .line 40
    const/4 p1, 0x6

    .line 41
    if-eq p3, p1, :cond_2

    .line 42
    .line 43
    goto :goto_5

    .line 44
    :cond_2
    invoke-virtual {v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_8

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p1, v0, p0}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    invoke-static {v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMSocialBadging$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)LXa/b;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-virtual {p3, v0}, LXa/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    if-eqz p3, :cond_4

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {p3, v0, v1}, LN8/d;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)LN8/c;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move-object p3, p1

    .line 81
    :goto_2
    if-nez p3, :cond_7

    .line 82
    .line 83
    const p3, 0x7f0a0786

    .line 84
    .line 85
    .line 86
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 87
    .line 88
    invoke-virtual {v1, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    instance-of v1, p3, Ljava/lang/Integer;

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    move-object p1, p3

    .line 97
    check-cast p1, Ljava/lang/Integer;

    .line 98
    .line 99
    :cond_5
    if-eqz p1, :cond_6

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    :goto_3
    move v2, p1

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    const/4 p1, -0x1

    .line 108
    goto :goto_3

    .line 109
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    const-string v3, "ShelfItem"

    .line 114
    .line 115
    const/16 v6, 0x60

    .line 116
    .line 117
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 118
    .line 119
    const/4 v5, 0x0

    .line 120
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    if-eqz p2, :cond_8

    .line 129
    .line 130
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p2, p1, p0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_7
    invoke-virtual {p3}, LN8/c;->a()V

    .line 143
    .line 144
    .line 145
    :cond_8
    :goto_5
    return-void
.end method
