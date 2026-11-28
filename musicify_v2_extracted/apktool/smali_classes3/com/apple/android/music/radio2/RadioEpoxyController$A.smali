.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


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
        "Lcom/airbnb/epoxy/b0<",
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

.field public final synthetic f:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->f:Lcom/apple/android/music/common/S0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/e1;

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
    instance-of v0, p2, Lq8/Kc;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/Kc;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object p2, p1

    .line 20
    :goto_1
    if-eqz p2, :cond_5

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/radio2/n;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->c:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->f:Lcom/apple/android/music/common/S0;

    .line 29
    .line 30
    invoke-direct {v0, v1, v3, v2, p3}, Lcom/apple/android/music/radio2/n;-><init>(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/RadioStation;I)V

    .line 31
    .line 32
    .line 33
    iget-object v4, p2, Lq8/Kc;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 34
    .line 35
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/apple/android/music/radio2/o;

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    invoke-direct {v0, v3, v2, p3, v5}, Lcom/apple/android/music/radio2/o;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    const-string v5, "EditorialHero"

    .line 54
    .line 55
    const/16 v8, 0x60

    .line 56
    .line 57
    iget-object v3, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 58
    .line 59
    const/4 v7, 0x0

    .line 60
    move v4, p3

    .line 61
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, p3, LN8/c$b;->j:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 72
    .line 73
    invoke-static {v2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const v5, 0x7f140857

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const-string v5, " "

    .line 89
    .line 90
    invoke-static {v3, v5, v1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iput-object v1, p3, LN8/c$b;->k:Ljava/lang/String;

    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;->e:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 97
    .line 98
    if-eqz p0, :cond_2

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    :cond_2
    if-eqz p1, :cond_3

    .line 105
    .line 106
    const/4 p0, 0x1

    .line 107
    goto :goto_2

    .line 108
    :cond_3
    const/4 p0, 0x0

    .line 109
    :goto_2
    iput-boolean p0, p3, LN8/c$b;->l:Z

    .line 110
    .line 111
    invoke-virtual {v2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_4

    .line 116
    .line 117
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    invoke-virtual {p0, p1, p3}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    iget-object p1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 133
    .line 134
    const p2, 0x7f0a0786

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_5
    return-void
.end method
