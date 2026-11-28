.class public Lz/h;
.super Lz/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz/h$a;
    }
.end annotation


# static fields
.field public static final Q:Ljava/lang/String; = "KeyCycle"

.field public static final R:Ljava/lang/String; = "KeyCycle"

.field public static final S:I = 0x4


# instance fields
.field public A:I

.field public B:F

.field public C:F

.field public D:F

.field public E:I

.field public F:F

.field public G:F

.field public H:F

.field public I:F

.field public J:F

.field public K:F

.field public L:F

.field public M:F

.field public N:F

.field public O:F

.field public P:F

.field public y:Ljava/lang/String;

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lz/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lz/h;->y:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lz/h;->z:I

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, Lz/h;->A:I

    .line 12
    .line 13
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 14
    .line 15
    iput v1, p0, Lz/h;->B:F

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    iput v2, p0, Lz/h;->C:F

    .line 19
    .line 20
    iput v1, p0, Lz/h;->D:F

    .line 21
    .line 22
    iput v0, p0, Lz/h;->E:I

    .line 23
    .line 24
    iput v1, p0, Lz/h;->F:F

    .line 25
    .line 26
    iput v1, p0, Lz/h;->G:F

    .line 27
    .line 28
    iput v1, p0, Lz/h;->H:F

    .line 29
    .line 30
    iput v1, p0, Lz/h;->I:F

    .line 31
    .line 32
    iput v1, p0, Lz/h;->J:F

    .line 33
    .line 34
    iput v1, p0, Lz/h;->K:F

    .line 35
    .line 36
    iput v1, p0, Lz/h;->L:F

    .line 37
    .line 38
    iput v1, p0, Lz/h;->M:F

    .line 39
    .line 40
    iput v1, p0, Lz/h;->N:F

    .line 41
    .line 42
    iput v1, p0, Lz/h;->O:F

    .line 43
    .line 44
    iput v1, p0, Lz/h;->P:F

    .line 45
    .line 46
    const/4 v0, 0x4

    .line 47
    iput v0, p0, Lz/e;->d:I

    .line 48
    .line 49
    new-instance v0, Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lz/e;->e:Ljava/util/HashMap;

    .line 55
    .line 56
    return-void
.end method

