.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/RadioEpoxyController;->buildLegacyRadioHeroList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/e1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/RadioStation;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/StationEvent;

.field public final synthetic d:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 11
    .line 12
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/e1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_6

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
    instance-of p3, p2, Lq8/Kc;

    .line 15
    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    check-cast p2, Lq8/Kc;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object p2, p1

    .line 22
    :goto_1
    if-eqz p2, :cond_6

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
    iget-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 52
    .line 53
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 58
    .line 59
    const-string v3, "EditorialHero"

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
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p2, LN8/c$b;->j:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 79
    .line 80
    invoke-static {v1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const v3, 0x7f140857

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v3, " "

    .line 96
    .line 97
    invoke-static {v2, v3, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p2, LN8/c$b;->k:Ljava/lang/String;

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 104
    .line 105
    if-eqz p0, :cond_4

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    :cond_4
    if-eqz p1, :cond_5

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
    invoke-virtual {v1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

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
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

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
