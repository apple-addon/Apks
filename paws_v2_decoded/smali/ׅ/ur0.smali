.class public final Lׅ/ur0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static А:Lׅ/q80;


# instance fields
.field public final B:Ljava/util/ArrayList;

.field public final В:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "AxMediaRouter"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/ur0;->B:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, Lׅ/ur0;->В:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static A(Landroid/content/Context;)Lׅ/ur0;
    .locals 4

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-static {}, Lׅ/ur0;->B()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lׅ/ur0;->А:Lׅ/q80;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lׅ/q80;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Lׅ/q80;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lׅ/ur0;->А:Lׅ/q80;

    .line 20
    .line 21
    :cond_0
    sget-object v0, Lׅ/ur0;->А:Lׅ/q80;

    .line 22
    .line 23
    iget-object v0, v0, Lׅ/q80;->x:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    :cond_1
    :goto_0
    add-int/lit8 v1, v1, -0x1

    .line 30
    .line 31
    if-ltz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lׅ/ur0;

    .line 44
    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object v3, v2, Lׅ/ur0;->В:Landroid/content/Context;

    .line 52
    .line 53
    if-ne v3, p0, :cond_1

    .line 54
    .line 55
    return-object v2

    .line 56
    :cond_3
    new-instance v1, Lׅ/ur0;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lׅ/ur0;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 62
    .line 63
    invoke-direct {p0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    const-string v0, "context must not be null"

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
.end method

.method public static B()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "The media router service must only be accessed on the application\'s main thread."

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static x(Lׅ/yr0;)V
    .locals 7

    .line 1
    invoke-static {}, Lׅ/ur0;->B()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, v0, Lׅ/q80;->о:Lׅ/yr0;

    .line 9
    .line 10
    iget-object v2, v0, Lׅ/q80;->В:Lׅ/n80;

    .line 11
    .line 12
    iput-object p0, v0, Lׅ/q80;->о:Lׅ/yr0;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/q80;->X()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_2

    .line 19
    .line 20
    iget-object v3, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    new-instance v3, Lׅ/vq0;

    .line 26
    .line 27
    iget-object v5, v0, Lׅ/q80;->X:Landroid/content/Context;

    .line 28
    .line 29
    new-instance v6, Lׅ/m80;

    .line 30
    .line 31
    invoke-direct {v6, v0}, Lׅ/m80;-><init>(Lׅ/q80;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v3, v5, v6}, Lׅ/vq0;-><init>(Landroid/content/Context;Lׅ/m80;)V

    .line 35
    .line 36
    .line 37
    iput-object v3, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 38
    .line 39
    invoke-virtual {v0, v3, v4}, Lׅ/q80;->В(Lׅ/lr0;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/q80;->К()V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-boolean v3, p0, Lׅ/yr0;->A:Z

    .line 46
    .line 47
    iget-object v5, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 48
    .line 49
    iput-boolean v3, v5, Lׅ/vq0;->P:Z

    .line 50
    .line 51
    invoke-virtual {v5}, Lׅ/vq0;->у()V

    .line 52
    .line 53
    .line 54
    iget-object v5, v0, Lׅ/q80;->А:Lׅ/pb1;

    .line 55
    .line 56
    iput-boolean v3, v5, Lׅ/pb1;->Х:Z

    .line 57
    .line 58
    iget-object v3, v5, Lׅ/pb1;->А:Landroid/os/Handler;

    .line 59
    .line 60
    iget-object v5, v5, Lׅ/pb1;->y:Lׅ/t0;

    .line 61
    .line 62
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    .line 64
    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    iget-boolean v1, v1, Lׅ/yr0;->А:Z

    .line 68
    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const/4 v1, 0x0

    .line 74
    :goto_0
    iget-boolean v3, p0, Lׅ/yr0;->А:Z

    .line 75
    .line 76
    if-eq v1, v3, :cond_4

    .line 77
    .line 78
    iget-object v1, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 79
    .line 80
    iget-object v0, v0, Lׅ/q80;->a:Lׅ/fr0;

    .line 81
    .line 82
    iput-object v0, v1, Lׅ/lr0;->х:Lׅ/fr0;

    .line 83
    .line 84
    iget-boolean v0, v1, Lׅ/lr0;->Х:Z

    .line 85
    .line 86
    if-nez v0, :cond_4

    .line 87
    .line 88
    iput-boolean v4, v1, Lׅ/lr0;->Х:Z

    .line 89
    .line 90
    iget-object v0, v1, Lׅ/lr0;->А:Lׅ/v8;

    .line 91
    .line 92
    const/4 v1, 0x2

    .line 93
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    iget-object v1, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 98
    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lׅ/q80;->A(Lׅ/lr0;)Lׅ/sr0;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    const/4 v4, 0x0

    .line 106
    if-eqz v3, :cond_3

    .line 107
    .line 108
    invoke-static {}, Lׅ/ur0;->B()V

    .line 109
    .line 110
    .line 111
    iput-object v4, v1, Lׅ/lr0;->A:Lׅ/m80;

    .line 112
    .line 113
    invoke-virtual {v1, v4}, Lׅ/lr0;->X(Lׅ/fr0;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v3, v4}, Lׅ/q80;->Н(Lׅ/sr0;Lׅ/mr0;)V

    .line 117
    .line 118
    .line 119
    const/16 v1, 0x202

    .line 120
    .line 121
    invoke-virtual {v2, v1, v3}, Lׅ/n80;->B(ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object v1, v0, Lׅ/q80;->K:Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_3
    iput-object v4, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 130
    .line 131
    iget-object v0, v0, Lׅ/q80;->А:Lׅ/pb1;

    .line 132
    .line 133
    iget-object v1, v0, Lׅ/pb1;->А:Landroid/os/Handler;

    .line 134
    .line 135
    iget-object v0, v0, Lׅ/pb1;->y:Lׅ/t0;

    .line 136
    .line 137
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 138
    .line 139
    .line 140
    :cond_4
    :goto_1
    const/16 v0, 0x301

    .line 141
    .line 142
    invoke-virtual {v2, v0, p0}, Lׅ/n80;->B(ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public static y(I)V
    .locals 3

    .line 1
    if-ltz p0, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-gt p0, v0, :cond_1

    .line 5
    .line 6
    invoke-static {}, Lׅ/ur0;->B()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lׅ/q80;->А()Lׅ/tr0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lׅ/q80;->Х()Lׅ/tr0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eq v2, v1, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v1, p0, v2}, Lׅ/q80;->y(Lׅ/tr0;IZ)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    const-string v0, "Unsupported reason to unselect route"

    .line 31
    .line 32
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0
.end method

.method public static А()Lׅ/q80;
    .locals 2

    .line 1
    sget-object v0, Lׅ/ur0;->А:Lׅ/q80;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "getGlobalRouter cannot be called when sGlobal is null"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public static Х(Lׅ/nr0;I)Z
    .locals 10

    .line 1
    if-eqz p0, :cond_7

    .line 2
    .line 3
    invoke-static {}, Lׅ/ur0;->B()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, v0, Lׅ/q80;->y:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/nr0;->В()V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lׅ/nr0;->B:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto :goto_4

    .line 25
    :cond_0
    and-int/lit8 v2, p1, 0x2

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    iget-boolean v2, v0, Lׅ/q80;->P:Z

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    iget-object v2, v0, Lׅ/q80;->о:Lׅ/yr0;

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    iget-boolean v2, v2, Lׅ/yr0;->B:Z

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/q80;->X()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/4 v2, 0x0

    .line 52
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    const/4 v6, 0x0

    .line 57
    :goto_1
    if-ge v6, v5, :cond_6

    .line 58
    .line 59
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    check-cast v7, Lׅ/tr0;

    .line 64
    .line 65
    and-int/lit8 v8, p1, 0x1

    .line 66
    .line 67
    if-eqz v8, :cond_3

    .line 68
    .line 69
    invoke-virtual {v7}, Lׅ/tr0;->A()Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_3

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    if-eqz v2, :cond_4

    .line 77
    .line 78
    invoke-virtual {v7}, Lׅ/tr0;->A()Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-nez v8, :cond_4

    .line 83
    .line 84
    invoke-virtual {v7}, Lׅ/tr0;->В()Lׅ/lr0;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    iget-object v9, v0, Lׅ/q80;->p:Lׅ/vq0;

    .line 89
    .line 90
    if-eq v8, v9, :cond_4

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    invoke-virtual {v7, p0}, Lׅ/tr0;->x(Lׅ/nr0;)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    if-eqz v7, :cond_5

    .line 98
    .line 99
    :goto_2
    return v4

    .line 100
    :cond_5
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_6
    :goto_4
    return v3

    .line 104
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    const-string p1, "selector must not be null"

    .line 107
    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0
.end method

.method public static х()Lׅ/tr0;
    .locals 1

    .line 1
    invoke-static {}, Lׅ/ur0;->B()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lׅ/q80;->Х()Lׅ/tr0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method


# virtual methods
.method public final X(Lׅ/or0;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-static {}, Lׅ/ur0;->B()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ur0;->B:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lׅ/pr0;

    .line 20
    .line 21
    iget-object v3, v3, Lׅ/pr0;->B:Lׅ/or0;

    .line 22
    .line 23
    if-ne v3, p1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, -0x1

    .line 30
    :goto_1
    if-ltz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lׅ/q80;->К()V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void

    .line 43
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string v0, "callback must not be null"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method

.method public final В(Lׅ/nr0;Lׅ/or0;I)V
    .locals 6

    .line 1
    const-string v0, "selector must not be null"

    .line 2
    .line 3
    if-eqz p1, :cond_f

    .line 4
    .line 5
    if-eqz p2, :cond_e

    .line 6
    .line 7
    invoke-static {}, Lׅ/ur0;->B()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lׅ/ur0;->B:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Lׅ/pr0;

    .line 25
    .line 26
    iget-object v5, v5, Lׅ/pr0;->B:Lׅ/or0;

    .line 27
    .line 28
    if-ne v5, p2, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v4, -0x1

    .line 35
    :goto_1
    if-gez v4, :cond_2

    .line 36
    .line 37
    new-instance v2, Lׅ/pr0;

    .line 38
    .line 39
    invoke-direct {v2, p0, p2}, Lׅ/pr0;-><init>(Lׅ/ur0;Lׅ/or0;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    move-object v2, p2

    .line 51
    check-cast v2, Lׅ/pr0;

    .line 52
    .line 53
    :goto_2
    iget p2, v2, Lׅ/pr0;->A:I

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    if-eq p3, p2, :cond_3

    .line 57
    .line 58
    iput p3, v2, Lׅ/pr0;->A:I

    .line 59
    .line 60
    const/4 p2, 0x1

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/4 p2, 0x0

    .line 63
    :goto_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 64
    .line 65
    .line 66
    move-result-wide v4

    .line 67
    and-int/2addr p3, v1

    .line 68
    if-eqz p3, :cond_4

    .line 69
    .line 70
    const/4 p2, 0x1

    .line 71
    :cond_4
    iput-wide v4, v2, Lׅ/pr0;->х:J

    .line 72
    .line 73
    iget-object p3, v2, Lׅ/pr0;->А:Lׅ/nr0;

    .line 74
    .line 75
    invoke-virtual {p3}, Lׅ/nr0;->В()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Lׅ/nr0;->В()V

    .line 79
    .line 80
    .line 81
    iget-object p3, p3, Lׅ/nr0;->B:Ljava/util/List;

    .line 82
    .line 83
    iget-object v4, p1, Lׅ/nr0;->B:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {p3, v4}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    if-nez p3, :cond_c

    .line 90
    .line 91
    iget-object p2, v2, Lׅ/pr0;->А:Lׅ/nr0;

    .line 92
    .line 93
    if-eqz p2, :cond_b

    .line 94
    .line 95
    invoke-virtual {p2}, Lׅ/nr0;->В()V

    .line 96
    .line 97
    .line 98
    iget-object p3, p2, Lׅ/nr0;->B:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result p3

    .line 104
    if-nez p3, :cond_5

    .line 105
    .line 106
    new-instance p3, Ljava/util/ArrayList;

    .line 107
    .line 108
    iget-object p2, p2, Lׅ/nr0;->B:Ljava/util/List;

    .line 109
    .line 110
    invoke-direct {p3, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 111
    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_5
    const/4 p3, 0x0

    .line 115
    :goto_4
    invoke-virtual {p1}, Lׅ/nr0;->А()Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    if-nez p2, :cond_9

    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    :cond_6
    :goto_5
    if-ge v3, p2, :cond_9

    .line 130
    .line 131
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    add-int/lit8 v3, v3, 0x1

    .line 136
    .line 137
    check-cast v0, Ljava/lang/String;

    .line 138
    .line 139
    if-eqz v0, :cond_8

    .line 140
    .line 141
    if-nez p3, :cond_7

    .line 142
    .line 143
    new-instance p3, Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 146
    .line 147
    .line 148
    :cond_7
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    if-nez v4, :cond_6

    .line 153
    .line 154
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    const-string p2, "category must not be null"

    .line 161
    .line 162
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p1

    .line 166
    :cond_9
    if-nez p3, :cond_a

    .line 167
    .line 168
    sget-object p1, Lׅ/nr0;->А:Lׅ/nr0;

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_a
    new-instance p1, Landroid/os/Bundle;

    .line 172
    .line 173
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 174
    .line 175
    .line 176
    const-string p2, "controlCategories"

    .line 177
    .line 178
    invoke-virtual {p1, p2, p3}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 179
    .line 180
    .line 181
    new-instance p2, Lׅ/nr0;

    .line 182
    .line 183
    invoke-direct {p2, p1, p3}, Lׅ/nr0;-><init>(Landroid/os/Bundle;Ljava/util/ArrayList;)V

    .line 184
    .line 185
    .line 186
    move-object p1, p2

    .line 187
    :goto_6
    iput-object p1, v2, Lׅ/pr0;->А:Lׅ/nr0;

    .line 188
    .line 189
    goto :goto_7

    .line 190
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 191
    .line 192
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p1

    .line 196
    :cond_c
    move v1, p2

    .line 197
    :goto_7
    if-eqz v1, :cond_d

    .line 198
    .line 199
    invoke-static {}, Lׅ/ur0;->А()Lׅ/q80;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {p1}, Lׅ/q80;->К()V

    .line 204
    .line 205
    .line 206
    :cond_d
    return-void

    .line 207
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 208
    .line 209
    const-string p2, "callback must not be null"

    .line 210
    .line 211
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw p1

    .line 215
    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 216
    .line 217
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw p1
.end method
