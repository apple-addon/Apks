.class public final Lׅ/aw0;
.super Lׅ/md;
.source "_"


# instance fields
.field public final C:Lcom/maxmpz/widget/StateBus;

.field public a:Lׅ/ul0;

.field public c:I

.field public С:Landroid/database/Cursor;

.field public с:Lׅ/en0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;Lcom/maxmpz/widget/StateBus;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lׅ/aw0;->C:Lcom/maxmpz/widget/StateBus;

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/md;->O:Lׅ/ld;

    .line 7
    .line 8
    const p2, 0x7f04006e

    .line 9
    .line 10
    .line 11
    iput p2, p1, Lׅ/ld;->А:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Lׅ/kl0;)V
    .locals 1

    .line 1
    check-cast p1, Lׅ/O;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 4
    .line 5
    iput-object v0, p0, Lׅ/aw0;->С:Landroid/database/Cursor;

    .line 6
    .line 7
    iget p1, p1, Lׅ/qd;->о:I

    .line 8
    .line 9
    iput p1, p0, Lׅ/aw0;->c:I

    .line 10
    .line 11
    return-void
.end method

.method public final c(Lׅ/s51;Landroid/view/View;II)V
    .locals 7

    .line 1
    const/16 v0, -0x7d0

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.TextView"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const v3, 0x7f0d00a2

    .line 7
    .line 8
    .line 9
    iget-object v4, p0, Lׅ/aw0;->C:Lcom/maxmpz/widget/StateBus;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const-string v6, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 13
    .line 14
    if-eq p4, v0, :cond_4

    .line 15
    .line 16
    const/16 v0, -0x3e8

    .line 17
    .line 18
    if-eq p4, v0, :cond_0

    .line 19
    .line 20
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/md;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {p2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p2, Landroid/view/ViewGroup;

    .line 28
    .line 29
    invoke-virtual {p2, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {v4, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Lׅ/m22;

    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    iget-object v2, p2, Lׅ/m22;->a:Ljava/lang/String;

    .line 42
    .line 43
    :cond_1
    if-eqz v2, :cond_2

    .line 44
    .line 45
    iget-object p2, p2, Lׅ/m22;->a:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1, p2}, Lׅ/tt0;->h(Landroid/view/View;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    instance-of p2, p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 52
    .line 53
    const p3, 0x7f080488

    .line 54
    .line 55
    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 59
    .line 60
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    check-cast p1, Lcom/maxmpz/widget/base/TextView;

    .line 68
    .line 69
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_4
    invoke-static {p2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    check-cast p2, Landroid/view/ViewGroup;

    .line 77
    .line 78
    invoke-virtual {p2, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-interface {v4, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Lׅ/m22;

    .line 87
    .line 88
    if-eqz p2, :cond_5

    .line 89
    .line 90
    iget-object v2, p2, Lׅ/m22;->b:Ljava/lang/String;

    .line 91
    .line 92
    :cond_5
    if-eqz v2, :cond_6

    .line 93
    .line 94
    iget-object p2, p2, Lׅ/m22;->b:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {p1, p2}, Lׅ/tt0;->h(Landroid/view/View;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_6
    instance-of p2, p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 101
    .line 102
    const p3, 0x7f080486

    .line 103
    .line 104
    .line 105
    if-eqz p2, :cond_7

    .line 106
    .line 107
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 108
    .line 109
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    check-cast p1, Lcom/maxmpz/widget/base/TextView;

    .line 117
    .line 118
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public final o(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f040070

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    const/16 v0, -0x7d0

    .line 8
    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    const/16 v0, -0x3e8

    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    invoke-super {p0, p1}, Lׅ/md;->o(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_1
    const p1, 0x7f040071

    .line 21
    .line 22
    .line 23
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v8, p4

    .line 6
    .line 7
    if-ltz v8, :cond_9

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/eh0;->р:Lׅ/kl0;

    .line 10
    .line 11
    check-cast v2, Lׅ/O;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v3, v0, Lׅ/aw0;->С:Landroid/database/Cursor;

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-interface {v3, v8}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    instance-of v4, v1, Lׅ/b61;

    .line 29
    .line 30
    if-eqz v4, :cond_8

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 34
    .line 35
    .line 36
    move-result-wide v6

    .line 37
    iget v4, v0, Lׅ/aw0;->c:I

    .line 38
    .line 39
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    iget-object v9, v0, Lׅ/aw0;->с:Lׅ/en0;

    .line 44
    .line 45
    if-eqz v9, :cond_3

    .line 46
    .line 47
    iget v10, v9, Lׅ/en0;->B:I

    .line 48
    .line 49
    if-lez v10, :cond_3

    .line 50
    .line 51
    invoke-virtual {v9, v4, v5}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    check-cast v9, Lׅ/vg0;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const/4 v9, 0x0

    .line 59
    :goto_0
    if-eqz v9, :cond_4

    .line 60
    .line 61
    iget-object v10, v9, Lׅ/vg0;->B:Ljava/lang/String;

    .line 62
    .line 63
    if-nez v10, :cond_5

    .line 64
    .line 65
    :cond_4
    const/4 v10, 0x1

    .line 66
    invoke-interface {v3, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    :cond_5
    if-eqz v9, :cond_6

    .line 71
    .line 72
    iget-object v9, v9, Lׅ/vg0;->А:Ljava/lang/String;

    .line 73
    .line 74
    if-nez v9, :cond_7

    .line 75
    .line 76
    :cond_6
    const/4 v9, 0x2

    .line 77
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    :cond_7
    check-cast v1, Lׅ/b61;

    .line 82
    .line 83
    iget v3, v2, Lׅ/O;->c:I

    .line 84
    .line 85
    const/16 v21, 0x0

    .line 86
    .line 87
    const/16 v22, 0x0

    .line 88
    .line 89
    iget-object v2, v0, Lׅ/md;->О:Lׅ/j;

    .line 90
    .line 91
    const/4 v11, 0x0

    .line 92
    const/4 v12, 0x0

    .line 93
    const/4 v13, 0x0

    .line 94
    const/4 v14, 0x0

    .line 95
    const/4 v15, 0x0

    .line 96
    const/16 v16, 0x0

    .line 97
    .line 98
    const/16 v17, 0x0

    .line 99
    .line 100
    const/16 v18, 0x0

    .line 101
    .line 102
    const/16 v19, 0x0

    .line 103
    .line 104
    const/16 v20, 0x0

    .line 105
    .line 106
    move-object/from16 v23, v10

    .line 107
    .line 108
    move-object v10, v9

    .line 109
    move-object/from16 v9, v23

    .line 110
    .line 111
    invoke-interface/range {v1 .. v22}, Lׅ/b61;->m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V

    .line 112
    .line 113
    .line 114
    :cond_8
    :goto_1
    return-void

    .line 115
    :cond_9
    invoke-virtual/range {p0 .. p4}, Lׅ/aw0;->c(Lׅ/s51;Landroid/view/View;II)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public final с()Lׅ/ld;
    .locals 1

    .line 1
    new-instance v0, Lׅ/ld;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
