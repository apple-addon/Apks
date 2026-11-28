.class public final Lcom/apple/android/music/radio2/RadioEpoxyController$D;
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

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic e:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->e:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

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
    new-instance v0, Lcom/apple/android/music/radio2/p;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->a:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->e:Lcom/apple/android/music/common/S0;

    .line 27
    .line 28
    invoke-direct {v0, v2, v1, p3}, Lcom/apple/android/music/radio2/p;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/RadioStation;I)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p2, Lq8/Kc;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Lcom/apple/android/music/radio2/q;

    .line 37
    .line 38
    invoke-direct {v0, v2, v1, p3}, Lcom/apple/android/music/radio2/q;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/RadioStation;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->b:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    const-string v4, "EditorialHero"

    .line 51
    .line 52
    const/16 v7, 0x60

    .line 53
    .line 54
    iget-object v2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    move v3, p3

    .line 58
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    move-object v2, p1

    .line 76
    :goto_2
    iput-object v2, p3, LN8/c$b;->j:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :cond_3
    iput-object p1, p3, LN8/c$b;->k:Ljava/lang/String;

    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;->d:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getImpressionLogger()LN8/d;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p0, p1, p3}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    iget-object p1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 114
    .line 115
    const p2, 0x7f0a0786

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_5
    return-void
.end method
