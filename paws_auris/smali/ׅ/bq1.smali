.class public abstract Lׅ/bq1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public j:J

.field public k:Z

.field public l:I

.field public m:I

.field public n:J

.field public q:Z

.field public final r:Ljava/util/LinkedHashMap;

.field public s:Lׅ/aq1;

.field public final t:Lׅ/zp1;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/js1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/bq1;->r:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    new-instance p1, Lׅ/zp1;

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-direct {p1, p2, p0}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic J(Lׅ/bq1;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Landroid/preference/Preference;
    .locals 1

    .line 1
    and-int/lit8 p4, p4, 0x8

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, v0, p3}, Lׅ/bq1;->I(ZLjava/lang/String;Lׅ/fg1;Lkotlin/jvm/functions/Function1;)Landroid/preference/Preference;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static Q(Lׅ/bq1;I)V
    .locals 8

    .line 1
    and-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v0, 0x15e

    .line 9
    .line 10
    :goto_0
    and-int/lit8 v2, p1, 0x2

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const/4 v2, 0x1

    .line 18
    :goto_1
    and-int/lit8 p1, p1, 0x4

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_2
    const/4 v1, 0x1

    .line 24
    :goto_2
    iget-object p1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 25
    .line 26
    iget-object v4, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 27
    .line 28
    if-eqz v1, :cond_3

    .line 29
    .line 30
    iget v1, p0, Lׅ/bq1;->m:I

    .line 31
    .line 32
    iput v1, p0, Lׅ/bq1;->l:I

    .line 33
    .line 34
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 35
    .line 36
    .line 37
    :cond_3
    invoke-virtual {p0, v0}, Lׅ/bq1;->F(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    const-wide/16 v5, 0x0

    .line 42
    .line 43
    cmp-long v7, v0, v5

    .line 44
    .line 45
    if-gtz v7, :cond_5

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    invoke-virtual {p0}, Lׅ/bq1;->N()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_5
    :goto_3
    invoke-virtual {v4, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    iput-boolean v3, p0, Lׅ/bq1;->q:Z

    .line 58
    .line 59
    invoke-virtual {v4, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 60
    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final F(I)J
    .locals 8

    .line 1
    iget-wide v0, p0, Lׅ/bq1;->j:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-wide v2

    .line 10
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-wide v4, p0, Lׅ/bq1;->j:J

    .line 15
    .line 16
    sub-long v4, v0, v4

    .line 17
    .line 18
    iget-wide v6, p0, Lׅ/bq1;->n:J

    .line 19
    .line 20
    sub-long/2addr v6, v0

    .line 21
    cmp-long v0, v6, v2

    .line 22
    .line 23
    if-gez v0, :cond_1

    .line 24
    .line 25
    move-wide v6, v2

    .line 26
    :cond_1
    const/16 v0, 0x22

    .line 27
    .line 28
    if-ge v0, p1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/16 p1, 0x22

    .line 32
    .line 33
    :goto_0
    int-to-long v0, p1

    .line 34
    sub-long/2addr v0, v4

    .line 35
    cmp-long p1, v0, v2

    .line 36
    .line 37
    if-gez p1, :cond_3

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_3
    move-wide v2, v0

    .line 41
    :goto_1
    invoke-static {v6, v7, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    return-wide v0
.end method

.method public G()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final I(ZLjava/lang/String;Lׅ/fg1;Lkotlin/jvm/functions/Function1;)Landroid/preference/Preference;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lׅ/bq1;->r:Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez p1, :cond_3

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    instance-of p1, v1, Lׅ/n81;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    move-object p3, v1

    .line 19
    check-cast p3, Lׅ/n81;

    .line 20
    .line 21
    invoke-interface {p3}, Lׅ/n81;->isAimatingRemoval()Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    invoke-interface {v2, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    check-cast v1, Lׅ/n81;

    .line 40
    .line 41
    invoke-interface {v1, v3}, Lׅ/n81;->animateRemoval(Lkotlin/jvm/functions/Function0;)Z

    .line 42
    .line 43
    .line 44
    return-object v3

    .line 45
    :cond_1
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 46
    .line 47
    .line 48
    return-object v3

    .line 49
    :cond_2
    return-object v1

    .line 50
    :cond_3
    if-nez v1, :cond_8

    .line 51
    .line 52
    invoke-virtual {v2, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroid/preference/Preference;

    .line 57
    .line 58
    if-nez p1, :cond_5

    .line 59
    .line 60
    if-eqz p3, :cond_4

    .line 61
    .line 62
    invoke-virtual {p3}, Lׅ/fg1;->invoke()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Landroid/preference/Preference;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    move-object p1, v3

    .line 70
    :cond_5
    :goto_0
    move-object v1, p1

    .line 71
    if-nez v1, :cond_6

    .line 72
    .line 73
    :goto_1
    return-object v3

    .line 74
    :cond_6
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 75
    .line 76
    .line 77
    instance-of p1, v1, Lׅ/n81;

    .line 78
    .line 79
    if-eqz p1, :cond_7

    .line 80
    .line 81
    move-object p1, v1

    .line 82
    check-cast p1, Lׅ/n81;

    .line 83
    .line 84
    invoke-interface {p1}, Lׅ/n81;->animateAppearanceOnceOnBind()V

    .line 85
    .line 86
    .line 87
    :cond_7
    invoke-interface {v2, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_8
    instance-of p1, v1, Lׅ/n81;

    .line 92
    .line 93
    if-eqz p1, :cond_a

    .line 94
    .line 95
    move-object p1, v1

    .line 96
    check-cast p1, Lׅ/n81;

    .line 97
    .line 98
    invoke-interface {p1}, Lׅ/n81;->isAimatingRemoval()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_9

    .line 103
    .line 104
    invoke-interface {p1}, Lׅ/n81;->animateAppearanceOnceOnBind()V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_9
    invoke-interface {p1}, Lׅ/n81;->animateSizeChangeOnBind()V

    .line 109
    .line 110
    .line 111
    :cond_a
    :goto_2
    if-eqz p4, :cond_b

    .line 112
    .line 113
    invoke-interface {p4, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    :cond_b
    if-eqz p4, :cond_c

    .line 117
    .line 118
    instance-of p1, v1, Lׅ/m81;

    .line 119
    .line 120
    if-eqz p1, :cond_c

    .line 121
    .line 122
    move-object p1, v1

    .line 123
    check-cast p1, Lׅ/m81;

    .line 124
    .line 125
    invoke-interface {p1}, Lׅ/m81;->notifyChanged()V

    .line 126
    .line 127
    .line 128
    :cond_c
    return-object v1
.end method

.method public final L(Lׅ/aq1;)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/js1;->С:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_6

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lׅ/js1;->Н()Landroid/widget/ListView;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto/16 :goto_6

    .line 14
    .line 15
    :cond_1
    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    goto/16 :goto_6

    .line 22
    .line 23
    :cond_2
    invoke-interface {v1}, Landroid/widget/Adapter;->getCount()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget v3, p1, Lׅ/aq1;->А:I

    .line 28
    .line 29
    iget-object v4, p1, Lׅ/aq1;->В:Landroid/preference/Preference;

    .line 30
    .line 31
    iget-object v5, p1, Lׅ/aq1;->B:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    if-ltz v3, :cond_6

    .line 35
    .line 36
    if-ge v3, v2, :cond_6

    .line 37
    .line 38
    invoke-interface {v1, v3}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    if-ne v7, v4, :cond_3

    .line 43
    .line 44
    goto :goto_5

    .line 45
    :cond_3
    if-eqz v5, :cond_6

    .line 46
    .line 47
    instance-of v8, v7, Landroid/preference/Preference;

    .line 48
    .line 49
    if-eqz v8, :cond_4

    .line 50
    .line 51
    check-cast v7, Landroid/preference/Preference;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    move-object v7, v6

    .line 55
    :goto_0
    if-eqz v7, :cond_5

    .line 56
    .line 57
    invoke-virtual {v7}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    goto :goto_1

    .line 62
    :cond_5
    move-object v7, v6

    .line 63
    :goto_1
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_6

    .line 68
    .line 69
    goto :goto_5

    .line 70
    :cond_6
    const/4 v7, -0x1

    .line 71
    const/4 v8, 0x0

    .line 72
    :goto_2
    if-ge v8, v2, :cond_b

    .line 73
    .line 74
    if-eq v8, v3, :cond_a

    .line 75
    .line 76
    invoke-interface {v1, v8}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    if-ne v9, v4, :cond_7

    .line 81
    .line 82
    move v3, v8

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    if-gez v7, :cond_a

    .line 85
    .line 86
    if-eqz v5, :cond_a

    .line 87
    .line 88
    instance-of v10, v9, Landroid/preference/Preference;

    .line 89
    .line 90
    if-eqz v10, :cond_8

    .line 91
    .line 92
    check-cast v9, Landroid/preference/Preference;

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_8
    move-object v9, v6

    .line 96
    :goto_3
    if-eqz v9, :cond_9

    .line 97
    .line 98
    invoke-virtual {v9}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    goto :goto_4

    .line 103
    :cond_9
    move-object v9, v6

    .line 104
    :goto_4
    invoke-static {v9, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v9

    .line 108
    if-eqz v9, :cond_a

    .line 109
    .line 110
    move v7, v8

    .line 111
    :cond_a
    add-int/lit8 v8, v8, 0x1

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_b
    move v3, v7

    .line 115
    :goto_5
    if-gez v3, :cond_c

    .line 116
    .line 117
    :goto_6
    return-void

    .line 118
    :cond_c
    iget p1, p1, Lׅ/aq1;->A:I

    .line 119
    .line 120
    invoke-virtual {v0, v3, p1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public abstract M()V
.end method

.method public final N()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/bq1;->q:Z

    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/js1;->С:Z

    .line 12
    .line 13
    if-nez v0, :cond_4

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p0, Lׅ/bq1;->j:J

    .line 29
    .line 30
    invoke-virtual {p0}, Lׅ/bq1;->M()V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Lׅ/bq1;->k:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/js1;->К()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iput-object v1, p0, Lׅ/bq1;->s:Lׅ/aq1;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object v0, p0, Lׅ/bq1;->s:Lׅ/aq1;

    .line 47
    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iput-object v1, p0, Lׅ/bq1;->s:Lׅ/aq1;

    .line 52
    .line 53
    invoke-virtual {p0}, Lׅ/js1;->Н()Landroid/widget/ListView;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    new-instance v2, Lׅ/m;

    .line 61
    .line 62
    const/16 v3, 0xc

    .line 63
    .line 64
    invoke-direct {v2, p0, v0, v1, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    :cond_4
    :goto_0
    return-void
.end method

.method public O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/bq1;->q:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/bq1;->s:Lׅ/aq1;

    .line 13
    .line 14
    invoke-super {p0}, Lׅ/js1;->O()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final P()J
    .locals 2

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/bq1;->F(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public R()V
    .locals 0

    .line 1
    return-void
.end method

.method public final S()V
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x12c

    .line 6
    .line 7
    int-to-long v2, v2

    .line 8
    add-long/2addr v0, v2

    .line 9
    iget-wide v2, p0, Lׅ/bq1;->n:J

    .line 10
    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-lez v4, :cond_1

    .line 14
    .line 15
    const/16 v2, 0x11

    .line 16
    .line 17
    int-to-long v2, v2

    .line 18
    add-long/2addr v0, v2

    .line 19
    iput-wide v0, p0, Lׅ/bq1;->n:J

    .line 20
    .line 21
    iget-boolean v2, p0, Lׅ/bq1;->q:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    sub-long/2addr v0, v2

    .line 30
    const-wide/16 v2, 0x0

    .line 31
    .line 32
    cmp-long v4, v0, v2

    .line 33
    .line 34
    if-gez v4, :cond_0

    .line 35
    .line 36
    move-wide v0, v2

    .line 37
    :cond_0
    iget-object v2, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 38
    .line 39
    iget-object v3, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public final d()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final n()V
    .locals 0

    .line 1
    return-void
.end method

.method public final t()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/bq1;->G()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/bq1;->x()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lׅ/bq1;->R()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x7

    .line 15
    invoke-static {p0, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/bq1;->q:Z

    .line 10
    .line 11
    invoke-super {p0}, Lׅ/js1;->x()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public С()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/js1;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x7

    .line 6
    invoke-static {p0, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super {p0}, Lׅ/js1;->С()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public с()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/bq1;->q:Z

    .line 10
    .line 11
    invoke-super {p0}, Lׅ/js1;->с()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final у()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bq1;->t:Lׅ/zp1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lׅ/bq1;->q:Z

    .line 10
    .line 11
    invoke-super {p0}, Lׅ/js1;->у()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-object v1, p0, Lׅ/bq1;->s:Lׅ/aq1;

    .line 19
    .line 20
    :cond_0
    return v0
.end method
