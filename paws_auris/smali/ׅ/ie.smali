.class public abstract Lׅ/ie;
.super Lׅ/ge;
.source "_"

# interfaces
.implements Lׅ/ci1;
.implements Lׅ/sh1;


# static fields
.field public static final A:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x4e20

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x2710

    .line 11
    .line 12
    :goto_0
    sput v0, Lׅ/ie;->A:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A()[I
    .locals 1

    .line 1
    const/16 v0, 0x1e

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f08025b
        -0x4
        0x0
        0x7f0802fd
        -0x3
        0x0
        0x7f0802fc
        -0x2
        0x0
        0x7f080302
        -0x1
        0x0
        0x7f0802fe
        0x0
        0x0
        0x7f08030a
        0x3
        0x0
        0x7f0802fb
        0x4
        0x0
        0x7f08025c
        0x1
        0x0
        0x7f08025d
        0x2
        0x0
        0x7f08025a
        0x5
        0x0
    .end array-data
.end method

.method public abstract C()I
.end method

.method public synthetic D0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public G()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public K0(Lׅ/ft0;Landroid/net/Uri;Ljava/util/ArrayList;[Ljava/lang/String;Lׅ/ng1;)Lׅ/ft0;
    .locals 9

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-static {p4}, Lׅ/n12;->X(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmp-long p4, v0, v2

    .line 12
    .line 13
    if-eqz p4, :cond_2

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v2, p0

    .line 18
    move-object v4, p1

    .line 19
    move-object v3, p2

    .line 20
    move-object v7, p3

    .line 21
    move-object v8, p5

    .line 22
    invoke-virtual/range {v2 .. v8}, Lׅ/ie;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object p1, v4, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    :goto_0
    if-nez p1, :cond_1

    .line 39
    .line 40
    const-string p1, " AND "

    .line 41
    .line 42
    invoke-virtual {v4, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-interface {p0}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v4, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string p1, "=?"

    .line 53
    .line 54
    invoke-virtual {v4, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v7, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    return-object v4

    .line 65
    :cond_2
    const/4 p1, 0x0

    .line 66
    return-object p1
.end method

.method public final N0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v5, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/ie;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final P0(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p0}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, " "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v0, " IN ("

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p3, ") AND "

    .line 33
    .line 34
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    const-string p3, ""

    .line 43
    .line 44
    :goto_1
    const-string v0, "<this>"

    .line 45
    .line 46
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    array-length v0, p4

    .line 50
    add-int/lit8 v1, v0, 0x1

    .line 51
    .line 52
    invoke-static {p4, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p4

    .line 56
    aput-object p2, p4, v0

    .line 57
    .line 58
    check-cast p4, [Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p0, p3}, Lׅ/ie;->T0(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p1, p2, p4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p3}, Lׅ/ie;->U0(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p1, p2, p4}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public abstract Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
.end method

.method public R0(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "SELECT played_at FROM "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " "

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " ORDER BY played_at LIMIT 1 OFFSET ?"

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public S0(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SELECT MIN(played_at)||\'|\'||MAX(played_at) FROM "

    .line 6
    .line 7
    const-string v2, " "

    .line 8
    .line 9
    invoke-static {v1, v0, v2, p1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public T0(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "UPDATE "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " SET shuffle_order=-ABS(MAX(-9223372036854775807, RANDOM())) WHERE "

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " played_at<=?"

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public U0(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "UPDATE "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " SET shuffle_order=ABS(MAX(-9223372036854775807, RANDOM())) WHERE "

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " played_at>?"

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public V0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ".shuffle_order"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V
    .locals 27

    .line 1
    invoke-virtual/range {p1 .. p1}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    .line 2
    .line 3
    .line 4
    move-result v8

    .line 5
    new-instance v0, Lׅ/ft0;

    .line 6
    .line 7
    const/16 v1, 0x18

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lׅ/ft0;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v6, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v7, Lׅ/ng1;

    .line 18
    .line 19
    invoke-direct {v7}, Lׅ/ng1;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    move-object/from16 v1, p0

    .line 25
    .line 26
    move-object/from16 v2, p2

    .line 27
    .line 28
    move-object v3, v0

    .line 29
    invoke-virtual/range {v1 .. v7}, Lׅ/ie;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-object v9, v7

    .line 33
    move-object v7, v1

    .line 34
    nop

    .line 35
    instance-of v1, v7, Lׅ/zh1;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    move-object v1, v7

    .line 40
    check-cast v1, Lׅ/zh1;

    .line 41
    .line 42
    invoke-interface {v1}, Lׅ/zh1;->Н()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iput-object v2, v0, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 56
    .line 57
    :cond_1
    :goto_0
    invoke-interface {v1}, Lׅ/zh1;->v()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    move v11, v1

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const/4 v11, 0x1

    .line 64
    :goto_1
    const/4 v12, 0x0

    .line 65
    new-array v1, v12, [Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    move-object v6, v1

    .line 72
    check-cast v6, [Ljava/lang/String;

    .line 73
    .line 74
    sget-object v1, Lׅ/m30;->g1:Lׅ/zu1;

    .line 75
    .line 76
    iget v1, v1, Lׅ/t50;->А:F

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    const/high16 v3, 0x3f800000    # 1.0f

    .line 80
    .line 81
    invoke-static {v1, v2, v3}, Lcom/auris/utils/Utils;->y(FFF)F

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    cmpg-float v1, v13, v3

    .line 86
    .line 87
    if-gez v1, :cond_3

    .line 88
    .line 89
    const/4 v14, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    const/4 v14, 0x0

    .line 92
    :goto_2
    const-string v15, ")"

    .line 93
    .line 94
    if-eqz v11, :cond_4

    .line 95
    .line 96
    invoke-interface {v7}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v2, "COUNT(DISTINCT "

    .line 101
    .line 102
    invoke-static {v2, v1, v15}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    goto :goto_3

    .line 107
    :cond_4
    const-string v1, "COUNT(*)"

    .line 108
    .line 109
    :goto_3
    filled-new-array {v1}, [Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const/4 v4, 0x0

    .line 114
    const/4 v5, 0x0

    .line 115
    const/4 v2, 0x0

    .line 116
    const/4 v3, 0x0

    .line 117
    invoke-virtual/range {v0 .. v5}, Lׅ/ft0;->К([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v16

    .line 121
    invoke-interface {v7}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eqz v11, :cond_5

    .line 126
    .line 127
    const-string v2, "DISTINCT "

    .line 128
    .line 129
    invoke-static {v2, v1}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    :cond_5
    filled-new-array {v1}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iget-object v3, v9, Lׅ/ng1;->В:Ljava/lang/String;

    .line 138
    .line 139
    const/4 v4, 0x0

    .line 140
    const/4 v5, 0x0

    .line 141
    const/4 v2, 0x0

    .line 142
    invoke-virtual/range {v0 .. v5}, Lׅ/ft0;->К([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    const-string v11, ""

    .line 147
    .line 148
    if-eqz v9, :cond_7

    .line 149
    .line 150
    invoke-static {v9}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_6

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_6
    invoke-interface {v7}, Lׅ/ci1;->U()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v1, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    const-string v2, "WHERE "

    .line 164
    .line 165
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string v0, " IN("

    .line 172
    .line 173
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    move-object v15, v0

    .line 187
    goto :goto_5

    .line 188
    :cond_7
    :goto_4
    move-object v15, v11

    .line 189
    :goto_5
    const-string v2, "BaseRestLibraryEntity"

    .line 190
    .line 191
    move-object v4, v6

    .line 192
    const-wide/16 v5, 0x0

    .line 193
    .line 194
    move-object/from16 v1, p1

    .line 195
    .line 196
    move-object/from16 v3, v16

    .line 197
    .line 198
    invoke-static/range {v1 .. v6}, Lׅ/qq0;->p(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 199
    .line 200
    .line 201
    move-result-wide v2

    .line 202
    const-wide/16 v5, 0x2710

    .line 203
    .line 204
    cmp-long v0, v2, v5

    .line 205
    .line 206
    if-ltz v0, :cond_8

    .line 207
    .line 208
    const/4 v5, 0x1

    .line 209
    goto :goto_6

    .line 210
    :cond_8
    const/4 v5, 0x0

    .line 211
    :goto_6
    const-string v6, "BaseRestLibraryEntity"

    .line 212
    .line 213
    if-nez v8, :cond_9

    .line 214
    .line 215
    const-string v0, "PRAGMA synchronous=0"

    .line 216
    .line 217
    invoke-static {v1, v6, v0}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    :cond_9
    if-nez v8, :cond_a

    .line 221
    .line 222
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 223
    .line 224
    .line 225
    :cond_a
    const/16 p2, 0x1

    .line 226
    .line 227
    const-string v10, "PRAGMA synchronous=1"

    .line 228
    .line 229
    if-eqz v14, :cond_b

    .line 230
    .line 231
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Lׅ/ie;->Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 232
    .line 233
    .line 234
    :cond_b
    :goto_7
    move/from16 v16, v13

    .line 235
    .line 236
    goto :goto_8

    .line 237
    :catchall_0
    move-exception v0

    .line 238
    :try_start_1
    invoke-static {v6, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 239
    .line 240
    .line 241
    goto :goto_7

    .line 242
    :catchall_1
    move-exception v0

    .line 243
    move-object v13, v6

    .line 244
    goto/16 :goto_11

    .line 245
    .line 246
    :goto_8
    const-wide/16 v12, 0x0

    .line 247
    .line 248
    move/from16 v17, v5

    .line 249
    .line 250
    const-string v5, "UPDATE "

    .line 251
    .line 252
    if-eqz v14, :cond_14

    .line 253
    .line 254
    const-wide/16 v18, 0x4

    .line 255
    .line 256
    cmp-long v0, v2, v18

    .line 257
    .line 258
    if-lez v0, :cond_14

    .line 259
    .line 260
    if-eqz v17, :cond_10

    .line 261
    .line 262
    :try_start_2
    invoke-virtual {v7, v15}, Lׅ/ie;->S0(Ljava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 266
    :try_start_3
    invoke-static {v1, v6, v0, v4}, Lׅ/l2;->K(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 270
    goto :goto_9

    .line 271
    :catchall_2
    move-exception v0

    .line 272
    :try_start_4
    invoke-static {v6, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 273
    .line 274
    .line 275
    const/4 v0, 0x0

    .line 276
    :goto_9
    if-eqz v0, :cond_f

    .line 277
    .line 278
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-nez v3, :cond_c

    .line 283
    .line 284
    goto :goto_a

    .line 285
    :cond_c
    const/16 v3, 0x7c

    .line 286
    .line 287
    const/4 v14, 0x6

    .line 288
    const/4 v2, 0x0

    .line 289
    invoke-static {v0, v3, v2, v14}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    const/4 v3, -0x1

    .line 294
    if-eq v2, v3, :cond_f

    .line 295
    .line 296
    if-eqz v2, :cond_f

    .line 297
    .line 298
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    add-int/lit8 v3, v3, -0x1

    .line 303
    .line 304
    if-ne v2, v3, :cond_d

    .line 305
    .line 306
    goto :goto_a

    .line 307
    :cond_d
    const-wide/16 v21, -0x1

    .line 308
    .line 309
    const/16 v23, 0x0

    .line 310
    .line 311
    const/16 v18, 0x0

    .line 312
    .line 313
    const/16 v19, -0x1

    .line 314
    .line 315
    const/16 v20, 0xa

    .line 316
    .line 317
    move-object/from16 v17, v0

    .line 318
    .line 319
    invoke-static/range {v17 .. v23}, Lcom/auris/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 320
    .line 321
    .line 322
    move-result-wide v24

    .line 323
    add-int/lit8 v18, v2, 0x1

    .line 324
    .line 325
    const-wide/16 v21, -0x1

    .line 326
    .line 327
    const/16 v23, 0x0

    .line 328
    .line 329
    const/16 v19, -0x1

    .line 330
    .line 331
    const/16 v20, 0xa

    .line 332
    .line 333
    invoke-static/range {v17 .. v23}, Lcom/auris/utils/ParseUtils;->Х(Ljava/lang/String;IIIJ[I)J

    .line 334
    .line 335
    .line 336
    move-result-wide v2

    .line 337
    cmp-long v0, v24, v12

    .line 338
    .line 339
    if-ltz v0, :cond_f

    .line 340
    .line 341
    cmp-long v0, v2, v12

    .line 342
    .line 343
    if-gez v0, :cond_e

    .line 344
    .line 345
    goto :goto_a

    .line 346
    :cond_e
    add-long v2, v2, v24

    .line 347
    .line 348
    long-to-float v0, v2

    .line 349
    mul-float v0, v0, v16

    .line 350
    .line 351
    float-to-long v2, v0

    .line 352
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    goto :goto_b

    .line 357
    :cond_f
    :goto_a
    const/4 v2, 0x0

    .line 358
    :goto_b
    move-object v12, v4

    .line 359
    move-object v14, v5

    .line 360
    move-object v13, v6

    .line 361
    goto :goto_c

    .line 362
    :cond_10
    long-to-float v0, v2

    .line 363
    mul-float v0, v0, v16

    .line 364
    .line 365
    float-to-double v12, v0

    .line 366
    invoke-static {v12, v13}, Ljava/lang/Double;->isNaN(D)Z

    .line 367
    .line 368
    .line 369
    move-result v0

    .line 370
    if-nez v0, :cond_13

    .line 371
    .line 372
    invoke-static {v12, v13}, Ljava/lang/Math;->round(D)J

    .line 373
    .line 374
    .line 375
    move-result-wide v12

    .line 376
    cmp-long v0, v12, v2

    .line 377
    .line 378
    if-ltz v0, :cond_11

    .line 379
    .line 380
    const-wide/16 v12, 0x1

    .line 381
    .line 382
    sub-long/2addr v2, v12

    .line 383
    const-wide/16 v12, 0x0

    .line 384
    .line 385
    invoke-static {v12, v13, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 386
    .line 387
    .line 388
    move-result-wide v2

    .line 389
    move-wide v12, v2

    .line 390
    :cond_11
    const-string v2, "BaseRestLibraryEntity"

    .line 391
    .line 392
    invoke-virtual {v7, v15}, Lׅ/ie;->R0(Ljava/lang/String;)Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    const-string v12, "<this>"

    .line 401
    .line 402
    invoke-static {v4, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    array-length v12, v4

    .line 406
    add-int/lit8 v13, v12, 0x1

    .line 407
    .line 408
    invoke-static {v4, v13}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v13

    .line 412
    aput-object v0, v13, v12

    .line 413
    .line 414
    check-cast v13, [Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 415
    .line 416
    move-object v14, v5

    .line 417
    move-object v12, v6

    .line 418
    const-wide/16 v5, 0x0

    .line 419
    .line 420
    move-object/from16 v26, v12

    .line 421
    .line 422
    move-object v12, v4

    .line 423
    move-object v4, v13

    .line 424
    move-object/from16 v13, v26

    .line 425
    .line 426
    :try_start_5
    invoke-static/range {v1 .. v6}, Lׅ/qq0;->p(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 427
    .line 428
    .line 429
    move-result-wide v2

    .line 430
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    :goto_c
    if-eqz v2, :cond_15

    .line 435
    .line 436
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    if-nez v0, :cond_12

    .line 441
    .line 442
    goto :goto_e

    .line 443
    :cond_12
    invoke-virtual {v7, v1, v2, v9, v12}, Lׅ/ie;->P0(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    :goto_d
    const-wide/16 v16, 0x0

    .line 447
    .line 448
    goto :goto_f

    .line 449
    :catchall_3
    move-exception v0

    .line 450
    goto :goto_11

    .line 451
    :cond_13
    move-object v13, v6

    .line 452
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 453
    .line 454
    const-string v2, "Cannot round NaN value."

    .line 455
    .line 456
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    throw v0

    .line 460
    :cond_14
    move-object v12, v4

    .line 461
    move-object v14, v5

    .line 462
    move-object v13, v6

    .line 463
    :cond_15
    :goto_e
    invoke-virtual {v7}, Lׅ/ie;->l()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    new-instance v2, Ljava/lang/StringBuilder;

    .line 468
    .line 469
    invoke-direct {v2, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    const-string v0, " SET shuffle_order=MAX(-9223372036854775807, RANDOM()) "

    .line 476
    .line 477
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    if-eqz v12, :cond_16

    .line 488
    .line 489
    invoke-virtual {v1, v0, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 490
    .line 491
    .line 492
    goto :goto_d

    .line 493
    :cond_16
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    goto :goto_d

    .line 497
    :goto_f
    cmp-long v0, p3, v16

    .line 498
    .line 499
    if-eqz v0, :cond_17

    .line 500
    .line 501
    invoke-virtual {v7}, Lׅ/ie;->l()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    new-instance v2, Ljava/lang/StringBuilder;

    .line 506
    .line 507
    invoke-direct {v2, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 511
    .line 512
    .line 513
    const-string v0, " SET shuffle_order=-9223372036854775808 WHERE _id=?"

    .line 514
    .line 515
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-static/range {p3 .. p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    filled-new-array {v2}, [Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-virtual {v1, v0, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    :cond_17
    if-nez v8, :cond_18

    .line 534
    .line 535
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 536
    .line 537
    .line 538
    :cond_18
    if-nez v8, :cond_19

    .line 539
    .line 540
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 541
    .line 542
    .line 543
    :cond_19
    if-nez v8, :cond_1b

    .line 544
    .line 545
    :goto_10
    invoke-static {v1, v13, v10}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    goto :goto_12

    .line 549
    :goto_11
    :try_start_6
    invoke-static {v13, v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 550
    .line 551
    .line 552
    if-nez v8, :cond_1a

    .line 553
    .line 554
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 555
    .line 556
    .line 557
    :cond_1a
    if-nez v8, :cond_1b

    .line 558
    .line 559
    goto :goto_10

    .line 560
    :cond_1b
    :goto_12
    return-void

    .line 561
    :catchall_4
    move-exception v0

    .line 562
    if-nez v8, :cond_1c

    .line 563
    .line 564
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 565
    .line 566
    .line 567
    :cond_1c
    if-nez v8, :cond_1d

    .line 568
    .line 569
    invoke-static {v1, v13, v10}, Lׅ/l2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    :cond_1d
    throw v0
.end method

.method public final W0()Z
    .locals 3

    .line 1
    sget-object v0, Lׅ/m30;->j:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/ie;->C()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    shl-int v1, v2, v1

    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public abstract X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
.end method

.method public Y(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p1, p4, p5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public abstract Y0(Landroid/database/sqlite/SQLiteDatabase;)V
.end method

.method public c()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public j(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 4

    .line 1
    invoke-static {p3}, Lׅ/n12;->Х(Landroid/net/Uri;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Lׅ/ci1;->y0()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance p3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/16 p1, 0x3d

    .line 24
    .line 25
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    if-eqz p5, :cond_0

    .line 32
    .line 33
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-lez p1, :cond_0

    .line 38
    .line 39
    const-string p1, " AND ("

    .line 40
    .line 41
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const/16 p1, 0x29

    .line 48
    .line 49
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p5

    .line 56
    :cond_1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p2, p1, p4, p5, p6}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    return p1
.end method

.method public abstract l()Ljava/lang/String;
.end method

.method public final q(Lׅ/ci1;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public t0()[Lׅ/lj1;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Lׅ/lj1;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-object p0, v0, v1

    .line 6
    .line 7
    return-object v0
.end method

.method public u([I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x4

    .line 3
    aput v1, p1, v0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x5

    .line 7
    aput v1, p1, v0

    .line 8
    .line 9
    return-void
.end method

.method public w0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ft0;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;ILׅ/uo1;)[Ljava/lang/String;
    .locals 7

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p2

    .line 3
    move-object v2, p3

    .line 4
    move-object v3, p5

    .line 5
    move-object v4, p6

    .line 6
    move-object v5, p7

    .line 7
    move-object v6, p8

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/ie;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-object p4
.end method

.method public С(Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "SELECT "

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p4, " FROM ("

    .line 16
    .line 17
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p4, ") WHERE _id=?"

    .line 24
    .line 25
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    const-string v0, "BaseRestLibraryEntity"

    .line 33
    .line 34
    invoke-static {v0, p1, p4, p2, p3}, Lׅ/l2;->К(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public Х(I)Z
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    if-eq p1, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, -0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, -0x4

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 14
    return p1
.end method
