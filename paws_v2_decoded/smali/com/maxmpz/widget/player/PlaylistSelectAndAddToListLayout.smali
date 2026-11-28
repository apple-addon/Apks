.class public final Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;
.super Lׅ/wd;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lcom/maxmpz/widget/StateBus;


# static fields
.field public static final synthetic T0:I


# instance fields
.field public G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

.field public H0:Z

.field public final I0:Lcom/maxmpz/widget/MsgBus;

.field public J0:Lcom/maxmpz/widget/base/FastButton;

.field public K0:Lcom/maxmpz/widget/base/FastButton;

.field public L0:Lׅ/mm1;

.field public M0:Landroid/net/Uri;

.field public N0:[J

.field public O0:J

.field public P0:Z

.field public Q0:J

.field public final R0:Lׅ/bf1;

.field public S0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7

    .line 4
    sget-object v0, Lׅ/q20;->R:Lׅ/ci0;

    .line 5
    iget v6, v0, Lׅ/zf0;->А:I

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    .line 6
    invoke-direct/range {v1 .. v6}, Lׅ/wd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V

    .line 7
    instance-of p1, v2, Landroid/app/Application;

    if-nez p1, :cond_0

    .line 8
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v2

    .line 9
    :goto_0
    const-string p2, "RestLibrary"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lׅ/bf1;

    if-eqz p1, :cond_1

    .line 10
    iput-object p1, v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->R0:Lׅ/bf1;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, v1, Lׅ/be;->y0:Z

    const/4 p1, 0x0

    .line 12
    iput-boolean p1, v1, Lׅ/be;->z0:Z

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/maxmpz/widget/MsgBusHostHelper;->fromContextOrThrow(Landroid/content/Context;)Lׅ/wu0;

    move-result-object p1

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p2

    invoke-interface {p1, p2}, Lׅ/wu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    move-result-object p1

    iput-object p1, v1, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    move-result-object p1

    invoke-interface {p1}, Lׅ/bx1;->A()Lׅ/bx1;

    move-result-object p1

    .line 15
    invoke-interface {p1, p0}, Lׅ/bx1;->А(Lcom/maxmpz/widget/StateBus;)V

    return-void

    .line 16
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;
    .locals 6

    .line 1
    new-instance v0, Lׅ/z41;

    .line 2
    .line 3
    iget-object v5, p0, Lׅ/wd;->E0:Lׅ/j;

    .line 4
    .line 5
    move-object v1, p0

    .line 6
    move-object v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lׅ/z41;-><init>(Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;Lׅ/j;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final P1(I)Lׅ/ae;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/d00;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, p0, p1, v0, v2}, Lׅ/d00;-><init>(Lׅ/rd;ILandroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    return-object v1
.end method

.method public final Q1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->f2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final R1(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->d2(ZZ)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->c2()V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public final U1(ILjava/lang/Object;)V
    .locals 3

    .line 1
    instance-of v0, p2, Lׅ/hh1;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    and-int/lit8 v0, p1, 0x2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    if-eq v2, v1, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->e2(Z)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_1
    invoke-super {p0, p1, p2}, Lׅ/rd;->U1(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final X1(Lׅ/vd;I)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-static {p2, p1}, Lׅ/fk1;->А(Landroid/content/Context;Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    const v0, 0x7f0d015c

    .line 38
    .line 39
    .line 40
    invoke-static {p2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    new-instance v0, Lׅ/h31;

    .line 45
    .line 46
    invoke-direct {v0, p1, p1}, Lׅ/h31;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const p1, 0x7f0d0042

    .line 50
    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-interface {p2, p1, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return v1

    .line 57
    :cond_2
    :goto_1
    const/4 p1, 0x1

    .line 58
    return p1
.end method

.method public final Y1(ZZ)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0d0154

    .line 6
    .line 7
    .line 8
    const v2, 0x7f0d0718

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const v4, 0x7f0d073a

    .line 13
    .line 14
    .line 15
    iget-object v5, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    const v7, 0x3ee66666    # 0.45f

    .line 19
    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    if-eqz v0, :cond_a

    .line 23
    .line 24
    const/4 v9, 0x1

    .line 25
    if-eq v0, v9, :cond_9

    .line 26
    .line 27
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 28
    .line 29
    if-nez v0, :cond_8

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    sget-object v0, Lׅ/q20;->C0:Lׅ/pt1;

    .line 35
    .line 36
    const/4 v10, 0x2

    .line 37
    invoke-virtual {v0, v10}, Lׅ/zf0;->у(I)V

    .line 38
    .line 39
    .line 40
    iget-object v10, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->J0:Lcom/maxmpz/widget/base/FastButton;

    .line 41
    .line 42
    if-eqz v10, :cond_1

    .line 43
    .line 44
    const v11, 0x7f08021e

    .line 45
    .line 46
    .line 47
    invoke-virtual {v10, v11}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v10, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->K0:Lcom/maxmpz/widget/base/FastButton;

    .line 51
    .line 52
    if-eqz v10, :cond_2

    .line 53
    .line 54
    const/16 v11, 0x8

    .line 55
    .line 56
    invoke-virtual {v10, v11}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object v10, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 60
    .line 61
    if-eqz v10, :cond_3

    .line 62
    .line 63
    iget-object v10, v10, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 64
    .line 65
    if-eqz v10, :cond_3

    .line 66
    .line 67
    invoke-virtual {v10, v8, p1}, Lׅ/wn1;->В(ZZ)Z

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->f2()V

    .line 71
    .line 72
    .line 73
    iget-object v10, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->L0:Lׅ/mm1;

    .line 74
    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    if-eqz v10, :cond_6

    .line 78
    .line 79
    check-cast v10, Lׅ/rm1;

    .line 80
    .line 81
    iget p2, v10, Lׅ/rm1;->B:I

    .line 82
    .line 83
    if-nez p2, :cond_6

    .line 84
    .line 85
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->P0:Z

    .line 86
    .line 87
    if-eqz p2, :cond_4

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    const v1, 0x7f0d0718

    .line 91
    .line 92
    .line 93
    :goto_0
    if-eqz p1, :cond_5

    .line 94
    .line 95
    const v6, 0x3ee66666    # 0.45f

    .line 96
    .line 97
    .line 98
    :cond_5
    invoke-virtual {v10, v1, v6, v8, v3}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 99
    .line 100
    .line 101
    :cond_6
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->c2()V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 105
    .line 106
    if-eqz p1, :cond_7

    .line 107
    .line 108
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 109
    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    invoke-virtual {p1, v9, v9}, Lׅ/ej0;->р(ZZ)V

    .line 113
    .line 114
    .line 115
    :cond_7
    iget p1, v0, Lׅ/zf0;->А:I

    .line 116
    .line 117
    invoke-interface {v5, v4, p1, v8, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_8
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->d2(ZZ)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_9
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->d2(ZZ)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_a
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 130
    .line 131
    if-eqz v0, :cond_b

    .line 132
    .line 133
    sget-object v0, Lׅ/q20;->D0:Lׅ/pt1;

    .line 134
    .line 135
    invoke-virtual {v0, v8}, Lׅ/zf0;->у(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_b
    sget-object v0, Lׅ/q20;->C0:Lׅ/pt1;

    .line 140
    .line 141
    invoke-virtual {v0, v8}, Lׅ/zf0;->у(I)V

    .line 142
    .line 143
    .line 144
    :goto_1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 145
    .line 146
    if-eqz v0, :cond_c

    .line 147
    .line 148
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 149
    .line 150
    if-eqz v0, :cond_c

    .line 151
    .line 152
    invoke-virtual {v0, p1}, Lׅ/wn1;->х(Z)V

    .line 153
    .line 154
    .line 155
    :cond_c
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->f2()V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->L0:Lׅ/mm1;

    .line 159
    .line 160
    if-eqz p2, :cond_f

    .line 161
    .line 162
    if-eqz v0, :cond_f

    .line 163
    .line 164
    check-cast v0, Lׅ/rm1;

    .line 165
    .line 166
    iget p2, v0, Lׅ/rm1;->B:I

    .line 167
    .line 168
    if-nez p2, :cond_f

    .line 169
    .line 170
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->P0:Z

    .line 171
    .line 172
    if-eqz p2, :cond_d

    .line 173
    .line 174
    const v1, 0x7f0d0718

    .line 175
    .line 176
    .line 177
    :cond_d
    if-eqz p1, :cond_e

    .line 178
    .line 179
    const v6, 0x3ee66666    # 0.45f

    .line 180
    .line 181
    .line 182
    :cond_e
    invoke-virtual {v0, v1, v6, v8, v3}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 183
    .line 184
    .line 185
    :cond_f
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 186
    .line 187
    if-eqz p1, :cond_10

    .line 188
    .line 189
    const v4, 0x7f0d0739

    .line 190
    .line 191
    .line 192
    :cond_10
    if-eqz p1, :cond_11

    .line 193
    .line 194
    sget-object p1, Lׅ/q20;->D0:Lׅ/pt1;

    .line 195
    .line 196
    iget p1, p1, Lׅ/zf0;->А:I

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_11
    sget-object p1, Lׅ/q20;->C0:Lׅ/pt1;

    .line 200
    .line 201
    iget p1, p1, Lׅ/zf0;->А:I

    .line 202
    .line 203
    :goto_2
    invoke-interface {v5, v4, p1, v8, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method public final Z1()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lׅ/q20;->D0:Lׅ/pt1;

    .line 6
    .line 7
    iget v0, v0, Lׅ/zf0;->А:I

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    sget-object v0, Lׅ/q20;->C0:Lׅ/pt1;

    .line 11
    .line 12
    iget v0, v0, Lׅ/zf0;->А:I

    .line 13
    .line 14
    return v0
.end method

.method public final a2()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->R0:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->В(Lׅ/bf1;)Lׅ/ae1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    instance-of v2, v1, Lׅ/ie1;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v1, Lׅ/ie1;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v1, v3

    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lׅ/je1;->n1(Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    :cond_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    return v0

    .line 37
    :cond_2
    const/4 v0, 0x0

    .line 38
    return v0
.end method

.method public final b2(Landroid/content/Context;J)V
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0804a3

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v0, v0, Lׅ/zb;->B:Landroid/app/Activity;

    .line 13
    .line 14
    const v2, 0x7f0d03eb

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    instance-of v0, p1, Landroid/app/Application;

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_0
    const-string v0, "RestLibrary"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lׅ/bf1;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-wide/16 v3, -0x1

    .line 59
    .line 60
    const/4 v5, -0x1

    .line 61
    move-wide v1, p2

    .line 62
    invoke-virtual/range {v0 .. v5}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->M0:Landroid/net/Uri;

    .line 71
    .line 72
    return-void

    .line 73
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p1
.end method

.method public final c2()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lׅ/wn1;->X:[I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v2

    .line 16
    :goto_0
    iget-object v3, v0, Lׅ/be;->j0:Lׅ/c4;

    .line 17
    .line 18
    instance-of v4, v3, Lׅ/vd;

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    check-cast v3, Lׅ/vd;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v3, v2

    .line 26
    :goto_1
    if-eqz v3, :cond_2

    .line 27
    .line 28
    iget-object v3, v3, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-object v3, v2

    .line 32
    :goto_2
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const/4 v5, 0x2

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x1

    .line 39
    if-ne v4, v5, :cond_3

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    const/4 v4, 0x0

    .line 44
    :goto_3
    if-eqz v1, :cond_14

    .line 45
    .line 46
    if-eqz v3, :cond_14

    .line 47
    .line 48
    iget-object v5, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->N0:[J

    .line 49
    .line 50
    if-eqz v5, :cond_4

    .line 51
    .line 52
    new-instance v8, Lׅ/bn0;

    .line 53
    .line 54
    array-length v9, v5

    .line 55
    invoke-direct {v8, v9}, Lׅ/bn0;-><init>(I)V

    .line 56
    .line 57
    .line 58
    array-length v9, v5

    .line 59
    const/4 v10, 0x0

    .line 60
    :goto_4
    if-ge v10, v9, :cond_5

    .line 61
    .line 62
    aget-wide v11, v5, v10

    .line 63
    .line 64
    invoke-virtual {v8, v7, v11, v12}, Lׅ/bn0;->A(IJ)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v10, v10, 0x1

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_4
    move-object v8, v2

    .line 71
    :cond_5
    const/4 v5, -0x1

    .line 72
    invoke-interface {v3, v5}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 73
    .line 74
    .line 75
    const/4 v9, -0x1

    .line 76
    :goto_5
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 77
    .line 78
    .line 79
    move-result v10

    .line 80
    const-wide/16 v11, 0x0

    .line 81
    .line 82
    if-eqz v10, :cond_f

    .line 83
    .line 84
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 89
    .line 90
    .line 91
    move-result-wide v13

    .line 92
    iget-wide v5, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->O0:J

    .line 93
    .line 94
    cmp-long v16, v5, v13

    .line 95
    .line 96
    if-nez v16, :cond_6

    .line 97
    .line 98
    move v9, v10

    .line 99
    :cond_6
    if-nez v16, :cond_7

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eq v5, v7, :cond_a

    .line 106
    .line 107
    :cond_7
    if-eqz v8, :cond_b

    .line 108
    .line 109
    cmp-long v5, v13, v11

    .line 110
    .line 111
    if-nez v5, :cond_8

    .line 112
    .line 113
    iget-boolean v5, v8, Lׅ/bn0;->y:Z

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_8
    invoke-virtual {v8, v13, v14}, Lׅ/bn0;->А(J)I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-ltz v5, :cond_9

    .line 121
    .line 122
    const/4 v5, 0x1

    .line 123
    goto :goto_6

    .line 124
    :cond_9
    const/4 v5, 0x0

    .line 125
    :goto_6
    if-eqz v5, :cond_b

    .line 126
    .line 127
    :cond_a
    aput v7, v1, v10

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_b
    if-eqz v4, :cond_e

    .line 131
    .line 132
    if-ltz v10, :cond_e

    .line 133
    .line 134
    array-length v5, v1

    .line 135
    if-ge v10, v5, :cond_e

    .line 136
    .line 137
    const/4 v5, 0x3

    .line 138
    invoke-interface {v3, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_d

    .line 143
    .line 144
    :cond_c
    const/4 v5, 0x0

    .line 145
    goto :goto_7

    .line 146
    :cond_d
    invoke-interface {v3, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_c

    .line 151
    .line 152
    const/4 v5, 0x1

    .line 153
    :goto_7
    aput v5, v1, v10

    .line 154
    .line 155
    :cond_e
    :goto_8
    const/4 v5, -0x1

    .line 156
    const/4 v6, 0x0

    .line 157
    goto :goto_5

    .line 158
    :cond_f
    iget-object v1, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 159
    .line 160
    if-eqz v1, :cond_13

    .line 161
    .line 162
    iget-object v1, v1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 163
    .line 164
    if-eqz v1, :cond_13

    .line 165
    .line 166
    iget-object v3, v1, Lׅ/wn1;->X:[I

    .line 167
    .line 168
    if-eqz v3, :cond_13

    .line 169
    .line 170
    array-length v4, v3

    .line 171
    const/4 v5, 0x0

    .line 172
    const/4 v6, 0x0

    .line 173
    :goto_9
    if-ge v5, v4, :cond_11

    .line 174
    .line 175
    aget v8, v3, v5

    .line 176
    .line 177
    if-eqz v8, :cond_10

    .line 178
    .line 179
    add-int/lit8 v6, v6, 0x1

    .line 180
    .line 181
    :cond_10
    add-int/lit8 v5, v5, 0x1

    .line 182
    .line 183
    goto :goto_9

    .line 184
    :cond_11
    iput v6, v1, Lׅ/wn1;->B:I

    .line 185
    .line 186
    iget-object v3, v1, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 187
    .line 188
    iget v1, v1, Lׅ/wn1;->A:I

    .line 189
    .line 190
    if-ne v1, v6, :cond_12

    .line 191
    .line 192
    const/4 v15, 0x1

    .line 193
    goto :goto_a

    .line 194
    :cond_12
    const/4 v15, 0x0

    .line 195
    :goto_a
    invoke-virtual {v3, v1, v6, v15}, Lcom/maxmpz/widget/list/PowerList;->M(IIZ)V

    .line 196
    .line 197
    .line 198
    :cond_13
    iput-object v2, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->N0:[J

    .line 199
    .line 200
    iput-wide v11, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->O0:J

    .line 201
    .line 202
    const/4 v1, -0x1

    .line 203
    if-eq v9, v1, :cond_14

    .line 204
    .line 205
    iget-object v1, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 206
    .line 207
    if-eqz v1, :cond_14

    .line 208
    .line 209
    invoke-virtual {v1, v9}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 210
    .line 211
    .line 212
    :cond_14
    return-void
.end method

.method public final d2(ZZ)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lׅ/q20;->D0:Lׅ/pt1;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lׅ/zf0;->у(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lׅ/q20;->C0:Lׅ/pt1;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lׅ/zf0;->у(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, v2, p1}, Lׅ/wn1;->В(ZZ)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->f2()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->J0:Lcom/maxmpz/widget/base/FastButton;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const v3, 0x7f080037

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->K0:Lcom/maxmpz/widget/base/FastButton;

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->L0:Lׅ/mm1;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    if-eqz p2, :cond_6

    .line 53
    .line 54
    if-eqz v0, :cond_6

    .line 55
    .line 56
    check-cast v0, Lׅ/rm1;

    .line 57
    .line 58
    iget p2, v0, Lׅ/rm1;->B:I

    .line 59
    .line 60
    if-nez p2, :cond_6

    .line 61
    .line 62
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->P0:Z

    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    const p2, 0x7f0d0154

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    const p2, 0x7f0d0718

    .line 71
    .line 72
    .line 73
    :goto_1
    if-eqz p1, :cond_5

    .line 74
    .line 75
    const v4, 0x3ee66666    # 0.45f

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_5
    const/4 v4, 0x0

    .line 80
    :goto_2
    invoke-virtual {v0, p2, v4, v2, v3}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 81
    .line 82
    .line 83
    :cond_6
    iget-object p2, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 84
    .line 85
    if-eqz p2, :cond_7

    .line 86
    .line 87
    iget-object p2, p2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 88
    .line 89
    if-eqz p2, :cond_7

    .line 90
    .line 91
    invoke-virtual {p2, v2, p1}, Lׅ/wn1;->у(ZZ)V

    .line 92
    .line 93
    .line 94
    :cond_7
    iget-object p1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 95
    .line 96
    if-eqz p1, :cond_8

    .line 97
    .line 98
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 99
    .line 100
    if-eqz p1, :cond_8

    .line 101
    .line 102
    invoke-virtual {p1, v1, v1}, Lׅ/ej0;->р(ZZ)V

    .line 103
    .line 104
    .line 105
    :cond_8
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 106
    .line 107
    if-eqz p1, :cond_9

    .line 108
    .line 109
    const p2, 0x7f0d0739

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_9
    const p2, 0x7f0d073a

    .line 114
    .line 115
    .line 116
    :goto_3
    if-eqz p1, :cond_a

    .line 117
    .line 118
    sget-object p1, Lׅ/q20;->D0:Lׅ/pt1;

    .line 119
    .line 120
    iget p1, p1, Lׅ/zf0;->А:I

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_a
    sget-object p1, Lׅ/q20;->C0:Lׅ/pt1;

    .line 124
    .line 125
    iget p1, p1, Lׅ/zf0;->А:I

    .line 126
    .line 127
    :goto_4
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 128
    .line 129
    invoke-interface {v0, p2, p1, v2, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public final e2(Z)V
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f0d05e7

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const v2, 0x7f010564

    .line 23
    .line 24
    .line 25
    invoke-static {v1, v2}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const v0, 0x7f08022f

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v2, "<a href=\'settings/library_playlists#pl_no_dups\'>"

    .line 58
    .line 59
    const-string v3, "</a>"

    .line 60
    .line 61
    invoke-static {v2, v0, v3}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v2, 0x0

    .line 66
    const/4 v3, 0x0

    .line 67
    invoke-static {p1, v0, v2, v3, v3}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :goto_0
    move-object v3, p1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const p1, 0x7f080044

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    goto :goto_0

    .line 85
    :goto_1
    const/16 v6, 0x7d0

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v5, 0x1

    .line 90
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public final f2()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, v0, Lׅ/wn1;->B:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->J0:Lcom/maxmpz/widget/base/FastButton;

    .line 22
    .line 23
    if-eqz v3, :cond_3

    .line 24
    .line 25
    if-lez v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_1
    invoke-virtual {v3, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->J0:Lcom/maxmpz/widget/base/FastButton;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 38
    .line 39
    .line 40
    :cond_3
    return-void
.end method

.method public final getBooleanState(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getFloatState(I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getIntState(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d03d0

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lׅ/q20;->R:Lׅ/ci0;

    .line 7
    .line 8
    iget p1, p1, Lׅ/zf0;->А:I

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    const v0, 0x7f0d04f8

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    sget-object p1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 17
    .line 18
    iget p1, p1, Lׅ/zf0;->А:I

    .line 19
    .line 20
    return p1

    .line 21
    :cond_1
    const v0, 0x7f0d073a

    .line 22
    .line 23
    .line 24
    if-ne p1, v0, :cond_2

    .line 25
    .line 26
    sget-object p1, Lׅ/q20;->C0:Lׅ/pt1;

    .line 27
    .line 28
    iget p1, p1, Lׅ/zf0;->А:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_2
    const v0, 0x7f0d0739

    .line 32
    .line 33
    .line 34
    if-ne p1, v0, :cond_3

    .line 35
    .line 36
    sget-object p1, Lׅ/q20;->D0:Lׅ/pt1;

    .line 37
    .line 38
    iget p1, p1, Lׅ/zf0;->А:I

    .line 39
    .line 40
    return p1

    .line 41
    :cond_3
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super {v0}, Lׅ/be;->onAttachedToWindow()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const v2, 0x7f0d0773

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 27
    .line 28
    const v3, 0x7f0d0272

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.base.FastButton"

    .line 36
    .line 37
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v2, Lcom/maxmpz/widget/base/FastButton;

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const-string v4, "obj"

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    instance-of v6, v5, Landroid/os/Bundle;

    .line 63
    .line 64
    if-eqz v6, :cond_0

    .line 65
    .line 66
    check-cast v5, Landroid/os/Bundle;

    .line 67
    .line 68
    invoke-virtual {v5, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    :cond_0
    const-string v4, "__debug"

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    const/4 v4, 0x2

    .line 79
    if-eqz v3, :cond_2

    .line 80
    .line 81
    new-instance v6, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 82
    .line 83
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v5, "RestLibrary"

    .line 88
    .line 89
    invoke-virtual {v3, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Lׅ/bf1;

    .line 94
    .line 95
    if-eqz v3, :cond_1

    .line 96
    .line 97
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v3}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    new-array v8, v4, [J

    .line 106
    .line 107
    fill-array-data v8, :array_0

    .line 108
    .line 109
    .line 110
    new-instance v10, Landroid/os/Bundle;

    .line 111
    .line 112
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 113
    .line 114
    .line 115
    const/4 v9, 0x0

    .line 116
    const/16 v11, 0x10

    .line 117
    .line 118
    invoke-direct/range {v6 .. v11}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 119
    .line 120
    .line 121
    move-object v5, v6

    .line 122
    goto :goto_0

    .line 123
    :cond_1
    new-instance v1, Ljava/lang/AssertionError;

    .line 124
    .line 125
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 126
    .line 127
    .line 128
    throw v1

    .line 129
    :cond_2
    :goto_0
    instance-of v3, v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 130
    .line 131
    const/16 v6, 0x8

    .line 132
    .line 133
    if-nez v3, :cond_3

    .line 134
    .line 135
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 136
    .line 137
    .line 138
    invoke-static {v1}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const v2, 0x7f0803e3

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->С(I)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_3
    check-cast v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 150
    .line 151
    iput-object v5, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 152
    .line 153
    iget-object v2, v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 154
    .line 155
    const-string v3, "title"

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    iput-object v2, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->S0:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->a2()Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    const/4 v3, 0x1

    .line 168
    xor-int/2addr v2, v3

    .line 169
    iput-boolean v2, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 170
    .line 171
    const v2, 0x7f0d0153

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 182
    .line 183
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    const v5, 0x7f0d0133

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    const-string v7, "null cannot be cast to non-null type com.maxmpz.widget.base.SceneParams.CapturedSceneParams"

    .line 194
    .line 195
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    check-cast v5, Lׅ/nm1;

    .line 199
    .line 200
    invoke-virtual {v5, v6}, Lׅ/nm1;->А(I)V

    .line 201
    .line 202
    .line 203
    const v5, 0x7f0d0154

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    check-cast v5, Lׅ/nm1;

    .line 214
    .line 215
    invoke-virtual {v5, v6}, Lׅ/nm1;->А(I)V

    .line 216
    .line 217
    .line 218
    invoke-static {v2}, Lׅ/yn1;->y(Landroid/view/View;)Lׅ/mm1;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    if-eqz v5, :cond_b

    .line 223
    .line 224
    iput-object v5, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->L0:Lׅ/mm1;

    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    const/4 v8, 0x0

    .line 231
    if-eqz v7, :cond_5

    .line 232
    .line 233
    if-eq v7, v3, :cond_6

    .line 234
    .line 235
    if-ne v7, v4, :cond_4

    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_4
    new-instance v1, Ljava/lang/AssertionError;

    .line 239
    .line 240
    invoke-direct {v1, v7}, Ljava/lang/AssertionError;-><init>(I)V

    .line 241
    .line 242
    .line 243
    throw v1

    .line 244
    :cond_5
    const/4 v3, 0x0

    .line 245
    :cond_6
    :goto_1
    iput-boolean v3, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->P0:Z

    .line 246
    .line 247
    new-instance v10, Lׅ/nm1;

    .line 248
    .line 249
    invoke-direct {v10, v2, v3}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 250
    .line 251
    .line 252
    if-eqz v3, :cond_7

    .line 253
    .line 254
    const/4 v4, 0x0

    .line 255
    goto :goto_2

    .line 256
    :cond_7
    const/16 v4, 0x8

    .line 257
    .line 258
    :goto_2
    invoke-virtual {v10, v4}, Lׅ/nm1;->А(I)V

    .line 259
    .line 260
    .line 261
    move-object v9, v5

    .line 262
    check-cast v9, Lׅ/rm1;

    .line 263
    .line 264
    const v11, 0x7f0d0154

    .line 265
    .line 266
    .line 267
    const/4 v12, 0x0

    .line 268
    const/4 v13, 0x0

    .line 269
    const/4 v14, 0x0

    .line 270
    const/4 v15, 0x0

    .line 271
    const/16 v16, 0x0

    .line 272
    .line 273
    invoke-virtual/range {v9 .. v16}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 274
    .line 275
    .line 276
    new-instance v12, Lׅ/nm1;

    .line 277
    .line 278
    xor-int/lit8 v4, v3, 0x1

    .line 279
    .line 280
    invoke-direct {v12, v2, v4}, Lׅ/nm1;-><init>(Landroid/view/View;Z)V

    .line 281
    .line 282
    .line 283
    if-nez v3, :cond_8

    .line 284
    .line 285
    const/4 v3, 0x0

    .line 286
    goto :goto_3

    .line 287
    :cond_8
    const/16 v3, 0x8

    .line 288
    .line 289
    :goto_3
    invoke-virtual {v12, v3}, Lׅ/nm1;->А(I)V

    .line 290
    .line 291
    .line 292
    const/16 v17, 0x0

    .line 293
    .line 294
    const/16 v18, 0x0

    .line 295
    .line 296
    const v13, 0x7f0d0718

    .line 297
    .line 298
    .line 299
    const/4 v14, 0x0

    .line 300
    const/4 v15, 0x0

    .line 301
    const/16 v16, 0x0

    .line 302
    .line 303
    move-object v11, v9

    .line 304
    invoke-virtual/range {v11 .. v18}, Lׅ/rm1;->B(Lׅ/nm1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 305
    .line 306
    .line 307
    const v3, 0x7f0d0234

    .line 308
    .line 309
    .line 310
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    check-cast v3, Lcom/maxmpz/widget/base/FastButton;

    .line 315
    .line 316
    iput-object v3, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->J0:Lcom/maxmpz/widget/base/FastButton;

    .line 317
    .line 318
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    const v4, 0x7f080037

    .line 322
    .line 323
    .line 324
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 328
    .line 329
    .line 330
    const v3, 0x7f0d0233

    .line 331
    .line 332
    .line 333
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    check-cast v3, Lcom/maxmpz/widget/base/FastButton;

    .line 338
    .line 339
    iput-object v3, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->K0:Lcom/maxmpz/widget/base/FastButton;

    .line 340
    .line 341
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    const v4, 0x7f080205

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 351
    .line 352
    .line 353
    const v3, 0x7f0d0232

    .line 354
    .line 355
    .line 356
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    check-cast v2, Lcom/maxmpz/widget/base/FastButton;

    .line 361
    .line 362
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 363
    .line 364
    .line 365
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 366
    .line 367
    if-eqz v2, :cond_9

    .line 368
    .line 369
    const/4 v2, 0x0

    .line 370
    goto :goto_4

    .line 371
    :cond_9
    const/16 v2, 0x8

    .line 372
    .line 373
    :goto_4
    const v3, 0x7f0d0739

    .line 374
    .line 375
    .line 376
    invoke-virtual {v1, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    check-cast v3, Lcom/maxmpz/widget/base/FastLayout;

    .line 384
    .line 385
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 386
    .line 387
    .line 388
    iget-boolean v2, v0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->H0:Z

    .line 389
    .line 390
    if-nez v2, :cond_a

    .line 391
    .line 392
    const/4 v6, 0x0

    .line 393
    :cond_a
    const v2, 0x7f0d073a

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 404
    .line 405
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0}, Lׅ/rd;->S1()V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0, v8, v8}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Y1(ZZ)V

    .line 412
    .line 413
    .line 414
    return-void

    .line 415
    :cond_b
    new-instance v1, Ljava/lang/AssertionError;

    .line 416
    .line 417
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    throw v1

    .line 421
    :array_0
    .array-data 8
        0x3fc
        0x3fd
    .end array-data
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 8

    .line 1
    const v0, 0x7f0d004b

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-ne p2, v0, :cond_3

    .line 6
    .line 7
    instance-of p1, p5, Lׅ/g52;

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    check-cast p5, Lׅ/g52;

    .line 12
    .line 13
    iget-object p1, p5, Lׅ/g52;->B:Lׅ/ae1;

    .line 14
    .line 15
    instance-of p1, p1, Lׅ/gh1;

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object v7, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 20
    .line 21
    if-eqz v7, :cond_2

    .line 22
    .line 23
    iget-object p1, p5, Lׅ/g52;->В:Landroid/net/Uri;

    .line 24
    .line 25
    invoke-static {v1, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    if-nez p3, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-virtual {p0, p3, p1, p2}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->b2(Landroid/content/Context;J)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-static {p3}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    const p4, 0x7f080a97

    .line 51
    .line 52
    .line 53
    invoke-virtual {p3, p4}, Lcom/maxmpz/widget/base/DialogBehavior;->o(I)V

    .line 54
    .line 55
    .line 56
    iget-object p3, v7, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 57
    .line 58
    const-string p4, "_id"

    .line 59
    .line 60
    invoke-virtual {p3, p4, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const p2, 0x7f0d0037

    .line 68
    .line 69
    .line 70
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    sget-object p1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 75
    .line 76
    iget v5, p1, Lׅ/zf0;->А:I

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    const v4, 0x7f0d0076

    .line 80
    .line 81
    .line 82
    move-object v3, p0

    .line 83
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_0
    move-object v3, p0

    .line 88
    iget-object p3, v3, Lׅ/be;->i0:Lׅ/ae;

    .line 89
    .line 90
    if-eqz p3, :cond_1

    .line 91
    .line 92
    iget-object p3, p3, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 93
    .line 94
    if-eqz p3, :cond_1

    .line 95
    .line 96
    invoke-virtual {p3}, Lׅ/wn1;->X()[J

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    goto :goto_0

    .line 101
    :cond_1
    const/4 p3, 0x0

    .line 102
    :goto_0
    iput-object p3, v3, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->N0:[J

    .line 103
    .line 104
    iput-wide p1, v3, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->O0:J

    .line 105
    .line 106
    invoke-virtual {p0}, Lׅ/rd;->W1()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    move-object v3, p0

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    move-object v3, p0

    .line 113
    const v0, 0x7f0d03ce

    .line 114
    .line 115
    .line 116
    if-ne p2, v0, :cond_4

    .line 117
    .line 118
    sget-object p1, Lׅ/q20;->R:Lׅ/ci0;

    .line 119
    .line 120
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 121
    .line 122
    .line 123
    iput p3, v3, Lׅ/wd;->D0:I

    .line 124
    .line 125
    invoke-virtual {p0}, Lׅ/rd;->W1()V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_4
    const v0, 0x7f0d0482

    .line 130
    .line 131
    .line 132
    if-ne p2, v0, :cond_5

    .line 133
    .line 134
    sget-object p1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 135
    .line 136
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_5
    const v0, 0x7f0d053f

    .line 141
    .line 142
    .line 143
    if-ne p2, v0, :cond_6

    .line 144
    .line 145
    sget-object p1, Lׅ/q20;->C0:Lׅ/pt1;

    .line 146
    .line 147
    iget p2, p1, Lׅ/zf0;->А:I

    .line 148
    .line 149
    if-eq p2, p3, :cond_7

    .line 150
    .line 151
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, v1, v1}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Y1(ZZ)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lׅ/rd;->W1()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_6
    const v0, 0x7f0d0536

    .line 162
    .line 163
    .line 164
    if-ne p2, v0, :cond_8

    .line 165
    .line 166
    sget-object p1, Lׅ/q20;->D0:Lׅ/pt1;

    .line 167
    .line 168
    iget p2, p1, Lׅ/zf0;->А:I

    .line 169
    .line 170
    if-eq p2, p3, :cond_7

    .line 171
    .line 172
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v1, v1}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Y1(ZZ)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lׅ/rd;->W1()V

    .line 179
    .line 180
    .line 181
    :cond_7
    :goto_1
    return-void

    .line 182
    :cond_8
    invoke-super/range {p0 .. p5}, Lׅ/rd;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 14

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v2, 0x7f0d0233

    .line 6
    .line 7
    .line 8
    const-class v3, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 9
    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->р(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    const v2, 0x7f0d0272

    .line 27
    .line 28
    .line 29
    const v4, 0x7f0d0037

    .line 30
    .line 31
    .line 32
    if-ne v0, v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v4, 0x0

    .line 43
    iget-object v5, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->S0:Ljava/lang/String;

    .line 44
    .line 45
    const v2, 0x7f0d03cb

    .line 46
    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    move-object v1, p0

    .line 50
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    const v2, 0x7f0d0234

    .line 55
    .line 56
    .line 57
    if-ne v0, v2, :cond_b

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-static {v0, v3}, Lcom/maxmpz/utils/AUtils;->р(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/maxmpz/audioplayer/BaseDialogActivity;

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/4 v3, 0x2

    .line 74
    const/4 v5, 0x0

    .line 75
    const/4 v6, 0x1

    .line 76
    if-ne v2, v6, :cond_8

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v2, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 83
    .line 84
    iget-object v7, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 85
    .line 86
    check-cast v7, Lׅ/vd;

    .line 87
    .line 88
    iget-object v8, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 89
    .line 90
    if-eqz v8, :cond_c

    .line 91
    .line 92
    if-eqz v2, :cond_c

    .line 93
    .line 94
    iget-object v9, v2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 95
    .line 96
    iget v2, v2, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 97
    .line 98
    if-ne v2, v6, :cond_c

    .line 99
    .line 100
    if-eqz v7, :cond_c

    .line 101
    .line 102
    invoke-virtual {v9}, Lׅ/wn1;->X()[J

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v9}, Lׅ/wn1;->x()[I

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    if-eqz v2, :cond_c

    .line 111
    .line 112
    array-length v10, v2

    .line 113
    if-nez v10, :cond_2

    .line 114
    .line 115
    goto/16 :goto_4

    .line 116
    .line 117
    :cond_2
    if-eqz v9, :cond_c

    .line 118
    .line 119
    array-length v10, v9

    .line 120
    array-length v11, v2

    .line 121
    if-ne v10, v11, :cond_c

    .line 122
    .line 123
    array-length v10, v9

    .line 124
    const/4 v11, 0x0

    .line 125
    :goto_0
    if-ge v11, v10, :cond_6

    .line 126
    .line 127
    aget v12, v9, v11

    .line 128
    .line 129
    iget-object v13, v7, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 130
    .line 131
    if-eqz v13, :cond_3

    .line 132
    .line 133
    invoke-interface {v13, v12}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 134
    .line 135
    .line 136
    move-result v12

    .line 137
    if-eqz v12, :cond_3

    .line 138
    .line 139
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v12

    .line 143
    goto :goto_1

    .line 144
    :cond_3
    const/4 v12, 0x0

    .line 145
    :goto_1
    if-eqz v12, :cond_5

    .line 146
    .line 147
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result v13

    .line 151
    if-nez v13, :cond_4

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_4
    invoke-static {v0, v12}, Lׅ/fk1;->А(Landroid/content/Context;Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    if-nez v13, :cond_5

    .line 159
    .line 160
    const v2, 0x7f0d015d

    .line 161
    .line 162
    .line 163
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const v4, 0x7f080523

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v12}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 179
    .line 180
    aput-object v0, v3, v5

    .line 181
    .line 182
    aput-object v4, v3, v6

    .line 183
    .line 184
    const v0, 0x7f0d0056

    .line 185
    .line 186
    .line 187
    invoke-interface {v2, v0, v5, v5, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_5
    :goto_2
    add-int/lit8 v11, v11, 0x1

    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_6
    array-length v3, v2

    .line 195
    if-ne v3, v6, :cond_7

    .line 196
    .line 197
    aget-wide v5, v2, v5

    .line 198
    .line 199
    invoke-virtual {p0, v0, v5, v6}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->b2(Landroid/content/Context;J)V

    .line 200
    .line 201
    .line 202
    :cond_7
    iget-object v3, v8, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 203
    .line 204
    const-string v5, "_ids"

    .line 205
    .line 206
    invoke-virtual {v3, v5, v2}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 207
    .line 208
    .line 209
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    const v3, 0x7f080a97

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/DialogBehavior;->o(I)V

    .line 217
    .line 218
    .line 219
    invoke-static {v0, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    sget-object v2, Lׅ/q20;->b0:Lׅ/pt1;

    .line 224
    .line 225
    iget v3, v2, Lׅ/zf0;->А:I

    .line 226
    .line 227
    sget-object v2, Lׅ/a20;->p:Lׅ/mt1;

    .line 228
    .line 229
    iget-boolean v4, v2, Lׅ/hh;->А:Z

    .line 230
    .line 231
    const v2, 0x7f0d0076

    .line 232
    .line 233
    .line 234
    move-object v1, p0

    .line 235
    move-object v5, v8

    .line 236
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_8
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-ne v2, v3, :cond_a

    .line 245
    .line 246
    iget-object v2, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 247
    .line 248
    iget-object v3, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 249
    .line 250
    check-cast v3, Lׅ/vd;

    .line 251
    .line 252
    if-eqz v2, :cond_a

    .line 253
    .line 254
    iget-object v4, v2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 255
    .line 256
    iget v2, v2, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 257
    .line 258
    if-ne v2, v6, :cond_a

    .line 259
    .line 260
    if-eqz v3, :cond_a

    .line 261
    .line 262
    invoke-virtual {v4}, Lׅ/wn1;->X()[J

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-virtual {v4}, Lׅ/wn1;->x()[I

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    if-eqz v2, :cond_a

    .line 271
    .line 272
    array-length v4, v2

    .line 273
    if-nez v4, :cond_9

    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_9
    if-eqz v3, :cond_a

    .line 277
    .line 278
    array-length v4, v3

    .line 279
    array-length v7, v2

    .line 280
    if-ne v4, v7, :cond_a

    .line 281
    .line 282
    array-length v3, v3

    .line 283
    if-ne v3, v6, :cond_a

    .line 284
    .line 285
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    aget-wide v3, v2, v5

    .line 290
    .line 291
    invoke-virtual {p0, v0, v3, v4}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->b2(Landroid/content/Context;J)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {p0, v5}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->e2(Z)V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :cond_a
    :goto_3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 299
    .line 300
    .line 301
    return-void

    .line 302
    :cond_b
    const v2, 0x7f0d03eb

    .line 303
    .line 304
    .line 305
    if-ne v0, v2, :cond_c

    .line 306
    .line 307
    iget-object v5, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->M0:Landroid/net/Uri;

    .line 308
    .line 309
    if-eqz v5, :cond_c

    .line 310
    .line 311
    const/4 v3, 0x0

    .line 312
    const/4 v4, 0x0

    .line 313
    iget-object v0, p0, Lׅ/be;->h0:Lcom/maxmpz/widget/MsgBus;

    .line 314
    .line 315
    const v2, 0x7f0d004d

    .line 316
    .line 317
    .line 318
    move-object v1, p0

    .line 319
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    :cond_c
    :goto_4
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p0}, Lׅ/bx1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->K0:Lcom/maxmpz/widget/base/FastButton;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-object v1, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->K0:Lcom/maxmpz/widget/base/FastButton;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    sget-object v0, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v2}, Lׅ/m30;->c(Z)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    sget-object v2, Lׅ/h52;->В:Lׅ/h52;

    .line 38
    .line 39
    monitor-enter v2

    .line 40
    :try_start_0
    sget-object v3, Lׅ/h52;->А:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 41
    .line 42
    if-ne v0, v3, :cond_1

    .line 43
    .line 44
    sput-object v1, Lׅ/h52;->А:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    monitor-exit v2

    .line 50
    goto :goto_2

    .line 51
    :goto_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw v0

    .line 53
    :cond_2
    :goto_2
    invoke-super {p0}, Lׅ/wd;->onDetachedFromWindow()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 4
    .line 5
    check-cast v1, Lׅ/vd;

    .line 6
    .line 7
    iget-object v7, p0, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->G0:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 8
    .line 9
    if-eqz v0, :cond_7

    .line 10
    .line 11
    if-eqz v1, :cond_7

    .line 12
    .line 13
    if-nez v7, :cond_0

    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_0
    iget-object v2, v7, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->Z1()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const v4, 0x7f0d0037

    .line 24
    .line 25
    .line 26
    const-string v5, "_id"

    .line 27
    .line 28
    const-wide/16 v8, 0x0

    .line 29
    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    const/4 v6, 0x2

    .line 33
    if-eq v3, v6, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget v3, p1, Lׅ/s51;->В:I

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lׅ/vd;->х(I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v10

    .line 42
    cmp-long v6, v10, v8

    .line 43
    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v1, v3}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->X1(Lׅ/vd;I)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_3

    .line 51
    .line 52
    :cond_2
    move-object v3, p0

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-virtual {v2, v5, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget-object v1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 66
    .line 67
    iget v5, v1, Lׅ/zf0;->А:I

    .line 68
    .line 69
    const/4 v6, 0x2

    .line 70
    const v4, 0x7f0d0076

    .line 71
    .line 72
    .line 73
    move-object v3, p0

    .line 74
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_4
    move-object v3, p0

    .line 79
    iget v6, p1, Lׅ/s51;->В:I

    .line 80
    .line 81
    invoke-virtual {v1, v6}, Lׅ/vd;->х(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v10

    .line 85
    cmp-long v12, v10, v8

    .line 86
    .line 87
    if-eqz v12, :cond_6

    .line 88
    .line 89
    invoke-virtual {p0, v1, v6}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->X1(Lׅ/vd;I)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_5

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {p0, v1, v10, v11}, Lcom/maxmpz/widget/player/PlaylistSelectAndAddToListLayout;->b2(Landroid/content/Context;J)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2, v5, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {v1}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const v2, 0x7f080a97

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->o(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v1, v4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    sget-object v1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 129
    .line 130
    iget v5, v1, Lׅ/zf0;->А:I

    .line 131
    .line 132
    sget-object v1, Lׅ/a20;->p:Lׅ/mt1;

    .line 133
    .line 134
    iget-boolean v6, v1, Lׅ/hh;->А:Z

    .line 135
    .line 136
    const v4, 0x7f0d0076

    .line 137
    .line 138
    .line 139
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_0
    iget v0, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 143
    .line 144
    if-eqz v0, :cond_7

    .line 145
    .line 146
    invoke-super {p0, p1}, Lׅ/be;->onItemClick(Lׅ/s51;)V

    .line 147
    .line 148
    .line 149
    :cond_7
    :goto_1
    return-void
.end method
