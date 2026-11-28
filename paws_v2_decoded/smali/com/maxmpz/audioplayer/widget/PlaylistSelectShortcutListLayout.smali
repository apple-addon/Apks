.class public Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;
.super Lׅ/wd;
.source "_"


# static fields
.field public static final synthetic H0:I


# instance fields
.field public final G0:Lׅ/su1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 3
    invoke-direct/range {v0 .. v5}, Lׅ/wd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V

    .line 4
    new-instance p1, Lׅ/su1;

    invoke-direct {p1}, Lׅ/su1;-><init>()V

    iput-object p1, v0, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;->G0:Lׅ/su1;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    .line 1
    invoke-direct/range {v0 .. v5}, Lׅ/wd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V

    .line 2
    new-instance p1, Lׅ/su1;

    invoke-direct {p1}, Lׅ/su1;-><init>()V

    iput-object p1, v0, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;->G0:Lׅ/su1;

    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/be;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;->G0:Lׅ/su1;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v2, "__AAProvider"

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.bitmaps.AAProvider"

    .line 24
    .line 25
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast v0, Lׅ/i;

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/i;->А()V

    .line 31
    .line 32
    .line 33
    iput-object v0, v1, Lׅ/su1;->В:Lׅ/i;

    .line 34
    .line 35
    invoke-virtual {p0}, Lׅ/rd;->S1()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;->G0:Lׅ/su1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/su1;->В:Lׅ/i;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/i;->К()V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, Lׅ/su1;->В:Lׅ/i;

    .line 12
    .line 13
    invoke-super {p0}, Lׅ/wd;->onDetachedFromWindow()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/be;->i0:Lׅ/ae;

    .line 6
    .line 7
    if-eqz v2, :cond_4

    .line 8
    .line 9
    iget v2, v2, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, v0, Lׅ/be;->j0:Lׅ/c4;

    .line 15
    .line 16
    check-cast v2, Lׅ/vd;

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const v4, 0x7f0d02ca

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Landroid/widget/Checkable;

    .line 33
    .line 34
    invoke-interface {v3}, Landroid/widget/Checkable;->isChecked()Z

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    instance-of v3, v5, Landroid/app/Application;

    .line 43
    .line 44
    if-nez v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    move-object v3, v5

    .line 52
    :goto_0
    const-string v4, "RestLibrary"

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lׅ/bf1;

    .line 59
    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    invoke-virtual {v3}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    iget v3, v1, Lׅ/s51;->В:I

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lׅ/vd;->х(I)J

    .line 69
    .line 70
    .line 71
    move-result-wide v12

    .line 72
    iget v1, v1, Lׅ/s51;->В:I

    .line 73
    .line 74
    invoke-virtual {v2, v1}, Lׅ/vd;->e(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    const-wide/16 v14, -0x1

    .line 79
    .line 80
    const/16 v16, -0x1

    .line 81
    .line 82
    invoke-virtual/range {v11 .. v16}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    const-wide/16 v1, -0x1

    .line 91
    .line 92
    cmp-long v3, v12, v1

    .line 93
    .line 94
    if-eqz v3, :cond_4

    .line 95
    .line 96
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    new-instance v12, Lׅ/y0;

    .line 103
    .line 104
    const/4 v1, 0x6

    .line 105
    invoke-direct {v12, v1, v0}, Lׅ/y0;-><init>(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/PlaylistSelectShortcutListLayout;->G0:Lׅ/su1;

    .line 109
    .line 110
    const/4 v8, 0x1

    .line 111
    const/4 v9, 0x0

    .line 112
    const/4 v11, 0x0

    .line 113
    invoke-virtual/range {v4 .. v12}, Lׅ/su1;->B(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function1;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    new-instance v1, Ljava/lang/AssertionError;

    .line 118
    .line 119
    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    .line 120
    .line 121
    .line 122
    throw v1

    .line 123
    :cond_4
    :goto_1
    return-void
.end method
