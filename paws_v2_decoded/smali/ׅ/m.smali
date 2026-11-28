.class public final synthetic Lׅ/m;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lׅ/m;->B:I

    iput-object p1, p0, Lׅ/m;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/m;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/m;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, Lׅ/m;->B:I

    iput-object p1, p0, Lׅ/m;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/m;->X:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/m;->x:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>([Landroid/os/ParcelFileDescriptor;Landroid/net/Uri;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 1

    .line 3
    const/16 v0, 0xe

    iput v0, p0, Lׅ/m;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/m;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/m;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/m;->x:Ljava/lang/Object;

    return-void
.end method

.method private final A()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/m;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/view/ViewGroup;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/m;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Landroid/view/animation/DecelerateInterpolator;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/m;->x:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lcom/maxmpz/audioplayer/preference/UberLevelPref;

    .line 12
    .line 13
    sget v3, Lcom/maxmpz/audioplayer/preference/UberLevelPref;->l:I

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_3

    .line 20
    .line 21
    const v3, 0x1020010

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    instance-of v4, v3, Landroid/view/ViewGroup;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    check-cast v3, Landroid/view/ViewGroup;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v3, v5

    .line 43
    :goto_0
    if-eqz v3, :cond_2

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    instance-of v6, v3, Landroid/view/ViewGroup;

    .line 57
    .line 58
    if-eqz v6, :cond_1

    .line 59
    .line 60
    move-object v5, v3

    .line 61
    check-cast v5, Landroid/view/ViewGroup;

    .line 62
    .line 63
    :cond_1
    if-eqz v5, :cond_2

    .line 64
    .line 65
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v3}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    const-wide/16 v4, 0x1c2

    .line 83
    .line 84
    invoke-virtual {v3, v4, v5}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    const/high16 v4, 0x3fa00000    # 1.25f

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    new-instance v4, Lׅ/k42;

    .line 103
    .line 104
    invoke-direct {v4, v2, v0, v1}, Lׅ/k42;-><init>(Lcom/maxmpz/audioplayer/preference/UberLevelPref;Landroid/view/View;Landroid/view/animation/DecelerateInterpolator;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 112
    .line 113
    .line 114
    :cond_3
    return-void
.end method

.method private final B()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/m;->A:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lׅ/iv1;

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/m;->X:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Landroid/content/Context;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/m;->x:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Landroid/net/Uri;

    .line 15
    .line 16
    iget-object v5, v1, Lׅ/iv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 17
    .line 18
    const/4 v10, 0x0

    .line 19
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-object v0, v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 26
    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    :try_start_1
    invoke-virtual {v4, v0, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    :try_start_2
    const-string v6, "SkinSettingsJson"

    .line 36
    .line 37
    const-string v7, ""

    .line 38
    .line 39
    invoke-static {v6, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 40
    .line 41
    .line 42
    move-object v0, v10

    .line 43
    :goto_0
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-static {v0}, Lׅ/jv1;->o(Landroid/content/pm/PackageInfo;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v6

    .line 49
    :goto_1
    move-wide v8, v6

    .line 50
    goto :goto_2

    .line 51
    :catch_1
    move-exception v0

    .line 52
    goto :goto_4

    .line 53
    :cond_0
    const-wide/16 v6, -0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :goto_2
    iget-object v0, v5, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->b:Landroid/content/pm/ApplicationInfo;

    .line 57
    .line 58
    invoke-virtual {v4, v0}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0, v3}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_1
    invoke-static {v0}, Lׅ/jv1;->р(Ljava/io/InputStream;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-static/range {v4 .. v9}, Lׅ/jv1;->Р(Ljava/lang/String;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Landroid/content/res/Resources;Landroid/content/res/Resources;J)Lׅ/vp0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    goto :goto_3

    .line 88
    :cond_2
    sget-object v0, Lׅ/mv1;->о:Lׅ/mv1;

    .line 89
    .line 90
    :goto_3
    new-instance v2, Lׅ/hv1;

    .line 91
    .line 92
    invoke-static {v6, v5}, Lׅ/jv1;->C(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v0, v2, Lׅ/hv1;->А:Ljava/lang/Object;

    .line 100
    .line 101
    iput-wide v8, v2, Lׅ/hv1;->В:J

    .line 102
    .line 103
    iput-object v4, v2, Lׅ/hv1;->B:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 104
    .line 105
    move-object v10, v2

    .line 106
    goto :goto_5

    .line 107
    :goto_4
    new-instance v2, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v4, "uri="

    .line 110
    .line 111
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const-string v3, "SkinSettingsImporterHelper"

    .line 122
    .line 123
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 124
    .line 125
    .line 126
    :goto_5
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 127
    .line 128
    new-instance v2, Lׅ/tq1;

    .line 129
    .line 130
    const/16 v3, 0xf

    .line 131
    .line 132
    invoke-direct {v2, v1, v3, v10}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v2}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method private final А()V
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/m;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/wq;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/m;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/mr;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/m;->x:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/wq;->B:Landroid/content/Context;

    .line 14
    .line 15
    const-string v3, "null cannot be cast to non-null type com.maxmpz.widget.StateBus"

    .line 16
    .line 17
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, Lcom/maxmpz/widget/StateBus;

    .line 21
    .line 22
    const v3, 0x7f0d030a

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/app/Activity;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_3

    .line 44
    .line 45
    instance-of v3, v0, Lׅ/m81;

    .line 46
    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    instance-of v3, v1, Lׅ/kv1;

    .line 51
    .line 52
    const/4 v4, 0x1

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    check-cast v0, Lׅ/m81;

    .line 56
    .line 57
    check-cast v1, Lׅ/kv1;

    .line 58
    .line 59
    iget-object v1, v1, Lׅ/kv1;->b:Ljava/lang/String;

    .line 60
    .line 61
    const v2, 0x7f080707

    .line 62
    .line 63
    .line 64
    invoke-static {v0, v2, v1, v4}, Lׅ/gv1;->В(Lׅ/m81;ILjava/lang/String;Z)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    instance-of v3, v1, Lׅ/lv1;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    check-cast v1, Lׅ/lv1;

    .line 73
    .line 74
    iget-object v7, v1, Lׅ/lv1;->b:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 75
    .line 76
    iget-object v3, v7, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 77
    .line 78
    const/4 v5, 0x2

    .line 79
    new-array v5, v5, [Ljava/lang/Object;

    .line 80
    .line 81
    const/4 v6, 0x0

    .line 82
    aput-object v2, v5, v6

    .line 83
    .line 84
    aput-object v3, v5, v4

    .line 85
    .line 86
    const v2, 0x7f0809b2

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v2, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    new-instance v5, Lׅ/fv1;

    .line 94
    .line 95
    move-object v6, v0

    .line 96
    check-cast v6, Lׅ/m81;

    .line 97
    .line 98
    iget-object v8, v1, Lׅ/lv1;->d:Lׅ/nv1;

    .line 99
    .line 100
    iget-wide v9, v1, Lׅ/lv1;->e:J

    .line 101
    .line 102
    iget-object v11, v1, Lׅ/lv1;->f:Ljava/lang/String;

    .line 103
    .line 104
    const/4 v13, 0x0

    .line 105
    invoke-direct/range {v5 .. v13}, Lׅ/fv1;-><init>(Lׅ/m81;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lׅ/nv1;JLjava/lang/String;Ljava/lang/String;Lׅ/qe1;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5}, Lׅ/fv1;->B()V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_2
    new-instance v0, Lׅ/zm;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_3
    :goto_0
    instance-of v3, v1, Lׅ/kv1;

    .line 119
    .line 120
    if-eqz v3, :cond_4

    .line 121
    .line 122
    check-cast v1, Lׅ/kv1;

    .line 123
    .line 124
    iget-object v1, v1, Lׅ/kv1;->b:Ljava/lang/String;

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    const-string v1, "nothing imported"

    .line 128
    .line 129
    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    const-string v4, "show FAIL no activity for the dialog act="

    .line 132
    .line 133
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v0, " file="

    .line 140
    .line 141
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v0, ": "

    .line 148
    .line 149
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const-string v1, "SkinSettingsOpenFileHandler"

    .line 160
    .line 161
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method private final В()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/m;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/hq1;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/m;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/m;->x:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 12
    .line 13
    iget-boolean v3, v0, Lׅ/yq1;->с:Z

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "__DataAPI"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lׅ/yq;

    .line 45
    .line 46
    invoke-virtual {v1}, Lׅ/yq;->В()Lׅ/nc;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, Lׅ/r8;

    .line 51
    .line 52
    const/16 v4, 0x9

    .line 53
    .line 54
    invoke-direct {v3, v4, v0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v3}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v1, Lׅ/yq;->А:Lׅ/e10;

    .line 61
    .line 62
    iget-object v0, v0, Lׅ/e10;->В:Lׅ/gd;

    .line 63
    .line 64
    invoke-virtual {v3, v0}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, Lׅ/kl0;

    .line 68
    .line 69
    sget-object v0, Lׅ/es2;->X:Landroid/net/Uri;

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const-string v1, "milk_presets"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v1, "stats"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    const/4 v10, -0x1

    .line 94
    const/4 v8, -0x1

    .line 95
    const/4 v5, 0x0

    .line 96
    const/4 v7, 0x0

    .line 97
    const/4 v9, 0x0

    .line 98
    invoke-direct/range {v4 .. v10}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v4}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_1
    const-string v0, "rootUri"

    .line 106
    .line 107
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const/4 v0, 0x0

    .line 111
    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/m;->B:I

    .line 4
    .line 5
    const/16 v2, 0xd

    .line 6
    .line 7
    const v3, 0x7f0803e3

    .line 8
    .line 9
    .line 10
    const v4, 0x7f010564

    .line 11
    .line 12
    .line 13
    const/16 v5, 0x7d0

    .line 14
    .line 15
    const/4 v6, 0x2

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v8, 0x1

    .line 18
    const/4 v9, 0x0

    .line 19
    packed-switch v0, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 25
    .line 26
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lru/rustore/sdk/imaging/internal/i;

    .line 29
    .line 30
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v3, Landroid/graphics/Bitmap;

    .line 33
    .line 34
    invoke-static {v0, v2, v3}, Lru/rustore/sdk/imaging/internal/i;->a(Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/i;Landroid/graphics/Bitmap;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lru/rustore/sdk/imaging/internal/h;

    .line 41
    .line 42
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 45
    .line 46
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v3, Lru/rustore/sdk/imaging/internal/a;

    .line 49
    .line 50
    invoke-static {v0, v2, v3}, Lru/rustore/sdk/imaging/internal/h;->a(Lru/rustore/sdk/imaging/internal/h;Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/a;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_1
    invoke-direct {v1}, Lׅ/m;->A()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_2
    invoke-direct {v1}, Lׅ/m;->А()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_3
    invoke-direct {v1}, Lׅ/m;->B()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_4
    invoke-direct {v1}, Lׅ/m;->В()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_5
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Lׅ/cs1;

    .line 73
    .line 74
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v2, [I

    .line 77
    .line 78
    iget-object v7, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v7, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 81
    .line 82
    iget-object v10, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 83
    .line 84
    if-eqz v2, :cond_2

    .line 85
    .line 86
    const v3, 0x7f08028b

    .line 87
    .line 88
    .line 89
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const v4, 0x7f080282

    .line 94
    .line 95
    .line 96
    invoke-virtual {v10, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    new-instance v11, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const v12, 0x7f0803b6

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v13

    .line 112
    aget v14, v2, v9

    .line 113
    .line 114
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v14

    .line 118
    new-array v15, v6, [Ljava/lang/Object;

    .line 119
    .line 120
    aput-object v3, v15, v9

    .line 121
    .line 122
    aput-object v14, v15, v8

    .line 123
    .line 124
    invoke-static {v13, v15}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v3, ", "

    .line 132
    .line 133
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v10, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    aget v12, v2, v8

    .line 141
    .line 142
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    new-array v6, v6, [Ljava/lang/Object;

    .line 147
    .line 148
    aput-object v4, v6, v9

    .line 149
    .line 150
    aput-object v12, v6, v8

    .line 151
    .line 152
    invoke-static {v3, v6}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    aget v4, v2, v9

    .line 164
    .line 165
    const v6, 0x7f08021e

    .line 166
    .line 167
    .line 168
    if-gtz v4, :cond_1

    .line 169
    .line 170
    aget v2, v2, v8

    .line 171
    .line 172
    if-lez v2, :cond_0

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_0
    invoke-virtual {v10, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v7, v9, v0, v3, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_1
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v10, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v4, " - "

    .line 196
    .line 197
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    const v3, 0x7f080532

    .line 208
    .line 209
    .line 210
    invoke-virtual {v10, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-virtual {v7, v9, v2, v3, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v9}, Lׅ/yq1;->k(Z)V

    .line 218
    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_2
    invoke-virtual {v10}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-static {v0, v4}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    invoke-virtual {v7, v0, v3, v9, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(IIII)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 230
    .line 231
    .line 232
    :goto_1
    return-void

    .line 233
    :pswitch_6
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v0, Lׅ/lo1;

    .line 236
    .line 237
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v2, Landroid/preference/Preference;

    .line 240
    .line 241
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 242
    .line 243
    iget-object v4, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 244
    .line 245
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    invoke-virtual {v4, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    check-cast v4, Lcom/maxmpz/audioplayer/preference/ListPreference;

    .line 254
    .line 255
    check-cast v3, Ljava/lang/String;

    .line 256
    .line 257
    invoke-virtual {v4, v3}, Lcom/maxmpz/audioplayer/preference/ListPreference;->setValue(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v3}, Lׅ/sk;->В(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    iget-object v5, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 264
    .line 265
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v6

    .line 269
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 270
    .line 271
    const/4 v7, 0x0

    .line 272
    const/4 v8, 0x0

    .line 273
    const/4 v9, 0x1

    .line 274
    const/4 v10, 0x0

    .line 275
    const/4 v11, 0x0

    .line 276
    const/4 v12, 0x0

    .line 277
    const/4 v13, 0x0

    .line 278
    const/4 v14, 0x1

    .line 279
    invoke-static/range {v5 .. v14}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :pswitch_7
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 284
    .line 285
    move-object v2, v0

    .line 286
    check-cast v2, Lׅ/lo1;

    .line 287
    .line 288
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 289
    .line 290
    check-cast v0, Ljava/lang/String;

    .line 291
    .line 292
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 293
    .line 294
    check-cast v3, Landroid/preference/Preference;

    .line 295
    .line 296
    invoke-virtual {v3}, Landroid/preference/Preference;->getSharedPreferences()Landroid/content/SharedPreferences;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    invoke-virtual {v3}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v5

    .line 308
    invoke-interface {v4, v5, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 313
    .line 314
    .line 315
    iget-object v0, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 316
    .line 317
    const v4, 0x7f0805c4

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    const v5, 0x7f0805d6

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    const v6, 0x7f0808c4

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v6

    .line 338
    const v7, 0x7f0806c0

    .line 339
    .line 340
    .line 341
    invoke-virtual {v0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v7

    .line 345
    move-object v8, v4

    .line 346
    move-object v4, v5

    .line 347
    move-object v5, v6

    .line 348
    move-object v6, v7

    .line 349
    new-instance v7, Lׅ/sr1;

    .line 350
    .line 351
    invoke-direct {v7, v2, v3, v9}, Lׅ/sr1;-><init>(Lׅ/lo1;Landroid/preference/Preference;I)V

    .line 352
    .line 353
    .line 354
    const v3, 0x7f080606

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    move-object v3, v8

    .line 362
    move-object v8, v0

    .line 363
    invoke-virtual/range {v2 .. v8}, Lׅ/yq1;->F(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    return-void

    .line 367
    :pswitch_8
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 368
    .line 369
    check-cast v0, Lׅ/qr1;

    .line 370
    .line 371
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 372
    .line 373
    check-cast v2, [I

    .line 374
    .line 375
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 376
    .line 377
    check-cast v3, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 378
    .line 379
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 380
    .line 381
    if-eqz v2, :cond_3

    .line 382
    .line 383
    aget v2, v2, v9

    .line 384
    .line 385
    goto :goto_2

    .line 386
    :cond_3
    const/4 v2, 0x0

    .line 387
    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    new-array v4, v8, [Ljava/lang/Object;

    .line 392
    .line 393
    aput-object v2, v4, v9

    .line 394
    .line 395
    const v2, 0x7f08068c

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-virtual {v3, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 403
    .line 404
    .line 405
    return-void

    .line 406
    :pswitch_9
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v0, Lׅ/no1;

    .line 409
    .line 410
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v2, Lׅ/mo1;

    .line 413
    .line 414
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 415
    .line 416
    check-cast v3, Landroid/widget/ListView;

    .line 417
    .line 418
    invoke-virtual {v0, v2}, Lׅ/no1;->R(Lׅ/mo1;)V

    .line 419
    .line 420
    .line 421
    new-instance v4, Lׅ/ka;

    .line 422
    .line 423
    const/16 v5, 0x19

    .line 424
    .line 425
    invoke-direct {v4, v0, v5, v2}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v3, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 429
    .line 430
    .line 431
    return-void

    .line 432
    :pswitch_a
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 433
    .line 434
    move-object v2, v0

    .line 435
    check-cast v2, [Landroid/os/ParcelFileDescriptor;

    .line 436
    .line 437
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 438
    .line 439
    move-object v3, v0

    .line 440
    check-cast v3, Landroid/net/Uri;

    .line 441
    .line 442
    iget-object v0, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 443
    .line 444
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 445
    .line 446
    const-string v4, "FAIL to write uri="

    .line 447
    .line 448
    :try_start_0
    new-instance v5, Ljava/io/FileOutputStream;

    .line 449
    .line 450
    aget-object v6, v2, v8

    .line 451
    .line 452
    invoke-virtual {v6}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    invoke-direct {v5, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 457
    .line 458
    .line 459
    :try_start_1
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 460
    .line 461
    check-cast v0, [B

    .line 462
    .line 463
    invoke-virtual {v5, v0}, Ljava/io/FileOutputStream;->write([B)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v5}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 467
    .line 468
    .line 469
    :try_start_2
    invoke-virtual {v5}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 470
    .line 471
    .line 472
    aget-object v0, v2, v8

    .line 473
    .line 474
    :goto_3
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 475
    .line 476
    .line 477
    goto :goto_5

    .line 478
    :catchall_0
    move-exception v0

    .line 479
    goto :goto_4

    .line 480
    :catchall_1
    move-exception v0

    .line 481
    move-object v6, v0

    .line 482
    :try_start_3
    throw v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 483
    :catchall_2
    move-exception v0

    .line 484
    :try_start_4
    invoke-static {v5, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 485
    .line 486
    .line 487
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 488
    :goto_4
    :try_start_5
    const-string v5, "RestEqPresets"

    .line 489
    .line 490
    new-instance v6, Ljava/lang/StringBuilder;

    .line 491
    .line 492
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    invoke-static {v5, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 503
    .line 504
    .line 505
    aget-object v0, v2, v8

    .line 506
    .line 507
    goto :goto_3

    .line 508
    :goto_5
    return-void

    .line 509
    :catchall_3
    move-exception v0

    .line 510
    aget-object v2, v2, v8

    .line 511
    .line 512
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 513
    .line 514
    .line 515
    throw v0

    .line 516
    :pswitch_b
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 517
    .line 518
    check-cast v0, Landroid/view/View;

    .line 519
    .line 520
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 521
    .line 522
    check-cast v2, Lׅ/k71;

    .line 523
    .line 524
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 525
    .line 526
    check-cast v3, Landroid/graphics/drawable/Drawable;

    .line 527
    .line 528
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 529
    .line 530
    .line 531
    move-result-object v4

    .line 532
    if-ne v4, v2, :cond_4

    .line 533
    .line 534
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 535
    .line 536
    .line 537
    move-result v2

    .line 538
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 539
    .line 540
    .line 541
    move-result v4

    .line 542
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 543
    .line 544
    .line 545
    move-result v5

    .line 546
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 547
    .line 548
    .line 549
    move-result v6

    .line 550
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v0, v2, v4, v5, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 554
    .line 555
    .line 556
    :cond_4
    return-void

    .line 557
    :pswitch_c
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 558
    .line 559
    move-object v2, v0

    .line 560
    check-cast v2, Lׅ/ls0;

    .line 561
    .line 562
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 563
    .line 564
    move-object v3, v0

    .line 565
    check-cast v3, Lׅ/l01;

    .line 566
    .line 567
    iget-object v0, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 568
    .line 569
    move-object v4, v0

    .line 570
    check-cast v4, Lׅ/m01;

    .line 571
    .line 572
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 573
    .line 574
    const/16 v5, 0x1a

    .line 575
    .line 576
    if-gt v5, v0, :cond_6

    .line 577
    .line 578
    const/16 v5, 0x1c

    .line 579
    .line 580
    if-ge v0, v5, :cond_6

    .line 581
    .line 582
    :try_start_6
    iget-object v0, v2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 583
    .line 584
    check-cast v0, Lׅ/fs0;

    .line 585
    .line 586
    iget-object v0, v0, Lׅ/fs0;->В:Landroid/media/session/MediaSession;

    .line 587
    .line 588
    if-eqz v0, :cond_6

    .line 589
    .line 590
    sget-object v5, Lׅ/m01;->р:Ljava/lang/reflect/Field;

    .line 591
    .line 592
    if-nez v5, :cond_5

    .line 593
    .line 594
    const-class v5, Landroid/media/session/MediaSession;

    .line 595
    .line 596
    const-string v6, "mCallback"

    .line 597
    .line 598
    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 599
    .line 600
    .line 601
    move-result-object v5

    .line 602
    sput-object v5, Lׅ/m01;->р:Ljava/lang/reflect/Field;

    .line 603
    .line 604
    goto :goto_6

    .line 605
    :catchall_4
    move-exception v0

    .line 606
    goto :goto_7

    .line 607
    :cond_5
    :goto_6
    invoke-virtual {v5, v8}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v5, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    instance-of v5, v0, Landroid/os/Handler;

    .line 615
    .line 616
    if-eqz v5, :cond_6

    .line 617
    .line 618
    check-cast v0, Landroid/os/Handler;

    .line 619
    .line 620
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 621
    .line 622
    .line 623
    goto :goto_8

    .line 624
    :goto_7
    const-string v5, "PSMediaSessionHelper"

    .line 625
    .line 626
    const-string v6, ""

    .line 627
    .line 628
    invoke-static {v5, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 629
    .line 630
    .line 631
    :cond_6
    :goto_8
    iget-object v0, v4, Lׅ/m01;->А:Lׅ/uz0;

    .line 632
    .line 633
    invoke-virtual {v2, v3, v0}, Lׅ/ls0;->R(Lׅ/es0;Landroid/os/Handler;)V

    .line 634
    .line 635
    .line 636
    return-void

    .line 637
    :pswitch_d
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 638
    .line 639
    check-cast v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 640
    .line 641
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 642
    .line 643
    check-cast v2, Lׅ/jm;

    .line 644
    .line 645
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 646
    .line 647
    check-cast v3, Lׅ/ov0;

    .line 648
    .line 649
    sget-boolean v4, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 650
    .line 651
    iget-boolean v3, v3, Lׅ/ov0;->х:Z

    .line 652
    .line 653
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->E:Ljava/util/TreeSet;

    .line 654
    .line 655
    if-eqz v3, :cond_7

    .line 656
    .line 657
    goto :goto_c

    .line 658
    :cond_7
    iget-boolean v3, v2, Lׅ/jm;->А:Z

    .line 659
    .line 660
    if-eqz v3, :cond_8

    .line 661
    .line 662
    goto :goto_c

    .line 663
    :cond_8
    iget-object v3, v2, Lׅ/jm;->х:Ljava/lang/Object;

    .line 664
    .line 665
    check-cast v3, Lׅ/m40;

    .line 666
    .line 667
    if-nez v3, :cond_9

    .line 668
    .line 669
    goto :goto_9

    .line 670
    :cond_9
    const/4 v8, 0x0

    .line 671
    :goto_9
    if-eqz v3, :cond_a

    .line 672
    .line 673
    iput-boolean v9, v3, Lׅ/m40;->Р:Z

    .line 674
    .line 675
    iget-object v5, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->z:Ljava/util/HashMap;

    .line 676
    .line 677
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    :cond_a
    :try_start_7
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->v:Lׅ/ue0;

    .line 681
    .line 682
    if-eqz v3, :cond_b

    .line 683
    .line 684
    invoke-virtual {v2, v3}, Lׅ/jm;->А(Lׅ/ue0;)V

    .line 685
    .line 686
    .line 687
    goto :goto_a

    .line 688
    :catchall_5
    move-exception v0

    .line 689
    goto :goto_b

    .line 690
    :cond_b
    :goto_a
    if-eqz v8, :cond_c

    .line 691
    .line 692
    invoke-virtual {v4}, Ljava/util/TreeSet;->clear()V

    .line 693
    .line 694
    .line 695
    iget-object v2, v2, Lׅ/jm;->X:Ljava/lang/Object;

    .line 696
    .line 697
    check-cast v2, Ljava/util/TreeSet;

    .line 698
    .line 699
    invoke-virtual {v4, v2}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    .line 700
    .line 701
    .line 702
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->B1()V

    .line 703
    .line 704
    .line 705
    iput-object v7, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->D:Lׅ/ov0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 706
    .line 707
    goto :goto_c

    .line 708
    :goto_b
    const-string v2, "MusicFoldersLayout"

    .line 709
    .line 710
    const-string v3, ""

    .line 711
    .line 712
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 713
    .line 714
    .line 715
    :cond_c
    :goto_c
    return-void

    .line 716
    :pswitch_e
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 717
    .line 718
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 719
    .line 720
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 721
    .line 722
    check-cast v2, Ljava/util/ArrayList;

    .line 723
    .line 724
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 725
    .line 726
    check-cast v3, Lׅ/vn0;

    .line 727
    .line 728
    new-instance v8, Lׅ/sn0;

    .line 729
    .line 730
    invoke-direct {v8}, Lׅ/sn0;-><init>()V

    .line 731
    .line 732
    .line 733
    new-instance v10, Lׅ/gk1;

    .line 734
    .line 735
    invoke-direct {v10}, Lׅ/gk1;-><init>()V

    .line 736
    .line 737
    .line 738
    :goto_d
    :try_start_8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 739
    .line 740
    .line 741
    move-result-object v4

    .line 742
    invoke-virtual {v4}, Ljava/lang/Thread;->isInterrupted()Z

    .line 743
    .line 744
    .line 745
    move-result v4

    .line 746
    if-nez v4, :cond_d

    .line 747
    .line 748
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 749
    .line 750
    .line 751
    move-result v4

    .line 752
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 753
    .line 754
    .line 755
    move-result v5

    .line 756
    if-ge v4, v5, :cond_d

    .line 757
    .line 758
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v4

    .line 762
    check-cast v4, Lׅ/nn0;

    .line 763
    .line 764
    iget-object v9, v3, Lׅ/vn0;->В:Landroid/content/Context;

    .line 765
    .line 766
    iget-object v11, v4, Lׅ/nn0;->B:Ljava/lang/String;

    .line 767
    .line 768
    iget-boolean v12, v4, Lׅ/nn0;->A:Z

    .line 769
    .line 770
    const/4 v13, 0x1

    .line 771
    const/4 v14, 0x0

    .line 772
    invoke-virtual/range {v8 .. v14}, Lׅ/sn0;->А(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;ZZZ)Lׅ/rn0;

    .line 773
    .line 774
    .line 775
    move-result-object v5

    .line 776
    iput-object v5, v4, Lׅ/nn0;->х:Lׅ/rn0;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 777
    .line 778
    goto :goto_d

    .line 779
    :catchall_6
    move-exception v0

    .line 780
    move-object v2, v0

    .line 781
    goto :goto_e

    .line 782
    :cond_d
    invoke-static {v10, v7}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 783
    .line 784
    .line 785
    return-void

    .line 786
    :goto_e
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 787
    :catchall_7
    move-exception v0

    .line 788
    invoke-static {v10, v2}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 789
    .line 790
    .line 791
    throw v0

    .line 792
    :pswitch_f
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 793
    .line 794
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 795
    .line 796
    iget-object v3, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 797
    .line 798
    check-cast v3, Ljava/lang/String;

    .line 799
    .line 800
    iget-object v4, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 801
    .line 802
    check-cast v4, Ljava/lang/String;

    .line 803
    .line 804
    sget-object v5, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 805
    .line 806
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 807
    .line 808
    .line 809
    move-result v5

    .line 810
    if-eqz v5, :cond_e

    .line 811
    .line 812
    goto :goto_f

    .line 813
    :cond_e
    iget-boolean v5, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 814
    .line 815
    if-eqz v5, :cond_f

    .line 816
    .line 817
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->H()V

    .line 818
    .line 819
    .line 820
    goto :goto_f

    .line 821
    :cond_f
    new-instance v5, Ljava/lang/Thread;

    .line 822
    .line 823
    new-instance v6, Lׅ/ka;

    .line 824
    .line 825
    invoke-direct {v6, v0, v2, v4}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 826
    .line 827
    .line 828
    const-string v2, "huawei-migration-report"

    .line 829
    .line 830
    invoke-direct {v5, v6, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 831
    .line 832
    .line 833
    invoke-virtual {v5}, Ljava/lang/Thread;->start()V

    .line 834
    .line 835
    .line 836
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->P(Ljava/lang/String;)V

    .line 837
    .line 838
    .line 839
    :goto_f
    return-void

    .line 840
    :pswitch_10
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 841
    .line 842
    move-object v2, v0

    .line 843
    check-cast v2, Landroid/content/Context;

    .line 844
    .line 845
    iget-object v0, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 846
    .line 847
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 848
    .line 849
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 850
    .line 851
    check-cast v3, Ljava/io/File;

    .line 852
    .line 853
    sget-object v4, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 854
    .line 855
    :try_start_a
    const-string v4, "__DbAPI"

    .line 856
    .line 857
    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 858
    .line 859
    .line 860
    move-result-object v4

    .line 861
    const-string v5, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DbAPI"

    .line 862
    .line 863
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    check-cast v4, Lׅ/hr;

    .line 867
    .line 868
    invoke-interface {v4}, Lׅ/hr;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 869
    .line 870
    .line 871
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 872
    .line 873
    if-eqz v0, :cond_11

    .line 874
    .line 875
    sget-object v0, Lׅ/a20;->Н:Lׅ/a20;

    .line 876
    .line 877
    invoke-virtual {v0, v8, v8}, Lׅ/m30;->С(ZZ)Z

    .line 878
    .line 879
    .line 880
    move-result v0

    .line 881
    if-eqz v0, :cond_10

    .line 882
    .line 883
    goto :goto_10

    .line 884
    :cond_10
    new-instance v0, Ljava/io/IOException;

    .line 885
    .line 886
    const-string v3, "folders pref save failed"

    .line 887
    .line 888
    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 889
    .line 890
    .line 891
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    .line 892
    :catchall_8
    move-exception v0

    .line 893
    goto/16 :goto_1b

    .line 894
    .line 895
    :cond_11
    :goto_10
    const-string v4, "HuaweiMigrationFolders"

    .line 896
    .line 897
    const-string v0, "takeGrants bad result="

    .line 898
    .line 899
    :try_start_b
    invoke-static {v2}, Lׅ/kg;->K(Landroid/content/Context;)Z

    .line 900
    .line 901
    .line 902
    move-result v5
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 903
    if-eqz v5, :cond_1b

    .line 904
    .line 905
    :try_start_c
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 906
    .line 907
    .line 908
    move-result-object v5

    .line 909
    const-string v10, "com.maxmpz.audioplayer.huawei"

    .line 910
    .line 911
    invoke-virtual {v5, v10, v9}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 912
    .line 913
    .line 914
    move-result-object v5

    .line 915
    iget v5, v5, Landroid/content/pm/ApplicationInfo;->uid:I

    .line 916
    .line 917
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 918
    .line 919
    .line 920
    move-result v10
    :try_end_c
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 921
    if-eq v5, v10, :cond_12

    .line 922
    .line 923
    goto :goto_12

    .line 924
    :cond_12
    :goto_11
    const/4 v8, 0x0

    .line 925
    goto :goto_12

    .line 926
    :catch_0
    nop

    .line 927
    goto :goto_11

    .line 928
    :goto_12
    if-nez v8, :cond_13

    .line 929
    .line 930
    goto/16 :goto_1a

    .line 931
    .line 932
    :cond_13
    :try_start_d
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 933
    .line 934
    .line 935
    move-result-object v5

    .line 936
    const-string v8, "content://com.maxmpz.audioplayer.huawei.migration"

    .line 937
    .line 938
    invoke-static {v8}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 939
    .line 940
    .line 941
    move-result-object v8

    .line 942
    const-string v10, "grant_folders"

    .line 943
    .line 944
    invoke-virtual {v5, v8, v10, v7, v7}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 945
    .line 946
    .line 947
    move-result-object v8

    .line 948
    if-eqz v8, :cond_14

    .line 949
    .line 950
    const-string v10, "grant_uris"

    .line 951
    .line 952
    invoke-virtual {v8, v10}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v10

    .line 956
    goto :goto_13

    .line 957
    :catchall_9
    move-exception v0

    .line 958
    goto/16 :goto_19

    .line 959
    .line 960
    :cond_14
    move-object v10, v7

    .line 961
    :goto_13
    if-eqz v8, :cond_15

    .line 962
    .line 963
    const-string v11, "grant_modes"

    .line 964
    .line 965
    invoke-virtual {v8, v11}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 966
    .line 967
    .line 968
    move-result-object v11

    .line 969
    goto :goto_14

    .line 970
    :cond_15
    move-object v11, v7

    .line 971
    :goto_14
    if-eqz v10, :cond_1a

    .line 972
    .line 973
    if-eqz v11, :cond_1a

    .line 974
    .line 975
    array-length v12, v10

    .line 976
    array-length v13, v11

    .line 977
    if-eq v12, v13, :cond_16

    .line 978
    .line 979
    goto/16 :goto_18

    .line 980
    .line 981
    :cond_16
    array-length v0, v10

    .line 982
    new-array v8, v0, [Landroid/net/Uri;

    .line 983
    .line 984
    array-length v12, v10

    .line 985
    const/4 v13, 0x0

    .line 986
    :goto_15
    if-ge v13, v12, :cond_19

    .line 987
    .line 988
    aget-object v0, v10, v13

    .line 989
    .line 990
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 991
    .line 992
    .line 993
    move-result-object v14

    .line 994
    aget v0, v11, v13

    .line 995
    .line 996
    invoke-virtual {v14}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 997
    .line 998
    .line 999
    move-result-object v15

    .line 1000
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 1001
    .line 1002
    .line 1003
    move-result v7

    .line 1004
    if-ne v7, v6, :cond_18

    .line 1005
    .line 1006
    invoke-interface {v15, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v7

    .line 1010
    const-string v15, "tree"

    .line 1011
    .line 1012
    invoke-static {v7, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1013
    .line 1014
    .line 1015
    move-result v7
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 1016
    if-eqz v7, :cond_18

    .line 1017
    .line 1018
    if-eqz v0, :cond_18

    .line 1019
    .line 1020
    and-int/lit8 v7, v0, -0x4

    .line 1021
    .line 1022
    if-eqz v7, :cond_17

    .line 1023
    .line 1024
    goto :goto_16

    .line 1025
    :cond_17
    :try_start_e
    invoke-virtual {v5, v14, v0}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    .line 1026
    .line 1027
    .line 1028
    aput-object v14, v8, v13
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_a

    .line 1029
    .line 1030
    goto :goto_17

    .line 1031
    :catchall_a
    move-exception v0

    .line 1032
    :try_start_f
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1033
    .line 1034
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1035
    .line 1036
    .line 1037
    const-string v15, "takeGrants uri="

    .line 1038
    .line 1039
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v7

    .line 1049
    invoke-static {v4, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1050
    .line 1051
    .line 1052
    goto :goto_17

    .line 1053
    :cond_18
    :goto_16
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1054
    .line 1055
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1056
    .line 1057
    .line 1058
    const-string v15, "takeGrants bad uri="

    .line 1059
    .line 1060
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1064
    .line 1065
    .line 1066
    const-string v14, " mode="

    .line 1067
    .line 1068
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v0

    .line 1078
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1079
    .line 1080
    .line 1081
    :goto_17
    add-int/lit8 v13, v13, 0x1

    .line 1082
    .line 1083
    const/4 v7, 0x0

    .line 1084
    goto :goto_15

    .line 1085
    :cond_19
    invoke-virtual {v5}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v0

    .line 1089
    invoke-static {v0, v8, v11}, Lׅ/kg;->А(Ljava/util/List;[Landroid/net/Uri;[I)V

    .line 1090
    .line 1091
    .line 1092
    goto :goto_1a

    .line 1093
    :cond_1a
    :goto_18
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1094
    .line 1095
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1096
    .line 1097
    .line 1098
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    .line 1106
    .line 1107
    .line 1108
    goto :goto_1a

    .line 1109
    :goto_19
    const-string v5, "takeGrants"

    .line 1110
    .line 1111
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1112
    .line 1113
    .line 1114
    :cond_1b
    :goto_1a
    invoke-static {v2}, Lׅ/kg;->Р(Landroid/content/Context;)V

    .line 1115
    .line 1116
    .line 1117
    const-string v0, "STARTED"

    .line 1118
    .line 1119
    const/4 v4, 0x0

    .line 1120
    invoke-static {v2, v0, v4}, Lׅ/th;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 1121
    .line 1122
    .line 1123
    invoke-static {v3}, Lׅ/th;->H(Ljava/io/File;)V

    .line 1124
    .line 1125
    .line 1126
    goto :goto_1c

    .line 1127
    :goto_1b
    const-string v3, "HuaweiMigrationActivity"

    .line 1128
    .line 1129
    const-string v4, "finishMigration"

    .line 1130
    .line 1131
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1132
    .line 1133
    .line 1134
    const-string v3, "ERROR"

    .line 1135
    .line 1136
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v0

    .line 1140
    invoke-static {v2, v3, v0}, Lׅ/th;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 1141
    .line 1142
    .line 1143
    :goto_1c
    return-void

    .line 1144
    :pswitch_11
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1145
    .line 1146
    check-cast v0, Lׅ/t10;

    .line 1147
    .line 1148
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1149
    .line 1150
    check-cast v2, Ljava/lang/String;

    .line 1151
    .line 1152
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1153
    .line 1154
    check-cast v3, Ljava/lang/String;

    .line 1155
    .line 1156
    iget-object v0, v0, Lׅ/t10;->В:Lkotlin/jvm/functions/Function0;

    .line 1157
    .line 1158
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v0

    .line 1162
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 1163
    .line 1164
    if-eqz v0, :cond_1c

    .line 1165
    .line 1166
    invoke-virtual {v0, v9, v2, v3, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 1167
    .line 1168
    .line 1169
    :cond_1c
    return-void

    .line 1170
    :pswitch_12
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1171
    .line 1172
    check-cast v0, Landroid/content/Context;

    .line 1173
    .line 1174
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1175
    .line 1176
    check-cast v2, Lׅ/t10;

    .line 1177
    .line 1178
    iget-object v6, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1179
    .line 1180
    check-cast v6, Ljava/lang/String;

    .line 1181
    .line 1182
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v7

    .line 1186
    invoke-static {v7, v4}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 1187
    .line 1188
    .line 1189
    move-result v4

    .line 1190
    iget-object v2, v2, Lׅ/t10;->В:Lkotlin/jvm/functions/Function0;

    .line 1191
    .line 1192
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v2

    .line 1196
    check-cast v2, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 1197
    .line 1198
    if-eqz v2, :cond_1d

    .line 1199
    .line 1200
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v0

    .line 1204
    invoke-virtual {v2, v4, v0, v6, v5}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 1205
    .line 1206
    .line 1207
    :cond_1d
    return-void

    .line 1208
    :pswitch_13
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1209
    .line 1210
    check-cast v0, Lׅ/m10;

    .line 1211
    .line 1212
    iget-object v3, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1213
    .line 1214
    check-cast v3, Landroid/net/Uri;

    .line 1215
    .line 1216
    iget-object v4, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1217
    .line 1218
    check-cast v4, Lׅ/s;

    .line 1219
    .line 1220
    iget-object v5, v0, Lׅ/m10;->p:Lׅ/q10;

    .line 1221
    .line 1222
    const-string v7, "ExporterImpl"

    .line 1223
    .line 1224
    const-string v10, ""

    .line 1225
    .line 1226
    iget-object v0, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1227
    .line 1228
    const-string v11, "null cannot be cast to non-null type com.maxmpz.widget.StateBusHost"

    .line 1229
    .line 1230
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1231
    .line 1232
    .line 1233
    check-cast v0, Lׅ/bx1;

    .line 1234
    .line 1235
    const v11, 0x7f0d015b

    .line 1236
    .line 1237
    .line 1238
    invoke-interface {v0, v11}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    const v11, 0x7f0d03f8

    .line 1243
    .line 1244
    .line 1245
    invoke-interface {v0, v11}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v0

    .line 1249
    if-eqz v0, :cond_1e

    .line 1250
    .line 1251
    const-string v0, "skipping service run, device is shutting down"

    .line 1252
    .line 1253
    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1254
    .line 1255
    .line 1256
    goto/16 :goto_2a

    .line 1257
    .line 1258
    :cond_1e
    iget-boolean v0, v5, Lׅ/r10;->A:Z

    .line 1259
    .line 1260
    if-eqz v0, :cond_1f

    .line 1261
    .line 1262
    goto/16 :goto_2a

    .line 1263
    .line 1264
    :cond_1f
    invoke-virtual {v4}, Lׅ/s;->A()Z

    .line 1265
    .line 1266
    .line 1267
    move-result v0

    .line 1268
    if-nez v0, :cond_20

    .line 1269
    .line 1270
    goto/16 :goto_2a

    .line 1271
    .line 1272
    :cond_20
    iget-object v0, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1273
    .line 1274
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v0

    .line 1278
    const-string v11, "__DbAPI"

    .line 1279
    .line 1280
    invoke-virtual {v0, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v0

    .line 1284
    const-string v11, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DbAPI"

    .line 1285
    .line 1286
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1287
    .line 1288
    .line 1289
    check-cast v0, Lׅ/hr;

    .line 1290
    .line 1291
    invoke-interface {v0}, Lׅ/hr;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v0

    .line 1295
    :try_start_10
    iget-object v11, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1296
    .line 1297
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v11

    .line 1301
    const-string v12, "w"

    .line 1302
    .line 1303
    invoke-virtual {v11, v3, v12}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v11
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_e

    .line 1307
    if-nez v11, :cond_21

    .line 1308
    .line 1309
    :try_start_11
    iget-object v0, v5, Lׅ/r10;->В:Lׅ/t10;

    .line 1310
    .line 1311
    iget-object v2, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1312
    .line 1313
    invoke-virtual {v5, v3}, Lׅ/r10;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v4

    .line 1317
    invoke-virtual {v0, v2, v4}, Lׅ/t10;->В(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    .line 1318
    .line 1319
    .line 1320
    const/4 v4, 0x0

    .line 1321
    :try_start_12
    invoke-static {v11, v4}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 1322
    .line 1323
    .line 1324
    goto/16 :goto_2a

    .line 1325
    .line 1326
    :catchall_b
    move-exception v0

    .line 1327
    goto/16 :goto_27

    .line 1328
    .line 1329
    :catchall_c
    move-exception v0

    .line 1330
    move-object v2, v0

    .line 1331
    goto/16 :goto_26

    .line 1332
    .line 1333
    :cond_21
    :try_start_13
    iget-object v12, v5, Lׅ/r10;->В:Lׅ/t10;

    .line 1334
    .line 1335
    iget-object v13, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1336
    .line 1337
    const v14, 0x7f080a97

    .line 1338
    .line 1339
    .line 1340
    invoke-virtual {v13, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v13

    .line 1344
    invoke-virtual {v12, v13}, Lׅ/t10;->B(Ljava/lang/String;)V

    .line 1345
    .line 1346
    .line 1347
    iget-object v12, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1348
    .line 1349
    const-string v13, "__prefs"

    .line 1350
    .line 1351
    invoke-virtual {v12, v13}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v12

    .line 1355
    const-string v13, "null cannot be cast to non-null type com.maxmpz.preference.fastprefs.AggregatingSharedPreferences"

    .line 1356
    .line 1357
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1358
    .line 1359
    .line 1360
    check-cast v12, Lׅ/l3;

    .line 1361
    .line 1362
    invoke-virtual {v12}, Lׅ/l3;->В()V

    .line 1363
    .line 1364
    .line 1365
    invoke-virtual {v4}, Lׅ/s;->Н()Z

    .line 1366
    .line 1367
    .line 1368
    move-result v12

    .line 1369
    if-eqz v12, :cond_28

    .line 1370
    .line 1371
    const-string v12, "settings-export"

    .line 1372
    .line 1373
    invoke-virtual {v5, v12}, Lׅ/q10;->A(Ljava/lang/String;)Landroid/database/sqlite/SQLiteDatabase;

    .line 1374
    .line 1375
    .line 1376
    move-result-object v12
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    .line 1377
    :try_start_14
    invoke-static {v12}, Lׅ/q10;->X(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 1378
    .line 1379
    .line 1380
    iget-object v13, v4, Lׅ/s;->х:Ljava/lang/Object;

    .line 1381
    .line 1382
    check-cast v13, Lׅ/k10;

    .line 1383
    .line 1384
    iget-boolean v13, v13, Lׅ/k10;->A:Z

    .line 1385
    .line 1386
    if-eqz v13, :cond_22

    .line 1387
    .line 1388
    sget-object v13, Lׅ/p20;->Н:Lׅ/p20;

    .line 1389
    .line 1390
    new-instance v14, Lׅ/jc;

    .line 1391
    .line 1392
    invoke-direct {v14, v2}, Lׅ/jc;-><init>(I)V

    .line 1393
    .line 1394
    .line 1395
    invoke-static {v12, v8, v13, v14}, Lׅ/q10;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 1396
    .line 1397
    .line 1398
    sget-object v2, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 1399
    .line 1400
    const/4 v13, 0x0

    .line 1401
    invoke-static {v12, v8, v2, v13}, Lׅ/q10;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 1402
    .line 1403
    .line 1404
    sget-object v2, Lׅ/a20;->Н:Lׅ/a20;

    .line 1405
    .line 1406
    new-instance v13, Lׅ/o10;

    .line 1407
    .line 1408
    invoke-direct {v13, v4, v9, v5}, Lׅ/o10;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1409
    .line 1410
    .line 1411
    invoke-static {v12, v8, v2, v13}, Lׅ/q10;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 1412
    .line 1413
    .line 1414
    iget-object v2, v4, Lׅ/s;->у:Ljava/lang/Object;

    .line 1415
    .line 1416
    check-cast v2, Lׅ/k10;

    .line 1417
    .line 1418
    invoke-virtual {v2}, Lׅ/k10;->В()Z

    .line 1419
    .line 1420
    .line 1421
    move-result v2

    .line 1422
    invoke-virtual {v5, v12, v2}, Lׅ/q10;->К(Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 1423
    .line 1424
    .line 1425
    goto :goto_1d

    .line 1426
    :catchall_d
    move-exception v0

    .line 1427
    move-object v2, v0

    .line 1428
    goto/16 :goto_22

    .line 1429
    .line 1430
    :cond_22
    iget-object v2, v4, Lׅ/s;->Х:Ljava/lang/Object;

    .line 1431
    .line 1432
    check-cast v2, Lׅ/k10;

    .line 1433
    .line 1434
    invoke-virtual {v2}, Lׅ/k10;->В()Z

    .line 1435
    .line 1436
    .line 1437
    move-result v2

    .line 1438
    if-eqz v2, :cond_23

    .line 1439
    .line 1440
    sget-object v2, Lׅ/a20;->Н:Lׅ/a20;

    .line 1441
    .line 1442
    new-instance v13, Lׅ/X;

    .line 1443
    .line 1444
    const/4 v14, 0x5

    .line 1445
    invoke-direct {v13, v14, v5}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 1446
    .line 1447
    .line 1448
    invoke-static {v12, v8, v2, v13}, Lׅ/q10;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 1449
    .line 1450
    .line 1451
    :cond_23
    :goto_1d
    iget-object v2, v4, Lׅ/s;->y:Ljava/lang/Object;

    .line 1452
    .line 1453
    check-cast v2, Lׅ/k10;

    .line 1454
    .line 1455
    invoke-virtual {v2}, Lׅ/k10;->В()Z

    .line 1456
    .line 1457
    .line 1458
    move-result v2

    .line 1459
    if-eqz v2, :cond_24

    .line 1460
    .line 1461
    sget-object v2, Lׅ/z10;->Н:Lׅ/z10;

    .line 1462
    .line 1463
    new-instance v13, Lׅ/jc;

    .line 1464
    .line 1465
    const/16 v14, 0xe

    .line 1466
    .line 1467
    invoke-direct {v13, v14}, Lׅ/jc;-><init>(I)V

    .line 1468
    .line 1469
    .line 1470
    invoke-static {v12, v8, v2, v13}, Lׅ/q10;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 1471
    .line 1472
    .line 1473
    invoke-static {v8}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v2

    .line 1477
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1478
    .line 1479
    .line 1480
    move-result v13

    .line 1481
    const/4 v14, 0x0

    .line 1482
    :goto_1e
    if-ge v14, v13, :cond_24

    .line 1483
    .line 1484
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v15

    .line 1488
    add-int/lit8 v14, v14, 0x1

    .line 1489
    .line 1490
    check-cast v15, Ljava/lang/String;

    .line 1491
    .line 1492
    invoke-static {v15}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 1493
    .line 1494
    .line 1495
    move-result-object v8

    .line 1496
    new-instance v9, Lׅ/n10;

    .line 1497
    .line 1498
    invoke-direct {v9, v15, v6}, Lׅ/n10;-><init>(Ljava/lang/String;I)V

    .line 1499
    .line 1500
    .line 1501
    const/4 v15, 0x0

    .line 1502
    invoke-virtual {v8, v15}, Lׅ/m30;->К(Z)Ljava/util/LinkedHashMap;

    .line 1503
    .line 1504
    .line 1505
    move-result-object v8

    .line 1506
    const/4 v15, 0x1

    .line 1507
    invoke-static {v12, v15, v8, v9}, Lׅ/q10;->Р(Landroid/database/sqlite/SQLiteDatabase;ILjava/util/HashMap;Lׅ/a40;)V

    .line 1508
    .line 1509
    .line 1510
    const/4 v8, 0x1

    .line 1511
    const/4 v9, 0x0

    .line 1512
    goto :goto_1e

    .line 1513
    :cond_24
    iget-object v2, v4, Lׅ/s;->x:Ljava/lang/Object;

    .line 1514
    .line 1515
    check-cast v2, Lׅ/k10;

    .line 1516
    .line 1517
    invoke-virtual {v2}, Lׅ/k10;->В()Z

    .line 1518
    .line 1519
    .line 1520
    move-result v2

    .line 1521
    if-eqz v2, :cond_25

    .line 1522
    .line 1523
    sget-object v2, Lׅ/kq;->Н:Lׅ/kq;

    .line 1524
    .line 1525
    const/4 v13, 0x0

    .line 1526
    invoke-static {v12, v6, v2, v13}, Lׅ/q10;->P(Landroid/database/sqlite/SQLiteDatabase;ILׅ/m30;Lׅ/a40;)V

    .line 1527
    .line 1528
    .line 1529
    goto :goto_1f

    .line 1530
    :cond_25
    const/4 v13, 0x0

    .line 1531
    :goto_1f
    iget-object v2, v4, Lׅ/s;->А:Ljava/lang/Object;

    .line 1532
    .line 1533
    check-cast v2, Lׅ/k10;

    .line 1534
    .line 1535
    invoke-virtual {v2}, Lׅ/k10;->В()Z

    .line 1536
    .line 1537
    .line 1538
    move-result v2

    .line 1539
    invoke-virtual {v5, v12, v0, v2}, Lׅ/q10;->K(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 1540
    .line 1541
    .line 1542
    iget-object v0, v4, Lׅ/s;->X:Ljava/lang/Object;

    .line 1543
    .line 1544
    check-cast v0, Lׅ/k10;

    .line 1545
    .line 1546
    invoke-virtual {v0}, Lׅ/k10;->В()Z

    .line 1547
    .line 1548
    .line 1549
    move-result v0

    .line 1550
    invoke-virtual {v5, v12, v0}, Lׅ/q10;->p(Landroid/database/sqlite/SQLiteDatabase;Z)V

    .line 1551
    .line 1552
    .line 1553
    iget-boolean v0, v5, Lׅ/r10;->A:Z
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_d

    .line 1554
    .line 1555
    if-eqz v0, :cond_27

    .line 1556
    .line 1557
    :try_start_15
    invoke-interface {v12}, Ljava/io/Closeable;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_f

    .line 1558
    .line 1559
    .line 1560
    :cond_26
    :goto_20
    :try_start_16
    invoke-interface {v11}, Ljava/io/Closeable;->close()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_e

    .line 1561
    .line 1562
    .line 1563
    goto/16 :goto_2a

    .line 1564
    .line 1565
    :catchall_e
    move-exception v0

    .line 1566
    const/4 v9, 0x0

    .line 1567
    goto/16 :goto_27

    .line 1568
    .line 1569
    :catchall_f
    move-exception v0

    .line 1570
    move-object v2, v0

    .line 1571
    const/4 v9, 0x0

    .line 1572
    goto :goto_26

    .line 1573
    :cond_27
    :try_start_17
    const-string v0, "VACUUM"

    .line 1574
    .line 1575
    invoke-virtual {v12, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_17
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_17 .. :try_end_17} :catch_1
    .catchall {:try_start_17 .. :try_end_17} :catchall_d

    .line 1576
    .line 1577
    .line 1578
    goto :goto_21

    .line 1579
    :catch_1
    move-exception v0

    .line 1580
    :try_start_18
    invoke-static {v7, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_d

    .line 1581
    .line 1582
    .line 1583
    :goto_21
    :try_start_19
    invoke-interface {v12}, Ljava/io/Closeable;->close()V

    .line 1584
    .line 1585
    .line 1586
    new-instance v0, Ljava/io/File;

    .line 1587
    .line 1588
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->getPath()Ljava/lang/String;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v2

    .line 1592
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_f

    .line 1593
    .line 1594
    .line 1595
    goto :goto_23

    .line 1596
    :goto_22
    :try_start_1a
    throw v2
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_10

    .line 1597
    :catchall_10
    move-exception v0

    .line 1598
    :try_start_1b
    invoke-static {v12, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1599
    .line 1600
    .line 1601
    throw v0

    .line 1602
    :cond_28
    const/4 v13, 0x0

    .line 1603
    move-object v0, v13

    .line 1604
    :goto_23
    iget-boolean v2, v5, Lׅ/r10;->A:Z

    .line 1605
    .line 1606
    if-eqz v2, :cond_29

    .line 1607
    .line 1608
    goto :goto_20

    .line 1609
    :cond_29
    invoke-virtual {v4}, Lׅ/s;->O()Z

    .line 1610
    .line 1611
    .line 1612
    move-result v2

    .line 1613
    if-eqz v2, :cond_2a

    .line 1614
    .line 1615
    if-eqz v0, :cond_26

    .line 1616
    .line 1617
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 1618
    .line 1619
    .line 1620
    move-result-object v2

    .line 1621
    invoke-static {v2, v11}, Lׅ/q10;->А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;)V

    .line 1622
    .line 1623
    .line 1624
    goto :goto_24

    .line 1625
    :cond_2a
    invoke-virtual {v5, v0, v11, v4}, Lׅ/q10;->х(Ljava/io/File;Landroid/os/ParcelFileDescriptor;Lׅ/s;)V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_f

    .line 1626
    .line 1627
    .line 1628
    :goto_24
    if-eqz v0, :cond_2b

    .line 1629
    .line 1630
    :try_start_1c
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 1631
    .line 1632
    .line 1633
    goto :goto_25

    .line 1634
    :catchall_11
    move-exception v0

    .line 1635
    move-object v2, v0

    .line 1636
    const/4 v9, 0x1

    .line 1637
    goto :goto_26

    .line 1638
    :cond_2b
    :goto_25
    iget-boolean v0, v5, Lׅ/r10;->A:Z
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_11

    .line 1639
    .line 1640
    if-eqz v0, :cond_2c

    .line 1641
    .line 1642
    :try_start_1d
    invoke-interface {v11}, Ljava/io/Closeable;->close()V

    .line 1643
    .line 1644
    .line 1645
    goto :goto_2a

    .line 1646
    :catchall_12
    move-exception v0

    .line 1647
    const/4 v9, 0x1

    .line 1648
    goto :goto_27

    .line 1649
    :cond_2c
    invoke-interface {v11}, Ljava/io/Closeable;->close()V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_12

    .line 1650
    .line 1651
    .line 1652
    move-object v0, v13

    .line 1653
    move-object v7, v0

    .line 1654
    const/4 v15, 0x1

    .line 1655
    const/16 v16, 0x1

    .line 1656
    .line 1657
    const/16 v17, 0x0

    .line 1658
    .line 1659
    goto :goto_28

    .line 1660
    :goto_26
    :try_start_1e
    throw v2
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_13

    .line 1661
    :catchall_13
    move-exception v0

    .line 1662
    :try_start_1f
    invoke-static {v11, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 1663
    .line 1664
    .line 1665
    throw v0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_b

    .line 1666
    :goto_27
    invoke-static {v7, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1667
    .line 1668
    .line 1669
    iget-object v2, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1670
    .line 1671
    const/4 v15, 0x1

    .line 1672
    new-array v4, v15, [Ljava/lang/Object;

    .line 1673
    .line 1674
    const/16 v17, 0x0

    .line 1675
    .line 1676
    aput-object v10, v4, v17

    .line 1677
    .line 1678
    const v6, 0x7f080271

    .line 1679
    .line 1680
    .line 1681
    invoke-virtual {v2, v6, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1682
    .line 1683
    .line 1684
    move-result-object v7

    .line 1685
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1686
    .line 1687
    .line 1688
    move-result-object v0

    .line 1689
    move/from16 v16, v9

    .line 1690
    .line 1691
    :goto_28
    if-nez v7, :cond_2d

    .line 1692
    .line 1693
    iget-object v0, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1694
    .line 1695
    new-array v2, v15, [Ljava/lang/Object;

    .line 1696
    .line 1697
    aput-object v10, v2, v17

    .line 1698
    .line 1699
    const v4, 0x7f0808c2

    .line 1700
    .line 1701
    .line 1702
    invoke-virtual {v0, v4, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v7

    .line 1706
    invoke-virtual {v5, v3}, Lׅ/r10;->В(Landroid/net/Uri;)Ljava/lang/String;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v0

    .line 1710
    :cond_2d
    if-eqz v16, :cond_2e

    .line 1711
    .line 1712
    iget-object v2, v5, Lׅ/r10;->В:Lׅ/t10;

    .line 1713
    .line 1714
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1715
    .line 1716
    .line 1717
    sget-object v3, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 1718
    .line 1719
    new-instance v4, Lׅ/m;

    .line 1720
    .line 1721
    const/4 v5, 0x7

    .line 1722
    invoke-direct {v4, v2, v7, v0, v5}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1723
    .line 1724
    .line 1725
    invoke-virtual {v3, v4}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 1726
    .line 1727
    .line 1728
    goto :goto_2a

    .line 1729
    :cond_2e
    iget-object v2, v5, Lׅ/r10;->В:Lׅ/t10;

    .line 1730
    .line 1731
    iget-object v3, v5, Lׅ/r10;->B:Landroid/content/Context;

    .line 1732
    .line 1733
    if-nez v0, :cond_2f

    .line 1734
    .line 1735
    goto :goto_29

    .line 1736
    :cond_2f
    move-object v10, v0

    .line 1737
    :goto_29
    invoke-virtual {v2, v3, v10}, Lׅ/t10;->В(Landroid/content/Context;Ljava/lang/String;)V

    .line 1738
    .line 1739
    .line 1740
    :goto_2a
    return-void

    .line 1741
    :pswitch_14
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1742
    .line 1743
    check-cast v0, Lׅ/wq;

    .line 1744
    .line 1745
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1746
    .line 1747
    check-cast v2, Lׅ/ww0;

    .line 1748
    .line 1749
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1750
    .line 1751
    check-cast v3, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 1752
    .line 1753
    :try_start_20
    iget-object v0, v0, Lׅ/wq;->B:Landroid/content/Context;

    .line 1754
    .line 1755
    invoke-static {v0}, Lׅ/tt0;->x(Landroid/content/Context;)Lׅ/h50;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v0

    .line 1759
    if-eqz v0, :cond_30

    .line 1760
    .line 1761
    iget-object v4, v0, Lׅ/fy;->B:Ljava/lang/Object;

    .line 1762
    .line 1763
    check-cast v4, Lׅ/jy;

    .line 1764
    .line 1765
    check-cast v4, Lׅ/g50;

    .line 1766
    .line 1767
    iget-object v5, v4, Lׅ/g50;->x:Ljava/lang/Object;

    .line 1768
    .line 1769
    monitor-enter v5
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_14

    .line 1770
    :try_start_21
    iput-object v3, v4, Lׅ/g50;->K:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 1771
    .line 1772
    monitor-exit v5
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_15

    .line 1773
    :try_start_22
    iget-object v0, v0, Lׅ/fy;->B:Ljava/lang/Object;

    .line 1774
    .line 1775
    check-cast v0, Lׅ/jy;

    .line 1776
    .line 1777
    new-instance v4, Lׅ/my;

    .line 1778
    .line 1779
    invoke-direct {v4, v2, v3}, Lׅ/my;-><init>(Lׅ/ww0;Ljava/util/concurrent/ThreadPoolExecutor;)V

    .line 1780
    .line 1781
    .line 1782
    invoke-interface {v0, v4}, Lׅ/jy;->B(Lׅ/ww0;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_14

    .line 1783
    .line 1784
    .line 1785
    goto :goto_2c

    .line 1786
    :catchall_14
    move-exception v0

    .line 1787
    goto :goto_2b

    .line 1788
    :catchall_15
    move-exception v0

    .line 1789
    :try_start_23
    monitor-exit v5
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_15

    .line 1790
    :try_start_24
    throw v0

    .line 1791
    :cond_30
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1792
    .line 1793
    const-string v4, "EmojiCompat font provider not available on this device."

    .line 1794
    .line 1795
    invoke-direct {v0, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1796
    .line 1797
    .line 1798
    throw v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_14

    .line 1799
    :goto_2b
    invoke-virtual {v2, v0}, Lׅ/ww0;->t(Ljava/lang/Throwable;)V

    .line 1800
    .line 1801
    .line 1802
    invoke-virtual {v3}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    .line 1803
    .line 1804
    .line 1805
    :goto_2c
    return-void

    .line 1806
    :pswitch_15
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1807
    .line 1808
    check-cast v0, Landroid/view/ViewGroup;

    .line 1809
    .line 1810
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1811
    .line 1812
    check-cast v2, Landroid/view/View;

    .line 1813
    .line 1814
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1815
    .line 1816
    check-cast v3, Lׅ/js;

    .line 1817
    .line 1818
    const-string v4, "$container"

    .line 1819
    .line 1820
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1821
    .line 1822
    .line 1823
    const-string v4, "this$0"

    .line 1824
    .line 1825
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1826
    .line 1827
    .line 1828
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    .line 1829
    .line 1830
    .line 1831
    iget-object v0, v3, Lׅ/js;->А:Lׅ/ks;

    .line 1832
    .line 1833
    iget-object v0, v0, Lׅ/ps;->В:Ljava/lang/Object;

    .line 1834
    .line 1835
    check-cast v0, Lׅ/gw1;

    .line 1836
    .line 1837
    invoke-virtual {v0, v3}, Lׅ/gw1;->А(Lׅ/fw1;)V

    .line 1838
    .line 1839
    .line 1840
    return-void

    .line 1841
    :pswitch_16
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1842
    .line 1843
    check-cast v0, Lׅ/es;

    .line 1844
    .line 1845
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1846
    .line 1847
    check-cast v2, Lׅ/ob;

    .line 1848
    .line 1849
    iget-object v3, v2, Lׅ/ob;->В:Ljava/lang/String;

    .line 1850
    .line 1851
    iget-object v4, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1852
    .line 1853
    check-cast v4, Lׅ/fb;

    .line 1854
    .line 1855
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1856
    .line 1857
    .line 1858
    sget-object v5, Lׅ/es;->Х:Ljava/util/logging/Logger;

    .line 1859
    .line 1860
    const-string v6, "Transport backend \'"

    .line 1861
    .line 1862
    :try_start_25
    iget-object v7, v0, Lׅ/es;->А:Lׅ/kt0;

    .line 1863
    .line 1864
    invoke-virtual {v7, v3}, Lׅ/kt0;->В(Ljava/lang/String;)Lׅ/q32;

    .line 1865
    .line 1866
    .line 1867
    move-result-object v7

    .line 1868
    if-nez v7, :cond_31

    .line 1869
    .line 1870
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1871
    .line 1872
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1873
    .line 1874
    .line 1875
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1876
    .line 1877
    .line 1878
    const-string v2, "\' is not registered"

    .line 1879
    .line 1880
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1881
    .line 1882
    .line 1883
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1884
    .line 1885
    .line 1886
    move-result-object v0

    .line 1887
    invoke-virtual {v5, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 1888
    .line 1889
    .line 1890
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 1891
    .line 1892
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1893
    .line 1894
    .line 1895
    goto :goto_2e

    .line 1896
    :catch_2
    move-exception v0

    .line 1897
    goto :goto_2d

    .line 1898
    :cond_31
    check-cast v7, Lׅ/ik;

    .line 1899
    .line 1900
    invoke-virtual {v7, v4}, Lׅ/ik;->В(Lׅ/fb;)Lׅ/fb;

    .line 1901
    .line 1902
    .line 1903
    move-result-object v3

    .line 1904
    iget-object v4, v0, Lׅ/es;->х:Lׅ/xy1;

    .line 1905
    .line 1906
    new-instance v6, Lׅ/cs;

    .line 1907
    .line 1908
    const/4 v15, 0x0

    .line 1909
    invoke-direct {v6, v0, v2, v3, v15}, Lׅ/cs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1910
    .line 1911
    .line 1912
    check-cast v4, Lׅ/nk1;

    .line 1913
    .line 1914
    invoke-virtual {v4, v6}, Lׅ/nk1;->Х(Lׅ/wy1;)Ljava/lang/Object;
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_25 .. :try_end_25} :catch_2

    .line 1915
    .line 1916
    .line 1917
    goto :goto_2e

    .line 1918
    :goto_2d
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1919
    .line 1920
    const-string v3, "Error scheduling event "

    .line 1921
    .line 1922
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1923
    .line 1924
    .line 1925
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1926
    .line 1927
    .line 1928
    move-result-object v0

    .line 1929
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1930
    .line 1931
    .line 1932
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1933
    .line 1934
    .line 1935
    move-result-object v0

    .line 1936
    invoke-virtual {v5, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 1937
    .line 1938
    .line 1939
    :goto_2e
    return-void

    .line 1940
    :pswitch_17
    move-object v13, v7

    .line 1941
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 1942
    .line 1943
    check-cast v0, Landroid/content/Intent;

    .line 1944
    .line 1945
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 1946
    .line 1947
    check-cast v2, Landroid/content/Context;

    .line 1948
    .line 1949
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 1950
    .line 1951
    check-cast v3, Ljava/lang/String;

    .line 1952
    .line 1953
    const-string v4, "AppUtils"

    .line 1954
    .line 1955
    const-string v5, "Caller closed, restarting into launchIntent="

    .line 1956
    .line 1957
    if-eqz v0, :cond_35

    .line 1958
    .line 1959
    :try_start_26
    instance-of v6, v2, Landroid/app/Activity;

    .line 1960
    .line 1961
    if-eqz v6, :cond_33

    .line 1962
    .line 1963
    move-object v6, v2

    .line 1964
    check-cast v6, Landroid/app/Activity;

    .line 1965
    .line 1966
    invoke-virtual {v6}, Landroid/app/Activity;->isFinishing()Z

    .line 1967
    .line 1968
    .line 1969
    move-result v7

    .line 1970
    if-nez v7, :cond_32

    .line 1971
    .line 1972
    invoke-virtual {v6}, Landroid/app/Activity;->isDestroyed()Z

    .line 1973
    .line 1974
    .line 1975
    move-result v6

    .line 1976
    if-eqz v6, :cond_33

    .line 1977
    .line 1978
    goto :goto_2f

    .line 1979
    :catchall_16
    move-exception v0

    .line 1980
    goto :goto_31

    .line 1981
    :cond_32
    :goto_2f
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1982
    .line 1983
    .line 1984
    move-result-object v6

    .line 1985
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1986
    .line 1987
    .line 1988
    move-result-object v7

    .line 1989
    invoke-virtual {v6, v7}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 1990
    .line 1991
    .line 1992
    move-result-object v7

    .line 1993
    goto :goto_30

    .line 1994
    :cond_33
    move-object v7, v13

    .line 1995
    :goto_30
    if-eqz v7, :cond_34

    .line 1996
    .line 1997
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1998
    .line 1999
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2000
    .line 2001
    .line 2002
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2003
    .line 2004
    .line 2005
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2006
    .line 2007
    .line 2008
    move-result-object v0

    .line 2009
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2010
    .line 2011
    .line 2012
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2013
    .line 2014
    .line 2015
    move-result-object v0

    .line 2016
    const v2, 0x8000

    .line 2017
    .line 2018
    .line 2019
    invoke-virtual {v7, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 2020
    .line 2021
    .line 2022
    move-result-object v2

    .line 2023
    invoke-virtual {v0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 2024
    .line 2025
    .line 2026
    goto :goto_32

    .line 2027
    :cond_34
    invoke-virtual {v2, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_16

    .line 2028
    .line 2029
    .line 2030
    goto :goto_32

    .line 2031
    :goto_31
    const-string v2, ""

    .line 2032
    .line 2033
    invoke-static {v4, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2034
    .line 2035
    .line 2036
    :cond_35
    :goto_32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2037
    .line 2038
    const-string v2, "Restarting Poweramp due to cause="

    .line 2039
    .line 2040
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2041
    .line 2042
    .line 2043
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2044
    .line 2045
    .line 2046
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2047
    .line 2048
    .line 2049
    move-result-object v0

    .line 2050
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2051
    .line 2052
    .line 2053
    const/16 v17, 0x0

    .line 2054
    .line 2055
    invoke-static/range {v17 .. v17}, Ljava/lang/System;->exit(I)V

    .line 2056
    .line 2057
    .line 2058
    return-void

    .line 2059
    :pswitch_18
    iget-object v0, v1, Lׅ/m;->A:Ljava/lang/Object;

    .line 2060
    .line 2061
    check-cast v0, Lׅ/r;

    .line 2062
    .line 2063
    iget-object v2, v1, Lׅ/m;->X:Ljava/lang/Object;

    .line 2064
    .line 2065
    check-cast v2, [Landroid/os/ParcelFileDescriptor;

    .line 2066
    .line 2067
    iget-object v3, v1, Lׅ/m;->x:Ljava/lang/Object;

    .line 2068
    .line 2069
    const/16 v16, 0x1

    .line 2070
    .line 2071
    aget-object v4, v2, v16

    .line 2072
    .line 2073
    invoke-interface {v0, v4, v3}, Lׅ/r;->B(Landroid/os/ParcelFileDescriptor;Ljava/lang/Object;)V

    .line 2074
    .line 2075
    .line 2076
    :try_start_27
    aget-object v0, v2, v16

    .line 2077
    .line 2078
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_27
    .catch Ljava/io/IOException; {:try_start_27 .. :try_end_27} :catch_3

    .line 2079
    .line 2080
    .line 2081
    goto :goto_33

    .line 2082
    :catch_3
    move-exception v0

    .line 2083
    const-string v2, "AAResolver"

    .line 2084
    .line 2085
    const-string v3, "Failure closing pipe"

    .line 2086
    .line 2087
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 2088
    .line 2089
    .line 2090
    :goto_33
    return-void

    .line 2091
    :pswitch_data_0
    .packed-switch 0x0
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
