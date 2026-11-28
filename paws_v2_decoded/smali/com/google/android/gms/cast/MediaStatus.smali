.class public Lcom/google/android/gms/cast/MediaStatus;
.super Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;
.source "_"


# annotations
.annotation build Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;
.end annotation

.annotation build Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Reserved;
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public A:J

.field public B:Lcom/google/android/gms/cast/MediaInfo;

.field public C:I

.field public H:J

.field public K:I

.field public O:I

.field public P:D

.field public X:I

.field public a:Lcom/google/android/gms/cast/VideoInfo;

.field public b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

.field public c:Z

.field public d:Lcom/google/android/gms/cast/MediaQueueData;

.field public e:Z

.field public final f:Landroid/util/SparseArray;

.field public o:Lorg/json/JSONObject;

.field public p:[J

.field public x:D

.field public y:I

.field public О:I

.field public Р:J

.field public final С:Ljava/util/ArrayList;

.field public о:Ljava/lang/String;

.field public р:Z

.field public с:Lcom/google/android/gms/cast/AdBreakStatus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "MediaStatus"

    .line 2
    .line 3
    const-string v1, "The log tag cannot be null or empty."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lׅ/vp0;->у(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lׅ/qi2;

    .line 9
    .line 10
    const/16 v1, 0xb

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lׅ/qi2;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/google/android/gms/cast/MediaStatus;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/cast/MediaInfo;JIDIIJJDZ[JIILjava/lang/String;ILjava/util/ArrayList;ZLcom/google/android/gms/cast/AdBreakStatus;Lcom/google/android/gms/cast/VideoInfo;Lcom/google/android/gms/cast/MediaLiveSeekableRange;Lcom/google/android/gms/cast/MediaQueueData;)V
    .locals 4

    move-object/from16 v0, p19

    move-object/from16 v1, p21

    move-object/from16 v2, p26

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    .line 2
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    new-instance v3, Landroid/util/SparseArray;

    .line 3
    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    iput-object v3, p0, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    iput-wide p2, p0, Lcom/google/android/gms/cast/MediaStatus;->A:J

    iput p4, p0, Lcom/google/android/gms/cast/MediaStatus;->X:I

    iput-wide p5, p0, Lcom/google/android/gms/cast/MediaStatus;->x:D

    iput p7, p0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    iput p8, p0, Lcom/google/android/gms/cast/MediaStatus;->K:I

    iput-wide p9, p0, Lcom/google/android/gms/cast/MediaStatus;->H:J

    move-wide p1, p11

    iput-wide p1, p0, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    move-wide/from16 p1, p13

    iput-wide p1, p0, Lcom/google/android/gms/cast/MediaStatus;->P:D

    move/from16 p1, p15

    iput-boolean p1, p0, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    move/from16 p1, p17

    iput p1, p0, Lcom/google/android/gms/cast/MediaStatus;->О:I

    move/from16 p1, p18

    iput p1, p0, Lcom/google/android/gms/cast/MediaStatus;->O:I

    iput-object v0, p0, Lcom/google/android/gms/cast/MediaStatus;->о:Ljava/lang/String;

    const/4 p1, 0x0

    if-eqz v0, :cond_0

    .line 4
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    iget-object p3, p0, Lcom/google/android/gms/cast/MediaStatus;->о:Ljava/lang/String;

    invoke-direct {p2, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    move/from16 p1, p20

    goto :goto_1

    .line 5
    :catch_0
    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->о:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    goto :goto_0

    .line 6
    :goto_1
    iput p1, p0, Lcom/google/android/gms/cast/MediaStatus;->C:I

    if-eqz v1, :cond_1

    .line 7
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    .line 8
    invoke-virtual {p0, v1}, Lcom/google/android/gms/cast/MediaStatus;->B(Ljava/util/List;)V

    :cond_1
    move/from16 p1, p22

    iput-boolean p1, p0, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    move-object/from16 p1, p23

    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    move-object/from16 p1, p24

    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    move-object/from16 p1, p25

    iput-object p1, p0, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    iput-object v2, p0, Lcom/google/android/gms/cast/MediaStatus;->d:Lcom/google/android/gms/cast/MediaQueueData;

    const/4 p1, 0x0

    if-eqz v2, :cond_2

    .line 9
    iget-boolean p2, v2, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    if-eqz p2, :cond_2

    const/4 p1, 0x1

    .line 10
    :cond_2
    iput-boolean p1, p0, Lcom/google/android/gms/cast/MediaStatus;->e:Z

    return-void
.end method


# virtual methods
.method public final B(Ljava/util/List;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v2, v3, :cond_0

    .line 19
    .line 20
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget v3, v3, Lcom/google/android/gms/cast/MediaQueueItem;->A:I

    .line 30
    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v1, v3, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/google/android/gms/cast/MediaStatus;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_1
    check-cast p1, Lcom/google/android/gms/cast/MediaStatus;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    const/4 v1, 0x1

    .line 22
    :goto_0
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 23
    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_3
    const/4 v3, 0x1

    .line 29
    :goto_1
    if-eq v1, v3, :cond_4

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_4
    iget-wide v3, p0, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 34
    .line 35
    iget-wide v5, p1, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 36
    .line 37
    cmp-long v1, v3, v5

    .line 38
    .line 39
    if-nez v1, :cond_6

    .line 40
    .line 41
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 42
    .line 43
    iget v3, p1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 44
    .line 45
    if-ne v1, v3, :cond_6

    .line 46
    .line 47
    iget-wide v3, p0, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 48
    .line 49
    iget-wide v5, p1, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 50
    .line 51
    cmpl-double v1, v3, v5

    .line 52
    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 56
    .line 57
    iget v3, p1, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 58
    .line 59
    if-ne v1, v3, :cond_6

    .line 60
    .line 61
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 62
    .line 63
    iget v3, p1, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 64
    .line 65
    if-ne v1, v3, :cond_6

    .line 66
    .line 67
    iget-wide v3, p0, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 68
    .line 69
    iget-wide v5, p1, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 70
    .line 71
    cmp-long v1, v3, v5

    .line 72
    .line 73
    if-nez v1, :cond_6

    .line 74
    .line 75
    iget-wide v3, p0, Lcom/google/android/gms/cast/MediaStatus;->P:D

    .line 76
    .line 77
    iget-wide v5, p1, Lcom/google/android/gms/cast/MediaStatus;->P:D

    .line 78
    .line 79
    cmpl-double v1, v3, v5

    .line 80
    .line 81
    if-nez v1, :cond_6

    .line 82
    .line 83
    iget-boolean v1, p0, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    .line 84
    .line 85
    iget-boolean v3, p1, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    .line 86
    .line 87
    if-ne v1, v3, :cond_6

    .line 88
    .line 89
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 90
    .line 91
    iget v3, p1, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 92
    .line 93
    if-ne v1, v3, :cond_6

    .line 94
    .line 95
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 96
    .line 97
    iget v3, p1, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 98
    .line 99
    if-ne v1, v3, :cond_6

    .line 100
    .line 101
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 102
    .line 103
    iget v3, p1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 104
    .line 105
    if-ne v1, v3, :cond_6

    .line 106
    .line 107
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 108
    .line 109
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 110
    .line 111
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([J[J)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_6

    .line 116
    .line 117
    iget-wide v3, p0, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 118
    .line 119
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iget-wide v3, p1, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 124
    .line 125
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-static {v1, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_6

    .line 134
    .line 135
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 136
    .line 137
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-static {v1, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_6

    .line 144
    .line 145
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 146
    .line 147
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 148
    .line 149
    invoke-static {v1, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_6

    .line 154
    .line 155
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 156
    .line 157
    if-eqz v1, :cond_5

    .line 158
    .line 159
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 160
    .line 161
    if-eqz v3, :cond_5

    .line 162
    .line 163
    invoke-static {v1, v3}, Lׅ/wh0;->В(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_6

    .line 168
    .line 169
    :cond_5
    iget-boolean v1, p0, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    .line 170
    .line 171
    iget-boolean v3, p1, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    .line 172
    .line 173
    if-ne v1, v3, :cond_6

    .line 174
    .line 175
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    .line 176
    .line 177
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    .line 178
    .line 179
    invoke-static {v1, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_6

    .line 184
    .line 185
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    .line 186
    .line 187
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    .line 188
    .line 189
    invoke-static {v1, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_6

    .line 194
    .line 195
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 196
    .line 197
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 198
    .line 199
    invoke-static {v1, v3}, Lׅ/sj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_6

    .line 204
    .line 205
    iget-object v1, p0, Lcom/google/android/gms/cast/MediaStatus;->d:Lcom/google/android/gms/cast/MediaQueueData;

    .line 206
    .line 207
    iget-object v3, p1, Lcom/google/android/gms/cast/MediaStatus;->d:Lcom/google/android/gms/cast/MediaQueueData;

    .line 208
    .line 209
    invoke-static {v1, v3}, Lׅ/mr;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-eqz v1, :cond_6

    .line 214
    .line 215
    iget-boolean v1, p0, Lcom/google/android/gms/cast/MediaStatus;->e:Z

    .line 216
    .line 217
    iget-boolean p1, p1, Lcom/google/android/gms/cast/MediaStatus;->e:Z

    .line 218
    .line 219
    if-ne v1, p1, :cond_6

    .line 220
    .line 221
    :goto_2
    return v0

    .line 222
    :cond_6
    :goto_3
    return v2
.end method

.method public final hashCode()I
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 4
    .line 5
    iget-wide v2, v0, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 6
    .line 7
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget v3, v0, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-wide v4, v0, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 18
    .line 19
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget v5, v0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 24
    .line 25
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    iget v6, v0, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 30
    .line 31
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget-wide v7, v0, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 36
    .line 37
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    iget-wide v8, v0, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 42
    .line 43
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    iget-wide v9, v0, Lcom/google/android/gms/cast/MediaStatus;->P:D

    .line 48
    .line 49
    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    iget-boolean v10, v0, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    .line 54
    .line 55
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    iget-object v11, v0, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 60
    .line 61
    invoke-static {v11}, Ljava/util/Arrays;->hashCode([J)I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    iget v12, v0, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 70
    .line 71
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    iget v13, v0, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 76
    .line 77
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v13

    .line 81
    iget-object v14, v0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 82
    .line 83
    invoke-static {v14}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v14

    .line 87
    iget v15, v0, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 88
    .line 89
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v15

    .line 93
    move-object/from16 v16, v1

    .line 94
    .line 95
    iget-boolean v1, v0, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    .line 96
    .line 97
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    move-object/from16 v17, v1

    .line 102
    .line 103
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    .line 104
    .line 105
    move-object/from16 v18, v1

    .line 106
    .line 107
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    .line 108
    .line 109
    move-object/from16 v19, v1

    .line 110
    .line 111
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 112
    .line 113
    move-object/from16 v20, v1

    .line 114
    .line 115
    iget-object v1, v0, Lcom/google/android/gms/cast/MediaStatus;->d:Lcom/google/android/gms/cast/MediaQueueData;

    .line 116
    .line 117
    move-object/from16 v21, v1

    .line 118
    .line 119
    const/16 v1, 0x15

    .line 120
    .line 121
    new-array v1, v1, [Ljava/lang/Object;

    .line 122
    .line 123
    const/16 v22, 0x0

    .line 124
    .line 125
    aput-object v16, v1, v22

    .line 126
    .line 127
    const/16 v16, 0x1

    .line 128
    .line 129
    aput-object v2, v1, v16

    .line 130
    .line 131
    const/4 v2, 0x2

    .line 132
    aput-object v3, v1, v2

    .line 133
    .line 134
    const/4 v2, 0x3

    .line 135
    aput-object v4, v1, v2

    .line 136
    .line 137
    const/4 v2, 0x4

    .line 138
    aput-object v5, v1, v2

    .line 139
    .line 140
    const/4 v2, 0x5

    .line 141
    aput-object v6, v1, v2

    .line 142
    .line 143
    const/4 v2, 0x6

    .line 144
    aput-object v7, v1, v2

    .line 145
    .line 146
    const/4 v2, 0x7

    .line 147
    aput-object v8, v1, v2

    .line 148
    .line 149
    const/16 v2, 0x8

    .line 150
    .line 151
    aput-object v9, v1, v2

    .line 152
    .line 153
    const/16 v2, 0x9

    .line 154
    .line 155
    aput-object v10, v1, v2

    .line 156
    .line 157
    const/16 v2, 0xa

    .line 158
    .line 159
    aput-object v11, v1, v2

    .line 160
    .line 161
    const/16 v2, 0xb

    .line 162
    .line 163
    aput-object v12, v1, v2

    .line 164
    .line 165
    const/16 v2, 0xc

    .line 166
    .line 167
    aput-object v13, v1, v2

    .line 168
    .line 169
    const/16 v2, 0xd

    .line 170
    .line 171
    aput-object v14, v1, v2

    .line 172
    .line 173
    const/16 v2, 0xe

    .line 174
    .line 175
    aput-object v15, v1, v2

    .line 176
    .line 177
    const/16 v2, 0xf

    .line 178
    .line 179
    iget-object v3, v0, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 180
    .line 181
    aput-object v3, v1, v2

    .line 182
    .line 183
    const/16 v2, 0x10

    .line 184
    .line 185
    aput-object v17, v1, v2

    .line 186
    .line 187
    const/16 v2, 0x11

    .line 188
    .line 189
    aput-object v18, v1, v2

    .line 190
    .line 191
    const/16 v2, 0x12

    .line 192
    .line 193
    aput-object v19, v1, v2

    .line 194
    .line 195
    const/16 v2, 0x13

    .line 196
    .line 197
    aput-object v20, v1, v2

    .line 198
    .line 199
    const/16 v2, 0x14

    .line 200
    .line 201
    aput-object v21, v1, v2

    .line 202
    .line 203
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    return v1
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    iput-object v0, p0, Lcom/google/android/gms/cast/MediaStatus;->о:Ljava/lang/String;

    .line 12
    .line 13
    const/16 v0, 0x4f45

    .line 14
    .line 15
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->K(ILandroid/os/Parcel;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    iget-object v2, p0, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 21
    .line 22
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 23
    .line 24
    .line 25
    iget-wide v1, p0, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    const/16 v4, 0x8

    .line 29
    .line 30
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    .line 36
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    invoke-static {p1, v2, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 43
    .line 44
    .line 45
    iget-wide v5, p0, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    invoke-static {p1, v1, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeDouble(D)V

    .line 52
    .line 53
    .line 54
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 55
    .line 56
    const/4 v3, 0x6

    .line 57
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 61
    .line 62
    .line 63
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 64
    .line 65
    const/4 v3, 0x7

    .line 66
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 70
    .line 71
    .line 72
    iget-wide v5, p0, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 73
    .line 74
    invoke-static {p1, v4, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeLong(J)V

    .line 78
    .line 79
    .line 80
    iget-wide v5, p0, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 81
    .line 82
    const/16 v1, 0x9

    .line 83
    .line 84
    invoke-static {p1, v1, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeLong(J)V

    .line 88
    .line 89
    .line 90
    iget-wide v5, p0, Lcom/google/android/gms/cast/MediaStatus;->P:D

    .line 91
    .line 92
    const/16 v1, 0xa

    .line 93
    .line 94
    invoke-static {p1, v1, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeDouble(D)V

    .line 98
    .line 99
    .line 100
    iget-boolean v1, p0, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    .line 101
    .line 102
    const/16 v3, 0xb

    .line 103
    .line 104
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 108
    .line 109
    .line 110
    const/16 v1, 0xc

    .line 111
    .line 112
    iget-object v3, p0, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 113
    .line 114
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->х(Landroid/os/Parcel;I[J)V

    .line 115
    .line 116
    .line 117
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 118
    .line 119
    const/16 v3, 0xd

    .line 120
    .line 121
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 125
    .line 126
    .line 127
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 128
    .line 129
    const/16 v3, 0xe

    .line 130
    .line 131
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 135
    .line 136
    .line 137
    const/16 v1, 0xf

    .line 138
    .line 139
    iget-object v3, p0, Lcom/google/android/gms/cast/MediaStatus;->о:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->X(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget v1, p0, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 145
    .line 146
    const/16 v3, 0x10

    .line 147
    .line 148
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 152
    .line 153
    .line 154
    const/16 v1, 0x11

    .line 155
    .line 156
    iget-object v3, p0, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->у(Landroid/os/Parcel;ILjava/util/List;)V

    .line 159
    .line 160
    .line 161
    iget-boolean v1, p0, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    .line 162
    .line 163
    const/16 v3, 0x12

    .line 164
    .line 165
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 169
    .line 170
    .line 171
    const/16 v1, 0x13

    .line 172
    .line 173
    iget-object v2, p0, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    .line 174
    .line 175
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 176
    .line 177
    .line 178
    const/16 v1, 0x14

    .line 179
    .line 180
    iget-object v2, p0, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    .line 181
    .line 182
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 183
    .line 184
    .line 185
    const/16 v1, 0x15

    .line 186
    .line 187
    iget-object v2, p0, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 188
    .line 189
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 190
    .line 191
    .line 192
    const/16 v1, 0x16

    .line 193
    .line 194
    iget-object v2, p0, Lcom/google/android/gms/cast/MediaStatus;->d:Lcom/google/android/gms/cast/MediaQueueData;

    .line 195
    .line 196
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 197
    .line 198
    .line 199
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Н(ILandroid/os/Parcel;)V

    .line 200
    .line 201
    .line 202
    return-void
.end method

.method public final В(Lorg/json/JSONObject;I)I
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "extendedStatus"

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v3, :cond_2

    .line 13
    .line 14
    :try_start_0
    new-instance v5, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    if-eqz v7, :cond_0

    .line 28
    .line 29
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    check-cast v7, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    nop

    .line 40
    goto :goto_2

    .line 41
    :cond_0
    new-instance v6, Lorg/json/JSONObject;

    .line 42
    .line 43
    new-array v7, v4, [Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    check-cast v5, [Ljava/lang/String;

    .line 50
    .line 51
    invoke-direct {v6, v0, v5}, Lorg/json/JSONObject;-><init>(Lorg/json/JSONObject;[Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_1

    .line 63
    .line 64
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v3, v7}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_2
    :goto_2
    move-object v6, v0

    .line 83
    :goto_3
    const-string v0, "mediaSessionId"

    .line 84
    .line 85
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 86
    .line 87
    .line 88
    move-result-wide v2

    .line 89
    iget-wide v7, v1, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 90
    .line 91
    const/4 v5, 0x1

    .line 92
    cmp-long v0, v2, v7

    .line 93
    .line 94
    if-eqz v0, :cond_3

    .line 95
    .line 96
    iput-wide v2, v1, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 97
    .line 98
    const/4 v0, 0x1

    .line 99
    goto :goto_4

    .line 100
    :cond_3
    const/4 v0, 0x0

    .line 101
    :goto_4
    const-string v2, "playerState"

    .line 102
    .line 103
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    const/4 v8, 0x3

    .line 108
    const/4 v10, 0x2

    .line 109
    if-eqz v3, :cond_e

    .line 110
    .line 111
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    const-string v3, "IDLE"

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_4

    .line 122
    .line 123
    const/4 v2, 0x1

    .line 124
    goto :goto_5

    .line 125
    :cond_4
    const-string v3, "PLAYING"

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_5

    .line 132
    .line 133
    const/4 v2, 0x2

    .line 134
    goto :goto_5

    .line 135
    :cond_5
    const-string v3, "PAUSED"

    .line 136
    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_6

    .line 142
    .line 143
    const/4 v2, 0x3

    .line 144
    goto :goto_5

    .line 145
    :cond_6
    const-string v3, "BUFFERING"

    .line 146
    .line 147
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-eqz v3, :cond_7

    .line 152
    .line 153
    const/4 v2, 0x4

    .line 154
    goto :goto_5

    .line 155
    :cond_7
    const-string v3, "LOADING"

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_8

    .line 162
    .line 163
    const/4 v2, 0x5

    .line 164
    goto :goto_5

    .line 165
    :cond_8
    const/4 v2, 0x0

    .line 166
    :goto_5
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 167
    .line 168
    if-eq v2, v3, :cond_9

    .line 169
    .line 170
    iput v2, v1, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 171
    .line 172
    or-int/lit8 v0, v0, 0x2

    .line 173
    .line 174
    :cond_9
    if-ne v2, v5, :cond_e

    .line 175
    .line 176
    const-string v2, "idleReason"

    .line 177
    .line 178
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_e

    .line 183
    .line 184
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    const-string v3, "CANCELLED"

    .line 189
    .line 190
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-eqz v3, :cond_a

    .line 195
    .line 196
    const/4 v2, 0x2

    .line 197
    goto :goto_6

    .line 198
    :cond_a
    const-string v3, "INTERRUPTED"

    .line 199
    .line 200
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_b

    .line 205
    .line 206
    const/4 v2, 0x3

    .line 207
    goto :goto_6

    .line 208
    :cond_b
    const-string v3, "FINISHED"

    .line 209
    .line 210
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_c

    .line 215
    .line 216
    const/4 v2, 0x1

    .line 217
    goto :goto_6

    .line 218
    :cond_c
    const-string v3, "ERROR"

    .line 219
    .line 220
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_d

    .line 225
    .line 226
    const/4 v2, 0x4

    .line 227
    goto :goto_6

    .line 228
    :cond_d
    const/4 v2, 0x0

    .line 229
    :goto_6
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 230
    .line 231
    if-eq v2, v3, :cond_e

    .line 232
    .line 233
    iput v2, v1, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 234
    .line 235
    or-int/lit8 v0, v0, 0x2

    .line 236
    .line 237
    :cond_e
    const-string v2, "playbackRate"

    .line 238
    .line 239
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    if-eqz v3, :cond_f

    .line 244
    .line 245
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 246
    .line 247
    .line 248
    move-result-wide v2

    .line 249
    iget-wide v11, v1, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 250
    .line 251
    cmpl-double v13, v11, v2

    .line 252
    .line 253
    if-eqz v13, :cond_f

    .line 254
    .line 255
    iput-wide v2, v1, Lcom/google/android/gms/cast/MediaStatus;->x:D

    .line 256
    .line 257
    or-int/lit8 v0, v0, 0x2

    .line 258
    .line 259
    :cond_f
    const-string v2, "currentTime"

    .line 260
    .line 261
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    const-wide v11, 0x408f400000000000L    # 1000.0

    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    if-eqz v3, :cond_11

    .line 271
    .line 272
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 273
    .line 274
    .line 275
    move-result-wide v2

    .line 276
    sget-object v13, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 277
    .line 278
    mul-double v2, v2, v11

    .line 279
    .line 280
    double-to-long v2, v2

    .line 281
    iget-wide v13, v1, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 282
    .line 283
    cmp-long v15, v2, v13

    .line 284
    .line 285
    if-eqz v15, :cond_10

    .line 286
    .line 287
    iput-wide v2, v1, Lcom/google/android/gms/cast/MediaStatus;->H:J

    .line 288
    .line 289
    or-int/lit8 v0, v0, 0x2

    .line 290
    .line 291
    :cond_10
    or-int/lit16 v0, v0, 0x80

    .line 292
    .line 293
    :cond_11
    const-string v2, "supportedMediaCommands"

    .line 294
    .line 295
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    move-result v3

    .line 299
    if-eqz v3, :cond_12

    .line 300
    .line 301
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 302
    .line 303
    .line 304
    move-result-wide v2

    .line 305
    iget-wide v13, v1, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 306
    .line 307
    cmp-long v15, v2, v13

    .line 308
    .line 309
    if-eqz v15, :cond_12

    .line 310
    .line 311
    iput-wide v2, v1, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 312
    .line 313
    or-int/lit8 v0, v0, 0x2

    .line 314
    .line 315
    :cond_12
    const-string v2, "volume"

    .line 316
    .line 317
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_14

    .line 322
    .line 323
    if-nez p2, :cond_14

    .line 324
    .line 325
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    const-string v3, "level"

    .line 330
    .line 331
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 332
    .line 333
    .line 334
    move-result-wide v13

    .line 335
    move-wide v15, v11

    .line 336
    iget-wide v11, v1, Lcom/google/android/gms/cast/MediaStatus;->P:D

    .line 337
    .line 338
    cmpl-double v3, v13, v11

    .line 339
    .line 340
    if-eqz v3, :cond_13

    .line 341
    .line 342
    iput-wide v13, v1, Lcom/google/android/gms/cast/MediaStatus;->P:D

    .line 343
    .line 344
    or-int/lit8 v0, v0, 0x2

    .line 345
    .line 346
    :cond_13
    const-string v3, "muted"

    .line 347
    .line 348
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    iget-boolean v3, v1, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    .line 353
    .line 354
    if-eq v2, v3, :cond_15

    .line 355
    .line 356
    iput-boolean v2, v1, Lcom/google/android/gms/cast/MediaStatus;->р:Z

    .line 357
    .line 358
    or-int/lit8 v0, v0, 0x2

    .line 359
    .line 360
    goto :goto_7

    .line 361
    :cond_14
    move-wide v15, v11

    .line 362
    :cond_15
    :goto_7
    const-string v2, "activeTrackIds"

    .line 363
    .line 364
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    const/4 v11, 0x0

    .line 369
    if-eqz v3, :cond_16

    .line 370
    .line 371
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    goto :goto_8

    .line 376
    :cond_16
    move-object v2, v11

    .line 377
    :goto_8
    sget-object v3, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 378
    .line 379
    if-nez v2, :cond_17

    .line 380
    .line 381
    move-object v3, v11

    .line 382
    goto :goto_a

    .line 383
    :cond_17
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 384
    .line 385
    .line 386
    move-result v3

    .line 387
    new-array v3, v3, [J

    .line 388
    .line 389
    const/4 v12, 0x0

    .line 390
    :goto_9
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 391
    .line 392
    .line 393
    move-result v13

    .line 394
    if-ge v12, v13, :cond_18

    .line 395
    .line 396
    invoke-virtual {v2, v12}, Lorg/json/JSONArray;->getLong(I)J

    .line 397
    .line 398
    .line 399
    move-result-wide v13

    .line 400
    aput-wide v13, v3, v12

    .line 401
    .line 402
    add-int/lit8 v12, v12, 0x1

    .line 403
    .line 404
    goto :goto_9

    .line 405
    :cond_18
    :goto_a
    if-eqz v3, :cond_1a

    .line 406
    .line 407
    iget-object v2, v1, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 408
    .line 409
    if-nez v2, :cond_19

    .line 410
    .line 411
    goto :goto_c

    .line 412
    :cond_19
    array-length v12, v3

    .line 413
    array-length v2, v2

    .line 414
    if-ne v2, v12, :cond_1b

    .line 415
    .line 416
    const/4 v2, 0x0

    .line 417
    :goto_b
    array-length v12, v3

    .line 418
    if-ge v2, v12, :cond_1c

    .line 419
    .line 420
    iget-object v12, v1, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 421
    .line 422
    aget-wide v13, v12, v2

    .line 423
    .line 424
    aget-wide v17, v3, v2

    .line 425
    .line 426
    cmp-long v12, v13, v17

    .line 427
    .line 428
    if-nez v12, :cond_1b

    .line 429
    .line 430
    add-int/lit8 v2, v2, 0x1

    .line 431
    .line 432
    goto :goto_b

    .line 433
    :cond_1a
    iget-object v2, v1, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 434
    .line 435
    if-eqz v2, :cond_1c

    .line 436
    .line 437
    :cond_1b
    :goto_c
    iput-object v3, v1, Lcom/google/android/gms/cast/MediaStatus;->p:[J

    .line 438
    .line 439
    or-int/lit8 v0, v0, 0x2

    .line 440
    .line 441
    :cond_1c
    const-string v2, "customData"

    .line 442
    .line 443
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    if-eqz v3, :cond_1d

    .line 448
    .line 449
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    iput-object v2, v1, Lcom/google/android/gms/cast/MediaStatus;->o:Lorg/json/JSONObject;

    .line 454
    .line 455
    iput-object v11, v1, Lcom/google/android/gms/cast/MediaStatus;->о:Ljava/lang/String;

    .line 456
    .line 457
    or-int/lit8 v0, v0, 0x2

    .line 458
    .line 459
    :cond_1d
    const-string v2, "media"

    .line 460
    .line 461
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    if-eqz v3, :cond_20

    .line 466
    .line 467
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    new-instance v3, Lcom/google/android/gms/cast/MediaInfo;

    .line 472
    .line 473
    invoke-direct {v3, v2}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Lorg/json/JSONObject;)V

    .line 474
    .line 475
    .line 476
    iget-object v12, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 477
    .line 478
    if-eqz v12, :cond_1e

    .line 479
    .line 480
    invoke-virtual {v12, v3}, Lcom/google/android/gms/cast/MediaInfo;->equals(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v12

    .line 484
    if-nez v12, :cond_1f

    .line 485
    .line 486
    :cond_1e
    iput-object v3, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 487
    .line 488
    or-int/lit8 v0, v0, 0x2

    .line 489
    .line 490
    :cond_1f
    const-string v3, "metadata"

    .line 491
    .line 492
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 493
    .line 494
    .line 495
    move-result v2

    .line 496
    if-eqz v2, :cond_20

    .line 497
    .line 498
    or-int/lit8 v0, v0, 0x4

    .line 499
    .line 500
    :cond_20
    const-string v2, "currentItemId"

    .line 501
    .line 502
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 503
    .line 504
    .line 505
    move-result v3

    .line 506
    if-eqz v3, :cond_21

    .line 507
    .line 508
    invoke-virtual {v6, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 509
    .line 510
    .line 511
    move-result v2

    .line 512
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 513
    .line 514
    if-eq v3, v2, :cond_21

    .line 515
    .line 516
    iput v2, v1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 517
    .line 518
    or-int/lit8 v0, v0, 0x2

    .line 519
    .line 520
    :cond_21
    const-string v2, "preloadedItemId"

    .line 521
    .line 522
    invoke-virtual {v6, v2, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 527
    .line 528
    if-eq v3, v2, :cond_22

    .line 529
    .line 530
    iput v2, v1, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 531
    .line 532
    or-int/lit8 v0, v0, 0x10

    .line 533
    .line 534
    :cond_22
    const-string v2, "loadingItemId"

    .line 535
    .line 536
    invoke-virtual {v6, v2, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 537
    .line 538
    .line 539
    move-result v2

    .line 540
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 541
    .line 542
    if-eq v3, v2, :cond_23

    .line 543
    .line 544
    iput v2, v1, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 545
    .line 546
    or-int/lit8 v0, v0, 0x2

    .line 547
    .line 548
    :cond_23
    iget-object v2, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 549
    .line 550
    if-nez v2, :cond_24

    .line 551
    .line 552
    const/4 v2, -0x1

    .line 553
    goto :goto_d

    .line 554
    :cond_24
    iget v2, v2, Lcom/google/android/gms/cast/MediaInfo;->A:I

    .line 555
    .line 556
    :goto_d
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->y:I

    .line 557
    .line 558
    iget v12, v1, Lcom/google/android/gms/cast/MediaStatus;->K:I

    .line 559
    .line 560
    iget v13, v1, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 561
    .line 562
    iget-object v14, v1, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 563
    .line 564
    move-wide/from16 p1, v15

    .line 565
    .line 566
    iget-object v15, v1, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    .line 567
    .line 568
    const-string v7, "items"

    .line 569
    .line 570
    const-string v9, "repeatMode"

    .line 571
    .line 572
    if-eq v3, v5, :cond_25

    .line 573
    .line 574
    goto :goto_f

    .line 575
    :cond_25
    if-eq v12, v5, :cond_27

    .line 576
    .line 577
    if-eq v12, v10, :cond_26

    .line 578
    .line 579
    if-eq v12, v8, :cond_27

    .line 580
    .line 581
    goto :goto_e

    .line 582
    :cond_26
    if-eq v2, v10, :cond_29

    .line 583
    .line 584
    goto :goto_e

    .line 585
    :cond_27
    if-nez v13, :cond_29

    .line 586
    .line 587
    :goto_e
    iput v4, v1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 588
    .line 589
    iput v4, v1, Lcom/google/android/gms/cast/MediaStatus;->О:I

    .line 590
    .line 591
    iput v4, v1, Lcom/google/android/gms/cast/MediaStatus;->O:I

    .line 592
    .line 593
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 594
    .line 595
    .line 596
    move-result v2

    .line 597
    if-nez v2, :cond_28

    .line 598
    .line 599
    or-int/lit8 v0, v0, 0x8

    .line 600
    .line 601
    iput v4, v1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 602
    .line 603
    invoke-virtual {v14}, Ljava/util/ArrayList;->clear()V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v15}, Landroid/util/SparseArray;->clear()V

    .line 607
    .line 608
    .line 609
    move v2, v0

    .line 610
    const/16 v19, 0x1

    .line 611
    .line 612
    goto/16 :goto_1a

    .line 613
    .line 614
    :cond_28
    const/16 v19, 0x1

    .line 615
    .line 616
    goto/16 :goto_19

    .line 617
    .line 618
    :cond_29
    :goto_f
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 619
    .line 620
    .line 621
    move-result v2

    .line 622
    if-eqz v2, :cond_2b

    .line 623
    .line 624
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    invoke-static {v2}, Lׅ/yn1;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    if-nez v2, :cond_2a

    .line 633
    .line 634
    iget v2, v1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 635
    .line 636
    goto :goto_10

    .line 637
    :cond_2a
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 638
    .line 639
    .line 640
    move-result v2

    .line 641
    :goto_10
    iget v3, v1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 642
    .line 643
    if-eq v3, v2, :cond_2b

    .line 644
    .line 645
    iput v2, v1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 646
    .line 647
    const/4 v2, 0x1

    .line 648
    goto :goto_11

    .line 649
    :cond_2b
    const/4 v2, 0x0

    .line 650
    :goto_11
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 651
    .line 652
    .line 653
    move-result v3

    .line 654
    if-eqz v3, :cond_33

    .line 655
    .line 656
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 657
    .line 658
    .line 659
    move-result-object v3

    .line 660
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 661
    .line 662
    .line 663
    move-result v12

    .line 664
    new-instance v13, Landroid/util/SparseArray;

    .line 665
    .line 666
    invoke-direct {v13}, Landroid/util/SparseArray;-><init>()V

    .line 667
    .line 668
    .line 669
    const/4 v10, 0x0

    .line 670
    :goto_12
    if-ge v10, v12, :cond_2c

    .line 671
    .line 672
    invoke-virtual {v3, v10}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 673
    .line 674
    .line 675
    move-result-object v8

    .line 676
    const-string v11, "itemId"

    .line 677
    .line 678
    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 679
    .line 680
    .line 681
    move-result v8

    .line 682
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 683
    .line 684
    .line 685
    move-result-object v8

    .line 686
    invoke-virtual {v13, v10, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 687
    .line 688
    .line 689
    add-int/lit8 v10, v10, 0x1

    .line 690
    .line 691
    const/4 v8, 0x3

    .line 692
    const/4 v11, 0x0

    .line 693
    goto :goto_12

    .line 694
    :cond_2c
    new-instance v8, Ljava/util/ArrayList;

    .line 695
    .line 696
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 697
    .line 698
    .line 699
    const/4 v10, 0x0

    .line 700
    :goto_13
    if-ge v10, v12, :cond_31

    .line 701
    .line 702
    invoke-virtual {v13, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v11

    .line 706
    check-cast v11, Ljava/lang/Integer;

    .line 707
    .line 708
    const/16 v19, 0x1

    .line 709
    .line 710
    invoke-virtual {v3, v10}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 711
    .line 712
    .line 713
    move-result-object v5

    .line 714
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 715
    .line 716
    .line 717
    move-result v4

    .line 718
    invoke-virtual {v15, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 719
    .line 720
    .line 721
    move-result-object v4

    .line 722
    check-cast v4, Ljava/lang/Integer;

    .line 723
    .line 724
    if-nez v4, :cond_2d

    .line 725
    .line 726
    const/4 v4, 0x0

    .line 727
    goto :goto_14

    .line 728
    :cond_2d
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 729
    .line 730
    .line 731
    move-result v4

    .line 732
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v4

    .line 736
    check-cast v4, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 737
    .line 738
    :goto_14
    if-eqz v4, :cond_2e

    .line 739
    .line 740
    invoke-virtual {v4, v5}, Lcom/google/android/gms/cast/MediaQueueItem;->В(Lorg/json/JSONObject;)Z

    .line 741
    .line 742
    .line 743
    move-result v5

    .line 744
    or-int/2addr v2, v5

    .line 745
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 749
    .line 750
    .line 751
    move-result v4

    .line 752
    invoke-virtual {v15, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v4

    .line 756
    check-cast v4, Ljava/lang/Integer;

    .line 757
    .line 758
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 759
    .line 760
    .line 761
    move-result v4

    .line 762
    if-eq v10, v4, :cond_30

    .line 763
    .line 764
    :goto_15
    const/4 v2, 0x1

    .line 765
    goto :goto_16

    .line 766
    :cond_2e
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 767
    .line 768
    .line 769
    move-result v2

    .line 770
    iget v4, v1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 771
    .line 772
    if-ne v2, v4, :cond_2f

    .line 773
    .line 774
    iget-object v2, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 775
    .line 776
    if-eqz v2, :cond_2f

    .line 777
    .line 778
    new-instance v4, Lׅ/ul0;

    .line 779
    .line 780
    invoke-direct {v4, v2}, Lׅ/ul0;-><init>(Lcom/google/android/gms/cast/MediaInfo;)V

    .line 781
    .line 782
    .line 783
    invoke-virtual {v4}, Lׅ/ul0;->X()Lcom/google/android/gms/cast/MediaQueueItem;

    .line 784
    .line 785
    .line 786
    move-result-object v2

    .line 787
    invoke-virtual {v2, v5}, Lcom/google/android/gms/cast/MediaQueueItem;->В(Lorg/json/JSONObject;)Z

    .line 788
    .line 789
    .line 790
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 791
    .line 792
    .line 793
    goto :goto_15

    .line 794
    :cond_2f
    new-instance v2, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 795
    .line 796
    invoke-direct {v2, v5}, Lcom/google/android/gms/cast/MediaQueueItem;-><init>(Lorg/json/JSONObject;)V

    .line 797
    .line 798
    .line 799
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 800
    .line 801
    .line 802
    goto :goto_15

    .line 803
    :cond_30
    :goto_16
    add-int/lit8 v10, v10, 0x1

    .line 804
    .line 805
    const/4 v4, 0x0

    .line 806
    const/4 v5, 0x1

    .line 807
    goto :goto_13

    .line 808
    :cond_31
    const/16 v19, 0x1

    .line 809
    .line 810
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 811
    .line 812
    .line 813
    move-result v3

    .line 814
    if-eq v3, v12, :cond_32

    .line 815
    .line 816
    const/4 v3, 0x0

    .line 817
    goto :goto_17

    .line 818
    :cond_32
    const/4 v3, 0x1

    .line 819
    :goto_17
    xor-int/lit8 v3, v3, 0x1

    .line 820
    .line 821
    or-int/2addr v2, v3

    .line 822
    invoke-virtual {v1, v8}, Lcom/google/android/gms/cast/MediaStatus;->B(Ljava/util/List;)V

    .line 823
    .line 824
    .line 825
    goto :goto_18

    .line 826
    :cond_33
    const/16 v19, 0x1

    .line 827
    .line 828
    :goto_18
    if-eqz v2, :cond_34

    .line 829
    .line 830
    or-int/lit8 v0, v0, 0x8

    .line 831
    .line 832
    :cond_34
    :goto_19
    move v2, v0

    .line 833
    :goto_1a
    const-string v0, "breakStatus"

    .line 834
    .line 835
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 836
    .line 837
    .line 838
    move-result-object v0

    .line 839
    sget-object v3, Lcom/google/android/gms/cast/AdBreakStatus;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 840
    .line 841
    const-wide/16 v3, -0x1

    .line 842
    .line 843
    if-nez v0, :cond_36

    .line 844
    .line 845
    :cond_35
    :goto_1b
    const/4 v0, 0x0

    .line 846
    goto :goto_1c

    .line 847
    :cond_36
    const-string v5, "currentBreakTime"

    .line 848
    .line 849
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 850
    .line 851
    .line 852
    move-result v8

    .line 853
    if-eqz v8, :cond_35

    .line 854
    .line 855
    const-string v8, "currentBreakClipTime"

    .line 856
    .line 857
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 858
    .line 859
    .line 860
    move-result v10

    .line 861
    if-nez v10, :cond_37

    .line 862
    .line 863
    goto :goto_1b

    .line 864
    :cond_37
    :try_start_1
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 865
    .line 866
    .line 867
    move-result-wide v10

    .line 868
    sget-object v5, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 869
    .line 870
    const-wide/16 v12, 0x3e8

    .line 871
    .line 872
    mul-long v22, v10, v12

    .line 873
    .line 874
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 875
    .line 876
    .line 877
    move-result-wide v10

    .line 878
    mul-long v24, v10, v12

    .line 879
    .line 880
    const-string v5, "breakId"

    .line 881
    .line 882
    invoke-static {v0, v5}, Lׅ/sj;->В(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v26

    .line 886
    const-string v5, "breakClipId"

    .line 887
    .line 888
    invoke-static {v0, v5}, Lׅ/sj;->В(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v27

    .line 892
    const-string v5, "whenSkippable"

    .line 893
    .line 894
    invoke-virtual {v0, v5, v3, v4}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 895
    .line 896
    .line 897
    move-result-wide v10

    .line 898
    cmp-long v0, v10, v3

    .line 899
    .line 900
    if-eqz v0, :cond_38

    .line 901
    .line 902
    mul-long v10, v10, v12

    .line 903
    .line 904
    :cond_38
    move-wide/from16 v28, v10

    .line 905
    .line 906
    new-instance v21, Lcom/google/android/gms/cast/AdBreakStatus;

    .line 907
    .line 908
    invoke-direct/range {v21 .. v29}, Lcom/google/android/gms/cast/AdBreakStatus;-><init>(JJLjava/lang/String;Ljava/lang/String;J)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 909
    .line 910
    .line 911
    move-object/from16 v0, v21

    .line 912
    .line 913
    goto :goto_1c

    .line 914
    :catch_1
    move-exception v0

    .line 915
    sget-object v5, Lcom/google/android/gms/cast/AdBreakStatus;->K:Lׅ/zm0;

    .line 916
    .line 917
    const/4 v8, 0x0

    .line 918
    new-array v10, v8, [Ljava/lang/Object;

    .line 919
    .line 920
    iget-object v8, v5, Lׅ/zm0;->В:Ljava/lang/String;

    .line 921
    .line 922
    const-string v11, "Error while creating an AdBreakClipInfo from JSON"

    .line 923
    .line 924
    invoke-virtual {v5, v11, v10}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object v5

    .line 928
    invoke-static {v8, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 929
    .line 930
    .line 931
    goto :goto_1b

    .line 932
    :goto_1c
    iget-object v5, v1, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    .line 933
    .line 934
    if-nez v5, :cond_39

    .line 935
    .line 936
    if-nez v0, :cond_3a

    .line 937
    .line 938
    :cond_39
    if-eqz v5, :cond_3d

    .line 939
    .line 940
    invoke-virtual {v5, v0}, Lcom/google/android/gms/cast/AdBreakStatus;->equals(Ljava/lang/Object;)Z

    .line 941
    .line 942
    .line 943
    move-result v5

    .line 944
    if-nez v5, :cond_3d

    .line 945
    .line 946
    :cond_3a
    if-eqz v0, :cond_3c

    .line 947
    .line 948
    iget-object v5, v0, Lcom/google/android/gms/cast/AdBreakStatus;->X:Ljava/lang/String;

    .line 949
    .line 950
    if-nez v5, :cond_3b

    .line 951
    .line 952
    iget-object v5, v0, Lcom/google/android/gms/cast/AdBreakStatus;->x:Ljava/lang/String;

    .line 953
    .line 954
    if-eqz v5, :cond_3c

    .line 955
    .line 956
    :cond_3b
    const/4 v5, 0x1

    .line 957
    goto :goto_1d

    .line 958
    :cond_3c
    const/4 v5, 0x0

    .line 959
    :goto_1d
    iput-boolean v5, v1, Lcom/google/android/gms/cast/MediaStatus;->c:Z

    .line 960
    .line 961
    iput-object v0, v1, Lcom/google/android/gms/cast/MediaStatus;->с:Lcom/google/android/gms/cast/AdBreakStatus;

    .line 962
    .line 963
    or-int/lit8 v2, v2, 0x20

    .line 964
    .line 965
    :cond_3d
    const-string v0, "videoInfo"

    .line 966
    .line 967
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 968
    .line 969
    .line 970
    move-result-object v0

    .line 971
    sget-object v5, Lcom/google/android/gms/cast/VideoInfo;->x:Lׅ/zm0;

    .line 972
    .line 973
    if-nez v0, :cond_3e

    .line 974
    .line 975
    :goto_1e
    const/4 v10, 0x0

    .line 976
    goto/16 :goto_21

    .line 977
    .line 978
    :cond_3e
    :try_start_2
    const-string v8, "hdrType"

    .line 979
    .line 980
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v8

    .line 984
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 985
    .line 986
    .line 987
    move-result v10
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 988
    const/16 v11, 0xc92

    .line 989
    .line 990
    if-eq v10, v11, :cond_42

    .line 991
    .line 992
    const v11, 0x192f6

    .line 993
    .line 994
    .line 995
    if-eq v10, v11, :cond_41

    .line 996
    .line 997
    const v11, 0x1bc41

    .line 998
    .line 999
    .line 1000
    if-eq v10, v11, :cond_40

    .line 1001
    .line 1002
    const v11, 0x5e8b395

    .line 1003
    .line 1004
    .line 1005
    if-eq v10, v11, :cond_3f

    .line 1006
    .line 1007
    goto :goto_1f

    .line 1008
    :cond_3f
    const-string v10, "hdr10"

    .line 1009
    .line 1010
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1011
    .line 1012
    .line 1013
    move-result v10

    .line 1014
    if-eqz v10, :cond_43

    .line 1015
    .line 1016
    const/4 v8, 0x2

    .line 1017
    goto :goto_20

    .line 1018
    :cond_40
    const-string v10, "sdr"

    .line 1019
    .line 1020
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1021
    .line 1022
    .line 1023
    move-result v10

    .line 1024
    if-eqz v10, :cond_43

    .line 1025
    .line 1026
    const/4 v8, 0x1

    .line 1027
    goto :goto_20

    .line 1028
    :cond_41
    const-string v10, "hdr"

    .line 1029
    .line 1030
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v10

    .line 1034
    if-eqz v10, :cond_43

    .line 1035
    .line 1036
    const/4 v8, 0x4

    .line 1037
    goto :goto_20

    .line 1038
    :cond_42
    const-string v10, "dv"

    .line 1039
    .line 1040
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1041
    .line 1042
    .line 1043
    move-result v10

    .line 1044
    if-eqz v10, :cond_43

    .line 1045
    .line 1046
    const/4 v8, 0x3

    .line 1047
    goto :goto_20

    .line 1048
    :cond_43
    :goto_1f
    :try_start_3
    const-string v10, "Unknown HDR type: %s"

    .line 1049
    .line 1050
    const/4 v11, 0x1

    .line 1051
    new-array v12, v11, [Ljava/lang/Object;

    .line 1052
    .line 1053
    const/16 v20, 0x0

    .line 1054
    .line 1055
    aput-object v8, v12, v20

    .line 1056
    .line 1057
    invoke-virtual {v5, v10, v12}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1058
    .line 1059
    .line 1060
    const/4 v8, 0x0

    .line 1061
    :goto_20
    new-instance v10, Lcom/google/android/gms/cast/VideoInfo;

    .line 1062
    .line 1063
    const-string v11, "width"

    .line 1064
    .line 1065
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1066
    .line 1067
    .line 1068
    move-result v11

    .line 1069
    const-string v12, "height"

    .line 1070
    .line 1071
    invoke-virtual {v0, v12}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1072
    .line 1073
    .line 1074
    move-result v0

    .line 1075
    invoke-direct {v10, v11, v0, v8}, Lcom/google/android/gms/cast/VideoInfo;-><init>(III)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 1076
    .line 1077
    .line 1078
    goto :goto_21

    .line 1079
    :catch_2
    move-exception v0

    .line 1080
    const/4 v8, 0x0

    .line 1081
    new-array v10, v8, [Ljava/lang/Object;

    .line 1082
    .line 1083
    const-string v8, "Error while creating a VideoInfo instance from JSON"

    .line 1084
    .line 1085
    invoke-virtual {v5, v0, v8, v10}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1086
    .line 1087
    .line 1088
    goto :goto_1e

    .line 1089
    :goto_21
    iget-object v0, v1, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    .line 1090
    .line 1091
    if-nez v0, :cond_44

    .line 1092
    .line 1093
    if-nez v10, :cond_45

    .line 1094
    .line 1095
    :cond_44
    if-eqz v0, :cond_46

    .line 1096
    .line 1097
    invoke-virtual {v0, v10}, Lcom/google/android/gms/cast/VideoInfo;->equals(Ljava/lang/Object;)Z

    .line 1098
    .line 1099
    .line 1100
    move-result v0

    .line 1101
    if-nez v0, :cond_46

    .line 1102
    .line 1103
    :cond_45
    iput-object v10, v1, Lcom/google/android/gms/cast/MediaStatus;->a:Lcom/google/android/gms/cast/VideoInfo;

    .line 1104
    .line 1105
    or-int/lit8 v2, v2, 0x40

    .line 1106
    .line 1107
    :cond_46
    const-string v0, "breakInfo"

    .line 1108
    .line 1109
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1110
    .line 1111
    .line 1112
    move-result v5

    .line 1113
    if-eqz v5, :cond_47

    .line 1114
    .line 1115
    iget-object v5, v1, Lcom/google/android/gms/cast/MediaStatus;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 1116
    .line 1117
    if-eqz v5, :cond_47

    .line 1118
    .line 1119
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v0

    .line 1123
    invoke-virtual {v5, v0}, Lcom/google/android/gms/cast/MediaInfo;->B(Lorg/json/JSONObject;)V

    .line 1124
    .line 1125
    .line 1126
    or-int/lit8 v2, v2, 0x2

    .line 1127
    .line 1128
    :cond_47
    const-string v0, "queueData"

    .line 1129
    .line 1130
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1131
    .line 1132
    .line 1133
    move-result v5

    .line 1134
    if-eqz v5, :cond_56

    .line 1135
    .line 1136
    new-instance v5, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1137
    .line 1138
    invoke-direct {v5}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1139
    .line 1140
    .line 1141
    const/4 v8, 0x0

    .line 1142
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1143
    .line 1144
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1145
    .line 1146
    const/4 v10, 0x0

    .line 1147
    iput v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1148
    .line 1149
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1150
    .line 1151
    iput v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1152
    .line 1153
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1154
    .line 1155
    iput v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1156
    .line 1157
    iput-wide v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1158
    .line 1159
    iput-boolean v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1160
    .line 1161
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v0

    .line 1165
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1166
    .line 1167
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1168
    .line 1169
    iput v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1170
    .line 1171
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1172
    .line 1173
    iput v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1174
    .line 1175
    iput-object v8, v5, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1176
    .line 1177
    iput v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1178
    .line 1179
    iput-wide v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1180
    .line 1181
    iput-boolean v10, v5, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1182
    .line 1183
    if-nez v0, :cond_48

    .line 1184
    .line 1185
    goto/16 :goto_28

    .line 1186
    .line 1187
    :cond_48
    const-string v3, "id"

    .line 1188
    .line 1189
    invoke-static {v0, v3}, Lׅ/sj;->В(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v3

    .line 1193
    iput-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1194
    .line 1195
    const-string v3, "entity"

    .line 1196
    .line 1197
    invoke-static {v0, v3}, Lׅ/sj;->В(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v3

    .line 1201
    iput-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1202
    .line 1203
    const-string v3, "queueType"

    .line 1204
    .line 1205
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v3

    .line 1209
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 1210
    .line 1211
    .line 1212
    move-result v4

    .line 1213
    sparse-switch v4, :sswitch_data_0

    .line 1214
    .line 1215
    .line 1216
    goto :goto_23

    .line 1217
    :sswitch_0
    const-string v4, "LIVE_TV"

    .line 1218
    .line 1219
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1220
    .line 1221
    .line 1222
    move-result v3

    .line 1223
    if-eqz v3, :cond_49

    .line 1224
    .line 1225
    const/16 v3, 0x8

    .line 1226
    .line 1227
    :goto_22
    iput v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1228
    .line 1229
    goto :goto_23

    .line 1230
    :sswitch_1
    const-string v4, "VIDEO_PLAYLIST"

    .line 1231
    .line 1232
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1233
    .line 1234
    .line 1235
    move-result v3

    .line 1236
    if-eqz v3, :cond_49

    .line 1237
    .line 1238
    const/4 v3, 0x7

    .line 1239
    goto :goto_22

    .line 1240
    :sswitch_2
    const-string v4, "MOVIE"

    .line 1241
    .line 1242
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1243
    .line 1244
    .line 1245
    move-result v3

    .line 1246
    if-eqz v3, :cond_49

    .line 1247
    .line 1248
    const/16 v3, 0x9

    .line 1249
    .line 1250
    goto :goto_22

    .line 1251
    :sswitch_3
    const-string v4, "ALBUM"

    .line 1252
    .line 1253
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v3

    .line 1257
    if-eqz v3, :cond_49

    .line 1258
    .line 1259
    const/4 v11, 0x1

    .line 1260
    iput v11, v5, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1261
    .line 1262
    goto :goto_23

    .line 1263
    :sswitch_4
    const-string v4, "TV_SERIES"

    .line 1264
    .line 1265
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1266
    .line 1267
    .line 1268
    move-result v3

    .line 1269
    if-eqz v3, :cond_49

    .line 1270
    .line 1271
    const/4 v3, 0x6

    .line 1272
    goto :goto_22

    .line 1273
    :sswitch_5
    const-string v4, "AUDIOBOOK"

    .line 1274
    .line 1275
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1276
    .line 1277
    .line 1278
    move-result v3

    .line 1279
    if-eqz v3, :cond_49

    .line 1280
    .line 1281
    const/4 v3, 0x3

    .line 1282
    goto :goto_22

    .line 1283
    :sswitch_6
    const-string v4, "PLAYLIST"

    .line 1284
    .line 1285
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1286
    .line 1287
    .line 1288
    move-result v3

    .line 1289
    if-eqz v3, :cond_49

    .line 1290
    .line 1291
    const/4 v3, 0x2

    .line 1292
    goto :goto_22

    .line 1293
    :sswitch_7
    const-string v4, "RADIO_STATION"

    .line 1294
    .line 1295
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1296
    .line 1297
    .line 1298
    move-result v3

    .line 1299
    if-eqz v3, :cond_49

    .line 1300
    .line 1301
    const/4 v3, 0x4

    .line 1302
    goto :goto_22

    .line 1303
    :sswitch_8
    const-string v4, "PODCAST_SERIES"

    .line 1304
    .line 1305
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1306
    .line 1307
    .line 1308
    move-result v3

    .line 1309
    if-eqz v3, :cond_49

    .line 1310
    .line 1311
    const/4 v3, 0x5

    .line 1312
    goto :goto_22

    .line 1313
    :cond_49
    :goto_23
    const-string v3, "name"

    .line 1314
    .line 1315
    invoke-static {v0, v3}, Lׅ/sj;->В(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v3

    .line 1319
    iput-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1320
    .line 1321
    const-string v3, "containerMetadata"

    .line 1322
    .line 1323
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1324
    .line 1325
    .line 1326
    move-result v4

    .line 1327
    if-eqz v4, :cond_4a

    .line 1328
    .line 1329
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1330
    .line 1331
    .line 1332
    move-result-object v3

    .line 1333
    move-object v8, v3

    .line 1334
    goto :goto_24

    .line 1335
    :cond_4a
    const/4 v8, 0x0

    .line 1336
    :goto_24
    if-eqz v8, :cond_51

    .line 1337
    .line 1338
    new-instance v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1339
    .line 1340
    invoke-direct {v3}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1341
    .line 1342
    .line 1343
    const/4 v10, 0x0

    .line 1344
    iput v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1345
    .line 1346
    const/4 v4, 0x0

    .line 1347
    iput-object v4, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->A:Ljava/lang/String;

    .line 1348
    .line 1349
    iput-object v4, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->X:Ljava/util/List;

    .line 1350
    .line 1351
    iput-object v4, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->x:Ljava/util/List;

    .line 1352
    .line 1353
    const-wide/16 v10, 0x0

    .line 1354
    .line 1355
    iput-wide v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1356
    .line 1357
    const-string v4, "containerType"

    .line 1358
    .line 1359
    const-string v10, ""

    .line 1360
    .line 1361
    invoke-virtual {v8, v4, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v4

    .line 1365
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 1366
    .line 1367
    .line 1368
    move-result v10

    .line 1369
    const v11, 0x69a7c1

    .line 1370
    .line 1371
    .line 1372
    if-eq v10, v11, :cond_4c

    .line 1373
    .line 1374
    const v11, 0x316473d9

    .line 1375
    .line 1376
    .line 1377
    if-eq v10, v11, :cond_4b

    .line 1378
    .line 1379
    goto :goto_25

    .line 1380
    :cond_4b
    const-string v10, "GENERIC_CONTAINER"

    .line 1381
    .line 1382
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1383
    .line 1384
    .line 1385
    move-result v4

    .line 1386
    if-eqz v4, :cond_4d

    .line 1387
    .line 1388
    const/4 v10, 0x0

    .line 1389
    iput v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1390
    .line 1391
    goto :goto_25

    .line 1392
    :cond_4c
    const-string v10, "AUDIOBOOK_CONTAINER"

    .line 1393
    .line 1394
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1395
    .line 1396
    .line 1397
    move-result v4

    .line 1398
    if-eqz v4, :cond_4d

    .line 1399
    .line 1400
    const/4 v11, 0x1

    .line 1401
    iput v11, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1402
    .line 1403
    :cond_4d
    :goto_25
    const-string v4, "title"

    .line 1404
    .line 1405
    invoke-static {v8, v4}, Lׅ/sj;->В(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v4

    .line 1409
    iput-object v4, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->A:Ljava/lang/String;

    .line 1410
    .line 1411
    const-string v4, "sections"

    .line 1412
    .line 1413
    invoke-virtual {v8, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v4

    .line 1417
    if-eqz v4, :cond_4f

    .line 1418
    .line 1419
    new-instance v10, Ljava/util/ArrayList;

    .line 1420
    .line 1421
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1422
    .line 1423
    .line 1424
    iput-object v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->X:Ljava/util/List;

    .line 1425
    .line 1426
    const/4 v11, 0x0

    .line 1427
    :goto_26
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 1428
    .line 1429
    .line 1430
    move-result v12

    .line 1431
    if-ge v11, v12, :cond_4f

    .line 1432
    .line 1433
    invoke-virtual {v4, v11}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v12

    .line 1437
    if-eqz v12, :cond_4e

    .line 1438
    .line 1439
    new-instance v13, Lcom/google/android/gms/cast/MediaMetadata;

    .line 1440
    .line 1441
    invoke-direct {v13}, Lcom/google/android/gms/cast/MediaMetadata;-><init>()V

    .line 1442
    .line 1443
    .line 1444
    invoke-virtual {v13, v12}, Lcom/google/android/gms/cast/MediaMetadata;->A(Lorg/json/JSONObject;)V

    .line 1445
    .line 1446
    .line 1447
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1448
    .line 1449
    .line 1450
    :cond_4e
    add-int/lit8 v11, v11, 0x1

    .line 1451
    .line 1452
    goto :goto_26

    .line 1453
    :cond_4f
    const-string v4, "containerImages"

    .line 1454
    .line 1455
    invoke-virtual {v8, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v4

    .line 1459
    if-eqz v4, :cond_50

    .line 1460
    .line 1461
    new-instance v10, Ljava/util/ArrayList;

    .line 1462
    .line 1463
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1464
    .line 1465
    .line 1466
    iput-object v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->x:Ljava/util/List;

    .line 1467
    .line 1468
    invoke-static {v10, v4}, Lׅ/od2;->А(Ljava/util/List;Lorg/json/JSONArray;)V

    .line 1469
    .line 1470
    .line 1471
    :cond_50
    iget-wide v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1472
    .line 1473
    const-string v4, "containerDuration"

    .line 1474
    .line 1475
    invoke-virtual {v8, v4, v10, v11}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 1476
    .line 1477
    .line 1478
    move-result-wide v10

    .line 1479
    iput-wide v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1480
    .line 1481
    new-instance v4, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1482
    .line 1483
    invoke-direct {v4}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1484
    .line 1485
    .line 1486
    iget v8, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1487
    .line 1488
    iput v8, v4, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->B:I

    .line 1489
    .line 1490
    iget-object v8, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->A:Ljava/lang/String;

    .line 1491
    .line 1492
    iput-object v8, v4, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->A:Ljava/lang/String;

    .line 1493
    .line 1494
    iget-object v8, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->X:Ljava/util/List;

    .line 1495
    .line 1496
    iput-object v8, v4, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->X:Ljava/util/List;

    .line 1497
    .line 1498
    iget-object v8, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->x:Ljava/util/List;

    .line 1499
    .line 1500
    iput-object v8, v4, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->x:Ljava/util/List;

    .line 1501
    .line 1502
    iget-wide v10, v3, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1503
    .line 1504
    iput-wide v10, v4, Lcom/google/android/gms/cast/MediaQueueContainerMetadata;->y:D

    .line 1505
    .line 1506
    iput-object v4, v5, Lcom/google/android/gms/cast/MediaQueueData;->y:Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1507
    .line 1508
    :cond_51
    invoke-virtual {v0, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v3

    .line 1512
    invoke-static {v3}, Lׅ/yn1;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v3

    .line 1516
    if-eqz v3, :cond_52

    .line 1517
    .line 1518
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 1519
    .line 1520
    .line 1521
    move-result v3

    .line 1522
    iput v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1523
    .line 1524
    :cond_52
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1525
    .line 1526
    .line 1527
    move-result-object v3

    .line 1528
    if-eqz v3, :cond_54

    .line 1529
    .line 1530
    new-instance v4, Ljava/util/ArrayList;

    .line 1531
    .line 1532
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1533
    .line 1534
    .line 1535
    iput-object v4, v5, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1536
    .line 1537
    const/4 v8, 0x0

    .line 1538
    :goto_27
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 1539
    .line 1540
    .line 1541
    move-result v7

    .line 1542
    if-ge v8, v7, :cond_54

    .line 1543
    .line 1544
    invoke-virtual {v3, v8}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v7

    .line 1548
    if-eqz v7, :cond_53

    .line 1549
    .line 1550
    :try_start_4
    new-instance v9, Lcom/google/android/gms/cast/MediaQueueItem;

    .line 1551
    .line 1552
    invoke-direct {v9, v7}, Lcom/google/android/gms/cast/MediaQueueItem;-><init>(Lorg/json/JSONObject;)V

    .line 1553
    .line 1554
    .line 1555
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 1556
    .line 1557
    .line 1558
    :catch_3
    :cond_53
    add-int/lit8 v8, v8, 0x1

    .line 1559
    .line 1560
    goto :goto_27

    .line 1561
    :cond_54
    iget v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1562
    .line 1563
    const-string v4, "startIndex"

    .line 1564
    .line 1565
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 1566
    .line 1567
    .line 1568
    move-result v3

    .line 1569
    iput v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1570
    .line 1571
    const-string v3, "startTime"

    .line 1572
    .line 1573
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1574
    .line 1575
    .line 1576
    move-result v4

    .line 1577
    if-eqz v4, :cond_55

    .line 1578
    .line 1579
    iget-wide v7, v5, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1580
    .line 1581
    long-to-double v7, v7

    .line 1582
    invoke-virtual {v0, v3, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 1583
    .line 1584
    .line 1585
    move-result-wide v3

    .line 1586
    mul-double v3, v3, p1

    .line 1587
    .line 1588
    double-to-long v3, v3

    .line 1589
    iput-wide v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1590
    .line 1591
    :cond_55
    const-string v3, "shuffle"

    .line 1592
    .line 1593
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1594
    .line 1595
    .line 1596
    move-result v0

    .line 1597
    iput-boolean v0, v5, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1598
    .line 1599
    :goto_28
    new-instance v0, Lcom/google/android/gms/cast/MediaQueueData;

    .line 1600
    .line 1601
    invoke-direct {v0}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 1602
    .line 1603
    .line 1604
    iget-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1605
    .line 1606
    iput-object v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->B:Ljava/lang/String;

    .line 1607
    .line 1608
    iget-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1609
    .line 1610
    iput-object v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->A:Ljava/lang/String;

    .line 1611
    .line 1612
    iget v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1613
    .line 1614
    iput v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->X:I

    .line 1615
    .line 1616
    iget-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1617
    .line 1618
    iput-object v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->x:Ljava/lang/String;

    .line 1619
    .line 1620
    iget-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->y:Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1621
    .line 1622
    iput-object v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->y:Lcom/google/android/gms/cast/MediaQueueContainerMetadata;

    .line 1623
    .line 1624
    iget v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1625
    .line 1626
    iput v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->K:I

    .line 1627
    .line 1628
    iget-object v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1629
    .line 1630
    iput-object v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->H:Ljava/util/List;

    .line 1631
    .line 1632
    iget v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1633
    .line 1634
    iput v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->Р:I

    .line 1635
    .line 1636
    iget-wide v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1637
    .line 1638
    iput-wide v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->P:J

    .line 1639
    .line 1640
    iget-boolean v3, v5, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1641
    .line 1642
    iput-boolean v3, v0, Lcom/google/android/gms/cast/MediaQueueData;->р:Z

    .line 1643
    .line 1644
    iput-object v0, v1, Lcom/google/android/gms/cast/MediaStatus;->d:Lcom/google/android/gms/cast/MediaQueueData;

    .line 1645
    .line 1646
    iget-boolean v0, v1, Lcom/google/android/gms/cast/MediaStatus;->e:Z

    .line 1647
    .line 1648
    if-eq v0, v3, :cond_56

    .line 1649
    .line 1650
    iput-boolean v3, v1, Lcom/google/android/gms/cast/MediaStatus;->e:Z

    .line 1651
    .line 1652
    or-int/lit8 v2, v2, 0x8

    .line 1653
    .line 1654
    :cond_56
    const-string v0, "liveSeekableRange"

    .line 1655
    .line 1656
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v3

    .line 1660
    if-eqz v3, :cond_5a

    .line 1661
    .line 1662
    const/16 v18, 0x2

    .line 1663
    .line 1664
    or-int/lit8 v2, v2, 0x2

    .line 1665
    .line 1666
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1667
    .line 1668
    .line 1669
    move-result-object v0

    .line 1670
    sget-object v3, Lcom/google/android/gms/cast/MediaLiveSeekableRange;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1671
    .line 1672
    if-nez v0, :cond_58

    .line 1673
    .line 1674
    :cond_57
    :goto_29
    const/4 v11, 0x0

    .line 1675
    goto :goto_2a

    .line 1676
    :cond_58
    const-string v3, "start"

    .line 1677
    .line 1678
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1679
    .line 1680
    .line 1681
    move-result v4

    .line 1682
    if-eqz v4, :cond_57

    .line 1683
    .line 1684
    const-string v4, "end"

    .line 1685
    .line 1686
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1687
    .line 1688
    .line 1689
    move-result v5

    .line 1690
    if-nez v5, :cond_59

    .line 1691
    .line 1692
    goto :goto_29

    .line 1693
    :cond_59
    :try_start_5
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 1694
    .line 1695
    .line 1696
    move-result-wide v5

    .line 1697
    sget-object v3, Lׅ/sj;->В:Ljava/util/regex/Pattern;

    .line 1698
    .line 1699
    mul-double v5, v5, p1

    .line 1700
    .line 1701
    double-to-long v8, v5

    .line 1702
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 1703
    .line 1704
    .line 1705
    move-result-wide v3

    .line 1706
    mul-double v3, v3, p1

    .line 1707
    .line 1708
    double-to-long v10, v3

    .line 1709
    const-string v3, "isMovingWindow"

    .line 1710
    .line 1711
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1712
    .line 1713
    .line 1714
    move-result v12

    .line 1715
    const-string v3, "isLiveDone"

    .line 1716
    .line 1717
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1718
    .line 1719
    .line 1720
    move-result v13

    .line 1721
    new-instance v7, Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 1722
    .line 1723
    invoke-direct/range {v7 .. v13}, Lcom/google/android/gms/cast/MediaLiveSeekableRange;-><init>(JJZZ)V
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_4

    .line 1724
    .line 1725
    .line 1726
    move-object v11, v7

    .line 1727
    goto :goto_2a

    .line 1728
    :catch_4
    sget-object v3, Lcom/google/android/gms/cast/MediaLiveSeekableRange;->y:Lׅ/zm0;

    .line 1729
    .line 1730
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1731
    .line 1732
    .line 1733
    move-result-object v0

    .line 1734
    const-string v4, "Ignoring Malformed MediaLiveSeekableRange: "

    .line 1735
    .line 1736
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1737
    .line 1738
    .line 1739
    move-result-object v0

    .line 1740
    const/4 v10, 0x0

    .line 1741
    new-array v4, v10, [Ljava/lang/Object;

    .line 1742
    .line 1743
    iget-object v5, v3, Lׅ/zm0;->В:Ljava/lang/String;

    .line 1744
    .line 1745
    invoke-virtual {v3, v0, v4}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1746
    .line 1747
    .line 1748
    move-result-object v0

    .line 1749
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1750
    .line 1751
    .line 1752
    goto :goto_29

    .line 1753
    :goto_2a
    iput-object v11, v1, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 1754
    .line 1755
    goto :goto_2b

    .line 1756
    :cond_5a
    iget-object v0, v1, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 1757
    .line 1758
    if-eqz v0, :cond_5b

    .line 1759
    .line 1760
    or-int/lit8 v2, v2, 0x2

    .line 1761
    .line 1762
    :cond_5b
    const/4 v4, 0x0

    .line 1763
    iput-object v4, v1, Lcom/google/android/gms/cast/MediaStatus;->b:Lcom/google/android/gms/cast/MediaLiveSeekableRange;

    .line 1764
    .line 1765
    :goto_2b
    return v2

    .line 1766
    nop

    .line 1767
    :sswitch_data_0
    .sparse-switch
        -0x6b79e7ce -> :sswitch_8
        -0x68d6bb50 -> :sswitch_7
        -0x61538e2e -> :sswitch_6
        -0x4ea9f461 -> :sswitch_5
        -0x40e1912c -> :sswitch_4
        0x3b7864f -> :sswitch_3
        0x4624710 -> :sswitch_2
        0x176e3d36 -> :sswitch_1
        0x35c80eb5 -> :sswitch_0
    .end sparse-switch
.end method
