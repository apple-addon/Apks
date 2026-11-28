.class public final Lcom/google/android/gms/internal/play_billing/O1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/T1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/internal/play_billing/T1<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final j:[I

.field public static final k:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Lcom/google/android/gms/internal/play_billing/L1;

.field public final f:Z

.field public final g:[I

.field public final h:I

.field public final i:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/android/gms/internal/play_billing/O1;->j:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k2;->e()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/play_billing/L1;[IIILGj/r;Lcom/google/android/gms/internal/play_billing/e1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/play_billing/O1;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/google/android/gms/internal/play_billing/O1;->d:I

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    if-eqz p10, :cond_0

    .line 14
    .line 15
    instance-of p2, p5, Lcom/google/android/gms/internal/play_billing/m1;

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    :cond_0
    iput-boolean p1, p0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 21
    .line 22
    iput-object p6, p0, Lcom/google/android/gms/internal/play_billing/O1;->g:[I

    .line 23
    .line 24
    iput p7, p0, Lcom/google/android/gms/internal/play_billing/O1;->h:I

    .line 25
    .line 26
    iput p8, p0, Lcom/google/android/gms/internal/play_billing/O1;->i:I

    .line 27
    .line 28
    iput-object p5, p0, Lcom/google/android/gms/internal/play_billing/O1;->e:Lcom/google/android/gms/internal/play_billing/L1;

    .line 29
    .line 30
    return-void
.end method

.method public static B(JLjava/lang/Object;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public static G(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 6

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    return-object v4

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-string v3, "Field "

    .line 42
    .line 43
    const-string v4, " for "

    .line 44
    .line 45
    const-string v5, " not found. Known fields are "

    .line 46
    .line 47
    invoke-static {v3, p1, v4, p0, v5}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v2, p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw v2
.end method

.method public static r(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/p1;->g()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static final t([BIILcom/google/android/gms/internal/play_billing/r2;Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/N0;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/r2;->zza:Lcom/google/android/gms/internal/play_billing/r2;

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    packed-switch p3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    :pswitch_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 11
    .line 12
    const-string p1, "unsupported field type."

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_1
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    iget-wide p1, p5, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 23
    .line 24
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/V0;->b(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_2
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    iget p1, p5, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 40
    .line 41
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/V0;->a(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 50
    .line 51
    return p0

    .line 52
    :pswitch_3
    invoke-static {p0, p1, p5}, Lcom/google/android/gms/internal/play_billing/O0;->a([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0

    .line 57
    :pswitch_4
    sget-object p3, Lcom/google/android/gms/internal/play_billing/Q1;->b:Lcom/google/android/gms/internal/play_billing/Q1;

    .line 58
    .line 59
    invoke-virtual {p3, p4}, Lcom/google/android/gms/internal/play_billing/Q1;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/T1;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v2, p0

    .line 68
    move v3, p1

    .line 69
    move v4, p2

    .line 70
    move-object v5, p5

    .line 71
    invoke-static/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O0;->l(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIILcom/google/android/gms/internal/play_billing/N0;)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-interface {v1, v0}, Lcom/google/android/gms/internal/play_billing/T1;->a(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 79
    .line 80
    return p0

    .line 81
    :pswitch_5
    move-object v2, p0

    .line 82
    move v3, p1

    .line 83
    move-object v5, p5

    .line 84
    invoke-static {v2, v3, v5}, Lcom/google/android/gms/internal/play_billing/O0;->e([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    return p0

    .line 89
    :pswitch_6
    move-object v2, p0

    .line 90
    move v3, p1

    .line 91
    move-object v5, p5

    .line 92
    invoke-static {v2, v3, v5}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    iget-wide p1, v5, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 97
    .line 98
    const-wide/16 p3, 0x0

    .line 99
    .line 100
    cmp-long p1, p1, p3

    .line 101
    .line 102
    if-eqz p1, :cond_0

    .line 103
    .line 104
    const/4 p1, 0x1

    .line 105
    goto :goto_0

    .line 106
    :cond_0
    const/4 p1, 0x0

    .line 107
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 112
    .line 113
    return p0

    .line 114
    :pswitch_7
    move-object v2, p0

    .line 115
    move v3, p1

    .line 116
    move-object v5, p5

    .line 117
    add-int/lit8 p1, v3, 0x4

    .line 118
    .line 119
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    iput-object p0, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 128
    .line 129
    return p1

    .line 130
    :pswitch_8
    move-object v2, p0

    .line 131
    move v3, p1

    .line 132
    move-object v5, p5

    .line 133
    add-int/lit8 p1, v3, 0x8

    .line 134
    .line 135
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    .line 136
    .line 137
    .line 138
    move-result-wide p2

    .line 139
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    iput-object p0, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 144
    .line 145
    return p1

    .line 146
    :pswitch_9
    move-object v2, p0

    .line 147
    move v3, p1

    .line 148
    move-object v5, p5

    .line 149
    invoke-static {v2, v3, v5}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    iget p1, v5, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 154
    .line 155
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 160
    .line 161
    return p0

    .line 162
    :pswitch_a
    move-object v2, p0

    .line 163
    move v3, p1

    .line 164
    move-object v5, p5

    .line 165
    invoke-static {v2, v3, v5}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    iget-wide p1, v5, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 170
    .line 171
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iput-object p1, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 176
    .line 177
    return p0

    .line 178
    :pswitch_b
    move-object v2, p0

    .line 179
    move v3, p1

    .line 180
    move-object v5, p5

    .line 181
    add-int/lit8 p1, v3, 0x4

    .line 182
    .line 183
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    .line 184
    .line 185
    .line 186
    move-result p0

    .line 187
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 188
    .line 189
    .line 190
    move-result p0

    .line 191
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    iput-object p0, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 196
    .line 197
    return p1

    .line 198
    :pswitch_c
    move-object v2, p0

    .line 199
    move v3, p1

    .line 200
    move-object v5, p5

    .line 201
    add-int/lit8 p1, v3, 0x8

    .line 202
    .line 203
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    .line 204
    .line 205
    .line 206
    move-result-wide p2

    .line 207
    invoke-static {p2, p3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 208
    .line 209
    .line 210
    move-result-wide p2

    .line 211
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    iput-object p0, v5, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 216
    .line 217
    return p1

    .line 218
    nop

    .line 219
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_9
        :pswitch_7
        :pswitch_8
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static v(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/f2;
    .locals 2

    .line 1
    check-cast p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 4
    .line 5
    sget-object v1, Lcom/google/android/gms/internal/play_billing/f2;->f:Lcom/google/android/gms/internal/play_billing/f2;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f2;->b()Lcom/google/android/gms/internal/play_billing/f2;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public static w(Lcom/google/android/gms/internal/play_billing/K1;LGj/r;Lcom/google/android/gms/internal/play_billing/e1;)Lcom/google/android/gms/internal/play_billing/O1;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 4
    .line 5
    if-eqz v1, :cond_37

    .line 6
    .line 7
    instance-of v2, v0, Lcom/google/android/gms/internal/play_billing/S1;

    .line 8
    .line 9
    if-eqz v2, :cond_36

    .line 10
    .line 11
    check-cast v0, Lcom/google/android/gms/internal/play_billing/S1;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/S1;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    const v7, 0xd800

    .line 25
    .line 26
    .line 27
    if-lt v5, v7, :cond_0

    .line 28
    .line 29
    const/4 v5, 0x1

    .line 30
    :goto_0
    add-int/lit8 v8, v5, 0x1

    .line 31
    .line 32
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-lt v5, v7, :cond_1

    .line 37
    .line 38
    move v5, v8

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v8, 0x1

    .line 41
    :cond_1
    add-int/lit8 v5, v8, 0x1

    .line 42
    .line 43
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    if-lt v8, v7, :cond_3

    .line 48
    .line 49
    and-int/lit16 v8, v8, 0x1fff

    .line 50
    .line 51
    const/16 v10, 0xd

    .line 52
    .line 53
    :goto_1
    add-int/lit8 v11, v5, 0x1

    .line 54
    .line 55
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-lt v5, v7, :cond_2

    .line 60
    .line 61
    and-int/lit16 v5, v5, 0x1fff

    .line 62
    .line 63
    shl-int/2addr v5, v10

    .line 64
    or-int/2addr v8, v5

    .line 65
    add-int/lit8 v10, v10, 0xd

    .line 66
    .line 67
    move v5, v11

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    shl-int/2addr v5, v10

    .line 70
    or-int/2addr v8, v5

    .line 71
    move v5, v11

    .line 72
    :cond_3
    if-nez v8, :cond_4

    .line 73
    .line 74
    sget-object v8, Lcom/google/android/gms/internal/play_billing/O1;->j:[I

    .line 75
    .line 76
    move v10, v4

    .line 77
    move v12, v10

    .line 78
    move v13, v12

    .line 79
    move v14, v13

    .line 80
    move/from16 v17, v14

    .line 81
    .line 82
    move-object/from16 v16, v8

    .line 83
    .line 84
    move/from16 v8, v17

    .line 85
    .line 86
    goto/16 :goto_a

    .line 87
    .line 88
    :cond_4
    add-int/lit8 v8, v5, 0x1

    .line 89
    .line 90
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-lt v5, v7, :cond_6

    .line 95
    .line 96
    and-int/lit16 v5, v5, 0x1fff

    .line 97
    .line 98
    const/16 v10, 0xd

    .line 99
    .line 100
    :goto_2
    add-int/lit8 v11, v8, 0x1

    .line 101
    .line 102
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-lt v8, v7, :cond_5

    .line 107
    .line 108
    and-int/lit16 v8, v8, 0x1fff

    .line 109
    .line 110
    shl-int/2addr v8, v10

    .line 111
    or-int/2addr v5, v8

    .line 112
    add-int/lit8 v10, v10, 0xd

    .line 113
    .line 114
    move v8, v11

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    shl-int/2addr v8, v10

    .line 117
    or-int/2addr v5, v8

    .line 118
    move v8, v11

    .line 119
    :cond_6
    add-int/lit8 v10, v8, 0x1

    .line 120
    .line 121
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-lt v8, v7, :cond_8

    .line 126
    .line 127
    and-int/lit16 v8, v8, 0x1fff

    .line 128
    .line 129
    const/16 v11, 0xd

    .line 130
    .line 131
    :goto_3
    add-int/lit8 v12, v10, 0x1

    .line 132
    .line 133
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    if-lt v10, v7, :cond_7

    .line 138
    .line 139
    and-int/lit16 v10, v10, 0x1fff

    .line 140
    .line 141
    shl-int/2addr v10, v11

    .line 142
    or-int/2addr v8, v10

    .line 143
    add-int/lit8 v11, v11, 0xd

    .line 144
    .line 145
    move v10, v12

    .line 146
    goto :goto_3

    .line 147
    :cond_7
    shl-int/2addr v10, v11

    .line 148
    or-int/2addr v8, v10

    .line 149
    move v10, v12

    .line 150
    :cond_8
    add-int/lit8 v11, v10, 0x1

    .line 151
    .line 152
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-lt v10, v7, :cond_a

    .line 157
    .line 158
    and-int/lit16 v10, v10, 0x1fff

    .line 159
    .line 160
    const/16 v12, 0xd

    .line 161
    .line 162
    :goto_4
    add-int/lit8 v13, v11, 0x1

    .line 163
    .line 164
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-lt v11, v7, :cond_9

    .line 169
    .line 170
    and-int/lit16 v11, v11, 0x1fff

    .line 171
    .line 172
    shl-int/2addr v11, v12

    .line 173
    or-int/2addr v10, v11

    .line 174
    add-int/lit8 v12, v12, 0xd

    .line 175
    .line 176
    move v11, v13

    .line 177
    goto :goto_4

    .line 178
    :cond_9
    shl-int/2addr v11, v12

    .line 179
    or-int/2addr v10, v11

    .line 180
    move v11, v13

    .line 181
    :cond_a
    add-int/lit8 v12, v11, 0x1

    .line 182
    .line 183
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    .line 184
    .line 185
    .line 186
    move-result v11

    .line 187
    if-lt v11, v7, :cond_c

    .line 188
    .line 189
    and-int/lit16 v11, v11, 0x1fff

    .line 190
    .line 191
    const/16 v13, 0xd

    .line 192
    .line 193
    :goto_5
    add-int/lit8 v14, v12, 0x1

    .line 194
    .line 195
    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    .line 196
    .line 197
    .line 198
    move-result v12

    .line 199
    if-lt v12, v7, :cond_b

    .line 200
    .line 201
    and-int/lit16 v12, v12, 0x1fff

    .line 202
    .line 203
    shl-int/2addr v12, v13

    .line 204
    or-int/2addr v11, v12

    .line 205
    add-int/lit8 v13, v13, 0xd

    .line 206
    .line 207
    move v12, v14

    .line 208
    goto :goto_5

    .line 209
    :cond_b
    shl-int/2addr v12, v13

    .line 210
    or-int/2addr v11, v12

    .line 211
    move v12, v14

    .line 212
    :cond_c
    add-int/lit8 v13, v12, 0x1

    .line 213
    .line 214
    invoke-virtual {v2, v12}, Ljava/lang/String;->charAt(I)C

    .line 215
    .line 216
    .line 217
    move-result v12

    .line 218
    if-lt v12, v7, :cond_e

    .line 219
    .line 220
    and-int/lit16 v12, v12, 0x1fff

    .line 221
    .line 222
    const/16 v14, 0xd

    .line 223
    .line 224
    :goto_6
    add-int/lit8 v15, v13, 0x1

    .line 225
    .line 226
    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    .line 227
    .line 228
    .line 229
    move-result v13

    .line 230
    if-lt v13, v7, :cond_d

    .line 231
    .line 232
    and-int/lit16 v13, v13, 0x1fff

    .line 233
    .line 234
    shl-int/2addr v13, v14

    .line 235
    or-int/2addr v12, v13

    .line 236
    add-int/lit8 v14, v14, 0xd

    .line 237
    .line 238
    move v13, v15

    .line 239
    goto :goto_6

    .line 240
    :cond_d
    shl-int/2addr v13, v14

    .line 241
    or-int/2addr v12, v13

    .line 242
    move v13, v15

    .line 243
    :cond_e
    add-int/lit8 v14, v13, 0x1

    .line 244
    .line 245
    invoke-virtual {v2, v13}, Ljava/lang/String;->charAt(I)C

    .line 246
    .line 247
    .line 248
    move-result v13

    .line 249
    if-lt v13, v7, :cond_10

    .line 250
    .line 251
    and-int/lit16 v13, v13, 0x1fff

    .line 252
    .line 253
    const/16 v15, 0xd

    .line 254
    .line 255
    :goto_7
    add-int/lit8 v16, v14, 0x1

    .line 256
    .line 257
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    .line 258
    .line 259
    .line 260
    move-result v14

    .line 261
    if-lt v14, v7, :cond_f

    .line 262
    .line 263
    and-int/lit16 v14, v14, 0x1fff

    .line 264
    .line 265
    shl-int/2addr v14, v15

    .line 266
    or-int/2addr v13, v14

    .line 267
    add-int/lit8 v15, v15, 0xd

    .line 268
    .line 269
    move/from16 v14, v16

    .line 270
    .line 271
    goto :goto_7

    .line 272
    :cond_f
    shl-int/2addr v14, v15

    .line 273
    or-int/2addr v13, v14

    .line 274
    move/from16 v14, v16

    .line 275
    .line 276
    :cond_10
    add-int/lit8 v15, v14, 0x1

    .line 277
    .line 278
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    .line 279
    .line 280
    .line 281
    move-result v14

    .line 282
    if-lt v14, v7, :cond_12

    .line 283
    .line 284
    :goto_8
    add-int/lit8 v14, v15, 0x1

    .line 285
    .line 286
    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    .line 287
    .line 288
    .line 289
    move-result v15

    .line 290
    if-lt v15, v7, :cond_11

    .line 291
    .line 292
    move v15, v14

    .line 293
    goto :goto_8

    .line 294
    :cond_11
    move v15, v14

    .line 295
    :cond_12
    add-int/lit8 v14, v15, 0x1

    .line 296
    .line 297
    invoke-virtual {v2, v15}, Ljava/lang/String;->charAt(I)C

    .line 298
    .line 299
    .line 300
    move-result v15

    .line 301
    if-lt v15, v7, :cond_14

    .line 302
    .line 303
    and-int/lit16 v15, v15, 0x1fff

    .line 304
    .line 305
    const/16 v16, 0xd

    .line 306
    .line 307
    :goto_9
    add-int/lit8 v17, v14, 0x1

    .line 308
    .line 309
    invoke-virtual {v2, v14}, Ljava/lang/String;->charAt(I)C

    .line 310
    .line 311
    .line 312
    move-result v14

    .line 313
    if-lt v14, v7, :cond_13

    .line 314
    .line 315
    and-int/lit16 v14, v14, 0x1fff

    .line 316
    .line 317
    shl-int v14, v14, v16

    .line 318
    .line 319
    or-int/2addr v15, v14

    .line 320
    add-int/lit8 v16, v16, 0xd

    .line 321
    .line 322
    move/from16 v14, v17

    .line 323
    .line 324
    goto :goto_9

    .line 325
    :cond_13
    shl-int v14, v14, v16

    .line 326
    .line 327
    or-int/2addr v15, v14

    .line 328
    move/from16 v14, v17

    .line 329
    .line 330
    :cond_14
    add-int v16, v15, v13

    .line 331
    .line 332
    add-int v4, v16, v5

    .line 333
    .line 334
    add-int v16, v5, v5

    .line 335
    .line 336
    add-int v16, v16, v8

    .line 337
    .line 338
    new-array v8, v4, [I

    .line 339
    .line 340
    move/from16 v4, v16

    .line 341
    .line 342
    move-object/from16 v16, v8

    .line 343
    .line 344
    move v8, v13

    .line 345
    move v13, v10

    .line 346
    move v10, v4

    .line 347
    move v4, v5

    .line 348
    move v5, v14

    .line 349
    move/from16 v17, v15

    .line 350
    .line 351
    move v14, v11

    .line 352
    :goto_a
    iget-object v11, v0, Lcom/google/android/gms/internal/play_billing/S1;->a:Lcom/google/android/gms/internal/play_billing/L1;

    .line 353
    .line 354
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    move-result-object v11

    .line 358
    add-int v18, v17, v8

    .line 359
    .line 360
    add-int v8, v12, v12

    .line 361
    .line 362
    mul-int/lit8 v12, v12, 0x3

    .line 363
    .line 364
    new-array v12, v12, [I

    .line 365
    .line 366
    new-array v8, v8, [Ljava/lang/Object;

    .line 367
    .line 368
    move/from16 v21, v17

    .line 369
    .line 370
    move/from16 v20, v18

    .line 371
    .line 372
    const/4 v15, 0x0

    .line 373
    const/16 v19, 0x0

    .line 374
    .line 375
    :goto_b
    if-ge v5, v3, :cond_35

    .line 376
    .line 377
    add-int/lit8 v22, v5, 0x1

    .line 378
    .line 379
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    if-lt v5, v7, :cond_16

    .line 384
    .line 385
    and-int/lit16 v5, v5, 0x1fff

    .line 386
    .line 387
    move/from16 v9, v22

    .line 388
    .line 389
    const/16 v22, 0xd

    .line 390
    .line 391
    :goto_c
    add-int/lit8 v23, v9, 0x1

    .line 392
    .line 393
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    .line 394
    .line 395
    .line 396
    move-result v9

    .line 397
    if-lt v9, v7, :cond_15

    .line 398
    .line 399
    and-int/lit16 v9, v9, 0x1fff

    .line 400
    .line 401
    shl-int v9, v9, v22

    .line 402
    .line 403
    or-int/2addr v5, v9

    .line 404
    add-int/lit8 v22, v22, 0xd

    .line 405
    .line 406
    move/from16 v9, v23

    .line 407
    .line 408
    goto :goto_c

    .line 409
    :cond_15
    shl-int v9, v9, v22

    .line 410
    .line 411
    or-int/2addr v5, v9

    .line 412
    move/from16 v9, v23

    .line 413
    .line 414
    goto :goto_d

    .line 415
    :cond_16
    move/from16 v9, v22

    .line 416
    .line 417
    :goto_d
    add-int/lit8 v22, v9, 0x1

    .line 418
    .line 419
    invoke-virtual {v2, v9}, Ljava/lang/String;->charAt(I)C

    .line 420
    .line 421
    .line 422
    move-result v9

    .line 423
    if-lt v9, v7, :cond_18

    .line 424
    .line 425
    and-int/lit16 v9, v9, 0x1fff

    .line 426
    .line 427
    move/from16 v6, v22

    .line 428
    .line 429
    const/16 v22, 0xd

    .line 430
    .line 431
    :goto_e
    add-int/lit8 v24, v6, 0x1

    .line 432
    .line 433
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 434
    .line 435
    .line 436
    move-result v6

    .line 437
    if-lt v6, v7, :cond_17

    .line 438
    .line 439
    and-int/lit16 v6, v6, 0x1fff

    .line 440
    .line 441
    shl-int v6, v6, v22

    .line 442
    .line 443
    or-int/2addr v9, v6

    .line 444
    add-int/lit8 v22, v22, 0xd

    .line 445
    .line 446
    move/from16 v6, v24

    .line 447
    .line 448
    goto :goto_e

    .line 449
    :cond_17
    shl-int v6, v6, v22

    .line 450
    .line 451
    or-int/2addr v9, v6

    .line 452
    move/from16 v6, v24

    .line 453
    .line 454
    goto :goto_f

    .line 455
    :cond_18
    move/from16 v6, v22

    .line 456
    .line 457
    :goto_f
    and-int/lit16 v7, v9, 0x400

    .line 458
    .line 459
    if-eqz v7, :cond_19

    .line 460
    .line 461
    add-int/lit8 v7, v15, 0x1

    .line 462
    .line 463
    aput v19, v16, v15

    .line 464
    .line 465
    move v15, v7

    .line 466
    :cond_19
    and-int/lit16 v7, v9, 0xff

    .line 467
    .line 468
    move/from16 v24, v3

    .line 469
    .line 470
    and-int/lit16 v3, v9, 0x800

    .line 471
    .line 472
    move/from16 v25, v3

    .line 473
    .line 474
    iget-object v3, v0, Lcom/google/android/gms/internal/play_billing/S1;->c:[Ljava/lang/Object;

    .line 475
    .line 476
    move-object/from16 v29, v3

    .line 477
    .line 478
    const/16 v3, 0x33

    .line 479
    .line 480
    if-lt v7, v3, :cond_23

    .line 481
    .line 482
    add-int/lit8 v3, v6, 0x1

    .line 483
    .line 484
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 485
    .line 486
    .line 487
    move-result v6

    .line 488
    move/from16 v26, v3

    .line 489
    .line 490
    const v3, 0xd800

    .line 491
    .line 492
    .line 493
    if-lt v6, v3, :cond_1b

    .line 494
    .line 495
    and-int/lit16 v6, v6, 0x1fff

    .line 496
    .line 497
    move/from16 v30, v26

    .line 498
    .line 499
    move/from16 v26, v6

    .line 500
    .line 501
    move/from16 v6, v30

    .line 502
    .line 503
    const/16 v30, 0xd

    .line 504
    .line 505
    :goto_10
    add-int/lit8 v31, v6, 0x1

    .line 506
    .line 507
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 508
    .line 509
    .line 510
    move-result v6

    .line 511
    if-lt v6, v3, :cond_1a

    .line 512
    .line 513
    and-int/lit16 v3, v6, 0x1fff

    .line 514
    .line 515
    shl-int v3, v3, v30

    .line 516
    .line 517
    or-int v26, v26, v3

    .line 518
    .line 519
    add-int/lit8 v30, v30, 0xd

    .line 520
    .line 521
    move/from16 v6, v31

    .line 522
    .line 523
    const v3, 0xd800

    .line 524
    .line 525
    .line 526
    goto :goto_10

    .line 527
    :cond_1a
    shl-int v3, v6, v30

    .line 528
    .line 529
    or-int v6, v26, v3

    .line 530
    .line 531
    move/from16 v3, v31

    .line 532
    .line 533
    goto :goto_11

    .line 534
    :cond_1b
    move/from16 v3, v26

    .line 535
    .line 536
    :goto_11
    move/from16 v26, v3

    .line 537
    .line 538
    add-int/lit8 v3, v7, -0x33

    .line 539
    .line 540
    move/from16 v30, v4

    .line 541
    .line 542
    const/16 v4, 0x9

    .line 543
    .line 544
    if-eq v3, v4, :cond_1c

    .line 545
    .line 546
    const/16 v4, 0x11

    .line 547
    .line 548
    if-ne v3, v4, :cond_1d

    .line 549
    .line 550
    :cond_1c
    const/4 v4, 0x1

    .line 551
    goto :goto_14

    .line 552
    :cond_1d
    const/16 v4, 0xc

    .line 553
    .line 554
    if-ne v3, v4, :cond_20

    .line 555
    .line 556
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/S1;->c()I

    .line 557
    .line 558
    .line 559
    move-result v3

    .line 560
    const/4 v4, 0x1

    .line 561
    if-eq v3, v4, :cond_1f

    .line 562
    .line 563
    if-eqz v25, :cond_1e

    .line 564
    .line 565
    goto :goto_12

    .line 566
    :cond_1e
    const/4 v3, 0x0

    .line 567
    goto :goto_15

    .line 568
    :cond_1f
    :goto_12
    add-int/lit8 v3, v10, 0x1

    .line 569
    .line 570
    div-int/lit8 v23, v19, 0x3

    .line 571
    .line 572
    add-int v23, v23, v23

    .line 573
    .line 574
    add-int/lit8 v23, v23, 0x1

    .line 575
    .line 576
    aget-object v10, v29, v10

    .line 577
    .line 578
    aput-object v10, v8, v23

    .line 579
    .line 580
    :goto_13
    move v10, v3

    .line 581
    :cond_20
    move/from16 v3, v25

    .line 582
    .line 583
    goto :goto_15

    .line 584
    :goto_14
    add-int/lit8 v3, v10, 0x1

    .line 585
    .line 586
    div-int/lit8 v23, v19, 0x3

    .line 587
    .line 588
    add-int v23, v23, v23

    .line 589
    .line 590
    add-int/lit8 v27, v23, 0x1

    .line 591
    .line 592
    aget-object v4, v29, v10

    .line 593
    .line 594
    aput-object v4, v8, v27

    .line 595
    .line 596
    goto :goto_13

    .line 597
    :goto_15
    add-int/2addr v6, v6

    .line 598
    aget-object v4, v29, v6

    .line 599
    .line 600
    move/from16 v25, v3

    .line 601
    .line 602
    instance-of v3, v4, Ljava/lang/reflect/Field;

    .line 603
    .line 604
    if-eqz v3, :cond_21

    .line 605
    .line 606
    check-cast v4, Ljava/lang/reflect/Field;

    .line 607
    .line 608
    goto :goto_16

    .line 609
    :cond_21
    check-cast v4, Ljava/lang/String;

    .line 610
    .line 611
    invoke-static {v11, v4}, Lcom/google/android/gms/internal/play_billing/O1;->G(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 612
    .line 613
    .line 614
    move-result-object v4

    .line 615
    aput-object v4, v29, v6

    .line 616
    .line 617
    add-int/lit8 v3, v20, 0x1

    .line 618
    .line 619
    aput v19, v16, v20

    .line 620
    .line 621
    move/from16 v20, v3

    .line 622
    .line 623
    :goto_16
    invoke-virtual {v1, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 624
    .line 625
    .line 626
    move-result-wide v3

    .line 627
    long-to-int v3, v3

    .line 628
    add-int/lit8 v6, v6, 0x1

    .line 629
    .line 630
    aget-object v4, v29, v6

    .line 631
    .line 632
    move/from16 v27, v3

    .line 633
    .line 634
    instance-of v3, v4, Ljava/lang/reflect/Field;

    .line 635
    .line 636
    if-eqz v3, :cond_22

    .line 637
    .line 638
    check-cast v4, Ljava/lang/reflect/Field;

    .line 639
    .line 640
    goto :goto_17

    .line 641
    :cond_22
    check-cast v4, Ljava/lang/String;

    .line 642
    .line 643
    invoke-static {v11, v4}, Lcom/google/android/gms/internal/play_billing/O1;->G(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    aput-object v4, v29, v6

    .line 648
    .line 649
    :goto_17
    invoke-virtual {v1, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 650
    .line 651
    .line 652
    move-result-wide v3

    .line 653
    long-to-int v3, v3

    .line 654
    move-object/from16 v28, v2

    .line 655
    .line 656
    move v6, v3

    .line 657
    move/from16 v3, v25

    .line 658
    .line 659
    move/from16 v4, v27

    .line 660
    .line 661
    move/from16 v27, v5

    .line 662
    .line 663
    :goto_18
    const/4 v5, 0x0

    .line 664
    goto/16 :goto_23

    .line 665
    .line 666
    :cond_23
    move/from16 v30, v4

    .line 667
    .line 668
    add-int/lit8 v3, v10, 0x1

    .line 669
    .line 670
    aget-object v4, v29, v10

    .line 671
    .line 672
    check-cast v4, Ljava/lang/String;

    .line 673
    .line 674
    invoke-static {v11, v4}, Lcom/google/android/gms/internal/play_billing/O1;->G(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 675
    .line 676
    .line 677
    move-result-object v4

    .line 678
    move/from16 v26, v3

    .line 679
    .line 680
    const/16 v3, 0x9

    .line 681
    .line 682
    if-eq v7, v3, :cond_24

    .line 683
    .line 684
    const/16 v3, 0x11

    .line 685
    .line 686
    if-ne v7, v3, :cond_25

    .line 687
    .line 688
    :cond_24
    move/from16 v27, v5

    .line 689
    .line 690
    const/4 v5, 0x1

    .line 691
    goto/16 :goto_1e

    .line 692
    .line 693
    :cond_25
    const/16 v3, 0x1b

    .line 694
    .line 695
    if-eq v7, v3, :cond_2d

    .line 696
    .line 697
    const/16 v3, 0x31

    .line 698
    .line 699
    if-ne v7, v3, :cond_26

    .line 700
    .line 701
    add-int/lit8 v10, v10, 0x2

    .line 702
    .line 703
    move/from16 v27, v5

    .line 704
    .line 705
    const/4 v5, 0x1

    .line 706
    goto/16 :goto_1d

    .line 707
    .line 708
    :cond_26
    const/16 v3, 0xc

    .line 709
    .line 710
    if-eq v7, v3, :cond_2a

    .line 711
    .line 712
    const/16 v3, 0x1e

    .line 713
    .line 714
    if-eq v7, v3, :cond_2a

    .line 715
    .line 716
    const/16 v3, 0x2c

    .line 717
    .line 718
    if-ne v7, v3, :cond_27

    .line 719
    .line 720
    goto :goto_1a

    .line 721
    :cond_27
    const/16 v3, 0x32

    .line 722
    .line 723
    if-ne v7, v3, :cond_29

    .line 724
    .line 725
    add-int/lit8 v3, v10, 0x2

    .line 726
    .line 727
    add-int/lit8 v27, v21, 0x1

    .line 728
    .line 729
    aput v19, v16, v21

    .line 730
    .line 731
    div-int/lit8 v21, v19, 0x3

    .line 732
    .line 733
    aget-object v26, v29, v26

    .line 734
    .line 735
    add-int v21, v21, v21

    .line 736
    .line 737
    aput-object v26, v8, v21

    .line 738
    .line 739
    if-eqz v25, :cond_28

    .line 740
    .line 741
    add-int/lit8 v21, v21, 0x1

    .line 742
    .line 743
    add-int/lit8 v10, v10, 0x3

    .line 744
    .line 745
    aget-object v3, v29, v3

    .line 746
    .line 747
    aput-object v3, v8, v21

    .line 748
    .line 749
    move/from16 v23, v6

    .line 750
    .line 751
    move/from16 v3, v25

    .line 752
    .line 753
    move/from16 v21, v27

    .line 754
    .line 755
    :goto_19
    move/from16 v27, v5

    .line 756
    .line 757
    goto :goto_20

    .line 758
    :cond_28
    move v10, v3

    .line 759
    move/from16 v23, v6

    .line 760
    .line 761
    move/from16 v21, v27

    .line 762
    .line 763
    const/4 v3, 0x0

    .line 764
    goto :goto_19

    .line 765
    :cond_29
    move/from16 v27, v5

    .line 766
    .line 767
    const/4 v5, 0x1

    .line 768
    goto :goto_1f

    .line 769
    :cond_2a
    :goto_1a
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/S1;->c()I

    .line 770
    .line 771
    .line 772
    move-result v3

    .line 773
    move/from16 v27, v5

    .line 774
    .line 775
    const/4 v5, 0x1

    .line 776
    if-eq v3, v5, :cond_2c

    .line 777
    .line 778
    if-eqz v25, :cond_2b

    .line 779
    .line 780
    goto :goto_1b

    .line 781
    :cond_2b
    move/from16 v23, v6

    .line 782
    .line 783
    move/from16 v10, v26

    .line 784
    .line 785
    const/4 v3, 0x0

    .line 786
    goto :goto_20

    .line 787
    :cond_2c
    :goto_1b
    add-int/lit8 v10, v10, 0x2

    .line 788
    .line 789
    div-int/lit8 v3, v19, 0x3

    .line 790
    .line 791
    add-int/2addr v3, v3

    .line 792
    add-int/2addr v3, v5

    .line 793
    aget-object v23, v29, v26

    .line 794
    .line 795
    aput-object v23, v8, v3

    .line 796
    .line 797
    :goto_1c
    move/from16 v23, v6

    .line 798
    .line 799
    move/from16 v3, v25

    .line 800
    .line 801
    goto :goto_20

    .line 802
    :cond_2d
    move/from16 v27, v5

    .line 803
    .line 804
    const/4 v5, 0x1

    .line 805
    add-int/lit8 v10, v10, 0x2

    .line 806
    .line 807
    :goto_1d
    div-int/lit8 v3, v19, 0x3

    .line 808
    .line 809
    add-int/2addr v3, v3

    .line 810
    add-int/2addr v3, v5

    .line 811
    aget-object v23, v29, v26

    .line 812
    .line 813
    aput-object v23, v8, v3

    .line 814
    .line 815
    goto :goto_1c

    .line 816
    :goto_1e
    div-int/lit8 v3, v19, 0x3

    .line 817
    .line 818
    add-int/2addr v3, v3

    .line 819
    add-int/2addr v3, v5

    .line 820
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 821
    .line 822
    .line 823
    move-result-object v10

    .line 824
    aput-object v10, v8, v3

    .line 825
    .line 826
    :goto_1f
    move/from16 v23, v6

    .line 827
    .line 828
    move/from16 v3, v25

    .line 829
    .line 830
    move/from16 v10, v26

    .line 831
    .line 832
    :goto_20
    invoke-virtual {v1, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 833
    .line 834
    .line 835
    move-result-wide v5

    .line 836
    long-to-int v4, v5

    .line 837
    and-int/lit16 v5, v9, 0x1000

    .line 838
    .line 839
    const v6, 0xfffff

    .line 840
    .line 841
    .line 842
    if-eqz v5, :cond_31

    .line 843
    .line 844
    const/16 v5, 0x11

    .line 845
    .line 846
    if-gt v7, v5, :cond_31

    .line 847
    .line 848
    add-int/lit8 v6, v23, 0x1

    .line 849
    .line 850
    move/from16 v5, v23

    .line 851
    .line 852
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 853
    .line 854
    .line 855
    move-result v5

    .line 856
    move/from16 v23, v3

    .line 857
    .line 858
    const v3, 0xd800

    .line 859
    .line 860
    .line 861
    if-lt v5, v3, :cond_2f

    .line 862
    .line 863
    and-int/lit16 v5, v5, 0x1fff

    .line 864
    .line 865
    const/16 v22, 0xd

    .line 866
    .line 867
    :goto_21
    add-int/lit8 v26, v6, 0x1

    .line 868
    .line 869
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 870
    .line 871
    .line 872
    move-result v6

    .line 873
    if-lt v6, v3, :cond_2e

    .line 874
    .line 875
    and-int/lit16 v6, v6, 0x1fff

    .line 876
    .line 877
    shl-int v6, v6, v22

    .line 878
    .line 879
    or-int/2addr v5, v6

    .line 880
    add-int/lit8 v22, v22, 0xd

    .line 881
    .line 882
    move/from16 v6, v26

    .line 883
    .line 884
    goto :goto_21

    .line 885
    :cond_2e
    shl-int v6, v6, v22

    .line 886
    .line 887
    or-int/2addr v5, v6

    .line 888
    move/from16 v6, v26

    .line 889
    .line 890
    :cond_2f
    add-int v22, v30, v30

    .line 891
    .line 892
    div-int/lit8 v26, v5, 0x20

    .line 893
    .line 894
    add-int v26, v26, v22

    .line 895
    .line 896
    aget-object v3, v29, v26

    .line 897
    .line 898
    move-object/from16 v28, v2

    .line 899
    .line 900
    instance-of v2, v3, Ljava/lang/reflect/Field;

    .line 901
    .line 902
    if-eqz v2, :cond_30

    .line 903
    .line 904
    check-cast v3, Ljava/lang/reflect/Field;

    .line 905
    .line 906
    goto :goto_22

    .line 907
    :cond_30
    check-cast v3, Ljava/lang/String;

    .line 908
    .line 909
    invoke-static {v11, v3}, Lcom/google/android/gms/internal/play_billing/O1;->G(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 910
    .line 911
    .line 912
    move-result-object v3

    .line 913
    aput-object v3, v29, v26

    .line 914
    .line 915
    :goto_22
    invoke-virtual {v1, v3}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 916
    .line 917
    .line 918
    move-result-wide v2

    .line 919
    long-to-int v3, v2

    .line 920
    rem-int/lit8 v5, v5, 0x20

    .line 921
    .line 922
    move/from16 v26, v6

    .line 923
    .line 924
    move v6, v3

    .line 925
    move/from16 v3, v23

    .line 926
    .line 927
    goto :goto_23

    .line 928
    :cond_31
    move-object/from16 v28, v2

    .line 929
    .line 930
    move/from16 v5, v23

    .line 931
    .line 932
    move/from16 v23, v3

    .line 933
    .line 934
    move/from16 v26, v5

    .line 935
    .line 936
    goto/16 :goto_18

    .line 937
    .line 938
    :goto_23
    add-int/lit8 v2, v19, 0x1

    .line 939
    .line 940
    aput v27, v12, v19

    .line 941
    .line 942
    add-int/lit8 v23, v19, 0x2

    .line 943
    .line 944
    move-object/from16 v27, v1

    .line 945
    .line 946
    and-int/lit16 v1, v9, 0x200

    .line 947
    .line 948
    if-eqz v1, :cond_32

    .line 949
    .line 950
    const/high16 v1, 0x20000000

    .line 951
    .line 952
    goto :goto_24

    .line 953
    :cond_32
    const/4 v1, 0x0

    .line 954
    :goto_24
    and-int/lit16 v9, v9, 0x100

    .line 955
    .line 956
    if-eqz v9, :cond_33

    .line 957
    .line 958
    const/high16 v9, 0x10000000

    .line 959
    .line 960
    goto :goto_25

    .line 961
    :cond_33
    const/4 v9, 0x0

    .line 962
    :goto_25
    if-eqz v3, :cond_34

    .line 963
    .line 964
    const/high16 v3, -0x80000000

    .line 965
    .line 966
    goto :goto_26

    .line 967
    :cond_34
    const/4 v3, 0x0

    .line 968
    :goto_26
    shl-int/lit8 v7, v7, 0x14

    .line 969
    .line 970
    or-int/2addr v1, v9

    .line 971
    or-int/2addr v1, v3

    .line 972
    or-int/2addr v1, v7

    .line 973
    or-int/2addr v1, v4

    .line 974
    aput v1, v12, v2

    .line 975
    .line 976
    add-int/lit8 v19, v19, 0x3

    .line 977
    .line 978
    shl-int/lit8 v1, v5, 0x14

    .line 979
    .line 980
    or-int/2addr v1, v6

    .line 981
    aput v1, v12, v23

    .line 982
    .line 983
    move/from16 v3, v24

    .line 984
    .line 985
    move/from16 v5, v26

    .line 986
    .line 987
    move-object/from16 v1, v27

    .line 988
    .line 989
    move-object/from16 v2, v28

    .line 990
    .line 991
    move/from16 v4, v30

    .line 992
    .line 993
    const v7, 0xd800

    .line 994
    .line 995
    .line 996
    goto/16 :goto_b

    .line 997
    .line 998
    :cond_35
    new-instance v10, Lcom/google/android/gms/internal/play_billing/O1;

    .line 999
    .line 1000
    iget-object v15, v0, Lcom/google/android/gms/internal/play_billing/S1;->a:Lcom/google/android/gms/internal/play_billing/L1;

    .line 1001
    .line 1002
    move-object/from16 v19, p1

    .line 1003
    .line 1004
    move-object/from16 v20, p2

    .line 1005
    .line 1006
    move-object v11, v12

    .line 1007
    move-object v12, v8

    .line 1008
    invoke-direct/range {v10 .. v20}, Lcom/google/android/gms/internal/play_billing/O1;-><init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/play_billing/L1;[IIILGj/r;Lcom/google/android/gms/internal/play_billing/e1;)V

    .line 1009
    .line 1010
    .line 1011
    return-object v10

    .line 1012
    :cond_36
    check-cast v0, Lcom/google/android/gms/internal/play_billing/d2;

    .line 1013
    .line 1014
    const/4 v0, 0x0

    .line 1015
    throw v0

    .line 1016
    :cond_37
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1017
    .line 1018
    const-string v1, "Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode."

    .line 1019
    .line 1020
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1021
    .line 1022
    .line 1023
    throw v0
.end method

.method public static x(JLjava/lang/Object;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static z(I)I
    .locals 0

    .line 1
    ushr-int/lit8 p0, p0, 0x14

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    return p0
.end method


# virtual methods
.method public final A(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    return p0
.end method

.method public final C(I)Lcom/google/android/gms/internal/play_billing/s1;
    .locals 0

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    add-int/lit8 p1, p1, 0x1

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    aget-object p0, p0, p1

    .line 9
    .line 10
    check-cast p0, Lcom/google/android/gms/internal/play_billing/s1;

    .line 11
    .line 12
    return-object p0
.end method

.method public final D(I)Lcom/google/android/gms/internal/play_billing/T1;
    .locals 2

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    .line 5
    .line 6
    aget-object v0, p0, p1

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/gms/internal/play_billing/T1;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    add-int/lit8 v0, p1, 0x1

    .line 14
    .line 15
    sget-object v1, Lcom/google/android/gms/internal/play_billing/Q1;->b:Lcom/google/android/gms/internal/play_billing/Q1;

    .line 16
    .line 17
    aget-object v0, p0, v0

    .line 18
    .line 19
    check-cast v0, Ljava/lang/Class;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/play_billing/Q1;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/T1;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aput-object v0, p0, p1

    .line 26
    .line 27
    return-object v0
.end method

.method public final E(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v1, v2

    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    int-to-long p0, v1

    .line 25
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {v1, p2, p0, p1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method

.method public final F(IILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p1, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const p2, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr p0, p2

    .line 26
    int-to-long v1, p0

    .line 27
    invoke-virtual {p1, p3, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method

.method public final a(Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->f()V

    .line 18
    .line 19
    .line 20
    iput v1, v0, Lcom/google/android/gms/internal/play_billing/K0;->zza:I

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->d()V

    .line 23
    .line 24
    .line 25
    :cond_1
    move v0, v1

    .line 26
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 27
    .line 28
    array-length v3, v2

    .line 29
    if-ge v0, v3, :cond_5

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const v4, 0xfffff

    .line 36
    .line 37
    .line 38
    and-int/2addr v4, v3

    .line 39
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    int-to-long v4, v4

    .line 44
    const/16 v6, 0x9

    .line 45
    .line 46
    if-eq v3, v6, :cond_3

    .line 47
    .line 48
    const/16 v6, 0x3c

    .line 49
    .line 50
    if-eq v3, v6, :cond_2

    .line 51
    .line 52
    const/16 v6, 0x44

    .line 53
    .line 54
    if-eq v3, v6, :cond_2

    .line 55
    .line 56
    packed-switch v3, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :pswitch_0
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 61
    .line 62
    invoke-virtual {v2, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-eqz v3, :cond_4

    .line 67
    .line 68
    move-object v6, v3

    .line 69
    check-cast v6, Lcom/google/android/gms/internal/play_billing/I1;

    .line 70
    .line 71
    iput-boolean v1, v6, Lcom/google/android/gms/internal/play_billing/I1;->a:Z

    .line 72
    .line 73
    invoke-virtual {v2, p1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :pswitch_1
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lcom/google/android/gms/internal/play_billing/u1;

    .line 82
    .line 83
    invoke-interface {v2}, Lcom/google/android/gms/internal/play_billing/u1;->b()V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    aget v2, v2, v0

    .line 88
    .line 89
    invoke-virtual {p0, v2, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    sget-object v3, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 100
    .line 101
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/play_billing/T1;->a(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    :pswitch_2
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_4

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    sget-object v3, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 120
    .line 121
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/play_billing/T1;->a(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    :goto_1
    add-int/lit8 v0, v0, 0x3

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    move-object v0, p1

    .line 132
    check-cast v0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 133
    .line 134
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 135
    .line 136
    iget-boolean v2, v0, Lcom/google/android/gms/internal/play_billing/f2;->e:Z

    .line 137
    .line 138
    if-eqz v2, :cond_6

    .line 139
    .line 140
    iput-boolean v1, v0, Lcom/google/android/gms/internal/play_billing/f2;->e:Z

    .line 141
    .line 142
    :cond_6
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 143
    .line 144
    if-eqz p0, :cond_7

    .line 145
    .line 146
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 147
    .line 148
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->c()V

    .line 151
    .line 152
    .line 153
    :cond_7
    :goto_2
    return-void

    .line 154
    nop

    .line 155
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 12

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    if-ge v0, v2, :cond_4

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const v3, 0xfffff

    .line 21
    .line 22
    .line 23
    and-int v4, v2, v3

    .line 24
    .line 25
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    aget v5, v1, v0

    .line 30
    .line 31
    int-to-long v8, v4

    .line 32
    packed-switch v2, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    :cond_0
    :goto_1
    move-object v7, p1

    .line 36
    goto/16 :goto_3

    .line 37
    .line 38
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->k(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :pswitch_1
    invoke-virtual {p0, v5, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v8, v9, p1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v0, 0x2

    .line 56
    .line 57
    aget v1, v1, v2

    .line 58
    .line 59
    and-int/2addr v1, v3

    .line 60
    int-to-long v1, v1

    .line 61
    invoke-static {v5, v1, v2, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->k(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :pswitch_3
    invoke-virtual {p0, v5, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_0

    .line 74
    .line 75
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v8, v9, p1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    add-int/lit8 v2, v0, 0x2

    .line 83
    .line 84
    aget v1, v1, v2

    .line 85
    .line 86
    and-int/2addr v1, v3

    .line 87
    int-to-long v1, v1

    .line 88
    invoke-static {v5, v1, v2, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_4
    sget-object v1, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 93
    .line 94
    invoke-static {v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/J1;->a(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/I1;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v8, v9, p1, v1}, Lcom/google/android/gms/internal/play_billing/k2;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :pswitch_5
    invoke-static {v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lcom/google/android/gms/internal/play_billing/u1;

    .line 115
    .line 116
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Lcom/google/android/gms/internal/play_billing/u1;

    .line 121
    .line 122
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-lez v3, :cond_2

    .line 131
    .line 132
    if-lez v4, :cond_2

    .line 133
    .line 134
    invoke-interface {v1}, Lcom/google/android/gms/internal/play_billing/u1;->c()Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-nez v5, :cond_1

    .line 139
    .line 140
    add-int/2addr v4, v3

    .line 141
    invoke-interface {v1, v4}, Lcom/google/android/gms/internal/play_billing/u1;->p(I)Lcom/google/android/gms/internal/play_billing/u1;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    :cond_1
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_2
    if-gtz v3, :cond_3

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    move-object v2, v1

    .line 152
    :goto_2
    invoke-static {v8, v9, p1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->j(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    goto :goto_1

    .line 160
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_0

    .line 165
    .line 166
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 167
    .line 168
    .line 169
    move-result-wide v1

    .line 170
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->i(Ljava/lang/Object;JJ)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_1

    .line 177
    .line 178
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_0

    .line 183
    .line 184
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    goto/16 :goto_1

    .line 195
    .line 196
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_0

    .line 201
    .line 202
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 203
    .line 204
    .line 205
    move-result-wide v1

    .line 206
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->i(Ljava/lang/Object;JJ)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    if-eqz v1, :cond_0

    .line 219
    .line 220
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    goto/16 :goto_1

    .line 231
    .line 232
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-eqz v1, :cond_0

    .line 237
    .line 238
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_1

    .line 249
    .line 250
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v1, :cond_0

    .line 255
    .line 256
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_1

    .line 267
    .line 268
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    if-eqz v1, :cond_0

    .line 273
    .line 274
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-static {v8, v9, p1, v1}, Lcom/google/android/gms/internal/play_billing/k2;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    goto/16 :goto_1

    .line 285
    .line 286
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->j(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_1

    .line 290
    .line 291
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    if-eqz v1, :cond_0

    .line 296
    .line 297
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-static {v8, v9, p1, v1}, Lcom/google/android/gms/internal/play_billing/k2;->j(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_1

    .line 308
    .line 309
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    if-eqz v1, :cond_0

    .line 314
    .line 315
    sget-object v1, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 316
    .line 317
    invoke-virtual {v1, v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/j2;->f(JLjava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    invoke-virtual {v1, v2, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/j2;->c(ZJLjava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_1

    .line 328
    .line 329
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_0

    .line 334
    .line 335
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_1

    .line 346
    .line 347
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-eqz v1, :cond_0

    .line 352
    .line 353
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 354
    .line 355
    .line 356
    move-result-wide v1

    .line 357
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->i(Ljava/lang/Object;JJ)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_1

    .line 364
    .line 365
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-eqz v1, :cond_0

    .line 370
    .line 371
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    invoke-static {v1, v8, v9, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    goto/16 :goto_1

    .line 382
    .line 383
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    if-eqz v1, :cond_0

    .line 388
    .line 389
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 390
    .line 391
    .line 392
    move-result-wide v1

    .line 393
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->i(Ljava/lang/Object;JJ)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    goto/16 :goto_1

    .line 400
    .line 401
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    if-eqz v1, :cond_0

    .line 406
    .line 407
    invoke-static {v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 408
    .line 409
    .line 410
    move-result-wide v1

    .line 411
    invoke-static {p1, v8, v9, v1, v2}, Lcom/google/android/gms/internal/play_billing/k2;->i(Ljava/lang/Object;JJ)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    goto/16 :goto_1

    .line 418
    .line 419
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    if-eqz v1, :cond_0

    .line 424
    .line 425
    sget-object v1, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 426
    .line 427
    invoke-virtual {v1, v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/j2;->b(JLjava/lang/Object;)F

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    invoke-virtual {v1, p1, v8, v9, v2}, Lcom/google/android/gms/internal/play_billing/j2;->e(Ljava/lang/Object;JF)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    goto/16 :goto_1

    .line 438
    .line 439
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-eqz v1, :cond_0

    .line 444
    .line 445
    sget-object v6, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 446
    .line 447
    invoke-virtual {v6, v8, v9, p2}, Lcom/google/android/gms/internal/play_billing/j2;->a(JLjava/lang/Object;)D

    .line 448
    .line 449
    .line 450
    move-result-wide v10

    .line 451
    move-object v7, p1

    .line 452
    invoke-virtual/range {v6 .. v11}, Lcom/google/android/gms/internal/play_billing/j2;->d(Ljava/lang/Object;JD)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {p0, v0, v7}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :goto_3
    add-int/lit8 v0, v0, 0x3

    .line 459
    .line 460
    move-object p1, v7

    .line 461
    goto/16 :goto_0

    .line 462
    .line 463
    :cond_4
    move-object v7, p1

    .line 464
    invoke-static {v7, p2}, Lcom/google/android/gms/internal/play_billing/U1;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 468
    .line 469
    if-eqz p0, :cond_6

    .line 470
    .line 471
    check-cast p2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 472
    .line 473
    iget-object p0, p2, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 474
    .line 475
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 476
    .line 477
    invoke-virtual {p0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 478
    .line 479
    .line 480
    move-result p0

    .line 481
    if-eqz p0, :cond_5

    .line 482
    .line 483
    goto :goto_4

    .line 484
    :cond_5
    move-object p1, v7

    .line 485
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 486
    .line 487
    const/4 p0, 0x0

    .line 488
    throw p0

    .line 489
    :cond_6
    :goto_4
    return-void

    .line 490
    :cond_7
    move-object v7, p1

    .line 491
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 492
    .line 493
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object p1

    .line 497
    const-string p2, "Mutating immutable message: "

    .line 498
    .line 499
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object p1

    .line 503
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    throw p0

    .line 507
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;)Z
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    const v4, 0xfffff

    .line 7
    .line 8
    .line 9
    if-ge v1, v3, :cond_3

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    const/16 v6, 0x32

    .line 20
    .line 21
    if-le v5, v6, :cond_0

    .line 22
    .line 23
    const/16 v6, 0x45

    .line 24
    .line 25
    if-ge v5, v6, :cond_0

    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_0
    and-int/2addr v3, v4

    .line 30
    int-to-long v6, v3

    .line 31
    packed-switch v5, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :pswitch_0
    add-int/lit8 v3, v1, 0x2

    .line 37
    .line 38
    aget v2, v2, v3

    .line 39
    .line 40
    and-int/2addr v2, v4

    .line 41
    int-to-long v2, v2

    .line 42
    invoke-static {v2, v3, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-static {v2, v3, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-ne v4, v2, :cond_1

    .line 51
    .line 52
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_9

    .line 65
    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :cond_1
    return v0

    .line 69
    :pswitch_1
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    goto :goto_1

    .line 82
    :pswitch_2
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    :goto_1
    if-nez v2, :cond_2

    .line 95
    .line 96
    goto/16 :goto_6

    .line 97
    .line 98
    :pswitch_3
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_9

    .line 103
    .line 104
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-eqz v2, :cond_9

    .line 117
    .line 118
    goto/16 :goto_2

    .line 119
    .line 120
    :pswitch_4
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_9

    .line 125
    .line 126
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v2

    .line 130
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    cmp-long v2, v2, v4

    .line 135
    .line 136
    if-nez v2, :cond_9

    .line 137
    .line 138
    goto/16 :goto_2

    .line 139
    .line 140
    :pswitch_5
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_9

    .line 145
    .line 146
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-ne v2, v3, :cond_9

    .line 155
    .line 156
    goto/16 :goto_2

    .line 157
    .line 158
    :pswitch_6
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-eqz v2, :cond_9

    .line 163
    .line 164
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 165
    .line 166
    .line 167
    move-result-wide v2

    .line 168
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 169
    .line 170
    .line 171
    move-result-wide v4

    .line 172
    cmp-long v2, v2, v4

    .line 173
    .line 174
    if-nez v2, :cond_9

    .line 175
    .line 176
    goto/16 :goto_2

    .line 177
    .line 178
    :pswitch_7
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eqz v2, :cond_9

    .line 183
    .line 184
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-ne v2, v3, :cond_9

    .line 193
    .line 194
    goto/16 :goto_2

    .line 195
    .line 196
    :pswitch_8
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_9

    .line 201
    .line 202
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-ne v2, v3, :cond_9

    .line 211
    .line 212
    goto/16 :goto_2

    .line 213
    .line 214
    :pswitch_9
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-eqz v2, :cond_9

    .line 219
    .line 220
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-ne v2, v3, :cond_9

    .line 229
    .line 230
    goto/16 :goto_2

    .line 231
    .line 232
    :pswitch_a
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-eqz v2, :cond_9

    .line 237
    .line 238
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    if-eqz v2, :cond_9

    .line 251
    .line 252
    goto/16 :goto_2

    .line 253
    .line 254
    :pswitch_b
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eqz v2, :cond_9

    .line 259
    .line 260
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-eqz v2, :cond_9

    .line 273
    .line 274
    goto/16 :goto_2

    .line 275
    .line 276
    :pswitch_c
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    if-eqz v2, :cond_9

    .line 281
    .line 282
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-eqz v2, :cond_9

    .line 295
    .line 296
    goto/16 :goto_2

    .line 297
    .line 298
    :pswitch_d
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    if-eqz v2, :cond_9

    .line 303
    .line 304
    sget-object v2, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 305
    .line 306
    invoke-virtual {v2, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/j2;->f(JLjava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/j2;->f(JLjava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    if-ne v3, v2, :cond_9

    .line 315
    .line 316
    goto/16 :goto_2

    .line 317
    .line 318
    :pswitch_e
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_9

    .line 323
    .line 324
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    if-ne v2, v3, :cond_9

    .line 333
    .line 334
    goto/16 :goto_2

    .line 335
    .line 336
    :pswitch_f
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_9

    .line 341
    .line 342
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 343
    .line 344
    .line 345
    move-result-wide v2

    .line 346
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 347
    .line 348
    .line 349
    move-result-wide v4

    .line 350
    cmp-long v2, v2, v4

    .line 351
    .line 352
    if-nez v2, :cond_9

    .line 353
    .line 354
    goto/16 :goto_2

    .line 355
    .line 356
    :pswitch_10
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_9

    .line 361
    .line 362
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 367
    .line 368
    .line 369
    move-result v3

    .line 370
    if-ne v2, v3, :cond_9

    .line 371
    .line 372
    goto :goto_2

    .line 373
    :pswitch_11
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    if-eqz v2, :cond_9

    .line 378
    .line 379
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 380
    .line 381
    .line 382
    move-result-wide v2

    .line 383
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 384
    .line 385
    .line 386
    move-result-wide v4

    .line 387
    cmp-long v2, v2, v4

    .line 388
    .line 389
    if-nez v2, :cond_9

    .line 390
    .line 391
    goto :goto_2

    .line 392
    :pswitch_12
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-eqz v2, :cond_9

    .line 397
    .line 398
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 399
    .line 400
    .line 401
    move-result-wide v2

    .line 402
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 403
    .line 404
    .line 405
    move-result-wide v4

    .line 406
    cmp-long v2, v2, v4

    .line 407
    .line 408
    if-nez v2, :cond_9

    .line 409
    .line 410
    goto :goto_2

    .line 411
    :pswitch_13
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    if-eqz v2, :cond_9

    .line 416
    .line 417
    sget-object v2, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 418
    .line 419
    invoke-virtual {v2, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/j2;->b(JLjava/lang/Object;)F

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 424
    .line 425
    .line 426
    move-result v3

    .line 427
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/j2;->b(JLjava/lang/Object;)F

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-ne v3, v2, :cond_9

    .line 436
    .line 437
    goto :goto_2

    .line 438
    :pswitch_14
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z

    .line 439
    .line 440
    .line 441
    move-result v2

    .line 442
    if-eqz v2, :cond_9

    .line 443
    .line 444
    sget-object v2, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 445
    .line 446
    invoke-virtual {v2, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/j2;->a(JLjava/lang/Object;)D

    .line 447
    .line 448
    .line 449
    move-result-wide v3

    .line 450
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 451
    .line 452
    .line 453
    move-result-wide v3

    .line 454
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/j2;->a(JLjava/lang/Object;)D

    .line 455
    .line 456
    .line 457
    move-result-wide v5

    .line 458
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 459
    .line 460
    .line 461
    move-result-wide v5

    .line 462
    cmp-long v2, v3, v5

    .line 463
    .line 464
    if-nez v2, :cond_9

    .line 465
    .line 466
    :cond_2
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 467
    .line 468
    goto/16 :goto_0

    .line 469
    .line 470
    :cond_3
    iget v1, p0, Lcom/google/android/gms/internal/play_billing/O1;->i:I

    .line 471
    .line 472
    :goto_3
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/O1;->g:[I

    .line 473
    .line 474
    array-length v5, v3

    .line 475
    const/4 v6, 0x1

    .line 476
    if-ge v1, v5, :cond_8

    .line 477
    .line 478
    aget v3, v3, v1

    .line 479
    .line 480
    add-int/lit8 v5, v3, 0x2

    .line 481
    .line 482
    aget v5, v2, v5

    .line 483
    .line 484
    and-int/2addr v5, v4

    .line 485
    int-to-long v7, v5

    .line 486
    invoke-static {v7, v8, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 487
    .line 488
    .line 489
    move-result v5

    .line 490
    invoke-static {v7, v8, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 491
    .line 492
    .line 493
    move-result v7

    .line 494
    if-ne v5, v7, :cond_4

    .line 495
    .line 496
    goto :goto_4

    .line 497
    :cond_4
    move v6, v0

    .line 498
    :goto_4
    if-nez v6, :cond_5

    .line 499
    .line 500
    goto :goto_6

    .line 501
    :cond_5
    invoke-virtual {p0, v0, v3, p1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    if-eqz v5, :cond_6

    .line 506
    .line 507
    goto :goto_5

    .line 508
    :cond_6
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 509
    .line 510
    .line 511
    move-result v3

    .line 512
    and-int/2addr v3, v4

    .line 513
    int-to-long v5, v3

    .line 514
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    invoke-static {v3, v5}, Lcom/google/android/gms/internal/play_billing/U1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v3

    .line 526
    if-nez v3, :cond_7

    .line 527
    .line 528
    goto :goto_6

    .line 529
    :cond_7
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 530
    .line 531
    goto :goto_3

    .line 532
    :cond_8
    iget-object v1, p1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 533
    .line 534
    iget-object v2, p2, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 535
    .line 536
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/f2;->equals(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    move-result v1

    .line 540
    if-nez v1, :cond_a

    .line 541
    .line 542
    :cond_9
    :goto_6
    return v0

    .line 543
    :cond_a
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 544
    .line 545
    if-eqz p0, :cond_b

    .line 546
    .line 547
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 548
    .line 549
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 550
    .line 551
    check-cast p2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 552
    .line 553
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 554
    .line 555
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/h1;->equals(Ljava/lang/Object;)Z

    .line 556
    .line 557
    .line 558
    move-result p0

    .line 559
    return p0

    .line 560
    :cond_b
    return v6

    .line 561
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()Lcom/google/android/gms/internal/play_billing/p1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->e:Lcom/google/android/gms/internal/play_billing/L1;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/p1;->o()Lcom/google/android/gms/internal/play_billing/p1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final e(Ljava/lang/Object;)Z
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0xfffff

    .line 3
    .line 4
    .line 5
    move v2, v0

    .line 6
    move v4, v2

    .line 7
    move v3, v1

    .line 8
    :goto_0
    iget v5, p0, Lcom/google/android/gms/internal/play_billing/O1;->h:I

    .line 9
    .line 10
    const/4 v6, 0x1

    .line 11
    if-ge v2, v5, :cond_b

    .line 12
    .line 13
    iget-object v5, p0, Lcom/google/android/gms/internal/play_billing/O1;->g:[I

    .line 14
    .line 15
    aget v9, v5, v2

    .line 16
    .line 17
    invoke-virtual {p0, v9}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    add-int/lit8 v7, v9, 0x2

    .line 22
    .line 23
    iget-object v13, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 24
    .line 25
    aget v7, v13, v7

    .line 26
    .line 27
    and-int v8, v7, v1

    .line 28
    .line 29
    ushr-int/lit8 v7, v7, 0x14

    .line 30
    .line 31
    shl-int v12, v6, v7

    .line 32
    .line 33
    if-eq v8, v3, :cond_1

    .line 34
    .line 35
    if-eq v8, v1, :cond_0

    .line 36
    .line 37
    int-to-long v3, v8

    .line 38
    sget-object v6, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 39
    .line 40
    invoke-virtual {v6, p1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    :cond_0
    move v11, v4

    .line 45
    move v10, v8

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v10, v3

    .line 48
    move v11, v4

    .line 49
    :goto_1
    const/high16 v3, 0x10000000

    .line 50
    .line 51
    and-int/2addr v3, v5

    .line 52
    move-object v7, p0

    .line 53
    move-object v8, p1

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    invoke-virtual/range {v7 .. v12}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_2

    .line 61
    .line 62
    goto/16 :goto_3

    .line 63
    .line 64
    :cond_2
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const/16 p1, 0x9

    .line 69
    .line 70
    if-eq p0, p1, :cond_9

    .line 71
    .line 72
    const/16 p1, 0x11

    .line 73
    .line 74
    if-eq p0, p1, :cond_9

    .line 75
    .line 76
    const/16 p1, 0x1b

    .line 77
    .line 78
    if-eq p0, p1, :cond_7

    .line 79
    .line 80
    const/16 p1, 0x3c

    .line 81
    .line 82
    if-eq p0, p1, :cond_6

    .line 83
    .line 84
    const/16 p1, 0x44

    .line 85
    .line 86
    if-eq p0, p1, :cond_6

    .line 87
    .line 88
    const/16 p1, 0x31

    .line 89
    .line 90
    if-eq p0, p1, :cond_7

    .line 91
    .line 92
    const/16 p1, 0x32

    .line 93
    .line 94
    if-eq p0, p1, :cond_3

    .line 95
    .line 96
    goto/16 :goto_4

    .line 97
    .line 98
    :cond_3
    and-int p0, v5, v1

    .line 99
    .line 100
    int-to-long p0, p0

    .line 101
    invoke-static {p0, p1, v8}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Lcom/google/android/gms/internal/play_billing/I1;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/util/HashMap;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_a

    .line 112
    .line 113
    div-int/lit8 v9, v9, 0x3

    .line 114
    .line 115
    iget-object p1, v7, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    .line 116
    .line 117
    add-int/2addr v9, v9

    .line 118
    aget-object p1, p1, v9

    .line 119
    .line 120
    check-cast p1, Lcom/google/android/gms/internal/play_billing/H1;

    .line 121
    .line 122
    iget-object p1, p1, Lcom/google/android/gms/internal/play_billing/H1;->a:LAd/c;

    .line 123
    .line 124
    iget-object p1, p1, LAd/c;->c:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p1, Lcom/google/android/gms/internal/play_billing/r2;

    .line 127
    .line 128
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/r2;->e()Lcom/google/android/gms/internal/play_billing/s2;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    sget-object v3, Lcom/google/android/gms/internal/play_billing/s2;->zzi:Lcom/google/android/gms/internal/play_billing/s2;

    .line 133
    .line 134
    if-ne p1, v3, :cond_a

    .line 135
    .line 136
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    const/4 p1, 0x0

    .line 145
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_a

    .line 150
    .line 151
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    if-nez p1, :cond_5

    .line 156
    .line 157
    sget-object p1, Lcom/google/android/gms/internal/play_billing/Q1;->b:Lcom/google/android/gms/internal/play_billing/Q1;

    .line 158
    .line 159
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    invoke-virtual {p1, v4}, Lcom/google/android/gms/internal/play_billing/Q1;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/T1;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    :cond_5
    invoke-interface {p1, v3}, Lcom/google/android/gms/internal/play_billing/T1;->e(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-nez v3, :cond_4

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_6
    aget p0, v13, v9

    .line 175
    .line 176
    invoke-virtual {v7, p0, v9, v8}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result p0

    .line 180
    if-eqz p0, :cond_a

    .line 181
    .line 182
    invoke-virtual {v7, v9}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    and-int p1, v5, v1

    .line 187
    .line 188
    int-to-long v3, p1

    .line 189
    invoke-static {v3, v4, v8}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/play_billing/T1;->e(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    if-nez p0, :cond_a

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_7
    and-int p0, v5, v1

    .line 201
    .line 202
    int-to-long p0, p0

    .line 203
    invoke-static {p0, p1, v8}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    check-cast p0, Ljava/util/List;

    .line 208
    .line 209
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    if-nez p1, :cond_a

    .line 214
    .line 215
    invoke-virtual {v7, v9}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    move v3, v0

    .line 220
    :goto_2
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    if-ge v3, v4, :cond_a

    .line 225
    .line 226
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    invoke-interface {p1, v4}, Lcom/google/android/gms/internal/play_billing/T1;->e(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v4

    .line 234
    if-nez v4, :cond_8

    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_8
    add-int/lit8 v3, v3, 0x1

    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_9
    invoke-virtual/range {v7 .. v12}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-eqz p0, :cond_a

    .line 245
    .line 246
    invoke-virtual {v7, v9}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    and-int p1, v5, v1

    .line 251
    .line 252
    int-to-long v3, p1

    .line 253
    invoke-static {v3, v4, v8}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-interface {p0, p1}, Lcom/google/android/gms/internal/play_billing/T1;->e(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result p0

    .line 261
    if-nez p0, :cond_a

    .line 262
    .line 263
    :goto_3
    return v0

    .line 264
    :cond_a
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 265
    .line 266
    move-object p0, v7

    .line 267
    move-object p1, v8

    .line 268
    move v3, v10

    .line 269
    move v4, v11

    .line 270
    goto/16 :goto_0

    .line 271
    .line 272
    :cond_b
    move-object v7, p0

    .line 273
    move-object v8, p1

    .line 274
    iget-boolean p0, v7, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 275
    .line 276
    if-eqz p0, :cond_c

    .line 277
    .line 278
    move-object p1, v8

    .line 279
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 280
    .line 281
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 282
    .line 283
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/h1;->e()Z

    .line 284
    .line 285
    .line 286
    :cond_c
    return v6
.end method

.method public final f(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/Y0;)V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    const/4 v7, 0x2

    .line 8
    iget-boolean v2, v0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 16
    .line 17
    iget-object v3, v2, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/h1;->b()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/Map$Entry;

    .line 34
    .line 35
    move-object v11, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v11, 0x0

    .line 38
    :goto_0
    sget-object v12, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 39
    .line 40
    const v13, 0xfffff

    .line 41
    .line 42
    .line 43
    move v3, v13

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    :goto_1
    iget-object v5, v0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 47
    .line 48
    array-length v15, v5

    .line 49
    if-ge v2, v15, :cond_f

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 52
    .line 53
    .line 54
    move-result v15

    .line 55
    const/16 v16, 0x0

    .line 56
    .line 57
    invoke-static {v15}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    aget v14, v5, v2

    .line 62
    .line 63
    const/16 v17, 0x1

    .line 64
    .line 65
    const/16 v9, 0x11

    .line 66
    .line 67
    if-gt v10, v9, :cond_3

    .line 68
    .line 69
    add-int/lit8 v9, v2, 0x2

    .line 70
    .line 71
    aget v9, v5, v9

    .line 72
    .line 73
    and-int v7, v9, v13

    .line 74
    .line 75
    if-eq v7, v3, :cond_2

    .line 76
    .line 77
    if-ne v7, v13, :cond_1

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    int-to-long v3, v7

    .line 82
    invoke-virtual {v12, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    move v4, v3

    .line 87
    :goto_2
    move v3, v7

    .line 88
    :cond_2
    ushr-int/lit8 v7, v9, 0x14

    .line 89
    .line 90
    shl-int v7, v17, v7

    .line 91
    .line 92
    move/from16 v22, v7

    .line 93
    .line 94
    move-object v7, v5

    .line 95
    move/from16 v5, v22

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_3
    move-object v7, v5

    .line 99
    const/4 v5, 0x0

    .line 100
    :goto_3
    if-nez v11, :cond_e

    .line 101
    .line 102
    and-int v9, v15, v13

    .line 103
    .line 104
    int-to-long v8, v9

    .line 105
    const/16 v18, 0x3f

    .line 106
    .line 107
    const/4 v13, 0x4

    .line 108
    iget-object v15, v6, Lcom/google/android/gms/internal/play_billing/Y0;->a:Lcom/google/android/gms/internal/play_billing/W0;

    .line 109
    .line 110
    packed-switch v10, :pswitch_data_0

    .line 111
    .line 112
    .line 113
    :cond_4
    :goto_4
    const/4 v7, 0x2

    .line 114
    :goto_5
    const/4 v10, 0x0

    .line 115
    :cond_5
    :goto_6
    const/16 v19, 0x3

    .line 116
    .line 117
    goto/16 :goto_14

    .line 118
    .line 119
    :pswitch_0
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_4

    .line 124
    .line 125
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    check-cast v5, Lcom/google/android/gms/internal/play_billing/K0;

    .line 134
    .line 135
    const/4 v8, 0x3

    .line 136
    invoke-virtual {v15, v14, v8}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v7, v5, v6}, Lcom/google/android/gms/internal/play_billing/T1;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/Y0;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v15, v14, v13}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :pswitch_1
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_4

    .line 151
    .line 152
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 153
    .line 154
    .line 155
    move-result-wide v7

    .line 156
    add-long v9, v7, v7

    .line 157
    .line 158
    shr-long v7, v7, v18

    .line 159
    .line 160
    xor-long/2addr v7, v9

    .line 161
    invoke-virtual {v15, v14, v7, v8}, Lcom/google/android/gms/internal/play_billing/W0;->t(IJ)V

    .line 162
    .line 163
    .line 164
    goto :goto_4

    .line 165
    :pswitch_2
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_4

    .line 170
    .line 171
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    add-int v7, v5, v5

    .line 176
    .line 177
    shr-int/lit8 v5, v5, 0x1f

    .line 178
    .line 179
    xor-int/2addr v5, v7

    .line 180
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->r(II)V

    .line 181
    .line 182
    .line 183
    goto :goto_4

    .line 184
    :pswitch_3
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_4

    .line 189
    .line 190
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v7

    .line 194
    invoke-virtual {v15, v14, v7, v8}, Lcom/google/android/gms/internal/play_billing/W0;->j(IJ)V

    .line 195
    .line 196
    .line 197
    goto :goto_4

    .line 198
    :pswitch_4
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    if-eqz v5, :cond_4

    .line 203
    .line 204
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->h(II)V

    .line 209
    .line 210
    .line 211
    goto :goto_4

    .line 212
    :pswitch_5
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    if-eqz v5, :cond_4

    .line 217
    .line 218
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->l(II)V

    .line 223
    .line 224
    .line 225
    goto :goto_4

    .line 226
    :pswitch_6
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-eqz v5, :cond_4

    .line 231
    .line 232
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->r(II)V

    .line 237
    .line 238
    .line 239
    goto :goto_4

    .line 240
    :pswitch_7
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    if-eqz v5, :cond_4

    .line 245
    .line 246
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 251
    .line 252
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 253
    .line 254
    .line 255
    goto/16 :goto_4

    .line 256
    .line 257
    :pswitch_8
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    if-eqz v5, :cond_4

    .line 262
    .line 263
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    invoke-virtual {v6, v14, v5, v7}, Lcom/google/android/gms/internal/play_billing/Y0;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;)V

    .line 272
    .line 273
    .line 274
    goto/16 :goto_4

    .line 275
    .line 276
    :pswitch_9
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    if-eqz v5, :cond_4

    .line 281
    .line 282
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    instance-of v7, v5, Ljava/lang/String;

    .line 287
    .line 288
    if-eqz v7, :cond_6

    .line 289
    .line 290
    check-cast v5, Ljava/lang/String;

    .line 291
    .line 292
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->o(ILjava/lang/String;)V

    .line 293
    .line 294
    .line 295
    goto/16 :goto_4

    .line 296
    .line 297
    :cond_6
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 298
    .line 299
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 300
    .line 301
    .line 302
    goto/16 :goto_4

    .line 303
    .line 304
    :pswitch_a
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v5

    .line 308
    if-eqz v5, :cond_4

    .line 309
    .line 310
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    check-cast v5, Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 317
    .line 318
    .line 319
    move-result v5

    .line 320
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->e(IZ)V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_4

    .line 324
    .line 325
    :pswitch_b
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    if-eqz v5, :cond_4

    .line 330
    .line 331
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->h(II)V

    .line 336
    .line 337
    .line 338
    goto/16 :goto_4

    .line 339
    .line 340
    :pswitch_c
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    if-eqz v5, :cond_4

    .line 345
    .line 346
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 347
    .line 348
    .line 349
    move-result-wide v7

    .line 350
    invoke-virtual {v15, v14, v7, v8}, Lcom/google/android/gms/internal/play_billing/W0;->j(IJ)V

    .line 351
    .line 352
    .line 353
    goto/16 :goto_4

    .line 354
    .line 355
    :pswitch_d
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v5

    .line 359
    if-eqz v5, :cond_4

    .line 360
    .line 361
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->l(II)V

    .line 366
    .line 367
    .line 368
    goto/16 :goto_4

    .line 369
    .line 370
    :pswitch_e
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v5

    .line 374
    if-eqz v5, :cond_4

    .line 375
    .line 376
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 377
    .line 378
    .line 379
    move-result-wide v7

    .line 380
    invoke-virtual {v15, v14, v7, v8}, Lcom/google/android/gms/internal/play_billing/W0;->t(IJ)V

    .line 381
    .line 382
    .line 383
    goto/16 :goto_4

    .line 384
    .line 385
    :pswitch_f
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v5

    .line 389
    if-eqz v5, :cond_4

    .line 390
    .line 391
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 392
    .line 393
    .line 394
    move-result-wide v7

    .line 395
    invoke-virtual {v15, v14, v7, v8}, Lcom/google/android/gms/internal/play_billing/W0;->t(IJ)V

    .line 396
    .line 397
    .line 398
    goto/16 :goto_4

    .line 399
    .line 400
    :pswitch_10
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    if-eqz v5, :cond_4

    .line 405
    .line 406
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v5

    .line 410
    check-cast v5, Ljava/lang/Float;

    .line 411
    .line 412
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 413
    .line 414
    .line 415
    move-result v5

    .line 416
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 417
    .line 418
    .line 419
    move-result v5

    .line 420
    invoke-virtual {v15, v14, v5}, Lcom/google/android/gms/internal/play_billing/W0;->h(II)V

    .line 421
    .line 422
    .line 423
    goto/16 :goto_4

    .line 424
    .line 425
    :pswitch_11
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v5

    .line 429
    if-eqz v5, :cond_4

    .line 430
    .line 431
    invoke-static {v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v5

    .line 435
    check-cast v5, Ljava/lang/Double;

    .line 436
    .line 437
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 438
    .line 439
    .line 440
    move-result-wide v7

    .line 441
    invoke-static {v7, v8}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 442
    .line 443
    .line 444
    move-result-wide v7

    .line 445
    invoke-virtual {v15, v14, v7, v8}, Lcom/google/android/gms/internal/play_billing/W0;->j(IJ)V

    .line 446
    .line 447
    .line 448
    goto/16 :goto_4

    .line 449
    .line 450
    :pswitch_12
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v5

    .line 454
    if-eqz v5, :cond_7

    .line 455
    .line 456
    const/16 v19, 0x3

    .line 457
    .line 458
    div-int/lit8 v7, v2, 0x3

    .line 459
    .line 460
    iget-object v8, v0, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    .line 461
    .line 462
    add-int/2addr v7, v7

    .line 463
    aget-object v7, v8, v7

    .line 464
    .line 465
    check-cast v7, Lcom/google/android/gms/internal/play_billing/H1;

    .line 466
    .line 467
    iget-object v7, v7, Lcom/google/android/gms/internal/play_billing/H1;->a:LAd/c;

    .line 468
    .line 469
    check-cast v5, Lcom/google/android/gms/internal/play_billing/I1;

    .line 470
    .line 471
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/I1;->entrySet()Ljava/util/Set;

    .line 472
    .line 473
    .line 474
    move-result-object v5

    .line 475
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 480
    .line 481
    .line 482
    move-result v8

    .line 483
    if-eqz v8, :cond_7

    .line 484
    .line 485
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v8

    .line 489
    check-cast v8, Ljava/util/Map$Entry;

    .line 490
    .line 491
    const/4 v10, 0x2

    .line 492
    invoke-virtual {v15, v14, v10}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 493
    .line 494
    .line 495
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v9

    .line 499
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v13

    .line 503
    iget-object v10, v7, LAd/c;->b:Ljava/lang/Object;

    .line 504
    .line 505
    check-cast v10, Lcom/google/android/gms/internal/play_billing/r2;

    .line 506
    .line 507
    move/from16 v20, v3

    .line 508
    .line 509
    move/from16 v3, v17

    .line 510
    .line 511
    invoke-static {v10, v3, v9}, Lcom/google/android/gms/internal/play_billing/h1;->a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I

    .line 512
    .line 513
    .line 514
    move-result v9

    .line 515
    iget-object v3, v7, LAd/c;->c:Ljava/lang/Object;

    .line 516
    .line 517
    check-cast v3, Lcom/google/android/gms/internal/play_billing/r2;

    .line 518
    .line 519
    move-object/from16 v18, v7

    .line 520
    .line 521
    const/4 v7, 0x2

    .line 522
    invoke-static {v3, v7, v13}, Lcom/google/android/gms/internal/play_billing/h1;->a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I

    .line 523
    .line 524
    .line 525
    move-result v13

    .line 526
    add-int/2addr v13, v9

    .line 527
    invoke-virtual {v15, v13}, Lcom/google/android/gms/internal/play_billing/W0;->s(I)V

    .line 528
    .line 529
    .line 530
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v9

    .line 534
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v8

    .line 538
    const/4 v13, 0x1

    .line 539
    invoke-static {v15, v10, v13, v9}, Lcom/google/android/gms/internal/play_billing/h1;->d(Lcom/google/android/gms/internal/play_billing/W0;Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)V

    .line 540
    .line 541
    .line 542
    invoke-static {v15, v3, v7, v8}, Lcom/google/android/gms/internal/play_billing/h1;->d(Lcom/google/android/gms/internal/play_billing/W0;Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    move-object/from16 v7, v18

    .line 546
    .line 547
    move/from16 v3, v20

    .line 548
    .line 549
    const/16 v17, 0x1

    .line 550
    .line 551
    goto :goto_7

    .line 552
    :cond_7
    const/4 v7, 0x2

    .line 553
    :goto_8
    const/4 v10, 0x0

    .line 554
    :goto_9
    const/16 v17, 0x1

    .line 555
    .line 556
    goto/16 :goto_6

    .line 557
    .line 558
    :pswitch_13
    move/from16 v20, v3

    .line 559
    .line 560
    move-object v3, v7

    .line 561
    const/4 v7, 0x2

    .line 562
    aget v3, v3, v2

    .line 563
    .line 564
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v5

    .line 568
    check-cast v5, Ljava/util/List;

    .line 569
    .line 570
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 571
    .line 572
    .line 573
    move-result-object v8

    .line 574
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 575
    .line 576
    if-eqz v5, :cond_8

    .line 577
    .line 578
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 579
    .line 580
    .line 581
    move-result v9

    .line 582
    if-nez v9, :cond_8

    .line 583
    .line 584
    const/4 v9, 0x0

    .line 585
    :goto_a
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 586
    .line 587
    .line 588
    move-result v10

    .line 589
    if-ge v9, v10, :cond_8

    .line 590
    .line 591
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v10

    .line 595
    check-cast v10, Lcom/google/android/gms/internal/play_billing/K0;

    .line 596
    .line 597
    const/4 v14, 0x3

    .line 598
    invoke-virtual {v15, v3, v14}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v8, v10, v6}, Lcom/google/android/gms/internal/play_billing/T1;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/Y0;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v15, v3, v13}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 605
    .line 606
    .line 607
    const/4 v10, 0x1

    .line 608
    add-int/2addr v9, v10

    .line 609
    goto :goto_a

    .line 610
    :cond_8
    move/from16 v3, v20

    .line 611
    .line 612
    goto :goto_8

    .line 613
    :pswitch_14
    move/from16 v20, v3

    .line 614
    .line 615
    move-object v3, v7

    .line 616
    move/from16 v10, v17

    .line 617
    .line 618
    const/4 v7, 0x2

    .line 619
    aget v3, v3, v2

    .line 620
    .line 621
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v5

    .line 625
    check-cast v5, Ljava/util/List;

    .line 626
    .line 627
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->b(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 628
    .line 629
    .line 630
    :cond_9
    :goto_b
    move/from16 v3, v20

    .line 631
    .line 632
    goto/16 :goto_5

    .line 633
    .line 634
    :pswitch_15
    move/from16 v20, v3

    .line 635
    .line 636
    move-object v3, v7

    .line 637
    move/from16 v10, v17

    .line 638
    .line 639
    const/4 v7, 0x2

    .line 640
    aget v3, v3, v2

    .line 641
    .line 642
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v5

    .line 646
    check-cast v5, Ljava/util/List;

    .line 647
    .line 648
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->a(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 649
    .line 650
    .line 651
    goto :goto_b

    .line 652
    :pswitch_16
    move/from16 v20, v3

    .line 653
    .line 654
    move-object v3, v7

    .line 655
    move/from16 v10, v17

    .line 656
    .line 657
    const/4 v7, 0x2

    .line 658
    aget v3, v3, v2

    .line 659
    .line 660
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object v5

    .line 664
    check-cast v5, Ljava/util/List;

    .line 665
    .line 666
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->y(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 667
    .line 668
    .line 669
    goto :goto_b

    .line 670
    :pswitch_17
    move/from16 v20, v3

    .line 671
    .line 672
    move-object v3, v7

    .line 673
    move/from16 v10, v17

    .line 674
    .line 675
    const/4 v7, 0x2

    .line 676
    aget v3, v3, v2

    .line 677
    .line 678
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    move-result-object v5

    .line 682
    check-cast v5, Ljava/util/List;

    .line 683
    .line 684
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->x(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 685
    .line 686
    .line 687
    goto :goto_b

    .line 688
    :pswitch_18
    move/from16 v20, v3

    .line 689
    .line 690
    move-object v3, v7

    .line 691
    move/from16 v10, v17

    .line 692
    .line 693
    const/4 v7, 0x2

    .line 694
    aget v3, v3, v2

    .line 695
    .line 696
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v5

    .line 700
    check-cast v5, Ljava/util/List;

    .line 701
    .line 702
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->r(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 703
    .line 704
    .line 705
    goto :goto_b

    .line 706
    :pswitch_19
    move/from16 v20, v3

    .line 707
    .line 708
    move-object v3, v7

    .line 709
    move/from16 v10, v17

    .line 710
    .line 711
    const/4 v7, 0x2

    .line 712
    aget v3, v3, v2

    .line 713
    .line 714
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 715
    .line 716
    .line 717
    move-result-object v5

    .line 718
    check-cast v5, Ljava/util/List;

    .line 719
    .line 720
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->c(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 721
    .line 722
    .line 723
    goto :goto_b

    .line 724
    :pswitch_1a
    move/from16 v20, v3

    .line 725
    .line 726
    move-object v3, v7

    .line 727
    move/from16 v10, v17

    .line 728
    .line 729
    const/4 v7, 0x2

    .line 730
    aget v3, v3, v2

    .line 731
    .line 732
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v5

    .line 736
    check-cast v5, Ljava/util/List;

    .line 737
    .line 738
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->p(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 739
    .line 740
    .line 741
    goto :goto_b

    .line 742
    :pswitch_1b
    move/from16 v20, v3

    .line 743
    .line 744
    move-object v3, v7

    .line 745
    move/from16 v10, v17

    .line 746
    .line 747
    const/4 v7, 0x2

    .line 748
    aget v3, v3, v2

    .line 749
    .line 750
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    move-result-object v5

    .line 754
    check-cast v5, Ljava/util/List;

    .line 755
    .line 756
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->s(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 757
    .line 758
    .line 759
    goto/16 :goto_b

    .line 760
    .line 761
    :pswitch_1c
    move/from16 v20, v3

    .line 762
    .line 763
    move-object v3, v7

    .line 764
    move/from16 v10, v17

    .line 765
    .line 766
    const/4 v7, 0x2

    .line 767
    aget v3, v3, v2

    .line 768
    .line 769
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v5

    .line 773
    check-cast v5, Ljava/util/List;

    .line 774
    .line 775
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->t(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 776
    .line 777
    .line 778
    goto/16 :goto_b

    .line 779
    .line 780
    :pswitch_1d
    move/from16 v20, v3

    .line 781
    .line 782
    move-object v3, v7

    .line 783
    move/from16 v10, v17

    .line 784
    .line 785
    const/4 v7, 0x2

    .line 786
    aget v3, v3, v2

    .line 787
    .line 788
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v5

    .line 792
    check-cast v5, Ljava/util/List;

    .line 793
    .line 794
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->v(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 795
    .line 796
    .line 797
    goto/16 :goto_b

    .line 798
    .line 799
    :pswitch_1e
    move/from16 v20, v3

    .line 800
    .line 801
    move-object v3, v7

    .line 802
    move/from16 v10, v17

    .line 803
    .line 804
    const/4 v7, 0x2

    .line 805
    aget v3, v3, v2

    .line 806
    .line 807
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v5

    .line 811
    check-cast v5, Ljava/util/List;

    .line 812
    .line 813
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->d(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 814
    .line 815
    .line 816
    goto/16 :goto_b

    .line 817
    .line 818
    :pswitch_1f
    move/from16 v20, v3

    .line 819
    .line 820
    move-object v3, v7

    .line 821
    move/from16 v10, v17

    .line 822
    .line 823
    const/4 v7, 0x2

    .line 824
    aget v3, v3, v2

    .line 825
    .line 826
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 827
    .line 828
    .line 829
    move-result-object v5

    .line 830
    check-cast v5, Ljava/util/List;

    .line 831
    .line 832
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->w(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 833
    .line 834
    .line 835
    goto/16 :goto_b

    .line 836
    .line 837
    :pswitch_20
    move/from16 v20, v3

    .line 838
    .line 839
    move-object v3, v7

    .line 840
    move/from16 v10, v17

    .line 841
    .line 842
    const/4 v7, 0x2

    .line 843
    aget v3, v3, v2

    .line 844
    .line 845
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v5

    .line 849
    check-cast v5, Ljava/util/List;

    .line 850
    .line 851
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->u(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 852
    .line 853
    .line 854
    goto/16 :goto_b

    .line 855
    .line 856
    :pswitch_21
    move/from16 v20, v3

    .line 857
    .line 858
    move-object v3, v7

    .line 859
    move/from16 v10, v17

    .line 860
    .line 861
    const/4 v7, 0x2

    .line 862
    aget v3, v3, v2

    .line 863
    .line 864
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v5

    .line 868
    check-cast v5, Ljava/util/List;

    .line 869
    .line 870
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->q(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 871
    .line 872
    .line 873
    goto/16 :goto_b

    .line 874
    .line 875
    :pswitch_22
    move/from16 v20, v3

    .line 876
    .line 877
    move-object v3, v7

    .line 878
    const/4 v7, 0x2

    .line 879
    aget v3, v3, v2

    .line 880
    .line 881
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 882
    .line 883
    .line 884
    move-result-object v5

    .line 885
    check-cast v5, Ljava/util/List;

    .line 886
    .line 887
    const/4 v10, 0x0

    .line 888
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->b(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 889
    .line 890
    .line 891
    :goto_c
    move/from16 v3, v20

    .line 892
    .line 893
    goto/16 :goto_9

    .line 894
    .line 895
    :pswitch_23
    move/from16 v20, v3

    .line 896
    .line 897
    move-object v3, v7

    .line 898
    const/4 v7, 0x2

    .line 899
    const/4 v10, 0x0

    .line 900
    aget v3, v3, v2

    .line 901
    .line 902
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 903
    .line 904
    .line 905
    move-result-object v5

    .line 906
    check-cast v5, Ljava/util/List;

    .line 907
    .line 908
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->a(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 909
    .line 910
    .line 911
    goto :goto_c

    .line 912
    :pswitch_24
    move/from16 v20, v3

    .line 913
    .line 914
    move-object v3, v7

    .line 915
    const/4 v7, 0x2

    .line 916
    const/4 v10, 0x0

    .line 917
    aget v3, v3, v2

    .line 918
    .line 919
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 920
    .line 921
    .line 922
    move-result-object v5

    .line 923
    check-cast v5, Ljava/util/List;

    .line 924
    .line 925
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->y(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 926
    .line 927
    .line 928
    goto :goto_c

    .line 929
    :pswitch_25
    move/from16 v20, v3

    .line 930
    .line 931
    move-object v3, v7

    .line 932
    const/4 v7, 0x2

    .line 933
    const/4 v10, 0x0

    .line 934
    aget v3, v3, v2

    .line 935
    .line 936
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v5

    .line 940
    check-cast v5, Ljava/util/List;

    .line 941
    .line 942
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->x(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 943
    .line 944
    .line 945
    goto :goto_c

    .line 946
    :pswitch_26
    move/from16 v20, v3

    .line 947
    .line 948
    move-object v3, v7

    .line 949
    const/4 v7, 0x2

    .line 950
    const/4 v10, 0x0

    .line 951
    aget v3, v3, v2

    .line 952
    .line 953
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 954
    .line 955
    .line 956
    move-result-object v5

    .line 957
    check-cast v5, Ljava/util/List;

    .line 958
    .line 959
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->r(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 960
    .line 961
    .line 962
    goto :goto_c

    .line 963
    :pswitch_27
    move/from16 v20, v3

    .line 964
    .line 965
    move-object v3, v7

    .line 966
    const/4 v7, 0x2

    .line 967
    const/4 v10, 0x0

    .line 968
    aget v3, v3, v2

    .line 969
    .line 970
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v5

    .line 974
    check-cast v5, Ljava/util/List;

    .line 975
    .line 976
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->c(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 977
    .line 978
    .line 979
    goto :goto_c

    .line 980
    :pswitch_28
    move/from16 v20, v3

    .line 981
    .line 982
    move-object v3, v7

    .line 983
    const/4 v7, 0x2

    .line 984
    aget v3, v3, v2

    .line 985
    .line 986
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v5

    .line 990
    check-cast v5, Ljava/util/List;

    .line 991
    .line 992
    sget-object v8, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 993
    .line 994
    if-eqz v5, :cond_8

    .line 995
    .line 996
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 997
    .line 998
    .line 999
    move-result v8

    .line 1000
    if-nez v8, :cond_8

    .line 1001
    .line 1002
    const/4 v10, 0x0

    .line 1003
    :goto_d
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1004
    .line 1005
    .line 1006
    move-result v8

    .line 1007
    if-ge v10, v8, :cond_8

    .line 1008
    .line 1009
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v8

    .line 1013
    check-cast v8, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1014
    .line 1015
    invoke-virtual {v15, v3, v8}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 1016
    .line 1017
    .line 1018
    const/16 v17, 0x1

    .line 1019
    .line 1020
    add-int/lit8 v10, v10, 0x1

    .line 1021
    .line 1022
    goto :goto_d

    .line 1023
    :pswitch_29
    move/from16 v20, v3

    .line 1024
    .line 1025
    move-object v3, v7

    .line 1026
    const/4 v7, 0x2

    .line 1027
    aget v3, v3, v2

    .line 1028
    .line 1029
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v5

    .line 1033
    check-cast v5, Ljava/util/List;

    .line 1034
    .line 1035
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v8

    .line 1039
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1040
    .line 1041
    if-eqz v5, :cond_8

    .line 1042
    .line 1043
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 1044
    .line 1045
    .line 1046
    move-result v9

    .line 1047
    if-nez v9, :cond_8

    .line 1048
    .line 1049
    const/4 v10, 0x0

    .line 1050
    :goto_e
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1051
    .line 1052
    .line 1053
    move-result v9

    .line 1054
    if-ge v10, v9, :cond_8

    .line 1055
    .line 1056
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v9

    .line 1060
    invoke-virtual {v6, v3, v9, v8}, Lcom/google/android/gms/internal/play_billing/Y0;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;)V

    .line 1061
    .line 1062
    .line 1063
    const/16 v17, 0x1

    .line 1064
    .line 1065
    add-int/lit8 v10, v10, 0x1

    .line 1066
    .line 1067
    goto :goto_e

    .line 1068
    :pswitch_2a
    move/from16 v20, v3

    .line 1069
    .line 1070
    move-object v3, v7

    .line 1071
    const/4 v7, 0x2

    .line 1072
    aget v3, v3, v2

    .line 1073
    .line 1074
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v5

    .line 1078
    check-cast v5, Ljava/util/List;

    .line 1079
    .line 1080
    sget-object v8, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1081
    .line 1082
    if-eqz v5, :cond_c

    .line 1083
    .line 1084
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 1085
    .line 1086
    .line 1087
    move-result v8

    .line 1088
    if-nez v8, :cond_c

    .line 1089
    .line 1090
    instance-of v8, v5, Lcom/google/android/gms/internal/play_billing/D1;

    .line 1091
    .line 1092
    if-eqz v8, :cond_b

    .line 1093
    .line 1094
    move-object v8, v5

    .line 1095
    check-cast v8, Lcom/google/android/gms/internal/play_billing/D1;

    .line 1096
    .line 1097
    const/4 v10, 0x0

    .line 1098
    :goto_f
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1099
    .line 1100
    .line 1101
    move-result v9

    .line 1102
    if-ge v10, v9, :cond_c

    .line 1103
    .line 1104
    invoke-interface {v8}, Lcom/google/android/gms/internal/play_billing/D1;->a()Ljava/lang/Object;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v9

    .line 1108
    instance-of v13, v9, Ljava/lang/String;

    .line 1109
    .line 1110
    if-eqz v13, :cond_a

    .line 1111
    .line 1112
    check-cast v9, Ljava/lang/String;

    .line 1113
    .line 1114
    invoke-virtual {v15, v3, v9}, Lcom/google/android/gms/internal/play_billing/W0;->o(ILjava/lang/String;)V

    .line 1115
    .line 1116
    .line 1117
    :goto_10
    const/16 v17, 0x1

    .line 1118
    .line 1119
    goto :goto_11

    .line 1120
    :cond_a
    check-cast v9, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1121
    .line 1122
    invoke-virtual {v15, v3, v9}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 1123
    .line 1124
    .line 1125
    goto :goto_10

    .line 1126
    :goto_11
    add-int/lit8 v10, v10, 0x1

    .line 1127
    .line 1128
    goto :goto_f

    .line 1129
    :cond_b
    const/16 v17, 0x1

    .line 1130
    .line 1131
    const/4 v10, 0x0

    .line 1132
    :goto_12
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1133
    .line 1134
    .line 1135
    move-result v8

    .line 1136
    if-ge v10, v8, :cond_9

    .line 1137
    .line 1138
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v8

    .line 1142
    check-cast v8, Ljava/lang/String;

    .line 1143
    .line 1144
    invoke-virtual {v15, v3, v8}, Lcom/google/android/gms/internal/play_billing/W0;->o(ILjava/lang/String;)V

    .line 1145
    .line 1146
    .line 1147
    add-int/lit8 v10, v10, 0x1

    .line 1148
    .line 1149
    goto :goto_12

    .line 1150
    :cond_c
    const/16 v17, 0x1

    .line 1151
    .line 1152
    goto/16 :goto_b

    .line 1153
    .line 1154
    :pswitch_2b
    move/from16 v20, v3

    .line 1155
    .line 1156
    move-object v3, v7

    .line 1157
    const/4 v7, 0x2

    .line 1158
    aget v3, v3, v2

    .line 1159
    .line 1160
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v5

    .line 1164
    check-cast v5, Ljava/util/List;

    .line 1165
    .line 1166
    const/4 v10, 0x0

    .line 1167
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->p(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1168
    .line 1169
    .line 1170
    :goto_13
    move/from16 v3, v20

    .line 1171
    .line 1172
    goto/16 :goto_6

    .line 1173
    .line 1174
    :pswitch_2c
    move/from16 v20, v3

    .line 1175
    .line 1176
    move-object v3, v7

    .line 1177
    const/4 v7, 0x2

    .line 1178
    const/4 v10, 0x0

    .line 1179
    aget v3, v3, v2

    .line 1180
    .line 1181
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v5

    .line 1185
    check-cast v5, Ljava/util/List;

    .line 1186
    .line 1187
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->s(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1188
    .line 1189
    .line 1190
    goto :goto_13

    .line 1191
    :pswitch_2d
    move/from16 v20, v3

    .line 1192
    .line 1193
    move-object v3, v7

    .line 1194
    const/4 v7, 0x2

    .line 1195
    const/4 v10, 0x0

    .line 1196
    aget v3, v3, v2

    .line 1197
    .line 1198
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v5

    .line 1202
    check-cast v5, Ljava/util/List;

    .line 1203
    .line 1204
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->t(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1205
    .line 1206
    .line 1207
    goto :goto_13

    .line 1208
    :pswitch_2e
    move/from16 v20, v3

    .line 1209
    .line 1210
    move-object v3, v7

    .line 1211
    const/4 v7, 0x2

    .line 1212
    const/4 v10, 0x0

    .line 1213
    aget v3, v3, v2

    .line 1214
    .line 1215
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v5

    .line 1219
    check-cast v5, Ljava/util/List;

    .line 1220
    .line 1221
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->v(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1222
    .line 1223
    .line 1224
    goto :goto_13

    .line 1225
    :pswitch_2f
    move/from16 v20, v3

    .line 1226
    .line 1227
    move-object v3, v7

    .line 1228
    const/4 v7, 0x2

    .line 1229
    const/4 v10, 0x0

    .line 1230
    aget v3, v3, v2

    .line 1231
    .line 1232
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v5

    .line 1236
    check-cast v5, Ljava/util/List;

    .line 1237
    .line 1238
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->d(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1239
    .line 1240
    .line 1241
    goto :goto_13

    .line 1242
    :pswitch_30
    move/from16 v20, v3

    .line 1243
    .line 1244
    move-object v3, v7

    .line 1245
    const/4 v7, 0x2

    .line 1246
    const/4 v10, 0x0

    .line 1247
    aget v3, v3, v2

    .line 1248
    .line 1249
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v5

    .line 1253
    check-cast v5, Ljava/util/List;

    .line 1254
    .line 1255
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->w(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1256
    .line 1257
    .line 1258
    goto :goto_13

    .line 1259
    :pswitch_31
    move/from16 v20, v3

    .line 1260
    .line 1261
    move-object v3, v7

    .line 1262
    const/4 v7, 0x2

    .line 1263
    const/4 v10, 0x0

    .line 1264
    aget v3, v3, v2

    .line 1265
    .line 1266
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v5

    .line 1270
    check-cast v5, Ljava/util/List;

    .line 1271
    .line 1272
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->u(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1273
    .line 1274
    .line 1275
    goto :goto_13

    .line 1276
    :pswitch_32
    move/from16 v20, v3

    .line 1277
    .line 1278
    move-object v3, v7

    .line 1279
    const/4 v7, 0x2

    .line 1280
    const/4 v10, 0x0

    .line 1281
    aget v3, v3, v2

    .line 1282
    .line 1283
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v5

    .line 1287
    check-cast v5, Ljava/util/List;

    .line 1288
    .line 1289
    invoke-static {v3, v5, v6, v10}, Lcom/google/android/gms/internal/play_billing/U1;->q(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/Y0;Z)V

    .line 1290
    .line 1291
    .line 1292
    goto :goto_13

    .line 1293
    :pswitch_33
    const/4 v7, 0x2

    .line 1294
    const/4 v10, 0x0

    .line 1295
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1296
    .line 1297
    .line 1298
    move-result v5

    .line 1299
    if-eqz v5, :cond_5

    .line 1300
    .line 1301
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v5

    .line 1305
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v8

    .line 1309
    check-cast v5, Lcom/google/android/gms/internal/play_billing/K0;

    .line 1310
    .line 1311
    const/4 v9, 0x3

    .line 1312
    invoke-virtual {v15, v14, v9}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 1313
    .line 1314
    .line 1315
    invoke-interface {v8, v5, v6}, Lcom/google/android/gms/internal/play_billing/T1;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/Y0;)V

    .line 1316
    .line 1317
    .line 1318
    invoke-virtual {v15, v14, v13}, Lcom/google/android/gms/internal/play_billing/W0;->q(II)V

    .line 1319
    .line 1320
    .line 1321
    goto/16 :goto_6

    .line 1322
    .line 1323
    :pswitch_34
    const/4 v7, 0x2

    .line 1324
    const/4 v10, 0x0

    .line 1325
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1326
    .line 1327
    .line 1328
    move-result v5

    .line 1329
    if-eqz v5, :cond_5

    .line 1330
    .line 1331
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1332
    .line 1333
    .line 1334
    move-result-wide v8

    .line 1335
    add-long v20, v8, v8

    .line 1336
    .line 1337
    shr-long v8, v8, v18

    .line 1338
    .line 1339
    xor-long v8, v20, v8

    .line 1340
    .line 1341
    invoke-virtual {v15, v14, v8, v9}, Lcom/google/android/gms/internal/play_billing/W0;->t(IJ)V

    .line 1342
    .line 1343
    .line 1344
    goto/16 :goto_6

    .line 1345
    .line 1346
    :pswitch_35
    const/4 v7, 0x2

    .line 1347
    const/4 v10, 0x0

    .line 1348
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1349
    .line 1350
    .line 1351
    move-result v5

    .line 1352
    if-eqz v5, :cond_5

    .line 1353
    .line 1354
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1355
    .line 1356
    .line 1357
    move-result v0

    .line 1358
    add-int v5, v0, v0

    .line 1359
    .line 1360
    shr-int/lit8 v0, v0, 0x1f

    .line 1361
    .line 1362
    xor-int/2addr v0, v5

    .line 1363
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->r(II)V

    .line 1364
    .line 1365
    .line 1366
    goto/16 :goto_6

    .line 1367
    .line 1368
    :pswitch_36
    const/4 v7, 0x2

    .line 1369
    const/4 v10, 0x0

    .line 1370
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1371
    .line 1372
    .line 1373
    move-result v5

    .line 1374
    if-eqz v5, :cond_5

    .line 1375
    .line 1376
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1377
    .line 1378
    .line 1379
    move-result-wide v8

    .line 1380
    invoke-virtual {v15, v14, v8, v9}, Lcom/google/android/gms/internal/play_billing/W0;->j(IJ)V

    .line 1381
    .line 1382
    .line 1383
    goto/16 :goto_6

    .line 1384
    .line 1385
    :pswitch_37
    const/4 v7, 0x2

    .line 1386
    const/4 v10, 0x0

    .line 1387
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1388
    .line 1389
    .line 1390
    move-result v5

    .line 1391
    if-eqz v5, :cond_5

    .line 1392
    .line 1393
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1394
    .line 1395
    .line 1396
    move-result v0

    .line 1397
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->h(II)V

    .line 1398
    .line 1399
    .line 1400
    goto/16 :goto_6

    .line 1401
    .line 1402
    :pswitch_38
    const/4 v7, 0x2

    .line 1403
    const/4 v10, 0x0

    .line 1404
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1405
    .line 1406
    .line 1407
    move-result v5

    .line 1408
    if-eqz v5, :cond_5

    .line 1409
    .line 1410
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1411
    .line 1412
    .line 1413
    move-result v0

    .line 1414
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->l(II)V

    .line 1415
    .line 1416
    .line 1417
    goto/16 :goto_6

    .line 1418
    .line 1419
    :pswitch_39
    const/4 v7, 0x2

    .line 1420
    const/4 v10, 0x0

    .line 1421
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1422
    .line 1423
    .line 1424
    move-result v5

    .line 1425
    if-eqz v5, :cond_5

    .line 1426
    .line 1427
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1428
    .line 1429
    .line 1430
    move-result v0

    .line 1431
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->r(II)V

    .line 1432
    .line 1433
    .line 1434
    goto/16 :goto_6

    .line 1435
    .line 1436
    :pswitch_3a
    const/4 v7, 0x2

    .line 1437
    const/4 v10, 0x0

    .line 1438
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1439
    .line 1440
    .line 1441
    move-result v5

    .line 1442
    if-eqz v5, :cond_5

    .line 1443
    .line 1444
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v0

    .line 1448
    check-cast v0, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1449
    .line 1450
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 1451
    .line 1452
    .line 1453
    goto/16 :goto_6

    .line 1454
    .line 1455
    :pswitch_3b
    const/4 v7, 0x2

    .line 1456
    const/4 v10, 0x0

    .line 1457
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1458
    .line 1459
    .line 1460
    move-result v5

    .line 1461
    if-eqz v5, :cond_5

    .line 1462
    .line 1463
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1464
    .line 1465
    .line 1466
    move-result-object v5

    .line 1467
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v8

    .line 1471
    invoke-virtual {v6, v14, v5, v8}, Lcom/google/android/gms/internal/play_billing/Y0;->a(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;)V

    .line 1472
    .line 1473
    .line 1474
    goto/16 :goto_6

    .line 1475
    .line 1476
    :pswitch_3c
    const/4 v7, 0x2

    .line 1477
    const/4 v10, 0x0

    .line 1478
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1479
    .line 1480
    .line 1481
    move-result v5

    .line 1482
    if-eqz v5, :cond_5

    .line 1483
    .line 1484
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v0

    .line 1488
    instance-of v5, v0, Ljava/lang/String;

    .line 1489
    .line 1490
    if-eqz v5, :cond_d

    .line 1491
    .line 1492
    check-cast v0, Ljava/lang/String;

    .line 1493
    .line 1494
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->o(ILjava/lang/String;)V

    .line 1495
    .line 1496
    .line 1497
    goto/16 :goto_6

    .line 1498
    .line 1499
    :cond_d
    check-cast v0, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1500
    .line 1501
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->f(ILcom/google/android/gms/internal/play_billing/U0;)V

    .line 1502
    .line 1503
    .line 1504
    goto/16 :goto_6

    .line 1505
    .line 1506
    :pswitch_3d
    const/4 v7, 0x2

    .line 1507
    const/4 v10, 0x0

    .line 1508
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1509
    .line 1510
    .line 1511
    move-result v5

    .line 1512
    if-eqz v5, :cond_5

    .line 1513
    .line 1514
    sget-object v0, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 1515
    .line 1516
    invoke-virtual {v0, v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/j2;->f(JLjava/lang/Object;)Z

    .line 1517
    .line 1518
    .line 1519
    move-result v0

    .line 1520
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->e(IZ)V

    .line 1521
    .line 1522
    .line 1523
    goto/16 :goto_6

    .line 1524
    .line 1525
    :pswitch_3e
    const/4 v7, 0x2

    .line 1526
    const/4 v10, 0x0

    .line 1527
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1528
    .line 1529
    .line 1530
    move-result v5

    .line 1531
    if-eqz v5, :cond_5

    .line 1532
    .line 1533
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1534
    .line 1535
    .line 1536
    move-result v0

    .line 1537
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->h(II)V

    .line 1538
    .line 1539
    .line 1540
    goto/16 :goto_6

    .line 1541
    .line 1542
    :pswitch_3f
    const/4 v7, 0x2

    .line 1543
    const/4 v10, 0x0

    .line 1544
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1545
    .line 1546
    .line 1547
    move-result v5

    .line 1548
    if-eqz v5, :cond_5

    .line 1549
    .line 1550
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1551
    .line 1552
    .line 1553
    move-result-wide v8

    .line 1554
    invoke-virtual {v15, v14, v8, v9}, Lcom/google/android/gms/internal/play_billing/W0;->j(IJ)V

    .line 1555
    .line 1556
    .line 1557
    goto/16 :goto_6

    .line 1558
    .line 1559
    :pswitch_40
    const/4 v7, 0x2

    .line 1560
    const/4 v10, 0x0

    .line 1561
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1562
    .line 1563
    .line 1564
    move-result v5

    .line 1565
    if-eqz v5, :cond_5

    .line 1566
    .line 1567
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1568
    .line 1569
    .line 1570
    move-result v0

    .line 1571
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->l(II)V

    .line 1572
    .line 1573
    .line 1574
    goto/16 :goto_6

    .line 1575
    .line 1576
    :pswitch_41
    const/4 v7, 0x2

    .line 1577
    const/4 v10, 0x0

    .line 1578
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1579
    .line 1580
    .line 1581
    move-result v5

    .line 1582
    if-eqz v5, :cond_5

    .line 1583
    .line 1584
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1585
    .line 1586
    .line 1587
    move-result-wide v8

    .line 1588
    invoke-virtual {v15, v14, v8, v9}, Lcom/google/android/gms/internal/play_billing/W0;->t(IJ)V

    .line 1589
    .line 1590
    .line 1591
    goto/16 :goto_6

    .line 1592
    .line 1593
    :pswitch_42
    const/4 v7, 0x2

    .line 1594
    const/4 v10, 0x0

    .line 1595
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1596
    .line 1597
    .line 1598
    move-result v5

    .line 1599
    if-eqz v5, :cond_5

    .line 1600
    .line 1601
    invoke-virtual {v12, v1, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1602
    .line 1603
    .line 1604
    move-result-wide v8

    .line 1605
    invoke-virtual {v15, v14, v8, v9}, Lcom/google/android/gms/internal/play_billing/W0;->t(IJ)V

    .line 1606
    .line 1607
    .line 1608
    goto/16 :goto_6

    .line 1609
    .line 1610
    :pswitch_43
    const/4 v7, 0x2

    .line 1611
    const/4 v10, 0x0

    .line 1612
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1613
    .line 1614
    .line 1615
    move-result v5

    .line 1616
    if-eqz v5, :cond_5

    .line 1617
    .line 1618
    sget-object v0, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 1619
    .line 1620
    invoke-virtual {v0, v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/j2;->b(JLjava/lang/Object;)F

    .line 1621
    .line 1622
    .line 1623
    move-result v0

    .line 1624
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 1625
    .line 1626
    .line 1627
    move-result v0

    .line 1628
    invoke-virtual {v15, v14, v0}, Lcom/google/android/gms/internal/play_billing/W0;->h(II)V

    .line 1629
    .line 1630
    .line 1631
    goto/16 :goto_6

    .line 1632
    .line 1633
    :pswitch_44
    const/4 v7, 0x2

    .line 1634
    const/4 v10, 0x0

    .line 1635
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1636
    .line 1637
    .line 1638
    move-result v5

    .line 1639
    if-eqz v5, :cond_5

    .line 1640
    .line 1641
    sget-object v0, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 1642
    .line 1643
    invoke-virtual {v0, v8, v9, v1}, Lcom/google/android/gms/internal/play_billing/j2;->a(JLjava/lang/Object;)D

    .line 1644
    .line 1645
    .line 1646
    move-result-wide v8

    .line 1647
    invoke-static {v8, v9}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 1648
    .line 1649
    .line 1650
    move-result-wide v8

    .line 1651
    invoke-virtual {v15, v14, v8, v9}, Lcom/google/android/gms/internal/play_billing/W0;->j(IJ)V

    .line 1652
    .line 1653
    .line 1654
    goto/16 :goto_6

    .line 1655
    .line 1656
    :goto_14
    add-int/lit8 v2, v2, 0x3

    .line 1657
    .line 1658
    const v13, 0xfffff

    .line 1659
    .line 1660
    .line 1661
    move-object/from16 v0, p0

    .line 1662
    .line 1663
    goto/16 :goto_1

    .line 1664
    .line 1665
    :cond_e
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1666
    .line 1667
    .line 1668
    move-result-object v0

    .line 1669
    check-cast v0, Lcom/google/android/gms/internal/play_billing/n1;

    .line 1670
    .line 1671
    throw v16

    .line 1672
    :cond_f
    const/16 v16, 0x0

    .line 1673
    .line 1674
    if-nez v11, :cond_10

    .line 1675
    .line 1676
    move-object v0, v1

    .line 1677
    check-cast v0, Lcom/google/android/gms/internal/play_billing/p1;

    .line 1678
    .line 1679
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 1680
    .line 1681
    invoke-virtual {v0, v6}, Lcom/google/android/gms/internal/play_billing/f2;->d(Lcom/google/android/gms/internal/play_billing/Y0;)V

    .line 1682
    .line 1683
    .line 1684
    return-void

    .line 1685
    :cond_10
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1686
    .line 1687
    .line 1688
    move-result-object v0

    .line 1689
    check-cast v0, Lcom/google/android/gms/internal/play_billing/n1;

    .line 1690
    .line 1691
    throw v16

    .line 1692
    nop

    .line 1693
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Lcom/google/android/gms/internal/play_billing/p1;)I
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v6, 0x2

    .line 6
    const/4 v7, 0x1

    .line 7
    sget-object v8, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 8
    .line 9
    const v10, 0xfffff

    .line 10
    .line 11
    .line 12
    move v3, v10

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v11, 0x0

    .line 16
    :goto_0
    iget-object v5, v0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 17
    .line 18
    array-length v12, v5

    .line 19
    if-ge v2, v12, :cond_23

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 22
    .line 23
    .line 24
    move-result v12

    .line 25
    invoke-static {v12}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 26
    .line 27
    .line 28
    move-result v13

    .line 29
    aget v14, v5, v2

    .line 30
    .line 31
    add-int/lit8 v15, v2, 0x2

    .line 32
    .line 33
    aget v5, v5, v15

    .line 34
    .line 35
    and-int v15, v5, v10

    .line 36
    .line 37
    const/16 v9, 0x11

    .line 38
    .line 39
    if-gt v13, v9, :cond_2

    .line 40
    .line 41
    if-eq v15, v3, :cond_1

    .line 42
    .line 43
    if-ne v15, v10, :cond_0

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    int-to-long v3, v15

    .line 48
    invoke-virtual {v8, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    move v4, v3

    .line 53
    :goto_1
    move v3, v15

    .line 54
    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    .line 55
    .line 56
    shl-int v5, v7, v5

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/4 v5, 0x0

    .line 60
    :goto_2
    and-int v9, v12, v10

    .line 61
    .line 62
    sget-object v12, Lcom/google/android/gms/internal/play_billing/i1;->zzJ:Lcom/google/android/gms/internal/play_billing/i1;

    .line 63
    .line 64
    invoke-virtual {v12}, Lcom/google/android/gms/internal/play_billing/i1;->a()I

    .line 65
    .line 66
    .line 67
    move-result v12

    .line 68
    if-lt v13, v12, :cond_3

    .line 69
    .line 70
    sget-object v12, Lcom/google/android/gms/internal/play_billing/i1;->zzW:Lcom/google/android/gms/internal/play_billing/i1;

    .line 71
    .line 72
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    :cond_3
    int-to-long v6, v9

    .line 76
    const/16 v9, 0x8

    .line 77
    .line 78
    const/4 v10, 0x4

    .line 79
    const/16 v16, 0x3f

    .line 80
    .line 81
    packed-switch v13, :pswitch_data_0

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :pswitch_0
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_4

    .line 90
    .line 91
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Lcom/google/android/gms/internal/play_billing/L1;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    sget-object v7, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 102
    .line 103
    shl-int/lit8 v7, v14, 0x3

    .line 104
    .line 105
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    add-int/2addr v7, v7

    .line 110
    check-cast v5, Lcom/google/android/gms/internal/play_billing/K0;

    .line 111
    .line 112
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    add-int/2addr v5, v7

    .line 117
    add-int/2addr v11, v5

    .line 118
    :cond_4
    :goto_3
    const/4 v12, 0x2

    .line 119
    :cond_5
    :goto_4
    const/4 v15, 0x1

    .line 120
    goto/16 :goto_1f

    .line 121
    .line 122
    :pswitch_1
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_4

    .line 127
    .line 128
    shl-int/lit8 v5, v14, 0x3

    .line 129
    .line 130
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v6

    .line 134
    add-long v9, v6, v6

    .line 135
    .line 136
    shr-long v6, v6, v16

    .line 137
    .line 138
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    xor-long/2addr v6, v9

    .line 143
    invoke-static {v6, v7}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    :goto_5
    add-int/2addr v6, v5

    .line 148
    add-int/2addr v11, v6

    .line 149
    goto :goto_3

    .line 150
    :pswitch_2
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v5

    .line 154
    if-eqz v5, :cond_4

    .line 155
    .line 156
    shl-int/lit8 v5, v14, 0x3

    .line 157
    .line 158
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    add-int v7, v6, v6

    .line 163
    .line 164
    shr-int/lit8 v6, v6, 0x1f

    .line 165
    .line 166
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    xor-int/2addr v6, v7

    .line 171
    invoke-static {v6, v5, v11}, LC3/k;->a(III)I

    .line 172
    .line 173
    .line 174
    move-result v11

    .line 175
    goto :goto_3

    .line 176
    :pswitch_3
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-eqz v5, :cond_4

    .line 181
    .line 182
    shl-int/lit8 v5, v14, 0x3

    .line 183
    .line 184
    invoke-static {v5, v9, v11}, LC3/k;->a(III)I

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    goto :goto_3

    .line 189
    :pswitch_4
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    if-eqz v5, :cond_4

    .line 194
    .line 195
    shl-int/lit8 v5, v14, 0x3

    .line 196
    .line 197
    invoke-static {v5, v10, v11}, LC3/k;->a(III)I

    .line 198
    .line 199
    .line 200
    move-result v11

    .line 201
    goto :goto_3

    .line 202
    :pswitch_5
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-eqz v5, :cond_4

    .line 207
    .line 208
    shl-int/lit8 v5, v14, 0x3

    .line 209
    .line 210
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    int-to-long v6, v6

    .line 215
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    invoke-static {v6, v7}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    goto :goto_5

    .line 224
    :pswitch_6
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_4

    .line 229
    .line 230
    shl-int/lit8 v5, v14, 0x3

    .line 231
    .line 232
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    invoke-static {v6, v5, v11}, LC3/k;->a(III)I

    .line 241
    .line 242
    .line 243
    move-result v11

    .line 244
    goto :goto_3

    .line 245
    :pswitch_7
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_4

    .line 250
    .line 251
    shl-int/lit8 v5, v14, 0x3

    .line 252
    .line 253
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    check-cast v6, Lcom/google/android/gms/internal/play_billing/U0;

    .line 258
    .line 259
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    invoke-virtual {v6}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    invoke-static {v6, v6, v5, v11}, LA/b;->a(IIII)I

    .line 268
    .line 269
    .line 270
    move-result v11

    .line 271
    goto/16 :goto_3

    .line 272
    .line 273
    :pswitch_8
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_4

    .line 278
    .line 279
    shl-int/lit8 v5, v14, 0x3

    .line 280
    .line 281
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 286
    .line 287
    .line 288
    move-result-object v7

    .line 289
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 290
    .line 291
    check-cast v6, Lcom/google/android/gms/internal/play_billing/K0;

    .line 292
    .line 293
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    invoke-virtual {v6, v7}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 298
    .line 299
    .line 300
    move-result v6

    .line 301
    invoke-static {v6, v6, v5, v11}, LA/b;->a(IIII)I

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    goto/16 :goto_3

    .line 306
    .line 307
    :pswitch_9
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-eqz v5, :cond_4

    .line 312
    .line 313
    shl-int/lit8 v5, v14, 0x3

    .line 314
    .line 315
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    instance-of v7, v6, Lcom/google/android/gms/internal/play_billing/U0;

    .line 320
    .line 321
    if-eqz v7, :cond_6

    .line 322
    .line 323
    check-cast v6, Lcom/google/android/gms/internal/play_billing/U0;

    .line 324
    .line 325
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    invoke-virtual {v6}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    invoke-static {v6, v6, v5, v11}, LA/b;->a(IIII)I

    .line 334
    .line 335
    .line 336
    move-result v11

    .line 337
    goto/16 :goto_3

    .line 338
    .line 339
    :cond_6
    check-cast v6, Ljava/lang/String;

    .line 340
    .line 341
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    sget v7, Lcom/google/android/gms/internal/play_billing/o2;->a:I

    .line 346
    .line 347
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/l2;->a(Ljava/lang/String;)I

    .line 348
    .line 349
    .line 350
    move-result v6

    .line 351
    invoke-static {v6, v6, v5, v11}, LA/b;->a(IIII)I

    .line 352
    .line 353
    .line 354
    move-result v11

    .line 355
    goto/16 :goto_3

    .line 356
    .line 357
    :pswitch_a
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-eqz v5, :cond_4

    .line 362
    .line 363
    shl-int/lit8 v5, v14, 0x3

    .line 364
    .line 365
    const/4 v15, 0x1

    .line 366
    invoke-static {v5, v15, v11}, LC3/k;->a(III)I

    .line 367
    .line 368
    .line 369
    move-result v11

    .line 370
    goto/16 :goto_3

    .line 371
    .line 372
    :pswitch_b
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v5

    .line 376
    if-eqz v5, :cond_4

    .line 377
    .line 378
    shl-int/lit8 v5, v14, 0x3

    .line 379
    .line 380
    invoke-static {v5, v10, v11}, LC3/k;->a(III)I

    .line 381
    .line 382
    .line 383
    move-result v11

    .line 384
    goto/16 :goto_3

    .line 385
    .line 386
    :pswitch_c
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    if-eqz v5, :cond_4

    .line 391
    .line 392
    shl-int/lit8 v5, v14, 0x3

    .line 393
    .line 394
    invoke-static {v5, v9, v11}, LC3/k;->a(III)I

    .line 395
    .line 396
    .line 397
    move-result v11

    .line 398
    goto/16 :goto_3

    .line 399
    .line 400
    :pswitch_d
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v5

    .line 404
    if-eqz v5, :cond_4

    .line 405
    .line 406
    shl-int/lit8 v5, v14, 0x3

    .line 407
    .line 408
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->x(JLjava/lang/Object;)I

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    int-to-long v6, v6

    .line 413
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    invoke-static {v6, v7}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 418
    .line 419
    .line 420
    move-result v6

    .line 421
    goto/16 :goto_5

    .line 422
    .line 423
    :pswitch_e
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v5

    .line 427
    if-eqz v5, :cond_4

    .line 428
    .line 429
    shl-int/lit8 v5, v14, 0x3

    .line 430
    .line 431
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 432
    .line 433
    .line 434
    move-result-wide v6

    .line 435
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    invoke-static {v6, v7}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 440
    .line 441
    .line 442
    move-result v6

    .line 443
    goto/16 :goto_5

    .line 444
    .line 445
    :pswitch_f
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    if-eqz v5, :cond_4

    .line 450
    .line 451
    shl-int/lit8 v5, v14, 0x3

    .line 452
    .line 453
    invoke-static {v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->B(JLjava/lang/Object;)J

    .line 454
    .line 455
    .line 456
    move-result-wide v6

    .line 457
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    invoke-static {v6, v7}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 462
    .line 463
    .line 464
    move-result v6

    .line 465
    goto/16 :goto_5

    .line 466
    .line 467
    :pswitch_10
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_4

    .line 472
    .line 473
    shl-int/lit8 v5, v14, 0x3

    .line 474
    .line 475
    invoke-static {v5, v10, v11}, LC3/k;->a(III)I

    .line 476
    .line 477
    .line 478
    move-result v11

    .line 479
    goto/16 :goto_3

    .line 480
    .line 481
    :pswitch_11
    invoke-virtual {v0, v14, v2, v1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-eqz v5, :cond_4

    .line 486
    .line 487
    shl-int/lit8 v5, v14, 0x3

    .line 488
    .line 489
    invoke-static {v5, v9, v11}, LC3/k;->a(III)I

    .line 490
    .line 491
    .line 492
    move-result v11

    .line 493
    goto/16 :goto_3

    .line 494
    .line 495
    :pswitch_12
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v5

    .line 499
    div-int/lit8 v6, v2, 0x3

    .line 500
    .line 501
    iget-object v7, v0, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    .line 502
    .line 503
    add-int/2addr v6, v6

    .line 504
    aget-object v6, v7, v6

    .line 505
    .line 506
    check-cast v5, Lcom/google/android/gms/internal/play_billing/I1;

    .line 507
    .line 508
    check-cast v6, Lcom/google/android/gms/internal/play_billing/H1;

    .line 509
    .line 510
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 511
    .line 512
    .line 513
    move-result v7

    .line 514
    if-eqz v7, :cond_8

    .line 515
    .line 516
    const/4 v7, 0x0

    .line 517
    :cond_7
    move/from16 v17, v3

    .line 518
    .line 519
    const/4 v12, 0x2

    .line 520
    goto :goto_7

    .line 521
    :cond_8
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/I1;->entrySet()Ljava/util/Set;

    .line 522
    .line 523
    .line 524
    move-result-object v5

    .line 525
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 526
    .line 527
    .line 528
    move-result-object v5

    .line 529
    const/4 v7, 0x0

    .line 530
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 531
    .line 532
    .line 533
    move-result v9

    .line 534
    if-eqz v9, :cond_7

    .line 535
    .line 536
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v9

    .line 540
    check-cast v9, Ljava/util/Map$Entry;

    .line 541
    .line 542
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v10

    .line 546
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v9

    .line 550
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 551
    .line 552
    .line 553
    shl-int/lit8 v13, v14, 0x3

    .line 554
    .line 555
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 556
    .line 557
    .line 558
    move-result v13

    .line 559
    iget-object v12, v6, Lcom/google/android/gms/internal/play_billing/H1;->a:LAd/c;

    .line 560
    .line 561
    iget-object v15, v12, LAd/c;->b:Ljava/lang/Object;

    .line 562
    .line 563
    check-cast v15, Lcom/google/android/gms/internal/play_billing/r2;

    .line 564
    .line 565
    move/from16 v17, v3

    .line 566
    .line 567
    const/4 v3, 0x1

    .line 568
    invoke-static {v15, v3, v10}, Lcom/google/android/gms/internal/play_billing/h1;->a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I

    .line 569
    .line 570
    .line 571
    move-result v10

    .line 572
    iget-object v3, v12, LAd/c;->c:Ljava/lang/Object;

    .line 573
    .line 574
    check-cast v3, Lcom/google/android/gms/internal/play_billing/r2;

    .line 575
    .line 576
    const/4 v12, 0x2

    .line 577
    invoke-static {v3, v12, v9}, Lcom/google/android/gms/internal/play_billing/h1;->a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I

    .line 578
    .line 579
    .line 580
    move-result v3

    .line 581
    add-int/2addr v3, v10

    .line 582
    invoke-static {v3, v3, v13, v7}, LA/b;->a(IIII)I

    .line 583
    .line 584
    .line 585
    move-result v7

    .line 586
    move/from16 v3, v17

    .line 587
    .line 588
    goto :goto_6

    .line 589
    :cond_9
    :goto_7
    add-int/2addr v11, v7

    .line 590
    :cond_a
    :goto_8
    move/from16 v3, v17

    .line 591
    .line 592
    goto/16 :goto_4

    .line 593
    .line 594
    :pswitch_13
    move/from16 v17, v3

    .line 595
    .line 596
    const/4 v12, 0x2

    .line 597
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    check-cast v3, Ljava/util/List;

    .line 602
    .line 603
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 604
    .line 605
    .line 606
    move-result-object v5

    .line 607
    sget-object v6, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 608
    .line 609
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 610
    .line 611
    .line 612
    move-result v6

    .line 613
    if-nez v6, :cond_b

    .line 614
    .line 615
    const/4 v9, 0x0

    .line 616
    goto :goto_a

    .line 617
    :cond_b
    const/4 v7, 0x0

    .line 618
    const/4 v9, 0x0

    .line 619
    :goto_9
    if-ge v7, v6, :cond_c

    .line 620
    .line 621
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v10

    .line 625
    check-cast v10, Lcom/google/android/gms/internal/play_billing/L1;

    .line 626
    .line 627
    shl-int/lit8 v13, v14, 0x3

    .line 628
    .line 629
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 630
    .line 631
    .line 632
    move-result v13

    .line 633
    add-int/2addr v13, v13

    .line 634
    check-cast v10, Lcom/google/android/gms/internal/play_billing/K0;

    .line 635
    .line 636
    invoke-virtual {v10, v5}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 637
    .line 638
    .line 639
    move-result v10

    .line 640
    add-int/2addr v10, v13

    .line 641
    add-int/2addr v9, v10

    .line 642
    const/4 v15, 0x1

    .line 643
    add-int/2addr v7, v15

    .line 644
    goto :goto_9

    .line 645
    :cond_c
    :goto_a
    add-int/2addr v11, v9

    .line 646
    goto :goto_8

    .line 647
    :pswitch_14
    move/from16 v17, v3

    .line 648
    .line 649
    const/4 v12, 0x2

    .line 650
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v3

    .line 654
    check-cast v3, Ljava/util/List;

    .line 655
    .line 656
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->l(Ljava/util/List;)I

    .line 657
    .line 658
    .line 659
    move-result v3

    .line 660
    if-lez v3, :cond_a

    .line 661
    .line 662
    shl-int/lit8 v5, v14, 0x3

    .line 663
    .line 664
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 665
    .line 666
    .line 667
    move-result v5

    .line 668
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 669
    .line 670
    .line 671
    move-result v11

    .line 672
    goto :goto_8

    .line 673
    :pswitch_15
    move/from16 v17, v3

    .line 674
    .line 675
    const/4 v12, 0x2

    .line 676
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    check-cast v3, Ljava/util/List;

    .line 681
    .line 682
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->k(Ljava/util/List;)I

    .line 683
    .line 684
    .line 685
    move-result v3

    .line 686
    if-lez v3, :cond_a

    .line 687
    .line 688
    shl-int/lit8 v5, v14, 0x3

    .line 689
    .line 690
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 691
    .line 692
    .line 693
    move-result v5

    .line 694
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 695
    .line 696
    .line 697
    move-result v11

    .line 698
    goto :goto_8

    .line 699
    :pswitch_16
    move/from16 v17, v3

    .line 700
    .line 701
    const/4 v12, 0x2

    .line 702
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object v3

    .line 706
    check-cast v3, Ljava/util/List;

    .line 707
    .line 708
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 709
    .line 710
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 711
    .line 712
    .line 713
    move-result v3

    .line 714
    mul-int/2addr v3, v9

    .line 715
    if-lez v3, :cond_a

    .line 716
    .line 717
    shl-int/lit8 v5, v14, 0x3

    .line 718
    .line 719
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 720
    .line 721
    .line 722
    move-result v5

    .line 723
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 724
    .line 725
    .line 726
    move-result v11

    .line 727
    goto/16 :goto_8

    .line 728
    .line 729
    :pswitch_17
    move/from16 v17, v3

    .line 730
    .line 731
    const/4 v12, 0x2

    .line 732
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v3

    .line 736
    check-cast v3, Ljava/util/List;

    .line 737
    .line 738
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 739
    .line 740
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 741
    .line 742
    .line 743
    move-result v3

    .line 744
    mul-int/2addr v3, v10

    .line 745
    if-lez v3, :cond_a

    .line 746
    .line 747
    shl-int/lit8 v5, v14, 0x3

    .line 748
    .line 749
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 750
    .line 751
    .line 752
    move-result v5

    .line 753
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 754
    .line 755
    .line 756
    move-result v11

    .line 757
    goto/16 :goto_8

    .line 758
    .line 759
    :pswitch_18
    move/from16 v17, v3

    .line 760
    .line 761
    const/4 v12, 0x2

    .line 762
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v3

    .line 766
    check-cast v3, Ljava/util/List;

    .line 767
    .line 768
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->f(Ljava/util/List;)I

    .line 769
    .line 770
    .line 771
    move-result v3

    .line 772
    if-lez v3, :cond_a

    .line 773
    .line 774
    shl-int/lit8 v5, v14, 0x3

    .line 775
    .line 776
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 777
    .line 778
    .line 779
    move-result v5

    .line 780
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 781
    .line 782
    .line 783
    move-result v11

    .line 784
    goto/16 :goto_8

    .line 785
    .line 786
    :pswitch_19
    move/from16 v17, v3

    .line 787
    .line 788
    const/4 v12, 0x2

    .line 789
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v3

    .line 793
    check-cast v3, Ljava/util/List;

    .line 794
    .line 795
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->m(Ljava/util/List;)I

    .line 796
    .line 797
    .line 798
    move-result v3

    .line 799
    if-lez v3, :cond_a

    .line 800
    .line 801
    shl-int/lit8 v5, v14, 0x3

    .line 802
    .line 803
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 804
    .line 805
    .line 806
    move-result v5

    .line 807
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 808
    .line 809
    .line 810
    move-result v11

    .line 811
    goto/16 :goto_8

    .line 812
    .line 813
    :pswitch_1a
    move/from16 v17, v3

    .line 814
    .line 815
    const/4 v12, 0x2

    .line 816
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v3

    .line 820
    check-cast v3, Ljava/util/List;

    .line 821
    .line 822
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 823
    .line 824
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 825
    .line 826
    .line 827
    move-result v3

    .line 828
    if-lez v3, :cond_a

    .line 829
    .line 830
    shl-int/lit8 v5, v14, 0x3

    .line 831
    .line 832
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 833
    .line 834
    .line 835
    move-result v5

    .line 836
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 837
    .line 838
    .line 839
    move-result v11

    .line 840
    goto/16 :goto_8

    .line 841
    .line 842
    :pswitch_1b
    move/from16 v17, v3

    .line 843
    .line 844
    const/4 v12, 0x2

    .line 845
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 846
    .line 847
    .line 848
    move-result-object v3

    .line 849
    check-cast v3, Ljava/util/List;

    .line 850
    .line 851
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 852
    .line 853
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 854
    .line 855
    .line 856
    move-result v3

    .line 857
    mul-int/2addr v3, v10

    .line 858
    if-lez v3, :cond_a

    .line 859
    .line 860
    shl-int/lit8 v5, v14, 0x3

    .line 861
    .line 862
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 863
    .line 864
    .line 865
    move-result v5

    .line 866
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 867
    .line 868
    .line 869
    move-result v11

    .line 870
    goto/16 :goto_8

    .line 871
    .line 872
    :pswitch_1c
    move/from16 v17, v3

    .line 873
    .line 874
    const/4 v12, 0x2

    .line 875
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v3

    .line 879
    check-cast v3, Ljava/util/List;

    .line 880
    .line 881
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 882
    .line 883
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 884
    .line 885
    .line 886
    move-result v3

    .line 887
    mul-int/2addr v3, v9

    .line 888
    if-lez v3, :cond_a

    .line 889
    .line 890
    shl-int/lit8 v5, v14, 0x3

    .line 891
    .line 892
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 893
    .line 894
    .line 895
    move-result v5

    .line 896
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 897
    .line 898
    .line 899
    move-result v11

    .line 900
    goto/16 :goto_8

    .line 901
    .line 902
    :pswitch_1d
    move/from16 v17, v3

    .line 903
    .line 904
    const/4 v12, 0x2

    .line 905
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v3

    .line 909
    check-cast v3, Ljava/util/List;

    .line 910
    .line 911
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->i(Ljava/util/List;)I

    .line 912
    .line 913
    .line 914
    move-result v3

    .line 915
    if-lez v3, :cond_a

    .line 916
    .line 917
    shl-int/lit8 v5, v14, 0x3

    .line 918
    .line 919
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 920
    .line 921
    .line 922
    move-result v5

    .line 923
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 924
    .line 925
    .line 926
    move-result v11

    .line 927
    goto/16 :goto_8

    .line 928
    .line 929
    :pswitch_1e
    move/from16 v17, v3

    .line 930
    .line 931
    const/4 v12, 0x2

    .line 932
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 933
    .line 934
    .line 935
    move-result-object v3

    .line 936
    check-cast v3, Ljava/util/List;

    .line 937
    .line 938
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->n(Ljava/util/List;)I

    .line 939
    .line 940
    .line 941
    move-result v3

    .line 942
    if-lez v3, :cond_a

    .line 943
    .line 944
    shl-int/lit8 v5, v14, 0x3

    .line 945
    .line 946
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 947
    .line 948
    .line 949
    move-result v5

    .line 950
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 951
    .line 952
    .line 953
    move-result v11

    .line 954
    goto/16 :goto_8

    .line 955
    .line 956
    :pswitch_1f
    move/from16 v17, v3

    .line 957
    .line 958
    const/4 v12, 0x2

    .line 959
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    move-result-object v3

    .line 963
    check-cast v3, Ljava/util/List;

    .line 964
    .line 965
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->j(Ljava/util/List;)I

    .line 966
    .line 967
    .line 968
    move-result v3

    .line 969
    if-lez v3, :cond_a

    .line 970
    .line 971
    shl-int/lit8 v5, v14, 0x3

    .line 972
    .line 973
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 974
    .line 975
    .line 976
    move-result v5

    .line 977
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 978
    .line 979
    .line 980
    move-result v11

    .line 981
    goto/16 :goto_8

    .line 982
    .line 983
    :pswitch_20
    move/from16 v17, v3

    .line 984
    .line 985
    const/4 v12, 0x2

    .line 986
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    move-result-object v3

    .line 990
    check-cast v3, Ljava/util/List;

    .line 991
    .line 992
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 993
    .line 994
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 995
    .line 996
    .line 997
    move-result v3

    .line 998
    mul-int/2addr v3, v10

    .line 999
    if-lez v3, :cond_a

    .line 1000
    .line 1001
    shl-int/lit8 v5, v14, 0x3

    .line 1002
    .line 1003
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1004
    .line 1005
    .line 1006
    move-result v5

    .line 1007
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 1008
    .line 1009
    .line 1010
    move-result v11

    .line 1011
    goto/16 :goto_8

    .line 1012
    .line 1013
    :pswitch_21
    move/from16 v17, v3

    .line 1014
    .line 1015
    const/4 v12, 0x2

    .line 1016
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v3

    .line 1020
    check-cast v3, Ljava/util/List;

    .line 1021
    .line 1022
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1023
    .line 1024
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1025
    .line 1026
    .line 1027
    move-result v3

    .line 1028
    mul-int/2addr v3, v9

    .line 1029
    if-lez v3, :cond_a

    .line 1030
    .line 1031
    shl-int/lit8 v5, v14, 0x3

    .line 1032
    .line 1033
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1034
    .line 1035
    .line 1036
    move-result v5

    .line 1037
    invoke-static {v3, v5, v3, v11}, LA/b;->a(IIII)I

    .line 1038
    .line 1039
    .line 1040
    move-result v11

    .line 1041
    goto/16 :goto_8

    .line 1042
    .line 1043
    :pswitch_22
    move/from16 v17, v3

    .line 1044
    .line 1045
    const/4 v12, 0x2

    .line 1046
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v3

    .line 1050
    check-cast v3, Ljava/util/List;

    .line 1051
    .line 1052
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1053
    .line 1054
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1055
    .line 1056
    .line 1057
    move-result v5

    .line 1058
    if-nez v5, :cond_d

    .line 1059
    .line 1060
    :goto_b
    const/4 v6, 0x0

    .line 1061
    goto :goto_d

    .line 1062
    :cond_d
    shl-int/lit8 v6, v14, 0x3

    .line 1063
    .line 1064
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->l(Ljava/util/List;)I

    .line 1065
    .line 1066
    .line 1067
    move-result v3

    .line 1068
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1069
    .line 1070
    .line 1071
    move-result v6

    .line 1072
    :goto_c
    mul-int/2addr v6, v5

    .line 1073
    add-int/2addr v6, v3

    .line 1074
    :cond_e
    :goto_d
    add-int/2addr v11, v6

    .line 1075
    goto/16 :goto_8

    .line 1076
    .line 1077
    :pswitch_23
    move/from16 v17, v3

    .line 1078
    .line 1079
    const/4 v12, 0x2

    .line 1080
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v3

    .line 1084
    check-cast v3, Ljava/util/List;

    .line 1085
    .line 1086
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1087
    .line 1088
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1089
    .line 1090
    .line 1091
    move-result v5

    .line 1092
    if-nez v5, :cond_f

    .line 1093
    .line 1094
    goto :goto_b

    .line 1095
    :cond_f
    shl-int/lit8 v6, v14, 0x3

    .line 1096
    .line 1097
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->k(Ljava/util/List;)I

    .line 1098
    .line 1099
    .line 1100
    move-result v3

    .line 1101
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1102
    .line 1103
    .line 1104
    move-result v6

    .line 1105
    goto :goto_c

    .line 1106
    :pswitch_24
    move/from16 v17, v3

    .line 1107
    .line 1108
    const/4 v12, 0x2

    .line 1109
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v3

    .line 1113
    check-cast v3, Ljava/util/List;

    .line 1114
    .line 1115
    invoke-static {v14, v3}, Lcom/google/android/gms/internal/play_billing/U1;->h(ILjava/util/List;)I

    .line 1116
    .line 1117
    .line 1118
    move-result v3

    .line 1119
    :goto_e
    add-int/2addr v11, v3

    .line 1120
    goto/16 :goto_8

    .line 1121
    .line 1122
    :pswitch_25
    move/from16 v17, v3

    .line 1123
    .line 1124
    const/4 v12, 0x2

    .line 1125
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v3

    .line 1129
    check-cast v3, Ljava/util/List;

    .line 1130
    .line 1131
    invoke-static {v14, v3}, Lcom/google/android/gms/internal/play_billing/U1;->g(ILjava/util/List;)I

    .line 1132
    .line 1133
    .line 1134
    move-result v3

    .line 1135
    goto :goto_e

    .line 1136
    :pswitch_26
    move/from16 v17, v3

    .line 1137
    .line 1138
    const/4 v12, 0x2

    .line 1139
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v3

    .line 1143
    check-cast v3, Ljava/util/List;

    .line 1144
    .line 1145
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1146
    .line 1147
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1148
    .line 1149
    .line 1150
    move-result v5

    .line 1151
    if-nez v5, :cond_10

    .line 1152
    .line 1153
    goto :goto_b

    .line 1154
    :cond_10
    shl-int/lit8 v6, v14, 0x3

    .line 1155
    .line 1156
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->f(Ljava/util/List;)I

    .line 1157
    .line 1158
    .line 1159
    move-result v3

    .line 1160
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1161
    .line 1162
    .line 1163
    move-result v6

    .line 1164
    goto :goto_c

    .line 1165
    :pswitch_27
    move/from16 v17, v3

    .line 1166
    .line 1167
    const/4 v12, 0x2

    .line 1168
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v3

    .line 1172
    check-cast v3, Ljava/util/List;

    .line 1173
    .line 1174
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1175
    .line 1176
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1177
    .line 1178
    .line 1179
    move-result v5

    .line 1180
    if-nez v5, :cond_11

    .line 1181
    .line 1182
    goto :goto_b

    .line 1183
    :cond_11
    shl-int/lit8 v6, v14, 0x3

    .line 1184
    .line 1185
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->m(Ljava/util/List;)I

    .line 1186
    .line 1187
    .line 1188
    move-result v3

    .line 1189
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1190
    .line 1191
    .line 1192
    move-result v6

    .line 1193
    goto :goto_c

    .line 1194
    :pswitch_28
    move/from16 v17, v3

    .line 1195
    .line 1196
    const/4 v12, 0x2

    .line 1197
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v3

    .line 1201
    check-cast v3, Ljava/util/List;

    .line 1202
    .line 1203
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1204
    .line 1205
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1206
    .line 1207
    .line 1208
    move-result v5

    .line 1209
    if-nez v5, :cond_12

    .line 1210
    .line 1211
    goto/16 :goto_b

    .line 1212
    .line 1213
    :cond_12
    shl-int/lit8 v6, v14, 0x3

    .line 1214
    .line 1215
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1216
    .line 1217
    .line 1218
    move-result v6

    .line 1219
    mul-int/2addr v6, v5

    .line 1220
    const/4 v5, 0x0

    .line 1221
    :goto_f
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1222
    .line 1223
    .line 1224
    move-result v7

    .line 1225
    if-ge v5, v7, :cond_e

    .line 1226
    .line 1227
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v7

    .line 1231
    check-cast v7, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1232
    .line 1233
    invoke-virtual {v7}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 1234
    .line 1235
    .line 1236
    move-result v7

    .line 1237
    invoke-static {v7, v7, v6}, LC3/k;->a(III)I

    .line 1238
    .line 1239
    .line 1240
    move-result v6

    .line 1241
    const/4 v15, 0x1

    .line 1242
    add-int/2addr v5, v15

    .line 1243
    goto :goto_f

    .line 1244
    :pswitch_29
    move/from16 v17, v3

    .line 1245
    .line 1246
    const/4 v12, 0x2

    .line 1247
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v3

    .line 1251
    check-cast v3, Ljava/util/List;

    .line 1252
    .line 1253
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v5

    .line 1257
    sget-object v6, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1258
    .line 1259
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1260
    .line 1261
    .line 1262
    move-result v6

    .line 1263
    if-nez v6, :cond_13

    .line 1264
    .line 1265
    const/4 v7, 0x0

    .line 1266
    goto/16 :goto_7

    .line 1267
    .line 1268
    :cond_13
    shl-int/lit8 v7, v14, 0x3

    .line 1269
    .line 1270
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1271
    .line 1272
    .line 1273
    move-result v7

    .line 1274
    mul-int/2addr v7, v6

    .line 1275
    const/4 v9, 0x0

    .line 1276
    :goto_10
    if-ge v9, v6, :cond_9

    .line 1277
    .line 1278
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v10

    .line 1282
    check-cast v10, Lcom/google/android/gms/internal/play_billing/K0;

    .line 1283
    .line 1284
    invoke-virtual {v10, v5}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 1285
    .line 1286
    .line 1287
    move-result v10

    .line 1288
    invoke-static {v10, v10, v7}, LC3/k;->a(III)I

    .line 1289
    .line 1290
    .line 1291
    move-result v7

    .line 1292
    const/4 v15, 0x1

    .line 1293
    add-int/2addr v9, v15

    .line 1294
    goto :goto_10

    .line 1295
    :pswitch_2a
    move/from16 v17, v3

    .line 1296
    .line 1297
    const/4 v12, 0x2

    .line 1298
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v3

    .line 1302
    check-cast v3, Ljava/util/List;

    .line 1303
    .line 1304
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1305
    .line 1306
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1307
    .line 1308
    .line 1309
    move-result v5

    .line 1310
    if-nez v5, :cond_14

    .line 1311
    .line 1312
    goto/16 :goto_b

    .line 1313
    .line 1314
    :cond_14
    shl-int/lit8 v6, v14, 0x3

    .line 1315
    .line 1316
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1317
    .line 1318
    .line 1319
    move-result v6

    .line 1320
    mul-int/2addr v6, v5

    .line 1321
    instance-of v7, v3, Lcom/google/android/gms/internal/play_billing/D1;

    .line 1322
    .line 1323
    if-eqz v7, :cond_16

    .line 1324
    .line 1325
    check-cast v3, Lcom/google/android/gms/internal/play_billing/D1;

    .line 1326
    .line 1327
    const/4 v7, 0x0

    .line 1328
    :goto_11
    if-ge v7, v5, :cond_e

    .line 1329
    .line 1330
    invoke-interface {v3}, Lcom/google/android/gms/internal/play_billing/D1;->a()Ljava/lang/Object;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v9

    .line 1334
    instance-of v10, v9, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1335
    .line 1336
    if-eqz v10, :cond_15

    .line 1337
    .line 1338
    check-cast v9, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1339
    .line 1340
    invoke-virtual {v9}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 1341
    .line 1342
    .line 1343
    move-result v9

    .line 1344
    invoke-static {v9, v9, v6}, LC3/k;->a(III)I

    .line 1345
    .line 1346
    .line 1347
    move-result v6

    .line 1348
    :goto_12
    const/4 v15, 0x1

    .line 1349
    goto :goto_13

    .line 1350
    :cond_15
    check-cast v9, Ljava/lang/String;

    .line 1351
    .line 1352
    sget v10, Lcom/google/android/gms/internal/play_billing/o2;->a:I

    .line 1353
    .line 1354
    invoke-static {v9}, Lcom/google/android/gms/internal/play_billing/l2;->a(Ljava/lang/String;)I

    .line 1355
    .line 1356
    .line 1357
    move-result v9

    .line 1358
    invoke-static {v9, v9, v6}, LC3/k;->a(III)I

    .line 1359
    .line 1360
    .line 1361
    move-result v6

    .line 1362
    goto :goto_12

    .line 1363
    :goto_13
    add-int/2addr v7, v15

    .line 1364
    goto :goto_11

    .line 1365
    :cond_16
    const/4 v7, 0x0

    .line 1366
    :goto_14
    if-ge v7, v5, :cond_e

    .line 1367
    .line 1368
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v9

    .line 1372
    instance-of v10, v9, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1373
    .line 1374
    if-eqz v10, :cond_17

    .line 1375
    .line 1376
    check-cast v9, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1377
    .line 1378
    invoke-virtual {v9}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 1379
    .line 1380
    .line 1381
    move-result v9

    .line 1382
    invoke-static {v9, v9, v6}, LC3/k;->a(III)I

    .line 1383
    .line 1384
    .line 1385
    move-result v6

    .line 1386
    :goto_15
    const/4 v15, 0x1

    .line 1387
    goto :goto_16

    .line 1388
    :cond_17
    check-cast v9, Ljava/lang/String;

    .line 1389
    .line 1390
    sget v10, Lcom/google/android/gms/internal/play_billing/o2;->a:I

    .line 1391
    .line 1392
    invoke-static {v9}, Lcom/google/android/gms/internal/play_billing/l2;->a(Ljava/lang/String;)I

    .line 1393
    .line 1394
    .line 1395
    move-result v9

    .line 1396
    invoke-static {v9, v9, v6}, LC3/k;->a(III)I

    .line 1397
    .line 1398
    .line 1399
    move-result v6

    .line 1400
    goto :goto_15

    .line 1401
    :goto_16
    add-int/2addr v7, v15

    .line 1402
    goto :goto_14

    .line 1403
    :pswitch_2b
    move/from16 v17, v3

    .line 1404
    .line 1405
    const/4 v12, 0x2

    .line 1406
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1407
    .line 1408
    .line 1409
    move-result-object v3

    .line 1410
    check-cast v3, Ljava/util/List;

    .line 1411
    .line 1412
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1413
    .line 1414
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1415
    .line 1416
    .line 1417
    move-result v3

    .line 1418
    if-nez v3, :cond_18

    .line 1419
    .line 1420
    :goto_17
    const/4 v5, 0x0

    .line 1421
    goto :goto_18

    .line 1422
    :cond_18
    shl-int/lit8 v5, v14, 0x3

    .line 1423
    .line 1424
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1425
    .line 1426
    .line 1427
    move-result v5

    .line 1428
    const/4 v15, 0x1

    .line 1429
    add-int/2addr v5, v15

    .line 1430
    mul-int/2addr v5, v3

    .line 1431
    :goto_18
    add-int/2addr v11, v5

    .line 1432
    goto/16 :goto_8

    .line 1433
    .line 1434
    :pswitch_2c
    move/from16 v17, v3

    .line 1435
    .line 1436
    const/4 v12, 0x2

    .line 1437
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1438
    .line 1439
    .line 1440
    move-result-object v3

    .line 1441
    check-cast v3, Ljava/util/List;

    .line 1442
    .line 1443
    invoke-static {v14, v3}, Lcom/google/android/gms/internal/play_billing/U1;->g(ILjava/util/List;)I

    .line 1444
    .line 1445
    .line 1446
    move-result v3

    .line 1447
    goto/16 :goto_e

    .line 1448
    .line 1449
    :pswitch_2d
    move/from16 v17, v3

    .line 1450
    .line 1451
    const/4 v12, 0x2

    .line 1452
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v3

    .line 1456
    check-cast v3, Ljava/util/List;

    .line 1457
    .line 1458
    invoke-static {v14, v3}, Lcom/google/android/gms/internal/play_billing/U1;->h(ILjava/util/List;)I

    .line 1459
    .line 1460
    .line 1461
    move-result v3

    .line 1462
    goto/16 :goto_e

    .line 1463
    .line 1464
    :pswitch_2e
    move/from16 v17, v3

    .line 1465
    .line 1466
    const/4 v12, 0x2

    .line 1467
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v3

    .line 1471
    check-cast v3, Ljava/util/List;

    .line 1472
    .line 1473
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1474
    .line 1475
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1476
    .line 1477
    .line 1478
    move-result v5

    .line 1479
    if-nez v5, :cond_19

    .line 1480
    .line 1481
    goto/16 :goto_b

    .line 1482
    .line 1483
    :cond_19
    shl-int/lit8 v6, v14, 0x3

    .line 1484
    .line 1485
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->i(Ljava/util/List;)I

    .line 1486
    .line 1487
    .line 1488
    move-result v3

    .line 1489
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1490
    .line 1491
    .line 1492
    move-result v6

    .line 1493
    goto/16 :goto_c

    .line 1494
    .line 1495
    :pswitch_2f
    move/from16 v17, v3

    .line 1496
    .line 1497
    const/4 v12, 0x2

    .line 1498
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1499
    .line 1500
    .line 1501
    move-result-object v3

    .line 1502
    check-cast v3, Ljava/util/List;

    .line 1503
    .line 1504
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1505
    .line 1506
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1507
    .line 1508
    .line 1509
    move-result v5

    .line 1510
    if-nez v5, :cond_1a

    .line 1511
    .line 1512
    goto/16 :goto_b

    .line 1513
    .line 1514
    :cond_1a
    shl-int/lit8 v6, v14, 0x3

    .line 1515
    .line 1516
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->n(Ljava/util/List;)I

    .line 1517
    .line 1518
    .line 1519
    move-result v3

    .line 1520
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1521
    .line 1522
    .line 1523
    move-result v6

    .line 1524
    goto/16 :goto_c

    .line 1525
    .line 1526
    :pswitch_30
    move/from16 v17, v3

    .line 1527
    .line 1528
    const/4 v12, 0x2

    .line 1529
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1530
    .line 1531
    .line 1532
    move-result-object v3

    .line 1533
    check-cast v3, Ljava/util/List;

    .line 1534
    .line 1535
    sget-object v5, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1536
    .line 1537
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1538
    .line 1539
    .line 1540
    move-result v5

    .line 1541
    if-nez v5, :cond_1b

    .line 1542
    .line 1543
    goto :goto_17

    .line 1544
    :cond_1b
    shl-int/lit8 v5, v14, 0x3

    .line 1545
    .line 1546
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/U1;->j(Ljava/util/List;)I

    .line 1547
    .line 1548
    .line 1549
    move-result v6

    .line 1550
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1551
    .line 1552
    .line 1553
    move-result v3

    .line 1554
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1555
    .line 1556
    .line 1557
    move-result v5

    .line 1558
    mul-int/2addr v5, v3

    .line 1559
    add-int/2addr v5, v6

    .line 1560
    goto/16 :goto_18

    .line 1561
    .line 1562
    :pswitch_31
    move/from16 v17, v3

    .line 1563
    .line 1564
    const/4 v12, 0x2

    .line 1565
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1566
    .line 1567
    .line 1568
    move-result-object v3

    .line 1569
    check-cast v3, Ljava/util/List;

    .line 1570
    .line 1571
    invoke-static {v14, v3}, Lcom/google/android/gms/internal/play_billing/U1;->g(ILjava/util/List;)I

    .line 1572
    .line 1573
    .line 1574
    move-result v3

    .line 1575
    goto/16 :goto_e

    .line 1576
    .line 1577
    :pswitch_32
    move/from16 v17, v3

    .line 1578
    .line 1579
    const/4 v12, 0x2

    .line 1580
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v3

    .line 1584
    check-cast v3, Ljava/util/List;

    .line 1585
    .line 1586
    invoke-static {v14, v3}, Lcom/google/android/gms/internal/play_billing/U1;->h(ILjava/util/List;)I

    .line 1587
    .line 1588
    .line 1589
    move-result v3

    .line 1590
    goto/16 :goto_e

    .line 1591
    .line 1592
    :pswitch_33
    const/4 v12, 0x2

    .line 1593
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1594
    .line 1595
    .line 1596
    move-result v5

    .line 1597
    if-eqz v5, :cond_5

    .line 1598
    .line 1599
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1600
    .line 1601
    .line 1602
    move-result-object v5

    .line 1603
    check-cast v5, Lcom/google/android/gms/internal/play_billing/L1;

    .line 1604
    .line 1605
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v6

    .line 1609
    sget-object v7, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1610
    .line 1611
    shl-int/lit8 v7, v14, 0x3

    .line 1612
    .line 1613
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1614
    .line 1615
    .line 1616
    move-result v7

    .line 1617
    add-int/2addr v7, v7

    .line 1618
    check-cast v5, Lcom/google/android/gms/internal/play_billing/K0;

    .line 1619
    .line 1620
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 1621
    .line 1622
    .line 1623
    move-result v5

    .line 1624
    add-int/2addr v5, v7

    .line 1625
    add-int/2addr v11, v5

    .line 1626
    goto/16 :goto_4

    .line 1627
    .line 1628
    :pswitch_34
    const/4 v12, 0x2

    .line 1629
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1630
    .line 1631
    .line 1632
    move-result v5

    .line 1633
    if-eqz v5, :cond_1c

    .line 1634
    .line 1635
    shl-int/lit8 v0, v14, 0x3

    .line 1636
    .line 1637
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1638
    .line 1639
    .line 1640
    move-result-wide v5

    .line 1641
    add-long v9, v5, v5

    .line 1642
    .line 1643
    shr-long v5, v5, v16

    .line 1644
    .line 1645
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1646
    .line 1647
    .line 1648
    move-result v0

    .line 1649
    xor-long/2addr v5, v9

    .line 1650
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 1651
    .line 1652
    .line 1653
    move-result v5

    .line 1654
    :goto_19
    add-int/2addr v5, v0

    .line 1655
    add-int/2addr v11, v5

    .line 1656
    :cond_1c
    :goto_1a
    const/4 v15, 0x1

    .line 1657
    :cond_1d
    :goto_1b
    move-object/from16 v0, p0

    .line 1658
    .line 1659
    goto/16 :goto_1f

    .line 1660
    .line 1661
    :pswitch_35
    const/4 v12, 0x2

    .line 1662
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1663
    .line 1664
    .line 1665
    move-result v5

    .line 1666
    if-eqz v5, :cond_1c

    .line 1667
    .line 1668
    shl-int/lit8 v0, v14, 0x3

    .line 1669
    .line 1670
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1671
    .line 1672
    .line 1673
    move-result v5

    .line 1674
    add-int v6, v5, v5

    .line 1675
    .line 1676
    shr-int/lit8 v5, v5, 0x1f

    .line 1677
    .line 1678
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1679
    .line 1680
    .line 1681
    move-result v0

    .line 1682
    xor-int/2addr v5, v6

    .line 1683
    invoke-static {v5, v0, v11}, LC3/k;->a(III)I

    .line 1684
    .line 1685
    .line 1686
    move-result v11

    .line 1687
    goto :goto_1a

    .line 1688
    :pswitch_36
    const/4 v12, 0x2

    .line 1689
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1690
    .line 1691
    .line 1692
    move-result v5

    .line 1693
    if-eqz v5, :cond_1e

    .line 1694
    .line 1695
    shl-int/lit8 v0, v14, 0x3

    .line 1696
    .line 1697
    invoke-static {v0, v9, v11}, LC3/k;->a(III)I

    .line 1698
    .line 1699
    .line 1700
    move-result v11

    .line 1701
    :cond_1e
    :goto_1c
    move-object/from16 v0, p0

    .line 1702
    .line 1703
    move-object/from16 v1, p1

    .line 1704
    .line 1705
    goto/16 :goto_4

    .line 1706
    .line 1707
    :pswitch_37
    const/4 v12, 0x2

    .line 1708
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1709
    .line 1710
    .line 1711
    move-result v5

    .line 1712
    if-eqz v5, :cond_1e

    .line 1713
    .line 1714
    shl-int/lit8 v0, v14, 0x3

    .line 1715
    .line 1716
    invoke-static {v0, v10, v11}, LC3/k;->a(III)I

    .line 1717
    .line 1718
    .line 1719
    move-result v11

    .line 1720
    goto :goto_1c

    .line 1721
    :pswitch_38
    const/4 v12, 0x2

    .line 1722
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1723
    .line 1724
    .line 1725
    move-result v5

    .line 1726
    if-eqz v5, :cond_1c

    .line 1727
    .line 1728
    shl-int/lit8 v0, v14, 0x3

    .line 1729
    .line 1730
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1731
    .line 1732
    .line 1733
    move-result v5

    .line 1734
    int-to-long v5, v5

    .line 1735
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1736
    .line 1737
    .line 1738
    move-result v0

    .line 1739
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 1740
    .line 1741
    .line 1742
    move-result v5

    .line 1743
    goto :goto_19

    .line 1744
    :pswitch_39
    const/4 v12, 0x2

    .line 1745
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1746
    .line 1747
    .line 1748
    move-result v5

    .line 1749
    if-eqz v5, :cond_1c

    .line 1750
    .line 1751
    shl-int/lit8 v0, v14, 0x3

    .line 1752
    .line 1753
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1754
    .line 1755
    .line 1756
    move-result v5

    .line 1757
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1758
    .line 1759
    .line 1760
    move-result v0

    .line 1761
    invoke-static {v5, v0, v11}, LC3/k;->a(III)I

    .line 1762
    .line 1763
    .line 1764
    move-result v11

    .line 1765
    goto :goto_1a

    .line 1766
    :pswitch_3a
    const/4 v12, 0x2

    .line 1767
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1768
    .line 1769
    .line 1770
    move-result v5

    .line 1771
    if-eqz v5, :cond_1c

    .line 1772
    .line 1773
    shl-int/lit8 v0, v14, 0x3

    .line 1774
    .line 1775
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1776
    .line 1777
    .line 1778
    move-result-object v5

    .line 1779
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1780
    .line 1781
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1782
    .line 1783
    .line 1784
    move-result v0

    .line 1785
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 1786
    .line 1787
    .line 1788
    move-result v5

    .line 1789
    invoke-static {v5, v5, v0, v11}, LA/b;->a(IIII)I

    .line 1790
    .line 1791
    .line 1792
    move-result v11

    .line 1793
    goto/16 :goto_1a

    .line 1794
    .line 1795
    :pswitch_3b
    const/4 v12, 0x2

    .line 1796
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1797
    .line 1798
    .line 1799
    move-result v5

    .line 1800
    if-eqz v5, :cond_5

    .line 1801
    .line 1802
    shl-int/lit8 v5, v14, 0x3

    .line 1803
    .line 1804
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1805
    .line 1806
    .line 1807
    move-result-object v6

    .line 1808
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 1809
    .line 1810
    .line 1811
    move-result-object v7

    .line 1812
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    .line 1813
    .line 1814
    check-cast v6, Lcom/google/android/gms/internal/play_billing/K0;

    .line 1815
    .line 1816
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1817
    .line 1818
    .line 1819
    move-result v5

    .line 1820
    invoke-virtual {v6, v7}, Lcom/google/android/gms/internal/play_billing/K0;->c(Lcom/google/android/gms/internal/play_billing/T1;)I

    .line 1821
    .line 1822
    .line 1823
    move-result v6

    .line 1824
    invoke-static {v6, v6, v5, v11}, LA/b;->a(IIII)I

    .line 1825
    .line 1826
    .line 1827
    move-result v11

    .line 1828
    goto/16 :goto_4

    .line 1829
    .line 1830
    :pswitch_3c
    const/4 v12, 0x2

    .line 1831
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1832
    .line 1833
    .line 1834
    move-result v5

    .line 1835
    if-eqz v5, :cond_1c

    .line 1836
    .line 1837
    shl-int/lit8 v0, v14, 0x3

    .line 1838
    .line 1839
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1840
    .line 1841
    .line 1842
    move-result-object v5

    .line 1843
    instance-of v6, v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1844
    .line 1845
    if-eqz v6, :cond_1f

    .line 1846
    .line 1847
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1848
    .line 1849
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1850
    .line 1851
    .line 1852
    move-result v0

    .line 1853
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/U0;->f()I

    .line 1854
    .line 1855
    .line 1856
    move-result v5

    .line 1857
    invoke-static {v5, v5, v0, v11}, LA/b;->a(IIII)I

    .line 1858
    .line 1859
    .line 1860
    move-result v11

    .line 1861
    goto/16 :goto_1a

    .line 1862
    .line 1863
    :cond_1f
    check-cast v5, Ljava/lang/String;

    .line 1864
    .line 1865
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1866
    .line 1867
    .line 1868
    move-result v0

    .line 1869
    sget v6, Lcom/google/android/gms/internal/play_billing/o2;->a:I

    .line 1870
    .line 1871
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/l2;->a(Ljava/lang/String;)I

    .line 1872
    .line 1873
    .line 1874
    move-result v5

    .line 1875
    invoke-static {v5, v5, v0, v11}, LA/b;->a(IIII)I

    .line 1876
    .line 1877
    .line 1878
    move-result v11

    .line 1879
    goto/16 :goto_1a

    .line 1880
    .line 1881
    :pswitch_3d
    const/4 v12, 0x2

    .line 1882
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1883
    .line 1884
    .line 1885
    move-result v5

    .line 1886
    if-eqz v5, :cond_21

    .line 1887
    .line 1888
    shl-int/lit8 v0, v14, 0x3

    .line 1889
    .line 1890
    const/4 v15, 0x1

    .line 1891
    invoke-static {v0, v15, v11}, LC3/k;->a(III)I

    .line 1892
    .line 1893
    .line 1894
    move-result v11

    .line 1895
    :cond_20
    :goto_1d
    move-object/from16 v0, p0

    .line 1896
    .line 1897
    move-object/from16 v1, p1

    .line 1898
    .line 1899
    goto/16 :goto_1f

    .line 1900
    .line 1901
    :cond_21
    const/4 v15, 0x1

    .line 1902
    goto :goto_1d

    .line 1903
    :pswitch_3e
    const/4 v12, 0x2

    .line 1904
    const/4 v15, 0x1

    .line 1905
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1906
    .line 1907
    .line 1908
    move-result v5

    .line 1909
    if-eqz v5, :cond_20

    .line 1910
    .line 1911
    shl-int/lit8 v0, v14, 0x3

    .line 1912
    .line 1913
    invoke-static {v0, v10, v11}, LC3/k;->a(III)I

    .line 1914
    .line 1915
    .line 1916
    move-result v11

    .line 1917
    goto :goto_1d

    .line 1918
    :pswitch_3f
    const/4 v12, 0x2

    .line 1919
    const/4 v15, 0x1

    .line 1920
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1921
    .line 1922
    .line 1923
    move-result v5

    .line 1924
    if-eqz v5, :cond_20

    .line 1925
    .line 1926
    shl-int/lit8 v0, v14, 0x3

    .line 1927
    .line 1928
    invoke-static {v0, v9, v11}, LC3/k;->a(III)I

    .line 1929
    .line 1930
    .line 1931
    move-result v11

    .line 1932
    goto :goto_1d

    .line 1933
    :pswitch_40
    const/4 v12, 0x2

    .line 1934
    const/4 v15, 0x1

    .line 1935
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1936
    .line 1937
    .line 1938
    move-result v5

    .line 1939
    if-eqz v5, :cond_1d

    .line 1940
    .line 1941
    shl-int/lit8 v0, v14, 0x3

    .line 1942
    .line 1943
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1944
    .line 1945
    .line 1946
    move-result v5

    .line 1947
    int-to-long v5, v5

    .line 1948
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1949
    .line 1950
    .line 1951
    move-result v0

    .line 1952
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 1953
    .line 1954
    .line 1955
    move-result v5

    .line 1956
    :goto_1e
    add-int/2addr v5, v0

    .line 1957
    add-int/2addr v11, v5

    .line 1958
    goto/16 :goto_1b

    .line 1959
    .line 1960
    :pswitch_41
    const/4 v12, 0x2

    .line 1961
    const/4 v15, 0x1

    .line 1962
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1963
    .line 1964
    .line 1965
    move-result v5

    .line 1966
    if-eqz v5, :cond_1d

    .line 1967
    .line 1968
    shl-int/lit8 v0, v14, 0x3

    .line 1969
    .line 1970
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1971
    .line 1972
    .line 1973
    move-result-wide v5

    .line 1974
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1975
    .line 1976
    .line 1977
    move-result v0

    .line 1978
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 1979
    .line 1980
    .line 1981
    move-result v5

    .line 1982
    goto :goto_1e

    .line 1983
    :pswitch_42
    const/4 v12, 0x2

    .line 1984
    const/4 v15, 0x1

    .line 1985
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 1986
    .line 1987
    .line 1988
    move-result v5

    .line 1989
    if-eqz v5, :cond_1d

    .line 1990
    .line 1991
    shl-int/lit8 v0, v14, 0x3

    .line 1992
    .line 1993
    invoke-virtual {v8, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1994
    .line 1995
    .line 1996
    move-result-wide v5

    .line 1997
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/W0;->v(I)I

    .line 1998
    .line 1999
    .line 2000
    move-result v0

    .line 2001
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/play_billing/W0;->w(J)I

    .line 2002
    .line 2003
    .line 2004
    move-result v5

    .line 2005
    goto :goto_1e

    .line 2006
    :pswitch_43
    const/4 v12, 0x2

    .line 2007
    const/4 v15, 0x1

    .line 2008
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 2009
    .line 2010
    .line 2011
    move-result v5

    .line 2012
    if-eqz v5, :cond_20

    .line 2013
    .line 2014
    shl-int/lit8 v0, v14, 0x3

    .line 2015
    .line 2016
    invoke-static {v0, v10, v11}, LC3/k;->a(III)I

    .line 2017
    .line 2018
    .line 2019
    move-result v11

    .line 2020
    goto :goto_1d

    .line 2021
    :pswitch_44
    const/4 v12, 0x2

    .line 2022
    const/4 v15, 0x1

    .line 2023
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/O1;->q(Ljava/lang/Object;IIII)Z

    .line 2024
    .line 2025
    .line 2026
    move-result v5

    .line 2027
    if-eqz v5, :cond_22

    .line 2028
    .line 2029
    shl-int/lit8 v5, v14, 0x3

    .line 2030
    .line 2031
    invoke-static {v5, v9, v11}, LC3/k;->a(III)I

    .line 2032
    .line 2033
    .line 2034
    move-result v11

    .line 2035
    :cond_22
    :goto_1f
    add-int/lit8 v2, v2, 0x3

    .line 2036
    .line 2037
    move v6, v12

    .line 2038
    move v7, v15

    .line 2039
    const v10, 0xfffff

    .line 2040
    .line 2041
    .line 2042
    goto/16 :goto_0

    .line 2043
    .line 2044
    :cond_23
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 2045
    .line 2046
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/f2;->a()I

    .line 2047
    .line 2048
    .line 2049
    move-result v2

    .line 2050
    add-int/2addr v2, v11

    .line 2051
    iget-boolean v0, v0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 2052
    .line 2053
    if-eqz v0, :cond_26

    .line 2054
    .line 2055
    move-object v0, v1

    .line 2056
    check-cast v0, Lcom/google/android/gms/internal/play_billing/m1;

    .line 2057
    .line 2058
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 2059
    .line 2060
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 2061
    .line 2062
    iget v1, v0, Lcom/google/android/gms/internal/play_billing/Z1;->b:I

    .line 2063
    .line 2064
    const/4 v3, 0x0

    .line 2065
    if-gtz v1, :cond_25

    .line 2066
    .line 2067
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/Z1;->b()Ljava/util/Set;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v0

    .line 2071
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2072
    .line 2073
    .line 2074
    move-result-object v0

    .line 2075
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 2076
    .line 2077
    .line 2078
    move-result v1

    .line 2079
    if-nez v1, :cond_24

    .line 2080
    .line 2081
    goto :goto_20

    .line 2082
    :cond_24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2083
    .line 2084
    .line 2085
    move-result-object v0

    .line 2086
    check-cast v0, Ljava/util/Map$Entry;

    .line 2087
    .line 2088
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2089
    .line 2090
    .line 2091
    move-result-object v1

    .line 2092
    check-cast v1, Lcom/google/android/gms/internal/play_billing/g1;

    .line 2093
    .line 2094
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 2095
    .line 2096
    .line 2097
    invoke-interface {v1}, Lcom/google/android/gms/internal/play_billing/g1;->b()Lcom/google/android/gms/internal/play_billing/r2;

    .line 2098
    .line 2099
    .line 2100
    throw v3

    .line 2101
    :cond_25
    const/4 v1, 0x0

    .line 2102
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/Z1;->d(I)Lcom/google/android/gms/internal/play_billing/W1;

    .line 2103
    .line 2104
    .line 2105
    move-result-object v0

    .line 2106
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/W1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 2107
    .line 2108
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/W1;->b:Ljava/lang/Object;

    .line 2109
    .line 2110
    invoke-interface {v1}, Lcom/google/android/gms/internal/play_billing/g1;->b()Lcom/google/android/gms/internal/play_billing/r2;

    .line 2111
    .line 2112
    .line 2113
    throw v3

    .line 2114
    :cond_26
    :goto_20
    return v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final h(Lcom/google/android/gms/internal/play_billing/p1;)I
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 5
    .line 6
    array-length v3, v3

    .line 7
    const v4, 0xfffff

    .line 8
    .line 9
    .line 10
    if-ge v1, v3, :cond_4

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/16 v6, 0x32

    .line 21
    .line 22
    if-le v5, v6, :cond_0

    .line 23
    .line 24
    const/16 v6, 0x45

    .line 25
    .line 26
    if-lt v5, v6, :cond_3

    .line 27
    .line 28
    :cond_0
    and-int/2addr v3, v4

    .line 29
    int-to-long v3, v3

    .line 30
    const/16 v6, 0x25

    .line 31
    .line 32
    const/16 v7, 0x20

    .line 33
    .line 34
    packed-switch v5, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    goto/16 :goto_4

    .line 38
    .line 39
    :pswitch_0
    mul-int/lit8 v2, v2, 0x35

    .line 40
    .line 41
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    :goto_1
    add-int/2addr v2, v3

    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :pswitch_1
    mul-int/lit8 v2, v2, 0x35

    .line 53
    .line 54
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    goto :goto_1

    .line 63
    :pswitch_2
    mul-int/lit8 v2, v2, 0x35

    .line 64
    .line 65
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    :cond_1
    :goto_2
    add-int/2addr v2, v6

    .line 76
    goto/16 :goto_4

    .line 77
    .line 78
    :pswitch_3
    mul-int/lit8 v2, v2, 0x35

    .line 79
    .line 80
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    sget-object v5, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 85
    .line 86
    :goto_3
    ushr-long v5, v3, v7

    .line 87
    .line 88
    xor-long/2addr v3, v5

    .line 89
    long-to-int v3, v3

    .line 90
    add-int/2addr v2, v3

    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :pswitch_4
    mul-int/lit8 v2, v2, 0x35

    .line 94
    .line 95
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    goto :goto_1

    .line 100
    :pswitch_5
    mul-int/lit8 v2, v2, 0x35

    .line 101
    .line 102
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 103
    .line 104
    .line 105
    move-result-wide v3

    .line 106
    sget-object v5, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :pswitch_6
    mul-int/lit8 v2, v2, 0x35

    .line 110
    .line 111
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    goto :goto_1

    .line 116
    :pswitch_7
    mul-int/lit8 v2, v2, 0x35

    .line 117
    .line 118
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    goto :goto_1

    .line 123
    :pswitch_8
    mul-int/lit8 v2, v2, 0x35

    .line 124
    .line 125
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    goto :goto_1

    .line 130
    :pswitch_9
    mul-int/lit8 v2, v2, 0x35

    .line 131
    .line 132
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    goto :goto_1

    .line 141
    :pswitch_a
    mul-int/lit8 v2, v2, 0x35

    .line 142
    .line 143
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    if-eqz v3, :cond_1

    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    goto :goto_2

    .line 154
    :pswitch_b
    mul-int/lit8 v2, v2, 0x35

    .line 155
    .line 156
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    goto :goto_1

    .line 167
    :pswitch_c
    mul-int/lit8 v2, v2, 0x35

    .line 168
    .line 169
    sget-object v5, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 170
    .line 171
    invoke-virtual {v5, v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/j2;->f(JLjava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    sget-object v4, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 176
    .line 177
    if-eqz v3, :cond_2

    .line 178
    .line 179
    const/16 v3, 0x4cf

    .line 180
    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :cond_2
    const/16 v3, 0x4d5

    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :pswitch_d
    mul-int/lit8 v2, v2, 0x35

    .line 188
    .line 189
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    goto/16 :goto_1

    .line 194
    .line 195
    :pswitch_e
    mul-int/lit8 v2, v2, 0x35

    .line 196
    .line 197
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 198
    .line 199
    .line 200
    move-result-wide v3

    .line 201
    sget-object v5, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :pswitch_f
    mul-int/lit8 v2, v2, 0x35

    .line 205
    .line 206
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    goto/16 :goto_1

    .line 211
    .line 212
    :pswitch_10
    mul-int/lit8 v2, v2, 0x35

    .line 213
    .line 214
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 215
    .line 216
    .line 217
    move-result-wide v3

    .line 218
    sget-object v5, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 219
    .line 220
    goto/16 :goto_3

    .line 221
    .line 222
    :pswitch_11
    mul-int/lit8 v2, v2, 0x35

    .line 223
    .line 224
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 225
    .line 226
    .line 227
    move-result-wide v3

    .line 228
    sget-object v5, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 229
    .line 230
    goto/16 :goto_3

    .line 231
    .line 232
    :pswitch_12
    mul-int/lit8 v2, v2, 0x35

    .line 233
    .line 234
    sget-object v5, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 235
    .line 236
    invoke-virtual {v5, v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/j2;->b(JLjava/lang/Object;)F

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    goto/16 :goto_1

    .line 245
    .line 246
    :pswitch_13
    mul-int/lit8 v2, v2, 0x35

    .line 247
    .line 248
    sget-object v5, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 249
    .line 250
    invoke-virtual {v5, v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/j2;->a(JLjava/lang/Object;)D

    .line 251
    .line 252
    .line 253
    move-result-wide v3

    .line 254
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 255
    .line 256
    .line 257
    move-result-wide v3

    .line 258
    sget-object v5, Lcom/google/android/gms/internal/play_billing/v1;->a:[B

    .line 259
    .line 260
    goto/16 :goto_3

    .line 261
    .line 262
    :cond_3
    :goto_4
    add-int/lit8 v1, v1, 0x3

    .line 263
    .line 264
    goto/16 :goto_0

    .line 265
    .line 266
    :cond_4
    iget v1, p0, Lcom/google/android/gms/internal/play_billing/O1;->i:I

    .line 267
    .line 268
    :goto_5
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/O1;->g:[I

    .line 269
    .line 270
    array-length v5, v3

    .line 271
    if-ge v1, v5, :cond_6

    .line 272
    .line 273
    aget v3, v3, v1

    .line 274
    .line 275
    invoke-virtual {p0, v0, v3, p1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-nez v5, :cond_5

    .line 280
    .line 281
    mul-int/lit8 v2, v2, 0x35

    .line 282
    .line 283
    invoke-virtual {p0, v3}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    and-int/2addr v3, v4

    .line 288
    int-to-long v5, v3

    .line 289
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 294
    .line 295
    .line 296
    move-result v3

    .line 297
    add-int/2addr v3, v2

    .line 298
    move v2, v3

    .line 299
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 300
    .line 301
    goto :goto_5

    .line 302
    :cond_6
    mul-int/lit8 v2, v2, 0x35

    .line 303
    .line 304
    iget-object v0, p1, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    .line 305
    .line 306
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/f2;->hashCode()I

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    add-int/2addr v0, v2

    .line 311
    iget-boolean p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    .line 312
    .line 313
    if-eqz p0, :cond_7

    .line 314
    .line 315
    mul-int/lit8 v0, v0, 0x35

    .line 316
    .line 317
    check-cast p1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 318
    .line 319
    iget-object p0, p1, Lcom/google/android/gms/internal/play_billing/m1;->zzb:Lcom/google/android/gms/internal/play_billing/h1;

    .line 320
    .line 321
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/h1;->a:Lcom/google/android/gms/internal/play_billing/V1;

    .line 322
    .line 323
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Z1;->hashCode()I

    .line 324
    .line 325
    .line 326
    move-result p0

    .line 327
    add-int/2addr p0, v0

    .line 328
    return p0

    .line 329
    :cond_7
    return v0

    .line 330
    nop

    .line 331
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(Ljava/lang/Object;[BIILcom/google/android/gms/internal/play_billing/N0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/gms/internal/play_billing/O1;->u(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/play_billing/N0;)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 17
    .line 18
    int-to-long v2, v0

    .line 19
    invoke-virtual {v1, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v0}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v1, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1, v2, v3, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p0, p2

    .line 80
    :cond_3
    invoke-interface {p3, p0, v0}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 87
    .line 88
    aget p0, p0, p2

    .line 89
    .line 90
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    new-instance p3, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v0, "Source subfield "

    .line 97
    .line 98
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p0, " is present but null: "

    .line 105
    .line 106
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1
.end method

.method public final k(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, v1, p2, p3}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 17
    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    sget-object v4, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 21
    .line 22
    int-to-long v5, v2

    .line 23
    invoke-virtual {v4, p3, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, v1, p2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->s(IILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v5, v6, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-interface {p3, p0, v2}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v5, v6, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    add-int/lit8 p2, p2, 0x2

    .line 60
    .line 61
    aget p0, v0, p2

    .line 62
    .line 63
    and-int/2addr p0, v3

    .line 64
    int-to-long p2, p0

    .line 65
    invoke-static {v1, p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {v4, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_3

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, p1, v5, v6, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object p0, p2

    .line 90
    :cond_3
    invoke-interface {p3, p0, v2}, Lcom/google/android/gms/internal/play_billing/T1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    aget p1, v0, p2

    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    new-instance p3, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    const-string v0, "Source subfield "

    .line 105
    .line 106
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string p1, " is present but null: "

    .line 113
    .line 114
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0
.end method

.method public final l(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    const p1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, p0

    .line 11
    int-to-long v0, p1

    .line 12
    const-wide/32 v2, 0xfffff

    .line 13
    .line 14
    .line 15
    cmp-long p1, v0, v2

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    ushr-int/lit8 p0, p0, 0x14

    .line 21
    .line 22
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 v2, 0x1

    .line 27
    shl-int p0, v2, p0

    .line 28
    .line 29
    or-int/2addr p0, p1

    .line 30
    invoke-static {p0, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final m(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->l(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final n(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v3, v1

    .line 12
    invoke-virtual {v0, p3, v3, v4, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p2, p2, 0x2

    .line 16
    .line 17
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 18
    .line 19
    aget p0, p0, p2

    .line 20
    .line 21
    and-int/2addr p0, v2

    .line 22
    int-to-long v0, p0

    .line 23
    invoke-static {p1, v0, v1, p3}, Lcom/google/android/gms/internal/play_billing/k2;->h(IJLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final o(Lcom/google/android/gms/internal/play_billing/p1;Lcom/google/android/gms/internal/play_billing/p1;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final p(ILjava/lang/Object;)Z
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 4
    .line 5
    aget v0, v1, v0

    .line 6
    .line 7
    const v1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int v2, v0, v1

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    const-wide/32 v4, 0xfffff

    .line 14
    .line 15
    .line 16
    cmp-long v4, v2, v4

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    if-nez v4, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    and-int p1, p0, v1

    .line 26
    .line 27
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    int-to-long v0, p1

    .line 32
    const-wide/16 v2, 0x0

    .line 33
    .line 34
    packed-switch p0, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :pswitch_0
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_3

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :pswitch_1
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 52
    .line 53
    .line 54
    move-result-wide p0

    .line 55
    cmp-long p0, p0, v2

    .line 56
    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :pswitch_2
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :pswitch_3
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 70
    .line 71
    .line 72
    move-result-wide p0

    .line 73
    cmp-long p0, p0, v2

    .line 74
    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :pswitch_4
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_3

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :pswitch_5
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_3

    .line 92
    .line 93
    goto/16 :goto_0

    .line 94
    .line 95
    :pswitch_6
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-eqz p0, :cond_3

    .line 100
    .line 101
    goto/16 :goto_0

    .line 102
    .line 103
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/play_billing/U0;->b:Lcom/google/android/gms/internal/play_billing/T0;

    .line 104
    .line 105
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/U0;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-nez p0, :cond_3

    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :pswitch_8
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-eqz p0, :cond_3

    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :pswitch_9
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    instance-of p1, p0, Ljava/lang/String;

    .line 130
    .line 131
    if-eqz p1, :cond_0

    .line 132
    .line 133
    check-cast p0, Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-nez p0, :cond_3

    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :cond_0
    instance-of p1, p0, Lcom/google/android/gms/internal/play_billing/U0;

    .line 144
    .line 145
    if-eqz p1, :cond_1

    .line 146
    .line 147
    sget-object p1, Lcom/google/android/gms/internal/play_billing/U0;->b:Lcom/google/android/gms/internal/play_billing/T0;

    .line 148
    .line 149
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/play_billing/U0;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-nez p0, :cond_3

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 159
    .line 160
    .line 161
    throw p0

    .line 162
    :pswitch_a
    sget-object p0, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 163
    .line 164
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/j2;->f(JLjava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    return p0

    .line 169
    :pswitch_b
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    if-eqz p0, :cond_3

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :pswitch_c
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 177
    .line 178
    .line 179
    move-result-wide p0

    .line 180
    cmp-long p0, p0, v2

    .line 181
    .line 182
    if-eqz p0, :cond_3

    .line 183
    .line 184
    goto :goto_0

    .line 185
    :pswitch_d
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    if-eqz p0, :cond_3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :pswitch_e
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 193
    .line 194
    .line 195
    move-result-wide p0

    .line 196
    cmp-long p0, p0, v2

    .line 197
    .line 198
    if-eqz p0, :cond_3

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :pswitch_f
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/k2;->b(JLjava/lang/Object;)J

    .line 202
    .line 203
    .line 204
    move-result-wide p0

    .line 205
    cmp-long p0, p0, v2

    .line 206
    .line 207
    if-eqz p0, :cond_3

    .line 208
    .line 209
    goto :goto_0

    .line 210
    :pswitch_10
    sget-object p0, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 211
    .line 212
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/j2;->b(JLjava/lang/Object;)F

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    if-eqz p0, :cond_3

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :pswitch_11
    sget-object p0, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    .line 224
    .line 225
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/j2;->a(JLjava/lang/Object;)D

    .line 226
    .line 227
    .line 228
    move-result-wide p0

    .line 229
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 230
    .line 231
    .line 232
    move-result-wide p0

    .line 233
    cmp-long p0, p0, v2

    .line 234
    .line 235
    if-eqz p0, :cond_3

    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_2
    ushr-int/lit8 p0, v0, 0x14

    .line 239
    .line 240
    shl-int p0, v5, p0

    .line 241
    .line 242
    invoke-static {v2, v3, p2}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    and-int/2addr p0, p1

    .line 247
    if-eqz p0, :cond_3

    .line 248
    .line 249
    :goto_0
    return v5

    .line 250
    :cond_3
    const/4 p0, 0x0

    .line 251
    return p0

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final q(Ljava/lang/Object;IIII)Z
    .locals 1

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->p(ILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0

    .line 11
    :cond_0
    and-int p0, p4, p5

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final s(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 4
    .line 5
    aget p0, p0, p2

    .line 6
    .line 7
    const p2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p0, p2

    .line 11
    int-to-long v0, p0

    .line 12
    invoke-static {v0, v1, p3}, Lcom/google/android/gms/internal/play_billing/k2;->a(JLjava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final u(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/play_billing/N0;)I
    .locals 37
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v6, p6

    .line 1
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/O1;->r(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a8

    .line 2
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->k:Lsun/misc/Unsafe;

    move/from16 v7, p3

    const/4 v8, -0x1

    const/4 v9, 0x0

    const/4 v11, 0x0

    const v12, 0xfffff

    const/16 v16, 0x1

    const/16 v17, 0x2

    const/16 v18, 0x0

    :goto_0
    const/16 v19, 0x3

    :goto_1
    iget-object v13, v0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    const v20, 0xfffff

    iget-object v4, v0, Lcom/google/android/gms/internal/play_billing/O1;->b:[Ljava/lang/Object;

    sget-object v15, Lcom/google/android/gms/internal/play_billing/f2;->f:Lcom/google/android/gms/internal/play_billing/f2;

    const-string v14, "Failed to parse the message."

    const/16 v23, 0x0

    if-ge v7, v5, :cond_9b

    move-object/from16 p3, v4

    add-int/lit8 v4, v7, 0x1

    .line 3
    aget-byte v7, v3, v7

    if-gez v7, :cond_0

    .line 4
    invoke-static {v7, v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->h(I[BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v7, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    :cond_0
    move/from16 v18, v7

    ushr-int/lit8 v7, v18, 0x3

    iget v3, v0, Lcom/google/android/gms/internal/play_billing/O1;->d:I

    move/from16 v24, v4

    iget v4, v0, Lcom/google/android/gms/internal/play_billing/O1;->c:I

    if-le v7, v8, :cond_2

    div-int/lit8 v9, v9, 0x3

    if-lt v7, v4, :cond_1

    if-gt v7, v3, :cond_1

    .line 5
    invoke-virtual {v0, v7, v9}, Lcom/google/android/gms/internal/play_billing/O1;->y(II)I

    move-result v3

    goto :goto_2

    :cond_1
    const/4 v3, -0x1

    :goto_2
    move v4, v3

    const/4 v3, 0x0

    :goto_3
    const/4 v8, -0x1

    goto :goto_4

    :cond_2
    if-lt v7, v4, :cond_3

    if-gt v7, v3, :cond_3

    const/4 v3, 0x0

    .line 6
    invoke-virtual {v0, v7, v3}, Lcom/google/android/gms/internal/play_billing/O1;->y(II)I

    move-result v4

    goto :goto_3

    :cond_3
    const/4 v3, 0x0

    const/4 v4, -0x1

    goto :goto_3

    :goto_4
    if-ne v4, v8, :cond_4

    move-object/from16 v25, p3

    move/from16 v10, p5

    move-object v0, v2

    move v9, v3

    move/from16 v22, v9

    move-object v5, v6

    move/from16 v21, v8

    move-object/from16 v32, v13

    move-object/from16 v31, v15

    move/from16 v33, v20

    move/from16 v3, v24

    move-object v15, v1

    move v13, v7

    move-object/from16 v20, v14

    move/from16 v7, v18

    move-object/from16 v1, p2

    goto/16 :goto_61

    :cond_4
    and-int/lit8 v9, v18, 0x7

    add-int/lit8 v21, v4, 0x1

    .line 7
    aget v3, v13, v21

    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/O1;->z(I)I

    move-result v8

    and-int v5, v3, v20

    int-to-long v5, v5

    move-wide/from16 v25, v5

    const/16 v5, 0x11

    const/high16 v27, 0x20000000

    const-wide/16 v28, 0x0

    const-string v6, ""

    move/from16 v30, v7

    const-string v7, "CodedInputStream encountered an embedded string or message which claimed to have negative size."

    if-gt v8, v5, :cond_16

    add-int/lit8 v5, v4, 0x2

    .line 8
    aget v5, v13, v5

    ushr-int/lit8 v31, v5, 0x14

    shl-int v31, v16, v31

    and-int v5, v5, v20

    move-object/from16 v32, v13

    move/from16 v13, v20

    move-object/from16 v20, v14

    if-eq v5, v12, :cond_7

    if-eq v12, v13, :cond_5

    int-to-long v13, v12

    .line 9
    invoke-virtual {v1, v2, v13, v14, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    const v13, 0xfffff

    :cond_5
    if-ne v5, v13, :cond_6

    const/4 v11, 0x0

    goto :goto_5

    :cond_6
    int-to-long v11, v5

    .line 10
    invoke-virtual {v1, v2, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v11

    :goto_5
    move v12, v5

    :cond_7
    packed-switch v8, :pswitch_data_0

    move/from16 v5, v19

    if-ne v9, v5, :cond_8

    or-int v11, v11, v31

    .line 11
    invoke-virtual {v0, v4, v2}, Lcom/google/android/gms/internal/play_billing/O1;->E(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    shl-int/lit8 v6, v30, 0x3

    or-int/lit8 v8, v6, 0x4

    move v5, v4

    .line 12
    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v4

    move/from16 v7, p4

    move-object/from16 v9, p6

    move v15, v5

    move/from16 v33, v13

    move/from16 v14, v18

    move/from16 v6, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move-object/from16 v5, p2

    .line 13
    invoke-static/range {v3 .. v9}, Lcom/google/android/gms/internal/play_billing/O0;->k(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    move-object v7, v5

    move-object v8, v9

    .line 14
    invoke-virtual {v0, v2, v15, v3}, Lcom/google/android/gms/internal/play_billing/O1;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    move/from16 v5, p4

    move-object v3, v7

    move-object v6, v8

    move v8, v13

    move v9, v15

    const/16 v19, 0x3

    :goto_6
    move v7, v4

    goto/16 :goto_1

    :cond_8
    move/from16 v33, v13

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move v8, v11

    move-object v11, v1

    move-object v1, v2

    move/from16 v2, v24

    move/from16 v24, v8

    move-object/from16 v10, p2

    move-object/from16 v8, p6

    move v14, v4

    move/from16 v25, v18

    move/from16 v18, v12

    goto/16 :goto_15

    :pswitch_0
    move-object/from16 v7, p2

    move-object/from16 v8, p6

    move v5, v4

    move/from16 v33, v13

    move/from16 v14, v18

    move/from16 v4, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    if-nez v9, :cond_9

    or-int v11, v11, v31

    .line 15
    invoke-static {v7, v4, v8}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget-wide v3, v8, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 16
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/V0;->b(J)J

    move-result-wide v3

    move v15, v5

    move-wide v5, v3

    move-wide/from16 v3, v25

    .line 17
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v36, v2

    move-object v2, v1

    move-object/from16 v1, v36

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move/from16 v5, p4

    move-object v3, v7

    move-object v6, v8

    move v7, v9

    move v8, v13

    move/from16 v18, v14

    move v9, v15

    goto/16 :goto_0

    :cond_9
    move-object/from16 v36, v2

    move-object v2, v1

    move-object/from16 v1, v36

    move-object v10, v7

    move/from16 v24, v11

    move/from16 v18, v12

    move/from16 v25, v14

    move-object v11, v2

    move v2, v4

    :goto_7
    move v14, v5

    goto/16 :goto_15

    :pswitch_1
    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    move-object/from16 v7, p2

    move-object/from16 v8, p6

    move v5, v4

    move/from16 v33, v13

    move/from16 v14, v18

    move/from16 v4, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v24, v11

    move/from16 v18, v12

    move-wide/from16 v11, v25

    if-nez v9, :cond_a

    or-int v3, v24, v31

    .line 18
    invoke-static {v7, v4, v8}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v6, v8, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 19
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/V0;->a(I)I

    move-result v6

    .line 20
    invoke-virtual {v2, v1, v11, v12, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_8
    move-object v6, v2

    move-object v2, v1

    move-object v1, v6

    move v11, v3

    move v9, v5

    :goto_9
    move-object v3, v7

    move-object v6, v8

    move v8, v13

    move/from16 v12, v18

    :goto_a
    const/16 v19, 0x3

    move/from16 v5, p4

    move v7, v4

    move/from16 v18, v14

    goto/16 :goto_1

    :cond_a
    move-object v11, v2

    move v2, v4

    move-object v10, v7

    move/from16 v25, v14

    goto :goto_7

    :pswitch_2
    move-object v5, v2

    move-object v2, v1

    move-object v1, v5

    move-object/from16 v7, p2

    move-object/from16 v8, p6

    move v5, v4

    move/from16 v33, v13

    move/from16 v14, v18

    move/from16 v4, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v24, v11

    move/from16 v18, v12

    move-wide/from16 v11, v25

    if-nez v9, :cond_a

    .line 21
    invoke-static {v7, v4, v8}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v6, v8, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 22
    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/play_billing/O1;->C(I)Lcom/google/android/gms/internal/play_billing/s1;

    move-result-object v9

    const/high16 v15, -0x80000000

    and-int/2addr v3, v15

    if-eqz v3, :cond_c

    if-eqz v9, :cond_c

    invoke-interface {v9, v6}, Lcom/google/android/gms/internal/play_billing/s1;->l(I)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_b

    .line 23
    :cond_b
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/O1;->v(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v3

    int-to-long v11, v6

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v3, v14, v6}, Lcom/google/android/gms/internal/play_billing/f2;->c(ILjava/lang/Object;)V

    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move v9, v5

    move-object v3, v7

    move-object v6, v8

    move v8, v13

    move/from16 v12, v18

    move/from16 v11, v24

    goto :goto_a

    :cond_c
    :goto_b
    or-int v3, v24, v31

    .line 24
    invoke-virtual {v2, v1, v11, v12, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_8

    :pswitch_3
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v7, p2

    move-object/from16 v8, p6

    move v5, v4

    move/from16 v33, v13

    move/from16 v3, v17

    move/from16 v14, v18

    move/from16 v4, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v24, v11

    move/from16 v18, v12

    move-wide/from16 v11, v25

    if-ne v9, v3, :cond_a

    or-int v6, v24, v31

    .line 25
    invoke-static {v7, v4, v8}, Lcom/google/android/gms/internal/play_billing/O0;->a([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget-object v9, v8, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 26
    invoke-virtual {v2, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v9, v2

    move-object v2, v1

    move-object v1, v9

    move/from16 v17, v3

    move v9, v5

    move v11, v6

    goto/16 :goto_9

    :pswitch_4
    move-object v3, v2

    move-object v2, v1

    move-object v1, v3

    move-object/from16 v7, p2

    move-object/from16 v8, p6

    move v5, v4

    move/from16 v33, v13

    move/from16 v3, v17

    move/from16 v14, v18

    move/from16 v4, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v24, v11

    move/from16 v18, v12

    if-ne v9, v3, :cond_d

    or-int v11, v24, v31

    move-object v6, v1

    .line 27
    invoke-virtual {v0, v5, v6}, Lcom/google/android/gms/internal/play_billing/O1;->E(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v2

    .line 28
    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v2

    move-object/from16 v17, v8

    move-object v8, v6

    move-object/from16 v6, v17

    move/from16 v17, v3

    move-object v3, v7

    move v7, v5

    move/from16 v5, p4

    .line 29
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O0;->l(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    move-object v4, v3

    move-object v3, v1

    move-object v1, v4

    move-object v4, v6

    .line 30
    invoke-virtual {v0, v8, v7, v3}, Lcom/google/android/gms/internal/play_billing/O1;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    move-object v3, v1

    move-object v1, v9

    move/from16 v12, v18

    const/16 v19, 0x3

    move v9, v7

    move/from16 v18, v14

    move v7, v2

    move-object v2, v8

    move v8, v13

    goto/16 :goto_1

    :cond_d
    move-object v9, v2

    move v2, v4

    move-object v4, v8

    move-object v8, v1

    move-object v1, v7

    move-object v10, v1

    move-object v1, v8

    move-object v11, v9

    move/from16 v25, v14

    move-object v8, v4

    goto/16 :goto_7

    :pswitch_5
    move-object v5, v1

    move-object v8, v2

    move v14, v4

    move/from16 v33, v13

    move/from16 v10, v17

    move/from16 v2, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move-object/from16 v1, p2

    move-object/from16 v4, p6

    move/from16 v24, v11

    move/from16 v36, v18

    move/from16 v18, v12

    move-wide/from16 v11, v25

    move/from16 v25, v36

    if-ne v9, v10, :cond_11

    and-int v3, v3, v27

    if-eqz v3, :cond_e

    or-int v3, v24, v31

    .line 31
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/internal/play_billing/O0;->e([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    :goto_c
    move v7, v2

    goto :goto_e

    .line 32
    :cond_e
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    iget v3, v4, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v3, :cond_10

    or-int v7, v24, v31

    if-nez v3, :cond_f

    .line 33
    iput-object v6, v4, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    :goto_d
    move v3, v7

    goto :goto_c

    :cond_f
    new-instance v6, Ljava/lang/String;

    .line 34
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v6, v1, v2, v3, v9}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v6, v4, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    add-int/2addr v2, v3

    goto :goto_d

    .line 35
    :goto_e
    iget-object v2, v4, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 36
    invoke-virtual {v5, v8, v11, v12, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_f
    move v11, v3

    move-object v6, v4

    move-object v2, v8

    move v8, v13

    move v9, v14

    move/from16 v12, v18

    move/from16 v18, v25

    const/16 v17, 0x2

    const/16 v19, 0x3

    move-object v3, v1

    move-object v1, v5

    :goto_10
    move/from16 v5, p4

    goto/16 :goto_1

    .line 37
    :cond_10
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 38
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 39
    throw v0

    :cond_11
    move-object v10, v1

    move-object v11, v5

    move-object v1, v8

    move-object v8, v4

    goto/16 :goto_15

    :pswitch_6
    move-object v5, v1

    move-object v8, v2

    move v14, v4

    move/from16 v33, v13

    move/from16 v2, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move-object/from16 v1, p2

    move-object/from16 v4, p6

    move/from16 v24, v11

    move/from16 v36, v18

    move/from16 v18, v12

    move-wide/from16 v11, v25

    move/from16 v25, v36

    if-nez v9, :cond_11

    or-int v3, v24, v31

    .line 40
    invoke-static {v1, v2, v4}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v7

    iget-wide v9, v4, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    cmp-long v2, v9, v28

    if-eqz v2, :cond_12

    move/from16 v2, v16

    goto :goto_11

    :cond_12
    move/from16 v2, v22

    .line 41
    :goto_11
    sget-object v6, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    invoke-virtual {v6, v2, v11, v12, v8}, Lcom/google/android/gms/internal/play_billing/j2;->c(ZJLjava/lang/Object;)V

    goto :goto_f

    :pswitch_7
    move-object v5, v1

    move-object v8, v2

    move v14, v4

    move/from16 v33, v13

    move/from16 v2, v24

    move/from16 v13, v30

    const/4 v3, 0x5

    const/16 v21, -0x1

    const/16 v22, 0x0

    move-object/from16 v1, p2

    move-object/from16 v4, p6

    move/from16 v24, v11

    move/from16 v36, v18

    move/from16 v18, v12

    move-wide/from16 v11, v25

    move/from16 v25, v36

    if-ne v9, v3, :cond_11

    add-int/lit8 v7, v2, 0x4

    or-int v3, v24, v31

    .line 42
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v2

    invoke-virtual {v5, v8, v11, v12, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_f

    :pswitch_8
    move-object v5, v1

    move-object v8, v2

    move v14, v4

    move/from16 v33, v13

    move/from16 v3, v16

    move/from16 v2, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move-object/from16 v1, p2

    move-object/from16 v4, p6

    move/from16 v24, v11

    move/from16 v36, v18

    move/from16 v18, v12

    move-wide/from16 v11, v25

    move/from16 v25, v36

    if-ne v9, v3, :cond_13

    add-int/lit8 v7, v2, 0x8

    or-int v9, v24, v31

    move-object v3, v5

    .line 43
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v5

    move-object v10, v1

    move-object v1, v3

    move-object v2, v8

    move-object v8, v4

    move-wide v3, v11

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v5, p4

    move-object v6, v8

    move v11, v9

    :goto_12
    move-object v3, v10

    move v8, v13

    move v9, v14

    move/from16 v12, v18

    :goto_13
    move/from16 v18, v25

    :goto_14
    const/16 v16, 0x1

    const/16 v17, 0x2

    goto/16 :goto_0

    :cond_13
    move-object v10, v1

    move-object v1, v8

    move-object v8, v4

    move-object v11, v5

    goto/16 :goto_15

    :pswitch_9
    move-object/from16 v10, p2

    move-object/from16 v8, p6

    move-object v3, v1

    move-object v1, v2

    move v14, v4

    move/from16 v33, v13

    move/from16 v2, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v24, v11

    move/from16 v36, v18

    move/from16 v18, v12

    move-wide/from16 v11, v25

    move/from16 v25, v36

    if-nez v9, :cond_14

    or-int v4, v24, v31

    .line 44
    invoke-static {v10, v2, v8}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v7

    iget v2, v8, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 45
    invoke-virtual {v3, v1, v11, v12, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move/from16 v5, p4

    move-object v2, v1

    move-object v1, v3

    move v11, v4

    move-object v6, v8

    goto :goto_12

    :cond_14
    move-object v11, v3

    goto/16 :goto_15

    :pswitch_a
    move-object/from16 v10, p2

    move-object/from16 v8, p6

    move-object v3, v1

    move-object v1, v2

    move v14, v4

    move/from16 v33, v13

    move/from16 v2, v24

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v24, v11

    move/from16 v36, v18

    move/from16 v18, v12

    move-wide/from16 v11, v25

    move/from16 v25, v36

    if-nez v9, :cond_14

    or-int v7, v24, v31

    .line 46
    invoke-static {v10, v2, v8}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget-wide v5, v8, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    move-object v2, v1

    move-object v1, v3

    move-wide v3, v11

    .line 47
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v5, p4

    move v11, v7

    move-object v6, v8

    move v7, v9

    goto :goto_12

    :pswitch_b
    move v3, v11

    move-object v11, v1

    move-object v1, v2

    move/from16 v2, v24

    move/from16 v24, v3

    move-object/from16 v10, p2

    move-object/from16 v8, p6

    move v14, v4

    move/from16 v33, v13

    move-wide/from16 v3, v25

    move/from16 v13, v30

    const/4 v5, 0x5

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v25, v18

    move/from16 v18, v12

    if-ne v9, v5, :cond_15

    add-int/lit8 v7, v2, 0x4

    or-int v5, v24, v31

    .line 48
    invoke-static {v2, v10}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    .line 49
    sget-object v6, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    invoke-virtual {v6, v1, v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/j2;->e(Ljava/lang/Object;JF)V

    move-object v2, v1

    move-object v6, v8

    move-object v3, v10

    move-object v1, v11

    move v8, v13

    move v9, v14

    move/from16 v12, v18

    move/from16 v18, v25

    const/16 v16, 0x1

    const/16 v17, 0x2

    const/16 v19, 0x3

    move v11, v5

    goto/16 :goto_10

    :pswitch_c
    move v3, v11

    move-object v11, v1

    move-object v1, v2

    move/from16 v2, v24

    move/from16 v24, v3

    move-object/from16 v10, p2

    move-object/from16 v8, p6

    move v14, v4

    move/from16 v33, v13

    move/from16 v5, v16

    move-wide/from16 v3, v25

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move/from16 v25, v18

    move/from16 v18, v12

    if-ne v9, v5, :cond_15

    add-int/lit8 v7, v2, 0x8

    or-int v9, v24, v31

    .line 50
    invoke-static {v2, v10}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v5

    .line 51
    sget-object v1, Lcom/google/android/gms/internal/play_billing/k2;->c:Lcom/google/android/gms/internal/play_billing/j2;

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/j2;->d(Ljava/lang/Object;JD)V

    move-object v1, v2

    move/from16 v5, p4

    move-object v2, v1

    move-object v6, v8

    move-object v3, v10

    move-object v1, v11

    move v8, v13

    move/from16 v12, v18

    move/from16 v18, v25

    const/16 v16, 0x1

    const/16 v17, 0x2

    const/16 v19, 0x3

    move v11, v9

    move v9, v14

    goto/16 :goto_1

    :cond_15
    :goto_15
    move-object v0, v1

    move v3, v2

    move-object v5, v8

    move-object v1, v10

    move v9, v14

    move-object/from16 v31, v15

    move/from16 v12, v18

    move/from16 v7, v25

    move-object/from16 v25, p3

    move/from16 v10, p5

    move-object v15, v11

    move/from16 v11, v24

    goto/16 :goto_61

    :cond_16
    move-object/from16 v32, v13

    move/from16 v33, v20

    move/from16 v13, v30

    const/16 v21, -0x1

    const/16 v22, 0x0

    move-object/from16 v20, v14

    move v14, v4

    move-object v4, v1

    move-object v1, v2

    move/from16 v2, v24

    move/from16 v24, v11

    move-wide/from16 v10, v25

    move/from16 v25, v18

    const/16 v5, 0x1b

    move/from16 v18, v2

    if-ne v8, v5, :cond_1a

    const/4 v5, 0x2

    if-ne v9, v5, :cond_19

    .line 52
    invoke-virtual {v4, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/android/gms/internal/play_billing/u1;

    .line 53
    invoke-interface {v3}, Lcom/google/android/gms/internal/play_billing/u1;->c()Z

    move-result v5

    if-nez v5, :cond_18

    .line 54
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_17

    const/16 v2, 0xa

    goto :goto_16

    :cond_17
    add-int v2, v5, v5

    .line 55
    :goto_16
    invoke-interface {v3, v2}, Lcom/google/android/gms/internal/play_billing/u1;->p(I)Lcom/google/android/gms/internal/play_billing/u1;

    move-result-object v3

    .line 56
    invoke-virtual {v4, v1, v10, v11, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_18
    move-object v6, v3

    .line 57
    invoke-virtual {v0, v14}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v7, p6

    move-object v9, v4

    move/from16 v4, v18

    move/from16 v2, v25

    .line 58
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/O0;->c(Lcom/google/android/gms/internal/play_billing/T1;I[BIILcom/google/android/gms/internal/play_billing/u1;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v1

    move-object/from16 v2, p1

    move-object/from16 v6, p6

    move v7, v1

    move-object v1, v9

    move v8, v13

    move v9, v14

    move/from16 v11, v24

    goto/16 :goto_13

    :cond_19
    move-object v9, v4

    move-object/from16 v7, p1

    move-object/from16 v1, p2

    move/from16 v5, p4

    move-object/from16 v4, p6

    move/from16 v30, v12

    move-object/from16 v31, v15

    move/from16 v0, v18

    move/from16 v18, v25

    move-object/from16 v25, p3

    move-object v15, v9

    :goto_17
    move-object/from16 v12, v20

    goto/16 :goto_51

    :cond_1a
    move-object v5, v4

    move/from16 v4, v18

    const/16 v2, 0x31

    move/from16 v26, v4

    const-string v4, "Protocol message had invalid UTF-8."

    move/from16 v30, v12

    const-string v12, "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."

    if-gt v8, v2, :cond_7f

    int-to-long v2, v3

    .line 59
    invoke-virtual {v5, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v27

    move-wide/from16 v34, v2

    move-object/from16 v2, v27

    check-cast v2, Lcom/google/android/gms/internal/play_billing/u1;

    .line 60
    invoke-interface {v2}, Lcom/google/android/gms/internal/play_billing/u1;->c()Z

    move-result v3

    if-nez v3, :cond_1b

    .line 61
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    add-int/2addr v3, v3

    .line 62
    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/play_billing/u1;->p(I)Lcom/google/android/gms/internal/play_billing/u1;

    move-result-object v2

    .line 63
    invoke-virtual {v5, v1, v10, v11, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1b
    move-object v10, v2

    packed-switch v8, :pswitch_data_1

    const/4 v2, 0x3

    if-ne v9, v2, :cond_1d

    and-int/lit8 v2, v25, -0x8

    or-int/lit8 v6, v2, 0x4

    .line 64
    invoke-virtual {v0, v14}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v2

    .line 65
    invoke-interface {v2}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    move-result-object v1

    move-object/from16 v3, p2

    move-object/from16 v7, p6

    move-object v11, v5

    move/from16 v8, v25

    move/from16 v4, v26

    move-object/from16 v25, p3

    move/from16 v5, p4

    .line 66
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/O0;->k(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    move-object v4, v1

    move v1, v6

    move-object v6, v7

    .line 67
    invoke-interface {v2, v4}, Lcom/google/android/gms/internal/play_billing/T1;->a(Ljava/lang/Object;)V

    iput-object v4, v6, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 68
    invoke-interface {v10, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_18
    if-ge v9, v5, :cond_1c

    .line 69
    invoke-static {v3, v9, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v7, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v8, v7, :cond_1c

    move v6, v1

    .line 70
    invoke-interface {v2}, Lcom/google/android/gms/internal/play_billing/T1;->d()Lcom/google/android/gms/internal/play_billing/p1;

    move-result-object v1

    move-object/from16 v7, p6

    .line 71
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/O0;->k(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    move-object v4, v1

    move v1, v6

    move-object v6, v7

    .line 72
    invoke-interface {v2, v4}, Lcom/google/android/gms/internal/play_billing/T1;->a(Ljava/lang/Object;)V

    iput-object v4, v6, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 73
    invoke-interface {v10, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_18

    :cond_1c
    move-object v2, v3

    move-object v1, v6

    move v7, v9

    move-object/from16 v31, v15

    move/from16 v3, v26

    move v15, v8

    move-object/from16 v26, v11

    goto/16 :goto_4c

    :cond_1d
    move/from16 v8, v25

    move-object/from16 v25, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p6

    move-object/from16 v31, v15

    move/from16 v3, v26

    move-object/from16 v26, v5

    move v15, v8

    move/from16 v5, p4

    goto/16 :goto_4b

    :pswitch_d
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v11, v5

    move/from16 v8, v25

    move/from16 v4, v26

    const/4 v1, 0x2

    move-object/from16 v25, p3

    move/from16 v5, p4

    if-ne v9, v1, :cond_22

    .line 74
    check-cast v10, Lcom/google/android/gms/internal/play_billing/G1;

    .line 75
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v1

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v2, :cond_21

    .line 76
    array-length v7, v3

    sub-int/2addr v7, v1

    if-gt v2, v7, :cond_20

    add-int/2addr v2, v1

    :goto_19
    if-ge v1, v2, :cond_1e

    .line 77
    invoke-static {v3, v1, v6}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v1

    move/from16 p3, v1

    iget-wide v0, v6, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 78
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/V0;->b(J)J

    move-result-wide v0

    invoke-virtual {v10, v0, v1}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    move-object/from16 v0, p0

    move/from16 v1, p3

    goto :goto_19

    :cond_1e
    if-ne v1, v2, :cond_1f

    move v7, v1

    :goto_1a
    move-object v2, v3

    move v3, v4

    move-object v1, v6

    move-object/from16 v26, v11

    move-object/from16 v31, v15

    move v15, v8

    goto/16 :goto_4c

    .line 79
    :cond_1f
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 80
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_20
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 83
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 84
    throw v0

    .line 85
    :cond_21
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 86
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 87
    throw v0

    :cond_22
    if-nez v9, :cond_24

    .line 88
    check-cast v10, Lcom/google/android/gms/internal/play_billing/G1;

    .line 89
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v1, v6, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 90
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/V0;->b(J)J

    move-result-wide v1

    invoke-virtual {v10, v1, v2}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    :goto_1b
    if-ge v0, v5, :cond_23

    .line 91
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v1

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v8, v2, :cond_23

    .line 92
    invoke-static {v3, v1, v6}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v1, v6, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/V0;->b(J)J

    move-result-wide v1

    .line 93
    invoke-virtual {v10, v1, v2}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    goto :goto_1b

    :cond_23
    :goto_1c
    move v7, v0

    goto :goto_1a

    :cond_24
    move-object v2, v3

    move v3, v4

    move-object v1, v6

    move-object/from16 v26, v11

    move-object/from16 v31, v15

    move v15, v8

    goto/16 :goto_4b

    :pswitch_e
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v11, v5

    move/from16 v8, v25

    move/from16 v4, v26

    const/4 v1, 0x2

    move-object/from16 v25, p3

    move/from16 v5, p4

    if-ne v9, v1, :cond_29

    .line 94
    check-cast v10, Lcom/google/android/gms/internal/play_billing/q1;

    .line 95
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v1, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v1, :cond_28

    .line 96
    array-length v2, v3

    sub-int/2addr v2, v0

    if-gt v1, v2, :cond_27

    add-int/2addr v1, v0

    :goto_1d
    if-ge v0, v1, :cond_25

    .line 97
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 98
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/V0;->a(I)I

    move-result v2

    invoke-virtual {v10, v2}, Lcom/google/android/gms/internal/play_billing/q1;->f(I)V

    goto :goto_1d

    :cond_25
    if-ne v0, v1, :cond_26

    goto :goto_1c

    .line 99
    :cond_26
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 100
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 101
    throw v0

    .line 102
    :cond_27
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 103
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 104
    throw v0

    .line 105
    :cond_28
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 106
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 107
    throw v0

    :cond_29
    if-nez v9, :cond_24

    .line 108
    check-cast v10, Lcom/google/android/gms/internal/play_billing/q1;

    .line 109
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v1, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 110
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/V0;->a(I)I

    move-result v1

    invoke-virtual {v10, v1}, Lcom/google/android/gms/internal/play_billing/q1;->f(I)V

    :goto_1e
    if-ge v0, v5, :cond_23

    .line 111
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v1

    iget v2, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v8, v2, :cond_23

    .line 112
    invoke-static {v3, v1, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v1, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/V0;->a(I)I

    move-result v1

    .line 113
    invoke-virtual {v10, v1}, Lcom/google/android/gms/internal/play_billing/q1;->f(I)V

    goto :goto_1e

    :pswitch_f
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v11, v5

    move/from16 v8, v25

    move/from16 v4, v26

    const/4 v1, 0x2

    move-object/from16 v25, p3

    move/from16 v5, p4

    if-ne v9, v1, :cond_2a

    .line 114
    invoke-static {v3, v4, v10, v6}, Lcom/google/android/gms/internal/play_billing/O0;->d([BILcom/google/android/gms/internal/play_billing/u1;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    move v1, v8

    move-object v2, v10

    :goto_1f
    move-object/from16 v8, p0

    goto :goto_20

    :cond_2a
    if-nez v9, :cond_32

    move-object v2, v3

    move v3, v4

    move v4, v5

    move v1, v8

    move-object v5, v10

    .line 115
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O0;->i(I[BIILcom/google/android/gms/internal/play_billing/u1;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    move/from16 v36, v3

    move-object v3, v2

    move-object v2, v5

    move v5, v4

    move/from16 v4, v36

    goto :goto_1f

    .line 116
    :goto_20
    invoke-virtual {v8, v14}, Lcom/google/android/gms/internal/play_billing/O1;->C(I)Lcom/google/android/gms/internal/play_billing/s1;

    move-result-object v7

    .line 117
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U1;->a:LGj/r;

    if-eqz v7, :cond_30

    .line 118
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v9

    move/from16 v10, v22

    move v12, v10

    move-object/from16 v18, v23

    :goto_21
    if-ge v10, v9, :cond_2f

    .line 119
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v26

    move/from16 p3, v0

    move-object/from16 v0, v26

    check-cast v0, Ljava/lang/Integer;

    move-object/from16 v26, v11

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v11

    invoke-interface {v7, v11}, Lcom/google/android/gms/internal/play_billing/s1;->l(I)Z

    move-result v27

    if-eqz v27, :cond_2c

    if-eq v10, v12, :cond_2b

    .line 120
    invoke-interface {v2, v12, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_2b
    const/16 v16, 0x1

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v27, v7

    move-object/from16 v0, v18

    move/from16 v18, v10

    :goto_22
    const/16 v16, 0x1

    goto :goto_25

    :cond_2c
    if-nez v18, :cond_2e

    .line 121
    move-object/from16 v0, p1

    check-cast v0, Lcom/google/android/gms/internal/play_billing/p1;

    move-object/from16 v27, v7

    iget-object v7, v0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    if-ne v7, v15, :cond_2d

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f2;->b()Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v7

    .line 122
    iput-object v7, v0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    :cond_2d
    move-object/from16 v18, v7

    :goto_23
    move v7, v10

    move-object/from16 v0, v18

    goto :goto_24

    :cond_2e
    move-object/from16 v27, v7

    goto :goto_23

    :goto_24
    int-to-long v10, v11

    move/from16 v18, v7

    const/16 v19, 0x3

    shl-int/lit8 v7, v13, 0x3

    .line 123
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    invoke-virtual {v0, v7, v10}, Lcom/google/android/gms/internal/play_billing/f2;->c(ILjava/lang/Object;)V

    goto :goto_22

    :goto_25
    add-int/lit8 v10, v18, 0x1

    move-object/from16 v18, v0

    move-object/from16 v11, v26

    move-object/from16 v7, v27

    move/from16 v0, p3

    goto :goto_21

    :cond_2f
    move/from16 p3, v0

    move-object/from16 v26, v11

    if-eq v12, v9, :cond_31

    .line 124
    invoke-interface {v2, v12, v9}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    goto :goto_26

    :cond_30
    move/from16 p3, v0

    move-object/from16 v26, v11

    :cond_31
    :goto_26
    move/from16 v7, p3

    :goto_27
    move-object v2, v3

    move v3, v4

    move-object/from16 v31, v15

    move v15, v1

    move-object v1, v6

    goto/16 :goto_4c

    :cond_32
    move v1, v8

    move-object/from16 v26, v11

    move-object/from16 v8, p0

    :cond_33
    move-object v2, v3

    move v3, v4

    move-object/from16 v31, v15

    move v15, v1

    move-object v1, v6

    goto/16 :goto_4b

    :pswitch_10
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v8, v0

    move-object v2, v10

    move/from16 v1, v25

    move/from16 v4, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_33

    .line 125
    invoke-static {v3, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v9, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v9, :cond_3a

    .line 126
    array-length v10, v3

    sub-int/2addr v10, v0

    if-gt v9, v10, :cond_39

    if-nez v9, :cond_34

    .line 127
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U0;->b:Lcom/google/android/gms/internal/play_billing/T0;

    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_29

    .line 128
    :cond_34
    invoke-static {v3, v0, v9}, Lcom/google/android/gms/internal/play_billing/U0;->u([BII)Lcom/google/android/gms/internal/play_billing/T0;

    move-result-object v10

    invoke-interface {v2, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_28
    add-int/2addr v0, v9

    :goto_29
    if-ge v0, v5, :cond_38

    .line 129
    invoke-static {v3, v0, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget v10, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v1, v10, :cond_38

    .line 130
    invoke-static {v3, v9, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v9, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v9, :cond_37

    .line 131
    array-length v10, v3

    sub-int/2addr v10, v0

    if-gt v9, v10, :cond_36

    if-nez v9, :cond_35

    .line 132
    sget-object v9, Lcom/google/android/gms/internal/play_billing/U0;->b:Lcom/google/android/gms/internal/play_billing/T0;

    .line 133
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_29

    .line 134
    :cond_35
    invoke-static {v3, v0, v9}, Lcom/google/android/gms/internal/play_billing/U0;->u([BII)Lcom/google/android/gms/internal/play_billing/T0;

    move-result-object v10

    invoke-interface {v2, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_28

    .line 135
    :cond_36
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 136
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 137
    throw v0

    .line 138
    :cond_37
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 139
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 140
    throw v0

    :cond_38
    move v7, v0

    goto :goto_27

    .line 141
    :cond_39
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 142
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 143
    throw v0

    .line 144
    :cond_3a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 145
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 146
    throw v0

    :pswitch_11
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v8, v0

    move-object v2, v10

    move/from16 v1, v25

    move/from16 v4, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_3b

    move-object v6, v2

    move v2, v1

    .line 147
    invoke-virtual {v8, v14}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v1

    move-object/from16 v7, p6

    .line 148
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/O0;->c(Lcom/google/android/gms/internal/play_billing/T1;I[BIILcom/google/android/gms/internal/play_billing/u1;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    move-object v1, v7

    move-object/from16 v31, v15

    move v7, v0

    move v15, v2

    move-object v2, v3

    move v3, v4

    goto/16 :goto_4c

    :cond_3b
    move v2, v1

    move-object v1, v6

    move-object/from16 v31, v15

    move v15, v2

    move-object v2, v3

    move v3, v4

    goto/16 :goto_4b

    :pswitch_12
    move-object/from16 v3, p2

    move-object/from16 v1, p6

    move-object v8, v0

    move-object v0, v10

    move/from16 v2, v25

    move/from16 v11, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_49

    const-wide/32 v9, 0x20000000

    and-long v9, v34, v9

    cmp-long v9, v9, v28

    if-nez v9, :cond_41

    .line 149
    invoke-static {v3, v11, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v9, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v9, :cond_40

    if-nez v9, :cond_3c

    .line 150
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    .line 151
    :cond_3c
    new-instance v10, Ljava/lang/String;

    .line 152
    sget-object v12, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v10, v3, v4, v9, v12}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 153
    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2a
    add-int/2addr v4, v9

    :goto_2b
    if-ge v4, v5, :cond_3f

    .line 154
    invoke-static {v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget v10, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v2, v10, :cond_3f

    .line 155
    invoke-static {v3, v9, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v9, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v9, :cond_3e

    if-nez v9, :cond_3d

    .line 156
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    :cond_3d
    new-instance v10, Ljava/lang/String;

    .line 157
    sget-object v12, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v10, v3, v4, v9, v12}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 158
    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2a

    .line 159
    :cond_3e
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 160
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 161
    throw v0

    :cond_3f
    move v7, v4

    :goto_2c
    move-object/from16 v31, v15

    :goto_2d
    move v15, v2

    move-object v2, v3

    :goto_2e
    move v3, v11

    goto/16 :goto_4c

    .line 162
    :cond_40
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 163
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 164
    throw v0

    .line 165
    :cond_41
    invoke-static {v3, v11, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget v10, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v10, :cond_48

    if-nez v10, :cond_42

    .line 166
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_42
    add-int v12, v9, v10

    .line 167
    invoke-static {v3, v9, v12}, Lcom/google/android/gms/internal/play_billing/o2;->b([BII)Z

    move-result v18

    if-eqz v18, :cond_47

    .line 168
    new-instance v8, Ljava/lang/String;

    move/from16 p3, v12

    .line 169
    sget-object v12, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v8, v3, v9, v10, v12}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 170
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2f
    move/from16 v9, p3

    :goto_30
    if-ge v9, v5, :cond_46

    .line 171
    invoke-static {v3, v9, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v8

    iget v10, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v2, v10, :cond_46

    .line 172
    invoke-static {v3, v8, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget v8, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v8, :cond_45

    if-nez v8, :cond_43

    .line 173
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_43
    add-int v10, v9, v8

    .line 174
    invoke-static {v3, v9, v10}, Lcom/google/android/gms/internal/play_billing/o2;->b([BII)Z

    move-result v12

    if-eqz v12, :cond_44

    .line 175
    new-instance v12, Ljava/lang/String;

    move/from16 p3, v10

    .line 176
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v12, v3, v9, v8, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 177
    invoke-interface {v0, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    .line 178
    :cond_44
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 179
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 180
    throw v0

    .line 181
    :cond_45
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 182
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 183
    throw v0

    :cond_46
    move v7, v9

    goto :goto_2c

    .line 184
    :cond_47
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 185
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 186
    throw v0

    .line 187
    :cond_48
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 188
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 189
    throw v0

    :cond_49
    move-object/from16 v31, v15

    :cond_4a
    move v15, v2

    move-object v2, v3

    move v3, v11

    goto/16 :goto_4b

    :pswitch_13
    move-object/from16 v3, p2

    move-object/from16 v1, p6

    move-object v0, v10

    move/from16 v2, v25

    move/from16 v11, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_51

    .line 190
    move-object v10, v0

    check-cast v10, Lcom/google/android/gms/internal/play_billing/P0;

    .line 191
    invoke-static {v3, v11, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_50

    .line 192
    array-length v6, v3

    sub-int/2addr v6, v0

    if-gt v4, v6, :cond_4f

    add-int/2addr v4, v0

    :goto_31
    if-ge v0, v4, :cond_4c

    .line 193
    invoke-static {v3, v0, v1}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    cmp-long v6, v6, v28

    if-eqz v6, :cond_4b

    const/4 v6, 0x1

    goto :goto_32

    :cond_4b
    move/from16 v6, v22

    .line 194
    :goto_32
    invoke-virtual {v10, v6}, Lcom/google/android/gms/internal/play_billing/P0;->d(Z)V

    goto :goto_31

    :cond_4c
    if-ne v0, v4, :cond_4e

    :cond_4d
    move v7, v0

    goto/16 :goto_2c

    .line 195
    :cond_4e
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 196
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 197
    throw v0

    .line 198
    :cond_4f
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 199
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 200
    throw v0

    .line 201
    :cond_50
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 202
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 203
    throw v0

    :cond_51
    if-nez v9, :cond_49

    .line 204
    move-object v10, v0

    check-cast v10, Lcom/google/android/gms/internal/play_billing/P0;

    .line 205
    invoke-static {v3, v11, v1}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    cmp-long v4, v6, v28

    if-eqz v4, :cond_52

    const/4 v4, 0x1

    goto :goto_33

    :cond_52
    move/from16 v4, v22

    .line 206
    :goto_33
    invoke-virtual {v10, v4}, Lcom/google/android/gms/internal/play_billing/P0;->d(Z)V

    :goto_34
    if-ge v0, v5, :cond_4d

    .line 207
    invoke-static {v3, v0, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v2, v6, :cond_4d

    .line 208
    invoke-static {v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    cmp-long v4, v6, v28

    if-eqz v4, :cond_53

    const/4 v4, 0x1

    goto :goto_35

    :cond_53
    move/from16 v4, v22

    .line 209
    :goto_35
    invoke-virtual {v10, v4}, Lcom/google/android/gms/internal/play_billing/P0;->d(Z)V

    goto :goto_34

    :pswitch_14
    move-object/from16 v3, p2

    move-object/from16 v1, p6

    move-object v0, v10

    move/from16 v2, v25

    move/from16 v11, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_5b

    .line 210
    move-object v10, v0

    check-cast v10, Lcom/google/android/gms/internal/play_billing/q1;

    .line 211
    invoke-static {v3, v11, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_5a

    .line 212
    array-length v6, v3

    sub-int/2addr v6, v0

    if-gt v4, v6, :cond_59

    add-int v6, v0, v4

    .line 213
    iget v7, v10, Lcom/google/android/gms/internal/play_billing/q1;->c:I

    const/4 v8, 0x2

    shr-int/2addr v4, v8

    add-int/2addr v7, v4

    .line 214
    iget-object v4, v10, Lcom/google/android/gms/internal/play_billing/q1;->b:[I

    array-length v4, v4

    if-gt v7, v4, :cond_54

    move/from16 p3, v0

    move-object/from16 v31, v15

    goto :goto_37

    :cond_54
    if-eqz v4, :cond_56

    :goto_36
    if-ge v4, v7, :cond_55

    move/from16 p3, v0

    move-object/from16 v31, v15

    const/4 v0, 0x3

    const/16 v9, 0xa

    const/4 v15, 0x1

    .line 215
    invoke-static {v4, v0, v8, v15, v9}, LJ3/k;->a(IIIII)I

    move-result v4

    move/from16 v0, p3

    move-object/from16 v15, v31

    const/4 v8, 0x2

    goto :goto_36

    :cond_55
    move/from16 p3, v0

    move-object/from16 v31, v15

    .line 216
    iget-object v0, v10, Lcom/google/android/gms/internal/play_billing/q1;->b:[I

    .line 217
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/q1;->b:[I

    goto :goto_37

    :cond_56
    move/from16 p3, v0

    move-object/from16 v31, v15

    const/16 v9, 0xa

    .line 218
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [I

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/q1;->b:[I

    :goto_37
    move/from16 v0, p3

    :goto_38
    if-ge v0, v6, :cond_57

    .line 219
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v4

    invoke-virtual {v10, v4}, Lcom/google/android/gms/internal/play_billing/q1;->f(I)V

    add-int/lit8 v0, v0, 0x4

    goto :goto_38

    :cond_57
    if-ne v0, v6, :cond_58

    :goto_39
    move v7, v0

    goto/16 :goto_2d

    .line 220
    :cond_58
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 221
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 222
    throw v0

    .line 223
    :cond_59
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 224
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 225
    throw v0

    .line 226
    :cond_5a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 227
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 228
    throw v0

    :cond_5b
    move-object/from16 v31, v15

    const/4 v4, 0x5

    if-ne v9, v4, :cond_4a

    add-int/lit8 v4, v11, 0x4

    .line 229
    move-object v10, v0

    check-cast v10, Lcom/google/android/gms/internal/play_billing/q1;

    .line 230
    invoke-static {v11, v3}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v0

    invoke-virtual {v10, v0}, Lcom/google/android/gms/internal/play_billing/q1;->f(I)V

    :goto_3a
    if-ge v4, v5, :cond_5c

    .line 231
    invoke-static {v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v2, v6, :cond_5c

    .line 232
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v4

    invoke-virtual {v10, v4}, Lcom/google/android/gms/internal/play_billing/q1;->f(I)V

    add-int/lit8 v4, v0, 0x4

    goto :goto_3a

    :cond_5c
    move v15, v2

    move-object v2, v3

    move v7, v4

    goto/16 :goto_2e

    :pswitch_15
    move-object/from16 v3, p2

    move-object/from16 v1, p6

    move-object v0, v10

    move-object/from16 v31, v15

    move/from16 v2, v25

    move/from16 v11, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_64

    .line 233
    move-object v10, v0

    check-cast v10, Lcom/google/android/gms/internal/play_billing/G1;

    .line 234
    invoke-static {v3, v11, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_63

    .line 235
    array-length v6, v3

    sub-int/2addr v6, v0

    if-gt v4, v6, :cond_62

    add-int v6, v0, v4

    .line 236
    iget v7, v10, Lcom/google/android/gms/internal/play_billing/G1;->c:I

    const/4 v8, 0x3

    shr-int/2addr v4, v8

    add-int/2addr v7, v4

    .line 237
    iget-object v4, v10, Lcom/google/android/gms/internal/play_billing/G1;->b:[J

    array-length v4, v4

    if-gt v7, v4, :cond_5d

    move/from16 p3, v0

    goto :goto_3c

    :cond_5d
    if-eqz v4, :cond_5f

    :goto_3b
    if-ge v4, v7, :cond_5e

    move/from16 p3, v0

    const/4 v0, 0x2

    const/16 v9, 0xa

    const/4 v15, 0x1

    .line 238
    invoke-static {v4, v8, v0, v15, v9}, LJ3/k;->a(IIIII)I

    move-result v4

    move/from16 v0, p3

    const/4 v8, 0x3

    goto :goto_3b

    :cond_5e
    move/from16 p3, v0

    .line 239
    iget-object v0, v10, Lcom/google/android/gms/internal/play_billing/G1;->b:[J

    .line 240
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v0

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/G1;->b:[J

    goto :goto_3c

    :cond_5f
    move/from16 p3, v0

    const/16 v9, 0xa

    .line 241
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [J

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/G1;->b:[J

    :goto_3c
    move/from16 v0, p3

    :goto_3d
    if-ge v0, v6, :cond_60

    .line 242
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v7

    invoke-virtual {v10, v7, v8}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    add-int/lit8 v0, v0, 0x8

    goto :goto_3d

    :cond_60
    if-ne v0, v6, :cond_61

    goto/16 :goto_39

    .line 243
    :cond_61
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 244
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 245
    throw v0

    .line 246
    :cond_62
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 247
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 248
    throw v0

    .line 249
    :cond_63
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 250
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 251
    throw v0

    :cond_64
    const/4 v15, 0x1

    if-ne v9, v15, :cond_4a

    add-int/lit8 v4, v11, 0x8

    .line 252
    move-object v10, v0

    check-cast v10, Lcom/google/android/gms/internal/play_billing/G1;

    .line 253
    invoke-static {v11, v3}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v6

    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    :goto_3e
    if-ge v4, v5, :cond_5c

    .line 254
    invoke-static {v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v2, v6, :cond_5c

    .line 255
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v6

    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    add-int/lit8 v4, v0, 0x8

    goto :goto_3e

    :pswitch_16
    move-object/from16 v3, p2

    move-object/from16 v1, p6

    move-object v0, v10

    move-object/from16 v31, v15

    move/from16 v2, v25

    move/from16 v11, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_65

    .line 256
    invoke-static {v3, v11, v0, v1}, Lcom/google/android/gms/internal/play_billing/O0;->d([BILcom/google/android/gms/internal/play_billing/u1;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    goto/16 :goto_39

    :cond_65
    if-nez v9, :cond_4a

    move-object v6, v1

    move v1, v2

    move-object v2, v3

    move v4, v5

    move v3, v11

    move-object v5, v0

    .line 257
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O0;->i(I[BIILcom/google/android/gms/internal/play_billing/u1;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    move v15, v1

    move v5, v4

    move-object v1, v6

    :cond_66
    :goto_3f
    move v7, v0

    goto/16 :goto_4c

    :pswitch_17
    move-object/from16 v2, p2

    move-object/from16 v1, p6

    move-object v6, v10

    move-object/from16 v31, v15

    move/from16 v15, v25

    move/from16 v3, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_6b

    .line 258
    move-object v10, v6

    check-cast v10, Lcom/google/android/gms/internal/play_billing/G1;

    .line 259
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_6a

    .line 260
    array-length v6, v2

    sub-int/2addr v6, v0

    if-gt v4, v6, :cond_69

    add-int/2addr v4, v0

    :goto_40
    if-ge v0, v4, :cond_67

    .line 261
    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 262
    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    goto :goto_40

    :cond_67
    if-ne v0, v4, :cond_68

    :goto_41
    goto :goto_3f

    .line 263
    :cond_68
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 264
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 265
    throw v0

    .line 266
    :cond_69
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 267
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 268
    throw v0

    .line 269
    :cond_6a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 270
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 271
    throw v0

    :cond_6b
    if-nez v9, :cond_7d

    .line 272
    move-object v10, v6

    check-cast v10, Lcom/google/android/gms/internal/play_billing/G1;

    .line 273
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 274
    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    :goto_42
    if-ge v0, v5, :cond_66

    .line 275
    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v15, v6, :cond_66

    .line 276
    invoke-static {v2, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget-wide v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 277
    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/G1;->e(J)V

    goto :goto_42

    :pswitch_18
    move-object/from16 v2, p2

    move-object/from16 v1, p6

    move-object v6, v10

    move-object/from16 v31, v15

    move/from16 v15, v25

    move/from16 v3, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_73

    .line 278
    move-object v10, v6

    check-cast v10, Lcom/google/android/gms/internal/play_billing/j1;

    .line 279
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_72

    .line 280
    array-length v6, v2

    sub-int/2addr v6, v0

    if-gt v4, v6, :cond_71

    add-int v6, v0, v4

    .line 281
    iget v7, v10, Lcom/google/android/gms/internal/play_billing/j1;->c:I

    const/4 v8, 0x2

    shr-int/2addr v4, v8

    add-int/2addr v7, v4

    .line 282
    iget-object v4, v10, Lcom/google/android/gms/internal/play_billing/j1;->b:[F

    array-length v4, v4

    if-gt v7, v4, :cond_6c

    move/from16 p3, v0

    goto :goto_44

    :cond_6c
    if-eqz v4, :cond_6e

    :goto_43
    if-ge v4, v7, :cond_6d

    move/from16 p3, v0

    const/4 v0, 0x1

    const/16 v9, 0xa

    const/4 v11, 0x3

    .line 283
    invoke-static {v4, v11, v8, v0, v9}, LJ3/k;->a(IIIII)I

    move-result v4

    move/from16 v0, p3

    const/4 v8, 0x2

    goto :goto_43

    :cond_6d
    move/from16 p3, v0

    .line 284
    iget-object v0, v10, Lcom/google/android/gms/internal/play_billing/j1;->b:[F

    .line 285
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([FI)[F

    move-result-object v0

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/j1;->b:[F

    goto :goto_44

    :cond_6e
    move/from16 p3, v0

    const/16 v9, 0xa

    .line 286
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [F

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/j1;->b:[F

    :goto_44
    move/from16 v0, p3

    :goto_45
    if-ge v0, v6, :cond_6f

    .line 287
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 288
    invoke-virtual {v10, v4}, Lcom/google/android/gms/internal/play_billing/j1;->d(F)V

    add-int/lit8 v0, v0, 0x4

    goto :goto_45

    :cond_6f
    if-ne v0, v6, :cond_70

    goto/16 :goto_41

    .line 289
    :cond_70
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 290
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 291
    throw v0

    .line 292
    :cond_71
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 293
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 294
    throw v0

    .line 295
    :cond_72
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 296
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 297
    throw v0

    :cond_73
    const/4 v4, 0x5

    if-ne v9, v4, :cond_7d

    add-int/lit8 v4, v3, 0x4

    .line 298
    move-object v10, v6

    check-cast v10, Lcom/google/android/gms/internal/play_billing/j1;

    .line 299
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    .line 300
    invoke-virtual {v10, v0}, Lcom/google/android/gms/internal/play_billing/j1;->d(F)V

    :goto_46
    if-ge v4, v5, :cond_74

    .line 301
    invoke-static {v2, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v15, v6, :cond_74

    .line 302
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 303
    invoke-virtual {v10, v4}, Lcom/google/android/gms/internal/play_billing/j1;->d(F)V

    add-int/lit8 v4, v0, 0x4

    goto :goto_46

    :cond_74
    move v7, v4

    goto/16 :goto_4c

    :pswitch_19
    move-object/from16 v2, p2

    move-object/from16 v1, p6

    move-object v6, v10

    move-object/from16 v31, v15

    move/from16 v15, v25

    move/from16 v3, v26

    const/4 v10, 0x2

    move-object/from16 v25, p3

    move-object/from16 v26, v5

    move/from16 v5, p4

    if-ne v9, v10, :cond_7c

    .line 304
    move-object v10, v6

    check-cast v10, Lcom/google/android/gms/internal/play_billing/Z0;

    .line 305
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_7b

    .line 306
    array-length v6, v2

    sub-int/2addr v6, v0

    if-gt v4, v6, :cond_7a

    add-int v6, v0, v4

    .line 307
    iget v7, v10, Lcom/google/android/gms/internal/play_billing/Z0;->c:I

    const/4 v11, 0x3

    shr-int/2addr v4, v11

    add-int/2addr v7, v4

    .line 308
    iget-object v4, v10, Lcom/google/android/gms/internal/play_billing/Z0;->b:[D

    array-length v4, v4

    if-gt v7, v4, :cond_75

    move/from16 p3, v0

    goto :goto_48

    :cond_75
    if-eqz v4, :cond_77

    :goto_47
    if-ge v4, v7, :cond_76

    move/from16 p3, v0

    const/4 v0, 0x2

    const/4 v8, 0x1

    const/16 v9, 0xa

    .line 309
    invoke-static {v4, v11, v0, v8, v9}, LJ3/k;->a(IIIII)I

    move-result v4

    move/from16 v0, p3

    const/4 v11, 0x3

    goto :goto_47

    :cond_76
    move/from16 p3, v0

    .line 310
    iget-object v0, v10, Lcom/google/android/gms/internal/play_billing/Z0;->b:[D

    .line 311
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([DI)[D

    move-result-object v0

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/Z0;->b:[D

    goto :goto_48

    :cond_77
    move/from16 p3, v0

    const/16 v9, 0xa

    .line 312
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [D

    iput-object v0, v10, Lcom/google/android/gms/internal/play_billing/Z0;->b:[D

    :goto_48
    move/from16 v0, p3

    :goto_49
    if-ge v0, v6, :cond_78

    .line 313
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v7

    .line 314
    invoke-virtual {v10, v7, v8}, Lcom/google/android/gms/internal/play_billing/Z0;->d(D)V

    add-int/lit8 v0, v0, 0x8

    goto :goto_49

    :cond_78
    if-ne v0, v6, :cond_79

    goto/16 :goto_41

    .line 315
    :cond_79
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 316
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 317
    throw v0

    .line 318
    :cond_7a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 319
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 320
    throw v0

    .line 321
    :cond_7b
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 322
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 323
    throw v0

    :cond_7c
    const/4 v0, 0x1

    if-ne v9, v0, :cond_7d

    add-int/lit8 v4, v3, 0x8

    .line 324
    move-object v10, v6

    check-cast v10, Lcom/google/android/gms/internal/play_billing/Z0;

    .line 325
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 326
    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/Z0;->d(D)V

    :goto_4a
    if-ge v4, v5, :cond_74

    .line 327
    invoke-static {v2, v4, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v0

    iget v6, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ne v15, v6, :cond_74

    .line 328
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 329
    invoke-virtual {v10, v6, v7}, Lcom/google/android/gms/internal/play_billing/Z0;->d(D)V

    add-int/lit8 v4, v0, 0x8

    goto :goto_4a

    :cond_7d
    :goto_4b
    move v7, v3

    :goto_4c
    if-eq v7, v3, :cond_7e

    move-object/from16 v0, p0

    move-object v6, v1

    move-object v3, v2

    move v8, v13

    move v9, v14

    move/from16 v18, v15

    move/from16 v11, v24

    move-object/from16 v1, v26

    move/from16 v12, v30

    const/16 v16, 0x1

    const/16 v17, 0x2

    const/16 v19, 0x3

    move-object/from16 v2, p1

    goto/16 :goto_1

    :cond_7e
    move-object/from16 v0, p1

    move/from16 v10, p5

    move-object v5, v1

    move-object v1, v2

    move v3, v7

    move v9, v14

    move v7, v15

    move/from16 v11, v24

    move-object/from16 v15, v26

    :goto_4d
    move/from16 v12, v30

    goto/16 :goto_61

    :cond_7f
    move-object/from16 v2, p2

    move-object v7, v1

    move-object/from16 v31, v15

    move/from16 v18, v25

    move/from16 v0, v26

    move-object/from16 v25, p3

    move-object/from16 v1, p6

    move/from16 p3, v3

    move-object v15, v5

    move/from16 v5, p4

    const/16 v3, 0x32

    if-ne v8, v3, :cond_8b

    const/4 v3, 0x2

    if-ne v9, v3, :cond_8a

    const/16 v19, 0x3

    .line 330
    div-int/lit8 v4, v14, 0x3

    add-int/2addr v4, v4

    aget-object v3, v25, v4

    .line 331
    invoke-virtual {v15, v7, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    .line 332
    move-object v8, v4

    check-cast v8, Lcom/google/android/gms/internal/play_billing/I1;

    .line 333
    iget-boolean v8, v8, Lcom/google/android/gms/internal/play_billing/I1;->a:Z

    if-nez v8, :cond_80

    .line 334
    sget-object v8, Lcom/google/android/gms/internal/play_billing/I1;->b:Lcom/google/android/gms/internal/play_billing/I1;

    .line 335
    invoke-virtual {v8}, Lcom/google/android/gms/internal/play_billing/I1;->a()Lcom/google/android/gms/internal/play_billing/I1;

    move-result-object v8

    .line 336
    invoke-static {v8, v4}, Lcom/google/android/gms/internal/play_billing/J1;->a(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/I1;

    .line 337
    invoke-virtual {v15, v7, v10, v11, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v4, v8

    .line 338
    :cond_80
    check-cast v3, Lcom/google/android/gms/internal/play_billing/H1;

    .line 339
    iget-object v8, v3, Lcom/google/android/gms/internal/play_billing/H1;->a:LAd/c;

    .line 340
    move-object v9, v4

    check-cast v9, Lcom/google/android/gms/internal/play_billing/I1;

    .line 341
    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v3

    iget v4, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-ltz v4, :cond_89

    sub-int v10, v5, v3

    if-gt v4, v10, :cond_89

    add-int v10, v3, v4

    .line 342
    iget-object v4, v8, LAd/c;->d:Ljava/lang/Object;

    move-object v11, v4

    check-cast v11, Lcom/google/android/gms/internal/play_billing/q2;

    move-object v12, v6

    move-object v4, v11

    :goto_4e
    if-ge v3, v10, :cond_86

    const/16 v16, 0x1

    add-int/lit8 v6, v3, 0x1

    .line 343
    aget-byte v3, v2, v3

    if-gez v3, :cond_81

    .line 344
    invoke-static {v3, v2, v6, v1}, Lcom/google/android/gms/internal/play_billing/O0;->h(I[BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v6

    iget v3, v1, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    :cond_81
    const/16 v19, 0x3

    ushr-int/lit8 v1, v3, 0x3

    and-int/lit8 v2, v3, 0x7

    move-object/from16 p3, v4

    move/from16 v4, v16

    if-eq v1, v4, :cond_84

    const/4 v4, 0x2

    if-eq v1, v4, :cond_82

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    :goto_4f
    move-object/from16 v4, p6

    goto/16 :goto_50

    .line 345
    :cond_82
    iget-object v1, v8, LAd/c;->c:Ljava/lang/Object;

    move-object v4, v1

    check-cast v4, Lcom/google/android/gms/internal/play_billing/r2;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/r2;->a()I

    move-result v1

    if-ne v2, v1, :cond_83

    .line 346
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v2, v6

    move-object/from16 v6, p6

    .line 347
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O1;->t([BIILcom/google/android/gms/internal/play_billing/r2;Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    iget-object v4, v6, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    move/from16 v5, p4

    move v3, v2

    move-object v1, v6

    move-object/from16 v2, p2

    goto :goto_4e

    :cond_83
    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v5, p4

    goto :goto_4f

    :cond_84
    move v1, v6

    move-object/from16 v6, p6

    .line 348
    iget-object v4, v8, LAd/c;->b:Ljava/lang/Object;

    check-cast v4, Lcom/google/android/gms/internal/play_billing/r2;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/r2;->a()I

    move-result v5

    if-ne v2, v5, :cond_85

    const/4 v5, 0x0

    move-object/from16 v12, p3

    move/from16 v3, p4

    move v2, v1

    move-object/from16 v1, p2

    .line 349
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O1;->t([BIILcom/google/android/gms/internal/play_billing/r2;Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    move v5, v3

    move-object v4, v6

    iget-object v3, v4, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    move/from16 v36, v2

    move-object v2, v1

    move-object v1, v4

    move-object v4, v12

    move-object v12, v3

    move/from16 v3, v36

    goto :goto_4e

    :cond_85
    move-object/from16 v2, p3

    move/from16 v5, p4

    move-object v4, v6

    move v6, v1

    move-object/from16 v1, p2

    .line 350
    :goto_50
    invoke-static {v3, v1, v6, v5, v4}, Lcom/google/android/gms/internal/play_billing/O0;->m(I[BIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v3

    move-object/from16 v36, v2

    move-object v2, v1

    move-object v1, v4

    move-object/from16 v4, v36

    goto/16 :goto_4e

    :cond_86
    move-object/from16 v36, v4

    move-object v4, v1

    move-object v1, v2

    move-object/from16 v2, v36

    if-ne v3, v10, :cond_88

    .line 351
    invoke-virtual {v9, v12, v2}, Lcom/google/android/gms/internal/play_billing/I1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eq v10, v0, :cond_87

    move-object/from16 v0, p0

    move-object v3, v1

    move-object v6, v4

    move-object v2, v7

    move v7, v10

    move v8, v13

    move v9, v14

    move-object v1, v15

    move/from16 v11, v24

    move/from16 v12, v30

    goto/16 :goto_14

    :cond_87
    move-object v5, v4

    move-object v0, v7

    move v3, v10

    move v9, v14

    move/from16 v7, v18

    move/from16 v11, v24

    move/from16 v12, v30

    move/from16 v10, p5

    goto/16 :goto_61

    .line 352
    :cond_88
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    move-object/from16 v12, v20

    .line 353
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 354
    throw v0

    .line 355
    :cond_89
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 356
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 357
    throw v0

    :cond_8a
    move-object v4, v1

    move-object v1, v2

    goto/16 :goto_17

    :goto_51
    move/from16 v10, p5

    move v3, v0

    move-object v5, v4

    move-object v0, v7

    move-object/from16 v20, v12

    move v9, v14

    move/from16 v7, v18

    :goto_52
    move/from16 v11, v24

    goto/16 :goto_4d

    :cond_8b
    move-object v1, v2

    move-object/from16 v12, v20

    const/16 v17, 0x2

    add-int/lit8 v2, v14, 0x2

    .line 358
    aget v2, v32, v2

    and-int v2, v2, v33

    int-to-long v2, v2

    packed-switch v8, :pswitch_data_2

    move v5, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v5

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    goto/16 :goto_5f

    :pswitch_1a
    const/4 v11, 0x3

    if-ne v9, v11, :cond_8c

    and-int/lit8 v2, v18, -0x8

    or-int/lit8 v6, v2, 0x4

    move-object/from16 v8, p0

    .line 359
    invoke-virtual {v8, v13, v14, v7}, Lcom/google/android/gms/internal/play_billing/O1;->F(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 360
    invoke-virtual {v8, v14}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v2

    move-object/from16 v3, p2

    move v4, v0

    move-object v0, v7

    move-object/from16 v7, p6

    .line 361
    invoke-static/range {v1 .. v7}, Lcom/google/android/gms/internal/play_billing/O0;->k(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    move-object v6, v3

    move-object v3, v1

    move-object v1, v6

    move-object v6, v7

    .line 362
    invoke-virtual {v8, v13, v14, v0, v3}, Lcom/google/android/gms/internal/play_billing/O1;->n(IILjava/lang/Object;Ljava/lang/Object;)V

    move-object v5, v6

    move-object/from16 v20, v12

    move/from16 v7, v18

    :goto_53
    move/from16 v18, v14

    move v14, v4

    move v4, v2

    goto/16 :goto_60

    :cond_8c
    move-object/from16 v8, p0

    move v4, v0

    move-object v0, v7

    move-object/from16 v5, p6

    :goto_54
    move-object/from16 v20, v12

    move/from16 v7, v18

    :goto_55
    move/from16 v18, v14

    move v14, v4

    goto/16 :goto_5f

    :pswitch_1b
    move-object/from16 v8, p0

    move-object/from16 v6, p6

    move v4, v0

    move-object v0, v7

    if-nez v9, :cond_8d

    .line 363
    invoke-static {v1, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v5

    iget-wide v7, v6, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 364
    invoke-static {v7, v8}, Lcom/google/android/gms/internal/play_billing/V0;->b(J)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v15, v0, v10, v11, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 365
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_56
    move-object/from16 v20, v12

    move/from16 v7, v18

    :goto_57
    move/from16 v18, v14

    move v14, v4

    move v4, v5

    move-object v5, v6

    goto/16 :goto_60

    :cond_8d
    :goto_58
    move-object v5, v6

    goto :goto_54

    :pswitch_1c
    move-object/from16 v6, p6

    move v4, v0

    move-object v0, v7

    if-nez v9, :cond_8d

    .line 366
    invoke-static {v1, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v5

    iget v7, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 367
    invoke-static {v7}, Lcom/google/android/gms/internal/play_billing/V0;->a(I)I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v15, v0, v10, v11, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 368
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_56

    :pswitch_1d
    move-object/from16 v6, p6

    move v4, v0

    move-object v0, v7

    if-nez v9, :cond_90

    .line 369
    invoke-static {v1, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v5

    iget v7, v6, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    move-object/from16 v8, p0

    .line 370
    invoke-virtual {v8, v14}, Lcom/google/android/gms/internal/play_billing/O1;->C(I)Lcom/google/android/gms/internal/play_billing/s1;

    move-result-object v9

    if-eqz v9, :cond_8e

    invoke-interface {v9, v7}, Lcom/google/android/gms/internal/play_billing/s1;->l(I)Z

    move-result v9

    if-eqz v9, :cond_8f

    :cond_8e
    move/from16 v9, v18

    goto :goto_59

    .line 371
    :cond_8f
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/O1;->v(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v2

    int-to-long v9, v7

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    move/from16 v9, v18

    invoke-virtual {v2, v9, v3}, Lcom/google/android/gms/internal/play_billing/f2;->c(ILjava/lang/Object;)V

    goto :goto_5a

    .line 372
    :goto_59
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v15, v0, v10, v11, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 373
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_5a
    move v7, v9

    move-object/from16 v20, v12

    goto :goto_57

    :cond_90
    move-object/from16 v8, p0

    goto :goto_58

    :pswitch_1e
    move-object/from16 v8, p0

    move-object/from16 v6, p6

    move v4, v0

    move-object v0, v7

    move/from16 v7, v18

    const/4 v5, 0x2

    if-ne v9, v5, :cond_91

    .line 374
    invoke-static {v1, v4, v6}, Lcom/google/android/gms/internal/play_billing/O0;->a([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget-object v5, v6, Lcom/google/android/gms/internal/play_billing/N0;->c:Ljava/lang/Object;

    .line 375
    invoke-virtual {v15, v0, v10, v11, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 376
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move-object v5, v6

    move-object/from16 v20, v12

    move/from16 v18, v14

    move v14, v4

    :goto_5b
    move v4, v9

    goto/16 :goto_60

    :cond_91
    move-object v5, v6

    move-object/from16 v20, v12

    goto/16 :goto_55

    :pswitch_1f
    move-object/from16 v8, p0

    move-object/from16 v6, p6

    move v4, v0

    move-object v0, v7

    move/from16 v7, v18

    const/4 v10, 0x2

    if-ne v9, v10, :cond_91

    .line 377
    invoke-virtual {v8, v13, v14, v0}, Lcom/google/android/gms/internal/play_billing/O1;->F(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 378
    invoke-virtual {v8, v14}, Lcom/google/android/gms/internal/play_billing/O1;->D(I)Lcom/google/android/gms/internal/play_billing/T1;

    move-result-object v2

    move-object/from16 v3, p2

    move/from16 v5, p4

    move/from16 v17, v10

    .line 379
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O0;->l(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/T1;[BIILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v2

    move-object v5, v3

    move-object v3, v1

    move-object v1, v5

    move-object v5, v6

    .line 380
    invoke-virtual {v8, v13, v14, v0, v3}, Lcom/google/android/gms/internal/play_billing/O1;->n(IILjava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v20, v12

    goto/16 :goto_53

    :pswitch_20
    move v5, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v5

    move-object/from16 v8, p0

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    const/4 v12, 0x2

    if-ne v9, v12, :cond_96

    .line 381
    invoke-static {v1, v14, v5}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v9

    iget v12, v5, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    if-nez v12, :cond_92

    .line 382
    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_5d

    :cond_92
    and-int v6, p3, v27

    move/from16 p3, v6

    add-int v6, v9, v12

    if-eqz p3, :cond_94

    .line 383
    invoke-static {v1, v9, v6}, Lcom/google/android/gms/internal/play_billing/o2;->b([BII)Z

    move-result v26

    if-eqz v26, :cond_93

    goto :goto_5c

    :cond_93
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 384
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 385
    throw v0

    :cond_94
    :goto_5c
    new-instance v4, Ljava/lang/String;

    move/from16 p3, v6

    .line 386
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v4, v1, v9, v12, v6}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 387
    invoke-virtual {v15, v0, v10, v11, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move/from16 v9, p3

    .line 388
    :goto_5d
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_5b

    :pswitch_21
    move v5, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v5

    move-object/from16 v8, p0

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    if-nez v9, :cond_96

    .line 389
    invoke-static {v1, v14, v5}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget-wide v8, v5, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    cmp-long v6, v8, v28

    if-eqz v6, :cond_95

    const/4 v6, 0x1

    goto :goto_5e

    :cond_95
    move/from16 v6, v22

    .line 390
    :goto_5e
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 391
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_60

    :pswitch_22
    move v4, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v4

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    const/4 v4, 0x5

    if-ne v9, v4, :cond_96

    add-int/lit8 v4, v14, 0x4

    .line 392
    invoke-static {v14, v1}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 393
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_60

    :pswitch_23
    move v4, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v4

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    const/4 v4, 0x1

    if-ne v9, v4, :cond_96

    add-int/lit8 v4, v14, 0x8

    .line 394
    invoke-static {v14, v1}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 395
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_60

    :pswitch_24
    move v5, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v5

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    if-nez v9, :cond_96

    .line 396
    invoke-static {v1, v14, v5}, Lcom/google/android/gms/internal/play_billing/O0;->g([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget v6, v5, Lcom/google/android/gms/internal/play_billing/N0;->a:I

    .line 397
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 398
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_60

    :pswitch_25
    move v5, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v5

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    if-nez v9, :cond_96

    .line 399
    invoke-static {v1, v14, v5}, Lcom/google/android/gms/internal/play_billing/O0;->j([BILcom/google/android/gms/internal/play_billing/N0;)I

    move-result v4

    iget-wide v8, v5, Lcom/google/android/gms/internal/play_billing/N0;->b:J

    .line 400
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 401
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_60

    :pswitch_26
    move v4, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v4

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    const/4 v4, 0x5

    if-ne v9, v4, :cond_96

    add-int/lit8 v4, v14, 0x4

    .line 402
    invoke-static {v14, v1}, Lcom/google/android/gms/internal/play_billing/O0;->b(I[B)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    .line 403
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 404
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_60

    :pswitch_27
    move v4, v14

    move v14, v0

    move-object v0, v7

    move/from16 v7, v18

    move/from16 v18, v4

    move-object/from16 v5, p6

    move-object/from16 v20, v12

    const/4 v4, 0x1

    if-ne v9, v4, :cond_96

    add-int/lit8 v4, v14, 0x8

    .line 405
    invoke-static {v14, v1}, Lcom/google/android/gms/internal/play_billing/O0;->n(I[B)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v8

    .line 406
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    invoke-virtual {v15, v0, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 407
    invoke-virtual {v15, v0, v2, v3, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_60

    :cond_96
    :goto_5f
    move v4, v14

    :goto_60
    if-eq v4, v14, :cond_97

    move-object v2, v0

    move-object v3, v1

    move-object v6, v5

    move v8, v13

    move-object v1, v15

    move/from16 v9, v18

    move/from16 v11, v24

    move/from16 v12, v30

    const/16 v16, 0x1

    const/16 v17, 0x2

    const/16 v19, 0x3

    move-object/from16 v0, p0

    move/from16 v5, p4

    move/from16 v18, v7

    goto/16 :goto_6

    :cond_97
    move/from16 v10, p5

    move v3, v4

    move/from16 v9, v18

    goto/16 :goto_52

    :goto_61
    if-ne v7, v10, :cond_98

    if-eqz v10, :cond_98

    move-object/from16 v8, p0

    move/from16 v5, p4

    move v1, v7

    move v7, v3

    :goto_62
    move/from16 v13, v33

    goto/16 :goto_65

    :cond_98
    move-object/from16 v8, p0

    .line 408
    iget-boolean v2, v8, Lcom/google/android/gms/internal/play_billing/O1;->f:Z

    if-eqz v2, :cond_9a

    .line 409
    sget-object v2, Lcom/google/android/gms/internal/play_billing/c1;->b:Lcom/google/android/gms/internal/play_billing/c1;

    .line 410
    sget v2, Lcom/google/android/gms/internal/play_billing/M0;->a:I

    sget-object v2, Lcom/google/android/gms/internal/play_billing/c1;->b:Lcom/google/android/gms/internal/play_billing/c1;

    iget-object v4, v5, Lcom/google/android/gms/internal/play_billing/N0;->d:Lcom/google/android/gms/internal/play_billing/c1;

    if-eq v4, v2, :cond_9a

    .line 411
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 412
    new-instance v2, Lcom/google/android/gms/internal/play_billing/b1;

    iget-object v6, v8, Lcom/google/android/gms/internal/play_billing/O1;->e:Lcom/google/android/gms/internal/play_billing/L1;

    invoke-direct {v2, v6, v13}, Lcom/google/android/gms/internal/play_billing/b1;-><init>(Ljava/lang/Object;I)V

    iget-object v4, v4, Lcom/google/android/gms/internal/play_billing/c1;->a:Ljava/util/Map;

    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/play_billing/o1;

    if-nez v2, :cond_99

    .line 413
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/O1;->v(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v5

    move/from16 v4, p4

    move-object/from16 v6, p6

    move-object v2, v1

    move v1, v7

    .line 414
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O0;->f(I[BIILcom/google/android/gms/internal/play_billing/f2;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v3

    move/from16 v5, p4

    :goto_63
    move v7, v3

    goto :goto_64

    .line 415
    :cond_99
    check-cast v0, Lcom/google/android/gms/internal/play_billing/m1;

    .line 416
    throw v23

    :cond_9a
    move v1, v7

    .line 417
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/O1;->v(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v5

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v6, p6

    .line 418
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/O0;->f(I[BIILcom/google/android/gms/internal/play_billing/f2;Lcom/google/android/gms/internal/play_billing/N0;)I

    move-result v3

    move v5, v4

    goto :goto_63

    :goto_64
    move-object/from16 v3, p2

    move-object/from16 v6, p6

    move-object v2, v0

    move/from16 v18, v1

    move-object v0, v8

    move v8, v13

    move-object v1, v15

    goto/16 :goto_14

    :cond_9b
    move/from16 v10, p5

    move-object v8, v0

    move-object v0, v2

    move-object/from16 v25, v4

    move/from16 v24, v11

    move/from16 v30, v12

    move-object/from16 v32, v13

    move-object/from16 v31, v15

    move/from16 v33, v20

    move-object v15, v1

    move-object/from16 v20, v14

    move/from16 v1, v18

    goto :goto_62

    :goto_65
    if-eq v12, v13, :cond_9c

    int-to-long v2, v12

    .line 419
    invoke-virtual {v15, v0, v2, v3, v11}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_9c
    iget v2, v8, Lcom/google/android/gms/internal/play_billing/O1;->h:I

    move-object/from16 v3, v23

    :goto_66
    iget v4, v8, Lcom/google/android/gms/internal/play_billing/O1;->i:I

    if-ge v2, v4, :cond_a3

    iget-object v4, v8, Lcom/google/android/gms/internal/play_billing/O1;->g:[I

    .line 420
    aget v4, v4, v2

    .line 421
    aget v6, v32, v4

    .line 422
    invoke-virtual {v8, v4}, Lcom/google/android/gms/internal/play_billing/O1;->A(I)I

    move-result v9

    const v33, 0xfffff

    and-int v9, v9, v33

    int-to-long v11, v9

    .line 423
    invoke-static {v11, v12, v0}, Lcom/google/android/gms/internal/play_billing/k2;->d(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_9d

    goto :goto_67

    .line 424
    :cond_9d
    invoke-virtual {v8, v4}, Lcom/google/android/gms/internal/play_billing/O1;->C(I)Lcom/google/android/gms/internal/play_billing/s1;

    move-result-object v11

    if-nez v11, :cond_9e

    :goto_67
    move/from16 v18, v2

    move-object/from16 v14, v31

    const/4 v0, 0x2

    const/16 v16, 0x1

    const/16 v19, 0x3

    goto/16 :goto_6a

    .line 425
    :cond_9e
    check-cast v9, Lcom/google/android/gms/internal/play_billing/I1;

    const/16 v19, 0x3

    .line 426
    div-int/lit8 v4, v4, 0x3

    add-int/2addr v4, v4

    aget-object v4, v25, v4

    .line 427
    check-cast v4, Lcom/google/android/gms/internal/play_billing/H1;

    .line 428
    iget-object v4, v4, Lcom/google/android/gms/internal/play_billing/H1;->a:LAd/c;

    .line 429
    invoke-virtual {v9}, Lcom/google/android/gms/internal/play_billing/I1;->entrySet()Ljava/util/Set;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_68
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_a2

    .line 430
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/util/Map$Entry;

    .line 431
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    invoke-interface {v11, v13}, Lcom/google/android/gms/internal/play_billing/s1;->l(I)Z

    move-result v13

    if-nez v13, :cond_a1

    if-nez v3, :cond_a0

    .line 432
    move-object v3, v0

    check-cast v3, Lcom/google/android/gms/internal/play_billing/p1;

    iget-object v13, v3, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    move-object/from16 v14, v31

    if-ne v13, v14, :cond_9f

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f2;->b()Lcom/google/android/gms/internal/play_billing/f2;

    move-result-object v13

    .line 433
    iput-object v13, v3, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    :cond_9f
    move-object v3, v13

    goto :goto_69

    :cond_a0
    move-object/from16 v14, v31

    .line 434
    :goto_69
    invoke-interface {v12}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v15

    .line 435
    iget-object v0, v4, LAd/c;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/internal/play_billing/r2;

    move/from16 v18, v2

    const/4 v2, 0x1

    invoke-static {v0, v2, v13}, Lcom/google/android/gms/internal/play_billing/h1;->a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I

    move-result v13

    .line 436
    iget-object v2, v4, LAd/c;->c:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/internal/play_billing/r2;

    move-object/from16 v21, v4

    const/4 v4, 0x2

    invoke-static {v2, v4, v15}, Lcom/google/android/gms/internal/play_billing/h1;->a(Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)I

    move-result v15

    add-int/2addr v15, v13

    .line 437
    sget-object v4, Lcom/google/android/gms/internal/play_billing/U0;->b:Lcom/google/android/gms/internal/play_billing/T0;

    .line 438
    new-array v4, v15, [B

    new-instance v13, Lcom/google/android/gms/internal/play_billing/W0;

    .line 439
    invoke-direct {v13, v4, v15}, Lcom/google/android/gms/internal/play_billing/W0;-><init>([BI)V

    .line 440
    :try_start_0
    invoke-interface {v12}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v15

    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v12

    move/from16 p2, v6

    const/4 v6, 0x1

    .line 441
    invoke-static {v13, v0, v6, v15}, Lcom/google/android/gms/internal/play_billing/h1;->d(Lcom/google/android/gms/internal/play_billing/W0;Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)V

    const/4 v0, 0x2

    .line 442
    invoke-static {v13, v2, v0, v12}, Lcom/google/android/gms/internal/play_billing/h1;->d(Lcom/google/android/gms/internal/play_billing/W0;Lcom/google/android/gms/internal/play_billing/r2;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 443
    invoke-virtual {v13}, Lcom/google/android/gms/internal/play_billing/W0;->a()V

    .line 444
    new-instance v2, Lcom/google/android/gms/internal/play_billing/T0;

    invoke-direct {v2, v4}, Lcom/google/android/gms/internal/play_billing/T0;-><init>([B)V

    const/16 v19, 0x3

    shl-int/lit8 v4, p2, 0x3

    or-int/2addr v4, v0

    .line 445
    invoke-virtual {v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/f2;->c(ILjava/lang/Object;)V

    .line 446
    invoke-interface {v9}, Ljava/util/Iterator;->remove()V

    move-object/from16 v0, p1

    move/from16 v6, p2

    move-object/from16 v31, v14

    move/from16 v2, v18

    move-object/from16 v4, v21

    goto/16 :goto_68

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    .line 447
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_a1
    const/16 v19, 0x3

    move-object/from16 v0, p1

    goto/16 :goto_68

    :cond_a2
    move/from16 v18, v2

    move-object/from16 v14, v31

    const/4 v0, 0x2

    const/16 v19, 0x3

    const/16 v16, 0x1

    :goto_6a
    add-int/lit8 v2, v18, 0x1

    move-object/from16 v0, p1

    move-object/from16 v31, v14

    goto/16 :goto_66

    :cond_a3
    if-eqz v3, :cond_a4

    .line 448
    move-object/from16 v0, p1

    check-cast v0, Lcom/google/android/gms/internal/play_billing/p1;

    iput-object v3, v0, Lcom/google/android/gms/internal/play_billing/p1;->zzc:Lcom/google/android/gms/internal/play_billing/f2;

    :cond_a4
    if-nez v10, :cond_a6

    if-ne v7, v5, :cond_a5

    goto :goto_6b

    :cond_a5
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    move-object/from16 v12, v20

    .line 449
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 450
    throw v0

    :cond_a6
    move-object/from16 v12, v20

    if-gt v7, v5, :cond_a7

    if-ne v1, v10, :cond_a7

    :goto_6b
    return v7

    :cond_a7
    new-instance v0, Lcom/google/android/gms/internal/play_billing/B1;

    .line 451
    invoke-direct {v0, v12}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 452
    throw v0

    .line 453
    :cond_a8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 454
    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Mutating immutable message: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_2
        :pswitch_7
        :pswitch_8
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x12
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x33
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_24
        :pswitch_1d
        :pswitch_22
        :pswitch_23
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
    .end packed-switch
.end method

.method public final y(II)I
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/O1;->a:[I

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    div-int/lit8 v0, v0, 0x3

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    add-int/2addr v0, v1

    .line 8
    :goto_0
    if-gt p2, v0, :cond_2

    .line 9
    .line 10
    add-int v2, v0, p2

    .line 11
    .line 12
    ushr-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    mul-int/lit8 v3, v2, 0x3

    .line 15
    .line 16
    aget v4, p0, v3

    .line 17
    .line 18
    if-ne p1, v4, :cond_0

    .line 19
    .line 20
    return v3

    .line 21
    :cond_0
    if-ge p1, v4, :cond_1

    .line 22
    .line 23
    add-int/lit8 v0, v2, -0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    add-int/lit8 p2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    return v1
.end method
