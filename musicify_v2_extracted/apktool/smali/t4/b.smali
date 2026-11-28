.class public final Lt4/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt4/b$g;,
        Lt4/b$h;,
        Lt4/b$i;,
        Lt4/b$e;,
        Lt4/b$b;,
        Lt4/b$c;,
        Lt4/b$j;,
        Lt4/b$d;,
        Lt4/b$f;,
        Lt4/b$a;
    }
.end annotation


# static fields
.field public static final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    const-string v1, "OpusHead"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lt4/b;->a:[B

    .line 12
    .line 13
    return-void
.end method

.method public static a(LC3/K;)V
    .locals 3

    .line 1
    iget v0, p0, LC3/K;->b:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {p0, v1}, LC3/K;->O(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LC3/K;->m()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const v2, 0x68646c72    # 4.3148E24f

    .line 12
    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x4

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0, v0}, LC3/K;->N(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static b(LC3/K;IIIILjava/lang/String;ZLz3/p;Lt4/b$g;I)V
    .locals 49
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p5

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    const/4 v14, 0x2

    const/4 v15, 0x1

    const/16 v7, 0x10

    add-int/lit8 v13, v2, 0x10

    .line 1
    invoke-virtual {v0, v13}, LC3/K;->N(I)V

    const/4 v13, 0x6

    const/16 v8, 0x8

    if-eqz p6, :cond_0

    .line 2
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v19

    .line 3
    invoke-virtual {v0, v13}, LC3/K;->O(I)V

    move/from16 v10, v19

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, v8}, LC3/K;->O(I)V

    const/4 v10, 0x0

    :goto_0
    const/4 v11, 0x4

    const/16 v20, 0x15

    const/high16 v21, 0x10000000

    const/16 v12, 0x18

    const/16 v9, 0x20

    if-eqz v10, :cond_1

    if-ne v10, v15, :cond_2

    :cond_1
    move/from16 v26, v14

    goto/16 :goto_4

    :cond_2
    if-ne v10, v14, :cond_ab

    .line 5
    invoke-virtual {v0, v7}, LC3/K;->O(I)V

    .line 6
    invoke-virtual {v0}, LC3/K;->u()J

    move-result-wide v24

    invoke-static/range {v24 .. v25}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v24

    move/from16 v26, v14

    .line 7
    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->round(D)J

    move-result-wide v13

    long-to-int v10, v13

    .line 8
    invoke-virtual {v0}, LC3/K;->E()I

    move-result v13

    .line 9
    invoke-virtual {v0, v11}, LC3/K;->O(I)V

    .line 10
    invoke-virtual {v0}, LC3/K;->E()I

    move-result v14

    .line 11
    invoke-virtual {v0}, LC3/K;->E()I

    move-result v24

    and-int/lit8 v25, v24, 0x1

    if-eqz v25, :cond_3

    move/from16 v25, v15

    goto :goto_1

    :cond_3
    const/16 v25, 0x0

    :goto_1
    and-int/lit8 v24, v24, 0x2

    if-eqz v24, :cond_4

    move/from16 v24, v15

    goto :goto_2

    :cond_4
    const/16 v24, 0x0

    :goto_2
    if-nez v25, :cond_b

    if-ne v14, v8, :cond_5

    const/4 v14, 0x3

    goto :goto_3

    :cond_5
    if-ne v14, v7, :cond_7

    if-eqz v24, :cond_6

    move/from16 v14, v21

    goto :goto_3

    :cond_6
    move/from16 v14, v26

    goto :goto_3

    :cond_7
    if-ne v14, v12, :cond_9

    if-eqz v24, :cond_8

    const/high16 v14, 0x50000000

    goto :goto_3

    :cond_8
    move/from16 v14, v20

    goto :goto_3

    :cond_9
    if-ne v14, v9, :cond_c

    if-eqz v24, :cond_a

    const/high16 v14, 0x60000000

    goto :goto_3

    :cond_a
    const/16 v14, 0x16

    goto :goto_3

    :cond_b
    if-nez v24, :cond_c

    if-ne v14, v9, :cond_c

    move v14, v11

    goto :goto_3

    :cond_c
    const/4 v14, -0x1

    .line 12
    :goto_3
    invoke-virtual {v0, v8}, LC3/K;->O(I)V

    move/from16 v24, v9

    const/4 v9, 0x0

    goto :goto_5

    .line 13
    :goto_4
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v13

    const/4 v14, 0x6

    .line 14
    invoke-virtual {v0, v14}, LC3/K;->O(I)V

    .line 15
    invoke-virtual {v0}, LC3/K;->B()I

    move-result v14

    move/from16 v24, v9

    .line 16
    iget v9, v0, LC3/K;->b:I

    sub-int/2addr v9, v11

    .line 17
    invoke-virtual {v0, v9}, LC3/K;->N(I)V

    .line 18
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v9

    if-ne v10, v15, :cond_d

    .line 19
    invoke-virtual {v0, v7}, LC3/K;->O(I)V

    :cond_d
    move v10, v14

    const/4 v14, -0x1

    :goto_5
    const v12, 0x73617762

    move/from16 v27, v8

    const v8, 0x73616d72

    const v11, 0x69616d66

    if-ne v1, v11, :cond_e

    move/from16 v28, v15

    const/4 v10, -0x1

    const/4 v13, -0x1

    goto :goto_7

    :cond_e
    if-ne v1, v8, :cond_f

    const/16 v10, 0x1f40

    :goto_6
    move v13, v15

    move/from16 v28, v13

    goto :goto_7

    :cond_f
    if-ne v1, v12, :cond_10

    const/16 v10, 0x3e80

    goto :goto_6

    :cond_10
    move/from16 v28, v15

    .line 20
    :goto_7
    iget v15, v0, LC3/K;->b:I

    const v11, 0x656e6361

    if-ne v1, v11, :cond_16

    .line 21
    invoke-static {v0, v2, v3}, Lt4/b;->h(LC3/K;II)Landroid/util/Pair;

    move-result-object v11

    if-eqz v11, :cond_15

    .line 22
    iget-object v1, v11, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v5, :cond_11

    const/4 v12, 0x0

    goto :goto_8

    .line 23
    :cond_11
    iget-object v12, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v12, Lt4/m;

    iget-object v12, v12, Lt4/m;->b:Ljava/lang/String;

    invoke-virtual {v5, v12}, Lz3/p;->a(Ljava/lang/String;)Lz3/p;

    move-result-object v5

    move-object v12, v5

    :goto_8
    if-eqz v12, :cond_14

    const/4 v5, 0x0

    .line 24
    :goto_9
    iget v8, v12, Lz3/p;->d:I

    if-ge v5, v8, :cond_14

    .line 25
    iget-object v8, v12, Lz3/p;->a:[Lz3/p$b;

    aget-object v8, v8, v5

    .line 26
    sget-object v7, Lz3/k;->e:Ljava/util/UUID;

    move/from16 p1, v1

    iget-object v1, v8, Lz3/p$b;->b:Ljava/util/UUID;

    invoke-virtual {v7, v1}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v1

    .line 27
    iget-object v7, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v7, Lt4/m;

    move/from16 p7, v1

    iget-boolean v1, v7, Lt4/m;->a:Z

    .line 28
    iget-object v8, v8, Lz3/p$b;->e:[B

    if-eqz v8, :cond_12

    move/from16 v32, v28

    goto :goto_a

    :cond_12
    const/16 v32, 0x0

    .line 29
    :goto_a
    iget-object v7, v7, Lt4/m;->c:LZ3/M$a;

    iget-object v7, v7, LZ3/M$a;->b:[B

    move/from16 v33, v1

    const/16 v1, 0x10

    new-array v2, v1, [B

    invoke-static {v7, v2}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v2

    if-eqz p7, :cond_13

    if-eqz v33, :cond_13

    if-eqz v32, :cond_13

    if-eqz v2, :cond_13

    .line 30
    invoke-static {v8}, Lt4/i;->b([B)[B

    move-result-object v2

    .line 31
    iget-object v7, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v7, Lt4/m;

    iget-object v7, v7, Lt4/m;->c:LZ3/M$a;

    iget-object v7, v7, LZ3/M$a;->b:[B

    const/4 v8, 0x0

    invoke-static {v2, v8, v7, v8, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_13
    add-int/lit8 v5, v5, 0x1

    move/from16 v1, p1

    move/from16 v2, p2

    const/16 v7, 0x10

    goto :goto_9

    :cond_14
    move/from16 p1, v1

    .line 32
    iget-object v1, v6, Lt4/b$g;->a:[Lt4/m;

    iget-object v2, v11, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Lt4/m;

    aput-object v2, v1, p9

    move/from16 v1, p1

    goto :goto_b

    :cond_15
    move-object v12, v5

    .line 33
    :goto_b
    invoke-virtual {v0, v15}, LC3/K;->N(I)V

    goto :goto_c

    :cond_16
    move-object v12, v5

    .line 34
    :goto_c
    const-string v5, "audio/mhm1"

    const-string v7, "audio/ac4"

    const-string v8, "audio/eac3"

    const-string v11, "audio/ac3"

    const v2, 0x61632d33

    const-string v32, "audio/raw"

    if-ne v1, v2, :cond_17

    move-object v2, v11

    :goto_d
    move/from16 v21, v14

    goto/16 :goto_12

    :cond_17
    const v2, 0x65632d33

    if-ne v1, v2, :cond_18

    move-object v2, v8

    goto :goto_d

    :cond_18
    const v2, 0x61632d34

    if-ne v1, v2, :cond_19

    move-object v2, v7

    goto :goto_d

    :cond_19
    const v2, 0x64747363

    if-ne v1, v2, :cond_1a

    .line 35
    const-string v2, "audio/vnd.dts"

    goto :goto_d

    :cond_1a
    const v2, 0x64747368

    if-eq v1, v2, :cond_2f

    const v2, 0x6474736c

    if-ne v1, v2, :cond_1b

    goto/16 :goto_11

    :cond_1b
    const v2, 0x64747365

    if-ne v1, v2, :cond_1c

    .line 36
    const-string v2, "audio/vnd.dts.hd;profile=lbr"

    goto :goto_d

    :cond_1c
    const v2, 0x64747378

    if-ne v1, v2, :cond_1d

    .line 37
    const-string v2, "audio/vnd.dts.uhd;profile=p2"

    goto :goto_d

    :cond_1d
    const v2, 0x73616d72

    if-ne v1, v2, :cond_1e

    .line 38
    const-string v2, "audio/3gpp"

    goto :goto_d

    :cond_1e
    const v2, 0x73617762

    if-ne v1, v2, :cond_1f

    .line 39
    const-string v2, "audio/amr-wb"

    goto :goto_d

    :cond_1f
    const v2, 0x736f7774

    if-ne v1, v2, :cond_20

    :goto_e
    move/from16 v21, v26

    :goto_f
    move-object/from16 v2, v32

    goto/16 :goto_12

    :cond_20
    const v2, 0x74776f73

    if-ne v1, v2, :cond_21

    goto :goto_f

    :cond_21
    const v2, 0x6c70636d

    if-ne v1, v2, :cond_23

    const/4 v2, -0x1

    if-ne v14, v2, :cond_22

    goto :goto_e

    :cond_22
    move/from16 v21, v14

    goto :goto_f

    :cond_23
    const v2, 0x2e6d7032

    if-eq v1, v2, :cond_2e

    const v2, 0x2e6d7033

    if-ne v1, v2, :cond_24

    goto :goto_10

    :cond_24
    const v2, 0x6d686131

    if-ne v1, v2, :cond_25

    .line 40
    const-string v2, "audio/mha1"

    goto :goto_d

    :cond_25
    const v2, 0x6d686d31

    if-ne v1, v2, :cond_26

    move-object v2, v5

    goto :goto_d

    :cond_26
    const v2, 0x616c6163

    if-ne v1, v2, :cond_27

    .line 41
    const-string v2, "audio/alac"

    goto/16 :goto_d

    :cond_27
    const v2, 0x616c6177

    if-ne v1, v2, :cond_28

    .line 42
    const-string v2, "audio/g711-alaw"

    goto/16 :goto_d

    :cond_28
    const v2, 0x756c6177

    if-ne v1, v2, :cond_29

    .line 43
    const-string v2, "audio/g711-mlaw"

    goto/16 :goto_d

    :cond_29
    const v2, 0x4f707573

    if-ne v1, v2, :cond_2a

    .line 44
    const-string v2, "audio/opus"

    goto/16 :goto_d

    :cond_2a
    const v2, 0x664c6143

    if-ne v1, v2, :cond_2b

    .line 45
    const-string v2, "audio/flac"

    goto/16 :goto_d

    :cond_2b
    const v2, 0x6d6c7061

    if-ne v1, v2, :cond_2c

    .line 46
    const-string v2, "audio/true-hd"

    goto/16 :goto_d

    :cond_2c
    const v2, 0x69616d66

    if-ne v1, v2, :cond_2d

    .line 47
    const-string v2, "audio/iamf"

    goto/16 :goto_d

    :cond_2d
    move/from16 v21, v14

    const/4 v2, 0x0

    goto :goto_12

    .line 48
    :cond_2e
    :goto_10
    const-string v2, "audio/mpeg"

    goto/16 :goto_d

    .line 49
    :cond_2f
    :goto_11
    const-string v2, "audio/vnd.dts.hd"

    goto/16 :goto_d

    :goto_12
    move-object/from16 p7, v7

    move-object/from16 p9, v8

    move/from16 v14, v21

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    move-object/from16 v21, v11

    :goto_13
    sub-int v11, v15, p2

    if-ge v11, v3, :cond_a8

    .line 50
    invoke-virtual {v0, v15}, LC3/K;->N(I)V

    .line 51
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v11

    if-lez v11, :cond_30

    move/from16 v3, v28

    :goto_14
    move/from16 v30, v14

    goto :goto_15

    :cond_30
    const/4 v3, 0x0

    goto :goto_14

    .line 52
    :goto_15
    const-string v14, "childAtomSize must be positive"

    invoke-static {v14, v3}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 53
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v3

    move-object/from16 v31, v7

    const v7, 0x6d686143

    if-ne v3, v7, :cond_33

    add-int/lit8 v3, v15, 0x8

    .line 54
    invoke-virtual {v0, v3}, LC3/K;->N(I)V

    move/from16 v3, v28

    .line 55
    invoke-virtual {v0, v3}, LC3/K;->O(I)V

    .line 56
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v7

    .line 57
    invoke-virtual {v0, v3}, LC3/K;->O(I)V

    .line 58
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_31

    .line 59
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v7, "mhm1.%02X"

    invoke-static {v7, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    :goto_16
    move-object v7, v3

    goto :goto_17

    .line 60
    :cond_31
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v7, "mha1.%02X"

    invoke-static {v7, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_16

    .line 61
    :goto_17
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v3

    .line 62
    new-array v14, v3, [B

    move-object/from16 v33, v2

    const/4 v2, 0x0

    .line 63
    invoke-virtual {v0, v14, v2, v3}, LC3/K;->k([BII)V

    if-nez v8, :cond_32

    .line 64
    invoke-static {v14}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v3

    move-object v8, v3

    goto :goto_18

    .line 65
    :cond_32
    invoke-interface {v8, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    invoke-static {v14, v3}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    move-object v8, v2

    :goto_18
    move-object/from16 v37, v5

    move-object/from16 v35, v8

    move v8, v11

    move v3, v15

    move/from16 v14, v30

    :goto_19
    const/4 v2, 0x0

    const/16 v16, 0xc

    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v25, 0x18

    move v5, v1

    goto/16 :goto_6a

    :cond_33
    move-object/from16 v33, v2

    const v2, 0x6d686150

    if-ne v3, v2, :cond_36

    add-int/lit8 v2, v15, 0x8

    .line 66
    invoke-virtual {v0, v2}, LC3/K;->N(I)V

    .line 67
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v2

    if-lez v2, :cond_35

    .line 68
    new-array v3, v2, [B

    const/4 v7, 0x0

    .line 69
    invoke-virtual {v0, v3, v7, v2}, LC3/K;->k([BII)V

    if-nez v8, :cond_34

    .line 70
    invoke-static {v3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v8

    goto :goto_1a

    .line 71
    :cond_34
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    invoke-static {v2, v3}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    move-result-object v8

    :cond_35
    :goto_1a
    move-object/from16 v37, v5

    move-object/from16 v35, v8

    move v8, v11

    :goto_1b
    move v3, v15

    move/from16 v14, v30

    move-object/from16 v7, v31

    goto :goto_19

    :cond_36
    const v2, 0x65736473

    if-eq v3, v2, :cond_37

    if-eqz p6, :cond_38

    const v7, 0x77617665

    if-ne v3, v7, :cond_38

    :cond_37
    move-object/from16 v37, v5

    move-object/from16 v35, v8

    move/from16 v38, v11

    move/from16 v41, v15

    move/from16 v7, v24

    const/4 v8, 0x6

    const/16 v15, 0x10

    const/16 v16, 0xc

    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v25, 0x18

    move v5, v1

    move v11, v10

    move v10, v13

    const/4 v13, 0x4

    goto/16 :goto_5c

    :cond_38
    const v2, 0x62747274

    if-ne v3, v2, :cond_39

    add-int/lit8 v2, v15, 0x8

    .line 72
    invoke-virtual {v0, v2}, LC3/K;->N(I)V

    const/4 v2, 0x4

    .line 73
    invoke-virtual {v0, v2}, LC3/K;->O(I)V

    .line 74
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v2

    move-object/from16 v35, v8

    .line 75
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v7

    .line 76
    new-instance v14, Lt4/b$a;

    invoke-direct {v14, v7, v8, v2, v3}, Lt4/b$a;-><init>(JJ)V

    move-object/from16 v37, v5

    move v8, v11

    move-object/from16 v34, v14

    goto :goto_1b

    :cond_39
    move-object/from16 v35, v8

    .line 77
    sget-object v2, LZ3/b;->d:[I

    sget-object v7, LZ3/b;->b:[I

    const v8, 0x64616333

    if-ne v3, v8, :cond_3b

    add-int/lit8 v8, v15, 0x8

    .line 78
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 79
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    .line 80
    new-instance v8, LC3/I;

    invoke-direct {v8}, LC3/I;-><init>()V

    .line 81
    invoke-virtual {v8, v0}, LC3/I;->k(LC3/K;)V

    move/from16 v14, v26

    .line 82
    invoke-virtual {v8, v14}, LC3/I;->g(I)I

    move-result v37

    .line 83
    aget v7, v7, v37

    move/from16 v14, v27

    .line 84
    invoke-virtual {v8, v14}, LC3/I;->o(I)V

    const/4 v14, 0x3

    .line 85
    invoke-virtual {v8, v14}, LC3/I;->g(I)I

    move-result v37

    aget v2, v2, v37

    const/4 v14, 0x1

    .line 86
    invoke-virtual {v8, v14}, LC3/I;->g(I)I

    move-result v28

    if-eqz v28, :cond_3a

    add-int/2addr v2, v14

    :cond_3a
    const/4 v14, 0x5

    .line 87
    invoke-virtual {v8, v14}, LC3/I;->g(I)I

    move-result v14

    .line 88
    sget-object v36, LZ3/b;->e:[I

    aget v14, v36, v14

    mul-int/lit16 v14, v14, 0x3e8

    .line 89
    invoke-virtual {v8}, LC3/I;->c()V

    .line 90
    invoke-virtual {v8}, LC3/I;->d()I

    move-result v8

    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 91
    new-instance v8, Lz3/r$a;

    invoke-direct {v8}, Lz3/r$a;-><init>()V

    .line 92
    iput-object v3, v8, Lz3/r$a;->a:Ljava/lang/String;

    .line 93
    invoke-static/range {v21 .. v21}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v8, Lz3/r$a;->n:Ljava/lang/String;

    .line 94
    iput v2, v8, Lz3/r$a;->F:I

    .line 95
    iput v7, v8, Lz3/r$a;->G:I

    .line 96
    iput-object v12, v8, Lz3/r$a;->r:Lz3/p;

    .line 97
    iput-object v4, v8, Lz3/r$a;->d:Ljava/lang/String;

    .line 98
    iput v14, v8, Lz3/r$a;->h:I

    .line 99
    iput v14, v8, Lz3/r$a;->i:I

    .line 100
    new-instance v2, Lz3/r;

    invoke-direct {v2, v8}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 101
    iput-object v2, v6, Lt4/b$g;->b:Lz3/r;

    move-object/from16 v37, v5

    move/from16 v38, v11

    move/from16 v41, v15

    move/from16 v7, v24

    const/4 v8, 0x6

    const/16 v14, 0x18

    const/16 v15, 0x10

    const/16 v16, 0xc

    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v27, 0x8

    move v5, v1

    move v11, v10

    move v10, v13

    const/4 v13, 0x4

    goto/16 :goto_5b

    :cond_3b
    const v8, 0x64656333

    const/16 v14, 0xd

    if-ne v3, v8, :cond_40

    const/16 v27, 0x8

    add-int/lit8 v8, v15, 0x8

    .line 102
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 103
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    .line 104
    new-instance v8, LC3/I;

    invoke-direct {v8}, LC3/I;-><init>()V

    .line 105
    invoke-virtual {v8, v0}, LC3/I;->k(LC3/K;)V

    .line 106
    invoke-virtual {v8, v14}, LC3/I;->g(I)I

    move-result v14

    mul-int/lit16 v14, v14, 0x3e8

    move-object/from16 v37, v2

    const/4 v2, 0x3

    .line 107
    invoke-virtual {v8, v2}, LC3/I;->o(I)V

    const/4 v2, 0x2

    .line 108
    invoke-virtual {v8, v2}, LC3/I;->g(I)I

    move-result v36

    .line 109
    aget v2, v7, v36

    const/16 v7, 0xa

    .line 110
    invoke-virtual {v8, v7}, LC3/I;->o(I)V

    const/4 v7, 0x3

    .line 111
    invoke-virtual {v8, v7}, LC3/I;->g(I)I

    move-result v22

    aget v22, v37, v22

    const/4 v7, 0x1

    .line 112
    invoke-virtual {v8, v7}, LC3/I;->g(I)I

    move-result v28

    if-eqz v28, :cond_3c

    add-int/lit8 v22, v22, 0x1

    :cond_3c
    move/from16 v28, v22

    const/4 v7, 0x3

    .line 113
    invoke-virtual {v8, v7}, LC3/I;->o(I)V

    const/4 v7, 0x4

    .line 114
    invoke-virtual {v8, v7}, LC3/I;->g(I)I

    move-result v37

    const/4 v7, 0x1

    .line 115
    invoke-virtual {v8, v7}, LC3/I;->o(I)V

    if-lez v37, :cond_3e

    move-object/from16 v37, v5

    const/4 v5, 0x6

    .line 116
    invoke-virtual {v8, v5}, LC3/I;->o(I)V

    .line 117
    invoke-virtual {v8, v7}, LC3/I;->g(I)I

    move-result v5

    if-eqz v5, :cond_3d

    const/16 v26, 0x2

    add-int/lit8 v28, v28, 0x2

    .line 118
    :cond_3d
    invoke-virtual {v8, v7}, LC3/I;->o(I)V

    :goto_1c
    move/from16 v5, v28

    goto :goto_1d

    :cond_3e
    move-object/from16 v37, v5

    goto :goto_1c

    .line 119
    :goto_1d
    invoke-virtual {v8}, LC3/I;->b()I

    move-result v7

    move/from16 v38, v11

    const/4 v11, 0x7

    if-le v7, v11, :cond_3f

    .line 120
    invoke-virtual {v8, v11}, LC3/I;->o(I)V

    const/4 v7, 0x1

    .line 121
    invoke-virtual {v8, v7}, LC3/I;->g(I)I

    move-result v11

    if-eqz v11, :cond_3f

    .line 122
    const-string v7, "audio/eac3-joc"

    goto :goto_1e

    :cond_3f
    move-object/from16 v7, p9

    .line 123
    :goto_1e
    invoke-virtual {v8}, LC3/I;->c()V

    .line 124
    invoke-virtual {v8}, LC3/I;->d()I

    move-result v8

    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 125
    new-instance v8, Lz3/r$a;

    invoke-direct {v8}, Lz3/r$a;-><init>()V

    .line 126
    iput-object v3, v8, Lz3/r$a;->a:Ljava/lang/String;

    .line 127
    invoke-static {v7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v8, Lz3/r$a;->n:Ljava/lang/String;

    .line 128
    iput v5, v8, Lz3/r$a;->F:I

    .line 129
    iput v2, v8, Lz3/r$a;->G:I

    .line 130
    iput-object v12, v8, Lz3/r$a;->r:Lz3/p;

    .line 131
    iput-object v4, v8, Lz3/r$a;->d:Ljava/lang/String;

    .line 132
    iput v14, v8, Lz3/r$a;->i:I

    .line 133
    new-instance v2, Lz3/r;

    invoke-direct {v2, v8}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 134
    iput-object v2, v6, Lt4/b$g;->b:Lz3/r;

    move v5, v1

    move v11, v10

    move v10, v13

    move/from16 v41, v15

    move/from16 v7, v24

    const/4 v8, 0x6

    const/4 v13, 0x4

    const/16 v14, 0x18

    const/16 v15, 0x10

    :goto_1f
    const/16 v16, 0xc

    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v27, 0x8

    goto/16 :goto_5b

    :cond_40
    move-object/from16 v37, v5

    move/from16 v38, v11

    const v5, 0x64616334

    if-ne v3, v5, :cond_7e

    const/16 v27, 0x8

    add-int/lit8 v8, v15, 0x8

    .line 135
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 136
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    .line 137
    new-instance v5, LC3/I;

    invoke-direct {v5}, LC3/I;-><init>()V

    .line 138
    invoke-virtual {v5, v0}, LC3/I;->k(LC3/K;)V

    .line 139
    invoke-virtual {v5}, LC3/I;->b()I

    move-result v7

    const/4 v8, 0x3

    .line 140
    invoke-virtual {v5, v8}, LC3/I;->g(I)I

    move-result v11

    const/4 v8, 0x1

    if-gt v11, v8, :cond_7d

    const/4 v14, 0x7

    .line 141
    invoke-virtual {v5, v14}, LC3/I;->g(I)I

    move-result v2

    .line 142
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v14

    if-eqz v14, :cond_41

    const v14, 0xbb80

    :goto_20
    const/4 v8, 0x4

    goto :goto_21

    :cond_41
    const v14, 0xac44

    goto :goto_20

    .line 143
    :goto_21
    invoke-virtual {v5, v8}, LC3/I;->o(I)V

    move/from16 v40, v7

    const/16 v8, 0x9

    .line 144
    invoke-virtual {v5, v8}, LC3/I;->g(I)I

    move-result v7

    const/4 v8, 0x1

    if-le v2, v8, :cond_44

    if-eqz v11, :cond_43

    .line 145
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v8

    if-eqz v8, :cond_42

    const/16 v8, 0x10

    .line 146
    invoke-virtual {v5, v8}, LC3/I;->o(I)V

    .line 147
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v8

    if-eqz v8, :cond_42

    const/16 v8, 0x80

    .line 148
    invoke-virtual {v5, v8}, LC3/I;->o(I)V

    :cond_42
    const/4 v8, 0x1

    goto :goto_22

    .line 149
    :cond_43
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid AC-4 DSI version: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_44
    :goto_22
    if-ne v11, v8, :cond_46

    .line 150
    invoke-virtual {v5}, LC3/I;->b()I

    move-result v8

    move/from16 v39, v2

    const/16 v2, 0x42

    if-lt v8, v2, :cond_45

    .line 151
    invoke-virtual {v5, v2}, LC3/I;->o(I)V

    .line 152
    invoke-virtual {v5}, LC3/I;->c()V

    goto :goto_23

    .line 153
    :cond_45
    const-string v0, "Invalid AC-4 DSI bitrate."

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_46
    move/from16 v39, v2

    .line 154
    :goto_23
    new-instance v2, LZ3/c$a;

    .line 155
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/4 v8, 0x1

    .line 156
    iput-boolean v8, v2, LZ3/c$a;->a:Z

    const/4 v8, -0x1

    .line 157
    iput v8, v2, LZ3/c$a;->b:I

    .line 158
    iput v8, v2, LZ3/c$a;->c:I

    const/4 v8, 0x1

    .line 159
    iput-boolean v8, v2, LZ3/c$a;->d:Z

    move/from16 v41, v15

    const/4 v15, 0x2

    .line 160
    iput v15, v2, LZ3/c$a;->e:I

    .line 161
    iput v8, v2, LZ3/c$a;->f:I

    const/4 v8, 0x0

    .line 162
    iput v8, v2, LZ3/c$a;->g:I

    const/4 v8, 0x0

    :goto_24
    if-ge v8, v7, :cond_6d

    if-nez v11, :cond_47

    .line 163
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v7

    const/4 v15, 0x5

    .line 164
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v42

    .line 165
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v43

    move/from16 v44, v7

    move/from16 v7, v42

    move/from16 v15, v43

    const/16 v43, 0x0

    const/16 v45, 0x0

    move/from16 v42, v10

    const/4 v10, 0x0

    goto :goto_28

    :cond_47
    move/from16 v27, v7

    const/16 v15, 0x8

    .line 166
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v7

    move/from16 v42, v10

    .line 167
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v10

    move/from16 v43, v15

    const/16 v15, 0xff

    if-ne v10, v15, :cond_48

    const/16 v15, 0x10

    .line 168
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v44

    add-int v44, v44, v10

    :goto_25
    const/4 v15, 0x2

    goto :goto_26

    :cond_48
    move/from16 v44, v10

    goto :goto_25

    :goto_26
    if-le v7, v15, :cond_49

    mul-int/lit8 v7, v44, 0x8

    .line 169
    invoke-virtual {v5, v7}, LC3/I;->o(I)V

    const/16 v28, 0x1

    add-int/lit8 v8, v8, 0x1

    move/from16 v7, v27

    move/from16 v10, v42

    goto :goto_24

    .line 170
    :cond_49
    invoke-virtual {v5}, LC3/I;->b()I

    move-result v10

    sub-int v10, v40, v10

    div-int/lit8 v10, v10, 0x8

    move/from16 v43, v7

    const/4 v15, 0x5

    .line 171
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v7

    const/16 v15, 0x1f

    if-ne v7, v15, :cond_4a

    const/4 v15, 0x1

    goto :goto_27

    :cond_4a
    const/4 v15, 0x0

    :goto_27
    move/from16 v45, v15

    move/from16 v15, v43

    move/from16 v43, v10

    move/from16 v10, v44

    const/16 v44, 0x0

    .line 172
    :goto_28
    iput v15, v2, LZ3/c$a;->f:I

    move/from16 v46, v13

    if-nez v44, :cond_4b

    if-nez v45, :cond_4b

    const/4 v13, 0x6

    if-ne v7, v13, :cond_4b

    move/from16 v47, v1

    move/from16 v48, v15

    const/4 v1, 0x1

    goto/16 :goto_3b

    :cond_4b
    move/from16 v47, v1

    const/4 v13, 0x3

    .line 173
    invoke-virtual {v5, v13}, LC3/I;->g(I)I

    move-result v1

    iput v1, v2, LZ3/c$a;->g:I

    .line 174
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    if-eqz v1, :cond_4c

    const/4 v1, 0x5

    .line 175
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    :cond_4c
    const/4 v1, 0x2

    .line 176
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    const/4 v13, 0x1

    if-ne v11, v13, :cond_4d

    if-eq v15, v13, :cond_4e

    if-ne v15, v1, :cond_4d

    goto :goto_2a

    :cond_4d
    :goto_29
    const/4 v1, 0x5

    goto :goto_2b

    .line 177
    :cond_4e
    :goto_2a
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    goto :goto_29

    .line 178
    :goto_2b
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    const/16 v1, 0xa

    .line 179
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    if-ne v11, v13, :cond_59

    if-lez v15, :cond_4f

    .line 180
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    iput-boolean v1, v2, LZ3/c$a;->a:Z

    .line 181
    :cond_4f
    iget-boolean v1, v2, LZ3/c$a;->a:Z

    if-eqz v1, :cond_54

    if-eq v15, v13, :cond_50

    const/4 v1, 0x2

    if-ne v15, v1, :cond_51

    :cond_50
    const/4 v1, 0x5

    goto :goto_2d

    :cond_51
    :goto_2c
    const/16 v13, 0x18

    goto :goto_2e

    .line 182
    :goto_2d
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    move-result v13

    if-ltz v13, :cond_52

    const/16 v1, 0xf

    if-gt v13, v1, :cond_52

    .line 183
    iput v13, v2, LZ3/c$a;->b:I

    :cond_52
    const/16 v1, 0xb

    if-lt v13, v1, :cond_53

    const/16 v1, 0xe

    if-gt v13, v1, :cond_53

    .line 184
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    iput-boolean v1, v2, LZ3/c$a;->d:Z

    const/4 v1, 0x2

    .line 185
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    move-result v13

    iput v13, v2, LZ3/c$a;->e:I

    goto :goto_2c

    :cond_53
    const/4 v1, 0x2

    goto :goto_2c

    .line 186
    :goto_2e
    invoke-virtual {v5, v13}, LC3/I;->o(I)V

    const/4 v13, 0x1

    goto :goto_2f

    :cond_54
    const/4 v1, 0x2

    :goto_2f
    if-eq v15, v13, :cond_57

    if-ne v15, v1, :cond_55

    goto :goto_30

    :cond_55
    move/from16 v48, v15

    :cond_56
    const/4 v1, 0x1

    goto :goto_32

    .line 187
    :cond_57
    :goto_30
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v13

    if-eqz v13, :cond_58

    .line 188
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v13

    if-eqz v13, :cond_58

    .line 189
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 190
    :cond_58
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    if-eqz v1, :cond_55

    .line 191
    invoke-virtual {v5}, LC3/I;->n()V

    const/16 v1, 0x8

    .line 192
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    move-result v13

    move/from16 v48, v15

    const/4 v15, 0x0

    :goto_31
    if-ge v15, v13, :cond_56

    .line 193
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    const/4 v1, 0x1

    add-int/2addr v15, v1

    const/16 v1, 0x8

    goto :goto_31

    :cond_59
    move v1, v13

    move/from16 v48, v15

    :goto_32
    if-nez v44, :cond_61

    if-eqz v45, :cond_5a

    goto/16 :goto_39

    .line 194
    :cond_5a
    invoke-virtual {v5}, LC3/I;->n()V

    if-eqz v7, :cond_5f

    if-eq v7, v1, :cond_5f

    const/4 v15, 0x2

    if-eq v7, v15, :cond_5f

    const/4 v13, 0x3

    if-eq v7, v13, :cond_5d

    const/4 v13, 0x4

    if-eq v7, v13, :cond_5d

    const/4 v15, 0x5

    if-eq v7, v15, :cond_5b

    const/4 v7, 0x7

    .line 195
    invoke-virtual {v5, v7}, LC3/I;->g(I)I

    move-result v13

    const/4 v7, 0x0

    :goto_33
    if-ge v7, v13, :cond_63

    const/16 v15, 0x8

    .line 196
    invoke-virtual {v5, v15}, LC3/I;->o(I)V

    add-int/2addr v7, v1

    goto :goto_33

    :cond_5b
    if-nez v48, :cond_5c

    .line 197
    invoke-static {v5, v2}, LZ3/c;->c(LC3/I;LZ3/c$a;)V

    goto :goto_3a

    :cond_5c
    const/4 v7, 0x3

    .line 198
    invoke-virtual {v5, v7}, LC3/I;->g(I)I

    move-result v13

    const/4 v7, 0x0

    :goto_34
    const/16 v26, 0x2

    add-int/lit8 v15, v13, 0x2

    if-ge v7, v15, :cond_63

    .line 199
    invoke-static {v5, v2}, LZ3/c;->d(LC3/I;LZ3/c$a;)V

    add-int/2addr v7, v1

    goto :goto_34

    :cond_5d
    if-nez v48, :cond_5e

    const/4 v7, 0x0

    const/4 v13, 0x3

    :goto_35
    if-ge v7, v13, :cond_63

    .line 200
    invoke-static {v5, v2}, LZ3/c;->c(LC3/I;LZ3/c$a;)V

    add-int/2addr v7, v1

    goto :goto_35

    :cond_5e
    const/4 v7, 0x0

    :goto_36
    const/4 v13, 0x3

    if-ge v7, v13, :cond_63

    .line 201
    invoke-static {v5, v2}, LZ3/c;->d(LC3/I;LZ3/c$a;)V

    add-int/2addr v7, v1

    goto :goto_36

    :cond_5f
    if-nez v48, :cond_60

    const/4 v7, 0x0

    const/4 v15, 0x2

    :goto_37
    if-ge v7, v15, :cond_63

    .line 202
    invoke-static {v5, v2}, LZ3/c;->c(LC3/I;LZ3/c$a;)V

    add-int/2addr v7, v1

    goto :goto_37

    :cond_60
    const/4 v7, 0x0

    :goto_38
    const/4 v15, 0x2

    if-ge v7, v15, :cond_63

    .line 203
    invoke-static {v5, v2}, LZ3/c;->d(LC3/I;LZ3/c$a;)V

    add-int/2addr v7, v1

    goto :goto_38

    :cond_61
    :goto_39
    if-nez v48, :cond_62

    .line 204
    invoke-static {v5, v2}, LZ3/c;->c(LC3/I;LZ3/c$a;)V

    goto :goto_3a

    .line 205
    :cond_62
    invoke-static {v5, v2}, LZ3/c;->d(LC3/I;LZ3/c$a;)V

    .line 206
    :cond_63
    :goto_3a
    invoke-virtual {v5}, LC3/I;->n()V

    .line 207
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    :goto_3b
    const/4 v7, 0x7

    if-eqz v1, :cond_64

    .line 208
    invoke-virtual {v5, v7}, LC3/I;->g(I)I

    move-result v1

    const/4 v13, 0x0

    :goto_3c
    if-ge v13, v1, :cond_64

    const/16 v15, 0xf

    .line 209
    invoke-virtual {v5, v15}, LC3/I;->o(I)V

    const/16 v28, 0x1

    add-int/lit8 v13, v13, 0x1

    goto :goto_3c

    :cond_64
    if-lez v48, :cond_69

    .line 210
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    if-eqz v1, :cond_67

    .line 211
    invoke-virtual {v5}, LC3/I;->b()I

    move-result v1

    const/16 v13, 0x42

    if-ge v1, v13, :cond_65

    const/4 v1, 0x0

    goto :goto_3d

    .line 212
    :cond_65
    invoke-virtual {v5, v13}, LC3/I;->o(I)V

    const/4 v1, 0x1

    :goto_3d
    if-eqz v1, :cond_66

    goto :goto_3e

    .line 213
    :cond_66
    const-string v0, "Can\'t parse bitrate DSI."

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_67
    const/16 v13, 0x42

    .line 214
    :goto_3e
    invoke-virtual {v5}, LC3/I;->f()Z

    move-result v1

    if-eqz v1, :cond_69

    .line 215
    invoke-virtual {v5}, LC3/I;->c()V

    const/16 v15, 0x10

    .line 216
    invoke-virtual {v5, v15}, LC3/I;->g(I)I

    move-result v1

    .line 217
    invoke-virtual {v5, v1}, LC3/I;->p(I)V

    const/4 v1, 0x5

    .line 218
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    move-result v7

    const/4 v1, 0x0

    :goto_3f
    if-ge v1, v7, :cond_68

    const/4 v13, 0x3

    .line 219
    invoke-virtual {v5, v13}, LC3/I;->o(I)V

    const/16 v13, 0x8

    .line 220
    invoke-virtual {v5, v13}, LC3/I;->o(I)V

    move/from16 v27, v13

    const/4 v13, 0x1

    add-int/2addr v1, v13

    const/16 v13, 0x42

    goto :goto_3f

    :cond_68
    const/4 v13, 0x1

    :goto_40
    const/16 v27, 0x8

    goto :goto_41

    :cond_69
    const/4 v13, 0x1

    const/16 v15, 0x10

    goto :goto_40

    .line 221
    :goto_41
    invoke-virtual {v5}, LC3/I;->c()V

    if-ne v11, v13, :cond_6b

    .line 222
    invoke-virtual {v5}, LC3/I;->b()I

    move-result v1

    sub-int v7, v40, v1

    div-int/lit8 v7, v7, 0x8

    sub-int v7, v7, v43

    if-lt v10, v7, :cond_6a

    sub-int/2addr v10, v7

    .line 223
    invoke-virtual {v5, v10}, LC3/I;->p(I)V

    goto :goto_42

    .line 224
    :cond_6a
    const-string v0, "pres_bytes is smaller than presentation bytes read."

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    .line 225
    :cond_6b
    :goto_42
    iget-boolean v1, v2, LZ3/c$a;->a:Z

    if-eqz v1, :cond_6e

    iget v1, v2, LZ3/c$a;->b:I

    const/4 v5, -0x1

    if-eq v1, v5, :cond_6c

    goto :goto_43

    .line 226
    :cond_6c
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Can\'t determine channel mode of presentation "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_6d
    move/from16 v47, v1

    move/from16 v42, v10

    move/from16 v46, v13

    const/16 v15, 0x10

    .line 227
    :cond_6e
    :goto_43
    iget-boolean v1, v2, LZ3/c$a;->a:Z

    if-eqz v1, :cond_74

    .line 228
    iget v1, v2, LZ3/c$a;->b:I

    iget-boolean v5, v2, LZ3/c$a;->d:Z

    iget v7, v2, LZ3/c$a;->e:I

    packed-switch v1, :pswitch_data_0

    const/16 v8, 0xb

    const/16 v36, -0x1

    goto :goto_44

    :pswitch_0
    const/16 v8, 0xb

    const/16 v36, 0x18

    goto :goto_44

    :pswitch_1
    const/16 v8, 0xb

    const/16 v36, 0xe

    goto :goto_44

    :pswitch_2
    const/16 v8, 0xb

    const/16 v36, 0xd

    goto :goto_44

    :pswitch_3
    const/16 v8, 0xb

    const/16 v36, 0xc

    goto :goto_44

    :pswitch_4
    const/16 v8, 0xb

    const/16 v36, 0xb

    goto :goto_44

    :pswitch_5
    const/16 v8, 0xb

    const/16 v36, 0x8

    goto :goto_44

    :pswitch_6
    const/16 v8, 0xb

    const/16 v36, 0x7

    goto :goto_44

    :pswitch_7
    const/16 v8, 0xb

    const/16 v36, 0x6

    goto :goto_44

    :pswitch_8
    const/16 v8, 0xb

    const/16 v36, 0x5

    goto :goto_44

    :pswitch_9
    const/16 v8, 0xb

    const/16 v36, 0x3

    goto :goto_44

    :pswitch_a
    const/16 v8, 0xb

    const/16 v36, 0x2

    goto :goto_44

    :pswitch_b
    const/16 v8, 0xb

    const/16 v36, 0x1

    :goto_44
    if-eq v1, v8, :cond_70

    const/16 v8, 0xc

    if-eq v1, v8, :cond_70

    const/16 v8, 0xd

    if-eq v1, v8, :cond_70

    const/16 v8, 0xe

    if-ne v1, v8, :cond_6f

    goto :goto_45

    :cond_6f
    const/4 v8, 0x1

    goto :goto_46

    :cond_70
    :goto_45
    if-nez v5, :cond_71

    add-int/lit8 v36, v36, -0x2

    :cond_71
    if-eqz v7, :cond_73

    const/4 v8, 0x1

    if-eq v7, v8, :cond_72

    goto :goto_46

    :cond_72
    add-int/lit8 v36, v36, -0x2

    goto :goto_46

    :cond_73
    const/4 v8, 0x1

    add-int/lit8 v36, v36, -0x4

    :goto_46
    move/from16 v1, v36

    goto :goto_47

    :cond_74
    const/4 v8, 0x1

    .line 229
    iget v1, v2, LZ3/c$a;->c:I

    if-lez v1, :cond_75

    add-int/2addr v1, v8

    .line 230
    iget v5, v2, LZ3/c$a;->g:I

    const/4 v7, 0x4

    if-ne v5, v7, :cond_7b

    const/16 v5, 0x11

    if-ne v1, v5, :cond_7b

    move/from16 v1, v20

    goto :goto_47

    .line 231
    :cond_75
    iget v1, v2, LZ3/c$a;->g:I

    if-eqz v1, :cond_76

    const/4 v8, 0x1

    if-eq v1, v8, :cond_7a

    const/4 v5, 0x2

    if-eq v1, v5, :cond_79

    const/4 v13, 0x3

    if-eq v1, v13, :cond_78

    const/4 v7, 0x4

    if-eq v1, v7, :cond_77

    .line 232
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v5, "AC-4 level "

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v5, v2, LZ3/c$a;->g:I

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " has not been defined."

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    :cond_76
    const/4 v1, 0x2

    goto :goto_47

    :cond_77
    const/16 v1, 0xc

    goto :goto_47

    :cond_78
    const/16 v1, 0xa

    goto :goto_47

    :cond_79
    const/16 v1, 0x8

    goto :goto_47

    :cond_7a
    const/4 v1, 0x6

    :cond_7b
    :goto_47
    if-lez v1, :cond_7c

    .line 233
    iget v5, v2, LZ3/c$a;->f:I

    iget v2, v2, LZ3/c$a;->g:I

    .line 234
    invoke-static/range {v39 .. v39}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v7, v5, v2}, [Ljava/lang/Object;

    move-result-object v2

    .line 235
    sget v5, LC3/d0;->a:I

    .line 236
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v7, "ac-4.%02d.%02d.%02d"

    invoke-static {v5, v7, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 237
    new-instance v5, Lz3/r$a;

    invoke-direct {v5}, Lz3/r$a;-><init>()V

    .line 238
    iput-object v3, v5, Lz3/r$a;->a:Ljava/lang/String;

    .line 239
    invoke-static/range {p7 .. p7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v5, Lz3/r$a;->n:Ljava/lang/String;

    .line 240
    iput v1, v5, Lz3/r$a;->F:I

    .line 241
    iput v14, v5, Lz3/r$a;->G:I

    .line 242
    iput-object v12, v5, Lz3/r$a;->r:Lz3/p;

    .line 243
    iput-object v4, v5, Lz3/r$a;->d:Ljava/lang/String;

    .line 244
    iput-object v2, v5, Lz3/r$a;->j:Ljava/lang/String;

    .line 245
    new-instance v1, Lz3/r;

    invoke-direct {v1, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 246
    iput-object v1, v6, Lt4/b$g;->b:Lz3/r;

    move/from16 v7, v24

    move/from16 v11, v42

    move/from16 v10, v46

    move/from16 v5, v47

    const/4 v8, 0x6

    const/4 v13, 0x4

    const/16 v14, 0x18

    goto/16 :goto_1f

    .line 247
    :cond_7c
    const-string v0, "Cannot determine channel count of presentation."

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    .line 248
    :cond_7d
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unsupported AC-4 DSI version: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lz3/B;->c(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_7e
    move/from16 v47, v1

    move/from16 v42, v10

    move/from16 v46, v13

    move/from16 v41, v15

    const/16 v15, 0x10

    const v1, 0x646d6c70

    if-ne v3, v1, :cond_80

    if-lez v9, :cond_7f

    move v10, v9

    move/from16 v14, v30

    move-object/from16 v7, v31

    move/from16 v8, v38

    move/from16 v3, v41

    move/from16 v5, v47

    const/4 v2, 0x0

    const/4 v13, 0x2

    const/16 v16, 0xc

    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v25, 0x18

    const/16 v27, 0x8

    goto/16 :goto_6a

    .line 249
    :cond_7f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid sample rate for Dolby TrueHD MLP stream: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_80
    const v1, 0x64647473

    if-eq v3, v1, :cond_81

    const v1, 0x75647473

    if-ne v3, v1, :cond_82

    :cond_81
    move/from16 v7, v24

    move/from16 v5, v47

    const/4 v8, 0x6

    const/4 v13, 0x4

    const/16 v14, 0x18

    const/16 v16, 0xc

    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v27, 0x8

    goto/16 :goto_5a

    :cond_82
    const v1, 0x644f7073

    if-ne v3, v1, :cond_83

    const/16 v27, 0x8

    add-int/lit8 v11, v38, -0x8

    .line 250
    sget-object v1, Lt4/b;->a:[B

    array-length v2, v1

    add-int/2addr v2, v11

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v2

    add-int/lit8 v3, v41, 0x8

    .line 251
    invoke-virtual {v0, v3}, LC3/K;->N(I)V

    .line 252
    array-length v1, v1

    invoke-virtual {v0, v2, v1, v11}, LC3/K;->k([BII)V

    .line 253
    invoke-static {v2}, LNj/K;->d([B)Ljava/util/ArrayList;

    move-result-object v8

    move-object/from16 v35, v8

    move/from16 v14, v30

    move-object/from16 v7, v31

    move/from16 v8, v38

    move/from16 v3, v41

    move/from16 v10, v42

    move/from16 v13, v46

    :goto_48
    move/from16 v5, v47

    const/4 v2, 0x0

    const/16 v16, 0xc

    :goto_49
    const/16 v18, 0x9

    const/16 v22, 0x3

    const/16 v25, 0x18

    goto/16 :goto_6a

    :cond_83
    const/16 v27, 0x8

    const v1, 0x64664c61

    if-ne v3, v1, :cond_84

    const/16 v16, 0xc

    add-int/lit8 v11, v38, -0xc

    add-int/lit8 v1, v38, -0x8

    .line 254
    new-array v1, v1, [B

    const/16 v2, 0x66

    const/16 v23, 0x0

    .line 255
    aput-byte v2, v1, v23

    const/16 v2, 0x4c

    const/16 v28, 0x1

    .line 256
    aput-byte v2, v1, v28

    const/16 v2, 0x61

    const/16 v26, 0x2

    .line 257
    aput-byte v2, v1, v26

    const/16 v2, 0x43

    const/16 v22, 0x3

    .line 258
    aput-byte v2, v1, v22

    add-int/lit8 v2, v41, 0xc

    .line 259
    invoke-virtual {v0, v2}, LC3/K;->N(I)V

    const/4 v7, 0x4

    .line 260
    invoke-virtual {v0, v1, v7, v11}, LC3/K;->k([BII)V

    .line 261
    invoke-static {v1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v8

    move-object/from16 v35, v8

    move/from16 v14, v30

    move-object/from16 v7, v31

    move/from16 v8, v38

    move/from16 v3, v41

    move/from16 v10, v42

    move/from16 v13, v46

    move/from16 v5, v47

    const/4 v2, 0x0

    goto :goto_49

    :cond_84
    const v1, 0x616c6163

    const/16 v16, 0xc

    if-ne v3, v1, :cond_85

    add-int/lit8 v11, v38, -0xc

    .line 262
    new-array v2, v11, [B

    add-int/lit8 v3, v41, 0xc

    .line 263
    invoke-virtual {v0, v3}, LC3/K;->N(I)V

    const/4 v8, 0x0

    .line 264
    invoke-virtual {v0, v2, v8, v11}, LC3/K;->k([BII)V

    .line 265
    sget-object v3, LC3/l;->a:[B

    .line 266
    new-instance v3, LC3/K;

    invoke-direct {v3, v2}, LC3/K;-><init>([B)V

    const/4 v14, 0x5

    .line 267
    invoke-virtual {v3, v14}, LC3/K;->N(I)V

    .line 268
    invoke-virtual {v3}, LC3/K;->A()I

    move-result v5

    const/16 v8, 0x9

    .line 269
    invoke-virtual {v3, v8}, LC3/K;->N(I)V

    .line 270
    invoke-virtual {v3}, LC3/K;->A()I

    move-result v7

    const/16 v8, 0x14

    .line 271
    invoke-virtual {v3, v8}, LC3/K;->N(I)V

    .line 272
    invoke-virtual {v3}, LC3/K;->E()I

    move-result v3

    .line 273
    filled-new-array {v3, v7, v5}, [I

    move-result-object v3

    const/16 v23, 0x0

    .line 274
    aget v5, v3, v23

    const/16 v28, 0x1

    .line 275
    aget v7, v3, v28

    const/16 v26, 0x2

    .line 276
    aget v3, v3, v26

    .line 277
    sget v8, LC3/d0;->a:I

    .line 278
    sget-object v8, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-static {v3, v8}, LC3/d0;->A(ILjava/nio/ByteOrder;)I

    move-result v3

    .line 279
    invoke-static {v2}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v8

    move v14, v3

    move v10, v5

    move v13, v7

    move-object/from16 v35, v8

    move-object/from16 v7, v31

    move/from16 v8, v38

    move/from16 v3, v41

    goto/16 :goto_48

    :cond_85
    const v2, 0x69616362

    if-ne v3, v2, :cond_95

    const/16 v18, 0x9

    add-int/lit8 v2, v41, 0x9

    .line 280
    invoke-virtual {v0, v2}, LC3/K;->N(I)V

    .line 281
    invoke-virtual {v0}, LC3/K;->F()I

    move-result v2

    .line 282
    new-array v3, v2, [B

    const/4 v8, 0x0

    .line 283
    invoke-virtual {v0, v3, v8, v2}, LC3/K;->k([BII)V

    .line 284
    sget-object v2, LC3/l;->a:[B

    .line 285
    new-instance v2, LC3/K;

    invoke-direct {v2, v3}, LC3/K;-><init>([B)V

    const/4 v5, 0x0

    const/4 v7, 0x0

    .line 286
    :goto_4a
    invoke-virtual {v2}, LC3/K;->a()I

    move-result v8

    if-lez v8, :cond_86

    if-eqz v5, :cond_87

    if-nez v7, :cond_86

    goto :goto_4b

    :cond_86
    const/4 v8, 0x6

    const/4 v13, 0x4

    const/16 v14, 0x18

    const/16 v22, 0x3

    goto/16 :goto_55

    .line 287
    :cond_87
    :goto_4b
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v8

    const/16 v22, 0x3

    shr-int/lit8 v10, v8, 0x3

    const/16 v26, 0x2

    and-int/lit8 v11, v8, 0x2

    if-eqz v11, :cond_88

    const/4 v11, 0x1

    :goto_4c
    const/16 v28, 0x1

    goto :goto_4d

    :cond_88
    const/4 v11, 0x0

    goto :goto_4c

    :goto_4d
    and-int/lit8 v8, v8, 0x1

    if-eqz v8, :cond_89

    const/4 v8, 0x1

    goto :goto_4e

    :cond_89
    const/4 v8, 0x0

    .line 288
    :goto_4e
    invoke-virtual {v2}, LC3/K;->F()I

    move-result v13

    const/4 v14, 0x4

    if-le v10, v14, :cond_8b

    const/16 v14, 0x18

    if-ge v10, v14, :cond_8c

    if-eqz v11, :cond_8c

    .line 289
    :goto_4f
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v11

    const/16 v1, 0x80

    and-int/2addr v11, v1

    if-eqz v11, :cond_8a

    const v1, 0x616c6163

    goto :goto_4f

    .line 290
    :cond_8a
    :goto_50
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v11

    and-int/2addr v11, v1

    if-eqz v11, :cond_8c

    const/16 v1, 0x80

    goto :goto_50

    :cond_8b
    const/16 v14, 0x18

    :cond_8c
    if-eqz v8, :cond_8d

    .line 291
    invoke-virtual {v2}, LC3/K;->F()I

    move-result v1

    .line 292
    invoke-virtual {v2, v1}, LC3/K;->O(I)V

    .line 293
    :cond_8d
    iget v1, v2, LC3/K;->b:I

    add-int/2addr v1, v13

    const/16 v8, 0x1f

    if-ne v10, v8, :cond_8f

    const/4 v8, 0x4

    .line 294
    invoke-virtual {v2, v8}, LC3/K;->O(I)V

    .line 295
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v5

    .line 296
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v8

    .line 297
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    filled-new-array {v5, v8}, [Ljava/lang/Object;

    move-result-object v5

    sget v8, LC3/d0;->a:I

    .line 298
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v10, "iamf.%03X.%03X"

    invoke-static {v8, v10, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :cond_8e
    const/4 v8, 0x6

    const/4 v13, 0x4

    goto :goto_54

    :cond_8f
    if-nez v10, :cond_8e

    .line 299
    :goto_51
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v7

    const/16 v8, 0x80

    and-int/2addr v7, v8

    if-eqz v7, :cond_90

    goto :goto_51

    .line 300
    :cond_90
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    const/4 v13, 0x4

    invoke-virtual {v2, v13, v7}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v7

    .line 301
    const-string v10, "mp4a"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_93

    .line 302
    :goto_52
    invoke-virtual {v2}, LC3/K;->A()I

    move-result v10

    and-int/2addr v10, v8

    if-eqz v10, :cond_91

    goto :goto_52

    :cond_91
    const/4 v10, 0x2

    .line 303
    invoke-virtual {v2, v10}, LC3/K;->O(I)V

    .line 304
    new-instance v11, LC3/I;

    invoke-direct {v11}, LC3/I;-><init>()V

    .line 305
    invoke-virtual {v11, v2}, LC3/I;->k(LC3/K;)V

    const/4 v8, 0x5

    .line 306
    invoke-virtual {v11, v8}, LC3/I;->g(I)I

    move-result v10

    const/16 v8, 0x1f

    if-ne v10, v8, :cond_92

    const/4 v8, 0x6

    .line 307
    invoke-virtual {v11, v8}, LC3/I;->g(I)I

    move-result v10

    add-int/lit8 v10, v10, 0x20

    goto :goto_53

    :cond_92
    const/4 v8, 0x6

    .line 308
    :goto_53
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, ".40."

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_54

    :cond_93
    const/4 v8, 0x6

    .line 309
    :goto_54
    invoke-virtual {v2, v1}, LC3/K;->N(I)V

    const v1, 0x616c6163

    goto/16 :goto_4a

    :goto_55
    if-eqz v5, :cond_94

    if-eqz v7, :cond_94

    .line 310
    const-string v1, "."

    .line 311
    invoke-static {v5, v1, v7}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object v7, v1

    goto :goto_56

    :cond_94
    const/4 v7, 0x0

    .line 312
    :goto_56
    invoke-static {v3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v1

    move-object/from16 v35, v1

    move/from16 v25, v14

    move/from16 v14, v30

    move/from16 v8, v38

    move/from16 v3, v41

    move/from16 v10, v42

    move/from16 v13, v46

    move/from16 v5, v47

    const/4 v2, 0x0

    const/16 v16, 0xc

    goto/16 :goto_6a

    :cond_95
    const/4 v8, 0x6

    const/4 v13, 0x4

    const/16 v14, 0x18

    const/16 v18, 0x9

    const/16 v22, 0x3

    const v1, 0x70636d43

    if-ne v3, v1, :cond_9a

    const/16 v16, 0xc

    add-int/lit8 v1, v41, 0xc

    .line 313
    invoke-virtual {v0, v1}, LC3/K;->N(I)V

    .line 314
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v1

    const/16 v28, 0x1

    and-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_96

    .line 315
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    goto :goto_57

    :cond_96
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 316
    :goto_57
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v2

    const v3, 0x6970636d

    move/from16 v5, v47

    if-ne v5, v3, :cond_97

    .line 317
    invoke-static {v2, v1}, LC3/d0;->A(ILjava/nio/ByteOrder;)I

    move-result v1

    move/from16 v7, v24

    :goto_58
    const/4 v2, -0x1

    goto :goto_59

    :cond_97
    const v3, 0x6670636d

    move/from16 v7, v24

    if-ne v5, v3, :cond_98

    if-ne v2, v7, :cond_98

    .line 318
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 319
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_98

    move v1, v13

    goto :goto_58

    :cond_98
    move/from16 v1, v30

    goto :goto_58

    :goto_59
    move/from16 v25, v14

    move-object/from16 v7, v31

    if-eq v1, v2, :cond_99

    move-object/from16 v33, v32

    :cond_99
    move/from16 v8, v38

    move/from16 v3, v41

    move/from16 v10, v42

    move/from16 v13, v46

    const/4 v2, 0x0

    move v14, v1

    goto/16 :goto_6a

    :cond_9a
    move/from16 v7, v24

    move/from16 v5, v47

    const/16 v16, 0xc

    move/from16 v11, v42

    move/from16 v10, v46

    goto :goto_5b

    .line 320
    :goto_5a
    new-instance v1, Lz3/r$a;

    invoke-direct {v1}, Lz3/r$a;-><init>()V

    .line 321
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lz3/r$a;->a:Ljava/lang/String;

    .line 322
    invoke-static/range {v33 .. v33}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lz3/r$a;->n:Ljava/lang/String;

    move/from16 v10, v46

    .line 323
    iput v10, v1, Lz3/r$a;->F:I

    move/from16 v11, v42

    .line 324
    iput v11, v1, Lz3/r$a;->G:I

    .line 325
    iput-object v12, v1, Lz3/r$a;->r:Lz3/p;

    .line 326
    iput-object v4, v1, Lz3/r$a;->d:Ljava/lang/String;

    .line 327
    new-instance v2, Lz3/r;

    invoke-direct {v2, v1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 328
    iput-object v2, v6, Lt4/b$g;->b:Lz3/r;

    :goto_5b
    move v13, v10

    move v10, v11

    move/from16 v25, v14

    move/from16 v14, v30

    move-object/from16 v7, v31

    move/from16 v8, v38

    move/from16 v3, v41

    const/4 v2, 0x0

    goto/16 :goto_6a

    :goto_5c
    if-ne v3, v2, :cond_9b

    move/from16 v8, v38

    move/from16 v2, v41

    move v3, v2

    :goto_5d
    const/4 v1, -0x1

    goto :goto_62

    .line 329
    :cond_9b
    iget v1, v0, LC3/K;->b:I

    move/from16 v3, v41

    if-lt v1, v3, :cond_9c

    const/4 v7, 0x1

    :goto_5e
    const/4 v8, 0x0

    goto :goto_5f

    :cond_9c
    const/4 v7, 0x0

    goto :goto_5e

    .line 330
    :goto_5f
    invoke-static {v8, v7}, LZ3/q;->a(Ljava/lang/String;Z)V

    :goto_60
    sub-int v7, v1, v3

    move/from16 v8, v38

    if-ge v7, v8, :cond_9f

    .line 331
    invoke-virtual {v0, v1}, LC3/K;->N(I)V

    .line 332
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v7

    if-lez v7, :cond_9d

    const/4 v13, 0x1

    goto :goto_61

    :cond_9d
    const/4 v13, 0x0

    .line 333
    :goto_61
    invoke-static {v14, v13}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 334
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v13

    if-ne v13, v2, :cond_9e

    move v2, v1

    goto :goto_5d

    :cond_9e
    add-int/2addr v1, v7

    move/from16 v38, v8

    const/4 v8, 0x0

    const/4 v13, 0x4

    goto :goto_60

    :cond_9f
    const/4 v2, -0x1

    goto :goto_5d

    :goto_62
    if-eq v2, v1, :cond_a7

    .line 335
    invoke-static {v2, v0}, Lt4/b;->c(ILC3/K;)Lt4/b$c;

    move-result-object v2

    .line 336
    iget-object v7, v2, Lt4/b$c;->a:Ljava/lang/String;

    iget-object v13, v2, Lt4/b$c;->b:[B

    if-eqz v13, :cond_a6

    .line 337
    const-string v14, "audio/vorbis"

    invoke-virtual {v14, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_a4

    .line 338
    new-instance v14, LC3/K;

    invoke-direct {v14, v13}, LC3/K;-><init>([B)V

    const/4 v1, 0x1

    .line 339
    invoke-virtual {v14, v1}, LC3/K;->O(I)V

    const/4 v15, 0x0

    .line 340
    :goto_63
    invoke-virtual {v14}, LC3/K;->a()I

    move-result v28

    if-lez v28, :cond_a0

    invoke-virtual {v14}, LC3/K;->j()I

    move-result v1

    const/16 v0, 0xff

    if-ne v1, v0, :cond_a1

    add-int/2addr v15, v0

    const/4 v1, 0x1

    .line 341
    invoke-virtual {v14, v1}, LC3/K;->O(I)V

    move-object/from16 v0, p0

    goto :goto_63

    :cond_a0
    const/16 v0, 0xff

    .line 342
    :cond_a1
    invoke-virtual {v14}, LC3/K;->A()I

    move-result v1

    add-int/2addr v1, v15

    const/4 v15, 0x0

    .line 343
    :goto_64
    invoke-virtual {v14}, LC3/K;->a()I

    move-result v17

    if-lez v17, :cond_a3

    move-object/from16 v17, v2

    invoke-virtual {v14}, LC3/K;->j()I

    move-result v2

    if-ne v2, v0, :cond_a2

    add-int/2addr v15, v0

    const/4 v2, 0x1

    .line 344
    invoke-virtual {v14, v2}, LC3/K;->O(I)V

    move-object/from16 v2, v17

    goto :goto_64

    :cond_a2
    :goto_65
    const/4 v2, 0x1

    goto :goto_66

    :cond_a3
    move-object/from16 v17, v2

    goto :goto_65

    .line 345
    :goto_66
    invoke-virtual {v14}, LC3/K;->A()I

    move-result v28

    add-int v28, v28, v15

    .line 346
    new-array v15, v1, [B

    .line 347
    iget v14, v14, LC3/K;->b:I

    const/4 v0, 0x0

    .line 348
    invoke-static {v13, v14, v15, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v14, v1

    add-int v14, v14, v28

    .line 349
    array-length v1, v13

    sub-int/2addr v1, v14

    .line 350
    new-array v2, v1, [B

    .line 351
    invoke-static {v13, v14, v2, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 352
    invoke-static {v15, v2}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    move-result-object v0

    move-object/from16 v35, v0

    move v13, v10

    move v10, v11

    move-object/from16 v11, v17

    const/4 v2, 0x0

    goto :goto_69

    :cond_a4
    move-object/from16 v17, v2

    .line 353
    const-string v0, "audio/mp4a-latm"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a5

    .line 354
    new-instance v0, LC3/I;

    .line 355
    array-length v1, v13

    invoke-direct {v0, v13, v1}, LC3/I;-><init>([BI)V

    const/4 v2, 0x0

    .line 356
    invoke-static {v0, v2}, LZ3/a;->b(LC3/I;Z)LZ3/a$a;

    move-result-object v0

    .line 357
    iget v10, v0, LZ3/a$a;->a:I

    iget v1, v0, LZ3/a$a;->b:I

    iget-object v0, v0, LZ3/a$a;->c:Ljava/lang/String;

    move-object/from16 v31, v0

    goto :goto_67

    :cond_a5
    const/4 v2, 0x0

    move v1, v10

    move v10, v11

    .line 358
    :goto_67
    invoke-static {v13}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v0

    move-object/from16 v35, v0

    move v13, v1

    :goto_68
    move-object/from16 v11, v17

    goto :goto_69

    :cond_a6
    move-object/from16 v17, v2

    const/4 v2, 0x0

    move v13, v10

    move v10, v11

    goto :goto_68

    :cond_a7
    const/4 v2, 0x0

    move v13, v10

    move v10, v11

    move-object/from16 v11, v29

    move-object/from16 v7, v33

    :goto_69
    move-object/from16 v33, v7

    move-object/from16 v29, v11

    move/from16 v14, v30

    move-object/from16 v7, v31

    :goto_6a
    add-int v15, v3, v8

    const/16 v24, 0x20

    const/16 v26, 0x2

    move-object/from16 v0, p0

    move/from16 v3, p3

    move v1, v5

    move-object/from16 v2, v33

    move-object/from16 v8, v35

    move-object/from16 v5, v37

    const/16 v28, 0x1

    goto/16 :goto_13

    :cond_a8
    move-object/from16 v33, v2

    move-object/from16 v31, v7

    move-object/from16 v35, v8

    move v11, v10

    move v10, v13

    move/from16 v30, v14

    .line 359
    iget-object v0, v6, Lt4/b$g;->b:Lz3/r;

    if-nez v0, :cond_ab

    if-eqz v33, :cond_ab

    .line 360
    new-instance v0, Lz3/r$a;

    invoke-direct {v0}, Lz3/r$a;-><init>()V

    .line 361
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lz3/r$a;->a:Ljava/lang/String;

    .line 362
    invoke-static/range {v33 .. v33}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lz3/r$a;->n:Ljava/lang/String;

    move-object/from16 v7, v31

    .line 363
    iput-object v7, v0, Lz3/r$a;->j:Ljava/lang/String;

    .line 364
    iput v10, v0, Lz3/r$a;->F:I

    .line 365
    iput v11, v0, Lz3/r$a;->G:I

    move/from16 v14, v30

    .line 366
    iput v14, v0, Lz3/r$a;->H:I

    move-object/from16 v1, v35

    .line 367
    iput-object v1, v0, Lz3/r$a;->q:Ljava/util/List;

    .line 368
    iput-object v12, v0, Lz3/r$a;->r:Lz3/p;

    .line 369
    iput-object v4, v0, Lz3/r$a;->d:Ljava/lang/String;

    if-eqz v29, :cond_a9

    move-object/from16 v1, v29

    .line 370
    iget-wide v2, v1, Lt4/b$c;->c:J

    invoke-static {v2, v3}, LYf/b;->m1(J)I

    move-result v2

    .line 371
    iput v2, v0, Lz3/r$a;->h:I

    .line 372
    iget-wide v1, v1, Lt4/b$c;->d:J

    invoke-static {v1, v2}, LYf/b;->m1(J)I

    move-result v1

    .line 373
    iput v1, v0, Lz3/r$a;->i:I

    goto :goto_6b

    :cond_a9
    move-object/from16 v1, v34

    if-eqz v1, :cond_aa

    .line 374
    iget-wide v2, v1, Lt4/b$a;->a:J

    invoke-static {v2, v3}, LYf/b;->m1(J)I

    move-result v2

    .line 375
    iput v2, v0, Lz3/r$a;->h:I

    .line 376
    iget-wide v1, v1, Lt4/b$a;->b:J

    invoke-static {v1, v2}, LYf/b;->m1(J)I

    move-result v1

    .line 377
    iput v1, v0, Lz3/r$a;->i:I

    .line 378
    :cond_aa
    :goto_6b
    new-instance v1, Lz3/r;

    invoke-direct {v1, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 379
    iput-object v1, v6, Lt4/b$g;->b:Lz3/r;

    :cond_ab
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(ILC3/K;)Lt4/b$c;
    .locals 10

    .line 1
    add-int/lit8 p0, p0, 0xc

    .line 2
    .line 3
    invoke-virtual {p1, p0}, LC3/K;->N(I)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    invoke-virtual {p1, p0}, LC3/K;->O(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lt4/b;->d(LC3/K;)I

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-virtual {p1, v0}, LC3/K;->O(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, LC3/K;->A()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    and-int/lit16 v2, v1, 0x80

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LC3/K;->O(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    and-int/lit8 v2, v1, 0x40

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, LC3/K;->A()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p1, v2}, LC3/K;->O(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    and-int/lit8 v1, v1, 0x20

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1, v0}, LC3/K;->O(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1, p0}, LC3/K;->O(I)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, Lt4/b;->d(LC3/K;)I

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, LC3/K;->A()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, Lz3/A;->e(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v0, "audio/mpeg"

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    const-string v0, "audio/vnd.dts"

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_6

    .line 75
    .line 76
    const-string v0, "audio/vnd.dts.hd"

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    const/4 v0, 0x4

    .line 86
    invoke-virtual {p1, v0}, LC3/K;->O(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, LC3/K;->C()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    invoke-virtual {p1}, LC3/K;->C()J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    invoke-virtual {p1, p0}, LC3/K;->O(I)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, Lt4/b;->d(LC3/K;)I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    move-wide v4, v3

    .line 105
    new-array v3, p0, [B

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    invoke-virtual {p1, v3, v6, p0}, LC3/K;->k([BII)V

    .line 109
    .line 110
    .line 111
    move-wide p0, v0

    .line 112
    new-instance v1, Lt4/b$c;

    .line 113
    .line 114
    const-wide/16 v6, 0x0

    .line 115
    .line 116
    cmp-long v0, v4, v6

    .line 117
    .line 118
    const-wide/16 v8, -0x1

    .line 119
    .line 120
    if-lez v0, :cond_4

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    move-wide v4, v8

    .line 124
    :goto_0
    cmp-long v0, p0, v6

    .line 125
    .line 126
    if-lez v0, :cond_5

    .line 127
    .line 128
    move-wide v6, p0

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    move-wide v6, v8

    .line 131
    :goto_1
    invoke-direct/range {v1 .. v7}, Lt4/b$c;-><init>(Ljava/lang/String;[BJJ)V

    .line 132
    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_6
    :goto_2
    new-instance v1, Lt4/b$c;

    .line 136
    .line 137
    const-wide/16 v4, -0x1

    .line 138
    .line 139
    const-wide/16 v6, -0x1

    .line 140
    .line 141
    const/4 v3, 0x0

    .line 142
    invoke-direct/range {v1 .. v7}, Lt4/b$c;-><init>(Ljava/lang/String;[BJJ)V

    .line 143
    .line 144
    .line 145
    return-object v1
.end method

.method public static d(LC3/K;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, LC3/K;->A()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x7f

    .line 6
    .line 7
    :goto_0
    const/16 v2, 0x80

    .line 8
    .line 9
    and-int/2addr v0, v2

    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LC3/K;->A()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    shl-int/lit8 v1, v1, 0x7

    .line 17
    .line 18
    and-int/lit8 v2, v0, 0x7f

    .line 19
    .line 20
    or-int/2addr v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v1
.end method

.method public static e(I)I
    .locals 0

    .line 1
    shr-int/lit8 p0, p0, 0x18

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    return p0
.end method

.method public static f(LD3/d$a;)Lz3/z;
    .locals 14

    .line 1
    const v0, 0x68646c72    # 4.3148E24f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, LD3/d$a;->c(I)LD3/d$b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x6b657973

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, LD3/d$a;->c(I)LD3/d$b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const v2, 0x696c7374

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, LD3/d$a;->c(I)LD3/d$b;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_8

    .line 24
    .line 25
    if-eqz v1, :cond_8

    .line 26
    .line 27
    if-eqz p0, :cond_8

    .line 28
    .line 29
    iget-object v0, v0, LD3/d$b;->b:LC3/K;

    .line 30
    .line 31
    const/16 v3, 0x10

    .line 32
    .line 33
    invoke-virtual {v0, v3}, LC3/K;->N(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LC3/K;->m()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const v3, 0x6d647461

    .line 41
    .line 42
    .line 43
    if-eq v0, v3, :cond_0

    .line 44
    .line 45
    goto/16 :goto_6

    .line 46
    .line 47
    :cond_0
    iget-object v0, v1, LD3/d$b;->b:LC3/K;

    .line 48
    .line 49
    const/16 v1, 0xc

    .line 50
    .line 51
    invoke-virtual {v0, v1}, LC3/K;->N(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, LC3/K;->m()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    new-array v3, v1, [Ljava/lang/String;

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    move v5, v4

    .line 62
    :goto_0
    const/16 v6, 0x8

    .line 63
    .line 64
    if-ge v5, v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {v0}, LC3/K;->m()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    const/4 v8, 0x4

    .line 71
    invoke-virtual {v0, v8}, LC3/K;->O(I)V

    .line 72
    .line 73
    .line 74
    sub-int/2addr v7, v6

    .line 75
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 76
    .line 77
    invoke-virtual {v0, v7, v6}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    aput-object v6, v3, v5

    .line 82
    .line 83
    add-int/lit8 v5, v5, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    iget-object p0, p0, LD3/d$b;->b:LC3/K;

    .line 87
    .line 88
    invoke-virtual {p0, v6}, LC3/K;->N(I)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    :goto_1
    invoke-virtual {p0}, LC3/K;->a()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-le v5, v6, :cond_6

    .line 101
    .line 102
    iget v5, p0, LC3/K;->b:I

    .line 103
    .line 104
    invoke-virtual {p0}, LC3/K;->m()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    invoke-virtual {p0}, LC3/K;->m()I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    add-int/lit8 v8, v8, -0x1

    .line 113
    .line 114
    if-ltz v8, :cond_4

    .line 115
    .line 116
    if-ge v8, v1, :cond_4

    .line 117
    .line 118
    aget-object v8, v3, v8

    .line 119
    .line 120
    add-int v9, v5, v7

    .line 121
    .line 122
    :goto_2
    iget v10, p0, LC3/K;->b:I

    .line 123
    .line 124
    if-ge v10, v9, :cond_3

    .line 125
    .line 126
    invoke-virtual {p0}, LC3/K;->m()I

    .line 127
    .line 128
    .line 129
    move-result v11

    .line 130
    invoke-virtual {p0}, LC3/K;->m()I

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    const v13, 0x64617461

    .line 135
    .line 136
    .line 137
    if-ne v12, v13, :cond_2

    .line 138
    .line 139
    invoke-virtual {p0}, LC3/K;->m()I

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    invoke-virtual {p0}, LC3/K;->m()I

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    add-int/lit8 v11, v11, -0x10

    .line 148
    .line 149
    new-array v12, v11, [B

    .line 150
    .line 151
    invoke-virtual {p0, v12, v4, v11}, LC3/K;->k([BII)V

    .line 152
    .line 153
    .line 154
    :try_start_0
    new-instance v11, LD3/b;

    .line 155
    .line 156
    invoke-direct {v11, v8, v12, v10, v9}, LD3/b;-><init>(Ljava/lang/String;[BII)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :catch_0
    const-string v9, "Failed to parse metadata entry with key: "

    .line 161
    .line 162
    invoke-static {v9, v8}, LC3/k;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_2
    add-int/2addr v10, v11

    .line 167
    invoke-virtual {p0, v10}, LC3/K;->N(I)V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_3
    :goto_3
    move-object v11, v2

    .line 172
    :goto_4
    if-eqz v11, :cond_5

    .line 173
    .line 174
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_4
    const-string v9, "Skipped metadata with unknown key index: "

    .line 179
    .line 180
    invoke-static {v8, v9}, LA3/f;->f(ILjava/lang/String;)V

    .line 181
    .line 182
    .line 183
    :cond_5
    :goto_5
    add-int/2addr v5, v7

    .line 184
    invoke-virtual {p0, v5}, LC3/K;->N(I)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-eqz p0, :cond_7

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_7
    new-instance v2, Lz3/z;

    .line 196
    .line 197
    invoke-direct {v2, v0}, Lz3/z;-><init>(Ljava/util/List;)V

    .line 198
    .line 199
    .line 200
    :cond_8
    :goto_6
    return-object v2
.end method

.method public static g(LC3/K;)LD3/f;
    .locals 11

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LC3/K;->N(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LC3/K;->m()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Lt4/b;->e(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, LC3/K;->C()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p0}, LC3/K;->C()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    :goto_0
    move-wide v5, v0

    .line 25
    move-wide v7, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, LC3/K;->u()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p0}, LC3/K;->u()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    goto :goto_0

    .line 36
    :goto_1
    invoke-virtual {p0}, LC3/K;->C()J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    new-instance v4, LD3/f;

    .line 41
    .line 42
    invoke-direct/range {v4 .. v10}, LD3/f;-><init>(JJJ)V

    .line 43
    .line 44
    .line 45
    return-object v4
.end method

.method public static h(LC3/K;II)Landroid/util/Pair;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC3/K;",
            "II)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Lt4/m;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LC3/K;->b:I

    .line 4
    .line 5
    :goto_0
    sub-int v2, v1, p1

    .line 6
    .line 7
    move/from16 v4, p2

    .line 8
    .line 9
    if-ge v2, v4, :cond_10

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LC3/K;->N(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LC3/K;->m()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-lez v2, :cond_0

    .line 21
    .line 22
    move v7, v6

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move v7, v5

    .line 25
    :goto_1
    const-string v8, "childAtomSize must be positive"

    .line 26
    .line 27
    invoke-static {v8, v7}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LC3/K;->m()I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    const v8, 0x73696e66

    .line 35
    .line 36
    .line 37
    if-ne v7, v8, :cond_f

    .line 38
    .line 39
    add-int/lit8 v7, v1, 0x8

    .line 40
    .line 41
    const/4 v8, -0x1

    .line 42
    move v12, v5

    .line 43
    move v9, v8

    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    :goto_2
    sub-int v13, v7, v1

    .line 47
    .line 48
    const/4 v14, 0x4

    .line 49
    if-ge v13, v2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0, v7}, LC3/K;->N(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, LC3/K;->m()I

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    invoke-virtual {v0}, LC3/K;->m()I

    .line 59
    .line 60
    .line 61
    move-result v15

    .line 62
    const/16 v16, 0x0

    .line 63
    .line 64
    const v3, 0x66726d61

    .line 65
    .line 66
    .line 67
    if-ne v15, v3, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0}, LC3/K;->m()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    goto :goto_3

    .line 78
    :cond_1
    const v3, 0x7363686d

    .line 79
    .line 80
    .line 81
    if-ne v15, v3, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0, v14}, LC3/K;->O(I)V

    .line 84
    .line 85
    .line 86
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 87
    .line 88
    invoke-virtual {v0, v14, v3}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    const v3, 0x73636869

    .line 94
    .line 95
    .line 96
    if-ne v15, v3, :cond_3

    .line 97
    .line 98
    move v9, v7

    .line 99
    move v12, v13

    .line 100
    :cond_3
    :goto_3
    add-int/2addr v7, v13

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    const/16 v16, 0x0

    .line 103
    .line 104
    const-string v3, "cenc"

    .line 105
    .line 106
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_6

    .line 111
    .line 112
    const-string v3, "cbc1"

    .line 113
    .line 114
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_6

    .line 119
    .line 120
    const-string v3, "cens"

    .line 121
    .line 122
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_6

    .line 127
    .line 128
    const-string v3, "cbcs"

    .line 129
    .line 130
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_5

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_5
    move-object/from16 v3, v16

    .line 138
    .line 139
    goto/16 :goto_b

    .line 140
    .line 141
    :cond_6
    :goto_4
    if-eqz v10, :cond_7

    .line 142
    .line 143
    move v3, v6

    .line 144
    goto :goto_5

    .line 145
    :cond_7
    move v3, v5

    .line 146
    :goto_5
    const-string v7, "frma atom is mandatory"

    .line 147
    .line 148
    invoke-static {v7, v3}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    if-eq v9, v8, :cond_8

    .line 152
    .line 153
    move v3, v6

    .line 154
    goto :goto_6

    .line 155
    :cond_8
    move v3, v5

    .line 156
    :goto_6
    const-string v7, "schi atom is mandatory"

    .line 157
    .line 158
    invoke-static {v7, v3}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 159
    .line 160
    .line 161
    add-int/lit8 v3, v9, 0x8

    .line 162
    .line 163
    :goto_7
    sub-int v7, v3, v9

    .line 164
    .line 165
    if-ge v7, v12, :cond_d

    .line 166
    .line 167
    invoke-virtual {v0, v3}, LC3/K;->N(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, LC3/K;->m()I

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    invoke-virtual {v0}, LC3/K;->m()I

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    const v13, 0x74656e63

    .line 179
    .line 180
    .line 181
    if-ne v8, v13, :cond_c

    .line 182
    .line 183
    invoke-virtual {v0}, LC3/K;->m()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    invoke-static {v3}, Lt4/b;->e(I)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-virtual {v0, v6}, LC3/K;->O(I)V

    .line 192
    .line 193
    .line 194
    if-nez v3, :cond_9

    .line 195
    .line 196
    invoke-virtual {v0, v6}, LC3/K;->O(I)V

    .line 197
    .line 198
    .line 199
    move v14, v5

    .line 200
    move v15, v14

    .line 201
    goto :goto_8

    .line 202
    :cond_9
    invoke-virtual {v0}, LC3/K;->A()I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    and-int/lit16 v7, v3, 0xf0

    .line 207
    .line 208
    shr-int/2addr v7, v14

    .line 209
    and-int/lit8 v3, v3, 0xf

    .line 210
    .line 211
    move v15, v3

    .line 212
    move v14, v7

    .line 213
    :goto_8
    invoke-virtual {v0}, LC3/K;->A()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-ne v3, v6, :cond_a

    .line 218
    .line 219
    move-object v3, v10

    .line 220
    move v10, v6

    .line 221
    goto :goto_9

    .line 222
    :cond_a
    move-object v3, v10

    .line 223
    move v10, v5

    .line 224
    :goto_9
    invoke-virtual {v0}, LC3/K;->A()I

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    const/16 v7, 0x10

    .line 229
    .line 230
    new-array v13, v7, [B

    .line 231
    .line 232
    invoke-virtual {v0, v13, v5, v7}, LC3/K;->k([BII)V

    .line 233
    .line 234
    .line 235
    if-eqz v10, :cond_b

    .line 236
    .line 237
    if-nez v12, :cond_b

    .line 238
    .line 239
    invoke-virtual {v0}, LC3/K;->A()I

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    new-array v8, v7, [B

    .line 244
    .line 245
    invoke-virtual {v0, v8, v5, v7}, LC3/K;->k([BII)V

    .line 246
    .line 247
    .line 248
    move-object/from16 v16, v8

    .line 249
    .line 250
    :cond_b
    new-instance v9, Lt4/m;

    .line 251
    .line 252
    move-object v8, v3

    .line 253
    invoke-direct/range {v9 .. v16}, Lt4/m;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 254
    .line 255
    .line 256
    move-object v3, v9

    .line 257
    goto :goto_a

    .line 258
    :cond_c
    move-object v8, v10

    .line 259
    add-int/2addr v3, v7

    .line 260
    goto :goto_7

    .line 261
    :cond_d
    move-object v8, v10

    .line 262
    move-object/from16 v3, v16

    .line 263
    .line 264
    :goto_a
    if-eqz v3, :cond_e

    .line 265
    .line 266
    move v5, v6

    .line 267
    :cond_e
    const-string v6, "tenc atom is mandatory"

    .line 268
    .line 269
    invoke-static {v6, v5}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 270
    .line 271
    .line 272
    sget v5, LC3/d0;->a:I

    .line 273
    .line 274
    invoke-static {v8, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    :goto_b
    if-eqz v3, :cond_f

    .line 279
    .line 280
    return-object v3

    .line 281
    :cond_f
    add-int/2addr v1, v2

    .line 282
    goto/16 :goto_0

    .line 283
    .line 284
    :cond_10
    const/16 v16, 0x0

    .line 285
    .line 286
    return-object v16
.end method

.method public static i(LD3/d$a;LZ3/z;JLz3/p;ZZLTf/e;Z)Ljava/util/ArrayList;
    .locals 62
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    move-object/from16 v0, p0

    const/16 v2, 0xa

    const/16 v3, 0x8

    const/4 v4, 0x4

    const/16 v8, 0x10

    const/4 v9, -0x1

    .line 1
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    const/4 v13, 0x0

    .line 2
    :goto_0
    iget-object v14, v0, LD3/d$a;->d:Ljava/util/ArrayList;

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v15

    if-ge v13, v15, :cond_91

    .line 3
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LD3/d$a;

    .line 4
    iget v15, v14, LD3/d;->a:I

    const/16 v16, 0x5

    const v5, 0x7472616b

    if-eq v15, v5, :cond_0

    move/from16 v46, v2

    move/from16 v47, v4

    move/from16 v45, v8

    move/from16 v48, v9

    move-object v1, v11

    move/from16 v52, v13

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v38, 0x3

    goto/16 :goto_6c

    :cond_0
    const v5, 0x6d766864

    .line 5
    invoke-virtual {v0, v5}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v5

    .line 6
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v15, 0x6d646961

    const/16 v17, 0x1

    .line 7
    invoke-virtual {v14, v15}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v10

    .line 8
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v15, 0x68646c72    # 4.3148E24f

    .line 9
    invoke-virtual {v10, v15}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v15

    .line 10
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v15, v15, LD3/d$b;->b:LC3/K;

    invoke-virtual {v15, v8}, LC3/K;->N(I)V

    .line 12
    invoke-virtual {v15}, LC3/K;->m()I

    move-result v15

    const/16 v19, 0x0

    const v12, 0x736f756e

    if-ne v15, v12, :cond_1

    move/from16 v12, v17

    goto :goto_2

    :cond_1
    const v12, 0x76696465

    if-ne v15, v12, :cond_2

    const/4 v12, 0x2

    goto :goto_2

    :cond_2
    const v12, 0x74657874

    if-eq v15, v12, :cond_5

    const v12, 0x7362746c

    if-eq v15, v12, :cond_5

    const v12, 0x73756274

    if-eq v15, v12, :cond_5

    const v12, 0x636c6370

    if-eq v15, v12, :cond_5

    const v12, 0x73756270

    if-ne v15, v12, :cond_3

    goto :goto_1

    :cond_3
    const v12, 0x6d657461

    if-ne v15, v12, :cond_4

    move/from16 v12, v16

    goto :goto_2

    :cond_4
    move v12, v9

    goto :goto_2

    :cond_5
    :goto_1
    const/4 v12, 0x3

    :goto_2
    const-wide/16 v41, 0x0

    if-ne v12, v9, :cond_6

    move-object/from16 v0, p7

    move/from16 v46, v2

    move v10, v3

    move/from16 v45, v8

    move/from16 v52, v13

    const/4 v6, 0x0

    const/16 v38, 0x3

    goto/16 :goto_2e

    :cond_6
    const v7, 0x746b6864

    .line 13
    invoke-virtual {v14, v7}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v7

    .line 14
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    iget-object v7, v7, LD3/d$b;->b:LC3/K;

    invoke-virtual {v7, v3}, LC3/K;->N(I)V

    .line 16
    invoke-virtual {v7}, LC3/K;->m()I

    move-result v20

    .line 17
    invoke-static/range {v20 .. v20}, Lt4/b;->e(I)I

    move-result v20

    if-nez v20, :cond_7

    move v6, v3

    goto :goto_3

    :cond_7
    move v6, v8

    .line 18
    :goto_3
    invoke-virtual {v7, v6}, LC3/K;->O(I)V

    .line 19
    invoke-virtual {v7}, LC3/K;->m()I

    move-result v25

    .line 20
    invoke-virtual {v7, v4}, LC3/K;->O(I)V

    .line 21
    iget v6, v7, LC3/K;->b:I

    if-nez v20, :cond_8

    move v3, v4

    :cond_8
    move/from16 v15, v19

    :goto_4
    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v15, v3, :cond_b

    .line 22
    iget-object v8, v7, LC3/K;->a:[B

    add-int v23, v6, v15

    .line 23
    aget-byte v8, v8, v23

    if-eq v8, v9, :cond_a

    if-nez v20, :cond_9

    .line 24
    invoke-virtual {v7}, LC3/K;->C()J

    move-result-wide v23

    goto :goto_5

    :cond_9
    invoke-virtual {v7}, LC3/K;->G()J

    move-result-wide v23

    :goto_5
    cmp-long v3, v23, v41

    if-nez v3, :cond_c

    :goto_6
    move-wide/from16 v23, v21

    goto :goto_7

    :cond_a
    add-int/lit8 v15, v15, 0x1

    const/16 v8, 0x10

    goto :goto_4

    .line 25
    :cond_b
    invoke-virtual {v7, v3}, LC3/K;->O(I)V

    goto :goto_6

    .line 26
    :cond_c
    :goto_7
    invoke-virtual {v7, v2}, LC3/K;->O(I)V

    .line 27
    invoke-virtual {v7}, LC3/K;->H()I

    move-result v3

    .line 28
    invoke-virtual {v7, v4}, LC3/K;->O(I)V

    .line 29
    invoke-virtual {v7}, LC3/K;->m()I

    move-result v6

    .line 30
    invoke-virtual {v7}, LC3/K;->m()I

    move-result v8

    .line 31
    invoke-virtual {v7, v4}, LC3/K;->O(I)V

    .line 32
    invoke-virtual {v7}, LC3/K;->m()I

    move-result v15

    move/from16 v46, v2

    .line 33
    invoke-virtual {v7}, LC3/K;->m()I

    move-result v2

    const/high16 v4, -0x10000

    const/high16 v9, 0x10000

    if-nez v6, :cond_e

    if-ne v8, v9, :cond_e

    if-eq v15, v4, :cond_d

    if-ne v15, v9, :cond_e

    :cond_d
    if-nez v2, :cond_e

    const/16 v2, 0x5a

    :goto_8
    const/16 v4, 0x10

    goto :goto_9

    :cond_e
    if-nez v6, :cond_10

    if-ne v8, v4, :cond_10

    if-eq v15, v9, :cond_f

    if-ne v15, v4, :cond_10

    :cond_f
    if-nez v2, :cond_10

    const/16 v2, 0x10e

    goto :goto_8

    :cond_10
    if-eq v6, v4, :cond_11

    if-ne v6, v9, :cond_12

    :cond_11
    if-nez v8, :cond_12

    if-nez v15, :cond_12

    if-ne v2, v4, :cond_12

    const/16 v2, 0xb4

    goto :goto_8

    :cond_12
    move/from16 v2, v19

    goto :goto_8

    .line 34
    :goto_9
    invoke-virtual {v7, v4}, LC3/K;->O(I)V

    .line 35
    invoke-virtual {v7}, LC3/K;->x()S

    move-result v4

    const/4 v6, 0x2

    .line 36
    invoke-virtual {v7, v6}, LC3/K;->O(I)V

    .line 37
    invoke-virtual {v7}, LC3/K;->x()S

    move-result v6

    cmp-long v7, p2, v21

    if-nez v7, :cond_13

    move-wide/from16 v26, v23

    goto :goto_a

    :cond_13
    move-wide/from16 v26, p2

    .line 38
    :goto_a
    iget-object v5, v5, LD3/d$b;->b:LC3/K;

    invoke-static {v5}, Lt4/b;->g(LC3/K;)LD3/f;

    move-result-object v5

    cmp-long v7, v26, v21

    .line 39
    iget-wide v8, v5, LD3/f;->c:J

    if-nez v7, :cond_14

    move-wide/from16 v31, v8

    move-wide/from16 v7, v21

    :goto_b
    const v5, 0x6d696e66

    goto :goto_c

    .line 40
    :cond_14
    sget v5, LC3/d0;->a:I

    .line 41
    sget-object v32, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v28, 0xf4240

    move-wide/from16 v30, v8

    invoke-static/range {v26 .. v32}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v7

    move-wide/from16 v31, v30

    goto :goto_b

    .line 42
    :goto_c
    invoke-virtual {v10, v5}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v9

    .line 43
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x7374626c

    .line 44
    invoke-virtual {v9, v5}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v9

    .line 45
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x6d646864

    .line 46
    invoke-virtual {v10, v5}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v5

    .line 47
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    iget-object v5, v5, LD3/d$b;->b:LC3/K;

    const/16 v10, 0x8

    invoke-virtual {v5, v10}, LC3/K;->N(I)V

    .line 49
    invoke-virtual {v5}, LC3/K;->m()I

    move-result v10

    .line 50
    invoke-static {v10}, Lt4/b;->e(I)I

    move-result v10

    if-nez v10, :cond_15

    const/16 v15, 0x8

    goto :goto_d

    :cond_15
    const/16 v15, 0x10

    .line 51
    :goto_d
    invoke-virtual {v5, v15}, LC3/K;->O(I)V

    .line 52
    invoke-virtual {v5}, LC3/K;->C()J

    move-result-wide v23

    .line 53
    iget v15, v5, LC3/K;->b:I

    if-nez v10, :cond_16

    const/4 v0, 0x4

    goto :goto_e

    :cond_16
    const/16 v0, 0x8

    :goto_e
    move/from16 v20, v2

    move/from16 v2, v19

    :goto_f
    if-ge v2, v0, :cond_1a

    move/from16 v26, v2

    .line 54
    iget-object v2, v5, LC3/K;->a:[B

    add-int v27, v15, v26

    .line 55
    aget-byte v2, v2, v27

    move-wide/from16 v33, v7

    const/4 v7, -0x1

    if-eq v2, v7, :cond_19

    if-nez v10, :cond_17

    .line 56
    invoke-virtual {v5}, LC3/K;->C()J

    move-result-wide v7

    :goto_10
    move-wide/from16 v49, v7

    goto :goto_11

    :cond_17
    invoke-virtual {v5}, LC3/K;->G()J

    move-result-wide v7

    goto :goto_10

    :goto_11
    cmp-long v0, v49, v41

    if-nez v0, :cond_18

    move-wide/from16 v7, v21

    move-wide/from16 v53, v23

    goto :goto_13

    .line 57
    :cond_18
    sget v0, LC3/d0;->a:I

    .line 58
    sget-object v55, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v51, 0xf4240

    move-wide/from16 v53, v23

    invoke-static/range {v49 .. v55}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v21

    :goto_12
    move-wide/from16 v7, v21

    goto :goto_13

    :cond_19
    move-wide/from16 v53, v23

    add-int/lit8 v2, v26, 0x1

    move-wide/from16 v7, v33

    goto :goto_f

    :cond_1a
    move-wide/from16 v33, v7

    move-wide/from16 v53, v23

    .line 59
    invoke-virtual {v5, v0}, LC3/K;->O(I)V

    goto :goto_12

    .line 60
    :goto_13
    invoke-virtual {v5}, LC3/K;->H()I

    move-result v0

    shr-int/lit8 v2, v0, 0xa

    and-int/lit8 v2, v2, 0x1f

    add-int/lit8 v2, v2, 0x60

    int-to-char v2, v2

    shr-int/lit8 v5, v0, 0x5

    and-int/lit8 v5, v5, 0x1f

    add-int/lit8 v5, v5, 0x60

    int-to-char v5, v5

    and-int/lit8 v0, v0, 0x1f

    add-int/lit8 v0, v0, 0x60

    int-to-char v0, v0

    const/4 v10, 0x3

    .line 61
    new-array v15, v10, [C

    aput-char v2, v15, v19

    aput-char v5, v15, v17

    const/16 v39, 0x2

    aput-char v0, v15, v39

    move/from16 v0, v19

    :goto_14
    if-ge v0, v10, :cond_1d

    .line 62
    aget-char v2, v15, v0

    const/16 v5, 0x61

    if-lt v2, v5, :cond_1c

    const/16 v5, 0x7a

    if-le v2, v5, :cond_1b

    goto :goto_15

    :cond_1b
    add-int/lit8 v0, v0, 0x1

    const/4 v10, 0x3

    goto :goto_14

    :cond_1c
    :goto_15
    const/4 v0, 0x0

    goto :goto_16

    .line 63
    :cond_1d
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v15}, Ljava/lang/String;-><init>([C)V

    :goto_16
    const v2, 0x73747364

    .line 64
    invoke-virtual {v9, v2}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v2

    if-nez v2, :cond_1e

    .line 65
    const-string v0, "Ignoring track where sample table (stbl) box is missing a sample description (stsd)."

    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    move-object/from16 v0, p7

    move/from16 v52, v13

    const/4 v6, 0x0

    const/16 v10, 0x8

    const/16 v38, 0x3

    const/16 v45, 0x10

    goto/16 :goto_2e

    .line 66
    :cond_1e
    iget-object v2, v2, LD3/d$b;->b:LC3/K;

    const/16 v5, 0xc

    invoke-virtual {v2, v5}, LC3/K;->N(I)V

    .line 67
    invoke-virtual {v2}, LC3/K;->m()I

    move-result v5

    .line 68
    new-instance v9, Lt4/b$g;

    invoke-direct {v9, v5}, Lt4/b$g;-><init>(I)V

    move/from16 v10, v19

    :goto_17
    if-ge v10, v5, :cond_34

    .line 69
    iget v15, v2, LC3/K;->b:I

    .line 70
    invoke-virtual {v2}, LC3/K;->m()I

    move-result v24

    move/from16 v35, v5

    if-lez v24, :cond_1f

    move/from16 v5, v17

    :goto_18
    move-wide/from16 v49, v7

    goto :goto_19

    :cond_1f
    move/from16 v5, v19

    goto :goto_18

    .line 71
    :goto_19
    const-string v7, "childAtomSize must be positive"

    invoke-static {v7, v5}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 72
    invoke-virtual {v2}, LC3/K;->m()I

    move-result v5

    const v7, 0x61766331

    if-eq v5, v7, :cond_33

    const v7, 0x61766333

    if-eq v5, v7, :cond_33

    const v7, 0x656e6376

    if-eq v5, v7, :cond_33

    const v7, 0x6d317620

    if-eq v5, v7, :cond_33

    const v7, 0x6d703476

    if-eq v5, v7, :cond_33

    const v7, 0x68766331

    if-eq v5, v7, :cond_33

    const v7, 0x68657631

    if-eq v5, v7, :cond_33

    const v7, 0x76766331

    if-eq v5, v7, :cond_33

    const v7, 0x76766931

    if-eq v5, v7, :cond_33

    const v7, 0x73323633

    if-eq v5, v7, :cond_33

    const v7, 0x48323633

    if-eq v5, v7, :cond_33

    const v7, 0x68323633

    if-eq v5, v7, :cond_33

    const v7, 0x76703038

    if-eq v5, v7, :cond_33

    const v7, 0x76703039

    if-eq v5, v7, :cond_33

    const v7, 0x61763031

    if-eq v5, v7, :cond_33

    const v7, 0x64766176

    if-eq v5, v7, :cond_33

    const v7, 0x64766131

    if-eq v5, v7, :cond_33

    const v7, 0x64766865

    if-eq v5, v7, :cond_33

    const v7, 0x64766831

    if-eq v5, v7, :cond_33

    const v7, 0x61707631

    if-eq v5, v7, :cond_33

    const v7, 0x64617631

    if-ne v5, v7, :cond_20

    move-object/from16 v28, p4

    move-object/from16 v26, v0

    move-object/from16 v21, v2

    move/from16 v22, v5

    move-object/from16 v29, v9

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move/from16 v23, v15

    move/from16 v27, v20

    const/16 v38, 0x3

    const/16 v45, 0x10

    goto/16 :goto_26

    :cond_20
    const v7, 0x6d703461

    if-eq v5, v7, :cond_32

    const v7, 0x656e6361

    if-eq v5, v7, :cond_32

    const v7, 0x61632d33

    if-eq v5, v7, :cond_32

    const v7, 0x65632d33

    if-eq v5, v7, :cond_32

    const v7, 0x61632d34

    if-eq v5, v7, :cond_32

    const v7, 0x6d6c7061

    if-eq v5, v7, :cond_32

    const v7, 0x64747363

    if-eq v5, v7, :cond_32

    const v7, 0x64747365

    if-eq v5, v7, :cond_32

    const v7, 0x64747368

    if-eq v5, v7, :cond_32

    const v7, 0x6474736c

    if-eq v5, v7, :cond_32

    const v7, 0x64747378

    if-eq v5, v7, :cond_32

    const v7, 0x73616d72

    if-eq v5, v7, :cond_32

    const v7, 0x73617762

    if-eq v5, v7, :cond_32

    const v7, 0x6c70636d

    if-eq v5, v7, :cond_32

    const v7, 0x736f7774

    if-eq v5, v7, :cond_32

    const v7, 0x74776f73

    if-eq v5, v7, :cond_32

    const v7, 0x2e6d7032

    if-eq v5, v7, :cond_32

    const v7, 0x2e6d7033

    if-eq v5, v7, :cond_32

    const v7, 0x6d686131

    if-eq v5, v7, :cond_32

    const v7, 0x6d686d31

    if-eq v5, v7, :cond_32

    const v7, 0x616c6163

    if-eq v5, v7, :cond_32

    const v7, 0x616c6177

    if-eq v5, v7, :cond_32

    const v7, 0x756c6177

    if-eq v5, v7, :cond_32

    const v7, 0x4f707573

    if-eq v5, v7, :cond_32

    const v7, 0x664c6143

    if-eq v5, v7, :cond_32

    const v7, 0x69616d66

    if-eq v5, v7, :cond_32

    const v7, 0x6970636d

    if-eq v5, v7, :cond_32

    const v7, 0x6670636d

    if-ne v5, v7, :cond_21

    move-object/from16 v28, p4

    move/from16 v27, p6

    move-object/from16 v26, v0

    move-object/from16 v21, v2

    move/from16 v22, v5

    move-object/from16 v29, v9

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move/from16 v23, v15

    const/16 v38, 0x3

    const/16 v45, 0x10

    goto/16 :goto_24

    :cond_21
    const v7, 0x74783367

    const v8, 0x54544d4c

    if-eq v5, v8, :cond_22

    if-eq v5, v7, :cond_22

    const v7, 0x77767474

    if-eq v5, v7, :cond_22

    const v7, 0x73747070

    if-eq v5, v7, :cond_22

    const v7, 0x63363038

    if-eq v5, v7, :cond_22

    const v7, 0x6d703473

    if-ne v5, v7, :cond_23

    :cond_22
    const/16 v45, 0x10

    goto :goto_1b

    :cond_23
    const v7, 0x6d657474

    if-ne v5, v7, :cond_25

    const/16 v45, 0x10

    add-int/lit8 v8, v15, 0x10

    .line 73
    invoke-virtual {v2, v8}, LC3/K;->N(I)V

    if-ne v5, v7, :cond_24

    .line 74
    invoke-virtual {v2}, LC3/K;->v()Ljava/lang/String;

    .line 75
    invoke-virtual {v2}, LC3/K;->v()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_24

    .line 76
    new-instance v7, Lz3/r$a;

    invoke-direct {v7}, Lz3/r$a;-><init>()V

    .line 77
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, Lz3/r$a;->a:Ljava/lang/String;

    .line 78
    invoke-static {v5}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lz3/r$a;->n:Ljava/lang/String;

    .line 79
    new-instance v5, Lz3/r;

    invoke-direct {v5, v7}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 80
    iput-object v5, v9, Lt4/b$g;->b:Lz3/r;

    :cond_24
    :goto_1a
    move-object/from16 v26, v0

    move-object v0, v2

    move-object v2, v9

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move/from16 v23, v15

    move/from16 v27, v20

    const/16 v38, 0x3

    const/16 v45, 0x10

    goto/16 :goto_27

    :cond_25
    const v7, 0x63616d6d

    if-ne v5, v7, :cond_24

    .line 81
    new-instance v5, Lz3/r$a;

    invoke-direct {v5}, Lz3/r$a;-><init>()V

    .line 82
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v5, Lz3/r$a;->a:Ljava/lang/String;

    .line 83
    const-string v7, "application/x-camera-motion"

    invoke-static {v7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v5, Lz3/r$a;->n:Ljava/lang/String;

    .line 84
    new-instance v7, Lz3/r;

    invoke-direct {v7, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 85
    iput-object v7, v9, Lt4/b$g;->b:Lz3/r;

    goto :goto_1a

    :goto_1b
    add-int/lit8 v7, v15, 0x10

    .line 86
    invoke-virtual {v2, v7}, LC3/K;->N(I)V

    .line 87
    const-string v7, "application/ttml+xml"

    const-wide v28, 0x7fffffffffffffffL

    if-ne v5, v8, :cond_26

    move-object/from16 v21, v2

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move-wide/from16 v12, v28

    const/4 v5, 0x0

    const/16 v38, 0x3

    goto/16 :goto_22

    :cond_26
    const v8, 0x74783367

    if-ne v5, v8, :cond_27

    add-int/lit8 v5, v24, -0x10

    .line 88
    new-array v7, v5, [B

    move/from16 v8, v19

    .line 89
    invoke-virtual {v2, v7, v8, v5}, LC3/K;->k([BII)V

    .line 90
    invoke-static {v7}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v5

    .line 91
    const-string v7, "application/x-quicktime-tx3g"

    move-object/from16 v21, v2

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move-wide/from16 v12, v28

    :goto_1c
    const/16 v38, 0x3

    const/16 v45, 0x10

    goto/16 :goto_22

    :cond_27
    const v8, 0x77767474

    if-ne v5, v8, :cond_28

    .line 92
    const-string v7, "application/x-mp4-vtt"

    :goto_1d
    move-object/from16 v21, v2

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move-wide/from16 v12, v28

    :goto_1e
    const/4 v5, 0x0

    goto :goto_1c

    :cond_28
    const v8, 0x73747070

    if-ne v5, v8, :cond_29

    move-object/from16 v21, v2

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    move-wide/from16 v12, v41

    goto :goto_1e

    :cond_29
    const v7, 0x63363038

    if-ne v5, v7, :cond_2a

    move/from16 v7, v17

    .line 93
    iput v7, v9, Lt4/b$g;->d:I

    const-string v7, "application/x-mp4-cea-608"

    goto :goto_1d

    :cond_2a
    const v7, 0x6d703473

    if-ne v5, v7, :cond_31

    .line 94
    iget v5, v2, LC3/K;->b:I

    const/4 v7, 0x4

    .line 95
    invoke-virtual {v2, v7}, LC3/K;->O(I)V

    .line 96
    invoke-virtual {v2}, LC3/K;->m()I

    move-result v7

    const v8, 0x65736473

    if-ne v7, v8, :cond_2f

    .line 97
    invoke-static {v5, v2}, Lt4/b;->c(ILC3/K;)Lt4/b$c;

    move-result-object v5

    .line 98
    iget-object v5, v5, Lt4/b$c;->b:[B

    if-eqz v5, :cond_2b

    array-length v7, v5

    const/16 v8, 0x40

    if-eq v7, v8, :cond_2c

    :cond_2b
    move-object/from16 v21, v2

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    const/16 v38, 0x3

    const/16 v45, 0x10

    goto/16 :goto_23

    .line 99
    :cond_2c
    array-length v7, v5

    if-ne v7, v8, :cond_2d

    const/4 v7, 0x1

    goto :goto_1f

    :cond_2d
    const/4 v7, 0x0

    :goto_1f
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 100
    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0x10

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    move-object/from16 v21, v2

    const/4 v8, 0x0

    .line 101
    :goto_20
    array-length v2, v5

    const/16 v38, 0x3

    add-int/lit8 v2, v2, -0x3

    if-ge v8, v2, :cond_2e

    .line 102
    aget-byte v2, v5, v8

    const/16 v17, 0x1

    add-int/lit8 v22, v8, 0x1

    move-object/from16 v23, v5

    aget-byte v5, v23, v22

    const/16 v39, 0x2

    add-int/lit8 v22, v8, 0x2

    move/from16 v26, v8

    aget-byte v8, v23, v22

    add-int/lit8 v22, v26, 0x3

    move/from16 v30, v10

    aget-byte v10, v23, v22

    invoke-static {v2, v5, v8, v10}, LYf/b;->k1(BBBB)I

    move-result v2

    const/16 v45, 0x10

    shr-int/lit8 v5, v2, 0x10

    const/16 v8, 0xff

    and-int/2addr v5, v8

    const/16 v44, 0x8

    shr-int/lit8 v10, v2, 0x8

    and-int/2addr v10, v8

    and-int/2addr v2, v8

    add-int/lit8 v10, v10, -0x80

    const/16 v8, 0x36fb

    move/from16 v27, v2

    const/16 v2, 0x2710

    .line 103
    invoke-static {v10, v8, v2, v5}, LJ3/F;->a(IIII)I

    move-result v8

    add-int/lit8 v2, v27, -0x80

    move/from16 v51, v12

    mul-int/lit16 v12, v2, 0xd7f

    move/from16 v52, v13

    const/16 v13, 0x2710

    .line 104
    div-int/2addr v12, v13

    sub-int v12, v5, v12

    mul-int/lit16 v10, v10, 0x1c01

    div-int/2addr v10, v13

    sub-int/2addr v12, v10

    const/16 v10, 0x457e

    .line 105
    invoke-static {v2, v10, v13, v5}, LJ3/F;->a(IIII)I

    move-result v2

    const/4 v5, 0x0

    const/16 v10, 0xff

    .line 106
    invoke-static {v8, v5, v10}, LC3/d0;->j(III)I

    move-result v8

    const/16 v45, 0x10

    shl-int/lit8 v8, v8, 0x10

    .line 107
    invoke-static {v12, v5, v10}, LC3/d0;->j(III)I

    move-result v12

    const/16 v44, 0x8

    shl-int/lit8 v12, v12, 0x8

    or-int/2addr v8, v12

    .line 108
    invoke-static {v2, v5, v10}, LC3/d0;->j(III)I

    move-result v2

    or-int/2addr v2, v8

    .line 109
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v5, "%06x"

    invoke-static {v5, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v47, 0x4

    add-int/lit8 v8, v26, 0x4

    move-object/from16 v5, v23

    move/from16 v10, v30

    move/from16 v12, v51

    move/from16 v13, v52

    goto/16 :goto_20

    :cond_2e
    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    const/16 v45, 0x10

    .line 110
    const-string v2, "size: "

    const-string v5, "x"

    const-string v8, "\npalette: "

    .line 111
    invoke-static {v2, v4, v5, v6, v8}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 112
    new-instance v5, LTf/f;

    const-string v8, ", "

    invoke-direct {v5, v8}, LTf/f;-><init>(Ljava/lang/String;)V

    .line 113
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    .line 114
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v8, v7}, LTf/f;->a(Ljava/lang/StringBuilder;Ljava/util/Iterator;)V

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 115
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\n"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 116
    sget v5, LC3/d0;->a:I

    .line 117
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    .line 118
    invoke-static {v2}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v2

    const-string v5, "application/vobsub"

    move-object v7, v5

    move-object v5, v2

    goto :goto_21

    :cond_2f
    move-object/from16 v21, v2

    move/from16 v30, v10

    move/from16 v51, v12

    move/from16 v52, v13

    const/16 v38, 0x3

    const/16 v45, 0x10

    const/4 v5, 0x0

    const/4 v7, 0x0

    :goto_21
    move-wide/from16 v12, v28

    :goto_22
    if-eqz v7, :cond_30

    .line 119
    new-instance v2, Lz3/r$a;

    invoke-direct {v2}, Lz3/r$a;-><init>()V

    .line 120
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v8

    iput-object v8, v2, Lz3/r$a;->a:Ljava/lang/String;

    .line 121
    invoke-static {v7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v2, Lz3/r$a;->n:Ljava/lang/String;

    .line 122
    iput-object v0, v2, Lz3/r$a;->d:Ljava/lang/String;

    .line 123
    iput-wide v12, v2, Lz3/r$a;->s:J

    .line 124
    iput-object v5, v2, Lz3/r$a;->q:Ljava/util/List;

    .line 125
    new-instance v5, Lz3/r;

    invoke-direct {v5, v2}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 126
    iput-object v5, v9, Lt4/b$g;->b:Lz3/r;

    :cond_30
    :goto_23
    move-object/from16 v26, v0

    move-object v2, v9

    move/from16 v23, v15

    move/from16 v27, v20

    move-object/from16 v0, v21

    goto :goto_27

    .line 127
    :cond_31
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_32
    move/from16 v51, v12

    move/from16 v52, v13

    const/16 v38, 0x3

    const/16 v45, 0x10

    move-object/from16 v28, p4

    move/from16 v27, p6

    move-object/from16 v26, v0

    move-object/from16 v21, v2

    move/from16 v22, v5

    move-object/from16 v29, v9

    move/from16 v30, v10

    move/from16 v23, v15

    .line 128
    :goto_24
    invoke-static/range {v21 .. v30}, Lt4/b;->b(LC3/K;IIIILjava/lang/String;ZLz3/p;Lt4/b$g;I)V

    move/from16 v27, v20

    :goto_25
    move-object/from16 v0, v21

    move-object/from16 v2, v29

    goto :goto_27

    :cond_33
    move/from16 v51, v12

    move/from16 v52, v13

    const/16 v38, 0x3

    const/16 v45, 0x10

    move-object/from16 v28, p4

    move-object/from16 v26, v0

    move-object/from16 v21, v2

    move/from16 v22, v5

    move-object/from16 v29, v9

    move/from16 v30, v10

    move/from16 v23, v15

    move/from16 v27, v20

    .line 129
    :goto_26
    invoke-static/range {v21 .. v30}, Lt4/b;->k(LC3/K;IIIILjava/lang/String;ILz3/p;Lt4/b$g;I)V

    goto :goto_25

    :goto_27
    add-int v15, v23, v24

    .line 130
    invoke-virtual {v0, v15}, LC3/K;->N(I)V

    const/16 v17, 0x1

    add-int/lit8 v10, v30, 0x1

    move-object v9, v2

    move/from16 v20, v27

    move/from16 v5, v35

    move-wide/from16 v7, v49

    move/from16 v12, v51

    move/from16 v13, v52

    const/16 v17, 0x1

    const/16 v19, 0x0

    move-object v2, v0

    move-object/from16 v0, v26

    goto/16 :goto_17

    :cond_34
    move-wide/from16 v49, v7

    move-object v2, v9

    move/from16 v51, v12

    move/from16 v52, v13

    const/16 v38, 0x3

    const/16 v45, 0x10

    if-nez p5, :cond_3a

    const v0, 0x65647473

    .line 131
    invoke-virtual {v14, v0}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v0

    if-eqz v0, :cond_3a

    const v4, 0x656c7374

    .line 132
    invoke-virtual {v0, v4}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v0

    if-nez v0, :cond_35

    const/4 v0, 0x0

    const/16 v10, 0x8

    goto :goto_2b

    .line 133
    :cond_35
    iget-object v0, v0, LD3/d$b;->b:LC3/K;

    const/16 v10, 0x8

    invoke-virtual {v0, v10}, LC3/K;->N(I)V

    .line 134
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v4

    .line 135
    invoke-static {v4}, Lt4/b;->e(I)I

    move-result v4

    .line 136
    invoke-virtual {v0}, LC3/K;->E()I

    move-result v5

    .line 137
    new-array v6, v5, [J

    .line 138
    new-array v7, v5, [J

    const/4 v8, 0x0

    :goto_28
    if-ge v8, v5, :cond_39

    const/4 v9, 0x1

    if-ne v4, v9, :cond_36

    .line 139
    invoke-virtual {v0}, LC3/K;->G()J

    move-result-wide v12

    goto :goto_29

    :cond_36
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v12

    :goto_29
    aput-wide v12, v6, v8

    if-ne v4, v9, :cond_37

    .line 140
    invoke-virtual {v0}, LC3/K;->u()J

    move-result-wide v12

    goto :goto_2a

    :cond_37
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v12

    int-to-long v12, v12

    :goto_2a
    aput-wide v12, v7, v8

    .line 141
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v12

    if-ne v12, v9, :cond_38

    const/4 v12, 0x2

    .line 142
    invoke-virtual {v0, v12}, LC3/K;->O(I)V

    add-int/2addr v8, v9

    goto :goto_28

    .line 143
    :cond_38
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unsupported media rate."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 144
    :cond_39
    invoke-static {v6, v7}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v0

    :goto_2b
    if-eqz v0, :cond_3b

    .line 145
    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, [J

    .line 146
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, [J

    move-object/from16 v36, v0

    move-object/from16 v35, v4

    goto :goto_2c

    :cond_3a
    const/16 v10, 0x8

    :cond_3b
    const/16 v35, 0x0

    const/16 v36, 0x0

    .line 147
    :goto_2c
    iget-object v0, v2, Lt4/b$g;->b:Lz3/r;

    if-nez v0, :cond_3c

    move-object/from16 v0, p7

    const/4 v6, 0x0

    goto :goto_2e

    :cond_3c
    if-eqz v3, :cond_3e

    .line 148
    new-instance v4, LD3/c;

    .line 149
    invoke-direct {v4, v3}, LD3/c;-><init>(I)V

    .line 150
    invoke-virtual {v0}, Lz3/r;->a()Lz3/r$a;

    move-result-object v0

    .line 151
    iget-object v3, v2, Lt4/b$g;->b:Lz3/r;

    iget-object v3, v3, Lz3/r;->l:Lz3/z;

    if-eqz v3, :cond_3d

    const/4 v7, 0x1

    .line 152
    new-array v5, v7, [Lz3/z$a;

    const/16 v19, 0x0

    aput-object v4, v5, v19

    invoke-virtual {v3, v5}, Lz3/z;->a([Lz3/z$a;)Lz3/z;

    move-result-object v3

    goto :goto_2d

    :cond_3d
    const/4 v7, 0x1

    const/16 v19, 0x0

    .line 153
    new-instance v3, Lz3/z;

    new-array v5, v7, [Lz3/z$a;

    aput-object v4, v5, v19

    invoke-direct {v3, v5}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 154
    :goto_2d
    iput-object v3, v0, Lz3/r$a;->k:Lz3/z;

    .line 155
    new-instance v3, Lz3/r;

    invoke-direct {v3, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    move-object v0, v3

    .line 156
    :cond_3e
    new-instance v20, Lt4/l;

    .line 157
    iget v3, v2, Lt4/b$g;->d:I

    iget-object v4, v2, Lt4/b$g;->a:[Lt4/m;

    iget v2, v2, Lt4/b$g;->c:I

    move/from16 v21, v25

    move-wide/from16 v25, v31

    move-wide/from16 v27, v33

    move-wide/from16 v29, v49

    move/from16 v22, v51

    move-wide/from16 v23, v53

    move-object/from16 v31, v0

    move/from16 v34, v2

    move/from16 v32, v3

    move-object/from16 v33, v4

    invoke-direct/range {v20 .. v36}, Lt4/l;-><init>(IIJJJJLz3/r;I[Lt4/m;I[J[J)V

    move-object/from16 v0, p7

    move-object/from16 v6, v20

    .line 158
    :goto_2e
    invoke-interface {v0, v6}, LTf/e;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt4/l;

    if-nez v2, :cond_3f

    move-object v1, v11

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v47, 0x4

    const/16 v48, -0x1

    goto/16 :goto_6c

    :cond_3f
    const v3, 0x6d646961

    .line 159
    invoke-virtual {v14, v3}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v3

    .line 160
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x6d696e66

    .line 161
    invoke-virtual {v3, v5}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v3

    .line 162
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x7374626c

    .line 163
    invoke-virtual {v3, v5}, LD3/d$a;->b(I)LD3/d$a;

    move-result-object v3

    .line 164
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v4, 0x7374737a

    .line 165
    invoke-virtual {v3, v4}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v4

    .line 166
    iget-object v5, v2, Lt4/l;->g:Lz3/r;

    if-eqz v4, :cond_40

    .line 167
    new-instance v6, Lt4/b$h;

    invoke-direct {v6, v4, v5}, Lt4/b$h;-><init>(LD3/d$b;Lz3/r;)V

    goto :goto_2f

    :cond_40
    const v4, 0x73747a32

    .line 168
    invoke-virtual {v3, v4}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v4

    if-eqz v4, :cond_90

    .line 169
    new-instance v6, Lt4/b$i;

    invoke-direct {v6, v4}, Lt4/b$i;-><init>(LD3/d$b;)V

    .line 170
    :goto_2f
    invoke-interface {v6}, Lt4/b$e;->getSampleCount()I

    move-result v4

    if-nez v4, :cond_41

    .line 171
    new-instance v20, Lt4/o;

    const/4 v8, 0x0

    new-array v3, v8, [J

    new-array v4, v8, [I

    new-array v5, v8, [J

    new-array v6, v8, [I

    new-array v7, v8, [I

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v24, 0x0

    const/16 v28, 0x0

    move-object/from16 v21, v2

    move-object/from16 v22, v3

    move-object/from16 v23, v4

    move-object/from16 v25, v5

    move-object/from16 v26, v6

    move-object/from16 v27, v7

    invoke-direct/range {v20 .. v31}, Lt4/o;-><init>(Lt4/l;[J[II[J[I[IZJI)V

    move-object v1, v11

    move-object/from16 v0, v20

    const/16 v19, 0x0

    const/16 v47, 0x4

    const/16 v48, -0x1

    goto/16 :goto_6b

    .line 172
    :cond_41
    iget v7, v2, Lt4/l;->b:I

    const/4 v12, 0x2

    if-ne v7, v12, :cond_42

    iget-wide v7, v2, Lt4/l;->f:J

    cmp-long v9, v7, v41

    if-lez v9, :cond_42

    int-to-float v9, v4

    long-to-float v7, v7

    const v8, 0x49742400    # 1000000.0f

    div-float/2addr v7, v8

    div-float/2addr v9, v7

    .line 173
    invoke-virtual {v5}, Lz3/r;->a()Lz3/r$a;

    move-result-object v5

    .line 174
    iput v9, v5, Lz3/r$a;->y:F

    .line 175
    new-instance v7, Lz3/r;

    invoke-direct {v7, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 176
    invoke-virtual {v2, v7}, Lt4/l;->a(Lz3/r;)Lt4/l;

    move-result-object v2

    :cond_42
    const v5, 0x7374636f

    .line 177
    invoke-virtual {v3, v5}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v5

    if-nez v5, :cond_43

    const v5, 0x636f3634

    .line 178
    invoke-virtual {v3, v5}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v5

    .line 179
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x1

    goto :goto_30

    :cond_43
    const/4 v7, 0x0

    :goto_30
    const v8, 0x73747363

    .line 180
    invoke-virtual {v3, v8}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v8

    .line 181
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v9, 0x73747473

    .line 182
    invoke-virtual {v3, v9}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v9

    .line 183
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v12, 0x73747373

    .line 184
    invoke-virtual {v3, v12}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v12

    if-eqz v12, :cond_44

    .line 185
    iget-object v12, v12, LD3/d$b;->b:LC3/K;

    goto :goto_31

    :cond_44
    const/4 v12, 0x0

    :goto_31
    const v13, 0x63747473

    .line 186
    invoke-virtual {v3, v13}, LD3/d$a;->c(I)LD3/d$b;

    move-result-object v3

    if-eqz v3, :cond_45

    .line 187
    iget-object v3, v3, LD3/d$b;->b:LC3/K;

    goto :goto_32

    :cond_45
    const/4 v3, 0x0

    .line 188
    :goto_32
    new-instance v13, Lt4/b$b;

    iget-object v8, v8, LD3/d$b;->b:LC3/K;

    iget-object v5, v5, LD3/d$b;->b:LC3/K;

    invoke-direct {v13, v8, v5, v7}, Lt4/b$b;-><init>(LC3/K;LC3/K;Z)V

    .line 189
    iget-object v5, v9, LD3/d$b;->b:LC3/K;

    const/16 v7, 0xc

    invoke-virtual {v5, v7}, LC3/K;->N(I)V

    .line 190
    invoke-virtual {v5}, LC3/K;->E()I

    move-result v8

    const/16 v17, 0x1

    add-int/lit8 v8, v8, -0x1

    .line 191
    invoke-virtual {v5}, LC3/K;->E()I

    move-result v9

    .line 192
    invoke-virtual {v5}, LC3/K;->E()I

    move-result v14

    if-eqz v3, :cond_46

    .line 193
    invoke-virtual {v3, v7}, LC3/K;->N(I)V

    .line 194
    invoke-virtual {v3}, LC3/K;->E()I

    move-result v15

    goto :goto_33

    :cond_46
    const/4 v15, 0x0

    :goto_33
    if-eqz v12, :cond_48

    .line 195
    invoke-virtual {v12, v7}, LC3/K;->N(I)V

    .line 196
    invoke-virtual {v12}, LC3/K;->E()I

    move-result v7

    if-lez v7, :cond_47

    .line 197
    invoke-virtual {v12}, LC3/K;->E()I

    move-result v18

    const/16 v17, 0x1

    add-int/lit8 v18, v18, -0x1

    goto :goto_35

    :cond_47
    const/4 v12, 0x0

    :goto_34
    const/16 v18, -0x1

    goto :goto_35

    :cond_48
    const/4 v7, 0x0

    goto :goto_34

    .line 198
    :goto_35
    invoke-interface {v6}, Lt4/b$e;->a()I

    move-result v10

    .line 199
    iget-object v0, v2, Lt4/l;->g:Lz3/r;

    move-object/from16 v20, v3

    iget-object v3, v0, Lz3/r;->o:Ljava/lang/String;

    move-object/from16 v21, v0

    const/4 v0, -0x1

    if-eq v10, v0, :cond_4a

    .line 200
    const-string v0, "audio/raw"

    .line 201
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_49

    const-string v0, "audio/g711-mlaw"

    .line 202
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_49

    const-string v0, "audio/g711-alaw"

    .line 203
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4a

    :cond_49
    if-nez v8, :cond_4a

    if-nez v15, :cond_4a

    if-nez v7, :cond_4a

    const/4 v0, 0x1

    goto :goto_36

    :cond_4a
    const/4 v0, 0x0

    .line 204
    :goto_36
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    if-nez v12, :cond_4b

    const/16 v30, 0x1

    goto :goto_37

    :cond_4b
    const/16 v30, 0x0

    :goto_37
    if-eqz v0, :cond_54

    .line 205
    iget v0, v13, Lt4/b$b;->a:I

    new-array v4, v0, [J

    .line 206
    new-array v5, v0, [I

    .line 207
    :goto_38
    invoke-virtual {v13}, Lt4/b$b;->a()Z

    move-result v6

    if-eqz v6, :cond_4c

    .line 208
    iget v6, v13, Lt4/b$b;->b:I

    iget-wide v7, v13, Lt4/b$b;->d:J

    aput-wide v7, v4, v6

    .line 209
    iget v7, v13, Lt4/b$b;->c:I

    aput v7, v5, v6

    goto :goto_38

    :cond_4c
    int-to-long v6, v14

    const/16 v8, 0x2000

    .line 210
    div-int/2addr v8, v10

    const/4 v9, 0x0

    const/4 v12, 0x0

    :goto_39
    if-ge v9, v0, :cond_4d

    .line 211
    aget v13, v5, v9

    .line 212
    invoke-static {v13, v8}, LC3/d0;->g(II)I

    move-result v13

    add-int/2addr v12, v13

    const/16 v17, 0x1

    add-int/lit8 v9, v9, 0x1

    goto :goto_39

    .line 213
    :cond_4d
    new-array v9, v12, [J

    .line 214
    new-array v13, v12, [I

    .line 215
    new-array v14, v12, [J

    .line 216
    new-array v15, v12, [I

    move-object/from16 v18, v4

    move-object/from16 v20, v5

    move-wide/from16 v23, v6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v22, 0x0

    :goto_3a
    if-ge v4, v0, :cond_4f

    .line 217
    aget v25, v20, v4

    .line 218
    aget-wide v26, v18, v4

    move-wide/from16 v27, v26

    move/from16 v26, v4

    move/from16 v4, v25

    move/from16 v25, v0

    move/from16 v0, v22

    :goto_3b
    if-lez v4, :cond_4e

    .line 219
    invoke-static {v8, v4}, Ljava/lang/Math;->min(II)I

    move-result v22

    .line 220
    aput-wide v27, v9, v7

    move/from16 v29, v4

    mul-int v4, v10, v22

    .line 221
    aput v4, v13, v7

    add-int/2addr v6, v4

    .line 222
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    move-result v0

    move/from16 v31, v6

    move v4, v7

    int-to-long v6, v5

    mul-long v6, v6, v23

    .line 223
    aput-wide v6, v14, v4

    const/16 v17, 0x1

    .line 224
    aput v17, v15, v4

    .line 225
    aget v6, v13, v4

    int-to-long v6, v6

    add-long v27, v27, v6

    add-int v5, v5, v22

    sub-int v6, v29, v22

    add-int/lit8 v7, v4, 0x1

    move v4, v6

    move/from16 v6, v31

    goto :goto_3b

    :cond_4e
    move v4, v7

    const/16 v17, 0x1

    add-int/lit8 v7, v26, 0x1

    move/from16 v22, v7

    move v7, v4

    move/from16 v4, v22

    move/from16 v22, v0

    move/from16 v0, v25

    goto :goto_3a

    :cond_4f
    int-to-long v4, v5

    mul-long v4, v4, v23

    int-to-long v6, v6

    const/4 v0, 0x0

    if-eqz p8, :cond_50

    .line 226
    new-array v9, v0, [J

    :cond_50
    if-eqz p8, :cond_51

    .line 227
    new-array v13, v0, [I

    :cond_51
    if-eqz p8, :cond_52

    .line 228
    new-array v14, v0, [J

    :cond_52
    if-eqz p8, :cond_53

    .line 229
    new-array v15, v0, [I

    :cond_53
    move-object/from16 v34, v11

    move/from16 v33, v12

    move/from16 v18, v22

    const/16 v48, -0x1

    move-wide/from16 v22, v4

    goto/16 :goto_4e

    :cond_54
    const/4 v0, 0x0

    if-eqz p8, :cond_55

    .line 230
    new-array v10, v0, [J

    goto :goto_3c

    :cond_55
    new-array v10, v4, [J

    :goto_3c
    move-object/from16 v22, v5

    if-eqz p8, :cond_56

    .line 231
    new-array v5, v0, [I

    goto :goto_3d

    :cond_56
    new-array v5, v4, [I

    :goto_3d
    move-object/from16 v23, v6

    if-eqz p8, :cond_57

    .line 232
    new-array v6, v0, [J

    goto :goto_3e

    :cond_57
    new-array v6, v4, [J

    :goto_3e
    move/from16 v24, v7

    if-eqz p8, :cond_58

    .line 233
    new-array v7, v0, [I

    goto :goto_3f

    :cond_58
    new-array v7, v4, [I

    :goto_3f
    move/from16 v0, v18

    move-object/from16 v18, v12

    move v12, v0

    move-object/from16 v34, v11

    move/from16 v0, v24

    move-wide/from16 v27, v41

    move-wide/from16 v31, v27

    move-wide/from16 v35, v31

    const/4 v1, 0x0

    const/4 v11, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    move/from16 v24, v15

    const/4 v15, 0x0

    :goto_40
    if-ge v15, v4, :cond_65

    move/from16 v29, v25

    const/16 v25, 0x1

    :goto_41
    if-nez v29, :cond_59

    .line 234
    invoke-virtual {v13}, Lt4/b$b;->a()Z

    move-result v25

    if-eqz v25, :cond_59

    move/from16 v33, v8

    move/from16 v37, v9

    .line 235
    iget-wide v8, v13, Lt4/b$b;->d:J

    move/from16 v40, v4

    .line 236
    iget v4, v13, Lt4/b$b;->c:I

    move/from16 v29, v4

    move-wide/from16 v35, v8

    move/from16 v8, v33

    move/from16 v9, v37

    move/from16 v4, v40

    goto :goto_41

    :cond_59
    move/from16 v40, v4

    move/from16 v33, v8

    move/from16 v37, v9

    if-nez v25, :cond_5b

    .line 237
    const-string v4, "Unexpected end of chunk data"

    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    if-nez p8, :cond_5a

    .line 238
    invoke-static {v10, v15}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v4

    .line 239
    invoke-static {v5, v15}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v5

    .line 240
    invoke-static {v6, v15}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v6

    .line 241
    invoke-static {v7, v15}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v7

    move-object v9, v4

    move-object v13, v5

    move-object v14, v6

    :goto_42
    move v4, v15

    move/from16 v5, v29

    move-object v15, v7

    goto/16 :goto_48

    :cond_5a
    move-object v13, v5

    move-object v14, v6

    move-object v9, v10

    goto :goto_42

    :cond_5b
    if-eqz v20, :cond_5d

    :goto_43
    if-nez v26, :cond_5c

    if-lez v24, :cond_5c

    .line 242
    invoke-virtual/range {v20 .. v20}, LC3/K;->E()I

    move-result v26

    .line 243
    invoke-virtual/range {v20 .. v20}, LC3/K;->m()I

    move-result v11

    const/16 v48, -0x1

    add-int/lit8 v24, v24, -0x1

    goto :goto_43

    :cond_5c
    const/16 v48, -0x1

    add-int/lit8 v26, v26, -0x1

    .line 244
    :cond_5d
    invoke-interface/range {v23 .. v23}, Lt4/b$e;->readNextSampleSize()I

    move-result v4

    int-to-long v8, v4

    add-long v31, v31, v8

    if-le v4, v1, :cond_5e

    move v1, v4

    :cond_5e
    if-nez p8, :cond_60

    .line 245
    aput-wide v35, v10, v15

    .line 246
    aput v4, v5, v15

    move-object/from16 v43, v5

    int-to-long v4, v11

    add-long v4, v27, v4

    .line 247
    aput-wide v4, v6, v15

    if-nez v18, :cond_5f

    const/4 v4, 0x1

    goto :goto_44

    :cond_5f
    const/4 v4, 0x0

    .line 248
    :goto_44
    aput v4, v7, v15

    const/16 v17, 0x1

    if-ne v15, v12, :cond_61

    .line 249
    aput v17, v7, v15

    .line 250
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_45

    :cond_60
    move-object/from16 v43, v5

    const/16 v17, 0x1

    :cond_61
    :goto_45
    if-eqz v18, :cond_62

    if-ne v15, v12, :cond_62

    const/16 v48, -0x1

    add-int/lit8 v0, v0, -0x1

    if-lez v0, :cond_63

    .line 251
    invoke-virtual/range {v18 .. v18}, LC3/K;->E()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    move v12, v4

    goto :goto_46

    :cond_62
    const/16 v48, -0x1

    :cond_63
    :goto_46
    int-to-long v4, v14

    add-long v27, v27, v4

    add-int/lit8 v4, v37, -0x1

    if-nez v4, :cond_64

    if-lez v33, :cond_64

    .line 252
    invoke-virtual/range {v22 .. v22}, LC3/K;->E()I

    move-result v4

    .line 253
    invoke-virtual/range {v22 .. v22}, LC3/K;->m()I

    move-result v5

    add-int/lit8 v14, v33, -0x1

    goto :goto_47

    :cond_64
    move v5, v14

    move/from16 v14, v33

    :goto_47
    add-long v35, v35, v8

    add-int/lit8 v25, v29, -0x1

    const/16 v17, 0x1

    add-int/lit8 v15, v15, 0x1

    move v9, v4

    move v8, v14

    move/from16 v4, v40

    move v14, v5

    move-object/from16 v5, v43

    goto/16 :goto_40

    :cond_65
    move/from16 v40, v4

    move-object/from16 v43, v5

    move/from16 v33, v8

    move/from16 v37, v9

    move-object v14, v6

    move-object v15, v7

    move-object v9, v10

    move/from16 v5, v25

    move-object/from16 v13, v43

    :goto_48
    int-to-long v6, v11

    add-long v6, v27, v6

    if-eqz v20, :cond_67

    :goto_49
    if-lez v24, :cond_67

    .line 254
    invoke-virtual/range {v20 .. v20}, LC3/K;->E()I

    move-result v8

    if-eqz v8, :cond_66

    const/4 v8, 0x0

    const/16 v48, -0x1

    goto :goto_4a

    .line 255
    :cond_66
    invoke-virtual/range {v20 .. v20}, LC3/K;->m()I

    const/16 v48, -0x1

    add-int/lit8 v24, v24, -0x1

    goto :goto_49

    :cond_67
    const/16 v48, -0x1

    const/4 v8, 0x1

    :goto_4a
    if-nez v0, :cond_69

    if-nez v37, :cond_69

    if-nez v5, :cond_69

    if-nez v33, :cond_69

    if-nez v26, :cond_69

    if-nez v8, :cond_68

    goto :goto_4b

    :cond_68
    move/from16 v18, v1

    goto :goto_4d

    .line 256
    :cond_69
    :goto_4b
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "Inconsistent stbl box for track "

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v11, v2, Lt4/l;->a:I

    const-string v12, ": remainingSynchronizationSamples "

    move/from16 v18, v1

    const-string v1, ", remainingSamplesAtTimestampDelta "

    .line 257
    invoke-static {v10, v11, v12, v0, v1}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 258
    const-string v0, ", remainingSamplesInChunk "

    const-string v1, ", remainingTimestampDeltaChanges "

    move/from16 v11, v37

    .line 259
    invoke-static {v10, v11, v0, v5, v1}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    move/from16 v0, v33

    .line 260
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingSamplesAtTimestampOffset "

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v0, v26

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-nez v8, :cond_6a

    .line 261
    const-string v0, ", ctts invalid"

    goto :goto_4c

    :cond_6a
    const-string v0, ""

    :goto_4c
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 262
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    :goto_4d
    move/from16 v33, v4

    move-wide/from16 v22, v6

    move-wide/from16 v6, v31

    .line 263
    :goto_4e
    iget-wide v0, v2, Lt4/l;->f:J

    cmp-long v4, v0, v41

    const-wide/32 v10, 0x7fffffff

    if-lez v4, :cond_6b

    const-wide/16 v4, 0x8

    mul-long v53, v6, v4

    const-wide/32 v55, 0xf4240

    .line 264
    sget-object v59, Ljava/math/RoundingMode;->HALF_DOWN:Ljava/math/RoundingMode;

    move-wide/from16 v57, v0

    .line 265
    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    cmp-long v4, v0, v41

    if-lez v4, :cond_6b

    cmp-long v4, v0, v10

    if-gez v4, :cond_6b

    .line 266
    invoke-virtual/range {v21 .. v21}, Lz3/r;->a()Lz3/r$a;

    move-result-object v4

    long-to-int v0, v0

    .line 267
    iput v0, v4, Lz3/r$a;->h:I

    .line 268
    invoke-virtual {v4}, Lz3/r$a;->a()Lz3/r;

    move-result-object v0

    .line 269
    invoke-virtual {v2, v0}, Lt4/l;->a(Lz3/r;)Lt4/l;

    move-result-object v2

    .line 270
    :cond_6b
    sget-object v59, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v24, 0xf4240

    iget-wide v0, v2, Lt4/l;->c:J

    move-wide/from16 v26, v0

    move-object/from16 v28, v59

    invoke-static/range {v22 .. v28}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v31

    .line 271
    invoke-static {v3}, LYf/b;->n1(Ljava/util/Collection;)[I

    move-result-object v29

    .line 272
    iget-wide v0, v2, Lt4/l;->c:J

    iget-object v4, v2, Lt4/l;->i:[J

    if-nez v4, :cond_6d

    if-nez p8, :cond_6c

    .line 273
    invoke-static {v14, v0, v1}, LC3/d0;->U([JJ)V

    .line 274
    :cond_6c
    new-instance v22, Lt4/o;

    move-object/from16 v23, v2

    move-object/from16 v24, v9

    move-object/from16 v25, v13

    move-object/from16 v27, v14

    move-object/from16 v28, v15

    move/from16 v26, v18

    invoke-direct/range {v22 .. v33}, Lt4/o;-><init>(Lt4/l;[J[II[J[I[IZJI)V

    :goto_4f
    move-object/from16 v0, v22

    move-object/from16 v1, v34

    const/16 v19, 0x0

    const/16 v47, 0x4

    goto/16 :goto_6b

    :cond_6d
    move-object/from16 v24, v9

    move-object/from16 v25, v13

    move-object/from16 v27, v14

    move-object/from16 v28, v15

    move/from16 v26, v18

    const-wide/16 v5, -0x1

    .line 275
    iget-object v7, v2, Lt4/l;->j:[J

    if-eqz p8, :cond_71

    .line 276
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    array-length v0, v4

    const/4 v9, 0x1

    if-ne v0, v9, :cond_6e

    const/16 v19, 0x0

    aget-wide v0, v4, v19

    cmp-long v0, v0, v41

    if-nez v0, :cond_6e

    .line 278
    aget-wide v0, v7, v19

    sub-long v53, v22, v0

    const-wide/32 v55, 0xf4240

    .line 279
    iget-wide v0, v2, Lt4/l;->c:J

    move-wide/from16 v57, v0

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    :goto_50
    move-wide/from16 v31, v0

    goto :goto_52

    :cond_6e
    const/4 v0, 0x0

    .line 280
    :goto_51
    array-length v1, v4

    if-ge v0, v1, :cond_70

    .line 281
    aget-wide v8, v7, v0

    cmp-long v1, v8, v5

    if-eqz v1, :cond_6f

    .line 282
    aget-wide v8, v4, v0

    add-long v41, v41, v8

    :cond_6f
    const/16 v17, 0x1

    add-int/lit8 v0, v0, 0x1

    goto :goto_51

    .line 283
    :cond_70
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v5, 0xf4240

    iget-wide v7, v2, Lt4/l;->d:J

    move-wide/from16 v3, v41

    invoke-static/range {v3 .. v9}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    goto :goto_50

    .line 284
    :goto_52
    new-instance v22, Lt4/o;

    move-object/from16 v23, v2

    invoke-direct/range {v22 .. v33}, Lt4/o;-><init>(Lt4/l;[J[II[J[I[IZJI)V

    goto :goto_4f

    :cond_71
    move-object/from16 v14, v27

    .line 285
    array-length v8, v4

    iget v9, v2, Lt4/l;->b:I

    iget-object v12, v2, Lt4/l;->g:Lz3/r;

    const/4 v13, 0x1

    if-ne v8, v13, :cond_76

    if-ne v9, v13, :cond_76

    array-length v8, v14

    const/4 v13, 0x2

    if-lt v8, v13, :cond_76

    .line 286
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v8, 0x0

    .line 287
    aget-wide v20, v7, v8

    .line 288
    aget-wide v53, v4, v8

    move-wide/from16 v31, v5

    .line 289
    iget-wide v5, v2, Lt4/l;->c:J

    move-wide/from16 v35, v10

    iget-wide v10, v2, Lt4/l;->d:J

    move-wide/from16 v55, v5

    move-wide/from16 v57, v10

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v5

    add-long v5, v20, v5

    .line 290
    array-length v10, v14

    const/16 v17, 0x1

    add-int/lit8 v10, v10, -0x1

    const/4 v11, 0x4

    .line 291
    invoke-static {v11, v8, v10}, LC3/d0;->j(III)I

    move-result v15

    move/from16 v47, v11

    .line 292
    array-length v11, v14

    add-int/lit8 v11, v11, -0x4

    .line 293
    invoke-static {v11, v8, v10}, LC3/d0;->j(III)I

    move-result v10

    .line 294
    aget-wide v39, v14, v8

    cmp-long v8, v39, v20

    if-gtz v8, :cond_72

    aget-wide v39, v14, v15

    cmp-long v8, v20, v39

    if-gez v8, :cond_72

    aget-wide v10, v14, v10

    cmp-long v8, v10, v5

    if-gez v8, :cond_72

    const-wide/16 v10, 0x2

    add-long v10, v22, v10

    cmp-long v8, v5, v10

    if-gtz v8, :cond_72

    const/4 v8, 0x1

    goto :goto_53

    :cond_72
    const/4 v8, 0x0

    :goto_53
    if-eqz v8, :cond_75

    sub-long v5, v22, v5

    move-wide/from16 v10, v41

    .line 295
    invoke-static {v10, v11, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    const/16 v19, 0x0

    .line 296
    aget-wide v10, v14, v19

    sub-long v53, v20, v10

    iget v8, v12, Lz3/r;->H:I

    int-to-long v10, v8

    move-object/from16 v27, v14

    .line 297
    iget-wide v13, v2, Lt4/l;->c:J

    move-wide/from16 v55, v10

    move-wide/from16 v57, v13

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v10

    .line 298
    iget v8, v12, Lz3/r;->H:I

    int-to-long v13, v8

    move-wide/from16 v53, v5

    .line 299
    iget-wide v5, v2, Lt4/l;->c:J

    move-wide/from16 v57, v5

    move-wide/from16 v55, v13

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v5

    const-wide/16 v41, 0x0

    cmp-long v8, v10, v41

    if-nez v8, :cond_74

    cmp-long v8, v5, v41

    if-eqz v8, :cond_73

    goto :goto_54

    :cond_73
    move-object/from16 v8, p1

    move-object/from16 v14, v27

    goto :goto_56

    :cond_74
    :goto_54
    cmp-long v8, v10, v35

    if-gtz v8, :cond_73

    cmp-long v8, v5, v35

    if-gtz v8, :cond_73

    long-to-int v3, v10

    move-object/from16 v8, p1

    .line 300
    iput v3, v8, LZ3/z;->a:I

    long-to-int v3, v5

    .line 301
    iput v3, v8, LZ3/z;->b:I

    move-object/from16 v14, v27

    .line 302
    invoke-static {v14, v0, v1}, LC3/d0;->U([JJ)V

    const/16 v19, 0x0

    .line 303
    aget-wide v53, v4, v19

    const-wide/32 v55, 0xf4240

    .line 304
    iget-wide v0, v2, Lt4/l;->d:J

    move-wide/from16 v57, v0

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v31

    .line 305
    new-instance v22, Lt4/o;

    move-object/from16 v23, v2

    move-object/from16 v27, v14

    invoke-direct/range {v22 .. v33}, Lt4/o;-><init>(Lt4/l;[J[II[J[I[IZJI)V

    :goto_55
    move-object/from16 v0, v22

    move-object/from16 v1, v34

    const/16 v19, 0x0

    goto/16 :goto_6b

    :cond_75
    move-object/from16 v8, p1

    goto :goto_56

    :cond_76
    move-object/from16 v8, p1

    move-wide/from16 v31, v5

    const/16 v47, 0x4

    .line 306
    :goto_56
    array-length v0, v4

    const/4 v13, 0x1

    if-ne v0, v13, :cond_78

    const/16 v19, 0x0

    aget-wide v0, v4, v19

    const-wide/16 v41, 0x0

    cmp-long v0, v0, v41

    if-nez v0, :cond_78

    .line 307
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    aget-wide v0, v7, v19

    const/4 v3, 0x0

    .line 309
    :goto_57
    array-length v4, v14

    if-ge v3, v4, :cond_77

    .line 310
    aget-wide v4, v14, v3

    sub-long v53, v4, v0

    .line 311
    sget-object v59, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v55, 0xf4240

    iget-wide v4, v2, Lt4/l;->c:J

    move-wide/from16 v57, v4

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v4

    .line 312
    aput-wide v4, v14, v3

    const/16 v17, 0x1

    add-int/lit8 v3, v3, 0x1

    goto :goto_57

    :cond_77
    sub-long v53, v22, v0

    .line 313
    sget-object v59, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v55, 0xf4240

    iget-wide v0, v2, Lt4/l;->c:J

    move-wide/from16 v57, v0

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v31

    .line 314
    new-instance v22, Lt4/o;

    move-object/from16 v23, v2

    move-object/from16 v27, v14

    invoke-direct/range {v22 .. v33}, Lt4/o;-><init>(Lt4/l;[J[II[J[I[IZJI)V

    goto :goto_55

    :cond_78
    move-object/from16 v0, v24

    move-object/from16 v13, v25

    move-object/from16 v15, v28

    move/from16 v1, v33

    const/4 v5, 0x1

    if-ne v9, v5, :cond_79

    const/4 v5, 0x1

    goto :goto_58

    :cond_79
    const/4 v5, 0x0

    .line 315
    :goto_58
    array-length v6, v4

    new-array v6, v6, [I

    .line 316
    array-length v9, v4

    new-array v9, v9, [I

    .line 317
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v18, v3

    move-object/from16 v20, v6

    move-object/from16 v21, v7

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    .line 318
    :goto_59
    array-length v7, v4

    if-ge v10, v7, :cond_81

    .line 319
    aget-wide v7, v21, v10

    cmp-long v22, v7, v31

    if-eqz v22, :cond_80

    .line 320
    aget-wide v53, v4, v10

    .line 321
    sget-object v59, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    move-object/from16 v22, v9

    move/from16 v23, v10

    iget-wide v9, v2, Lt4/l;->c:J

    move-wide/from16 v55, v9

    iget-wide v9, v2, Lt4/l;->d:J

    move-wide/from16 v57, v9

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v9

    add-long/2addr v9, v7

    move/from16 v24, v11

    const/4 v11, 0x1

    .line 322
    invoke-static {v14, v7, v8, v11}, LC3/d0;->f([JJZ)I

    move-result v7

    aput v7, v20, v23

    .line 323
    invoke-static {v14, v9, v10, v5}, LC3/d0;->b([JJZ)I

    move-result v7

    add-int/lit8 v8, v7, -0x1

    move/from16 v17, v8

    move/from16 v25, v11

    const/4 v8, 0x0

    .line 324
    :goto_5a
    array-length v11, v14

    if-ge v7, v11, :cond_7c

    .line 325
    aget-wide v27, v14, v7

    cmp-long v11, v27, v9

    if-gez v11, :cond_7a

    move/from16 v17, v7

    goto :goto_5b

    :cond_7a
    add-int/lit8 v8, v8, 0x1

    .line 326
    iget v11, v12, Lz3/r;->q:I

    if-le v8, v11, :cond_7b

    goto :goto_5c

    :cond_7b
    :goto_5b
    add-int/lit8 v7, v7, 0x1

    goto :goto_5a

    :cond_7c
    :goto_5c
    add-int/lit8 v17, v17, 0x1

    .line 327
    aput v17, v22, v23

    .line 328
    aget v7, v20, v23

    .line 329
    :goto_5d
    aget v8, v20, v23

    if-lez v8, :cond_7d

    aget v9, v15, v8

    and-int/lit8 v9, v9, 0x1

    if-nez v9, :cond_7d

    add-int/lit8 v8, v8, -0x1

    .line 330
    aput v8, v20, v23

    goto :goto_5d

    :cond_7d
    const/16 v19, 0x0

    if-nez v8, :cond_7e

    .line 331
    aget v8, v15, v19

    and-int/lit8 v8, v8, 0x1

    if-nez v8, :cond_7e

    .line 332
    aput v7, v20, v23

    .line 333
    :goto_5e
    aget v7, v20, v23

    aget v8, v22, v23

    if-ge v7, v8, :cond_7e

    aget v8, v15, v7

    and-int/lit8 v8, v8, 0x1

    if-nez v8, :cond_7e

    add-int/lit8 v7, v7, 0x1

    .line 334
    aput v7, v20, v23

    const/16 v25, 0x1

    goto :goto_5e

    .line 335
    :cond_7e
    aget v7, v22, v23

    aget v8, v20, v23

    sub-int v9, v7, v8

    add-int/2addr v9, v3

    if-eq v6, v8, :cond_7f

    const/4 v3, 0x1

    goto :goto_5f

    :cond_7f
    move/from16 v3, v19

    :goto_5f
    or-int v3, v24, v3

    move v11, v3

    move v6, v7

    move v3, v9

    :goto_60
    const/16 v17, 0x1

    goto :goto_61

    :cond_80
    move-object/from16 v22, v9

    move/from16 v23, v10

    move/from16 v24, v11

    const/16 v19, 0x0

    goto :goto_60

    :goto_61
    add-int/lit8 v10, v23, 0x1

    move-object/from16 v8, p1

    move-object/from16 v9, v22

    goto/16 :goto_59

    :cond_81
    move-object/from16 v22, v9

    move/from16 v24, v11

    const/16 v19, 0x0

    if-eq v3, v1, :cond_82

    const/4 v1, 0x1

    goto :goto_62

    :cond_82
    move/from16 v1, v19

    :goto_62
    or-int v1, v24, v1

    if-eqz v1, :cond_83

    .line 336
    new-array v9, v3, [J

    goto :goto_63

    :cond_83
    move-object v9, v0

    :goto_63
    if-eqz v1, :cond_84

    .line 337
    new-array v5, v3, [I

    goto :goto_64

    :cond_84
    move-object v5, v13

    :goto_64
    if-eqz v1, :cond_85

    move/from16 v8, v19

    goto :goto_65

    :cond_85
    move/from16 v8, v26

    :goto_65
    if-eqz v1, :cond_86

    .line 338
    new-array v6, v3, [I

    goto :goto_66

    :cond_86
    move-object v6, v15

    :goto_66
    if-eqz v1, :cond_87

    .line 339
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    goto :goto_67

    :cond_87
    move-object/from16 v7, v18

    .line 340
    :goto_67
    new-array v3, v3, [J

    move/from16 v18, v1

    move/from16 v26, v8

    move/from16 v8, v19

    move v10, v8

    move v11, v10

    const-wide/16 v53, 0x0

    .line 341
    :goto_68
    array-length v1, v4

    if-ge v8, v1, :cond_8e

    .line 342
    aget-wide v23, v21, v8

    .line 343
    aget v1, v20, v8

    move-object/from16 v27, v3

    .line 344
    aget v3, v22, v8

    move-object/from16 v25, v4

    if-eqz v18, :cond_88

    sub-int v4, v3, v1

    .line 345
    invoke-static {v0, v1, v9, v11, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 346
    invoke-static {v13, v1, v5, v11, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 347
    invoke-static {v15, v1, v6, v11, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_88
    move/from16 v4, v26

    :goto_69
    if-ge v1, v3, :cond_8d

    .line 348
    sget-object v59, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v55, 0xf4240

    move-object/from16 v28, v0

    move/from16 v26, v1

    iget-wide v0, v2, Lt4/l;->d:J

    move-wide/from16 v57, v0

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    .line 349
    aget-wide v31, v14, v26

    sub-long v55, v31, v23

    const-wide/32 v57, 0xf4240

    move-wide/from16 v31, v0

    .line 350
    iget-wide v0, v2, Lt4/l;->c:J

    move-object/from16 v61, v59

    move-wide/from16 v59, v0

    invoke-static/range {v55 .. v61}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    const-wide/16 v41, 0x0

    cmp-long v29, v0, v41

    if-gez v29, :cond_89

    const/4 v10, 0x1

    :cond_89
    add-long v0, v31, v0

    .line 351
    aput-wide v0, v27, v11

    if-eqz v18, :cond_8a

    .line 352
    aget v0, v5, v11

    if-le v0, v4, :cond_8a

    .line 353
    aget v4, v13, v26

    :cond_8a
    if-eqz v18, :cond_8b

    if-nez v30, :cond_8b

    .line 354
    aget v0, v6, v11

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-eqz v0, :cond_8c

    .line 355
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6a

    :cond_8b
    const/4 v1, 0x1

    :cond_8c
    :goto_6a
    add-int/2addr v11, v1

    add-int/lit8 v0, v26, 0x1

    move v1, v0

    move-object/from16 v0, v28

    goto :goto_69

    :cond_8d
    move-object/from16 v28, v0

    const/4 v1, 0x1

    const-wide/16 v41, 0x0

    .line 356
    aget-wide v23, v25, v8

    add-long v53, v53, v23

    add-int/2addr v8, v1

    move/from16 v26, v4

    move-object/from16 v4, v25

    move-object/from16 v3, v27

    goto :goto_68

    :cond_8e
    move-object/from16 v27, v3

    const/4 v1, 0x1

    .line 357
    sget-object v59, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v55, 0xf4240

    iget-wide v3, v2, Lt4/l;->d:J

    move-wide/from16 v57, v3

    invoke-static/range {v53 .. v59}, LC3/d0;->V(JJJLjava/math/RoundingMode;)J

    move-result-wide v31

    if-eqz v10, :cond_8f

    .line 358
    invoke-virtual {v12}, Lz3/r;->a()Lz3/r$a;

    move-result-object v0

    .line 359
    iput-boolean v1, v0, Lz3/r$a;->t:Z

    .line 360
    invoke-virtual {v0}, Lz3/r$a;->a()Lz3/r;

    move-result-object v0

    .line 361
    invoke-virtual {v2, v0}, Lt4/l;->a(Lz3/r;)Lt4/l;

    move-result-object v2

    :cond_8f
    move-object/from16 v23, v2

    .line 362
    new-instance v22, Lt4/o;

    .line 363
    invoke-static {v7}, LYf/b;->n1(Ljava/util/Collection;)[I

    move-result-object v29

    array-length v0, v9

    move/from16 v33, v0

    move-object/from16 v25, v5

    move-object/from16 v28, v6

    move-object/from16 v24, v9

    invoke-direct/range {v22 .. v33}, Lt4/o;-><init>(Lt4/l;[J[II[J[I[IZJI)V

    move-object/from16 v0, v22

    move-object/from16 v1, v34

    .line 364
    :goto_6b
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v17, 0x1

    :goto_6c
    add-int/lit8 v13, v52, 0x1

    move-object/from16 v0, p0

    move-object v11, v1

    move/from16 v8, v45

    move/from16 v2, v46

    move/from16 v4, v47

    move/from16 v9, v48

    const/16 v3, 0x8

    goto/16 :goto_0

    .line 365
    :cond_90
    const-string v0, "Track has no sample table size information"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_91
    move-object v1, v11

    return-object v1
.end method

.method public static j(LD3/d$b;)Lz3/z;
    .locals 19

    .line 1
    const/4 v2, 0x1

    .line 2
    move-object/from16 v3, p0

    .line 3
    .line 4
    iget-object v3, v3, LD3/d$b;->b:LC3/K;

    .line 5
    .line 6
    const/16 v4, 0x8

    .line 7
    .line 8
    invoke-virtual {v3, v4}, LC3/K;->N(I)V

    .line 9
    .line 10
    .line 11
    new-instance v5, Lz3/z;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    new-array v7, v6, [Lz3/z$a;

    .line 15
    .line 16
    invoke-direct {v5, v7}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    invoke-virtual {v3}, LC3/K;->a()I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    if-lt v7, v4, :cond_3f

    .line 24
    .line 25
    iget v7, v3, LC3/K;->b:I

    .line 26
    .line 27
    invoke-virtual {v3}, LC3/K;->m()I

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    invoke-virtual {v3}, LC3/K;->m()I

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    const/4 v10, 0x0

    .line 36
    const v11, 0x6d657461

    .line 37
    .line 38
    .line 39
    const/4 v12, 0x4

    .line 40
    if-ne v9, v11, :cond_2e

    .line 41
    .line 42
    invoke-virtual {v3, v7}, LC3/K;->N(I)V

    .line 43
    .line 44
    .line 45
    add-int v9, v7, v8

    .line 46
    .line 47
    invoke-virtual {v3, v4}, LC3/K;->O(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lt4/b;->a(LC3/K;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    iget v11, v3, LC3/K;->b:I

    .line 54
    .line 55
    if-ge v11, v9, :cond_2d

    .line 56
    .line 57
    invoke-virtual {v3}, LC3/K;->m()I

    .line 58
    .line 59
    .line 60
    move-result v14

    .line 61
    invoke-virtual {v3}, LC3/K;->m()I

    .line 62
    .line 63
    .line 64
    move-result v15

    .line 65
    const/16 v16, 0xc

    .line 66
    .line 67
    const v1, 0x696c7374

    .line 68
    .line 69
    .line 70
    if-ne v15, v1, :cond_2c

    .line 71
    .line 72
    invoke-virtual {v3, v11}, LC3/K;->N(I)V

    .line 73
    .line 74
    .line 75
    add-int/2addr v11, v14

    .line 76
    invoke-virtual {v3, v4}, LC3/K;->O(I)V

    .line 77
    .line 78
    .line 79
    new-instance v1, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 82
    .line 83
    .line 84
    :goto_2
    iget v9, v3, LC3/K;->b:I

    .line 85
    .line 86
    if-ge v9, v11, :cond_2a

    .line 87
    .line 88
    const-string v14, "Skipped unknown metadata entry: "

    .line 89
    .line 90
    invoke-virtual {v3}, LC3/K;->m()I

    .line 91
    .line 92
    .line 93
    move-result v15

    .line 94
    add-int/2addr v15, v9

    .line 95
    invoke-virtual {v3}, LC3/K;->m()I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    shr-int/lit8 v4, v9, 0x18

    .line 100
    .line 101
    and-int/lit16 v4, v4, 0xff

    .line 102
    .line 103
    const/16 v13, 0xa9

    .line 104
    .line 105
    const-string v0, "TCON"

    .line 106
    .line 107
    if-eq v4, v13, :cond_0

    .line 108
    .line 109
    const/16 v13, 0xfd

    .line 110
    .line 111
    if-ne v4, v13, :cond_1

    .line 112
    .line 113
    :cond_0
    const/4 v10, -0x1

    .line 114
    goto/16 :goto_8

    .line 115
    .line 116
    :cond_1
    const v4, 0x676e7265

    .line 117
    .line 118
    .line 119
    if-ne v9, v4, :cond_3

    .line 120
    .line 121
    :try_start_0
    invoke-static {v3}, Lt4/f;->c(LC3/K;)I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    sub-int/2addr v4, v2

    .line 126
    invoke-static {v4}, Ln4/i;->a(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-eqz v4, :cond_2

    .line 131
    .line 132
    new-instance v9, Ln4/m;

    .line 133
    .line 134
    invoke-static {v4}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-direct {v9, v0, v10, v4}, Ln4/m;-><init>(Ljava/lang/String;Ljava/lang/String;LUf/l0;)V

    .line 139
    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_2
    const-string v0, "Failed to parse standard genre code"

    .line 143
    .line 144
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    .line 146
    .line 147
    move-object v9, v10

    .line 148
    :goto_3
    invoke-virtual {v3, v15}, LC3/K;->N(I)V

    .line 149
    .line 150
    .line 151
    const/4 v10, -0x1

    .line 152
    goto/16 :goto_c

    .line 153
    .line 154
    :cond_3
    const v0, 0x6469736b

    .line 155
    .line 156
    .line 157
    if-ne v9, v0, :cond_4

    .line 158
    .line 159
    :try_start_1
    const-string v0, "TPOS"

    .line 160
    .line 161
    invoke-static {v9, v3, v0}, Lt4/f;->b(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    goto :goto_3

    .line 166
    :catchall_0
    move-exception v0

    .line 167
    goto/16 :goto_d

    .line 168
    .line 169
    :cond_4
    const v0, 0x74726b6e

    .line 170
    .line 171
    .line 172
    if-ne v9, v0, :cond_5

    .line 173
    .line 174
    const-string v0, "TRCK"

    .line 175
    .line 176
    invoke-static {v9, v3, v0}, Lt4/f;->b(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    goto :goto_3

    .line 181
    :cond_5
    const v0, 0x746d706f

    .line 182
    .line 183
    .line 184
    if-ne v9, v0, :cond_6

    .line 185
    .line 186
    const-string v0, "TBPM"

    .line 187
    .line 188
    invoke-static {v9, v0, v3, v2, v6}, Lt4/f;->d(ILjava/lang/String;LC3/K;ZZ)Ln4/h;

    .line 189
    .line 190
    .line 191
    move-result-object v9

    .line 192
    goto :goto_3

    .line 193
    :cond_6
    const v0, 0x6370696c

    .line 194
    .line 195
    .line 196
    if-ne v9, v0, :cond_7

    .line 197
    .line 198
    const-string v0, "TCMP"

    .line 199
    .line 200
    invoke-static {v9, v0, v3, v2, v2}, Lt4/f;->d(ILjava/lang/String;LC3/K;ZZ)Ln4/h;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    goto :goto_3

    .line 205
    :cond_7
    const v0, 0x636f7672

    .line 206
    .line 207
    .line 208
    if-ne v9, v0, :cond_8

    .line 209
    .line 210
    invoke-static {v3}, Lt4/f;->a(LC3/K;)Ln4/a;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    goto :goto_3

    .line 215
    :cond_8
    const v0, 0x61415254

    .line 216
    .line 217
    .line 218
    if-ne v9, v0, :cond_9

    .line 219
    .line 220
    const-string v0, "TPE2"

    .line 221
    .line 222
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 223
    .line 224
    .line 225
    move-result-object v9

    .line 226
    goto :goto_3

    .line 227
    :cond_9
    const v0, 0x736f6e6d

    .line 228
    .line 229
    .line 230
    if-ne v9, v0, :cond_a

    .line 231
    .line 232
    const-string v0, "TSOT"

    .line 233
    .line 234
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 235
    .line 236
    .line 237
    move-result-object v9

    .line 238
    goto :goto_3

    .line 239
    :cond_a
    const v0, 0x736f616c

    .line 240
    .line 241
    .line 242
    if-ne v9, v0, :cond_b

    .line 243
    .line 244
    const-string v0, "TSOA"

    .line 245
    .line 246
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    goto :goto_3

    .line 251
    :cond_b
    const v0, 0x736f6172

    .line 252
    .line 253
    .line 254
    if-ne v9, v0, :cond_c

    .line 255
    .line 256
    const-string v0, "TSOP"

    .line 257
    .line 258
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    goto :goto_3

    .line 263
    :cond_c
    const v0, 0x736f6161

    .line 264
    .line 265
    .line 266
    if-ne v9, v0, :cond_d

    .line 267
    .line 268
    const-string v0, "TSO2"

    .line 269
    .line 270
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 271
    .line 272
    .line 273
    move-result-object v9

    .line 274
    goto :goto_3

    .line 275
    :cond_d
    const v0, 0x736f636f

    .line 276
    .line 277
    .line 278
    if-ne v9, v0, :cond_e

    .line 279
    .line 280
    const-string v0, "TSOC"

    .line 281
    .line 282
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    goto/16 :goto_3

    .line 287
    .line 288
    :cond_e
    const v0, 0x72746e67

    .line 289
    .line 290
    .line 291
    if-ne v9, v0, :cond_f

    .line 292
    .line 293
    const-string v0, "ITUNESADVISORY"

    .line 294
    .line 295
    invoke-static {v9, v0, v3, v6, v6}, Lt4/f;->d(ILjava/lang/String;LC3/K;ZZ)Ln4/h;

    .line 296
    .line 297
    .line 298
    move-result-object v9

    .line 299
    goto/16 :goto_3

    .line 300
    .line 301
    :cond_f
    const v0, 0x70676170

    .line 302
    .line 303
    .line 304
    if-ne v9, v0, :cond_10

    .line 305
    .line 306
    const-string v0, "ITUNESGAPLESS"

    .line 307
    .line 308
    invoke-static {v9, v0, v3, v6, v2}, Lt4/f;->d(ILjava/lang/String;LC3/K;ZZ)Ln4/h;

    .line 309
    .line 310
    .line 311
    move-result-object v9

    .line 312
    goto/16 :goto_3

    .line 313
    .line 314
    :cond_10
    const v0, 0x736f736e

    .line 315
    .line 316
    .line 317
    if-ne v9, v0, :cond_11

    .line 318
    .line 319
    const-string v0, "TVSHOWSORT"

    .line 320
    .line 321
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    goto/16 :goto_3

    .line 326
    .line 327
    :cond_11
    const v0, 0x74767368

    .line 328
    .line 329
    .line 330
    if-ne v9, v0, :cond_12

    .line 331
    .line 332
    const-string v0, "TVSHOW"

    .line 333
    .line 334
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    goto/16 :goto_3

    .line 339
    .line 340
    :cond_12
    const v0, 0x2d2d2d2d

    .line 341
    .line 342
    .line 343
    if-ne v9, v0, :cond_19

    .line 344
    .line 345
    move-object v0, v10

    .line 346
    move-object v4, v0

    .line 347
    const/4 v9, -0x1

    .line 348
    const/4 v13, -0x1

    .line 349
    :goto_4
    iget v14, v3, LC3/K;->b:I

    .line 350
    .line 351
    if-ge v14, v15, :cond_16

    .line 352
    .line 353
    invoke-virtual {v3}, LC3/K;->m()I

    .line 354
    .line 355
    .line 356
    move-result v18

    .line 357
    invoke-virtual {v3}, LC3/K;->m()I

    .line 358
    .line 359
    .line 360
    move-result v10

    .line 361
    invoke-virtual {v3, v12}, LC3/K;->O(I)V

    .line 362
    .line 363
    .line 364
    const v12, 0x6d65616e

    .line 365
    .line 366
    .line 367
    if-ne v10, v12, :cond_13

    .line 368
    .line 369
    add-int/lit8 v0, v18, -0xc

    .line 370
    .line 371
    invoke-virtual {v3, v0}, LC3/K;->w(I)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    goto :goto_5

    .line 376
    :cond_13
    const v12, 0x6e616d65

    .line 377
    .line 378
    .line 379
    if-ne v10, v12, :cond_14

    .line 380
    .line 381
    add-int/lit8 v4, v18, -0xc

    .line 382
    .line 383
    invoke-virtual {v3, v4}, LC3/K;->w(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    goto :goto_5

    .line 388
    :cond_14
    const v12, 0x64617461

    .line 389
    .line 390
    .line 391
    if-ne v10, v12, :cond_15

    .line 392
    .line 393
    move v9, v14

    .line 394
    move/from16 v13, v18

    .line 395
    .line 396
    :cond_15
    add-int/lit8 v10, v18, -0xc

    .line 397
    .line 398
    invoke-virtual {v3, v10}, LC3/K;->O(I)V

    .line 399
    .line 400
    .line 401
    :goto_5
    const/4 v10, 0x0

    .line 402
    const/4 v12, 0x4

    .line 403
    goto :goto_4

    .line 404
    :cond_16
    if-eqz v0, :cond_18

    .line 405
    .line 406
    if-eqz v4, :cond_18

    .line 407
    .line 408
    const/4 v10, -0x1

    .line 409
    if-ne v9, v10, :cond_17

    .line 410
    .line 411
    goto :goto_6

    .line 412
    :cond_17
    invoke-virtual {v3, v9}, LC3/K;->N(I)V

    .line 413
    .line 414
    .line 415
    const/16 v9, 0x10

    .line 416
    .line 417
    invoke-virtual {v3, v9}, LC3/K;->O(I)V

    .line 418
    .line 419
    .line 420
    sub-int/2addr v13, v9

    .line 421
    invoke-virtual {v3, v13}, LC3/K;->w(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v9

    .line 425
    new-instance v12, Ln4/j;

    .line 426
    .line 427
    invoke-direct {v12, v0, v4, v9}, Ln4/j;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 428
    .line 429
    .line 430
    move-object v9, v12

    .line 431
    goto :goto_7

    .line 432
    :cond_18
    const/4 v10, -0x1

    .line 433
    :goto_6
    const/4 v9, 0x0

    .line 434
    :goto_7
    invoke-virtual {v3, v15}, LC3/K;->N(I)V

    .line 435
    .line 436
    .line 437
    goto/16 :goto_c

    .line 438
    .line 439
    :cond_19
    const/4 v10, -0x1

    .line 440
    goto/16 :goto_9

    .line 441
    .line 442
    :goto_8
    const v4, 0xffffff

    .line 443
    .line 444
    .line 445
    and-int/2addr v4, v9

    .line 446
    const v12, 0x636d74

    .line 447
    .line 448
    .line 449
    if-ne v4, v12, :cond_1b

    .line 450
    .line 451
    :try_start_2
    invoke-virtual {v3}, LC3/K;->m()I

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    invoke-virtual {v3}, LC3/K;->m()I

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    const v12, 0x64617461

    .line 460
    .line 461
    .line 462
    if-ne v4, v12, :cond_1a

    .line 463
    .line 464
    const/16 v4, 0x8

    .line 465
    .line 466
    invoke-virtual {v3, v4}, LC3/K;->O(I)V

    .line 467
    .line 468
    .line 469
    const/16 v17, 0x10

    .line 470
    .line 471
    add-int/lit8 v0, v0, -0x10

    .line 472
    .line 473
    invoke-virtual {v3, v0}, LC3/K;->w(I)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    new-instance v4, Ln4/e;

    .line 478
    .line 479
    const-string v9, "und"

    .line 480
    .line 481
    invoke-direct {v4, v9, v0, v0}, Ln4/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    move-object v9, v4

    .line 485
    goto :goto_7

    .line 486
    :cond_1a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 487
    .line 488
    const-string v4, "Failed to parse comment attribute: "

    .line 489
    .line 490
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    invoke-static {v9}, LD3/d;->a(I)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v4

    .line 497
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    goto :goto_6

    .line 508
    :cond_1b
    const v12, 0x6e616d

    .line 509
    .line 510
    .line 511
    if-eq v4, v12, :cond_28

    .line 512
    .line 513
    const v12, 0x74726b

    .line 514
    .line 515
    .line 516
    if-ne v4, v12, :cond_1c

    .line 517
    .line 518
    goto/16 :goto_b

    .line 519
    .line 520
    :cond_1c
    const v12, 0x636f6d

    .line 521
    .line 522
    .line 523
    if-eq v4, v12, :cond_27

    .line 524
    .line 525
    const v12, 0x777274

    .line 526
    .line 527
    .line 528
    if-ne v4, v12, :cond_1d

    .line 529
    .line 530
    goto/16 :goto_a

    .line 531
    .line 532
    :cond_1d
    const v12, 0x646179

    .line 533
    .line 534
    .line 535
    if-ne v4, v12, :cond_1e

    .line 536
    .line 537
    const-string v0, "TDRC"

    .line 538
    .line 539
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 540
    .line 541
    .line 542
    move-result-object v9

    .line 543
    goto :goto_7

    .line 544
    :cond_1e
    const v12, 0x415254

    .line 545
    .line 546
    .line 547
    if-ne v4, v12, :cond_1f

    .line 548
    .line 549
    const-string v0, "TPE1"

    .line 550
    .line 551
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 552
    .line 553
    .line 554
    move-result-object v9

    .line 555
    goto :goto_7

    .line 556
    :cond_1f
    const v12, 0x746f6f

    .line 557
    .line 558
    .line 559
    if-ne v4, v12, :cond_20

    .line 560
    .line 561
    const-string v0, "TSSE"

    .line 562
    .line 563
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 564
    .line 565
    .line 566
    move-result-object v9

    .line 567
    goto/16 :goto_7

    .line 568
    .line 569
    :cond_20
    const v12, 0x616c62

    .line 570
    .line 571
    .line 572
    if-ne v4, v12, :cond_21

    .line 573
    .line 574
    const-string v0, "TALB"

    .line 575
    .line 576
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 577
    .line 578
    .line 579
    move-result-object v9

    .line 580
    goto/16 :goto_7

    .line 581
    .line 582
    :cond_21
    const v12, 0x6c7972

    .line 583
    .line 584
    .line 585
    if-ne v4, v12, :cond_22

    .line 586
    .line 587
    const-string v0, "USLT"

    .line 588
    .line 589
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 590
    .line 591
    .line 592
    move-result-object v9

    .line 593
    goto/16 :goto_7

    .line 594
    .line 595
    :cond_22
    const v12, 0x67656e

    .line 596
    .line 597
    .line 598
    if-ne v4, v12, :cond_23

    .line 599
    .line 600
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 601
    .line 602
    .line 603
    move-result-object v9

    .line 604
    goto/16 :goto_7

    .line 605
    .line 606
    :cond_23
    const v0, 0x677270

    .line 607
    .line 608
    .line 609
    if-ne v4, v0, :cond_24

    .line 610
    .line 611
    const-string v0, "TIT1"

    .line 612
    .line 613
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 614
    .line 615
    .line 616
    move-result-object v9

    .line 617
    goto/16 :goto_7

    .line 618
    .line 619
    :cond_24
    const v0, 0x6d766e

    .line 620
    .line 621
    .line 622
    if-ne v4, v0, :cond_25

    .line 623
    .line 624
    const-string v0, "MVNM"

    .line 625
    .line 626
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 627
    .line 628
    .line 629
    move-result-object v9

    .line 630
    goto/16 :goto_7

    .line 631
    .line 632
    :cond_25
    const v0, 0x6d7669

    .line 633
    .line 634
    .line 635
    if-ne v4, v0, :cond_26

    .line 636
    .line 637
    const-string v0, "MVIN"

    .line 638
    .line 639
    invoke-static {v9, v0, v3, v2, v6}, Lt4/f;->d(ILjava/lang/String;LC3/K;ZZ)Ln4/h;

    .line 640
    .line 641
    .line 642
    move-result-object v9

    .line 643
    goto/16 :goto_7

    .line 644
    .line 645
    :cond_26
    :goto_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 646
    .line 647
    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    invoke-static {v9}, LD3/d;->a(I)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v0

    .line 661
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 662
    .line 663
    .line 664
    invoke-virtual {v3, v15}, LC3/K;->N(I)V

    .line 665
    .line 666
    .line 667
    const/4 v9, 0x0

    .line 668
    goto :goto_c

    .line 669
    :cond_27
    :goto_a
    :try_start_3
    const-string v0, "TCOM"

    .line 670
    .line 671
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 672
    .line 673
    .line 674
    move-result-object v9

    .line 675
    goto/16 :goto_7

    .line 676
    .line 677
    :cond_28
    :goto_b
    const-string v0, "TIT2"

    .line 678
    .line 679
    invoke-static {v9, v3, v0}, Lt4/f;->e(ILC3/K;Ljava/lang/String;)Ln4/m;

    .line 680
    .line 681
    .line 682
    move-result-object v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 683
    goto/16 :goto_7

    .line 684
    .line 685
    :goto_c
    if-eqz v9, :cond_29

    .line 686
    .line 687
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 688
    .line 689
    .line 690
    :cond_29
    const/16 v4, 0x8

    .line 691
    .line 692
    const/4 v10, 0x0

    .line 693
    const/4 v12, 0x4

    .line 694
    goto/16 :goto_2

    .line 695
    .line 696
    :goto_d
    invoke-virtual {v3, v15}, LC3/K;->N(I)V

    .line 697
    .line 698
    .line 699
    throw v0

    .line 700
    :cond_2a
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 701
    .line 702
    .line 703
    move-result v0

    .line 704
    if-eqz v0, :cond_2b

    .line 705
    .line 706
    :goto_e
    const/4 v10, 0x0

    .line 707
    goto :goto_f

    .line 708
    :cond_2b
    new-instance v10, Lz3/z;

    .line 709
    .line 710
    invoke-direct {v10, v1}, Lz3/z;-><init>(Ljava/util/List;)V

    .line 711
    .line 712
    .line 713
    goto :goto_f

    .line 714
    :cond_2c
    const/4 v10, -0x1

    .line 715
    add-int/2addr v11, v14

    .line 716
    invoke-virtual {v3, v11}, LC3/K;->N(I)V

    .line 717
    .line 718
    .line 719
    const/16 v4, 0x8

    .line 720
    .line 721
    const/4 v10, 0x0

    .line 722
    const/4 v12, 0x4

    .line 723
    goto/16 :goto_1

    .line 724
    .line 725
    :cond_2d
    const/16 v16, 0xc

    .line 726
    .line 727
    goto :goto_e

    .line 728
    :goto_f
    invoke-virtual {v5, v10}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    move-object v5, v0

    .line 733
    move/from16 v14, v16

    .line 734
    .line 735
    const/16 v11, 0x10

    .line 736
    .line 737
    const/16 v13, 0x8

    .line 738
    .line 739
    goto/16 :goto_1a

    .line 740
    .line 741
    :cond_2e
    const/4 v10, -0x1

    .line 742
    const/16 v16, 0xc

    .line 743
    .line 744
    const v0, 0x736d7461

    .line 745
    .line 746
    .line 747
    const/4 v1, 0x2

    .line 748
    if-ne v9, v0, :cond_3d

    .line 749
    .line 750
    invoke-virtual {v3, v7}, LC3/K;->N(I)V

    .line 751
    .line 752
    .line 753
    add-int v0, v7, v8

    .line 754
    .line 755
    move/from16 v4, v16

    .line 756
    .line 757
    invoke-virtual {v3, v4}, LC3/K;->O(I)V

    .line 758
    .line 759
    .line 760
    :goto_10
    iget v4, v3, LC3/K;->b:I

    .line 761
    .line 762
    if-ge v4, v0, :cond_3c

    .line 763
    .line 764
    invoke-virtual {v3}, LC3/K;->m()I

    .line 765
    .line 766
    .line 767
    move-result v9

    .line 768
    invoke-virtual {v3}, LC3/K;->m()I

    .line 769
    .line 770
    .line 771
    move-result v11

    .line 772
    const v12, 0x73617574

    .line 773
    .line 774
    .line 775
    if-ne v11, v12, :cond_3b

    .line 776
    .line 777
    const/16 v11, 0x10

    .line 778
    .line 779
    if-ge v9, v11, :cond_2f

    .line 780
    .line 781
    const/4 v10, 0x0

    .line 782
    const/16 v13, 0x8

    .line 783
    .line 784
    const/16 v14, 0xc

    .line 785
    .line 786
    goto/16 :goto_17

    .line 787
    .line 788
    :cond_2f
    const/4 v12, 0x4

    .line 789
    invoke-virtual {v3, v12}, LC3/K;->O(I)V

    .line 790
    .line 791
    .line 792
    move v4, v6

    .line 793
    move v9, v4

    .line 794
    move v13, v10

    .line 795
    :goto_11
    if-ge v4, v1, :cond_32

    .line 796
    .line 797
    invoke-virtual {v3}, LC3/K;->A()I

    .line 798
    .line 799
    .line 800
    move-result v10

    .line 801
    invoke-virtual {v3}, LC3/K;->A()I

    .line 802
    .line 803
    .line 804
    move-result v12

    .line 805
    if-nez v10, :cond_30

    .line 806
    .line 807
    move v13, v12

    .line 808
    goto :goto_12

    .line 809
    :cond_30
    if-ne v10, v2, :cond_31

    .line 810
    .line 811
    move v9, v12

    .line 812
    :cond_31
    :goto_12
    add-int/2addr v4, v2

    .line 813
    goto :goto_11

    .line 814
    :cond_32
    const v1, -0x7fffffff

    .line 815
    .line 816
    .line 817
    const/16 v4, 0xc

    .line 818
    .line 819
    if-ne v13, v4, :cond_33

    .line 820
    .line 821
    const/16 v0, 0xf0

    .line 822
    .line 823
    :goto_13
    const/16 v13, 0x8

    .line 824
    .line 825
    const/16 v14, 0xc

    .line 826
    .line 827
    goto :goto_15

    .line 828
    :cond_33
    const/16 v4, 0xd

    .line 829
    .line 830
    if-ne v13, v4, :cond_34

    .line 831
    .line 832
    const/16 v0, 0x78

    .line 833
    .line 834
    goto :goto_13

    .line 835
    :cond_34
    const/16 v4, 0x15

    .line 836
    .line 837
    if-eq v13, v4, :cond_35

    .line 838
    .line 839
    move v0, v1

    .line 840
    goto :goto_13

    .line 841
    :cond_35
    invoke-virtual {v3}, LC3/K;->a()I

    .line 842
    .line 843
    .line 844
    move-result v4

    .line 845
    const/16 v13, 0x8

    .line 846
    .line 847
    if-lt v4, v13, :cond_36

    .line 848
    .line 849
    iget v4, v3, LC3/K;->b:I

    .line 850
    .line 851
    add-int/2addr v4, v13

    .line 852
    if-le v4, v0, :cond_37

    .line 853
    .line 854
    :cond_36
    const/16 v14, 0xc

    .line 855
    .line 856
    goto :goto_14

    .line 857
    :cond_37
    invoke-virtual {v3}, LC3/K;->m()I

    .line 858
    .line 859
    .line 860
    move-result v0

    .line 861
    invoke-virtual {v3}, LC3/K;->m()I

    .line 862
    .line 863
    .line 864
    move-result v4

    .line 865
    const/16 v14, 0xc

    .line 866
    .line 867
    if-lt v0, v14, :cond_39

    .line 868
    .line 869
    const v0, 0x73726672

    .line 870
    .line 871
    .line 872
    if-eq v4, v0, :cond_38

    .line 873
    .line 874
    goto :goto_14

    .line 875
    :cond_38
    invoke-virtual {v3}, LC3/K;->B()I

    .line 876
    .line 877
    .line 878
    move-result v0

    .line 879
    goto :goto_15

    .line 880
    :cond_39
    :goto_14
    move v0, v1

    .line 881
    :goto_15
    if-ne v0, v1, :cond_3a

    .line 882
    .line 883
    :goto_16
    const/4 v10, 0x0

    .line 884
    goto :goto_17

    .line 885
    :cond_3a
    new-instance v10, Lz3/z;

    .line 886
    .line 887
    new-instance v1, Lo4/c;

    .line 888
    .line 889
    int-to-float v0, v0

    .line 890
    invoke-direct {v1, v0, v9}, Lo4/c;-><init>(FI)V

    .line 891
    .line 892
    .line 893
    new-array v0, v2, [Lz3/z$a;

    .line 894
    .line 895
    aput-object v1, v0, v6

    .line 896
    .line 897
    invoke-direct {v10, v0}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 898
    .line 899
    .line 900
    goto :goto_17

    .line 901
    :cond_3b
    const/16 v11, 0x10

    .line 902
    .line 903
    const/4 v12, 0x4

    .line 904
    const/16 v13, 0x8

    .line 905
    .line 906
    const/16 v14, 0xc

    .line 907
    .line 908
    add-int/2addr v4, v9

    .line 909
    invoke-virtual {v3, v4}, LC3/K;->N(I)V

    .line 910
    .line 911
    .line 912
    goto/16 :goto_10

    .line 913
    .line 914
    :cond_3c
    const/16 v11, 0x10

    .line 915
    .line 916
    const/16 v13, 0x8

    .line 917
    .line 918
    const/16 v14, 0xc

    .line 919
    .line 920
    goto :goto_16

    .line 921
    :goto_17
    invoke-virtual {v5, v10}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    :goto_18
    move-object v5, v0

    .line 926
    goto :goto_1a

    .line 927
    :cond_3d
    move/from16 v14, v16

    .line 928
    .line 929
    const/16 v11, 0x10

    .line 930
    .line 931
    const/16 v13, 0x8

    .line 932
    .line 933
    const v0, -0x56878686

    .line 934
    .line 935
    .line 936
    if-ne v9, v0, :cond_3e

    .line 937
    .line 938
    invoke-virtual {v3}, LC3/K;->x()S

    .line 939
    .line 940
    .line 941
    move-result v0

    .line 942
    invoke-virtual {v3, v1}, LC3/K;->O(I)V

    .line 943
    .line 944
    .line 945
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 946
    .line 947
    invoke-virtual {v3, v0, v1}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 948
    .line 949
    .line 950
    move-result-object v0

    .line 951
    const/16 v1, 0x2b

    .line 952
    .line 953
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 954
    .line 955
    .line 956
    move-result v1

    .line 957
    const/16 v4, 0x2d

    .line 958
    .line 959
    invoke-virtual {v0, v4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 960
    .line 961
    .line 962
    move-result v4

    .line 963
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 964
    .line 965
    .line 966
    move-result v1

    .line 967
    :try_start_4
    invoke-virtual {v0, v6, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v4

    .line 971
    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 972
    .line 973
    .line 974
    move-result v4

    .line 975
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 976
    .line 977
    .line 978
    move-result v9

    .line 979
    sub-int/2addr v9, v2

    .line 980
    invoke-virtual {v0, v1, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v0

    .line 984
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 985
    .line 986
    .line 987
    move-result v0

    .line 988
    new-instance v1, Lz3/z;

    .line 989
    .line 990
    new-instance v9, LD3/e;

    .line 991
    .line 992
    invoke-direct {v9, v4, v0}, LD3/e;-><init>(FF)V

    .line 993
    .line 994
    .line 995
    new-array v0, v2, [Lz3/z$a;

    .line 996
    .line 997
    aput-object v9, v0, v6

    .line 998
    .line 999
    invoke-direct {v1, v0}, Lz3/z;-><init>([Lz3/z$a;)V
    :try_end_4
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_0

    .line 1000
    .line 1001
    .line 1002
    move-object v10, v1

    .line 1003
    goto :goto_19

    .line 1004
    :catch_0
    const/4 v10, 0x0

    .line 1005
    :goto_19
    invoke-virtual {v5, v10}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v0

    .line 1009
    goto :goto_18

    .line 1010
    :cond_3e
    :goto_1a
    add-int/2addr v7, v8

    .line 1011
    invoke-virtual {v3, v7}, LC3/K;->N(I)V

    .line 1012
    .line 1013
    .line 1014
    move v4, v13

    .line 1015
    goto/16 :goto_0

    .line 1016
    .line 1017
    :cond_3f
    return-object v5
.end method

.method public static k(LC3/K;IIIILjava/lang/String;ILz3/p;Lt4/b$g;I)V
    .locals 61
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    move-object/from16 v0, p0

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p7

    move-object/from16 v4, p8

    const/16 v16, 0xa

    const/16 v17, 0xb

    const/16 v5, 0x10

    const/16 v18, 0x7

    add-int/lit8 v11, v1, 0x10

    .line 1
    invoke-virtual {v0, v11}, LC3/K;->N(I)V

    .line 2
    invoke-virtual {v0, v5}, LC3/K;->O(I)V

    .line 3
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v11

    const/16 v19, 0x5

    .line 4
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v7

    const/16 v20, 0x3

    const/16 v10, 0x32

    .line 5
    invoke-virtual {v0, v10}, LC3/K;->O(I)V

    .line 6
    iget v10, v0, LC3/K;->b:I

    const/16 v21, 0x8

    const v15, 0x656e6376

    const/16 v22, 0x4

    move/from16 v13, p1

    if-ne v13, v15, :cond_6

    .line 7
    invoke-static {v0, v1, v2}, Lt4/b;->h(LC3/K;II)Landroid/util/Pair;

    move-result-object v15

    if-eqz v15, :cond_5

    .line 8
    iget-object v13, v15, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    if-nez v3, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    .line 9
    :cond_0
    iget-object v8, v15, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v8, Lt4/m;

    iget-object v8, v8, Lt4/m;->b:Ljava/lang/String;

    invoke-virtual {v3, v8}, Lz3/p;->a(Ljava/lang/String;)Lz3/p;

    move-result-object v3

    :goto_0
    if-eqz v3, :cond_3

    const/4 v8, 0x0

    const/16 v25, 0x1

    .line 10
    :goto_1
    iget v6, v3, Lz3/p;->d:I

    if-ge v8, v6, :cond_4

    .line 11
    iget-object v6, v3, Lz3/p;->a:[Lz3/p$b;

    aget-object v6, v6, v8

    .line 12
    sget-object v12, Lz3/k;->e:Ljava/util/UUID;

    iget-object v14, v6, Lz3/p$b;->b:Ljava/util/UUID;

    invoke-virtual {v12, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v12

    .line 13
    iget-object v14, v15, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v14, Lt4/m;

    iget-boolean v9, v14, Lt4/m;->a:Z

    .line 14
    iget-object v14, v14, Lt4/m;->c:LZ3/M$a;

    iget-object v14, v14, LZ3/M$a;->b:[B

    new-array v1, v5, [B

    invoke-static {v14, v1}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v1

    .line 15
    iget-object v6, v6, Lz3/p$b;->e:[B

    if-eqz v6, :cond_1

    move/from16 v14, v25

    goto :goto_2

    :cond_1
    const/4 v14, 0x0

    :goto_2
    if-eqz v12, :cond_2

    if-eqz v9, :cond_2

    if-eqz v14, :cond_2

    if-eqz v1, :cond_2

    .line 16
    invoke-static {v6}, Lt4/i;->b([B)[B

    move-result-object v1

    .line 17
    iget-object v6, v15, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Lt4/m;

    iget-object v6, v6, Lt4/m;->c:LZ3/M$a;

    iget-object v6, v6, LZ3/M$a;->b:[B

    const/4 v8, 0x0

    invoke-static {v1, v8, v6, v8, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_3

    :cond_2
    add-int/lit8 v8, v8, 0x1

    move/from16 v1, p2

    goto :goto_1

    :cond_3
    const/16 v25, 0x1

    .line 18
    :cond_4
    :goto_3
    iget-object v1, v4, Lt4/b$g;->a:[Lt4/m;

    iget-object v6, v15, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v6, Lt4/m;

    aput-object v6, v1, p9

    goto :goto_4

    :cond_5
    const/16 v25, 0x1

    .line 19
    :goto_4
    invoke-virtual {v0, v10}, LC3/K;->N(I)V

    goto :goto_5

    :cond_6
    const/16 v25, 0x1

    :goto_5
    const v1, 0x6d317620

    .line 20
    const-string v6, "video/3gpp"

    if-ne v13, v1, :cond_7

    .line 21
    const-string v1, "video/mpeg"

    goto :goto_6

    :cond_7
    const v1, 0x48323633

    if-ne v13, v1, :cond_8

    move-object v1, v6

    goto :goto_6

    :cond_8
    const/4 v1, 0x0

    :goto_6
    const/high16 v9, 0x3f800000    # 1.0f

    move v12, v10

    move/from16 v39, v21

    move/from16 v40, v39

    const/4 v5, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, -0x1

    const/16 v32, -0x1

    const/16 v33, -0x1

    const/16 v34, -0x1

    const/16 v35, -0x1

    const/16 v36, -0x1

    const/16 v37, -0x1

    const/16 v38, -0x1

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    move v10, v9

    const/4 v9, 0x0

    :goto_7
    sub-int v8, v12, p2

    if-ge v8, v2, :cond_9

    .line 22
    invoke-virtual {v0, v12}, LC3/K;->N(I)V

    .line 23
    iget v8, v0, LC3/K;->b:I

    move-object/from16 p7, v6

    .line 24
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v6

    move/from16 p9, v9

    if-nez v6, :cond_a

    .line 25
    iget v9, v0, LC3/K;->b:I

    sub-int v9, v9, p2

    if-ne v9, v2, :cond_a

    :cond_9
    move-object/from16 v43, v5

    move/from16 v49, v7

    move/from16 v48, v10

    move/from16 v50, v11

    move-object/from16 v45, v14

    move-object/from16 v51, v15

    move/from16 v2, v31

    move/from16 v14, v36

    move/from16 v36, v37

    move/from16 v7, v38

    move/from16 v38, v39

    move/from16 v39, v40

    move-object/from16 v37, v1

    move-object/from16 v40, v3

    goto/16 :goto_6b

    :cond_a
    if-lez v6, :cond_b

    move/from16 v9, v25

    goto :goto_8

    :cond_b
    const/4 v9, 0x0

    .line 26
    :goto_8
    const-string v2, "childAtomSize must be positive"

    invoke-static {v2, v9}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 27
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v9

    move/from16 v44, v12

    const v12, 0x61766343

    if-ne v9, v12, :cond_e

    if-nez v1, :cond_c

    move/from16 v1, v25

    :goto_9
    const/4 v2, 0x0

    goto :goto_a

    :cond_c
    const/4 v1, 0x0

    goto :goto_9

    .line 28
    :goto_a
    invoke-static {v2, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    add-int/lit8 v8, v8, 0x8

    .line 29
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 30
    invoke-static {v0}, LZ3/d;->a(LC3/K;)LZ3/d;

    move-result-object v1

    .line 31
    iget v2, v1, LZ3/d;->b:I

    iput v2, v4, Lt4/b$g;->c:I

    if-nez p9, :cond_d

    .line 32
    iget v10, v1, LZ3/d;->k:F

    .line 33
    :cond_d
    iget-object v5, v1, LZ3/d;->a:Ljava/util/ArrayList;

    const-string v2, "video/avc"

    iget-object v8, v1, LZ3/d;->l:Ljava/lang/String;

    iget v9, v1, LZ3/d;->j:I

    iget v12, v1, LZ3/d;->g:I

    move-object/from16 v29, v2

    iget v2, v1, LZ3/d;->h:I

    move/from16 v32, v2

    iget v2, v1, LZ3/d;->i:I

    move/from16 v36, v2

    iget v2, v1, LZ3/d;->e:I

    iget v1, v1, LZ3/d;->f:I

    move/from16 v39, v2

    move-object/from16 v40, v3

    move/from16 v49, v7

    move/from16 v50, v11

    move-object/from16 v51, v15

    move/from16 v15, v21

    move/from16 v3, v25

    move-object/from16 v37, v29

    move/from16 v7, v32

    move/from16 v38, v36

    move-object/from16 v2, v43

    const/4 v11, 0x2

    const/16 v23, 0xc

    move-object/from16 v43, v5

    move-object/from16 v29, v8

    move/from16 v32, v9

    move/from16 v36, v12

    move/from16 v5, v20

    const/4 v8, 0x0

    move/from16 v9, p9

    move v12, v1

    :goto_b
    const/4 v1, -0x1

    goto/16 :goto_6a

    :cond_e
    const v12, 0x68766343

    move-object/from16 v45, v14

    const-string v14, "video/hevc"

    if-ne v9, v12, :cond_12

    if-nez v1, :cond_f

    move/from16 v1, v25

    :goto_c
    const/4 v2, 0x0

    goto :goto_d

    :cond_f
    const/4 v1, 0x0

    goto :goto_c

    .line 34
    :goto_d
    invoke-static {v2, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    add-int/lit8 v8, v8, 0x8

    .line 35
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    const/4 v8, 0x0

    .line 36
    invoke-static {v0, v8, v2}, LZ3/A;->a(LC3/K;ZLD3/g$k;)LZ3/A;

    move-result-object v1

    .line 37
    iget v2, v1, LZ3/A;->b:I

    iput v2, v4, Lt4/b$g;->c:I

    if-nez p9, :cond_10

    .line 38
    iget v10, v1, LZ3/A;->l:F

    .line 39
    :cond_10
    iget v2, v1, LZ3/A;->k:I

    const/4 v5, -0x1

    if-eq v2, v5, :cond_11

    move/from16 v31, v2

    .line 40
    :cond_11
    iget-object v5, v1, LZ3/A;->a:Ljava/util/List;

    iget v2, v1, LZ3/A;->m:I

    iget v8, v1, LZ3/A;->c:I

    iget-object v9, v1, LZ3/A;->n:Ljava/lang/String;

    iget v12, v1, LZ3/A;->d:I

    move/from16 v29, v2

    iget v2, v1, LZ3/A;->e:I

    move/from16 v32, v2

    iget v2, v1, LZ3/A;->h:I

    move/from16 v33, v2

    iget v2, v1, LZ3/A;->i:I

    move/from16 v34, v2

    iget v2, v1, LZ3/A;->j:I

    move/from16 v35, v2

    iget v2, v1, LZ3/A;->f:I

    move/from16 v36, v2

    iget v2, v1, LZ3/A;->g:I

    iget-object v1, v1, LZ3/A;->o:LD3/g$k;

    move-object/from16 v40, v3

    move-object/from16 v43, v5

    move/from16 v49, v7

    move/from16 v50, v11

    move-object/from16 v37, v14

    move-object/from16 v51, v15

    move/from16 v5, v20

    move/from16 v15, v21

    move/from16 v3, v25

    move/from16 v7, v34

    move/from16 v38, v35

    move/from16 v39, v36

    move-object/from16 v14, v45

    const/4 v11, 0x2

    const/16 v23, 0xc

    move/from16 v34, v12

    move/from16 v35, v32

    move/from16 v36, v33

    move v12, v2

    move/from16 v33, v8

    move/from16 v32, v29

    const/4 v8, 0x0

    move-object v2, v1

    move-object/from16 v29, v9

    const/4 v1, -0x1

    :goto_e
    move/from16 v9, p9

    goto/16 :goto_6a

    :cond_12
    const v12, 0x6c687643

    if-ne v9, v12, :cond_1e

    .line 41
    invoke-virtual {v14, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "lhvC must follow hvcC atom"

    .line 42
    invoke-static {v2, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    move-object/from16 v12, v43

    if-eqz v12, :cond_13

    .line 43
    iget-object v1, v12, LD3/g$k;->a:LUf/E;

    .line 44
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    const/4 v2, 0x2

    if-lt v1, v2, :cond_13

    move/from16 v1, v25

    goto :goto_f

    :cond_13
    const/4 v1, 0x0

    :goto_f
    const-string v2, "must have at least two layers"

    .line 45
    invoke-static {v2, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    add-int/lit8 v8, v8, 0x8

    .line 46
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 47
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v1, v25

    .line 48
    invoke-static {v0, v1, v12}, LZ3/A;->a(LC3/K;ZLD3/g$k;)LZ3/A;

    move-result-object v2

    .line 49
    iget v1, v4, Lt4/b$g;->c:I

    iget v8, v2, LZ3/A;->b:I

    if-ne v1, v8, :cond_14

    const/4 v1, 0x1

    goto :goto_10

    :cond_14
    const/4 v1, 0x0

    :goto_10
    const-string v8, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms"

    invoke-static {v8, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 50
    iget v1, v2, LZ3/A;->h:I

    const/4 v8, -0x1

    move/from16 v14, v36

    if-eq v1, v8, :cond_16

    if-ne v14, v1, :cond_15

    const/4 v1, 0x1

    goto :goto_11

    :cond_15
    const/4 v1, 0x0

    .line 51
    :goto_11
    const-string v9, "colorSpace must be the same for both views"

    invoke-static {v9, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 52
    :cond_16
    iget v1, v2, LZ3/A;->i:I

    move/from16 v9, v37

    if-eq v1, v8, :cond_18

    if-ne v9, v1, :cond_17

    const/4 v1, 0x1

    goto :goto_12

    :cond_17
    const/4 v1, 0x0

    .line 53
    :goto_12
    const-string v8, "colorRange must be the same for both views"

    invoke-static {v8, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 54
    :cond_18
    iget v1, v2, LZ3/A;->j:I

    const/4 v8, -0x1

    if-eq v1, v8, :cond_1a

    move/from16 v8, v38

    if-ne v8, v1, :cond_19

    const/4 v1, 0x1

    :goto_13
    move/from16 v29, v8

    goto :goto_14

    :cond_19
    const/4 v1, 0x0

    goto :goto_13

    .line 55
    :goto_14
    const-string v8, "colorTransfer must be the same for both views"

    invoke-static {v8, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    goto :goto_15

    :cond_1a
    move/from16 v29, v38

    .line 56
    :goto_15
    iget v1, v2, LZ3/A;->f:I

    move/from16 v8, v39

    if-ne v8, v1, :cond_1b

    const/4 v1, 0x1

    :goto_16
    move/from16 v36, v8

    goto :goto_17

    :cond_1b
    const/4 v1, 0x0

    goto :goto_16

    :goto_17
    const-string v8, "bitdepthLuma must be the same for both views"

    invoke-static {v8, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 57
    iget v1, v2, LZ3/A;->g:I

    move/from16 v8, v40

    if-ne v8, v1, :cond_1c

    const/4 v1, 0x1

    :goto_18
    move/from16 v37, v8

    goto :goto_19

    :cond_1c
    const/4 v1, 0x0

    goto :goto_18

    :goto_19
    const-string v8, "bitdepthChroma must be the same for both views"

    invoke-static {v8, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    if-eqz v5, :cond_1d

    .line 58
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 59
    new-instance v1, LUf/E$a;

    invoke-direct {v1}, LUf/E$a;-><init>()V

    .line 60
    invoke-virtual {v1, v5}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 61
    iget-object v5, v2, LZ3/A;->a:Ljava/util/List;

    invoke-virtual {v1, v5}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 62
    invoke-virtual {v1}, LUf/E$a;->g()LUf/l0;

    move-result-object v5

    goto :goto_1a

    .line 63
    :cond_1d
    const-string v1, "initializationData must be already set from hvcC atom"

    const/4 v8, 0x0

    invoke-static {v1, v8}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 64
    :goto_1a
    const-string v1, "video/mv-hevc"

    iget-object v2, v2, LZ3/A;->n:Ljava/lang/String;

    move-object/from16 v40, v3

    move-object/from16 v43, v5

    move/from16 v49, v7

    move v7, v9

    move/from16 v50, v11

    move-object/from16 v51, v15

    move/from16 v5, v20

    move/from16 v15, v21

    move/from16 v38, v29

    move/from16 v39, v36

    const/4 v3, 0x1

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v23, 0xc

    move/from16 v9, p9

    move-object/from16 v29, v2

    move-object v2, v12

    move/from16 v36, v14

    move/from16 v12, v37

    move-object/from16 v14, v45

    :goto_1b
    move-object/from16 v37, v1

    goto/16 :goto_b

    :cond_1e
    move/from16 v14, v36

    move/from16 v36, v37

    move-object/from16 v12, v43

    move-object/from16 v37, v1

    move/from16 v1, v38

    move/from16 v38, v39

    move/from16 v39, v40

    move-object/from16 v40, v3

    const v3, 0x76766343

    move-object/from16 v43, v5

    if-ne v9, v3, :cond_2d

    if-nez v37, :cond_1f

    const/4 v2, 0x1

    :goto_1c
    const/4 v3, 0x0

    goto :goto_1d

    :cond_1f
    const/4 v2, 0x0

    goto :goto_1c

    .line 65
    :goto_1d
    invoke-static {v3, v2}, LZ3/q;->a(Ljava/lang/String;Z)V

    add-int/lit8 v8, v8, 0x8

    .line 66
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 67
    :try_start_0
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v2

    if-nez v2, :cond_2c

    .line 68
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v2
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v3, 0x1

    shr-int/lit8 v8, v2, 0x1

    and-int/lit8 v8, v8, 0x3

    and-int/2addr v2, v3

    if-eqz v2, :cond_20

    move/from16 v25, v3

    goto :goto_1e

    :cond_20
    const/16 v25, 0x0

    :goto_1e
    add-int/2addr v8, v3

    .line 69
    const-string v2, "L"

    if-eqz v25, :cond_25

    .line 70
    :try_start_1
    invoke-virtual {v0, v3}, LC3/K;->O(I)V

    .line 71
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v3

    shr-int/lit8 v3, v3, 0x4

    and-int/lit8 v3, v3, 0x7

    .line 72
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v9

    shr-int/lit8 v9, v9, 0x5

    and-int/lit8 v9, v9, 0x7

    .line 73
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v29

    const/16 v47, 0x7f

    and-int/lit8 v5, v29, 0x3f

    .line 74
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v29

    const/16 v25, 0x1

    shr-int/lit8 v32, v29, 0x1

    and-int/lit8 v32, v32, 0x7f

    and-int/lit8 v29, v29, 0x1

    if-eqz v29, :cond_21

    .line 75
    const-string v2, "H"

    .line 76
    :cond_21
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v29

    .line 77
    invoke-virtual {v0, v5}, LC3/K;->O(I)V

    const/4 v5, 0x1

    if-le v3, v5, :cond_23

    .line 78
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v37

    move-object/from16 v38, v2

    move/from16 v25, v5

    const/4 v5, 0x0

    :goto_1f
    add-int/lit8 v2, v3, -0x1

    if-ge v5, v2, :cond_24

    rsub-int/lit8 v2, v5, 0x7

    shr-int v2, v37, v2

    and-int/lit8 v2, v2, 0x1

    if-eqz v2, :cond_22

    move/from16 v2, v25

    .line 79
    invoke-virtual {v0, v2}, LC3/K;->O(I)V

    goto :goto_20

    :cond_22
    move/from16 v2, v25

    :goto_20
    add-int/2addr v5, v2

    move/from16 v25, v2

    goto :goto_1f

    :cond_23
    move-object/from16 v38, v2

    .line 80
    :cond_24
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v2

    mul-int/lit8 v2, v2, 0x4

    .line 81
    invoke-virtual {v0, v2}, LC3/K;->O(I)V

    const/4 v2, 0x6

    .line 82
    invoke-virtual {v0, v2}, LC3/K;->O(I)V

    move/from16 v5, v29

    move/from16 v3, v32

    move-object/from16 v2, v38

    move/from16 v29, v9

    goto :goto_21

    :cond_25
    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v29, 0x0

    .line 83
    :goto_21
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v9

    move/from16 v48, v10

    .line 84
    iget v10, v0, LC3/K;->b:I

    move/from16 v49, v7

    move/from16 v50, v11

    const/4 v7, 0x0

    const/4 v11, 0x0

    :goto_22
    if-ge v7, v9, :cond_28

    .line 85
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v32

    move/from16 v37, v7

    and-int/lit8 v7, v32, 0x1f

    move-object/from16 v51, v15

    const/16 v15, 0xd

    if-eq v7, v15, :cond_26

    const/16 v15, 0xc

    if-eq v7, v15, :cond_26

    .line 86
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v7

    goto :goto_23

    :cond_26
    const/4 v7, 0x1

    :goto_23
    const/4 v15, 0x0

    :goto_24
    if-ge v15, v7, :cond_27

    move/from16 v32, v7

    .line 87
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v7

    add-int/lit8 v38, v7, 0x4

    add-int v11, v38, v11

    .line 88
    invoke-virtual {v0, v7}, LC3/K;->O(I)V

    const/16 v25, 0x1

    add-int/lit8 v15, v15, 0x1

    move/from16 v7, v32

    goto :goto_24

    :cond_27
    const/16 v25, 0x1

    add-int/lit8 v7, v37, 0x1

    move-object/from16 v15, v51

    goto :goto_22

    :cond_28
    move-object/from16 v51, v15

    .line 89
    invoke-virtual {v0, v10}, LC3/K;->N(I)V

    .line 90
    new-array v7, v11, [B

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_25
    if-ge v10, v9, :cond_2b

    .line 91
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v15

    and-int/lit8 v15, v15, 0x1f

    move/from16 v32, v9

    const/16 v9, 0xd

    if-eq v15, v9, :cond_29

    const/16 v9, 0xc

    if-eq v15, v9, :cond_29

    .line 92
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v9

    goto :goto_26

    :cond_29
    const/4 v9, 0x1

    :goto_26
    const/4 v15, 0x0

    :goto_27
    if-ge v15, v9, :cond_2a

    move/from16 v37, v9

    .line 93
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v9

    move/from16 v38, v10

    .line 94
    sget-object v10, LD3/g;->a:[B

    move/from16 v52, v1

    move/from16 v39, v15

    move/from16 v15, v22

    const/4 v1, 0x0

    invoke-static {v10, v1, v7, v11, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v11, v15

    .line 95
    invoke-virtual {v0, v7, v11, v9}, LC3/K;->k([BII)V

    add-int/2addr v11, v9

    const/16 v25, 0x1

    add-int/lit8 v15, v39, 0x1

    move/from16 v9, v37

    move/from16 v10, v38

    move/from16 v1, v52

    const/16 v22, 0x4

    goto :goto_27

    :cond_2a
    move/from16 v52, v1

    move/from16 v38, v10

    const/16 v25, 0x1

    add-int/lit8 v10, v38, 0x1

    move/from16 v9, v32

    const/16 v22, 0x4

    goto :goto_25

    :cond_2b
    move/from16 v52, v1

    .line 96
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "vvc1."

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "."

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 97
    invoke-static {v7}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v5
    :try_end_1
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0

    add-int/lit8 v39, v29, 0x8

    .line 98
    iput v8, v4, Lt4/b$g;->c:I

    .line 99
    const-string v2, "video/vvc"

    move/from16 v9, p9

    move-object/from16 v29, v1

    move-object/from16 v37, v2

    move-object/from16 v43, v5

    move-object v2, v12

    move/from16 v5, v20

    move/from16 v15, v21

    move/from16 v7, v36

    move/from16 v12, v39

    move/from16 v10, v48

    move/from16 v38, v52

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v23, 0xc

    const/16 v32, 0x10

    :goto_28
    move/from16 v36, v14

    move-object/from16 v14, v45

    goto/16 :goto_6a

    .line 100
    :cond_2c
    :try_start_2
    const-string v0, "Unsupported VVC version"

    const/4 v2, 0x0

    invoke-static {v2, v0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception v0

    .line 101
    const-string v1, "Error parsing VVC configuration"

    invoke-static {v0, v1}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_2d
    move/from16 v52, v1

    move/from16 v49, v7

    move/from16 v48, v10

    move/from16 v50, v11

    move-object/from16 v51, v15

    const/16 v47, 0x7f

    const v1, 0x76657875

    if-ne v9, v1, :cond_3d

    add-int/lit8 v15, v8, 0x8

    .line 102
    invoke-virtual {v0, v15}, LC3/K;->N(I)V

    .line 103
    iget v1, v0, LC3/K;->b:I

    const/4 v3, 0x0

    :goto_29
    sub-int v5, v1, v8

    if-ge v5, v6, :cond_36

    .line 104
    invoke-virtual {v0, v1}, LC3/K;->N(I)V

    .line 105
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v5

    if-lez v5, :cond_2e

    const/4 v7, 0x1

    goto :goto_2a

    :cond_2e
    const/4 v7, 0x0

    .line 106
    :goto_2a
    invoke-static {v2, v7}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 107
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v7

    const v9, 0x65796573

    if-ne v7, v9, :cond_35

    add-int/lit8 v15, v1, 0x8

    .line 108
    invoke-virtual {v0, v15}, LC3/K;->N(I)V

    .line 109
    iget v3, v0, LC3/K;->b:I

    :goto_2b
    sub-int v7, v3, v1

    if-ge v7, v5, :cond_34

    .line 110
    invoke-virtual {v0, v3}, LC3/K;->N(I)V

    .line 111
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v7

    if-lez v7, :cond_2f

    const/4 v9, 0x1

    goto :goto_2c

    :cond_2f
    const/4 v9, 0x0

    .line 112
    :goto_2c
    invoke-static {v2, v9}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 113
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v9

    const v10, 0x73747269

    if-ne v9, v10, :cond_33

    const/4 v15, 0x4

    .line 114
    invoke-virtual {v0, v15}, LC3/K;->O(I)V

    .line 115
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v3

    .line 116
    new-instance v7, Lt4/b$d;

    new-instance v9, Lt4/b$f;

    const/4 v10, 0x1

    and-int/lit8 v11, v3, 0x1

    if-ne v11, v10, :cond_30

    const/4 v10, 0x1

    :goto_2d
    const/4 v11, 0x2

    goto :goto_2e

    :cond_30
    const/4 v10, 0x0

    goto :goto_2d

    :goto_2e
    and-int/lit8 v15, v3, 0x2

    if-ne v15, v11, :cond_31

    const/4 v11, 0x1

    goto :goto_2f

    :cond_31
    const/4 v11, 0x0

    :goto_2f
    and-int/lit8 v3, v3, 0x8

    move/from16 v15, v21

    if-ne v3, v15, :cond_32

    const/4 v3, 0x1

    goto :goto_30

    :cond_32
    const/4 v3, 0x0

    :goto_30
    invoke-direct {v9, v10, v11, v3}, Lt4/b$f;-><init>(ZZZ)V

    invoke-direct {v7, v9}, Lt4/b$d;-><init>(Lt4/b$f;)V

    goto :goto_31

    :cond_33
    add-int/2addr v3, v7

    const/16 v21, 0x8

    goto :goto_2b

    :cond_34
    const/4 v7, 0x0

    :goto_31
    move-object v3, v7

    :cond_35
    add-int/2addr v1, v5

    const/16 v21, 0x8

    goto :goto_29

    :cond_36
    if-nez v3, :cond_37

    const/4 v1, 0x0

    goto :goto_32

    .line 117
    :cond_37
    new-instance v1, Lt4/b$j;

    invoke-direct {v1, v3}, Lt4/b$j;-><init>(Lt4/b$d;)V

    :goto_32
    if-eqz v1, :cond_39

    .line 118
    iget-object v1, v1, Lt4/b$j;->a:Lt4/b$d;

    .line 119
    iget-object v1, v1, Lt4/b$d;->a:Lt4/b$f;

    if-eqz v12, :cond_3a

    iget-object v2, v12, LD3/g$k;->a:LUf/E;

    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    move-result v2

    const/4 v11, 0x2

    if-lt v2, v11, :cond_3a

    .line 120
    iget-boolean v2, v1, Lt4/b$f;->a:Z

    if-eqz v2, :cond_38

    .line 121
    iget-boolean v2, v1, Lt4/b$f;->b:Z

    if-eqz v2, :cond_38

    const/4 v2, 0x1

    goto :goto_33

    :cond_38
    const/4 v2, 0x0

    .line 122
    :goto_33
    const-string v3, "both eye views must be marked as available"

    .line 123
    invoke-static {v3, v2}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 124
    iget-boolean v1, v1, Lt4/b$f;->c:Z

    const/16 v25, 0x1

    xor-int/lit8 v1, v1, 0x1

    const-string v2, "for MV-HEVC, eye_views_reversed must be set to false"

    .line 125
    invoke-static {v2, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    :cond_39
    move/from16 v2, v31

    goto :goto_35

    :cond_3a
    move/from16 v2, v31

    const/4 v8, -0x1

    if-ne v2, v8, :cond_3c

    .line 126
    iget-boolean v1, v1, Lt4/b$f;->c:Z

    if-eqz v1, :cond_3b

    move/from16 v1, v19

    goto :goto_34

    :cond_3b
    const/4 v1, 0x4

    :goto_34
    move/from16 v31, v1

    goto :goto_36

    :cond_3c
    :goto_35
    move/from16 v31, v2

    :goto_36
    move/from16 v9, p9

    move-object v2, v12

    move/from16 v5, v20

    move/from16 v7, v36

    move/from16 v12, v39

    move/from16 v10, v48

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v15, 0x8

    :goto_37
    const/16 v23, 0xc

    move/from16 v36, v14

    move/from16 v39, v38

    move-object/from16 v14, v45

    move/from16 v38, v52

    goto/16 :goto_6a

    :cond_3d
    move/from16 v2, v31

    const v1, 0x64766343

    if-eq v9, v1, :cond_3e

    const v1, 0x64767643

    if-eq v9, v1, :cond_3e

    const v1, 0x64767743

    if-ne v9, v1, :cond_3f

    :cond_3e
    move-object/from16 v31, v12

    move/from16 v5, v20

    move/from16 v7, v52

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v15, 0x8

    const/16 v23, 0xc

    goto/16 :goto_69

    :cond_3f
    const v1, 0x76706343

    if-ne v9, v1, :cond_45

    if-nez v37, :cond_40

    const/4 v1, 0x1

    :goto_38
    const/4 v3, 0x0

    goto :goto_39

    :cond_40
    const/4 v1, 0x0

    goto :goto_38

    .line 127
    :goto_39
    invoke-static {v3, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    const v1, 0x76703038

    .line 128
    const-string v3, "video/x-vnd.on2.vp9"

    if-ne v13, v1, :cond_41

    const-string v1, "video/x-vnd.on2.vp8"

    :goto_3a
    const/16 v23, 0xc

    goto :goto_3b

    :cond_41
    move-object v1, v3

    goto :goto_3a

    :goto_3b
    add-int/lit8 v8, v8, 0xc

    .line 129
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 130
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v5

    int-to-byte v5, v5

    .line 131
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v7

    int-to-byte v7, v7

    .line 132
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v8

    const/16 v22, 0x4

    shr-int/lit8 v9, v8, 0x4

    const/16 v25, 0x1

    shr-int/lit8 v10, v8, 0x1

    and-int/lit8 v10, v10, 0x7

    int-to-byte v10, v10

    .line 133
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_42

    int-to-byte v3, v9

    .line 134
    sget-object v11, LC3/l;->a:[B

    const/16 v15, 0xc

    .line 135
    new-array v11, v15, [B

    const/16 v28, 0x0

    aput-byte v25, v11, v28

    aput-byte v25, v11, v25

    const/16 v26, 0x2

    aput-byte v5, v11, v26

    aput-byte v26, v11, v20

    const/16 v22, 0x4

    aput-byte v25, v11, v22

    aput-byte v7, v11, v19

    const/16 v24, 0x6

    aput-byte v20, v11, v24

    aput-byte v25, v11, v18

    const/16 v21, 0x8

    aput-byte v3, v11, v21

    const/16 v3, 0x9

    aput-byte v22, v11, v3

    aput-byte v25, v11, v16

    aput-byte v10, v11, v17

    invoke-static {v11}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v5

    goto :goto_3c

    :cond_42
    move-object/from16 v5, v43

    :goto_3c
    and-int/lit8 v3, v8, 0x1

    if-eqz v3, :cond_43

    const/4 v3, 0x1

    goto :goto_3d

    :cond_43
    const/4 v3, 0x0

    .line 136
    :goto_3d
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v7

    .line 137
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v8

    .line 138
    invoke-static {v7}, Lz3/l;->f(I)I

    move-result v36

    if-eqz v3, :cond_44

    const/4 v3, 0x1

    goto :goto_3e

    :cond_44
    const/4 v3, 0x2

    .line 139
    :goto_3e
    invoke-static {v8}, Lz3/l;->g(I)I

    move-result v38

    move-object/from16 v37, v1

    move/from16 v31, v2

    move v7, v3

    move-object/from16 v43, v5

    move/from16 v39, v9

    move-object v2, v12

    move/from16 v5, v20

    move-object/from16 v14, v45

    move/from16 v10, v48

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v15, 0x8

    const/16 v23, 0xc

    move/from16 v9, p9

    move/from16 v12, v39

    goto/16 :goto_6a

    :cond_45
    const v1, 0x61763143

    if-ne v9, v1, :cond_5e

    const/16 v21, 0x8

    add-int/lit8 v1, v6, -0x8

    .line 140
    new-array v3, v1, [B

    const/4 v5, 0x0

    .line 141
    invoke-virtual {v0, v3, v5, v1}, LC3/K;->k([BII)V

    .line 142
    invoke-static {v3}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v5

    add-int/lit8 v8, v8, 0x8

    .line 143
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 144
    new-instance v1, LC3/I;

    .line 145
    iget-object v3, v0, LC3/K;->a:[B

    .line 146
    array-length v7, v3

    invoke-direct {v1, v3, v7}, LC3/I;-><init>([BI)V

    .line 147
    iget v3, v0, LC3/K;->b:I

    const/16 v21, 0x8

    mul-int/lit8 v3, v3, 0x8

    .line 148
    invoke-virtual {v1, v3}, LC3/I;->m(I)V

    const/4 v10, 0x1

    .line 149
    invoke-virtual {v1, v10}, LC3/I;->p(I)V

    move/from16 v3, v20

    .line 150
    invoke-virtual {v1, v3}, LC3/I;->g(I)I

    move-result v7

    const/4 v3, 0x6

    .line 151
    invoke-virtual {v1, v3}, LC3/I;->o(I)V

    .line 152
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    .line 153
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v8

    const/16 v53, -0x1

    const/4 v11, 0x2

    if-ne v7, v11, :cond_48

    if-eqz v3, :cond_48

    if-eqz v8, :cond_46

    const/16 v3, 0xc

    goto :goto_3f

    :cond_46
    move/from16 v3, v16

    :goto_3f
    if-eqz v8, :cond_47

    const/16 v7, 0xc

    goto :goto_40

    :cond_47
    move/from16 v7, v16

    :goto_40
    move/from16 v56, v3

    move/from16 v57, v7

    :goto_41
    const/16 v9, 0xd

    goto :goto_44

    :cond_48
    if-gt v7, v11, :cond_4b

    if-eqz v3, :cond_49

    move/from16 v7, v16

    goto :goto_42

    :cond_49
    const/16 v7, 0x8

    :goto_42
    if-eqz v3, :cond_4a

    move/from16 v3, v16

    goto :goto_43

    :cond_4a
    const/16 v3, 0x8

    :goto_43
    move/from16 v57, v3

    move/from16 v56, v7

    goto :goto_41

    :cond_4b
    move/from16 v56, v53

    move/from16 v57, v56

    goto :goto_41

    .line 154
    :goto_44
    invoke-virtual {v1, v9}, LC3/I;->o(I)V

    .line 155
    invoke-virtual {v1}, LC3/I;->n()V

    const/4 v15, 0x4

    .line 156
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v3

    const/16 v58, 0x0

    const/4 v10, 0x1

    if-eq v3, v10, :cond_4c

    .line 157
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v7, "Unsupported obu_type: "

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 158
    new-instance v52, Lz3/l;

    move/from16 v54, v53

    move/from16 v55, v53

    .line 159
    invoke-direct/range {v52 .. v58}, Lz3/l;-><init>(IIIII[B)V

    :goto_45
    move-object/from16 v1, v52

    goto/16 :goto_4e

    .line 160
    :cond_4c
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_4d

    .line 161
    const-string v1, "Unsupported obu_extension_flag"

    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 162
    new-instance v52, Lz3/l;

    move/from16 v54, v53

    move/from16 v55, v53

    .line 163
    invoke-direct/range {v52 .. v58}, Lz3/l;-><init>(IIIII[B)V

    goto :goto_45

    .line 164
    :cond_4d
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    .line 165
    invoke-virtual {v1}, LC3/I;->n()V

    if-eqz v3, :cond_4e

    const/16 v15, 0x8

    .line 166
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v3

    move/from16 v7, v47

    if-le v3, v7, :cond_4e

    .line 167
    const-string v1, "Excessive obu_size"

    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 168
    new-instance v52, Lz3/l;

    move/from16 v54, v53

    move/from16 v55, v53

    .line 169
    invoke-direct/range {v52 .. v58}, Lz3/l;-><init>(IIIII[B)V

    goto :goto_45

    :cond_4e
    const/4 v3, 0x3

    .line 170
    invoke-virtual {v1, v3}, LC3/I;->g(I)I

    move-result v7

    .line 171
    invoke-virtual {v1}, LC3/I;->n()V

    .line 172
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_4f

    .line 173
    const-string v1, "Unsupported reduced_still_picture_header"

    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 174
    new-instance v52, Lz3/l;

    move/from16 v54, v53

    move/from16 v55, v53

    .line 175
    invoke-direct/range {v52 .. v58}, Lz3/l;-><init>(IIIII[B)V

    goto :goto_45

    .line 176
    :cond_4f
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_50

    .line 177
    const-string v1, "Unsupported timing_info_present_flag"

    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 178
    new-instance v52, Lz3/l;

    move/from16 v54, v53

    move/from16 v55, v53

    .line 179
    invoke-direct/range {v52 .. v58}, Lz3/l;-><init>(IIIII[B)V

    goto :goto_45

    .line 180
    :cond_50
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_51

    .line 181
    const-string v1, "Unsupported initial_display_delay_present_flag"

    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 182
    new-instance v52, Lz3/l;

    move/from16 v54, v53

    move/from16 v55, v53

    .line 183
    invoke-direct/range {v52 .. v58}, Lz3/l;-><init>(IIIII[B)V

    goto/16 :goto_45

    :cond_51
    move/from16 v3, v19

    .line 184
    invoke-virtual {v1, v3}, LC3/I;->g(I)I

    move-result v8

    const/4 v9, 0x0

    :goto_46
    if-gt v9, v8, :cond_53

    const/16 v15, 0xc

    .line 185
    invoke-virtual {v1, v15}, LC3/I;->o(I)V

    .line 186
    invoke-virtual {v1, v3}, LC3/I;->g(I)I

    move-result v10

    move/from16 v3, v18

    if-le v10, v3, :cond_52

    .line 187
    invoke-virtual {v1}, LC3/I;->n()V

    :cond_52
    const/16 v25, 0x1

    add-int/lit8 v9, v9, 0x1

    const/4 v3, 0x5

    const/16 v18, 0x7

    goto :goto_46

    :cond_53
    const/4 v15, 0x4

    const/16 v25, 0x1

    .line 188
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v3

    .line 189
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v8

    add-int/lit8 v3, v3, 0x1

    .line 190
    invoke-virtual {v1, v3}, LC3/I;->o(I)V

    add-int/lit8 v8, v8, 0x1

    .line 191
    invoke-virtual {v1, v8}, LC3/I;->o(I)V

    .line 192
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_54

    const/4 v3, 0x7

    .line 193
    invoke-virtual {v1, v3}, LC3/I;->o(I)V

    goto :goto_47

    :cond_54
    const/4 v3, 0x7

    .line 194
    :goto_47
    invoke-virtual {v1, v3}, LC3/I;->o(I)V

    .line 195
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_55

    const/4 v11, 0x2

    .line 196
    invoke-virtual {v1, v11}, LC3/I;->o(I)V

    .line 197
    :cond_55
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v8

    if-eqz v8, :cond_56

    const/4 v8, 0x2

    const/4 v10, 0x1

    goto :goto_48

    :cond_56
    const/4 v10, 0x1

    .line 198
    invoke-virtual {v1, v10}, LC3/I;->g(I)I

    move-result v8

    :goto_48
    if-lez v8, :cond_57

    .line 199
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v8

    if-nez v8, :cond_57

    .line 200
    invoke-virtual {v1, v10}, LC3/I;->o(I)V

    :cond_57
    if-eqz v3, :cond_58

    const/4 v3, 0x3

    .line 201
    invoke-virtual {v1, v3}, LC3/I;->o(I)V

    goto :goto_49

    :cond_58
    const/4 v3, 0x3

    .line 202
    :goto_49
    invoke-virtual {v1, v3}, LC3/I;->o(I)V

    .line 203
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    const/4 v11, 0x2

    if-ne v7, v11, :cond_59

    if-eqz v3, :cond_59

    .line 204
    invoke-virtual {v1}, LC3/I;->n()V

    :cond_59
    const/4 v10, 0x1

    if-eq v7, v10, :cond_5a

    .line 205
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v3

    if-eqz v3, :cond_5a

    const/4 v3, 0x1

    goto :goto_4a

    :cond_5a
    const/4 v3, 0x0

    .line 206
    :goto_4a
    invoke-virtual {v1}, LC3/I;->f()Z

    move-result v7

    if-eqz v7, :cond_5d

    const/16 v15, 0x8

    .line 207
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v7

    .line 208
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v8

    .line 209
    invoke-virtual {v1, v15}, LC3/I;->g(I)I

    move-result v9

    const/4 v10, 0x1

    if-nez v3, :cond_5b

    if-ne v7, v10, :cond_5b

    const/16 v15, 0xd

    if-ne v8, v15, :cond_5b

    if-nez v9, :cond_5b

    move v1, v10

    goto :goto_4b

    .line 210
    :cond_5b
    invoke-virtual {v1, v10}, LC3/I;->g(I)I

    move-result v25

    move/from16 v1, v25

    .line 211
    :goto_4b
    invoke-static {v7}, Lz3/l;->f(I)I

    move-result v53

    if-ne v1, v10, :cond_5c

    const/4 v1, 0x1

    goto :goto_4c

    :cond_5c
    const/4 v1, 0x2

    .line 212
    :goto_4c
    invoke-static {v8}, Lz3/l;->g(I)I

    move-result v3

    move/from16 v55, v53

    move/from16 v59, v57

    move/from16 v53, v1

    move/from16 v57, v3

    goto :goto_4d

    :cond_5d
    move/from16 v55, v53

    move/from16 v59, v57

    move/from16 v57, v55

    .line 213
    :goto_4d
    new-instance v54, Lz3/l;

    move-object/from16 v60, v58

    move/from16 v58, v56

    move/from16 v56, v53

    .line 214
    invoke-direct/range {v54 .. v60}, Lz3/l;-><init>(IIIII[B)V

    move-object/from16 v1, v54

    .line 215
    :goto_4e
    const-string v3, "video/av01"

    iget v7, v1, Lz3/l;->e:I

    iget v8, v1, Lz3/l;->f:I

    iget v9, v1, Lz3/l;->a:I

    iget v10, v1, Lz3/l;->b:I

    iget v1, v1, Lz3/l;->c:I

    move/from16 v38, v1

    move/from16 v31, v2

    move-object/from16 v37, v3

    move-object/from16 v43, v5

    move/from16 v39, v7

    move/from16 v36, v9

    move v7, v10

    move-object v2, v12

    move-object/from16 v14, v45

    move/from16 v10, v48

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v5, 0x3

    const/4 v11, 0x2

    const/16 v15, 0x8

    const/16 v18, 0x7

    const/16 v19, 0x5

    const/16 v23, 0xc

    move/from16 v9, p9

    move v12, v8

    const/4 v8, 0x0

    goto/16 :goto_6a

    :cond_5e
    const v1, 0x636c6c69

    const/16 v3, 0x19

    if-ne v9, v1, :cond_60

    if-nez v45, :cond_5f

    .line 216
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    goto :goto_4f

    :cond_5f
    move-object/from16 v1, v45

    :goto_4f
    const/16 v3, 0x15

    .line 217
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 218
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v3

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 219
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v3

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move/from16 v9, p9

    move/from16 v31, v2

    move-object v2, v12

    :goto_50
    move/from16 v7, v36

    move/from16 v12, v39

    move/from16 v10, v48

    const/4 v3, 0x1

    const/4 v5, 0x3

    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v15, 0x8

    const/16 v18, 0x7

    const/16 v19, 0x5

    const/16 v23, 0xc

    move/from16 v36, v14

    move/from16 v39, v38

    move/from16 v38, v52

    move-object v14, v1

    goto/16 :goto_b

    :cond_60
    const v1, 0x6d646376

    if-ne v9, v1, :cond_62

    if-nez v45, :cond_61

    .line 220
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    goto :goto_51

    :cond_61
    move-object/from16 v1, v45

    .line 221
    :goto_51
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v3

    .line 222
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v5

    .line 223
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v7

    .line 224
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v8

    .line 225
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v9

    .line 226
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v10

    .line 227
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v11

    .line 228
    invoke-virtual {v0}, LC3/K;->x()S

    move-result v15

    .line 229
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v45

    .line 230
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v53

    move-object/from16 v31, v12

    const/4 v12, 0x1

    .line 231
    invoke-virtual {v1, v12}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 232
    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 233
    invoke-virtual {v1, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 234
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 235
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 236
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 237
    invoke-virtual {v1, v8}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 238
    invoke-virtual {v1, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 239
    invoke-virtual {v1, v15}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const-wide/16 v7, 0x2710

    .line 240
    div-long v9, v45, v7

    long-to-int v3, v9

    int-to-short v3, v3

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 241
    div-long v7, v53, v7

    long-to-int v3, v7

    int-to-short v3, v3

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v3, v31

    move/from16 v31, v2

    move-object v2, v3

    move/from16 v9, p9

    goto/16 :goto_50

    :cond_62
    move-object/from16 v31, v12

    const v1, 0x64323633

    if-ne v9, v1, :cond_64

    if-nez v37, :cond_63

    const/4 v1, 0x1

    :goto_52
    const/4 v3, 0x0

    goto :goto_53

    :cond_63
    const/4 v1, 0x0

    goto :goto_52

    .line 242
    :goto_53
    invoke-static {v3, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    move-object/from16 v1, v31

    move/from16 v31, v2

    move-object v2, v1

    move-object/from16 v37, p7

    :goto_54
    move/from16 v9, p9

    :goto_55
    move/from16 v7, v36

    move/from16 v12, v39

    move/from16 v10, v48

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v5, 0x3

    :goto_56
    const/4 v8, 0x0

    const/4 v11, 0x2

    const/16 v15, 0x8

    :goto_57
    const/16 v18, 0x7

    const/16 v19, 0x5

    goto/16 :goto_37

    :cond_64
    const/4 v3, 0x0

    const v1, 0x65736473

    if-ne v9, v1, :cond_67

    if-nez v37, :cond_65

    const/4 v1, 0x1

    goto :goto_58

    :cond_65
    const/4 v1, 0x0

    .line 243
    :goto_58
    invoke-static {v3, v1}, LZ3/q;->a(Ljava/lang/String;Z)V

    .line 244
    invoke-static {v8, v0}, Lt4/b;->c(ILC3/K;)Lt4/b$c;

    move-result-object v1

    .line 245
    iget-object v5, v1, Lt4/b$c;->b:[B

    if-eqz v5, :cond_66

    .line 246
    invoke-static {v5}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v5

    goto :goto_59

    :cond_66
    move-object/from16 v5, v43

    .line 247
    :goto_59
    iget-object v7, v1, Lt4/b$c;->a:Ljava/lang/String;

    move-object/from16 v3, v31

    move/from16 v31, v2

    move-object v2, v3

    move/from16 v9, p9

    move-object/from16 v42, v1

    move-object/from16 v43, v5

    move-object/from16 v37, v7

    goto :goto_55

    :cond_67
    const v1, 0x62747274

    if-ne v9, v1, :cond_68

    const/16 v21, 0x8

    add-int/lit8 v8, v8, 0x8

    .line 248
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    const/4 v15, 0x4

    .line 249
    invoke-virtual {v0, v15}, LC3/K;->O(I)V

    .line 250
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v7

    .line 251
    invoke-virtual {v0}, LC3/K;->C()J

    move-result-wide v9

    .line 252
    new-instance v1, Lt4/b$a;

    invoke-direct {v1, v9, v10, v7, v8}, Lt4/b$a;-><init>(JJ)V

    move-object/from16 v3, v31

    move/from16 v31, v2

    move-object v2, v3

    move/from16 v9, p9

    move-object/from16 v41, v1

    move/from16 v15, v21

    move/from16 v7, v36

    move/from16 v12, v39

    move/from16 v10, v48

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v5, 0x3

    const/4 v8, 0x0

    :goto_5a
    const/4 v11, 0x2

    goto :goto_57

    :cond_68
    const/16 v21, 0x8

    const v1, 0x70617370

    if-ne v9, v1, :cond_69

    add-int/lit8 v8, v8, 0x8

    .line 253
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    .line 254
    invoke-virtual {v0}, LC3/K;->E()I

    move-result v1

    .line 255
    invoke-virtual {v0}, LC3/K;->E()I

    move-result v5

    int-to-float v1, v1

    int-to-float v5, v5

    div-float/2addr v1, v5

    move-object/from16 v3, v31

    move/from16 v31, v2

    move-object v2, v3

    move v10, v1

    move/from16 v15, v21

    move/from16 v7, v36

    move/from16 v12, v39

    const/4 v1, -0x1

    const/4 v3, 0x1

    const/4 v5, 0x3

    const/4 v8, 0x0

    const/4 v9, 0x1

    goto :goto_5a

    :cond_69
    const v1, 0x73763364

    if-ne v9, v1, :cond_6c

    add-int/lit8 v15, v8, 0x8

    :goto_5b
    sub-int v1, v15, v8

    if-ge v1, v6, :cond_6b

    .line 256
    invoke-virtual {v0, v15}, LC3/K;->N(I)V

    .line 257
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v1

    .line 258
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v5

    const v7, 0x70726f6a

    if-ne v5, v7, :cond_6a

    .line 259
    iget-object v5, v0, LC3/K;->a:[B

    add-int/2addr v1, v15

    .line 260
    invoke-static {v5, v15, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v1

    move-object/from16 v30, v1

    goto :goto_5c

    :cond_6a
    add-int/2addr v15, v1

    goto :goto_5b

    :cond_6b
    move-object/from16 v30, v3

    :goto_5c
    move-object/from16 v1, v31

    move/from16 v31, v2

    move-object v2, v1

    goto/16 :goto_54

    :cond_6c
    const v1, 0x73743364

    if-ne v9, v1, :cond_72

    .line 261
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v1

    const/4 v5, 0x3

    .line 262
    invoke-virtual {v0, v5}, LC3/K;->O(I)V

    if-nez v1, :cond_71

    .line 263
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v1

    if-eqz v1, :cond_70

    const/4 v10, 0x1

    if-eq v1, v10, :cond_6f

    const/4 v11, 0x2

    if-eq v1, v11, :cond_6e

    if-eq v1, v5, :cond_6d

    goto :goto_5d

    :cond_6d
    move v2, v5

    goto :goto_5d

    :cond_6e
    const/4 v2, 0x2

    goto :goto_5d

    :cond_6f
    const/4 v2, 0x1

    goto :goto_5d

    :cond_70
    const/4 v2, 0x0

    :cond_71
    :goto_5d
    move-object/from16 v1, v31

    move/from16 v31, v2

    move-object v2, v1

    move/from16 v9, p9

    move/from16 v7, v36

    move/from16 v12, v39

    move/from16 v10, v48

    const/4 v1, -0x1

    const/4 v3, 0x1

    goto/16 :goto_56

    :cond_72
    const/4 v5, 0x3

    const v1, 0x61707643

    if-ne v9, v1, :cond_79

    const/16 v23, 0xc

    add-int/lit8 v1, v6, -0xc

    .line 264
    new-array v7, v1, [B

    add-int/lit8 v8, v8, 0xc

    .line 265
    invoke-virtual {v0, v8}, LC3/K;->N(I)V

    const/4 v8, 0x0

    .line 266
    invoke-virtual {v0, v7, v8, v1}, LC3/K;->k([BII)V

    .line 267
    sget-object v9, LC3/l;->a:[B

    const/16 v9, 0x11

    if-lt v1, v9, :cond_73

    const/4 v9, 0x1

    goto :goto_5e

    :cond_73
    move v9, v8

    .line 268
    :goto_5e
    const-string v10, "Invalid APV CSD length: %s"

    invoke-static {v1, v10, v9}, LF3/m;->k(ILjava/lang/String;Z)V

    .line 269
    aget-byte v9, v7, v8

    const/4 v10, 0x1

    if-ne v9, v10, :cond_74

    const/4 v10, 0x1

    goto :goto_5f

    :cond_74
    move v10, v8

    :goto_5f
    const-string v11, "Invalid APV CSD version: %s"

    invoke-static {v9, v11, v10}, LF3/m;->k(ILjava/lang/String;Z)V

    const/16 v19, 0x5

    .line 270
    aget-byte v9, v7, v19

    and-int/lit16 v9, v9, 0xff

    const/16 v24, 0x6

    .line 271
    aget-byte v10, v7, v24

    and-int/lit16 v10, v10, 0xff

    const/16 v18, 0x7

    .line 272
    aget-byte v11, v7, v18

    and-int/lit16 v11, v11, 0xff

    .line 273
    sget v12, LC3/d0;->a:I

    .line 274
    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v12, "apv1.apvf"

    .line 275
    const-string v14, ".apvl"

    const-string v15, ".apvb"

    .line 276
    invoke-static {v12, v9, v14, v10, v15}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    .line 277
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v29

    .line 278
    invoke-static {v7}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    move-result-object v9

    .line 279
    new-instance v10, LC3/K;

    invoke-direct {v10, v7}, LC3/K;-><init>([B)V

    .line 280
    new-instance v11, LC3/I;

    .line 281
    invoke-direct {v11, v7, v1}, LC3/I;-><init>([BI)V

    .line 282
    iget v1, v10, LC3/K;->b:I

    const/16 v15, 0x8

    mul-int/2addr v1, v15

    .line 283
    invoke-virtual {v11, v1}, LC3/I;->m(I)V

    const/4 v10, 0x1

    .line 284
    invoke-virtual {v11, v10}, LC3/I;->p(I)V

    .line 285
    invoke-virtual {v11, v15}, LC3/I;->g(I)I

    move-result v1

    move v7, v8

    const/4 v12, -0x1

    const/16 v36, -0x1

    const/16 v37, -0x1

    const/16 v38, -0x1

    const/16 v39, -0x1

    :goto_60
    if-ge v7, v1, :cond_78

    .line 286
    invoke-virtual {v11, v10}, LC3/I;->p(I)V

    .line 287
    invoke-virtual {v11, v15}, LC3/I;->g(I)I

    move-result v10

    move v14, v12

    move v12, v8

    :goto_61
    if-ge v12, v10, :cond_77

    const/4 v3, 0x6

    .line 288
    invoke-virtual {v11, v3}, LC3/I;->o(I)V

    .line 289
    invoke-virtual {v11}, LC3/I;->f()Z

    move-result v14

    .line 290
    invoke-virtual {v11}, LC3/I;->n()V

    move/from16 v3, v17

    .line 291
    invoke-virtual {v11, v3}, LC3/I;->p(I)V

    const/4 v3, 0x4

    .line 292
    invoke-virtual {v11, v3}, LC3/I;->o(I)V

    .line 293
    invoke-virtual {v11, v3}, LC3/I;->g(I)I

    move-result v20

    add-int/lit8 v39, v20, 0x8

    const/4 v3, 0x1

    .line 294
    invoke-virtual {v11, v3}, LC3/I;->p(I)V

    if-eqz v14, :cond_76

    .line 295
    invoke-virtual {v11, v15}, LC3/I;->g(I)I

    move-result v14

    .line 296
    invoke-virtual {v11, v15}, LC3/I;->g(I)I

    move-result v20

    .line 297
    invoke-virtual {v11, v3}, LC3/I;->p(I)V

    .line 298
    invoke-virtual {v11}, LC3/I;->f()Z

    move-result v21

    .line 299
    invoke-static {v14}, Lz3/l;->f(I)I

    move-result v14

    if-eqz v21, :cond_75

    move/from16 v21, v3

    goto :goto_62

    :cond_75
    const/16 v21, 0x2

    .line 300
    :goto_62
    invoke-static/range {v20 .. v20}, Lz3/l;->g(I)I

    move-result v20

    move/from16 v36, v14

    move/from16 v38, v20

    move/from16 v37, v21

    :cond_76
    add-int/2addr v12, v3

    move/from16 v14, v39

    const/4 v3, 0x0

    const/16 v17, 0xb

    goto :goto_61

    :cond_77
    const/4 v3, 0x1

    add-int/2addr v7, v3

    move v10, v3

    move v12, v14

    const/4 v3, 0x0

    const/16 v17, 0xb

    goto :goto_60

    :cond_78
    move v3, v10

    .line 301
    new-instance v1, Lz3/l;

    .line 302
    const-string v1, "video/apv"

    move-object/from16 v7, v31

    move/from16 v31, v2

    move-object v2, v7

    move-object/from16 v43, v9

    move/from16 v7, v37

    move-object/from16 v14, v45

    move/from16 v10, v48

    const/4 v11, 0x2

    move/from16 v9, p9

    goto/16 :goto_1b

    :cond_79
    const/4 v3, 0x1

    const/4 v8, 0x0

    const/16 v15, 0x8

    const/16 v18, 0x7

    const/16 v19, 0x5

    const/16 v23, 0xc

    const v1, 0x636f6c72

    if-ne v9, v1, :cond_7f

    const/4 v1, -0x1

    move/from16 v7, v52

    if-ne v14, v1, :cond_7b

    if-ne v7, v1, :cond_7b

    .line 303
    invoke-virtual {v0}, LC3/K;->m()I

    move-result v9

    const v10, 0x6e636c78

    if-eq v9, v10, :cond_7c

    const v10, 0x6e636c63

    if-ne v9, v10, :cond_7a

    goto :goto_64

    .line 304
    :cond_7a
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "Unsupported color type: "

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v9}, LD3/d;->a(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, LC3/x;->g(Ljava/lang/String;)V

    :cond_7b
    :goto_63
    const/4 v11, 0x2

    goto :goto_67

    .line 305
    :cond_7c
    :goto_64
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v7

    .line 306
    invoke-virtual {v0}, LC3/K;->H()I

    move-result v9

    const/4 v11, 0x2

    .line 307
    invoke-virtual {v0, v11}, LC3/K;->O(I)V

    const/16 v10, 0x13

    if-ne v6, v10, :cond_7d

    .line 308
    invoke-virtual {v0}, LC3/K;->A()I

    move-result v10

    and-int/lit16 v10, v10, 0x80

    if-eqz v10, :cond_7d

    move v10, v3

    goto :goto_65

    :cond_7d
    move v10, v8

    .line 309
    :goto_65
    invoke-static {v7}, Lz3/l;->f(I)I

    move-result v36

    if-eqz v10, :cond_7e

    move v7, v3

    goto :goto_66

    :cond_7e
    move v7, v11

    .line 310
    :goto_66
    invoke-static {v9}, Lz3/l;->g(I)I

    move-result v9

    move-object/from16 v10, v31

    move/from16 v31, v2

    move-object v2, v10

    move/from16 v12, v39

    move-object/from16 v14, v45

    move/from16 v10, v48

    move/from16 v39, v38

    move/from16 v38, v9

    goto/16 :goto_e

    :cond_7f
    move/from16 v7, v52

    const/4 v1, -0x1

    goto :goto_63

    :goto_67
    move-object/from16 v9, v31

    move/from16 v31, v2

    move-object v2, v9

    move/from16 v9, p9

    move/from16 v12, v39

    move/from16 v10, v48

    :goto_68
    move/from16 v39, v38

    move/from16 v38, v7

    move/from16 v7, v36

    goto/16 :goto_28

    .line 311
    :goto_69
    invoke-static {v0}, LD3/a;->a(LC3/K;)LD3/a;

    move-result-object v9

    move-object/from16 v10, v31

    move/from16 v31, v2

    move-object v2, v10

    move-object/from16 v51, v9

    move/from16 v12, v39

    move/from16 v10, v48

    move/from16 v9, p9

    goto :goto_68

    :goto_6a
    add-int v6, v44, v6

    move/from16 v25, v3

    move/from16 v20, v5

    move/from16 v21, v15

    move-object/from16 v1, v37

    move-object/from16 v3, v40

    move-object/from16 v5, v43

    move/from16 v11, v50

    move-object/from16 v15, v51

    const/16 v17, 0xb

    const/16 v22, 0x4

    move-object/from16 v43, v2

    move/from16 v37, v7

    move/from16 v40, v12

    move/from16 v7, v49

    move/from16 v2, p3

    move v12, v6

    move-object/from16 v6, p7

    goto/16 :goto_7

    :goto_6b
    if-eqz v51, :cond_80

    .line 312
    const-string v1, "video/dolby-vision"

    move-object/from16 v0, v51

    iget-object v0, v0, LD3/a;->a:Ljava/lang/String;

    goto :goto_6c

    :cond_80
    move-object/from16 v0, v29

    move-object/from16 v1, v37

    :goto_6c
    if-nez v1, :cond_81

    return-void

    .line 313
    :cond_81
    new-instance v3, Lz3/r$a;

    invoke-direct {v3}, Lz3/r$a;-><init>()V

    .line 314
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lz3/r$a;->a:Ljava/lang/String;

    .line 315
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v3, Lz3/r$a;->n:Ljava/lang/String;

    .line 316
    iput-object v0, v3, Lz3/r$a;->j:Ljava/lang/String;

    move/from16 v0, v50

    .line 317
    iput v0, v3, Lz3/r$a;->u:I

    move/from16 v0, v49

    .line 318
    iput v0, v3, Lz3/r$a;->v:I

    move/from16 v8, v34

    .line 319
    iput v8, v3, Lz3/r$a;->w:I

    move/from16 v8, v35

    .line 320
    iput v8, v3, Lz3/r$a;->x:I

    move/from16 v9, v48

    .line 321
    iput v9, v3, Lz3/r$a;->A:F

    move/from16 v0, p6

    .line 322
    iput v0, v3, Lz3/r$a;->z:I

    move-object/from16 v0, v30

    .line 323
    iput-object v0, v3, Lz3/r$a;->B:[B

    .line 324
    iput v2, v3, Lz3/r$a;->C:I

    move-object/from16 v0, v43

    .line 325
    iput-object v0, v3, Lz3/r$a;->q:Ljava/util/List;

    move/from16 v8, v32

    .line 326
    iput v8, v3, Lz3/r$a;->p:I

    move/from16 v8, v33

    .line 327
    iput v8, v3, Lz3/r$a;->E:I

    move-object/from16 v0, v40

    .line 328
    iput-object v0, v3, Lz3/r$a;->r:Lz3/p;

    move-object/from16 v0, p5

    .line 329
    iput-object v0, v3, Lz3/r$a;->d:Ljava/lang/String;

    if-eqz v45, :cond_82

    .line 330
    invoke-virtual/range {v45 .. v45}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    move-object/from16 v27, v0

    goto :goto_6d

    :cond_82
    const/16 v27, 0x0

    .line 331
    :goto_6d
    new-instance v0, Lz3/l;

    move-object/from16 p0, v0

    move/from16 p3, v7

    move/from16 p1, v14

    move-object/from16 p6, v27

    move/from16 p2, v36

    move/from16 p4, v38

    move/from16 p5, v39

    .line 332
    invoke-direct/range {p0 .. p6}, Lz3/l;-><init>(IIIII[B)V

    move-object/from16 v0, p0

    .line 333
    iput-object v0, v3, Lz3/r$a;->D:Lz3/l;

    move-object/from16 v0, v41

    if-eqz v0, :cond_83

    .line 334
    iget-wide v1, v0, Lt4/b$a;->a:J

    invoke-static {v1, v2}, LYf/b;->m1(J)I

    move-result v1

    .line 335
    iput v1, v3, Lz3/r$a;->h:I

    .line 336
    iget-wide v0, v0, Lt4/b$a;->b:J

    invoke-static {v0, v1}, LYf/b;->m1(J)I

    move-result v0

    .line 337
    iput v0, v3, Lz3/r$a;->i:I

    goto :goto_6e

    :cond_83
    move-object/from16 v0, v42

    if-eqz v0, :cond_84

    .line 338
    iget-wide v1, v0, Lt4/b$c;->c:J

    invoke-static {v1, v2}, LYf/b;->m1(J)I

    move-result v1

    .line 339
    iput v1, v3, Lz3/r$a;->h:I

    .line 340
    iget-wide v0, v0, Lt4/b$c;->d:J

    invoke-static {v0, v1}, LYf/b;->m1(J)I

    move-result v0

    .line 341
    iput v0, v3, Lz3/r$a;->i:I

    .line 342
    :cond_84
    :goto_6e
    new-instance v0, Lz3/r;

    invoke-direct {v0, v3}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 343
    iput-object v0, v4, Lt4/b$g;->b:Lz3/r;

    return-void
.end method
