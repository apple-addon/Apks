.class public final Lcom/google/crypto/tink/shaded/protobuf/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/f0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/crypto/tink/shaded/protobuf/f0<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final q:[I

.field public static final r:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Lcom/google/crypto/tink/shaded/protobuf/P;

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:[I

.field public final j:I

.field public final k:I

.field public final l:Lcom/google/crypto/tink/shaded/protobuf/V;

.field public final m:Lcom/google/crypto/tink/shaded/protobuf/F;

.field public final n:Lcom/google/crypto/tink/shaded/protobuf/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/l0<",
            "**>;"
        }
    .end annotation
.end field

.field public final o:Lcom/google/crypto/tink/shaded/protobuf/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/p<",
            "*>;"
        }
    .end annotation
.end field

.field public final p:Lcom/google/crypto/tink/shaded/protobuf/K;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->q:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p0;->i()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/P;Z[IIILcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/F;Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    .line 11
    .line 12
    instance-of p1, p5, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 13
    .line 14
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->g:Z

    .line 15
    .line 16
    iput-boolean p6, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 17
    .line 18
    if-eqz p13, :cond_0

    .line 19
    .line 20
    invoke-virtual {p13, p5}, Lcom/google/crypto/tink/shaded/protobuf/p;->e(Lcom/google/crypto/tink/shaded/protobuf/P;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 30
    .line 31
    iput-object p7, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->i:[I

    .line 32
    .line 33
    iput p8, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    .line 34
    .line 35
    iput p9, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->k:I

    .line 36
    .line 37
    iput-object p10, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/V;

    .line 38
    .line 39
    iput-object p11, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 40
    .line 41
    iput-object p12, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 42
    .line 43
    iput-object p13, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 44
    .line 45
    iput-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->e:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 46
    .line 47
    iput-object p14, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 48
    .line 49
    return-void
.end method

.method public static A(Lcom/google/crypto/tink/shaded/protobuf/d0;Lcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/F;Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/K;)Lcom/google/crypto/tink/shaded/protobuf/T;
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/d0;",
            "Lcom/google/crypto/tink/shaded/protobuf/V;",
            "Lcom/google/crypto/tink/shaded/protobuf/F;",
            "Lcom/google/crypto/tink/shaded/protobuf/l0<",
            "**>;",
            "Lcom/google/crypto/tink/shaded/protobuf/p<",
            "*>;",
            "Lcom/google/crypto/tink/shaded/protobuf/K;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/T<",
            "TT;>;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/d0;->c()Lcom/google/crypto/tink/shaded/protobuf/a0;

    move-result-object v1

    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/a0;->PROTO3:Lcom/google/crypto/tink/shaded/protobuf/a0;

    const/4 v3, 0x0

    if-ne v1, v2, :cond_0

    const/4 v11, 0x1

    goto :goto_0

    :cond_0
    move v11, v3

    .line 2
    :goto_0
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/d0;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    .line 3
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const v7, 0xd800

    if-lt v5, v7, :cond_2

    and-int/lit16 v5, v5, 0x1fff

    const/4 v8, 0x1

    const/16 v9, 0xd

    :goto_1
    add-int/lit8 v10, v8, 0x1

    .line 4
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v7, :cond_1

    and-int/lit16 v8, v8, 0x1fff

    shl-int/2addr v8, v9

    or-int/2addr v5, v8

    add-int/lit8 v9, v9, 0xd

    move v8, v10

    goto :goto_1

    :cond_1
    shl-int/2addr v8, v9

    or-int/2addr v5, v8

    goto :goto_2

    :cond_2
    const/4 v10, 0x1

    :goto_2
    add-int/lit8 v8, v10, 0x1

    .line 5
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v7, :cond_4

    and-int/lit16 v9, v9, 0x1fff

    const/16 v10, 0xd

    :goto_3
    add-int/lit8 v12, v8, 0x1

    .line 6
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v7, :cond_3

    and-int/lit16 v8, v8, 0x1fff

    shl-int/2addr v8, v10

    or-int/2addr v9, v8

    add-int/lit8 v10, v10, 0xd

    move v8, v12

    goto :goto_3

    :cond_3
    shl-int/2addr v8, v10

    or-int/2addr v9, v8

    move v8, v12

    :cond_4
    if-nez v9, :cond_5

    .line 7
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/T;->q:[I

    move v6, v3

    move v10, v6

    move v13, v10

    move v14, v13

    move v15, v14

    move-object v12, v9

    move v9, v15

    goto/16 :goto_d

    :cond_5
    add-int/lit8 v9, v8, 0x1

    .line 8
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    if-lt v8, v7, :cond_7

    and-int/lit16 v8, v8, 0x1fff

    const/16 v10, 0xd

    :goto_4
    add-int/lit8 v12, v9, 0x1

    .line 9
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v7, :cond_6

    and-int/lit16 v9, v9, 0x1fff

    shl-int/2addr v9, v10

    or-int/2addr v8, v9

    add-int/lit8 v10, v10, 0xd

    move v9, v12

    goto :goto_4

    :cond_6
    shl-int/2addr v9, v10

    or-int/2addr v8, v9

    move v9, v12

    :cond_7
    add-int/lit8 v10, v9, 0x1

    .line 10
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v7, :cond_9

    and-int/lit16 v9, v9, 0x1fff

    const/16 v12, 0xd

    :goto_5
    add-int/lit8 v13, v10, 0x1

    .line 11
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v7, :cond_8

    and-int/lit16 v10, v10, 0x1fff

    shl-int/2addr v10, v12

    or-int/2addr v9, v10

    add-int/lit8 v12, v12, 0xd

    move v10, v13

    goto :goto_5

    :cond_8
    shl-int/2addr v10, v12

    or-int/2addr v9, v10

    move v10, v13

    :cond_9
    add-int/lit8 v12, v10, 0x1

    .line 12
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v7, :cond_b

    and-int/lit16 v10, v10, 0x1fff

    const/16 v13, 0xd

    :goto_6
    add-int/lit8 v14, v12, 0x1

    .line 13
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v7, :cond_a

    and-int/lit16 v12, v12, 0x1fff

    shl-int/2addr v12, v13

    or-int/2addr v10, v12

    add-int/lit8 v13, v13, 0xd

    move v12, v14

    goto :goto_6

    :cond_a
    shl-int/2addr v12, v13

    or-int/2addr v10, v12

    move v12, v14

    :cond_b
    add-int/lit8 v13, v12, 0x1

    .line 14
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v7, :cond_d

    and-int/lit16 v12, v12, 0x1fff

    const/16 v14, 0xd

    :goto_7
    add-int/lit8 v15, v13, 0x1

    .line 15
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v7, :cond_c

    and-int/lit16 v13, v13, 0x1fff

    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    add-int/lit8 v14, v14, 0xd

    move v13, v15

    goto :goto_7

    :cond_c
    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    move v13, v15

    :cond_d
    add-int/lit8 v14, v13, 0x1

    .line 16
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v7, :cond_f

    and-int/lit16 v13, v13, 0x1fff

    const/16 v15, 0xd

    :goto_8
    add-int/lit8 v16, v14, 0x1

    .line 17
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v7, :cond_e

    and-int/lit16 v14, v14, 0x1fff

    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    add-int/lit8 v15, v15, 0xd

    move/from16 v14, v16

    goto :goto_8

    :cond_e
    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    move/from16 v14, v16

    :cond_f
    add-int/lit8 v15, v14, 0x1

    .line 18
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v7, :cond_11

    and-int/lit16 v14, v14, 0x1fff

    const/16 v16, 0xd

    :goto_9
    add-int/lit8 v17, v15, 0x1

    .line 19
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v7, :cond_10

    and-int/lit16 v15, v15, 0x1fff

    shl-int v15, v15, v16

    or-int/2addr v14, v15

    add-int/lit8 v16, v16, 0xd

    move/from16 v15, v17

    goto :goto_9

    :cond_10
    shl-int v15, v15, v16

    or-int/2addr v14, v15

    move/from16 v15, v17

    :cond_11
    add-int/lit8 v16, v15, 0x1

    .line 20
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v7, :cond_13

    and-int/lit16 v15, v15, 0x1fff

    move/from16 v3, v16

    const/16 v16, 0xd

    :goto_a
    add-int/lit8 v18, v3, 0x1

    .line 21
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    if-lt v3, v7, :cond_12

    and-int/lit16 v3, v3, 0x1fff

    shl-int v3, v3, v16

    or-int/2addr v15, v3

    add-int/lit8 v16, v16, 0xd

    move/from16 v3, v18

    goto :goto_a

    :cond_12
    shl-int v3, v3, v16

    or-int/2addr v15, v3

    move/from16 v3, v18

    goto :goto_b

    :cond_13
    move/from16 v3, v16

    :goto_b
    add-int/lit8 v16, v3, 0x1

    .line 22
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    if-lt v3, v7, :cond_15

    and-int/lit16 v3, v3, 0x1fff

    move/from16 v6, v16

    const/16 v16, 0xd

    :goto_c
    add-int/lit8 v19, v6, 0x1

    .line 23
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    if-lt v6, v7, :cond_14

    and-int/lit16 v6, v6, 0x1fff

    shl-int v6, v6, v16

    or-int/2addr v3, v6

    add-int/lit8 v16, v16, 0xd

    move/from16 v6, v19

    goto :goto_c

    :cond_14
    shl-int v6, v6, v16

    or-int/2addr v3, v6

    move/from16 v16, v19

    :cond_15
    add-int v6, v3, v14

    add-int/2addr v6, v15

    .line 24
    new-array v6, v6, [I

    mul-int/lit8 v15, v8, 0x2

    add-int/2addr v15, v9

    move v9, v12

    move-object v12, v6

    move v6, v13

    move v13, v3

    move v3, v8

    move/from16 v8, v16

    .line 25
    :goto_d
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 26
    iget-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/d0;->a:Lcom/google/crypto/tink/shaded/protobuf/P;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    move/from16 v20, v3

    mul-int/lit8 v3, v6, 0x3

    .line 27
    new-array v3, v3, [I

    move-object/from16 v21, v3

    const/4 v3, 0x2

    mul-int/2addr v6, v3

    .line 28
    new-array v6, v6, [Ljava/lang/Object;

    add-int/2addr v14, v13

    move/from16 v24, v13

    move/from16 v25, v14

    const/4 v3, 0x0

    const/16 v22, 0x0

    :goto_e
    if-ge v8, v2, :cond_34

    add-int/lit8 v26, v8, 0x1

    .line 29
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    move/from16 v27, v2

    const v2, 0xd800

    if-lt v8, v2, :cond_17

    and-int/lit16 v8, v8, 0x1fff

    move/from16 v2, v26

    const/16 v26, 0xd

    :goto_f
    add-int/lit8 v28, v2, 0x1

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    move/from16 v29, v5

    const v5, 0xd800

    if-lt v2, v5, :cond_16

    and-int/lit16 v2, v2, 0x1fff

    shl-int v2, v2, v26

    or-int/2addr v8, v2

    add-int/lit8 v26, v26, 0xd

    move/from16 v2, v28

    move/from16 v5, v29

    goto :goto_f

    :cond_16
    shl-int v2, v2, v26

    or-int/2addr v8, v2

    move/from16 v2, v28

    goto :goto_10

    :cond_17
    move/from16 v29, v5

    move/from16 v2, v26

    :goto_10
    add-int/lit8 v5, v2, 0x1

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    move/from16 v26, v5

    const v5, 0xd800

    if-lt v2, v5, :cond_19

    and-int/lit16 v2, v2, 0x1fff

    move/from16 v5, v26

    const/16 v26, 0xd

    :goto_11
    add-int/lit8 v28, v5, 0x1

    .line 32
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    move/from16 v30, v2

    const v2, 0xd800

    if-lt v5, v2, :cond_18

    and-int/lit16 v2, v5, 0x1fff

    shl-int v2, v2, v26

    or-int v2, v30, v2

    add-int/lit8 v26, v26, 0xd

    move/from16 v5, v28

    goto :goto_11

    :cond_18
    shl-int v2, v5, v26

    or-int v2, v30, v2

    move/from16 v5, v28

    goto :goto_12

    :cond_19
    move/from16 v5, v26

    :goto_12
    move-object/from16 v26, v6

    and-int/lit16 v6, v2, 0xff

    move/from16 v28, v8

    and-int/lit16 v8, v2, 0x400

    if-eqz v8, :cond_1a

    add-int/lit8 v8, v22, 0x1

    .line 33
    aput v3, v12, v22

    move/from16 v22, v8

    .line 34
    :cond_1a
    iget-object v8, v0, Lcom/google/crypto/tink/shaded/protobuf/d0;->c:[Ljava/lang/Object;

    move-object/from16 v33, v8

    const/16 v8, 0x33

    if-lt v6, v8, :cond_23

    add-int/lit8 v8, v5, 0x1

    .line 35
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    move/from16 v30, v8

    const v8, 0xd800

    if-lt v5, v8, :cond_1c

    and-int/lit16 v5, v5, 0x1fff

    move/from16 v8, v30

    const/16 v30, 0xd

    :goto_13
    add-int/lit8 v34, v8, 0x1

    .line 36
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    move-result v8

    move/from16 v35, v5

    const v5, 0xd800

    if-lt v8, v5, :cond_1b

    and-int/lit16 v5, v8, 0x1fff

    shl-int v5, v5, v30

    or-int v5, v35, v5

    add-int/lit8 v30, v30, 0xd

    move/from16 v8, v34

    goto :goto_13

    :cond_1b
    shl-int v5, v8, v30

    or-int v5, v35, v5

    move/from16 v8, v34

    goto :goto_14

    :cond_1c
    move/from16 v8, v30

    :goto_14
    move/from16 v30, v5

    add-int/lit8 v5, v6, -0x33

    move/from16 v34, v8

    const/16 v8, 0x9

    if-eq v5, v8, :cond_1d

    const/16 v8, 0x11

    if-ne v5, v8, :cond_1e

    :cond_1d
    move/from16 v35, v9

    const/4 v8, 0x1

    const/4 v9, 0x2

    goto :goto_16

    :cond_1e
    const/16 v8, 0xc

    if-ne v5, v8, :cond_20

    and-int/lit8 v5, v29, 0x1

    const/4 v8, 0x1

    if-ne v5, v8, :cond_1f

    const/4 v5, 0x3

    move/from16 v35, v9

    const/4 v9, 0x2

    .line 37
    invoke-static {v3, v5, v9, v8}, LJ3/J;->b(IIII)I

    move-result v5

    add-int/lit8 v16, v15, 0x1

    aget-object v15, v33, v15

    aput-object v15, v26, v5

    move/from16 v15, v16

    goto :goto_17

    :cond_1f
    :goto_15
    move/from16 v35, v9

    const/4 v9, 0x2

    goto :goto_17

    :cond_20
    const/4 v8, 0x1

    goto :goto_15

    :goto_16
    const/4 v5, 0x3

    .line 38
    invoke-static {v3, v5, v9, v8}, LJ3/J;->b(IIII)I

    move-result v5

    add-int/lit8 v8, v15, 0x1

    aget-object v15, v33, v15

    aput-object v15, v26, v5

    move v15, v8

    :goto_17
    mul-int/lit8 v5, v30, 0x2

    .line 39
    aget-object v8, v33, v5

    .line 40
    instance-of v9, v8, Ljava/lang/reflect/Field;

    if-eqz v9, :cond_21

    .line 41
    check-cast v8, Ljava/lang/reflect/Field;

    goto :goto_18

    .line 42
    :cond_21
    check-cast v8, Ljava/lang/String;

    invoke-static {v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    .line 43
    aput-object v8, v33, v5

    .line 44
    :goto_18
    invoke-virtual {v4, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v8

    long-to-int v8, v8

    add-int/lit8 v5, v5, 0x1

    .line 45
    aget-object v9, v33, v5

    move/from16 v30, v5

    .line 46
    instance-of v5, v9, Ljava/lang/reflect/Field;

    if-eqz v5, :cond_22

    .line 47
    check-cast v9, Ljava/lang/reflect/Field;

    :goto_19
    move v5, v8

    goto :goto_1a

    .line 48
    :cond_22
    check-cast v9, Ljava/lang/String;

    invoke-static {v7, v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    .line 49
    aput-object v9, v33, v30

    goto :goto_19

    .line 50
    :goto_1a
    invoke-virtual {v4, v9}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v8

    long-to-int v8, v8

    move/from16 v31, v10

    move/from16 v16, v11

    move/from16 v30, v15

    move/from16 v10, v34

    const/16 v23, 0x2

    move-object v15, v7

    move v7, v8

    move v8, v5

    const/4 v5, 0x0

    goto/16 :goto_25

    :cond_23
    move/from16 v35, v9

    add-int/lit8 v8, v15, 0x1

    .line 51
    aget-object v9, v33, v15

    check-cast v9, Ljava/lang/String;

    invoke-static {v7, v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    move/from16 v30, v8

    const/16 v8, 0x9

    if-eq v6, v8, :cond_24

    const/16 v8, 0x11

    if-ne v6, v8, :cond_25

    :cond_24
    move/from16 v31, v10

    move/from16 v16, v11

    const/4 v10, 0x1

    const/4 v11, 0x2

    goto/16 :goto_1e

    :cond_25
    const/16 v8, 0x1b

    if-eq v6, v8, :cond_26

    const/16 v8, 0x31

    if-ne v6, v8, :cond_27

    :cond_26
    move/from16 v31, v10

    move/from16 v16, v11

    const/4 v10, 0x1

    const/4 v11, 0x2

    goto/16 :goto_1d

    :cond_27
    const/16 v8, 0xc

    if-eq v6, v8, :cond_2b

    const/16 v8, 0x1e

    if-eq v6, v8, :cond_2b

    const/16 v8, 0x2c

    if-ne v6, v8, :cond_28

    goto :goto_1b

    :cond_28
    const/16 v8, 0x32

    if-ne v6, v8, :cond_2a

    add-int/lit8 v8, v24, 0x1

    .line 52
    aput v3, v12, v24

    .line 53
    div-int/lit8 v24, v3, 0x3

    const/16 v23, 0x2

    mul-int/lit8 v24, v24, 0x2

    add-int/lit8 v31, v15, 0x2

    aget-object v30, v33, v30

    aput-object v30, v26, v24

    move/from16 v32, v8

    and-int/lit16 v8, v2, 0x800

    if-eqz v8, :cond_29

    add-int/lit8 v24, v24, 0x1

    add-int/lit8 v8, v15, 0x3

    .line 54
    aget-object v15, v33, v31

    aput-object v15, v26, v24

    move/from16 v31, v10

    move/from16 v16, v11

    move/from16 v24, v32

    goto :goto_20

    :cond_29
    move/from16 v16, v11

    move/from16 v8, v31

    move/from16 v24, v32

    move/from16 v31, v10

    goto :goto_20

    :cond_2a
    move/from16 v31, v10

    move/from16 v16, v11

    const/4 v10, 0x1

    goto :goto_1f

    :cond_2b
    :goto_1b
    and-int/lit8 v8, v29, 0x1

    move/from16 v31, v10

    const/4 v10, 0x1

    if-ne v8, v10, :cond_2c

    const/4 v8, 0x3

    move/from16 v16, v11

    const/4 v11, 0x2

    .line 55
    invoke-static {v3, v8, v11, v10}, LJ3/J;->b(IIII)I

    move-result v8

    add-int/lit8 v15, v15, 0x2

    aget-object v23, v33, v30

    aput-object v23, v26, v8

    :goto_1c
    move v8, v15

    goto :goto_20

    :cond_2c
    move/from16 v16, v11

    goto :goto_1f

    :goto_1d
    const/4 v8, 0x3

    .line 56
    invoke-static {v3, v8, v11, v10}, LJ3/J;->b(IIII)I

    move-result v8

    add-int/lit8 v15, v15, 0x2

    aget-object v23, v33, v30

    aput-object v23, v26, v8

    goto :goto_1c

    :goto_1e
    const/4 v8, 0x3

    .line 57
    invoke-static {v3, v8, v11, v10}, LJ3/J;->b(IIII)I

    move-result v8

    invoke-virtual {v9}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v11

    aput-object v11, v26, v8

    :goto_1f
    move/from16 v8, v30

    .line 58
    :goto_20
    invoke-virtual {v4, v9}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v10

    long-to-int v9, v10

    and-int/lit8 v10, v29, 0x1

    const/4 v15, 0x1

    if-ne v10, v15, :cond_30

    const/16 v10, 0x11

    if-gt v6, v10, :cond_30

    add-int/lit8 v10, v5, 0x1

    .line 59
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const v11, 0xd800

    if-lt v5, v11, :cond_2e

    and-int/lit16 v5, v5, 0x1fff

    const/16 v19, 0xd

    :goto_21
    add-int/lit8 v30, v10, 0x1

    .line 60
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v11, :cond_2d

    and-int/lit16 v10, v10, 0x1fff

    shl-int v10, v10, v19

    or-int/2addr v5, v10

    add-int/lit8 v19, v19, 0xd

    move/from16 v10, v30

    goto :goto_21

    :cond_2d
    shl-int v10, v10, v19

    or-int/2addr v5, v10

    move/from16 v10, v30

    :cond_2e
    const/16 v23, 0x2

    mul-int/lit8 v19, v20, 0x2

    .line 61
    div-int/lit8 v30, v5, 0x20

    add-int v30, v30, v19

    .line 62
    aget-object v11, v33, v30

    .line 63
    instance-of v15, v11, Ljava/lang/reflect/Field;

    if-eqz v15, :cond_2f

    .line 64
    check-cast v11, Ljava/lang/reflect/Field;

    :goto_22
    move-object v15, v7

    move/from16 v30, v8

    goto :goto_23

    .line 65
    :cond_2f
    check-cast v11, Ljava/lang/String;

    invoke-static {v7, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v11

    .line 66
    aput-object v11, v33, v30

    goto :goto_22

    .line 67
    :goto_23
    invoke-virtual {v4, v11}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v7

    long-to-int v7, v7

    .line 68
    rem-int/lit8 v5, v5, 0x20

    move v8, v7

    goto :goto_24

    :cond_30
    move-object v15, v7

    move/from16 v30, v8

    const/16 v23, 0x2

    move v10, v5

    const/4 v5, 0x0

    const/4 v8, 0x0

    :goto_24
    const/16 v7, 0x12

    if-lt v6, v7, :cond_31

    const/16 v7, 0x31

    if-gt v6, v7, :cond_31

    add-int/lit8 v7, v25, 0x1

    .line 69
    aput v9, v12, v25

    move/from16 v25, v7

    :cond_31
    move v7, v8

    move v8, v9

    :goto_25
    add-int/lit8 v9, v3, 0x1

    .line 70
    aput v28, v21, v3

    add-int/lit8 v11, v3, 0x2

    move-object/from16 v28, v1

    and-int/lit16 v1, v2, 0x200

    if-eqz v1, :cond_32

    const/high16 v1, 0x20000000

    goto :goto_26

    :cond_32
    const/4 v1, 0x0

    :goto_26
    and-int/lit16 v2, v2, 0x100

    if-eqz v2, :cond_33

    const/high16 v2, 0x10000000

    goto :goto_27

    :cond_33
    const/4 v2, 0x0

    :goto_27
    or-int/2addr v1, v2

    shl-int/lit8 v2, v6, 0x14

    or-int/2addr v1, v2

    or-int/2addr v1, v8

    .line 71
    aput v1, v21, v9

    add-int/lit8 v3, v3, 0x3

    shl-int/lit8 v1, v5, 0x14

    or-int/2addr v1, v7

    .line 72
    aput v1, v21, v11

    move v8, v10

    move-object v7, v15

    move/from16 v11, v16

    move-object/from16 v6, v26

    move/from16 v2, v27

    move-object/from16 v1, v28

    move/from16 v5, v29

    move/from16 v15, v30

    move/from16 v10, v31

    move/from16 v9, v35

    goto/16 :goto_e

    :cond_34
    move-object/from16 v26, v6

    move/from16 v35, v9

    move/from16 v31, v10

    move/from16 v16, v11

    .line 73
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/T;

    .line 74
    iget-object v10, v0, Lcom/google/crypto/tink/shaded/protobuf/d0;->a:Lcom/google/crypto/tink/shaded/protobuf/P;

    move-object/from16 v15, p1

    move-object/from16 v17, p3

    move-object/from16 v18, p4

    move-object/from16 v19, p5

    move/from16 v11, v16

    move-object/from16 v6, v21

    move-object/from16 v7, v26

    move/from16 v8, v31

    move/from16 v9, v35

    move-object/from16 v16, p2

    invoke-direct/range {v5 .. v19}, Lcom/google/crypto/tink/shaded/protobuf/T;-><init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/P;Z[IIILcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/F;Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/K;)V

    return-object v5
.end method

.method public static B(I)J
    .locals 2

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p0, v0

    .line 5
    int-to-long v0, p0

    .line 6
    return-wide v0
.end method

.method public static C(JLjava/lang/Object;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static D(JLjava/lang/Object;)J
    .locals 1

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Field;"
        }
    .end annotation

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
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    return-object v3

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    const-string v2, "Field "

    .line 33
    .line 34
    const-string v3, " for "

    .line 35
    .line 36
    invoke-static {v2, p1, v3}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v2, " not found. Known fields are "

    .line 41
    .line 42
    invoke-static {p0, p1, v2}, LJ3/I;->b(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v1
.end method

.method public static R(I)I
    .locals 1

    .line 1
    const/high16 v0, 0xff00000

    .line 2
    .line 3
    and-int/2addr p0, v0

    .line 4
    ushr-int/lit8 p0, p0, 0x14

    .line 5
    .line 6
    return p0
.end method

.method public static V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 8
    .line 9
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->a:Lcom/google/crypto/tink/shaded/protobuf/k$a;

    .line 10
    .line 11
    invoke-virtual {p2, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k$a;->G1(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 16
    .line 17
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 18
    .line 19
    invoke-virtual {p2, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;
    .locals 2

    .line 1
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 4
    .line 5
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/m0;->f:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/google/crypto/tink/shaded/protobuf/m0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 15
    .line 16
    :cond_0
    return-object v0
.end method

.method public static u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p0}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public static z(Lcom/google/crypto/tink/shaded/protobuf/N;Lcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/F;Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/K;)Lcom/google/crypto/tink/shaded/protobuf/T;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/google/crypto/tink/shaded/protobuf/d0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/d0;

    .line 6
    .line 7
    invoke-static/range {p0 .. p5}, Lcom/google/crypto/tink/shaded/protobuf/T;->A(Lcom/google/crypto/tink/shaded/protobuf/d0;Lcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/F;Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/K;)Lcom/google/crypto/tink/shaded/protobuf/T;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/j0;

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    throw p0
.end method


# virtual methods
.method public final E(Ljava/lang/Object;[BIIIJLcom/google/crypto/tink/shaded/protobuf/e$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p5}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p5

    .line 7
    invoke-virtual {v0, p1, p6, p7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 12
    .line 13
    invoke-interface {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/K;->g(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/google/crypto/tink/shaded/protobuf/K;->h()Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p0, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1, p6, p7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    move-object v1, v2

    .line 30
    :cond_0
    invoke-interface {p0, p5}, Lcom/google/crypto/tink/shaded/protobuf/K;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/K;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 34
    .line 35
    .line 36
    invoke-static {p2, p3, p8}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    iget p1, p8, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 41
    .line 42
    if-ltz p1, :cond_2

    .line 43
    .line 44
    sub-int/2addr p4, p0

    .line 45
    if-le p1, p4, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    throw p0

    .line 50
    :cond_2
    :goto_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    throw p0
.end method

.method public final F(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/e$a;)I
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIIJI",
            "Lcom/google/crypto/tink/shaded/protobuf/e$a;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p5

    move/from16 v8, p6

    move/from16 v3, p7

    move-wide/from16 v9, p10

    move/from16 v4, p12

    .line 1
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    add-int/lit8 v5, v4, 0x2

    .line 2
    iget-object v6, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    aget v5, v6, v5

    const v6, 0xfffff

    and-int/2addr v5, v6

    int-to-long v12, v5

    const/4 v5, 0x2

    const/4 v6, 0x5

    const/4 v14, 0x0

    const/4 v7, 0x1

    packed-switch p9, :pswitch_data_0

    :cond_0
    move/from16 v15, p3

    goto/16 :goto_6

    :pswitch_0
    const/4 v5, 0x3

    if-ne v3, v5, :cond_0

    and-int/lit8 v2, v2, -0x8

    or-int/lit8 v6, v2, 0x4

    .line 3
    invoke-virtual {v0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v2

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v7, p13

    .line 4
    invoke-static/range {v2 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->d(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    move-object v6, v7

    .line 5
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v2

    if-ne v2, v8, :cond_1

    .line 6
    invoke-virtual {v11, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v14

    :cond_1
    if-nez v14, :cond_2

    .line 7
    iget-object v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_0

    .line 8
    :cond_2
    iget-object v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 9
    invoke-static {v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    move-result-object v2

    .line 10
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 11
    :goto_0
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_1
    move-object/from16 v7, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-nez v3, :cond_b

    .line 12
    invoke-static {v7, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 13
    iget-wide v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/i;->c(J)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 14
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_2
    move-object/from16 v7, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-nez v3, :cond_b

    .line 15
    invoke-static {v7, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 16
    iget v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/i;->b(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 17
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_3
    move-object/from16 v7, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-nez v3, :cond_b

    .line 18
    invoke-static {v7, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 19
    iget v5, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 20
    invoke-virtual {v0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 21
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/y$c;->a()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    .line 22
    :cond_3
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    move-result-object v0

    int-to-long v4, v5

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    return v3

    .line 23
    :cond_4
    :goto_1
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v11, v1, v9, v10, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 24
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v3

    :pswitch_4
    move-object/from16 v7, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-ne v3, v5, :cond_b

    .line 25
    invoke-static {v7, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->a([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 26
    iget-object v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 27
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_5
    move-object/from16 v7, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-ne v3, v5, :cond_b

    .line 28
    invoke-virtual {v0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v0

    move/from16 v5, p4

    .line 29
    invoke-static {v0, v7, v15, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->e(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 30
    invoke-virtual {v11, v1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v2

    if-ne v2, v8, :cond_5

    .line 31
    invoke-virtual {v11, v1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v14

    :cond_5
    if-nez v14, :cond_6

    .line 32
    iget-object v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_2

    .line 33
    :cond_6
    iget-object v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 34
    invoke-static {v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    move-result-object v2

    .line 35
    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    :goto_2
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_6
    move-object/from16 v7, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-ne v3, v5, :cond_b

    .line 37
    invoke-static {v7, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 38
    iget v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-nez v2, :cond_7

    .line 39
    const-string v2, ""

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_4

    :cond_7
    const/high16 v3, 0x20000000

    and-int v3, p8, v3

    if-eqz v3, :cond_9

    add-int v3, v0, v2

    .line 40
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/q0;->a:Lcom/google/crypto/tink/shaded/protobuf/q0$b;

    invoke-virtual {v4, v7, v0, v3}, Lcom/google/crypto/tink/shaded/protobuf/q0$b;->c([BII)Z

    move-result v3

    if-eqz v3, :cond_8

    goto :goto_3

    .line 41
    :cond_8
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->a()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object v0

    throw v0

    .line 42
    :cond_9
    :goto_3
    new-instance v3, Ljava/lang/String;

    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    invoke-direct {v3, v7, v0, v2, v4}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 43
    invoke-virtual {v11, v1, v9, v10, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/2addr v0, v2

    .line 44
    :goto_4
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_7
    move-object/from16 v0, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-nez v3, :cond_b

    .line 45
    invoke-static {v0, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 46
    iget-wide v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-eqz v2, :cond_a

    goto :goto_5

    :cond_a
    const/4 v7, 0x0

    :goto_5
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 47
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_8
    move-object/from16 v0, p2

    move/from16 v15, p3

    if-ne v3, v6, :cond_b

    .line 48
    invoke-static {v15, v0}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v11, v1, v9, v10, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v15, 0x4

    .line 49
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_9
    move-object/from16 v0, p2

    move/from16 v15, p3

    if-ne v3, v7, :cond_b

    .line 50
    invoke-static {v15, v0}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v11, v1, v9, v10, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v15, 0x8

    .line 51
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_a
    move-object/from16 v0, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-nez v3, :cond_b

    .line 52
    invoke-static {v0, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 53
    iget v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 54
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_b
    move-object/from16 v0, p2

    move/from16 v15, p3

    move-object/from16 v6, p13

    if-nez v3, :cond_b

    .line 55
    invoke-static {v0, v15, v6}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v0

    .line 56
    iget-wide v2, v6, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v11, v1, v9, v10, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_c
    move-object/from16 v0, p2

    move/from16 v15, p3

    if-ne v3, v6, :cond_b

    .line 58
    invoke-static {v15, v0}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    .line 59
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v11, v1, v9, v10, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v15, 0x4

    .line 60
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_d
    move-object/from16 v0, p2

    move/from16 v15, p3

    if-ne v3, v7, :cond_b

    .line 61
    invoke-static {v15, v0}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v2

    .line 62
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {v11, v1, v9, v10, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v15, 0x8

    .line 63
    invoke-virtual {v11, v1, v12, v13, v8}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :cond_b
    :goto_6
    return v15

    nop

    :pswitch_data_0
    .packed-switch 0x33
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final G(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/e$a;)I
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIII",
            "Lcom/google/crypto/tink/shaded/protobuf/e$a;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v1, p2

    move/from16 v4, p4

    move-object/from16 v5, p6

    .line 1
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    move/from16 v3, p3

    const/4 v6, -0x1

    const/4 v7, 0x0

    const/4 v8, -0x1

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_0
    if-ge v3, v4, :cond_22

    add-int/lit8 v13, v3, 0x1

    .line 2
    aget-byte v3, v1, v3

    if-gez v3, :cond_0

    .line 3
    invoke-static {v3, v1, v13, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->j(I[BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v13

    .line 4
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    :cond_0
    move/from16 v22, v13

    move v13, v3

    move/from16 v3, v22

    ushr-int/lit8 v14, v13, 0x3

    move/from16 v16, v7

    and-int/lit8 v7, v13, 0x7

    .line 5
    iget v10, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    iget v11, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    const/4 v1, 0x3

    if-le v14, v6, :cond_2

    .line 6
    div-int/lit8 v6, v16, 0x3

    if-lt v14, v11, :cond_1

    if-gt v14, v10, :cond_1

    .line 7
    invoke-virtual {v0, v14, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(II)I

    move-result v6

    goto :goto_1

    :cond_1
    const/4 v6, -0x1

    :goto_1
    const/4 v10, 0x0

    :goto_2
    move v11, v6

    const/4 v6, -0x1

    goto :goto_3

    :cond_2
    if-lt v14, v11, :cond_3

    if-gt v14, v10, :cond_3

    const/4 v10, 0x0

    .line 8
    invoke-virtual {v0, v14, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(II)I

    move-result v6

    goto :goto_2

    :cond_3
    const/4 v10, 0x0

    const/4 v6, -0x1

    goto :goto_2

    :goto_3
    if-ne v11, v6, :cond_4

    move-object/from16 v16, v9

    move v7, v10

    move/from16 v17, v7

    move/from16 v21, v12

    move v6, v14

    const/4 v15, 0x0

    move/from16 v10, p5

    move-object v9, v2

    move v2, v3

    move-object v14, v5

    move v12, v8

    move v5, v13

    move-object v8, v0

    goto/16 :goto_17

    :cond_4
    add-int/lit8 v6, v11, 0x1

    .line 9
    iget-object v10, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    aget v6, v10, v6

    .line 10
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    move-result v1

    const v18, 0xfffff

    move/from16 v19, v3

    and-int v3, v6, v18

    move/from16 v20, v14

    int-to-long v14, v3

    const/16 v3, 0x11

    if-gt v1, v3, :cond_14

    add-int/lit8 v3, v11, 0x2

    .line 11
    aget v3, v10, v3

    ushr-int/lit8 v10, v3, 0x14

    const/4 v4, 0x1

    shl-int v10, v4, v10

    and-int v3, v3, v18

    move/from16 v18, v10

    const/4 v10, -0x1

    if-eq v3, v8, :cond_6

    if-eq v8, v10, :cond_5

    int-to-long v4, v8

    .line 12
    invoke-virtual {v9, v2, v4, v5, v12}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_5
    int-to-long v4, v3

    .line 13
    invoke-virtual {v9, v2, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v4

    move v12, v3

    move/from16 v21, v4

    goto :goto_4

    :cond_6
    move/from16 v21, v12

    move v12, v8

    :goto_4
    const/4 v3, 0x5

    packed-switch v1, :pswitch_data_0

    :cond_7
    move-object/from16 v8, p2

    move-object/from16 v14, p6

    move v15, v11

    move/from16 v10, v19

    move-object v11, v9

    move/from16 v9, p4

    goto/16 :goto_11

    :pswitch_0
    const/4 v1, 0x3

    if-ne v7, v1, :cond_7

    shl-int/lit8 v1, v20, 0x3

    or-int/lit8 v7, v1, 0x4

    .line 14
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v3

    move-object/from16 v4, p2

    move/from16 v6, p4

    move-object/from16 v8, p6

    move/from16 v5, v19

    .line 15
    invoke-static/range {v3 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/e;->d(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    move-object v1, v8

    move-object v8, v4

    and-int v4, v21, v18

    if-nez v4, :cond_8

    .line 16
    iget-object v4, v1, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v9, v2, v14, v15, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_5

    .line 17
    :cond_8
    invoke-virtual {v9, v2, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    iget-object v5, v1, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 18
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    move-result-object v4

    .line 19
    invoke-virtual {v9, v2, v14, v15, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_5
    or-int v4, v21, v18

    move-object v5, v1

    move-object v1, v8

    move v7, v11

    move v8, v12

    move/from16 v6, v20

    move v12, v4

    move/from16 v4, p4

    goto/16 :goto_0

    :pswitch_1
    move-object/from16 v8, p2

    move-object/from16 v1, p6

    move/from16 v4, v19

    if-nez v7, :cond_9

    .line 20
    invoke-static {v8, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v7

    .line 21
    iget-wide v3, v1, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    .line 22
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/i;->c(J)J

    move-result-wide v5

    move-wide v3, v14

    move-object v14, v1

    move-object v1, v9

    move/from16 v9, p4

    .line 23
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    or-int v3, v21, v18

    move v4, v9

    move-object v5, v14

    move/from16 v6, v20

    move-object v9, v1

    move-object v1, v8

    move v8, v12

    move v12, v3

    move v3, v7

    move v7, v11

    goto/16 :goto_0

    :cond_9
    move-object v14, v1

    move-object v1, v9

    move/from16 v9, p4

    :cond_a
    move v10, v4

    move v15, v11

    :cond_b
    :goto_6
    move-object v11, v1

    goto/16 :goto_11

    :pswitch_2
    move-object/from16 v8, p2

    move-object v1, v9

    move-wide v5, v14

    move/from16 v4, v19

    move/from16 v9, p4

    move-object/from16 v14, p6

    if-nez v7, :cond_a

    .line 24
    invoke-static {v8, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 25
    iget v4, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 26
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/i;->b(I)I

    move-result v4

    .line 27
    invoke-virtual {v1, v2, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_7
    or-int v4, v21, v18

    move v5, v9

    move-object v9, v1

    move-object v1, v8

    move v8, v12

    move v12, v4

    move v4, v5

    move v7, v11

    move-object v5, v14

    :goto_8
    move/from16 v6, v20

    goto/16 :goto_0

    :pswitch_3
    move-object/from16 v8, p2

    move-object v1, v9

    move-wide v5, v14

    move/from16 v4, v19

    move/from16 v9, p4

    move-object/from16 v14, p6

    if-nez v7, :cond_a

    .line 28
    invoke-static {v8, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 29
    iget v4, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 30
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    move-result-object v7

    if-eqz v7, :cond_d

    .line 31
    invoke-interface {v7}, Lcom/google/crypto/tink/shaded/protobuf/y$c;->a()Z

    move-result v7

    if-eqz v7, :cond_c

    goto :goto_a

    .line 32
    :cond_c
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    move-result-object v5

    int-to-long v6, v4

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v5, v13, v4}, Lcom/google/crypto/tink/shaded/protobuf/m0;->b(ILjava/lang/Object;)V

    move v4, v9

    move v7, v11

    move-object v5, v14

    move/from16 v6, v20

    move-object v9, v1

    move-object v1, v8

    move v8, v12

    :goto_9
    move/from16 v12, v21

    goto/16 :goto_0

    .line 33
    :cond_d
    :goto_a
    invoke-virtual {v1, v2, v5, v6, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_7

    :pswitch_4
    move-object/from16 v8, p2

    move-object v1, v9

    move-wide v5, v14

    move/from16 v4, v19

    const/4 v3, 0x2

    move/from16 v9, p4

    move-object/from16 v14, p6

    if-ne v7, v3, :cond_a

    .line 34
    invoke-static {v8, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->a([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 35
    iget-object v4, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_7

    :pswitch_5
    move-object/from16 v8, p2

    move-object v1, v9

    move-wide v5, v14

    move/from16 v4, v19

    const/4 v3, 0x2

    move/from16 v9, p4

    move-object/from16 v14, p6

    if-ne v7, v3, :cond_a

    .line 36
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v3

    .line 37
    invoke-static {v3, v8, v4, v9, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->e(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    and-int v4, v21, v18

    if-nez v4, :cond_e

    .line 38
    iget-object v4, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_7

    .line 39
    :cond_e
    invoke-virtual {v1, v2, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    iget-object v7, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 40
    invoke-static {v4, v7}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    move-result-object v4

    .line 41
    invoke-virtual {v1, v2, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_6
    move-wide v3, v14

    move v15, v11

    move-wide v10, v3

    move-object/from16 v8, p2

    move-object/from16 v14, p6

    move-object v1, v9

    move/from16 v4, v19

    const/4 v3, 0x2

    move/from16 v9, p4

    if-ne v7, v3, :cond_10

    const/high16 v3, 0x20000000

    and-int/2addr v3, v6

    if-nez v3, :cond_f

    .line 42
    invoke-static {v8, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->g([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    goto :goto_b

    .line 43
    :cond_f
    invoke-static {v8, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->h([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 44
    :goto_b
    iget-object v4, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2, v10, v11, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_c
    or-int v4, v21, v18

    move v5, v9

    move-object v9, v1

    move-object v1, v8

    move v8, v12

    move v12, v4

    move v4, v5

    :goto_d
    move-object v5, v14

    move v7, v15

    goto/16 :goto_8

    :cond_10
    move-object v11, v1

    move v10, v4

    goto/16 :goto_11

    :pswitch_7
    move-wide/from16 v22, v14

    move v15, v11

    move-wide/from16 v10, v22

    move-object/from16 v8, p2

    move-object/from16 v14, p6

    move-object v1, v9

    move/from16 v4, v19

    move/from16 v9, p4

    if-nez v7, :cond_10

    .line 45
    invoke-static {v8, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 46
    iget-wide v4, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-eqz v4, :cond_11

    const/4 v4, 0x1

    goto :goto_e

    :cond_11
    const/4 v4, 0x0

    .line 47
    :goto_e
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    invoke-virtual {v5, v4, v10, v11, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    goto :goto_c

    :pswitch_8
    move-wide/from16 v22, v14

    move v15, v11

    move-wide/from16 v10, v22

    move-object/from16 v8, p2

    move-object/from16 v14, p6

    move-object v1, v9

    move/from16 v4, v19

    move/from16 v9, p4

    if-ne v7, v3, :cond_10

    .line 48
    invoke-static {v4, v8}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v3

    invoke-virtual {v1, v2, v10, v11, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    add-int/lit8 v3, v4, 0x4

    goto :goto_c

    :pswitch_9
    move-wide v3, v14

    move v15, v11

    move-wide v10, v3

    move-object/from16 v8, p2

    move-object/from16 v14, p6

    move-object v1, v9

    move/from16 v4, v19

    const/4 v3, 0x1

    move/from16 v9, p4

    if-ne v7, v3, :cond_12

    .line 49
    invoke-static {v4, v8}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v5

    move-wide/from16 v22, v10

    move v10, v4

    move-wide/from16 v3, v22

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    add-int/lit8 v3, v10, 0x8

    goto :goto_c

    :cond_12
    move v10, v4

    goto/16 :goto_6

    :pswitch_a
    move-object/from16 v8, p2

    move-object v1, v9

    move-wide v3, v14

    move/from16 v10, v19

    move/from16 v9, p4

    move-object/from16 v14, p6

    move v15, v11

    if-nez v7, :cond_b

    .line 50
    invoke-static {v8, v10, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v5

    .line 51
    iget v6, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-virtual {v1, v2, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v3, v21, v18

    move v4, v9

    move v7, v15

    move/from16 v6, v20

    move-object v9, v1

    move-object v1, v8

    move v8, v12

    move v12, v3

    move v3, v5

    move-object v5, v14

    goto/16 :goto_0

    :pswitch_b
    move-object/from16 v8, p2

    move-object v1, v9

    move-wide v3, v14

    move/from16 v10, v19

    move/from16 v9, p4

    move-object/from16 v14, p6

    move v15, v11

    if-nez v7, :cond_b

    .line 52
    invoke-static {v8, v10, v14}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v7

    .line 53
    iget-wide v5, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v11, v1

    or-int v1, v21, v18

    move v3, v12

    move v12, v1

    move-object v1, v8

    move v8, v3

    move v3, v7

    :goto_f
    move v4, v9

    move-object v9, v11

    goto/16 :goto_d

    :pswitch_c
    move-object/from16 v8, p2

    move-wide v5, v14

    move/from16 v10, v19

    move-object/from16 v14, p6

    move v15, v11

    move-object v11, v9

    move/from16 v9, p4

    if-ne v7, v3, :cond_13

    .line 54
    invoke-static {v10, v8}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    .line 55
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    invoke-virtual {v3, v2, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    add-int/lit8 v3, v10, 0x4

    :goto_10
    or-int v1, v21, v18

    move v4, v12

    move v12, v1

    move-object v1, v8

    move v8, v4

    goto :goto_f

    :pswitch_d
    move-object/from16 v8, p2

    move-wide v5, v14

    move/from16 v10, v19

    const/4 v3, 0x1

    move-object/from16 v14, p6

    move v15, v11

    move-object v11, v9

    move/from16 v9, p4

    if-ne v7, v3, :cond_13

    .line 56
    invoke-static {v10, v8}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v3

    .line 57
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    move-wide/from16 v22, v5

    move-wide v5, v3

    move-wide/from16 v3, v22

    invoke-virtual/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    add-int/lit8 v3, v10, 0x8

    goto :goto_10

    :cond_13
    :goto_11
    move-object v8, v0

    move-object v9, v2

    move v2, v10

    move-object/from16 v16, v11

    move v5, v13

    move v7, v15

    move/from16 v6, v20

    const/4 v15, 0x0

    const/16 v17, 0x0

    move/from16 v10, p5

    goto/16 :goto_17

    :cond_14
    move-wide v3, v14

    move/from16 v10, v19

    move-object v14, v5

    move v15, v11

    move-object v11, v9

    move/from16 v9, p4

    const/16 v5, 0x1b

    if-ne v1, v5, :cond_18

    const/4 v5, 0x2

    if-ne v7, v5, :cond_17

    .line 58
    invoke-virtual {v11, v2, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/y$d;

    .line 59
    invoke-interface {v1}, Lcom/google/crypto/tink/shaded/protobuf/y$d;->j()Z

    move-result v5

    if-nez v5, :cond_16

    .line 60
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_15

    const/16 v5, 0xa

    goto :goto_12

    :cond_15
    mul-int/lit8 v5, v5, 0x2

    .line 61
    :goto_12
    invoke-interface {v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/y$d;->k(I)Lcom/google/crypto/tink/shaded/protobuf/y$d;

    move-result-object v1

    .line 62
    invoke-virtual {v11, v2, v3, v4, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_16
    move-object v6, v1

    .line 63
    invoke-virtual {v0, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v1

    move-object/from16 v3, p2

    move v5, v9

    move v4, v10

    move v2, v13

    move-object v7, v14

    .line 64
    invoke-static/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->f(Lcom/google/crypto/tink/shaded/protobuf/f0;I[BIILcom/google/crypto/tink/shaded/protobuf/y$d;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    move v5, v2

    move-object/from16 v2, p1

    move/from16 v4, p4

    move v3, v1

    move v13, v5

    move-object v9, v11

    move v7, v15

    move/from16 v6, v20

    move-object/from16 v1, p2

    :goto_13
    move-object/from16 v5, p6

    goto/16 :goto_0

    :cond_17
    move/from16 p3, v8

    move v3, v10

    move-object/from16 v16, v11

    move/from16 v21, v12

    move v12, v15

    const/4 v15, 0x0

    const/16 v17, 0x0

    goto/16 :goto_16

    :cond_18
    move v5, v13

    const/16 v2, 0x31

    if-gt v1, v2, :cond_1a

    move/from16 v19, v10

    int-to-long v9, v6

    move-object/from16 v2, p2

    move-object/from16 v14, p6

    move/from16 p3, v8

    move-object/from16 v16, v11

    move/from16 v21, v12

    move v8, v15

    move/from16 v6, v20

    const/4 v15, 0x0

    const/16 v17, 0x0

    move v11, v1

    move-wide v12, v3

    move/from16 v3, v19

    move-object/from16 v1, p1

    move/from16 v4, p4

    .line 65
    invoke-virtual/range {v0 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->I(Ljava/lang/Object;[BIIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v7

    move v13, v5

    move v12, v8

    if-eq v7, v3, :cond_19

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v1, p2

    move/from16 v8, p3

    move/from16 v4, p4

    move-object/from16 v5, p6

    move v3, v7

    move v7, v12

    move-object/from16 v9, v16

    move/from16 v6, v20

    goto/16 :goto_9

    :cond_19
    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move/from16 v10, p5

    move-object/from16 v14, p6

    move v2, v7

    :goto_14
    move v7, v12

    move v5, v13

    move/from16 v6, v20

    :goto_15
    move/from16 v12, p3

    goto/16 :goto_17

    :cond_1a
    move v9, v1

    move v13, v5

    move/from16 p3, v8

    move-object/from16 v16, v11

    move/from16 v21, v12

    move v12, v15

    const/4 v15, 0x0

    const/16 v17, 0x0

    move-wide/from16 v22, v3

    move v3, v10

    move-wide/from16 v10, v22

    const/16 v0, 0x32

    if-ne v9, v0, :cond_1c

    const/4 v5, 0x2

    if-eq v7, v5, :cond_1b

    :goto_16
    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move/from16 v10, p5

    move-object/from16 v14, p6

    move v2, v3

    goto :goto_14

    :cond_1b
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v8, p6

    move-wide v6, v10

    move v5, v12

    .line 66
    invoke-virtual/range {v0 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(Ljava/lang/Object;[BIIIJLcom/google/crypto/tink/shaded/protobuf/e$a;)V

    throw v15

    :cond_1c
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move v8, v6

    move v5, v13

    move/from16 v6, v20

    move-object/from16 v13, p6

    .line 67
    invoke-virtual/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v7

    move-object v8, v0

    move-object v9, v1

    move-object v14, v13

    if-eq v7, v3, :cond_1d

    move-object/from16 v1, p2

    move/from16 v4, p4

    move v13, v5

    move v3, v7

    move-object v0, v8

    move-object v2, v9

    move v7, v12

    move-object v5, v14

    move-object/from16 v9, v16

    move/from16 v12, v21

    move/from16 v8, p3

    goto/16 :goto_0

    :cond_1d
    move/from16 v10, p5

    move v2, v7

    move v7, v12

    goto :goto_15

    :goto_17
    if-ne v5, v10, :cond_1e

    if-eqz v10, :cond_1e

    move/from16 v4, p4

    move v3, v2

    move v13, v5

    :goto_18
    move/from16 v0, v21

    const/4 v6, -0x1

    goto/16 :goto_1b

    .line 68
    :cond_1e
    iget-boolean v0, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    if-eqz v0, :cond_21

    .line 69
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    move-result-object v0

    iget-object v1, v14, Lcom/google/crypto/tink/shaded/protobuf/e$a;->d:Lcom/google/crypto/tink/shaded/protobuf/o;

    if-eq v1, v0, :cond_21

    .line 70
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/o$a;

    iget-object v3, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->e:Lcom/google/crypto/tink/shaded/protobuf/P;

    invoke-direct {v0, v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/o$a;-><init>(Lcom/google/crypto/tink/shaded/protobuf/P;I)V

    .line 72
    iget-object v1, v1, Lcom/google/crypto/tink/shaded/protobuf/o;->a:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w$e;

    if-nez v0, :cond_1f

    .line 73
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    move-result-object v4

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v0, v5

    move-object v5, v14

    .line 74
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->i(I[BIILcom/google/crypto/tink/shaded/protobuf/m0;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    move v5, v0

    move/from16 v4, p4

    :goto_19
    move v3, v2

    goto :goto_1a

    .line 75
    :cond_1f
    move-object v0, v9

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w$c;

    .line 76
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$c;->extensions:Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 77
    iget-boolean v2, v1, Lcom/google/crypto/tink/shaded/protobuf/s;->b:Z

    if-eqz v2, :cond_20

    .line 78
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/s;->a()Lcom/google/crypto/tink/shaded/protobuf/s;

    move-result-object v1

    iput-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w$c;->extensions:Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 79
    :cond_20
    throw v15

    .line 80
    :cond_21
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    move-result-object v4

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v0, v5

    move-object/from16 v5, p6

    .line 81
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->i(I[BIILcom/google/crypto/tink/shaded/protobuf/m0;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    move v5, v0

    move v4, v3

    goto :goto_19

    :goto_1a
    move-object/from16 v1, p2

    move v13, v5

    move-object v0, v8

    move-object v2, v9

    move v8, v12

    move-object/from16 v9, v16

    move/from16 v12, v21

    goto/16 :goto_13

    :cond_22
    move/from16 v10, p5

    move/from16 p3, v8

    move-object/from16 v16, v9

    move/from16 v21, v12

    const/4 v15, 0x0

    move-object v8, v0

    move-object v9, v2

    move/from16 v12, p3

    goto :goto_18

    :goto_1b
    if-eq v12, v6, :cond_23

    int-to-long v1, v12

    move-object/from16 v11, v16

    .line 82
    invoke-virtual {v11, v9, v1, v2, v0}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 83
    :cond_23
    iget v0, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    :goto_1c
    iget v1, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->k:I

    if-ge v0, v1, :cond_24

    .line 84
    iget-object v1, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->i:[I

    aget v1, v1, v0

    iget-object v2, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 85
    invoke-virtual {v8, v9, v1, v15, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1c

    :cond_24
    if-nez v10, :cond_26

    if-ne v3, v4, :cond_25

    goto :goto_1d

    .line 86
    :cond_25
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->e()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object v0

    throw v0

    :cond_26
    if-gt v3, v4, :cond_27

    if-ne v13, v10, :cond_27

    :goto_1d
    return v3

    .line 87
    :cond_27
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->e()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object v0

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final H(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)V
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
    move-object/from16 v7, p2

    .line 4
    .line 5
    move/from16 v8, p4

    .line 6
    .line 7
    move-object/from16 v13, p5

    .line 8
    .line 9
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 10
    .line 11
    const/4 v15, -0x1

    .line 12
    const/4 v9, 0x0

    .line 13
    move/from16 v2, p3

    .line 14
    .line 15
    move v4, v9

    .line 16
    move v3, v15

    .line 17
    :goto_0
    if-ge v2, v8, :cond_15

    .line 18
    .line 19
    add-int/lit8 v5, v2, 0x1

    .line 20
    .line 21
    aget-byte v2, v7, v2

    .line 22
    .line 23
    if-gez v2, :cond_0

    .line 24
    .line 25
    invoke-static {v2, v7, v5, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->j(I[BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    iget v2, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 30
    .line 31
    :cond_0
    move v10, v5

    .line 32
    move v5, v2

    .line 33
    ushr-int/lit8 v11, v5, 0x3

    .line 34
    .line 35
    and-int/lit8 v2, v5, 0x7

    .line 36
    .line 37
    iget v6, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    .line 38
    .line 39
    iget v12, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    .line 40
    .line 41
    if-le v11, v3, :cond_2

    .line 42
    .line 43
    div-int/lit8 v4, v4, 0x3

    .line 44
    .line 45
    if-lt v11, v12, :cond_1

    .line 46
    .line 47
    if-gt v11, v6, :cond_1

    .line 48
    .line 49
    invoke-virtual {v0, v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(II)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move v3, v15

    .line 55
    :goto_1
    move v12, v3

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    if-lt v11, v12, :cond_1

    .line 58
    .line 59
    if-gt v11, v6, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0, v11, v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(II)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    goto :goto_1

    .line 66
    :goto_2
    if-ne v12, v15, :cond_3

    .line 67
    .line 68
    move-object v15, v1

    .line 69
    move v12, v9

    .line 70
    move/from16 v16, v12

    .line 71
    .line 72
    move v2, v10

    .line 73
    move v14, v11

    .line 74
    goto/16 :goto_11

    .line 75
    .line 76
    :cond_3
    add-int/lit8 v3, v12, 0x1

    .line 77
    .line 78
    iget-object v4, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 79
    .line 80
    aget v3, v4, v3

    .line 81
    .line 82
    move v14, v11

    .line 83
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    const v4, 0xfffff

    .line 88
    .line 89
    .line 90
    and-int/2addr v4, v3

    .line 91
    move/from16 p3, v10

    .line 92
    .line 93
    int-to-long v9, v4

    .line 94
    const/16 v4, 0x11

    .line 95
    .line 96
    const/4 v6, 0x2

    .line 97
    if-gt v11, v4, :cond_b

    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    const/4 v15, 0x5

    .line 101
    packed-switch v11, :pswitch_data_0

    .line 102
    .line 103
    .line 104
    move/from16 v4, p3

    .line 105
    .line 106
    move-object v15, v1

    .line 107
    move v9, v5

    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    goto/16 :goto_10

    .line 111
    .line 112
    :pswitch_0
    if-nez v2, :cond_4

    .line 113
    .line 114
    move/from16 v11, p3

    .line 115
    .line 116
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    iget-wide v2, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    .line 121
    .line 122
    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/i;->c(J)J

    .line 123
    .line 124
    .line 125
    move-result-wide v5

    .line 126
    move-object/from16 v2, p1

    .line 127
    .line 128
    move-wide v3, v9

    .line 129
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 130
    .line 131
    .line 132
    move-object v9, v1

    .line 133
    move-object v1, v2

    .line 134
    move-object v1, v9

    .line 135
    move v2, v11

    .line 136
    :goto_3
    move v4, v12

    .line 137
    move v3, v14

    .line 138
    const/4 v9, 0x0

    .line 139
    :goto_4
    const/4 v15, -0x1

    .line 140
    goto :goto_0

    .line 141
    :cond_4
    move-object v9, v1

    .line 142
    move-object/from16 v1, p1

    .line 143
    .line 144
    move/from16 v4, p3

    .line 145
    .line 146
    move-object v15, v9

    .line 147
    :goto_5
    const/16 v16, 0x0

    .line 148
    .line 149
    move v9, v5

    .line 150
    goto/16 :goto_10

    .line 151
    .line 152
    :pswitch_1
    move/from16 v11, p3

    .line 153
    .line 154
    move-wide v3, v9

    .line 155
    move-object v9, v1

    .line 156
    move-object/from16 v1, p1

    .line 157
    .line 158
    if-nez v2, :cond_5

    .line 159
    .line 160
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    iget v5, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 165
    .line 166
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/i;->b(I)I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    invoke-virtual {v9, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 171
    .line 172
    .line 173
    :goto_6
    move-object v1, v9

    .line 174
    goto :goto_3

    .line 175
    :cond_5
    move-object v15, v9

    .line 176
    move v4, v11

    .line 177
    goto :goto_5

    .line 178
    :pswitch_2
    move/from16 v11, p3

    .line 179
    .line 180
    move-wide v3, v9

    .line 181
    move-object v9, v1

    .line 182
    move-object/from16 v1, p1

    .line 183
    .line 184
    if-nez v2, :cond_5

    .line 185
    .line 186
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    iget v5, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 191
    .line 192
    invoke-virtual {v9, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 193
    .line 194
    .line 195
    goto :goto_6

    .line 196
    :pswitch_3
    move/from16 v11, p3

    .line 197
    .line 198
    move-wide v3, v9

    .line 199
    move-object v9, v1

    .line 200
    move-object/from16 v1, p1

    .line 201
    .line 202
    if-ne v2, v6, :cond_5

    .line 203
    .line 204
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->a([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    iget-object v5, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 209
    .line 210
    invoke-virtual {v9, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    goto :goto_6

    .line 214
    :pswitch_4
    move/from16 v11, p3

    .line 215
    .line 216
    move-wide v3, v9

    .line 217
    move-object v9, v1

    .line 218
    move-object/from16 v1, p1

    .line 219
    .line 220
    if-ne v2, v6, :cond_5

    .line 221
    .line 222
    invoke-virtual {v0, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-static {v2, v7, v11, v8, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->e(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-virtual {v9, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    if-nez v5, :cond_6

    .line 235
    .line 236
    iget-object v5, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 237
    .line 238
    invoke-virtual {v9, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_6
    iget-object v6, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 243
    .line 244
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    invoke-virtual {v9, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    goto :goto_6

    .line 252
    :pswitch_5
    move/from16 v11, p3

    .line 253
    .line 254
    move/from16 p3, v5

    .line 255
    .line 256
    move-wide v4, v9

    .line 257
    move-object v9, v1

    .line 258
    move-object/from16 v1, p1

    .line 259
    .line 260
    if-ne v2, v6, :cond_8

    .line 261
    .line 262
    const/high16 v2, 0x20000000

    .line 263
    .line 264
    and-int/2addr v2, v3

    .line 265
    if-nez v2, :cond_7

    .line 266
    .line 267
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->g([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    goto :goto_7

    .line 272
    :cond_7
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->h([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    :goto_7
    iget-object v3, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    .line 277
    .line 278
    invoke-virtual {v9, v1, v4, v5, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_8
    :goto_8
    move-object v15, v9

    .line 283
    move v4, v11

    .line 284
    :goto_9
    const/16 v16, 0x0

    .line 285
    .line 286
    move/from16 v9, p3

    .line 287
    .line 288
    goto/16 :goto_10

    .line 289
    .line 290
    :pswitch_6
    move/from16 v11, p3

    .line 291
    .line 292
    move v3, v4

    .line 293
    move/from16 p3, v5

    .line 294
    .line 295
    move-wide v4, v9

    .line 296
    move-object v9, v1

    .line 297
    move-object/from16 v1, p1

    .line 298
    .line 299
    if-nez v2, :cond_8

    .line 300
    .line 301
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    iget-wide v10, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    .line 306
    .line 307
    const-wide/16 v17, 0x0

    .line 308
    .line 309
    cmp-long v6, v10, v17

    .line 310
    .line 311
    if-eqz v6, :cond_9

    .line 312
    .line 313
    goto :goto_a

    .line 314
    :cond_9
    const/4 v3, 0x0

    .line 315
    :goto_a
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 316
    .line 317
    invoke-virtual {v6, v3, v4, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    goto/16 :goto_6

    .line 321
    .line 322
    :pswitch_7
    move/from16 v11, p3

    .line 323
    .line 324
    move/from16 p3, v5

    .line 325
    .line 326
    move-wide v4, v9

    .line 327
    move-object v9, v1

    .line 328
    move-object/from16 v1, p1

    .line 329
    .line 330
    if-ne v2, v15, :cond_8

    .line 331
    .line 332
    invoke-static {v11, v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    invoke-virtual {v9, v1, v4, v5, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 337
    .line 338
    .line 339
    :goto_b
    add-int/lit8 v2, v11, 0x4

    .line 340
    .line 341
    goto/16 :goto_6

    .line 342
    .line 343
    :pswitch_8
    move/from16 v11, p3

    .line 344
    .line 345
    move v3, v4

    .line 346
    move/from16 p3, v5

    .line 347
    .line 348
    move-wide v4, v9

    .line 349
    move-object v9, v1

    .line 350
    move-object/from16 v1, p1

    .line 351
    .line 352
    if-ne v2, v3, :cond_8

    .line 353
    .line 354
    move-wide v3, v4

    .line 355
    invoke-static {v11, v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    .line 356
    .line 357
    .line 358
    move-result-wide v5

    .line 359
    move-object v2, v1

    .line 360
    move-object v1, v9

    .line 361
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 362
    .line 363
    .line 364
    move-object v1, v2

    .line 365
    :goto_c
    add-int/lit8 v2, v11, 0x8

    .line 366
    .line 367
    goto/16 :goto_6

    .line 368
    .line 369
    :pswitch_9
    move/from16 v11, p3

    .line 370
    .line 371
    move/from16 p3, v5

    .line 372
    .line 373
    move-wide v3, v9

    .line 374
    move-object v9, v1

    .line 375
    move-object/from16 v1, p1

    .line 376
    .line 377
    if-nez v2, :cond_8

    .line 378
    .line 379
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    iget v5, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    .line 384
    .line 385
    invoke-virtual {v9, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_6

    .line 389
    .line 390
    :pswitch_a
    move/from16 v11, p3

    .line 391
    .line 392
    move/from16 p3, v5

    .line 393
    .line 394
    move-wide v3, v9

    .line 395
    move-object v9, v1

    .line 396
    move-object/from16 v1, p1

    .line 397
    .line 398
    if-nez v2, :cond_8

    .line 399
    .line 400
    invoke-static {v7, v11, v13}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 401
    .line 402
    .line 403
    move-result v10

    .line 404
    iget-wide v5, v13, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    .line 405
    .line 406
    move-object v2, v1

    .line 407
    move-object v1, v9

    .line 408
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 409
    .line 410
    .line 411
    move-object v1, v2

    .line 412
    move-object v1, v9

    .line 413
    move v2, v10

    .line 414
    goto/16 :goto_3

    .line 415
    .line 416
    :pswitch_b
    move/from16 v11, p3

    .line 417
    .line 418
    move/from16 p3, v5

    .line 419
    .line 420
    move-wide v4, v9

    .line 421
    move-object v9, v1

    .line 422
    move-object/from16 v1, p1

    .line 423
    .line 424
    if-ne v2, v15, :cond_8

    .line 425
    .line 426
    invoke-static {v11, v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 435
    .line 436
    invoke-virtual {v3, v1, v4, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    .line 437
    .line 438
    .line 439
    goto :goto_b

    .line 440
    :pswitch_c
    move/from16 v11, p3

    .line 441
    .line 442
    move v3, v4

    .line 443
    move/from16 p3, v5

    .line 444
    .line 445
    move-wide v4, v9

    .line 446
    move-object v9, v1

    .line 447
    move-object/from16 v1, p1

    .line 448
    .line 449
    if-ne v2, v3, :cond_a

    .line 450
    .line 451
    invoke-static {v11, v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    .line 452
    .line 453
    .line 454
    move-result-wide v2

    .line 455
    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 456
    .line 457
    .line 458
    move-result-wide v2

    .line 459
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 460
    .line 461
    move-wide/from16 v21, v4

    .line 462
    .line 463
    move-wide v5, v2

    .line 464
    move-wide/from16 v3, v21

    .line 465
    .line 466
    move-object/from16 v2, p1

    .line 467
    .line 468
    invoke-virtual/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    .line 469
    .line 470
    .line 471
    move-object v10, v2

    .line 472
    goto :goto_c

    .line 473
    :cond_a
    move-object v10, v1

    .line 474
    goto/16 :goto_8

    .line 475
    .line 476
    :cond_b
    move/from16 v4, p3

    .line 477
    .line 478
    move/from16 p3, v5

    .line 479
    .line 480
    move-wide/from16 v19, v9

    .line 481
    .line 482
    move-object/from16 v10, p1

    .line 483
    .line 484
    move-object v9, v1

    .line 485
    const/16 v1, 0x1b

    .line 486
    .line 487
    if-ne v11, v1, :cond_f

    .line 488
    .line 489
    if-ne v2, v6, :cond_e

    .line 490
    .line 491
    move-wide/from16 v1, v19

    .line 492
    .line 493
    invoke-virtual {v9, v10, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/y$d;

    .line 498
    .line 499
    invoke-interface {v3}, Lcom/google/crypto/tink/shaded/protobuf/y$d;->j()Z

    .line 500
    .line 501
    .line 502
    move-result v5

    .line 503
    if-nez v5, :cond_d

    .line 504
    .line 505
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 506
    .line 507
    .line 508
    move-result v5

    .line 509
    if-nez v5, :cond_c

    .line 510
    .line 511
    const/16 v5, 0xa

    .line 512
    .line 513
    goto :goto_d

    .line 514
    :cond_c
    mul-int/lit8 v5, v5, 0x2

    .line 515
    .line 516
    :goto_d
    invoke-interface {v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/y$d;->k(I)Lcom/google/crypto/tink/shaded/protobuf/y$d;

    .line 517
    .line 518
    .line 519
    move-result-object v3

    .line 520
    invoke-virtual {v9, v10, v1, v2, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    :cond_d
    move-object v6, v3

    .line 524
    invoke-virtual {v0, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    move/from16 v2, p3

    .line 529
    .line 530
    move-object v3, v7

    .line 531
    move v5, v8

    .line 532
    move-object v7, v13

    .line 533
    invoke-static/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/e;->f(Lcom/google/crypto/tink/shaded/protobuf/f0;I[BIILcom/google/crypto/tink/shaded/protobuf/y$d;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 534
    .line 535
    .line 536
    move-result v2

    .line 537
    move-object/from16 v7, p2

    .line 538
    .line 539
    move/from16 v8, p4

    .line 540
    .line 541
    move-object/from16 v13, p5

    .line 542
    .line 543
    goto/16 :goto_6

    .line 544
    .line 545
    :cond_e
    move-object v15, v9

    .line 546
    goto/16 :goto_9

    .line 547
    .line 548
    :cond_f
    move/from16 v5, p3

    .line 549
    .line 550
    const/16 v1, 0x31

    .line 551
    .line 552
    if-gt v11, v1, :cond_11

    .line 553
    .line 554
    move-object v1, v9

    .line 555
    int-to-long v9, v3

    .line 556
    move-object v15, v1

    .line 557
    move v7, v2

    .line 558
    move v3, v4

    .line 559
    move v8, v12

    .line 560
    move v6, v14

    .line 561
    move-wide/from16 v12, v19

    .line 562
    .line 563
    const/16 v16, 0x0

    .line 564
    .line 565
    move-object/from16 v1, p1

    .line 566
    .line 567
    move-object/from16 v2, p2

    .line 568
    .line 569
    move/from16 v4, p4

    .line 570
    .line 571
    move-object/from16 v14, p5

    .line 572
    .line 573
    invoke-virtual/range {v0 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->I(Ljava/lang/Object;[BIIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 574
    .line 575
    .line 576
    move-result v7

    .line 577
    move v4, v3

    .line 578
    move v9, v5

    .line 579
    move v14, v6

    .line 580
    move v12, v8

    .line 581
    if-eq v7, v4, :cond_10

    .line 582
    .line 583
    :goto_e
    move-object/from16 v0, p0

    .line 584
    .line 585
    move/from16 v8, p4

    .line 586
    .line 587
    move-object/from16 v13, p5

    .line 588
    .line 589
    move v2, v7

    .line 590
    move v4, v12

    .line 591
    move v3, v14

    .line 592
    move-object v1, v15

    .line 593
    move/from16 v9, v16

    .line 594
    .line 595
    const/4 v15, -0x1

    .line 596
    move-object/from16 v7, p2

    .line 597
    .line 598
    goto/16 :goto_0

    .line 599
    .line 600
    :cond_10
    move v2, v7

    .line 601
    :goto_f
    move v5, v9

    .line 602
    goto :goto_11

    .line 603
    :cond_11
    move v7, v2

    .line 604
    move-object v15, v9

    .line 605
    const/16 v16, 0x0

    .line 606
    .line 607
    move v9, v5

    .line 608
    const/16 v0, 0x32

    .line 609
    .line 610
    if-ne v11, v0, :cond_13

    .line 611
    .line 612
    if-eq v7, v6, :cond_12

    .line 613
    .line 614
    :goto_10
    move v2, v4

    .line 615
    goto :goto_f

    .line 616
    :cond_12
    move-object/from16 v0, p0

    .line 617
    .line 618
    move-object/from16 v1, p1

    .line 619
    .line 620
    move-object/from16 v2, p2

    .line 621
    .line 622
    move-object/from16 v8, p5

    .line 623
    .line 624
    move v3, v4

    .line 625
    move v5, v12

    .line 626
    move-wide/from16 v6, v19

    .line 627
    .line 628
    move/from16 v4, p4

    .line 629
    .line 630
    invoke-virtual/range {v0 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(Ljava/lang/Object;[BIIIJLcom/google/crypto/tink/shaded/protobuf/e$a;)V

    .line 631
    .line 632
    .line 633
    const/4 v0, 0x0

    .line 634
    throw v0

    .line 635
    :cond_13
    move-object/from16 v0, p0

    .line 636
    .line 637
    move-object/from16 v1, p1

    .line 638
    .line 639
    move-object/from16 v2, p2

    .line 640
    .line 641
    move-object/from16 v13, p5

    .line 642
    .line 643
    move v8, v3

    .line 644
    move v3, v4

    .line 645
    move v5, v9

    .line 646
    move v9, v11

    .line 647
    move v6, v14

    .line 648
    move-wide/from16 v10, v19

    .line 649
    .line 650
    move/from16 v4, p4

    .line 651
    .line 652
    invoke-virtual/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 653
    .line 654
    .line 655
    move-result v7

    .line 656
    move v4, v3

    .line 657
    if-eq v7, v4, :cond_14

    .line 658
    .line 659
    goto :goto_e

    .line 660
    :cond_14
    move v2, v7

    .line 661
    :goto_11
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 662
    .line 663
    .line 664
    move-result-object v4

    .line 665
    move-object/from16 v1, p2

    .line 666
    .line 667
    move/from16 v3, p4

    .line 668
    .line 669
    move v0, v5

    .line 670
    move-object/from16 v5, p5

    .line 671
    .line 672
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->i(I[BIILcom/google/crypto/tink/shaded/protobuf/m0;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 673
    .line 674
    .line 675
    move-result v2

    .line 676
    move-object/from16 v0, p0

    .line 677
    .line 678
    move-object/from16 v7, p2

    .line 679
    .line 680
    move-object/from16 v13, p5

    .line 681
    .line 682
    move v8, v3

    .line 683
    move v4, v12

    .line 684
    move v3, v14

    .line 685
    move-object v1, v15

    .line 686
    move/from16 v9, v16

    .line 687
    .line 688
    goto/16 :goto_4

    .line 689
    .line 690
    :cond_15
    move v4, v8

    .line 691
    if-ne v2, v4, :cond_16

    .line 692
    .line 693
    return-void

    .line 694
    :cond_16
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->e()Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 695
    .line 696
    .line 697
    move-result-object v0

    .line 698
    throw v0

    .line 699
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
.end method

.method public final I(Ljava/lang/Object;[BIIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/e$a;)I
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIJIJ",
            "Lcom/google/crypto/tink/shaded/protobuf/e$a;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move/from16 v0, p5

    move/from16 v1, p7

    move/from16 v6, p8

    move-wide/from16 v2, p12

    .line 1
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/y$d;

    .line 2
    invoke-interface {v5}, Lcom/google/crypto/tink/shaded/protobuf/y$d;->j()Z

    move-result v7

    const/4 v8, 0x2

    if-nez v7, :cond_1

    .line 3
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_0

    const/16 v7, 0xa

    goto :goto_0

    :cond_0
    mul-int/2addr v7, v8

    .line 4
    :goto_0
    invoke-interface {v5, v7}, Lcom/google/crypto/tink/shaded/protobuf/y$d;->k(I)Lcom/google/crypto/tink/shaded/protobuf/y$d;

    move-result-object v5

    .line 5
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1
    move-object v4, v5

    const/4 v2, 0x1

    const-wide/16 v9, 0x0

    const/4 v3, 0x5

    packed-switch p11, :pswitch_data_0

    goto/16 :goto_2a

    :pswitch_0
    const/4 p1, 0x3

    if-ne v1, p1, :cond_4e

    .line 6
    invoke-virtual {p0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object p0

    and-int/lit8 p1, v0, -0x8

    or-int/lit8 p1, p1, 0x4

    move-object/from16 p6, p0

    move/from16 p10, p1

    move-object/from16 p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move-object/from16 p11, p14

    .line 7
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/e;->d(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    move-object/from16 p1, p6

    move/from16 v3, p9

    move/from16 v2, p10

    move-object/from16 v5, p11

    .line 8
    iget-object v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1
    if-ge p0, v3, :cond_3

    .line 9
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v6

    .line 10
    iget v7, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v7, :cond_2

    goto :goto_2

    :cond_2
    move-object/from16 p6, p1

    move-object/from16 p7, p2

    move/from16 p10, v2

    move/from16 p9, v3

    move-object/from16 p11, v5

    move/from16 p8, v6

    .line 11
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/e;->d(Lcom/google/crypto/tink/shaded/protobuf/f0;[BIIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    move/from16 v1, p10

    .line 12
    iget-object v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v2, v1

    goto :goto_1

    :cond_3
    :goto_2
    return p0

    :pswitch_1
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_6

    .line 13
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/G;

    .line 14
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 15
    iget p1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr p1, p0

    :goto_3
    if-ge p0, p1, :cond_4

    .line 16
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 17
    iget-wide v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->c(J)J

    move-result-wide v0

    invoke-virtual {v4, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    goto :goto_3

    :cond_4
    if-ne p0, p1, :cond_5

    return p0

    .line 18
    :cond_5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_6
    if-nez v1, :cond_4e

    .line 19
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/G;

    .line 20
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 21
    iget-wide v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-static {v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/i;->c(J)J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    :goto_4
    if-ge p0, v3, :cond_8

    .line 22
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p1

    .line 23
    iget v1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v1, :cond_7

    goto :goto_5

    .line 24
    :cond_7
    invoke-static {p2, p1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 25
    iget-wide v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-static {v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/i;->c(J)J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    goto :goto_4

    :cond_8
    :goto_5
    return p0

    :pswitch_2
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_b

    .line 26
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/x;

    .line 27
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 28
    iget p1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr p1, p0

    :goto_6
    if-ge p0, p1, :cond_9

    .line 29
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 30
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/i;->b(I)I

    move-result v0

    invoke-virtual {v4, v0}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    goto :goto_6

    :cond_9
    if-ne p0, p1, :cond_a

    return p0

    .line 31
    :cond_a
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_b
    if-nez v1, :cond_4e

    .line 32
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/x;

    .line 33
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 34
    iget p1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/i;->b(I)I

    move-result p1

    invoke-virtual {v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    :goto_7
    if-ge p0, v3, :cond_d

    .line 35
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p1

    .line 36
    iget v1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v1, :cond_c

    goto :goto_8

    .line 37
    :cond_c
    invoke-static {p2, p1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 38
    iget p1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/i;->b(I)I

    move-result p1

    invoke-virtual {v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    goto :goto_7

    :cond_d
    :goto_8
    return p0

    :pswitch_3
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_10

    .line 39
    move-object v0, v4

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/x;

    .line 40
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 41
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v3, v1

    :goto_9
    if-ge v1, v3, :cond_e

    .line 42
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 43
    iget v7, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-virtual {v0, v7}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    goto :goto_9

    :cond_e
    if-ne v1, v3, :cond_f

    goto :goto_a

    .line 44
    :cond_f
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_10
    if-nez v1, :cond_4e

    move-object v1, p2

    move v2, p3

    .line 45
    invoke-static/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->l(I[BIILcom/google/crypto/tink/shaded/protobuf/y$d;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 46
    :goto_a
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    iget-object v0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 47
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/m0;->f:Lcom/google/crypto/tink/shaded/protobuf/m0;

    if-ne v0, v2, :cond_11

    const/4 v0, 0x0

    .line 48
    :cond_11
    invoke-virtual {p0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    move-result-object v2

    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    move/from16 v3, p6

    .line 49
    invoke-static {v3, v4, v2, v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/g0;->w(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y$c;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/m0;

    if-eqz p0, :cond_12

    .line 50
    iput-object p0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/m0;

    :cond_12
    return v1

    :pswitch_4
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_4e

    .line 51
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 52
    iget v1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-ltz v1, :cond_1a

    .line 53
    array-length v2, p2

    sub-int/2addr v2, p0

    if-gt v1, v2, :cond_19

    if-nez v1, :cond_13

    .line 54
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/h;->b:Lcom/google/crypto/tink/shaded/protobuf/h$f;

    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_c

    .line 55
    :cond_13
    invoke-static {p2, p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    move-result-object v2

    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_b
    add-int/2addr p0, v1

    :goto_c
    if-ge p0, v3, :cond_18

    .line 56
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 57
    iget v2, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v2, :cond_14

    goto :goto_d

    .line 58
    :cond_14
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 59
    iget v1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-ltz v1, :cond_17

    .line 60
    array-length v2, p2

    sub-int/2addr v2, p0

    if-gt v1, v2, :cond_16

    if-nez v1, :cond_15

    .line 61
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/h;->b:Lcom/google/crypto/tink/shaded/protobuf/h$f;

    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_c

    .line 62
    :cond_15
    invoke-static {p2, p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/h;->f([BII)Lcom/google/crypto/tink/shaded/protobuf/h$f;

    move-result-object v2

    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_b

    .line 63
    :cond_16
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    .line 64
    :cond_17
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->d()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_18
    :goto_d
    return p0

    .line 65
    :cond_19
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    .line 66
    :cond_1a
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->d()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :pswitch_5
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_4e

    .line 67
    invoke-virtual {p0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object p0

    move-object/from16 p6, p0

    move-object/from16 p8, p2

    move/from16 p9, p3

    move/from16 p7, v0

    move/from16 p10, v3

    move-object/from16 p11, v4

    move-object/from16 p12, v5

    .line 68
    invoke-static/range {p6 .. p12}, Lcom/google/crypto/tink/shaded/protobuf/e;->f(Lcom/google/crypto/tink/shaded/protobuf/f0;I[BIILcom/google/crypto/tink/shaded/protobuf/y$d;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    return p0

    :pswitch_6
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_4e

    const-wide/32 v1, 0x20000000

    and-long v1, p9, v1

    cmp-long v1, v1, v9

    .line 69
    const-string v2, ""

    if-nez v1, :cond_21

    .line 70
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 71
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-ltz v3, :cond_20

    if-nez v3, :cond_1b

    .line 72
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_f

    .line 73
    :cond_1b
    new-instance v6, Ljava/lang/String;

    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    invoke-direct {v6, p2, v1, v3, v7}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 74
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_e
    add-int/2addr v1, v3

    :goto_f
    if-ge v1, p0, :cond_1f

    .line 75
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 76
    iget v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v6, :cond_1c

    goto :goto_10

    .line 77
    :cond_1c
    invoke-static {p2, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 78
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-ltz v3, :cond_1e

    if-nez v3, :cond_1d

    .line 79
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_f

    .line 80
    :cond_1d
    new-instance v6, Ljava/lang/String;

    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    invoke-direct {v6, p2, v1, v3, v7}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 81
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_e

    .line 82
    :cond_1e
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->d()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_1f
    :goto_10
    return v1

    .line 83
    :cond_20
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->d()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    .line 84
    :cond_21
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 85
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-ltz v3, :cond_29

    if-nez v3, :cond_22

    .line 86
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_22
    add-int v6, v1, v3

    .line 87
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/q0;->a:Lcom/google/crypto/tink/shaded/protobuf/q0$b;

    invoke-virtual {v7, p2, v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/q0$b;->c([BII)Z

    move-result v7

    if-eqz v7, :cond_28

    .line 88
    new-instance v7, Ljava/lang/String;

    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    invoke-direct {v7, p2, v1, v3, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 89
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_11
    move v1, v6

    :goto_12
    if-ge v1, p0, :cond_27

    .line 90
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v3

    .line 91
    iget v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v6, :cond_23

    goto :goto_13

    .line 92
    :cond_23
    invoke-static {p2, v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 93
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-ltz v3, :cond_26

    if-nez v3, :cond_24

    .line 94
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_24
    add-int v6, v1, v3

    .line 95
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/q0;->a:Lcom/google/crypto/tink/shaded/protobuf/q0$b;

    invoke-virtual {v7, p2, v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/q0$b;->c([BII)Z

    move-result v7

    if-eqz v7, :cond_25

    .line 96
    new-instance v7, Ljava/lang/String;

    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    invoke-direct {v7, p2, v1, v3, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 97
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_11

    .line 98
    :cond_25
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->a()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    .line 99
    :cond_26
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->d()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_27
    :goto_13
    return v1

    .line 100
    :cond_28
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->a()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    .line 101
    :cond_29
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->d()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :pswitch_7
    move p0, p4

    move-object/from16 v5, p14

    const/4 v3, 0x0

    if-ne v1, v8, :cond_2d

    .line 102
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/f;

    .line 103
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 104
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_14
    if-ge p0, v0, :cond_2b

    .line 105
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 106
    iget-wide v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    cmp-long v1, v6, v9

    if-eqz v1, :cond_2a

    move v1, v2

    goto :goto_15

    :cond_2a
    move v1, v3

    :goto_15
    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/f;->e(Z)V

    goto :goto_14

    :cond_2b
    if-ne p0, v0, :cond_2c

    return p0

    .line 107
    :cond_2c
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_2d
    if-nez v1, :cond_4e

    .line 108
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/f;

    .line 109
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 110
    iget-wide v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    cmp-long v6, v6, v9

    if-eqz v6, :cond_2e

    move v6, v2

    goto :goto_16

    :cond_2e
    move v6, v3

    :goto_16
    invoke-virtual {v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/f;->e(Z)V

    :goto_17
    if-ge v1, p0, :cond_31

    .line 111
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v6

    .line 112
    iget v7, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v7, :cond_2f

    goto :goto_19

    .line 113
    :cond_2f
    invoke-static {p2, v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 114
    iget-wide v6, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    cmp-long v6, v6, v9

    if-eqz v6, :cond_30

    move v6, v2

    goto :goto_18

    :cond_30
    move v6, v3

    :goto_18
    invoke-virtual {v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/f;->e(Z)V

    goto :goto_17

    :cond_31
    :goto_19
    return v1

    :pswitch_8
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_34

    .line 115
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/x;

    .line 116
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 117
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_1a
    if-ge p0, v0, :cond_32

    .line 118
    invoke-static {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    add-int/lit8 p0, p0, 0x4

    goto :goto_1a

    :cond_32
    if-ne p0, v0, :cond_33

    return p0

    .line 119
    :cond_33
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_34
    if-ne v1, v3, :cond_4e

    .line 120
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/x;

    .line 121
    invoke-static {p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    add-int/lit8 v1, p3, 0x4

    :goto_1b
    if-ge v1, p0, :cond_36

    .line 122
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    .line 123
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v3, :cond_35

    goto :goto_1c

    .line 124
    :cond_35
    invoke-static {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    add-int/lit8 v1, v2, 0x4

    goto :goto_1b

    :cond_36
    :goto_1c
    return v1

    :pswitch_9
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_39

    .line 125
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/G;

    .line 126
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 127
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_1d
    if-ge p0, v0, :cond_37

    .line 128
    invoke-static {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v1

    invoke-virtual {v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    add-int/lit8 p0, p0, 0x8

    goto :goto_1d

    :cond_37
    if-ne p0, v0, :cond_38

    return p0

    .line 129
    :cond_38
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_39
    if-ne v1, v2, :cond_4e

    .line 130
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/G;

    .line 131
    invoke-static {p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v1

    invoke-virtual {v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    add-int/lit8 v1, p3, 0x8

    :goto_1e
    if-ge v1, p0, :cond_3b

    .line 132
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    .line 133
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v3, :cond_3a

    goto :goto_1f

    .line 134
    :cond_3a
    invoke-static {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    add-int/lit8 v1, v2, 0x8

    goto :goto_1e

    :cond_3b
    :goto_1f
    return v1

    :pswitch_a
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_3e

    .line 135
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/x;

    .line 136
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 137
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_20
    if-ge p0, v0, :cond_3c

    .line 138
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 139
    iget v1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/x;->e(I)V

    goto :goto_20

    :cond_3c
    if-ne p0, v0, :cond_3d

    return p0

    .line 140
    :cond_3d
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_3e
    if-nez v1, :cond_4e

    move/from16 p9, p0

    move-object/from16 p7, p2

    move/from16 p8, p3

    move/from16 p6, v0

    move-object/from16 p10, v4

    move-object/from16 p11, v5

    .line 141
    invoke-static/range {p6 .. p11}, Lcom/google/crypto/tink/shaded/protobuf/e;->l(I[BIILcom/google/crypto/tink/shaded/protobuf/y$d;Lcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    return p0

    :pswitch_b
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_41

    .line 142
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/G;

    .line 143
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 144
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_21
    if-ge p0, v0, :cond_3f

    .line 145
    invoke-static {p2, p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 146
    iget-wide v1, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-virtual {v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    goto :goto_21

    :cond_3f
    if-ne p0, v0, :cond_40

    return p0

    .line 147
    :cond_40
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_41
    if-nez v1, :cond_4e

    .line 148
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/G;

    .line 149
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 150
    iget-wide v2, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-virtual {v4, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    :goto_22
    if-ge v1, p0, :cond_43

    .line 151
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    .line 152
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v3, :cond_42

    goto :goto_23

    .line 153
    :cond_42
    invoke-static {p2, v2, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->m([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v1

    .line 154
    iget-wide v2, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->b:J

    invoke-virtual {v4, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/G;->e(J)V

    goto :goto_22

    :cond_43
    :goto_23
    return v1

    :pswitch_c
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_46

    .line 155
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 156
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 157
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_24
    if-ge p0, v0, :cond_44

    .line 158
    invoke-static {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    .line 159
    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->e(F)V

    add-int/lit8 p0, p0, 0x4

    goto :goto_24

    :cond_44
    if-ne p0, v0, :cond_45

    return p0

    .line 160
    :cond_45
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_46
    if-ne v1, v3, :cond_4e

    .line 161
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 162
    invoke-static {p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    .line 163
    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->e(F)V

    add-int/lit8 v1, p3, 0x4

    :goto_25
    if-ge v1, p0, :cond_48

    .line 164
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    .line 165
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v3, :cond_47

    goto :goto_26

    .line 166
    :cond_47
    invoke-static {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->b(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    .line 167
    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->e(F)V

    add-int/lit8 v1, v2, 0x4

    goto :goto_25

    :cond_48
    :goto_26
    return v1

    :pswitch_d
    move p0, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_4b

    .line 168
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/m;

    .line 169
    invoke-static {p2, p3, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result p0

    .line 170
    iget v0, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    add-int/2addr v0, p0

    :goto_27
    if-ge p0, v0, :cond_49

    .line 171
    invoke-static {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v1

    .line 172
    invoke-virtual {v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/m;->e(D)V

    add-int/lit8 p0, p0, 0x8

    goto :goto_27

    :cond_49
    if-ne p0, v0, :cond_4a

    return p0

    .line 173
    :cond_4a
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/z;->f()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    throw p0

    :cond_4b
    if-ne v1, v2, :cond_4e

    .line 174
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/m;

    .line 175
    invoke-static {p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v1

    .line 176
    invoke-virtual {v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/m;->e(D)V

    add-int/lit8 v1, p3, 0x8

    :goto_28
    if-ge v1, p0, :cond_4d

    .line 177
    invoke-static {p2, v1, v5}, Lcom/google/crypto/tink/shaded/protobuf/e;->k([BILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    move-result v2

    .line 178
    iget v3, v5, Lcom/google/crypto/tink/shaded/protobuf/e$a;->a:I

    if-eq v0, v3, :cond_4c

    goto :goto_29

    .line 179
    :cond_4c
    invoke-static {v2, p2}, Lcom/google/crypto/tink/shaded/protobuf/e;->c(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 180
    invoke-virtual {v4, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/m;->e(D)V

    add-int/lit8 v1, v2, 0x8

    goto :goto_28

    :cond_4d
    :goto_29
    return v1

    :cond_4e
    :goto_2a
    return p3

    nop

    :pswitch_data_0
    .packed-switch 0x12
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final J(Ljava/lang/Object;JLcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            "Lcom/google/crypto/tink/shaded/protobuf/f0<",
            "TE;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p4, p0, p5, p6}, Lcom/google/crypto/tink/shaded/protobuf/e0;->M(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final K(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            "Lcom/google/crypto/tink/shaded/protobuf/f0<",
            "TE;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p2, v0

    .line 5
    int-to-long v0, p2

    .line 6
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p3, p0, p4, p5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->K(Ljava/util/List;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final L(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    and-int p0, p2, v1

    .line 15
    .line 16
    int-to-long v0, p0

    .line 17
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->I()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {v0, v1, p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-boolean p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->g:Z

    .line 26
    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    and-int p0, p2, v1

    .line 30
    .line 31
    int-to-long v0, p0

    .line 32
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->z()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {v0, v1, p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    and-int p0, p2, v1

    .line 41
    .line 42
    int-to-long v0, p0

    .line 43
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->o()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {v0, v1, p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final M(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    and-int/2addr p2, v1

    .line 17
    int-to-long v0, p2

    .line 18
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p3, p0}, Lcom/google/crypto/tink/shaded/protobuf/e0;->n(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    and-int/2addr p2, v1

    .line 27
    int-to-long v0, p2

    .line 28
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p3, p0}, Lcom/google/crypto/tink/shaded/protobuf/e0;->B(Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final O(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    add-int/lit8 p1, p1, 0x2

    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 9
    .line 10
    aget p0, p0, p1

    .line 11
    .line 12
    ushr-int/lit8 p1, p0, 0x14

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    shl-int p1, v0, p1

    .line 16
    .line 17
    const v0, 0xfffff

    .line 18
    .line 19
    .line 20
    and-int/2addr p0, v0

    .line 21
    int-to-long v0, p0

    .line 22
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    or-int/2addr p0, p1

    .line 29
    invoke-static {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final P(IILjava/lang/Object;)V
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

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
    invoke-static {p1, v0, v1, p3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final Q(II)I
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    div-int/lit8 v0, v0, 0x3

    .line 5
    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    :goto_0
    if-gt p2, v0, :cond_2

    .line 9
    .line 10
    add-int v1, v0, p2

    .line 11
    .line 12
    ushr-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    mul-int/lit8 v2, v1, 0x3

    .line 15
    .line 16
    aget v3, p0, v2

    .line 17
    .line 18
    if-ne p1, v3, :cond_0

    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    if-ge p1, v3, :cond_1

    .line 22
    .line 23
    add-int/lit8 v1, v1, -0x1

    .line 24
    .line 25
    move v0, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    move p2, v1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 p0, -0x1

    .line 32
    return p0
.end method

.method public final S(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    return p0
.end method

.method public final T(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/t0;",
            ")V"
        }
    .end annotation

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
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-boolean v3, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 8
    .line 9
    iget-object v4, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-object v6, v3, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 18
    .line 19
    invoke-virtual {v6}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    if-nez v6, :cond_0

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/s;->f()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ljava/util/Map$Entry;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    :goto_0
    iget-object v6, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 38
    .line 39
    array-length v7, v6

    .line 40
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 41
    .line 42
    const/4 v10, -0x1

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v12, 0x0

    .line 45
    :goto_1
    if-ge v11, v7, :cond_7

    .line 46
    .line 47
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 48
    .line 49
    .line 50
    move-result v13

    .line 51
    aget v14, v6, v11

    .line 52
    .line 53
    invoke-static {v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 54
    .line 55
    .line 56
    move-result v15

    .line 57
    const/16 v16, 0x0

    .line 58
    .line 59
    iget-boolean v5, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 60
    .line 61
    const v17, 0xfffff

    .line 62
    .line 63
    .line 64
    if-nez v5, :cond_2

    .line 65
    .line 66
    const/16 v5, 0x11

    .line 67
    .line 68
    if-gt v15, v5, :cond_2

    .line 69
    .line 70
    add-int/lit8 v5, v11, 0x2

    .line 71
    .line 72
    aget v5, v6, v5

    .line 73
    .line 74
    const/16 v18, 0x1

    .line 75
    .line 76
    and-int v9, v5, v17

    .line 77
    .line 78
    move/from16 v20, v5

    .line 79
    .line 80
    move-object/from16 v19, v6

    .line 81
    .line 82
    if-eq v9, v10, :cond_1

    .line 83
    .line 84
    int-to-long v5, v9

    .line 85
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    move v10, v9

    .line 90
    :cond_1
    ushr-int/lit8 v5, v20, 0x14

    .line 91
    .line 92
    shl-int v5, v18, v5

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_2
    move-object/from16 v19, v6

    .line 96
    .line 97
    const/16 v18, 0x1

    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    :goto_2
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-virtual {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/p;->a(Ljava/util/Map$Entry;)V

    .line 103
    .line 104
    .line 105
    if-gez v14, :cond_3

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_3
    invoke-virtual {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/p;->j(Ljava/util/Map$Entry;)V

    .line 109
    .line 110
    .line 111
    throw v16

    .line 112
    :cond_4
    :goto_3
    and-int v6, v13, v17

    .line 113
    .line 114
    move v9, v5

    .line 115
    int-to-long v5, v6

    .line 116
    packed-switch v15, :pswitch_data_0

    .line 117
    .line 118
    .line 119
    :cond_5
    :goto_4
    const/4 v13, 0x0

    .line 120
    goto/16 :goto_5

    .line 121
    .line 122
    :pswitch_0
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    if-eqz v9, :cond_5

    .line 127
    .line 128
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    move-object v9, v2

    .line 137
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 138
    .line 139
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 140
    .line 141
    .line 142
    goto :goto_4

    .line 143
    :pswitch_1
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-eqz v9, :cond_5

    .line 148
    .line 149
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 150
    .line 151
    .line 152
    move-result-wide v5

    .line 153
    move-object v9, v2

    .line 154
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 155
    .line 156
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(IJ)V

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :pswitch_2
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    if-eqz v9, :cond_5

    .line 165
    .line 166
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    move-object v6, v2

    .line 171
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 172
    .line 173
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->o(II)V

    .line 174
    .line 175
    .line 176
    goto :goto_4

    .line 177
    :pswitch_3
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    if-eqz v9, :cond_5

    .line 182
    .line 183
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 184
    .line 185
    .line 186
    move-result-wide v5

    .line 187
    move-object v9, v2

    .line 188
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 189
    .line 190
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(IJ)V

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :pswitch_4
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    if-eqz v9, :cond_5

    .line 199
    .line 200
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    move-object v6, v2

    .line 205
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 206
    .line 207
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->m(II)V

    .line 208
    .line 209
    .line 210
    goto :goto_4

    .line 211
    :pswitch_5
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v9

    .line 215
    if-eqz v9, :cond_5

    .line 216
    .line 217
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    move-object v6, v2

    .line 222
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 223
    .line 224
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(II)V

    .line 225
    .line 226
    .line 227
    goto :goto_4

    .line 228
    :pswitch_6
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    if-eqz v9, :cond_5

    .line 233
    .line 234
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    move-object v6, v2

    .line 239
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 240
    .line 241
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(II)V

    .line 242
    .line 243
    .line 244
    goto :goto_4

    .line 245
    :pswitch_7
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v9

    .line 249
    if-eqz v9, :cond_5

    .line 250
    .line 251
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 256
    .line 257
    move-object v6, v2

    .line 258
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 259
    .line 260
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_4

    .line 264
    .line 265
    :pswitch_8
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    if-eqz v9, :cond_5

    .line 270
    .line 271
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 276
    .line 277
    .line 278
    move-result-object v6

    .line 279
    move-object v9, v2

    .line 280
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 281
    .line 282
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 283
    .line 284
    .line 285
    goto/16 :goto_4

    .line 286
    .line 287
    :pswitch_9
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v9

    .line 291
    if-eqz v9, :cond_5

    .line 292
    .line 293
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    invoke-static {v14, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 298
    .line 299
    .line 300
    goto/16 :goto_4

    .line 301
    .line 302
    :pswitch_a
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v9

    .line 306
    if-eqz v9, :cond_5

    .line 307
    .line 308
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 309
    .line 310
    invoke-virtual {v9, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    move-object v6, v2

    .line 321
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 322
    .line 323
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->a(IZ)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_4

    .line 327
    .line 328
    :pswitch_b
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v9

    .line 332
    if-eqz v9, :cond_5

    .line 333
    .line 334
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    move-object v6, v2

    .line 339
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 340
    .line 341
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->e(II)V

    .line 342
    .line 343
    .line 344
    goto/16 :goto_4

    .line 345
    .line 346
    :pswitch_c
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v9

    .line 350
    if-eqz v9, :cond_5

    .line 351
    .line 352
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 353
    .line 354
    .line 355
    move-result-wide v5

    .line 356
    move-object v9, v2

    .line 357
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 358
    .line 359
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(IJ)V

    .line 360
    .line 361
    .line 362
    goto/16 :goto_4

    .line 363
    .line 364
    :pswitch_d
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    if-eqz v9, :cond_5

    .line 369
    .line 370
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 371
    .line 372
    .line 373
    move-result v5

    .line 374
    move-object v6, v2

    .line 375
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 376
    .line 377
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->i(II)V

    .line 378
    .line 379
    .line 380
    goto/16 :goto_4

    .line 381
    .line 382
    :pswitch_e
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    if-eqz v9, :cond_5

    .line 387
    .line 388
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 389
    .line 390
    .line 391
    move-result-wide v5

    .line 392
    move-object v9, v2

    .line 393
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 394
    .line 395
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(IJ)V

    .line 396
    .line 397
    .line 398
    goto/16 :goto_4

    .line 399
    .line 400
    :pswitch_f
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    move-result v9

    .line 404
    if-eqz v9, :cond_5

    .line 405
    .line 406
    invoke-static {v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 407
    .line 408
    .line 409
    move-result-wide v5

    .line 410
    move-object v9, v2

    .line 411
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 412
    .line 413
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(IJ)V

    .line 414
    .line 415
    .line 416
    goto/16 :goto_4

    .line 417
    .line 418
    :pswitch_10
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v9

    .line 422
    if-eqz v9, :cond_5

    .line 423
    .line 424
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 425
    .line 426
    invoke-virtual {v9, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v5

    .line 430
    check-cast v5, Ljava/lang/Float;

    .line 431
    .line 432
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 433
    .line 434
    .line 435
    move-result v5

    .line 436
    move-object v6, v2

    .line 437
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 438
    .line 439
    invoke-virtual {v6, v5, v14}, Lcom/google/crypto/tink/shaded/protobuf/l;->g(FI)V

    .line 440
    .line 441
    .line 442
    goto/16 :goto_4

    .line 443
    .line 444
    :pswitch_11
    invoke-virtual {v0, v14, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 445
    .line 446
    .line 447
    move-result v9

    .line 448
    if-eqz v9, :cond_5

    .line 449
    .line 450
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 451
    .line 452
    invoke-virtual {v9, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    check-cast v5, Ljava/lang/Double;

    .line 457
    .line 458
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 459
    .line 460
    .line 461
    move-result-wide v5

    .line 462
    move-object v9, v2

    .line 463
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 464
    .line 465
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->c(ID)V

    .line 466
    .line 467
    .line 468
    goto/16 :goto_4

    .line 469
    .line 470
    :pswitch_12
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v5

    .line 474
    invoke-virtual {v0, v2, v14, v5, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Lcom/google/crypto/tink/shaded/protobuf/t0;ILjava/lang/Object;I)V

    .line 475
    .line 476
    .line 477
    goto/16 :goto_4

    .line 478
    .line 479
    :pswitch_13
    aget v9, v19, v11

    .line 480
    .line 481
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    check-cast v5, Ljava/util/List;

    .line 486
    .line 487
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    invoke-static {v9, v5, v2, v6}, Lcom/google/crypto/tink/shaded/protobuf/g0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 492
    .line 493
    .line 494
    goto/16 :goto_4

    .line 495
    .line 496
    :pswitch_14
    aget v9, v19, v11

    .line 497
    .line 498
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v5

    .line 502
    check-cast v5, Ljava/util/List;

    .line 503
    .line 504
    move/from16 v13, v18

    .line 505
    .line 506
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 507
    .line 508
    .line 509
    goto/16 :goto_4

    .line 510
    .line 511
    :pswitch_15
    move/from16 v13, v18

    .line 512
    .line 513
    aget v9, v19, v11

    .line 514
    .line 515
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v5

    .line 519
    check-cast v5, Ljava/util/List;

    .line 520
    .line 521
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 522
    .line 523
    .line 524
    goto/16 :goto_4

    .line 525
    .line 526
    :pswitch_16
    move/from16 v13, v18

    .line 527
    .line 528
    aget v9, v19, v11

    .line 529
    .line 530
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v5

    .line 534
    check-cast v5, Ljava/util/List;

    .line 535
    .line 536
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 537
    .line 538
    .line 539
    goto/16 :goto_4

    .line 540
    .line 541
    :pswitch_17
    move/from16 v13, v18

    .line 542
    .line 543
    aget v9, v19, v11

    .line 544
    .line 545
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v5

    .line 549
    check-cast v5, Ljava/util/List;

    .line 550
    .line 551
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 552
    .line 553
    .line 554
    goto/16 :goto_4

    .line 555
    .line 556
    :pswitch_18
    move/from16 v13, v18

    .line 557
    .line 558
    aget v9, v19, v11

    .line 559
    .line 560
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v5

    .line 564
    check-cast v5, Ljava/util/List;

    .line 565
    .line 566
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 567
    .line 568
    .line 569
    goto/16 :goto_4

    .line 570
    .line 571
    :pswitch_19
    move/from16 v13, v18

    .line 572
    .line 573
    aget v9, v19, v11

    .line 574
    .line 575
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v5

    .line 579
    check-cast v5, Ljava/util/List;

    .line 580
    .line 581
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 582
    .line 583
    .line 584
    goto/16 :goto_4

    .line 585
    .line 586
    :pswitch_1a
    move/from16 v13, v18

    .line 587
    .line 588
    aget v9, v19, v11

    .line 589
    .line 590
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v5

    .line 594
    check-cast v5, Ljava/util/List;

    .line 595
    .line 596
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->B(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 597
    .line 598
    .line 599
    goto/16 :goto_4

    .line 600
    .line 601
    :pswitch_1b
    move/from16 v13, v18

    .line 602
    .line 603
    aget v9, v19, v11

    .line 604
    .line 605
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v5

    .line 609
    check-cast v5, Ljava/util/List;

    .line 610
    .line 611
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 612
    .line 613
    .line 614
    goto/16 :goto_4

    .line 615
    .line 616
    :pswitch_1c
    move/from16 v13, v18

    .line 617
    .line 618
    aget v9, v19, v11

    .line 619
    .line 620
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v5

    .line 624
    check-cast v5, Ljava/util/List;

    .line 625
    .line 626
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 627
    .line 628
    .line 629
    goto/16 :goto_4

    .line 630
    .line 631
    :pswitch_1d
    move/from16 v13, v18

    .line 632
    .line 633
    aget v9, v19, v11

    .line 634
    .line 635
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v5

    .line 639
    check-cast v5, Ljava/util/List;

    .line 640
    .line 641
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 642
    .line 643
    .line 644
    goto/16 :goto_4

    .line 645
    .line 646
    :pswitch_1e
    move/from16 v13, v18

    .line 647
    .line 648
    aget v9, v19, v11

    .line 649
    .line 650
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v5

    .line 654
    check-cast v5, Ljava/util/List;

    .line 655
    .line 656
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 657
    .line 658
    .line 659
    goto/16 :goto_4

    .line 660
    .line 661
    :pswitch_1f
    move/from16 v13, v18

    .line 662
    .line 663
    aget v9, v19, v11

    .line 664
    .line 665
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v5

    .line 669
    check-cast v5, Ljava/util/List;

    .line 670
    .line 671
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 672
    .line 673
    .line 674
    goto/16 :goto_4

    .line 675
    .line 676
    :pswitch_20
    move/from16 v13, v18

    .line 677
    .line 678
    aget v9, v19, v11

    .line 679
    .line 680
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v5

    .line 684
    check-cast v5, Ljava/util/List;

    .line 685
    .line 686
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 687
    .line 688
    .line 689
    goto/16 :goto_4

    .line 690
    .line 691
    :pswitch_21
    move/from16 v13, v18

    .line 692
    .line 693
    aget v9, v19, v11

    .line 694
    .line 695
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object v5

    .line 699
    check-cast v5, Ljava/util/List;

    .line 700
    .line 701
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 702
    .line 703
    .line 704
    goto/16 :goto_4

    .line 705
    .line 706
    :pswitch_22
    aget v9, v19, v11

    .line 707
    .line 708
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v5

    .line 712
    check-cast v5, Ljava/util/List;

    .line 713
    .line 714
    const/4 v13, 0x0

    .line 715
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 716
    .line 717
    .line 718
    goto/16 :goto_5

    .line 719
    .line 720
    :pswitch_23
    const/4 v13, 0x0

    .line 721
    aget v9, v19, v11

    .line 722
    .line 723
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v5

    .line 727
    check-cast v5, Ljava/util/List;

    .line 728
    .line 729
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 730
    .line 731
    .line 732
    goto/16 :goto_5

    .line 733
    .line 734
    :pswitch_24
    const/4 v13, 0x0

    .line 735
    aget v9, v19, v11

    .line 736
    .line 737
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v5

    .line 741
    check-cast v5, Ljava/util/List;

    .line 742
    .line 743
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 744
    .line 745
    .line 746
    goto/16 :goto_5

    .line 747
    .line 748
    :pswitch_25
    const/4 v13, 0x0

    .line 749
    aget v9, v19, v11

    .line 750
    .line 751
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v5

    .line 755
    check-cast v5, Ljava/util/List;

    .line 756
    .line 757
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 758
    .line 759
    .line 760
    goto/16 :goto_5

    .line 761
    .line 762
    :pswitch_26
    const/4 v13, 0x0

    .line 763
    aget v9, v19, v11

    .line 764
    .line 765
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v5

    .line 769
    check-cast v5, Ljava/util/List;

    .line 770
    .line 771
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 772
    .line 773
    .line 774
    goto/16 :goto_5

    .line 775
    .line 776
    :pswitch_27
    const/4 v13, 0x0

    .line 777
    aget v9, v19, v11

    .line 778
    .line 779
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move-result-object v5

    .line 783
    check-cast v5, Ljava/util/List;

    .line 784
    .line 785
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 786
    .line 787
    .line 788
    goto/16 :goto_5

    .line 789
    .line 790
    :pswitch_28
    aget v9, v19, v11

    .line 791
    .line 792
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v5

    .line 796
    check-cast v5, Ljava/util/List;

    .line 797
    .line 798
    invoke-static {v9, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->C(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 799
    .line 800
    .line 801
    goto/16 :goto_4

    .line 802
    .line 803
    :pswitch_29
    aget v9, v19, v11

    .line 804
    .line 805
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v5

    .line 809
    check-cast v5, Ljava/util/List;

    .line 810
    .line 811
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 812
    .line 813
    .line 814
    move-result-object v6

    .line 815
    invoke-static {v9, v5, v2, v6}, Lcom/google/crypto/tink/shaded/protobuf/g0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 816
    .line 817
    .line 818
    goto/16 :goto_4

    .line 819
    .line 820
    :pswitch_2a
    aget v9, v19, v11

    .line 821
    .line 822
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v5

    .line 826
    check-cast v5, Ljava/util/List;

    .line 827
    .line 828
    invoke-static {v9, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 829
    .line 830
    .line 831
    goto/16 :goto_4

    .line 832
    .line 833
    :pswitch_2b
    aget v9, v19, v11

    .line 834
    .line 835
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 836
    .line 837
    .line 838
    move-result-object v5

    .line 839
    check-cast v5, Ljava/util/List;

    .line 840
    .line 841
    const/4 v13, 0x0

    .line 842
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->B(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 843
    .line 844
    .line 845
    goto/16 :goto_5

    .line 846
    .line 847
    :pswitch_2c
    const/4 v13, 0x0

    .line 848
    aget v9, v19, v11

    .line 849
    .line 850
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v5

    .line 854
    check-cast v5, Ljava/util/List;

    .line 855
    .line 856
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 857
    .line 858
    .line 859
    goto/16 :goto_5

    .line 860
    .line 861
    :pswitch_2d
    const/4 v13, 0x0

    .line 862
    aget v9, v19, v11

    .line 863
    .line 864
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v5

    .line 868
    check-cast v5, Ljava/util/List;

    .line 869
    .line 870
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 871
    .line 872
    .line 873
    goto/16 :goto_5

    .line 874
    .line 875
    :pswitch_2e
    const/4 v13, 0x0

    .line 876
    aget v9, v19, v11

    .line 877
    .line 878
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v5

    .line 882
    check-cast v5, Ljava/util/List;

    .line 883
    .line 884
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 885
    .line 886
    .line 887
    goto/16 :goto_5

    .line 888
    .line 889
    :pswitch_2f
    const/4 v13, 0x0

    .line 890
    aget v9, v19, v11

    .line 891
    .line 892
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v5

    .line 896
    check-cast v5, Ljava/util/List;

    .line 897
    .line 898
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 899
    .line 900
    .line 901
    goto/16 :goto_5

    .line 902
    .line 903
    :pswitch_30
    const/4 v13, 0x0

    .line 904
    aget v9, v19, v11

    .line 905
    .line 906
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v5

    .line 910
    check-cast v5, Ljava/util/List;

    .line 911
    .line 912
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 913
    .line 914
    .line 915
    goto/16 :goto_5

    .line 916
    .line 917
    :pswitch_31
    const/4 v13, 0x0

    .line 918
    aget v9, v19, v11

    .line 919
    .line 920
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    move-result-object v5

    .line 924
    check-cast v5, Ljava/util/List;

    .line 925
    .line 926
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 927
    .line 928
    .line 929
    goto/16 :goto_5

    .line 930
    .line 931
    :pswitch_32
    const/4 v13, 0x0

    .line 932
    aget v9, v19, v11

    .line 933
    .line 934
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v5

    .line 938
    check-cast v5, Ljava/util/List;

    .line 939
    .line 940
    invoke-static {v9, v5, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 941
    .line 942
    .line 943
    goto/16 :goto_5

    .line 944
    .line 945
    :pswitch_33
    const/4 v13, 0x0

    .line 946
    and-int/2addr v9, v12

    .line 947
    if-eqz v9, :cond_6

    .line 948
    .line 949
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v5

    .line 953
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 954
    .line 955
    .line 956
    move-result-object v6

    .line 957
    move-object v9, v2

    .line 958
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 959
    .line 960
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 961
    .line 962
    .line 963
    goto/16 :goto_5

    .line 964
    .line 965
    :pswitch_34
    const/4 v13, 0x0

    .line 966
    and-int/2addr v9, v12

    .line 967
    if-eqz v9, :cond_6

    .line 968
    .line 969
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 970
    .line 971
    .line 972
    move-result-wide v5

    .line 973
    move-object v9, v2

    .line 974
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 975
    .line 976
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(IJ)V

    .line 977
    .line 978
    .line 979
    goto/16 :goto_5

    .line 980
    .line 981
    :pswitch_35
    const/4 v13, 0x0

    .line 982
    and-int/2addr v9, v12

    .line 983
    if-eqz v9, :cond_6

    .line 984
    .line 985
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 986
    .line 987
    .line 988
    move-result v5

    .line 989
    move-object v6, v2

    .line 990
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 991
    .line 992
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->o(II)V

    .line 993
    .line 994
    .line 995
    goto/16 :goto_5

    .line 996
    .line 997
    :pswitch_36
    const/4 v13, 0x0

    .line 998
    and-int/2addr v9, v12

    .line 999
    if-eqz v9, :cond_6

    .line 1000
    .line 1001
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1002
    .line 1003
    .line 1004
    move-result-wide v5

    .line 1005
    move-object v9, v2

    .line 1006
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1007
    .line 1008
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(IJ)V

    .line 1009
    .line 1010
    .line 1011
    goto/16 :goto_5

    .line 1012
    .line 1013
    :pswitch_37
    const/4 v13, 0x0

    .line 1014
    and-int/2addr v9, v12

    .line 1015
    if-eqz v9, :cond_6

    .line 1016
    .line 1017
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1018
    .line 1019
    .line 1020
    move-result v5

    .line 1021
    move-object v6, v2

    .line 1022
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1023
    .line 1024
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->m(II)V

    .line 1025
    .line 1026
    .line 1027
    goto/16 :goto_5

    .line 1028
    .line 1029
    :pswitch_38
    const/4 v13, 0x0

    .line 1030
    and-int/2addr v9, v12

    .line 1031
    if-eqz v9, :cond_6

    .line 1032
    .line 1033
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1034
    .line 1035
    .line 1036
    move-result v5

    .line 1037
    move-object v6, v2

    .line 1038
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1039
    .line 1040
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(II)V

    .line 1041
    .line 1042
    .line 1043
    goto/16 :goto_5

    .line 1044
    .line 1045
    :pswitch_39
    const/4 v13, 0x0

    .line 1046
    and-int/2addr v9, v12

    .line 1047
    if-eqz v9, :cond_6

    .line 1048
    .line 1049
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1050
    .line 1051
    .line 1052
    move-result v5

    .line 1053
    move-object v6, v2

    .line 1054
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1055
    .line 1056
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(II)V

    .line 1057
    .line 1058
    .line 1059
    goto/16 :goto_5

    .line 1060
    .line 1061
    :pswitch_3a
    const/4 v13, 0x0

    .line 1062
    and-int/2addr v9, v12

    .line 1063
    if-eqz v9, :cond_6

    .line 1064
    .line 1065
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v5

    .line 1069
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1070
    .line 1071
    move-object v6, v2

    .line 1072
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1073
    .line 1074
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 1075
    .line 1076
    .line 1077
    goto/16 :goto_5

    .line 1078
    .line 1079
    :pswitch_3b
    const/4 v13, 0x0

    .line 1080
    and-int/2addr v9, v12

    .line 1081
    if-eqz v9, :cond_6

    .line 1082
    .line 1083
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v5

    .line 1087
    invoke-virtual {v0, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v6

    .line 1091
    move-object v9, v2

    .line 1092
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1093
    .line 1094
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 1095
    .line 1096
    .line 1097
    goto/16 :goto_5

    .line 1098
    .line 1099
    :pswitch_3c
    const/4 v13, 0x0

    .line 1100
    and-int/2addr v9, v12

    .line 1101
    if-eqz v9, :cond_6

    .line 1102
    .line 1103
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v5

    .line 1107
    invoke-static {v14, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 1108
    .line 1109
    .line 1110
    goto/16 :goto_5

    .line 1111
    .line 1112
    :pswitch_3d
    const/4 v13, 0x0

    .line 1113
    and-int/2addr v9, v12

    .line 1114
    if-eqz v9, :cond_6

    .line 1115
    .line 1116
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1117
    .line 1118
    invoke-virtual {v9, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v5

    .line 1122
    move-object v6, v2

    .line 1123
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1124
    .line 1125
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->a(IZ)V

    .line 1126
    .line 1127
    .line 1128
    goto/16 :goto_5

    .line 1129
    .line 1130
    :pswitch_3e
    const/4 v13, 0x0

    .line 1131
    and-int/2addr v9, v12

    .line 1132
    if-eqz v9, :cond_6

    .line 1133
    .line 1134
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1135
    .line 1136
    .line 1137
    move-result v5

    .line 1138
    move-object v6, v2

    .line 1139
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1140
    .line 1141
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->e(II)V

    .line 1142
    .line 1143
    .line 1144
    goto :goto_5

    .line 1145
    :pswitch_3f
    const/4 v13, 0x0

    .line 1146
    and-int/2addr v9, v12

    .line 1147
    if-eqz v9, :cond_6

    .line 1148
    .line 1149
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1150
    .line 1151
    .line 1152
    move-result-wide v5

    .line 1153
    move-object v9, v2

    .line 1154
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1155
    .line 1156
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(IJ)V

    .line 1157
    .line 1158
    .line 1159
    goto :goto_5

    .line 1160
    :pswitch_40
    const/4 v13, 0x0

    .line 1161
    and-int/2addr v9, v12

    .line 1162
    if-eqz v9, :cond_6

    .line 1163
    .line 1164
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1165
    .line 1166
    .line 1167
    move-result v5

    .line 1168
    move-object v6, v2

    .line 1169
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1170
    .line 1171
    invoke-virtual {v6, v14, v5}, Lcom/google/crypto/tink/shaded/protobuf/l;->i(II)V

    .line 1172
    .line 1173
    .line 1174
    goto :goto_5

    .line 1175
    :pswitch_41
    const/4 v13, 0x0

    .line 1176
    and-int/2addr v9, v12

    .line 1177
    if-eqz v9, :cond_6

    .line 1178
    .line 1179
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1180
    .line 1181
    .line 1182
    move-result-wide v5

    .line 1183
    move-object v9, v2

    .line 1184
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1185
    .line 1186
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(IJ)V

    .line 1187
    .line 1188
    .line 1189
    goto :goto_5

    .line 1190
    :pswitch_42
    const/4 v13, 0x0

    .line 1191
    and-int/2addr v9, v12

    .line 1192
    if-eqz v9, :cond_6

    .line 1193
    .line 1194
    invoke-virtual {v8, v1, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1195
    .line 1196
    .line 1197
    move-result-wide v5

    .line 1198
    move-object v9, v2

    .line 1199
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1200
    .line 1201
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(IJ)V

    .line 1202
    .line 1203
    .line 1204
    goto :goto_5

    .line 1205
    :pswitch_43
    const/4 v13, 0x0

    .line 1206
    and-int/2addr v9, v12

    .line 1207
    if-eqz v9, :cond_6

    .line 1208
    .line 1209
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1210
    .line 1211
    invoke-virtual {v9, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 1212
    .line 1213
    .line 1214
    move-result v5

    .line 1215
    move-object v6, v2

    .line 1216
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1217
    .line 1218
    invoke-virtual {v6, v5, v14}, Lcom/google/crypto/tink/shaded/protobuf/l;->g(FI)V

    .line 1219
    .line 1220
    .line 1221
    goto :goto_5

    .line 1222
    :pswitch_44
    const/4 v13, 0x0

    .line 1223
    and-int/2addr v9, v12

    .line 1224
    if-eqz v9, :cond_6

    .line 1225
    .line 1226
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1227
    .line 1228
    invoke-virtual {v9, v5, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 1229
    .line 1230
    .line 1231
    move-result-wide v5

    .line 1232
    move-object v9, v2

    .line 1233
    check-cast v9, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 1234
    .line 1235
    invoke-virtual {v9, v14, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->c(ID)V

    .line 1236
    .line 1237
    .line 1238
    :cond_6
    :goto_5
    add-int/lit8 v11, v11, 0x3

    .line 1239
    .line 1240
    move-object/from16 v6, v19

    .line 1241
    .line 1242
    goto/16 :goto_1

    .line 1243
    .line 1244
    :cond_7
    const/16 v16, 0x0

    .line 1245
    .line 1246
    if-nez v3, :cond_8

    .line 1247
    .line 1248
    iget-object v0, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 1249
    .line 1250
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v1

    .line 1254
    invoke-virtual {v0, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->r(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 1255
    .line 1256
    .line 1257
    return-void

    .line 1258
    :cond_8
    invoke-virtual {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/p;->j(Ljava/util/Map$Entry;)V

    .line 1259
    .line 1260
    .line 1261
    throw v16

    .line 1262
    nop

    .line 1263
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

.method public final U(Lcom/google/crypto/tink/shaded/protobuf/t0;ILjava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/t0;",
            "I",
            "Ljava/lang/Object;",
            "I)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0, p4}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 8
    .line 9
    invoke-interface {p0, p4}, Lcom/google/crypto/tink/shaded/protobuf/K;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/K;->d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/l;->a:Lcom/google/crypto/tink/shaded/protobuf/k$a;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/J;->entrySet()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-nez p3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/util/Map$Entry;

    .line 43
    .line 44
    const/4 p3, 0x2

    .line 45
    invoke-virtual {p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/k$a;->H1(II)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    throw p0

    .line 56
    :cond_1
    :goto_0
    return-void
.end method

.method public final a(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Lcom/google/crypto/tink/shaded/protobuf/e$a;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p5}, Lcom/google/crypto/tink/shaded/protobuf/T;->H(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$a;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v6, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move v5, p4

    .line 15
    move-object v7, p5

    .line 16
    invoke-virtual/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/e$a;)I

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    .line 2
    .line 3
    :goto_0
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->i:[I

    .line 4
    .line 5
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->k:I

    .line 6
    .line 7
    if-ge v0, v2, :cond_1

    .line 8
    .line 9
    aget v1, v1, v0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const v2, 0xfffff

    .line 16
    .line 17
    .line 18
    and-int/2addr v1, v2

    .line 19
    int-to-long v1, v1

    .line 20
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 21
    .line 22
    invoke-virtual {v3, v1, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object v4, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 30
    .line 31
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/K;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v1, v2, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    array-length v0, v1

    .line 42
    :goto_2
    if-ge v2, v0, :cond_2

    .line 43
    .line 44
    aget v3, v1, v2

    .line 45
    .line 46
    int-to-long v3, v3

    .line 47
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 48
    .line 49
    invoke-virtual {v5, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/F;->a(JLjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->j(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->f(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    iget v4, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    .line 6
    .line 7
    const/4 v5, 0x1

    .line 8
    if-ge v2, v4, :cond_f

    .line 9
    .line 10
    iget-object v4, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->i:[I

    .line 11
    .line 12
    aget v4, v4, v2

    .line 13
    .line 14
    iget-object v6, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 15
    .line 16
    aget v7, v6, v4

    .line 17
    .line 18
    invoke-virtual {p0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    const v9, 0xfffff

    .line 23
    .line 24
    .line 25
    iget-boolean v10, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 26
    .line 27
    if-nez v10, :cond_0

    .line 28
    .line 29
    add-int/lit8 v11, v4, 0x2

    .line 30
    .line 31
    aget v6, v6, v11

    .line 32
    .line 33
    and-int v11, v6, v9

    .line 34
    .line 35
    ushr-int/lit8 v6, v6, 0x14

    .line 36
    .line 37
    shl-int v6, v5, v6

    .line 38
    .line 39
    if-eq v11, v0, :cond_1

    .line 40
    .line 41
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 42
    .line 43
    int-to-long v12, v11

    .line 44
    invoke-virtual {v0, p1, v12, v13}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    move v0, v11

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    move v6, v1

    .line 51
    :cond_1
    :goto_1
    const/high16 v11, 0x10000000

    .line 52
    .line 53
    and-int/2addr v11, v8

    .line 54
    if-eqz v11, :cond_4

    .line 55
    .line 56
    if-eqz v10, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v11

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    and-int v11, v3, v6

    .line 64
    .line 65
    if-eqz v11, :cond_3

    .line 66
    .line 67
    move v11, v5

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move v11, v1

    .line 70
    :goto_2
    if-nez v11, :cond_4

    .line 71
    .line 72
    goto/16 :goto_5

    .line 73
    .line 74
    :cond_4
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    const/16 v12, 0x9

    .line 79
    .line 80
    if-eq v11, v12, :cond_b

    .line 81
    .line 82
    const/16 v12, 0x11

    .line 83
    .line 84
    if-eq v11, v12, :cond_b

    .line 85
    .line 86
    const/16 v5, 0x1b

    .line 87
    .line 88
    if-eq v11, v5, :cond_8

    .line 89
    .line 90
    const/16 v5, 0x3c

    .line 91
    .line 92
    if-eq v11, v5, :cond_7

    .line 93
    .line 94
    const/16 v5, 0x44

    .line 95
    .line 96
    if-eq v11, v5, :cond_7

    .line 97
    .line 98
    const/16 v5, 0x31

    .line 99
    .line 100
    if-eq v11, v5, :cond_8

    .line 101
    .line 102
    const/16 v5, 0x32

    .line 103
    .line 104
    if-eq v11, v5, :cond_5

    .line 105
    .line 106
    goto/16 :goto_6

    .line 107
    .line 108
    :cond_5
    and-int v5, v8, v9

    .line 109
    .line 110
    int-to-long v5, v5

    .line 111
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 112
    .line 113
    invoke-virtual {v7, v5, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    iget-object v6, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 118
    .line 119
    invoke-interface {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/K;->d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-eqz v5, :cond_6

    .line 128
    .line 129
    goto/16 :goto_6

    .line 130
    .line 131
    :cond_6
    invoke-virtual {p0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-interface {v6, p0}, Lcom/google/crypto/tink/shaded/protobuf/K;->b(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    const/4 p0, 0x0

    .line 139
    throw p0

    .line 140
    :cond_7
    invoke-virtual {p0, v7, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_e

    .line 145
    .line 146
    invoke-virtual {p0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    and-int v5, v8, v9

    .line 151
    .line 152
    int-to-long v5, v5

    .line 153
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 154
    .line 155
    invoke-virtual {v7, v5, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-interface {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    if-nez v4, :cond_e

    .line 164
    .line 165
    goto :goto_5

    .line 166
    :cond_8
    and-int v5, v8, v9

    .line 167
    .line 168
    int-to-long v5, v5

    .line 169
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 170
    .line 171
    invoke-virtual {v7, v5, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    check-cast v5, Ljava/util/List;

    .line 176
    .line 177
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    if-eqz v6, :cond_9

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_9
    invoke-virtual {p0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    move v6, v1

    .line 189
    :goto_3
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-ge v6, v7, :cond_e

    .line 194
    .line 195
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-interface {v4, v7}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    if-nez v7, :cond_a

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_b
    if-eqz v10, :cond_c

    .line 210
    .line 211
    invoke-virtual {p0, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    goto :goto_4

    .line 216
    :cond_c
    and-int/2addr v6, v3

    .line 217
    if-eqz v6, :cond_d

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_d
    move v5, v1

    .line 221
    :goto_4
    if-eqz v5, :cond_e

    .line 222
    .line 223
    invoke-virtual {p0, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    and-int v5, v8, v9

    .line 228
    .line 229
    int-to-long v5, v5

    .line 230
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 231
    .line 232
    invoke-virtual {v7, v5, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    invoke-interface {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    if-nez v4, :cond_e

    .line 241
    .line 242
    :goto_5
    return v1

    .line 243
    :cond_e
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 244
    .line 245
    goto/16 :goto_0

    .line 246
    .line 247
    :cond_f
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 248
    .line 249
    if-eqz v0, :cond_10

    .line 250
    .line 251
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 252
    .line 253
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/s;->d()Z

    .line 258
    .line 259
    .line 260
    :cond_10
    return v5
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/V;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->e:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/V;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v4, p2

    .line 11
    move-object v5, p3

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final f(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;)Z
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    const/4 v4, 0x1

    .line 7
    if-ge v3, v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    const v6, 0xfffff

    .line 14
    .line 15
    .line 16
    and-int v7, v5, v6

    .line 17
    .line 18
    int-to-long v7, v7

    .line 19
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    packed-switch v5, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :pswitch_0
    add-int/lit8 v5, v3, 0x2

    .line 29
    .line 30
    aget v5, v0, v5

    .line 31
    .line 32
    and-int/2addr v5, v6

    .line 33
    int-to-long v5, v5

    .line 34
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 35
    .line 36
    invoke-virtual {v9, v5, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    invoke-virtual {v9, v5, v6, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-ne v10, v5, :cond_0

    .line 45
    .line 46
    invoke-virtual {v9, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v9, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_0
    move v4, v2

    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :pswitch_1
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 66
    .line 67
    invoke-virtual {v4, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v4, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :pswitch_2
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 82
    .line 83
    invoke-virtual {v4, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v4, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :pswitch_3
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_0

    .line 102
    .line 103
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 104
    .line 105
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_0

    .line 118
    .line 119
    goto/16 :goto_1

    .line 120
    .line 121
    :pswitch_4
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_0

    .line 126
    .line 127
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 128
    .line 129
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 134
    .line 135
    .line 136
    move-result-wide v5

    .line 137
    cmp-long v5, v9, v5

    .line 138
    .line 139
    if-nez v5, :cond_0

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :pswitch_5
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_0

    .line 148
    .line 149
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 150
    .line 151
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-ne v6, v5, :cond_0

    .line 160
    .line 161
    goto/16 :goto_1

    .line 162
    .line 163
    :pswitch_6
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_0

    .line 168
    .line 169
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 170
    .line 171
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v9

    .line 175
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 176
    .line 177
    .line 178
    move-result-wide v5

    .line 179
    cmp-long v5, v9, v5

    .line 180
    .line 181
    if-nez v5, :cond_0

    .line 182
    .line 183
    goto/16 :goto_1

    .line 184
    .line 185
    :pswitch_7
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-eqz v5, :cond_0

    .line 190
    .line 191
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 192
    .line 193
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-ne v6, v5, :cond_0

    .line 202
    .line 203
    goto/16 :goto_1

    .line 204
    .line 205
    :pswitch_8
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    if-eqz v5, :cond_0

    .line 210
    .line 211
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 212
    .line 213
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-ne v6, v5, :cond_0

    .line 222
    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :pswitch_9
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_0

    .line 230
    .line 231
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 232
    .line 233
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-ne v6, v5, :cond_0

    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_a
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_0

    .line 250
    .line 251
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 252
    .line 253
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    if-eqz v5, :cond_0

    .line 266
    .line 267
    goto/16 :goto_1

    .line 268
    .line 269
    :pswitch_b
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    if-eqz v5, :cond_0

    .line 274
    .line 275
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 276
    .line 277
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-eqz v5, :cond_0

    .line 290
    .line 291
    goto/16 :goto_1

    .line 292
    .line 293
    :pswitch_c
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    if-eqz v5, :cond_0

    .line 298
    .line 299
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 300
    .line 301
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-eqz v5, :cond_0

    .line 314
    .line 315
    goto/16 :goto_1

    .line 316
    .line 317
    :pswitch_d
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    if-eqz v5, :cond_0

    .line 322
    .line 323
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 324
    .line 325
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v5

    .line 333
    if-ne v6, v5, :cond_0

    .line 334
    .line 335
    goto/16 :goto_1

    .line 336
    .line 337
    :pswitch_e
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_0

    .line 342
    .line 343
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 344
    .line 345
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-ne v6, v5, :cond_0

    .line 354
    .line 355
    goto/16 :goto_1

    .line 356
    .line 357
    :pswitch_f
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-eqz v5, :cond_0

    .line 362
    .line 363
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 364
    .line 365
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 366
    .line 367
    .line 368
    move-result-wide v9

    .line 369
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v5

    .line 373
    cmp-long v5, v9, v5

    .line 374
    .line 375
    if-nez v5, :cond_0

    .line 376
    .line 377
    goto/16 :goto_1

    .line 378
    .line 379
    :pswitch_10
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    if-eqz v5, :cond_0

    .line 384
    .line 385
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 386
    .line 387
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    if-ne v6, v5, :cond_0

    .line 396
    .line 397
    goto :goto_1

    .line 398
    :pswitch_11
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    if-eqz v5, :cond_0

    .line 403
    .line 404
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 405
    .line 406
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 407
    .line 408
    .line 409
    move-result-wide v9

    .line 410
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v5

    .line 414
    cmp-long v5, v9, v5

    .line 415
    .line 416
    if-nez v5, :cond_0

    .line 417
    .line 418
    goto :goto_1

    .line 419
    :pswitch_12
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    if-eqz v5, :cond_0

    .line 424
    .line 425
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 426
    .line 427
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 428
    .line 429
    .line 430
    move-result-wide v9

    .line 431
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 432
    .line 433
    .line 434
    move-result-wide v5

    .line 435
    cmp-long v5, v9, v5

    .line 436
    .line 437
    if-nez v5, :cond_0

    .line 438
    .line 439
    goto :goto_1

    .line 440
    :pswitch_13
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    if-eqz v5, :cond_0

    .line 445
    .line 446
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 447
    .line 448
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 449
    .line 450
    .line 451
    move-result v6

    .line 452
    invoke-static {v6}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 453
    .line 454
    .line 455
    move-result v6

    .line 456
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 457
    .line 458
    .line 459
    move-result v5

    .line 460
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    if-ne v6, v5, :cond_0

    .line 465
    .line 466
    goto :goto_1

    .line 467
    :pswitch_14
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_0

    .line 472
    .line 473
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 474
    .line 475
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 476
    .line 477
    .line 478
    move-result-wide v9

    .line 479
    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 480
    .line 481
    .line 482
    move-result-wide v9

    .line 483
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 484
    .line 485
    .line 486
    move-result-wide v5

    .line 487
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 488
    .line 489
    .line 490
    move-result-wide v5

    .line 491
    cmp-long v5, v9, v5

    .line 492
    .line 493
    if-nez v5, :cond_0

    .line 494
    .line 495
    :goto_1
    if-nez v4, :cond_1

    .line 496
    .line 497
    goto :goto_2

    .line 498
    :cond_1
    add-int/lit8 v3, v3, 0x3

    .line 499
    .line 500
    goto/16 :goto_0

    .line 501
    .line 502
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 503
    .line 504
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    invoke-virtual {v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/m0;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-nez v0, :cond_3

    .line 517
    .line 518
    :goto_2
    return v2

    .line 519
    :cond_3
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 520
    .line 521
    if-eqz v0, :cond_4

    .line 522
    .line 523
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 524
    .line 525
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 526
    .line 527
    .line 528
    move-result-object p1

    .line 529
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 530
    .line 531
    .line 532
    move-result-object p0

    .line 533
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/s;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result p0

    .line 537
    return p0

    .line 538
    :cond_4
    return v4

    .line 539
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

.method public final g(Lcom/google/crypto/tink/shaded/protobuf/w;)I
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    aget v5, v0, v2

    .line 13
    .line 14
    const v6, 0xfffff

    .line 15
    .line 16
    .line 17
    and-int/2addr v6, v4

    .line 18
    int-to-long v6, v6

    .line 19
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/16 v8, 0x4d5

    .line 24
    .line 25
    const/16 v9, 0x4cf

    .line 26
    .line 27
    const/16 v10, 0x25

    .line 28
    .line 29
    packed-switch v4, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :pswitch_0
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 41
    .line 42
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    mul-int/lit8 v3, v3, 0x35

    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    :goto_1
    add-int/2addr v4, v3

    .line 53
    move v3, v4

    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :pswitch_1
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    mul-int/lit8 v3, v3, 0x35

    .line 63
    .line 64
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    goto :goto_1

    .line 73
    :pswitch_2
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    mul-int/lit8 v3, v3, 0x35

    .line 80
    .line 81
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    goto :goto_1

    .line 86
    :pswitch_3
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_2

    .line 91
    .line 92
    mul-int/lit8 v3, v3, 0x35

    .line 93
    .line 94
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    goto :goto_1

    .line 103
    :pswitch_4
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_2

    .line 108
    .line 109
    mul-int/lit8 v3, v3, 0x35

    .line 110
    .line 111
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    goto :goto_1

    .line 116
    :pswitch_5
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_2

    .line 121
    .line 122
    mul-int/lit8 v3, v3, 0x35

    .line 123
    .line 124
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    goto :goto_1

    .line 129
    :pswitch_6
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_2

    .line 134
    .line 135
    mul-int/lit8 v3, v3, 0x35

    .line 136
    .line 137
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    goto :goto_1

    .line 142
    :pswitch_7
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-eqz v4, :cond_2

    .line 147
    .line 148
    mul-int/lit8 v3, v3, 0x35

    .line 149
    .line 150
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 151
    .line 152
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    goto :goto_1

    .line 161
    :pswitch_8
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-eqz v4, :cond_2

    .line 166
    .line 167
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 168
    .line 169
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    mul-int/lit8 v3, v3, 0x35

    .line 174
    .line 175
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    goto :goto_1

    .line 180
    :pswitch_9
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-eqz v4, :cond_2

    .line 185
    .line 186
    mul-int/lit8 v3, v3, 0x35

    .line 187
    .line 188
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 189
    .line 190
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    goto/16 :goto_1

    .line 201
    .line 202
    :pswitch_a
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-eqz v4, :cond_2

    .line 207
    .line 208
    mul-int/lit8 v3, v3, 0x35

    .line 209
    .line 210
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 211
    .line 212
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    check-cast v4, Ljava/lang/Boolean;

    .line 217
    .line 218
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    .line 223
    .line 224
    if-eqz v4, :cond_0

    .line 225
    .line 226
    :goto_2
    move v8, v9

    .line 227
    :cond_0
    add-int/2addr v8, v3

    .line 228
    move v3, v8

    .line 229
    goto/16 :goto_4

    .line 230
    .line 231
    :pswitch_b
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-eqz v4, :cond_2

    .line 236
    .line 237
    mul-int/lit8 v3, v3, 0x35

    .line 238
    .line 239
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_c
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    if-eqz v4, :cond_2

    .line 250
    .line 251
    mul-int/lit8 v3, v3, 0x35

    .line 252
    .line 253
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 254
    .line 255
    .line 256
    move-result-wide v4

    .line 257
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :pswitch_d
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v4

    .line 267
    if-eqz v4, :cond_2

    .line 268
    .line 269
    mul-int/lit8 v3, v3, 0x35

    .line 270
    .line 271
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :pswitch_e
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    if-eqz v4, :cond_2

    .line 282
    .line 283
    mul-int/lit8 v3, v3, 0x35

    .line 284
    .line 285
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v4

    .line 289
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :pswitch_f
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    if-eqz v4, :cond_2

    .line 300
    .line 301
    mul-int/lit8 v3, v3, 0x35

    .line 302
    .line 303
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 304
    .line 305
    .line 306
    move-result-wide v4

    .line 307
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 308
    .line 309
    .line 310
    move-result v4

    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :pswitch_10
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    if-eqz v4, :cond_2

    .line 318
    .line 319
    mul-int/lit8 v3, v3, 0x35

    .line 320
    .line 321
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 322
    .line 323
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    check-cast v4, Ljava/lang/Float;

    .line 328
    .line 329
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    goto/16 :goto_1

    .line 338
    .line 339
    :pswitch_11
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    if-eqz v4, :cond_2

    .line 344
    .line 345
    mul-int/lit8 v3, v3, 0x35

    .line 346
    .line 347
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 348
    .line 349
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    check-cast v4, Ljava/lang/Double;

    .line 354
    .line 355
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 356
    .line 357
    .line 358
    move-result-wide v4

    .line 359
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 360
    .line 361
    .line 362
    move-result-wide v4

    .line 363
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 364
    .line 365
    .line 366
    move-result v4

    .line 367
    goto/16 :goto_1

    .line 368
    .line 369
    :pswitch_12
    mul-int/lit8 v3, v3, 0x35

    .line 370
    .line 371
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 372
    .line 373
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    goto/16 :goto_1

    .line 382
    .line 383
    :pswitch_13
    mul-int/lit8 v3, v3, 0x35

    .line 384
    .line 385
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 386
    .line 387
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 392
    .line 393
    .line 394
    move-result v4

    .line 395
    goto/16 :goto_1

    .line 396
    .line 397
    :pswitch_14
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 398
    .line 399
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    if-eqz v4, :cond_1

    .line 404
    .line 405
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    :cond_1
    :goto_3
    mul-int/lit8 v3, v3, 0x35

    .line 410
    .line 411
    add-int/2addr v3, v10

    .line 412
    goto/16 :goto_4

    .line 413
    .line 414
    :pswitch_15
    mul-int/lit8 v3, v3, 0x35

    .line 415
    .line 416
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 417
    .line 418
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 419
    .line 420
    .line 421
    move-result-wide v4

    .line 422
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 423
    .line 424
    .line 425
    move-result v4

    .line 426
    goto/16 :goto_1

    .line 427
    .line 428
    :pswitch_16
    mul-int/lit8 v3, v3, 0x35

    .line 429
    .line 430
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 431
    .line 432
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 433
    .line 434
    .line 435
    move-result v4

    .line 436
    goto/16 :goto_1

    .line 437
    .line 438
    :pswitch_17
    mul-int/lit8 v3, v3, 0x35

    .line 439
    .line 440
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 441
    .line 442
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 443
    .line 444
    .line 445
    move-result-wide v4

    .line 446
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 447
    .line 448
    .line 449
    move-result v4

    .line 450
    goto/16 :goto_1

    .line 451
    .line 452
    :pswitch_18
    mul-int/lit8 v3, v3, 0x35

    .line 453
    .line 454
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 455
    .line 456
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    goto/16 :goto_1

    .line 461
    .line 462
    :pswitch_19
    mul-int/lit8 v3, v3, 0x35

    .line 463
    .line 464
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 465
    .line 466
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 467
    .line 468
    .line 469
    move-result v4

    .line 470
    goto/16 :goto_1

    .line 471
    .line 472
    :pswitch_1a
    mul-int/lit8 v3, v3, 0x35

    .line 473
    .line 474
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 475
    .line 476
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :pswitch_1b
    mul-int/lit8 v3, v3, 0x35

    .line 483
    .line 484
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 485
    .line 486
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    goto/16 :goto_1

    .line 495
    .line 496
    :pswitch_1c
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 497
    .line 498
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v4

    .line 502
    if-eqz v4, :cond_1

    .line 503
    .line 504
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 505
    .line 506
    .line 507
    move-result v10

    .line 508
    goto :goto_3

    .line 509
    :pswitch_1d
    mul-int/lit8 v3, v3, 0x35

    .line 510
    .line 511
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 512
    .line 513
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    check-cast v4, Ljava/lang/String;

    .line 518
    .line 519
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    goto/16 :goto_1

    .line 524
    .line 525
    :pswitch_1e
    mul-int/lit8 v3, v3, 0x35

    .line 526
    .line 527
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 528
    .line 529
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v4

    .line 533
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/y;->a:Ljava/nio/charset/Charset;

    .line 534
    .line 535
    if-eqz v4, :cond_0

    .line 536
    .line 537
    goto/16 :goto_2

    .line 538
    .line 539
    :pswitch_1f
    mul-int/lit8 v3, v3, 0x35

    .line 540
    .line 541
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 542
    .line 543
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 544
    .line 545
    .line 546
    move-result v4

    .line 547
    goto/16 :goto_1

    .line 548
    .line 549
    :pswitch_20
    mul-int/lit8 v3, v3, 0x35

    .line 550
    .line 551
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 552
    .line 553
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 554
    .line 555
    .line 556
    move-result-wide v4

    .line 557
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 558
    .line 559
    .line 560
    move-result v4

    .line 561
    goto/16 :goto_1

    .line 562
    .line 563
    :pswitch_21
    mul-int/lit8 v3, v3, 0x35

    .line 564
    .line 565
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 566
    .line 567
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 568
    .line 569
    .line 570
    move-result v4

    .line 571
    goto/16 :goto_1

    .line 572
    .line 573
    :pswitch_22
    mul-int/lit8 v3, v3, 0x35

    .line 574
    .line 575
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 576
    .line 577
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 578
    .line 579
    .line 580
    move-result-wide v4

    .line 581
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 582
    .line 583
    .line 584
    move-result v4

    .line 585
    goto/16 :goto_1

    .line 586
    .line 587
    :pswitch_23
    mul-int/lit8 v3, v3, 0x35

    .line 588
    .line 589
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 590
    .line 591
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 592
    .line 593
    .line 594
    move-result-wide v4

    .line 595
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 596
    .line 597
    .line 598
    move-result v4

    .line 599
    goto/16 :goto_1

    .line 600
    .line 601
    :pswitch_24
    mul-int/lit8 v3, v3, 0x35

    .line 602
    .line 603
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 604
    .line 605
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 606
    .line 607
    .line 608
    move-result v4

    .line 609
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 610
    .line 611
    .line 612
    move-result v4

    .line 613
    goto/16 :goto_1

    .line 614
    .line 615
    :pswitch_25
    mul-int/lit8 v3, v3, 0x35

    .line 616
    .line 617
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 618
    .line 619
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 620
    .line 621
    .line 622
    move-result-wide v4

    .line 623
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 624
    .line 625
    .line 626
    move-result-wide v4

    .line 627
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->b(J)I

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    goto/16 :goto_1

    .line 632
    .line 633
    :cond_2
    :goto_4
    add-int/lit8 v2, v2, 0x3

    .line 634
    .line 635
    goto/16 :goto_0

    .line 636
    .line 637
    :cond_3
    mul-int/lit8 v3, v3, 0x35

    .line 638
    .line 639
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 640
    .line 641
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 642
    .line 643
    .line 644
    move-result-object v0

    .line 645
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/m0;->hashCode()I

    .line 646
    .line 647
    .line 648
    move-result v0

    .line 649
    add-int/2addr v0, v3

    .line 650
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 651
    .line 652
    if-eqz v1, :cond_4

    .line 653
    .line 654
    mul-int/lit8 v0, v0, 0x35

    .line 655
    .line 656
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 657
    .line 658
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 659
    .line 660
    .line 661
    move-result-object p0

    .line 662
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 663
    .line 664
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/i0;->hashCode()I

    .line 665
    .line 666
    .line 667
    move-result p0

    .line 668
    add-int/2addr p0, v0

    .line 669
    return p0

    .line 670
    :cond_4
    return v0

    .line 671
    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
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

.method public final h(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/t0;",
            ")V"
        }
    .end annotation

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
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object v3, v2

    .line 8
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/t0$a;->ASCENDING:Lcom/google/crypto/tink/shaded/protobuf/t0$a;

    .line 14
    .line 15
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/t0$a;->DESCENDING:Lcom/google/crypto/tink/shaded/protobuf/t0$a;

    .line 16
    .line 17
    iget-object v6, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 18
    .line 19
    iget-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 20
    .line 21
    iget-boolean v8, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 22
    .line 23
    iget-object v9, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 24
    .line 25
    const/4 v10, 0x0

    .line 26
    const v11, 0xfffff

    .line 27
    .line 28
    .line 29
    const/4 v12, 0x1

    .line 30
    const/4 v13, 0x0

    .line 31
    if-ne v4, v5, :cond_9

    .line 32
    .line 33
    invoke-virtual {v9, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v9, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->r(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 38
    .line 39
    .line 40
    if-eqz v8, :cond_3

    .line 41
    .line 42
    invoke-virtual {v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    iget-object v5, v4, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_3

    .line 53
    .line 54
    iget-boolean v5, v4, Lcom/google/crypto/tink/shaded/protobuf/s;->c:Z

    .line 55
    .line 56
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 57
    .line 58
    if-eqz v5, :cond_1

    .line 59
    .line 60
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/B$b;

    .line 61
    .line 62
    iget-object v8, v4, Lcom/google/crypto/tink/shaded/protobuf/i0;->g:Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 63
    .line 64
    if-nez v8, :cond_0

    .line 65
    .line 66
    new-instance v8, Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 67
    .line 68
    invoke-direct {v8, v4}, Lcom/google/crypto/tink/shaded/protobuf/i0$b;-><init>(Lcom/google/crypto/tink/shaded/protobuf/i0;)V

    .line 69
    .line 70
    .line 71
    iput-object v8, v4, Lcom/google/crypto/tink/shaded/protobuf/i0;->g:Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 72
    .line 73
    :cond_0
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/i0;->g:Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 74
    .line 75
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/i0$b;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-direct {v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/B$b;-><init>(Ljava/util/Iterator;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    iget-object v5, v4, Lcom/google/crypto/tink/shaded/protobuf/i0;->g:Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 84
    .line 85
    if-nez v5, :cond_2

    .line 86
    .line 87
    new-instance v5, Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 88
    .line 89
    invoke-direct {v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/i0$b;-><init>(Lcom/google/crypto/tink/shaded/protobuf/i0;)V

    .line 90
    .line 91
    .line 92
    iput-object v5, v4, Lcom/google/crypto/tink/shaded/protobuf/i0;->g:Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 93
    .line 94
    :cond_2
    iget-object v4, v4, Lcom/google/crypto/tink/shaded/protobuf/i0;->g:Lcom/google/crypto/tink/shaded/protobuf/i0$b;

    .line 95
    .line 96
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/i0$b;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    check-cast v4, Ljava/util/Map$Entry;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move-object v4, v10

    .line 108
    :goto_1
    array-length v5, v6

    .line 109
    add-int/lit8 v5, v5, -0x3

    .line 110
    .line 111
    :goto_2
    if-ltz v5, :cond_7

    .line 112
    .line 113
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    aget v9, v6, v5

    .line 118
    .line 119
    if-eqz v4, :cond_5

    .line 120
    .line 121
    invoke-virtual {v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/p;->a(Ljava/util/Map$Entry;)V

    .line 122
    .line 123
    .line 124
    if-ltz v9, :cond_4

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    invoke-virtual {v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/p;->j(Ljava/util/Map$Entry;)V

    .line 128
    .line 129
    .line 130
    throw v10

    .line 131
    :cond_5
    :goto_3
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 132
    .line 133
    .line 134
    move-result v14

    .line 135
    packed-switch v14, :pswitch_data_0

    .line 136
    .line 137
    .line 138
    goto/16 :goto_4

    .line 139
    .line 140
    :pswitch_0
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v14

    .line 144
    if-eqz v14, :cond_6

    .line 145
    .line 146
    and-int/2addr v8, v11

    .line 147
    int-to-long v14, v8

    .line 148
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 149
    .line 150
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    invoke-virtual {v3, v9, v8, v14}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_4

    .line 162
    .line 163
    :pswitch_1
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_6

    .line 168
    .line 169
    and-int/2addr v8, v11

    .line 170
    int-to-long v14, v8

    .line 171
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v14

    .line 175
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(IJ)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_4

    .line 179
    .line 180
    :pswitch_2
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    if-eqz v14, :cond_6

    .line 185
    .line 186
    and-int/2addr v8, v11

    .line 187
    int-to-long v14, v8

    .line 188
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->o(II)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_4

    .line 196
    .line 197
    :pswitch_3
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v14

    .line 201
    if-eqz v14, :cond_6

    .line 202
    .line 203
    and-int/2addr v8, v11

    .line 204
    int-to-long v14, v8

    .line 205
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 206
    .line 207
    .line 208
    move-result-wide v14

    .line 209
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(IJ)V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_4

    .line 213
    .line 214
    :pswitch_4
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v14

    .line 218
    if-eqz v14, :cond_6

    .line 219
    .line 220
    and-int/2addr v8, v11

    .line 221
    int-to-long v14, v8

    .line 222
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 223
    .line 224
    .line 225
    move-result v8

    .line 226
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->m(II)V

    .line 227
    .line 228
    .line 229
    goto/16 :goto_4

    .line 230
    .line 231
    :pswitch_5
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v14

    .line 235
    if-eqz v14, :cond_6

    .line 236
    .line 237
    and-int/2addr v8, v11

    .line 238
    int-to-long v14, v8

    .line 239
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(II)V

    .line 244
    .line 245
    .line 246
    goto/16 :goto_4

    .line 247
    .line 248
    :pswitch_6
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v14

    .line 252
    if-eqz v14, :cond_6

    .line 253
    .line 254
    and-int/2addr v8, v11

    .line 255
    int-to-long v14, v8

    .line 256
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 257
    .line 258
    .line 259
    move-result v8

    .line 260
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(II)V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_4

    .line 264
    .line 265
    :pswitch_7
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v14

    .line 269
    if-eqz v14, :cond_6

    .line 270
    .line 271
    and-int/2addr v8, v11

    .line 272
    int-to-long v14, v8

    .line 273
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 274
    .line 275
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    check-cast v8, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 280
    .line 281
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 282
    .line 283
    .line 284
    goto/16 :goto_4

    .line 285
    .line 286
    :pswitch_8
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v14

    .line 290
    if-eqz v14, :cond_6

    .line 291
    .line 292
    and-int/2addr v8, v11

    .line 293
    int-to-long v14, v8

    .line 294
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 295
    .line 296
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v8

    .line 300
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 301
    .line 302
    .line 303
    move-result-object v14

    .line 304
    invoke-virtual {v3, v9, v8, v14}, Lcom/google/crypto/tink/shaded/protobuf/l;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_4

    .line 308
    .line 309
    :pswitch_9
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v14

    .line 313
    if-eqz v14, :cond_6

    .line 314
    .line 315
    and-int/2addr v8, v11

    .line 316
    int-to-long v14, v8

    .line 317
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 318
    .line 319
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    invoke-static {v9, v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_4

    .line 327
    .line 328
    :pswitch_a
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v14

    .line 332
    if-eqz v14, :cond_6

    .line 333
    .line 334
    and-int/2addr v8, v11

    .line 335
    int-to-long v14, v8

    .line 336
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 337
    .line 338
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v8

    .line 342
    check-cast v8, Ljava/lang/Boolean;

    .line 343
    .line 344
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 345
    .line 346
    .line 347
    move-result v8

    .line 348
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->a(IZ)V

    .line 349
    .line 350
    .line 351
    goto/16 :goto_4

    .line 352
    .line 353
    :pswitch_b
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v14

    .line 357
    if-eqz v14, :cond_6

    .line 358
    .line 359
    and-int/2addr v8, v11

    .line 360
    int-to-long v14, v8

    .line 361
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 362
    .line 363
    .line 364
    move-result v8

    .line 365
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->e(II)V

    .line 366
    .line 367
    .line 368
    goto/16 :goto_4

    .line 369
    .line 370
    :pswitch_c
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v14

    .line 374
    if-eqz v14, :cond_6

    .line 375
    .line 376
    and-int/2addr v8, v11

    .line 377
    int-to-long v14, v8

    .line 378
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 379
    .line 380
    .line 381
    move-result-wide v14

    .line 382
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(IJ)V

    .line 383
    .line 384
    .line 385
    goto/16 :goto_4

    .line 386
    .line 387
    :pswitch_d
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v14

    .line 391
    if-eqz v14, :cond_6

    .line 392
    .line 393
    and-int/2addr v8, v11

    .line 394
    int-to-long v14, v8

    .line 395
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 396
    .line 397
    .line 398
    move-result v8

    .line 399
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->i(II)V

    .line 400
    .line 401
    .line 402
    goto/16 :goto_4

    .line 403
    .line 404
    :pswitch_e
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v14

    .line 408
    if-eqz v14, :cond_6

    .line 409
    .line 410
    and-int/2addr v8, v11

    .line 411
    int-to-long v14, v8

    .line 412
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 413
    .line 414
    .line 415
    move-result-wide v14

    .line 416
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(IJ)V

    .line 417
    .line 418
    .line 419
    goto/16 :goto_4

    .line 420
    .line 421
    :pswitch_f
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v14

    .line 425
    if-eqz v14, :cond_6

    .line 426
    .line 427
    and-int/2addr v8, v11

    .line 428
    int-to-long v14, v8

    .line 429
    invoke-static {v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 430
    .line 431
    .line 432
    move-result-wide v14

    .line 433
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(IJ)V

    .line 434
    .line 435
    .line 436
    goto/16 :goto_4

    .line 437
    .line 438
    :pswitch_10
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v14

    .line 442
    if-eqz v14, :cond_6

    .line 443
    .line 444
    and-int/2addr v8, v11

    .line 445
    int-to-long v14, v8

    .line 446
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 447
    .line 448
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v8

    .line 452
    check-cast v8, Ljava/lang/Float;

    .line 453
    .line 454
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 455
    .line 456
    .line 457
    move-result v8

    .line 458
    invoke-virtual {v3, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->g(FI)V

    .line 459
    .line 460
    .line 461
    goto/16 :goto_4

    .line 462
    .line 463
    :pswitch_11
    invoke-virtual {v0, v9, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result v14

    .line 467
    if-eqz v14, :cond_6

    .line 468
    .line 469
    and-int/2addr v8, v11

    .line 470
    int-to-long v14, v8

    .line 471
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 472
    .line 473
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v8

    .line 477
    check-cast v8, Ljava/lang/Double;

    .line 478
    .line 479
    invoke-virtual {v8}, Ljava/lang/Double;->doubleValue()D

    .line 480
    .line 481
    .line 482
    move-result-wide v14

    .line 483
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->c(ID)V

    .line 484
    .line 485
    .line 486
    goto/16 :goto_4

    .line 487
    .line 488
    :pswitch_12
    and-int/2addr v8, v11

    .line 489
    int-to-long v14, v8

    .line 490
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 491
    .line 492
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v8

    .line 496
    invoke-virtual {v0, v2, v9, v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Lcom/google/crypto/tink/shaded/protobuf/t0;ILjava/lang/Object;I)V

    .line 497
    .line 498
    .line 499
    goto/16 :goto_4

    .line 500
    .line 501
    :pswitch_13
    aget v9, v6, v5

    .line 502
    .line 503
    and-int/2addr v8, v11

    .line 504
    int-to-long v14, v8

    .line 505
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 506
    .line 507
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v8

    .line 511
    check-cast v8, Ljava/util/List;

    .line 512
    .line 513
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 514
    .line 515
    .line 516
    move-result-object v14

    .line 517
    invoke-static {v9, v8, v2, v14}, Lcom/google/crypto/tink/shaded/protobuf/g0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 518
    .line 519
    .line 520
    goto/16 :goto_4

    .line 521
    .line 522
    :pswitch_14
    aget v9, v6, v5

    .line 523
    .line 524
    and-int/2addr v8, v11

    .line 525
    int-to-long v14, v8

    .line 526
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 527
    .line 528
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v8

    .line 532
    check-cast v8, Ljava/util/List;

    .line 533
    .line 534
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 535
    .line 536
    .line 537
    goto/16 :goto_4

    .line 538
    .line 539
    :pswitch_15
    aget v9, v6, v5

    .line 540
    .line 541
    and-int/2addr v8, v11

    .line 542
    int-to-long v14, v8

    .line 543
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 544
    .line 545
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    check-cast v8, Ljava/util/List;

    .line 550
    .line 551
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 552
    .line 553
    .line 554
    goto/16 :goto_4

    .line 555
    .line 556
    :pswitch_16
    aget v9, v6, v5

    .line 557
    .line 558
    and-int/2addr v8, v11

    .line 559
    int-to-long v14, v8

    .line 560
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 561
    .line 562
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v8

    .line 566
    check-cast v8, Ljava/util/List;

    .line 567
    .line 568
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 569
    .line 570
    .line 571
    goto/16 :goto_4

    .line 572
    .line 573
    :pswitch_17
    aget v9, v6, v5

    .line 574
    .line 575
    and-int/2addr v8, v11

    .line 576
    int-to-long v14, v8

    .line 577
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 578
    .line 579
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v8

    .line 583
    check-cast v8, Ljava/util/List;

    .line 584
    .line 585
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 586
    .line 587
    .line 588
    goto/16 :goto_4

    .line 589
    .line 590
    :pswitch_18
    aget v9, v6, v5

    .line 591
    .line 592
    and-int/2addr v8, v11

    .line 593
    int-to-long v14, v8

    .line 594
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 595
    .line 596
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v8

    .line 600
    check-cast v8, Ljava/util/List;

    .line 601
    .line 602
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 603
    .line 604
    .line 605
    goto/16 :goto_4

    .line 606
    .line 607
    :pswitch_19
    aget v9, v6, v5

    .line 608
    .line 609
    and-int/2addr v8, v11

    .line 610
    int-to-long v14, v8

    .line 611
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 612
    .line 613
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v8

    .line 617
    check-cast v8, Ljava/util/List;

    .line 618
    .line 619
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 620
    .line 621
    .line 622
    goto/16 :goto_4

    .line 623
    .line 624
    :pswitch_1a
    aget v9, v6, v5

    .line 625
    .line 626
    and-int/2addr v8, v11

    .line 627
    int-to-long v14, v8

    .line 628
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 629
    .line 630
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v8

    .line 634
    check-cast v8, Ljava/util/List;

    .line 635
    .line 636
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->B(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 637
    .line 638
    .line 639
    goto/16 :goto_4

    .line 640
    .line 641
    :pswitch_1b
    aget v9, v6, v5

    .line 642
    .line 643
    and-int/2addr v8, v11

    .line 644
    int-to-long v14, v8

    .line 645
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 646
    .line 647
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v8

    .line 651
    check-cast v8, Ljava/util/List;

    .line 652
    .line 653
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 654
    .line 655
    .line 656
    goto/16 :goto_4

    .line 657
    .line 658
    :pswitch_1c
    aget v9, v6, v5

    .line 659
    .line 660
    and-int/2addr v8, v11

    .line 661
    int-to-long v14, v8

    .line 662
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 663
    .line 664
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v8

    .line 668
    check-cast v8, Ljava/util/List;

    .line 669
    .line 670
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 671
    .line 672
    .line 673
    goto/16 :goto_4

    .line 674
    .line 675
    :pswitch_1d
    aget v9, v6, v5

    .line 676
    .line 677
    and-int/2addr v8, v11

    .line 678
    int-to-long v14, v8

    .line 679
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 680
    .line 681
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v8

    .line 685
    check-cast v8, Ljava/util/List;

    .line 686
    .line 687
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 688
    .line 689
    .line 690
    goto/16 :goto_4

    .line 691
    .line 692
    :pswitch_1e
    aget v9, v6, v5

    .line 693
    .line 694
    and-int/2addr v8, v11

    .line 695
    int-to-long v14, v8

    .line 696
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 697
    .line 698
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v8

    .line 702
    check-cast v8, Ljava/util/List;

    .line 703
    .line 704
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 705
    .line 706
    .line 707
    goto/16 :goto_4

    .line 708
    .line 709
    :pswitch_1f
    aget v9, v6, v5

    .line 710
    .line 711
    and-int/2addr v8, v11

    .line 712
    int-to-long v14, v8

    .line 713
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 714
    .line 715
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v8

    .line 719
    check-cast v8, Ljava/util/List;

    .line 720
    .line 721
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 722
    .line 723
    .line 724
    goto/16 :goto_4

    .line 725
    .line 726
    :pswitch_20
    aget v9, v6, v5

    .line 727
    .line 728
    and-int/2addr v8, v11

    .line 729
    int-to-long v14, v8

    .line 730
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 731
    .line 732
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v8

    .line 736
    check-cast v8, Ljava/util/List;

    .line 737
    .line 738
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 739
    .line 740
    .line 741
    goto/16 :goto_4

    .line 742
    .line 743
    :pswitch_21
    aget v9, v6, v5

    .line 744
    .line 745
    and-int/2addr v8, v11

    .line 746
    int-to-long v14, v8

    .line 747
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 748
    .line 749
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 750
    .line 751
    .line 752
    move-result-object v8

    .line 753
    check-cast v8, Ljava/util/List;

    .line 754
    .line 755
    invoke-static {v9, v8, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 756
    .line 757
    .line 758
    goto/16 :goto_4

    .line 759
    .line 760
    :pswitch_22
    aget v9, v6, v5

    .line 761
    .line 762
    and-int/2addr v8, v11

    .line 763
    int-to-long v14, v8

    .line 764
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 765
    .line 766
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v8

    .line 770
    check-cast v8, Ljava/util/List;

    .line 771
    .line 772
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 773
    .line 774
    .line 775
    goto/16 :goto_4

    .line 776
    .line 777
    :pswitch_23
    aget v9, v6, v5

    .line 778
    .line 779
    and-int/2addr v8, v11

    .line 780
    int-to-long v14, v8

    .line 781
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 782
    .line 783
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v8

    .line 787
    check-cast v8, Ljava/util/List;

    .line 788
    .line 789
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 790
    .line 791
    .line 792
    goto/16 :goto_4

    .line 793
    .line 794
    :pswitch_24
    aget v9, v6, v5

    .line 795
    .line 796
    and-int/2addr v8, v11

    .line 797
    int-to-long v14, v8

    .line 798
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 799
    .line 800
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v8

    .line 804
    check-cast v8, Ljava/util/List;

    .line 805
    .line 806
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 807
    .line 808
    .line 809
    goto/16 :goto_4

    .line 810
    .line 811
    :pswitch_25
    aget v9, v6, v5

    .line 812
    .line 813
    and-int/2addr v8, v11

    .line 814
    int-to-long v14, v8

    .line 815
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 816
    .line 817
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 818
    .line 819
    .line 820
    move-result-object v8

    .line 821
    check-cast v8, Ljava/util/List;

    .line 822
    .line 823
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 824
    .line 825
    .line 826
    goto/16 :goto_4

    .line 827
    .line 828
    :pswitch_26
    aget v9, v6, v5

    .line 829
    .line 830
    and-int/2addr v8, v11

    .line 831
    int-to-long v14, v8

    .line 832
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 833
    .line 834
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 835
    .line 836
    .line 837
    move-result-object v8

    .line 838
    check-cast v8, Ljava/util/List;

    .line 839
    .line 840
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 841
    .line 842
    .line 843
    goto/16 :goto_4

    .line 844
    .line 845
    :pswitch_27
    aget v9, v6, v5

    .line 846
    .line 847
    and-int/2addr v8, v11

    .line 848
    int-to-long v14, v8

    .line 849
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 850
    .line 851
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v8

    .line 855
    check-cast v8, Ljava/util/List;

    .line 856
    .line 857
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 858
    .line 859
    .line 860
    goto/16 :goto_4

    .line 861
    .line 862
    :pswitch_28
    aget v9, v6, v5

    .line 863
    .line 864
    and-int/2addr v8, v11

    .line 865
    int-to-long v14, v8

    .line 866
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 867
    .line 868
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v8

    .line 872
    check-cast v8, Ljava/util/List;

    .line 873
    .line 874
    invoke-static {v9, v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->C(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 875
    .line 876
    .line 877
    goto/16 :goto_4

    .line 878
    .line 879
    :pswitch_29
    aget v9, v6, v5

    .line 880
    .line 881
    and-int/2addr v8, v11

    .line 882
    int-to-long v14, v8

    .line 883
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 884
    .line 885
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v8

    .line 889
    check-cast v8, Ljava/util/List;

    .line 890
    .line 891
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 892
    .line 893
    .line 894
    move-result-object v14

    .line 895
    invoke-static {v9, v8, v2, v14}, Lcom/google/crypto/tink/shaded/protobuf/g0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 896
    .line 897
    .line 898
    goto/16 :goto_4

    .line 899
    .line 900
    :pswitch_2a
    aget v9, v6, v5

    .line 901
    .line 902
    and-int/2addr v8, v11

    .line 903
    int-to-long v14, v8

    .line 904
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 905
    .line 906
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v8

    .line 910
    check-cast v8, Ljava/util/List;

    .line 911
    .line 912
    invoke-static {v9, v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 913
    .line 914
    .line 915
    goto/16 :goto_4

    .line 916
    .line 917
    :pswitch_2b
    aget v9, v6, v5

    .line 918
    .line 919
    and-int/2addr v8, v11

    .line 920
    int-to-long v14, v8

    .line 921
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 922
    .line 923
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 924
    .line 925
    .line 926
    move-result-object v8

    .line 927
    check-cast v8, Ljava/util/List;

    .line 928
    .line 929
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->B(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 930
    .line 931
    .line 932
    goto/16 :goto_4

    .line 933
    .line 934
    :pswitch_2c
    aget v9, v6, v5

    .line 935
    .line 936
    and-int/2addr v8, v11

    .line 937
    int-to-long v14, v8

    .line 938
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 939
    .line 940
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v8

    .line 944
    check-cast v8, Ljava/util/List;

    .line 945
    .line 946
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 947
    .line 948
    .line 949
    goto/16 :goto_4

    .line 950
    .line 951
    :pswitch_2d
    aget v9, v6, v5

    .line 952
    .line 953
    and-int/2addr v8, v11

    .line 954
    int-to-long v14, v8

    .line 955
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 956
    .line 957
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 958
    .line 959
    .line 960
    move-result-object v8

    .line 961
    check-cast v8, Ljava/util/List;

    .line 962
    .line 963
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 964
    .line 965
    .line 966
    goto/16 :goto_4

    .line 967
    .line 968
    :pswitch_2e
    aget v9, v6, v5

    .line 969
    .line 970
    and-int/2addr v8, v11

    .line 971
    int-to-long v14, v8

    .line 972
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 973
    .line 974
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 975
    .line 976
    .line 977
    move-result-object v8

    .line 978
    check-cast v8, Ljava/util/List;

    .line 979
    .line 980
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 981
    .line 982
    .line 983
    goto/16 :goto_4

    .line 984
    .line 985
    :pswitch_2f
    aget v9, v6, v5

    .line 986
    .line 987
    and-int/2addr v8, v11

    .line 988
    int-to-long v14, v8

    .line 989
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 990
    .line 991
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 992
    .line 993
    .line 994
    move-result-object v8

    .line 995
    check-cast v8, Ljava/util/List;

    .line 996
    .line 997
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 998
    .line 999
    .line 1000
    goto/16 :goto_4

    .line 1001
    .line 1002
    :pswitch_30
    aget v9, v6, v5

    .line 1003
    .line 1004
    and-int/2addr v8, v11

    .line 1005
    int-to-long v14, v8

    .line 1006
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1007
    .line 1008
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v8

    .line 1012
    check-cast v8, Ljava/util/List;

    .line 1013
    .line 1014
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 1015
    .line 1016
    .line 1017
    goto/16 :goto_4

    .line 1018
    .line 1019
    :pswitch_31
    aget v9, v6, v5

    .line 1020
    .line 1021
    and-int/2addr v8, v11

    .line 1022
    int-to-long v14, v8

    .line 1023
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1024
    .line 1025
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v8

    .line 1029
    check-cast v8, Ljava/util/List;

    .line 1030
    .line 1031
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 1032
    .line 1033
    .line 1034
    goto/16 :goto_4

    .line 1035
    .line 1036
    :pswitch_32
    aget v9, v6, v5

    .line 1037
    .line 1038
    and-int/2addr v8, v11

    .line 1039
    int-to-long v14, v8

    .line 1040
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1041
    .line 1042
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v8

    .line 1046
    check-cast v8, Ljava/util/List;

    .line 1047
    .line 1048
    invoke-static {v9, v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 1049
    .line 1050
    .line 1051
    goto/16 :goto_4

    .line 1052
    .line 1053
    :pswitch_33
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1054
    .line 1055
    .line 1056
    move-result v14

    .line 1057
    if-eqz v14, :cond_6

    .line 1058
    .line 1059
    and-int/2addr v8, v11

    .line 1060
    int-to-long v14, v8

    .line 1061
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1062
    .line 1063
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v8

    .line 1067
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v14

    .line 1071
    invoke-virtual {v3, v9, v8, v14}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 1072
    .line 1073
    .line 1074
    goto/16 :goto_4

    .line 1075
    .line 1076
    :pswitch_34
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1077
    .line 1078
    .line 1079
    move-result v14

    .line 1080
    if-eqz v14, :cond_6

    .line 1081
    .line 1082
    and-int/2addr v8, v11

    .line 1083
    int-to-long v14, v8

    .line 1084
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1085
    .line 1086
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1087
    .line 1088
    .line 1089
    move-result-wide v14

    .line 1090
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(IJ)V

    .line 1091
    .line 1092
    .line 1093
    goto/16 :goto_4

    .line 1094
    .line 1095
    :pswitch_35
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1096
    .line 1097
    .line 1098
    move-result v14

    .line 1099
    if-eqz v14, :cond_6

    .line 1100
    .line 1101
    and-int/2addr v8, v11

    .line 1102
    int-to-long v14, v8

    .line 1103
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1104
    .line 1105
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1106
    .line 1107
    .line 1108
    move-result v8

    .line 1109
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->o(II)V

    .line 1110
    .line 1111
    .line 1112
    goto/16 :goto_4

    .line 1113
    .line 1114
    :pswitch_36
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1115
    .line 1116
    .line 1117
    move-result v14

    .line 1118
    if-eqz v14, :cond_6

    .line 1119
    .line 1120
    and-int/2addr v8, v11

    .line 1121
    int-to-long v14, v8

    .line 1122
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1123
    .line 1124
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1125
    .line 1126
    .line 1127
    move-result-wide v14

    .line 1128
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(IJ)V

    .line 1129
    .line 1130
    .line 1131
    goto/16 :goto_4

    .line 1132
    .line 1133
    :pswitch_37
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1134
    .line 1135
    .line 1136
    move-result v14

    .line 1137
    if-eqz v14, :cond_6

    .line 1138
    .line 1139
    and-int/2addr v8, v11

    .line 1140
    int-to-long v14, v8

    .line 1141
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1142
    .line 1143
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1144
    .line 1145
    .line 1146
    move-result v8

    .line 1147
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->m(II)V

    .line 1148
    .line 1149
    .line 1150
    goto/16 :goto_4

    .line 1151
    .line 1152
    :pswitch_38
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1153
    .line 1154
    .line 1155
    move-result v14

    .line 1156
    if-eqz v14, :cond_6

    .line 1157
    .line 1158
    and-int/2addr v8, v11

    .line 1159
    int-to-long v14, v8

    .line 1160
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1161
    .line 1162
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1163
    .line 1164
    .line 1165
    move-result v8

    .line 1166
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(II)V

    .line 1167
    .line 1168
    .line 1169
    goto/16 :goto_4

    .line 1170
    .line 1171
    :pswitch_39
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v14

    .line 1175
    if-eqz v14, :cond_6

    .line 1176
    .line 1177
    and-int/2addr v8, v11

    .line 1178
    int-to-long v14, v8

    .line 1179
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1180
    .line 1181
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1182
    .line 1183
    .line 1184
    move-result v8

    .line 1185
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(II)V

    .line 1186
    .line 1187
    .line 1188
    goto/16 :goto_4

    .line 1189
    .line 1190
    :pswitch_3a
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1191
    .line 1192
    .line 1193
    move-result v14

    .line 1194
    if-eqz v14, :cond_6

    .line 1195
    .line 1196
    and-int/2addr v8, v11

    .line 1197
    int-to-long v14, v8

    .line 1198
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1199
    .line 1200
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v8

    .line 1204
    check-cast v8, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1205
    .line 1206
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 1207
    .line 1208
    .line 1209
    goto/16 :goto_4

    .line 1210
    .line 1211
    :pswitch_3b
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1212
    .line 1213
    .line 1214
    move-result v14

    .line 1215
    if-eqz v14, :cond_6

    .line 1216
    .line 1217
    and-int/2addr v8, v11

    .line 1218
    int-to-long v14, v8

    .line 1219
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1220
    .line 1221
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v8

    .line 1225
    invoke-virtual {v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v14

    .line 1229
    invoke-virtual {v3, v9, v8, v14}, Lcom/google/crypto/tink/shaded/protobuf/l;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 1230
    .line 1231
    .line 1232
    goto/16 :goto_4

    .line 1233
    .line 1234
    :pswitch_3c
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1235
    .line 1236
    .line 1237
    move-result v14

    .line 1238
    if-eqz v14, :cond_6

    .line 1239
    .line 1240
    and-int/2addr v8, v11

    .line 1241
    int-to-long v14, v8

    .line 1242
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1243
    .line 1244
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v8

    .line 1248
    invoke-static {v9, v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 1249
    .line 1250
    .line 1251
    goto/16 :goto_4

    .line 1252
    .line 1253
    :pswitch_3d
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v14

    .line 1257
    if-eqz v14, :cond_6

    .line 1258
    .line 1259
    and-int/2addr v8, v11

    .line 1260
    int-to-long v14, v8

    .line 1261
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1262
    .line 1263
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 1264
    .line 1265
    .line 1266
    move-result v8

    .line 1267
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->a(IZ)V

    .line 1268
    .line 1269
    .line 1270
    goto/16 :goto_4

    .line 1271
    .line 1272
    :pswitch_3e
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1273
    .line 1274
    .line 1275
    move-result v14

    .line 1276
    if-eqz v14, :cond_6

    .line 1277
    .line 1278
    and-int/2addr v8, v11

    .line 1279
    int-to-long v14, v8

    .line 1280
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1281
    .line 1282
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1283
    .line 1284
    .line 1285
    move-result v8

    .line 1286
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->e(II)V

    .line 1287
    .line 1288
    .line 1289
    goto :goto_4

    .line 1290
    :pswitch_3f
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1291
    .line 1292
    .line 1293
    move-result v14

    .line 1294
    if-eqz v14, :cond_6

    .line 1295
    .line 1296
    and-int/2addr v8, v11

    .line 1297
    int-to-long v14, v8

    .line 1298
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1299
    .line 1300
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1301
    .line 1302
    .line 1303
    move-result-wide v14

    .line 1304
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(IJ)V

    .line 1305
    .line 1306
    .line 1307
    goto :goto_4

    .line 1308
    :pswitch_40
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1309
    .line 1310
    .line 1311
    move-result v14

    .line 1312
    if-eqz v14, :cond_6

    .line 1313
    .line 1314
    and-int/2addr v8, v11

    .line 1315
    int-to-long v14, v8

    .line 1316
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1317
    .line 1318
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1319
    .line 1320
    .line 1321
    move-result v8

    .line 1322
    invoke-virtual {v3, v9, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->i(II)V

    .line 1323
    .line 1324
    .line 1325
    goto :goto_4

    .line 1326
    :pswitch_41
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1327
    .line 1328
    .line 1329
    move-result v14

    .line 1330
    if-eqz v14, :cond_6

    .line 1331
    .line 1332
    and-int/2addr v8, v11

    .line 1333
    int-to-long v14, v8

    .line 1334
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1335
    .line 1336
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1337
    .line 1338
    .line 1339
    move-result-wide v14

    .line 1340
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(IJ)V

    .line 1341
    .line 1342
    .line 1343
    goto :goto_4

    .line 1344
    :pswitch_42
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1345
    .line 1346
    .line 1347
    move-result v14

    .line 1348
    if-eqz v14, :cond_6

    .line 1349
    .line 1350
    and-int/2addr v8, v11

    .line 1351
    int-to-long v14, v8

    .line 1352
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1353
    .line 1354
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1355
    .line 1356
    .line 1357
    move-result-wide v14

    .line 1358
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(IJ)V

    .line 1359
    .line 1360
    .line 1361
    goto :goto_4

    .line 1362
    :pswitch_43
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1363
    .line 1364
    .line 1365
    move-result v14

    .line 1366
    if-eqz v14, :cond_6

    .line 1367
    .line 1368
    and-int/2addr v8, v11

    .line 1369
    int-to-long v14, v8

    .line 1370
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1371
    .line 1372
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 1373
    .line 1374
    .line 1375
    move-result v8

    .line 1376
    invoke-virtual {v3, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->g(FI)V

    .line 1377
    .line 1378
    .line 1379
    goto :goto_4

    .line 1380
    :pswitch_44
    invoke-virtual {v0, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1381
    .line 1382
    .line 1383
    move-result v14

    .line 1384
    if-eqz v14, :cond_6

    .line 1385
    .line 1386
    and-int/2addr v8, v11

    .line 1387
    int-to-long v14, v8

    .line 1388
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1389
    .line 1390
    invoke-virtual {v8, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 1391
    .line 1392
    .line 1393
    move-result-wide v14

    .line 1394
    invoke-virtual {v3, v9, v14, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->c(ID)V

    .line 1395
    .line 1396
    .line 1397
    :cond_6
    :goto_4
    add-int/lit8 v5, v5, -0x3

    .line 1398
    .line 1399
    goto/16 :goto_2

    .line 1400
    .line 1401
    :cond_7
    if-nez v4, :cond_8

    .line 1402
    .line 1403
    return-void

    .line 1404
    :cond_8
    invoke-virtual {v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/p;->j(Ljava/util/Map$Entry;)V

    .line 1405
    .line 1406
    .line 1407
    throw v10

    .line 1408
    :cond_9
    iget-boolean v4, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 1409
    .line 1410
    if-eqz v4, :cond_11

    .line 1411
    .line 1412
    if-eqz v8, :cond_a

    .line 1413
    .line 1414
    invoke-virtual {v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v4

    .line 1418
    iget-object v5, v4, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 1419
    .line 1420
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 1421
    .line 1422
    .line 1423
    move-result v5

    .line 1424
    if-nez v5, :cond_a

    .line 1425
    .line 1426
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/s;->f()Ljava/util/Iterator;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v4

    .line 1430
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v4

    .line 1434
    check-cast v4, Ljava/util/Map$Entry;

    .line 1435
    .line 1436
    goto :goto_5

    .line 1437
    :cond_a
    move-object v4, v10

    .line 1438
    :goto_5
    array-length v5, v6

    .line 1439
    move v8, v13

    .line 1440
    :goto_6
    if-ge v8, v5, :cond_f

    .line 1441
    .line 1442
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 1443
    .line 1444
    .line 1445
    move-result v14

    .line 1446
    aget v15, v6, v8

    .line 1447
    .line 1448
    if-eqz v4, :cond_c

    .line 1449
    .line 1450
    invoke-virtual {v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/p;->a(Ljava/util/Map$Entry;)V

    .line 1451
    .line 1452
    .line 1453
    if-gez v15, :cond_b

    .line 1454
    .line 1455
    goto :goto_7

    .line 1456
    :cond_b
    invoke-virtual {v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/p;->j(Ljava/util/Map$Entry;)V

    .line 1457
    .line 1458
    .line 1459
    throw v10

    .line 1460
    :cond_c
    :goto_7
    invoke-static {v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 1461
    .line 1462
    .line 1463
    move-result v16

    .line 1464
    packed-switch v16, :pswitch_data_1

    .line 1465
    .line 1466
    .line 1467
    :cond_d
    move-object/from16 v16, v10

    .line 1468
    .line 1469
    move/from16 v17, v11

    .line 1470
    .line 1471
    goto/16 :goto_8

    .line 1472
    .line 1473
    :pswitch_45
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1474
    .line 1475
    .line 1476
    move-result v16

    .line 1477
    if-eqz v16, :cond_d

    .line 1478
    .line 1479
    and-int/2addr v14, v11

    .line 1480
    move-object/from16 v16, v10

    .line 1481
    .line 1482
    move/from16 v17, v11

    .line 1483
    .line 1484
    int-to-long v10, v14

    .line 1485
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1486
    .line 1487
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1488
    .line 1489
    .line 1490
    move-result-object v10

    .line 1491
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v11

    .line 1495
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 1496
    .line 1497
    .line 1498
    goto/16 :goto_8

    .line 1499
    .line 1500
    :pswitch_46
    move-object/from16 v16, v10

    .line 1501
    .line 1502
    move/from16 v17, v11

    .line 1503
    .line 1504
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1505
    .line 1506
    .line 1507
    move-result v10

    .line 1508
    if-eqz v10, :cond_e

    .line 1509
    .line 1510
    and-int v10, v14, v17

    .line 1511
    .line 1512
    int-to-long v10, v10

    .line 1513
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 1514
    .line 1515
    .line 1516
    move-result-wide v10

    .line 1517
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(IJ)V

    .line 1518
    .line 1519
    .line 1520
    goto/16 :goto_8

    .line 1521
    .line 1522
    :pswitch_47
    move-object/from16 v16, v10

    .line 1523
    .line 1524
    move/from16 v17, v11

    .line 1525
    .line 1526
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1527
    .line 1528
    .line 1529
    move-result v10

    .line 1530
    if-eqz v10, :cond_e

    .line 1531
    .line 1532
    and-int v10, v14, v17

    .line 1533
    .line 1534
    int-to-long v10, v10

    .line 1535
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 1536
    .line 1537
    .line 1538
    move-result v10

    .line 1539
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->o(II)V

    .line 1540
    .line 1541
    .line 1542
    goto/16 :goto_8

    .line 1543
    .line 1544
    :pswitch_48
    move-object/from16 v16, v10

    .line 1545
    .line 1546
    move/from16 v17, v11

    .line 1547
    .line 1548
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1549
    .line 1550
    .line 1551
    move-result v10

    .line 1552
    if-eqz v10, :cond_e

    .line 1553
    .line 1554
    and-int v10, v14, v17

    .line 1555
    .line 1556
    int-to-long v10, v10

    .line 1557
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 1558
    .line 1559
    .line 1560
    move-result-wide v10

    .line 1561
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(IJ)V

    .line 1562
    .line 1563
    .line 1564
    goto/16 :goto_8

    .line 1565
    .line 1566
    :pswitch_49
    move-object/from16 v16, v10

    .line 1567
    .line 1568
    move/from16 v17, v11

    .line 1569
    .line 1570
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1571
    .line 1572
    .line 1573
    move-result v10

    .line 1574
    if-eqz v10, :cond_e

    .line 1575
    .line 1576
    and-int v10, v14, v17

    .line 1577
    .line 1578
    int-to-long v10, v10

    .line 1579
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 1580
    .line 1581
    .line 1582
    move-result v10

    .line 1583
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->m(II)V

    .line 1584
    .line 1585
    .line 1586
    goto/16 :goto_8

    .line 1587
    .line 1588
    :pswitch_4a
    move-object/from16 v16, v10

    .line 1589
    .line 1590
    move/from16 v17, v11

    .line 1591
    .line 1592
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1593
    .line 1594
    .line 1595
    move-result v10

    .line 1596
    if-eqz v10, :cond_e

    .line 1597
    .line 1598
    and-int v10, v14, v17

    .line 1599
    .line 1600
    int-to-long v10, v10

    .line 1601
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 1602
    .line 1603
    .line 1604
    move-result v10

    .line 1605
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(II)V

    .line 1606
    .line 1607
    .line 1608
    goto/16 :goto_8

    .line 1609
    .line 1610
    :pswitch_4b
    move-object/from16 v16, v10

    .line 1611
    .line 1612
    move/from16 v17, v11

    .line 1613
    .line 1614
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1615
    .line 1616
    .line 1617
    move-result v10

    .line 1618
    if-eqz v10, :cond_e

    .line 1619
    .line 1620
    and-int v10, v14, v17

    .line 1621
    .line 1622
    int-to-long v10, v10

    .line 1623
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 1624
    .line 1625
    .line 1626
    move-result v10

    .line 1627
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(II)V

    .line 1628
    .line 1629
    .line 1630
    goto/16 :goto_8

    .line 1631
    .line 1632
    :pswitch_4c
    move-object/from16 v16, v10

    .line 1633
    .line 1634
    move/from16 v17, v11

    .line 1635
    .line 1636
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1637
    .line 1638
    .line 1639
    move-result v10

    .line 1640
    if-eqz v10, :cond_e

    .line 1641
    .line 1642
    and-int v10, v14, v17

    .line 1643
    .line 1644
    int-to-long v10, v10

    .line 1645
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1646
    .line 1647
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v10

    .line 1651
    check-cast v10, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1652
    .line 1653
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 1654
    .line 1655
    .line 1656
    goto/16 :goto_8

    .line 1657
    .line 1658
    :pswitch_4d
    move-object/from16 v16, v10

    .line 1659
    .line 1660
    move/from16 v17, v11

    .line 1661
    .line 1662
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1663
    .line 1664
    .line 1665
    move-result v10

    .line 1666
    if-eqz v10, :cond_e

    .line 1667
    .line 1668
    and-int v10, v14, v17

    .line 1669
    .line 1670
    int-to-long v10, v10

    .line 1671
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1672
    .line 1673
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1674
    .line 1675
    .line 1676
    move-result-object v10

    .line 1677
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1678
    .line 1679
    .line 1680
    move-result-object v11

    .line 1681
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 1682
    .line 1683
    .line 1684
    goto/16 :goto_8

    .line 1685
    .line 1686
    :pswitch_4e
    move-object/from16 v16, v10

    .line 1687
    .line 1688
    move/from16 v17, v11

    .line 1689
    .line 1690
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1691
    .line 1692
    .line 1693
    move-result v10

    .line 1694
    if-eqz v10, :cond_e

    .line 1695
    .line 1696
    and-int v10, v14, v17

    .line 1697
    .line 1698
    int-to-long v10, v10

    .line 1699
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1700
    .line 1701
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v10

    .line 1705
    invoke-static {v15, v10, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 1706
    .line 1707
    .line 1708
    goto/16 :goto_8

    .line 1709
    .line 1710
    :pswitch_4f
    move-object/from16 v16, v10

    .line 1711
    .line 1712
    move/from16 v17, v11

    .line 1713
    .line 1714
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1715
    .line 1716
    .line 1717
    move-result v10

    .line 1718
    if-eqz v10, :cond_e

    .line 1719
    .line 1720
    and-int v10, v14, v17

    .line 1721
    .line 1722
    int-to-long v10, v10

    .line 1723
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1724
    .line 1725
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1726
    .line 1727
    .line 1728
    move-result-object v10

    .line 1729
    check-cast v10, Ljava/lang/Boolean;

    .line 1730
    .line 1731
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1732
    .line 1733
    .line 1734
    move-result v10

    .line 1735
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->a(IZ)V

    .line 1736
    .line 1737
    .line 1738
    goto/16 :goto_8

    .line 1739
    .line 1740
    :pswitch_50
    move-object/from16 v16, v10

    .line 1741
    .line 1742
    move/from16 v17, v11

    .line 1743
    .line 1744
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1745
    .line 1746
    .line 1747
    move-result v10

    .line 1748
    if-eqz v10, :cond_e

    .line 1749
    .line 1750
    and-int v10, v14, v17

    .line 1751
    .line 1752
    int-to-long v10, v10

    .line 1753
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 1754
    .line 1755
    .line 1756
    move-result v10

    .line 1757
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->e(II)V

    .line 1758
    .line 1759
    .line 1760
    goto/16 :goto_8

    .line 1761
    .line 1762
    :pswitch_51
    move-object/from16 v16, v10

    .line 1763
    .line 1764
    move/from16 v17, v11

    .line 1765
    .line 1766
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1767
    .line 1768
    .line 1769
    move-result v10

    .line 1770
    if-eqz v10, :cond_e

    .line 1771
    .line 1772
    and-int v10, v14, v17

    .line 1773
    .line 1774
    int-to-long v10, v10

    .line 1775
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 1776
    .line 1777
    .line 1778
    move-result-wide v10

    .line 1779
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(IJ)V

    .line 1780
    .line 1781
    .line 1782
    goto/16 :goto_8

    .line 1783
    .line 1784
    :pswitch_52
    move-object/from16 v16, v10

    .line 1785
    .line 1786
    move/from16 v17, v11

    .line 1787
    .line 1788
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1789
    .line 1790
    .line 1791
    move-result v10

    .line 1792
    if-eqz v10, :cond_e

    .line 1793
    .line 1794
    and-int v10, v14, v17

    .line 1795
    .line 1796
    int-to-long v10, v10

    .line 1797
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 1798
    .line 1799
    .line 1800
    move-result v10

    .line 1801
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->i(II)V

    .line 1802
    .line 1803
    .line 1804
    goto/16 :goto_8

    .line 1805
    .line 1806
    :pswitch_53
    move-object/from16 v16, v10

    .line 1807
    .line 1808
    move/from16 v17, v11

    .line 1809
    .line 1810
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1811
    .line 1812
    .line 1813
    move-result v10

    .line 1814
    if-eqz v10, :cond_e

    .line 1815
    .line 1816
    and-int v10, v14, v17

    .line 1817
    .line 1818
    int-to-long v10, v10

    .line 1819
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 1820
    .line 1821
    .line 1822
    move-result-wide v10

    .line 1823
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(IJ)V

    .line 1824
    .line 1825
    .line 1826
    goto/16 :goto_8

    .line 1827
    .line 1828
    :pswitch_54
    move-object/from16 v16, v10

    .line 1829
    .line 1830
    move/from16 v17, v11

    .line 1831
    .line 1832
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1833
    .line 1834
    .line 1835
    move-result v10

    .line 1836
    if-eqz v10, :cond_e

    .line 1837
    .line 1838
    and-int v10, v14, v17

    .line 1839
    .line 1840
    int-to-long v10, v10

    .line 1841
    invoke-static {v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 1842
    .line 1843
    .line 1844
    move-result-wide v10

    .line 1845
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(IJ)V

    .line 1846
    .line 1847
    .line 1848
    goto/16 :goto_8

    .line 1849
    .line 1850
    :pswitch_55
    move-object/from16 v16, v10

    .line 1851
    .line 1852
    move/from16 v17, v11

    .line 1853
    .line 1854
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1855
    .line 1856
    .line 1857
    move-result v10

    .line 1858
    if-eqz v10, :cond_e

    .line 1859
    .line 1860
    and-int v10, v14, v17

    .line 1861
    .line 1862
    int-to-long v10, v10

    .line 1863
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1864
    .line 1865
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v10

    .line 1869
    check-cast v10, Ljava/lang/Float;

    .line 1870
    .line 1871
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 1872
    .line 1873
    .line 1874
    move-result v10

    .line 1875
    invoke-virtual {v3, v10, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->g(FI)V

    .line 1876
    .line 1877
    .line 1878
    goto/16 :goto_8

    .line 1879
    .line 1880
    :pswitch_56
    move-object/from16 v16, v10

    .line 1881
    .line 1882
    move/from16 v17, v11

    .line 1883
    .line 1884
    invoke-virtual {v0, v15, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 1885
    .line 1886
    .line 1887
    move-result v10

    .line 1888
    if-eqz v10, :cond_e

    .line 1889
    .line 1890
    and-int v10, v14, v17

    .line 1891
    .line 1892
    int-to-long v10, v10

    .line 1893
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1894
    .line 1895
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1896
    .line 1897
    .line 1898
    move-result-object v10

    .line 1899
    check-cast v10, Ljava/lang/Double;

    .line 1900
    .line 1901
    invoke-virtual {v10}, Ljava/lang/Double;->doubleValue()D

    .line 1902
    .line 1903
    .line 1904
    move-result-wide v10

    .line 1905
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->c(ID)V

    .line 1906
    .line 1907
    .line 1908
    goto/16 :goto_8

    .line 1909
    .line 1910
    :pswitch_57
    move-object/from16 v16, v10

    .line 1911
    .line 1912
    move/from16 v17, v11

    .line 1913
    .line 1914
    and-int v10, v14, v17

    .line 1915
    .line 1916
    int-to-long v10, v10

    .line 1917
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1918
    .line 1919
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1920
    .line 1921
    .line 1922
    move-result-object v10

    .line 1923
    invoke-virtual {v0, v2, v15, v10, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Lcom/google/crypto/tink/shaded/protobuf/t0;ILjava/lang/Object;I)V

    .line 1924
    .line 1925
    .line 1926
    goto/16 :goto_8

    .line 1927
    .line 1928
    :pswitch_58
    move-object/from16 v16, v10

    .line 1929
    .line 1930
    move/from16 v17, v11

    .line 1931
    .line 1932
    aget v10, v6, v8

    .line 1933
    .line 1934
    and-int v11, v14, v17

    .line 1935
    .line 1936
    int-to-long v14, v11

    .line 1937
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1938
    .line 1939
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1940
    .line 1941
    .line 1942
    move-result-object v11

    .line 1943
    check-cast v11, Ljava/util/List;

    .line 1944
    .line 1945
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1946
    .line 1947
    .line 1948
    move-result-object v14

    .line 1949
    invoke-static {v10, v11, v2, v14}, Lcom/google/crypto/tink/shaded/protobuf/g0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 1950
    .line 1951
    .line 1952
    goto/16 :goto_8

    .line 1953
    .line 1954
    :pswitch_59
    move-object/from16 v16, v10

    .line 1955
    .line 1956
    move/from16 v17, v11

    .line 1957
    .line 1958
    aget v10, v6, v8

    .line 1959
    .line 1960
    and-int v11, v14, v17

    .line 1961
    .line 1962
    int-to-long v14, v11

    .line 1963
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1964
    .line 1965
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1966
    .line 1967
    .line 1968
    move-result-object v11

    .line 1969
    check-cast v11, Ljava/util/List;

    .line 1970
    .line 1971
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 1972
    .line 1973
    .line 1974
    goto/16 :goto_8

    .line 1975
    .line 1976
    :pswitch_5a
    move-object/from16 v16, v10

    .line 1977
    .line 1978
    move/from16 v17, v11

    .line 1979
    .line 1980
    aget v10, v6, v8

    .line 1981
    .line 1982
    and-int v11, v14, v17

    .line 1983
    .line 1984
    int-to-long v14, v11

    .line 1985
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1986
    .line 1987
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v11

    .line 1991
    check-cast v11, Ljava/util/List;

    .line 1992
    .line 1993
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 1994
    .line 1995
    .line 1996
    goto/16 :goto_8

    .line 1997
    .line 1998
    :pswitch_5b
    move-object/from16 v16, v10

    .line 1999
    .line 2000
    move/from16 v17, v11

    .line 2001
    .line 2002
    aget v10, v6, v8

    .line 2003
    .line 2004
    and-int v11, v14, v17

    .line 2005
    .line 2006
    int-to-long v14, v11

    .line 2007
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2008
    .line 2009
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2010
    .line 2011
    .line 2012
    move-result-object v11

    .line 2013
    check-cast v11, Ljava/util/List;

    .line 2014
    .line 2015
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2016
    .line 2017
    .line 2018
    goto/16 :goto_8

    .line 2019
    .line 2020
    :pswitch_5c
    move-object/from16 v16, v10

    .line 2021
    .line 2022
    move/from16 v17, v11

    .line 2023
    .line 2024
    aget v10, v6, v8

    .line 2025
    .line 2026
    and-int v11, v14, v17

    .line 2027
    .line 2028
    int-to-long v14, v11

    .line 2029
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2030
    .line 2031
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2032
    .line 2033
    .line 2034
    move-result-object v11

    .line 2035
    check-cast v11, Ljava/util/List;

    .line 2036
    .line 2037
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2038
    .line 2039
    .line 2040
    goto/16 :goto_8

    .line 2041
    .line 2042
    :pswitch_5d
    move-object/from16 v16, v10

    .line 2043
    .line 2044
    move/from16 v17, v11

    .line 2045
    .line 2046
    aget v10, v6, v8

    .line 2047
    .line 2048
    and-int v11, v14, v17

    .line 2049
    .line 2050
    int-to-long v14, v11

    .line 2051
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2052
    .line 2053
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2054
    .line 2055
    .line 2056
    move-result-object v11

    .line 2057
    check-cast v11, Ljava/util/List;

    .line 2058
    .line 2059
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2060
    .line 2061
    .line 2062
    goto/16 :goto_8

    .line 2063
    .line 2064
    :pswitch_5e
    move-object/from16 v16, v10

    .line 2065
    .line 2066
    move/from16 v17, v11

    .line 2067
    .line 2068
    aget v10, v6, v8

    .line 2069
    .line 2070
    and-int v11, v14, v17

    .line 2071
    .line 2072
    int-to-long v14, v11

    .line 2073
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2074
    .line 2075
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2076
    .line 2077
    .line 2078
    move-result-object v11

    .line 2079
    check-cast v11, Ljava/util/List;

    .line 2080
    .line 2081
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2082
    .line 2083
    .line 2084
    goto/16 :goto_8

    .line 2085
    .line 2086
    :pswitch_5f
    move-object/from16 v16, v10

    .line 2087
    .line 2088
    move/from16 v17, v11

    .line 2089
    .line 2090
    aget v10, v6, v8

    .line 2091
    .line 2092
    and-int v11, v14, v17

    .line 2093
    .line 2094
    int-to-long v14, v11

    .line 2095
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2096
    .line 2097
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2098
    .line 2099
    .line 2100
    move-result-object v11

    .line 2101
    check-cast v11, Ljava/util/List;

    .line 2102
    .line 2103
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->B(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2104
    .line 2105
    .line 2106
    goto/16 :goto_8

    .line 2107
    .line 2108
    :pswitch_60
    move-object/from16 v16, v10

    .line 2109
    .line 2110
    move/from16 v17, v11

    .line 2111
    .line 2112
    aget v10, v6, v8

    .line 2113
    .line 2114
    and-int v11, v14, v17

    .line 2115
    .line 2116
    int-to-long v14, v11

    .line 2117
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2118
    .line 2119
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2120
    .line 2121
    .line 2122
    move-result-object v11

    .line 2123
    check-cast v11, Ljava/util/List;

    .line 2124
    .line 2125
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2126
    .line 2127
    .line 2128
    goto/16 :goto_8

    .line 2129
    .line 2130
    :pswitch_61
    move-object/from16 v16, v10

    .line 2131
    .line 2132
    move/from16 v17, v11

    .line 2133
    .line 2134
    aget v10, v6, v8

    .line 2135
    .line 2136
    and-int v11, v14, v17

    .line 2137
    .line 2138
    int-to-long v14, v11

    .line 2139
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2140
    .line 2141
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2142
    .line 2143
    .line 2144
    move-result-object v11

    .line 2145
    check-cast v11, Ljava/util/List;

    .line 2146
    .line 2147
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2148
    .line 2149
    .line 2150
    goto/16 :goto_8

    .line 2151
    .line 2152
    :pswitch_62
    move-object/from16 v16, v10

    .line 2153
    .line 2154
    move/from16 v17, v11

    .line 2155
    .line 2156
    aget v10, v6, v8

    .line 2157
    .line 2158
    and-int v11, v14, v17

    .line 2159
    .line 2160
    int-to-long v14, v11

    .line 2161
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2162
    .line 2163
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2164
    .line 2165
    .line 2166
    move-result-object v11

    .line 2167
    check-cast v11, Ljava/util/List;

    .line 2168
    .line 2169
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2170
    .line 2171
    .line 2172
    goto/16 :goto_8

    .line 2173
    .line 2174
    :pswitch_63
    move-object/from16 v16, v10

    .line 2175
    .line 2176
    move/from16 v17, v11

    .line 2177
    .line 2178
    aget v10, v6, v8

    .line 2179
    .line 2180
    and-int v11, v14, v17

    .line 2181
    .line 2182
    int-to-long v14, v11

    .line 2183
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2184
    .line 2185
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2186
    .line 2187
    .line 2188
    move-result-object v11

    .line 2189
    check-cast v11, Ljava/util/List;

    .line 2190
    .line 2191
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2192
    .line 2193
    .line 2194
    goto/16 :goto_8

    .line 2195
    .line 2196
    :pswitch_64
    move-object/from16 v16, v10

    .line 2197
    .line 2198
    move/from16 v17, v11

    .line 2199
    .line 2200
    aget v10, v6, v8

    .line 2201
    .line 2202
    and-int v11, v14, v17

    .line 2203
    .line 2204
    int-to-long v14, v11

    .line 2205
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2206
    .line 2207
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2208
    .line 2209
    .line 2210
    move-result-object v11

    .line 2211
    check-cast v11, Ljava/util/List;

    .line 2212
    .line 2213
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2214
    .line 2215
    .line 2216
    goto/16 :goto_8

    .line 2217
    .line 2218
    :pswitch_65
    move-object/from16 v16, v10

    .line 2219
    .line 2220
    move/from16 v17, v11

    .line 2221
    .line 2222
    aget v10, v6, v8

    .line 2223
    .line 2224
    and-int v11, v14, v17

    .line 2225
    .line 2226
    int-to-long v14, v11

    .line 2227
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2228
    .line 2229
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2230
    .line 2231
    .line 2232
    move-result-object v11

    .line 2233
    check-cast v11, Ljava/util/List;

    .line 2234
    .line 2235
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2236
    .line 2237
    .line 2238
    goto/16 :goto_8

    .line 2239
    .line 2240
    :pswitch_66
    move-object/from16 v16, v10

    .line 2241
    .line 2242
    move/from16 v17, v11

    .line 2243
    .line 2244
    aget v10, v6, v8

    .line 2245
    .line 2246
    and-int v11, v14, v17

    .line 2247
    .line 2248
    int-to-long v14, v11

    .line 2249
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2250
    .line 2251
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2252
    .line 2253
    .line 2254
    move-result-object v11

    .line 2255
    check-cast v11, Ljava/util/List;

    .line 2256
    .line 2257
    invoke-static {v10, v11, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/g0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2258
    .line 2259
    .line 2260
    goto/16 :goto_8

    .line 2261
    .line 2262
    :pswitch_67
    move-object/from16 v16, v10

    .line 2263
    .line 2264
    move/from16 v17, v11

    .line 2265
    .line 2266
    aget v10, v6, v8

    .line 2267
    .line 2268
    and-int v11, v14, v17

    .line 2269
    .line 2270
    int-to-long v14, v11

    .line 2271
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2272
    .line 2273
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2274
    .line 2275
    .line 2276
    move-result-object v11

    .line 2277
    check-cast v11, Ljava/util/List;

    .line 2278
    .line 2279
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2280
    .line 2281
    .line 2282
    goto/16 :goto_8

    .line 2283
    .line 2284
    :pswitch_68
    move-object/from16 v16, v10

    .line 2285
    .line 2286
    move/from16 v17, v11

    .line 2287
    .line 2288
    aget v10, v6, v8

    .line 2289
    .line 2290
    and-int v11, v14, v17

    .line 2291
    .line 2292
    int-to-long v14, v11

    .line 2293
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2294
    .line 2295
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2296
    .line 2297
    .line 2298
    move-result-object v11

    .line 2299
    check-cast v11, Ljava/util/List;

    .line 2300
    .line 2301
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2302
    .line 2303
    .line 2304
    goto/16 :goto_8

    .line 2305
    .line 2306
    :pswitch_69
    move-object/from16 v16, v10

    .line 2307
    .line 2308
    move/from16 v17, v11

    .line 2309
    .line 2310
    aget v10, v6, v8

    .line 2311
    .line 2312
    and-int v11, v14, v17

    .line 2313
    .line 2314
    int-to-long v14, v11

    .line 2315
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2316
    .line 2317
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2318
    .line 2319
    .line 2320
    move-result-object v11

    .line 2321
    check-cast v11, Ljava/util/List;

    .line 2322
    .line 2323
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2324
    .line 2325
    .line 2326
    goto/16 :goto_8

    .line 2327
    .line 2328
    :pswitch_6a
    move-object/from16 v16, v10

    .line 2329
    .line 2330
    move/from16 v17, v11

    .line 2331
    .line 2332
    aget v10, v6, v8

    .line 2333
    .line 2334
    and-int v11, v14, v17

    .line 2335
    .line 2336
    int-to-long v14, v11

    .line 2337
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2338
    .line 2339
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2340
    .line 2341
    .line 2342
    move-result-object v11

    .line 2343
    check-cast v11, Ljava/util/List;

    .line 2344
    .line 2345
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2346
    .line 2347
    .line 2348
    goto/16 :goto_8

    .line 2349
    .line 2350
    :pswitch_6b
    move-object/from16 v16, v10

    .line 2351
    .line 2352
    move/from16 v17, v11

    .line 2353
    .line 2354
    aget v10, v6, v8

    .line 2355
    .line 2356
    and-int v11, v14, v17

    .line 2357
    .line 2358
    int-to-long v14, v11

    .line 2359
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2360
    .line 2361
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2362
    .line 2363
    .line 2364
    move-result-object v11

    .line 2365
    check-cast v11, Ljava/util/List;

    .line 2366
    .line 2367
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2368
    .line 2369
    .line 2370
    goto/16 :goto_8

    .line 2371
    .line 2372
    :pswitch_6c
    move-object/from16 v16, v10

    .line 2373
    .line 2374
    move/from16 v17, v11

    .line 2375
    .line 2376
    aget v10, v6, v8

    .line 2377
    .line 2378
    and-int v11, v14, v17

    .line 2379
    .line 2380
    int-to-long v14, v11

    .line 2381
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2382
    .line 2383
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2384
    .line 2385
    .line 2386
    move-result-object v11

    .line 2387
    check-cast v11, Ljava/util/List;

    .line 2388
    .line 2389
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2390
    .line 2391
    .line 2392
    goto/16 :goto_8

    .line 2393
    .line 2394
    :pswitch_6d
    move-object/from16 v16, v10

    .line 2395
    .line 2396
    move/from16 v17, v11

    .line 2397
    .line 2398
    aget v10, v6, v8

    .line 2399
    .line 2400
    and-int v11, v14, v17

    .line 2401
    .line 2402
    int-to-long v14, v11

    .line 2403
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2404
    .line 2405
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2406
    .line 2407
    .line 2408
    move-result-object v11

    .line 2409
    check-cast v11, Ljava/util/List;

    .line 2410
    .line 2411
    invoke-static {v10, v11, v2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->C(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 2412
    .line 2413
    .line 2414
    goto/16 :goto_8

    .line 2415
    .line 2416
    :pswitch_6e
    move-object/from16 v16, v10

    .line 2417
    .line 2418
    move/from16 v17, v11

    .line 2419
    .line 2420
    aget v10, v6, v8

    .line 2421
    .line 2422
    and-int v11, v14, v17

    .line 2423
    .line 2424
    int-to-long v14, v11

    .line 2425
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2426
    .line 2427
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2428
    .line 2429
    .line 2430
    move-result-object v11

    .line 2431
    check-cast v11, Ljava/util/List;

    .line 2432
    .line 2433
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 2434
    .line 2435
    .line 2436
    move-result-object v14

    .line 2437
    invoke-static {v10, v11, v2, v14}, Lcom/google/crypto/tink/shaded/protobuf/g0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 2438
    .line 2439
    .line 2440
    goto/16 :goto_8

    .line 2441
    .line 2442
    :pswitch_6f
    move-object/from16 v16, v10

    .line 2443
    .line 2444
    move/from16 v17, v11

    .line 2445
    .line 2446
    aget v10, v6, v8

    .line 2447
    .line 2448
    and-int v11, v14, v17

    .line 2449
    .line 2450
    int-to-long v14, v11

    .line 2451
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2452
    .line 2453
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2454
    .line 2455
    .line 2456
    move-result-object v11

    .line 2457
    check-cast v11, Ljava/util/List;

    .line 2458
    .line 2459
    invoke-static {v10, v11, v2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 2460
    .line 2461
    .line 2462
    goto/16 :goto_8

    .line 2463
    .line 2464
    :pswitch_70
    move-object/from16 v16, v10

    .line 2465
    .line 2466
    move/from16 v17, v11

    .line 2467
    .line 2468
    aget v10, v6, v8

    .line 2469
    .line 2470
    and-int v11, v14, v17

    .line 2471
    .line 2472
    int-to-long v14, v11

    .line 2473
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2474
    .line 2475
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2476
    .line 2477
    .line 2478
    move-result-object v11

    .line 2479
    check-cast v11, Ljava/util/List;

    .line 2480
    .line 2481
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->B(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2482
    .line 2483
    .line 2484
    goto/16 :goto_8

    .line 2485
    .line 2486
    :pswitch_71
    move-object/from16 v16, v10

    .line 2487
    .line 2488
    move/from16 v17, v11

    .line 2489
    .line 2490
    aget v10, v6, v8

    .line 2491
    .line 2492
    and-int v11, v14, v17

    .line 2493
    .line 2494
    int-to-long v14, v11

    .line 2495
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2496
    .line 2497
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2498
    .line 2499
    .line 2500
    move-result-object v11

    .line 2501
    check-cast v11, Ljava/util/List;

    .line 2502
    .line 2503
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2504
    .line 2505
    .line 2506
    goto/16 :goto_8

    .line 2507
    .line 2508
    :pswitch_72
    move-object/from16 v16, v10

    .line 2509
    .line 2510
    move/from16 v17, v11

    .line 2511
    .line 2512
    aget v10, v6, v8

    .line 2513
    .line 2514
    and-int v11, v14, v17

    .line 2515
    .line 2516
    int-to-long v14, v11

    .line 2517
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2518
    .line 2519
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2520
    .line 2521
    .line 2522
    move-result-object v11

    .line 2523
    check-cast v11, Ljava/util/List;

    .line 2524
    .line 2525
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2526
    .line 2527
    .line 2528
    goto/16 :goto_8

    .line 2529
    .line 2530
    :pswitch_73
    move-object/from16 v16, v10

    .line 2531
    .line 2532
    move/from16 v17, v11

    .line 2533
    .line 2534
    aget v10, v6, v8

    .line 2535
    .line 2536
    and-int v11, v14, v17

    .line 2537
    .line 2538
    int-to-long v14, v11

    .line 2539
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2540
    .line 2541
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2542
    .line 2543
    .line 2544
    move-result-object v11

    .line 2545
    check-cast v11, Ljava/util/List;

    .line 2546
    .line 2547
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2548
    .line 2549
    .line 2550
    goto/16 :goto_8

    .line 2551
    .line 2552
    :pswitch_74
    move-object/from16 v16, v10

    .line 2553
    .line 2554
    move/from16 v17, v11

    .line 2555
    .line 2556
    aget v10, v6, v8

    .line 2557
    .line 2558
    and-int v11, v14, v17

    .line 2559
    .line 2560
    int-to-long v14, v11

    .line 2561
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2562
    .line 2563
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2564
    .line 2565
    .line 2566
    move-result-object v11

    .line 2567
    check-cast v11, Ljava/util/List;

    .line 2568
    .line 2569
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2570
    .line 2571
    .line 2572
    goto/16 :goto_8

    .line 2573
    .line 2574
    :pswitch_75
    move-object/from16 v16, v10

    .line 2575
    .line 2576
    move/from16 v17, v11

    .line 2577
    .line 2578
    aget v10, v6, v8

    .line 2579
    .line 2580
    and-int v11, v14, v17

    .line 2581
    .line 2582
    int-to-long v14, v11

    .line 2583
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2584
    .line 2585
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2586
    .line 2587
    .line 2588
    move-result-object v11

    .line 2589
    check-cast v11, Ljava/util/List;

    .line 2590
    .line 2591
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2592
    .line 2593
    .line 2594
    goto/16 :goto_8

    .line 2595
    .line 2596
    :pswitch_76
    move-object/from16 v16, v10

    .line 2597
    .line 2598
    move/from16 v17, v11

    .line 2599
    .line 2600
    aget v10, v6, v8

    .line 2601
    .line 2602
    and-int v11, v14, v17

    .line 2603
    .line 2604
    int-to-long v14, v11

    .line 2605
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2606
    .line 2607
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2608
    .line 2609
    .line 2610
    move-result-object v11

    .line 2611
    check-cast v11, Ljava/util/List;

    .line 2612
    .line 2613
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2614
    .line 2615
    .line 2616
    goto/16 :goto_8

    .line 2617
    .line 2618
    :pswitch_77
    move-object/from16 v16, v10

    .line 2619
    .line 2620
    move/from16 v17, v11

    .line 2621
    .line 2622
    aget v10, v6, v8

    .line 2623
    .line 2624
    and-int v11, v14, v17

    .line 2625
    .line 2626
    int-to-long v14, v11

    .line 2627
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2628
    .line 2629
    invoke-virtual {v11, v14, v15, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2630
    .line 2631
    .line 2632
    move-result-object v11

    .line 2633
    check-cast v11, Ljava/util/List;

    .line 2634
    .line 2635
    invoke-static {v10, v11, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/g0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/t0;Z)V

    .line 2636
    .line 2637
    .line 2638
    goto/16 :goto_8

    .line 2639
    .line 2640
    :pswitch_78
    move-object/from16 v16, v10

    .line 2641
    .line 2642
    move/from16 v17, v11

    .line 2643
    .line 2644
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2645
    .line 2646
    .line 2647
    move-result v10

    .line 2648
    if-eqz v10, :cond_e

    .line 2649
    .line 2650
    and-int v10, v14, v17

    .line 2651
    .line 2652
    int-to-long v10, v10

    .line 2653
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2654
    .line 2655
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2656
    .line 2657
    .line 2658
    move-result-object v10

    .line 2659
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 2660
    .line 2661
    .line 2662
    move-result-object v11

    .line 2663
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 2664
    .line 2665
    .line 2666
    goto/16 :goto_8

    .line 2667
    .line 2668
    :pswitch_79
    move-object/from16 v16, v10

    .line 2669
    .line 2670
    move/from16 v17, v11

    .line 2671
    .line 2672
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2673
    .line 2674
    .line 2675
    move-result v10

    .line 2676
    if-eqz v10, :cond_e

    .line 2677
    .line 2678
    and-int v10, v14, v17

    .line 2679
    .line 2680
    int-to-long v10, v10

    .line 2681
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2682
    .line 2683
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 2684
    .line 2685
    .line 2686
    move-result-wide v10

    .line 2687
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->p(IJ)V

    .line 2688
    .line 2689
    .line 2690
    goto/16 :goto_8

    .line 2691
    .line 2692
    :pswitch_7a
    move-object/from16 v16, v10

    .line 2693
    .line 2694
    move/from16 v17, v11

    .line 2695
    .line 2696
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2697
    .line 2698
    .line 2699
    move-result v10

    .line 2700
    if-eqz v10, :cond_e

    .line 2701
    .line 2702
    and-int v10, v14, v17

    .line 2703
    .line 2704
    int-to-long v10, v10

    .line 2705
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2706
    .line 2707
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 2708
    .line 2709
    .line 2710
    move-result v10

    .line 2711
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->o(II)V

    .line 2712
    .line 2713
    .line 2714
    goto/16 :goto_8

    .line 2715
    .line 2716
    :pswitch_7b
    move-object/from16 v16, v10

    .line 2717
    .line 2718
    move/from16 v17, v11

    .line 2719
    .line 2720
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2721
    .line 2722
    .line 2723
    move-result v10

    .line 2724
    if-eqz v10, :cond_e

    .line 2725
    .line 2726
    and-int v10, v14, v17

    .line 2727
    .line 2728
    int-to-long v10, v10

    .line 2729
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2730
    .line 2731
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 2732
    .line 2733
    .line 2734
    move-result-wide v10

    .line 2735
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->n(IJ)V

    .line 2736
    .line 2737
    .line 2738
    goto/16 :goto_8

    .line 2739
    .line 2740
    :pswitch_7c
    move-object/from16 v16, v10

    .line 2741
    .line 2742
    move/from16 v17, v11

    .line 2743
    .line 2744
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2745
    .line 2746
    .line 2747
    move-result v10

    .line 2748
    if-eqz v10, :cond_e

    .line 2749
    .line 2750
    and-int v10, v14, v17

    .line 2751
    .line 2752
    int-to-long v10, v10

    .line 2753
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2754
    .line 2755
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 2756
    .line 2757
    .line 2758
    move-result v10

    .line 2759
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->m(II)V

    .line 2760
    .line 2761
    .line 2762
    goto/16 :goto_8

    .line 2763
    .line 2764
    :pswitch_7d
    move-object/from16 v16, v10

    .line 2765
    .line 2766
    move/from16 v17, v11

    .line 2767
    .line 2768
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2769
    .line 2770
    .line 2771
    move-result v10

    .line 2772
    if-eqz v10, :cond_e

    .line 2773
    .line 2774
    and-int v10, v14, v17

    .line 2775
    .line 2776
    int-to-long v10, v10

    .line 2777
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2778
    .line 2779
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 2780
    .line 2781
    .line 2782
    move-result v10

    .line 2783
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->d(II)V

    .line 2784
    .line 2785
    .line 2786
    goto/16 :goto_8

    .line 2787
    .line 2788
    :pswitch_7e
    move-object/from16 v16, v10

    .line 2789
    .line 2790
    move/from16 v17, v11

    .line 2791
    .line 2792
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2793
    .line 2794
    .line 2795
    move-result v10

    .line 2796
    if-eqz v10, :cond_e

    .line 2797
    .line 2798
    and-int v10, v14, v17

    .line 2799
    .line 2800
    int-to-long v10, v10

    .line 2801
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2802
    .line 2803
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 2804
    .line 2805
    .line 2806
    move-result v10

    .line 2807
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->q(II)V

    .line 2808
    .line 2809
    .line 2810
    goto/16 :goto_8

    .line 2811
    .line 2812
    :pswitch_7f
    move-object/from16 v16, v10

    .line 2813
    .line 2814
    move/from16 v17, v11

    .line 2815
    .line 2816
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2817
    .line 2818
    .line 2819
    move-result v10

    .line 2820
    if-eqz v10, :cond_e

    .line 2821
    .line 2822
    and-int v10, v14, v17

    .line 2823
    .line 2824
    int-to-long v10, v10

    .line 2825
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2826
    .line 2827
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2828
    .line 2829
    .line 2830
    move-result-object v10

    .line 2831
    check-cast v10, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 2832
    .line 2833
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->b(ILcom/google/crypto/tink/shaded/protobuf/h;)V

    .line 2834
    .line 2835
    .line 2836
    goto/16 :goto_8

    .line 2837
    .line 2838
    :pswitch_80
    move-object/from16 v16, v10

    .line 2839
    .line 2840
    move/from16 v17, v11

    .line 2841
    .line 2842
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2843
    .line 2844
    .line 2845
    move-result v10

    .line 2846
    if-eqz v10, :cond_e

    .line 2847
    .line 2848
    and-int v10, v14, v17

    .line 2849
    .line 2850
    int-to-long v10, v10

    .line 2851
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2852
    .line 2853
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2854
    .line 2855
    .line 2856
    move-result-object v10

    .line 2857
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 2858
    .line 2859
    .line 2860
    move-result-object v11

    .line 2861
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)V

    .line 2862
    .line 2863
    .line 2864
    goto/16 :goto_8

    .line 2865
    .line 2866
    :pswitch_81
    move-object/from16 v16, v10

    .line 2867
    .line 2868
    move/from16 v17, v11

    .line 2869
    .line 2870
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2871
    .line 2872
    .line 2873
    move-result v10

    .line 2874
    if-eqz v10, :cond_e

    .line 2875
    .line 2876
    and-int v10, v14, v17

    .line 2877
    .line 2878
    int-to-long v10, v10

    .line 2879
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2880
    .line 2881
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2882
    .line 2883
    .line 2884
    move-result-object v10

    .line 2885
    invoke-static {v15, v10, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 2886
    .line 2887
    .line 2888
    goto/16 :goto_8

    .line 2889
    .line 2890
    :pswitch_82
    move-object/from16 v16, v10

    .line 2891
    .line 2892
    move/from16 v17, v11

    .line 2893
    .line 2894
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2895
    .line 2896
    .line 2897
    move-result v10

    .line 2898
    if-eqz v10, :cond_e

    .line 2899
    .line 2900
    and-int v10, v14, v17

    .line 2901
    .line 2902
    int-to-long v10, v10

    .line 2903
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2904
    .line 2905
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 2906
    .line 2907
    .line 2908
    move-result v10

    .line 2909
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->a(IZ)V

    .line 2910
    .line 2911
    .line 2912
    goto/16 :goto_8

    .line 2913
    .line 2914
    :pswitch_83
    move-object/from16 v16, v10

    .line 2915
    .line 2916
    move/from16 v17, v11

    .line 2917
    .line 2918
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2919
    .line 2920
    .line 2921
    move-result v10

    .line 2922
    if-eqz v10, :cond_e

    .line 2923
    .line 2924
    and-int v10, v14, v17

    .line 2925
    .line 2926
    int-to-long v10, v10

    .line 2927
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2928
    .line 2929
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 2930
    .line 2931
    .line 2932
    move-result v10

    .line 2933
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->e(II)V

    .line 2934
    .line 2935
    .line 2936
    goto/16 :goto_8

    .line 2937
    .line 2938
    :pswitch_84
    move-object/from16 v16, v10

    .line 2939
    .line 2940
    move/from16 v17, v11

    .line 2941
    .line 2942
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2943
    .line 2944
    .line 2945
    move-result v10

    .line 2946
    if-eqz v10, :cond_e

    .line 2947
    .line 2948
    and-int v10, v14, v17

    .line 2949
    .line 2950
    int-to-long v10, v10

    .line 2951
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2952
    .line 2953
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 2954
    .line 2955
    .line 2956
    move-result-wide v10

    .line 2957
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->f(IJ)V

    .line 2958
    .line 2959
    .line 2960
    goto/16 :goto_8

    .line 2961
    .line 2962
    :pswitch_85
    move-object/from16 v16, v10

    .line 2963
    .line 2964
    move/from16 v17, v11

    .line 2965
    .line 2966
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2967
    .line 2968
    .line 2969
    move-result v10

    .line 2970
    if-eqz v10, :cond_e

    .line 2971
    .line 2972
    and-int v10, v14, v17

    .line 2973
    .line 2974
    int-to-long v10, v10

    .line 2975
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2976
    .line 2977
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 2978
    .line 2979
    .line 2980
    move-result v10

    .line 2981
    invoke-virtual {v3, v15, v10}, Lcom/google/crypto/tink/shaded/protobuf/l;->i(II)V

    .line 2982
    .line 2983
    .line 2984
    goto :goto_8

    .line 2985
    :pswitch_86
    move-object/from16 v16, v10

    .line 2986
    .line 2987
    move/from16 v17, v11

    .line 2988
    .line 2989
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2990
    .line 2991
    .line 2992
    move-result v10

    .line 2993
    if-eqz v10, :cond_e

    .line 2994
    .line 2995
    and-int v10, v14, v17

    .line 2996
    .line 2997
    int-to-long v10, v10

    .line 2998
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 2999
    .line 3000
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 3001
    .line 3002
    .line 3003
    move-result-wide v10

    .line 3004
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->r(IJ)V

    .line 3005
    .line 3006
    .line 3007
    goto :goto_8

    .line 3008
    :pswitch_87
    move-object/from16 v16, v10

    .line 3009
    .line 3010
    move/from16 v17, v11

    .line 3011
    .line 3012
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 3013
    .line 3014
    .line 3015
    move-result v10

    .line 3016
    if-eqz v10, :cond_e

    .line 3017
    .line 3018
    and-int v10, v14, v17

    .line 3019
    .line 3020
    int-to-long v10, v10

    .line 3021
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 3022
    .line 3023
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 3024
    .line 3025
    .line 3026
    move-result-wide v10

    .line 3027
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->j(IJ)V

    .line 3028
    .line 3029
    .line 3030
    goto :goto_8

    .line 3031
    :pswitch_88
    move-object/from16 v16, v10

    .line 3032
    .line 3033
    move/from16 v17, v11

    .line 3034
    .line 3035
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 3036
    .line 3037
    .line 3038
    move-result v10

    .line 3039
    if-eqz v10, :cond_e

    .line 3040
    .line 3041
    and-int v10, v14, v17

    .line 3042
    .line 3043
    int-to-long v10, v10

    .line 3044
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 3045
    .line 3046
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 3047
    .line 3048
    .line 3049
    move-result v10

    .line 3050
    invoke-virtual {v3, v10, v15}, Lcom/google/crypto/tink/shaded/protobuf/l;->g(FI)V

    .line 3051
    .line 3052
    .line 3053
    goto :goto_8

    .line 3054
    :pswitch_89
    move-object/from16 v16, v10

    .line 3055
    .line 3056
    move/from16 v17, v11

    .line 3057
    .line 3058
    invoke-virtual {v0, v8, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 3059
    .line 3060
    .line 3061
    move-result v10

    .line 3062
    if-eqz v10, :cond_e

    .line 3063
    .line 3064
    and-int v10, v14, v17

    .line 3065
    .line 3066
    int-to-long v10, v10

    .line 3067
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 3068
    .line 3069
    invoke-virtual {v14, v10, v11, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 3070
    .line 3071
    .line 3072
    move-result-wide v10

    .line 3073
    invoke-virtual {v3, v15, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/l;->c(ID)V

    .line 3074
    .line 3075
    .line 3076
    :cond_e
    :goto_8
    add-int/lit8 v8, v8, 0x3

    .line 3077
    .line 3078
    move-object/from16 v10, v16

    .line 3079
    .line 3080
    move/from16 v11, v17

    .line 3081
    .line 3082
    goto/16 :goto_6

    .line 3083
    .line 3084
    :cond_f
    move-object/from16 v16, v10

    .line 3085
    .line 3086
    if-nez v4, :cond_10

    .line 3087
    .line 3088
    invoke-virtual {v9, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 3089
    .line 3090
    .line 3091
    move-result-object v0

    .line 3092
    invoke-virtual {v9, v0, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->r(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 3093
    .line 3094
    .line 3095
    return-void

    .line 3096
    :cond_10
    invoke-virtual {v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/p;->j(Ljava/util/Map$Entry;)V

    .line 3097
    .line 3098
    .line 3099
    throw v16

    .line 3100
    :cond_11
    invoke-virtual/range {p0 .. p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->T(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/t0;)V

    .line 3101
    .line 3102
    .line 3103
    return-void

    .line 3104
    nop

    .line 3105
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

    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
    .line 3113
    .line 3114
    .line 3115
    .line 3116
    .line 3117
    .line 3118
    .line 3119
    .line 3120
    .line 3121
    .line 3122
    .line 3123
    .line 3124
    .line 3125
    .line 3126
    .line 3127
    .line 3128
    .line 3129
    .line 3130
    .line 3131
    .line 3132
    .line 3133
    .line 3134
    .line 3135
    .line 3136
    .line 3137
    .line 3138
    .line 3139
    .line 3140
    .line 3141
    .line 3142
    .line 3143
    .line 3144
    .line 3145
    .line 3146
    .line 3147
    .line 3148
    .line 3149
    .line 3150
    .line 3151
    .line 3152
    .line 3153
    .line 3154
    .line 3155
    .line 3156
    .line 3157
    .line 3158
    .line 3159
    .line 3160
    .line 3161
    .line 3162
    .line 3163
    .line 3164
    .line 3165
    .line 3166
    .line 3167
    .line 3168
    .line 3169
    .line 3170
    .line 3171
    .line 3172
    .line 3173
    .line 3174
    .line 3175
    .line 3176
    .line 3177
    .line 3178
    .line 3179
    .line 3180
    .line 3181
    .line 3182
    .line 3183
    .line 3184
    .line 3185
    .line 3186
    .line 3187
    .line 3188
    .line 3189
    .line 3190
    .line 3191
    .line 3192
    .line 3193
    .line 3194
    .line 3195
    .line 3196
    .line 3197
    .line 3198
    .line 3199
    .line 3200
    .line 3201
    .line 3202
    .line 3203
    .line 3204
    .line 3205
    .line 3206
    .line 3207
    .line 3208
    .line 3209
    .line 3210
    .line 3211
    .line 3212
    .line 3213
    .line 3214
    .line 3215
    .line 3216
    .line 3217
    .line 3218
    .line 3219
    .line 3220
    .line 3221
    .line 3222
    .line 3223
    .line 3224
    .line 3225
    .line 3226
    .line 3227
    .line 3228
    .line 3229
    .line 3230
    .line 3231
    .line 3232
    .line 3233
    .line 3234
    .line 3235
    .line 3236
    .line 3237
    .line 3238
    .line 3239
    .line 3240
    .line 3241
    .line 3242
    .line 3243
    .line 3244
    .line 3245
    .line 3246
    .line 3247
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_89
        :pswitch_88
        :pswitch_87
        :pswitch_86
        :pswitch_85
        :pswitch_84
        :pswitch_83
        :pswitch_82
        :pswitch_81
        :pswitch_80
        :pswitch_7f
        :pswitch_7e
        :pswitch_7d
        :pswitch_7c
        :pswitch_7b
        :pswitch_7a
        :pswitch_79
        :pswitch_78
        :pswitch_77
        :pswitch_76
        :pswitch_75
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
        :pswitch_6e
        :pswitch_6d
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
    .end packed-switch
.end method

.method public final i(Lcom/google/crypto/tink/shaded/protobuf/a;)I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->r(Lcom/google/crypto/tink/shaded/protobuf/a;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->q(Lcom/google/crypto/tink/shaded/protobuf/a;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final j(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;)V
    .locals 10

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    if-ge v0, v2, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const v3, 0xfffff

    .line 15
    .line 16
    .line 17
    and-int/2addr v3, v2

    .line 18
    int-to-long v6, v3

    .line 19
    aget v1, v1, v0

    .line 20
    .line 21
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    packed-switch v2, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :pswitch_0
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->y(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    :goto_1
    move-object v5, p1

    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :pswitch_1
    invoke-virtual {p0, v1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 42
    .line 43
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v6, v7, p1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v1, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :pswitch_2
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->y(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_3
    invoke-virtual {p0, v1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 65
    .line 66
    invoke-virtual {v2, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v6, v7, p1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :pswitch_4
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 78
    .line 79
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 80
    .line 81
    invoke-virtual {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 90
    .line 91
    invoke-interface {v3, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {v6, v7, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :pswitch_5
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 100
    .line 101
    invoke-virtual {v1, p1, p2, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/F;->b(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;J)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_6
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->x(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_0

    .line 114
    .line 115
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 116
    .line 117
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v1

    .line 121
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_0

    .line 133
    .line 134
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 135
    .line 136
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-static {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_0

    .line 152
    .line 153
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 154
    .line 155
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 156
    .line 157
    .line 158
    move-result-wide v1

    .line 159
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_0

    .line 172
    .line 173
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 174
    .line 175
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    invoke-static {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto/16 :goto_1

    .line 186
    .line 187
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_0

    .line 192
    .line 193
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 194
    .line 195
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    invoke-static {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_1

    .line 206
    .line 207
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-eqz v1, :cond_0

    .line 212
    .line 213
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 214
    .line 215
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    invoke-static {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-eqz v1, :cond_0

    .line 232
    .line 233
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 234
    .line 235
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-static {v6, v7, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_1

    .line 246
    .line 247
    :pswitch_e
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->x(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)V

    .line 248
    .line 249
    .line 250
    goto/16 :goto_1

    .line 251
    .line 252
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-eqz v1, :cond_0

    .line 257
    .line 258
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 259
    .line 260
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-static {v6, v7, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_1

    .line 271
    .line 272
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_0

    .line 277
    .line 278
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 279
    .line 280
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    invoke-virtual {v1, v2, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_1

    .line 291
    .line 292
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-eqz v1, :cond_0

    .line 297
    .line 298
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 299
    .line 300
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    invoke-static {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_1

    .line 311
    .line 312
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    if-eqz v1, :cond_0

    .line 317
    .line 318
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 319
    .line 320
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 321
    .line 322
    .line 323
    move-result-wide v1

    .line 324
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    goto/16 :goto_1

    .line 331
    .line 332
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-eqz v1, :cond_0

    .line 337
    .line 338
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 339
    .line 340
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    invoke-static {v1, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    goto/16 :goto_1

    .line 351
    .line 352
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_0

    .line 357
    .line 358
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 359
    .line 360
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 361
    .line 362
    .line 363
    move-result-wide v1

    .line 364
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    goto/16 :goto_1

    .line 371
    .line 372
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    if-eqz v1, :cond_0

    .line 377
    .line 378
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 379
    .line 380
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 381
    .line 382
    .line 383
    move-result-wide v1

    .line 384
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    goto/16 :goto_1

    .line 391
    .line 392
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    if-eqz v1, :cond_0

    .line 397
    .line 398
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 399
    .line 400
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    invoke-virtual {v1, p1, v6, v7, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_1

    .line 411
    .line 412
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-eqz v1, :cond_0

    .line 417
    .line 418
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 419
    .line 420
    invoke-virtual {v4, v6, v7, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 421
    .line 422
    .line 423
    move-result-wide v8

    .line 424
    move-object v5, p1

    .line 425
    invoke-virtual/range {v4 .. v9}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {p0, v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    :goto_2
    add-int/lit8 v0, v0, 0x3

    .line 432
    .line 433
    move-object p1, v5

    .line 434
    goto/16 :goto_0

    .line 435
    .line 436
    :cond_1
    move-object v5, p1

    .line 437
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 438
    .line 439
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 440
    .line 441
    invoke-virtual {p1, v5}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    invoke-virtual {p1, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->k(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    invoke-virtual {p1, v5, v0}, Lcom/google/crypto/tink/shaded/protobuf/l0;->o(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    iget-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 457
    .line 458
    if-eqz p1, :cond_2

    .line 459
    .line 460
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 461
    .line 462
    invoke-static {p0, v5, p2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->y(Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;)V

    .line 463
    .line 464
    .line 465
    :cond_2
    return-void

    .line 466
    nop

    .line 467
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

.method public final k(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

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

.method public final l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    aget v0, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const v1, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    int-to-long v0, v0

    .line 14
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 15
    .line 16
    invoke-virtual {v2, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 31
    .line 32
    invoke-interface {v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/K;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {v1, p0}, Lcom/google/crypto/tink/shaded/protobuf/K;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/J;->entrySet()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Ljava/util/Map$Entry;

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/y$c;->a()Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_2

    .line 77
    .line 78
    if-nez p3, :cond_3

    .line 79
    .line 80
    invoke-virtual {p4}, Lcom/google/crypto/tink/shaded/protobuf/l0;->m()Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 81
    .line 82
    .line 83
    :cond_3
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    const/4 p0, 0x0

    .line 90
    throw p0

    .line 91
    :cond_4
    :goto_0
    return-void
.end method

.method public final m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    invoke-static {p1, v0, v1, v2}, LJ3/J;->b(IIII)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 9
    .line 10
    aget-object p0, p0, p1

    .line 11
    .line 12
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/y$c;

    .line 13
    .line 14
    return-object p0
.end method

.method public final n(I)Ljava/lang/Object;
    .locals 0

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object p0, p0, p1

    .line 8
    .line 9
    return-object p0
.end method

.method public final o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;
    .locals 2

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object v0, p0, p1

    .line 8
    .line 9
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/b0;->c:Lcom/google/crypto/tink/shaded/protobuf/b0;

    .line 15
    .line 16
    add-int/lit8 v1, p1, 0x1

    .line 17
    .line 18
    aget-object v1, p0, v1

    .line 19
    .line 20
    check-cast v1, Ljava/lang/Class;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/b0;->a(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    aput-object v0, p0, p1

    .line 27
    .line 28
    return-object v0
.end method

.method public final q(Lcom/google/crypto/tink/shaded/protobuf/a;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 7
    .line 8
    const/4 v5, -0x1

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v8, 0x0

    .line 12
    :goto_0
    iget-object v9, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 13
    .line 14
    array-length v10, v9

    .line 15
    if-ge v6, v10, :cond_8

    .line 16
    .line 17
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 18
    .line 19
    .line 20
    move-result v10

    .line 21
    aget v11, v9, v6

    .line 22
    .line 23
    invoke-static {v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 24
    .line 25
    .line 26
    move-result v12

    .line 27
    const/16 v13, 0x11

    .line 28
    .line 29
    const v14, 0xfffff

    .line 30
    .line 31
    .line 32
    if-gt v12, v13, :cond_0

    .line 33
    .line 34
    add-int/lit8 v13, v6, 0x2

    .line 35
    .line 36
    aget v9, v9, v13

    .line 37
    .line 38
    and-int v13, v9, v14

    .line 39
    .line 40
    ushr-int/lit8 v9, v9, 0x14

    .line 41
    .line 42
    shl-int v9, v2, v9

    .line 43
    .line 44
    if-eq v13, v5, :cond_1

    .line 45
    .line 46
    int-to-long v4, v13

    .line 47
    invoke-virtual {v3, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    move v5, v13

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    const/4 v9, 0x0

    .line 54
    :cond_1
    :goto_1
    and-int v4, v10, v14

    .line 55
    .line 56
    int-to-long v13, v4

    .line 57
    const/4 v10, 0x4

    .line 58
    const/16 v16, 0x3f

    .line 59
    .line 60
    const/16 v4, 0x8

    .line 61
    .line 62
    packed-switch v12, :pswitch_data_0

    .line 63
    .line 64
    .line 65
    goto/16 :goto_a

    .line 66
    .line 67
    :pswitch_0
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_7

    .line 72
    .line 73
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 78
    .line 79
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 80
    .line 81
    .line 82
    move-result-object v9

    .line 83
    invoke-static {v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/k;->l1(ILcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    :goto_2
    add-int/2addr v7, v4

    .line 88
    goto/16 :goto_a

    .line 89
    .line 90
    :pswitch_1
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_7

    .line 95
    .line 96
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 97
    .line 98
    .line 99
    move-result-wide v9

    .line 100
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    shl-long v11, v9, v2

    .line 105
    .line 106
    shr-long v9, v9, v16

    .line 107
    .line 108
    xor-long/2addr v9, v11

    .line 109
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 110
    .line 111
    .line 112
    move-result v9

    .line 113
    :goto_3
    add-int/2addr v9, v4

    .line 114
    :goto_4
    add-int/2addr v7, v9

    .line 115
    goto/16 :goto_a

    .line 116
    .line 117
    :pswitch_2
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_7

    .line 122
    .line 123
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    shl-int/lit8 v10, v4, 0x1

    .line 132
    .line 133
    shr-int/lit8 v4, v4, 0x1f

    .line 134
    .line 135
    xor-int/2addr v4, v10

    .line 136
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->t1(I)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    :goto_5
    add-int/2addr v4, v9

    .line 141
    goto :goto_2

    .line 142
    :pswitch_3
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    if-eqz v9, :cond_7

    .line 147
    .line 148
    invoke-static {v11, v4, v7}, LA3/f;->a(III)I

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    goto/16 :goto_a

    .line 153
    .line 154
    :pswitch_4
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    if-eqz v4, :cond_7

    .line 159
    .line 160
    invoke-static {v11, v10, v7}, LA3/f;->a(III)I

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    goto/16 :goto_a

    .line 165
    .line 166
    :pswitch_5
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-eqz v4, :cond_7

    .line 171
    .line 172
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    goto :goto_5

    .line 185
    :pswitch_6
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    if-eqz v4, :cond_7

    .line 190
    .line 191
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->r1(II)I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    goto :goto_2

    .line 200
    :pswitch_7
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    if-eqz v4, :cond_7

    .line 205
    .line 206
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 211
    .line 212
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    goto/16 :goto_2

    .line 217
    .line 218
    :pswitch_8
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-eqz v4, :cond_7

    .line 223
    .line 224
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 229
    .line 230
    .line 231
    move-result-object v9

    .line 232
    invoke-static {v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/g0;->l(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    goto/16 :goto_2

    .line 237
    .line 238
    :pswitch_9
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    if-eqz v4, :cond_7

    .line 243
    .line 244
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    instance-of v9, v4, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 249
    .line 250
    if-eqz v9, :cond_2

    .line 251
    .line 252
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 253
    .line 254
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    :goto_6
    add-int/2addr v4, v7

    .line 259
    move v7, v4

    .line 260
    goto/16 :goto_a

    .line 261
    .line 262
    :cond_2
    check-cast v4, Ljava/lang/String;

    .line 263
    .line 264
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 265
    .line 266
    .line 267
    move-result v9

    .line 268
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->o1(Ljava/lang/String;)I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    :goto_7
    add-int/2addr v4, v9

    .line 273
    goto :goto_6

    .line 274
    :pswitch_a
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v4

    .line 278
    if-eqz v4, :cond_7

    .line 279
    .line 280
    invoke-static {v11, v2, v7}, LA3/f;->a(III)I

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    goto/16 :goto_a

    .line 285
    .line 286
    :pswitch_b
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    if-eqz v4, :cond_7

    .line 291
    .line 292
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->j1(I)I

    .line 293
    .line 294
    .line 295
    move-result v4

    .line 296
    goto/16 :goto_2

    .line 297
    .line 298
    :pswitch_c
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    if-eqz v4, :cond_7

    .line 303
    .line 304
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->k1(I)I

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    goto/16 :goto_2

    .line 309
    .line 310
    :pswitch_d
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-eqz v4, :cond_7

    .line 315
    .line 316
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 317
    .line 318
    .line 319
    move-result v4

    .line 320
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 321
    .line 322
    .line 323
    move-result v9

    .line 324
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 325
    .line 326
    .line 327
    move-result v4

    .line 328
    goto/16 :goto_5

    .line 329
    .line 330
    :pswitch_e
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v4

    .line 334
    if-eqz v4, :cond_7

    .line 335
    .line 336
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 337
    .line 338
    .line 339
    move-result-wide v9

    .line 340
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 341
    .line 342
    .line 343
    move-result v4

    .line 344
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 345
    .line 346
    .line 347
    move-result v9

    .line 348
    goto/16 :goto_3

    .line 349
    .line 350
    :pswitch_f
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    if-eqz v4, :cond_7

    .line 355
    .line 356
    invoke-static {v13, v14, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 357
    .line 358
    .line 359
    move-result-wide v9

    .line 360
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 361
    .line 362
    .line 363
    move-result v4

    .line 364
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    goto/16 :goto_3

    .line 369
    .line 370
    :pswitch_10
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    if-eqz v4, :cond_7

    .line 375
    .line 376
    invoke-static {v11, v10, v7}, LA3/f;->a(III)I

    .line 377
    .line 378
    .line 379
    move-result v7

    .line 380
    goto/16 :goto_a

    .line 381
    .line 382
    :pswitch_11
    invoke-virtual {v0, v11, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    if-eqz v9, :cond_7

    .line 387
    .line 388
    invoke-static {v11, v4, v7}, LA3/f;->a(III)I

    .line 389
    .line 390
    .line 391
    move-result v7

    .line 392
    goto/16 :goto_a

    .line 393
    .line 394
    :pswitch_12
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v9

    .line 402
    iget-object v10, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 403
    .line 404
    invoke-interface {v10, v4, v11, v9}, Lcom/google/crypto/tink/shaded/protobuf/K;->f(Ljava/lang/Object;ILjava/lang/Object;)I

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    goto/16 :goto_2

    .line 409
    .line 410
    :pswitch_13
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v4

    .line 414
    check-cast v4, Ljava/util/List;

    .line 415
    .line 416
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 417
    .line 418
    .line 419
    move-result-object v9

    .line 420
    sget-object v10, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 421
    .line 422
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 423
    .line 424
    .line 425
    move-result v10

    .line 426
    if-nez v10, :cond_3

    .line 427
    .line 428
    const/4 v13, 0x0

    .line 429
    goto :goto_9

    .line 430
    :cond_3
    const/4 v12, 0x0

    .line 431
    const/4 v13, 0x0

    .line 432
    :goto_8
    if-ge v12, v10, :cond_4

    .line 433
    .line 434
    invoke-interface {v4, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v14

    .line 438
    check-cast v14, Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 439
    .line 440
    invoke-static {v11, v14, v9}, Lcom/google/crypto/tink/shaded/protobuf/k;->l1(ILcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 441
    .line 442
    .line 443
    move-result v14

    .line 444
    add-int/2addr v13, v14

    .line 445
    add-int/2addr v12, v2

    .line 446
    goto :goto_8

    .line 447
    :cond_4
    :goto_9
    add-int/2addr v7, v13

    .line 448
    goto/16 :goto_a

    .line 449
    .line 450
    :pswitch_14
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    check-cast v4, Ljava/util/List;

    .line 455
    .line 456
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->q(Ljava/util/List;)I

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    if-lez v4, :cond_7

    .line 461
    .line 462
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 463
    .line 464
    .line 465
    move-result v9

    .line 466
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 467
    .line 468
    .line 469
    move-result v7

    .line 470
    goto/16 :goto_a

    .line 471
    .line 472
    :pswitch_15
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v4

    .line 476
    check-cast v4, Ljava/util/List;

    .line 477
    .line 478
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->o(Ljava/util/List;)I

    .line 479
    .line 480
    .line 481
    move-result v4

    .line 482
    if-lez v4, :cond_7

    .line 483
    .line 484
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 485
    .line 486
    .line 487
    move-result v9

    .line 488
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 489
    .line 490
    .line 491
    move-result v7

    .line 492
    goto/16 :goto_a

    .line 493
    .line 494
    :pswitch_16
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    check-cast v4, Ljava/util/List;

    .line 499
    .line 500
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->g(Ljava/util/List;)I

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    if-lez v4, :cond_7

    .line 505
    .line 506
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 507
    .line 508
    .line 509
    move-result v9

    .line 510
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 511
    .line 512
    .line 513
    move-result v7

    .line 514
    goto/16 :goto_a

    .line 515
    .line 516
    :pswitch_17
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v4

    .line 520
    check-cast v4, Ljava/util/List;

    .line 521
    .line 522
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->e(Ljava/util/List;)I

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    if-lez v4, :cond_7

    .line 527
    .line 528
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 529
    .line 530
    .line 531
    move-result v9

    .line 532
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 533
    .line 534
    .line 535
    move-result v7

    .line 536
    goto/16 :goto_a

    .line 537
    .line 538
    :pswitch_18
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v4

    .line 542
    check-cast v4, Ljava/util/List;

    .line 543
    .line 544
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->c(Ljava/util/List;)I

    .line 545
    .line 546
    .line 547
    move-result v4

    .line 548
    if-lez v4, :cond_7

    .line 549
    .line 550
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 551
    .line 552
    .line 553
    move-result v9

    .line 554
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 555
    .line 556
    .line 557
    move-result v7

    .line 558
    goto/16 :goto_a

    .line 559
    .line 560
    :pswitch_19
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v4

    .line 564
    check-cast v4, Ljava/util/List;

    .line 565
    .line 566
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->t(Ljava/util/List;)I

    .line 567
    .line 568
    .line 569
    move-result v4

    .line 570
    if-lez v4, :cond_7

    .line 571
    .line 572
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 573
    .line 574
    .line 575
    move-result v9

    .line 576
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 577
    .line 578
    .line 579
    move-result v7

    .line 580
    goto/16 :goto_a

    .line 581
    .line 582
    :pswitch_1a
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v4

    .line 586
    check-cast v4, Ljava/util/List;

    .line 587
    .line 588
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 589
    .line 590
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 591
    .line 592
    .line 593
    move-result v4

    .line 594
    if-lez v4, :cond_7

    .line 595
    .line 596
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 597
    .line 598
    .line 599
    move-result v9

    .line 600
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 601
    .line 602
    .line 603
    move-result v7

    .line 604
    goto/16 :goto_a

    .line 605
    .line 606
    :pswitch_1b
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v4

    .line 610
    check-cast v4, Ljava/util/List;

    .line 611
    .line 612
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->e(Ljava/util/List;)I

    .line 613
    .line 614
    .line 615
    move-result v4

    .line 616
    if-lez v4, :cond_7

    .line 617
    .line 618
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 619
    .line 620
    .line 621
    move-result v9

    .line 622
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 623
    .line 624
    .line 625
    move-result v7

    .line 626
    goto/16 :goto_a

    .line 627
    .line 628
    :pswitch_1c
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v4

    .line 632
    check-cast v4, Ljava/util/List;

    .line 633
    .line 634
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->g(Ljava/util/List;)I

    .line 635
    .line 636
    .line 637
    move-result v4

    .line 638
    if-lez v4, :cond_7

    .line 639
    .line 640
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 641
    .line 642
    .line 643
    move-result v9

    .line 644
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 645
    .line 646
    .line 647
    move-result v7

    .line 648
    goto/16 :goto_a

    .line 649
    .line 650
    :pswitch_1d
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    check-cast v4, Ljava/util/List;

    .line 655
    .line 656
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->i(Ljava/util/List;)I

    .line 657
    .line 658
    .line 659
    move-result v4

    .line 660
    if-lez v4, :cond_7

    .line 661
    .line 662
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 663
    .line 664
    .line 665
    move-result v9

    .line 666
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 667
    .line 668
    .line 669
    move-result v7

    .line 670
    goto/16 :goto_a

    .line 671
    .line 672
    :pswitch_1e
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v4

    .line 676
    check-cast v4, Ljava/util/List;

    .line 677
    .line 678
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->v(Ljava/util/List;)I

    .line 679
    .line 680
    .line 681
    move-result v4

    .line 682
    if-lez v4, :cond_7

    .line 683
    .line 684
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 685
    .line 686
    .line 687
    move-result v9

    .line 688
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 689
    .line 690
    .line 691
    move-result v7

    .line 692
    goto/16 :goto_a

    .line 693
    .line 694
    :pswitch_1f
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v4

    .line 698
    check-cast v4, Ljava/util/List;

    .line 699
    .line 700
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->k(Ljava/util/List;)I

    .line 701
    .line 702
    .line 703
    move-result v4

    .line 704
    if-lez v4, :cond_7

    .line 705
    .line 706
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 707
    .line 708
    .line 709
    move-result v9

    .line 710
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 711
    .line 712
    .line 713
    move-result v7

    .line 714
    goto/16 :goto_a

    .line 715
    .line 716
    :pswitch_20
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v4

    .line 720
    check-cast v4, Ljava/util/List;

    .line 721
    .line 722
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->e(Ljava/util/List;)I

    .line 723
    .line 724
    .line 725
    move-result v4

    .line 726
    if-lez v4, :cond_7

    .line 727
    .line 728
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 729
    .line 730
    .line 731
    move-result v9

    .line 732
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 733
    .line 734
    .line 735
    move-result v7

    .line 736
    goto/16 :goto_a

    .line 737
    .line 738
    :pswitch_21
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v4

    .line 742
    check-cast v4, Ljava/util/List;

    .line 743
    .line 744
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->g(Ljava/util/List;)I

    .line 745
    .line 746
    .line 747
    move-result v4

    .line 748
    if-lez v4, :cond_7

    .line 749
    .line 750
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 751
    .line 752
    .line 753
    move-result v9

    .line 754
    invoke-static {v4, v9, v4, v7}, LHd/a;->a(IIII)I

    .line 755
    .line 756
    .line 757
    move-result v7

    .line 758
    goto/16 :goto_a

    .line 759
    .line 760
    :pswitch_22
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v4

    .line 764
    check-cast v4, Ljava/util/List;

    .line 765
    .line 766
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->p(ILjava/util/List;)I

    .line 767
    .line 768
    .line 769
    move-result v4

    .line 770
    goto/16 :goto_2

    .line 771
    .line 772
    :pswitch_23
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 773
    .line 774
    .line 775
    move-result-object v4

    .line 776
    check-cast v4, Ljava/util/List;

    .line 777
    .line 778
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->n(ILjava/util/List;)I

    .line 779
    .line 780
    .line 781
    move-result v4

    .line 782
    goto/16 :goto_2

    .line 783
    .line 784
    :pswitch_24
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v4

    .line 788
    check-cast v4, Ljava/util/List;

    .line 789
    .line 790
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->f(ILjava/util/List;)I

    .line 791
    .line 792
    .line 793
    move-result v4

    .line 794
    goto/16 :goto_2

    .line 795
    .line 796
    :pswitch_25
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 797
    .line 798
    .line 799
    move-result-object v4

    .line 800
    check-cast v4, Ljava/util/List;

    .line 801
    .line 802
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->d(ILjava/util/List;)I

    .line 803
    .line 804
    .line 805
    move-result v4

    .line 806
    goto/16 :goto_2

    .line 807
    .line 808
    :pswitch_26
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v4

    .line 812
    check-cast v4, Ljava/util/List;

    .line 813
    .line 814
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->b(ILjava/util/List;)I

    .line 815
    .line 816
    .line 817
    move-result v4

    .line 818
    goto/16 :goto_2

    .line 819
    .line 820
    :pswitch_27
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 821
    .line 822
    .line 823
    move-result-object v4

    .line 824
    check-cast v4, Ljava/util/List;

    .line 825
    .line 826
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->s(ILjava/util/List;)I

    .line 827
    .line 828
    .line 829
    move-result v4

    .line 830
    goto/16 :goto_2

    .line 831
    .line 832
    :pswitch_28
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v4

    .line 836
    check-cast v4, Ljava/util/List;

    .line 837
    .line 838
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->a(ILjava/util/List;)I

    .line 839
    .line 840
    .line 841
    move-result v4

    .line 842
    goto/16 :goto_2

    .line 843
    .line 844
    :pswitch_29
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v4

    .line 848
    check-cast v4, Ljava/util/List;

    .line 849
    .line 850
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 851
    .line 852
    .line 853
    move-result-object v9

    .line 854
    invoke-static {v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/g0;->m(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 855
    .line 856
    .line 857
    move-result v4

    .line 858
    goto/16 :goto_2

    .line 859
    .line 860
    :pswitch_2a
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 861
    .line 862
    .line 863
    move-result-object v4

    .line 864
    check-cast v4, Ljava/util/List;

    .line 865
    .line 866
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->r(ILjava/util/List;)I

    .line 867
    .line 868
    .line 869
    move-result v4

    .line 870
    goto/16 :goto_2

    .line 871
    .line 872
    :pswitch_2b
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    move-result-object v4

    .line 876
    check-cast v4, Ljava/util/List;

    .line 877
    .line 878
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 879
    .line 880
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 881
    .line 882
    .line 883
    move-result v4

    .line 884
    if-nez v4, :cond_5

    .line 885
    .line 886
    const/4 v9, 0x0

    .line 887
    goto/16 :goto_4

    .line 888
    .line 889
    :cond_5
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 890
    .line 891
    .line 892
    move-result v9

    .line 893
    add-int/2addr v9, v2

    .line 894
    mul-int/2addr v9, v4

    .line 895
    goto/16 :goto_4

    .line 896
    .line 897
    :pswitch_2c
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v4

    .line 901
    check-cast v4, Ljava/util/List;

    .line 902
    .line 903
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->d(ILjava/util/List;)I

    .line 904
    .line 905
    .line 906
    move-result v4

    .line 907
    goto/16 :goto_2

    .line 908
    .line 909
    :pswitch_2d
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 910
    .line 911
    .line 912
    move-result-object v4

    .line 913
    check-cast v4, Ljava/util/List;

    .line 914
    .line 915
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->f(ILjava/util/List;)I

    .line 916
    .line 917
    .line 918
    move-result v4

    .line 919
    goto/16 :goto_2

    .line 920
    .line 921
    :pswitch_2e
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object v4

    .line 925
    check-cast v4, Ljava/util/List;

    .line 926
    .line 927
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->h(ILjava/util/List;)I

    .line 928
    .line 929
    .line 930
    move-result v4

    .line 931
    goto/16 :goto_2

    .line 932
    .line 933
    :pswitch_2f
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 934
    .line 935
    .line 936
    move-result-object v4

    .line 937
    check-cast v4, Ljava/util/List;

    .line 938
    .line 939
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->u(ILjava/util/List;)I

    .line 940
    .line 941
    .line 942
    move-result v4

    .line 943
    goto/16 :goto_2

    .line 944
    .line 945
    :pswitch_30
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v4

    .line 949
    check-cast v4, Ljava/util/List;

    .line 950
    .line 951
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->j(ILjava/util/List;)I

    .line 952
    .line 953
    .line 954
    move-result v4

    .line 955
    goto/16 :goto_2

    .line 956
    .line 957
    :pswitch_31
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 958
    .line 959
    .line 960
    move-result-object v4

    .line 961
    check-cast v4, Ljava/util/List;

    .line 962
    .line 963
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->d(ILjava/util/List;)I

    .line 964
    .line 965
    .line 966
    move-result v4

    .line 967
    goto/16 :goto_2

    .line 968
    .line 969
    :pswitch_32
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 970
    .line 971
    .line 972
    move-result-object v4

    .line 973
    check-cast v4, Ljava/util/List;

    .line 974
    .line 975
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/g0;->f(ILjava/util/List;)I

    .line 976
    .line 977
    .line 978
    move-result v4

    .line 979
    goto/16 :goto_2

    .line 980
    .line 981
    :pswitch_33
    and-int v4, v8, v9

    .line 982
    .line 983
    if-eqz v4, :cond_7

    .line 984
    .line 985
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 986
    .line 987
    .line 988
    move-result-object v4

    .line 989
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 990
    .line 991
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 992
    .line 993
    .line 994
    move-result-object v9

    .line 995
    invoke-static {v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/k;->l1(ILcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 996
    .line 997
    .line 998
    move-result v4

    .line 999
    goto/16 :goto_2

    .line 1000
    .line 1001
    :pswitch_34
    and-int v4, v8, v9

    .line 1002
    .line 1003
    if-eqz v4, :cond_7

    .line 1004
    .line 1005
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1006
    .line 1007
    .line 1008
    move-result-wide v9

    .line 1009
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1010
    .line 1011
    .line 1012
    move-result v4

    .line 1013
    shl-long v11, v9, v2

    .line 1014
    .line 1015
    shr-long v9, v9, v16

    .line 1016
    .line 1017
    xor-long/2addr v9, v11

    .line 1018
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 1019
    .line 1020
    .line 1021
    move-result v9

    .line 1022
    goto/16 :goto_3

    .line 1023
    .line 1024
    :pswitch_35
    and-int v4, v8, v9

    .line 1025
    .line 1026
    if-eqz v4, :cond_7

    .line 1027
    .line 1028
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1029
    .line 1030
    .line 1031
    move-result v4

    .line 1032
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1033
    .line 1034
    .line 1035
    move-result v9

    .line 1036
    shl-int/lit8 v10, v4, 0x1

    .line 1037
    .line 1038
    shr-int/lit8 v4, v4, 0x1f

    .line 1039
    .line 1040
    xor-int/2addr v4, v10

    .line 1041
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->t1(I)I

    .line 1042
    .line 1043
    .line 1044
    move-result v4

    .line 1045
    goto/16 :goto_5

    .line 1046
    .line 1047
    :pswitch_36
    and-int/2addr v9, v8

    .line 1048
    if-eqz v9, :cond_7

    .line 1049
    .line 1050
    invoke-static {v11, v4, v7}, LA3/f;->a(III)I

    .line 1051
    .line 1052
    .line 1053
    move-result v7

    .line 1054
    goto/16 :goto_a

    .line 1055
    .line 1056
    :pswitch_37
    and-int v4, v8, v9

    .line 1057
    .line 1058
    if-eqz v4, :cond_7

    .line 1059
    .line 1060
    invoke-static {v11, v10, v7}, LA3/f;->a(III)I

    .line 1061
    .line 1062
    .line 1063
    move-result v7

    .line 1064
    goto/16 :goto_a

    .line 1065
    .line 1066
    :pswitch_38
    and-int v4, v8, v9

    .line 1067
    .line 1068
    if-eqz v4, :cond_7

    .line 1069
    .line 1070
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1071
    .line 1072
    .line 1073
    move-result v4

    .line 1074
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1075
    .line 1076
    .line 1077
    move-result v9

    .line 1078
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 1079
    .line 1080
    .line 1081
    move-result v4

    .line 1082
    goto/16 :goto_5

    .line 1083
    .line 1084
    :pswitch_39
    and-int v4, v8, v9

    .line 1085
    .line 1086
    if-eqz v4, :cond_7

    .line 1087
    .line 1088
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1089
    .line 1090
    .line 1091
    move-result v4

    .line 1092
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->r1(II)I

    .line 1093
    .line 1094
    .line 1095
    move-result v4

    .line 1096
    goto/16 :goto_2

    .line 1097
    .line 1098
    :pswitch_3a
    and-int v4, v8, v9

    .line 1099
    .line 1100
    if-eqz v4, :cond_7

    .line 1101
    .line 1102
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v4

    .line 1106
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1107
    .line 1108
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 1109
    .line 1110
    .line 1111
    move-result v4

    .line 1112
    goto/16 :goto_2

    .line 1113
    .line 1114
    :pswitch_3b
    and-int v4, v8, v9

    .line 1115
    .line 1116
    if-eqz v4, :cond_7

    .line 1117
    .line 1118
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v4

    .line 1122
    invoke-virtual {v0, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v9

    .line 1126
    invoke-static {v11, v4, v9}, Lcom/google/crypto/tink/shaded/protobuf/g0;->l(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 1127
    .line 1128
    .line 1129
    move-result v4

    .line 1130
    goto/16 :goto_2

    .line 1131
    .line 1132
    :pswitch_3c
    and-int v4, v8, v9

    .line 1133
    .line 1134
    if-eqz v4, :cond_7

    .line 1135
    .line 1136
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v4

    .line 1140
    instance-of v9, v4, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1141
    .line 1142
    if-eqz v9, :cond_6

    .line 1143
    .line 1144
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1145
    .line 1146
    invoke-static {v11, v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 1147
    .line 1148
    .line 1149
    move-result v4

    .line 1150
    goto/16 :goto_6

    .line 1151
    .line 1152
    :cond_6
    check-cast v4, Ljava/lang/String;

    .line 1153
    .line 1154
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1155
    .line 1156
    .line 1157
    move-result v9

    .line 1158
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->o1(Ljava/lang/String;)I

    .line 1159
    .line 1160
    .line 1161
    move-result v4

    .line 1162
    goto/16 :goto_7

    .line 1163
    .line 1164
    :pswitch_3d
    and-int v4, v8, v9

    .line 1165
    .line 1166
    if-eqz v4, :cond_7

    .line 1167
    .line 1168
    invoke-static {v11, v2, v7}, LA3/f;->a(III)I

    .line 1169
    .line 1170
    .line 1171
    move-result v7

    .line 1172
    goto :goto_a

    .line 1173
    :pswitch_3e
    and-int v4, v8, v9

    .line 1174
    .line 1175
    if-eqz v4, :cond_7

    .line 1176
    .line 1177
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->j1(I)I

    .line 1178
    .line 1179
    .line 1180
    move-result v4

    .line 1181
    goto/16 :goto_2

    .line 1182
    .line 1183
    :pswitch_3f
    and-int v4, v8, v9

    .line 1184
    .line 1185
    if-eqz v4, :cond_7

    .line 1186
    .line 1187
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->k1(I)I

    .line 1188
    .line 1189
    .line 1190
    move-result v4

    .line 1191
    goto/16 :goto_2

    .line 1192
    .line 1193
    :pswitch_40
    and-int v4, v8, v9

    .line 1194
    .line 1195
    if-eqz v4, :cond_7

    .line 1196
    .line 1197
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1198
    .line 1199
    .line 1200
    move-result v4

    .line 1201
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1202
    .line 1203
    .line 1204
    move-result v9

    .line 1205
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 1206
    .line 1207
    .line 1208
    move-result v4

    .line 1209
    goto/16 :goto_5

    .line 1210
    .line 1211
    :pswitch_41
    and-int v4, v8, v9

    .line 1212
    .line 1213
    if-eqz v4, :cond_7

    .line 1214
    .line 1215
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1216
    .line 1217
    .line 1218
    move-result-wide v9

    .line 1219
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1220
    .line 1221
    .line 1222
    move-result v4

    .line 1223
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 1224
    .line 1225
    .line 1226
    move-result v9

    .line 1227
    goto/16 :goto_3

    .line 1228
    .line 1229
    :pswitch_42
    and-int v4, v8, v9

    .line 1230
    .line 1231
    if-eqz v4, :cond_7

    .line 1232
    .line 1233
    invoke-virtual {v3, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1234
    .line 1235
    .line 1236
    move-result-wide v9

    .line 1237
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1238
    .line 1239
    .line 1240
    move-result v4

    .line 1241
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 1242
    .line 1243
    .line 1244
    move-result v9

    .line 1245
    goto/16 :goto_3

    .line 1246
    .line 1247
    :pswitch_43
    and-int v4, v8, v9

    .line 1248
    .line 1249
    if-eqz v4, :cond_7

    .line 1250
    .line 1251
    invoke-static {v11, v10, v7}, LA3/f;->a(III)I

    .line 1252
    .line 1253
    .line 1254
    move-result v7

    .line 1255
    goto :goto_a

    .line 1256
    :pswitch_44
    and-int/2addr v9, v8

    .line 1257
    if-eqz v9, :cond_7

    .line 1258
    .line 1259
    invoke-static {v11, v4, v7}, LA3/f;->a(III)I

    .line 1260
    .line 1261
    .line 1262
    move-result v7

    .line 1263
    :cond_7
    :goto_a
    add-int/lit8 v6, v6, 0x3

    .line 1264
    .line 1265
    goto/16 :goto_0

    .line 1266
    .line 1267
    :cond_8
    iget-object v3, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 1268
    .line 1269
    invoke-virtual {v3, v1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v4

    .line 1273
    invoke-virtual {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/l0;->h(Ljava/lang/Object;)I

    .line 1274
    .line 1275
    .line 1276
    move-result v3

    .line 1277
    add-int/2addr v3, v7

    .line 1278
    iget-boolean v4, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 1279
    .line 1280
    if-eqz v4, :cond_b

    .line 1281
    .line 1282
    iget-object v0, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 1283
    .line 1284
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/p;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v0

    .line 1288
    const/4 v4, 0x0

    .line 1289
    const/4 v15, 0x0

    .line 1290
    :goto_b
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/s;->a:Lcom/google/crypto/tink/shaded/protobuf/h0;

    .line 1291
    .line 1292
    iget-object v5, v1, Lcom/google/crypto/tink/shaded/protobuf/i0;->b:Ljava/util/List;

    .line 1293
    .line 1294
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1295
    .line 1296
    .line 1297
    move-result v5

    .line 1298
    if-ge v4, v5, :cond_9

    .line 1299
    .line 1300
    invoke-virtual {v1, v4}, Lcom/google/crypto/tink/shaded/protobuf/i0;->c(I)Ljava/util/Map$Entry;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v1

    .line 1304
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v5

    .line 1308
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/s$b;

    .line 1309
    .line 1310
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v1

    .line 1314
    invoke-static {v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/s;->b(Lcom/google/crypto/tink/shaded/protobuf/s$b;Ljava/lang/Object;)I

    .line 1315
    .line 1316
    .line 1317
    move-result v1

    .line 1318
    add-int/2addr v15, v1

    .line 1319
    add-int/2addr v4, v2

    .line 1320
    goto :goto_b

    .line 1321
    :cond_9
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i0;->d()Ljava/lang/Iterable;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v0

    .line 1325
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v0

    .line 1329
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1330
    .line 1331
    .line 1332
    move-result v1

    .line 1333
    if-eqz v1, :cond_a

    .line 1334
    .line 1335
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v1

    .line 1339
    check-cast v1, Ljava/util/Map$Entry;

    .line 1340
    .line 1341
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v2

    .line 1345
    check-cast v2, Lcom/google/crypto/tink/shaded/protobuf/s$b;

    .line 1346
    .line 1347
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    invoke-static {v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/s;->b(Lcom/google/crypto/tink/shaded/protobuf/s$b;Ljava/lang/Object;)I

    .line 1352
    .line 1353
    .line 1354
    move-result v1

    .line 1355
    add-int/2addr v15, v1

    .line 1356
    goto :goto_c

    .line 1357
    :cond_a
    add-int/2addr v3, v15

    .line 1358
    :cond_b
    return v3

    .line 1359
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

.method public final r(Lcom/google/crypto/tink/shaded/protobuf/a;)I
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/T;->r:Lsun/misc/Unsafe;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    move v4, v3

    .line 7
    :goto_0
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 8
    .line 9
    array-length v6, v5

    .line 10
    if-ge v3, v6, :cond_7

    .line 11
    .line 12
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    aget v8, v5, v3

    .line 21
    .line 22
    const v9, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr v6, v9

    .line 26
    int-to-long v9, v6

    .line 27
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/t;->DOUBLE_LIST_PACKED:Lcom/google/crypto/tink/shaded/protobuf/t;

    .line 28
    .line 29
    invoke-virtual {v6}, Lcom/google/crypto/tink/shaded/protobuf/t;->a()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-lt v7, v6, :cond_0

    .line 34
    .line 35
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/t;->SINT64_LIST_PACKED:Lcom/google/crypto/tink/shaded/protobuf/t;

    .line 36
    .line 37
    invoke-virtual {v6}, Lcom/google/crypto/tink/shaded/protobuf/t;->a()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-gt v7, v6, :cond_0

    .line 42
    .line 43
    add-int/lit8 v6, v3, 0x2

    .line 44
    .line 45
    aget v5, v5, v6

    .line 46
    .line 47
    :cond_0
    const/16 v5, 0x3f

    .line 48
    .line 49
    const/4 v6, 0x4

    .line 50
    const/16 v11, 0x8

    .line 51
    .line 52
    packed-switch v7, :pswitch_data_0

    .line 53
    .line 54
    .line 55
    goto/16 :goto_a

    .line 56
    .line 57
    :pswitch_0
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_6

    .line 62
    .line 63
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 64
    .line 65
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 70
    .line 71
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-static {v8, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->l1(ILcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    :goto_1
    add-int/2addr v4, v5

    .line 80
    goto/16 :goto_a

    .line 81
    .line 82
    :pswitch_1
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-eqz v6, :cond_6

    .line 87
    .line 88
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 89
    .line 90
    .line 91
    move-result-wide v6

    .line 92
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    shl-long v9, v6, v0

    .line 97
    .line 98
    shr-long v5, v6, v5

    .line 99
    .line 100
    xor-long/2addr v5, v9

    .line 101
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    :goto_2
    add-int/2addr v5, v8

    .line 106
    goto :goto_1

    .line 107
    :pswitch_2
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-eqz v5, :cond_6

    .line 112
    .line 113
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    shl-int/lit8 v7, v5, 0x1

    .line 122
    .line 123
    shr-int/lit8 v5, v5, 0x1f

    .line 124
    .line 125
    xor-int/2addr v5, v7

    .line 126
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->t1(I)I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    :goto_3
    add-int/2addr v5, v6

    .line 131
    goto :goto_1

    .line 132
    :pswitch_3
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-eqz v5, :cond_6

    .line 137
    .line 138
    invoke-static {v8, v11, v4}, LA3/f;->a(III)I

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    goto/16 :goto_a

    .line 143
    .line 144
    :pswitch_4
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_6

    .line 149
    .line 150
    invoke-static {v8, v6, v4}, LA3/f;->a(III)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    goto/16 :goto_a

    .line 155
    .line 156
    :pswitch_5
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-eqz v5, :cond_6

    .line 161
    .line 162
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    goto :goto_3

    .line 175
    :pswitch_6
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v5

    .line 179
    if-eqz v5, :cond_6

    .line 180
    .line 181
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->r1(II)I

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    goto :goto_1

    .line 190
    :pswitch_7
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-eqz v5, :cond_6

    .line 195
    .line 196
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 197
    .line 198
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 203
    .line 204
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :pswitch_8
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    if-eqz v5, :cond_6

    .line 215
    .line 216
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 217
    .line 218
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    invoke-static {v8, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/g0;->l(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    goto/16 :goto_1

    .line 231
    .line 232
    :pswitch_9
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-eqz v5, :cond_6

    .line 237
    .line 238
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 239
    .line 240
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    instance-of v6, v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 245
    .line 246
    if-eqz v6, :cond_1

    .line 247
    .line 248
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 249
    .line 250
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    :goto_4
    add-int/2addr v5, v4

    .line 255
    move v4, v5

    .line 256
    goto/16 :goto_a

    .line 257
    .line 258
    :cond_1
    check-cast v5, Ljava/lang/String;

    .line 259
    .line 260
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->o1(Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    :goto_5
    add-int/2addr v5, v6

    .line 269
    goto :goto_4

    .line 270
    :pswitch_a
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    if-eqz v5, :cond_6

    .line 275
    .line 276
    invoke-static {v8, v0, v4}, LA3/f;->a(III)I

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    goto/16 :goto_a

    .line 281
    .line 282
    :pswitch_b
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    if-eqz v5, :cond_6

    .line 287
    .line 288
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->j1(I)I

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    goto/16 :goto_1

    .line 293
    .line 294
    :pswitch_c
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v5

    .line 298
    if-eqz v5, :cond_6

    .line 299
    .line 300
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->k1(I)I

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :pswitch_d
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    if-eqz v5, :cond_6

    .line 311
    .line 312
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->C(JLjava/lang/Object;)I

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 317
    .line 318
    .line 319
    move-result v6

    .line 320
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    goto/16 :goto_3

    .line 325
    .line 326
    :pswitch_e
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    if-eqz v5, :cond_6

    .line 331
    .line 332
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 333
    .line 334
    .line 335
    move-result-wide v5

    .line 336
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 337
    .line 338
    .line 339
    move-result v7

    .line 340
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    :goto_6
    add-int/2addr v5, v7

    .line 345
    goto/16 :goto_1

    .line 346
    .line 347
    :pswitch_f
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    if-eqz v5, :cond_6

    .line 352
    .line 353
    invoke-static {v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(JLjava/lang/Object;)J

    .line 354
    .line 355
    .line 356
    move-result-wide v5

    .line 357
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 358
    .line 359
    .line 360
    move-result v7

    .line 361
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    goto :goto_6

    .line 366
    :pswitch_10
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    if-eqz v5, :cond_6

    .line 371
    .line 372
    invoke-static {v8, v6, v4}, LA3/f;->a(III)I

    .line 373
    .line 374
    .line 375
    move-result v4

    .line 376
    goto/16 :goto_a

    .line 377
    .line 378
    :pswitch_11
    invoke-virtual {p0, v8, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    if-eqz v5, :cond_6

    .line 383
    .line 384
    invoke-static {v8, v11, v4}, LA3/f;->a(III)I

    .line 385
    .line 386
    .line 387
    move-result v4

    .line 388
    goto/16 :goto_a

    .line 389
    .line 390
    :pswitch_12
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 391
    .line 392
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v6

    .line 400
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 401
    .line 402
    invoke-interface {v7, v5, v8, v6}, Lcom/google/crypto/tink/shaded/protobuf/K;->f(Ljava/lang/Object;ILjava/lang/Object;)I

    .line 403
    .line 404
    .line 405
    move-result v5

    .line 406
    goto/16 :goto_1

    .line 407
    .line 408
    :pswitch_13
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 409
    .line 410
    .line 411
    move-result-object v5

    .line 412
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 413
    .line 414
    .line 415
    move-result-object v6

    .line 416
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 417
    .line 418
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 419
    .line 420
    .line 421
    move-result v7

    .line 422
    if-nez v7, :cond_2

    .line 423
    .line 424
    move v10, v2

    .line 425
    goto :goto_8

    .line 426
    :cond_2
    move v9, v2

    .line 427
    move v10, v9

    .line 428
    :goto_7
    if-ge v9, v7, :cond_3

    .line 429
    .line 430
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v11

    .line 434
    check-cast v11, Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 435
    .line 436
    invoke-static {v8, v11, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->l1(ILcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 437
    .line 438
    .line 439
    move-result v11

    .line 440
    add-int/2addr v10, v11

    .line 441
    add-int/2addr v9, v0

    .line 442
    goto :goto_7

    .line 443
    :cond_3
    :goto_8
    add-int/2addr v4, v10

    .line 444
    goto/16 :goto_a

    .line 445
    .line 446
    :pswitch_14
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v5

    .line 450
    check-cast v5, Ljava/util/List;

    .line 451
    .line 452
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->q(Ljava/util/List;)I

    .line 453
    .line 454
    .line 455
    move-result v5

    .line 456
    if-lez v5, :cond_6

    .line 457
    .line 458
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 459
    .line 460
    .line 461
    move-result v6

    .line 462
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    goto/16 :goto_a

    .line 467
    .line 468
    :pswitch_15
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v5

    .line 472
    check-cast v5, Ljava/util/List;

    .line 473
    .line 474
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->o(Ljava/util/List;)I

    .line 475
    .line 476
    .line 477
    move-result v5

    .line 478
    if-lez v5, :cond_6

    .line 479
    .line 480
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 481
    .line 482
    .line 483
    move-result v6

    .line 484
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    goto/16 :goto_a

    .line 489
    .line 490
    :pswitch_16
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v5

    .line 494
    check-cast v5, Ljava/util/List;

    .line 495
    .line 496
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->g(Ljava/util/List;)I

    .line 497
    .line 498
    .line 499
    move-result v5

    .line 500
    if-lez v5, :cond_6

    .line 501
    .line 502
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 503
    .line 504
    .line 505
    move-result v6

    .line 506
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 507
    .line 508
    .line 509
    move-result v4

    .line 510
    goto/16 :goto_a

    .line 511
    .line 512
    :pswitch_17
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v5

    .line 516
    check-cast v5, Ljava/util/List;

    .line 517
    .line 518
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->e(Ljava/util/List;)I

    .line 519
    .line 520
    .line 521
    move-result v5

    .line 522
    if-lez v5, :cond_6

    .line 523
    .line 524
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 525
    .line 526
    .line 527
    move-result v6

    .line 528
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    goto/16 :goto_a

    .line 533
    .line 534
    :pswitch_18
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v5

    .line 538
    check-cast v5, Ljava/util/List;

    .line 539
    .line 540
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->c(Ljava/util/List;)I

    .line 541
    .line 542
    .line 543
    move-result v5

    .line 544
    if-lez v5, :cond_6

    .line 545
    .line 546
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 547
    .line 548
    .line 549
    move-result v6

    .line 550
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 551
    .line 552
    .line 553
    move-result v4

    .line 554
    goto/16 :goto_a

    .line 555
    .line 556
    :pswitch_19
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v5

    .line 560
    check-cast v5, Ljava/util/List;

    .line 561
    .line 562
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->t(Ljava/util/List;)I

    .line 563
    .line 564
    .line 565
    move-result v5

    .line 566
    if-lez v5, :cond_6

    .line 567
    .line 568
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 569
    .line 570
    .line 571
    move-result v6

    .line 572
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 573
    .line 574
    .line 575
    move-result v4

    .line 576
    goto/16 :goto_a

    .line 577
    .line 578
    :pswitch_1a
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    check-cast v5, Ljava/util/List;

    .line 583
    .line 584
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 585
    .line 586
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 587
    .line 588
    .line 589
    move-result v5

    .line 590
    if-lez v5, :cond_6

    .line 591
    .line 592
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 593
    .line 594
    .line 595
    move-result v6

    .line 596
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 597
    .line 598
    .line 599
    move-result v4

    .line 600
    goto/16 :goto_a

    .line 601
    .line 602
    :pswitch_1b
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v5

    .line 606
    check-cast v5, Ljava/util/List;

    .line 607
    .line 608
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->e(Ljava/util/List;)I

    .line 609
    .line 610
    .line 611
    move-result v5

    .line 612
    if-lez v5, :cond_6

    .line 613
    .line 614
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 619
    .line 620
    .line 621
    move-result v4

    .line 622
    goto/16 :goto_a

    .line 623
    .line 624
    :pswitch_1c
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v5

    .line 628
    check-cast v5, Ljava/util/List;

    .line 629
    .line 630
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->g(Ljava/util/List;)I

    .line 631
    .line 632
    .line 633
    move-result v5

    .line 634
    if-lez v5, :cond_6

    .line 635
    .line 636
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 637
    .line 638
    .line 639
    move-result v6

    .line 640
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 641
    .line 642
    .line 643
    move-result v4

    .line 644
    goto/16 :goto_a

    .line 645
    .line 646
    :pswitch_1d
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v5

    .line 650
    check-cast v5, Ljava/util/List;

    .line 651
    .line 652
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->i(Ljava/util/List;)I

    .line 653
    .line 654
    .line 655
    move-result v5

    .line 656
    if-lez v5, :cond_6

    .line 657
    .line 658
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 659
    .line 660
    .line 661
    move-result v6

    .line 662
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 663
    .line 664
    .line 665
    move-result v4

    .line 666
    goto/16 :goto_a

    .line 667
    .line 668
    :pswitch_1e
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v5

    .line 672
    check-cast v5, Ljava/util/List;

    .line 673
    .line 674
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->v(Ljava/util/List;)I

    .line 675
    .line 676
    .line 677
    move-result v5

    .line 678
    if-lez v5, :cond_6

    .line 679
    .line 680
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 681
    .line 682
    .line 683
    move-result v6

    .line 684
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 685
    .line 686
    .line 687
    move-result v4

    .line 688
    goto/16 :goto_a

    .line 689
    .line 690
    :pswitch_1f
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v5

    .line 694
    check-cast v5, Ljava/util/List;

    .line 695
    .line 696
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->k(Ljava/util/List;)I

    .line 697
    .line 698
    .line 699
    move-result v5

    .line 700
    if-lez v5, :cond_6

    .line 701
    .line 702
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 703
    .line 704
    .line 705
    move-result v6

    .line 706
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 707
    .line 708
    .line 709
    move-result v4

    .line 710
    goto/16 :goto_a

    .line 711
    .line 712
    :pswitch_20
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 713
    .line 714
    .line 715
    move-result-object v5

    .line 716
    check-cast v5, Ljava/util/List;

    .line 717
    .line 718
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->e(Ljava/util/List;)I

    .line 719
    .line 720
    .line 721
    move-result v5

    .line 722
    if-lez v5, :cond_6

    .line 723
    .line 724
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 725
    .line 726
    .line 727
    move-result v6

    .line 728
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 729
    .line 730
    .line 731
    move-result v4

    .line 732
    goto/16 :goto_a

    .line 733
    .line 734
    :pswitch_21
    invoke-virtual {v1, p1, v9, v10}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v5

    .line 738
    check-cast v5, Ljava/util/List;

    .line 739
    .line 740
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->g(Ljava/util/List;)I

    .line 741
    .line 742
    .line 743
    move-result v5

    .line 744
    if-lez v5, :cond_6

    .line 745
    .line 746
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 747
    .line 748
    .line 749
    move-result v6

    .line 750
    invoke-static {v5, v6, v5, v4}, LHd/a;->a(IIII)I

    .line 751
    .line 752
    .line 753
    move-result v4

    .line 754
    goto/16 :goto_a

    .line 755
    .line 756
    :pswitch_22
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 757
    .line 758
    .line 759
    move-result-object v5

    .line 760
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->p(ILjava/util/List;)I

    .line 761
    .line 762
    .line 763
    move-result v5

    .line 764
    goto/16 :goto_1

    .line 765
    .line 766
    :pswitch_23
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 767
    .line 768
    .line 769
    move-result-object v5

    .line 770
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->n(ILjava/util/List;)I

    .line 771
    .line 772
    .line 773
    move-result v5

    .line 774
    goto/16 :goto_1

    .line 775
    .line 776
    :pswitch_24
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 777
    .line 778
    .line 779
    move-result-object v5

    .line 780
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->f(ILjava/util/List;)I

    .line 781
    .line 782
    .line 783
    move-result v5

    .line 784
    goto/16 :goto_1

    .line 785
    .line 786
    :pswitch_25
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 787
    .line 788
    .line 789
    move-result-object v5

    .line 790
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->d(ILjava/util/List;)I

    .line 791
    .line 792
    .line 793
    move-result v5

    .line 794
    goto/16 :goto_1

    .line 795
    .line 796
    :pswitch_26
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 797
    .line 798
    .line 799
    move-result-object v5

    .line 800
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->b(ILjava/util/List;)I

    .line 801
    .line 802
    .line 803
    move-result v5

    .line 804
    goto/16 :goto_1

    .line 805
    .line 806
    :pswitch_27
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 807
    .line 808
    .line 809
    move-result-object v5

    .line 810
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->s(ILjava/util/List;)I

    .line 811
    .line 812
    .line 813
    move-result v5

    .line 814
    goto/16 :goto_1

    .line 815
    .line 816
    :pswitch_28
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 817
    .line 818
    .line 819
    move-result-object v5

    .line 820
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->a(ILjava/util/List;)I

    .line 821
    .line 822
    .line 823
    move-result v5

    .line 824
    goto/16 :goto_1

    .line 825
    .line 826
    :pswitch_29
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 827
    .line 828
    .line 829
    move-result-object v5

    .line 830
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 831
    .line 832
    .line 833
    move-result-object v6

    .line 834
    invoke-static {v8, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/g0;->m(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 835
    .line 836
    .line 837
    move-result v5

    .line 838
    goto/16 :goto_1

    .line 839
    .line 840
    :pswitch_2a
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 841
    .line 842
    .line 843
    move-result-object v5

    .line 844
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->r(ILjava/util/List;)I

    .line 845
    .line 846
    .line 847
    move-result v5

    .line 848
    goto/16 :goto_1

    .line 849
    .line 850
    :pswitch_2b
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 851
    .line 852
    .line 853
    move-result-object v5

    .line 854
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/g0;->a:Ljava/lang/Class;

    .line 855
    .line 856
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 857
    .line 858
    .line 859
    move-result v5

    .line 860
    if-nez v5, :cond_4

    .line 861
    .line 862
    move v6, v2

    .line 863
    goto :goto_9

    .line 864
    :cond_4
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 865
    .line 866
    .line 867
    move-result v6

    .line 868
    add-int/2addr v6, v0

    .line 869
    mul-int/2addr v6, v5

    .line 870
    :goto_9
    add-int/2addr v4, v6

    .line 871
    goto/16 :goto_a

    .line 872
    .line 873
    :pswitch_2c
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 874
    .line 875
    .line 876
    move-result-object v5

    .line 877
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->d(ILjava/util/List;)I

    .line 878
    .line 879
    .line 880
    move-result v5

    .line 881
    goto/16 :goto_1

    .line 882
    .line 883
    :pswitch_2d
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 884
    .line 885
    .line 886
    move-result-object v5

    .line 887
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->f(ILjava/util/List;)I

    .line 888
    .line 889
    .line 890
    move-result v5

    .line 891
    goto/16 :goto_1

    .line 892
    .line 893
    :pswitch_2e
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 894
    .line 895
    .line 896
    move-result-object v5

    .line 897
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->h(ILjava/util/List;)I

    .line 898
    .line 899
    .line 900
    move-result v5

    .line 901
    goto/16 :goto_1

    .line 902
    .line 903
    :pswitch_2f
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 904
    .line 905
    .line 906
    move-result-object v5

    .line 907
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->u(ILjava/util/List;)I

    .line 908
    .line 909
    .line 910
    move-result v5

    .line 911
    goto/16 :goto_1

    .line 912
    .line 913
    :pswitch_30
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 914
    .line 915
    .line 916
    move-result-object v5

    .line 917
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->j(ILjava/util/List;)I

    .line 918
    .line 919
    .line 920
    move-result v5

    .line 921
    goto/16 :goto_1

    .line 922
    .line 923
    :pswitch_31
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 924
    .line 925
    .line 926
    move-result-object v5

    .line 927
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->d(ILjava/util/List;)I

    .line 928
    .line 929
    .line 930
    move-result v5

    .line 931
    goto/16 :goto_1

    .line 932
    .line 933
    :pswitch_32
    invoke-static {p1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Lcom/google/crypto/tink/shaded/protobuf/a;J)Ljava/util/List;

    .line 934
    .line 935
    .line 936
    move-result-object v5

    .line 937
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/g0;->f(ILjava/util/List;)I

    .line 938
    .line 939
    .line 940
    move-result v5

    .line 941
    goto/16 :goto_1

    .line 942
    .line 943
    :pswitch_33
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 944
    .line 945
    .line 946
    move-result v5

    .line 947
    if-eqz v5, :cond_6

    .line 948
    .line 949
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 950
    .line 951
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 952
    .line 953
    .line 954
    move-result-object v5

    .line 955
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 956
    .line 957
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 958
    .line 959
    .line 960
    move-result-object v6

    .line 961
    invoke-static {v8, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->l1(ILcom/google/crypto/tink/shaded/protobuf/P;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 962
    .line 963
    .line 964
    move-result v5

    .line 965
    goto/16 :goto_1

    .line 966
    .line 967
    :pswitch_34
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 968
    .line 969
    .line 970
    move-result v6

    .line 971
    if-eqz v6, :cond_6

    .line 972
    .line 973
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 974
    .line 975
    invoke-virtual {v6, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 976
    .line 977
    .line 978
    move-result-wide v6

    .line 979
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 980
    .line 981
    .line 982
    move-result v8

    .line 983
    shl-long v9, v6, v0

    .line 984
    .line 985
    shr-long v5, v6, v5

    .line 986
    .line 987
    xor-long/2addr v5, v9

    .line 988
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 989
    .line 990
    .line 991
    move-result v5

    .line 992
    goto/16 :goto_2

    .line 993
    .line 994
    :pswitch_35
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 995
    .line 996
    .line 997
    move-result v5

    .line 998
    if-eqz v5, :cond_6

    .line 999
    .line 1000
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1001
    .line 1002
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1003
    .line 1004
    .line 1005
    move-result v5

    .line 1006
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1007
    .line 1008
    .line 1009
    move-result v6

    .line 1010
    shl-int/lit8 v7, v5, 0x1

    .line 1011
    .line 1012
    shr-int/lit8 v5, v5, 0x1f

    .line 1013
    .line 1014
    xor-int/2addr v5, v7

    .line 1015
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->t1(I)I

    .line 1016
    .line 1017
    .line 1018
    move-result v5

    .line 1019
    goto/16 :goto_3

    .line 1020
    .line 1021
    :pswitch_36
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v5

    .line 1025
    if-eqz v5, :cond_6

    .line 1026
    .line 1027
    invoke-static {v8, v11, v4}, LA3/f;->a(III)I

    .line 1028
    .line 1029
    .line 1030
    move-result v4

    .line 1031
    goto/16 :goto_a

    .line 1032
    .line 1033
    :pswitch_37
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1034
    .line 1035
    .line 1036
    move-result v5

    .line 1037
    if-eqz v5, :cond_6

    .line 1038
    .line 1039
    invoke-static {v8, v6, v4}, LA3/f;->a(III)I

    .line 1040
    .line 1041
    .line 1042
    move-result v4

    .line 1043
    goto/16 :goto_a

    .line 1044
    .line 1045
    :pswitch_38
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1046
    .line 1047
    .line 1048
    move-result v5

    .line 1049
    if-eqz v5, :cond_6

    .line 1050
    .line 1051
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1052
    .line 1053
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1054
    .line 1055
    .line 1056
    move-result v5

    .line 1057
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1058
    .line 1059
    .line 1060
    move-result v6

    .line 1061
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 1062
    .line 1063
    .line 1064
    move-result v5

    .line 1065
    goto/16 :goto_3

    .line 1066
    .line 1067
    :pswitch_39
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1068
    .line 1069
    .line 1070
    move-result v5

    .line 1071
    if-eqz v5, :cond_6

    .line 1072
    .line 1073
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1074
    .line 1075
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1076
    .line 1077
    .line 1078
    move-result v5

    .line 1079
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->r1(II)I

    .line 1080
    .line 1081
    .line 1082
    move-result v5

    .line 1083
    goto/16 :goto_1

    .line 1084
    .line 1085
    :pswitch_3a
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v5

    .line 1089
    if-eqz v5, :cond_6

    .line 1090
    .line 1091
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1092
    .line 1093
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v5

    .line 1097
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1098
    .line 1099
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 1100
    .line 1101
    .line 1102
    move-result v5

    .line 1103
    goto/16 :goto_1

    .line 1104
    .line 1105
    :pswitch_3b
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1106
    .line 1107
    .line 1108
    move-result v5

    .line 1109
    if-eqz v5, :cond_6

    .line 1110
    .line 1111
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1112
    .line 1113
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v5

    .line 1117
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v6

    .line 1121
    invoke-static {v8, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/g0;->l(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/f0;)I

    .line 1122
    .line 1123
    .line 1124
    move-result v5

    .line 1125
    goto/16 :goto_1

    .line 1126
    .line 1127
    :pswitch_3c
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1128
    .line 1129
    .line 1130
    move-result v5

    .line 1131
    if-eqz v5, :cond_6

    .line 1132
    .line 1133
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1134
    .line 1135
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v5

    .line 1139
    instance-of v6, v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1140
    .line 1141
    if-eqz v6, :cond_5

    .line 1142
    .line 1143
    check-cast v5, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1144
    .line 1145
    invoke-static {v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->h1(ILcom/google/crypto/tink/shaded/protobuf/h;)I

    .line 1146
    .line 1147
    .line 1148
    move-result v5

    .line 1149
    goto/16 :goto_4

    .line 1150
    .line 1151
    :cond_5
    check-cast v5, Ljava/lang/String;

    .line 1152
    .line 1153
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1154
    .line 1155
    .line 1156
    move-result v6

    .line 1157
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->o1(Ljava/lang/String;)I

    .line 1158
    .line 1159
    .line 1160
    move-result v5

    .line 1161
    goto/16 :goto_5

    .line 1162
    .line 1163
    :pswitch_3d
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1164
    .line 1165
    .line 1166
    move-result v5

    .line 1167
    if-eqz v5, :cond_6

    .line 1168
    .line 1169
    invoke-static {v8, v0, v4}, LA3/f;->a(III)I

    .line 1170
    .line 1171
    .line 1172
    move-result v4

    .line 1173
    goto/16 :goto_a

    .line 1174
    .line 1175
    :pswitch_3e
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1176
    .line 1177
    .line 1178
    move-result v5

    .line 1179
    if-eqz v5, :cond_6

    .line 1180
    .line 1181
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->j1(I)I

    .line 1182
    .line 1183
    .line 1184
    move-result v5

    .line 1185
    goto/16 :goto_1

    .line 1186
    .line 1187
    :pswitch_3f
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1188
    .line 1189
    .line 1190
    move-result v5

    .line 1191
    if-eqz v5, :cond_6

    .line 1192
    .line 1193
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->k1(I)I

    .line 1194
    .line 1195
    .line 1196
    move-result v5

    .line 1197
    goto/16 :goto_1

    .line 1198
    .line 1199
    :pswitch_40
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1200
    .line 1201
    .line 1202
    move-result v5

    .line 1203
    if-eqz v5, :cond_6

    .line 1204
    .line 1205
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1206
    .line 1207
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1208
    .line 1209
    .line 1210
    move-result v5

    .line 1211
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1212
    .line 1213
    .line 1214
    move-result v6

    .line 1215
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/k;->m1(I)I

    .line 1216
    .line 1217
    .line 1218
    move-result v5

    .line 1219
    goto/16 :goto_3

    .line 1220
    .line 1221
    :pswitch_41
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1222
    .line 1223
    .line 1224
    move-result v5

    .line 1225
    if-eqz v5, :cond_6

    .line 1226
    .line 1227
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1228
    .line 1229
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1230
    .line 1231
    .line 1232
    move-result-wide v5

    .line 1233
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1234
    .line 1235
    .line 1236
    move-result v7

    .line 1237
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 1238
    .line 1239
    .line 1240
    move-result v5

    .line 1241
    goto/16 :goto_6

    .line 1242
    .line 1243
    :pswitch_42
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1244
    .line 1245
    .line 1246
    move-result v5

    .line 1247
    if-eqz v5, :cond_6

    .line 1248
    .line 1249
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1250
    .line 1251
    invoke-virtual {v5, v9, v10, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1252
    .line 1253
    .line 1254
    move-result-wide v5

    .line 1255
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 1256
    .line 1257
    .line 1258
    move-result v7

    .line 1259
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/k;->u1(J)I

    .line 1260
    .line 1261
    .line 1262
    move-result v5

    .line 1263
    goto/16 :goto_6

    .line 1264
    .line 1265
    :pswitch_43
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1266
    .line 1267
    .line 1268
    move-result v5

    .line 1269
    if-eqz v5, :cond_6

    .line 1270
    .line 1271
    invoke-static {v8, v6, v4}, LA3/f;->a(III)I

    .line 1272
    .line 1273
    .line 1274
    move-result v4

    .line 1275
    goto :goto_a

    .line 1276
    :pswitch_44
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1277
    .line 1278
    .line 1279
    move-result v5

    .line 1280
    if-eqz v5, :cond_6

    .line 1281
    .line 1282
    invoke-static {v8, v11, v4}, LA3/f;->a(III)I

    .line 1283
    .line 1284
    .line 1285
    move-result v4

    .line 1286
    :cond_6
    :goto_a
    add-int/lit8 v3, v3, 0x3

    .line 1287
    .line 1288
    goto/16 :goto_0

    .line 1289
    .line 1290
    :cond_7
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/l0;

    .line 1291
    .line 1292
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->g(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 1293
    .line 1294
    .line 1295
    move-result-object p1

    .line 1296
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l0;->h(Ljava/lang/Object;)I

    .line 1297
    .line 1298
    .line 1299
    move-result p0

    .line 1300
    add-int/2addr p0, v4

    .line 1301
    return p0

    .line 1302
    nop

    .line 1303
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

.method public final s(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:Z

    .line 2
    .line 3
    const v1, 0xfffff

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    and-int p1, p0, v1

    .line 14
    .line 15
    int-to-long v0, p1

    .line 16
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    packed-switch p0, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :pswitch_0
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_3

    .line 38
    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :pswitch_1
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 42
    .line 43
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 44
    .line 45
    .line 46
    move-result-wide p0

    .line 47
    cmp-long p0, p0, v3

    .line 48
    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :pswitch_2
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 54
    .line 55
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :pswitch_3
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 64
    .line 65
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    cmp-long p0, p0, v3

    .line 70
    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    goto/16 :goto_0

    .line 74
    .line 75
    :pswitch_4
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 76
    .line 77
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_3

    .line 82
    .line 83
    goto/16 :goto_0

    .line 84
    .line 85
    :pswitch_5
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 86
    .line 87
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 96
    .line 97
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_3

    .line 102
    .line 103
    goto/16 :goto_0

    .line 104
    .line 105
    :pswitch_7
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/h;->b:Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 106
    .line 107
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 108
    .line 109
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/h$f;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    xor-int/2addr p0, v2

    .line 118
    return p0

    .line 119
    :pswitch_8
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 120
    .line 121
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    if-eqz p0, :cond_3

    .line 126
    .line 127
    goto/16 :goto_0

    .line 128
    .line 129
    :pswitch_9
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 130
    .line 131
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    instance-of p1, p0, Ljava/lang/String;

    .line 136
    .line 137
    if-eqz p1, :cond_0

    .line 138
    .line 139
    check-cast p0, Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result p0

    .line 145
    xor-int/2addr p0, v2

    .line 146
    return p0

    .line 147
    :cond_0
    instance-of p1, p0, Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 148
    .line 149
    if-eqz p1, :cond_1

    .line 150
    .line 151
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/h;->b:Lcom/google/crypto/tink/shaded/protobuf/h$f;

    .line 152
    .line 153
    invoke-virtual {p1, p0}, Lcom/google/crypto/tink/shaded/protobuf/h$f;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    xor-int/2addr p0, v2

    .line 158
    return p0

    .line 159
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :pswitch_a
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 166
    .line 167
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    return p0

    .line 172
    :pswitch_b
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 173
    .line 174
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    if-eqz p0, :cond_3

    .line 179
    .line 180
    goto :goto_0

    .line 181
    :pswitch_c
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 182
    .line 183
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 184
    .line 185
    .line 186
    move-result-wide p0

    .line 187
    cmp-long p0, p0, v3

    .line 188
    .line 189
    if-eqz p0, :cond_3

    .line 190
    .line 191
    goto :goto_0

    .line 192
    :pswitch_d
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 193
    .line 194
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_3

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :pswitch_e
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 202
    .line 203
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 204
    .line 205
    .line 206
    move-result-wide p0

    .line 207
    cmp-long p0, p0, v3

    .line 208
    .line 209
    if-eqz p0, :cond_3

    .line 210
    .line 211
    goto :goto_0

    .line 212
    :pswitch_f
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 213
    .line 214
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 215
    .line 216
    .line 217
    move-result-wide p0

    .line 218
    cmp-long p0, p0, v3

    .line 219
    .line 220
    if-eqz p0, :cond_3

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :pswitch_10
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 224
    .line 225
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 226
    .line 227
    .line 228
    move-result p0

    .line 229
    const/4 p1, 0x0

    .line 230
    cmpl-float p0, p0, p1

    .line 231
    .line 232
    if-eqz p0, :cond_3

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :pswitch_11
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 236
    .line 237
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 238
    .line 239
    .line 240
    move-result-wide p0

    .line 241
    const-wide/16 v0, 0x0

    .line 242
    .line 243
    cmpl-double p0, p0, v0

    .line 244
    .line 245
    if-eqz p0, :cond_3

    .line 246
    .line 247
    goto :goto_0

    .line 248
    :cond_2
    add-int/lit8 p1, p1, 0x2

    .line 249
    .line 250
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 251
    .line 252
    aget p0, p0, p1

    .line 253
    .line 254
    ushr-int/lit8 p1, p0, 0x14

    .line 255
    .line 256
    shl-int p1, v2, p1

    .line 257
    .line 258
    and-int/2addr p0, v1

    .line 259
    int-to-long v0, p0

    .line 260
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 261
    .line 262
    invoke-virtual {p0, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 263
    .line 264
    .line 265
    move-result p0

    .line 266
    and-int/2addr p0, p1

    .line 267
    if-eqz p0, :cond_3

    .line 268
    .line 269
    :goto_0
    return v2

    .line 270
    :cond_3
    const/4 p0, 0x0

    .line 271
    return p0

    .line 272
    nop

    .line 273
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

.method public final t(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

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
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, p3}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final v(Lcom/google/crypto/tink/shaded/protobuf/l0;Lcom/google/crypto/tink/shaded/protobuf/p;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<UT:",
            "Ljava/lang/Object;",
            "UB:",
            "Ljava/lang/Object;",
            "ET::",
            "Lcom/google/crypto/tink/shaded/protobuf/s$b<",
            "TET;>;>(",
            "Lcom/google/crypto/tink/shaded/protobuf/l0<",
            "TUT;TUB;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/p<",
            "TET;>;TT;",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v2, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    iget-object v9, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->i:[I

    .line 14
    .line 15
    iget v10, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->k:I

    .line 16
    .line 17
    iget v11, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    .line 18
    .line 19
    const/4 v12, 0x0

    .line 20
    move-object v13, v12

    .line 21
    :goto_0
    :try_start_0
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->A()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    iget v6, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    .line 26
    .line 27
    if-lt v3, v6, :cond_0

    .line 28
    .line 29
    iget v6, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    .line 30
    .line 31
    if-gt v3, v6, :cond_0

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-virtual {v1, v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(II)I

    .line 35
    .line 36
    .line 37
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 38
    goto :goto_2

    .line 39
    :goto_1
    move-object v7, v1

    .line 40
    goto/16 :goto_17

    .line 41
    .line 42
    :cond_0
    const/4 v6, -0x1

    .line 43
    :goto_2
    if-gez v6, :cond_9

    .line 44
    .line 45
    const v6, 0x7fffffff

    .line 46
    .line 47
    .line 48
    if-ne v3, v6, :cond_3

    .line 49
    .line 50
    :goto_3
    if-ge v11, v10, :cond_1

    .line 51
    .line 52
    aget v0, v9, v11

    .line 53
    .line 54
    invoke-virtual {v1, v2, v0, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 v11, v11, 0x1

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_1
    if-eqz v13, :cond_15

    .line 61
    .line 62
    :cond_2
    :goto_4
    invoke-virtual {v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/l0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_15

    .line 66
    .line 67
    :cond_3
    :try_start_1
    iget-boolean v6, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 68
    .line 69
    if-nez v6, :cond_4

    .line 70
    .line 71
    move-object v3, v12

    .line 72
    goto :goto_5

    .line 73
    :cond_4
    iget-object v6, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->e:Lcom/google/crypto/tink/shaded/protobuf/P;

    .line 74
    .line 75
    invoke-virtual {v0, v5, v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/p;->b(Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/P;I)Lcom/google/crypto/tink/shaded/protobuf/w$e;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    :goto_5
    if-nez v3, :cond_8

    .line 80
    .line 81
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    if-nez v13, :cond_5

    .line 85
    .line 86
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->f(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 87
    .line 88
    .line 89
    move-result-object v13

    .line 90
    :cond_5
    invoke-virtual {v8, v13, v4}, Lcom/google/crypto/tink/shaded/protobuf/l0;->l(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;)Z

    .line 91
    .line 92
    .line 93
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 94
    if-eqz v3, :cond_6

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_6
    :goto_6
    if-ge v11, v10, :cond_7

    .line 98
    .line 99
    aget v0, v9, v11

    .line 100
    .line 101
    invoke-virtual {v1, v2, v0, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V

    .line 102
    .line 103
    .line 104
    add-int/lit8 v11, v11, 0x1

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_7
    if-eqz v13, :cond_15

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_8
    :try_start_2
    invoke-virtual/range {p2 .. p3}, Lcom/google/crypto/tink/shaded/protobuf/p;->d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/s;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v3}, Lcom/google/crypto/tink/shaded/protobuf/p;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    throw v12

    .line 117
    :cond_9
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 118
    .line 119
    .line 120
    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 121
    :try_start_3
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(I)I

    .line 122
    .line 123
    .line 124
    move-result v14
    :try_end_3
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 125
    iget-object v15, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/F;

    .line 126
    .line 127
    packed-switch v14, :pswitch_data_0

    .line 128
    .line 129
    .line 130
    if-nez v13, :cond_a

    .line 131
    .line 132
    :try_start_4
    invoke-virtual {v8}, Lcom/google/crypto/tink/shaded/protobuf/l0;->m()Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    goto :goto_7

    .line 137
    :catch_0
    move-object v7, v1

    .line 138
    move-object v14, v4

    .line 139
    move-object/from16 v17, v12

    .line 140
    .line 141
    goto/16 :goto_13

    .line 142
    .line 143
    :cond_a
    :goto_7
    invoke-virtual {v8, v13, v4}, Lcom/google/crypto/tink/shaded/protobuf/l0;->l(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;)Z

    .line 144
    .line 145
    .line 146
    move-result v3
    :try_end_4
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 147
    if-nez v3, :cond_b

    .line 148
    .line 149
    :goto_8
    if-ge v11, v10, :cond_2

    .line 150
    .line 151
    aget v0, v9, v11

    .line 152
    .line 153
    invoke-virtual {v1, v2, v0, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V

    .line 154
    .line 155
    .line 156
    add-int/lit8 v11, v11, 0x1

    .line 157
    .line 158
    goto :goto_8

    .line 159
    :pswitch_0
    :try_start_5
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 160
    .line 161
    .line 162
    move-result-wide v14

    .line 163
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    invoke-interface {v4, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->J(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    invoke-static {v14, v15, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_b
    :goto_9
    move-object v7, v1

    .line 178
    move-object v14, v4

    .line 179
    move-object/from16 v17, v12

    .line 180
    .line 181
    goto/16 :goto_16

    .line 182
    .line 183
    :pswitch_1
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 184
    .line 185
    .line 186
    move-result-wide v14

    .line 187
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->y()J

    .line 188
    .line 189
    .line 190
    move-result-wide v16

    .line 191
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    invoke-static {v14, v15, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    goto :goto_9

    .line 202
    :pswitch_2
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 203
    .line 204
    .line 205
    move-result-wide v14

    .line 206
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->l()I

    .line 207
    .line 208
    .line 209
    move-result v7

    .line 210
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-static {v14, v15, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    goto :goto_9

    .line 221
    :pswitch_3
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 222
    .line 223
    .line 224
    move-result-wide v14

    .line 225
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->e()J

    .line 226
    .line 227
    .line 228
    move-result-wide v16

    .line 229
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    invoke-static {v14, v15, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    goto :goto_9

    .line 240
    :pswitch_4
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 241
    .line 242
    .line 243
    move-result-wide v14

    .line 244
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->E()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 249
    .line 250
    .line 251
    move-result-object v7

    .line 252
    invoke-static {v14, v15, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V
    :try_end_5
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 256
    .line 257
    .line 258
    goto :goto_9

    .line 259
    :pswitch_5
    :try_start_6
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->k()I

    .line 260
    .line 261
    .line 262
    move-result v14

    .line 263
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    .line 264
    .line 265
    .line 266
    move-result-object v15
    :try_end_6
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 267
    if-eqz v15, :cond_c

    .line 268
    .line 269
    :try_start_7
    invoke-interface {v15}, Lcom/google/crypto/tink/shaded/protobuf/y$c;->a()Z

    .line 270
    .line 271
    .line 272
    move-result v15

    .line 273
    if-eqz v15, :cond_d

    .line 274
    .line 275
    :cond_c
    move-object/from16 v17, v12

    .line 276
    .line 277
    move-object/from16 v16, v13

    .line 278
    .line 279
    goto :goto_a

    .line 280
    :cond_d
    invoke-static {v3, v14, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/g0;->A(IILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v13
    :try_end_7
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 284
    goto :goto_9

    .line 285
    :goto_a
    :try_start_8
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 286
    .line 287
    .line 288
    move-result-wide v12

    .line 289
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object v7

    .line 293
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :goto_b
    move-object v7, v1

    .line 300
    move-object v14, v4

    .line 301
    move-object/from16 v13, v16

    .line 302
    .line 303
    goto/16 :goto_16

    .line 304
    .line 305
    :catchall_0
    move-exception v0

    .line 306
    :goto_c
    move-object v7, v1

    .line 307
    move-object/from16 v13, v16

    .line 308
    .line 309
    goto/16 :goto_17

    .line 310
    .line 311
    :catch_1
    move-object v7, v1

    .line 312
    move-object v14, v4

    .line 313
    :goto_d
    move-object/from16 v13, v16

    .line 314
    .line 315
    goto/16 :goto_13

    .line 316
    .line 317
    :catchall_1
    move-exception v0

    .line 318
    move-object/from16 v16, v13

    .line 319
    .line 320
    goto/16 :goto_1

    .line 321
    .line 322
    :catch_2
    move-object/from16 v17, v12

    .line 323
    .line 324
    move-object/from16 v16, v13

    .line 325
    .line 326
    :catch_3
    :goto_e
    move-object v7, v1

    .line 327
    move-object v14, v4

    .line 328
    goto/16 :goto_13

    .line 329
    .line 330
    :pswitch_6
    move-object/from16 v17, v12

    .line 331
    .line 332
    move-object/from16 v16, v13

    .line 333
    .line 334
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 335
    .line 336
    .line 337
    move-result-wide v12

    .line 338
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->g()I

    .line 339
    .line 340
    .line 341
    move-result v7

    .line 342
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object v7

    .line 346
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    goto :goto_b

    .line 353
    :pswitch_7
    move-object/from16 v17, v12

    .line 354
    .line 355
    move-object/from16 v16, v13

    .line 356
    .line 357
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 358
    .line 359
    .line 360
    move-result-wide v12

    .line 361
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->o()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 362
    .line 363
    .line 364
    move-result-object v7

    .line 365
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    goto :goto_b

    .line 372
    :pswitch_8
    move-object/from16 v17, v12

    .line 373
    .line 374
    move-object/from16 v16, v13

    .line 375
    .line 376
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v12

    .line 380
    if-eqz v12, :cond_e

    .line 381
    .line 382
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 383
    .line 384
    .line 385
    move-result-wide v12

    .line 386
    sget-object v14, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 387
    .line 388
    invoke-virtual {v14, v12, v13, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v12

    .line 392
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 393
    .line 394
    .line 395
    move-result-object v13

    .line 396
    invoke-interface {v4, v13, v5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v13

    .line 400
    invoke-static {v12, v13}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 401
    .line 402
    .line 403
    move-result-object v12

    .line 404
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 405
    .line 406
    .line 407
    move-result-wide v13

    .line 408
    invoke-static {v13, v14, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    goto :goto_f

    .line 412
    :cond_e
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 413
    .line 414
    .line 415
    move-result-wide v12

    .line 416
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    invoke-interface {v4, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v7

    .line 424
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    :goto_f
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    goto/16 :goto_b

    .line 434
    .line 435
    :pswitch_9
    move-object/from16 v17, v12

    .line 436
    .line 437
    move-object/from16 v16, v13

    .line 438
    .line 439
    invoke-virtual {v1, v2, v7, v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->L(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 443
    .line 444
    .line 445
    goto/16 :goto_b

    .line 446
    .line 447
    :pswitch_a
    move-object/from16 v17, v12

    .line 448
    .line 449
    move-object/from16 v16, v13

    .line 450
    .line 451
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 452
    .line 453
    .line 454
    move-result-wide v12

    .line 455
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->d()Z

    .line 456
    .line 457
    .line 458
    move-result v7

    .line 459
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 460
    .line 461
    .line 462
    move-result-object v7

    .line 463
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 467
    .line 468
    .line 469
    goto/16 :goto_b

    .line 470
    .line 471
    :pswitch_b
    move-object/from16 v17, v12

    .line 472
    .line 473
    move-object/from16 v16, v13

    .line 474
    .line 475
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 476
    .line 477
    .line 478
    move-result-wide v12

    .line 479
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->u()I

    .line 480
    .line 481
    .line 482
    move-result v7

    .line 483
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 484
    .line 485
    .line 486
    move-result-object v7

    .line 487
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    goto/16 :goto_b

    .line 494
    .line 495
    :pswitch_c
    move-object/from16 v17, v12

    .line 496
    .line 497
    move-object/from16 v16, v13

    .line 498
    .line 499
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 500
    .line 501
    .line 502
    move-result-wide v12

    .line 503
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->a()J

    .line 504
    .line 505
    .line 506
    move-result-wide v14

    .line 507
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 508
    .line 509
    .line 510
    move-result-object v7

    .line 511
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 515
    .line 516
    .line 517
    goto/16 :goto_b

    .line 518
    .line 519
    :pswitch_d
    move-object/from16 v17, v12

    .line 520
    .line 521
    move-object/from16 v16, v13

    .line 522
    .line 523
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 524
    .line 525
    .line 526
    move-result-wide v12

    .line 527
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->p()I

    .line 528
    .line 529
    .line 530
    move-result v7

    .line 531
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 532
    .line 533
    .line 534
    move-result-object v7

    .line 535
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 539
    .line 540
    .line 541
    goto/16 :goto_b

    .line 542
    .line 543
    :pswitch_e
    move-object/from16 v17, v12

    .line 544
    .line 545
    move-object/from16 v16, v13

    .line 546
    .line 547
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 548
    .line 549
    .line 550
    move-result-wide v12

    .line 551
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->s()J

    .line 552
    .line 553
    .line 554
    move-result-wide v14

    .line 555
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 556
    .line 557
    .line 558
    move-result-object v7

    .line 559
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    goto/16 :goto_b

    .line 566
    .line 567
    :pswitch_f
    move-object/from16 v17, v12

    .line 568
    .line 569
    move-object/from16 v16, v13

    .line 570
    .line 571
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 572
    .line 573
    .line 574
    move-result-wide v12

    .line 575
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->H()J

    .line 576
    .line 577
    .line 578
    move-result-wide v14

    .line 579
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 580
    .line 581
    .line 582
    move-result-object v7

    .line 583
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 587
    .line 588
    .line 589
    goto/16 :goto_b

    .line 590
    .line 591
    :pswitch_10
    move-object/from16 v17, v12

    .line 592
    .line 593
    move-object/from16 v16, v13

    .line 594
    .line 595
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 596
    .line 597
    .line 598
    move-result-wide v12

    .line 599
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->readFloat()F

    .line 600
    .line 601
    .line 602
    move-result v7

    .line 603
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 604
    .line 605
    .line 606
    move-result-object v7

    .line 607
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    goto/16 :goto_b

    .line 614
    .line 615
    :pswitch_11
    move-object/from16 v17, v12

    .line 616
    .line 617
    move-object/from16 v16, v13

    .line 618
    .line 619
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 620
    .line 621
    .line 622
    move-result-wide v12

    .line 623
    invoke-interface {v4}, Lcom/google/crypto/tink/shaded/protobuf/e0;->readDouble()D

    .line 624
    .line 625
    .line 626
    move-result-wide v14

    .line 627
    invoke-static {v14, v15}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 628
    .line 629
    .line 630
    move-result-object v7

    .line 631
    invoke-static {v12, v13, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v1, v3, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V
    :try_end_8
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 635
    .line 636
    .line 637
    goto/16 :goto_b

    .line 638
    .line 639
    :pswitch_12
    move-object/from16 v17, v12

    .line 640
    .line 641
    move-object/from16 v16, v13

    .line 642
    .line 643
    :try_start_9
    invoke-virtual {v1, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    move v3, v6

    .line 648
    move-object/from16 v6, p4

    .line 649
    .line 650
    invoke-virtual/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->w(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/e0;)V

    .line 651
    .line 652
    .line 653
    throw v17

    .line 654
    :goto_10
    move-object/from16 v2, p3

    .line 655
    .line 656
    goto/16 :goto_c

    .line 657
    .line 658
    :catch_4
    move-object/from16 v2, p3

    .line 659
    .line 660
    move-object/from16 v14, p4

    .line 661
    .line 662
    move-object v7, v1

    .line 663
    goto/16 :goto_d

    .line 664
    .line 665
    :catchall_2
    move-exception v0

    .line 666
    goto :goto_10

    .line 667
    :pswitch_13
    move-object/from16 v17, v12

    .line 668
    .line 669
    move-object/from16 v16, v13

    .line 670
    .line 671
    move v12, v6

    .line 672
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 673
    .line 674
    .line 675
    move-result-wide v3

    .line 676
    invoke-virtual {v1, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 677
    .line 678
    .line 679
    move-result-object v6
    :try_end_9
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 680
    move-object/from16 v2, p3

    .line 681
    .line 682
    move-object/from16 v5, p4

    .line 683
    .line 684
    move-object/from16 v7, p5

    .line 685
    .line 686
    :try_start_a
    invoke-virtual/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->J(Ljava/lang/Object;JLcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    :try_end_a
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 687
    .line 688
    .line 689
    move-object v4, v5

    .line 690
    goto/16 :goto_b

    .line 691
    .line 692
    :catch_5
    move-object v7, v1

    .line 693
    move-object v14, v5

    .line 694
    goto/16 :goto_d

    .line 695
    .line 696
    :pswitch_14
    move-object/from16 v17, v12

    .line 697
    .line 698
    move-object/from16 v16, v13

    .line 699
    .line 700
    :try_start_b
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 701
    .line 702
    .line 703
    move-result-wide v5

    .line 704
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 705
    .line 706
    .line 707
    move-result-object v3

    .line 708
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->c(Ljava/util/List;)V

    .line 709
    .line 710
    .line 711
    goto/16 :goto_b

    .line 712
    .line 713
    :pswitch_15
    move-object/from16 v17, v12

    .line 714
    .line 715
    move-object/from16 v16, v13

    .line 716
    .line 717
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 718
    .line 719
    .line 720
    move-result-wide v5

    .line 721
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 722
    .line 723
    .line 724
    move-result-object v3

    .line 725
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->r(Ljava/util/List;)V

    .line 726
    .line 727
    .line 728
    goto/16 :goto_b

    .line 729
    .line 730
    :pswitch_16
    move-object/from16 v17, v12

    .line 731
    .line 732
    move-object/from16 v16, v13

    .line 733
    .line 734
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 735
    .line 736
    .line 737
    move-result-wide v5

    .line 738
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->v(Ljava/util/List;)V

    .line 743
    .line 744
    .line 745
    goto/16 :goto_b

    .line 746
    .line 747
    :pswitch_17
    move-object/from16 v17, v12

    .line 748
    .line 749
    move-object/from16 v16, v13

    .line 750
    .line 751
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 752
    .line 753
    .line 754
    move-result-wide v5

    .line 755
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 756
    .line 757
    .line 758
    move-result-object v3

    .line 759
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->b(Ljava/util/List;)V
    :try_end_b
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 760
    .line 761
    .line 762
    goto/16 :goto_b

    .line 763
    .line 764
    :pswitch_18
    move-object/from16 v17, v12

    .line 765
    .line 766
    move-object/from16 v16, v13

    .line 767
    .line 768
    move v12, v6

    .line 769
    :try_start_c
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 770
    .line 771
    .line 772
    move-result-wide v5

    .line 773
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 774
    .line 775
    .line 776
    move-result-object v5

    .line 777
    invoke-interface {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->j(Ljava/util/List;)V

    .line 778
    .line 779
    .line 780
    invoke-virtual {v1, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    .line 781
    .line 782
    .line 783
    move-result-object v6
    :try_end_c
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_c .. :try_end_c} :catch_6
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 784
    move-object/from16 v13, v16

    .line 785
    .line 786
    :try_start_d
    invoke-static {v3, v5, v6, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/g0;->w(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y$c;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)Ljava/lang/Object;

    .line 787
    .line 788
    .line 789
    move-result-object v13

    .line 790
    goto :goto_11

    .line 791
    :catchall_3
    move-exception v0

    .line 792
    move-object/from16 v13, v16

    .line 793
    .line 794
    goto/16 :goto_1

    .line 795
    .line 796
    :catch_6
    move-object/from16 v13, v16

    .line 797
    .line 798
    goto/16 :goto_e

    .line 799
    .line 800
    :pswitch_19
    move-object/from16 v17, v12

    .line 801
    .line 802
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 803
    .line 804
    .line 805
    move-result-wide v5

    .line 806
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 807
    .line 808
    .line 809
    move-result-object v3

    .line 810
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->t(Ljava/util/List;)V

    .line 811
    .line 812
    .line 813
    :goto_11
    move-object v7, v1

    .line 814
    move-object v14, v4

    .line 815
    goto/16 :goto_16

    .line 816
    .line 817
    :pswitch_1a
    move-object/from16 v17, v12

    .line 818
    .line 819
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 820
    .line 821
    .line 822
    move-result-wide v5

    .line 823
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 824
    .line 825
    .line 826
    move-result-object v3

    .line 827
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->m(Ljava/util/List;)V

    .line 828
    .line 829
    .line 830
    goto :goto_11

    .line 831
    :pswitch_1b
    move-object/from16 v17, v12

    .line 832
    .line 833
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 834
    .line 835
    .line 836
    move-result-wide v5

    .line 837
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 838
    .line 839
    .line 840
    move-result-object v3

    .line 841
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->x(Ljava/util/List;)V

    .line 842
    .line 843
    .line 844
    goto :goto_11

    .line 845
    :pswitch_1c
    move-object/from16 v17, v12

    .line 846
    .line 847
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 848
    .line 849
    .line 850
    move-result-wide v5

    .line 851
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 852
    .line 853
    .line 854
    move-result-object v3

    .line 855
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->q(Ljava/util/List;)V

    .line 856
    .line 857
    .line 858
    goto :goto_11

    .line 859
    :pswitch_1d
    move-object/from16 v17, v12

    .line 860
    .line 861
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 862
    .line 863
    .line 864
    move-result-wide v5

    .line 865
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 866
    .line 867
    .line 868
    move-result-object v3

    .line 869
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->w(Ljava/util/List;)V

    .line 870
    .line 871
    .line 872
    goto :goto_11

    .line 873
    :pswitch_1e
    move-object/from16 v17, v12

    .line 874
    .line 875
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 876
    .line 877
    .line 878
    move-result-wide v5

    .line 879
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 880
    .line 881
    .line 882
    move-result-object v3

    .line 883
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->f(Ljava/util/List;)V

    .line 884
    .line 885
    .line 886
    goto :goto_11

    .line 887
    :pswitch_1f
    move-object/from16 v17, v12

    .line 888
    .line 889
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 890
    .line 891
    .line 892
    move-result-wide v5

    .line 893
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 894
    .line 895
    .line 896
    move-result-object v3

    .line 897
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->i(Ljava/util/List;)V

    .line 898
    .line 899
    .line 900
    goto :goto_11

    .line 901
    :pswitch_20
    move-object/from16 v17, v12

    .line 902
    .line 903
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 904
    .line 905
    .line 906
    move-result-wide v5

    .line 907
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 908
    .line 909
    .line 910
    move-result-object v3

    .line 911
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->C(Ljava/util/List;)V

    .line 912
    .line 913
    .line 914
    goto :goto_11

    .line 915
    :pswitch_21
    move-object/from16 v17, v12

    .line 916
    .line 917
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 918
    .line 919
    .line 920
    move-result-wide v5

    .line 921
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 922
    .line 923
    .line 924
    move-result-object v3

    .line 925
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->G(Ljava/util/List;)V

    .line 926
    .line 927
    .line 928
    goto :goto_11

    .line 929
    :pswitch_22
    move-object/from16 v17, v12

    .line 930
    .line 931
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 932
    .line 933
    .line 934
    move-result-wide v5

    .line 935
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 936
    .line 937
    .line 938
    move-result-object v3

    .line 939
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->c(Ljava/util/List;)V

    .line 940
    .line 941
    .line 942
    goto/16 :goto_11

    .line 943
    .line 944
    :pswitch_23
    move-object/from16 v17, v12

    .line 945
    .line 946
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 947
    .line 948
    .line 949
    move-result-wide v5

    .line 950
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 951
    .line 952
    .line 953
    move-result-object v3

    .line 954
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->r(Ljava/util/List;)V

    .line 955
    .line 956
    .line 957
    goto/16 :goto_11

    .line 958
    .line 959
    :pswitch_24
    move-object/from16 v17, v12

    .line 960
    .line 961
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 962
    .line 963
    .line 964
    move-result-wide v5

    .line 965
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->v(Ljava/util/List;)V

    .line 970
    .line 971
    .line 972
    goto/16 :goto_11

    .line 973
    .line 974
    :pswitch_25
    move-object/from16 v17, v12

    .line 975
    .line 976
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 977
    .line 978
    .line 979
    move-result-wide v5

    .line 980
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 981
    .line 982
    .line 983
    move-result-object v3

    .line 984
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->b(Ljava/util/List;)V

    .line 985
    .line 986
    .line 987
    goto/16 :goto_11

    .line 988
    .line 989
    :pswitch_26
    move-object/from16 v17, v12

    .line 990
    .line 991
    move v12, v6

    .line 992
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 993
    .line 994
    .line 995
    move-result-wide v5

    .line 996
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 997
    .line 998
    .line 999
    move-result-object v5

    .line 1000
    invoke-interface {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->j(Ljava/util/List;)V

    .line 1001
    .line 1002
    .line 1003
    invoke-virtual {v1, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v6

    .line 1007
    invoke-static {v3, v5, v6, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/g0;->w(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/y$c;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)Ljava/lang/Object;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v13

    .line 1011
    goto/16 :goto_11

    .line 1012
    .line 1013
    :pswitch_27
    move-object/from16 v17, v12

    .line 1014
    .line 1015
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1016
    .line 1017
    .line 1018
    move-result-wide v5

    .line 1019
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v3

    .line 1023
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->t(Ljava/util/List;)V

    .line 1024
    .line 1025
    .line 1026
    goto/16 :goto_11

    .line 1027
    .line 1028
    :pswitch_28
    move-object/from16 v17, v12

    .line 1029
    .line 1030
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1031
    .line 1032
    .line 1033
    move-result-wide v5

    .line 1034
    invoke-virtual {v15, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v3

    .line 1038
    invoke-interface {v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->F(Ljava/util/List;)V
    :try_end_d
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_d .. :try_end_d} :catch_3
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 1039
    .line 1040
    .line 1041
    goto/16 :goto_11

    .line 1042
    .line 1043
    :pswitch_29
    move-object/from16 v17, v12

    .line 1044
    .line 1045
    move v12, v6

    .line 1046
    :try_start_e
    invoke-virtual {v1, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v5
    :try_end_e
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_e .. :try_end_e} :catch_8
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 1050
    move-object/from16 v6, p5

    .line 1051
    .line 1052
    move v3, v7

    .line 1053
    :try_start_f
    invoke-virtual/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->K(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    :try_end_f
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_f .. :try_end_f} :catch_7
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 1054
    .line 1055
    .line 1056
    move-object v7, v1

    .line 1057
    move-object v14, v4

    .line 1058
    move-object v1, v6

    .line 1059
    goto/16 :goto_16

    .line 1060
    .line 1061
    :catch_7
    move-object v7, v1

    .line 1062
    move-object v14, v4

    .line 1063
    move-object v1, v6

    .line 1064
    goto/16 :goto_13

    .line 1065
    .line 1066
    :catch_8
    move-object v7, v1

    .line 1067
    move-object v14, v4

    .line 1068
    move-object/from16 v1, p5

    .line 1069
    .line 1070
    goto/16 :goto_13

    .line 1071
    .line 1072
    :pswitch_2a
    move-object v14, v4

    .line 1073
    move v4, v7

    .line 1074
    move-object/from16 v17, v12

    .line 1075
    .line 1076
    move-object v7, v1

    .line 1077
    move-object v1, v5

    .line 1078
    :try_start_10
    invoke-virtual {v7, v2, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->M(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;)V

    .line 1079
    .line 1080
    .line 1081
    goto/16 :goto_16

    .line 1082
    .line 1083
    :pswitch_2b
    move-object v14, v4

    .line 1084
    move v4, v7

    .line 1085
    move-object/from16 v17, v12

    .line 1086
    .line 1087
    move-object v7, v1

    .line 1088
    move-object v1, v5

    .line 1089
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1090
    .line 1091
    .line 1092
    move-result-wide v3

    .line 1093
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v3

    .line 1097
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->m(Ljava/util/List;)V

    .line 1098
    .line 1099
    .line 1100
    goto/16 :goto_16

    .line 1101
    .line 1102
    :pswitch_2c
    move-object v14, v4

    .line 1103
    move v4, v7

    .line 1104
    move-object/from16 v17, v12

    .line 1105
    .line 1106
    move-object v7, v1

    .line 1107
    move-object v1, v5

    .line 1108
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1109
    .line 1110
    .line 1111
    move-result-wide v3

    .line 1112
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v3

    .line 1116
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->x(Ljava/util/List;)V

    .line 1117
    .line 1118
    .line 1119
    goto/16 :goto_16

    .line 1120
    .line 1121
    :pswitch_2d
    move-object v14, v4

    .line 1122
    move v4, v7

    .line 1123
    move-object/from16 v17, v12

    .line 1124
    .line 1125
    move-object v7, v1

    .line 1126
    move-object v1, v5

    .line 1127
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1128
    .line 1129
    .line 1130
    move-result-wide v3

    .line 1131
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v3

    .line 1135
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->q(Ljava/util/List;)V

    .line 1136
    .line 1137
    .line 1138
    goto/16 :goto_16

    .line 1139
    .line 1140
    :pswitch_2e
    move-object v14, v4

    .line 1141
    move v4, v7

    .line 1142
    move-object/from16 v17, v12

    .line 1143
    .line 1144
    move-object v7, v1

    .line 1145
    move-object v1, v5

    .line 1146
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1147
    .line 1148
    .line 1149
    move-result-wide v3

    .line 1150
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v3

    .line 1154
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->w(Ljava/util/List;)V

    .line 1155
    .line 1156
    .line 1157
    goto/16 :goto_16

    .line 1158
    .line 1159
    :pswitch_2f
    move-object v14, v4

    .line 1160
    move v4, v7

    .line 1161
    move-object/from16 v17, v12

    .line 1162
    .line 1163
    move-object v7, v1

    .line 1164
    move-object v1, v5

    .line 1165
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1166
    .line 1167
    .line 1168
    move-result-wide v3

    .line 1169
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v3

    .line 1173
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->f(Ljava/util/List;)V

    .line 1174
    .line 1175
    .line 1176
    goto/16 :goto_16

    .line 1177
    .line 1178
    :pswitch_30
    move-object v14, v4

    .line 1179
    move v4, v7

    .line 1180
    move-object/from16 v17, v12

    .line 1181
    .line 1182
    move-object v7, v1

    .line 1183
    move-object v1, v5

    .line 1184
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1185
    .line 1186
    .line 1187
    move-result-wide v3

    .line 1188
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v3

    .line 1192
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->i(Ljava/util/List;)V

    .line 1193
    .line 1194
    .line 1195
    goto/16 :goto_16

    .line 1196
    .line 1197
    :pswitch_31
    move-object v14, v4

    .line 1198
    move v4, v7

    .line 1199
    move-object/from16 v17, v12

    .line 1200
    .line 1201
    move-object v7, v1

    .line 1202
    move-object v1, v5

    .line 1203
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1204
    .line 1205
    .line 1206
    move-result-wide v3

    .line 1207
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v3

    .line 1211
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->C(Ljava/util/List;)V

    .line 1212
    .line 1213
    .line 1214
    goto/16 :goto_16

    .line 1215
    .line 1216
    :pswitch_32
    move-object v14, v4

    .line 1217
    move v4, v7

    .line 1218
    move-object/from16 v17, v12

    .line 1219
    .line 1220
    move-object v7, v1

    .line 1221
    move-object v1, v5

    .line 1222
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1223
    .line 1224
    .line 1225
    move-result-wide v3

    .line 1226
    invoke-virtual {v15, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/F;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v3

    .line 1230
    invoke-interface {v14, v3}, Lcom/google/crypto/tink/shaded/protobuf/e0;->G(Ljava/util/List;)V

    .line 1231
    .line 1232
    .line 1233
    goto/16 :goto_16

    .line 1234
    .line 1235
    :pswitch_33
    move-object v14, v4

    .line 1236
    move v4, v7

    .line 1237
    move-object/from16 v17, v12

    .line 1238
    .line 1239
    move-object v7, v1

    .line 1240
    move-object v1, v5

    .line 1241
    move v12, v6

    .line 1242
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1243
    .line 1244
    .line 1245
    move-result v3

    .line 1246
    if-eqz v3, :cond_f

    .line 1247
    .line 1248
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1249
    .line 1250
    .line 1251
    move-result-wide v5

    .line 1252
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1253
    .line 1254
    invoke-virtual {v3, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v3

    .line 1258
    invoke-virtual {v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v5

    .line 1262
    invoke-interface {v14, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->J(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v5

    .line 1266
    invoke-static {v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v3

    .line 1270
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1271
    .line 1272
    .line 1273
    move-result-wide v4

    .line 1274
    invoke-static {v4, v5, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1275
    .line 1276
    .line 1277
    goto/16 :goto_16

    .line 1278
    .line 1279
    :catchall_4
    move-exception v0

    .line 1280
    goto/16 :goto_17

    .line 1281
    .line 1282
    :cond_f
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1283
    .line 1284
    .line 1285
    move-result-wide v3

    .line 1286
    invoke-virtual {v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v5

    .line 1290
    invoke-interface {v14, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->J(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v5

    .line 1294
    invoke-static {v3, v4, v2, v5}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1295
    .line 1296
    .line 1297
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1298
    .line 1299
    .line 1300
    goto/16 :goto_16

    .line 1301
    .line 1302
    :pswitch_34
    move-object v14, v4

    .line 1303
    move v4, v7

    .line 1304
    move-object/from16 v17, v12

    .line 1305
    .line 1306
    move-object v7, v1

    .line 1307
    move-object v1, v5

    .line 1308
    move v12, v6

    .line 1309
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1310
    .line 1311
    .line 1312
    move-result-wide v3

    .line 1313
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->y()J

    .line 1314
    .line 1315
    .line 1316
    move-result-wide v5

    .line 1317
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 1318
    .line 1319
    .line 1320
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1321
    .line 1322
    .line 1323
    goto/16 :goto_16

    .line 1324
    .line 1325
    :pswitch_35
    move-object v14, v4

    .line 1326
    move v4, v7

    .line 1327
    move-object/from16 v17, v12

    .line 1328
    .line 1329
    move-object v7, v1

    .line 1330
    move-object v1, v5

    .line 1331
    move v12, v6

    .line 1332
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1333
    .line 1334
    .line 1335
    move-result-wide v3

    .line 1336
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->l()I

    .line 1337
    .line 1338
    .line 1339
    move-result v5

    .line 1340
    invoke-static {v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 1341
    .line 1342
    .line 1343
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1344
    .line 1345
    .line 1346
    goto/16 :goto_16

    .line 1347
    .line 1348
    :pswitch_36
    move-object v14, v4

    .line 1349
    move v4, v7

    .line 1350
    move-object/from16 v17, v12

    .line 1351
    .line 1352
    move-object v7, v1

    .line 1353
    move-object v1, v5

    .line 1354
    move v12, v6

    .line 1355
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1356
    .line 1357
    .line 1358
    move-result-wide v3

    .line 1359
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->e()J

    .line 1360
    .line 1361
    .line 1362
    move-result-wide v5

    .line 1363
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 1364
    .line 1365
    .line 1366
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1367
    .line 1368
    .line 1369
    goto/16 :goto_16

    .line 1370
    .line 1371
    :pswitch_37
    move-object v14, v4

    .line 1372
    move v4, v7

    .line 1373
    move-object/from16 v17, v12

    .line 1374
    .line 1375
    move-object v7, v1

    .line 1376
    move-object v1, v5

    .line 1377
    move v12, v6

    .line 1378
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1379
    .line 1380
    .line 1381
    move-result-wide v3

    .line 1382
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->E()I

    .line 1383
    .line 1384
    .line 1385
    move-result v5

    .line 1386
    invoke-static {v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 1387
    .line 1388
    .line 1389
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1390
    .line 1391
    .line 1392
    goto/16 :goto_16

    .line 1393
    .line 1394
    :pswitch_38
    move-object v14, v4

    .line 1395
    move v4, v7

    .line 1396
    move-object/from16 v17, v12

    .line 1397
    .line 1398
    move-object v7, v1

    .line 1399
    move-object v1, v5

    .line 1400
    move v12, v6

    .line 1401
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->k()I

    .line 1402
    .line 1403
    .line 1404
    move-result v5

    .line 1405
    invoke-virtual {v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(I)Lcom/google/crypto/tink/shaded/protobuf/y$c;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v6

    .line 1409
    if-eqz v6, :cond_11

    .line 1410
    .line 1411
    invoke-interface {v6}, Lcom/google/crypto/tink/shaded/protobuf/y$c;->a()Z

    .line 1412
    .line 1413
    .line 1414
    move-result v6

    .line 1415
    if-eqz v6, :cond_10

    .line 1416
    .line 1417
    goto :goto_12

    .line 1418
    :cond_10
    invoke-static {v3, v5, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/g0;->A(IILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)Ljava/lang/Object;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v13

    .line 1422
    goto/16 :goto_16

    .line 1423
    .line 1424
    :cond_11
    :goto_12
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1425
    .line 1426
    .line 1427
    move-result-wide v3

    .line 1428
    invoke-static {v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 1429
    .line 1430
    .line 1431
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1432
    .line 1433
    .line 1434
    goto/16 :goto_16

    .line 1435
    .line 1436
    :pswitch_39
    move-object v14, v4

    .line 1437
    move v4, v7

    .line 1438
    move-object/from16 v17, v12

    .line 1439
    .line 1440
    move-object v7, v1

    .line 1441
    move-object v1, v5

    .line 1442
    move v12, v6

    .line 1443
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1444
    .line 1445
    .line 1446
    move-result-wide v3

    .line 1447
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->g()I

    .line 1448
    .line 1449
    .line 1450
    move-result v5

    .line 1451
    invoke-static {v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 1452
    .line 1453
    .line 1454
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1455
    .line 1456
    .line 1457
    goto/16 :goto_16

    .line 1458
    .line 1459
    :pswitch_3a
    move-object v14, v4

    .line 1460
    move v4, v7

    .line 1461
    move-object/from16 v17, v12

    .line 1462
    .line 1463
    move-object v7, v1

    .line 1464
    move-object v1, v5

    .line 1465
    move v12, v6

    .line 1466
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1467
    .line 1468
    .line 1469
    move-result-wide v3

    .line 1470
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->o()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v5

    .line 1474
    invoke-static {v3, v4, v2, v5}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1475
    .line 1476
    .line 1477
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1478
    .line 1479
    .line 1480
    goto/16 :goto_16

    .line 1481
    .line 1482
    :pswitch_3b
    move-object v14, v4

    .line 1483
    move v4, v7

    .line 1484
    move-object/from16 v17, v12

    .line 1485
    .line 1486
    move-object v7, v1

    .line 1487
    move-object v1, v5

    .line 1488
    move v12, v6

    .line 1489
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1490
    .line 1491
    .line 1492
    move-result v3

    .line 1493
    if-eqz v3, :cond_12

    .line 1494
    .line 1495
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1496
    .line 1497
    .line 1498
    move-result-wide v5

    .line 1499
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1500
    .line 1501
    invoke-virtual {v3, v5, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v3

    .line 1505
    invoke-virtual {v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v5

    .line 1509
    invoke-interface {v14, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v5

    .line 1513
    invoke-static {v3, v5}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v3

    .line 1517
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1518
    .line 1519
    .line 1520
    move-result-wide v4

    .line 1521
    invoke-static {v4, v5, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1522
    .line 1523
    .line 1524
    goto/16 :goto_16

    .line 1525
    .line 1526
    :cond_12
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1527
    .line 1528
    .line 1529
    move-result-wide v3

    .line 1530
    invoke-virtual {v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v5

    .line 1534
    invoke-interface {v14, v5, v1}, Lcom/google/crypto/tink/shaded/protobuf/e0;->L(Lcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/o;)Ljava/lang/Object;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v5

    .line 1538
    invoke-static {v3, v4, v2, v5}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1539
    .line 1540
    .line 1541
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1542
    .line 1543
    .line 1544
    goto/16 :goto_16

    .line 1545
    .line 1546
    :pswitch_3c
    move-object v14, v4

    .line 1547
    move v4, v7

    .line 1548
    move-object/from16 v17, v12

    .line 1549
    .line 1550
    move-object v7, v1

    .line 1551
    move-object v1, v5

    .line 1552
    move v12, v6

    .line 1553
    invoke-virtual {v7, v2, v4, v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->L(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/e0;)V

    .line 1554
    .line 1555
    .line 1556
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1557
    .line 1558
    .line 1559
    goto/16 :goto_16

    .line 1560
    .line 1561
    :pswitch_3d
    move-object v14, v4

    .line 1562
    move v4, v7

    .line 1563
    move-object/from16 v17, v12

    .line 1564
    .line 1565
    move-object v7, v1

    .line 1566
    move-object v1, v5

    .line 1567
    move v12, v6

    .line 1568
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1569
    .line 1570
    .line 1571
    move-result-wide v3

    .line 1572
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->d()Z

    .line 1573
    .line 1574
    .line 1575
    move-result v5

    .line 1576
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1577
    .line 1578
    invoke-virtual {v6, v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    .line 1579
    .line 1580
    .line 1581
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1582
    .line 1583
    .line 1584
    goto/16 :goto_16

    .line 1585
    .line 1586
    :pswitch_3e
    move-object v14, v4

    .line 1587
    move v4, v7

    .line 1588
    move-object/from16 v17, v12

    .line 1589
    .line 1590
    move-object v7, v1

    .line 1591
    move-object v1, v5

    .line 1592
    move v12, v6

    .line 1593
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1594
    .line 1595
    .line 1596
    move-result-wide v3

    .line 1597
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->u()I

    .line 1598
    .line 1599
    .line 1600
    move-result v5

    .line 1601
    invoke-static {v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 1602
    .line 1603
    .line 1604
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1605
    .line 1606
    .line 1607
    goto/16 :goto_16

    .line 1608
    .line 1609
    :pswitch_3f
    move-object v14, v4

    .line 1610
    move v4, v7

    .line 1611
    move-object/from16 v17, v12

    .line 1612
    .line 1613
    move-object v7, v1

    .line 1614
    move-object v1, v5

    .line 1615
    move v12, v6

    .line 1616
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1617
    .line 1618
    .line 1619
    move-result-wide v3

    .line 1620
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->a()J

    .line 1621
    .line 1622
    .line 1623
    move-result-wide v5

    .line 1624
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 1625
    .line 1626
    .line 1627
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1628
    .line 1629
    .line 1630
    goto/16 :goto_16

    .line 1631
    .line 1632
    :pswitch_40
    move-object v14, v4

    .line 1633
    move v4, v7

    .line 1634
    move-object/from16 v17, v12

    .line 1635
    .line 1636
    move-object v7, v1

    .line 1637
    move-object v1, v5

    .line 1638
    move v12, v6

    .line 1639
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1640
    .line 1641
    .line 1642
    move-result-wide v3

    .line 1643
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->p()I

    .line 1644
    .line 1645
    .line 1646
    move-result v5

    .line 1647
    invoke-static {v5, v3, v4, v2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->m(IJLjava/lang/Object;)V

    .line 1648
    .line 1649
    .line 1650
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1651
    .line 1652
    .line 1653
    goto/16 :goto_16

    .line 1654
    .line 1655
    :pswitch_41
    move-object v14, v4

    .line 1656
    move v4, v7

    .line 1657
    move-object/from16 v17, v12

    .line 1658
    .line 1659
    move-object v7, v1

    .line 1660
    move-object v1, v5

    .line 1661
    move v12, v6

    .line 1662
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1663
    .line 1664
    .line 1665
    move-result-wide v3

    .line 1666
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->s()J

    .line 1667
    .line 1668
    .line 1669
    move-result-wide v5

    .line 1670
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 1671
    .line 1672
    .line 1673
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1674
    .line 1675
    .line 1676
    goto/16 :goto_16

    .line 1677
    .line 1678
    :pswitch_42
    move-object v14, v4

    .line 1679
    move v4, v7

    .line 1680
    move-object/from16 v17, v12

    .line 1681
    .line 1682
    move-object v7, v1

    .line 1683
    move-object v1, v5

    .line 1684
    move v12, v6

    .line 1685
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1686
    .line 1687
    .line 1688
    move-result-wide v3

    .line 1689
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->H()J

    .line 1690
    .line 1691
    .line 1692
    move-result-wide v5

    .line 1693
    invoke-static {v2, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/p0;->n(Ljava/lang/Object;JJ)V

    .line 1694
    .line 1695
    .line 1696
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1697
    .line 1698
    .line 1699
    goto :goto_16

    .line 1700
    :pswitch_43
    move-object v14, v4

    .line 1701
    move v4, v7

    .line 1702
    move-object/from16 v17, v12

    .line 1703
    .line 1704
    move-object v7, v1

    .line 1705
    move-object v1, v5

    .line 1706
    move v12, v6

    .line 1707
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1708
    .line 1709
    .line 1710
    move-result-wide v3

    .line 1711
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->readFloat()F

    .line 1712
    .line 1713
    .line 1714
    move-result v5

    .line 1715
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1716
    .line 1717
    invoke-virtual {v6, v2, v3, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    .line 1718
    .line 1719
    .line 1720
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 1721
    .line 1722
    .line 1723
    goto :goto_16

    .line 1724
    :pswitch_44
    move-object v14, v4

    .line 1725
    move v4, v7

    .line 1726
    move-object/from16 v17, v12

    .line 1727
    .line 1728
    move-object v7, v1

    .line 1729
    move-object v1, v5

    .line 1730
    move v12, v6

    .line 1731
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(I)J

    .line 1732
    .line 1733
    .line 1734
    move-result-wide v3

    .line 1735
    invoke-interface {v14}, Lcom/google/crypto/tink/shaded/protobuf/e0;->readDouble()D

    .line 1736
    .line 1737
    .line 1738
    move-result-wide v5

    .line 1739
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 1740
    .line 1741
    invoke-virtual/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    .line 1742
    .line 1743
    .line 1744
    invoke-virtual {v7, v12, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V
    :try_end_10
    .catch Lcom/google/crypto/tink/shaded/protobuf/z$a; {:try_start_10 .. :try_end_10} :catch_9
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 1745
    .line 1746
    .line 1747
    goto :goto_16

    .line 1748
    :catch_9
    :goto_13
    :try_start_11
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1749
    .line 1750
    .line 1751
    if-nez v13, :cond_13

    .line 1752
    .line 1753
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/l0;->f(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/m0;

    .line 1754
    .line 1755
    .line 1756
    move-result-object v1

    .line 1757
    move-object v13, v1

    .line 1758
    :cond_13
    invoke-virtual {v8, v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/l0;->l(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/e0;)Z

    .line 1759
    .line 1760
    .line 1761
    move-result v1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 1762
    if-nez v1, :cond_16

    .line 1763
    .line 1764
    :goto_14
    if-ge v11, v10, :cond_14

    .line 1765
    .line 1766
    aget v0, v9, v11

    .line 1767
    .line 1768
    invoke-virtual {v7, v2, v0, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V

    .line 1769
    .line 1770
    .line 1771
    add-int/lit8 v11, v11, 0x1

    .line 1772
    .line 1773
    goto :goto_14

    .line 1774
    :cond_14
    if-eqz v13, :cond_15

    .line 1775
    .line 1776
    goto/16 :goto_4

    .line 1777
    .line 1778
    :cond_15
    :goto_15
    return-void

    .line 1779
    :cond_16
    :goto_16
    move-object/from16 v5, p5

    .line 1780
    .line 1781
    move-object v1, v7

    .line 1782
    move-object v4, v14

    .line 1783
    move-object/from16 v12, v17

    .line 1784
    .line 1785
    goto/16 :goto_0

    .line 1786
    .line 1787
    :catchall_5
    move-exception v0

    .line 1788
    goto/16 :goto_1

    .line 1789
    .line 1790
    :goto_17
    if-ge v11, v10, :cond_17

    .line 1791
    .line 1792
    aget v1, v9, v11

    .line 1793
    .line 1794
    invoke-virtual {v7, v2, v1, v13, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/l0;)V

    .line 1795
    .line 1796
    .line 1797
    add-int/lit8 v11, v11, 0x1

    .line 1798
    .line 1799
    goto :goto_17

    .line 1800
    :cond_17
    if-eqz v13, :cond_18

    .line 1801
    .line 1802
    invoke-virtual {v8, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/l0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1803
    .line 1804
    .line 1805
    :cond_18
    throw v0

    .line 1806
    nop

    .line 1807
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

.method public final w(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o;Lcom/google/crypto/tink/shaded/protobuf/e0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "I",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/o;",
            "Lcom/google/crypto/tink/shaded/protobuf/e0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const p4, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p2, p4

    .line 9
    int-to-long v0, p2

    .line 10
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 11
    .line 12
    invoke-virtual {p2, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lcom/google/crypto/tink/shaded/protobuf/K;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-interface {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/K;->g(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p4

    .line 24
    if-eqz p4, :cond_1

    .line 25
    .line 26
    invoke-interface {p0}, Lcom/google/crypto/tink/shaded/protobuf/K;->h()Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 27
    .line 28
    .line 29
    move-result-object p4

    .line 30
    invoke-interface {p0, p4, p2}, Lcom/google/crypto/tink/shaded/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1, p1, p4}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    move-object p2, p4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {p0}, Lcom/google/crypto/tink/shaded/protobuf/K;->h()Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {v0, v1, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    invoke-interface {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/K;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/J;

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/K;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p5}, Lcom/google/crypto/tink/shaded/protobuf/e0;->h()V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    throw p0
.end method

.method public final x(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)V
    .locals 4

    .line 1
    invoke-virtual {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr v0, v1

    .line 9
    int-to-long v0, v0

    .line 10
    invoke-virtual {p0, p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 18
    .line 19
    invoke-virtual {v2, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    if-eqz p2, :cond_1

    .line 30
    .line 31
    invoke-static {v3, p2}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-static {v0, v1, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    if-eqz p2, :cond_2

    .line 43
    .line 44
    invoke-static {v0, v1, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method public final y(Lcom/google/crypto/tink/shaded/protobuf/w;Lcom/google/crypto/tink/shaded/protobuf/w;I)V
    .locals 5

    .line 1
    invoke-virtual {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 6
    .line 7
    aget v1, v1, p3

    .line 8
    .line 9
    const v2, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, v2

    .line 13
    int-to-long v2, v0

    .line 14
    invoke-virtual {p0, v1, p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(IILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/p0;->d:Lcom/google/crypto/tink/shaded/protobuf/p0$e;

    .line 22
    .line 23
    invoke-virtual {v0, v2, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v0, v2, v3, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    invoke-static {v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/y;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {v2, v3, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    if-eqz p2, :cond_2

    .line 47
    .line 48
    invoke-static {v2, v3, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/p0;->o(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(IILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    return-void
.end method
