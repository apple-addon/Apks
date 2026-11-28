.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/ExpandableListView$OnChildClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChildClick(Landroid/widget/ExpandableListView;Landroid/view/View;IIJ)Z
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a()Lcom/auraudio/music/online/sony/CouponBean;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 p5, 0x0

    .line 19
    :goto_0
    iget-object p6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 20
    .line 21
    invoke-static {p6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p6

    .line 25
    invoke-interface {p6}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result p6

    .line 29
    const/4 v0, 0x1

    .line 30
    if-ge p5, p6, :cond_2

    .line 31
    .line 32
    iget-object p6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 33
    .line 34
    invoke-static {p6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p6

    .line 38
    invoke-interface {p6, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p6

    .line 42
    check-cast p6, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 43
    .line 44
    invoke-virtual {p6}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getChildPost()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-ne v1, p4, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {p6}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 55
    .line 56
    .line 57
    move-result-object p6

    .line 58
    invoke-virtual {p6}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 59
    .line 60
    .line 61
    move-result p6

    .line 62
    if-ne v1, p6, :cond_0

    .line 63
    .line 64
    iget-object p6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 65
    .line 66
    invoke-static {p6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p6

    .line 70
    invoke-interface {p6, p5}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_0
    iget-object p5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 75
    .line 76
    const-string p6, "\u5df2\u4f7f\u7528\u5176\u4ed6\u4f18\u60e0\u52b5"

    .line 77
    .line 78
    invoke-static {p5, p6}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    const/4 p5, 0x0

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    add-int/lit8 p5, p5, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    const/4 p5, 0x1

    .line 87
    :goto_2
    if-eqz p5, :cond_4

    .line 88
    .line 89
    :goto_3
    iget-object p6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 90
    .line 91
    invoke-static {p6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p6

    .line 95
    invoke-interface {p6}, Ljava/util/List;->size()I

    .line 96
    .line 97
    .line 98
    move-result p6

    .line 99
    if-ge p2, p6, :cond_4

    .line 100
    .line 101
    iget-object p6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 102
    .line 103
    invoke-static {p6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p6

    .line 107
    invoke-interface {p6, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p6

    .line 111
    check-cast p6, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 112
    .line 113
    invoke-virtual {p6}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getCouponBean()Lcom/auraudio/music/online/sony/CouponBean;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getId()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-ne v1, v2, :cond_3

    .line 126
    .line 127
    invoke-virtual {p6}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getChildPost()I

    .line 128
    .line 129
    .line 130
    move-result p6

    .line 131
    if-eq p6, p4, :cond_3

    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 134
    .line 135
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-interface {p1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_3
    add-int/lit8 p2, p2, 0x1

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_4
    :goto_4
    if-eqz p5, :cond_5

    .line 147
    .line 148
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 149
    .line 150
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    new-instance p2, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 155
    .line 156
    iget-object p5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 157
    .line 158
    invoke-static {p5}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object p5

    .line 162
    invoke-interface {p5, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p5

    .line 166
    check-cast p5, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;

    .line 167
    .line 168
    invoke-virtual {p5}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a()Lcom/auraudio/music/online/sony/CouponBean;

    .line 169
    .line 170
    .line 171
    move-result-object p5

    .line 172
    invoke-direct {p2, p5, p4, p3}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;-><init>(Lcom/auraudio/music/online/sony/CouponBean;II)V

    .line 173
    .line 174
    .line 175
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 179
    .line 180
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p1}, Landroid/widget/BaseExpandableListAdapter;->notifyDataSetChanged()V

    .line 185
    .line 186
    .line 187
    return v0
.end method
