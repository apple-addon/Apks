.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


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
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/w1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Integer;

.field public b:Ljava/lang/Integer;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic e:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic f:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lcom/apple/android/music/common/S0;

.field public final synthetic h:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/S0;Landroidx/lifecycle/K;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Lcom/apple/android/music/listennow/ListenNowEpoxyController;",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/common/S0;",
            "Landroidx/lifecycle/K<",
            "[",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->d:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->e:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->f:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->g:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->h:Landroidx/lifecycle/K;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Lq8/Oe;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lq8/Oe;->j0:Ljava/lang/String;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :cond_0
    const/16 v0, 0x8

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    iget-object p1, p1, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->a:Ljava/lang/Integer;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->b:Ljava/lang/Integer;

    .line 35
    .line 36
    return-void
.end method

.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 10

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
    if-eqz p2, :cond_4

    .line 21
    .line 22
    new-instance v0, LC3/B;

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    invoke-direct {v0, p0, v1, p2}, LC3/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p2, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/listennow/C;

    .line 34
    .line 35
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/listennow/C;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;Lq8/Oe;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p2, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    iget-object v0, p2, Lq8/Oe;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->e:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 50
    .line 51
    invoke-static {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const v4, 0x7f0b000e

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getInteger(I)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    iput v3, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lcom/apple/android/music/listennow/D;

    .line 72
    .line 73
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    iget-object v4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->g:Lcom/apple/android/music/common/S0;

    .line 76
    .line 77
    const/4 v5, 0x0

    .line 78
    invoke-direct {v1, v4, v3, p3, v5}, Lcom/apple/android/music/listennow/D;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Lcom/apple/android/music/listennow/E;

    .line 85
    .line 86
    invoke-direct {v1, v4, v3, p3}, Lcom/apple/android/music/listennow/E;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->d:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    const-string v6, "ShelfItem"

    .line 99
    .line 100
    const/16 v9, 0x60

    .line 101
    .line 102
    iget-object v4, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 103
    .line 104
    const/4 v8, 0x0

    .line 105
    move v5, p3

    .line 106
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-eqz v1, :cond_2

    .line 115
    .line 116
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v1, p3, v0}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_2
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    iget-object v0, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 132
    .line 133
    const v1, 0x7f0a0786

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v1, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 140
    .line 141
    .line 142
    move-result-object p3

    .line 143
    if-eqz p3, :cond_4

    .line 144
    .line 145
    iget-object v6, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->f:Landroidx/lifecycle/MutableLiveData;

    .line 146
    .line 147
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p3

    .line 151
    if-nez p3, :cond_4

    .line 152
    .line 153
    invoke-static {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/C;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    invoke-virtual {p2, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/C;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    if-eqz p2, :cond_3

    .line 165
    .line 166
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;->h:Landroidx/lifecycle/K;

    .line 167
    .line 168
    if-eqz p0, :cond_3

    .line 169
    .line 170
    invoke-virtual {v6, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 171
    .line 172
    .line 173
    :cond_3
    const/4 p0, 0x0

    .line 174
    invoke-virtual {v3, p1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    if-eqz v5, :cond_4

    .line 179
    .line 180
    new-instance v4, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 181
    .line 182
    const/4 v7, 0x0

    .line 183
    const/4 v8, 0x4

    .line 184
    const/4 v9, 0x0

    .line 185
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 186
    .line 187
    .line 188
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 189
    .line 190
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 191
    .line 192
    .line 193
    :cond_4
    return-void
.end method
