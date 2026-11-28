.class public final Lmc/J$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/J;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lmc/J;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;Lmc/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lmc/J$d;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lmc/J$d;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lmc/J$d;->c:Lmc/J;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v4, p3

    .line 10
    check-cast v4, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    and-int/lit8 p4, p3, 0x6

    .line 19
    .line 20
    if-nez p4, :cond_1

    .line 21
    .line 22
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    :goto_0
    or-int/2addr p1, p3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move p1, p3

    .line 34
    :goto_1
    and-int/lit8 p3, p3, 0x30

    .line 35
    .line 36
    if-nez p3, :cond_3

    .line 37
    .line 38
    invoke-interface {v4, p2}, Lz0/n;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    const/16 p3, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 p3, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr p1, p3

    .line 50
    :cond_3
    and-int/lit16 p3, p1, 0x93

    .line 51
    .line 52
    const/16 p4, 0x92

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    const/4 v6, 0x0

    .line 56
    if-eq p3, p4, :cond_4

    .line 57
    .line 58
    move p3, v0

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    move p3, v6

    .line 61
    :goto_3
    and-int/2addr p1, v0

    .line 62
    invoke-interface {v4, p1, p3}, Lz0/n;->s(IZ)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_a

    .line 67
    .line 68
    iget-object p1, p0, Lmc/J$d;->a:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, LSa/Q;

    .line 75
    .line 76
    const p3, 0x4321d0f6

    .line 77
    .line 78
    .line 79
    invoke-interface {v4, p3}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    iget-object p3, p0, Lmc/J$d;->b:Ljava/util/List;

    .line 83
    .line 84
    invoke-static {p3}, Lbi/o;->s(Ljava/util/List;)I

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    if-ne p2, p3, :cond_5

    .line 89
    .line 90
    move p3, v0

    .line 91
    goto :goto_4

    .line 92
    :cond_5
    move p3, v6

    .line 93
    :goto_4
    iget-object v2, p1, LSa/Q;->b:Ljava/lang/String;

    .line 94
    .line 95
    iget-object p0, p0, Lmc/J$d;->c:Lmc/J;

    .line 96
    .line 97
    iget-object p4, p0, Lmc/J;->a:Landroidx/lifecycle/d0;

    .line 98
    .line 99
    invoke-virtual {p4}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p4

    .line 103
    check-cast p4, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;

    .line 104
    .line 105
    invoke-virtual {p4}, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;->getDataSourceId()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    iget-object v1, p1, LSa/Q;->a:Ljava/io/Serializable;

    .line 110
    .line 111
    invoke-static {v1, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    const p4, 0x33b6df76

    .line 116
    .line 117
    .line 118
    invoke-interface {v4, p4}, Lz0/n;->P(I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v4, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p4

    .line 125
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    or-int/2addr p4, v1

    .line 130
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    if-nez p4, :cond_6

    .line 135
    .line 136
    sget-object p4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 137
    .line 138
    if-ne v1, p4, :cond_7

    .line 139
    .line 140
    :cond_6
    new-instance v1, Lmc/J$a;

    .line 141
    .line 142
    invoke-direct {v1, p1, p0}, Lmc/J$a;-><init>(LSa/Q;Lmc/J;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_7
    move-object v3, v1

    .line 149
    check-cast v3, Loi/a;

    .line 150
    .line 151
    invoke-interface {v4}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 155
    .line 156
    if-nez p2, :cond_8

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_8
    move v0, v6

    .line 160
    :goto_5
    invoke-static {v0, p3, v4}, Lmc/L;->d(ZZLz0/n;)LV0/f0;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-static {p0, p1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 169
    .line 170
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Lbc/a;

    .line 175
    .line 176
    iget-wide p1, p1, Lbc/a;->q:J

    .line 177
    .line 178
    sget-object p4, LV0/a0;->a:LV0/a0$a;

    .line 179
    .line 180
    invoke-static {p0, p1, p2, p4}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    const/4 v0, 0x0

    .line 185
    invoke-static/range {v0 .. v5}, Lmc/L;->c(ILO0/i;Ljava/lang/String;Loi/a;Lz0/n;Z)V

    .line 186
    .line 187
    .line 188
    const p0, 0x33b71c3a

    .line 189
    .line 190
    .line 191
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 192
    .line 193
    .line 194
    if-nez p3, :cond_9

    .line 195
    .line 196
    invoke-static {v4, v6}, Lmc/L;->a(Lz0/n;I)V

    .line 197
    .line 198
    .line 199
    :cond_9
    invoke-interface {v4}, Lz0/n;->J()V

    .line 200
    .line 201
    .line 202
    invoke-interface {v4}, Lz0/n;->J()V

    .line 203
    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_a
    invoke-interface {v4}, Lz0/n;->I()V

    .line 207
    .line 208
    .line 209
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0
.end method
