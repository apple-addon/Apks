.class public final Landroidx/glance/appwidget/protobuf/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/g0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/glance/appwidget/protobuf/g0<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final p:[I

.field public static final q:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Landroidx/glance/appwidget/protobuf/S;

.field public final f:Z

.field public final g:Z

.field public final h:[I

.field public final i:I

.field public final j:I

.field public final k:Landroidx/glance/appwidget/protobuf/X;

.field public final l:Landroidx/glance/appwidget/protobuf/F;

.field public final m:Landroidx/glance/appwidget/protobuf/m0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/m0<",
            "**>;"
        }
    .end annotation
.end field

.field public final n:Landroidx/glance/appwidget/protobuf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/q<",
            "*>;"
        }
    .end annotation
.end field

.field public final o:Landroidx/glance/appwidget/protobuf/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Landroidx/glance/appwidget/protobuf/V;->p:[I

    .line 5
    .line 6
    invoke-static {}, Landroidx/glance/appwidget/protobuf/p0;->j()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILandroidx/glance/appwidget/protobuf/S;[IIILandroidx/glance/appwidget/protobuf/X;Landroidx/glance/appwidget/protobuf/F;Landroidx/glance/appwidget/protobuf/m0;Landroidx/glance/appwidget/protobuf/q;Landroidx/glance/appwidget/protobuf/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/glance/appwidget/protobuf/V;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Landroidx/glance/appwidget/protobuf/V;->c:I

    .line 9
    .line 10
    iput p4, p0, Landroidx/glance/appwidget/protobuf/V;->d:I

    .line 11
    .line 12
    instance-of p1, p5, Landroidx/glance/appwidget/protobuf/x;

    .line 13
    .line 14
    iput-boolean p1, p0, Landroidx/glance/appwidget/protobuf/V;->g:Z

    .line 15
    .line 16
    if-eqz p12, :cond_0

    .line 17
    .line 18
    invoke-virtual {p12, p5}, Landroidx/glance/appwidget/protobuf/q;->e(Landroidx/glance/appwidget/protobuf/S;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    iput-boolean p1, p0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 28
    .line 29
    iput-object p6, p0, Landroidx/glance/appwidget/protobuf/V;->h:[I

    .line 30
    .line 31
    iput p7, p0, Landroidx/glance/appwidget/protobuf/V;->i:I

    .line 32
    .line 33
    iput p8, p0, Landroidx/glance/appwidget/protobuf/V;->j:I

    .line 34
    .line 35
    iput-object p9, p0, Landroidx/glance/appwidget/protobuf/V;->k:Landroidx/glance/appwidget/protobuf/X;

    .line 36
    .line 37
    iput-object p10, p0, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 38
    .line 39
    iput-object p11, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 40
    .line 41
    iput-object p12, p0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 42
    .line 43
    iput-object p5, p0, Landroidx/glance/appwidget/protobuf/V;->e:Landroidx/glance/appwidget/protobuf/S;

    .line 44
    .line 45
    iput-object p13, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 46
    .line 47
    return-void
.end method

.method public static B(Landroidx/glance/appwidget/protobuf/f0;Landroidx/glance/appwidget/protobuf/X;Landroidx/glance/appwidget/protobuf/F;Landroidx/glance/appwidget/protobuf/m0;Landroidx/glance/appwidget/protobuf/q;Landroidx/glance/appwidget/protobuf/M;)Landroidx/glance/appwidget/protobuf/V;
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/glance/appwidget/protobuf/f0;",
            "Landroidx/glance/appwidget/protobuf/X;",
            "Landroidx/glance/appwidget/protobuf/F;",
            "Landroidx/glance/appwidget/protobuf/m0<",
            "**>;",
            "Landroidx/glance/appwidget/protobuf/q<",
            "*>;",
            "Landroidx/glance/appwidget/protobuf/M;",
            ")",
            "Landroidx/glance/appwidget/protobuf/V<",
            "TT;>;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/f0;->b:Ljava/lang/String;

    .line 2
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    .line 3
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const v6, 0xd800

    if-lt v4, v6, :cond_0

    const/4 v4, 0x1

    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 4
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_1

    move v4, v7

    goto :goto_0

    :cond_0
    const/4 v7, 0x1

    :cond_1
    add-int/lit8 v4, v7, 0x1

    .line 5
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_3

    and-int/lit16 v7, v7, 0x1fff

    const/16 v9, 0xd

    :goto_1
    add-int/lit8 v10, v4, 0x1

    .line 6
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_2

    and-int/lit16 v4, v4, 0x1fff

    shl-int/2addr v4, v9

    or-int/2addr v7, v4

    add-int/lit8 v9, v9, 0xd

    move v4, v10

    goto :goto_1

    :cond_2
    shl-int/2addr v4, v9

    or-int/2addr v7, v4

    move v4, v10

    :cond_3
    if-nez v7, :cond_4

    .line 7
    sget-object v7, Landroidx/glance/appwidget/protobuf/V;->p:[I

    move v9, v3

    move v10, v9

    move v11, v10

    move v12, v11

    move v13, v12

    move/from16 v16, v13

    move-object v15, v7

    move/from16 v7, v16

    goto/16 :goto_a

    :cond_4
    add-int/lit8 v7, v4, 0x1

    .line 8
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_6

    and-int/lit16 v4, v4, 0x1fff

    const/16 v9, 0xd

    :goto_2
    add-int/lit8 v10, v7, 0x1

    .line 9
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_5

    and-int/lit16 v7, v7, 0x1fff

    shl-int/2addr v7, v9

    or-int/2addr v4, v7

    add-int/lit8 v9, v9, 0xd

    move v7, v10

    goto :goto_2

    :cond_5
    shl-int/2addr v7, v9

    or-int/2addr v4, v7

    move v7, v10

    :cond_6
    add-int/lit8 v9, v7, 0x1

    .line 10
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_8

    and-int/lit16 v7, v7, 0x1fff

    const/16 v10, 0xd

    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 11
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v6, :cond_7

    and-int/lit16 v9, v9, 0x1fff

    shl-int/2addr v9, v10

    or-int/2addr v7, v9

    add-int/lit8 v10, v10, 0xd

    move v9, v11

    goto :goto_3

    :cond_7
    shl-int/2addr v9, v10

    or-int/2addr v7, v9

    move v9, v11

    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 12
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v6, :cond_a

    and-int/lit16 v9, v9, 0x1fff

    const/16 v11, 0xd

    :goto_4
    add-int/lit8 v12, v10, 0x1

    .line 13
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v6, :cond_9

    and-int/lit16 v10, v10, 0x1fff

    shl-int/2addr v10, v11

    or-int/2addr v9, v10

    add-int/lit8 v11, v11, 0xd

    move v10, v12

    goto :goto_4

    :cond_9
    shl-int/2addr v10, v11

    or-int/2addr v9, v10

    move v10, v12

    :cond_a
    add-int/lit8 v11, v10, 0x1

    .line 14
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v6, :cond_c

    and-int/lit16 v10, v10, 0x1fff

    const/16 v12, 0xd

    :goto_5
    add-int/lit8 v13, v11, 0x1

    .line 15
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_b

    and-int/lit16 v11, v11, 0x1fff

    shl-int/2addr v11, v12

    or-int/2addr v10, v11

    add-int/lit8 v12, v12, 0xd

    move v11, v13

    goto :goto_5

    :cond_b
    shl-int/2addr v11, v12

    or-int/2addr v10, v11

    move v11, v13

    :cond_c
    add-int/lit8 v12, v11, 0x1

    .line 16
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_e

    and-int/lit16 v11, v11, 0x1fff

    const/16 v13, 0xd

    :goto_6
    add-int/lit8 v14, v12, 0x1

    .line 17
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_d

    and-int/lit16 v12, v12, 0x1fff

    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    add-int/lit8 v13, v13, 0xd

    move v12, v14

    goto :goto_6

    :cond_d
    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    move v12, v14

    :cond_e
    add-int/lit8 v13, v12, 0x1

    .line 18
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_10

    and-int/lit16 v12, v12, 0x1fff

    const/16 v14, 0xd

    :goto_7
    add-int/lit8 v15, v13, 0x1

    .line 19
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_f

    and-int/lit16 v13, v13, 0x1fff

    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    add-int/lit8 v14, v14, 0xd

    move v13, v15

    goto :goto_7

    :cond_f
    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    move v13, v15

    :cond_10
    add-int/lit8 v14, v13, 0x1

    .line 20
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_12

    and-int/lit16 v13, v13, 0x1fff

    const/16 v15, 0xd

    :goto_8
    add-int/lit8 v16, v14, 0x1

    .line 21
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_11

    and-int/lit16 v14, v14, 0x1fff

    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    add-int/lit8 v15, v15, 0xd

    move/from16 v14, v16

    goto :goto_8

    :cond_11
    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    move/from16 v14, v16

    :cond_12
    add-int/lit8 v15, v14, 0x1

    .line 22
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_14

    and-int/lit16 v14, v14, 0x1fff

    const/16 v16, 0xd

    :goto_9
    add-int/lit8 v17, v15, 0x1

    .line 23
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_13

    and-int/lit16 v15, v15, 0x1fff

    shl-int v15, v15, v16

    or-int/2addr v14, v15

    add-int/lit8 v16, v16, 0xd

    move/from16 v15, v17

    goto :goto_9

    :cond_13
    shl-int v15, v15, v16

    or-int/2addr v14, v15

    move/from16 v15, v17

    :cond_14
    add-int v16, v14, v12

    add-int v13, v16, v13

    .line 24
    new-array v13, v13, [I

    mul-int/lit8 v16, v4, 0x2

    add-int v16, v16, v7

    move v7, v12

    move v12, v9

    move v9, v7

    move v7, v4

    move v4, v15

    move-object v15, v13

    move v13, v10

    move/from16 v10, v16

    move/from16 v16, v14

    .line 25
    :goto_a
    sget-object v14, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 26
    iget-object v3, v0, Landroidx/glance/appwidget/protobuf/f0;->a:Landroidx/glance/appwidget/protobuf/S;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    mul-int/lit8 v8, v11, 0x3

    .line 27
    new-array v8, v8, [I

    const/4 v5, 0x2

    mul-int/2addr v11, v5

    .line 28
    new-array v11, v11, [Ljava/lang/Object;

    add-int v9, v16, v9

    move/from16 v23, v9

    move/from16 v22, v16

    const/4 v5, 0x0

    const/16 v20, 0x0

    :goto_b
    if-ge v4, v2, :cond_35

    add-int/lit8 v24, v4, 0x1

    .line 29
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_16

    and-int/lit16 v4, v4, 0x1fff

    move/from16 v6, v24

    const/16 v24, 0xd

    :goto_c
    add-int/lit8 v26, v6, 0x1

    .line 30
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    move/from16 v27, v2

    const v2, 0xd800

    if-lt v6, v2, :cond_15

    and-int/lit16 v2, v6, 0x1fff

    shl-int v2, v2, v24

    or-int/2addr v4, v2

    add-int/lit8 v24, v24, 0xd

    move/from16 v6, v26

    move/from16 v2, v27

    goto :goto_c

    :cond_15
    shl-int v2, v6, v24

    or-int/2addr v4, v2

    move/from16 v2, v26

    goto :goto_d

    :cond_16
    move/from16 v27, v2

    move/from16 v2, v24

    :goto_d
    add-int/lit8 v6, v2, 0x1

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    move/from16 v24, v4

    const v4, 0xd800

    if-lt v2, v4, :cond_18

    and-int/lit16 v2, v2, 0x1fff

    const/16 v26, 0xd

    :goto_e
    add-int/lit8 v28, v6, 0x1

    .line 32
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    if-lt v6, v4, :cond_17

    and-int/lit16 v4, v6, 0x1fff

    shl-int v4, v4, v26

    or-int/2addr v2, v4

    add-int/lit8 v26, v26, 0xd

    move/from16 v6, v28

    const v4, 0xd800

    goto :goto_e

    :cond_17
    shl-int v4, v6, v26

    or-int/2addr v2, v4

    move/from16 v6, v28

    :cond_18
    and-int/lit16 v4, v2, 0xff

    move/from16 v26, v7

    and-int/lit16 v7, v2, 0x400

    if-eqz v7, :cond_19

    add-int/lit8 v7, v20, 0x1

    .line 33
    aput v5, v15, v20

    move/from16 v20, v7

    .line 34
    :cond_19
    iget-object v7, v0, Landroidx/glance/appwidget/protobuf/f0;->c:[Ljava/lang/Object;

    move-object/from16 v32, v7

    const/16 v7, 0x33

    if-lt v4, v7, :cond_22

    add-int/lit8 v7, v6, 0x1

    .line 35
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    move/from16 v28, v7

    const v7, 0xd800

    if-lt v6, v7, :cond_1b

    and-int/lit16 v6, v6, 0x1fff

    move/from16 v7, v28

    const/16 v28, 0xd

    :goto_f
    add-int/lit8 v33, v7, 0x1

    .line 36
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    move/from16 v34, v6

    const v6, 0xd800

    if-lt v7, v6, :cond_1a

    and-int/lit16 v6, v7, 0x1fff

    shl-int v6, v6, v28

    or-int v6, v34, v6

    add-int/lit8 v28, v28, 0xd

    move/from16 v7, v33

    goto :goto_f

    :cond_1a
    shl-int v6, v7, v28

    or-int v6, v34, v6

    move/from16 v7, v33

    goto :goto_10

    :cond_1b
    move/from16 v7, v28

    :goto_10
    move/from16 v28, v6

    add-int/lit8 v6, v4, -0x33

    move/from16 v33, v7

    const/16 v7, 0x9

    if-eq v6, v7, :cond_1c

    const/16 v7, 0x11

    if-ne v6, v7, :cond_1d

    :cond_1c
    move-object/from16 v34, v8

    const/4 v7, 0x1

    const/4 v8, 0x2

    goto :goto_12

    :cond_1d
    const/16 v7, 0xc

    if-ne v6, v7, :cond_1e

    .line 37
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/f0;->c()Landroidx/glance/appwidget/protobuf/c0;

    move-result-object v6

    sget-object v7, Landroidx/glance/appwidget/protobuf/c0;->PROTO2:Landroidx/glance/appwidget/protobuf/c0;

    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1f

    and-int/lit16 v6, v2, 0x800

    if-eqz v6, :cond_1e

    goto :goto_11

    :cond_1e
    move-object/from16 v34, v8

    const/4 v7, 0x1

    const/4 v8, 0x2

    goto :goto_13

    :cond_1f
    :goto_11
    const/4 v6, 0x3

    move-object/from16 v34, v8

    const/4 v7, 0x1

    const/4 v8, 0x2

    .line 38
    invoke-static {v5, v6, v8, v7}, LJ3/J;->b(IIII)I

    move-result v6

    add-int/lit8 v19, v10, 0x1

    aget-object v10, v32, v10

    aput-object v10, v11, v6

    move/from16 v10, v19

    goto :goto_13

    :goto_12
    const/4 v6, 0x3

    .line 39
    invoke-static {v5, v6, v8, v7}, LJ3/J;->b(IIII)I

    move-result v6

    add-int/lit8 v7, v10, 0x1

    aget-object v10, v32, v10

    aput-object v10, v11, v6

    move v10, v7

    :goto_13
    mul-int/lit8 v6, v28, 0x2

    .line 40
    aget-object v7, v32, v6

    .line 41
    instance-of v8, v7, Ljava/lang/reflect/Field;

    if-eqz v8, :cond_20

    .line 42
    check-cast v7, Ljava/lang/reflect/Field;

    goto :goto_14

    .line 43
    :cond_20
    check-cast v7, Ljava/lang/String;

    invoke-static {v3, v7}, Landroidx/glance/appwidget/protobuf/V;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    .line 44
    aput-object v7, v32, v6

    .line 45
    :goto_14
    invoke-virtual {v14, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v7

    long-to-int v7, v7

    add-int/lit8 v6, v6, 0x1

    .line 46
    aget-object v8, v32, v6

    move/from16 v28, v6

    .line 47
    instance-of v6, v8, Ljava/lang/reflect/Field;

    if-eqz v6, :cond_21

    .line 48
    check-cast v8, Ljava/lang/reflect/Field;

    :goto_15
    move/from16 v28, v7

    goto :goto_16

    .line 49
    :cond_21
    check-cast v8, Ljava/lang/String;

    invoke-static {v3, v8}, Landroidx/glance/appwidget/protobuf/V;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    .line 50
    aput-object v8, v32, v28

    goto :goto_15

    .line 51
    :goto_16
    invoke-virtual {v14, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v6

    long-to-int v6, v6

    move/from16 v29, v9

    move/from16 v7, v28

    move/from16 v28, v33

    const/16 v21, 0x2

    move v9, v6

    const/4 v6, 0x0

    goto/16 :goto_22

    :cond_22
    move-object/from16 v34, v8

    add-int/lit8 v7, v10, 0x1

    .line 52
    aget-object v8, v32, v10

    check-cast v8, Ljava/lang/String;

    invoke-static {v3, v8}, Landroidx/glance/appwidget/protobuf/V;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v8

    move/from16 v28, v7

    const/16 v7, 0x9

    if-eq v4, v7, :cond_23

    const/16 v7, 0x11

    if-ne v4, v7, :cond_24

    :cond_23
    move/from16 v29, v9

    const/4 v9, 0x1

    const/4 v10, 0x2

    goto/16 :goto_1a

    :cond_24
    const/16 v7, 0x1b

    if-eq v4, v7, :cond_25

    const/16 v7, 0x31

    if-ne v4, v7, :cond_26

    :cond_25
    move/from16 v29, v9

    move/from16 v19, v10

    const/4 v9, 0x1

    const/4 v10, 0x2

    goto :goto_19

    :cond_26
    const/16 v7, 0xc

    if-eq v4, v7, :cond_2b

    const/16 v7, 0x1e

    if-eq v4, v7, :cond_2b

    const/16 v7, 0x2c

    if-ne v4, v7, :cond_27

    goto :goto_17

    :cond_27
    const/16 v7, 0x32

    if-ne v4, v7, :cond_29

    add-int/lit8 v7, v22, 0x1

    .line 53
    aput v5, v15, v22

    .line 54
    div-int/lit8 v22, v5, 0x3

    const/16 v21, 0x2

    mul-int/lit8 v22, v22, 0x2

    add-int/lit8 v29, v10, 0x2

    aget-object v28, v32, v28

    aput-object v28, v11, v22

    move/from16 v30, v7

    and-int/lit16 v7, v2, 0x800

    if-eqz v7, :cond_28

    add-int/lit8 v22, v22, 0x1

    add-int/lit8 v7, v10, 0x3

    .line 55
    aget-object v10, v32, v29

    aput-object v10, v11, v22

    move/from16 v29, v9

    move/from16 v22, v30

    goto :goto_1c

    :cond_28
    move/from16 v7, v29

    move/from16 v22, v30

    move/from16 v29, v9

    goto :goto_1c

    :cond_29
    move/from16 v29, v9

    :cond_2a
    const/4 v9, 0x1

    goto :goto_1b

    .line 56
    :cond_2b
    :goto_17
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/f0;->c()Landroidx/glance/appwidget/protobuf/c0;

    move-result-object v7

    move/from16 v29, v9

    sget-object v9, Landroidx/glance/appwidget/protobuf/c0;->PROTO2:Landroidx/glance/appwidget/protobuf/c0;

    if-eq v7, v9, :cond_2c

    and-int/lit16 v7, v2, 0x800

    if-eqz v7, :cond_2a

    :cond_2c
    const/4 v7, 0x3

    move/from16 v19, v10

    const/4 v9, 0x1

    const/4 v10, 0x2

    .line 57
    invoke-static {v5, v7, v10, v9}, LJ3/J;->b(IIII)I

    move-result v7

    add-int/lit8 v19, v19, 0x2

    aget-object v21, v32, v28

    aput-object v21, v11, v7

    :goto_18
    move/from16 v7, v19

    goto :goto_1c

    :goto_19
    const/4 v7, 0x3

    .line 58
    invoke-static {v5, v7, v10, v9}, LJ3/J;->b(IIII)I

    move-result v7

    add-int/lit8 v19, v19, 0x2

    aget-object v21, v32, v28

    aput-object v21, v11, v7

    goto :goto_18

    :goto_1a
    const/4 v7, 0x3

    .line 59
    invoke-static {v5, v7, v10, v9}, LJ3/J;->b(IIII)I

    move-result v7

    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v10

    aput-object v10, v11, v7

    :goto_1b
    move/from16 v7, v28

    .line 60
    :goto_1c
    invoke-virtual {v14, v8}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v8, v9

    and-int/lit16 v9, v2, 0x1000

    if-eqz v9, :cond_30

    const/16 v9, 0x11

    if-gt v4, v9, :cond_30

    add-int/lit8 v9, v6, 0x1

    .line 61
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    const v10, 0xd800

    if-lt v6, v10, :cond_2e

    and-int/lit16 v6, v6, 0x1fff

    const/16 v25, 0xd

    :goto_1d
    add-int/lit8 v28, v9, 0x1

    .line 62
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v10, :cond_2d

    and-int/lit16 v9, v9, 0x1fff

    shl-int v9, v9, v25

    or-int/2addr v6, v9

    add-int/lit8 v25, v25, 0xd

    move/from16 v9, v28

    goto :goto_1d

    :cond_2d
    shl-int v9, v9, v25

    or-int/2addr v6, v9

    :goto_1e
    const/16 v21, 0x2

    goto :goto_1f

    :cond_2e
    move/from16 v28, v9

    goto :goto_1e

    :goto_1f
    mul-int/lit8 v9, v26, 0x2

    .line 63
    div-int/lit8 v25, v6, 0x20

    add-int v25, v25, v9

    .line 64
    aget-object v9, v32, v25

    .line 65
    instance-of v10, v9, Ljava/lang/reflect/Field;

    if-eqz v10, :cond_2f

    .line 66
    check-cast v9, Ljava/lang/reflect/Field;

    goto :goto_20

    .line 67
    :cond_2f
    check-cast v9, Ljava/lang/String;

    invoke-static {v3, v9}, Landroidx/glance/appwidget/protobuf/V;->N(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    .line 68
    aput-object v9, v32, v25

    .line 69
    :goto_20
    invoke-virtual {v14, v9}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v9, v9

    .line 70
    rem-int/lit8 v6, v6, 0x20

    goto :goto_21

    :cond_30
    const/16 v21, 0x2

    const v9, 0xfffff

    move/from16 v28, v6

    const/4 v6, 0x0

    :goto_21
    const/16 v10, 0x12

    if-lt v4, v10, :cond_31

    const/16 v10, 0x31

    if-gt v4, v10, :cond_31

    add-int/lit8 v10, v23, 0x1

    .line 71
    aput v8, v15, v23

    move/from16 v23, v10

    :cond_31
    move v10, v7

    move v7, v8

    :goto_22
    add-int/lit8 v8, v5, 0x1

    .line 72
    aput v24, v34, v5

    add-int/lit8 v24, v5, 0x2

    move-object/from16 v25, v1

    and-int/lit16 v1, v2, 0x200

    if-eqz v1, :cond_32

    const/high16 v1, 0x20000000

    goto :goto_23

    :cond_32
    const/4 v1, 0x0

    :goto_23
    move/from16 v31, v1

    and-int/lit16 v1, v2, 0x100

    if-eqz v1, :cond_33

    const/high16 v1, 0x10000000

    goto :goto_24

    :cond_33
    const/4 v1, 0x0

    :goto_24
    or-int v1, v31, v1

    and-int/lit16 v2, v2, 0x800

    if-eqz v2, :cond_34

    const/high16 v2, -0x80000000

    goto :goto_25

    :cond_34
    const/4 v2, 0x0

    :goto_25
    or-int/2addr v1, v2

    shl-int/lit8 v2, v4, 0x14

    or-int/2addr v1, v2

    or-int/2addr v1, v7

    .line 73
    aput v1, v34, v8

    add-int/lit8 v5, v5, 0x3

    shl-int/lit8 v1, v6, 0x14

    or-int/2addr v1, v9

    .line 74
    aput v1, v34, v24

    move-object/from16 v1, v25

    move/from16 v7, v26

    move/from16 v2, v27

    move/from16 v4, v28

    move/from16 v9, v29

    move-object/from16 v8, v34

    const v6, 0xd800

    goto/16 :goto_b

    :cond_35
    move-object/from16 v34, v8

    move/from16 v29, v9

    .line 75
    new-instance v9, Landroidx/glance/appwidget/protobuf/V;

    .line 76
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/f0;->c()Landroidx/glance/appwidget/protobuf/c0;

    iget-object v14, v0, Landroidx/glance/appwidget/protobuf/f0;->a:Landroidx/glance/appwidget/protobuf/S;

    move-object/from16 v18, p1

    move-object/from16 v19, p2

    move-object/from16 v20, p3

    move-object/from16 v21, p4

    move-object/from16 v22, p5

    move/from16 v17, v29

    move-object/from16 v10, v34

    invoke-direct/range {v9 .. v22}, Landroidx/glance/appwidget/protobuf/V;-><init>([I[Ljava/lang/Object;IILandroidx/glance/appwidget/protobuf/S;[IIILandroidx/glance/appwidget/protobuf/X;Landroidx/glance/appwidget/protobuf/F;Landroidx/glance/appwidget/protobuf/m0;Landroidx/glance/appwidget/protobuf/q;Landroidx/glance/appwidget/protobuf/M;)V

    return-object v9
.end method

.method public static C(I)J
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

.method public static D(JLjava/lang/Object;)I
    .locals 1

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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

.method public static E(JLjava/lang/Object;)J
    .locals 1

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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

.method public static T(I)I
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

.method public static X(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V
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
    check-cast p2, Landroidx/glance/appwidget/protobuf/m;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 10
    .line 11
    invoke-virtual {p2, p0, p1}, Landroidx/glance/appwidget/protobuf/l;->x(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    check-cast p1, Landroidx/glance/appwidget/protobuf/i;

    .line 16
    .line 17
    check-cast p2, Landroidx/glance/appwidget/protobuf/m;

    .line 18
    .line 19
    invoke-virtual {p2, p0, p1}, Landroidx/glance/appwidget/protobuf/m;->a(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static l(Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v1, "Mutating immutable message: "

    .line 11
    .line 12
    invoke-static {p0, v1}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static q(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;
    .locals 2

    .line 1
    check-cast p0, Landroidx/glance/appwidget/protobuf/x;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/x;->unknownFields:Landroidx/glance/appwidget/protobuf/n0;

    .line 4
    .line 5
    sget-object v1, Landroidx/glance/appwidget/protobuf/n0;->f:Landroidx/glance/appwidget/protobuf/n0;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, Landroidx/glance/appwidget/protobuf/n0;

    .line 10
    .line 11
    invoke-direct {v0}, Landroidx/glance/appwidget/protobuf/n0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Landroidx/glance/appwidget/protobuf/x;->unknownFields:Landroidx/glance/appwidget/protobuf/n0;

    .line 15
    .line 16
    :cond_0
    return-object v0
.end method

.method public static t(Ljava/lang/Object;)Z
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
    instance-of v0, p0, Landroidx/glance/appwidget/protobuf/x;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Landroidx/glance/appwidget/protobuf/x;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x;->m()Z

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


# virtual methods
.method public final A(IILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p1, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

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
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method

.method public final F(Ljava/lang/Object;[BIIIJLandroidx/glance/appwidget/protobuf/e$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p5}, Landroidx/glance/appwidget/protobuf/V;->o(I)Ljava/lang/Object;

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
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 12
    .line 13
    invoke-interface {p0, v1}, Landroidx/glance/appwidget/protobuf/M;->g(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/M;->h()Landroidx/glance/appwidget/protobuf/L;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {p0, v2, v1}, Landroidx/glance/appwidget/protobuf/M;->a(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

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
    invoke-interface {p0, p5}, Landroidx/glance/appwidget/protobuf/M;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, v1}, Landroidx/glance/appwidget/protobuf/M;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 34
    .line 35
    .line 36
    invoke-static {p2, p3, p8}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    iget p1, p8, Landroidx/glance/appwidget/protobuf/e$a;->a:I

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
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    throw p0
.end method

.method public final G(Ljava/lang/Object;[BIIILandroidx/glance/appwidget/protobuf/e$a;)I
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIII",
            "Landroidx/glance/appwidget/protobuf/e$a;",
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

    move-object/from16 v2, p2

    move/from16 v4, p4

    move/from16 v15, p5

    move-object/from16 v5, p6

    .line 1
    invoke-static {v1}, Landroidx/glance/appwidget/protobuf/V;->l(Ljava/lang/Object;)V

    .line 2
    sget-object v9, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    move/from16 v3, p3

    const/4 v6, -0x1

    const/4 v7, 0x0

    const v8, 0xfffff

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_0
    if-ge v3, v4, :cond_27

    add-int/lit8 v14, v3, 0x1

    .line 3
    aget-byte v3, v2, v3

    if-gez v3, :cond_0

    .line 4
    invoke-static {v3, v2, v14, v5}, Landroidx/glance/appwidget/protobuf/e;->f(I[BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v14

    .line 5
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    :cond_0
    move/from16 v26, v14

    move v14, v3

    move/from16 v3, v26

    const v16, 0xfffff

    ushr-int/lit8 v10, v14, 0x3

    move/from16 v17, v7

    and-int/lit8 v7, v14, 0x7

    .line 6
    iget v12, v0, Landroidx/glance/appwidget/protobuf/V;->d:I

    iget v11, v0, Landroidx/glance/appwidget/protobuf/V;->c:I

    const/4 v2, 0x3

    if-le v10, v6, :cond_2

    .line 7
    div-int/lit8 v6, v17, 0x3

    if-lt v10, v11, :cond_1

    if-gt v10, v12, :cond_1

    .line 8
    invoke-virtual {v0, v10, v6}, Landroidx/glance/appwidget/protobuf/V;->Q(II)I

    move-result v6

    goto :goto_1

    :cond_1
    const/4 v6, -0x1

    :goto_1
    const/4 v11, 0x0

    :goto_2
    move v12, v6

    goto :goto_3

    :cond_2
    if-lt v10, v11, :cond_3

    if-gt v10, v12, :cond_3

    const/4 v11, 0x0

    .line 9
    invoke-virtual {v0, v10, v11}, Landroidx/glance/appwidget/protobuf/V;->Q(II)I

    move-result v6

    goto :goto_2

    :cond_3
    const/4 v11, 0x0

    const/4 v6, -0x1

    goto :goto_2

    :goto_3
    const/16 v17, 0x0

    const/4 v6, -0x1

    if-ne v12, v6, :cond_4

    move v2, v3

    move/from16 v18, v6

    move/from16 v16, v8

    move-object/from16 v25, v9

    move v6, v10

    move v7, v11

    move/from16 v19, v7

    move-object v8, v0

    move-object v9, v1

    goto/16 :goto_1c

    :cond_4
    add-int/lit8 v18, v12, 0x1

    .line 10
    iget-object v6, v0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    aget v11, v6, v18

    .line 11
    invoke-static {v11}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    move-result v2

    move/from16 v20, v3

    and-int v3, v11, v16

    int-to-long v3, v3

    move-wide/from16 v21, v3

    const/16 v3, 0x11

    if-gt v2, v3, :cond_19

    add-int/lit8 v3, v12, 0x2

    .line 12
    aget v3, v6, v3

    ushr-int/lit8 v6, v3, 0x14

    const/4 v4, 0x1

    shl-int v23, v4, v6

    and-int v3, v3, v16

    move/from16 v6, v16

    if-eq v3, v8, :cond_7

    if-eq v8, v6, :cond_5

    int-to-long v4, v8

    .line 13
    invoke-virtual {v9, v1, v4, v5, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_5
    if-ne v3, v6, :cond_6

    const/4 v4, 0x0

    goto :goto_4

    :cond_6
    int-to-long v4, v3

    .line 14
    invoke-virtual {v9, v1, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v4

    :goto_4
    move v13, v3

    move/from16 v24, v4

    goto :goto_5

    :cond_7
    move/from16 v24, v13

    move v13, v8

    :goto_5
    const/4 v3, 0x5

    packed-switch v2, :pswitch_data_0

    move-object/from16 v8, p6

    move/from16 v18, v6

    move-object v7, v9

    move/from16 v11, v20

    const/16 v19, -0x1

    :goto_6
    move-object/from16 v9, p2

    goto/16 :goto_16

    :pswitch_0
    const/4 v2, 0x3

    if-ne v7, v2, :cond_8

    .line 15
    invoke-virtual {v0, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->z(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    shl-int/lit8 v3, v10, 0x3

    or-int/lit8 v7, v3, 0x4

    .line 16
    invoke-virtual {v0, v12}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    move-result-object v3

    move-object/from16 v4, p2

    move-object/from16 v8, p6

    move/from16 v18, v6

    move/from16 v5, v20

    const/16 v19, -0x1

    move/from16 v6, p4

    .line 17
    invoke-static/range {v2 .. v8}, Landroidx/glance/appwidget/protobuf/e;->j(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;[BIIILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v3

    move-object v11, v8

    move-object v8, v4

    .line 18
    invoke-virtual {v0, v1, v12, v2}, Landroidx/glance/appwidget/protobuf/V;->R(Ljava/lang/Object;ILjava/lang/Object;)V

    or-int v2, v24, v23

    :goto_7
    move v4, v13

    move v13, v2

    move-object v2, v8

    move v8, v4

    move/from16 v4, p4

    :goto_8
    move v6, v10

    move-object v5, v11

    :goto_9
    move v7, v12

    goto/16 :goto_0

    :cond_8
    move/from16 v18, v6

    const/16 v19, -0x1

    move-object/from16 v8, p6

    move-object v7, v9

    move/from16 v11, v20

    goto :goto_6

    :pswitch_1
    move-object/from16 v8, p2

    move-object/from16 v11, p6

    move/from16 v18, v6

    move/from16 v3, v20

    const/16 v19, -0x1

    if-nez v7, :cond_9

    .line 19
    invoke-static {v8, v3, v11}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v7

    .line 20
    iget-wide v2, v11, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 21
    invoke-static {v2, v3}, Landroidx/glance/appwidget/protobuf/j;->c(J)J

    move-result-wide v5

    move-object v2, v1

    move-object v1, v9

    move-wide/from16 v3, v21

    .line 22
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v9, v2

    or-int v2, v24, v23

    move-object v3, v9

    move-object v9, v1

    move-object v1, v3

    move v3, v13

    move v13, v2

    move-object v2, v8

    move v8, v3

    move/from16 v4, p4

    move v3, v7

    goto :goto_8

    :cond_9
    move-object/from16 v26, v9

    move-object v9, v1

    move-object/from16 v1, v26

    :cond_a
    move-object v7, v1

    move-object v1, v9

    move-object v9, v8

    move-object v8, v11

    move v11, v3

    goto/16 :goto_16

    :pswitch_2
    move-object v3, v9

    move-object v9, v1

    move-object v1, v3

    move-object/from16 v8, p2

    move-object/from16 v11, p6

    move/from16 v18, v6

    move/from16 v3, v20

    move-wide/from16 v4, v21

    const/16 v19, -0x1

    if-nez v7, :cond_a

    .line 23
    invoke-static {v8, v3, v11}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v3

    .line 24
    iget v2, v11, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 25
    invoke-static {v2}, Landroidx/glance/appwidget/protobuf/j;->b(I)I

    move-result v2

    .line 26
    invoke-virtual {v1, v9, v4, v5, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v2, v24, v23

    move-object v4, v9

    move-object v9, v1

    move-object v1, v4

    goto :goto_7

    :pswitch_3
    move-object v3, v9

    move-object v9, v1

    move-object v1, v3

    move-object/from16 v8, p2

    move/from16 v18, v6

    move/from16 v3, v20

    move-wide/from16 v4, v21

    const/16 v19, -0x1

    move-object/from16 v6, p6

    if-nez v7, :cond_d

    .line 27
    invoke-static {v8, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v3

    .line 28
    iget v2, v6, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 29
    invoke-virtual {v0, v12}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    move-result-object v7

    const/high16 v16, -0x80000000

    and-int v11, v11, v16

    if-eqz v11, :cond_b

    if-eqz v7, :cond_b

    .line 30
    invoke-interface {v7}, Landroidx/glance/appwidget/protobuf/z$c;->a()Z

    move-result v7

    if-eqz v7, :cond_c

    :cond_b
    move v7, v3

    goto :goto_a

    .line 31
    :cond_c
    invoke-static {v9}, Landroidx/glance/appwidget/protobuf/V;->q(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    move-result-object v4

    move v7, v3

    int-to-long v2, v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v4, v14, v2}, Landroidx/glance/appwidget/protobuf/n0;->c(ILjava/lang/Object;)V

    move-object v2, v9

    move-object v9, v1

    move-object v1, v2

    move/from16 v4, p4

    move-object v5, v6

    move v3, v7

    move-object v2, v8

    move v6, v10

    move v7, v12

    move v8, v13

    move/from16 v13, v24

    goto/16 :goto_0

    .line 32
    :goto_a
    invoke-virtual {v1, v9, v4, v5, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v2, v24, v23

    move-object v3, v9

    move-object v9, v1

    move-object v1, v3

    move v3, v13

    move v13, v2

    move-object v2, v8

    move v8, v3

    :goto_b
    move/from16 v4, p4

    move-object v5, v6

    move v3, v7

    :goto_c
    move v6, v10

    goto/16 :goto_9

    :cond_d
    move-object v7, v1

    move v11, v3

    move-object v1, v9

    move-object v9, v8

    :goto_d
    move-object v8, v6

    goto/16 :goto_16

    :pswitch_4
    move-object v2, v9

    move-object v9, v1

    move-object v1, v2

    move-object/from16 v8, p2

    move/from16 v18, v6

    move/from16 v3, v20

    move-wide/from16 v4, v21

    const/4 v2, 0x2

    const/16 v19, -0x1

    move-object/from16 v6, p6

    if-ne v7, v2, :cond_d

    .line 33
    invoke-static {v8, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->a([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v3

    .line 34
    iget-object v2, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v1, v9, v4, v5, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    or-int v2, v24, v23

    move-object v4, v9

    move-object v9, v1

    move-object v1, v4

    move v4, v13

    move v13, v2

    move-object v2, v8

    move v8, v4

    :goto_e
    move/from16 v4, p4

    move-object v5, v6

    goto :goto_c

    :pswitch_5
    move-object v2, v9

    move-object v9, v1

    move-object v1, v2

    move-object/from16 v8, p2

    move/from16 v18, v6

    move/from16 v3, v20

    const/4 v2, 0x2

    const/16 v19, -0x1

    move-object/from16 v6, p6

    if-ne v7, v2, :cond_e

    move-object v2, v1

    .line 35
    invoke-virtual {v0, v12, v9}, Landroidx/glance/appwidget/protobuf/V;->z(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v4, v2

    .line 36
    invoke-virtual {v0, v12}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    move-result-object v2

    move-object v5, v4

    move v4, v3

    move-object v3, v8

    move-object v8, v5

    move/from16 v5, p4

    .line 37
    invoke-static/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/e;->k(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;[BIILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v2

    move-object/from16 v26, v3

    move-object v3, v1

    move-object/from16 v1, v26

    .line 38
    invoke-virtual {v0, v9, v12, v3}, Landroidx/glance/appwidget/protobuf/V;->R(Ljava/lang/Object;ILjava/lang/Object;)V

    or-int v3, v24, v23

    move v4, v2

    move-object v2, v1

    move-object v1, v9

    move-object v9, v8

    move v8, v13

    move v13, v3

    move v3, v4

    goto :goto_e

    :cond_e
    move-object/from16 v26, v8

    move-object v8, v1

    move-object/from16 v1, v26

    :cond_f
    move-object v7, v9

    move-object v9, v1

    move-object v1, v7

    move v11, v3

    :goto_f
    move-object v7, v8

    goto :goto_d

    :pswitch_6
    move/from16 v18, v6

    move-object v8, v9

    move/from16 v3, v20

    move-wide/from16 v4, v21

    const/4 v2, 0x2

    const/16 v19, -0x1

    move-object/from16 v6, p6

    move-object v9, v1

    move-object/from16 v1, p2

    if-ne v7, v2, :cond_f

    const/high16 v2, 0x20000000

    and-int/2addr v2, v11

    .line 39
    const-string v7, ""

    if-eqz v2, :cond_12

    .line 40
    invoke-static {v1, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v2

    .line 41
    iget v3, v6, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    if-ltz v3, :cond_11

    if-nez v3, :cond_10

    .line 42
    iput-object v7, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    goto :goto_11

    .line 43
    :cond_10
    sget-object v7, Landroidx/glance/appwidget/protobuf/q0;->a:Landroidx/glance/appwidget/protobuf/q0$b;

    invoke-virtual {v7, v1, v2, v3}, Landroidx/glance/appwidget/protobuf/q0$b;->a([BII)Ljava/lang/String;

    move-result-object v7

    .line 44
    iput-object v7, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    :goto_10
    add-int/2addr v2, v3

    :goto_11
    move v3, v2

    goto :goto_12

    .line 45
    :cond_11
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    move-result-object v0

    throw v0

    .line 46
    :cond_12
    invoke-static {v1, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v2

    .line 47
    iget v3, v6, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    if-ltz v3, :cond_14

    if-nez v3, :cond_13

    .line 48
    iput-object v7, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    goto :goto_11

    .line 49
    :cond_13
    new-instance v7, Ljava/lang/String;

    sget-object v11, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    invoke-direct {v7, v1, v2, v3, v11}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v7, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    goto :goto_10

    .line 50
    :goto_12
    iget-object v2, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    invoke-virtual {v8, v9, v4, v5, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_13
    or-int v2, v24, v23

    move v4, v2

    move-object v2, v1

    move-object v1, v9

    move-object v9, v8

    move v8, v13

    move v13, v4

    goto/16 :goto_e

    .line 51
    :cond_14
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    move-result-object v0

    throw v0

    :pswitch_7
    move/from16 v18, v6

    move-object v8, v9

    move/from16 v3, v20

    move-wide/from16 v4, v21

    const/16 v19, -0x1

    move-object/from16 v6, p6

    move-object v9, v1

    move-object/from16 v1, p2

    if-nez v7, :cond_f

    .line 52
    invoke-static {v1, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v3

    move v7, v3

    .line 53
    iget-wide v2, v6, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    const-wide/16 v20, 0x0

    cmp-long v2, v2, v20

    if-eqz v2, :cond_15

    const/4 v2, 0x1

    goto :goto_14

    :cond_15
    const/4 v2, 0x0

    .line 54
    :goto_14
    sget-object v3, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    invoke-virtual {v3, v2, v4, v5, v9}, Landroidx/glance/appwidget/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    or-int v2, v24, v23

    move v3, v2

    move-object v2, v1

    move-object v1, v9

    move-object v9, v8

    move v8, v13

    move v13, v3

    goto/16 :goto_b

    :pswitch_8
    move/from16 v18, v6

    move-object v8, v9

    move/from16 v11, v20

    move-wide/from16 v4, v21

    const/16 v19, -0x1

    move-object/from16 v6, p6

    move-object v9, v1

    move-object/from16 v1, p2

    if-ne v7, v3, :cond_16

    .line 55
    invoke-static {v11, v1}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    move-result v2

    invoke-virtual {v8, v9, v4, v5, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    add-int/lit8 v3, v11, 0x4

    goto :goto_13

    :cond_16
    move-object v7, v9

    move-object v9, v1

    move-object v1, v7

    goto/16 :goto_f

    :pswitch_9
    move/from16 v18, v6

    move-object v8, v9

    move/from16 v11, v20

    move-wide/from16 v4, v21

    const/4 v2, 0x1

    const/16 v19, -0x1

    move-object/from16 v6, p6

    move-object v9, v1

    move-object/from16 v1, p2

    if-ne v7, v2, :cond_17

    move-wide v3, v4

    .line 56
    invoke-static {v11, v1}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    move-result-wide v5

    move-object v2, v9

    move-object v9, v1

    move-object v1, v8

    move-object/from16 v8, p6

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v26, v2

    move-object v2, v1

    move-object/from16 v1, v26

    add-int/lit8 v3, v11, 0x8

    :goto_15
    or-int v4, v24, v23

    move-object v5, v9

    move-object v9, v2

    move-object v2, v5

    move-object v5, v8

    move v6, v10

    move v7, v12

    move v8, v13

    move v13, v4

    move/from16 v4, p4

    goto/16 :goto_0

    :cond_17
    move-object v2, v9

    move-object v9, v1

    move-object v1, v2

    move-object v2, v8

    move-object v8, v6

    :cond_18
    move-object v7, v2

    goto/16 :goto_16

    :pswitch_a
    move-object/from16 v8, p6

    move/from16 v18, v6

    move-object v2, v9

    move/from16 v11, v20

    move-wide/from16 v3, v21

    const/16 v19, -0x1

    move-object/from16 v9, p2

    if-nez v7, :cond_18

    .line 57
    invoke-static {v9, v11, v8}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v5

    .line 58
    iget v6, v8, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    invoke-virtual {v2, v1, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v3, v24, v23

    move-object v4, v9

    move-object v9, v2

    move-object v2, v4

    move v4, v13

    move v13, v3

    move v3, v5

    move-object v5, v8

    move v8, v4

    move/from16 v4, p4

    goto/16 :goto_c

    :pswitch_b
    move-object/from16 v8, p6

    move/from16 v18, v6

    move-object v2, v9

    move/from16 v11, v20

    move-wide/from16 v3, v21

    const/16 v19, -0x1

    move-object/from16 v9, p2

    if-nez v7, :cond_18

    .line 59
    invoke-static {v9, v11, v8}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v7

    .line 60
    iget-wide v5, v8, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    move-object/from16 v26, v2

    move-object v2, v1

    move-object/from16 v1, v26

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v26, v2

    move-object v2, v1

    move-object/from16 v1, v26

    or-int v3, v24, v23

    move-object v4, v9

    move-object v9, v2

    move-object v2, v4

    move/from16 v4, p4

    move-object v5, v8

    move v6, v10

    move v8, v13

    move v13, v3

    move v3, v7

    goto/16 :goto_9

    :pswitch_c
    move-object/from16 v8, p6

    move/from16 v18, v6

    move-object v2, v9

    move/from16 v11, v20

    move-wide/from16 v4, v21

    const/16 v19, -0x1

    move-object/from16 v9, p2

    if-ne v7, v3, :cond_18

    .line 61
    invoke-static {v11, v9}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    .line 62
    sget-object v6, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    invoke-virtual {v6, v1, v4, v5, v3}, Landroidx/glance/appwidget/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    add-int/lit8 v3, v11, 0x4

    goto/16 :goto_15

    :pswitch_d
    move-object/from16 v8, p6

    move/from16 v18, v6

    move-object v2, v9

    move/from16 v11, v20

    move-wide/from16 v4, v21

    const/4 v3, 0x1

    const/16 v19, -0x1

    move-object/from16 v9, p2

    if-ne v7, v3, :cond_18

    .line 63
    invoke-static {v11, v9}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    .line 64
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    move-wide v3, v4

    move-wide v5, v6

    move-object v7, v2

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    move-object v1, v2

    add-int/lit8 v3, v11, 0x8

    or-int v2, v24, v23

    move/from16 v4, p4

    move-object v5, v8

    move v6, v10

    move v8, v13

    move v13, v2

    move-object v2, v9

    move-object v9, v7

    goto/16 :goto_9

    :goto_16
    move-object v9, v1

    move-object/from16 v25, v7

    move-object v5, v8

    move v6, v10

    move v2, v11

    move v7, v12

    move/from16 v16, v13

    move/from16 v18, v19

    move/from16 v13, v24

    const/16 v19, 0x0

    move-object v8, v0

    goto/16 :goto_1c

    :cond_19
    move-object v3, v9

    move/from16 v18, v16

    move-wide/from16 v5, v21

    const/16 v19, -0x1

    move-object/from16 v9, p2

    const/16 v4, 0x1b

    if-ne v2, v4, :cond_1d

    const/4 v4, 0x2

    if-ne v7, v4, :cond_1c

    .line 65
    invoke-virtual {v3, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/glance/appwidget/protobuf/z$e;

    .line 66
    invoke-interface {v2}, Landroidx/glance/appwidget/protobuf/z$e;->j()Z

    move-result v4

    if-nez v4, :cond_1b

    .line 67
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    if-nez v4, :cond_1a

    const/16 v4, 0xa

    goto :goto_17

    :cond_1a
    mul-int/lit8 v4, v4, 0x2

    .line 68
    :goto_17
    invoke-interface {v2, v4}, Landroidx/glance/appwidget/protobuf/z$e;->k(I)Landroidx/glance/appwidget/protobuf/z$e;

    move-result-object v2

    .line 69
    invoke-virtual {v3, v1, v5, v6, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1b
    move-object v6, v2

    .line 70
    invoke-virtual {v0, v12}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    move-result-object v1

    move-object v2, v9

    move-object v9, v3

    move-object v3, v2

    move/from16 v5, p4

    move-object/from16 v7, p6

    move v2, v14

    move/from16 v4, v20

    .line 71
    invoke-static/range {v1 .. v7}, Landroidx/glance/appwidget/protobuf/e;->d(Landroidx/glance/appwidget/protobuf/g0;I[BIILandroidx/glance/appwidget/protobuf/z$e;Landroidx/glance/appwidget/protobuf/e$a;)I

    move-result v1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v5, p6

    move v3, v1

    move v6, v10

    move v7, v12

    move-object/from16 v1, p1

    goto/16 :goto_0

    :cond_1c
    move-object v9, v3

    move/from16 v16, v8

    move-object/from16 v25, v9

    move/from16 v24, v13

    move/from16 v18, v19

    move/from16 v3, v20

    const/16 v19, 0x0

    goto/16 :goto_1a

    :cond_1d
    move-object v9, v3

    move/from16 v3, v20

    const/16 v1, 0x31

    if-gt v2, v1, :cond_1f

    move-wide v4, v5

    move-object v1, v9

    move v6, v10

    int-to-long v9, v11

    move-object/from16 v25, v1

    move v11, v2

    move/from16 v16, v8

    move v8, v12

    move/from16 v24, v13

    move/from16 v18, v19

    const/16 v19, 0x0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-wide v12, v4

    move v5, v14

    move/from16 v4, p4

    move-object/from16 v14, p6

    .line 72
    invoke-virtual/range {v0 .. v14}, Landroidx/glance/appwidget/protobuf/V;->I(Ljava/lang/Object;[BIIIIIIJIJLandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v7

    move v14, v5

    move v9, v6

    move v12, v8

    if-eq v7, v3, :cond_1e

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v5, p6

    move v3, v7

    move v6, v9

    :goto_18
    move v7, v12

    move/from16 v8, v16

    move/from16 v13, v24

    :goto_19
    move-object/from16 v9, v25

    goto/16 :goto_0

    :cond_1e
    move-object/from16 v8, p0

    move-object/from16 v5, p6

    move v2, v7

    move v6, v9

    move v7, v12

    move/from16 v13, v24

    move-object/from16 v9, p1

    goto/16 :goto_1c

    :cond_1f
    move-wide v4, v5

    move/from16 v16, v8

    move-object/from16 v25, v9

    move/from16 v24, v13

    move/from16 v18, v19

    const/16 v19, 0x0

    move v9, v2

    const/16 v0, 0x32

    if-ne v9, v0, :cond_21

    const/4 v2, 0x2

    if-eq v7, v2, :cond_20

    :goto_1a
    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v5, p6

    move v2, v3

    move v6, v10

    :goto_1b
    move v7, v12

    move/from16 v13, v24

    goto :goto_1c

    :cond_20
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v8, p6

    move-wide v6, v4

    move v5, v12

    move/from16 v4, p4

    .line 73
    invoke-virtual/range {v0 .. v8}, Landroidx/glance/appwidget/protobuf/V;->F(Ljava/lang/Object;[BIIIJLandroidx/glance/appwidget/protobuf/e$a;)V

    throw v17

    :cond_21
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v13, p6

    move v6, v10

    move v8, v11

    move-wide v10, v4

    move v5, v14

    move/from16 v4, p4

    .line 74
    invoke-virtual/range {v0 .. v13}, Landroidx/glance/appwidget/protobuf/V;->H(Ljava/lang/Object;[BIIIIIIIJILandroidx/glance/appwidget/protobuf/e$a;)I

    move-result v7

    move-object v8, v0

    move-object v9, v1

    move-object v5, v13

    if-eq v7, v3, :cond_22

    move-object/from16 v2, p2

    move/from16 v4, p4

    move v3, v7

    move-object v0, v8

    move-object v1, v9

    goto :goto_18

    :cond_22
    move v2, v7

    goto :goto_1b

    :goto_1c
    if-ne v14, v15, :cond_23

    if-eqz v15, :cond_23

    move/from16 v10, p4

    move v6, v2

    :goto_1d
    move/from16 v0, v16

    const v1, 0xfffff

    goto/16 :goto_20

    .line 75
    :cond_23
    iget-boolean v0, v8, Landroidx/glance/appwidget/protobuf/V;->f:Z

    if-eqz v0, :cond_26

    .line 76
    invoke-static {}, Landroidx/glance/appwidget/protobuf/p;->a()Landroidx/glance/appwidget/protobuf/p;

    move-result-object v0

    iget-object v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->d:Landroidx/glance/appwidget/protobuf/p;

    if-eq v1, v0, :cond_26

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    new-instance v0, Landroidx/glance/appwidget/protobuf/p$a;

    iget-object v3, v8, Landroidx/glance/appwidget/protobuf/V;->e:Landroidx/glance/appwidget/protobuf/S;

    invoke-direct {v0, v6, v3}, Landroidx/glance/appwidget/protobuf/p$a;-><init>(ILandroidx/glance/appwidget/protobuf/S;)V

    .line 79
    iget-object v1, v1, Landroidx/glance/appwidget/protobuf/p;->a:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/glance/appwidget/protobuf/x$e;

    if-nez v0, :cond_24

    .line 80
    invoke-static {v9}, Landroidx/glance/appwidget/protobuf/V;->q(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    move-result-object v4

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v0, v14

    .line 81
    invoke-static/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/e;->e(I[BIILandroidx/glance/appwidget/protobuf/n0;Landroidx/glance/appwidget/protobuf/e$a;)I

    move-result v2

    move/from16 v10, p4

    :goto_1e
    move v3, v2

    goto :goto_1f

    .line 82
    :cond_24
    move-object v0, v9

    check-cast v0, Landroidx/glance/appwidget/protobuf/x$c;

    .line 83
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 84
    iget-boolean v2, v1, Landroidx/glance/appwidget/protobuf/t;->b:Z

    if-eqz v2, :cond_25

    .line 85
    invoke-virtual {v1}, Landroidx/glance/appwidget/protobuf/t;->a()Landroidx/glance/appwidget/protobuf/t;

    move-result-object v1

    iput-object v1, v0, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 86
    :cond_25
    throw v17

    .line 87
    :cond_26
    invoke-static {v9}, Landroidx/glance/appwidget/protobuf/V;->q(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    move-result-object v4

    move-object/from16 v1, p2

    move/from16 v3, p4

    move-object/from16 v5, p6

    move v0, v14

    .line 88
    invoke-static/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/e;->e(I[BIILandroidx/glance/appwidget/protobuf/n0;Landroidx/glance/appwidget/protobuf/e$a;)I

    move-result v2

    move v10, v3

    goto :goto_1e

    :goto_1f
    move-object/from16 v2, p2

    move-object/from16 v5, p6

    move-object v0, v8

    move-object v1, v9

    move v4, v10

    move/from16 v8, v16

    goto/16 :goto_19

    :cond_27
    move v10, v4

    move/from16 v16, v8

    move-object/from16 v25, v9

    move/from16 v24, v13

    move-object v8, v0

    move-object v9, v1

    move v6, v3

    goto :goto_1d

    :goto_20
    if-eq v0, v1, :cond_28

    int-to-long v0, v0

    move-object/from16 v2, v25

    .line 89
    invoke-virtual {v2, v9, v0, v1, v13}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 90
    :cond_28
    iget v0, v8, Landroidx/glance/appwidget/protobuf/V;->i:I

    move v7, v0

    :goto_21
    iget v0, v8, Landroidx/glance/appwidget/protobuf/V;->j:I

    if-ge v7, v0, :cond_29

    .line 91
    iget-object v0, v8, Landroidx/glance/appwidget/protobuf/V;->h:[I

    aget v2, v0, v7

    iget-object v4, v8, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    const/4 v3, 0x0

    move-object/from16 v5, p1

    move-object v0, v8

    move-object v1, v9

    .line 92
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    goto :goto_21

    :cond_29
    if-nez v15, :cond_2b

    if-ne v6, v10, :cond_2a

    goto :goto_22

    .line 93
    :cond_2a
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->f()Landroidx/glance/appwidget/protobuf/A;

    move-result-object v0

    throw v0

    :cond_2b
    if-gt v6, v10, :cond_2c

    if-ne v14, v15, :cond_2c

    :goto_22
    return v6

    .line 94
    :cond_2c
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->f()Landroidx/glance/appwidget/protobuf/A;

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

.method public final H(Ljava/lang/Object;[BIIIIIIIJILandroidx/glance/appwidget/protobuf/e$a;)I
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIIJI",
            "Landroidx/glance/appwidget/protobuf/e$a;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move/from16 v7, p6

    .line 2
    .line 3
    move/from16 v1, p7

    .line 4
    .line 5
    move-wide/from16 v2, p10

    .line 6
    .line 7
    move/from16 v8, p12

    .line 8
    .line 9
    sget-object v4, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 10
    .line 11
    add-int/lit8 v5, v8, 0x2

    .line 12
    .line 13
    iget-object v6, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 14
    .line 15
    aget v5, v6, v5

    .line 16
    .line 17
    const v6, 0xfffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v5, v6

    .line 21
    int-to-long v5, v5

    .line 22
    const/4 v9, 0x2

    .line 23
    const/4 v10, 0x5

    .line 24
    const/4 v11, 0x1

    .line 25
    packed-switch p9, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :pswitch_0
    const/4 v2, 0x3

    .line 31
    if-ne v1, v2, :cond_6

    .line 32
    .line 33
    move/from16 v9, p5

    .line 34
    .line 35
    invoke-virtual {p0, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/V;->A(IILjava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    and-int/lit8 v1, v9, -0x8

    .line 40
    .line 41
    or-int/lit8 v5, v1, 0x4

    .line 42
    .line 43
    invoke-virtual {p0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    move-object v2, p2

    .line 48
    move v3, p3

    .line 49
    move/from16 v4, p4

    .line 50
    .line 51
    move-object/from16 v6, p13

    .line 52
    .line 53
    invoke-static/range {v0 .. v6}, Landroidx/glance/appwidget/protobuf/e;->j(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;[BIIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-virtual {p0, v7, v8, p1, v0}, Landroidx/glance/appwidget/protobuf/V;->S(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return v1

    .line 61
    :pswitch_1
    move-object/from16 v11, p13

    .line 62
    .line 63
    if-nez v1, :cond_6

    .line 64
    .line 65
    invoke-static {p2, p3, v11}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    iget-wide v0, v11, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 70
    .line 71
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/j;->c(J)J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 83
    .line 84
    .line 85
    return p0

    .line 86
    :pswitch_2
    move-object/from16 v11, p13

    .line 87
    .line 88
    if-nez v1, :cond_6

    .line 89
    .line 90
    invoke-static {p2, p3, v11}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    iget v0, v11, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 95
    .line 96
    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/j;->b(I)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 108
    .line 109
    .line 110
    return p0

    .line 111
    :pswitch_3
    move/from16 v9, p5

    .line 112
    .line 113
    move-object/from16 v11, p13

    .line 114
    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    invoke-static {p2, p3, v11}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    iget v1, v11, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 122
    .line 123
    invoke-virtual {p0, v8}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    if-eqz p0, :cond_1

    .line 128
    .line 129
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/z$c;->a()Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    if-eqz p0, :cond_0

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_0
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/V;->q(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    int-to-long v1, v1

    .line 141
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p0, v9, p1}, Landroidx/glance/appwidget/protobuf/n0;->c(ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return v0

    .line 149
    :cond_1
    :goto_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {v4, p1, v2, v3, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 157
    .line 158
    .line 159
    return v0

    .line 160
    :pswitch_4
    move-object/from16 v11, p13

    .line 161
    .line 162
    if-ne v1, v9, :cond_6

    .line 163
    .line 164
    invoke-static {p2, p3, v11}, Landroidx/glance/appwidget/protobuf/e;->a([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    iget-object v0, v11, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    .line 169
    .line 170
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 174
    .line 175
    .line 176
    return p0

    .line 177
    :pswitch_5
    move-object/from16 v11, p13

    .line 178
    .line 179
    if-ne v1, v9, :cond_6

    .line 180
    .line 181
    invoke-virtual {p0, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/V;->A(IILjava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    move-object v2, p2

    .line 190
    move v3, p3

    .line 191
    move/from16 v4, p4

    .line 192
    .line 193
    move-object v5, v11

    .line 194
    invoke-static/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/e;->k(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;[BIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {p0, v7, v8, p1, v0}, Landroidx/glance/appwidget/protobuf/V;->S(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    return v1

    .line 202
    :pswitch_6
    move-object/from16 v8, p13

    .line 203
    .line 204
    if-ne v1, v9, :cond_6

    .line 205
    .line 206
    invoke-static {p2, p3, v8}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    iget v1, v8, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 211
    .line 212
    if-nez v1, :cond_2

    .line 213
    .line 214
    const-string p0, ""

    .line 215
    .line 216
    invoke-virtual {v4, p1, v2, v3, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_2
    const/high16 v8, 0x20000000

    .line 221
    .line 222
    and-int v8, p8, v8

    .line 223
    .line 224
    if-eqz v8, :cond_4

    .line 225
    .line 226
    add-int v8, v0, v1

    .line 227
    .line 228
    sget-object v9, Landroidx/glance/appwidget/protobuf/q0;->a:Landroidx/glance/appwidget/protobuf/q0$b;

    .line 229
    .line 230
    invoke-virtual {v9, p2, v0, v8}, Landroidx/glance/appwidget/protobuf/q0$b;->c([BII)I

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    if-nez v8, :cond_3

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_3
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->b()Landroidx/glance/appwidget/protobuf/A;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    throw p0

    .line 242
    :cond_4
    :goto_1
    new-instance v8, Ljava/lang/String;

    .line 243
    .line 244
    sget-object v9, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    .line 245
    .line 246
    invoke-direct {v8, p2, v0, v1, v9}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v4, p1, v2, v3, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    add-int/2addr v0, v1

    .line 253
    :goto_2
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 254
    .line 255
    .line 256
    return v0

    .line 257
    :pswitch_7
    move-object/from16 v8, p13

    .line 258
    .line 259
    if-nez v1, :cond_6

    .line 260
    .line 261
    invoke-static {p2, p3, v8}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 262
    .line 263
    .line 264
    move-result p0

    .line 265
    iget-wide v0, v8, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 266
    .line 267
    const-wide/16 v8, 0x0

    .line 268
    .line 269
    cmp-long v0, v0, v8

    .line 270
    .line 271
    if-eqz v0, :cond_5

    .line 272
    .line 273
    goto :goto_3

    .line 274
    :cond_5
    const/4 v11, 0x0

    .line 275
    :goto_3
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 283
    .line 284
    .line 285
    return p0

    .line 286
    :pswitch_8
    if-ne v1, v10, :cond_6

    .line 287
    .line 288
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 289
    .line 290
    .line 291
    move-result p0

    .line 292
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    invoke-virtual {v4, p1, v2, v3, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    add-int/lit8 p0, p3, 0x4

    .line 300
    .line 301
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 302
    .line 303
    .line 304
    return p0

    .line 305
    :pswitch_9
    if-ne v1, v11, :cond_6

    .line 306
    .line 307
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 308
    .line 309
    .line 310
    move-result-wide v8

    .line 311
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    invoke-virtual {v4, p1, v2, v3, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    add-int/lit8 p0, p3, 0x8

    .line 319
    .line 320
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 321
    .line 322
    .line 323
    return p0

    .line 324
    :pswitch_a
    move-object/from16 v8, p13

    .line 325
    .line 326
    if-nez v1, :cond_6

    .line 327
    .line 328
    invoke-static {p2, p3, v8}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 329
    .line 330
    .line 331
    move-result p0

    .line 332
    iget v0, v8, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 333
    .line 334
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 342
    .line 343
    .line 344
    return p0

    .line 345
    :pswitch_b
    move-object/from16 v8, p13

    .line 346
    .line 347
    if-nez v1, :cond_6

    .line 348
    .line 349
    invoke-static {p2, p3, v8}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 350
    .line 351
    .line 352
    move-result p0

    .line 353
    iget-wide v0, v8, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 354
    .line 355
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 363
    .line 364
    .line 365
    return p0

    .line 366
    :pswitch_c
    if-ne v1, v10, :cond_6

    .line 367
    .line 368
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 369
    .line 370
    .line 371
    move-result p0

    .line 372
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 373
    .line 374
    .line 375
    move-result p0

    .line 376
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    invoke-virtual {v4, p1, v2, v3, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    add-int/lit8 p0, p3, 0x4

    .line 384
    .line 385
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 386
    .line 387
    .line 388
    return p0

    .line 389
    :pswitch_d
    if-ne v1, v11, :cond_6

    .line 390
    .line 391
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 392
    .line 393
    .line 394
    move-result-wide v8

    .line 395
    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 396
    .line 397
    .line 398
    move-result-wide v8

    .line 399
    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 400
    .line 401
    .line 402
    move-result-object p0

    .line 403
    invoke-virtual {v4, p1, v2, v3, p0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    add-int/lit8 p0, p3, 0x8

    .line 407
    .line 408
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 409
    .line 410
    .line 411
    return p0

    .line 412
    :cond_6
    :goto_4
    return p3

    .line 413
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

.method public final I(Ljava/lang/Object;[BIIIIIIJIJLandroidx/glance/appwidget/protobuf/e$a;)I
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BIIIIIIJIJ",
            "Landroidx/glance/appwidget/protobuf/e$a;",
            ")I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move/from16 v0, p5

    .line 2
    .line 3
    move/from16 v1, p7

    .line 4
    .line 5
    move/from16 v6, p8

    .line 6
    .line 7
    move-wide/from16 v2, p12

    .line 8
    .line 9
    sget-object v4, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 10
    .line 11
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    check-cast v5, Landroidx/glance/appwidget/protobuf/z$e;

    .line 16
    .line 17
    invoke-interface {v5}, Landroidx/glance/appwidget/protobuf/z$e;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    const/4 v8, 0x2

    .line 22
    if-nez v7, :cond_1

    .line 23
    .line 24
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    if-nez v7, :cond_0

    .line 29
    .line 30
    const/16 v7, 0xa

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    mul-int/2addr v7, v8

    .line 34
    :goto_0
    invoke-interface {v5, v7}, Landroidx/glance/appwidget/protobuf/z$e;->k(I)Landroidx/glance/appwidget/protobuf/z$e;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    move-object v4, v5

    .line 42
    const/4 v2, 0x1

    .line 43
    const-wide/16 v9, 0x0

    .line 44
    .line 45
    const/4 v3, 0x5

    .line 46
    packed-switch p11, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    goto/16 :goto_2a

    .line 50
    .line 51
    :pswitch_0
    const/4 p1, 0x3

    .line 52
    if-ne v1, p1, :cond_4c

    .line 53
    .line 54
    invoke-virtual {p0, v6}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    and-int/lit8 p1, v0, -0x8

    .line 59
    .line 60
    or-int/lit8 p1, p1, 0x4

    .line 61
    .line 62
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    move-object/from16 p7, p0

    .line 67
    .line 68
    move/from16 p11, p1

    .line 69
    .line 70
    move-object/from16 p8, p2

    .line 71
    .line 72
    move/from16 p9, p3

    .line 73
    .line 74
    move/from16 p10, p4

    .line 75
    .line 76
    move-object/from16 p12, p14

    .line 77
    .line 78
    move-object/from16 p6, v1

    .line 79
    .line 80
    invoke-static/range {p6 .. p12}, Landroidx/glance/appwidget/protobuf/e;->j(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;[BIIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    move-object/from16 v6, p6

    .line 85
    .line 86
    move-object/from16 p1, p7

    .line 87
    .line 88
    move/from16 v3, p10

    .line 89
    .line 90
    move/from16 v2, p11

    .line 91
    .line 92
    move-object/from16 v5, p12

    .line 93
    .line 94
    invoke-interface {p1, v6}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iput-object v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    .line 98
    .line 99
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :goto_1
    if-ge p0, v3, :cond_3

    .line 103
    .line 104
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    iget v7, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 109
    .line 110
    if-eq v0, v7, :cond_2

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_2
    invoke-interface {p1}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    move-object/from16 p6, p0

    .line 118
    .line 119
    move-object/from16 p7, p1

    .line 120
    .line 121
    move-object/from16 p8, p2

    .line 122
    .line 123
    move/from16 p11, v2

    .line 124
    .line 125
    move/from16 p10, v3

    .line 126
    .line 127
    move-object/from16 p12, v5

    .line 128
    .line 129
    move/from16 p9, v6

    .line 130
    .line 131
    invoke-static/range {p6 .. p12}, Landroidx/glance/appwidget/protobuf/e;->j(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;[BIIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    move-object/from16 v6, p6

    .line 136
    .line 137
    move/from16 v1, p11

    .line 138
    .line 139
    invoke-interface {p1, v6}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iput-object v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    .line 143
    .line 144
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move v2, v1

    .line 148
    goto :goto_1

    .line 149
    :cond_3
    :goto_2
    return p0

    .line 150
    :pswitch_1
    move v3, p4

    .line 151
    move-object/from16 v5, p14

    .line 152
    .line 153
    if-ne v1, v8, :cond_6

    .line 154
    .line 155
    check-cast v4, Landroidx/glance/appwidget/protobuf/I;

    .line 156
    .line 157
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    iget p1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 162
    .line 163
    add-int/2addr p1, p0

    .line 164
    :goto_3
    if-ge p0, p1, :cond_4

    .line 165
    .line 166
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    iget-wide v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 171
    .line 172
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/j;->c(J)J

    .line 173
    .line 174
    .line 175
    move-result-wide v0

    .line 176
    invoke-virtual {v4, v0, v1}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 177
    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_4
    if-ne p0, p1, :cond_5

    .line 181
    .line 182
    return p0

    .line 183
    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    throw p0

    .line 188
    :cond_6
    if-nez v1, :cond_4c

    .line 189
    .line 190
    check-cast v4, Landroidx/glance/appwidget/protobuf/I;

    .line 191
    .line 192
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    iget-wide v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 197
    .line 198
    invoke-static {v6, v7}, Landroidx/glance/appwidget/protobuf/j;->c(J)J

    .line 199
    .line 200
    .line 201
    move-result-wide v6

    .line 202
    invoke-virtual {v4, v6, v7}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 203
    .line 204
    .line 205
    :goto_4
    if-ge p0, v3, :cond_8

    .line 206
    .line 207
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    iget v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 212
    .line 213
    if-eq v0, v1, :cond_7

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_7
    invoke-static {p2, p1, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 217
    .line 218
    .line 219
    move-result p0

    .line 220
    iget-wide v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 221
    .line 222
    invoke-static {v6, v7}, Landroidx/glance/appwidget/protobuf/j;->c(J)J

    .line 223
    .line 224
    .line 225
    move-result-wide v6

    .line 226
    invoke-virtual {v4, v6, v7}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 227
    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_8
    :goto_5
    return p0

    .line 231
    :pswitch_2
    move v3, p4

    .line 232
    move-object/from16 v5, p14

    .line 233
    .line 234
    if-ne v1, v8, :cond_b

    .line 235
    .line 236
    check-cast v4, Landroidx/glance/appwidget/protobuf/y;

    .line 237
    .line 238
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    iget p1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 243
    .line 244
    add-int/2addr p1, p0

    .line 245
    :goto_6
    if-ge p0, p1, :cond_9

    .line 246
    .line 247
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 248
    .line 249
    .line 250
    move-result p0

    .line 251
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 252
    .line 253
    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/j;->b(I)I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    invoke-virtual {v4, v0}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 258
    .line 259
    .line 260
    goto :goto_6

    .line 261
    :cond_9
    if-ne p0, p1, :cond_a

    .line 262
    .line 263
    return p0

    .line 264
    :cond_a
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    throw p0

    .line 269
    :cond_b
    if-nez v1, :cond_4c

    .line 270
    .line 271
    check-cast v4, Landroidx/glance/appwidget/protobuf/y;

    .line 272
    .line 273
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 274
    .line 275
    .line 276
    move-result p0

    .line 277
    iget p1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 278
    .line 279
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/j;->b(I)I

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    invoke-virtual {v4, p1}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 284
    .line 285
    .line 286
    :goto_7
    if-ge p0, v3, :cond_d

    .line 287
    .line 288
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    iget v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 293
    .line 294
    if-eq v0, v1, :cond_c

    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_c
    invoke-static {p2, p1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 298
    .line 299
    .line 300
    move-result p0

    .line 301
    iget p1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 302
    .line 303
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/j;->b(I)I

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    invoke-virtual {v4, p1}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 308
    .line 309
    .line 310
    goto :goto_7

    .line 311
    :cond_d
    :goto_8
    return p0

    .line 312
    :pswitch_3
    move v3, p4

    .line 313
    move-object/from16 v5, p14

    .line 314
    .line 315
    if-ne v1, v8, :cond_10

    .line 316
    .line 317
    move-object v0, v4

    .line 318
    check-cast v0, Landroidx/glance/appwidget/protobuf/y;

    .line 319
    .line 320
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 325
    .line 326
    add-int/2addr v3, v1

    .line 327
    :goto_9
    if-ge v1, v3, :cond_e

    .line 328
    .line 329
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    iget v7, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 334
    .line 335
    invoke-virtual {v0, v7}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 336
    .line 337
    .line 338
    goto :goto_9

    .line 339
    :cond_e
    if-ne v1, v3, :cond_f

    .line 340
    .line 341
    goto :goto_a

    .line 342
    :cond_f
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    throw p0

    .line 347
    :cond_10
    if-nez v1, :cond_4c

    .line 348
    .line 349
    move-object v1, p2

    .line 350
    move v2, p3

    .line 351
    invoke-static/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/e;->h(I[BIILandroidx/glance/appwidget/protobuf/z$e;Landroidx/glance/appwidget/protobuf/e$a;)I

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    :goto_a
    invoke-virtual {p0, v6}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    const/4 v2, 0x0

    .line 360
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 361
    .line 362
    move-object/from16 p12, p0

    .line 363
    .line 364
    move-object/from16 p7, p1

    .line 365
    .line 366
    move/from16 p8, p6

    .line 367
    .line 368
    move-object/from16 p10, v0

    .line 369
    .line 370
    move-object/from16 p11, v2

    .line 371
    .line 372
    move-object/from16 p9, v4

    .line 373
    .line 374
    invoke-static/range {p7 .. p12}, Landroidx/glance/appwidget/protobuf/h0;->j(Ljava/lang/Object;ILjava/util/List;Landroidx/glance/appwidget/protobuf/z$c;Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    return v1

    .line 378
    :pswitch_4
    move v3, p4

    .line 379
    move-object/from16 v5, p14

    .line 380
    .line 381
    if-ne v1, v8, :cond_4c

    .line 382
    .line 383
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 384
    .line 385
    .line 386
    move-result p0

    .line 387
    iget v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 388
    .line 389
    if-ltz v1, :cond_18

    .line 390
    .line 391
    array-length v2, p2

    .line 392
    sub-int/2addr v2, p0

    .line 393
    if-gt v1, v2, :cond_17

    .line 394
    .line 395
    if-nez v1, :cond_11

    .line 396
    .line 397
    sget-object v1, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 398
    .line 399
    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    goto :goto_c

    .line 403
    :cond_11
    invoke-static {p2, p0, v1}, Landroidx/glance/appwidget/protobuf/i;->f([BII)Landroidx/glance/appwidget/protobuf/i$f;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    :goto_b
    add-int/2addr p0, v1

    .line 411
    :goto_c
    if-ge p0, v3, :cond_16

    .line 412
    .line 413
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    iget v2, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 418
    .line 419
    if-eq v0, v2, :cond_12

    .line 420
    .line 421
    goto :goto_d

    .line 422
    :cond_12
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 423
    .line 424
    .line 425
    move-result p0

    .line 426
    iget v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 427
    .line 428
    if-ltz v1, :cond_15

    .line 429
    .line 430
    array-length v2, p2

    .line 431
    sub-int/2addr v2, p0

    .line 432
    if-gt v1, v2, :cond_14

    .line 433
    .line 434
    if-nez v1, :cond_13

    .line 435
    .line 436
    sget-object v1, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 437
    .line 438
    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    goto :goto_c

    .line 442
    :cond_13
    invoke-static {p2, p0, v1}, Landroidx/glance/appwidget/protobuf/i;->f([BII)Landroidx/glance/appwidget/protobuf/i$f;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    goto :goto_b

    .line 450
    :cond_14
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 451
    .line 452
    .line 453
    move-result-object p0

    .line 454
    throw p0

    .line 455
    :cond_15
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    .line 456
    .line 457
    .line 458
    move-result-object p0

    .line 459
    throw p0

    .line 460
    :cond_16
    :goto_d
    return p0

    .line 461
    :cond_17
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 462
    .line 463
    .line 464
    move-result-object p0

    .line 465
    throw p0

    .line 466
    :cond_18
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    .line 467
    .line 468
    .line 469
    move-result-object p0

    .line 470
    throw p0

    .line 471
    :pswitch_5
    move v3, p4

    .line 472
    move-object/from16 v5, p14

    .line 473
    .line 474
    if-ne v1, v8, :cond_4c

    .line 475
    .line 476
    invoke-virtual {p0, v6}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 477
    .line 478
    .line 479
    move-result-object p0

    .line 480
    move-object/from16 p6, p0

    .line 481
    .line 482
    move-object/from16 p8, p2

    .line 483
    .line 484
    move/from16 p9, p3

    .line 485
    .line 486
    move/from16 p7, v0

    .line 487
    .line 488
    move/from16 p10, v3

    .line 489
    .line 490
    move-object/from16 p11, v4

    .line 491
    .line 492
    move-object/from16 p12, v5

    .line 493
    .line 494
    invoke-static/range {p6 .. p12}, Landroidx/glance/appwidget/protobuf/e;->d(Landroidx/glance/appwidget/protobuf/g0;I[BIILandroidx/glance/appwidget/protobuf/z$e;Landroidx/glance/appwidget/protobuf/e$a;)I

    .line 495
    .line 496
    .line 497
    move-result p0

    .line 498
    return p0

    .line 499
    :pswitch_6
    move p0, p4

    .line 500
    move-object/from16 v5, p14

    .line 501
    .line 502
    if-ne v1, v8, :cond_4c

    .line 503
    .line 504
    const-wide/32 v1, 0x20000000

    .line 505
    .line 506
    .line 507
    and-long v1, p9, v1

    .line 508
    .line 509
    cmp-long v1, v1, v9

    .line 510
    .line 511
    const-string v2, ""

    .line 512
    .line 513
    if-nez v1, :cond_1f

    .line 514
    .line 515
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 520
    .line 521
    if-ltz v3, :cond_1e

    .line 522
    .line 523
    if-nez v3, :cond_19

    .line 524
    .line 525
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    goto :goto_f

    .line 529
    :cond_19
    new-instance v6, Ljava/lang/String;

    .line 530
    .line 531
    sget-object v7, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    .line 532
    .line 533
    invoke-direct {v6, p2, v1, v3, v7}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 534
    .line 535
    .line 536
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    :goto_e
    add-int/2addr v1, v3

    .line 540
    :goto_f
    if-ge v1, p0, :cond_1d

    .line 541
    .line 542
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 543
    .line 544
    .line 545
    move-result v3

    .line 546
    iget v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 547
    .line 548
    if-eq v0, v6, :cond_1a

    .line 549
    .line 550
    goto :goto_10

    .line 551
    :cond_1a
    invoke-static {p2, v3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 556
    .line 557
    if-ltz v3, :cond_1c

    .line 558
    .line 559
    if-nez v3, :cond_1b

    .line 560
    .line 561
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    goto :goto_f

    .line 565
    :cond_1b
    new-instance v6, Ljava/lang/String;

    .line 566
    .line 567
    sget-object v7, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    .line 568
    .line 569
    invoke-direct {v6, p2, v1, v3, v7}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 570
    .line 571
    .line 572
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    goto :goto_e

    .line 576
    :cond_1c
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    .line 577
    .line 578
    .line 579
    move-result-object p0

    .line 580
    throw p0

    .line 581
    :cond_1d
    :goto_10
    return v1

    .line 582
    :cond_1e
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    .line 583
    .line 584
    .line 585
    move-result-object p0

    .line 586
    throw p0

    .line 587
    :cond_1f
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 588
    .line 589
    .line 590
    move-result v1

    .line 591
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 592
    .line 593
    if-ltz v3, :cond_27

    .line 594
    .line 595
    if-nez v3, :cond_20

    .line 596
    .line 597
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    goto :goto_12

    .line 601
    :cond_20
    add-int v6, v1, v3

    .line 602
    .line 603
    sget-object v7, Landroidx/glance/appwidget/protobuf/q0;->a:Landroidx/glance/appwidget/protobuf/q0$b;

    .line 604
    .line 605
    invoke-virtual {v7, p2, v1, v6}, Landroidx/glance/appwidget/protobuf/q0$b;->c([BII)I

    .line 606
    .line 607
    .line 608
    move-result v7

    .line 609
    if-nez v7, :cond_26

    .line 610
    .line 611
    new-instance v7, Ljava/lang/String;

    .line 612
    .line 613
    sget-object v8, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    .line 614
    .line 615
    invoke-direct {v7, p2, v1, v3, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 616
    .line 617
    .line 618
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    :goto_11
    move v1, v6

    .line 622
    :goto_12
    if-ge v1, p0, :cond_25

    .line 623
    .line 624
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 625
    .line 626
    .line 627
    move-result v3

    .line 628
    iget v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 629
    .line 630
    if-eq v0, v6, :cond_21

    .line 631
    .line 632
    goto :goto_13

    .line 633
    :cond_21
    invoke-static {p2, v3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 638
    .line 639
    if-ltz v3, :cond_24

    .line 640
    .line 641
    if-nez v3, :cond_22

    .line 642
    .line 643
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 644
    .line 645
    .line 646
    goto :goto_12

    .line 647
    :cond_22
    add-int v6, v1, v3

    .line 648
    .line 649
    sget-object v7, Landroidx/glance/appwidget/protobuf/q0;->a:Landroidx/glance/appwidget/protobuf/q0$b;

    .line 650
    .line 651
    invoke-virtual {v7, p2, v1, v6}, Landroidx/glance/appwidget/protobuf/q0$b;->c([BII)I

    .line 652
    .line 653
    .line 654
    move-result v7

    .line 655
    if-nez v7, :cond_23

    .line 656
    .line 657
    new-instance v7, Ljava/lang/String;

    .line 658
    .line 659
    sget-object v8, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    .line 660
    .line 661
    invoke-direct {v7, p2, v1, v3, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 662
    .line 663
    .line 664
    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 665
    .line 666
    .line 667
    goto :goto_11

    .line 668
    :cond_23
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->b()Landroidx/glance/appwidget/protobuf/A;

    .line 669
    .line 670
    .line 671
    move-result-object p0

    .line 672
    throw p0

    .line 673
    :cond_24
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    .line 674
    .line 675
    .line 676
    move-result-object p0

    .line 677
    throw p0

    .line 678
    :cond_25
    :goto_13
    return v1

    .line 679
    :cond_26
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->b()Landroidx/glance/appwidget/protobuf/A;

    .line 680
    .line 681
    .line 682
    move-result-object p0

    .line 683
    throw p0

    .line 684
    :cond_27
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->e()Landroidx/glance/appwidget/protobuf/A;

    .line 685
    .line 686
    .line 687
    move-result-object p0

    .line 688
    throw p0

    .line 689
    :pswitch_7
    move p0, p4

    .line 690
    move-object/from16 v5, p14

    .line 691
    .line 692
    const/4 v3, 0x0

    .line 693
    if-ne v1, v8, :cond_2b

    .line 694
    .line 695
    check-cast v4, Landroidx/glance/appwidget/protobuf/f;

    .line 696
    .line 697
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 698
    .line 699
    .line 700
    move-result p0

    .line 701
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 702
    .line 703
    add-int/2addr v0, p0

    .line 704
    :goto_14
    if-ge p0, v0, :cond_29

    .line 705
    .line 706
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 707
    .line 708
    .line 709
    move-result p0

    .line 710
    iget-wide v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 711
    .line 712
    cmp-long v1, v6, v9

    .line 713
    .line 714
    if-eqz v1, :cond_28

    .line 715
    .line 716
    move v1, v2

    .line 717
    goto :goto_15

    .line 718
    :cond_28
    move v1, v3

    .line 719
    :goto_15
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/f;->e(Z)V

    .line 720
    .line 721
    .line 722
    goto :goto_14

    .line 723
    :cond_29
    if-ne p0, v0, :cond_2a

    .line 724
    .line 725
    return p0

    .line 726
    :cond_2a
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 727
    .line 728
    .line 729
    move-result-object p0

    .line 730
    throw p0

    .line 731
    :cond_2b
    if-nez v1, :cond_4c

    .line 732
    .line 733
    check-cast v4, Landroidx/glance/appwidget/protobuf/f;

    .line 734
    .line 735
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 736
    .line 737
    .line 738
    move-result v1

    .line 739
    iget-wide v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 740
    .line 741
    cmp-long v6, v6, v9

    .line 742
    .line 743
    if-eqz v6, :cond_2c

    .line 744
    .line 745
    move v6, v2

    .line 746
    goto :goto_16

    .line 747
    :cond_2c
    move v6, v3

    .line 748
    :goto_16
    invoke-virtual {v4, v6}, Landroidx/glance/appwidget/protobuf/f;->e(Z)V

    .line 749
    .line 750
    .line 751
    :goto_17
    if-ge v1, p0, :cond_2f

    .line 752
    .line 753
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 754
    .line 755
    .line 756
    move-result v6

    .line 757
    iget v7, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 758
    .line 759
    if-eq v0, v7, :cond_2d

    .line 760
    .line 761
    goto :goto_19

    .line 762
    :cond_2d
    invoke-static {p2, v6, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 763
    .line 764
    .line 765
    move-result v1

    .line 766
    iget-wide v6, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 767
    .line 768
    cmp-long v6, v6, v9

    .line 769
    .line 770
    if-eqz v6, :cond_2e

    .line 771
    .line 772
    move v6, v2

    .line 773
    goto :goto_18

    .line 774
    :cond_2e
    move v6, v3

    .line 775
    :goto_18
    invoke-virtual {v4, v6}, Landroidx/glance/appwidget/protobuf/f;->e(Z)V

    .line 776
    .line 777
    .line 778
    goto :goto_17

    .line 779
    :cond_2f
    :goto_19
    return v1

    .line 780
    :pswitch_8
    move p0, p4

    .line 781
    move-object/from16 v5, p14

    .line 782
    .line 783
    if-ne v1, v8, :cond_32

    .line 784
    .line 785
    check-cast v4, Landroidx/glance/appwidget/protobuf/y;

    .line 786
    .line 787
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 788
    .line 789
    .line 790
    move-result p0

    .line 791
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 792
    .line 793
    add-int/2addr v0, p0

    .line 794
    :goto_1a
    if-ge p0, v0, :cond_30

    .line 795
    .line 796
    invoke-static {p0, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 797
    .line 798
    .line 799
    move-result v1

    .line 800
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 801
    .line 802
    .line 803
    add-int/lit8 p0, p0, 0x4

    .line 804
    .line 805
    goto :goto_1a

    .line 806
    :cond_30
    if-ne p0, v0, :cond_31

    .line 807
    .line 808
    return p0

    .line 809
    :cond_31
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 810
    .line 811
    .line 812
    move-result-object p0

    .line 813
    throw p0

    .line 814
    :cond_32
    if-ne v1, v3, :cond_4c

    .line 815
    .line 816
    check-cast v4, Landroidx/glance/appwidget/protobuf/y;

    .line 817
    .line 818
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 819
    .line 820
    .line 821
    move-result v1

    .line 822
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 823
    .line 824
    .line 825
    add-int/lit8 v1, p3, 0x4

    .line 826
    .line 827
    :goto_1b
    if-ge v1, p0, :cond_34

    .line 828
    .line 829
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 830
    .line 831
    .line 832
    move-result v2

    .line 833
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 834
    .line 835
    if-eq v0, v3, :cond_33

    .line 836
    .line 837
    goto :goto_1c

    .line 838
    :cond_33
    invoke-static {v2, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 843
    .line 844
    .line 845
    add-int/lit8 v1, v2, 0x4

    .line 846
    .line 847
    goto :goto_1b

    .line 848
    :cond_34
    :goto_1c
    return v1

    .line 849
    :pswitch_9
    move p0, p4

    .line 850
    move-object/from16 v5, p14

    .line 851
    .line 852
    if-ne v1, v8, :cond_37

    .line 853
    .line 854
    check-cast v4, Landroidx/glance/appwidget/protobuf/I;

    .line 855
    .line 856
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 857
    .line 858
    .line 859
    move-result p0

    .line 860
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 861
    .line 862
    add-int/2addr v0, p0

    .line 863
    :goto_1d
    if-ge p0, v0, :cond_35

    .line 864
    .line 865
    invoke-static {p0, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 866
    .line 867
    .line 868
    move-result-wide v1

    .line 869
    invoke-virtual {v4, v1, v2}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 870
    .line 871
    .line 872
    add-int/lit8 p0, p0, 0x8

    .line 873
    .line 874
    goto :goto_1d

    .line 875
    :cond_35
    if-ne p0, v0, :cond_36

    .line 876
    .line 877
    return p0

    .line 878
    :cond_36
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 879
    .line 880
    .line 881
    move-result-object p0

    .line 882
    throw p0

    .line 883
    :cond_37
    if-ne v1, v2, :cond_4c

    .line 884
    .line 885
    check-cast v4, Landroidx/glance/appwidget/protobuf/I;

    .line 886
    .line 887
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 888
    .line 889
    .line 890
    move-result-wide v1

    .line 891
    invoke-virtual {v4, v1, v2}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 892
    .line 893
    .line 894
    add-int/lit8 v1, p3, 0x8

    .line 895
    .line 896
    :goto_1e
    if-ge v1, p0, :cond_39

    .line 897
    .line 898
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 903
    .line 904
    if-eq v0, v3, :cond_38

    .line 905
    .line 906
    goto :goto_1f

    .line 907
    :cond_38
    invoke-static {v2, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 908
    .line 909
    .line 910
    move-result-wide v6

    .line 911
    invoke-virtual {v4, v6, v7}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 912
    .line 913
    .line 914
    add-int/lit8 v1, v2, 0x8

    .line 915
    .line 916
    goto :goto_1e

    .line 917
    :cond_39
    :goto_1f
    return v1

    .line 918
    :pswitch_a
    move p0, p4

    .line 919
    move-object/from16 v5, p14

    .line 920
    .line 921
    if-ne v1, v8, :cond_3c

    .line 922
    .line 923
    check-cast v4, Landroidx/glance/appwidget/protobuf/y;

    .line 924
    .line 925
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 926
    .line 927
    .line 928
    move-result p0

    .line 929
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 930
    .line 931
    add-int/2addr v0, p0

    .line 932
    :goto_20
    if-ge p0, v0, :cond_3a

    .line 933
    .line 934
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 935
    .line 936
    .line 937
    move-result p0

    .line 938
    iget v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 939
    .line 940
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/y;->e(I)V

    .line 941
    .line 942
    .line 943
    goto :goto_20

    .line 944
    :cond_3a
    if-ne p0, v0, :cond_3b

    .line 945
    .line 946
    return p0

    .line 947
    :cond_3b
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 948
    .line 949
    .line 950
    move-result-object p0

    .line 951
    throw p0

    .line 952
    :cond_3c
    if-nez v1, :cond_4c

    .line 953
    .line 954
    move/from16 p9, p0

    .line 955
    .line 956
    move-object/from16 p7, p2

    .line 957
    .line 958
    move/from16 p8, p3

    .line 959
    .line 960
    move/from16 p6, v0

    .line 961
    .line 962
    move-object/from16 p10, v4

    .line 963
    .line 964
    move-object/from16 p11, v5

    .line 965
    .line 966
    invoke-static/range {p6 .. p11}, Landroidx/glance/appwidget/protobuf/e;->h(I[BIILandroidx/glance/appwidget/protobuf/z$e;Landroidx/glance/appwidget/protobuf/e$a;)I

    .line 967
    .line 968
    .line 969
    move-result p0

    .line 970
    return p0

    .line 971
    :pswitch_b
    move p0, p4

    .line 972
    move-object/from16 v5, p14

    .line 973
    .line 974
    if-ne v1, v8, :cond_3f

    .line 975
    .line 976
    check-cast v4, Landroidx/glance/appwidget/protobuf/I;

    .line 977
    .line 978
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 979
    .line 980
    .line 981
    move-result p0

    .line 982
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 983
    .line 984
    add-int/2addr v0, p0

    .line 985
    :goto_21
    if-ge p0, v0, :cond_3d

    .line 986
    .line 987
    invoke-static {p2, p0, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 988
    .line 989
    .line 990
    move-result p0

    .line 991
    iget-wide v1, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 992
    .line 993
    invoke-virtual {v4, v1, v2}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 994
    .line 995
    .line 996
    goto :goto_21

    .line 997
    :cond_3d
    if-ne p0, v0, :cond_3e

    .line 998
    .line 999
    return p0

    .line 1000
    :cond_3e
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 1001
    .line 1002
    .line 1003
    move-result-object p0

    .line 1004
    throw p0

    .line 1005
    :cond_3f
    if-nez v1, :cond_4c

    .line 1006
    .line 1007
    check-cast v4, Landroidx/glance/appwidget/protobuf/I;

    .line 1008
    .line 1009
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1010
    .line 1011
    .line 1012
    move-result v1

    .line 1013
    iget-wide v2, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 1014
    .line 1015
    invoke-virtual {v4, v2, v3}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 1016
    .line 1017
    .line 1018
    :goto_22
    if-ge v1, p0, :cond_41

    .line 1019
    .line 1020
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1021
    .line 1022
    .line 1023
    move-result v2

    .line 1024
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 1025
    .line 1026
    if-eq v0, v3, :cond_40

    .line 1027
    .line 1028
    goto :goto_23

    .line 1029
    :cond_40
    invoke-static {p2, v2, v5}, Landroidx/glance/appwidget/protobuf/e;->i([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1030
    .line 1031
    .line 1032
    move-result v1

    .line 1033
    iget-wide v2, v5, Landroidx/glance/appwidget/protobuf/e$a;->b:J

    .line 1034
    .line 1035
    invoke-virtual {v4, v2, v3}, Landroidx/glance/appwidget/protobuf/I;->e(J)V

    .line 1036
    .line 1037
    .line 1038
    goto :goto_22

    .line 1039
    :cond_41
    :goto_23
    return v1

    .line 1040
    :pswitch_c
    move p0, p4

    .line 1041
    move-object/from16 v5, p14

    .line 1042
    .line 1043
    if-ne v1, v8, :cond_44

    .line 1044
    .line 1045
    check-cast v4, Landroidx/glance/appwidget/protobuf/v;

    .line 1046
    .line 1047
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1048
    .line 1049
    .line 1050
    move-result p0

    .line 1051
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 1052
    .line 1053
    add-int/2addr v0, p0

    .line 1054
    :goto_24
    if-ge p0, v0, :cond_42

    .line 1055
    .line 1056
    invoke-static {p0, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 1057
    .line 1058
    .line 1059
    move-result v1

    .line 1060
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1061
    .line 1062
    .line 1063
    move-result v1

    .line 1064
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/v;->e(F)V

    .line 1065
    .line 1066
    .line 1067
    add-int/lit8 p0, p0, 0x4

    .line 1068
    .line 1069
    goto :goto_24

    .line 1070
    :cond_42
    if-ne p0, v0, :cond_43

    .line 1071
    .line 1072
    return p0

    .line 1073
    :cond_43
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 1074
    .line 1075
    .line 1076
    move-result-object p0

    .line 1077
    throw p0

    .line 1078
    :cond_44
    if-ne v1, v3, :cond_4c

    .line 1079
    .line 1080
    check-cast v4, Landroidx/glance/appwidget/protobuf/v;

    .line 1081
    .line 1082
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 1083
    .line 1084
    .line 1085
    move-result v1

    .line 1086
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1087
    .line 1088
    .line 1089
    move-result v1

    .line 1090
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/v;->e(F)V

    .line 1091
    .line 1092
    .line 1093
    add-int/lit8 v1, p3, 0x4

    .line 1094
    .line 1095
    :goto_25
    if-ge v1, p0, :cond_46

    .line 1096
    .line 1097
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1098
    .line 1099
    .line 1100
    move-result v2

    .line 1101
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 1102
    .line 1103
    if-eq v0, v3, :cond_45

    .line 1104
    .line 1105
    goto :goto_26

    .line 1106
    :cond_45
    invoke-static {v2, p2}, Landroidx/glance/appwidget/protobuf/e;->b(I[B)I

    .line 1107
    .line 1108
    .line 1109
    move-result v1

    .line 1110
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1111
    .line 1112
    .line 1113
    move-result v1

    .line 1114
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/v;->e(F)V

    .line 1115
    .line 1116
    .line 1117
    add-int/lit8 v1, v2, 0x4

    .line 1118
    .line 1119
    goto :goto_25

    .line 1120
    :cond_46
    :goto_26
    return v1

    .line 1121
    :pswitch_d
    move p0, p4

    .line 1122
    move-object/from16 v5, p14

    .line 1123
    .line 1124
    if-ne v1, v8, :cond_49

    .line 1125
    .line 1126
    check-cast v4, Landroidx/glance/appwidget/protobuf/n;

    .line 1127
    .line 1128
    invoke-static {p2, p3, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1129
    .line 1130
    .line 1131
    move-result p0

    .line 1132
    iget v0, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 1133
    .line 1134
    add-int/2addr v0, p0

    .line 1135
    :goto_27
    if-ge p0, v0, :cond_47

    .line 1136
    .line 1137
    invoke-static {p0, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 1138
    .line 1139
    .line 1140
    move-result-wide v1

    .line 1141
    invoke-static {v1, v2}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 1142
    .line 1143
    .line 1144
    move-result-wide v1

    .line 1145
    invoke-virtual {v4, v1, v2}, Landroidx/glance/appwidget/protobuf/n;->e(D)V

    .line 1146
    .line 1147
    .line 1148
    add-int/lit8 p0, p0, 0x8

    .line 1149
    .line 1150
    goto :goto_27

    .line 1151
    :cond_47
    if-ne p0, v0, :cond_48

    .line 1152
    .line 1153
    return p0

    .line 1154
    :cond_48
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->g()Landroidx/glance/appwidget/protobuf/A;

    .line 1155
    .line 1156
    .line 1157
    move-result-object p0

    .line 1158
    throw p0

    .line 1159
    :cond_49
    if-ne v1, v2, :cond_4c

    .line 1160
    .line 1161
    check-cast v4, Landroidx/glance/appwidget/protobuf/n;

    .line 1162
    .line 1163
    invoke-static {p3, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 1164
    .line 1165
    .line 1166
    move-result-wide v1

    .line 1167
    invoke-static {v1, v2}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 1168
    .line 1169
    .line 1170
    move-result-wide v1

    .line 1171
    invoke-virtual {v4, v1, v2}, Landroidx/glance/appwidget/protobuf/n;->e(D)V

    .line 1172
    .line 1173
    .line 1174
    add-int/lit8 v1, p3, 0x8

    .line 1175
    .line 1176
    :goto_28
    if-ge v1, p0, :cond_4b

    .line 1177
    .line 1178
    invoke-static {p2, v1, v5}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 1179
    .line 1180
    .line 1181
    move-result v2

    .line 1182
    iget v3, v5, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 1183
    .line 1184
    if-eq v0, v3, :cond_4a

    .line 1185
    .line 1186
    goto :goto_29

    .line 1187
    :cond_4a
    invoke-static {v2, p2}, Landroidx/glance/appwidget/protobuf/e;->c(I[B)J

    .line 1188
    .line 1189
    .line 1190
    move-result-wide v6

    .line 1191
    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 1192
    .line 1193
    .line 1194
    move-result-wide v6

    .line 1195
    invoke-virtual {v4, v6, v7}, Landroidx/glance/appwidget/protobuf/n;->e(D)V

    .line 1196
    .line 1197
    .line 1198
    add-int/lit8 v1, v2, 0x8

    .line 1199
    .line 1200
    goto :goto_28

    .line 1201
    :cond_4b
    :goto_29
    return v1

    .line 1202
    :cond_4c
    :goto_2a
    return p3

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

.method public final J(Ljava/lang/Object;JLandroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 2
    .line 3
    invoke-interface {p0, p2, p3, p1}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p1, p4, Landroidx/glance/appwidget/protobuf/k;->b:I

    .line 8
    .line 9
    and-int/lit8 p2, p1, 0x7

    .line 10
    .line 11
    const/4 p3, 0x3

    .line 12
    if-ne p2, p3, :cond_3

    .line 13
    .line 14
    :cond_0
    invoke-interface {p5}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p4, p2, p5, p6}, Landroidx/glance/appwidget/protobuf/k;->b(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p5, p2}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object p2, p4, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 28
    .line 29
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/j;->e()Z

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    if-nez p3, :cond_2

    .line 34
    .line 35
    iget p3, p4, Landroidx/glance/appwidget/protobuf/k;->d:I

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/j;->w()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eq p2, p1, :cond_0

    .line 45
    .line 46
    iput p2, p4, Landroidx/glance/appwidget/protobuf/k;->d:I

    .line 47
    .line 48
    :cond_2
    :goto_0
    return-void

    .line 49
    :cond_3
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->c()Landroidx/glance/appwidget/protobuf/A$a;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    throw p0
.end method

.method public final K(Ljava/lang/Object;ILandroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V
    .locals 2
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
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 7
    .line 8
    invoke-interface {p0, v0, v1, p1}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    iget p1, p3, Landroidx/glance/appwidget/protobuf/k;->b:I

    .line 13
    .line 14
    and-int/lit8 p2, p1, 0x7

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-ne p2, v0, :cond_3

    .line 18
    .line 19
    :cond_0
    invoke-interface {p4}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p3, p2, p4, p5}, Landroidx/glance/appwidget/protobuf/k;->c(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p4, p2}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object p2, p3, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/j;->e()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    iget v0, p3, Landroidx/glance/appwidget/protobuf/k;->d:I

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/j;->w()I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eq p2, p1, :cond_0

    .line 50
    .line 51
    iput p2, p3, Landroidx/glance/appwidget/protobuf/k;->d:I

    .line 52
    .line 53
    :cond_2
    :goto_0
    return-void

    .line 54
    :cond_3
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->c()Landroidx/glance/appwidget/protobuf/A$a;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    throw p0
.end method

.method public final L(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p1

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
    const/4 v1, 0x2

    .line 10
    const v2, 0xfffff

    .line 11
    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    and-int p0, p1, v2

    .line 16
    .line 17
    int-to-long p0, p0

    .line 18
    invoke-virtual {p2, v1}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p2, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/j;->v()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p0, p1, p3, p2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget-boolean p0, p0, Landroidx/glance/appwidget/protobuf/V;->g:Z

    .line 32
    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    and-int p0, p1, v2

    .line 36
    .line 37
    int-to-long p0, p0

    .line 38
    invoke-virtual {p2, v1}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p2, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 42
    .line 43
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/j;->u()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p0, p1, p3, p2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    and-int p0, p1, v2

    .line 52
    .line 53
    int-to-long p0, p0

    .line 54
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/k;->e()Landroidx/glance/appwidget/protobuf/i;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-static {p0, p1, p3, p2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final M(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v1

    .line 11
    :goto_0
    const v3, 0xfffff

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    and-int/2addr p1, v3

    .line 19
    int-to-long v0, p1

    .line 20
    invoke-interface {p0, v0, v1, p3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p2, p0, v2}, Landroidx/glance/appwidget/protobuf/k;->r(Ljava/util/List;Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    and-int/2addr p1, v3

    .line 29
    int-to-long v2, p1

    .line 30
    invoke-interface {p0, v2, v3, p3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p2, p0, v1}, Landroidx/glance/appwidget/protobuf/k;->r(Ljava/util/List;Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final O(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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
    const/4 p1, 0x1

    .line 23
    shl-int p0, p1, p0

    .line 24
    .line 25
    sget-object p1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    or-int/2addr p0, p1

    .line 32
    invoke-static {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final P(IILjava/lang/Object;)V
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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
    invoke-static {p1, v0, v1, p3}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final Q(II)I
    .locals 4

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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

.method public final R(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    invoke-virtual {p0, p2, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final S(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    invoke-virtual {v0, p3, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final U(I)I
    .locals 0

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 4
    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    return p0
.end method

.method public final V(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/glance/appwidget/protobuf/t0;",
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
    move-object/from16 v6, p2

    .line 6
    .line 7
    iget-boolean v2, v0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 8
    .line 9
    iget-object v7, v0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v7, v1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, v2, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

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
    invoke-virtual {v2}, Landroidx/glance/appwidget/protobuf/t;->f()Ljava/util/Iterator;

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
    move-object v9, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v9, 0x0

    .line 38
    :goto_0
    iget-object v10, v0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 39
    .line 40
    array-length v11, v10

    .line 41
    sget-object v12, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    const v3, 0xfffff

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    :goto_1
    if-ge v2, v11, :cond_9

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    aget v15, v10, v2

    .line 55
    .line 56
    const/16 v16, 0x0

    .line 57
    .line 58
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    const/16 v14, 0x11

    .line 63
    .line 64
    const v18, 0xfffff

    .line 65
    .line 66
    .line 67
    if-gt v8, v14, :cond_3

    .line 68
    .line 69
    add-int/lit8 v14, v2, 0x2

    .line 70
    .line 71
    aget v14, v10, v14

    .line 72
    .line 73
    const/16 v19, 0x1

    .line 74
    .line 75
    and-int v13, v14, v18

    .line 76
    .line 77
    if-eq v13, v3, :cond_2

    .line 78
    .line 79
    move/from16 v3, v18

    .line 80
    .line 81
    if-ne v13, v3, :cond_1

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    goto :goto_2

    .line 85
    :cond_1
    int-to-long v3, v13

    .line 86
    invoke-virtual {v12, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    move v4, v3

    .line 91
    :goto_2
    move v3, v13

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    move/from16 v20, v3

    .line 94
    .line 95
    :goto_3
    ushr-int/lit8 v13, v14, 0x14

    .line 96
    .line 97
    shl-int v13, v19, v13

    .line 98
    .line 99
    move/from16 v23, v13

    .line 100
    .line 101
    move v13, v5

    .line 102
    move/from16 v5, v23

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_3
    move/from16 v20, v3

    .line 106
    .line 107
    const/16 v19, 0x1

    .line 108
    .line 109
    move v13, v5

    .line 110
    const/4 v5, 0x0

    .line 111
    :goto_4
    if-eqz v9, :cond_4

    .line 112
    .line 113
    invoke-virtual {v7, v9}, Landroidx/glance/appwidget/protobuf/q;->a(Ljava/util/Map$Entry;)V

    .line 114
    .line 115
    .line 116
    if-gez v15, :cond_5

    .line 117
    .line 118
    :cond_4
    const v18, 0xfffff

    .line 119
    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_5
    invoke-virtual {v7, v9}, Landroidx/glance/appwidget/protobuf/q;->j(Ljava/util/Map$Entry;)V

    .line 123
    .line 124
    .line 125
    throw v16

    .line 126
    :goto_5
    and-int v13, v13, v18

    .line 127
    .line 128
    int-to-long v13, v13

    .line 129
    const/16 v20, 0x3f

    .line 130
    .line 131
    packed-switch v8, :pswitch_data_0

    .line 132
    .line 133
    .line 134
    :cond_6
    :goto_6
    const/16 v17, 0x0

    .line 135
    .line 136
    goto/16 :goto_9

    .line 137
    .line 138
    :pswitch_0
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-eqz v5, :cond_6

    .line 143
    .line 144
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    move-object v13, v6

    .line 153
    check-cast v13, Landroidx/glance/appwidget/protobuf/m;

    .line 154
    .line 155
    invoke-virtual {v13, v15, v5, v8}, Landroidx/glance/appwidget/protobuf/m;->b(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 156
    .line 157
    .line 158
    goto :goto_6

    .line 159
    :pswitch_1
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_6

    .line 164
    .line 165
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 166
    .line 167
    .line 168
    move-result-wide v13

    .line 169
    move-object v5, v6

    .line 170
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 171
    .line 172
    shl-long v21, v13, v19

    .line 173
    .line 174
    shr-long v13, v13, v20

    .line 175
    .line 176
    xor-long v13, v21, v13

    .line 177
    .line 178
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 179
    .line 180
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 181
    .line 182
    .line 183
    goto :goto_6

    .line 184
    :pswitch_2
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_6

    .line 189
    .line 190
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    move-object v8, v6

    .line 195
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 196
    .line 197
    shl-int/lit8 v13, v5, 0x1

    .line 198
    .line 199
    shr-int/lit8 v5, v5, 0x1f

    .line 200
    .line 201
    xor-int/2addr v5, v13

    .line 202
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 203
    .line 204
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 205
    .line 206
    .line 207
    goto :goto_6

    .line 208
    :pswitch_3
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-eqz v5, :cond_6

    .line 213
    .line 214
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 215
    .line 216
    .line 217
    move-result-wide v13

    .line 218
    move-object v5, v6

    .line 219
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 220
    .line 221
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 222
    .line 223
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 224
    .line 225
    .line 226
    goto :goto_6

    .line 227
    :pswitch_4
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v5

    .line 231
    if-eqz v5, :cond_6

    .line 232
    .line 233
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    move-object v8, v6

    .line 238
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 239
    .line 240
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 241
    .line 242
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :pswitch_5
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v5

    .line 250
    if-eqz v5, :cond_6

    .line 251
    .line 252
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    move-object v8, v6

    .line 257
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 258
    .line 259
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 260
    .line 261
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_6

    .line 265
    .line 266
    :pswitch_6
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v5

    .line 270
    if-eqz v5, :cond_6

    .line 271
    .line 272
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    move-object v8, v6

    .line 277
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 278
    .line 279
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 280
    .line 281
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 282
    .line 283
    .line 284
    goto/16 :goto_6

    .line 285
    .line 286
    :pswitch_7
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v5

    .line 290
    if-eqz v5, :cond_6

    .line 291
    .line 292
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    check-cast v5, Landroidx/glance/appwidget/protobuf/i;

    .line 297
    .line 298
    move-object v8, v6

    .line 299
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 300
    .line 301
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/m;->a(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_6

    .line 305
    .line 306
    :pswitch_8
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    if-eqz v5, :cond_6

    .line 311
    .line 312
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 317
    .line 318
    .line 319
    move-result-object v8

    .line 320
    move-object v13, v6

    .line 321
    check-cast v13, Landroidx/glance/appwidget/protobuf/m;

    .line 322
    .line 323
    iget-object v13, v13, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 324
    .line 325
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 326
    .line 327
    invoke-virtual {v13, v15, v5, v8}, Landroidx/glance/appwidget/protobuf/l;->u(ILandroidx/glance/appwidget/protobuf/S;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 328
    .line 329
    .line 330
    goto/16 :goto_6

    .line 331
    .line 332
    :pswitch_9
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v5

    .line 336
    if-eqz v5, :cond_6

    .line 337
    .line 338
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    invoke-static {v15, v5, v6}, Landroidx/glance/appwidget/protobuf/V;->X(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_6

    .line 346
    .line 347
    :pswitch_a
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    if-eqz v5, :cond_6

    .line 352
    .line 353
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 354
    .line 355
    invoke-virtual {v5, v13, v14, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    check-cast v5, Ljava/lang/Boolean;

    .line 360
    .line 361
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    move-object v8, v6

    .line 366
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 367
    .line 368
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 369
    .line 370
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->m(IZ)V

    .line 371
    .line 372
    .line 373
    goto/16 :goto_6

    .line 374
    .line 375
    :pswitch_b
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v5

    .line 379
    if-eqz v5, :cond_6

    .line 380
    .line 381
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 382
    .line 383
    .line 384
    move-result v5

    .line 385
    move-object v8, v6

    .line 386
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 387
    .line 388
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 389
    .line 390
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 391
    .line 392
    .line 393
    goto/16 :goto_6

    .line 394
    .line 395
    :pswitch_c
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v5

    .line 399
    if-eqz v5, :cond_6

    .line 400
    .line 401
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 402
    .line 403
    .line 404
    move-result-wide v13

    .line 405
    move-object v5, v6

    .line 406
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 407
    .line 408
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 409
    .line 410
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 411
    .line 412
    .line 413
    goto/16 :goto_6

    .line 414
    .line 415
    :pswitch_d
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    if-eqz v5, :cond_6

    .line 420
    .line 421
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 422
    .line 423
    .line 424
    move-result v5

    .line 425
    move-object v8, v6

    .line 426
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 427
    .line 428
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 429
    .line 430
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 431
    .line 432
    .line 433
    goto/16 :goto_6

    .line 434
    .line 435
    :pswitch_e
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    if-eqz v5, :cond_6

    .line 440
    .line 441
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 442
    .line 443
    .line 444
    move-result-wide v13

    .line 445
    move-object v5, v6

    .line 446
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 447
    .line 448
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 449
    .line 450
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 451
    .line 452
    .line 453
    goto/16 :goto_6

    .line 454
    .line 455
    :pswitch_f
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v5

    .line 459
    if-eqz v5, :cond_6

    .line 460
    .line 461
    invoke-static {v13, v14, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 462
    .line 463
    .line 464
    move-result-wide v13

    .line 465
    move-object v5, v6

    .line 466
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 467
    .line 468
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 469
    .line 470
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 471
    .line 472
    .line 473
    goto/16 :goto_6

    .line 474
    .line 475
    :pswitch_10
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v5

    .line 479
    if-eqz v5, :cond_6

    .line 480
    .line 481
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 482
    .line 483
    invoke-virtual {v5, v13, v14, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v5

    .line 487
    check-cast v5, Ljava/lang/Float;

    .line 488
    .line 489
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 490
    .line 491
    .line 492
    move-result v5

    .line 493
    move-object v8, v6

    .line 494
    check-cast v8, Landroidx/glance/appwidget/protobuf/m;

    .line 495
    .line 496
    iget-object v8, v8, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 497
    .line 498
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 499
    .line 500
    .line 501
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    invoke-virtual {v8, v15, v5}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 506
    .line 507
    .line 508
    goto/16 :goto_6

    .line 509
    .line 510
    :pswitch_11
    invoke-virtual {v0, v15, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result v5

    .line 514
    if-eqz v5, :cond_6

    .line 515
    .line 516
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 517
    .line 518
    invoke-virtual {v5, v13, v14, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v5

    .line 522
    check-cast v5, Ljava/lang/Double;

    .line 523
    .line 524
    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    .line 525
    .line 526
    .line 527
    move-result-wide v13

    .line 528
    move-object v5, v6

    .line 529
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 530
    .line 531
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 532
    .line 533
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 534
    .line 535
    .line 536
    invoke-static {v13, v14}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 537
    .line 538
    .line 539
    move-result-wide v13

    .line 540
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 541
    .line 542
    .line 543
    goto/16 :goto_6

    .line 544
    .line 545
    :pswitch_12
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v5

    .line 549
    invoke-virtual {v0, v6, v15, v5, v2}, Landroidx/glance/appwidget/protobuf/V;->W(Landroidx/glance/appwidget/protobuf/t0;ILjava/lang/Object;I)V

    .line 550
    .line 551
    .line 552
    goto/16 :goto_6

    .line 553
    .line 554
    :pswitch_13
    aget v5, v10, v2

    .line 555
    .line 556
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v8

    .line 560
    check-cast v8, Ljava/util/List;

    .line 561
    .line 562
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 563
    .line 564
    .line 565
    move-result-object v13

    .line 566
    invoke-static {v5, v8, v6, v13}, Landroidx/glance/appwidget/protobuf/h0;->u(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 567
    .line 568
    .line 569
    goto/16 :goto_6

    .line 570
    .line 571
    :pswitch_14
    aget v5, v10, v2

    .line 572
    .line 573
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v8

    .line 577
    check-cast v8, Ljava/util/List;

    .line 578
    .line 579
    move/from16 v15, v19

    .line 580
    .line 581
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->B(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 582
    .line 583
    .line 584
    goto/16 :goto_6

    .line 585
    .line 586
    :pswitch_15
    move/from16 v15, v19

    .line 587
    .line 588
    aget v5, v10, v2

    .line 589
    .line 590
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v8

    .line 594
    check-cast v8, Ljava/util/List;

    .line 595
    .line 596
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->A(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 597
    .line 598
    .line 599
    goto/16 :goto_6

    .line 600
    .line 601
    :pswitch_16
    move/from16 v15, v19

    .line 602
    .line 603
    aget v5, v10, v2

    .line 604
    .line 605
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v8

    .line 609
    check-cast v8, Ljava/util/List;

    .line 610
    .line 611
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->z(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 612
    .line 613
    .line 614
    goto/16 :goto_6

    .line 615
    .line 616
    :pswitch_17
    move/from16 v15, v19

    .line 617
    .line 618
    aget v5, v10, v2

    .line 619
    .line 620
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v8

    .line 624
    check-cast v8, Ljava/util/List;

    .line 625
    .line 626
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->y(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 627
    .line 628
    .line 629
    goto/16 :goto_6

    .line 630
    .line 631
    :pswitch_18
    move/from16 v15, v19

    .line 632
    .line 633
    aget v5, v10, v2

    .line 634
    .line 635
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v8

    .line 639
    check-cast v8, Ljava/util/List;

    .line 640
    .line 641
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->q(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 642
    .line 643
    .line 644
    goto/16 :goto_6

    .line 645
    .line 646
    :pswitch_19
    move/from16 v15, v19

    .line 647
    .line 648
    aget v5, v10, v2

    .line 649
    .line 650
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v8

    .line 654
    check-cast v8, Ljava/util/List;

    .line 655
    .line 656
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->D(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 657
    .line 658
    .line 659
    goto/16 :goto_6

    .line 660
    .line 661
    :pswitch_1a
    move/from16 v15, v19

    .line 662
    .line 663
    aget v5, v10, v2

    .line 664
    .line 665
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v8

    .line 669
    check-cast v8, Ljava/util/List;

    .line 670
    .line 671
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->n(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 672
    .line 673
    .line 674
    goto/16 :goto_6

    .line 675
    .line 676
    :pswitch_1b
    move/from16 v15, v19

    .line 677
    .line 678
    aget v5, v10, v2

    .line 679
    .line 680
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v8

    .line 684
    check-cast v8, Ljava/util/List;

    .line 685
    .line 686
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->r(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 687
    .line 688
    .line 689
    goto/16 :goto_6

    .line 690
    .line 691
    :pswitch_1c
    move/from16 v15, v19

    .line 692
    .line 693
    aget v5, v10, v2

    .line 694
    .line 695
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object v8

    .line 699
    check-cast v8, Ljava/util/List;

    .line 700
    .line 701
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->s(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 702
    .line 703
    .line 704
    goto/16 :goto_6

    .line 705
    .line 706
    :pswitch_1d
    move/from16 v15, v19

    .line 707
    .line 708
    aget v5, v10, v2

    .line 709
    .line 710
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v8

    .line 714
    check-cast v8, Ljava/util/List;

    .line 715
    .line 716
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->v(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 717
    .line 718
    .line 719
    goto/16 :goto_6

    .line 720
    .line 721
    :pswitch_1e
    move/from16 v15, v19

    .line 722
    .line 723
    aget v5, v10, v2

    .line 724
    .line 725
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    move-result-object v8

    .line 729
    check-cast v8, Ljava/util/List;

    .line 730
    .line 731
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->E(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 732
    .line 733
    .line 734
    goto/16 :goto_6

    .line 735
    .line 736
    :pswitch_1f
    move/from16 v15, v19

    .line 737
    .line 738
    aget v5, v10, v2

    .line 739
    .line 740
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v8

    .line 744
    check-cast v8, Ljava/util/List;

    .line 745
    .line 746
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->w(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 747
    .line 748
    .line 749
    goto/16 :goto_6

    .line 750
    .line 751
    :pswitch_20
    move/from16 v15, v19

    .line 752
    .line 753
    aget v5, v10, v2

    .line 754
    .line 755
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v8

    .line 759
    check-cast v8, Ljava/util/List;

    .line 760
    .line 761
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->t(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 762
    .line 763
    .line 764
    goto/16 :goto_6

    .line 765
    .line 766
    :pswitch_21
    move/from16 v15, v19

    .line 767
    .line 768
    aget v5, v10, v2

    .line 769
    .line 770
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v8

    .line 774
    check-cast v8, Ljava/util/List;

    .line 775
    .line 776
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->p(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 777
    .line 778
    .line 779
    goto/16 :goto_6

    .line 780
    .line 781
    :pswitch_22
    aget v5, v10, v2

    .line 782
    .line 783
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v8

    .line 787
    check-cast v8, Ljava/util/List;

    .line 788
    .line 789
    const/4 v15, 0x0

    .line 790
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->B(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 791
    .line 792
    .line 793
    :goto_7
    move/from16 v17, v15

    .line 794
    .line 795
    goto/16 :goto_9

    .line 796
    .line 797
    :pswitch_23
    const/4 v15, 0x0

    .line 798
    aget v5, v10, v2

    .line 799
    .line 800
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v8

    .line 804
    check-cast v8, Ljava/util/List;

    .line 805
    .line 806
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->A(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 807
    .line 808
    .line 809
    goto :goto_7

    .line 810
    :pswitch_24
    const/4 v15, 0x0

    .line 811
    aget v5, v10, v2

    .line 812
    .line 813
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v8

    .line 817
    check-cast v8, Ljava/util/List;

    .line 818
    .line 819
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->z(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 820
    .line 821
    .line 822
    goto :goto_7

    .line 823
    :pswitch_25
    const/4 v15, 0x0

    .line 824
    aget v5, v10, v2

    .line 825
    .line 826
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 827
    .line 828
    .line 829
    move-result-object v8

    .line 830
    check-cast v8, Ljava/util/List;

    .line 831
    .line 832
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->y(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 833
    .line 834
    .line 835
    goto :goto_7

    .line 836
    :pswitch_26
    const/4 v15, 0x0

    .line 837
    aget v5, v10, v2

    .line 838
    .line 839
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 840
    .line 841
    .line 842
    move-result-object v8

    .line 843
    check-cast v8, Ljava/util/List;

    .line 844
    .line 845
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->q(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 846
    .line 847
    .line 848
    goto :goto_7

    .line 849
    :pswitch_27
    const/4 v15, 0x0

    .line 850
    aget v5, v10, v2

    .line 851
    .line 852
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v8

    .line 856
    check-cast v8, Ljava/util/List;

    .line 857
    .line 858
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->D(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 859
    .line 860
    .line 861
    goto :goto_7

    .line 862
    :pswitch_28
    aget v5, v10, v2

    .line 863
    .line 864
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v8

    .line 868
    check-cast v8, Ljava/util/List;

    .line 869
    .line 870
    invoke-static {v5, v8, v6}, Landroidx/glance/appwidget/protobuf/h0;->o(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 871
    .line 872
    .line 873
    goto/16 :goto_6

    .line 874
    .line 875
    :pswitch_29
    aget v5, v10, v2

    .line 876
    .line 877
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v8

    .line 881
    check-cast v8, Ljava/util/List;

    .line 882
    .line 883
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 884
    .line 885
    .line 886
    move-result-object v13

    .line 887
    invoke-static {v5, v8, v6, v13}, Landroidx/glance/appwidget/protobuf/h0;->x(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 888
    .line 889
    .line 890
    goto/16 :goto_6

    .line 891
    .line 892
    :pswitch_2a
    aget v5, v10, v2

    .line 893
    .line 894
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v8

    .line 898
    check-cast v8, Ljava/util/List;

    .line 899
    .line 900
    invoke-static {v5, v8, v6}, Landroidx/glance/appwidget/protobuf/h0;->C(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 901
    .line 902
    .line 903
    goto/16 :goto_6

    .line 904
    .line 905
    :pswitch_2b
    aget v5, v10, v2

    .line 906
    .line 907
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 908
    .line 909
    .line 910
    move-result-object v8

    .line 911
    check-cast v8, Ljava/util/List;

    .line 912
    .line 913
    const/4 v15, 0x0

    .line 914
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->n(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 915
    .line 916
    .line 917
    goto :goto_7

    .line 918
    :pswitch_2c
    const/4 v15, 0x0

    .line 919
    aget v5, v10, v2

    .line 920
    .line 921
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object v8

    .line 925
    check-cast v8, Ljava/util/List;

    .line 926
    .line 927
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->r(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 928
    .line 929
    .line 930
    goto/16 :goto_7

    .line 931
    .line 932
    :pswitch_2d
    const/4 v15, 0x0

    .line 933
    aget v5, v10, v2

    .line 934
    .line 935
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object v8

    .line 939
    check-cast v8, Ljava/util/List;

    .line 940
    .line 941
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->s(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 942
    .line 943
    .line 944
    goto/16 :goto_7

    .line 945
    .line 946
    :pswitch_2e
    const/4 v15, 0x0

    .line 947
    aget v5, v10, v2

    .line 948
    .line 949
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v8

    .line 953
    check-cast v8, Ljava/util/List;

    .line 954
    .line 955
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->v(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 956
    .line 957
    .line 958
    goto/16 :goto_7

    .line 959
    .line 960
    :pswitch_2f
    const/4 v15, 0x0

    .line 961
    aget v5, v10, v2

    .line 962
    .line 963
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v8

    .line 967
    check-cast v8, Ljava/util/List;

    .line 968
    .line 969
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->E(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 970
    .line 971
    .line 972
    goto/16 :goto_7

    .line 973
    .line 974
    :pswitch_30
    const/4 v15, 0x0

    .line 975
    aget v5, v10, v2

    .line 976
    .line 977
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 978
    .line 979
    .line 980
    move-result-object v8

    .line 981
    check-cast v8, Ljava/util/List;

    .line 982
    .line 983
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->w(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 984
    .line 985
    .line 986
    goto/16 :goto_7

    .line 987
    .line 988
    :pswitch_31
    const/4 v15, 0x0

    .line 989
    aget v5, v10, v2

    .line 990
    .line 991
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 992
    .line 993
    .line 994
    move-result-object v8

    .line 995
    check-cast v8, Ljava/util/List;

    .line 996
    .line 997
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->t(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 998
    .line 999
    .line 1000
    goto/16 :goto_7

    .line 1001
    .line 1002
    :pswitch_32
    const/4 v15, 0x0

    .line 1003
    aget v5, v10, v2

    .line 1004
    .line 1005
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1006
    .line 1007
    .line 1008
    move-result-object v8

    .line 1009
    check-cast v8, Ljava/util/List;

    .line 1010
    .line 1011
    invoke-static {v5, v8, v6, v15}, Landroidx/glance/appwidget/protobuf/h0;->p(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1012
    .line 1013
    .line 1014
    goto/16 :goto_7

    .line 1015
    .line 1016
    :pswitch_33
    const/16 v17, 0x0

    .line 1017
    .line 1018
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1019
    .line 1020
    .line 1021
    move-result v5

    .line 1022
    if-eqz v5, :cond_8

    .line 1023
    .line 1024
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v5

    .line 1028
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v8

    .line 1032
    move-object v13, v6

    .line 1033
    check-cast v13, Landroidx/glance/appwidget/protobuf/m;

    .line 1034
    .line 1035
    invoke-virtual {v13, v15, v5, v8}, Landroidx/glance/appwidget/protobuf/m;->b(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 1036
    .line 1037
    .line 1038
    goto/16 :goto_9

    .line 1039
    .line 1040
    :pswitch_34
    const/16 v17, 0x0

    .line 1041
    .line 1042
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1043
    .line 1044
    .line 1045
    move-result v5

    .line 1046
    if-eqz v5, :cond_7

    .line 1047
    .line 1048
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1049
    .line 1050
    .line 1051
    move-result-wide v13

    .line 1052
    move-object v0, v6

    .line 1053
    check-cast v0, Landroidx/glance/appwidget/protobuf/m;

    .line 1054
    .line 1055
    const/16 v19, 0x1

    .line 1056
    .line 1057
    shl-long v21, v13, v19

    .line 1058
    .line 1059
    shr-long v13, v13, v20

    .line 1060
    .line 1061
    xor-long v13, v21, v13

    .line 1062
    .line 1063
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1064
    .line 1065
    invoke-virtual {v0, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 1066
    .line 1067
    .line 1068
    :cond_7
    :goto_8
    move-object/from16 v0, p0

    .line 1069
    .line 1070
    goto/16 :goto_9

    .line 1071
    .line 1072
    :pswitch_35
    const/16 v17, 0x0

    .line 1073
    .line 1074
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v5

    .line 1078
    if-eqz v5, :cond_7

    .line 1079
    .line 1080
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1081
    .line 1082
    .line 1083
    move-result v0

    .line 1084
    move-object v5, v6

    .line 1085
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1086
    .line 1087
    shl-int/lit8 v8, v0, 0x1

    .line 1088
    .line 1089
    shr-int/lit8 v0, v0, 0x1f

    .line 1090
    .line 1091
    xor-int/2addr v0, v8

    .line 1092
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1093
    .line 1094
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 1095
    .line 1096
    .line 1097
    goto :goto_8

    .line 1098
    :pswitch_36
    const/16 v17, 0x0

    .line 1099
    .line 1100
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1101
    .line 1102
    .line 1103
    move-result v5

    .line 1104
    if-eqz v5, :cond_7

    .line 1105
    .line 1106
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1107
    .line 1108
    .line 1109
    move-result-wide v13

    .line 1110
    move-object v0, v6

    .line 1111
    check-cast v0, Landroidx/glance/appwidget/protobuf/m;

    .line 1112
    .line 1113
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1114
    .line 1115
    invoke-virtual {v0, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 1116
    .line 1117
    .line 1118
    goto :goto_8

    .line 1119
    :pswitch_37
    const/16 v17, 0x0

    .line 1120
    .line 1121
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1122
    .line 1123
    .line 1124
    move-result v5

    .line 1125
    if-eqz v5, :cond_7

    .line 1126
    .line 1127
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1128
    .line 1129
    .line 1130
    move-result v0

    .line 1131
    move-object v5, v6

    .line 1132
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1133
    .line 1134
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1135
    .line 1136
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 1137
    .line 1138
    .line 1139
    goto :goto_8

    .line 1140
    :pswitch_38
    const/16 v17, 0x0

    .line 1141
    .line 1142
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1143
    .line 1144
    .line 1145
    move-result v5

    .line 1146
    if-eqz v5, :cond_7

    .line 1147
    .line 1148
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1149
    .line 1150
    .line 1151
    move-result v0

    .line 1152
    move-object v5, v6

    .line 1153
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1154
    .line 1155
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1156
    .line 1157
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 1158
    .line 1159
    .line 1160
    goto :goto_8

    .line 1161
    :pswitch_39
    const/16 v17, 0x0

    .line 1162
    .line 1163
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1164
    .line 1165
    .line 1166
    move-result v5

    .line 1167
    if-eqz v5, :cond_7

    .line 1168
    .line 1169
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1170
    .line 1171
    .line 1172
    move-result v0

    .line 1173
    move-object v5, v6

    .line 1174
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1175
    .line 1176
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1177
    .line 1178
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 1179
    .line 1180
    .line 1181
    goto :goto_8

    .line 1182
    :pswitch_3a
    const/16 v17, 0x0

    .line 1183
    .line 1184
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1185
    .line 1186
    .line 1187
    move-result v5

    .line 1188
    if-eqz v5, :cond_7

    .line 1189
    .line 1190
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v0

    .line 1194
    check-cast v0, Landroidx/glance/appwidget/protobuf/i;

    .line 1195
    .line 1196
    move-object v5, v6

    .line 1197
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1198
    .line 1199
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/m;->a(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 1200
    .line 1201
    .line 1202
    goto/16 :goto_8

    .line 1203
    .line 1204
    :pswitch_3b
    const/16 v17, 0x0

    .line 1205
    .line 1206
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1207
    .line 1208
    .line 1209
    move-result v5

    .line 1210
    if-eqz v5, :cond_8

    .line 1211
    .line 1212
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v5

    .line 1216
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v8

    .line 1220
    move-object v13, v6

    .line 1221
    check-cast v13, Landroidx/glance/appwidget/protobuf/m;

    .line 1222
    .line 1223
    iget-object v13, v13, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1224
    .line 1225
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 1226
    .line 1227
    invoke-virtual {v13, v15, v5, v8}, Landroidx/glance/appwidget/protobuf/l;->u(ILandroidx/glance/appwidget/protobuf/S;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 1228
    .line 1229
    .line 1230
    goto/16 :goto_9

    .line 1231
    .line 1232
    :pswitch_3c
    const/16 v17, 0x0

    .line 1233
    .line 1234
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1235
    .line 1236
    .line 1237
    move-result v5

    .line 1238
    if-eqz v5, :cond_7

    .line 1239
    .line 1240
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v0

    .line 1244
    invoke-static {v15, v0, v6}, Landroidx/glance/appwidget/protobuf/V;->X(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 1245
    .line 1246
    .line 1247
    goto/16 :goto_8

    .line 1248
    .line 1249
    :pswitch_3d
    const/16 v17, 0x0

    .line 1250
    .line 1251
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1252
    .line 1253
    .line 1254
    move-result v5

    .line 1255
    if-eqz v5, :cond_7

    .line 1256
    .line 1257
    sget-object v0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1258
    .line 1259
    invoke-virtual {v0, v13, v14, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 1260
    .line 1261
    .line 1262
    move-result v0

    .line 1263
    move-object v5, v6

    .line 1264
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1265
    .line 1266
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1267
    .line 1268
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->m(IZ)V

    .line 1269
    .line 1270
    .line 1271
    goto/16 :goto_8

    .line 1272
    .line 1273
    :pswitch_3e
    const/16 v17, 0x0

    .line 1274
    .line 1275
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1276
    .line 1277
    .line 1278
    move-result v5

    .line 1279
    if-eqz v5, :cond_7

    .line 1280
    .line 1281
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1282
    .line 1283
    .line 1284
    move-result v0

    .line 1285
    move-object v5, v6

    .line 1286
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1287
    .line 1288
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1289
    .line 1290
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 1291
    .line 1292
    .line 1293
    goto/16 :goto_8

    .line 1294
    .line 1295
    :pswitch_3f
    const/16 v17, 0x0

    .line 1296
    .line 1297
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1298
    .line 1299
    .line 1300
    move-result v5

    .line 1301
    if-eqz v5, :cond_7

    .line 1302
    .line 1303
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1304
    .line 1305
    .line 1306
    move-result-wide v13

    .line 1307
    move-object v0, v6

    .line 1308
    check-cast v0, Landroidx/glance/appwidget/protobuf/m;

    .line 1309
    .line 1310
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1311
    .line 1312
    invoke-virtual {v0, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 1313
    .line 1314
    .line 1315
    goto/16 :goto_8

    .line 1316
    .line 1317
    :pswitch_40
    const/16 v17, 0x0

    .line 1318
    .line 1319
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1320
    .line 1321
    .line 1322
    move-result v5

    .line 1323
    if-eqz v5, :cond_7

    .line 1324
    .line 1325
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1326
    .line 1327
    .line 1328
    move-result v0

    .line 1329
    move-object v5, v6

    .line 1330
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1331
    .line 1332
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1333
    .line 1334
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 1335
    .line 1336
    .line 1337
    goto/16 :goto_8

    .line 1338
    .line 1339
    :pswitch_41
    const/16 v17, 0x0

    .line 1340
    .line 1341
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1342
    .line 1343
    .line 1344
    move-result v5

    .line 1345
    if-eqz v5, :cond_7

    .line 1346
    .line 1347
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1348
    .line 1349
    .line 1350
    move-result-wide v13

    .line 1351
    move-object v0, v6

    .line 1352
    check-cast v0, Landroidx/glance/appwidget/protobuf/m;

    .line 1353
    .line 1354
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1355
    .line 1356
    invoke-virtual {v0, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 1357
    .line 1358
    .line 1359
    goto/16 :goto_8

    .line 1360
    .line 1361
    :pswitch_42
    const/16 v17, 0x0

    .line 1362
    .line 1363
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1364
    .line 1365
    .line 1366
    move-result v5

    .line 1367
    if-eqz v5, :cond_7

    .line 1368
    .line 1369
    invoke-virtual {v12, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1370
    .line 1371
    .line 1372
    move-result-wide v13

    .line 1373
    move-object v0, v6

    .line 1374
    check-cast v0, Landroidx/glance/appwidget/protobuf/m;

    .line 1375
    .line 1376
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1377
    .line 1378
    invoke-virtual {v0, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 1379
    .line 1380
    .line 1381
    goto/16 :goto_8

    .line 1382
    .line 1383
    :pswitch_43
    const/16 v17, 0x0

    .line 1384
    .line 1385
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1386
    .line 1387
    .line 1388
    move-result v5

    .line 1389
    if-eqz v5, :cond_7

    .line 1390
    .line 1391
    sget-object v0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1392
    .line 1393
    invoke-virtual {v0, v13, v14, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 1394
    .line 1395
    .line 1396
    move-result v0

    .line 1397
    move-object v5, v6

    .line 1398
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1399
    .line 1400
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1401
    .line 1402
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1403
    .line 1404
    .line 1405
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 1406
    .line 1407
    .line 1408
    move-result v0

    .line 1409
    invoke-virtual {v5, v15, v0}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 1410
    .line 1411
    .line 1412
    goto/16 :goto_8

    .line 1413
    .line 1414
    :pswitch_44
    const/16 v17, 0x0

    .line 1415
    .line 1416
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1417
    .line 1418
    .line 1419
    move-result v5

    .line 1420
    if-eqz v5, :cond_8

    .line 1421
    .line 1422
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1423
    .line 1424
    invoke-virtual {v5, v13, v14, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 1425
    .line 1426
    .line 1427
    move-result-wide v13

    .line 1428
    move-object v5, v6

    .line 1429
    check-cast v5, Landroidx/glance/appwidget/protobuf/m;

    .line 1430
    .line 1431
    iget-object v5, v5, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1432
    .line 1433
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1434
    .line 1435
    .line 1436
    invoke-static {v13, v14}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 1437
    .line 1438
    .line 1439
    move-result-wide v13

    .line 1440
    invoke-virtual {v5, v15, v13, v14}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 1441
    .line 1442
    .line 1443
    :cond_8
    :goto_9
    add-int/lit8 v2, v2, 0x3

    .line 1444
    .line 1445
    goto/16 :goto_1

    .line 1446
    .line 1447
    :cond_9
    const/16 v16, 0x0

    .line 1448
    .line 1449
    if-nez v9, :cond_a

    .line 1450
    .line 1451
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 1452
    .line 1453
    invoke-virtual {v0, v1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v1

    .line 1457
    invoke-virtual {v0, v1, v6}, Landroidx/glance/appwidget/protobuf/m0;->r(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 1458
    .line 1459
    .line 1460
    return-void

    .line 1461
    :cond_a
    invoke-virtual {v7, v9}, Landroidx/glance/appwidget/protobuf/q;->j(Ljava/util/Map$Entry;)V

    .line 1462
    .line 1463
    .line 1464
    throw v16

    .line 1465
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

.method public final W(Landroidx/glance/appwidget/protobuf/t0;ILjava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/glance/appwidget/protobuf/t0;",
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
    invoke-virtual {p0, p4}, Landroidx/glance/appwidget/protobuf/V;->o(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 8
    .line 9
    invoke-interface {p0, p4}, Landroidx/glance/appwidget/protobuf/M;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, p3}, Landroidx/glance/appwidget/protobuf/M;->d(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p1, Landroidx/glance/appwidget/protobuf/m;

    .line 17
    .line 18
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/L;->entrySet()Ljava/util/Set;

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
    invoke-virtual {p1, p2, p3}, Landroidx/glance/appwidget/protobuf/l;->y(II)V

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

.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/V;->l(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const v3, 0xfffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v3, v2

    .line 21
    int-to-long v6, v3

    .line 22
    aget v1, v1, v0

    .line 23
    .line 24
    invoke-static {v2}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    packed-switch v2, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->y(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    :goto_1
    move-object v5, p1

    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :pswitch_1
    invoke-virtual {p0, v1, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    sget-object v2, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 45
    .line 46
    invoke-virtual {v2, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v6, v7, p1, v2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->y(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :pswitch_3
    invoke-virtual {p0, v1, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    sget-object v2, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 68
    .line 69
    invoke-virtual {v2, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v6, v7, p1, v2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v1, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :pswitch_4
    sget-object v1, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 81
    .line 82
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 83
    .line 84
    invoke-virtual {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 93
    .line 94
    invoke-interface {v3, v2, v1}, Landroidx/glance/appwidget/protobuf/M;->a(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-static {v6, v7, p1, v1}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_5
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 103
    .line 104
    invoke-interface {v1, v6, v7, p1, p2}, Landroidx/glance/appwidget/protobuf/F;->b(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->x(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_0

    .line 117
    .line 118
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 119
    .line 120
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v1

    .line 124
    invoke-static {p1, v6, v7, v1, v2}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-eqz v1, :cond_0

    .line 136
    .line 137
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 138
    .line 139
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    invoke-static {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_0

    .line 155
    .line 156
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 157
    .line 158
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v1

    .line 162
    invoke-static {p1, v6, v7, v1, v2}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_1

    .line 169
    .line 170
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_0

    .line 175
    .line 176
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 177
    .line 178
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-static {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_1

    .line 189
    .line 190
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_0

    .line 195
    .line 196
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 197
    .line 198
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    invoke-static {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    if-eqz v1, :cond_0

    .line 215
    .line 216
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 217
    .line 218
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    invoke-static {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_1

    .line 229
    .line 230
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-eqz v1, :cond_0

    .line 235
    .line 236
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 237
    .line 238
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-static {v6, v7, p1, v1}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_1

    .line 249
    .line 250
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->x(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_1

    .line 254
    .line 255
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_0

    .line 260
    .line 261
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 262
    .line 263
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-static {v6, v7, p1, v1}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_1

    .line 274
    .line 275
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_0

    .line 280
    .line 281
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 282
    .line 283
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    invoke-virtual {v1, v2, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-eqz v1, :cond_0

    .line 300
    .line 301
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 302
    .line 303
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    invoke-static {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_1

    .line 314
    .line 315
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_0

    .line 320
    .line 321
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 322
    .line 323
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 324
    .line 325
    .line 326
    move-result-wide v1

    .line 327
    invoke-static {p1, v6, v7, v1, v2}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    goto/16 :goto_1

    .line 334
    .line 335
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    if-eqz v1, :cond_0

    .line 340
    .line 341
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 342
    .line 343
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    invoke-static {v1, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    goto/16 :goto_1

    .line 354
    .line 355
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    if-eqz v1, :cond_0

    .line 360
    .line 361
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 362
    .line 363
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 364
    .line 365
    .line 366
    move-result-wide v1

    .line 367
    invoke-static {p1, v6, v7, v1, v2}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    goto/16 :goto_1

    .line 374
    .line 375
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_0

    .line 380
    .line 381
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 382
    .line 383
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 384
    .line 385
    .line 386
    move-result-wide v1

    .line 387
    invoke-static {p1, v6, v7, v1, v2}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    goto/16 :goto_1

    .line 394
    .line 395
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-eqz v1, :cond_0

    .line 400
    .line 401
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 402
    .line 403
    invoke-virtual {v1, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    invoke-virtual {v1, p1, v6, v7, v2}, Landroidx/glance/appwidget/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {p0, v0, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 411
    .line 412
    .line 413
    goto/16 :goto_1

    .line 414
    .line 415
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    if-eqz v1, :cond_0

    .line 420
    .line 421
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 422
    .line 423
    invoke-virtual {v4, v6, v7, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 424
    .line 425
    .line 426
    move-result-wide v8

    .line 427
    move-object v5, p1

    .line 428
    invoke-virtual/range {v4 .. v9}, Landroidx/glance/appwidget/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p0, v0, v5}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    :goto_2
    add-int/lit8 v0, v0, 0x3

    .line 435
    .line 436
    move-object p1, v5

    .line 437
    goto/16 :goto_0

    .line 438
    .line 439
    :cond_1
    move-object v5, p1

    .line 440
    sget-object p1, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 441
    .line 442
    iget-object p1, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 443
    .line 444
    invoke-virtual {p1, v5}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    invoke-virtual {p1, p2}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    invoke-virtual {p1, v0, v1}, Landroidx/glance/appwidget/protobuf/m0;->k(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    invoke-virtual {p1, v5, v0}, Landroidx/glance/appwidget/protobuf/m0;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    iget-boolean p1, p0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 460
    .line 461
    if-eqz p1, :cond_2

    .line 462
    .line 463
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 464
    .line 465
    invoke-static {p0, v5, p2}, Landroidx/glance/appwidget/protobuf/h0;->k(Landroidx/glance/appwidget/protobuf/q;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    :cond_2
    return-void

    .line 469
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

.method public final b(Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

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
    instance-of v0, p1, Landroidx/glance/appwidget/protobuf/x;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Landroidx/glance/appwidget/protobuf/x;

    .line 16
    .line 17
    const v2, 0x7fffffff

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/x;->g(I)V

    .line 21
    .line 22
    .line 23
    iput v1, v0, Landroidx/glance/appwidget/protobuf/a;->memoizedHashCode:I

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/x;->n()V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 29
    .line 30
    array-length v2, v0

    .line 31
    :goto_0
    if-ge v1, v2, :cond_5

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const v4, 0xfffff

    .line 38
    .line 39
    .line 40
    and-int/2addr v4, v3

    .line 41
    int-to-long v4, v4

    .line 42
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/16 v6, 0x9

    .line 47
    .line 48
    if-eq v3, v6, :cond_3

    .line 49
    .line 50
    const/16 v6, 0x3c

    .line 51
    .line 52
    if-eq v3, v6, :cond_2

    .line 53
    .line 54
    const/16 v6, 0x44

    .line 55
    .line 56
    if-eq v3, v6, :cond_2

    .line 57
    .line 58
    packed-switch v3, :pswitch_data_0

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :pswitch_0
    sget-object v3, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 63
    .line 64
    invoke-virtual {v3, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-eqz v6, :cond_4

    .line 69
    .line 70
    iget-object v7, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 71
    .line 72
    invoke-interface {v7, v6}, Landroidx/glance/appwidget/protobuf/M;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v3, p1, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :pswitch_1
    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 81
    .line 82
    invoke-interface {v3, v4, v5, p1}, Landroidx/glance/appwidget/protobuf/F;->c(JLjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    aget v3, v0, v1

    .line 87
    .line 88
    invoke-virtual {p0, v3, v1, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    sget-object v6, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 99
    .line 100
    invoke-virtual {v6, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-interface {v3, v4}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    :pswitch_2
    invoke-virtual {p0, v1, p1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    if-eqz v3, :cond_4

    .line 113
    .line 114
    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    sget-object v6, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 119
    .line 120
    invoke-virtual {v6, p1, v4, v5}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-interface {v3, v4}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_5
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 131
    .line 132
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->j(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 136
    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 140
    .line 141
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->f(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_6
    :goto_2
    return-void

    .line 145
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

.method public final c(Ljava/lang/Object;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const v6, 0xfffff

    .line 6
    .line 7
    .line 8
    const/4 v7, 0x0

    .line 9
    move v2, v6

    .line 10
    move v3, v7

    .line 11
    move v8, v3

    .line 12
    :goto_0
    iget v4, v0, Landroidx/glance/appwidget/protobuf/V;->i:I

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    if-ge v8, v4, :cond_b

    .line 16
    .line 17
    iget-object v4, v0, Landroidx/glance/appwidget/protobuf/V;->h:[I

    .line 18
    .line 19
    aget v4, v4, v8

    .line 20
    .line 21
    iget-object v9, v0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 22
    .line 23
    aget v10, v9, v4

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 26
    .line 27
    .line 28
    move-result v11

    .line 29
    add-int/lit8 v12, v4, 0x2

    .line 30
    .line 31
    aget v9, v9, v12

    .line 32
    .line 33
    and-int v12, v9, v6

    .line 34
    .line 35
    ushr-int/lit8 v9, v9, 0x14

    .line 36
    .line 37
    shl-int/2addr v5, v9

    .line 38
    if-eq v12, v2, :cond_1

    .line 39
    .line 40
    if-eq v12, v6, :cond_0

    .line 41
    .line 42
    sget-object v2, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 43
    .line 44
    int-to-long v13, v12

    .line 45
    invoke-virtual {v2, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    :cond_0
    move v2, v4

    .line 50
    move v4, v3

    .line 51
    move v3, v12

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v15, v3

    .line 54
    move v3, v2

    .line 55
    move v2, v4

    .line 56
    move v4, v15

    .line 57
    :goto_1
    const/high16 v9, 0x10000000

    .line 58
    .line 59
    and-int/2addr v9, v11

    .line 60
    if-eqz v9, :cond_2

    .line 61
    .line 62
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    if-nez v9, :cond_2

    .line 67
    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_2
    invoke-static {v11}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    const/16 v12, 0x9

    .line 75
    .line 76
    if-eq v9, v12, :cond_9

    .line 77
    .line 78
    const/16 v12, 0x11

    .line 79
    .line 80
    if-eq v9, v12, :cond_9

    .line 81
    .line 82
    const/16 v5, 0x1b

    .line 83
    .line 84
    if-eq v9, v5, :cond_6

    .line 85
    .line 86
    const/16 v5, 0x3c

    .line 87
    .line 88
    if-eq v9, v5, :cond_5

    .line 89
    .line 90
    const/16 v5, 0x44

    .line 91
    .line 92
    if-eq v9, v5, :cond_5

    .line 93
    .line 94
    const/16 v5, 0x31

    .line 95
    .line 96
    if-eq v9, v5, :cond_6

    .line 97
    .line 98
    const/16 v5, 0x32

    .line 99
    .line 100
    if-eq v9, v5, :cond_3

    .line 101
    .line 102
    goto/16 :goto_4

    .line 103
    .line 104
    :cond_3
    and-int v5, v11, v6

    .line 105
    .line 106
    int-to-long v9, v5

    .line 107
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 108
    .line 109
    invoke-virtual {v5, v9, v10, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    iget-object v9, v0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 114
    .line 115
    invoke-interface {v9, v5}, Landroidx/glance/appwidget/protobuf/M;->d(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_4

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_4
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->o(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v9, v0}, Landroidx/glance/appwidget/protobuf/M;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    const/4 v0, 0x0

    .line 134
    throw v0

    .line 135
    :cond_5
    invoke-virtual {v0, v10, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_a

    .line 140
    .line 141
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    and-int v5, v11, v6

    .line 146
    .line 147
    int-to-long v9, v5

    .line 148
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 149
    .line 150
    invoke-virtual {v5, v9, v10, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-interface {v2, v5}, Landroidx/glance/appwidget/protobuf/g0;->c(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-nez v2, :cond_a

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_6
    and-int v5, v11, v6

    .line 162
    .line 163
    int-to-long v9, v5

    .line 164
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 165
    .line 166
    invoke-virtual {v5, v9, v10, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    check-cast v5, Ljava/util/List;

    .line 171
    .line 172
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v9

    .line 176
    if-eqz v9, :cond_7

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_7
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    move v9, v7

    .line 184
    :goto_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 185
    .line 186
    .line 187
    move-result v10

    .line 188
    if-ge v9, v10, :cond_a

    .line 189
    .line 190
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    invoke-interface {v2, v10}, Landroidx/glance/appwidget/protobuf/g0;->c(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v10

    .line 198
    if-nez v10, :cond_8

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_9
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    if-eqz v5, :cond_a

    .line 209
    .line 210
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    and-int v5, v11, v6

    .line 215
    .line 216
    int-to-long v9, v5

    .line 217
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 218
    .line 219
    invoke-virtual {v5, v9, v10, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-interface {v2, v5}, Landroidx/glance/appwidget/protobuf/g0;->c(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-nez v2, :cond_a

    .line 228
    .line 229
    :goto_3
    return v7

    .line 230
    :cond_a
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 231
    .line 232
    move v2, v3

    .line 233
    move v3, v4

    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_b
    iget-boolean v2, v0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 237
    .line 238
    if-eqz v2, :cond_c

    .line 239
    .line 240
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 241
    .line 242
    invoke-virtual {v0, v1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/t;->d()Z

    .line 247
    .line 248
    .line 249
    :cond_c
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
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->k:Landroidx/glance/appwidget/protobuf/X;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->e:Landroidx/glance/appwidget/protobuf/S;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Landroidx/glance/appwidget/protobuf/X;->a(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/p;)V
    .locals 6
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
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/V;->l(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    move-object v3, p1

    .line 13
    move-object v4, p2

    .line 14
    move-object v5, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->v(Landroidx/glance/appwidget/protobuf/m0;Landroidx/glance/appwidget/protobuf/q;Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/p;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final f(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/glance/appwidget/protobuf/t0;",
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
    check-cast v3, Landroidx/glance/appwidget/protobuf/m;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object v4, Landroidx/glance/appwidget/protobuf/t0$a;->ASCENDING:Landroidx/glance/appwidget/protobuf/t0$a;

    .line 14
    .line 15
    sget-object v5, Landroidx/glance/appwidget/protobuf/t0$a;->DESCENDING:Landroidx/glance/appwidget/protobuf/t0$a;

    .line 16
    .line 17
    if-ne v4, v5, :cond_a

    .line 18
    .line 19
    iget-object v4, v0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 20
    .line 21
    invoke-virtual {v4, v1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v4, v5, v2}, Landroidx/glance/appwidget/protobuf/m0;->r(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 26
    .line 27
    .line 28
    iget-boolean v4, v0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 29
    .line 30
    iget-object v5, v0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    if-eqz v4, :cond_4

    .line 34
    .line 35
    invoke-virtual {v5, v1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-object v7, v4, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 40
    .line 41
    invoke-virtual {v7}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-nez v7, :cond_4

    .line 46
    .line 47
    iget-object v7, v4, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 48
    .line 49
    invoke-virtual {v7}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    if-eqz v8, :cond_0

    .line 54
    .line 55
    invoke-static {}, Ljava/util/Collections;->emptyIterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget-boolean v4, v4, Landroidx/glance/appwidget/protobuf/t;->c:Z

    .line 61
    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    new-instance v4, Landroidx/glance/appwidget/protobuf/C$b;

    .line 65
    .line 66
    iget-object v8, v7, Landroidx/glance/appwidget/protobuf/j0;->f:Landroidx/glance/appwidget/protobuf/j0$b;

    .line 67
    .line 68
    if-nez v8, :cond_1

    .line 69
    .line 70
    new-instance v8, Landroidx/glance/appwidget/protobuf/j0$b;

    .line 71
    .line 72
    invoke-direct {v8, v7}, Landroidx/glance/appwidget/protobuf/j0$b;-><init>(Landroidx/glance/appwidget/protobuf/j0;)V

    .line 73
    .line 74
    .line 75
    iput-object v8, v7, Landroidx/glance/appwidget/protobuf/j0;->f:Landroidx/glance/appwidget/protobuf/j0$b;

    .line 76
    .line 77
    :cond_1
    iget-object v7, v7, Landroidx/glance/appwidget/protobuf/j0;->f:Landroidx/glance/appwidget/protobuf/j0$b;

    .line 78
    .line 79
    invoke-virtual {v7}, Landroidx/glance/appwidget/protobuf/j0$b;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-direct {v4, v7}, Landroidx/glance/appwidget/protobuf/C$b;-><init>(Ljava/util/Iterator;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    iget-object v4, v7, Landroidx/glance/appwidget/protobuf/j0;->f:Landroidx/glance/appwidget/protobuf/j0$b;

    .line 88
    .line 89
    if-nez v4, :cond_3

    .line 90
    .line 91
    new-instance v4, Landroidx/glance/appwidget/protobuf/j0$b;

    .line 92
    .line 93
    invoke-direct {v4, v7}, Landroidx/glance/appwidget/protobuf/j0$b;-><init>(Landroidx/glance/appwidget/protobuf/j0;)V

    .line 94
    .line 95
    .line 96
    iput-object v4, v7, Landroidx/glance/appwidget/protobuf/j0;->f:Landroidx/glance/appwidget/protobuf/j0$b;

    .line 97
    .line 98
    :cond_3
    iget-object v4, v7, Landroidx/glance/appwidget/protobuf/j0;->f:Landroidx/glance/appwidget/protobuf/j0$b;

    .line 99
    .line 100
    invoke-virtual {v4}, Landroidx/glance/appwidget/protobuf/j0$b;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Ljava/util/Map$Entry;

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_4
    move-object v4, v6

    .line 112
    :goto_1
    iget-object v7, v0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 113
    .line 114
    array-length v8, v7

    .line 115
    add-int/lit8 v8, v8, -0x3

    .line 116
    .line 117
    :goto_2
    if-ltz v8, :cond_8

    .line 118
    .line 119
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    aget v10, v7, v8

    .line 124
    .line 125
    if-eqz v4, :cond_6

    .line 126
    .line 127
    invoke-virtual {v5, v4}, Landroidx/glance/appwidget/protobuf/q;->a(Ljava/util/Map$Entry;)V

    .line 128
    .line 129
    .line 130
    if-ltz v10, :cond_5

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_5
    invoke-virtual {v5, v4}, Landroidx/glance/appwidget/protobuf/q;->j(Ljava/util/Map$Entry;)V

    .line 134
    .line 135
    .line 136
    throw v6

    .line 137
    :cond_6
    :goto_3
    invoke-static {v9}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    const/16 v12, 0x3f

    .line 142
    .line 143
    const/4 v13, 0x1

    .line 144
    const/4 v14, 0x0

    .line 145
    const v15, 0xfffff

    .line 146
    .line 147
    .line 148
    packed-switch v11, :pswitch_data_0

    .line 149
    .line 150
    .line 151
    goto/16 :goto_4

    .line 152
    .line 153
    :pswitch_0
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    if-eqz v11, :cond_7

    .line 158
    .line 159
    and-int/2addr v9, v15

    .line 160
    int-to-long v11, v9

    .line 161
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 162
    .line 163
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 168
    .line 169
    .line 170
    move-result-object v11

    .line 171
    invoke-virtual {v3, v10, v9, v11}, Landroidx/glance/appwidget/protobuf/m;->b(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 172
    .line 173
    .line 174
    goto/16 :goto_4

    .line 175
    .line 176
    :pswitch_1
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v11

    .line 180
    if-eqz v11, :cond_7

    .line 181
    .line 182
    and-int/2addr v9, v15

    .line 183
    int-to-long v14, v9

    .line 184
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 185
    .line 186
    .line 187
    move-result-wide v14

    .line 188
    shl-long v16, v14, v13

    .line 189
    .line 190
    shr-long v11, v14, v12

    .line 191
    .line 192
    xor-long v11, v16, v11

    .line 193
    .line 194
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 195
    .line 196
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_4

    .line 200
    .line 201
    :pswitch_2
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    if-eqz v11, :cond_7

    .line 206
    .line 207
    and-int/2addr v9, v15

    .line 208
    int-to-long v11, v9

    .line 209
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    shl-int/lit8 v11, v9, 0x1

    .line 214
    .line 215
    shr-int/lit8 v9, v9, 0x1f

    .line 216
    .line 217
    xor-int/2addr v9, v11

    .line 218
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 219
    .line 220
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_4

    .line 224
    .line 225
    :pswitch_3
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    if-eqz v11, :cond_7

    .line 230
    .line 231
    and-int/2addr v9, v15

    .line 232
    int-to-long v11, v9

    .line 233
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 234
    .line 235
    .line 236
    move-result-wide v11

    .line 237
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 238
    .line 239
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_4

    .line 243
    .line 244
    :pswitch_4
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v11

    .line 248
    if-eqz v11, :cond_7

    .line 249
    .line 250
    and-int/2addr v9, v15

    .line 251
    int-to-long v11, v9

    .line 252
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 253
    .line 254
    .line 255
    move-result v9

    .line 256
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 257
    .line 258
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 259
    .line 260
    .line 261
    goto/16 :goto_4

    .line 262
    .line 263
    :pswitch_5
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v11

    .line 267
    if-eqz v11, :cond_7

    .line 268
    .line 269
    and-int/2addr v9, v15

    .line 270
    int-to-long v11, v9

    .line 271
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 272
    .line 273
    .line 274
    move-result v9

    .line 275
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 276
    .line 277
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 278
    .line 279
    .line 280
    goto/16 :goto_4

    .line 281
    .line 282
    :pswitch_6
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v11

    .line 286
    if-eqz v11, :cond_7

    .line 287
    .line 288
    and-int/2addr v9, v15

    .line 289
    int-to-long v11, v9

    .line 290
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 291
    .line 292
    .line 293
    move-result v9

    .line 294
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 295
    .line 296
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_4

    .line 300
    .line 301
    :pswitch_7
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v11

    .line 305
    if-eqz v11, :cond_7

    .line 306
    .line 307
    and-int/2addr v9, v15

    .line 308
    int-to-long v11, v9

    .line 309
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 310
    .line 311
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    check-cast v9, Landroidx/glance/appwidget/protobuf/i;

    .line 316
    .line 317
    invoke-virtual {v3, v10, v9}, Landroidx/glance/appwidget/protobuf/m;->a(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 318
    .line 319
    .line 320
    goto/16 :goto_4

    .line 321
    .line 322
    :pswitch_8
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-result v11

    .line 326
    if-eqz v11, :cond_7

    .line 327
    .line 328
    and-int/2addr v9, v15

    .line 329
    int-to-long v11, v9

    .line 330
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 331
    .line 332
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v9

    .line 336
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 337
    .line 338
    .line 339
    move-result-object v11

    .line 340
    iget-object v12, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 341
    .line 342
    check-cast v9, Landroidx/glance/appwidget/protobuf/S;

    .line 343
    .line 344
    invoke-virtual {v12, v10, v9, v11}, Landroidx/glance/appwidget/protobuf/l;->u(ILandroidx/glance/appwidget/protobuf/S;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 345
    .line 346
    .line 347
    goto/16 :goto_4

    .line 348
    .line 349
    :pswitch_9
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v11

    .line 353
    if-eqz v11, :cond_7

    .line 354
    .line 355
    and-int/2addr v9, v15

    .line 356
    int-to-long v11, v9

    .line 357
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 358
    .line 359
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v9

    .line 363
    invoke-static {v10, v9, v2}, Landroidx/glance/appwidget/protobuf/V;->X(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 364
    .line 365
    .line 366
    goto/16 :goto_4

    .line 367
    .line 368
    :pswitch_a
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v11

    .line 372
    if-eqz v11, :cond_7

    .line 373
    .line 374
    and-int/2addr v9, v15

    .line 375
    int-to-long v11, v9

    .line 376
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 377
    .line 378
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v9

    .line 382
    check-cast v9, Ljava/lang/Boolean;

    .line 383
    .line 384
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 385
    .line 386
    .line 387
    move-result v9

    .line 388
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 389
    .line 390
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->m(IZ)V

    .line 391
    .line 392
    .line 393
    goto/16 :goto_4

    .line 394
    .line 395
    :pswitch_b
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v11

    .line 399
    if-eqz v11, :cond_7

    .line 400
    .line 401
    and-int/2addr v9, v15

    .line 402
    int-to-long v11, v9

    .line 403
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 404
    .line 405
    .line 406
    move-result v9

    .line 407
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 408
    .line 409
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 410
    .line 411
    .line 412
    goto/16 :goto_4

    .line 413
    .line 414
    :pswitch_c
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v11

    .line 418
    if-eqz v11, :cond_7

    .line 419
    .line 420
    and-int/2addr v9, v15

    .line 421
    int-to-long v11, v9

    .line 422
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 423
    .line 424
    .line 425
    move-result-wide v11

    .line 426
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 427
    .line 428
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 429
    .line 430
    .line 431
    goto/16 :goto_4

    .line 432
    .line 433
    :pswitch_d
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v11

    .line 437
    if-eqz v11, :cond_7

    .line 438
    .line 439
    and-int/2addr v9, v15

    .line 440
    int-to-long v11, v9

    .line 441
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 442
    .line 443
    .line 444
    move-result v9

    .line 445
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 446
    .line 447
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 448
    .line 449
    .line 450
    goto/16 :goto_4

    .line 451
    .line 452
    :pswitch_e
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 453
    .line 454
    .line 455
    move-result v11

    .line 456
    if-eqz v11, :cond_7

    .line 457
    .line 458
    and-int/2addr v9, v15

    .line 459
    int-to-long v11, v9

    .line 460
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 461
    .line 462
    .line 463
    move-result-wide v11

    .line 464
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 465
    .line 466
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 467
    .line 468
    .line 469
    goto/16 :goto_4

    .line 470
    .line 471
    :pswitch_f
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v11

    .line 475
    if-eqz v11, :cond_7

    .line 476
    .line 477
    and-int/2addr v9, v15

    .line 478
    int-to-long v11, v9

    .line 479
    invoke-static {v11, v12, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 480
    .line 481
    .line 482
    move-result-wide v11

    .line 483
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 484
    .line 485
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_4

    .line 489
    .line 490
    :pswitch_10
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v11

    .line 494
    if-eqz v11, :cond_7

    .line 495
    .line 496
    and-int/2addr v9, v15

    .line 497
    int-to-long v11, v9

    .line 498
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 499
    .line 500
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v9

    .line 504
    check-cast v9, Ljava/lang/Float;

    .line 505
    .line 506
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 507
    .line 508
    .line 509
    move-result v9

    .line 510
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 511
    .line 512
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 513
    .line 514
    .line 515
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 516
    .line 517
    .line 518
    move-result v9

    .line 519
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 520
    .line 521
    .line 522
    goto/16 :goto_4

    .line 523
    .line 524
    :pswitch_11
    invoke-virtual {v0, v10, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    move-result v11

    .line 528
    if-eqz v11, :cond_7

    .line 529
    .line 530
    and-int/2addr v9, v15

    .line 531
    int-to-long v11, v9

    .line 532
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 533
    .line 534
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v9

    .line 538
    check-cast v9, Ljava/lang/Double;

    .line 539
    .line 540
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 541
    .line 542
    .line 543
    move-result-wide v11

    .line 544
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 545
    .line 546
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 547
    .line 548
    .line 549
    invoke-static {v11, v12}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 550
    .line 551
    .line 552
    move-result-wide v11

    .line 553
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 554
    .line 555
    .line 556
    goto/16 :goto_4

    .line 557
    .line 558
    :pswitch_12
    and-int/2addr v9, v15

    .line 559
    int-to-long v11, v9

    .line 560
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 561
    .line 562
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v9

    .line 566
    invoke-virtual {v0, v2, v10, v9, v8}, Landroidx/glance/appwidget/protobuf/V;->W(Landroidx/glance/appwidget/protobuf/t0;ILjava/lang/Object;I)V

    .line 567
    .line 568
    .line 569
    goto/16 :goto_4

    .line 570
    .line 571
    :pswitch_13
    aget v10, v7, v8

    .line 572
    .line 573
    and-int/2addr v9, v15

    .line 574
    int-to-long v11, v9

    .line 575
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 576
    .line 577
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v9

    .line 581
    check-cast v9, Ljava/util/List;

    .line 582
    .line 583
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 584
    .line 585
    .line 586
    move-result-object v11

    .line 587
    invoke-static {v10, v9, v2, v11}, Landroidx/glance/appwidget/protobuf/h0;->u(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 588
    .line 589
    .line 590
    goto/16 :goto_4

    .line 591
    .line 592
    :pswitch_14
    aget v10, v7, v8

    .line 593
    .line 594
    and-int/2addr v9, v15

    .line 595
    int-to-long v11, v9

    .line 596
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 597
    .line 598
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v9

    .line 602
    check-cast v9, Ljava/util/List;

    .line 603
    .line 604
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->B(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 605
    .line 606
    .line 607
    goto/16 :goto_4

    .line 608
    .line 609
    :pswitch_15
    aget v10, v7, v8

    .line 610
    .line 611
    and-int/2addr v9, v15

    .line 612
    int-to-long v11, v9

    .line 613
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 614
    .line 615
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v9

    .line 619
    check-cast v9, Ljava/util/List;

    .line 620
    .line 621
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->A(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 622
    .line 623
    .line 624
    goto/16 :goto_4

    .line 625
    .line 626
    :pswitch_16
    aget v10, v7, v8

    .line 627
    .line 628
    and-int/2addr v9, v15

    .line 629
    int-to-long v11, v9

    .line 630
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 631
    .line 632
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v9

    .line 636
    check-cast v9, Ljava/util/List;

    .line 637
    .line 638
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->z(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 639
    .line 640
    .line 641
    goto/16 :goto_4

    .line 642
    .line 643
    :pswitch_17
    aget v10, v7, v8

    .line 644
    .line 645
    and-int/2addr v9, v15

    .line 646
    int-to-long v11, v9

    .line 647
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 648
    .line 649
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v9

    .line 653
    check-cast v9, Ljava/util/List;

    .line 654
    .line 655
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->y(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 656
    .line 657
    .line 658
    goto/16 :goto_4

    .line 659
    .line 660
    :pswitch_18
    aget v10, v7, v8

    .line 661
    .line 662
    and-int/2addr v9, v15

    .line 663
    int-to-long v11, v9

    .line 664
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 665
    .line 666
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v9

    .line 670
    check-cast v9, Ljava/util/List;

    .line 671
    .line 672
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->q(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 673
    .line 674
    .line 675
    goto/16 :goto_4

    .line 676
    .line 677
    :pswitch_19
    aget v10, v7, v8

    .line 678
    .line 679
    and-int/2addr v9, v15

    .line 680
    int-to-long v11, v9

    .line 681
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 682
    .line 683
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v9

    .line 687
    check-cast v9, Ljava/util/List;

    .line 688
    .line 689
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->D(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 690
    .line 691
    .line 692
    goto/16 :goto_4

    .line 693
    .line 694
    :pswitch_1a
    aget v10, v7, v8

    .line 695
    .line 696
    and-int/2addr v9, v15

    .line 697
    int-to-long v11, v9

    .line 698
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 699
    .line 700
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v9

    .line 704
    check-cast v9, Ljava/util/List;

    .line 705
    .line 706
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->n(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 707
    .line 708
    .line 709
    goto/16 :goto_4

    .line 710
    .line 711
    :pswitch_1b
    aget v10, v7, v8

    .line 712
    .line 713
    and-int/2addr v9, v15

    .line 714
    int-to-long v11, v9

    .line 715
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 716
    .line 717
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v9

    .line 721
    check-cast v9, Ljava/util/List;

    .line 722
    .line 723
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->r(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 724
    .line 725
    .line 726
    goto/16 :goto_4

    .line 727
    .line 728
    :pswitch_1c
    aget v10, v7, v8

    .line 729
    .line 730
    and-int/2addr v9, v15

    .line 731
    int-to-long v11, v9

    .line 732
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 733
    .line 734
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 735
    .line 736
    .line 737
    move-result-object v9

    .line 738
    check-cast v9, Ljava/util/List;

    .line 739
    .line 740
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->s(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 741
    .line 742
    .line 743
    goto/16 :goto_4

    .line 744
    .line 745
    :pswitch_1d
    aget v10, v7, v8

    .line 746
    .line 747
    and-int/2addr v9, v15

    .line 748
    int-to-long v11, v9

    .line 749
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 750
    .line 751
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v9

    .line 755
    check-cast v9, Ljava/util/List;

    .line 756
    .line 757
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->v(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 758
    .line 759
    .line 760
    goto/16 :goto_4

    .line 761
    .line 762
    :pswitch_1e
    aget v10, v7, v8

    .line 763
    .line 764
    and-int/2addr v9, v15

    .line 765
    int-to-long v11, v9

    .line 766
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 767
    .line 768
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 769
    .line 770
    .line 771
    move-result-object v9

    .line 772
    check-cast v9, Ljava/util/List;

    .line 773
    .line 774
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->E(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 775
    .line 776
    .line 777
    goto/16 :goto_4

    .line 778
    .line 779
    :pswitch_1f
    aget v10, v7, v8

    .line 780
    .line 781
    and-int/2addr v9, v15

    .line 782
    int-to-long v11, v9

    .line 783
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 784
    .line 785
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v9

    .line 789
    check-cast v9, Ljava/util/List;

    .line 790
    .line 791
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->w(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 792
    .line 793
    .line 794
    goto/16 :goto_4

    .line 795
    .line 796
    :pswitch_20
    aget v10, v7, v8

    .line 797
    .line 798
    and-int/2addr v9, v15

    .line 799
    int-to-long v11, v9

    .line 800
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 801
    .line 802
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 803
    .line 804
    .line 805
    move-result-object v9

    .line 806
    check-cast v9, Ljava/util/List;

    .line 807
    .line 808
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->t(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 809
    .line 810
    .line 811
    goto/16 :goto_4

    .line 812
    .line 813
    :pswitch_21
    aget v10, v7, v8

    .line 814
    .line 815
    and-int/2addr v9, v15

    .line 816
    int-to-long v11, v9

    .line 817
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 818
    .line 819
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v9

    .line 823
    check-cast v9, Ljava/util/List;

    .line 824
    .line 825
    invoke-static {v10, v9, v2, v13}, Landroidx/glance/appwidget/protobuf/h0;->p(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 826
    .line 827
    .line 828
    goto/16 :goto_4

    .line 829
    .line 830
    :pswitch_22
    aget v10, v7, v8

    .line 831
    .line 832
    and-int/2addr v9, v15

    .line 833
    int-to-long v11, v9

    .line 834
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 835
    .line 836
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    move-result-object v9

    .line 840
    check-cast v9, Ljava/util/List;

    .line 841
    .line 842
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->B(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 843
    .line 844
    .line 845
    goto/16 :goto_4

    .line 846
    .line 847
    :pswitch_23
    aget v10, v7, v8

    .line 848
    .line 849
    and-int/2addr v9, v15

    .line 850
    int-to-long v11, v9

    .line 851
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 852
    .line 853
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v9

    .line 857
    check-cast v9, Ljava/util/List;

    .line 858
    .line 859
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->A(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 860
    .line 861
    .line 862
    goto/16 :goto_4

    .line 863
    .line 864
    :pswitch_24
    aget v10, v7, v8

    .line 865
    .line 866
    and-int/2addr v9, v15

    .line 867
    int-to-long v11, v9

    .line 868
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 869
    .line 870
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 871
    .line 872
    .line 873
    move-result-object v9

    .line 874
    check-cast v9, Ljava/util/List;

    .line 875
    .line 876
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->z(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 877
    .line 878
    .line 879
    goto/16 :goto_4

    .line 880
    .line 881
    :pswitch_25
    aget v10, v7, v8

    .line 882
    .line 883
    and-int/2addr v9, v15

    .line 884
    int-to-long v11, v9

    .line 885
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 886
    .line 887
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v9

    .line 891
    check-cast v9, Ljava/util/List;

    .line 892
    .line 893
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->y(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 894
    .line 895
    .line 896
    goto/16 :goto_4

    .line 897
    .line 898
    :pswitch_26
    aget v10, v7, v8

    .line 899
    .line 900
    and-int/2addr v9, v15

    .line 901
    int-to-long v11, v9

    .line 902
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 903
    .line 904
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v9

    .line 908
    check-cast v9, Ljava/util/List;

    .line 909
    .line 910
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->q(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 911
    .line 912
    .line 913
    goto/16 :goto_4

    .line 914
    .line 915
    :pswitch_27
    aget v10, v7, v8

    .line 916
    .line 917
    and-int/2addr v9, v15

    .line 918
    int-to-long v11, v9

    .line 919
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 920
    .line 921
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object v9

    .line 925
    check-cast v9, Ljava/util/List;

    .line 926
    .line 927
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->D(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 928
    .line 929
    .line 930
    goto/16 :goto_4

    .line 931
    .line 932
    :pswitch_28
    aget v10, v7, v8

    .line 933
    .line 934
    and-int/2addr v9, v15

    .line 935
    int-to-long v11, v9

    .line 936
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 937
    .line 938
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 939
    .line 940
    .line 941
    move-result-object v9

    .line 942
    check-cast v9, Ljava/util/List;

    .line 943
    .line 944
    invoke-static {v10, v9, v2}, Landroidx/glance/appwidget/protobuf/h0;->o(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 945
    .line 946
    .line 947
    goto/16 :goto_4

    .line 948
    .line 949
    :pswitch_29
    aget v10, v7, v8

    .line 950
    .line 951
    and-int/2addr v9, v15

    .line 952
    int-to-long v11, v9

    .line 953
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 954
    .line 955
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v9

    .line 959
    check-cast v9, Ljava/util/List;

    .line 960
    .line 961
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 962
    .line 963
    .line 964
    move-result-object v11

    .line 965
    invoke-static {v10, v9, v2, v11}, Landroidx/glance/appwidget/protobuf/h0;->x(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 966
    .line 967
    .line 968
    goto/16 :goto_4

    .line 969
    .line 970
    :pswitch_2a
    aget v10, v7, v8

    .line 971
    .line 972
    and-int/2addr v9, v15

    .line 973
    int-to-long v11, v9

    .line 974
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 975
    .line 976
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    move-result-object v9

    .line 980
    check-cast v9, Ljava/util/List;

    .line 981
    .line 982
    invoke-static {v10, v9, v2}, Landroidx/glance/appwidget/protobuf/h0;->C(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 983
    .line 984
    .line 985
    goto/16 :goto_4

    .line 986
    .line 987
    :pswitch_2b
    aget v10, v7, v8

    .line 988
    .line 989
    and-int/2addr v9, v15

    .line 990
    int-to-long v11, v9

    .line 991
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 992
    .line 993
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 994
    .line 995
    .line 996
    move-result-object v9

    .line 997
    check-cast v9, Ljava/util/List;

    .line 998
    .line 999
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->n(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1000
    .line 1001
    .line 1002
    goto/16 :goto_4

    .line 1003
    .line 1004
    :pswitch_2c
    aget v10, v7, v8

    .line 1005
    .line 1006
    and-int/2addr v9, v15

    .line 1007
    int-to-long v11, v9

    .line 1008
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1009
    .line 1010
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v9

    .line 1014
    check-cast v9, Ljava/util/List;

    .line 1015
    .line 1016
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->r(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1017
    .line 1018
    .line 1019
    goto/16 :goto_4

    .line 1020
    .line 1021
    :pswitch_2d
    aget v10, v7, v8

    .line 1022
    .line 1023
    and-int/2addr v9, v15

    .line 1024
    int-to-long v11, v9

    .line 1025
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1026
    .line 1027
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v9

    .line 1031
    check-cast v9, Ljava/util/List;

    .line 1032
    .line 1033
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->s(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1034
    .line 1035
    .line 1036
    goto/16 :goto_4

    .line 1037
    .line 1038
    :pswitch_2e
    aget v10, v7, v8

    .line 1039
    .line 1040
    and-int/2addr v9, v15

    .line 1041
    int-to-long v11, v9

    .line 1042
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1043
    .line 1044
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v9

    .line 1048
    check-cast v9, Ljava/util/List;

    .line 1049
    .line 1050
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->v(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1051
    .line 1052
    .line 1053
    goto/16 :goto_4

    .line 1054
    .line 1055
    :pswitch_2f
    aget v10, v7, v8

    .line 1056
    .line 1057
    and-int/2addr v9, v15

    .line 1058
    int-to-long v11, v9

    .line 1059
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1060
    .line 1061
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v9

    .line 1065
    check-cast v9, Ljava/util/List;

    .line 1066
    .line 1067
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->E(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1068
    .line 1069
    .line 1070
    goto/16 :goto_4

    .line 1071
    .line 1072
    :pswitch_30
    aget v10, v7, v8

    .line 1073
    .line 1074
    and-int/2addr v9, v15

    .line 1075
    int-to-long v11, v9

    .line 1076
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1077
    .line 1078
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v9

    .line 1082
    check-cast v9, Ljava/util/List;

    .line 1083
    .line 1084
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->w(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1085
    .line 1086
    .line 1087
    goto/16 :goto_4

    .line 1088
    .line 1089
    :pswitch_31
    aget v10, v7, v8

    .line 1090
    .line 1091
    and-int/2addr v9, v15

    .line 1092
    int-to-long v11, v9

    .line 1093
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1094
    .line 1095
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v9

    .line 1099
    check-cast v9, Ljava/util/List;

    .line 1100
    .line 1101
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->t(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1102
    .line 1103
    .line 1104
    goto/16 :goto_4

    .line 1105
    .line 1106
    :pswitch_32
    aget v10, v7, v8

    .line 1107
    .line 1108
    and-int/2addr v9, v15

    .line 1109
    int-to-long v11, v9

    .line 1110
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1111
    .line 1112
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v9

    .line 1116
    check-cast v9, Ljava/util/List;

    .line 1117
    .line 1118
    invoke-static {v10, v9, v2, v14}, Landroidx/glance/appwidget/protobuf/h0;->p(ILjava/util/List;Landroidx/glance/appwidget/protobuf/t0;Z)V

    .line 1119
    .line 1120
    .line 1121
    goto/16 :goto_4

    .line 1122
    .line 1123
    :pswitch_33
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1124
    .line 1125
    .line 1126
    move-result v11

    .line 1127
    if-eqz v11, :cond_7

    .line 1128
    .line 1129
    and-int/2addr v9, v15

    .line 1130
    int-to-long v11, v9

    .line 1131
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1132
    .line 1133
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v9

    .line 1137
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v11

    .line 1141
    invoke-virtual {v3, v10, v9, v11}, Landroidx/glance/appwidget/protobuf/m;->b(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 1142
    .line 1143
    .line 1144
    goto/16 :goto_4

    .line 1145
    .line 1146
    :pswitch_34
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1147
    .line 1148
    .line 1149
    move-result v11

    .line 1150
    if-eqz v11, :cond_7

    .line 1151
    .line 1152
    and-int/2addr v9, v15

    .line 1153
    int-to-long v14, v9

    .line 1154
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1155
    .line 1156
    invoke-virtual {v9, v14, v15, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1157
    .line 1158
    .line 1159
    move-result-wide v14

    .line 1160
    shl-long v16, v14, v13

    .line 1161
    .line 1162
    shr-long v11, v14, v12

    .line 1163
    .line 1164
    xor-long v11, v16, v11

    .line 1165
    .line 1166
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1167
    .line 1168
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 1169
    .line 1170
    .line 1171
    goto/16 :goto_4

    .line 1172
    .line 1173
    :pswitch_35
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1174
    .line 1175
    .line 1176
    move-result v11

    .line 1177
    if-eqz v11, :cond_7

    .line 1178
    .line 1179
    and-int/2addr v9, v15

    .line 1180
    int-to-long v11, v9

    .line 1181
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1182
    .line 1183
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1184
    .line 1185
    .line 1186
    move-result v9

    .line 1187
    shl-int/lit8 v11, v9, 0x1

    .line 1188
    .line 1189
    shr-int/lit8 v9, v9, 0x1f

    .line 1190
    .line 1191
    xor-int/2addr v9, v11

    .line 1192
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1193
    .line 1194
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 1195
    .line 1196
    .line 1197
    goto/16 :goto_4

    .line 1198
    .line 1199
    :pswitch_36
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1200
    .line 1201
    .line 1202
    move-result v11

    .line 1203
    if-eqz v11, :cond_7

    .line 1204
    .line 1205
    and-int/2addr v9, v15

    .line 1206
    int-to-long v11, v9

    .line 1207
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1208
    .line 1209
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1210
    .line 1211
    .line 1212
    move-result-wide v11

    .line 1213
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1214
    .line 1215
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 1216
    .line 1217
    .line 1218
    goto/16 :goto_4

    .line 1219
    .line 1220
    :pswitch_37
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1221
    .line 1222
    .line 1223
    move-result v11

    .line 1224
    if-eqz v11, :cond_7

    .line 1225
    .line 1226
    and-int/2addr v9, v15

    .line 1227
    int-to-long v11, v9

    .line 1228
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1229
    .line 1230
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1231
    .line 1232
    .line 1233
    move-result v9

    .line 1234
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1235
    .line 1236
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 1237
    .line 1238
    .line 1239
    goto/16 :goto_4

    .line 1240
    .line 1241
    :pswitch_38
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1242
    .line 1243
    .line 1244
    move-result v11

    .line 1245
    if-eqz v11, :cond_7

    .line 1246
    .line 1247
    and-int/2addr v9, v15

    .line 1248
    int-to-long v11, v9

    .line 1249
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1250
    .line 1251
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1252
    .line 1253
    .line 1254
    move-result v9

    .line 1255
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1256
    .line 1257
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 1258
    .line 1259
    .line 1260
    goto/16 :goto_4

    .line 1261
    .line 1262
    :pswitch_39
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v11

    .line 1266
    if-eqz v11, :cond_7

    .line 1267
    .line 1268
    and-int/2addr v9, v15

    .line 1269
    int-to-long v11, v9

    .line 1270
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1271
    .line 1272
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1273
    .line 1274
    .line 1275
    move-result v9

    .line 1276
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1277
    .line 1278
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->z(II)V

    .line 1279
    .line 1280
    .line 1281
    goto/16 :goto_4

    .line 1282
    .line 1283
    :pswitch_3a
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1284
    .line 1285
    .line 1286
    move-result v11

    .line 1287
    if-eqz v11, :cond_7

    .line 1288
    .line 1289
    and-int/2addr v9, v15

    .line 1290
    int-to-long v11, v9

    .line 1291
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1292
    .line 1293
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v9

    .line 1297
    check-cast v9, Landroidx/glance/appwidget/protobuf/i;

    .line 1298
    .line 1299
    invoke-virtual {v3, v10, v9}, Landroidx/glance/appwidget/protobuf/m;->a(ILandroidx/glance/appwidget/protobuf/i;)V

    .line 1300
    .line 1301
    .line 1302
    goto/16 :goto_4

    .line 1303
    .line 1304
    :pswitch_3b
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v11

    .line 1308
    if-eqz v11, :cond_7

    .line 1309
    .line 1310
    and-int/2addr v9, v15

    .line 1311
    int-to-long v11, v9

    .line 1312
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1313
    .line 1314
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v9

    .line 1318
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v11

    .line 1322
    iget-object v12, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1323
    .line 1324
    check-cast v9, Landroidx/glance/appwidget/protobuf/S;

    .line 1325
    .line 1326
    invoke-virtual {v12, v10, v9, v11}, Landroidx/glance/appwidget/protobuf/l;->u(ILandroidx/glance/appwidget/protobuf/S;Landroidx/glance/appwidget/protobuf/g0;)V

    .line 1327
    .line 1328
    .line 1329
    goto/16 :goto_4

    .line 1330
    .line 1331
    :pswitch_3c
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1332
    .line 1333
    .line 1334
    move-result v11

    .line 1335
    if-eqz v11, :cond_7

    .line 1336
    .line 1337
    and-int/2addr v9, v15

    .line 1338
    int-to-long v11, v9

    .line 1339
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1340
    .line 1341
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v9

    .line 1345
    invoke-static {v10, v9, v2}, Landroidx/glance/appwidget/protobuf/V;->X(ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 1346
    .line 1347
    .line 1348
    goto/16 :goto_4

    .line 1349
    .line 1350
    :pswitch_3d
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1351
    .line 1352
    .line 1353
    move-result v11

    .line 1354
    if-eqz v11, :cond_7

    .line 1355
    .line 1356
    and-int/2addr v9, v15

    .line 1357
    int-to-long v11, v9

    .line 1358
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1359
    .line 1360
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 1361
    .line 1362
    .line 1363
    move-result v9

    .line 1364
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1365
    .line 1366
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->m(IZ)V

    .line 1367
    .line 1368
    .line 1369
    goto/16 :goto_4

    .line 1370
    .line 1371
    :pswitch_3e
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1372
    .line 1373
    .line 1374
    move-result v11

    .line 1375
    if-eqz v11, :cond_7

    .line 1376
    .line 1377
    and-int/2addr v9, v15

    .line 1378
    int-to-long v11, v9

    .line 1379
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1380
    .line 1381
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1382
    .line 1383
    .line 1384
    move-result v9

    .line 1385
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1386
    .line 1387
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 1388
    .line 1389
    .line 1390
    goto/16 :goto_4

    .line 1391
    .line 1392
    :pswitch_3f
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1393
    .line 1394
    .line 1395
    move-result v11

    .line 1396
    if-eqz v11, :cond_7

    .line 1397
    .line 1398
    and-int/2addr v9, v15

    .line 1399
    int-to-long v11, v9

    .line 1400
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1401
    .line 1402
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1403
    .line 1404
    .line 1405
    move-result-wide v11

    .line 1406
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1407
    .line 1408
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 1409
    .line 1410
    .line 1411
    goto/16 :goto_4

    .line 1412
    .line 1413
    :pswitch_40
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1414
    .line 1415
    .line 1416
    move-result v11

    .line 1417
    if-eqz v11, :cond_7

    .line 1418
    .line 1419
    and-int/2addr v9, v15

    .line 1420
    int-to-long v11, v9

    .line 1421
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1422
    .line 1423
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 1424
    .line 1425
    .line 1426
    move-result v9

    .line 1427
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1428
    .line 1429
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->s(II)V

    .line 1430
    .line 1431
    .line 1432
    goto :goto_4

    .line 1433
    :pswitch_41
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1434
    .line 1435
    .line 1436
    move-result v11

    .line 1437
    if-eqz v11, :cond_7

    .line 1438
    .line 1439
    and-int/2addr v9, v15

    .line 1440
    int-to-long v11, v9

    .line 1441
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1442
    .line 1443
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1444
    .line 1445
    .line 1446
    move-result-wide v11

    .line 1447
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1448
    .line 1449
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 1450
    .line 1451
    .line 1452
    goto :goto_4

    .line 1453
    :pswitch_42
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1454
    .line 1455
    .line 1456
    move-result v11

    .line 1457
    if-eqz v11, :cond_7

    .line 1458
    .line 1459
    and-int/2addr v9, v15

    .line 1460
    int-to-long v11, v9

    .line 1461
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1462
    .line 1463
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 1464
    .line 1465
    .line 1466
    move-result-wide v11

    .line 1467
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1468
    .line 1469
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->B(IJ)V

    .line 1470
    .line 1471
    .line 1472
    goto :goto_4

    .line 1473
    :pswitch_43
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1474
    .line 1475
    .line 1476
    move-result v11

    .line 1477
    if-eqz v11, :cond_7

    .line 1478
    .line 1479
    and-int/2addr v9, v15

    .line 1480
    int-to-long v11, v9

    .line 1481
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1482
    .line 1483
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 1484
    .line 1485
    .line 1486
    move-result v9

    .line 1487
    iget-object v11, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1488
    .line 1489
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1490
    .line 1491
    .line 1492
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 1493
    .line 1494
    .line 1495
    move-result v9

    .line 1496
    invoke-virtual {v11, v10, v9}, Landroidx/glance/appwidget/protobuf/l;->o(II)V

    .line 1497
    .line 1498
    .line 1499
    goto :goto_4

    .line 1500
    :pswitch_44
    invoke-virtual {v0, v8, v1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 1501
    .line 1502
    .line 1503
    move-result v11

    .line 1504
    if-eqz v11, :cond_7

    .line 1505
    .line 1506
    and-int/2addr v9, v15

    .line 1507
    int-to-long v11, v9

    .line 1508
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1509
    .line 1510
    invoke-virtual {v9, v11, v12, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 1511
    .line 1512
    .line 1513
    move-result-wide v11

    .line 1514
    iget-object v9, v3, Landroidx/glance/appwidget/protobuf/m;->a:Landroidx/glance/appwidget/protobuf/l;

    .line 1515
    .line 1516
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1517
    .line 1518
    .line 1519
    invoke-static {v11, v12}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 1520
    .line 1521
    .line 1522
    move-result-wide v11

    .line 1523
    invoke-virtual {v9, v10, v11, v12}, Landroidx/glance/appwidget/protobuf/l;->q(IJ)V

    .line 1524
    .line 1525
    .line 1526
    :cond_7
    :goto_4
    add-int/lit8 v8, v8, -0x3

    .line 1527
    .line 1528
    goto/16 :goto_2

    .line 1529
    .line 1530
    :cond_8
    if-nez v4, :cond_9

    .line 1531
    .line 1532
    return-void

    .line 1533
    :cond_9
    invoke-virtual {v5, v4}, Landroidx/glance/appwidget/protobuf/q;->j(Ljava/util/Map$Entry;)V

    .line 1534
    .line 1535
    .line 1536
    throw v6

    .line 1537
    :cond_a
    invoke-virtual/range {p0 .. p2}, Landroidx/glance/appwidget/protobuf/V;->V(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 1538
    .line 1539
    .line 1540
    return-void

    .line 1541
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

.method public final g(Landroidx/glance/appwidget/protobuf/x;)I
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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
    invoke-virtual {p0, v2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    invoke-static {v4}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 41
    .line 42
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    goto :goto_1

    .line 73
    :pswitch_2
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    goto :goto_1

    .line 86
    :pswitch_3
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    goto :goto_1

    .line 103
    :pswitch_4
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    goto :goto_1

    .line 116
    :pswitch_5
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    goto :goto_1

    .line 129
    :pswitch_6
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    goto :goto_1

    .line 142
    :pswitch_7
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 151
    .line 152
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-eqz v4, :cond_2

    .line 166
    .line 167
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 168
    .line 169
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 189
    .line 190
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 211
    .line 212
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v5, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_c
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 254
    .line 255
    .line 256
    move-result-wide v4

    .line 257
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :pswitch_d
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :pswitch_e
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v4

    .line 289
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :pswitch_f
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-static {v6, v7, p1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 304
    .line 305
    .line 306
    move-result-wide v4

    .line 307
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

    .line 308
    .line 309
    .line 310
    move-result v4

    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :pswitch_10
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 322
    .line 323
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, v5, v2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 348
    .line 349
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 372
    .line 373
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 386
    .line 387
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 398
    .line 399
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 417
    .line 418
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 419
    .line 420
    .line 421
    move-result-wide v4

    .line 422
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 431
    .line 432
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 441
    .line 442
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 443
    .line 444
    .line 445
    move-result-wide v4

    .line 446
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 455
    .line 456
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 465
    .line 466
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 475
    .line 476
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 485
    .line 486
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 497
    .line 498
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 512
    .line 513
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 528
    .line 529
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v4

    .line 533
    sget-object v5, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 542
    .line 543
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 552
    .line 553
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 554
    .line 555
    .line 556
    move-result-wide v4

    .line 557
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 566
    .line 567
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 576
    .line 577
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 578
    .line 579
    .line 580
    move-result-wide v4

    .line 581
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 590
    .line 591
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 592
    .line 593
    .line 594
    move-result-wide v4

    .line 595
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 604
    .line 605
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 618
    .line 619
    invoke-virtual {v4, v6, v7, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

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
    invoke-static {v4, v5}, Landroidx/glance/appwidget/protobuf/z;->b(J)I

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
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 640
    .line 641
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 642
    .line 643
    .line 644
    move-result-object v0

    .line 645
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/n0;->hashCode()I

    .line 646
    .line 647
    .line 648
    move-result v0

    .line 649
    add-int/2addr v0, v3

    .line 650
    iget-boolean v1, p0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 651
    .line 652
    if-eqz v1, :cond_4

    .line 653
    .line 654
    mul-int/lit8 v0, v0, 0x35

    .line 655
    .line 656
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 657
    .line 658
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 659
    .line 660
    .line 661
    move-result-object p0

    .line 662
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 663
    .line 664
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j0;->hashCode()I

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

.method public final h(Ljava/lang/Object;[BIILandroidx/glance/appwidget/protobuf/e$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Landroidx/glance/appwidget/protobuf/e$a;",
            ")V"
        }
    .end annotation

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
    invoke-virtual/range {v0 .. v6}, Landroidx/glance/appwidget/protobuf/V;->G(Ljava/lang/Object;[BIIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i(Landroidx/glance/appwidget/protobuf/a;)I
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v6, 0x1

    .line 6
    sget-object v7, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 7
    .line 8
    const/4 v8, 0x0

    .line 9
    const v9, 0xfffff

    .line 10
    .line 11
    .line 12
    move v2, v8

    .line 13
    move v4, v2

    .line 14
    move v10, v4

    .line 15
    move v3, v9

    .line 16
    :goto_0
    iget-object v5, v0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 17
    .line 18
    array-length v11, v5

    .line 19
    if-ge v2, v11, :cond_1f

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 22
    .line 23
    .line 24
    move-result v11

    .line 25
    invoke-static {v11}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 26
    .line 27
    .line 28
    move-result v12

    .line 29
    aget v13, v5, v2

    .line 30
    .line 31
    add-int/lit8 v14, v2, 0x2

    .line 32
    .line 33
    aget v5, v5, v14

    .line 34
    .line 35
    and-int v14, v5, v9

    .line 36
    .line 37
    const/16 v15, 0x11

    .line 38
    .line 39
    if-gt v12, v15, :cond_2

    .line 40
    .line 41
    if-eq v14, v3, :cond_1

    .line 42
    .line 43
    if-ne v14, v9, :cond_0

    .line 44
    .line 45
    move v4, v8

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    int-to-long v3, v14

    .line 48
    invoke-virtual {v7, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    move v4, v3

    .line 53
    :goto_1
    move v3, v14

    .line 54
    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    .line 55
    .line 56
    shl-int v5, v6, v5

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    move v5, v8

    .line 60
    :goto_2
    and-int/2addr v11, v9

    .line 61
    int-to-long v14, v11

    .line 62
    sget-object v11, Landroidx/glance/appwidget/protobuf/u;->DOUBLE_LIST_PACKED:Landroidx/glance/appwidget/protobuf/u;

    .line 63
    .line 64
    invoke-virtual {v11}, Landroidx/glance/appwidget/protobuf/u;->a()I

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    if-lt v12, v11, :cond_3

    .line 69
    .line 70
    sget-object v11, Landroidx/glance/appwidget/protobuf/u;->SINT64_LIST_PACKED:Landroidx/glance/appwidget/protobuf/u;

    .line 71
    .line 72
    invoke-virtual {v11}, Landroidx/glance/appwidget/protobuf/u;->a()I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    :cond_3
    packed-switch v12, :pswitch_data_0

    .line 77
    .line 78
    .line 79
    goto :goto_4

    .line 80
    :pswitch_0
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_4

    .line 85
    .line 86
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 97
    .line 98
    .line 99
    move-result v12

    .line 100
    mul-int/lit8 v12, v12, 0x2

    .line 101
    .line 102
    check-cast v5, Landroidx/glance/appwidget/protobuf/a;

    .line 103
    .line 104
    invoke-virtual {v5, v11}, Landroidx/glance/appwidget/protobuf/a;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    add-int/2addr v5, v12

    .line 109
    :goto_3
    add-int/2addr v10, v5

    .line 110
    :cond_4
    :goto_4
    move/from16 v18, v6

    .line 111
    .line 112
    goto/16 :goto_24

    .line 113
    .line 114
    :pswitch_1
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-eqz v5, :cond_4

    .line 119
    .line 120
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v11

    .line 124
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    invoke-static {v11, v12}, Landroidx/glance/appwidget/protobuf/l;->f(J)I

    .line 129
    .line 130
    .line 131
    move-result v11

    .line 132
    :goto_5
    add-int/2addr v11, v5

    .line 133
    add-int/2addr v10, v11

    .line 134
    goto :goto_4

    .line 135
    :pswitch_2
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-eqz v5, :cond_4

    .line 140
    .line 141
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->e(I)I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    :goto_6
    add-int/2addr v5, v11

    .line 154
    goto :goto_3

    .line 155
    :pswitch_3
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-eqz v5, :cond_4

    .line 160
    .line 161
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    :goto_7
    add-int/lit8 v5, v5, 0x8

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :pswitch_4
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-eqz v5, :cond_4

    .line 173
    .line 174
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    :goto_8
    add-int/lit8 v5, v5, 0x4

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :pswitch_5
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    if-eqz v5, :cond_4

    .line 186
    .line 187
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 188
    .line 189
    .line 190
    move-result v5

    .line 191
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    int-to-long v12, v5

    .line 196
    invoke-static {v12, v13}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    goto :goto_6

    .line 201
    :pswitch_6
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    if-eqz v5, :cond_4

    .line 206
    .line 207
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    goto :goto_6

    .line 220
    :pswitch_7
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    if-eqz v5, :cond_4

    .line 225
    .line 226
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    check-cast v5, Landroidx/glance/appwidget/protobuf/i;

    .line 231
    .line 232
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/l;->b(ILandroidx/glance/appwidget/protobuf/i;)I

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    goto :goto_3

    .line 237
    :pswitch_8
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-eqz v5, :cond_4

    .line 242
    .line 243
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 248
    .line 249
    .line 250
    move-result-object v11

    .line 251
    sget-object v12, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 252
    .line 253
    instance-of v12, v5, Landroidx/glance/appwidget/protobuf/D;

    .line 254
    .line 255
    if-eqz v12, :cond_5

    .line 256
    .line 257
    check-cast v5, Landroidx/glance/appwidget/protobuf/D;

    .line 258
    .line 259
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->d(Landroidx/glance/appwidget/protobuf/D;)I

    .line 264
    .line 265
    .line 266
    move-result v5

    .line 267
    goto :goto_6

    .line 268
    :cond_5
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 269
    .line 270
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    check-cast v5, Landroidx/glance/appwidget/protobuf/a;

    .line 275
    .line 276
    invoke-virtual {v5, v11}, Landroidx/glance/appwidget/protobuf/a;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 281
    .line 282
    .line 283
    move-result v11

    .line 284
    add-int/2addr v11, v5

    .line 285
    add-int v5, v11, v12

    .line 286
    .line 287
    goto/16 :goto_3

    .line 288
    .line 289
    :pswitch_9
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v5

    .line 293
    if-eqz v5, :cond_4

    .line 294
    .line 295
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    instance-of v11, v5, Landroidx/glance/appwidget/protobuf/i;

    .line 300
    .line 301
    if-eqz v11, :cond_6

    .line 302
    .line 303
    check-cast v5, Landroidx/glance/appwidget/protobuf/i;

    .line 304
    .line 305
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/l;->b(ILandroidx/glance/appwidget/protobuf/i;)I

    .line 306
    .line 307
    .line 308
    move-result v5

    .line 309
    :goto_9
    add-int/2addr v5, v10

    .line 310
    move v10, v5

    .line 311
    goto/16 :goto_4

    .line 312
    .line 313
    :cond_6
    check-cast v5, Ljava/lang/String;

    .line 314
    .line 315
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 316
    .line 317
    .line 318
    move-result v11

    .line 319
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->g(Ljava/lang/String;)I

    .line 320
    .line 321
    .line 322
    move-result v5

    .line 323
    add-int/2addr v5, v11

    .line 324
    goto :goto_9

    .line 325
    :pswitch_a
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    if-eqz v5, :cond_4

    .line 330
    .line 331
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    add-int/2addr v5, v6

    .line 336
    goto/16 :goto_3

    .line 337
    .line 338
    :pswitch_b
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v5

    .line 342
    if-eqz v5, :cond_4

    .line 343
    .line 344
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 345
    .line 346
    .line 347
    move-result v5

    .line 348
    goto/16 :goto_8

    .line 349
    .line 350
    :pswitch_c
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v5

    .line 354
    if-eqz v5, :cond_4

    .line 355
    .line 356
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 357
    .line 358
    .line 359
    move-result v5

    .line 360
    goto/16 :goto_7

    .line 361
    .line 362
    :pswitch_d
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v5

    .line 366
    if-eqz v5, :cond_4

    .line 367
    .line 368
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->D(JLjava/lang/Object;)I

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 373
    .line 374
    .line 375
    move-result v11

    .line 376
    int-to-long v12, v5

    .line 377
    invoke-static {v12, v13}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 378
    .line 379
    .line 380
    move-result v5

    .line 381
    goto/16 :goto_6

    .line 382
    .line 383
    :pswitch_e
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v5

    .line 387
    if-eqz v5, :cond_4

    .line 388
    .line 389
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 390
    .line 391
    .line 392
    move-result-wide v11

    .line 393
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    invoke-static {v11, v12}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 398
    .line 399
    .line 400
    move-result v11

    .line 401
    goto/16 :goto_5

    .line 402
    .line 403
    :pswitch_f
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    if-eqz v5, :cond_4

    .line 408
    .line 409
    invoke-static {v14, v15, v1}, Landroidx/glance/appwidget/protobuf/V;->E(JLjava/lang/Object;)J

    .line 410
    .line 411
    .line 412
    move-result-wide v11

    .line 413
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    invoke-static {v11, v12}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 418
    .line 419
    .line 420
    move-result v11

    .line 421
    goto/16 :goto_5

    .line 422
    .line 423
    :pswitch_10
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v5

    .line 427
    if-eqz v5, :cond_4

    .line 428
    .line 429
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    goto/16 :goto_8

    .line 434
    .line 435
    :pswitch_11
    invoke-virtual {v0, v13, v2, v1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    if-eqz v5, :cond_4

    .line 440
    .line 441
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 442
    .line 443
    .line 444
    move-result v5

    .line 445
    goto/16 :goto_7

    .line 446
    .line 447
    :pswitch_12
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v5

    .line 451
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->o(I)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v11

    .line 455
    iget-object v12, v0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 456
    .line 457
    invoke-interface {v12, v5, v13, v11}, Landroidx/glance/appwidget/protobuf/M;->f(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    goto/16 :goto_4

    .line 461
    .line 462
    :pswitch_13
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v5

    .line 466
    check-cast v5, Ljava/util/List;

    .line 467
    .line 468
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 469
    .line 470
    .line 471
    move-result-object v11

    .line 472
    sget-object v12, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 473
    .line 474
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 475
    .line 476
    .line 477
    move-result v12

    .line 478
    if-nez v12, :cond_8

    .line 479
    .line 480
    move v15, v8

    .line 481
    :cond_7
    move/from16 v18, v6

    .line 482
    .line 483
    goto :goto_b

    .line 484
    :cond_8
    move v14, v8

    .line 485
    move v15, v14

    .line 486
    :goto_a
    if-ge v14, v12, :cond_7

    .line 487
    .line 488
    invoke-interface {v5, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v16

    .line 492
    check-cast v16, Landroidx/glance/appwidget/protobuf/S;

    .line 493
    .line 494
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 495
    .line 496
    .line 497
    move-result v17

    .line 498
    mul-int/lit8 v17, v17, 0x2

    .line 499
    .line 500
    move/from16 v18, v6

    .line 501
    .line 502
    move-object/from16 v6, v16

    .line 503
    .line 504
    check-cast v6, Landroidx/glance/appwidget/protobuf/a;

    .line 505
    .line 506
    invoke-virtual {v6, v11}, Landroidx/glance/appwidget/protobuf/a;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 507
    .line 508
    .line 509
    move-result v6

    .line 510
    add-int v6, v6, v17

    .line 511
    .line 512
    add-int/2addr v15, v6

    .line 513
    add-int/lit8 v14, v14, 0x1

    .line 514
    .line 515
    move/from16 v6, v18

    .line 516
    .line 517
    goto :goto_a

    .line 518
    :goto_b
    add-int/2addr v10, v15

    .line 519
    goto/16 :goto_24

    .line 520
    .line 521
    :pswitch_14
    move/from16 v18, v6

    .line 522
    .line 523
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v5

    .line 527
    check-cast v5, Ljava/util/List;

    .line 528
    .line 529
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->g(Ljava/util/List;)I

    .line 530
    .line 531
    .line 532
    move-result v5

    .line 533
    if-lez v5, :cond_1e

    .line 534
    .line 535
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 536
    .line 537
    .line 538
    move-result v6

    .line 539
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 540
    .line 541
    .line 542
    move-result v11

    .line 543
    :goto_c
    add-int/2addr v11, v6

    .line 544
    add-int/2addr v11, v5

    .line 545
    add-int/2addr v10, v11

    .line 546
    goto/16 :goto_24

    .line 547
    .line 548
    :pswitch_15
    move/from16 v18, v6

    .line 549
    .line 550
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v5

    .line 554
    check-cast v5, Ljava/util/List;

    .line 555
    .line 556
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->f(Ljava/util/List;)I

    .line 557
    .line 558
    .line 559
    move-result v5

    .line 560
    if-lez v5, :cond_1e

    .line 561
    .line 562
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 563
    .line 564
    .line 565
    move-result v6

    .line 566
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 567
    .line 568
    .line 569
    move-result v11

    .line 570
    goto :goto_c

    .line 571
    :pswitch_16
    move/from16 v18, v6

    .line 572
    .line 573
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v5

    .line 577
    check-cast v5, Ljava/util/List;

    .line 578
    .line 579
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 580
    .line 581
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 582
    .line 583
    .line 584
    move-result v5

    .line 585
    mul-int/lit8 v5, v5, 0x8

    .line 586
    .line 587
    if-lez v5, :cond_1e

    .line 588
    .line 589
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 590
    .line 591
    .line 592
    move-result v6

    .line 593
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 594
    .line 595
    .line 596
    move-result v11

    .line 597
    goto :goto_c

    .line 598
    :pswitch_17
    move/from16 v18, v6

    .line 599
    .line 600
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v5

    .line 604
    check-cast v5, Ljava/util/List;

    .line 605
    .line 606
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 607
    .line 608
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 609
    .line 610
    .line 611
    move-result v5

    .line 612
    mul-int/lit8 v5, v5, 0x4

    .line 613
    .line 614
    if-lez v5, :cond_1e

    .line 615
    .line 616
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 617
    .line 618
    .line 619
    move-result v6

    .line 620
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 621
    .line 622
    .line 623
    move-result v11

    .line 624
    goto :goto_c

    .line 625
    :pswitch_18
    move/from16 v18, v6

    .line 626
    .line 627
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v5

    .line 631
    check-cast v5, Ljava/util/List;

    .line 632
    .line 633
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->a(Ljava/util/List;)I

    .line 634
    .line 635
    .line 636
    move-result v5

    .line 637
    if-lez v5, :cond_1e

    .line 638
    .line 639
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 640
    .line 641
    .line 642
    move-result v6

    .line 643
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 644
    .line 645
    .line 646
    move-result v11

    .line 647
    goto :goto_c

    .line 648
    :pswitch_19
    move/from16 v18, v6

    .line 649
    .line 650
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v5

    .line 654
    check-cast v5, Ljava/util/List;

    .line 655
    .line 656
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->h(Ljava/util/List;)I

    .line 657
    .line 658
    .line 659
    move-result v5

    .line 660
    if-lez v5, :cond_1e

    .line 661
    .line 662
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 663
    .line 664
    .line 665
    move-result v6

    .line 666
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 667
    .line 668
    .line 669
    move-result v11

    .line 670
    goto :goto_c

    .line 671
    :pswitch_1a
    move/from16 v18, v6

    .line 672
    .line 673
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v5

    .line 677
    check-cast v5, Ljava/util/List;

    .line 678
    .line 679
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 680
    .line 681
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 682
    .line 683
    .line 684
    move-result v5

    .line 685
    if-lez v5, :cond_1e

    .line 686
    .line 687
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 688
    .line 689
    .line 690
    move-result v6

    .line 691
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 692
    .line 693
    .line 694
    move-result v11

    .line 695
    goto/16 :goto_c

    .line 696
    .line 697
    :pswitch_1b
    move/from16 v18, v6

    .line 698
    .line 699
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 700
    .line 701
    .line 702
    move-result-object v5

    .line 703
    check-cast v5, Ljava/util/List;

    .line 704
    .line 705
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 706
    .line 707
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 708
    .line 709
    .line 710
    move-result v5

    .line 711
    mul-int/lit8 v5, v5, 0x4

    .line 712
    .line 713
    if-lez v5, :cond_1e

    .line 714
    .line 715
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 716
    .line 717
    .line 718
    move-result v6

    .line 719
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 720
    .line 721
    .line 722
    move-result v11

    .line 723
    goto/16 :goto_c

    .line 724
    .line 725
    :pswitch_1c
    move/from16 v18, v6

    .line 726
    .line 727
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    check-cast v5, Ljava/util/List;

    .line 732
    .line 733
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 734
    .line 735
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 736
    .line 737
    .line 738
    move-result v5

    .line 739
    mul-int/lit8 v5, v5, 0x8

    .line 740
    .line 741
    if-lez v5, :cond_1e

    .line 742
    .line 743
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 744
    .line 745
    .line 746
    move-result v6

    .line 747
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 748
    .line 749
    .line 750
    move-result v11

    .line 751
    goto/16 :goto_c

    .line 752
    .line 753
    :pswitch_1d
    move/from16 v18, v6

    .line 754
    .line 755
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v5

    .line 759
    check-cast v5, Ljava/util/List;

    .line 760
    .line 761
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->d(Ljava/util/List;)I

    .line 762
    .line 763
    .line 764
    move-result v5

    .line 765
    if-lez v5, :cond_1e

    .line 766
    .line 767
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 768
    .line 769
    .line 770
    move-result v6

    .line 771
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 772
    .line 773
    .line 774
    move-result v11

    .line 775
    goto/16 :goto_c

    .line 776
    .line 777
    :pswitch_1e
    move/from16 v18, v6

    .line 778
    .line 779
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 780
    .line 781
    .line 782
    move-result-object v5

    .line 783
    check-cast v5, Ljava/util/List;

    .line 784
    .line 785
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->i(Ljava/util/List;)I

    .line 786
    .line 787
    .line 788
    move-result v5

    .line 789
    if-lez v5, :cond_1e

    .line 790
    .line 791
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 792
    .line 793
    .line 794
    move-result v6

    .line 795
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 796
    .line 797
    .line 798
    move-result v11

    .line 799
    goto/16 :goto_c

    .line 800
    .line 801
    :pswitch_1f
    move/from16 v18, v6

    .line 802
    .line 803
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 804
    .line 805
    .line 806
    move-result-object v5

    .line 807
    check-cast v5, Ljava/util/List;

    .line 808
    .line 809
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->e(Ljava/util/List;)I

    .line 810
    .line 811
    .line 812
    move-result v5

    .line 813
    if-lez v5, :cond_1e

    .line 814
    .line 815
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 816
    .line 817
    .line 818
    move-result v6

    .line 819
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 820
    .line 821
    .line 822
    move-result v11

    .line 823
    goto/16 :goto_c

    .line 824
    .line 825
    :pswitch_20
    move/from16 v18, v6

    .line 826
    .line 827
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    move-result-object v5

    .line 831
    check-cast v5, Ljava/util/List;

    .line 832
    .line 833
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 834
    .line 835
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 836
    .line 837
    .line 838
    move-result v5

    .line 839
    mul-int/lit8 v5, v5, 0x4

    .line 840
    .line 841
    if-lez v5, :cond_1e

    .line 842
    .line 843
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 844
    .line 845
    .line 846
    move-result v6

    .line 847
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 848
    .line 849
    .line 850
    move-result v11

    .line 851
    goto/16 :goto_c

    .line 852
    .line 853
    :pswitch_21
    move/from16 v18, v6

    .line 854
    .line 855
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 856
    .line 857
    .line 858
    move-result-object v5

    .line 859
    check-cast v5, Ljava/util/List;

    .line 860
    .line 861
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 862
    .line 863
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 864
    .line 865
    .line 866
    move-result v5

    .line 867
    mul-int/lit8 v5, v5, 0x8

    .line 868
    .line 869
    if-lez v5, :cond_1e

    .line 870
    .line 871
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 872
    .line 873
    .line 874
    move-result v6

    .line 875
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 876
    .line 877
    .line 878
    move-result v11

    .line 879
    goto/16 :goto_c

    .line 880
    .line 881
    :pswitch_22
    move/from16 v18, v6

    .line 882
    .line 883
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v5

    .line 887
    check-cast v5, Ljava/util/List;

    .line 888
    .line 889
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 890
    .line 891
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 892
    .line 893
    .line 894
    move-result v6

    .line 895
    if-nez v6, :cond_9

    .line 896
    .line 897
    :goto_d
    move v11, v8

    .line 898
    goto :goto_f

    .line 899
    :cond_9
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->g(Ljava/util/List;)I

    .line 900
    .line 901
    .line 902
    move-result v5

    .line 903
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 904
    .line 905
    .line 906
    move-result v11

    .line 907
    :goto_e
    mul-int/2addr v11, v6

    .line 908
    add-int/2addr v11, v5

    .line 909
    :cond_a
    :goto_f
    add-int/2addr v10, v11

    .line 910
    goto/16 :goto_24

    .line 911
    .line 912
    :pswitch_23
    move/from16 v18, v6

    .line 913
    .line 914
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 915
    .line 916
    .line 917
    move-result-object v5

    .line 918
    check-cast v5, Ljava/util/List;

    .line 919
    .line 920
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 921
    .line 922
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 923
    .line 924
    .line 925
    move-result v6

    .line 926
    if-nez v6, :cond_b

    .line 927
    .line 928
    goto :goto_d

    .line 929
    :cond_b
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->f(Ljava/util/List;)I

    .line 930
    .line 931
    .line 932
    move-result v5

    .line 933
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 934
    .line 935
    .line 936
    move-result v11

    .line 937
    goto :goto_e

    .line 938
    :pswitch_24
    move/from16 v18, v6

    .line 939
    .line 940
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v5

    .line 944
    check-cast v5, Ljava/util/List;

    .line 945
    .line 946
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/h0;->c(ILjava/util/List;)I

    .line 947
    .line 948
    .line 949
    move-result v5

    .line 950
    :goto_10
    add-int/2addr v10, v5

    .line 951
    goto/16 :goto_24

    .line 952
    .line 953
    :pswitch_25
    move/from16 v18, v6

    .line 954
    .line 955
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v5

    .line 959
    check-cast v5, Ljava/util/List;

    .line 960
    .line 961
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/h0;->b(ILjava/util/List;)I

    .line 962
    .line 963
    .line 964
    move-result v5

    .line 965
    goto :goto_10

    .line 966
    :pswitch_26
    move/from16 v18, v6

    .line 967
    .line 968
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 969
    .line 970
    .line 971
    move-result-object v5

    .line 972
    check-cast v5, Ljava/util/List;

    .line 973
    .line 974
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 975
    .line 976
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 977
    .line 978
    .line 979
    move-result v6

    .line 980
    if-nez v6, :cond_c

    .line 981
    .line 982
    goto :goto_d

    .line 983
    :cond_c
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->a(Ljava/util/List;)I

    .line 984
    .line 985
    .line 986
    move-result v5

    .line 987
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 988
    .line 989
    .line 990
    move-result v11

    .line 991
    goto :goto_e

    .line 992
    :pswitch_27
    move/from16 v18, v6

    .line 993
    .line 994
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 995
    .line 996
    .line 997
    move-result-object v5

    .line 998
    check-cast v5, Ljava/util/List;

    .line 999
    .line 1000
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1001
    .line 1002
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1003
    .line 1004
    .line 1005
    move-result v6

    .line 1006
    if-nez v6, :cond_d

    .line 1007
    .line 1008
    goto :goto_d

    .line 1009
    :cond_d
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->h(Ljava/util/List;)I

    .line 1010
    .line 1011
    .line 1012
    move-result v5

    .line 1013
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1014
    .line 1015
    .line 1016
    move-result v11

    .line 1017
    goto :goto_e

    .line 1018
    :pswitch_28
    move/from16 v18, v6

    .line 1019
    .line 1020
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v5

    .line 1024
    check-cast v5, Ljava/util/List;

    .line 1025
    .line 1026
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1027
    .line 1028
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1029
    .line 1030
    .line 1031
    move-result v6

    .line 1032
    if-nez v6, :cond_e

    .line 1033
    .line 1034
    goto/16 :goto_d

    .line 1035
    .line 1036
    :cond_e
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1037
    .line 1038
    .line 1039
    move-result v11

    .line 1040
    mul-int/2addr v11, v6

    .line 1041
    move v6, v8

    .line 1042
    :goto_11
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1043
    .line 1044
    .line 1045
    move-result v12

    .line 1046
    if-ge v6, v12, :cond_a

    .line 1047
    .line 1048
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v12

    .line 1052
    check-cast v12, Landroidx/glance/appwidget/protobuf/i;

    .line 1053
    .line 1054
    invoke-static {v12}, Landroidx/glance/appwidget/protobuf/l;->c(Landroidx/glance/appwidget/protobuf/i;)I

    .line 1055
    .line 1056
    .line 1057
    move-result v12

    .line 1058
    add-int/2addr v11, v12

    .line 1059
    add-int/lit8 v6, v6, 0x1

    .line 1060
    .line 1061
    goto :goto_11

    .line 1062
    :pswitch_29
    move/from16 v18, v6

    .line 1063
    .line 1064
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v5

    .line 1068
    check-cast v5, Ljava/util/List;

    .line 1069
    .line 1070
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v6

    .line 1074
    sget-object v11, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1075
    .line 1076
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1077
    .line 1078
    .line 1079
    move-result v11

    .line 1080
    if-nez v11, :cond_f

    .line 1081
    .line 1082
    move v12, v8

    .line 1083
    goto :goto_14

    .line 1084
    :cond_f
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1085
    .line 1086
    .line 1087
    move-result v12

    .line 1088
    mul-int/2addr v12, v11

    .line 1089
    move v13, v8

    .line 1090
    :goto_12
    if-ge v13, v11, :cond_11

    .line 1091
    .line 1092
    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v14

    .line 1096
    instance-of v15, v14, Landroidx/glance/appwidget/protobuf/D;

    .line 1097
    .line 1098
    if-eqz v15, :cond_10

    .line 1099
    .line 1100
    check-cast v14, Landroidx/glance/appwidget/protobuf/D;

    .line 1101
    .line 1102
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/l;->d(Landroidx/glance/appwidget/protobuf/D;)I

    .line 1103
    .line 1104
    .line 1105
    move-result v14

    .line 1106
    add-int/2addr v14, v12

    .line 1107
    move v12, v14

    .line 1108
    goto :goto_13

    .line 1109
    :cond_10
    check-cast v14, Landroidx/glance/appwidget/protobuf/S;

    .line 1110
    .line 1111
    check-cast v14, Landroidx/glance/appwidget/protobuf/a;

    .line 1112
    .line 1113
    invoke-virtual {v14, v6}, Landroidx/glance/appwidget/protobuf/a;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 1114
    .line 1115
    .line 1116
    move-result v14

    .line 1117
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 1118
    .line 1119
    .line 1120
    move-result v15

    .line 1121
    add-int/2addr v15, v14

    .line 1122
    add-int/2addr v15, v12

    .line 1123
    move v12, v15

    .line 1124
    :goto_13
    add-int/lit8 v13, v13, 0x1

    .line 1125
    .line 1126
    goto :goto_12

    .line 1127
    :cond_11
    :goto_14
    add-int/2addr v10, v12

    .line 1128
    goto/16 :goto_24

    .line 1129
    .line 1130
    :pswitch_2a
    move/from16 v18, v6

    .line 1131
    .line 1132
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v5

    .line 1136
    check-cast v5, Ljava/util/List;

    .line 1137
    .line 1138
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1139
    .line 1140
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1141
    .line 1142
    .line 1143
    move-result v6

    .line 1144
    if-nez v6, :cond_12

    .line 1145
    .line 1146
    goto/16 :goto_d

    .line 1147
    .line 1148
    :cond_12
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1149
    .line 1150
    .line 1151
    move-result v11

    .line 1152
    mul-int/2addr v11, v6

    .line 1153
    instance-of v12, v5, Landroidx/glance/appwidget/protobuf/E;

    .line 1154
    .line 1155
    if-eqz v12, :cond_14

    .line 1156
    .line 1157
    check-cast v5, Landroidx/glance/appwidget/protobuf/E;

    .line 1158
    .line 1159
    move v12, v8

    .line 1160
    :goto_15
    if-ge v12, v6, :cond_a

    .line 1161
    .line 1162
    invoke-interface {v5}, Landroidx/glance/appwidget/protobuf/E;->w()Ljava/lang/Object;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v13

    .line 1166
    instance-of v14, v13, Landroidx/glance/appwidget/protobuf/i;

    .line 1167
    .line 1168
    if-eqz v14, :cond_13

    .line 1169
    .line 1170
    check-cast v13, Landroidx/glance/appwidget/protobuf/i;

    .line 1171
    .line 1172
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->c(Landroidx/glance/appwidget/protobuf/i;)I

    .line 1173
    .line 1174
    .line 1175
    move-result v13

    .line 1176
    :goto_16
    add-int/2addr v13, v11

    .line 1177
    move v11, v13

    .line 1178
    goto :goto_17

    .line 1179
    :cond_13
    check-cast v13, Ljava/lang/String;

    .line 1180
    .line 1181
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->g(Ljava/lang/String;)I

    .line 1182
    .line 1183
    .line 1184
    move-result v13

    .line 1185
    goto :goto_16

    .line 1186
    :goto_17
    add-int/lit8 v12, v12, 0x1

    .line 1187
    .line 1188
    goto :goto_15

    .line 1189
    :cond_14
    move v12, v8

    .line 1190
    :goto_18
    if-ge v12, v6, :cond_a

    .line 1191
    .line 1192
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v13

    .line 1196
    instance-of v14, v13, Landroidx/glance/appwidget/protobuf/i;

    .line 1197
    .line 1198
    if-eqz v14, :cond_15

    .line 1199
    .line 1200
    check-cast v13, Landroidx/glance/appwidget/protobuf/i;

    .line 1201
    .line 1202
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->c(Landroidx/glance/appwidget/protobuf/i;)I

    .line 1203
    .line 1204
    .line 1205
    move-result v13

    .line 1206
    :goto_19
    add-int/2addr v13, v11

    .line 1207
    move v11, v13

    .line 1208
    goto :goto_1a

    .line 1209
    :cond_15
    check-cast v13, Ljava/lang/String;

    .line 1210
    .line 1211
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->g(Ljava/lang/String;)I

    .line 1212
    .line 1213
    .line 1214
    move-result v13

    .line 1215
    goto :goto_19

    .line 1216
    :goto_1a
    add-int/lit8 v12, v12, 0x1

    .line 1217
    .line 1218
    goto :goto_18

    .line 1219
    :pswitch_2b
    move/from16 v18, v6

    .line 1220
    .line 1221
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v5

    .line 1225
    check-cast v5, Ljava/util/List;

    .line 1226
    .line 1227
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1228
    .line 1229
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1230
    .line 1231
    .line 1232
    move-result v5

    .line 1233
    if-nez v5, :cond_16

    .line 1234
    .line 1235
    move v6, v8

    .line 1236
    goto :goto_1b

    .line 1237
    :cond_16
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1238
    .line 1239
    .line 1240
    move-result v6

    .line 1241
    add-int/lit8 v6, v6, 0x1

    .line 1242
    .line 1243
    mul-int/2addr v6, v5

    .line 1244
    :goto_1b
    add-int/2addr v10, v6

    .line 1245
    goto/16 :goto_24

    .line 1246
    .line 1247
    :pswitch_2c
    move/from16 v18, v6

    .line 1248
    .line 1249
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v5

    .line 1253
    check-cast v5, Ljava/util/List;

    .line 1254
    .line 1255
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/h0;->b(ILjava/util/List;)I

    .line 1256
    .line 1257
    .line 1258
    move-result v5

    .line 1259
    goto/16 :goto_10

    .line 1260
    .line 1261
    :pswitch_2d
    move/from16 v18, v6

    .line 1262
    .line 1263
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v5

    .line 1267
    check-cast v5, Ljava/util/List;

    .line 1268
    .line 1269
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/h0;->c(ILjava/util/List;)I

    .line 1270
    .line 1271
    .line 1272
    move-result v5

    .line 1273
    goto/16 :goto_10

    .line 1274
    .line 1275
    :pswitch_2e
    move/from16 v18, v6

    .line 1276
    .line 1277
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v5

    .line 1281
    check-cast v5, Ljava/util/List;

    .line 1282
    .line 1283
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1284
    .line 1285
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1286
    .line 1287
    .line 1288
    move-result v6

    .line 1289
    if-nez v6, :cond_17

    .line 1290
    .line 1291
    goto/16 :goto_d

    .line 1292
    .line 1293
    :cond_17
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->d(Ljava/util/List;)I

    .line 1294
    .line 1295
    .line 1296
    move-result v5

    .line 1297
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1298
    .line 1299
    .line 1300
    move-result v11

    .line 1301
    goto/16 :goto_e

    .line 1302
    .line 1303
    :pswitch_2f
    move/from16 v18, v6

    .line 1304
    .line 1305
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v5

    .line 1309
    check-cast v5, Ljava/util/List;

    .line 1310
    .line 1311
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1312
    .line 1313
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1314
    .line 1315
    .line 1316
    move-result v6

    .line 1317
    if-nez v6, :cond_18

    .line 1318
    .line 1319
    goto/16 :goto_d

    .line 1320
    .line 1321
    :cond_18
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->i(Ljava/util/List;)I

    .line 1322
    .line 1323
    .line 1324
    move-result v5

    .line 1325
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1326
    .line 1327
    .line 1328
    move-result v11

    .line 1329
    goto/16 :goto_e

    .line 1330
    .line 1331
    :pswitch_30
    move/from16 v18, v6

    .line 1332
    .line 1333
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v5

    .line 1337
    check-cast v5, Ljava/util/List;

    .line 1338
    .line 1339
    sget-object v6, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1340
    .line 1341
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1342
    .line 1343
    .line 1344
    move-result v6

    .line 1345
    if-nez v6, :cond_19

    .line 1346
    .line 1347
    goto/16 :goto_d

    .line 1348
    .line 1349
    :cond_19
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/h0;->e(Ljava/util/List;)I

    .line 1350
    .line 1351
    .line 1352
    move-result v6

    .line 1353
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 1354
    .line 1355
    .line 1356
    move-result v5

    .line 1357
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1358
    .line 1359
    .line 1360
    move-result v11

    .line 1361
    mul-int/2addr v11, v5

    .line 1362
    add-int/2addr v11, v6

    .line 1363
    goto/16 :goto_f

    .line 1364
    .line 1365
    :pswitch_31
    move/from16 v18, v6

    .line 1366
    .line 1367
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v5

    .line 1371
    check-cast v5, Ljava/util/List;

    .line 1372
    .line 1373
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/h0;->b(ILjava/util/List;)I

    .line 1374
    .line 1375
    .line 1376
    move-result v5

    .line 1377
    goto/16 :goto_10

    .line 1378
    .line 1379
    :pswitch_32
    move/from16 v18, v6

    .line 1380
    .line 1381
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v5

    .line 1385
    check-cast v5, Ljava/util/List;

    .line 1386
    .line 1387
    invoke-static {v13, v5}, Landroidx/glance/appwidget/protobuf/h0;->c(ILjava/util/List;)I

    .line 1388
    .line 1389
    .line 1390
    move-result v5

    .line 1391
    goto/16 :goto_10

    .line 1392
    .line 1393
    :pswitch_33
    move/from16 v18, v6

    .line 1394
    .line 1395
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1396
    .line 1397
    .line 1398
    move-result v5

    .line 1399
    if-eqz v5, :cond_1e

    .line 1400
    .line 1401
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v5

    .line 1405
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 1406
    .line 1407
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v6

    .line 1411
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1412
    .line 1413
    .line 1414
    move-result v11

    .line 1415
    mul-int/lit8 v11, v11, 0x2

    .line 1416
    .line 1417
    check-cast v5, Landroidx/glance/appwidget/protobuf/a;

    .line 1418
    .line 1419
    invoke-virtual {v5, v6}, Landroidx/glance/appwidget/protobuf/a;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 1420
    .line 1421
    .line 1422
    move-result v5

    .line 1423
    add-int/2addr v5, v11

    .line 1424
    goto/16 :goto_10

    .line 1425
    .line 1426
    :pswitch_34
    move/from16 v18, v6

    .line 1427
    .line 1428
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1429
    .line 1430
    .line 1431
    move-result v5

    .line 1432
    if-eqz v5, :cond_1a

    .line 1433
    .line 1434
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1435
    .line 1436
    .line 1437
    move-result-wide v5

    .line 1438
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1439
    .line 1440
    .line 1441
    move-result v0

    .line 1442
    invoke-static {v5, v6}, Landroidx/glance/appwidget/protobuf/l;->f(J)I

    .line 1443
    .line 1444
    .line 1445
    move-result v5

    .line 1446
    :goto_1c
    add-int/2addr v5, v0

    .line 1447
    add-int/2addr v10, v5

    .line 1448
    :cond_1a
    :goto_1d
    move-object/from16 v0, p0

    .line 1449
    .line 1450
    goto/16 :goto_24

    .line 1451
    .line 1452
    :pswitch_35
    move/from16 v18, v6

    .line 1453
    .line 1454
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1455
    .line 1456
    .line 1457
    move-result v5

    .line 1458
    if-eqz v5, :cond_1a

    .line 1459
    .line 1460
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1461
    .line 1462
    .line 1463
    move-result v0

    .line 1464
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1465
    .line 1466
    .line 1467
    move-result v5

    .line 1468
    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/l;->e(I)I

    .line 1469
    .line 1470
    .line 1471
    move-result v0

    .line 1472
    :goto_1e
    add-int/2addr v0, v5

    .line 1473
    :goto_1f
    add-int/2addr v10, v0

    .line 1474
    goto :goto_1d

    .line 1475
    :pswitch_36
    move/from16 v18, v6

    .line 1476
    .line 1477
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1478
    .line 1479
    .line 1480
    move-result v5

    .line 1481
    if-eqz v5, :cond_1b

    .line 1482
    .line 1483
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1484
    .line 1485
    .line 1486
    move-result v0

    .line 1487
    :goto_20
    add-int/lit8 v0, v0, 0x8

    .line 1488
    .line 1489
    :goto_21
    add-int/2addr v10, v0

    .line 1490
    :cond_1b
    move-object/from16 v0, p0

    .line 1491
    .line 1492
    move-object/from16 v1, p1

    .line 1493
    .line 1494
    goto/16 :goto_24

    .line 1495
    .line 1496
    :pswitch_37
    move/from16 v18, v6

    .line 1497
    .line 1498
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1499
    .line 1500
    .line 1501
    move-result v5

    .line 1502
    if-eqz v5, :cond_1b

    .line 1503
    .line 1504
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1505
    .line 1506
    .line 1507
    move-result v0

    .line 1508
    :goto_22
    add-int/lit8 v0, v0, 0x4

    .line 1509
    .line 1510
    goto :goto_21

    .line 1511
    :pswitch_38
    move/from16 v18, v6

    .line 1512
    .line 1513
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1514
    .line 1515
    .line 1516
    move-result v5

    .line 1517
    if-eqz v5, :cond_1a

    .line 1518
    .line 1519
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1520
    .line 1521
    .line 1522
    move-result v0

    .line 1523
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1524
    .line 1525
    .line 1526
    move-result v5

    .line 1527
    int-to-long v11, v0

    .line 1528
    invoke-static {v11, v12}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 1529
    .line 1530
    .line 1531
    move-result v0

    .line 1532
    goto :goto_1e

    .line 1533
    :pswitch_39
    move/from16 v18, v6

    .line 1534
    .line 1535
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1536
    .line 1537
    .line 1538
    move-result v5

    .line 1539
    if-eqz v5, :cond_1a

    .line 1540
    .line 1541
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1542
    .line 1543
    .line 1544
    move-result v0

    .line 1545
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1546
    .line 1547
    .line 1548
    move-result v5

    .line 1549
    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 1550
    .line 1551
    .line 1552
    move-result v0

    .line 1553
    goto :goto_1e

    .line 1554
    :pswitch_3a
    move/from16 v18, v6

    .line 1555
    .line 1556
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1557
    .line 1558
    .line 1559
    move-result v5

    .line 1560
    if-eqz v5, :cond_1a

    .line 1561
    .line 1562
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1563
    .line 1564
    .line 1565
    move-result-object v0

    .line 1566
    check-cast v0, Landroidx/glance/appwidget/protobuf/i;

    .line 1567
    .line 1568
    invoke-static {v13, v0}, Landroidx/glance/appwidget/protobuf/l;->b(ILandroidx/glance/appwidget/protobuf/i;)I

    .line 1569
    .line 1570
    .line 1571
    move-result v0

    .line 1572
    goto :goto_1f

    .line 1573
    :pswitch_3b
    move/from16 v18, v6

    .line 1574
    .line 1575
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1576
    .line 1577
    .line 1578
    move-result v5

    .line 1579
    if-eqz v5, :cond_1e

    .line 1580
    .line 1581
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v5

    .line 1585
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1586
    .line 1587
    .line 1588
    move-result-object v6

    .line 1589
    sget-object v11, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 1590
    .line 1591
    instance-of v11, v5, Landroidx/glance/appwidget/protobuf/D;

    .line 1592
    .line 1593
    if-eqz v11, :cond_1c

    .line 1594
    .line 1595
    check-cast v5, Landroidx/glance/appwidget/protobuf/D;

    .line 1596
    .line 1597
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1598
    .line 1599
    .line 1600
    move-result v6

    .line 1601
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->d(Landroidx/glance/appwidget/protobuf/D;)I

    .line 1602
    .line 1603
    .line 1604
    move-result v5

    .line 1605
    add-int/2addr v5, v6

    .line 1606
    goto/16 :goto_10

    .line 1607
    .line 1608
    :cond_1c
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 1609
    .line 1610
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1611
    .line 1612
    .line 1613
    move-result v11

    .line 1614
    check-cast v5, Landroidx/glance/appwidget/protobuf/a;

    .line 1615
    .line 1616
    invoke-virtual {v5, v6}, Landroidx/glance/appwidget/protobuf/a;->e(Landroidx/glance/appwidget/protobuf/g0;)I

    .line 1617
    .line 1618
    .line 1619
    move-result v5

    .line 1620
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 1621
    .line 1622
    .line 1623
    move-result v6

    .line 1624
    add-int/2addr v6, v5

    .line 1625
    add-int v5, v6, v11

    .line 1626
    .line 1627
    goto/16 :goto_10

    .line 1628
    .line 1629
    :pswitch_3c
    move/from16 v18, v6

    .line 1630
    .line 1631
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1632
    .line 1633
    .line 1634
    move-result v5

    .line 1635
    if-eqz v5, :cond_1a

    .line 1636
    .line 1637
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1638
    .line 1639
    .line 1640
    move-result-object v0

    .line 1641
    instance-of v5, v0, Landroidx/glance/appwidget/protobuf/i;

    .line 1642
    .line 1643
    if-eqz v5, :cond_1d

    .line 1644
    .line 1645
    check-cast v0, Landroidx/glance/appwidget/protobuf/i;

    .line 1646
    .line 1647
    invoke-static {v13, v0}, Landroidx/glance/appwidget/protobuf/l;->b(ILandroidx/glance/appwidget/protobuf/i;)I

    .line 1648
    .line 1649
    .line 1650
    move-result v0

    .line 1651
    :goto_23
    add-int/2addr v0, v10

    .line 1652
    move v10, v0

    .line 1653
    goto/16 :goto_1d

    .line 1654
    .line 1655
    :cond_1d
    check-cast v0, Ljava/lang/String;

    .line 1656
    .line 1657
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1658
    .line 1659
    .line 1660
    move-result v5

    .line 1661
    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/l;->g(Ljava/lang/String;)I

    .line 1662
    .line 1663
    .line 1664
    move-result v0

    .line 1665
    add-int/2addr v0, v5

    .line 1666
    goto :goto_23

    .line 1667
    :pswitch_3d
    move/from16 v18, v6

    .line 1668
    .line 1669
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1670
    .line 1671
    .line 1672
    move-result v5

    .line 1673
    if-eqz v5, :cond_1b

    .line 1674
    .line 1675
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1676
    .line 1677
    .line 1678
    move-result v0

    .line 1679
    add-int/lit8 v0, v0, 0x1

    .line 1680
    .line 1681
    goto/16 :goto_21

    .line 1682
    .line 1683
    :pswitch_3e
    move/from16 v18, v6

    .line 1684
    .line 1685
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1686
    .line 1687
    .line 1688
    move-result v5

    .line 1689
    if-eqz v5, :cond_1b

    .line 1690
    .line 1691
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1692
    .line 1693
    .line 1694
    move-result v0

    .line 1695
    goto/16 :goto_22

    .line 1696
    .line 1697
    :pswitch_3f
    move/from16 v18, v6

    .line 1698
    .line 1699
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1700
    .line 1701
    .line 1702
    move-result v5

    .line 1703
    if-eqz v5, :cond_1b

    .line 1704
    .line 1705
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1706
    .line 1707
    .line 1708
    move-result v0

    .line 1709
    goto/16 :goto_20

    .line 1710
    .line 1711
    :pswitch_40
    move/from16 v18, v6

    .line 1712
    .line 1713
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1714
    .line 1715
    .line 1716
    move-result v5

    .line 1717
    if-eqz v5, :cond_1a

    .line 1718
    .line 1719
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1720
    .line 1721
    .line 1722
    move-result v0

    .line 1723
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1724
    .line 1725
    .line 1726
    move-result v5

    .line 1727
    int-to-long v11, v0

    .line 1728
    invoke-static {v11, v12}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 1729
    .line 1730
    .line 1731
    move-result v0

    .line 1732
    goto/16 :goto_1e

    .line 1733
    .line 1734
    :pswitch_41
    move/from16 v18, v6

    .line 1735
    .line 1736
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1737
    .line 1738
    .line 1739
    move-result v5

    .line 1740
    if-eqz v5, :cond_1a

    .line 1741
    .line 1742
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1743
    .line 1744
    .line 1745
    move-result-wide v5

    .line 1746
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1747
    .line 1748
    .line 1749
    move-result v0

    .line 1750
    invoke-static {v5, v6}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 1751
    .line 1752
    .line 1753
    move-result v5

    .line 1754
    goto/16 :goto_1c

    .line 1755
    .line 1756
    :pswitch_42
    move/from16 v18, v6

    .line 1757
    .line 1758
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1759
    .line 1760
    .line 1761
    move-result v5

    .line 1762
    if-eqz v5, :cond_1a

    .line 1763
    .line 1764
    invoke-virtual {v7, v1, v14, v15}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1765
    .line 1766
    .line 1767
    move-result-wide v5

    .line 1768
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1769
    .line 1770
    .line 1771
    move-result v0

    .line 1772
    invoke-static {v5, v6}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 1773
    .line 1774
    .line 1775
    move-result v5

    .line 1776
    goto/16 :goto_1c

    .line 1777
    .line 1778
    :pswitch_43
    move/from16 v18, v6

    .line 1779
    .line 1780
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1781
    .line 1782
    .line 1783
    move-result v5

    .line 1784
    if-eqz v5, :cond_1b

    .line 1785
    .line 1786
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1787
    .line 1788
    .line 1789
    move-result v0

    .line 1790
    goto/16 :goto_22

    .line 1791
    .line 1792
    :pswitch_44
    move/from16 v18, v6

    .line 1793
    .line 1794
    invoke-virtual/range {v0 .. v5}, Landroidx/glance/appwidget/protobuf/V;->s(Ljava/lang/Object;IIII)Z

    .line 1795
    .line 1796
    .line 1797
    move-result v5

    .line 1798
    if-eqz v5, :cond_1e

    .line 1799
    .line 1800
    invoke-static {v13}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 1801
    .line 1802
    .line 1803
    move-result v5

    .line 1804
    add-int/lit8 v5, v5, 0x8

    .line 1805
    .line 1806
    goto/16 :goto_10

    .line 1807
    .line 1808
    :cond_1e
    :goto_24
    add-int/lit8 v2, v2, 0x3

    .line 1809
    .line 1810
    move/from16 v6, v18

    .line 1811
    .line 1812
    goto/16 :goto_0

    .line 1813
    .line 1814
    :cond_1f
    move/from16 v18, v6

    .line 1815
    .line 1816
    iget-object v2, v0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 1817
    .line 1818
    invoke-virtual {v2, v1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 1819
    .line 1820
    .line 1821
    move-result-object v3

    .line 1822
    invoke-virtual {v2, v3}, Landroidx/glance/appwidget/protobuf/m0;->h(Ljava/lang/Object;)I

    .line 1823
    .line 1824
    .line 1825
    move-result v2

    .line 1826
    add-int/2addr v2, v10

    .line 1827
    iget-boolean v3, v0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 1828
    .line 1829
    if-eqz v3, :cond_22

    .line 1830
    .line 1831
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 1832
    .line 1833
    invoke-virtual {v0, v1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 1834
    .line 1835
    .line 1836
    move-result-object v0

    .line 1837
    iget-object v0, v0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 1838
    .line 1839
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/j0;->a:Ljava/util/List;

    .line 1840
    .line 1841
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 1842
    .line 1843
    .line 1844
    move-result v1

    .line 1845
    move v3, v8

    .line 1846
    :goto_25
    if-ge v8, v1, :cond_20

    .line 1847
    .line 1848
    invoke-virtual {v0, v8}, Landroidx/glance/appwidget/protobuf/j0;->c(I)Ljava/util/Map$Entry;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v4

    .line 1852
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1853
    .line 1854
    .line 1855
    move-result-object v5

    .line 1856
    check-cast v5, Landroidx/glance/appwidget/protobuf/t$b;

    .line 1857
    .line 1858
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1859
    .line 1860
    .line 1861
    move-result-object v4

    .line 1862
    invoke-static {v5, v4}, Landroidx/glance/appwidget/protobuf/t;->b(Landroidx/glance/appwidget/protobuf/t$b;Ljava/lang/Object;)I

    .line 1863
    .line 1864
    .line 1865
    move-result v4

    .line 1866
    add-int/2addr v3, v4

    .line 1867
    add-int/lit8 v8, v8, 0x1

    .line 1868
    .line 1869
    goto :goto_25

    .line 1870
    :cond_20
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/j0;->d()Ljava/util/Set;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v0

    .line 1874
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1875
    .line 1876
    .line 1877
    move-result-object v0

    .line 1878
    :goto_26
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1879
    .line 1880
    .line 1881
    move-result v1

    .line 1882
    if-eqz v1, :cond_21

    .line 1883
    .line 1884
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1885
    .line 1886
    .line 1887
    move-result-object v1

    .line 1888
    check-cast v1, Ljava/util/Map$Entry;

    .line 1889
    .line 1890
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1891
    .line 1892
    .line 1893
    move-result-object v4

    .line 1894
    check-cast v4, Landroidx/glance/appwidget/protobuf/t$b;

    .line 1895
    .line 1896
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1897
    .line 1898
    .line 1899
    move-result-object v1

    .line 1900
    invoke-static {v4, v1}, Landroidx/glance/appwidget/protobuf/t;->b(Landroidx/glance/appwidget/protobuf/t$b;Ljava/lang/Object;)I

    .line 1901
    .line 1902
    .line 1903
    move-result v1

    .line 1904
    add-int/2addr v3, v1

    .line 1905
    goto :goto_26

    .line 1906
    :cond_21
    add-int/2addr v2, v3

    .line 1907
    :cond_22
    return v2

    .line 1908
    nop

    .line 1909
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

.method public final j(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;)Z
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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
    invoke-virtual {p0, v3}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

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
    sget-object v9, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 35
    .line 36
    invoke-virtual {v9, v5, v6, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    invoke-virtual {v9, v5, v6, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-ne v10, v5, :cond_0

    .line 45
    .line 46
    invoke-virtual {v9, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v9, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-static {v5, v6}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 66
    .line 67
    invoke-virtual {v4, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v4, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {v5, v4}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :pswitch_2
    sget-object v4, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 82
    .line 83
    invoke-virtual {v4, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v4, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {v5, v4}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :pswitch_3
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_0

    .line 102
    .line 103
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 104
    .line 105
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-static {v6, v5}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_0

    .line 126
    .line 127
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 128
    .line 129
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_0

    .line 148
    .line 149
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 150
    .line 151
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_0

    .line 168
    .line 169
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 170
    .line 171
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v9

    .line 175
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-eqz v5, :cond_0

    .line 190
    .line 191
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 192
    .line 193
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    if-eqz v5, :cond_0

    .line 210
    .line 211
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 212
    .line 213
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_0

    .line 230
    .line 231
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 232
    .line 233
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_0

    .line 250
    .line 251
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 252
    .line 253
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-static {v6, v5}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    if-eqz v5, :cond_0

    .line 274
    .line 275
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 276
    .line 277
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-static {v6, v5}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    if-eqz v5, :cond_0

    .line 298
    .line 299
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 300
    .line 301
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v6, v5}, Landroidx/glance/appwidget/protobuf/h0;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    if-eqz v5, :cond_0

    .line 322
    .line 323
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 324
    .line 325
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_0

    .line 342
    .line 343
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 344
    .line 345
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-eqz v5, :cond_0

    .line 362
    .line 363
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 364
    .line 365
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 366
    .line 367
    .line 368
    move-result-wide v9

    .line 369
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    if-eqz v5, :cond_0

    .line 384
    .line 385
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 386
    .line 387
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    if-eqz v5, :cond_0

    .line 403
    .line 404
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 405
    .line 406
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 407
    .line 408
    .line 409
    move-result-wide v9

    .line 410
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    if-eqz v5, :cond_0

    .line 424
    .line 425
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 426
    .line 427
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 428
    .line 429
    .line 430
    move-result-wide v9

    .line 431
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    if-eqz v5, :cond_0

    .line 445
    .line 446
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 447
    .line 448
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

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
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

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
    invoke-virtual {p0, p1, p2, v3}, Landroidx/glance/appwidget/protobuf/V;->k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_0

    .line 472
    .line 473
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 474
    .line 475
    invoke-virtual {v5, v7, v8, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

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
    invoke-virtual {v5, v7, v8, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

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
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->m:Landroidx/glance/appwidget/protobuf/m0;

    .line 503
    .line 504
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    invoke-virtual {v0, p2}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v1, v0}, Landroidx/glance/appwidget/protobuf/n0;->equals(Ljava/lang/Object;)Z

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
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 520
    .line 521
    if-eqz v0, :cond_4

    .line 522
    .line 523
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->n:Landroidx/glance/appwidget/protobuf/q;

    .line 524
    .line 525
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 526
    .line 527
    .line 528
    move-result-object p1

    .line 529
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 530
    .line 531
    .line 532
    move-result-object p0

    .line 533
    invoke-virtual {p1, p0}, Landroidx/glance/appwidget/protobuf/t;->equals(Ljava/lang/Object;)Z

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

.method public final k(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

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

.method public final m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 2
    .line 3
    aget v0, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    sget-object v2, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 15
    .line 16
    invoke-virtual {v2, v0, v1, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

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
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 31
    .line 32
    invoke-interface {v1, p1}, Landroidx/glance/appwidget/protobuf/M;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->o(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {v1, p0}, Landroidx/glance/appwidget/protobuf/M;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/L;->entrySet()Ljava/util/Set;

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
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/z$c;->a()Z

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
    invoke-virtual {p4, p5}, Landroidx/glance/appwidget/protobuf/m0;->f(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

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

.method public final n(I)Landroidx/glance/appwidget/protobuf/z$c;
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
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->b:[Ljava/lang/Object;

    .line 9
    .line 10
    aget-object p0, p0, p1

    .line 11
    .line 12
    check-cast p0, Landroidx/glance/appwidget/protobuf/z$c;

    .line 13
    .line 14
    return-object p0
.end method

.method public final o(I)Ljava/lang/Object;
    .locals 0

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object p0, p0, p1

    .line 8
    .line 9
    return-object p0
.end method

.method public final p(I)Landroidx/glance/appwidget/protobuf/g0;
    .locals 2

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object v0, p0, p1

    .line 8
    .line 9
    check-cast v0, Landroidx/glance/appwidget/protobuf/g0;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Landroidx/glance/appwidget/protobuf/d0;->c:Landroidx/glance/appwidget/protobuf/d0;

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
    invoke-virtual {v0, v1}, Landroidx/glance/appwidget/protobuf/d0;->a(Ljava/lang/Class;)Landroidx/glance/appwidget/protobuf/g0;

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

.method public final r(ILjava/lang/Object;)Z
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    and-int p1, p0, v1

    .line 26
    .line 27
    int-to-long v0, p1

    .line 28
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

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
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 44
    .line 45
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_3

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :pswitch_1
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 54
    .line 55
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 56
    .line 57
    .line 58
    move-result-wide p0

    .line 59
    cmp-long p0, p0, v2

    .line 60
    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    goto/16 :goto_0

    .line 64
    .line 65
    :pswitch_2
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 66
    .line 67
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_3

    .line 72
    .line 73
    goto/16 :goto_0

    .line 74
    .line 75
    :pswitch_3
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 76
    .line 77
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 78
    .line 79
    .line 80
    move-result-wide p0

    .line 81
    cmp-long p0, p0, v2

    .line 82
    .line 83
    if-eqz p0, :cond_3

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :pswitch_4
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 88
    .line 89
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :pswitch_5
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 98
    .line 99
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_3

    .line 104
    .line 105
    goto/16 :goto_0

    .line 106
    .line 107
    :pswitch_6
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 108
    .line 109
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    if-eqz p0, :cond_3

    .line 114
    .line 115
    goto/16 :goto_0

    .line 116
    .line 117
    :pswitch_7
    sget-object p0, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 118
    .line 119
    sget-object p1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 120
    .line 121
    invoke-virtual {p1, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/i$f;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    xor-int/2addr p0, v5

    .line 130
    return p0

    .line 131
    :pswitch_8
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 132
    .line 133
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    if-eqz p0, :cond_3

    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :pswitch_9
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 142
    .line 143
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    instance-of p1, p0, Ljava/lang/String;

    .line 148
    .line 149
    if-eqz p1, :cond_0

    .line 150
    .line 151
    check-cast p0, Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    xor-int/2addr p0, v5

    .line 158
    return p0

    .line 159
    :cond_0
    instance-of p1, p0, Landroidx/glance/appwidget/protobuf/i;

    .line 160
    .line 161
    if-eqz p1, :cond_1

    .line 162
    .line 163
    sget-object p1, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 164
    .line 165
    invoke-virtual {p1, p0}, Landroidx/glance/appwidget/protobuf/i$f;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    xor-int/2addr p0, v5

    .line 170
    return p0

    .line 171
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 172
    .line 173
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :pswitch_a
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 178
    .line 179
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->c(JLjava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    return p0

    .line 184
    :pswitch_b
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 185
    .line 186
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-eqz p0, :cond_3

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :pswitch_c
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 194
    .line 195
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 196
    .line 197
    .line 198
    move-result-wide p0

    .line 199
    cmp-long p0, p0, v2

    .line 200
    .line 201
    if-eqz p0, :cond_3

    .line 202
    .line 203
    goto :goto_0

    .line 204
    :pswitch_d
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 205
    .line 206
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_3

    .line 211
    .line 212
    goto :goto_0

    .line 213
    :pswitch_e
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 214
    .line 215
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 216
    .line 217
    .line 218
    move-result-wide p0

    .line 219
    cmp-long p0, p0, v2

    .line 220
    .line 221
    if-eqz p0, :cond_3

    .line 222
    .line 223
    goto :goto_0

    .line 224
    :pswitch_f
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 225
    .line 226
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->h(JLjava/lang/Object;)J

    .line 227
    .line 228
    .line 229
    move-result-wide p0

    .line 230
    cmp-long p0, p0, v2

    .line 231
    .line 232
    if-eqz p0, :cond_3

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :pswitch_10
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 236
    .line 237
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->f(JLjava/lang/Object;)F

    .line 238
    .line 239
    .line 240
    move-result p0

    .line 241
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 242
    .line 243
    .line 244
    move-result p0

    .line 245
    if-eqz p0, :cond_3

    .line 246
    .line 247
    goto :goto_0

    .line 248
    :pswitch_11
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 249
    .line 250
    invoke-virtual {p0, v0, v1, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->e(JLjava/lang/Object;)D

    .line 251
    .line 252
    .line 253
    move-result-wide p0

    .line 254
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 255
    .line 256
    .line 257
    move-result-wide p0

    .line 258
    cmp-long p0, p0, v2

    .line 259
    .line 260
    if-eqz p0, :cond_3

    .line 261
    .line 262
    goto :goto_0

    .line 263
    :cond_2
    ushr-int/lit8 p0, v0, 0x14

    .line 264
    .line 265
    shl-int p0, v5, p0

    .line 266
    .line 267
    sget-object p1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 268
    .line 269
    invoke-virtual {p1, v2, v3, p2}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    and-int/2addr p0, p1

    .line 274
    if-eqz p0, :cond_3

    .line 275
    .line 276
    :goto_0
    return v5

    .line 277
    :cond_3
    const/4 p0, 0x0

    .line 278
    return p0

    .line 279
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

.method public final s(Ljava/lang/Object;IIII)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;IIII)Z"
        }
    .end annotation

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p2, p1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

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

.method public final u(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    add-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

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
    sget-object p0, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, p3}, Landroidx/glance/appwidget/protobuf/p0$e;->g(JLjava/lang/Object;)I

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

.method public final v(Landroidx/glance/appwidget/protobuf/m0;Landroidx/glance/appwidget/protobuf/q;Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/p;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    iget-object v8, v1, Landroidx/glance/appwidget/protobuf/V;->h:[I

    .line 10
    .line 11
    iget v9, v1, Landroidx/glance/appwidget/protobuf/V;->j:I

    .line 12
    .line 13
    iget v10, v1, Landroidx/glance/appwidget/protobuf/V;->i:I

    .line 14
    .line 15
    const/4 v11, 0x0

    .line 16
    move-object v5, v11

    .line 17
    :goto_0
    :try_start_0
    invoke-virtual {v4}, Landroidx/glance/appwidget/protobuf/k;->a()I

    .line 18
    .line 19
    .line 20
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_12

    .line 21
    :try_start_1
    iget v3, v1, Landroidx/glance/appwidget/protobuf/V;->c:I

    .line 22
    .line 23
    const/4 v12, 0x0

    .line 24
    if-lt v2, v3, :cond_0

    .line 25
    .line 26
    iget v3, v1, Landroidx/glance/appwidget/protobuf/V;->d:I

    .line 27
    .line 28
    if-gt v2, v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1, v2, v12}, Landroidx/glance/appwidget/protobuf/V;->Q(II)I

    .line 31
    .line 32
    .line 33
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_11

    .line 34
    :goto_1
    move v7, v3

    .line 35
    goto :goto_3

    .line 36
    :goto_2
    move-object/from16 v15, p1

    .line 37
    .line 38
    move-object/from16 v2, p3

    .line 39
    .line 40
    move-object v13, v5

    .line 41
    goto :goto_6

    .line 42
    :cond_0
    const/4 v3, -0x1

    .line 43
    goto :goto_1

    .line 44
    :goto_3
    if-gez v7, :cond_8

    .line 45
    .line 46
    const v3, 0x7fffffff

    .line 47
    .line 48
    .line 49
    if-ne v2, v3, :cond_2

    .line 50
    .line 51
    :goto_4
    if-ge v10, v9, :cond_1

    .line 52
    .line 53
    aget v3, v8, v10

    .line 54
    .line 55
    move-object/from16 v6, p3

    .line 56
    .line 57
    move-object/from16 v2, p3

    .line 58
    .line 59
    move-object v4, v5

    .line 60
    move-object/from16 v5, p1

    .line 61
    .line 62
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/V;->m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v3, v2

    .line 66
    move-object v13, v4

    .line 67
    add-int/lit8 v10, v10, 0x1

    .line 68
    .line 69
    move-object v5, v13

    .line 70
    goto :goto_4

    .line 71
    :cond_1
    move-object/from16 v3, p3

    .line 72
    .line 73
    move-object v13, v5

    .line 74
    move-object/from16 v5, p1

    .line 75
    .line 76
    if-eqz v13, :cond_12

    .line 77
    .line 78
    invoke-virtual {v5, v3, v13}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_22

    .line 82
    .line 83
    :cond_2
    move-object/from16 v3, p3

    .line 84
    .line 85
    move-object v13, v5

    .line 86
    move-object/from16 v5, p1

    .line 87
    .line 88
    :try_start_2
    iget-boolean v7, v1, Landroidx/glance/appwidget/protobuf/V;->f:Z

    .line 89
    .line 90
    if-nez v7, :cond_3

    .line 91
    .line 92
    move-object v2, v11

    .line 93
    goto :goto_5

    .line 94
    :cond_3
    iget-object v7, v1, Landroidx/glance/appwidget/protobuf/V;->e:Landroidx/glance/appwidget/protobuf/S;

    .line 95
    .line 96
    invoke-virtual {v0, v6, v7, v2}, Landroidx/glance/appwidget/protobuf/q;->b(Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/S;I)Landroidx/glance/appwidget/protobuf/x$e;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    :goto_5
    if-nez v2, :cond_7

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    if-nez v13, :cond_4

    .line 106
    .line 107
    invoke-virtual {v5, v3}, Landroidx/glance/appwidget/protobuf/m0;->f(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 108
    .line 109
    .line 110
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    move-object v13, v2

    .line 112
    goto :goto_8

    .line 113
    :catchall_0
    move-exception v0

    .line 114
    move-object v2, v3

    .line 115
    move-object v15, v5

    .line 116
    :goto_6
    move/from16 v19, v10

    .line 117
    .line 118
    :goto_7
    move-object v4, v13

    .line 119
    goto/16 :goto_24

    .line 120
    .line 121
    :cond_4
    :goto_8
    :try_start_3
    invoke-virtual {v5, v12, v4, v13}, Landroidx/glance/appwidget/protobuf/m0;->l(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 125
    if-eqz v2, :cond_5

    .line 126
    .line 127
    move-object v5, v13

    .line 128
    goto :goto_0

    .line 129
    :cond_5
    :goto_9
    if-ge v10, v9, :cond_6

    .line 130
    .line 131
    aget v3, v8, v10

    .line 132
    .line 133
    move-object/from16 v6, p3

    .line 134
    .line 135
    move-object/from16 v2, p3

    .line 136
    .line 137
    move-object v4, v13

    .line 138
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/V;->m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    move-object v3, v2

    .line 142
    add-int/lit8 v10, v10, 0x1

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_6
    move-object v4, v13

    .line 146
    if-eqz v4, :cond_12

    .line 147
    .line 148
    invoke-virtual {v5, v3, v4}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_22

    .line 152
    .line 153
    :catchall_1
    move-exception v0

    .line 154
    move-object v4, v13

    .line 155
    move-object v2, v3

    .line 156
    move-object v15, v5

    .line 157
    :goto_a
    move/from16 v19, v10

    .line 158
    .line 159
    goto/16 :goto_24

    .line 160
    .line 161
    :cond_7
    :try_start_4
    invoke-virtual/range {p2 .. p3}, Landroidx/glance/appwidget/protobuf/q;->d(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/q;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    throw v11

    .line 168
    :cond_8
    move-object/from16 v3, p3

    .line 169
    .line 170
    move-object v13, v5

    .line 171
    move-object/from16 v5, p1

    .line 172
    .line 173
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 174
    .line 175
    .line 176
    move-result v14
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 177
    :try_start_5
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->T(I)I

    .line 178
    .line 179
    .line 180
    move-result v15
    :try_end_5
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_5 .. :try_end_5} :catch_f
    .catchall {:try_start_5 .. :try_end_5} :catchall_e

    .line 181
    move-object/from16 v16, v11

    .line 182
    .line 183
    iget-object v11, v4, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 184
    .line 185
    iget-object v12, v1, Landroidx/glance/appwidget/protobuf/V;->l:Landroidx/glance/appwidget/protobuf/F;

    .line 186
    .line 187
    packed-switch v15, :pswitch_data_0

    .line 188
    .line 189
    .line 190
    if-nez v13, :cond_9

    .line 191
    .line 192
    :try_start_6
    invoke-virtual {v5, v3}, Landroidx/glance/appwidget/protobuf/m0;->f(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 193
    .line 194
    .line 195
    move-result-object v2
    :try_end_6
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 196
    move-object v13, v2

    .line 197
    :cond_9
    const/4 v2, 0x0

    .line 198
    goto :goto_d

    .line 199
    :catch_0
    move-object v2, v3

    .line 200
    move-object v11, v4

    .line 201
    move-object v15, v5

    .line 202
    :goto_b
    move-object v14, v6

    .line 203
    move/from16 v19, v10

    .line 204
    .line 205
    move-object v5, v13

    .line 206
    :goto_c
    move-object v10, v1

    .line 207
    goto/16 :goto_1f

    .line 208
    .line 209
    :goto_d
    :try_start_7
    invoke-virtual {v5, v2, v4, v13}, Landroidx/glance/appwidget/protobuf/m0;->l(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v2
    :try_end_7
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 213
    if-nez v2, :cond_b

    .line 214
    .line 215
    :goto_e
    if-ge v10, v9, :cond_a

    .line 216
    .line 217
    aget v3, v8, v10

    .line 218
    .line 219
    move-object/from16 v6, p3

    .line 220
    .line 221
    move-object/from16 v2, p3

    .line 222
    .line 223
    move-object v4, v13

    .line 224
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/V;->m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    move-object v3, v2

    .line 228
    move-object v15, v5

    .line 229
    move-object v5, v4

    .line 230
    add-int/lit8 v10, v10, 0x1

    .line 231
    .line 232
    move-object v13, v5

    .line 233
    move-object v5, v15

    .line 234
    goto :goto_e

    .line 235
    :cond_a
    move-object v15, v5

    .line 236
    move-object v5, v13

    .line 237
    if-eqz v5, :cond_12

    .line 238
    .line 239
    invoke-virtual {v15, v3, v5}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_22

    .line 243
    .line 244
    :cond_b
    move-object v15, v5

    .line 245
    move-object v5, v13

    .line 246
    move-object v2, v3

    .line 247
    move-object v11, v4

    .line 248
    move-object v14, v6

    .line 249
    move/from16 v19, v10

    .line 250
    .line 251
    move-object v10, v1

    .line 252
    goto/16 :goto_23

    .line 253
    .line 254
    :catchall_2
    move-exception v0

    .line 255
    move-object v15, v5

    .line 256
    move-object v5, v13

    .line 257
    move-object v2, v3

    .line 258
    move-object v4, v5

    .line 259
    goto :goto_a

    .line 260
    :catch_1
    move-object v15, v5

    .line 261
    move-object v5, v13

    .line 262
    move-object v2, v3

    .line 263
    move-object v11, v4

    .line 264
    move-object v14, v6

    .line 265
    move/from16 v19, v10

    .line 266
    .line 267
    goto :goto_c

    .line 268
    :pswitch_0
    move-object v15, v5

    .line 269
    :try_start_8
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->A(IILjava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 274
    .line 275
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 276
    .line 277
    .line 278
    move-result-object v11

    .line 279
    const/4 v12, 0x3

    .line 280
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4, v5, v11, v6}, Landroidx/glance/appwidget/protobuf/k;->b(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1, v2, v7, v3, v5}, Landroidx/glance/appwidget/protobuf/V;->S(IILjava/lang/Object;Ljava/lang/Object;)V
    :try_end_8
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 287
    .line 288
    .line 289
    move-object v2, v3

    .line 290
    move-object v11, v4

    .line 291
    move-object v14, v6

    .line 292
    move/from16 v19, v10

    .line 293
    .line 294
    move-object v10, v1

    .line 295
    goto/16 :goto_1d

    .line 296
    .line 297
    :catchall_3
    move-exception v0

    .line 298
    move-object v2, v3

    .line 299
    goto/16 :goto_6

    .line 300
    .line 301
    :catch_2
    move-object v2, v3

    .line 302
    move-object v11, v4

    .line 303
    goto :goto_b

    .line 304
    :pswitch_1
    move-object v15, v5

    .line 305
    move/from16 v19, v10

    .line 306
    .line 307
    move-object v5, v11

    .line 308
    :try_start_9
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 309
    .line 310
    .line 311
    move-result-wide v10

    .line 312
    const/4 v12, 0x0

    .line 313
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->t()J

    .line 317
    .line 318
    .line 319
    move-result-wide v17

    .line 320
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    :goto_f
    move-object v10, v1

    .line 331
    move-object v2, v3

    .line 332
    move-object v11, v4

    .line 333
    move-object v14, v6

    .line 334
    goto/16 :goto_1d

    .line 335
    .line 336
    :catchall_4
    move-exception v0

    .line 337
    :goto_10
    move-object v2, v3

    .line 338
    goto/16 :goto_7

    .line 339
    .line 340
    :catch_3
    move-object v10, v1

    .line 341
    move-object v2, v3

    .line 342
    :goto_11
    move-object v11, v4

    .line 343
    move-object v14, v6

    .line 344
    :catch_4
    :goto_12
    move-object v5, v13

    .line 345
    goto/16 :goto_1f

    .line 346
    .line 347
    :pswitch_2
    move-object v15, v5

    .line 348
    move/from16 v19, v10

    .line 349
    .line 350
    move-object v5, v11

    .line 351
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 352
    .line 353
    .line 354
    move-result-wide v10

    .line 355
    const/4 v12, 0x0

    .line 356
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->s()I

    .line 360
    .line 361
    .line 362
    move-result v5

    .line 363
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 364
    .line 365
    .line 366
    move-result-object v5

    .line 367
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    goto :goto_f

    .line 374
    :pswitch_3
    move-object v15, v5

    .line 375
    move/from16 v19, v10

    .line 376
    .line 377
    move-object v5, v11

    .line 378
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v10

    .line 382
    const/4 v12, 0x1

    .line 383
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->r()J

    .line 387
    .line 388
    .line 389
    move-result-wide v17

    .line 390
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    goto :goto_f

    .line 401
    :pswitch_4
    move-object v15, v5

    .line 402
    move/from16 v19, v10

    .line 403
    .line 404
    move-object v5, v11

    .line 405
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 406
    .line 407
    .line 408
    move-result-wide v10

    .line 409
    const/4 v12, 0x5

    .line 410
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->q()I

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 425
    .line 426
    .line 427
    goto :goto_f

    .line 428
    :pswitch_5
    move-object v15, v5

    .line 429
    move/from16 v19, v10

    .line 430
    .line 431
    move-object v5, v11

    .line 432
    const/4 v12, 0x0

    .line 433
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->k()I

    .line 437
    .line 438
    .line 439
    move-result v5

    .line 440
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    .line 441
    .line 442
    .line 443
    move-result-object v10

    .line 444
    if-eqz v10, :cond_d

    .line 445
    .line 446
    invoke-interface {v10}, Landroidx/glance/appwidget/protobuf/z$c;->a()Z

    .line 447
    .line 448
    .line 449
    move-result v10

    .line 450
    if-eqz v10, :cond_c

    .line 451
    .line 452
    goto :goto_13

    .line 453
    :cond_c
    invoke-static {v3, v2, v5, v13, v15}, Landroidx/glance/appwidget/protobuf/h0;->m(Ljava/lang/Object;IILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v5

    .line 457
    move-object v10, v1

    .line 458
    move-object v2, v3

    .line 459
    move-object v11, v4

    .line 460
    move-object v14, v6

    .line 461
    goto/16 :goto_23

    .line 462
    .line 463
    :cond_d
    :goto_13
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 464
    .line 465
    .line 466
    move-result-wide v10

    .line 467
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 475
    .line 476
    .line 477
    goto/16 :goto_f

    .line 478
    .line 479
    :pswitch_6
    move-object v15, v5

    .line 480
    move/from16 v19, v10

    .line 481
    .line 482
    move-object v5, v11

    .line 483
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 484
    .line 485
    .line 486
    move-result-wide v10

    .line 487
    const/4 v12, 0x0

    .line 488
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->x()I

    .line 492
    .line 493
    .line 494
    move-result v5

    .line 495
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 496
    .line 497
    .line 498
    move-result-object v5

    .line 499
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    goto/16 :goto_f

    .line 506
    .line 507
    :pswitch_7
    move-object v15, v5

    .line 508
    move/from16 v19, v10

    .line 509
    .line 510
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 511
    .line 512
    .line 513
    move-result-wide v10

    .line 514
    invoke-virtual {v4}, Landroidx/glance/appwidget/protobuf/k;->e()Landroidx/glance/appwidget/protobuf/i;

    .line 515
    .line 516
    .line 517
    move-result-object v5

    .line 518
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    goto/16 :goto_f

    .line 525
    .line 526
    :pswitch_8
    move-object v15, v5

    .line 527
    move/from16 v19, v10

    .line 528
    .line 529
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->A(IILjava/lang/Object;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v5

    .line 533
    check-cast v5, Landroidx/glance/appwidget/protobuf/S;

    .line 534
    .line 535
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 536
    .line 537
    .line 538
    move-result-object v10

    .line 539
    const/4 v11, 0x2

    .line 540
    invoke-virtual {v4, v11}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v4, v5, v10, v6}, Landroidx/glance/appwidget/protobuf/k;->c(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v1, v2, v7, v3, v5}, Landroidx/glance/appwidget/protobuf/V;->S(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    goto/16 :goto_f

    .line 550
    .line 551
    :pswitch_9
    move-object v15, v5

    .line 552
    move/from16 v19, v10

    .line 553
    .line 554
    invoke-virtual {v1, v14, v4, v3}, Landroidx/glance/appwidget/protobuf/V;->L(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 558
    .line 559
    .line 560
    goto/16 :goto_f

    .line 561
    .line 562
    :pswitch_a
    move-object v15, v5

    .line 563
    move/from16 v19, v10

    .line 564
    .line 565
    move-object v5, v11

    .line 566
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 567
    .line 568
    .line 569
    move-result-wide v10

    .line 570
    const/4 v12, 0x0

    .line 571
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->h()Z

    .line 575
    .line 576
    .line 577
    move-result v5

    .line 578
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    goto/16 :goto_f

    .line 589
    .line 590
    :pswitch_b
    move-object v15, v5

    .line 591
    move/from16 v19, v10

    .line 592
    .line 593
    move-object v5, v11

    .line 594
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 595
    .line 596
    .line 597
    move-result-wide v10

    .line 598
    const/4 v12, 0x5

    .line 599
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->l()I

    .line 603
    .line 604
    .line 605
    move-result v5

    .line 606
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 607
    .line 608
    .line 609
    move-result-object v5

    .line 610
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 614
    .line 615
    .line 616
    goto/16 :goto_f

    .line 617
    .line 618
    :pswitch_c
    move-object v15, v5

    .line 619
    move/from16 v19, v10

    .line 620
    .line 621
    move-object v5, v11

    .line 622
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 623
    .line 624
    .line 625
    move-result-wide v10

    .line 626
    const/4 v12, 0x1

    .line 627
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->m()J

    .line 631
    .line 632
    .line 633
    move-result-wide v17

    .line 634
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 635
    .line 636
    .line 637
    move-result-object v5

    .line 638
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 639
    .line 640
    .line 641
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 642
    .line 643
    .line 644
    goto/16 :goto_f

    .line 645
    .line 646
    :pswitch_d
    move-object v15, v5

    .line 647
    move/from16 v19, v10

    .line 648
    .line 649
    move-object v5, v11

    .line 650
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 651
    .line 652
    .line 653
    move-result-wide v10

    .line 654
    const/4 v12, 0x0

    .line 655
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 656
    .line 657
    .line 658
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->o()I

    .line 659
    .line 660
    .line 661
    move-result v5

    .line 662
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 663
    .line 664
    .line 665
    move-result-object v5

    .line 666
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 667
    .line 668
    .line 669
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 670
    .line 671
    .line 672
    goto/16 :goto_f

    .line 673
    .line 674
    :pswitch_e
    move-object v15, v5

    .line 675
    move/from16 v19, v10

    .line 676
    .line 677
    move-object v5, v11

    .line 678
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 679
    .line 680
    .line 681
    move-result-wide v10

    .line 682
    const/4 v12, 0x0

    .line 683
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->y()J

    .line 687
    .line 688
    .line 689
    move-result-wide v17

    .line 690
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 691
    .line 692
    .line 693
    move-result-object v5

    .line 694
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 698
    .line 699
    .line 700
    goto/16 :goto_f

    .line 701
    .line 702
    :pswitch_f
    move-object v15, v5

    .line 703
    move/from16 v19, v10

    .line 704
    .line 705
    move-object v5, v11

    .line 706
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 707
    .line 708
    .line 709
    move-result-wide v10

    .line 710
    const/4 v12, 0x0

    .line 711
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 712
    .line 713
    .line 714
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->p()J

    .line 715
    .line 716
    .line 717
    move-result-wide v17

    .line 718
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 719
    .line 720
    .line 721
    move-result-object v5

    .line 722
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 726
    .line 727
    .line 728
    goto/16 :goto_f

    .line 729
    .line 730
    :pswitch_10
    move-object v15, v5

    .line 731
    move/from16 v19, v10

    .line 732
    .line 733
    move-object v5, v11

    .line 734
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 735
    .line 736
    .line 737
    move-result-wide v10

    .line 738
    const/4 v12, 0x5

    .line 739
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 740
    .line 741
    .line 742
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->n()F

    .line 743
    .line 744
    .line 745
    move-result v5

    .line 746
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 747
    .line 748
    .line 749
    move-result-object v5

    .line 750
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 754
    .line 755
    .line 756
    goto/16 :goto_f

    .line 757
    .line 758
    :pswitch_11
    move-object v15, v5

    .line 759
    move/from16 v19, v10

    .line 760
    .line 761
    move-object v5, v11

    .line 762
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 763
    .line 764
    .line 765
    move-result-wide v10

    .line 766
    const/4 v12, 0x1

    .line 767
    invoke-virtual {v4, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->j()D

    .line 771
    .line 772
    .line 773
    move-result-wide v17

    .line 774
    invoke-static/range {v17 .. v18}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 775
    .line 776
    .line 777
    move-result-object v5

    .line 778
    invoke-static {v10, v11, v3, v5}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 779
    .line 780
    .line 781
    invoke-virtual {v1, v2, v7, v3}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 782
    .line 783
    .line 784
    goto/16 :goto_f

    .line 785
    .line 786
    :pswitch_12
    move-object v15, v5

    .line 787
    move/from16 v19, v10

    .line 788
    .line 789
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/V;->o(I)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v2

    .line 793
    invoke-virtual {v1, v3, v7, v2, v4}, Landroidx/glance/appwidget/protobuf/V;->w(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/k;)V

    .line 794
    .line 795
    .line 796
    throw v16
    :try_end_9
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 797
    :pswitch_13
    move-object v15, v5

    .line 798
    move/from16 v19, v10

    .line 799
    .line 800
    :try_start_a
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 801
    .line 802
    .line 803
    move-result-wide v3

    .line 804
    invoke-virtual {v1, v7}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 805
    .line 806
    .line 807
    move-result-object v6
    :try_end_a
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 808
    move-object/from16 v2, p3

    .line 809
    .line 810
    move-object/from16 v5, p4

    .line 811
    .line 812
    move-object/from16 v7, p5

    .line 813
    .line 814
    :try_start_b
    invoke-virtual/range {v1 .. v7}, Landroidx/glance/appwidget/protobuf/V;->J(Ljava/lang/Object;JLandroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V
    :try_end_b
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_b .. :try_end_b} :catch_5
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 815
    .line 816
    .line 817
    move-object v10, v1

    .line 818
    move-object v3, v2

    .line 819
    move-object v11, v5

    .line 820
    :goto_14
    move-object/from16 v14, p5

    .line 821
    .line 822
    move-object v2, v3

    .line 823
    goto/16 :goto_1d

    .line 824
    .line 825
    :catchall_5
    move-exception v0

    .line 826
    move-object v10, v1

    .line 827
    move-object v3, v2

    .line 828
    goto/16 :goto_10

    .line 829
    .line 830
    :catch_5
    move-object/from16 v14, p5

    .line 831
    .line 832
    move-object v10, v1

    .line 833
    move-object v11, v5

    .line 834
    goto/16 :goto_12

    .line 835
    .line 836
    :catchall_6
    move-exception v0

    .line 837
    move-object/from16 v3, p3

    .line 838
    .line 839
    move-object v10, v1

    .line 840
    goto/16 :goto_10

    .line 841
    .line 842
    :catch_6
    move-object/from16 v2, p3

    .line 843
    .line 844
    move-object/from16 v11, p4

    .line 845
    .line 846
    move-object/from16 v14, p5

    .line 847
    .line 848
    move-object v10, v1

    .line 849
    goto/16 :goto_12

    .line 850
    .line 851
    :pswitch_14
    move-object v11, v4

    .line 852
    move-object v15, v5

    .line 853
    move/from16 v19, v10

    .line 854
    .line 855
    move-object v10, v1

    .line 856
    :try_start_c
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 857
    .line 858
    .line 859
    move-result-wide v1

    .line 860
    invoke-interface {v12, v1, v2, v3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 861
    .line 862
    .line 863
    move-result-object v1

    .line 864
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->q(Ljava/util/List;)V

    .line 865
    .line 866
    .line 867
    goto :goto_14

    .line 868
    :catch_7
    move-object/from16 v14, p5

    .line 869
    .line 870
    move-object v2, v3

    .line 871
    goto/16 :goto_12

    .line 872
    .line 873
    :pswitch_15
    move-object v11, v4

    .line 874
    move-object v15, v5

    .line 875
    move/from16 v19, v10

    .line 876
    .line 877
    move-object v10, v1

    .line 878
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 879
    .line 880
    .line 881
    move-result-wide v1

    .line 882
    invoke-interface {v12, v1, v2, v3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 883
    .line 884
    .line 885
    move-result-object v1

    .line 886
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->p(Ljava/util/List;)V

    .line 887
    .line 888
    .line 889
    goto :goto_14

    .line 890
    :pswitch_16
    move-object v11, v4

    .line 891
    move-object v15, v5

    .line 892
    move/from16 v19, v10

    .line 893
    .line 894
    move-object v10, v1

    .line 895
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 896
    .line 897
    .line 898
    move-result-wide v1

    .line 899
    invoke-interface {v12, v1, v2, v3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 900
    .line 901
    .line 902
    move-result-object v1

    .line 903
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->o(Ljava/util/List;)V

    .line 904
    .line 905
    .line 906
    goto :goto_14

    .line 907
    :pswitch_17
    move-object v11, v4

    .line 908
    move-object v15, v5

    .line 909
    move/from16 v19, v10

    .line 910
    .line 911
    move-object v10, v1

    .line 912
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 913
    .line 914
    .line 915
    move-result-wide v1

    .line 916
    invoke-interface {v12, v1, v2, v3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->n(Ljava/util/List;)V
    :try_end_c
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_c .. :try_end_c} :catch_7
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 921
    .line 922
    .line 923
    goto :goto_14

    .line 924
    :pswitch_18
    move-object v11, v4

    .line 925
    move-object v15, v5

    .line 926
    move/from16 v19, v10

    .line 927
    .line 928
    move-object v10, v1

    .line 929
    :try_start_d
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 930
    .line 931
    .line 932
    move-result-wide v4

    .line 933
    invoke-interface {v12, v4, v5, v3}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 934
    .line 935
    .line 936
    move-result-object v1

    .line 937
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->h(Ljava/util/List;)V

    .line 938
    .line 939
    .line 940
    invoke-virtual {v10, v7}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    .line 941
    .line 942
    .line 943
    move-result-object v4
    :try_end_d
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_d .. :try_end_d} :catch_9
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 944
    move-object v5, v3

    .line 945
    move-object v3, v1

    .line 946
    move-object v1, v5

    .line 947
    move-object v5, v13

    .line 948
    move-object v6, v15

    .line 949
    :try_start_e
    invoke-static/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/h0;->j(Ljava/lang/Object;ILjava/util/List;Landroidx/glance/appwidget/protobuf/z$c;Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;)Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v5
    :try_end_e
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_e .. :try_end_e} :catch_8
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 953
    move-object v2, v1

    .line 954
    move-object/from16 v15, p1

    .line 955
    .line 956
    :goto_15
    move-object/from16 v14, p5

    .line 957
    .line 958
    goto/16 :goto_23

    .line 959
    .line 960
    :catchall_7
    move-exception v0

    .line 961
    move-object v2, v1

    .line 962
    :goto_16
    move-object/from16 v15, p1

    .line 963
    .line 964
    :goto_17
    move-object v4, v5

    .line 965
    goto/16 :goto_24

    .line 966
    .line 967
    :catch_8
    move-object/from16 v15, p1

    .line 968
    .line 969
    :goto_18
    move-object/from16 v14, p5

    .line 970
    .line 971
    move-object v2, v1

    .line 972
    goto/16 :goto_1f

    .line 973
    .line 974
    :catchall_8
    move-exception v0

    .line 975
    move-object v2, v3

    .line 976
    move-object v5, v13

    .line 977
    goto :goto_16

    .line 978
    :catch_9
    move-object v5, v13

    .line 979
    move-object/from16 v15, p1

    .line 980
    .line 981
    move-object/from16 v14, p5

    .line 982
    .line 983
    move-object v2, v3

    .line 984
    goto/16 :goto_1f

    .line 985
    .line 986
    :pswitch_19
    move-object v2, v3

    .line 987
    move-object v11, v4

    .line 988
    move/from16 v19, v10

    .line 989
    .line 990
    move-object v5, v13

    .line 991
    move-object v10, v1

    .line 992
    :try_start_f
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 993
    .line 994
    .line 995
    move-result-wide v3

    .line 996
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 997
    .line 998
    .line 999
    move-result-object v1

    .line 1000
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->s(Ljava/util/List;)V

    .line 1001
    .line 1002
    .line 1003
    :goto_19
    move-object/from16 v15, p1

    .line 1004
    .line 1005
    move-object/from16 v14, p5

    .line 1006
    .line 1007
    move-object v13, v5

    .line 1008
    goto/16 :goto_1d

    .line 1009
    .line 1010
    :catch_a
    move-object/from16 v15, p1

    .line 1011
    .line 1012
    :goto_1a
    move-object/from16 v14, p5

    .line 1013
    .line 1014
    goto/16 :goto_1f

    .line 1015
    .line 1016
    :catchall_9
    move-exception v0

    .line 1017
    goto :goto_16

    .line 1018
    :pswitch_1a
    move-object v2, v3

    .line 1019
    move-object v11, v4

    .line 1020
    move/from16 v19, v10

    .line 1021
    .line 1022
    move-object v5, v13

    .line 1023
    move-object v10, v1

    .line 1024
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1025
    .line 1026
    .line 1027
    move-result-wide v3

    .line 1028
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v1

    .line 1032
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->d(Ljava/util/List;)V

    .line 1033
    .line 1034
    .line 1035
    goto :goto_19

    .line 1036
    :pswitch_1b
    move-object v2, v3

    .line 1037
    move-object v11, v4

    .line 1038
    move/from16 v19, v10

    .line 1039
    .line 1040
    move-object v5, v13

    .line 1041
    move-object v10, v1

    .line 1042
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1043
    .line 1044
    .line 1045
    move-result-wide v3

    .line 1046
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v1

    .line 1050
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->i(Ljava/util/List;)V

    .line 1051
    .line 1052
    .line 1053
    goto :goto_19

    .line 1054
    :pswitch_1c
    move-object v2, v3

    .line 1055
    move-object v11, v4

    .line 1056
    move/from16 v19, v10

    .line 1057
    .line 1058
    move-object v5, v13

    .line 1059
    move-object v10, v1

    .line 1060
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1061
    .line 1062
    .line 1063
    move-result-wide v3

    .line 1064
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v1

    .line 1068
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->j(Ljava/util/List;)V

    .line 1069
    .line 1070
    .line 1071
    goto :goto_19

    .line 1072
    :pswitch_1d
    move-object v2, v3

    .line 1073
    move-object v11, v4

    .line 1074
    move/from16 v19, v10

    .line 1075
    .line 1076
    move-object v5, v13

    .line 1077
    move-object v10, v1

    .line 1078
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1079
    .line 1080
    .line 1081
    move-result-wide v3

    .line 1082
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v1

    .line 1086
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->l(Ljava/util/List;)V

    .line 1087
    .line 1088
    .line 1089
    goto :goto_19

    .line 1090
    :pswitch_1e
    move-object v2, v3

    .line 1091
    move-object v11, v4

    .line 1092
    move/from16 v19, v10

    .line 1093
    .line 1094
    move-object v5, v13

    .line 1095
    move-object v10, v1

    .line 1096
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1097
    .line 1098
    .line 1099
    move-result-wide v3

    .line 1100
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v1

    .line 1104
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->t(Ljava/util/List;)V

    .line 1105
    .line 1106
    .line 1107
    goto :goto_19

    .line 1108
    :pswitch_1f
    move-object v2, v3

    .line 1109
    move-object v11, v4

    .line 1110
    move/from16 v19, v10

    .line 1111
    .line 1112
    move-object v5, v13

    .line 1113
    move-object v10, v1

    .line 1114
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1115
    .line 1116
    .line 1117
    move-result-wide v3

    .line 1118
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v1

    .line 1122
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->m(Ljava/util/List;)V

    .line 1123
    .line 1124
    .line 1125
    goto :goto_19

    .line 1126
    :pswitch_20
    move-object v2, v3

    .line 1127
    move-object v11, v4

    .line 1128
    move/from16 v19, v10

    .line 1129
    .line 1130
    move-object v5, v13

    .line 1131
    move-object v10, v1

    .line 1132
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1133
    .line 1134
    .line 1135
    move-result-wide v3

    .line 1136
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v1

    .line 1140
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->k(Ljava/util/List;)V

    .line 1141
    .line 1142
    .line 1143
    goto/16 :goto_19

    .line 1144
    .line 1145
    :pswitch_21
    move-object v2, v3

    .line 1146
    move-object v11, v4

    .line 1147
    move/from16 v19, v10

    .line 1148
    .line 1149
    move-object v5, v13

    .line 1150
    move-object v10, v1

    .line 1151
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1152
    .line 1153
    .line 1154
    move-result-wide v3

    .line 1155
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v1

    .line 1159
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->g(Ljava/util/List;)V

    .line 1160
    .line 1161
    .line 1162
    goto/16 :goto_19

    .line 1163
    .line 1164
    :pswitch_22
    move-object v2, v3

    .line 1165
    move-object v11, v4

    .line 1166
    move/from16 v19, v10

    .line 1167
    .line 1168
    move-object v5, v13

    .line 1169
    move-object v10, v1

    .line 1170
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1171
    .line 1172
    .line 1173
    move-result-wide v3

    .line 1174
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v1

    .line 1178
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->q(Ljava/util/List;)V

    .line 1179
    .line 1180
    .line 1181
    goto/16 :goto_19

    .line 1182
    .line 1183
    :pswitch_23
    move-object v2, v3

    .line 1184
    move-object v11, v4

    .line 1185
    move/from16 v19, v10

    .line 1186
    .line 1187
    move-object v5, v13

    .line 1188
    move-object v10, v1

    .line 1189
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1190
    .line 1191
    .line 1192
    move-result-wide v3

    .line 1193
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v1

    .line 1197
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->p(Ljava/util/List;)V

    .line 1198
    .line 1199
    .line 1200
    goto/16 :goto_19

    .line 1201
    .line 1202
    :pswitch_24
    move-object v2, v3

    .line 1203
    move-object v11, v4

    .line 1204
    move/from16 v19, v10

    .line 1205
    .line 1206
    move-object v5, v13

    .line 1207
    move-object v10, v1

    .line 1208
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1209
    .line 1210
    .line 1211
    move-result-wide v3

    .line 1212
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v1

    .line 1216
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->o(Ljava/util/List;)V

    .line 1217
    .line 1218
    .line 1219
    goto/16 :goto_19

    .line 1220
    .line 1221
    :pswitch_25
    move-object v2, v3

    .line 1222
    move-object v11, v4

    .line 1223
    move/from16 v19, v10

    .line 1224
    .line 1225
    move-object v5, v13

    .line 1226
    move-object v10, v1

    .line 1227
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1228
    .line 1229
    .line 1230
    move-result-wide v3

    .line 1231
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v1

    .line 1235
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->n(Ljava/util/List;)V
    :try_end_f
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_f .. :try_end_f} :catch_a
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 1236
    .line 1237
    .line 1238
    goto/16 :goto_19

    .line 1239
    .line 1240
    :pswitch_26
    move-object v11, v4

    .line 1241
    move/from16 v19, v10

    .line 1242
    .line 1243
    move-object v5, v13

    .line 1244
    move-object v10, v1

    .line 1245
    move v1, v2

    .line 1246
    move-object v2, v3

    .line 1247
    :try_start_10
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1248
    .line 1249
    .line 1250
    move-result-wide v3

    .line 1251
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v3

    .line 1255
    invoke-virtual {v11, v3}, Landroidx/glance/appwidget/protobuf/k;->h(Ljava/util/List;)V

    .line 1256
    .line 1257
    .line 1258
    invoke-virtual {v10, v7}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v4
    :try_end_10
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_10 .. :try_end_10} :catch_c
    .catchall {:try_start_10 .. :try_end_10} :catchall_b

    .line 1262
    move-object v6, v2

    .line 1263
    move v2, v1

    .line 1264
    move-object v1, v6

    .line 1265
    move-object/from16 v6, p1

    .line 1266
    .line 1267
    :try_start_11
    invoke-static/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/h0;->j(Ljava/lang/Object;ILjava/util/List;Landroidx/glance/appwidget/protobuf/z$c;Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;)Ljava/lang/Object;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v5
    :try_end_11
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_11 .. :try_end_11} :catch_b
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 1271
    move-object v2, v1

    .line 1272
    move-object v15, v6

    .line 1273
    goto/16 :goto_15

    .line 1274
    .line 1275
    :catchall_a
    move-exception v0

    .line 1276
    move-object v2, v1

    .line 1277
    move-object v13, v5

    .line 1278
    move-object v15, v6

    .line 1279
    goto/16 :goto_7

    .line 1280
    .line 1281
    :catch_b
    move-object v13, v5

    .line 1282
    move-object v15, v6

    .line 1283
    goto/16 :goto_18

    .line 1284
    .line 1285
    :catchall_b
    move-exception v0

    .line 1286
    move-object/from16 v15, p1

    .line 1287
    .line 1288
    move-object v13, v5

    .line 1289
    goto/16 :goto_7

    .line 1290
    .line 1291
    :catch_c
    move-object/from16 v15, p1

    .line 1292
    .line 1293
    move-object v13, v5

    .line 1294
    goto/16 :goto_1a

    .line 1295
    .line 1296
    :pswitch_27
    move-object v2, v3

    .line 1297
    move-object v11, v4

    .line 1298
    move-object v15, v5

    .line 1299
    move/from16 v19, v10

    .line 1300
    .line 1301
    move-object v10, v1

    .line 1302
    :try_start_12
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1303
    .line 1304
    .line 1305
    move-result-wide v3

    .line 1306
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v1

    .line 1310
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->s(Ljava/util/List;)V

    .line 1311
    .line 1312
    .line 1313
    :goto_1b
    move-object/from16 v14, p5

    .line 1314
    .line 1315
    goto/16 :goto_1d

    .line 1316
    .line 1317
    :catch_d
    move-object/from16 v14, p5

    .line 1318
    .line 1319
    goto/16 :goto_12

    .line 1320
    .line 1321
    :catchall_c
    move-exception v0

    .line 1322
    goto/16 :goto_7

    .line 1323
    .line 1324
    :pswitch_28
    move-object v2, v3

    .line 1325
    move-object v11, v4

    .line 1326
    move-object v15, v5

    .line 1327
    move/from16 v19, v10

    .line 1328
    .line 1329
    move-object v10, v1

    .line 1330
    invoke-static {v14}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1331
    .line 1332
    .line 1333
    move-result-wide v3

    .line 1334
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v1

    .line 1338
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->f(Ljava/util/List;)V

    .line 1339
    .line 1340
    .line 1341
    goto :goto_1b

    .line 1342
    :pswitch_29
    move-object v2, v3

    .line 1343
    move-object v11, v4

    .line 1344
    move-object v15, v5

    .line 1345
    move/from16 v19, v10

    .line 1346
    .line 1347
    move-object v10, v1

    .line 1348
    invoke-virtual {v10, v7}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v5
    :try_end_12
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_12 .. :try_end_12} :catch_d
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    .line 1352
    move-object/from16 v6, p5

    .line 1353
    .line 1354
    move v3, v14

    .line 1355
    :try_start_13
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/V;->K(Ljava/lang/Object;ILandroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V
    :try_end_13
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_13 .. :try_end_13} :catch_e
    .catchall {:try_start_13 .. :try_end_13} :catchall_d

    .line 1356
    .line 1357
    .line 1358
    move-object v10, v1

    .line 1359
    move-object v11, v4

    .line 1360
    move-object v14, v6

    .line 1361
    goto/16 :goto_1d

    .line 1362
    .line 1363
    :catchall_d
    move-exception v0

    .line 1364
    goto/16 :goto_1e

    .line 1365
    .line 1366
    :catch_e
    move-object v10, v1

    .line 1367
    goto/16 :goto_11

    .line 1368
    .line 1369
    :pswitch_2a
    move-object v2, v3

    .line 1370
    move-object v11, v4

    .line 1371
    move-object v15, v5

    .line 1372
    move/from16 v19, v10

    .line 1373
    .line 1374
    move v3, v14

    .line 1375
    move-object v10, v1

    .line 1376
    move-object v14, v6

    .line 1377
    :try_start_14
    invoke-virtual {v10, v3, v11, v2}, Landroidx/glance/appwidget/protobuf/V;->M(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)V

    .line 1378
    .line 1379
    .line 1380
    goto/16 :goto_1d

    .line 1381
    .line 1382
    :pswitch_2b
    move-object v2, v3

    .line 1383
    move-object v11, v4

    .line 1384
    move-object v15, v5

    .line 1385
    move/from16 v19, v10

    .line 1386
    .line 1387
    move v3, v14

    .line 1388
    move-object v10, v1

    .line 1389
    move-object v14, v6

    .line 1390
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1391
    .line 1392
    .line 1393
    move-result-wide v3

    .line 1394
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1395
    .line 1396
    .line 1397
    move-result-object v1

    .line 1398
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->d(Ljava/util/List;)V

    .line 1399
    .line 1400
    .line 1401
    goto/16 :goto_1d

    .line 1402
    .line 1403
    :pswitch_2c
    move-object v2, v3

    .line 1404
    move-object v11, v4

    .line 1405
    move-object v15, v5

    .line 1406
    move/from16 v19, v10

    .line 1407
    .line 1408
    move v3, v14

    .line 1409
    move-object v10, v1

    .line 1410
    move-object v14, v6

    .line 1411
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1412
    .line 1413
    .line 1414
    move-result-wide v3

    .line 1415
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v1

    .line 1419
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->i(Ljava/util/List;)V

    .line 1420
    .line 1421
    .line 1422
    goto/16 :goto_1d

    .line 1423
    .line 1424
    :pswitch_2d
    move-object v2, v3

    .line 1425
    move-object v11, v4

    .line 1426
    move-object v15, v5

    .line 1427
    move/from16 v19, v10

    .line 1428
    .line 1429
    move v3, v14

    .line 1430
    move-object v10, v1

    .line 1431
    move-object v14, v6

    .line 1432
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1433
    .line 1434
    .line 1435
    move-result-wide v3

    .line 1436
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v1

    .line 1440
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->j(Ljava/util/List;)V

    .line 1441
    .line 1442
    .line 1443
    goto/16 :goto_1d

    .line 1444
    .line 1445
    :pswitch_2e
    move-object v2, v3

    .line 1446
    move-object v11, v4

    .line 1447
    move-object v15, v5

    .line 1448
    move/from16 v19, v10

    .line 1449
    .line 1450
    move v3, v14

    .line 1451
    move-object v10, v1

    .line 1452
    move-object v14, v6

    .line 1453
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1454
    .line 1455
    .line 1456
    move-result-wide v3

    .line 1457
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1458
    .line 1459
    .line 1460
    move-result-object v1

    .line 1461
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->l(Ljava/util/List;)V

    .line 1462
    .line 1463
    .line 1464
    goto/16 :goto_1d

    .line 1465
    .line 1466
    :pswitch_2f
    move-object v2, v3

    .line 1467
    move-object v11, v4

    .line 1468
    move-object v15, v5

    .line 1469
    move/from16 v19, v10

    .line 1470
    .line 1471
    move v3, v14

    .line 1472
    move-object v10, v1

    .line 1473
    move-object v14, v6

    .line 1474
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1475
    .line 1476
    .line 1477
    move-result-wide v3

    .line 1478
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1479
    .line 1480
    .line 1481
    move-result-object v1

    .line 1482
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->t(Ljava/util/List;)V

    .line 1483
    .line 1484
    .line 1485
    goto/16 :goto_1d

    .line 1486
    .line 1487
    :pswitch_30
    move-object v2, v3

    .line 1488
    move-object v11, v4

    .line 1489
    move-object v15, v5

    .line 1490
    move/from16 v19, v10

    .line 1491
    .line 1492
    move v3, v14

    .line 1493
    move-object v10, v1

    .line 1494
    move-object v14, v6

    .line 1495
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1496
    .line 1497
    .line 1498
    move-result-wide v3

    .line 1499
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v1

    .line 1503
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->m(Ljava/util/List;)V

    .line 1504
    .line 1505
    .line 1506
    goto/16 :goto_1d

    .line 1507
    .line 1508
    :pswitch_31
    move-object v2, v3

    .line 1509
    move-object v11, v4

    .line 1510
    move-object v15, v5

    .line 1511
    move/from16 v19, v10

    .line 1512
    .line 1513
    move v3, v14

    .line 1514
    move-object v10, v1

    .line 1515
    move-object v14, v6

    .line 1516
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1517
    .line 1518
    .line 1519
    move-result-wide v3

    .line 1520
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1521
    .line 1522
    .line 1523
    move-result-object v1

    .line 1524
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->k(Ljava/util/List;)V

    .line 1525
    .line 1526
    .line 1527
    goto/16 :goto_1d

    .line 1528
    .line 1529
    :pswitch_32
    move-object v2, v3

    .line 1530
    move-object v11, v4

    .line 1531
    move-object v15, v5

    .line 1532
    move/from16 v19, v10

    .line 1533
    .line 1534
    move v3, v14

    .line 1535
    move-object v10, v1

    .line 1536
    move-object v14, v6

    .line 1537
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1538
    .line 1539
    .line 1540
    move-result-wide v3

    .line 1541
    invoke-interface {v12, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/F;->a(JLjava/lang/Object;)Landroidx/glance/appwidget/protobuf/z$e;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v1

    .line 1545
    invoke-virtual {v11, v1}, Landroidx/glance/appwidget/protobuf/k;->g(Ljava/util/List;)V

    .line 1546
    .line 1547
    .line 1548
    goto/16 :goto_1d

    .line 1549
    .line 1550
    :pswitch_33
    move-object v2, v3

    .line 1551
    move-object v11, v4

    .line 1552
    move-object v15, v5

    .line 1553
    move-object v14, v6

    .line 1554
    move/from16 v19, v10

    .line 1555
    .line 1556
    move-object v10, v1

    .line 1557
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->z(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1558
    .line 1559
    .line 1560
    move-result-object v1

    .line 1561
    check-cast v1, Landroidx/glance/appwidget/protobuf/S;

    .line 1562
    .line 1563
    invoke-virtual {v10, v7}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v3

    .line 1567
    const/4 v12, 0x3

    .line 1568
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1569
    .line 1570
    .line 1571
    invoke-virtual {v11, v1, v3, v14}, Landroidx/glance/appwidget/protobuf/k;->b(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V

    .line 1572
    .line 1573
    .line 1574
    invoke-virtual {v10, v2, v7, v1}, Landroidx/glance/appwidget/protobuf/V;->R(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1575
    .line 1576
    .line 1577
    goto/16 :goto_1d

    .line 1578
    .line 1579
    :pswitch_34
    move-object v2, v3

    .line 1580
    move-object v15, v5

    .line 1581
    move/from16 v19, v10

    .line 1582
    .line 1583
    move-object v5, v11

    .line 1584
    move v3, v14

    .line 1585
    move-object v10, v1

    .line 1586
    move-object v11, v4

    .line 1587
    move-object v14, v6

    .line 1588
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1589
    .line 1590
    .line 1591
    move-result-wide v3

    .line 1592
    const/4 v12, 0x0

    .line 1593
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1594
    .line 1595
    .line 1596
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->t()J

    .line 1597
    .line 1598
    .line 1599
    move-result-wide v5

    .line 1600
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 1601
    .line 1602
    .line 1603
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1604
    .line 1605
    .line 1606
    goto/16 :goto_1d

    .line 1607
    .line 1608
    :pswitch_35
    move-object v2, v3

    .line 1609
    move-object v15, v5

    .line 1610
    move/from16 v19, v10

    .line 1611
    .line 1612
    move-object v5, v11

    .line 1613
    move v3, v14

    .line 1614
    move-object v10, v1

    .line 1615
    move-object v11, v4

    .line 1616
    move-object v14, v6

    .line 1617
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1618
    .line 1619
    .line 1620
    move-result-wide v3

    .line 1621
    const/4 v12, 0x0

    .line 1622
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1623
    .line 1624
    .line 1625
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->s()I

    .line 1626
    .line 1627
    .line 1628
    move-result v1

    .line 1629
    invoke-static {v1, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 1630
    .line 1631
    .line 1632
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1633
    .line 1634
    .line 1635
    goto/16 :goto_1d

    .line 1636
    .line 1637
    :pswitch_36
    move-object v2, v3

    .line 1638
    move-object v15, v5

    .line 1639
    move/from16 v19, v10

    .line 1640
    .line 1641
    move-object v5, v11

    .line 1642
    move v3, v14

    .line 1643
    move-object v10, v1

    .line 1644
    move-object v11, v4

    .line 1645
    move-object v14, v6

    .line 1646
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1647
    .line 1648
    .line 1649
    move-result-wide v3

    .line 1650
    const/4 v12, 0x1

    .line 1651
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1652
    .line 1653
    .line 1654
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->r()J

    .line 1655
    .line 1656
    .line 1657
    move-result-wide v5

    .line 1658
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 1659
    .line 1660
    .line 1661
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1662
    .line 1663
    .line 1664
    goto/16 :goto_1d

    .line 1665
    .line 1666
    :pswitch_37
    move-object v2, v3

    .line 1667
    move-object v15, v5

    .line 1668
    move/from16 v19, v10

    .line 1669
    .line 1670
    move-object v5, v11

    .line 1671
    move v3, v14

    .line 1672
    move-object v10, v1

    .line 1673
    move-object v11, v4

    .line 1674
    move-object v14, v6

    .line 1675
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1676
    .line 1677
    .line 1678
    move-result-wide v3

    .line 1679
    const/4 v12, 0x5

    .line 1680
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1681
    .line 1682
    .line 1683
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->q()I

    .line 1684
    .line 1685
    .line 1686
    move-result v1

    .line 1687
    invoke-static {v1, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 1688
    .line 1689
    .line 1690
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1691
    .line 1692
    .line 1693
    goto/16 :goto_1d

    .line 1694
    .line 1695
    :pswitch_38
    move-object v15, v5

    .line 1696
    move/from16 v19, v10

    .line 1697
    .line 1698
    move-object v5, v11

    .line 1699
    const/4 v12, 0x0

    .line 1700
    move-object v10, v1

    .line 1701
    move v1, v2

    .line 1702
    move-object v2, v3

    .line 1703
    move-object v11, v4

    .line 1704
    move v3, v14

    .line 1705
    move-object v14, v6

    .line 1706
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1707
    .line 1708
    .line 1709
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->k()I

    .line 1710
    .line 1711
    .line 1712
    move-result v4

    .line 1713
    invoke-virtual {v10, v7}, Landroidx/glance/appwidget/protobuf/V;->n(I)Landroidx/glance/appwidget/protobuf/z$c;

    .line 1714
    .line 1715
    .line 1716
    move-result-object v5

    .line 1717
    if-eqz v5, :cond_f

    .line 1718
    .line 1719
    invoke-interface {v5}, Landroidx/glance/appwidget/protobuf/z$c;->a()Z

    .line 1720
    .line 1721
    .line 1722
    move-result v5

    .line 1723
    if-eqz v5, :cond_e

    .line 1724
    .line 1725
    goto :goto_1c

    .line 1726
    :cond_e
    invoke-static {v2, v1, v4, v13, v15}, Landroidx/glance/appwidget/protobuf/h0;->m(Ljava/lang/Object;IILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;)Ljava/lang/Object;

    .line 1727
    .line 1728
    .line 1729
    move-result-object v5

    .line 1730
    goto/16 :goto_23

    .line 1731
    .line 1732
    :cond_f
    :goto_1c
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1733
    .line 1734
    .line 1735
    move-result-wide v5

    .line 1736
    invoke-static {v4, v5, v6, v2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 1737
    .line 1738
    .line 1739
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1740
    .line 1741
    .line 1742
    goto/16 :goto_1d

    .line 1743
    .line 1744
    :pswitch_39
    move-object v2, v3

    .line 1745
    move-object v15, v5

    .line 1746
    move/from16 v19, v10

    .line 1747
    .line 1748
    move-object v5, v11

    .line 1749
    move v3, v14

    .line 1750
    move-object v10, v1

    .line 1751
    move-object v11, v4

    .line 1752
    move-object v14, v6

    .line 1753
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1754
    .line 1755
    .line 1756
    move-result-wide v3

    .line 1757
    const/4 v12, 0x0

    .line 1758
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1759
    .line 1760
    .line 1761
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->x()I

    .line 1762
    .line 1763
    .line 1764
    move-result v1

    .line 1765
    invoke-static {v1, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 1766
    .line 1767
    .line 1768
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1769
    .line 1770
    .line 1771
    goto/16 :goto_1d

    .line 1772
    .line 1773
    :pswitch_3a
    move-object v2, v3

    .line 1774
    move-object v11, v4

    .line 1775
    move-object v15, v5

    .line 1776
    move/from16 v19, v10

    .line 1777
    .line 1778
    move v3, v14

    .line 1779
    move-object v10, v1

    .line 1780
    move-object v14, v6

    .line 1781
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1782
    .line 1783
    .line 1784
    move-result-wide v3

    .line 1785
    invoke-virtual {v11}, Landroidx/glance/appwidget/protobuf/k;->e()Landroidx/glance/appwidget/protobuf/i;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v1

    .line 1789
    invoke-static {v3, v4, v2, v1}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1790
    .line 1791
    .line 1792
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1793
    .line 1794
    .line 1795
    goto/16 :goto_1d

    .line 1796
    .line 1797
    :pswitch_3b
    move-object v2, v3

    .line 1798
    move-object v11, v4

    .line 1799
    move-object v15, v5

    .line 1800
    move-object v14, v6

    .line 1801
    move/from16 v19, v10

    .line 1802
    .line 1803
    move-object v10, v1

    .line 1804
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->z(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1805
    .line 1806
    .line 1807
    move-result-object v1

    .line 1808
    check-cast v1, Landroidx/glance/appwidget/protobuf/S;

    .line 1809
    .line 1810
    invoke-virtual {v10, v7}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 1811
    .line 1812
    .line 1813
    move-result-object v3

    .line 1814
    const/4 v4, 0x2

    .line 1815
    invoke-virtual {v11, v4}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1816
    .line 1817
    .line 1818
    invoke-virtual {v11, v1, v3, v14}, Landroidx/glance/appwidget/protobuf/k;->c(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/g0;Landroidx/glance/appwidget/protobuf/p;)V

    .line 1819
    .line 1820
    .line 1821
    invoke-virtual {v10, v2, v7, v1}, Landroidx/glance/appwidget/protobuf/V;->R(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1822
    .line 1823
    .line 1824
    goto/16 :goto_1d

    .line 1825
    .line 1826
    :pswitch_3c
    move-object v2, v3

    .line 1827
    move-object v11, v4

    .line 1828
    move-object v15, v5

    .line 1829
    move/from16 v19, v10

    .line 1830
    .line 1831
    move v3, v14

    .line 1832
    move-object v10, v1

    .line 1833
    move-object v14, v6

    .line 1834
    invoke-virtual {v10, v3, v11, v2}, Landroidx/glance/appwidget/protobuf/V;->L(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)V

    .line 1835
    .line 1836
    .line 1837
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1838
    .line 1839
    .line 1840
    goto/16 :goto_1d

    .line 1841
    .line 1842
    :pswitch_3d
    move-object v2, v3

    .line 1843
    move-object v15, v5

    .line 1844
    move/from16 v19, v10

    .line 1845
    .line 1846
    move-object v5, v11

    .line 1847
    move v3, v14

    .line 1848
    move-object v10, v1

    .line 1849
    move-object v11, v4

    .line 1850
    move-object v14, v6

    .line 1851
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1852
    .line 1853
    .line 1854
    move-result-wide v3

    .line 1855
    const/4 v12, 0x0

    .line 1856
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1857
    .line 1858
    .line 1859
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->h()Z

    .line 1860
    .line 1861
    .line 1862
    move-result v1

    .line 1863
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 1864
    .line 1865
    invoke-virtual {v5, v1, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/p0$e;->k(ZJLjava/lang/Object;)V

    .line 1866
    .line 1867
    .line 1868
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1869
    .line 1870
    .line 1871
    goto/16 :goto_1d

    .line 1872
    .line 1873
    :pswitch_3e
    move-object v2, v3

    .line 1874
    move-object v15, v5

    .line 1875
    move/from16 v19, v10

    .line 1876
    .line 1877
    move-object v5, v11

    .line 1878
    move v3, v14

    .line 1879
    move-object v10, v1

    .line 1880
    move-object v11, v4

    .line 1881
    move-object v14, v6

    .line 1882
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1883
    .line 1884
    .line 1885
    move-result-wide v3

    .line 1886
    const/4 v12, 0x5

    .line 1887
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1888
    .line 1889
    .line 1890
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->l()I

    .line 1891
    .line 1892
    .line 1893
    move-result v1

    .line 1894
    invoke-static {v1, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 1895
    .line 1896
    .line 1897
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1898
    .line 1899
    .line 1900
    goto/16 :goto_1d

    .line 1901
    .line 1902
    :pswitch_3f
    move-object v2, v3

    .line 1903
    move-object v15, v5

    .line 1904
    move/from16 v19, v10

    .line 1905
    .line 1906
    move-object v5, v11

    .line 1907
    move v3, v14

    .line 1908
    move-object v10, v1

    .line 1909
    move-object v11, v4

    .line 1910
    move-object v14, v6

    .line 1911
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1912
    .line 1913
    .line 1914
    move-result-wide v3

    .line 1915
    const/4 v12, 0x1

    .line 1916
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1917
    .line 1918
    .line 1919
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->m()J

    .line 1920
    .line 1921
    .line 1922
    move-result-wide v5

    .line 1923
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 1924
    .line 1925
    .line 1926
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1927
    .line 1928
    .line 1929
    goto/16 :goto_1d

    .line 1930
    .line 1931
    :pswitch_40
    move-object v2, v3

    .line 1932
    move-object v15, v5

    .line 1933
    move/from16 v19, v10

    .line 1934
    .line 1935
    move-object v5, v11

    .line 1936
    move v3, v14

    .line 1937
    move-object v10, v1

    .line 1938
    move-object v11, v4

    .line 1939
    move-object v14, v6

    .line 1940
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1941
    .line 1942
    .line 1943
    move-result-wide v3

    .line 1944
    const/4 v12, 0x0

    .line 1945
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1946
    .line 1947
    .line 1948
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->o()I

    .line 1949
    .line 1950
    .line 1951
    move-result v1

    .line 1952
    invoke-static {v1, v3, v4, v2}, Landroidx/glance/appwidget/protobuf/p0;->n(IJLjava/lang/Object;)V

    .line 1953
    .line 1954
    .line 1955
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1956
    .line 1957
    .line 1958
    goto/16 :goto_1d

    .line 1959
    .line 1960
    :pswitch_41
    move-object v2, v3

    .line 1961
    move-object v15, v5

    .line 1962
    move/from16 v19, v10

    .line 1963
    .line 1964
    move-object v5, v11

    .line 1965
    move v3, v14

    .line 1966
    move-object v10, v1

    .line 1967
    move-object v11, v4

    .line 1968
    move-object v14, v6

    .line 1969
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1970
    .line 1971
    .line 1972
    move-result-wide v3

    .line 1973
    const/4 v12, 0x0

    .line 1974
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 1975
    .line 1976
    .line 1977
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->y()J

    .line 1978
    .line 1979
    .line 1980
    move-result-wide v5

    .line 1981
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 1982
    .line 1983
    .line 1984
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 1985
    .line 1986
    .line 1987
    goto/16 :goto_1d

    .line 1988
    .line 1989
    :pswitch_42
    move-object v2, v3

    .line 1990
    move-object v15, v5

    .line 1991
    move/from16 v19, v10

    .line 1992
    .line 1993
    move-object v5, v11

    .line 1994
    move v3, v14

    .line 1995
    move-object v10, v1

    .line 1996
    move-object v11, v4

    .line 1997
    move-object v14, v6

    .line 1998
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 1999
    .line 2000
    .line 2001
    move-result-wide v3

    .line 2002
    const/4 v12, 0x0

    .line 2003
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 2004
    .line 2005
    .line 2006
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->p()J

    .line 2007
    .line 2008
    .line 2009
    move-result-wide v5

    .line 2010
    invoke-static {v2, v3, v4, v5, v6}, Landroidx/glance/appwidget/protobuf/p0;->o(Ljava/lang/Object;JJ)V

    .line 2011
    .line 2012
    .line 2013
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 2014
    .line 2015
    .line 2016
    goto :goto_1d

    .line 2017
    :pswitch_43
    move-object v2, v3

    .line 2018
    move-object v15, v5

    .line 2019
    move/from16 v19, v10

    .line 2020
    .line 2021
    move-object v5, v11

    .line 2022
    move v3, v14

    .line 2023
    move-object v10, v1

    .line 2024
    move-object v11, v4

    .line 2025
    move-object v14, v6

    .line 2026
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 2027
    .line 2028
    .line 2029
    move-result-wide v3

    .line 2030
    const/4 v12, 0x5

    .line 2031
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 2032
    .line 2033
    .line 2034
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->n()F

    .line 2035
    .line 2036
    .line 2037
    move-result v1

    .line 2038
    sget-object v5, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 2039
    .line 2040
    invoke-virtual {v5, v2, v3, v4, v1}, Landroidx/glance/appwidget/protobuf/p0$e;->n(Ljava/lang/Object;JF)V

    .line 2041
    .line 2042
    .line 2043
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 2044
    .line 2045
    .line 2046
    goto :goto_1d

    .line 2047
    :pswitch_44
    move-object v2, v3

    .line 2048
    move-object v15, v5

    .line 2049
    move/from16 v19, v10

    .line 2050
    .line 2051
    move-object v5, v11

    .line 2052
    move v3, v14

    .line 2053
    move-object v10, v1

    .line 2054
    move-object v11, v4

    .line 2055
    move-object v14, v6

    .line 2056
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->C(I)J

    .line 2057
    .line 2058
    .line 2059
    move-result-wide v3

    .line 2060
    const/4 v12, 0x1

    .line 2061
    invoke-virtual {v11, v12}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 2062
    .line 2063
    .line 2064
    invoke-virtual {v5}, Landroidx/glance/appwidget/protobuf/j;->j()D

    .line 2065
    .line 2066
    .line 2067
    move-result-wide v5

    .line 2068
    sget-object v1, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 2069
    .line 2070
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/p0$e;->m(Ljava/lang/Object;JD)V

    .line 2071
    .line 2072
    .line 2073
    invoke-virtual {v10, v7, v2}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V
    :try_end_14
    .catch Landroidx/glance/appwidget/protobuf/A$a; {:try_start_14 .. :try_end_14} :catch_4
    .catchall {:try_start_14 .. :try_end_14} :catchall_c

    .line 2074
    .line 2075
    .line 2076
    :goto_1d
    move-object v5, v13

    .line 2077
    goto :goto_23

    .line 2078
    :catchall_e
    move-exception v0

    .line 2079
    move-object v2, v3

    .line 2080
    move-object v15, v5

    .line 2081
    move/from16 v19, v10

    .line 2082
    .line 2083
    :goto_1e
    move-object v10, v1

    .line 2084
    goto/16 :goto_7

    .line 2085
    .line 2086
    :catch_f
    move-object v2, v3

    .line 2087
    move-object v15, v5

    .line 2088
    move-object v14, v6

    .line 2089
    move/from16 v19, v10

    .line 2090
    .line 2091
    move-object/from16 v16, v11

    .line 2092
    .line 2093
    move-object v10, v1

    .line 2094
    move-object v11, v4

    .line 2095
    goto/16 :goto_12

    .line 2096
    .line 2097
    :goto_1f
    :try_start_15
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2098
    .line 2099
    .line 2100
    if-nez v5, :cond_10

    .line 2101
    .line 2102
    invoke-virtual {v15, v2}, Landroidx/glance/appwidget/protobuf/m0;->f(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 2103
    .line 2104
    .line 2105
    move-result-object v5
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_f

    .line 2106
    :cond_10
    move-object v4, v5

    .line 2107
    const/4 v12, 0x0

    .line 2108
    goto :goto_20

    .line 2109
    :catchall_f
    move-exception v0

    .line 2110
    goto/16 :goto_17

    .line 2111
    .line 2112
    :goto_20
    :try_start_16
    invoke-virtual {v15, v12, v11, v4}, Landroidx/glance/appwidget/protobuf/m0;->l(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)Z

    .line 2113
    .line 2114
    .line 2115
    move-result v1
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_10

    .line 2116
    if-nez v1, :cond_13

    .line 2117
    .line 2118
    move/from16 v0, v19

    .line 2119
    .line 2120
    :goto_21
    if-ge v0, v9, :cond_11

    .line 2121
    .line 2122
    aget v3, v8, v0

    .line 2123
    .line 2124
    move-object/from16 v6, p3

    .line 2125
    .line 2126
    move-object v1, v10

    .line 2127
    move-object v5, v15

    .line 2128
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/V;->m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V

    .line 2129
    .line 2130
    .line 2131
    add-int/lit8 v0, v0, 0x1

    .line 2132
    .line 2133
    move-object/from16 v10, p0

    .line 2134
    .line 2135
    goto :goto_21

    .line 2136
    :cond_11
    if-eqz v4, :cond_12

    .line 2137
    .line 2138
    invoke-virtual {v15, v2, v4}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2139
    .line 2140
    .line 2141
    :cond_12
    :goto_22
    return-void

    .line 2142
    :cond_13
    move-object v5, v4

    .line 2143
    :goto_23
    move-object/from16 v1, p0

    .line 2144
    .line 2145
    move-object v4, v11

    .line 2146
    move-object v6, v14

    .line 2147
    move-object/from16 v11, v16

    .line 2148
    .line 2149
    move/from16 v10, v19

    .line 2150
    .line 2151
    goto/16 :goto_0

    .line 2152
    .line 2153
    :catchall_10
    move-exception v0

    .line 2154
    goto :goto_24

    .line 2155
    :catchall_11
    move-exception v0

    .line 2156
    goto/16 :goto_2

    .line 2157
    .line 2158
    :catchall_12
    move-exception v0

    .line 2159
    goto/16 :goto_2

    .line 2160
    .line 2161
    :goto_24
    move/from16 v10, v19

    .line 2162
    .line 2163
    :goto_25
    if-ge v10, v9, :cond_14

    .line 2164
    .line 2165
    aget v3, v8, v10

    .line 2166
    .line 2167
    move-object/from16 v6, p3

    .line 2168
    .line 2169
    move-object/from16 v1, p0

    .line 2170
    .line 2171
    move-object v5, v15

    .line 2172
    invoke-virtual/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/V;->m(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)V

    .line 2173
    .line 2174
    .line 2175
    add-int/lit8 v10, v10, 0x1

    .line 2176
    .line 2177
    goto :goto_25

    .line 2178
    :cond_14
    move-object v5, v15

    .line 2179
    if-eqz v4, :cond_15

    .line 2180
    .line 2181
    invoke-virtual {v5, v2, v4}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2182
    .line 2183
    .line 2184
    :cond_15
    throw v0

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

.method public final w(Ljava/lang/Object;ILjava/lang/Object;Landroidx/glance/appwidget/protobuf/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p2, v0

    .line 9
    int-to-long v0, p2

    .line 10
    sget-object p2, Landroidx/glance/appwidget/protobuf/p0;->c:Landroidx/glance/appwidget/protobuf/p0$e;

    .line 11
    .line 12
    invoke-virtual {p2, v0, v1, p1}, Landroidx/glance/appwidget/protobuf/p0$e;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->o:Landroidx/glance/appwidget/protobuf/M;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-interface {p0, p2}, Landroidx/glance/appwidget/protobuf/M;->g(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/M;->h()Landroidx/glance/appwidget/protobuf/L;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {p0, v2, p2}, Landroidx/glance/appwidget/protobuf/M;->a(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1, p1, v2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    move-object p2, v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/M;->h()Landroidx/glance/appwidget/protobuf/L;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {v0, v1, p1, p2}, Landroidx/glance/appwidget/protobuf/p0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    invoke-interface {p0, p2}, Landroidx/glance/appwidget/protobuf/M;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/L;

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, p3}, Landroidx/glance/appwidget/protobuf/M;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x2

    .line 52
    invoke-virtual {p4, p0}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p4, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j;->x()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/j;->g(I)I

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    throw p0
.end method

.method public final x(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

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
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    int-to-long v0, v0

    .line 17
    sget-object v2, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 18
    .line 19
    invoke-virtual {v2, p3, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v3}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, p1, v0, v1, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p3}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v3}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Landroidx/glance/appwidget/protobuf/V;->O(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v2, p1, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p3, p2, p0}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1, v0, v1, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p0, p2

    .line 80
    :cond_3
    invoke-interface {p3, p0, v3}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    const-string v1, "Source subfield "

    .line 89
    .line 90
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 94
    .line 95
    aget p0, p0, p2

    .line 96
    .line 97
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string p0, " is present but null: "

    .line 101
    .line 102
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method

.method public final y(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/V;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, v1, p2, p3}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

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
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    int-to-long v2, v2

    .line 21
    sget-object v4, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 22
    .line 23
    invoke-virtual {v4, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, v1, p2, p1}, Landroidx/glance/appwidget/protobuf/V;->u(IILjava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-static {v5}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p3, v0, v5}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-virtual {p0, v1, p2, p1}, Landroidx/glance/appwidget/protobuf/V;->P(IILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-nez p2, :cond_3

    .line 72
    .line 73
    invoke-interface {p3}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-interface {p3, p2, p0}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, p1, v2, v3, p2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object p0, p2

    .line 84
    :cond_3
    invoke-interface {p3, p0, v5}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 89
    .line 90
    new-instance p1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v1, "Source subfield "

    .line 93
    .line 94
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    aget p2, v0, p2

    .line 98
    .line 99
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string p2, " is present but null: "

    .line 103
    .line 104
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0
.end method

.method public final z(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/V;->p(I)Landroidx/glance/appwidget/protobuf/g0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/V;->U(I)I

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
    int-to-long v1, v1

    .line 14
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/V;->r(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    sget-object p0, Landroidx/glance/appwidget/protobuf/V;->q:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {p0, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/V;->t(Ljava/lang/Object;)Z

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
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/g0;->d()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p1, p0}, Landroidx/glance/appwidget/protobuf/g0;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p1
.end method
