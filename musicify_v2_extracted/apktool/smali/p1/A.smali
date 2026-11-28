.class public final Lp1/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/translation/ViewTranslationCallback;


# static fields
.field public static final a:Lp1/A;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp1/A;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp1/A;->a:Lp1/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClearTranslation(Landroid/view/View;)Z
    .locals 12

    .line 1
    const-string p0, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getContentCaptureManager$ui()LQ0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object p1, LQ0/a$a;->SHOW_ORIGINAL:LQ0/a$a;

    .line 16
    .line 17
    iput-object p1, p0, LQ0/a;->f:LQ0/a$a;

    .line 18
    .line 19
    invoke-virtual {p0}, LQ0/a;->d()LF/k;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-object p1, p0, LF/k;->c:[Ljava/lang/Object;

    .line 24
    .line 25
    iget-object p0, p0, LF/k;->a:[J

    .line 26
    .line 27
    array-length v0, p0

    .line 28
    add-int/lit8 v0, v0, -0x2

    .line 29
    .line 30
    if-ltz v0, :cond_3

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    move v2, v1

    .line 34
    :goto_0
    aget-wide v3, p0, v2

    .line 35
    .line 36
    not-long v5, v3

    .line 37
    const/4 v7, 0x7

    .line 38
    shl-long/2addr v5, v7

    .line 39
    and-long/2addr v5, v3

    .line 40
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    and-long/2addr v5, v7

    .line 46
    cmp-long v5, v5, v7

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    sub-int v5, v2, v0

    .line 51
    .line 52
    not-int v5, v5

    .line 53
    ushr-int/lit8 v5, v5, 0x1f

    .line 54
    .line 55
    const/16 v6, 0x8

    .line 56
    .line 57
    rsub-int/lit8 v5, v5, 0x8

    .line 58
    .line 59
    move v7, v1

    .line 60
    :goto_1
    if-ge v7, v5, :cond_1

    .line 61
    .line 62
    const-wide/16 v8, 0xff

    .line 63
    .line 64
    and-long/2addr v8, v3

    .line 65
    const-wide/16 v10, 0x80

    .line 66
    .line 67
    cmp-long v8, v8, v10

    .line 68
    .line 69
    if-gez v8, :cond_0

    .line 70
    .line 71
    shl-int/lit8 v8, v2, 0x3

    .line 72
    .line 73
    add-int/2addr v8, v7

    .line 74
    aget-object v8, p1, v8

    .line 75
    .line 76
    check-cast v8, Lw1/A;

    .line 77
    .line 78
    iget-object v8, v8, Lw1/A;->a:Lw1/y;

    .line 79
    .line 80
    iget-object v8, v8, Lw1/y;->d:Lw1/q;

    .line 81
    .line 82
    sget-object v9, Lw1/D;->D:Lw1/K;

    .line 83
    .line 84
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    if-eqz v9, :cond_0

    .line 89
    .line 90
    sget-object v9, Lw1/p;->n:Lw1/K;

    .line 91
    .line 92
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    check-cast v8, Lw1/a;

    .line 97
    .line 98
    if-eqz v8, :cond_0

    .line 99
    .line 100
    iget-object v8, v8, Lw1/a;->b:Lai/f;

    .line 101
    .line 102
    check-cast v8, Loi/a;

    .line 103
    .line 104
    if-eqz v8, :cond_0

    .line 105
    .line 106
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    check-cast v8, Ljava/lang/Boolean;

    .line 111
    .line 112
    :cond_0
    shr-long/2addr v3, v6

    .line 113
    add-int/lit8 v7, v7, 0x1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    if-ne v5, v6, :cond_3

    .line 117
    .line 118
    :cond_2
    if-eq v2, v0, :cond_3

    .line 119
    .line 120
    add-int/lit8 v2, v2, 0x1

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_3
    const/4 p0, 0x1

    .line 124
    return p0
.end method

.method public final onHideTranslation(Landroid/view/View;)Z
    .locals 12

    .line 1
    const-string p0, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getContentCaptureManager$ui()LQ0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object p1, LQ0/a$a;->SHOW_ORIGINAL:LQ0/a$a;

    .line 16
    .line 17
    iput-object p1, p0, LQ0/a;->f:LQ0/a$a;

    .line 18
    .line 19
    invoke-virtual {p0}, LQ0/a;->d()LF/k;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-object p1, p0, LF/k;->c:[Ljava/lang/Object;

    .line 24
    .line 25
    iget-object p0, p0, LF/k;->a:[J

    .line 26
    .line 27
    array-length v0, p0

    .line 28
    add-int/lit8 v0, v0, -0x2

    .line 29
    .line 30
    if-ltz v0, :cond_3

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    move v2, v1

    .line 34
    :goto_0
    aget-wide v3, p0, v2

    .line 35
    .line 36
    not-long v5, v3

    .line 37
    const/4 v7, 0x7

    .line 38
    shl-long/2addr v5, v7

    .line 39
    and-long/2addr v5, v3

    .line 40
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    and-long/2addr v5, v7

    .line 46
    cmp-long v5, v5, v7

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    sub-int v5, v2, v0

    .line 51
    .line 52
    not-int v5, v5

    .line 53
    ushr-int/lit8 v5, v5, 0x1f

    .line 54
    .line 55
    const/16 v6, 0x8

    .line 56
    .line 57
    rsub-int/lit8 v5, v5, 0x8

    .line 58
    .line 59
    move v7, v1

    .line 60
    :goto_1
    if-ge v7, v5, :cond_1

    .line 61
    .line 62
    const-wide/16 v8, 0xff

    .line 63
    .line 64
    and-long/2addr v8, v3

    .line 65
    const-wide/16 v10, 0x80

    .line 66
    .line 67
    cmp-long v8, v8, v10

    .line 68
    .line 69
    if-gez v8, :cond_0

    .line 70
    .line 71
    shl-int/lit8 v8, v2, 0x3

    .line 72
    .line 73
    add-int/2addr v8, v7

    .line 74
    aget-object v8, p1, v8

    .line 75
    .line 76
    check-cast v8, Lw1/A;

    .line 77
    .line 78
    iget-object v8, v8, Lw1/A;->a:Lw1/y;

    .line 79
    .line 80
    iget-object v8, v8, Lw1/y;->d:Lw1/q;

    .line 81
    .line 82
    sget-object v9, Lw1/D;->D:Lw1/K;

    .line 83
    .line 84
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-eqz v9, :cond_0

    .line 95
    .line 96
    sget-object v9, Lw1/p;->m:Lw1/K;

    .line 97
    .line 98
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    check-cast v8, Lw1/a;

    .line 103
    .line 104
    if-eqz v8, :cond_0

    .line 105
    .line 106
    iget-object v8, v8, Lw1/a;->b:Lai/f;

    .line 107
    .line 108
    check-cast v8, Loi/l;

    .line 109
    .line 110
    if-eqz v8, :cond_0

    .line 111
    .line 112
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-interface {v8, v9}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    check-cast v8, Ljava/lang/Boolean;

    .line 119
    .line 120
    :cond_0
    shr-long/2addr v3, v6

    .line 121
    add-int/lit8 v7, v7, 0x1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_1
    if-ne v5, v6, :cond_3

    .line 125
    .line 126
    :cond_2
    if-eq v2, v0, :cond_3

    .line 127
    .line 128
    add-int/lit8 v2, v2, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_3
    const/4 p0, 0x1

    .line 132
    return p0
.end method

.method public final onShowTranslation(Landroid/view/View;)Z
    .locals 12

    .line 1
    const-string p0, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/platform/a;->getContentCaptureManager$ui()LQ0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object p1, LQ0/a$a;->SHOW_TRANSLATED:LQ0/a$a;

    .line 16
    .line 17
    iput-object p1, p0, LQ0/a;->f:LQ0/a$a;

    .line 18
    .line 19
    invoke-virtual {p0}, LQ0/a;->d()LF/k;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-object p1, p0, LF/k;->c:[Ljava/lang/Object;

    .line 24
    .line 25
    iget-object p0, p0, LF/k;->a:[J

    .line 26
    .line 27
    array-length v0, p0

    .line 28
    add-int/lit8 v0, v0, -0x2

    .line 29
    .line 30
    if-ltz v0, :cond_3

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    move v2, v1

    .line 34
    :goto_0
    aget-wide v3, p0, v2

    .line 35
    .line 36
    not-long v5, v3

    .line 37
    const/4 v7, 0x7

    .line 38
    shl-long/2addr v5, v7

    .line 39
    and-long/2addr v5, v3

    .line 40
    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    and-long/2addr v5, v7

    .line 46
    cmp-long v5, v5, v7

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    sub-int v5, v2, v0

    .line 51
    .line 52
    not-int v5, v5

    .line 53
    ushr-int/lit8 v5, v5, 0x1f

    .line 54
    .line 55
    const/16 v6, 0x8

    .line 56
    .line 57
    rsub-int/lit8 v5, v5, 0x8

    .line 58
    .line 59
    move v7, v1

    .line 60
    :goto_1
    if-ge v7, v5, :cond_1

    .line 61
    .line 62
    const-wide/16 v8, 0xff

    .line 63
    .line 64
    and-long/2addr v8, v3

    .line 65
    const-wide/16 v10, 0x80

    .line 66
    .line 67
    cmp-long v8, v8, v10

    .line 68
    .line 69
    if-gez v8, :cond_0

    .line 70
    .line 71
    shl-int/lit8 v8, v2, 0x3

    .line 72
    .line 73
    add-int/2addr v8, v7

    .line 74
    aget-object v8, p1, v8

    .line 75
    .line 76
    check-cast v8, Lw1/A;

    .line 77
    .line 78
    iget-object v8, v8, Lw1/A;->a:Lw1/y;

    .line 79
    .line 80
    iget-object v8, v8, Lw1/y;->d:Lw1/q;

    .line 81
    .line 82
    sget-object v9, Lw1/D;->D:Lw1/K;

    .line 83
    .line 84
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-eqz v9, :cond_0

    .line 95
    .line 96
    sget-object v9, Lw1/p;->m:Lw1/K;

    .line 97
    .line 98
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    check-cast v8, Lw1/a;

    .line 103
    .line 104
    if-eqz v8, :cond_0

    .line 105
    .line 106
    iget-object v8, v8, Lw1/a;->b:Lai/f;

    .line 107
    .line 108
    check-cast v8, Loi/l;

    .line 109
    .line 110
    if-eqz v8, :cond_0

    .line 111
    .line 112
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-interface {v8, v9}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    check-cast v8, Ljava/lang/Boolean;

    .line 119
    .line 120
    :cond_0
    shr-long/2addr v3, v6

    .line 121
    add-int/lit8 v7, v7, 0x1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_1
    if-ne v5, v6, :cond_3

    .line 125
    .line 126
    :cond_2
    if-eq v2, v0, :cond_3

    .line 127
    .line 128
    add-int/lit8 v2, v2, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_3
    const/4 p0, 0x1

    .line 132
    return p0
.end method
