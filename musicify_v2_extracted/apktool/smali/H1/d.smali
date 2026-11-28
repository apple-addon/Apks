.class public final LH1/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz1/w;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lz1/X;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c$d<",
            "+",
            "Lz1/c$a;",
            ">;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:LD1/f$a;

.field public final f:LO1/c;

.field public final g:LH1/g;

.field public final h:Ljava/lang/CharSequence;

.field public final i:LA1/q;

.field public j:LH1/o;

.field public final k:Z

.field public final l:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz1/X;Ljava/util/List;Ljava/util/List;LD1/f$a;LO1/c;)V
    .locals 50
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lz1/X;",
            "Ljava/util/List<",
            "+",
            "Lz1/c$d<",
            "+",
            "Lz1/c$a;",
            ">;>;",
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;",
            "LD1/f$a;",
            "LO1/c;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p6

    const/4 v4, 0x2

    const/4 v5, 0x1

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v6, p1

    .line 2
    iput-object v6, v0, LH1/d;->a:Ljava/lang/String;

    .line 3
    iput-object v1, v0, LH1/d;->b:Lz1/X;

    .line 4
    iput-object v2, v0, LH1/d;->c:Ljava/util/List;

    move-object/from16 v6, p4

    .line 5
    iput-object v6, v0, LH1/d;->d:Ljava/util/List;

    move-object/from16 v6, p5

    .line 6
    iput-object v6, v0, LH1/d;->e:LD1/f$a;

    .line 7
    iput-object v3, v0, LH1/d;->f:LO1/c;

    .line 8
    new-instance v6, LH1/g;

    invoke-interface {v3}, LO1/c;->getDensity()F

    move-result v7

    .line 9
    invoke-direct {v6, v5}, Landroid/text/TextPaint;-><init>(I)V

    .line 10
    iput v7, v6, Landroid/text/TextPaint;->density:F

    .line 11
    sget-object v7, LK1/i;->b:LK1/i;

    iput-object v7, v6, LH1/g;->b:LK1/i;

    const/4 v7, 0x3

    .line 12
    iput v7, v6, LH1/g;->c:I

    .line 13
    sget-object v8, LV0/e0;->d:LV0/e0;

    .line 14
    iput-object v8, v6, LH1/g;->d:LV0/e0;

    .line 15
    iput-object v6, v0, LH1/d;->g:LH1/g;

    .line 16
    invoke-static {v1}, LH1/e;->a(Lz1/X;)Z

    move-result v8

    const/4 v9, 0x0

    if-nez v8, :cond_0

    move v8, v9

    goto :goto_1

    .line 17
    :cond_0
    sget-object v8, LH1/k;->a:LH1/i;

    .line 18
    sget-object v8, LH1/k;->a:LH1/i;

    .line 19
    iget-object v10, v8, LH1/i;->a:Lz0/D1;

    if-eqz v10, :cond_1

    goto :goto_0

    .line 20
    :cond_1
    invoke-static {}, Landroidx/emoji2/text/c;->d()Z

    move-result v10

    if-eqz v10, :cond_2

    .line 21
    invoke-virtual {v8}, LH1/i;->a()Lz0/D1;

    move-result-object v10

    iput-object v10, v8, LH1/i;->a:Lz0/D1;

    goto :goto_0

    .line 22
    :cond_2
    sget-object v10, LH1/l;->a:LH1/m;

    .line 23
    :goto_0
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    .line 24
    :goto_1
    iput-boolean v8, v0, LH1/d;->k:Z

    .line 25
    iget-object v8, v1, Lz1/X;->b:Lz1/y;

    iget v10, v8, Lz1/y;->b:I

    .line 26
    iget-object v1, v1, Lz1/X;->a:Lz1/L;

    iget-object v11, v1, Lz1/L;->k:LG1/c;

    const/4 v12, 0x5

    const/4 v13, 0x4

    if-ne v10, v13, :cond_4

    :cond_3
    :goto_2
    move v10, v4

    goto :goto_4

    :cond_4
    if-ne v10, v12, :cond_6

    :cond_5
    move v10, v7

    goto :goto_4

    :cond_6
    if-ne v10, v5, :cond_7

    move v10, v9

    goto :goto_4

    :cond_7
    if-ne v10, v4, :cond_8

    move v10, v5

    goto :goto_4

    :cond_8
    if-ne v10, v7, :cond_9

    goto :goto_3

    :cond_9
    if-nez v10, :cond_86

    :goto_3
    if-eqz v11, :cond_a

    .line 27
    iget-object v10, v11, LG1/c;->a:Ljava/util/List;

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LG1/b;

    .line 28
    iget-object v10, v10, LG1/b;->a:Ljava/util/Locale;

    if-nez v10, :cond_b

    .line 29
    :cond_a
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v10

    .line 30
    :cond_b
    invoke-static {v10}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    move-result v10

    if-eqz v10, :cond_3

    if-eq v10, v5, :cond_5

    goto :goto_2

    .line 31
    :goto_4
    iput v10, v0, LH1/d;->l:I

    .line 32
    new-instance v10, LH1/c;

    invoke-direct {v10, v0}, LH1/c;-><init>(LH1/d;)V

    .line 33
    iget-object v8, v8, Lz1/y;->i:LK1/n;

    if-nez v8, :cond_c

    .line 34
    sget-object v8, LK1/n;->c:LK1/n;

    .line 35
    :cond_c
    iget-boolean v11, v8, LK1/n;->b:Z

    if-eqz v11, :cond_d

    .line 36
    invoke-virtual {v6}, Landroid/graphics/Paint;->getFlags()I

    move-result v11

    or-int/lit16 v11, v11, 0x80

    goto :goto_5

    .line 37
    :cond_d
    invoke-virtual {v6}, Landroid/graphics/Paint;->getFlags()I

    move-result v11

    and-int/lit16 v11, v11, -0x81

    .line 38
    :goto_5
    invoke-virtual {v6, v11}, Landroid/graphics/Paint;->setFlags(I)V

    .line 39
    iget v8, v8, LK1/n;->a:I

    if-ne v8, v5, :cond_e

    .line 40
    invoke-virtual {v6}, Landroid/graphics/Paint;->getFlags()I

    move-result v8

    or-int/lit8 v8, v8, 0x40

    invoke-virtual {v6, v8}, Landroid/graphics/Paint;->setFlags(I)V

    .line 41
    invoke-virtual {v6, v9}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_6

    :cond_e
    if-ne v8, v4, :cond_f

    .line 42
    invoke-virtual {v6}, Landroid/graphics/Paint;->getFlags()I

    .line 43
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_6

    :cond_f
    if-ne v8, v7, :cond_10

    .line 44
    invoke-virtual {v6}, Landroid/graphics/Paint;->getFlags()I

    .line 45
    invoke-virtual {v6, v9}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_6

    .line 46
    :cond_10
    invoke-virtual {v6}, Landroid/graphics/Paint;->getFlags()I

    .line 47
    :goto_6
    move-object v8, v2

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    move v11, v9

    :goto_7
    if-ge v11, v8, :cond_12

    .line 48
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    .line 49
    move-object v14, v15

    check-cast v14, Lz1/c$d;

    .line 50
    iget-object v14, v14, Lz1/c$d;->a:Ljava/lang/Object;

    .line 51
    instance-of v14, v14, Lz1/L;

    if-eqz v14, :cond_11

    goto :goto_8

    :cond_11
    add-int/2addr v11, v5

    goto :goto_7

    :cond_12
    const/4 v15, 0x0

    :goto_8
    if-eqz v15, :cond_13

    move v2, v5

    goto :goto_9

    :cond_13
    move v2, v9

    .line 52
    :goto_9
    iget-wide v14, v1, Lz1/L;->b:J

    .line 53
    invoke-static {v14, v15}, LO1/p;->b(J)J

    move-result-wide v14

    const-wide v12, 0x100000000L

    .line 54
    invoke-static {v14, v15, v12, v13}, LO1/r;->a(JJ)Z

    move-result v8

    move/from16 p3, v8

    const-wide v7, 0x200000000L

    move/from16 v16, v5

    iget-wide v4, v1, Lz1/L;->b:J

    if-eqz p3, :cond_14

    invoke-interface {v3, v4, v5}, LO1/c;->H0(J)F

    move-result v4

    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    goto :goto_a

    .line 55
    :cond_14
    invoke-static {v14, v15, v7, v8}, LO1/r;->a(JJ)Z

    move-result v14

    if-eqz v14, :cond_15

    .line 56
    invoke-virtual {v6}, Landroid/graphics/Paint;->getTextSize()F

    move-result v14

    invoke-static {v4, v5}, LO1/p;->c(J)F

    move-result v4

    mul-float/2addr v4, v14

    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 57
    :cond_15
    :goto_a
    iget-object v4, v1, Lz1/L;->c:LD1/p;

    iget-object v5, v1, Lz1/L;->d:LD1/n;

    iget-object v14, v1, Lz1/L;->f:LD1/f;

    if-nez v14, :cond_16

    if-nez v5, :cond_16

    if-eqz v4, :cond_1b

    :cond_16
    if-nez v4, :cond_17

    .line 58
    sget-object v4, LD1/p;->d:LD1/p;

    :cond_17
    if-eqz v5, :cond_18

    .line 59
    iget v5, v5, LD1/n;->a:I

    goto :goto_b

    :cond_18
    move v5, v9

    .line 60
    :goto_b
    iget-object v15, v1, Lz1/L;->e:LD1/o;

    if-eqz v15, :cond_19

    iget v15, v15, LD1/o;->a:I

    goto :goto_c

    :cond_19
    const v15, 0xffff

    .line 61
    :goto_c
    iget-object v11, v10, LH1/c;->a:LH1/d;

    iget-object v7, v11, LH1/d;->e:LD1/f$a;

    invoke-interface {v7, v14, v4, v5, v15}, LD1/f$a;->a(LD1/f;LD1/p;II)LD1/A;

    move-result-object v4

    .line 62
    instance-of v5, v4, LD1/A$a;

    const-string v7, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez v5, :cond_1a

    .line 63
    new-instance v5, LH1/o;

    iget-object v8, v11, LH1/d;->j:LH1/o;

    invoke-direct {v5, v4, v8}, LH1/o;-><init>(Lz0/D1;LH1/o;)V

    .line 64
    iput-object v5, v11, LH1/d;->j:LH1/o;

    .line 65
    iget-object v4, v5, LH1/o;->c:Ljava/lang/Object;

    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/graphics/Typeface;

    goto :goto_d

    .line 66
    :cond_1a
    check-cast v4, LD1/A$a;

    .line 67
    iget-object v4, v4, LD1/A$a;->a:Ljava/lang/Object;

    .line 68
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/graphics/Typeface;

    .line 69
    :goto_d
    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    :cond_1b
    const/16 v4, 0xa

    .line 70
    iget-object v5, v1, Lz1/L;->k:LG1/c;

    if-eqz v5, :cond_1d

    sget-object v7, LG1/c;->c:LG1/c;

    .line 71
    sget-object v7, LG1/d;->a:LG1/a;

    .line 72
    invoke-virtual {v7}, LG1/a;->a()LG1/c;

    move-result-object v7

    .line 73
    invoke-virtual {v5, v7}, LG1/c;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1d

    .line 74
    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v5, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    iget-object v5, v5, LG1/c;->a:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    .line 76
    :goto_e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 77
    check-cast v8, LG1/b;

    .line 78
    iget-object v8, v8, LG1/b;->a:Ljava/util/Locale;

    .line 79
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    .line 80
    :cond_1c
    new-array v5, v9, [Ljava/util/Locale;

    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v5

    .line 81
    check-cast v5, [Ljava/util/Locale;

    array-length v7, v5

    invoke-static {v5, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Ljava/util/Locale;

    new-instance v7, Landroid/os/LocaleList;

    invoke-direct {v7, v5}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    .line 82
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setTextLocales(Landroid/os/LocaleList;)V

    .line 83
    :cond_1d
    iget-object v5, v1, Lz1/L;->g:Ljava/lang/String;

    if-eqz v5, :cond_1e

    .line 84
    const-string v7, ""

    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1e

    .line 85
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    .line 86
    :cond_1e
    iget-object v5, v1, Lz1/L;->j:LK1/l;

    if-eqz v5, :cond_1f

    .line 87
    sget-object v7, LK1/l;->c:LK1/l;

    .line 88
    invoke-virtual {v5, v7}, LK1/l;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1f

    .line 89
    invoke-virtual {v6}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v7

    iget v8, v5, LK1/l;->a:F

    mul-float/2addr v7, v8

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setTextScaleX(F)V

    .line 90
    invoke-virtual {v6}, Landroid/graphics/Paint;->getTextSkewX()F

    move-result v7

    iget v5, v5, LK1/l;->b:F

    add-float/2addr v7, v5

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 91
    :cond_1f
    iget-object v5, v1, Lz1/L;->a:LK1/k;

    invoke-interface {v5}, LK1/k;->a()J

    move-result-wide v7

    .line 92
    invoke-virtual {v6, v7, v8}, LH1/g;->d(J)V

    .line 93
    invoke-interface {v5}, LK1/k;->d()LV0/v;

    move-result-object v7

    .line 94
    invoke-interface {v5}, LK1/k;->getAlpha()F

    move-result v5

    const-wide v14, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 95
    invoke-virtual {v6, v7, v14, v15, v5}, LH1/g;->c(LV0/v;JF)V

    .line 96
    iget-object v5, v1, Lz1/L;->n:LV0/e0;

    invoke-virtual {v6, v5}, LH1/g;->f(LV0/e0;)V

    .line 97
    iget-object v5, v1, Lz1/L;->m:LK1/i;

    invoke-virtual {v6, v5}, LH1/g;->g(LK1/i;)V

    .line 98
    iget-object v5, v1, Lz1/L;->p:LX0/f;

    invoke-virtual {v6, v5}, LH1/g;->e(LX0/f;)V

    .line 99
    iget-wide v7, v1, Lz1/L;->h:J

    invoke-static {v7, v8}, LO1/p;->b(J)J

    move-result-wide v14

    invoke-static {v14, v15, v12, v13}, LO1/r;->a(JJ)Z

    move-result v5

    const/4 v14, 0x0

    if-eqz v5, :cond_22

    invoke-static {v7, v8}, LO1/p;->c(J)F

    move-result v5

    cmpg-float v5, v5, v14

    if-nez v5, :cond_20

    goto :goto_10

    .line 100
    :cond_20
    invoke-virtual {v6}, Landroid/graphics/Paint;->getTextSize()F

    move-result v5

    invoke-virtual {v6}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v11

    mul-float/2addr v11, v5

    .line 101
    invoke-interface {v3, v7, v8}, LO1/c;->H0(J)F

    move-result v3

    cmpg-float v5, v11, v14

    if-nez v5, :cond_21

    :goto_f
    move-object/from16 v17, v10

    goto :goto_11

    :cond_21
    div-float/2addr v3, v11

    .line 102
    invoke-virtual {v6, v3}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    goto :goto_f

    .line 103
    :cond_22
    :goto_10
    invoke-static {v7, v8}, LO1/p;->b(J)J

    move-result-wide v4

    move-object/from16 v17, v10

    const-wide v9, 0x200000000L

    invoke-static {v4, v5, v9, v10}, LO1/r;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_23

    .line 104
    invoke-static {v7, v8}, LO1/p;->c(J)F

    move-result v4

    invoke-virtual {v6, v4}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    :cond_23
    :goto_11
    if-eqz v2, :cond_25

    .line 105
    invoke-static {v7, v8}, LO1/p;->b(J)J

    move-result-wide v4

    invoke-static {v4, v5, v12, v13}, LO1/r;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_25

    invoke-static {v7, v8}, LO1/p;->c(J)F

    move-result v2

    cmpg-float v2, v2, v14

    if-nez v2, :cond_24

    goto :goto_12

    :cond_24
    move/from16 v2, v16

    goto :goto_13

    :cond_25
    :goto_12
    const/4 v2, 0x0

    .line 106
    :goto_13
    sget-wide v4, LV0/y;->i:J

    .line 107
    iget-wide v9, v1, Lz1/L;->l:J

    invoke-static {v9, v10, v4, v5}, LV0/y;->c(JJ)Z

    move-result v6

    move-wide/from16 v18, v4

    if-nez v6, :cond_26

    .line 108
    sget-wide v3, LV0/y;->h:J

    .line 109
    invoke-static {v9, v10, v3, v4}, LV0/y;->c(JJ)Z

    move-result v3

    if-nez v3, :cond_26

    move/from16 v3, v16

    goto :goto_14

    :cond_26
    const/4 v3, 0x0

    .line 110
    :goto_14
    iget-object v1, v1, Lz1/L;->i:LK1/a;

    if-eqz v1, :cond_28

    .line 111
    iget v4, v1, LK1/a;->a:F

    invoke-static {v4, v14}, Ljava/lang/Float;->compare(FF)I

    move-result v4

    if-nez v4, :cond_27

    goto :goto_15

    :cond_27
    move/from16 v4, v16

    goto :goto_16

    :cond_28
    :goto_15
    const/4 v4, 0x0

    :goto_16
    if-nez v2, :cond_29

    if-nez v3, :cond_29

    if-nez v4, :cond_29

    const/4 v1, 0x0

    goto :goto_1b

    :cond_29
    if-eqz v2, :cond_2a

    :goto_17
    move-wide/from16 v30, v7

    goto :goto_18

    .line 112
    :cond_2a
    sget-wide v7, LO1/p;->c:J

    goto :goto_17

    :goto_18
    if-eqz v3, :cond_2b

    move-wide/from16 v35, v9

    goto :goto_19

    :cond_2b
    move-wide/from16 v35, v18

    :goto_19
    if-eqz v4, :cond_2c

    move-object/from16 v32, v1

    goto :goto_1a

    :cond_2c
    const/16 v32, 0x0

    .line 113
    :goto_1a
    new-instance v20, Lz1/L;

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const v39, 0xf67f

    invoke-direct/range {v20 .. v39}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    move-object/from16 v1, v20

    :goto_1b
    if-eqz v1, :cond_2e

    .line 114
    iget-object v2, v0, LH1/d;->c:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, 0x1

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v4, 0x0

    :goto_1c
    if-ge v4, v2, :cond_2f

    if-nez v4, :cond_2d

    .line 115
    new-instance v5, Lz1/c$d;

    .line 116
    iget-object v6, v0, LH1/d;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v15, 0x0

    .line 117
    invoke-direct {v5, v15, v6, v1}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    goto :goto_1d

    .line 118
    :cond_2d
    iget-object v5, v0, LH1/d;->c:Ljava/util/List;

    add-int/lit8 v6, v4, -0x1

    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz1/c$d;

    .line 119
    :goto_1d
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_1c

    .line 120
    :cond_2e
    iget-object v3, v0, LH1/d;->c:Ljava/util/List;

    .line 121
    :cond_2f
    iget-object v1, v0, LH1/d;->a:Ljava/lang/String;

    .line 122
    iget-object v2, v0, LH1/d;->g:LH1/g;

    invoke-virtual {v2}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    .line 123
    iget-object v4, v0, LH1/d;->b:Lz1/X;

    .line 124
    iget-object v5, v0, LH1/d;->d:Ljava/util/List;

    .line 125
    iget-object v6, v0, LH1/d;->f:LO1/c;

    .line 126
    iget-boolean v7, v0, LH1/d;->k:Z

    .line 127
    sget-object v8, LH1/b;->a:LH1/b$a;

    if-eqz v7, :cond_33

    .line 128
    invoke-static {}, Landroidx/emoji2/text/c;->d()Z

    move-result v7

    if-eqz v7, :cond_33

    .line 129
    iget-object v7, v4, Lz1/X;->c:Lz1/D;

    if-eqz v7, :cond_30

    .line 130
    iget-object v7, v7, Lz1/D;->b:Lz1/B;

    if-eqz v7, :cond_30

    .line 131
    new-instance v8, Lz1/m;

    iget v7, v7, Lz1/B;->b:I

    invoke-direct {v8, v7}, Lz1/m;-><init>(I)V

    goto :goto_1e

    :cond_30
    const/4 v8, 0x0

    :goto_1e
    if-nez v8, :cond_32

    :cond_31
    const/4 v7, 0x0

    goto :goto_1f

    .line 132
    :cond_32
    iget v7, v8, Lz1/m;->a:I

    const/4 v11, 0x2

    if-ne v7, v11, :cond_31

    move/from16 v7, v16

    .line 133
    :goto_1f
    invoke-static {}, Landroidx/emoji2/text/c;->a()Landroidx/emoji2/text/c;

    move-result-object v8

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v9

    const/4 v15, 0x0

    invoke-virtual {v8, v15, v9, v7, v1}, Landroidx/emoji2/text/c;->g(IIILjava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    goto :goto_20

    :cond_33
    move-object v7, v1

    .line 134
    :goto_20
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v8

    const-wide v18, 0xff00000000L

    if-eqz v8, :cond_34

    .line 135
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_34

    .line 136
    iget-object v8, v4, Lz1/X;->b:Lz1/y;

    .line 137
    iget-object v8, v8, Lz1/y;->d:LK1/m;

    const-wide/16 v20, 0x0

    .line 138
    sget-object v9, LK1/m;->c:LK1/m;

    .line 139
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_35

    .line 140
    iget-object v8, v4, Lz1/X;->b:Lz1/y;

    iget-wide v8, v8, Lz1/y;->c:J

    and-long v8, v8, v18

    cmp-long v8, v8, v20

    if-nez v8, :cond_35

    goto/16 :goto_51

    :cond_34
    const-wide/16 v20, 0x0

    .line 141
    :cond_35
    instance-of v8, v7, Landroid/text/Spannable;

    if-eqz v8, :cond_36

    .line 142
    check-cast v7, Landroid/text/Spannable;

    goto :goto_21

    .line 143
    :cond_36
    new-instance v8, Landroid/text/SpannableString;

    invoke-direct {v8, v7}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object v7, v8

    .line 144
    :goto_21
    iget-object v8, v4, Lz1/X;->a:Lz1/L;

    .line 145
    iget-object v8, v8, Lz1/L;->m:LK1/i;

    .line 146
    sget-object v9, LK1/i;->c:LK1/i;

    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_37

    .line 147
    sget-object v8, LH1/b;->a:LH1/b$a;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v15, 0x0

    invoke-static {v7, v8, v15, v1}, LI1/b;->f(Landroid/text/Spannable;Ljava/lang/Object;II)V

    .line 148
    :cond_37
    iget-object v1, v4, Lz1/X;->c:Lz1/D;

    if-eqz v1, :cond_38

    iget-object v1, v1, Lz1/D;->b:Lz1/B;

    if-eqz v1, :cond_38

    iget-boolean v1, v1, Lz1/B;->a:Z

    goto :goto_22

    :cond_38
    const/4 v1, 0x0

    :goto_22
    const/16 v8, 0x21

    .line 149
    iget-object v9, v4, Lz1/X;->b:Lz1/y;

    if-eqz v1, :cond_3a

    .line 150
    iget-object v1, v9, Lz1/y;->f:LK1/f;

    if-nez v1, :cond_3a

    move/from16 p3, v14

    .line 151
    iget-wide v14, v9, Lz1/y;->c:J

    invoke-static {v14, v15, v2, v6}, LI1/b;->b(JFLO1/c;)F

    move-result v10

    .line 152
    invoke-static {v10}, Ljava/lang/Float;->isNaN(F)Z

    move-result v14

    if-nez v14, :cond_39

    .line 153
    new-instance v14, LC1/g;

    invoke-direct {v14, v10}, LC1/g;-><init>(F)V

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v10

    const/4 v15, 0x0

    .line 154
    invoke-interface {v7, v14, v15, v10, v8}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_39
    const/4 v15, 0x0

    goto :goto_28

    :cond_3a
    move/from16 p3, v14

    .line 155
    iget-object v1, v9, Lz1/y;->f:LK1/f;

    if-nez v1, :cond_3b

    .line 156
    sget-object v1, LK1/f;->d:LK1/f;

    .line 157
    :cond_3b
    iget-wide v11, v9, Lz1/y;->c:J

    invoke-static {v11, v12, v2, v6}, LI1/b;->b(JFLO1/c;)F

    move-result v30

    .line 158
    invoke-static/range {v30 .. v30}, Ljava/lang/Float;->isNaN(F)Z

    move-result v11

    if-nez v11, :cond_39

    .line 159
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v11

    if-nez v11, :cond_3c

    goto :goto_23

    :cond_3c
    invoke-static {v7}, LGj/B;->p0(Ljava/lang/CharSequence;)C

    move-result v11

    const/16 v12, 0xa

    if-ne v11, v12, :cond_3d

    :goto_23
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v11

    add-int/lit8 v11, v11, 0x1

    :goto_24
    move/from16 v31, v11

    goto :goto_25

    :cond_3d
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v11

    goto :goto_24

    .line 160
    :goto_25
    new-instance v29, LC1/h;

    .line 161
    iget v11, v1, LK1/f;->b:I

    and-int/lit8 v12, v11, 0x1

    if-lez v12, :cond_3e

    move/from16 v32, v16

    goto :goto_26

    :cond_3e
    const/16 v32, 0x0

    :goto_26
    and-int/lit8 v11, v11, 0x10

    if-lez v11, :cond_3f

    move/from16 v33, v16

    goto :goto_27

    :cond_3f
    const/16 v33, 0x0

    .line 162
    :goto_27
    iget v11, v1, LK1/f;->a:F

    iget v1, v1, LK1/f;->c:I

    move/from16 v35, v1

    move/from16 v34, v11

    invoke-direct/range {v29 .. v35}, LC1/h;-><init>(FIZZFI)V

    move-object/from16 v1, v29

    .line 163
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v11

    const/4 v15, 0x0

    .line 164
    invoke-interface {v7, v1, v15, v11, v8}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 165
    :goto_28
    iget-object v1, v9, Lz1/y;->d:LK1/m;

    if-eqz v1, :cond_48

    .line 166
    invoke-static {v15}, LO1/q;->k(I)J

    move-result-wide v11

    iget-wide v13, v1, LK1/m;->a:J

    invoke-static {v13, v14, v11, v12}, LO1/p;->a(JJ)Z

    move-result v11

    move v12, v11

    iget-wide v10, v1, LK1/m;->b:J

    if-eqz v12, :cond_40

    move-object v12, v9

    invoke-static {v15}, LO1/q;->k(I)J

    move-result-wide v8

    invoke-static {v10, v11, v8, v9}, LO1/p;->a(JJ)Z

    move-result v8

    if-nez v8, :cond_41

    goto :goto_29

    :cond_40
    move-object v12, v9

    :goto_29
    and-long v8, v13, v18

    cmp-long v8, v8, v20

    if-nez v8, :cond_42

    :cond_41
    :goto_2a
    move/from16 v29, v2

    goto/16 :goto_2d

    :cond_42
    and-long v8, v10, v18

    cmp-long v8, v8, v20

    if-nez v8, :cond_43

    goto :goto_2a

    .line 167
    :cond_43
    invoke-static {v13, v14}, LO1/p;->b(J)J

    move-result-wide v8

    move/from16 v29, v2

    const-wide v1, 0x100000000L

    .line 168
    invoke-static {v8, v9, v1, v2}, LO1/r;->a(JJ)Z

    move-result v19

    if-eqz v19, :cond_44

    invoke-interface {v6, v13, v14}, LO1/c;->H0(J)F

    move-result v8

    const-wide v1, 0x200000000L

    goto :goto_2b

    :cond_44
    const-wide v1, 0x200000000L

    .line 169
    invoke-static {v8, v9, v1, v2}, LO1/r;->a(JJ)Z

    move-result v8

    if-eqz v8, :cond_45

    invoke-static {v13, v14}, LO1/p;->c(J)F

    move-result v8

    mul-float v8, v8, v29

    goto :goto_2b

    :cond_45
    move/from16 v8, p3

    .line 170
    :goto_2b
    invoke-static {v10, v11}, LO1/p;->b(J)J

    move-result-wide v13

    const-wide v1, 0x100000000L

    .line 171
    invoke-static {v13, v14, v1, v2}, LO1/r;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_46

    invoke-interface {v6, v10, v11}, LO1/c;->H0(J)F

    move-result v1

    goto :goto_2c

    :cond_46
    const-wide v1, 0x200000000L

    .line 172
    invoke-static {v13, v14, v1, v2}, LO1/r;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_47

    invoke-static {v10, v11}, LO1/p;->c(J)F

    move-result v1

    mul-float v1, v1, v29

    goto :goto_2c

    :cond_47
    move/from16 v1, p3

    .line 173
    :goto_2c
    new-instance v2, Landroid/text/style/LeadingMarginSpan$Standard;

    float-to-double v8, v8

    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v8

    double-to-float v8, v8

    float-to-int v8, v8

    float-to-double v9, v1

    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v9

    double-to-float v1, v9

    float-to-int v1, v1

    invoke-direct {v2, v8, v1}, Landroid/text/style/LeadingMarginSpan$Standard;-><init>(II)V

    .line 174
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/16 v8, 0x21

    const/4 v15, 0x0

    .line 175
    invoke-interface {v7, v2, v15, v1, v8}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_2d

    :cond_48
    move-object v12, v9

    goto/16 :goto_2a

    .line 176
    :goto_2d
    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {v2, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 177
    move-object v8, v3

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v9

    const/4 v10, 0x0

    :goto_2e
    if-ge v10, v9, :cond_4c

    .line 178
    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    .line 179
    check-cast v11, Lz1/c$d;

    .line 180
    iget-object v13, v11, Lz1/c$d;->a:Ljava/lang/Object;

    .line 181
    instance-of v14, v13, Lz1/L;

    if-eqz v14, :cond_4b

    move-object v14, v13

    check-cast v14, Lz1/L;

    .line 182
    iget-object v1, v14, Lz1/L;->f:LD1/f;

    if-nez v1, :cond_4a

    .line 183
    iget-object v1, v14, Lz1/L;->d:LD1/n;

    if-nez v1, :cond_4a

    iget-object v1, v14, Lz1/L;->c:LD1/p;

    if-eqz v1, :cond_49

    goto :goto_2f

    .line 184
    :cond_49
    check-cast v13, Lz1/L;

    .line 185
    iget-object v1, v13, Lz1/L;->e:LD1/o;

    if-eqz v1, :cond_4b

    .line 186
    :cond_4a
    :goto_2f
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4b
    add-int/lit8 v10, v10, 0x1

    goto :goto_2e

    .line 187
    :cond_4c
    iget-object v1, v4, Lz1/X;->a:Lz1/L;

    iget-object v4, v1, Lz1/L;->f:LD1/f;

    if-nez v4, :cond_4f

    .line 188
    iget-object v9, v1, Lz1/L;->d:LD1/n;

    if-nez v9, :cond_4f

    iget-object v9, v1, Lz1/L;->c:LD1/p;

    if-eqz v9, :cond_4d

    goto :goto_30

    .line 189
    :cond_4d
    iget-object v9, v1, Lz1/L;->e:LD1/o;

    if-eqz v9, :cond_4e

    goto :goto_30

    :cond_4e
    const/4 v1, 0x0

    goto :goto_31

    .line 190
    :cond_4f
    :goto_30
    new-instance v30, Lz1/L;

    const/16 v48, 0x0

    const v49, 0xffc3

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    iget-object v9, v1, Lz1/L;->c:LD1/p;

    iget-object v10, v1, Lz1/L;->d:LD1/n;

    iget-object v1, v1, Lz1/L;->e:LD1/o;

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const-wide/16 v45, 0x0

    const/16 v47, 0x0

    move-object/from16 v37, v1

    move-object/from16 v38, v4

    move-object/from16 v35, v9

    move-object/from16 v36, v10

    invoke-direct/range {v30 .. v49}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    move-object/from16 v1, v30

    .line 191
    :goto_31
    new-instance v4, LI1/a;

    move-object/from16 v9, v17

    invoke-direct {v4, v7, v9}, LI1/a;-><init>(Landroid/text/Spannable;LH1/c;)V

    .line 192
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v9

    move/from16 v10, v16

    if-gt v9, v10, :cond_52

    .line 193
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_51

    const/4 v15, 0x0

    .line 194
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lz1/c$d;

    .line 195
    iget-object v9, v9, Lz1/c$d;->a:Ljava/lang/Object;

    .line 196
    check-cast v9, Lz1/L;

    if-nez v1, :cond_50

    goto :goto_32

    .line 197
    :cond_50
    invoke-virtual {v1, v9}, Lz1/L;->c(Lz1/L;)Lz1/L;

    move-result-object v9

    .line 198
    :goto_32
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lz1/c$d;

    .line 199
    iget v1, v1, Lz1/c$d;->b:I

    .line 200
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 201
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz1/c$d;

    .line 202
    iget v2, v2, Lz1/c$d;->c:I

    .line 203
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 204
    invoke-virtual {v4, v9, v1, v2}, LI1/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_51
    move-object/from16 v21, v6

    move-object/from16 v24, v8

    goto/16 :goto_39

    .line 205
    :cond_52
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v11, 0x2

    mul-int/lit8 v10, v9, 0x2

    .line 206
    new-array v13, v10, [I

    .line 207
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v14

    const/4 v11, 0x0

    :goto_33
    if-ge v11, v14, :cond_53

    .line 208
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v17

    .line 209
    move-object/from16 v15, v17

    check-cast v15, Lz1/c$d;

    move-object/from16 v17, v1

    .line 210
    iget v1, v15, Lz1/c$d;->b:I

    .line 211
    aput v1, v13, v11

    add-int v1, v11, v9

    .line 212
    iget v15, v15, Lz1/c$d;->c:I

    aput v15, v13, v1

    const/4 v1, 0x1

    add-int/2addr v11, v1

    move-object/from16 v1, v17

    goto :goto_33

    :cond_53
    move-object/from16 v17, v1

    const/4 v1, 0x1

    if-le v10, v1, :cond_54

    .line 213
    invoke-static {v13}, Ljava/util/Arrays;->sort([I)V

    :cond_54
    if-eqz v10, :cond_85

    const/4 v15, 0x0

    .line 214
    aget v1, v13, v15

    move v9, v15

    :goto_34
    if-ge v9, v10, :cond_51

    .line 215
    aget v11, v13, v9

    if-ne v11, v1, :cond_55

    move-object/from16 v20, v2

    move-object/from16 v21, v6

    move-object/from16 v24, v8

    move/from16 v19, v9

    const/16 v16, 0x1

    goto :goto_38

    .line 216
    :cond_55
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v14

    move-object/from16 v21, v6

    move-object/from16 v6, v17

    :goto_35
    if-ge v15, v14, :cond_58

    .line 217
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v20, v2

    .line 218
    move-object/from16 v2, v19

    check-cast v2, Lz1/c$d;

    move-object/from16 v24, v8

    .line 219
    iget v8, v2, Lz1/c$d;->b:I

    move/from16 v19, v9

    .line 220
    iget v9, v2, Lz1/c$d;->c:I

    if-eq v8, v9, :cond_57

    .line 221
    invoke-static {v1, v11, v8, v9}, Lz1/e;->b(IIII)Z

    move-result v8

    if-eqz v8, :cond_57

    .line 222
    iget-object v2, v2, Lz1/c$d;->a:Ljava/lang/Object;

    check-cast v2, Lz1/L;

    if-nez v6, :cond_56

    :goto_36
    move-object v6, v2

    goto :goto_37

    .line 223
    :cond_56
    invoke-virtual {v6, v2}, Lz1/L;->c(Lz1/L;)Lz1/L;

    move-result-object v2

    goto :goto_36

    :cond_57
    :goto_37
    const/16 v16, 0x1

    add-int/lit8 v15, v15, 0x1

    move/from16 v9, v19

    move-object/from16 v2, v20

    move-object/from16 v8, v24

    goto :goto_35

    :cond_58
    move-object/from16 v20, v2

    move-object/from16 v24, v8

    move/from16 v19, v9

    const/16 v16, 0x1

    if-eqz v6, :cond_59

    .line 224
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v4, v6, v1, v2}, LI1/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_59
    move v1, v11

    :goto_38
    add-int/lit8 v9, v19, 0x1

    move-object/from16 v2, v20

    move-object/from16 v6, v21

    move-object/from16 v8, v24

    const/4 v15, 0x0

    goto :goto_34

    .line 225
    :goto_39
    invoke-interface/range {v24 .. v24}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v4, 0x0

    const/4 v15, 0x0

    :goto_3a
    if-ge v15, v2, :cond_6a

    .line 226
    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lz1/c$d;

    .line 227
    iget-object v6, v1, Lz1/c$d;->a:Ljava/lang/Object;

    .line 228
    instance-of v6, v6, Lz1/L;

    if-eqz v6, :cond_5a

    .line 229
    iget v6, v1, Lz1/c$d;->b:I

    if-ltz v6, :cond_5a

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v8

    if-ge v6, v8, :cond_5a

    iget v8, v1, Lz1/c$d;->c:I

    if-le v8, v6, :cond_5a

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v9

    if-le v8, v9, :cond_5b

    :cond_5a
    move/from16 v17, v2

    move-object/from16 v18, v12

    move v12, v15

    move-object/from16 v6, v21

    goto/16 :goto_41

    .line 230
    :cond_5b
    iget-object v1, v1, Lz1/c$d;->a:Ljava/lang/Object;

    move-object v9, v1

    check-cast v9, Lz1/L;

    .line 231
    iget-object v1, v9, Lz1/L;->i:LK1/a;

    if-eqz v1, :cond_5c

    .line 232
    new-instance v10, LC1/a;

    iget v1, v1, LK1/a;->a:F

    invoke-direct {v10, v1}, LC1/a;-><init>(F)V

    const/16 v1, 0x21

    .line 233
    invoke-interface {v7, v10, v6, v8, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 234
    :cond_5c
    iget-object v10, v9, Lz1/L;->a:LK1/k;

    invoke-interface {v10}, LK1/k;->a()J

    move-result-wide v13

    .line 235
    invoke-static {v7, v13, v14, v6, v8}, LI1/b;->c(Landroid/text/Spannable;JII)V

    .line 236
    invoke-interface {v10}, LK1/k;->d()LV0/v;

    move-result-object v11

    .line 237
    invoke-interface {v10}, LK1/k;->getAlpha()F

    move-result v10

    if-eqz v11, :cond_5e

    .line 238
    instance-of v13, v11, LV0/i0;

    if-eqz v13, :cond_5d

    .line 239
    check-cast v11, LV0/i0;

    iget-wide v10, v11, LV0/i0;->a:J

    invoke-static {v7, v10, v11, v6, v8}, LI1/b;->c(Landroid/text/Spannable;JII)V

    goto :goto_3b

    .line 240
    :cond_5d
    new-instance v13, LJ1/d;

    check-cast v11, LV0/d0;

    invoke-direct {v13, v11, v10}, LJ1/d;-><init>(LV0/d0;F)V

    const/16 v1, 0x21

    .line 241
    invoke-interface {v7, v13, v6, v8, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 242
    :cond_5e
    :goto_3b
    iget-object v10, v9, Lz1/L;->m:LK1/i;

    if-eqz v10, :cond_61

    .line 243
    new-instance v13, LC1/l;

    .line 244
    iget v10, v10, LK1/i;->a:I

    const/16 v16, 0x1

    or-int/lit8 v11, v10, 0x1

    if-ne v11, v10, :cond_5f

    const/4 v14, 0x1

    :goto_3c
    const/4 v11, 0x2

    goto :goto_3d

    :cond_5f
    const/4 v14, 0x0

    goto :goto_3c

    :goto_3d
    or-int/lit8 v1, v10, 0x2

    if-ne v1, v10, :cond_60

    const/4 v1, 0x1

    goto :goto_3e

    :cond_60
    const/4 v1, 0x0

    .line 245
    :goto_3e
    invoke-direct {v13, v14, v1}, LC1/l;-><init>(ZZ)V

    const/16 v1, 0x21

    .line 246
    invoke-interface {v7, v13, v6, v8, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 247
    :cond_61
    iget-wide v13, v9, Lz1/L;->b:J

    move/from16 v22, v6

    move-object/from16 v18, v7

    move/from16 v23, v8

    move-wide/from16 v19, v13

    invoke-static/range {v18 .. v23}, LI1/b;->d(Landroid/text/Spannable;JLO1/c;II)V

    move-object/from16 v6, v21

    move/from16 v8, v22

    move/from16 v10, v23

    .line 248
    iget-object v13, v9, Lz1/L;->g:Ljava/lang/String;

    if-eqz v13, :cond_62

    new-instance v14, LC1/b;

    invoke-direct {v14, v13}, LC1/b;-><init>(Ljava/lang/String;)V

    const/16 v1, 0x21

    .line 249
    invoke-interface {v7, v14, v8, v10, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_3f

    :cond_62
    const/16 v1, 0x21

    .line 250
    :goto_3f
    iget-object v13, v9, Lz1/L;->j:LK1/l;

    if-eqz v13, :cond_63

    .line 251
    new-instance v14, Landroid/text/style/ScaleXSpan;

    iget v11, v13, LK1/l;->a:F

    invoke-direct {v14, v11}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    .line 252
    invoke-interface {v7, v14, v8, v10, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 253
    new-instance v11, LC1/k;

    iget v13, v13, LK1/l;->b:F

    invoke-direct {v11, v13}, LC1/k;-><init>(F)V

    .line 254
    invoke-interface {v7, v11, v8, v10, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 255
    :cond_63
    iget-object v11, v9, Lz1/L;->k:LG1/c;

    invoke-static {v7, v11, v8, v10}, LI1/b;->e(Landroid/text/Spannable;LG1/c;II)V

    const-wide/16 v13, 0x10

    move v11, v2

    .line 256
    iget-wide v1, v9, Lz1/L;->l:J

    cmp-long v13, v1, v13

    if-eqz v13, :cond_64

    .line 257
    new-instance v13, Landroid/text/style/BackgroundColorSpan;

    invoke-static {v1, v2}, LF3/m;->L(J)I

    move-result v1

    invoke-direct {v13, v1}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    const/16 v1, 0x21

    .line 258
    invoke-interface {v7, v13, v8, v10, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 259
    :cond_64
    iget-object v2, v9, Lz1/L;->n:LV0/e0;

    if-eqz v2, :cond_66

    .line 260
    new-instance v13, LC1/j;

    move/from16 v17, v11

    move-object v14, v12

    .line 261
    iget-wide v11, v2, LV0/e0;->a:J

    invoke-static {v11, v12}, LF3/m;->L(J)I

    move-result v11

    move-object/from16 v18, v14

    move v12, v15

    .line 262
    iget-wide v14, v2, LV0/e0;->b:J

    const/16 v19, 0x20

    move-object/from16 v21, v2

    shr-long v1, v14, v19

    long-to-int v1, v1

    .line 263
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    const-wide v22, 0xffffffffL

    and-long v14, v14, v22

    long-to-int v2, v14

    .line 264
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    move-object/from16 v14, v21

    .line 265
    iget v14, v14, LV0/e0;->c:F

    cmpg-float v15, v14, p3

    if-nez v15, :cond_65

    const/4 v14, 0x1

    .line 266
    :cond_65
    invoke-direct {v13, v11, v1, v2, v14}, LC1/j;-><init>(IFFF)V

    const/16 v1, 0x21

    .line 267
    invoke-interface {v7, v13, v8, v10, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_40

    :cond_66
    move/from16 v17, v11

    move-object/from16 v18, v12

    move v12, v15

    const/16 v1, 0x21

    .line 268
    :goto_40
    iget-object v2, v9, Lz1/L;->p:LX0/f;

    if-eqz v2, :cond_67

    new-instance v11, LJ1/c;

    invoke-direct {v11, v2}, LJ1/c;-><init>(LX0/f;)V

    .line 269
    invoke-interface {v7, v11, v8, v10, v1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 270
    :cond_67
    iget-wide v8, v9, Lz1/L;->h:J

    invoke-static {v8, v9}, LO1/p;->b(J)J

    move-result-wide v10

    const-wide v13, 0x100000000L

    invoke-static {v10, v11, v13, v14}, LO1/r;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_68

    invoke-static {v8, v9}, LO1/p;->b(J)J

    move-result-wide v8

    const-wide v10, 0x200000000L

    invoke-static {v8, v9, v10, v11}, LO1/r;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_69

    :cond_68
    const/4 v4, 0x1

    :cond_69
    :goto_41
    const/16 v16, 0x1

    add-int/lit8 v15, v12, 0x1

    move-object/from16 v21, v6

    move/from16 v2, v17

    move-object/from16 v12, v18

    goto/16 :goto_3a

    :cond_6a
    move-object/from16 v18, v12

    move-object/from16 v6, v21

    if-eqz v4, :cond_70

    .line 271
    invoke-interface/range {v24 .. v24}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v15, 0x0

    :goto_42
    if-ge v15, v2, :cond_70

    .line 272
    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lz1/c$d;

    .line 273
    iget-object v8, v4, Lz1/c$d;->a:Ljava/lang/Object;

    .line 274
    check-cast v8, Lz1/c$a;

    .line 275
    instance-of v9, v8, Lz1/L;

    if-eqz v9, :cond_6b

    .line 276
    iget v9, v4, Lz1/c$d;->b:I

    if-ltz v9, :cond_6b

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v10

    if-ge v9, v10, :cond_6b

    iget v4, v4, Lz1/c$d;->c:I

    if-le v4, v9, :cond_6b

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v10

    if-le v4, v10, :cond_6d

    :cond_6b
    move v14, v2

    :cond_6c
    :goto_43
    const/16 v16, 0x1

    goto :goto_45

    .line 277
    :cond_6d
    check-cast v8, Lz1/L;

    .line 278
    iget-wide v10, v8, Lz1/L;->h:J

    .line 279
    invoke-static {v10, v11}, LO1/p;->b(J)J

    move-result-wide v12

    move v14, v2

    const-wide v1, 0x100000000L

    .line 280
    invoke-static {v12, v13, v1, v2}, LO1/r;->a(JJ)Z

    move-result v17

    if-eqz v17, :cond_6e

    new-instance v1, LC1/f;

    invoke-interface {v6, v10, v11}, LO1/c;->H0(J)F

    move-result v2

    invoke-direct {v1, v2}, LC1/f;-><init>(F)V

    goto :goto_44

    :cond_6e
    const-wide v1, 0x200000000L

    .line 281
    invoke-static {v12, v13, v1, v2}, LO1/r;->a(JJ)Z

    move-result v12

    if-eqz v12, :cond_6f

    .line 282
    new-instance v1, LC1/e;

    invoke-static {v10, v11}, LO1/p;->c(J)F

    move-result v2

    invoke-direct {v1, v2}, LC1/e;-><init>(F)V

    goto :goto_44

    :cond_6f
    const/4 v1, 0x0

    :goto_44
    if-eqz v1, :cond_6c

    const/16 v8, 0x21

    .line 283
    invoke-interface {v7, v1, v9, v4, v8}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_43

    :goto_45
    add-int/lit8 v15, v15, 0x1

    move v2, v14

    goto :goto_42

    :cond_70
    move-object/from16 v12, v18

    .line 284
    iget-object v2, v12, Lz1/y;->d:LK1/m;

    if-eqz v2, :cond_73

    .line 285
    iget-wide v8, v2, LK1/m;->a:J

    invoke-static {v8, v9}, LO1/p;->b(J)J

    move-result-wide v10

    const-wide v13, 0x100000000L

    .line 286
    invoke-static {v10, v11, v13, v14}, LO1/r;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_71

    invoke-interface {v6, v8, v9}, LO1/c;->H0(J)F

    move-result v14

    goto :goto_46

    :cond_71
    const-wide v12, 0x200000000L

    .line 287
    invoke-static {v10, v11, v12, v13}, LO1/r;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_72

    invoke-static {v8, v9}, LO1/p;->c(J)F

    move-result v2

    mul-float v14, v2, v29

    goto :goto_46

    :cond_72
    move/from16 v14, p3

    :goto_46
    move/from16 v26, v14

    goto :goto_47

    :cond_73
    move/from16 v26, p3

    .line 288
    :goto_47
    invoke-interface/range {v24 .. v24}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v15, 0x0

    :goto_48
    if-ge v15, v2, :cond_77

    .line 289
    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 290
    check-cast v4, Lz1/c$d;

    .line 291
    iget-object v8, v4, Lz1/c$d;->a:Ljava/lang/Object;

    .line 292
    instance-of v9, v8, Lz1/i;

    if-eqz v9, :cond_74

    check-cast v8, Lz1/i;

    goto :goto_49

    :cond_74
    const/4 v8, 0x0

    :goto_49
    if-eqz v8, :cond_76

    .line 293
    iget-wide v9, v8, Lz1/i;->b:J

    move/from16 v11, v29

    invoke-static {v9, v10, v11, v6}, LI1/b;->a(JFLO1/c;)F

    move-result v20

    .line 294
    iget-wide v9, v8, Lz1/i;->c:J

    invoke-static {v9, v10, v11, v6}, LI1/b;->a(JFLO1/c;)F

    move-result v21

    .line 295
    iget-wide v9, v8, Lz1/i;->d:J

    invoke-static {v9, v10, v11, v6}, LI1/b;->a(JFLO1/c;)F

    move-result v22

    .line 296
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_75

    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_75

    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->isNaN(F)Z

    move-result v9

    if-nez v9, :cond_75

    .line 297
    new-instance v18, LJ1/b;

    iget v9, v8, Lz1/i;->e:F

    iget-object v10, v8, Lz1/i;->f:LX0/f;

    iget-object v8, v8, Lz1/i;->a:Lz1/l;

    move-object/from16 v25, v6

    move-object/from16 v19, v8

    move/from16 v23, v9

    move-object/from16 v24, v10

    invoke-direct/range {v18 .. v26}, LJ1/b;-><init>(Lz1/l;FFFFLX0/f;LO1/c;F)V

    move-object/from16 v6, v18

    move-object/from16 v21, v25

    .line 298
    iget v8, v4, Lz1/c$d;->b:I

    iget v4, v4, Lz1/c$d;->c:I

    invoke-static {v7, v6, v8, v4}, LI1/b;->f(Landroid/text/Spannable;Ljava/lang/Object;II)V

    goto :goto_4a

    :cond_75
    move-object/from16 v21, v6

    :goto_4a
    const/16 v16, 0x1

    goto :goto_4b

    :cond_76
    move-object/from16 v21, v6

    move/from16 v11, v29

    goto :goto_4a

    :goto_4b
    add-int/lit8 v15, v15, 0x1

    move/from16 v29, v11

    move-object/from16 v6, v21

    goto :goto_48

    :cond_77
    move-object/from16 v21, v6

    .line 299
    move-object v2, v5

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v15, 0x0

    :goto_4c
    if-ge v15, v2, :cond_84

    .line 300
    invoke-interface {v5, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    .line 301
    check-cast v3, Lz1/c$d;

    .line 302
    iget-object v4, v3, Lz1/c$d;->a:Ljava/lang/Object;

    .line 303
    check-cast v4, Lz1/A;

    .line 304
    iget v6, v3, Lz1/c$d;->b:I

    iget v3, v3, Lz1/c$d;->c:I

    const-class v8, LR2/i;

    invoke-interface {v7, v6, v3, v8}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v8

    .line 305
    array-length v9, v8

    const/4 v10, 0x0

    :goto_4d
    if-ge v10, v9, :cond_78

    aget-object v11, v8, v10

    check-cast v11, LR2/i;

    .line 306
    invoke-interface {v7, v11}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    const/16 v16, 0x1

    add-int/lit8 v10, v10, 0x1

    goto :goto_4d

    .line 307
    :cond_78
    new-instance v18, LC1/i;

    .line 308
    iget-wide v8, v4, Lz1/A;->a:J

    .line 309
    invoke-static {v8, v9}, LO1/p;->c(J)F

    move-result v19

    .line 310
    iget-wide v8, v4, Lz1/A;->a:J

    invoke-static {v8, v9}, LO1/p;->b(J)J

    move-result-wide v8

    const-wide v13, 0x100000000L

    .line 311
    invoke-static {v8, v9, v13, v14}, LO1/r;->a(JJ)Z

    move-result v10

    if-eqz v10, :cond_79

    const-wide v10, 0x200000000L

    const/16 v20, 0x0

    goto :goto_4e

    :cond_79
    const-wide v10, 0x200000000L

    .line 312
    invoke-static {v8, v9, v10, v11}, LO1/r;->a(JJ)Z

    move-result v8

    if-eqz v8, :cond_7a

    const/16 v20, 0x1

    goto :goto_4e

    :cond_7a
    const/16 v20, 0x2

    .line 313
    :goto_4e
    iget-wide v8, v4, Lz1/A;->b:J

    move-object/from16 v23, v21

    invoke-static {v8, v9}, LO1/p;->c(J)F

    move-result v21

    .line 314
    invoke-static {v8, v9}, LO1/p;->b(J)J

    move-result-wide v8

    .line 315
    invoke-static {v8, v9, v13, v14}, LO1/r;->a(JJ)Z

    move-result v12

    if-eqz v12, :cond_7b

    const/16 v22, 0x0

    goto :goto_4f

    .line 316
    :cond_7b
    invoke-static {v8, v9, v10, v11}, LO1/r;->a(JJ)Z

    move-result v8

    if-eqz v8, :cond_7c

    const/16 v22, 0x1

    goto :goto_4f

    :cond_7c
    const/16 v22, 0x2

    .line 317
    :goto_4f
    iget v4, v4, Lz1/A;->c:I

    const/4 v8, 0x1

    if-ne v4, v8, :cond_7d

    const/4 v8, 0x2

    const/4 v9, 0x3

    const/4 v12, 0x4

    const/16 v24, 0x0

    goto :goto_50

    :cond_7d
    const/4 v8, 0x2

    if-ne v4, v8, :cond_7e

    const/4 v9, 0x3

    const/4 v12, 0x4

    const/16 v24, 0x1

    goto :goto_50

    :cond_7e
    const/4 v9, 0x3

    if-ne v4, v9, :cond_7f

    move/from16 v24, v8

    const/4 v12, 0x4

    goto :goto_50

    :cond_7f
    const/4 v12, 0x4

    if-ne v4, v12, :cond_80

    move/from16 v24, v9

    goto :goto_50

    :cond_80
    const/4 v1, 0x5

    if-ne v4, v1, :cond_81

    move/from16 v24, v12

    goto :goto_50

    :cond_81
    const/4 v1, 0x6

    if-ne v4, v1, :cond_82

    const/16 v24, 0x5

    goto :goto_50

    :cond_82
    const/4 v1, 0x7

    if-ne v4, v1, :cond_83

    const/16 v24, 0x6

    .line 318
    :goto_50
    invoke-direct/range {v18 .. v24}, LC1/i;-><init>(FIFILO1/c;I)V

    move-object/from16 v1, v18

    move-object/from16 v21, v23

    const/16 v4, 0x21

    .line 319
    invoke-interface {v7, v1, v6, v3, v4}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    const/16 v16, 0x1

    add-int/lit8 v15, v15, 0x1

    goto/16 :goto_4c

    .line 320
    :cond_83
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 321
    const-string v1, "Invalid PlaceholderVerticalAlign"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 322
    :cond_84
    :goto_51
    iput-object v7, v0, LH1/d;->h:Ljava/lang/CharSequence;

    .line 323
    new-instance v1, LA1/q;

    iget-object v2, v0, LH1/d;->g:LH1/g;

    iget v3, v0, LH1/d;->l:I

    invoke-direct {v1, v7, v2, v3}, LA1/q;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    iput-object v1, v0, LH1/d;->i:LA1/q;

    return-void

    .line 324
    :cond_85
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Array is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 325
    :cond_86
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 326
    const-string v1, "Invalid TextDirection."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, LH1/d;->j:LH1/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LH1/o;->a()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_4

    .line 13
    .line 14
    iget-boolean v0, p0, LH1/d;->k:Z

    .line 15
    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    iget-object p0, p0, LH1/d;->b:Lz1/X;

    .line 19
    .line 20
    invoke-static {p0}, LH1/e;->a(Lz1/X;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    sget-object p0, LH1/k;->a:LH1/i;

    .line 27
    .line 28
    sget-object p0, LH1/k;->a:LH1/i;

    .line 29
    .line 30
    iget-object v0, p0, LH1/i;->a:Lz0/D1;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-static {}, Landroidx/emoji2/text/c;->d()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, LH1/i;->a()Lz0/D1;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, LH1/i;->a:Lz0/D1;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    sget-object v0, LH1/l;->a:LH1/m;

    .line 49
    .line 50
    :goto_1
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    return v1

    .line 64
    :cond_4
    :goto_2
    const/4 p0, 0x1

    .line 65
    return p0
.end method

.method public final b()F
    .locals 0

    .line 1
    iget-object p0, p0, LH1/d;->i:LA1/q;

    .line 2
    .line 3
    invoke-virtual {p0}, LA1/q;->c()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()F
    .locals 9

    .line 1
    iget-object p0, p0, LH1/d;->i:LA1/q;

    .line 2
    .line 3
    iget v0, p0, LA1/q;->e:F

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget p0, p0, LA1/q;->e:F

    .line 12
    .line 13
    return p0

    .line 14
    :cond_0
    iget-object v0, p0, LA1/q;->b:Landroid/text/TextPaint;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Ljava/text/BreakIterator;->getLineInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, LA1/l;

    .line 25
    .line 26
    iget-object v3, p0, LA1/q;->a:Ljava/lang/CharSequence;

    .line 27
    .line 28
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-direct {v2, v4, v3}, LA1/l;-><init>(ILjava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/text/BreakIterator;->setText(Ljava/text/CharacterIterator;)V

    .line 36
    .line 37
    .line 38
    new-instance v2, Ljava/util/PriorityQueue;

    .line 39
    .line 40
    new-instance v3, LA1/p;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    const/16 v4, 0xa

    .line 46
    .line 47
    invoke-direct {v2, v4, v3}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/text/BreakIterator;->next()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/4 v5, 0x0

    .line 55
    :goto_0
    const/4 v6, -0x1

    .line 56
    if-eq v3, v6, :cond_3

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->size()I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-ge v6, v4, :cond_1

    .line 63
    .line 64
    new-instance v6, Lkotlin/Pair;

    .line 65
    .line 66
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-direct {v6, v5, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v6}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    check-cast v6, Lkotlin/Pair;

    .line 86
    .line 87
    if-eqz v6, :cond_2

    .line 88
    .line 89
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    check-cast v7, Ljava/lang/Number;

    .line 94
    .line 95
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Ljava/lang/Number;

    .line 104
    .line 105
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    sub-int/2addr v7, v6

    .line 110
    sub-int v6, v3, v5

    .line 111
    .line 112
    if-ge v7, v6, :cond_2

    .line 113
    .line 114
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    new-instance v6, Lkotlin/Pair;

    .line 118
    .line 119
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    invoke-direct {v6, v5, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, v6}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    :cond_2
    :goto_1
    invoke-virtual {v1}, Ljava/text/BreakIterator;->next()I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    move v8, v5

    .line 138
    move v5, v3

    .line 139
    move v3, v8

    .line 140
    goto :goto_0

    .line 141
    :cond_3
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_4

    .line 146
    .line 147
    const/4 v0, 0x0

    .line 148
    goto :goto_3

    .line 149
    :cond_4
    invoke-virtual {v2}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-eqz v2, :cond_6

    .line 158
    .line 159
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    check-cast v2, Lkotlin/Pair;

    .line 164
    .line 165
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Ljava/lang/Number;

    .line 170
    .line 171
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Ljava/lang/Number;

    .line 180
    .line 181
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    invoke-virtual {p0}, LA1/q;->b()Ljava/lang/CharSequence;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-static {v4, v3, v2, v0}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;IILandroid/text/TextPaint;)F

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-eqz v3, :cond_5

    .line 198
    .line 199
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    check-cast v3, Lkotlin/Pair;

    .line 204
    .line 205
    invoke-virtual {v3}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    check-cast v4, Ljava/lang/Number;

    .line 210
    .line 211
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-virtual {v3}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    check-cast v3, Ljava/lang/Number;

    .line 220
    .line 221
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    invoke-virtual {p0}, LA1/q;->b()Ljava/lang/CharSequence;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    invoke-static {v5, v4, v3, v0}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;IILandroid/text/TextPaint;)F

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    goto :goto_2

    .line 238
    :cond_5
    move v0, v2

    .line 239
    :goto_3
    iput v0, p0, LA1/q;->e:F

    .line 240
    .line 241
    return v0

    .line 242
    :cond_6
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 243
    .line 244
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 245
    .line 246
    .line 247
    throw p0
.end method