.method public static synthetic A(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->D:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic B(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->D:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic C(Lz/h;)I
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->z:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic D(Lz/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->z:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic E(Lz/h;)I
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->A:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic F(Lz/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->A:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic G(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->B:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic H(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->B:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic I(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->C:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic J(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->C:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic K(Lz/h;)I
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->E:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic L(Lz/h;I)I
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->E:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic M(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->F:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic N(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->F:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic O(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->G:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic P(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->G:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic Q(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->H:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic R(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->H:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic j(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->J:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->J:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic l(Lz/h;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lz/h;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic m(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->K:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic n(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->K:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic o(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->I:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic p(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->I:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic q(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->L:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic r(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->L:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic s(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->M:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic t(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->M:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->N:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic v(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->N:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic w(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->O:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic x(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->O:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y(Lz/h;)F
    .locals 0

    .line 1
    iget p0, p0, Lz/h;->P:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z(Lz/h;F)F
    .locals 0

    .line 1
    iput p1, p0, Lz/h;->P:F

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public S(Ljava/util/HashMap;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lz/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ljava/lang/String;

    .line 24
    .line 25
    const-string v4, "CUSTOM"

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/4 v4, 0x7

    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iget-object v5, v0, Lz/e;->e:Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    move-object v12, v4

    .line 45
    check-cast v12, Landroidx/constraintlayout/widget/a;

    .line 46
    .line 47
    if-eqz v12, :cond_1

    .line 48
    .line 49
    invoke-virtual {v12}, Landroidx/constraintlayout/widget/a;->d()Landroidx/constraintlayout/widget/a$b;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    sget-object v5, Landroidx/constraintlayout/widget/a$b;->b:Landroidx/constraintlayout/widget/a$b;

    .line 54
    .line 55
    if-ne v4, v5, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    move-object v5, v4

    .line 62
    check-cast v5, Lz/i;

    .line 63
    .line 64
    iget v6, v0, Lz/e;->a:I

    .line 65
    .line 66
    iget v7, v0, Lz/h;->A:I

    .line 67
    .line 68
    iget v8, v0, Lz/h;->E:I

    .line 69
    .line 70
    iget v9, v0, Lz/h;->B:F

    .line 71
    .line 72
    iget v10, v0, Lz/h;->C:F

    .line 73
    .line 74
    invoke-virtual {v12}, Landroidx/constraintlayout/widget/a;->e()F

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    invoke-virtual/range {v5 .. v12}, Lz/i;->f(IIIFFFLandroidx/constraintlayout/widget/a;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    invoke-virtual {v0, v3}, Lz/h;->T(Ljava/lang/String;)F

    .line 82
    .line 83
    .line 84
    move-result v19

    .line 85
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->isNaN(F)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-nez v4, :cond_0

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    move-object v13, v3

    .line 96
    check-cast v13, Lz/i;

    .line 97
    .line 98
    iget v14, v0, Lz/e;->a:I

    .line 99
    .line 100
    iget v15, v0, Lz/h;->A:I

    .line 101
    .line 102
    iget v3, v0, Lz/h;->E:I

    .line 103
    .line 104
    iget v4, v0, Lz/h;->B:F

    .line 105
    .line 106
    iget v5, v0, Lz/h;->C:F

    .line 107
    .line 108
    move/from16 v16, v3

    .line 109
    .line 110
    move/from16 v17, v4

    .line 111
    .line 112
    move/from16 v18, v5

    .line 113
    .line 114
    invoke-virtual/range {v13 .. v19}, Lz/i;->e(IIIFFF)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    return-void
.end method

.method public T(Ljava/lang/String;)F
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :sswitch_0
    const-string v0, "waveOffset"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const/16 v1, 0xc

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "alpha"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    const/16 v1, 0xb

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_2
    const-string v0, "transitionPathRotate"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const/16 v1, 0xa

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_3
    const-string v0, "elevation"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    const/16 v1, 0x9

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_4
    const-string v0, "rotation"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_4
    const/16 v1, 0x8

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :sswitch_5
    const-string v0, "scaleY"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    const/4 v1, 0x7

    .line 94
    goto :goto_0

    .line 95
    :sswitch_6
    const-string v0, "scaleX"

    .line 96
    .line 97
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_6

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_6
    const/4 v1, 0x6

    .line 105
    goto :goto_0

    .line 106
    :sswitch_7
    const-string v0, "progress"

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_7

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_7
    const/4 v1, 0x5

    .line 116
    goto :goto_0

    .line 117
    :sswitch_8
    const-string v0, "translationZ"

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_8

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_8
    const/4 v1, 0x4

    .line 127
    goto :goto_0

    .line 128
    :sswitch_9
    const-string v0, "translationY"

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_9

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_9
    const/4 v1, 0x3

    .line 138
    goto :goto_0

    .line 139
    :sswitch_a
    const-string v0, "translationX"

    .line 140
    .line 141
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_a

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_a
    const/4 v1, 0x2

    .line 149
    goto :goto_0

    .line 150
    :sswitch_b
    const-string v0, "rotationY"

    .line 151
    .line 152
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_b

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_b
    const/4 v1, 0x1

    .line 160
    goto :goto_0

    .line 161
    :sswitch_c
    const-string v0, "rotationX"

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-nez v0, :cond_c

    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_c
    const/4 v1, 0x0

    .line 171
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 172
    .line 173
    .line 174
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v1, "  UNKNOWN  "

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    const-string v0, "WARNING! KeyCycle"

    .line 192
    .line 193
    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 194
    .line 195
    .line 196
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 197
    .line 198
    return p1

    .line 199
    :pswitch_0
    iget p1, p0, Lz/h;->C:F

    .line 200
    .line 201
    return p1

    .line 202
    :pswitch_1
    iget p1, p0, Lz/h;->F:F

    .line 203
    .line 204
    return p1

    .line 205
    :pswitch_2
    iget p1, p0, Lz/h;->I:F

    .line 206
    .line 207
    return p1

    .line 208
    :pswitch_3
    iget p1, p0, Lz/h;->G:F

    .line 209
    .line 210
    return p1

    .line 211
    :pswitch_4
    iget p1, p0, Lz/h;->H:F

    .line 212
    .line 213
    return p1

    .line 214
    :pswitch_5
    iget p1, p0, Lz/h;->M:F

    .line 215
    .line 216
    return p1

    .line 217
    :pswitch_6
    iget p1, p0, Lz/h;->L:F

    .line 218
    .line 219
    return p1

    .line 220
    :pswitch_7
    iget p1, p0, Lz/h;->D:F

    .line 221
    .line 222
    return p1

    .line 223
    :pswitch_8
    iget p1, p0, Lz/h;->P:F

    .line 224
    .line 225
    return p1

    .line 226
    :pswitch_9
    iget p1, p0, Lz/h;->O:F

    .line 227
    .line 228
    return p1

    .line 229
    :pswitch_a
    iget p1, p0, Lz/h;->N:F

    .line 230
    .line 231
    return p1

    .line 232
    :pswitch_b
    iget p1, p0, Lz/h;->K:F

    .line 233
    .line 234
    return p1

    .line 235
    :pswitch_c
    iget p1, p0, Lz/h;->J:F

    .line 236
    .line 237
    return p1

    .line 238
    nop

    .line 239
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_c
        -0x4a771f65 -> :sswitch_b
        -0x490b9c39 -> :sswitch_a
        -0x490b9c38 -> :sswitch_9
        -0x490b9c37 -> :sswitch_8
        -0x3bab3dd3 -> :sswitch_7
        -0x3621dfb2 -> :sswitch_6
        -0x3621dfb1 -> :sswitch_5
        -0x266f082 -> :sswitch_4
        -0x42d1a3 -> :sswitch_3
        0x2382115 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x94e04ec -> :sswitch_0
    .end sparse-switch

    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    :pswitch_data_0
    .packed-switch 0x0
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

.method public a(Ljava/util/HashMap;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lz/t;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "add "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " values"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "KeyCycle"

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    invoke-static {v1, v0, v2}, Lz/c;->m(Ljava/lang/String;Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_d

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lz/t;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    const/4 v5, -0x1

    .line 67
    sparse-switch v4, :sswitch_data_0

    .line 68
    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :sswitch_0
    const-string v4, "waveOffset"

    .line 73
    .line 74
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_0

    .line 79
    .line 80
    goto/16 :goto_1

    .line 81
    .line 82
    :cond_0
    const/16 v5, 0xc

    .line 83
    .line 84
    goto/16 :goto_1

    .line 85
    .line 86
    :sswitch_1
    const-string v4, "alpha"

    .line 87
    .line 88
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-nez v4, :cond_1

    .line 93
    .line 94
    goto/16 :goto_1

    .line 95
    .line 96
    :cond_1
    const/16 v5, 0xb

    .line 97
    .line 98
    goto/16 :goto_1

    .line 99
    .line 100
    :sswitch_2
    const-string v4, "transitionPathRotate"

    .line 101
    .line 102
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_2

    .line 107
    .line 108
    goto/16 :goto_1

    .line 109
    .line 110
    :cond_2
    const/16 v5, 0xa

    .line 111
    .line 112
    goto/16 :goto_1

    .line 113
    .line 114
    :sswitch_3
    const-string v4, "elevation"

    .line 115
    .line 116
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-nez v4, :cond_3

    .line 121
    .line 122
    goto/16 :goto_1

    .line 123
    .line 124
    :cond_3
    const/16 v5, 0x9

    .line 125
    .line 126
    goto/16 :goto_1

    .line 127
    .line 128
    :sswitch_4
    const-string v4, "rotation"

    .line 129
    .line 130
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-nez v4, :cond_4

    .line 135
    .line 136
    goto/16 :goto_1

    .line 137
    .line 138
    :cond_4
    const/16 v5, 0x8

    .line 139
    .line 140
    goto/16 :goto_1

    .line 141
    .line 142
    :sswitch_5
    const-string v4, "scaleY"

    .line 143
    .line 144
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    if-nez v4, :cond_5

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_5
    const/4 v5, 0x7

    .line 152
    goto :goto_1

    .line 153
    :sswitch_6
    const-string v4, "scaleX"

    .line 154
    .line 155
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-nez v4, :cond_6

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_6
    const/4 v5, 0x6

    .line 163
    goto :goto_1

    .line 164
    :sswitch_7
    const-string v4, "progress"

    .line 165
    .line 166
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-nez v4, :cond_7

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_7
    const/4 v5, 0x5

    .line 174
    goto :goto_1

    .line 175
    :sswitch_8
    const-string v4, "translationZ"

    .line 176
    .line 177
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-nez v4, :cond_8

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_8
    const/4 v5, 0x4

    .line 185
    goto :goto_1

    .line 186
    :sswitch_9
    const-string v4, "translationY"

    .line 187
    .line 188
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    if-nez v4, :cond_9

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_9
    const/4 v5, 0x3

    .line 196
    goto :goto_1

    .line 197
    :sswitch_a
    const-string v4, "translationX"

    .line 198
    .line 199
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-nez v4, :cond_a

    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_a
    const/4 v5, 0x2

    .line 207
    goto :goto_1

    .line 208
    :sswitch_b
    const-string v4, "rotationY"

    .line 209
    .line 210
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    if-nez v4, :cond_b

    .line 215
    .line 216
    goto :goto_1

    .line 217
    :cond_b
    const/4 v5, 0x1

    .line 218
    goto :goto_1

    .line 219
    :sswitch_c
    const-string v4, "rotationX"

    .line 220
    .line 221
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    if-nez v4, :cond_c

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_c
    const/4 v5, 0x0

    .line 229
    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 230
    .line 231
    .line 232
    new-instance v3, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    const-string v4, "  UNKNOWN  "

    .line 238
    .line 239
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    const-string v3, "WARNING KeyCycle"

    .line 250
    .line 251
    invoke-static {v3, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 252
    .line 253
    .line 254
    goto/16 :goto_0

    .line 255
    .line 256
    :pswitch_0
    iget v1, p0, Lz/e;->a:I

    .line 257
    .line 258
    iget v4, p0, Lz/h;->C:F

    .line 259
    .line 260
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_0

    .line 264
    .line 265
    :pswitch_1
    iget v1, p0, Lz/e;->a:I

    .line 266
    .line 267
    iget v4, p0, Lz/h;->F:F

    .line 268
    .line 269
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :pswitch_2
    iget v1, p0, Lz/e;->a:I

    .line 275
    .line 276
    iget v4, p0, Lz/h;->I:F

    .line 277
    .line 278
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 279
    .line 280
    .line 281
    goto/16 :goto_0

    .line 282
    .line 283
    :pswitch_3
    iget v1, p0, Lz/e;->a:I

    .line 284
    .line 285
    iget v4, p0, Lz/h;->G:F

    .line 286
    .line 287
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_0

    .line 291
    .line 292
    :pswitch_4
    iget v1, p0, Lz/e;->a:I

    .line 293
    .line 294
    iget v4, p0, Lz/h;->H:F

    .line 295
    .line 296
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_0

    .line 300
    .line 301
    :pswitch_5
    iget v1, p0, Lz/e;->a:I

    .line 302
    .line 303
    iget v4, p0, Lz/h;->M:F

    .line 304
    .line 305
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 306
    .line 307
    .line 308
    goto/16 :goto_0

    .line 309
    .line 310
    :pswitch_6
    iget v1, p0, Lz/e;->a:I

    .line 311
    .line 312
    iget v4, p0, Lz/h;->L:F

    .line 313
    .line 314
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 315
    .line 316
    .line 317
    goto/16 :goto_0

    .line 318
    .line 319
    :pswitch_7
    iget v1, p0, Lz/e;->a:I

    .line 320
    .line 321
    iget v4, p0, Lz/h;->D:F

    .line 322
    .line 323
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_0

    .line 327
    .line 328
    :pswitch_8
    iget v1, p0, Lz/e;->a:I

    .line 329
    .line 330
    iget v4, p0, Lz/h;->P:F

    .line 331
    .line 332
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 333
    .line 334
    .line 335
    goto/16 :goto_0

    .line 336
    .line 337
    :pswitch_9
    iget v1, p0, Lz/e;->a:I

    .line 338
    .line 339
    iget v4, p0, Lz/h;->O:F

    .line 340
    .line 341
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 342
    .line 343
    .line 344
    goto/16 :goto_0

    .line 345
    .line 346
    :pswitch_a
    iget v1, p0, Lz/e;->a:I

    .line 347
    .line 348
    iget v4, p0, Lz/h;->N:F

    .line 349
    .line 350
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 351
    .line 352
    .line 353
    goto/16 :goto_0

    .line 354
    .line 355
    :pswitch_b
    iget v1, p0, Lz/e;->a:I

    .line 356
    .line 357
    iget v4, p0, Lz/h;->K:F

    .line 358
    .line 359
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 360
    .line 361
    .line 362
    goto/16 :goto_0

    .line 363
    .line 364
    :pswitch_c
    iget v1, p0, Lz/e;->a:I

    .line 365
    .line 366
    iget v4, p0, Lz/h;->J:F

    .line 367
    .line 368
    invoke-virtual {v3, v1, v4}, Lz/t;->f(IF)V

    .line 369
    .line 370
    .line 371
    goto/16 :goto_0

    .line 372
    .line 373
    :cond_d
    return-void

    .line 374
    nop

    .line 375
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_c
        -0x4a771f65 -> :sswitch_b
        -0x490b9c39 -> :sswitch_a
        -0x490b9c38 -> :sswitch_9
        -0x490b9c37 -> :sswitch_8
        -0x3bab3dd3 -> :sswitch_7
        -0x3621dfb2 -> :sswitch_6
        -0x3621dfb1 -> :sswitch_5
        -0x266f082 -> :sswitch_4
        -0x42d1a3 -> :sswitch_3
        0x2382115 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x94e04ec -> :sswitch_0
    .end sparse-switch

    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    :pswitch_data_0
    .packed-switch 0x0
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

.method public b(Ljava/util/HashSet;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lz/h;->F:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "alpha"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lz/h;->G:F

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-string v0, "elevation"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    :cond_1
    iget v0, p0, Lz/h;->H:F

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    const-string v0, "rotation"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_2
    iget v0, p0, Lz/h;->J:F

    .line 41
    .line 42
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    const-string v0, "rotationX"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_3
    iget v0, p0, Lz/h;->K:F

    .line 54
    .line 55
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    const-string v0, "rotationY"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :cond_4
    iget v0, p0, Lz/h;->L:F

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_5

    .line 73
    .line 74
    const-string v0, "scaleX"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :cond_5
    iget v0, p0, Lz/h;->M:F

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_6

    .line 86
    .line 87
    const-string v0, "scaleY"

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    :cond_6
    iget v0, p0, Lz/h;->I:F

    .line 93
    .line 94
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_7

    .line 99
    .line 100
    const-string v0, "transitionPathRotate"

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    :cond_7
    iget v0, p0, Lz/h;->N:F

    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_8

    .line 112
    .line 113
    const-string v0, "translationX"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_8
    iget v0, p0, Lz/h;->O:F

    .line 119
    .line 120
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_9

    .line 125
    .line 126
    const-string v0, "translationY"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_9
    iget v0, p0, Lz/h;->P:F

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_a

    .line 138
    .line 139
    const-string v0, "translationZ"

    .line 140
    .line 141
    invoke-virtual {p1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :cond_a
    iget-object v0, p0, Lz/e;->e:Ljava/util/HashMap;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-lez v0, :cond_b

    .line 151
    .line 152
    iget-object v0, p0, Lz/e;->e:Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-eqz v1, :cond_b

    .line 167
    .line 168
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Ljava/lang/String;

    .line 173
    .line 174
    new-instance v2, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v3, "CUSTOM,"

    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_b
    return-void
.end method

.method public c(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/R$styleable;->KeyCycle:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lz/h$a;->a(Lz/h;Landroid/content/res/TypedArray;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :sswitch_0
    const-string v0, "mTranslationZ"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const/16 v1, 0xf

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "curveFit"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    const/16 v1, 0xe

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_2
    const-string v0, "wavePeriod"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const/16 v1, 0xd

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_3
    const-string v0, "waveOffset"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    const/16 v1, 0xc

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_4
    const-string v0, "alpha"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_4

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_4
    const/16 v1, 0xb

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :sswitch_5
    const-string v0, "transitionPathRotate"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_5

    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :cond_5
    const/16 v1, 0xa

    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :sswitch_6
    const-string v0, "elevation"

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_6

    .line 105
    .line 106
    goto/16 :goto_0

    .line 107
    .line 108
    :cond_6
    const/16 v1, 0x9

    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :sswitch_7
    const-string v0, "rotation"

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_7

    .line 119
    .line 120
    goto/16 :goto_0

    .line 121
    .line 122
    :cond_7
    const/16 v1, 0x8

    .line 123
    .line 124
    goto/16 :goto_0

    .line 125
    .line 126
    :sswitch_8
    const-string v0, "scaleY"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-nez p1, :cond_8

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_8
    const/4 v1, 0x7

    .line 136
    goto :goto_0

    .line 137
    :sswitch_9
    const-string v0, "scaleX"

    .line 138
    .line 139
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-nez p1, :cond_9

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_9
    const/4 v1, 0x6

    .line 147
    goto :goto_0

    .line 148
    :sswitch_a
    const-string v0, "progress"

    .line 149
    .line 150
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_a

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_a
    const/4 v1, 0x5

    .line 158
    goto :goto_0

    .line 159
    :sswitch_b
    const-string v0, "translationY"

    .line 160
    .line 161
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    if-nez p1, :cond_b

    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_b
    const/4 v1, 0x4

    .line 169
    goto :goto_0

    .line 170
    :sswitch_c
    const-string v0, "translationX"

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_c

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_c
    const/4 v1, 0x3

    .line 180
    goto :goto_0

    .line 181
    :sswitch_d
    const-string v0, "rotationY"

    .line 182
    .line 183
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-nez p1, :cond_d

    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_d
    const/4 v1, 0x2

    .line 191
    goto :goto_0

    .line 192
    :sswitch_e
    const-string v0, "rotationX"

    .line 193
    .line 194
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-nez p1, :cond_e

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_e
    const/4 v1, 0x1

    .line 202
    goto :goto_0

    .line 203
    :sswitch_f
    const-string v0, "transitionEasing"

    .line 204
    .line 205
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-nez p1, :cond_f

    .line 210
    .line 211
    goto :goto_0

    .line 212
    :cond_f
    const/4 v1, 0x0

    .line 213
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 214
    .line 215
    .line 216
    goto/16 :goto_1

    .line 217
    .line 218
    :pswitch_0
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    iput p1, p0, Lz/h;->P:F

    .line 223
    .line 224
    goto/16 :goto_1

    .line 225
    .line 226
    :pswitch_1
    invoke-virtual {p0, p2}, Lz/e;->i(Ljava/lang/Object;)I

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    iput p1, p0, Lz/h;->z:I

    .line 231
    .line 232
    goto :goto_1

    .line 233
    :pswitch_2
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    iput p1, p0, Lz/h;->B:F

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :pswitch_3
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    iput p1, p0, Lz/h;->C:F

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :pswitch_4
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    iput p1, p0, Lz/h;->F:F

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :pswitch_5
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    iput p1, p0, Lz/h;->I:F

    .line 259
    .line 260
    goto :goto_1

    .line 261
    :pswitch_6
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 262
    .line 263
    .line 264
    move-result p1

    .line 265
    iput p1, p0, Lz/h;->G:F

    .line 266
    .line 267
    goto :goto_1

    .line 268
    :pswitch_7
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    iput p1, p0, Lz/h;->H:F

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :pswitch_8
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    iput p1, p0, Lz/h;->M:F

    .line 280
    .line 281
    goto :goto_1

    .line 282
    :pswitch_9
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 283
    .line 284
    .line 285
    move-result p1

    .line 286
    iput p1, p0, Lz/h;->L:F

    .line 287
    .line 288
    goto :goto_1

    .line 289
    :pswitch_a
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    iput p1, p0, Lz/h;->D:F

    .line 294
    .line 295
    goto :goto_1

    .line 296
    :pswitch_b
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    iput p1, p0, Lz/h;->O:F

    .line 301
    .line 302
    goto :goto_1

    .line 303
    :pswitch_c
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    iput p1, p0, Lz/h;->N:F

    .line 308
    .line 309
    goto :goto_1

    .line 310
    :pswitch_d
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 311
    .line 312
    .line 313
    move-result p1

    .line 314
    iput p1, p0, Lz/h;->K:F

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :pswitch_e
    invoke-virtual {p0, p2}, Lz/e;->h(Ljava/lang/Object;)F

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    iput p1, p0, Lz/h;->J:F

    .line 322
    .line 323
    goto :goto_1

    .line 324
    :pswitch_f
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    iput-object p1, p0, Lz/h;->y:Ljava/lang/String;

    .line 329
    .line 330
    :goto_1
    return-void

    .line 331
    :sswitch_data_0
    .sparse-switch
        -0x6c0d7d20 -> :sswitch_f
        -0x4a771f66 -> :sswitch_e
        -0x4a771f65 -> :sswitch_d
        -0x490b9c39 -> :sswitch_c
        -0x490b9c38 -> :sswitch_b
        -0x3bab3dd3 -> :sswitch_a
        -0x3621dfb2 -> :sswitch_9
        -0x3621dfb1 -> :sswitch_8
        -0x266f082 -> :sswitch_7
        -0x42d1a3 -> :sswitch_6
        0x2382115 -> :sswitch_5
        0x589b15e -> :sswitch_4
        0x94e04ec -> :sswitch_3
        0xafa161a -> :sswitch_2
        0x2283b8a2 -> :sswitch_1
        0x4e897cd6 -> :sswitch_0
    .end sparse-switch

    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    :pswitch_data_0
    .packed-switch 0x0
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
