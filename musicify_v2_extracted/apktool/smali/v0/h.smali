.class public abstract Lv0/h;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/r;
.implements Lo1/A;


# instance fields
.field public final L:LQ/k;

.field public final M:Z

.field public final Q:F

.field public final T:LV0/C;

.field public final U:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lv0/b;",
            ">;"
        }
    .end annotation
.end field

.field public V:Lv0/k;

.field public W:F

.field public X:J

.field public Y:Z

.field public final Z:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "LQ/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQ/k;ZFLV0/C;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv0/h;->L:LQ/k;

    .line 5
    .line 6
    iput-boolean p2, p0, Lv0/h;->M:Z

    .line 7
    .line 8
    iput p3, p0, Lv0/h;->Q:F

    .line 9
    .line 10
    iput-object p4, p0, Lv0/h;->T:LV0/C;

    .line 11
    .line 12
    iput-object p5, p0, Lv0/h;->U:Loi/a;

    .line 13
    .line 14
    const-wide/16 p1, 0x0

    .line 15
    .line 16
    iput-wide p1, p0, Lv0/h;->X:J

    .line 17
    .line 18
    new-instance p1, LF/H;

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-direct {p1, p2}, LF/H;-><init>(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lv0/h;->Z:LF/H;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final f(J)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lv0/h;->Y:Z

    .line 3
    .line 4
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v1, v1, Lo1/E;->b0:LO1/c;

    .line 9
    .line 10
    invoke-static {p1, p2}, LO1/m;->c(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p1

    .line 14
    iput-wide p1, p0, Lv0/h;->X:J

    .line 15
    .line 16
    iget p1, p0, Lv0/h;->Q:F

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    iget-wide p1, p0, Lv0/h;->X:J

    .line 25
    .line 26
    sget v2, Lv0/c;->a:F

    .line 27
    .line 28
    invoke-static {p1, p2}, LU0/f;->d(J)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {p1, p2}, LU0/f;->b(J)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    int-to-long v2, p2

    .line 41
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    int-to-long p1, p1

    .line 46
    const/16 v4, 0x20

    .line 47
    .line 48
    shl-long/2addr v2, v4

    .line 49
    const-wide v4, 0xffffffffL

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    and-long/2addr p1, v4

    .line 55
    or-long/2addr p1, v2

    .line 56
    invoke-static {p1, p2}, LU0/c;->c(J)F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    const/high16 p2, 0x40000000    # 2.0f

    .line 61
    .line 62
    div-float/2addr p1, p2

    .line 63
    iget-boolean p2, p0, Lv0/h;->M:Z

    .line 64
    .line 65
    if-eqz p2, :cond_1

    .line 66
    .line 67
    sget p2, Lv0/c;->a:F

    .line 68
    .line 69
    invoke-interface {v1, p2}, LO1/c;->A1(F)F

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    add-float/2addr p1, p2

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    invoke-interface {v1, p1}, LO1/c;->A1(F)F

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    :cond_1
    :goto_0
    iput p1, p0, Lv0/h;->W:F

    .line 80
    .line 81
    iget-object p1, p0, Lv0/h;->Z:LF/H;

    .line 82
    .line 83
    iget-object p2, p1, LF/P;->a:[Ljava/lang/Object;

    .line 84
    .line 85
    iget v1, p1, LF/P;->b:I

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    :goto_1
    if-ge v2, v1, :cond_2

    .line 89
    .line 90
    aget-object v3, p2, v2

    .line 91
    .line 92
    check-cast v3, LQ/m;

    .line 93
    .line 94
    invoke-virtual {p0, v3}, Lv0/h;->r2(LQ/m;)V

    .line 95
    .line 96
    .line 97
    add-int/2addr v2, v0

    .line 98
    goto :goto_1

    .line 99
    :cond_2
    invoke-virtual {p1}, LF/H;->j()V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lo1/H;->Z1()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lv0/h;->V:Lv0/k;

    .line 7
    .line 8
    move-object/from16 v2, p1

    .line 9
    .line 10
    iget-object v12, v2, Lo1/H;->a:LX0/a;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget v5, v0, Lv0/h;->W:F

    .line 15
    .line 16
    iget-object v3, v0, Lv0/h;->T:LV0/C;

    .line 17
    .line 18
    invoke-interface {v3}, LV0/C;->a()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    iget-object v6, v1, Lv0/k;->c:LI/c;

    .line 23
    .line 24
    invoke-virtual {v6}, LI/c;->d()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    check-cast v6, Ljava/lang/Number;

    .line 29
    .line 30
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/4 v7, 0x0

    .line 35
    cmpl-float v7, v6, v7

    .line 36
    .line 37
    if-lez v7, :cond_1

    .line 38
    .line 39
    invoke-static {v3, v4, v6}, LV0/y;->b(JF)J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    iget-boolean v1, v1, Lv0/k;->a:Z

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    invoke-interface {v12}, LX0/e;->c()J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    invoke-static {v6, v7}, LU0/f;->d(J)F

    .line 52
    .line 53
    .line 54
    move-result v16

    .line 55
    invoke-interface {v12}, LX0/e;->c()J

    .line 56
    .line 57
    .line 58
    move-result-wide v6

    .line 59
    invoke-static {v6, v7}, LU0/f;->b(J)F

    .line 60
    .line 61
    .line 62
    move-result v17

    .line 63
    iget-object v1, v12, LX0/a;->b:LX0/a$b;

    .line 64
    .line 65
    invoke-virtual {v1}, LX0/a$b;->d()J

    .line 66
    .line 67
    .line 68
    move-result-wide v6

    .line 69
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-interface {v8}, LV0/x;->save()V

    .line 74
    .line 75
    .line 76
    :try_start_0
    iget-object v13, v1, LX0/a$b;->a:LX0/b;

    .line 77
    .line 78
    const/16 v18, 0x1

    .line 79
    .line 80
    const/4 v14, 0x0

    .line 81
    const/4 v15, 0x0

    .line 82
    invoke-virtual/range {v13 .. v18}, LX0/b;->g(FFFFI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 83
    .line 84
    .line 85
    const/4 v9, 0x0

    .line 86
    const/4 v10, 0x0

    .line 87
    const/16 v11, 0x7c

    .line 88
    .line 89
    move-wide v13, v6

    .line 90
    const-wide/16 v6, 0x0

    .line 91
    .line 92
    const/4 v8, 0x0

    .line 93
    :try_start_1
    invoke-static/range {v2 .. v11}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    .line 96
    invoke-static {v1, v13, v14}, LH/a;->i(LX0/a$b;J)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto :goto_0

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    move-wide v13, v6

    .line 104
    :goto_0
    invoke-static {v1, v13, v14}, LH/a;->i(LX0/a$b;J)V

    .line 105
    .line 106
    .line 107
    throw v0

    .line 108
    :cond_0
    const/4 v8, 0x0

    .line 109
    const/16 v11, 0x7c

    .line 110
    .line 111
    const-wide/16 v6, 0x0

    .line 112
    .line 113
    const/4 v9, 0x0

    .line 114
    const/4 v10, 0x0

    .line 115
    move-object/from16 v2, p1

    .line 116
    .line 117
    invoke-static/range {v2 .. v11}, LX0/e;->k1(LX0/e;JFJLX0/f;LV0/B;II)V

    .line 118
    .line 119
    .line 120
    :cond_1
    :goto_1
    check-cast v0, Lv0/a;

    .line 121
    .line 122
    iget-object v1, v12, LX0/a;->b:LX0/a$b;

    .line 123
    .line 124
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    iget-object v2, v0, Lv0/a;->b0:Lv0/f;

    .line 129
    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    iget-wide v3, v0, Lv0/h;->X:J

    .line 133
    .line 134
    iget v5, v0, Lv0/h;->W:F

    .line 135
    .line 136
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    iget-object v6, v0, Lv0/h;->T:LV0/C;

    .line 141
    .line 142
    invoke-interface {v6}, LV0/C;->a()J

    .line 143
    .line 144
    .line 145
    move-result-wide v6

    .line 146
    iget-object v0, v0, Lv0/h;->U:Loi/a;

    .line 147
    .line 148
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    check-cast v0, Lv0/b;

    .line 153
    .line 154
    iget v8, v0, Lv0/b;->d:F

    .line 155
    .line 156
    invoke-virtual/range {v2 .. v8}, Lv0/f;->e(JIJF)V

    .line 157
    .line 158
    .line 159
    invoke-static {v1}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v2, v0}, Lv0/f;->draw(Landroid/graphics/Canvas;)V

    .line 164
    .line 165
    .line 166
    :cond_2
    return-void
.end method

.method public final j2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lv0/h$a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lv0/h$a;-><init>(Lv0/h;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final r2(LQ/m;)V
    .locals 11

    .line 1
    instance-of v0, p1, LQ/m$b;

    .line 2
    .line 3
    if-eqz v0, :cond_c

    .line 4
    .line 5
    move-object v2, p1

    .line 6
    check-cast v2, LQ/m$b;

    .line 7
    .line 8
    iget-wide v4, p0, Lv0/h;->X:J

    .line 9
    .line 10
    iget p1, p0, Lv0/h;->W:F

    .line 11
    .line 12
    check-cast p0, Lv0/a;

    .line 13
    .line 14
    iget-object v0, p0, Lv0/a;->a0:Lv0/d;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 21
    .line 22
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Landroid/view/View;

    .line 27
    .line 28
    :goto_0
    instance-of v3, v0, Landroid/view/ViewGroup;

    .line 29
    .line 30
    if-nez v3, :cond_2

    .line 31
    .line 32
    move-object v3, v0

    .line 33
    check-cast v3, Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    instance-of v6, v3, Landroid/view/View;

    .line 40
    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    move-object v0, v3

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string p1, "Couldn\'t find a valid parent for "

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_2
    check-cast v0, Landroid/view/ViewGroup;

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    move v6, v1

    .line 81
    :goto_1
    if-ge v6, v3, :cond_4

    .line 82
    .line 83
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    instance-of v8, v7, Lv0/d;

    .line 88
    .line 89
    if-eqz v8, :cond_3

    .line 90
    .line 91
    check-cast v7, Lv0/d;

    .line 92
    .line 93
    move-object v0, v7

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    new-instance v3, Lv0/d;

    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-direct {v3, v6}, Lv0/d;-><init>(Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 108
    .line 109
    .line 110
    move-object v0, v3

    .line 111
    :goto_2
    iput-object v0, p0, Lv0/a;->a0:Lv0/d;

    .line 112
    .line 113
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :goto_3
    iget-object v3, v0, Lv0/d;->d:Lee/h;

    .line 117
    .line 118
    iget-object v6, v3, Lee/h;->a:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v6, Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    invoke-virtual {v6, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    check-cast v6, Lv0/f;

    .line 127
    .line 128
    if-eqz v6, :cond_5

    .line 129
    .line 130
    :goto_4
    move-object v1, v6

    .line 131
    goto/16 :goto_8

    .line 132
    .line 133
    :cond_5
    iget-object v6, v0, Lv0/d;->c:Ljava/util/ArrayList;

    .line 134
    .line 135
    const-string v7, "<this>"

    .line 136
    .line 137
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-eqz v7, :cond_6

    .line 145
    .line 146
    const/4 v6, 0x0

    .line 147
    goto :goto_5

    .line 148
    :cond_6
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    :goto_5
    check-cast v6, Lv0/f;

    .line 153
    .line 154
    iget-object v7, v3, Lee/h;->b:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v7, Ljava/util/LinkedHashMap;

    .line 157
    .line 158
    iget-object v3, v3, Lee/h;->a:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v3, Ljava/util/LinkedHashMap;

    .line 161
    .line 162
    if-nez v6, :cond_b

    .line 163
    .line 164
    iget v6, v0, Lv0/d;->e:I

    .line 165
    .line 166
    iget-object v8, v0, Lv0/d;->b:Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-static {v8}, Lbi/o;->s(Ljava/util/List;)I

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    if-le v6, v9, :cond_7

    .line 173
    .line 174
    new-instance v6, Lv0/f;

    .line 175
    .line 176
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    invoke-direct {v6, v9}, Lv0/f;-><init>(Landroid/content/Context;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_7
    iget v6, v0, Lv0/d;->e:I

    .line 191
    .line 192
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    check-cast v6, Lv0/f;

    .line 197
    .line 198
    invoke-virtual {v7, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    check-cast v8, Lv0/e;

    .line 203
    .line 204
    if-eqz v8, :cond_9

    .line 205
    .line 206
    invoke-interface {v8}, Lv0/e;->n1()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v9

    .line 213
    check-cast v9, Lv0/f;

    .line 214
    .line 215
    if-eqz v9, :cond_8

    .line 216
    .line 217
    invoke-interface {v7, v9}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v9

    .line 221
    check-cast v9, Lv0/e;

    .line 222
    .line 223
    :cond_8
    invoke-interface {v3, v8}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v6}, Lv0/f;->c()V

    .line 227
    .line 228
    .line 229
    :cond_9
    :goto_6
    iget v8, v0, Lv0/d;->e:I

    .line 230
    .line 231
    iget v9, v0, Lv0/d;->a:I

    .line 232
    .line 233
    add-int/lit8 v9, v9, -0x1

    .line 234
    .line 235
    if-ge v8, v9, :cond_a

    .line 236
    .line 237
    add-int/lit8 v8, v8, 0x1

    .line 238
    .line 239
    iput v8, v0, Lv0/d;->e:I

    .line 240
    .line 241
    goto :goto_7

    .line 242
    :cond_a
    iput v1, v0, Lv0/d;->e:I

    .line 243
    .line 244
    :cond_b
    :goto_7
    invoke-interface {v3, p0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    invoke-interface {v7, v6, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    goto :goto_4

    .line 251
    :goto_8
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 252
    .line 253
    .line 254
    move-result v6

    .line 255
    iget-object p1, p0, Lv0/h;->T:LV0/C;

    .line 256
    .line 257
    invoke-interface {p1}, LV0/C;->a()J

    .line 258
    .line 259
    .line 260
    move-result-wide v7

    .line 261
    iget-object p1, p0, Lv0/h;->U:Loi/a;

    .line 262
    .line 263
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    check-cast p1, Lv0/b;

    .line 268
    .line 269
    iget v9, p1, Lv0/b;->d:F

    .line 270
    .line 271
    new-instance v10, LSa/t;

    .line 272
    .line 273
    const/16 p1, 0x9

    .line 274
    .line 275
    invoke-direct {v10, p0, p1}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 276
    .line 277
    .line 278
    iget-boolean v3, p0, Lv0/h;->M:Z

    .line 279
    .line 280
    invoke-virtual/range {v1 .. v10}, Lv0/f;->b(LQ/m$b;ZJIJFLSa/t;)V

    .line 281
    .line 282
    .line 283
    iput-object v1, p0, Lv0/a;->b0:Lv0/f;

    .line 284
    .line 285
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_c
    instance-of v0, p1, LQ/m$c;

    .line 290
    .line 291
    if-eqz v0, :cond_d

    .line 292
    .line 293
    check-cast p1, LQ/m$c;

    .line 294
    .line 295
    iget-object p1, p1, LQ/m$c;->a:LQ/m$b;

    .line 296
    .line 297
    check-cast p0, Lv0/a;

    .line 298
    .line 299
    iget-object p0, p0, Lv0/a;->b0:Lv0/f;

    .line 300
    .line 301
    if-eqz p0, :cond_e

    .line 302
    .line 303
    invoke-virtual {p0}, Lv0/f;->d()V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :cond_d
    instance-of v0, p1, LQ/m$a;

    .line 308
    .line 309
    if-eqz v0, :cond_e

    .line 310
    .line 311
    check-cast p1, LQ/m$a;

    .line 312
    .line 313
    iget-object p1, p1, LQ/m$a;->a:LQ/m$b;

    .line 314
    .line 315
    check-cast p0, Lv0/a;

    .line 316
    .line 317
    iget-object p0, p0, Lv0/a;->b0:Lv0/f;

    .line 318
    .line 319
    if-eqz p0, :cond_e

    .line 320
    .line 321
    invoke-virtual {p0}, Lv0/f;->d()V

    .line 322
    .line 323
    .line 324
    :cond_e
    return-void
.end method
