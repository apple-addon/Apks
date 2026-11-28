.class public final Lio/objectbox/sync/SyncClientImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lea/g;


# annotations
.annotation build LV9/c;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;,
        Lio/objectbox/sync/SyncClientImpl$b;
    }
.end annotation


# instance fields
.field public a:Lio/objectbox/BoxStore;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final b:Ljava/lang/String;

.field public final c:Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;

.field public final d:Lea/a;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public volatile e:J

.field public volatile f:Lga/e;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public volatile g:Lga/b;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public volatile h:Lga/c;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public volatile i:Lga/f;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public volatile j:J

.field public volatile k:Z


# direct methods
.method public constructor <init>(Lio/objectbox/sync/a;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lio/objectbox/sync/a;->b:Lio/objectbox/BoxStore;

    .line 5
    .line 6
    iput-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->a:Lio/objectbox/BoxStore;

    .line 7
    .line 8
    invoke-virtual {p1}, Lio/objectbox/sync/a;->l()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p1, Lio/objectbox/sync/a;->a:Lfa/a;

    .line 15
    .line 16
    invoke-virtual {v1}, Lfa/a;->b()Lea/a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Lio/objectbox/sync/SyncClientImpl;->d:Lea/a;

    .line 21
    .line 22
    iget-object v1, p1, Lio/objectbox/sync/a;->b:Lio/objectbox/BoxStore;

    .line 23
    .line 24
    invoke-virtual {v1}, Lio/objectbox/BoxStore;->G1()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    iget-object v3, p1, Lio/objectbox/sync/a;->k:[Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v1, v2, v0, v3}, Lio/objectbox/sync/SyncClientImpl;->nativeCreate(JLjava/lang/String;[Ljava/lang/String;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    const-wide/16 v2, 0x0

    .line 35
    .line 36
    cmp-long v4, v0, v2

    .line 37
    .line 38
    if-eqz v4, :cond_7

    .line 39
    .line 40
    iput-wide v0, p0, Lio/objectbox/sync/SyncClientImpl;->e:J

    .line 41
    .line 42
    iget-object v2, p1, Lio/objectbox/sync/a;->m:Lio/objectbox/sync/a$a;

    .line 43
    .line 44
    sget-object v3, Lio/objectbox/sync/a$a;->b:Lio/objectbox/sync/a$a;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    const/4 v5, 0x1

    .line 48
    if-eq v2, v3, :cond_1

    .line 49
    .line 50
    sget-object v3, Lio/objectbox/sync/a$a;->a:Lio/objectbox/sync/a$a;

    .line 51
    .line 52
    if-eq v2, v3, :cond_0

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v2, 0x0

    .line 57
    :goto_0
    invoke-direct {p0, v0, v1, v2, v4}, Lio/objectbox/sync/SyncClientImpl;->nativeSetRequestUpdatesMode(JZZ)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-boolean v2, p1, Lio/objectbox/sync/a;->l:Z

    .line 61
    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    invoke-direct {p0, v0, v1, v5}, Lio/objectbox/sync/SyncClientImpl;->nativeSetUncommittedAcks(JZ)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-object v2, p1, Lio/objectbox/sync/a;->j:Lga/d;

    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Lio/objectbox/sync/SyncClientImpl;->U(Lga/d;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    iget-object v2, p1, Lio/objectbox/sync/a;->e:Lga/e;

    .line 76
    .line 77
    iput-object v2, p0, Lio/objectbox/sync/SyncClientImpl;->f:Lga/e;

    .line 78
    .line 79
    iget-object v2, p1, Lio/objectbox/sync/a;->f:Lga/b;

    .line 80
    .line 81
    iput-object v2, p0, Lio/objectbox/sync/SyncClientImpl;->g:Lga/b;

    .line 82
    .line 83
    iget-object v2, p1, Lio/objectbox/sync/a;->g:Lio/objectbox/sync/listener/SyncChangeListener;

    .line 84
    .line 85
    if-eqz v2, :cond_4

    .line 86
    .line 87
    invoke-virtual {p0, v2}, Lio/objectbox/sync/SyncClientImpl;->x(Lio/objectbox/sync/listener/SyncChangeListener;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object v2, p1, Lio/objectbox/sync/a;->h:Lga/c;

    .line 91
    .line 92
    iput-object v2, p0, Lio/objectbox/sync/SyncClientImpl;->h:Lga/c;

    .line 93
    .line 94
    iget-object v2, p1, Lio/objectbox/sync/a;->i:Lga/f;

    .line 95
    .line 96
    iput-object v2, p0, Lio/objectbox/sync/SyncClientImpl;->i:Lga/f;

    .line 97
    .line 98
    :goto_1
    new-instance v2, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;

    .line 99
    .line 100
    const/4 v3, 0x0

    .line 101
    invoke-direct {v2, p0, v3}, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;-><init>(Lio/objectbox/sync/SyncClientImpl;Lio/objectbox/sync/SyncClientImpl$a;)V

    .line 102
    .line 103
    .line 104
    iput-object v2, p0, Lio/objectbox/sync/SyncClientImpl;->c:Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;

    .line 105
    .line 106
    invoke-direct {p0, v0, v1, v2}, Lio/objectbox/sync/SyncClientImpl;->nativeSetListener(JLio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p1, Lio/objectbox/sync/a;->d:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-ne v0, v5, :cond_5

    .line 116
    .line 117
    iget-object v0, p1, Lio/objectbox/sync/a;->d:Ljava/util/List;

    .line 118
    .line 119
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Lea/h;

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Lio/objectbox/sync/SyncClientImpl;->o0(Lea/h;)V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_5
    iget-object v0, p1, Lio/objectbox/sync/a;->d:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-le v0, v5, :cond_6

    .line 136
    .line 137
    iget-object v0, p1, Lio/objectbox/sync/a;->d:Ljava/util/List;

    .line 138
    .line 139
    new-array v1, v4, [Lea/h;

    .line 140
    .line 141
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, [Lea/h;

    .line 146
    .line 147
    invoke-virtual {p0, v0}, Lio/objectbox/sync/SyncClientImpl;->K1([Lea/h;)V

    .line 148
    .line 149
    .line 150
    :goto_2
    iget-object p1, p1, Lio/objectbox/sync/a;->b:Lio/objectbox/BoxStore;

    .line 151
    .line 152
    invoke-static {p1, p0}, LS9/j;->i(Lio/objectbox/BoxStore;Lea/g;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    const-string v0, "No credentials provided"

    .line 159
    .line 160
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p1

    .line 164
    :cond_7
    new-instance p1, Ljava/lang/RuntimeException;

    .line 165
    .line 166
    const-string v0, "Failed to create sync client: handle is zero."

    .line 167
    .line 168
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p1
.end method

.method public static synthetic c(Lio/objectbox/sync/SyncClientImpl;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static synthetic e(Lio/objectbox/sync/SyncClientImpl;JJ)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lio/objectbox/sync/SyncClientImpl;->nativeObjectsMessageSend(JJ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Lio/objectbox/sync/SyncClientImpl;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lio/objectbox/sync/SyncClientImpl;->j:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic g(Lio/objectbox/sync/SyncClientImpl;)Lga/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/objectbox/sync/SyncClientImpl;->f:Lga/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lio/objectbox/sync/SyncClientImpl;)Lga/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/objectbox/sync/SyncClientImpl;->g:Lga/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(Lio/objectbox/sync/SyncClientImpl;)Lga/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/objectbox/sync/SyncClientImpl;->i:Lga/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lio/objectbox/sync/SyncClientImpl;)Lga/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/objectbox/sync/SyncClientImpl;->h:Lga/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(Lio/objectbox/sync/SyncClientImpl;JLjava/lang/String;)J
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lio/objectbox/sync/SyncClientImpl;->nativeObjectsMessageStart(JLjava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private native nativeAddLoginCredentials(JJ[BZ)V
    .param p5    # [B
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method private native nativeAddLoginCredentialsUserPassword(JJLjava/lang/String;Ljava/lang/String;Z)V
.end method

.method private native nativeCancelUpdates(J)Z
.end method

.method private static native nativeCreate(JLjava/lang/String;[Ljava/lang/String;)J
    .param p3    # [Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method private native nativeDelete(J)V
.end method

.method private native nativeGetState(J)I
.end method

.method private native nativeObjectsMessageAddBytes(JJ[BZ)V
.end method

.method private native nativeObjectsMessageAddString(JJLjava/lang/String;)V
.end method

.method private native nativeObjectsMessageSend(JJ)Z
.end method

.method private native nativeObjectsMessageStart(JLjava/lang/String;)J
    .param p3    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method private native nativeRequestFullSync(JZ)Z
.end method

.method private native nativeRequestUpdates(JZ)Z
.end method

.method private native nativeRoundtripTime(J)J
.end method

.method private native nativeServerTime(J)J
.end method

.method private native nativeServerTimeDiff(J)J
.end method

.method private native nativeSetListener(JLio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;)V
    .param p3    # Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method private native nativeSetLoginInfo(JJ[B)V
    .param p5    # [B
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method private native nativeSetLoginInfoUserPassword(JJLjava/lang/String;Ljava/lang/String;)V
.end method

.method private native nativeSetRequestUpdatesMode(JZZ)V
.end method

.method private native nativeSetSyncChangesListener(JLio/objectbox/sync/listener/SyncChangeListener;)V
    .param p3    # Lio/objectbox/sync/listener/SyncChangeListener;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
.end method

.method private native nativeSetUncommittedAcks(JZ)V
.end method

.method private native nativeStart(J)V
.end method

.method private native nativeStop(J)V
.end method

.method private native nativeTriggerReconnect(J)Z
.end method

.method public static synthetic p(Lio/objectbox/sync/SyncClientImpl;JJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lio/objectbox/sync/SyncClientImpl;->nativeObjectsMessageAddString(JJLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lio/objectbox/sync/SyncClientImpl;JJ[BZ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lio/objectbox/sync/SyncClientImpl;->nativeObjectsMessageAddBytes(JJ[BZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A2(Lga/f;)V
    .locals 0
    .param p1    # Lga/f;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->i:Lga/f;

    .line 2
    .line 3
    return-void
.end method

.method public C()Lea/o;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeGetState(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Lea/o;->b(I)Lea/o;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public D()Z
    .locals 3
    .annotation build LV9/b;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {p0, v0, v1, v2}, Lio/objectbox/sync/SyncClientImpl;->nativeRequestFullSync(JZ)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public E(Lga/c;)V
    .locals 0
    .param p1    # Lga/c;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->h:Lga/c;

    .line 2
    .line 3
    return-void
.end method

.method public K0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public K1([Lea/h;)V
    .locals 13

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p1

    .line 6
    if-ge v1, v2, :cond_3

    .line 7
    .line 8
    aget-object v2, p1, v1

    .line 9
    .line 10
    array-length v3, p1

    .line 11
    const/4 v4, 0x1

    .line 12
    sub-int/2addr v3, v4

    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    const/4 v12, 0x1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 v12, 0x0

    .line 18
    :goto_1
    instance-of v3, v2, Lea/i;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    check-cast v2, Lea/i;

    .line 23
    .line 24
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 25
    .line 26
    .line 27
    move-result-wide v6

    .line 28
    invoke-virtual {v2}, Lea/h;->c()J

    .line 29
    .line 30
    .line 31
    move-result-wide v8

    .line 32
    invoke-virtual {v2}, Lea/i;->t()[B

    .line 33
    .line 34
    .line 35
    move-result-object v10

    .line 36
    move-object v5, p0

    .line 37
    move v11, v12

    .line 38
    invoke-direct/range {v5 .. v11}, Lio/objectbox/sync/SyncClientImpl;->nativeAddLoginCredentials(JJ[BZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Lea/i;->r()V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    instance-of v3, v2, Lea/j;

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    check-cast v2, Lea/j;

    .line 50
    .line 51
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 52
    .line 53
    .line 54
    move-result-wide v6

    .line 55
    invoke-virtual {v2}, Lea/h;->c()J

    .line 56
    .line 57
    .line 58
    move-result-wide v8

    .line 59
    invoke-virtual {v2}, Lea/j;->s()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    invoke-virtual {v2}, Lea/j;->r()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    move-object v5, p0

    .line 68
    invoke-direct/range {v5 .. v12}, Lio/objectbox/sync/SyncClientImpl;->nativeAddLoginCredentialsUserPassword(JJLjava/lang/String;Ljava/lang/String;Z)V

    .line 69
    .line 70
    .line 71
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 75
    .line 76
    const-string v0, "credentials is not a supported type"

    .line 77
    .line 78
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_3
    return-void

    .line 83
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 84
    .line 85
    const-string v0, "credentials must not be null"

    .line 86
    .line 87
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1
.end method

.method public M1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeCancelUpdates(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public N()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {p0, v0, v1, v2}, Lio/objectbox/sync/SyncClientImpl;->nativeRequestUpdates(JZ)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public U(Lga/d;)V
    .locals 0
    .param p1    # Lga/d;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->f:Lga/e;

    .line 2
    .line 3
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->g:Lga/b;

    .line 4
    .line 5
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->i:Lga/f;

    .line 6
    .line 7
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->h:Lga/c;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lio/objectbox/sync/SyncClientImpl;->x(Lio/objectbox/sync/listener/SyncChangeListener;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public U0(J)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lio/objectbox/sync/SyncClientImpl;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->start()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->c:Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;

    .line 9
    .line 10
    invoke-virtual {v0, p1, p2}, Lio/objectbox/sync/SyncClientImpl$InternalSyncClientListener;->a(J)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public X0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeTriggerReconnect(J)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Y(Lga/e;)V
    .locals 0
    .param p1    # Lga/e;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->f:Lga/e;

    .line 2
    .line 3
    return-void
.end method

.method public Z0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeServerTime(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public b2()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeServerTimeDiff(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public c2()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lio/objectbox/sync/SyncClientImpl;->j:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public close()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->d:Lea/a;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lea/a;->d()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->a:Lio/objectbox/BoxStore;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {v0}, Lio/objectbox/BoxStore;->J1()Lea/g;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-ne v1, p0, :cond_1

    .line 22
    .line 23
    invoke-static {v0, v2}, LS9/j;->i(Lio/objectbox/BoxStore;Lea/g;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iput-object v2, p0, Lio/objectbox/sync/SyncClientImpl;->a:Lio/objectbox/BoxStore;

    .line 27
    .line 28
    :cond_2
    iget-wide v0, p0, Lio/objectbox/sync/SyncClientImpl;->e:J

    .line 29
    .line 30
    const-wide/16 v2, 0x0

    .line 31
    .line 32
    iput-wide v2, p0, Lio/objectbox/sync/SyncClientImpl;->e:J

    .line 33
    .line 34
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    cmp-long v4, v0, v2

    .line 36
    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeDelete(J)V

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void

    .line 43
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw v0
.end method

.method public e1(Lga/b;)V
    .locals 0
    .param p1    # Lga/b;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl;->g:Lga/b;

    .line 2
    .line 3
    return-void
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->close()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public g3()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeRoundtripTime(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public h3()Z
    .locals 3
    .annotation build LV9/b;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {p0, v0, v1, v2}, Lio/objectbox/sync/SyncClientImpl;->nativeRequestFullSync(JZ)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public isStarted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lio/objectbox/sync/SyncClientImpl;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public o0(Lea/h;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    instance-of v0, p1, Lea/i;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lea/i;

    .line 8
    .line 9
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {p1}, Lea/h;->c()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    invoke-virtual {p1}, Lea/i;->t()[B

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    move-object v0, p0

    .line 22
    invoke-direct/range {v0 .. v5}, Lio/objectbox/sync/SyncClientImpl;->nativeSetLoginInfo(JJ[B)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lea/i;->r()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    instance-of v0, p1, Lea/j;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast p1, Lea/j;

    .line 34
    .line 35
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-virtual {p1}, Lea/h;->c()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    invoke-virtual {p1}, Lea/j;->s()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {p1}, Lea/j;->r()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    move-object v0, p0

    .line 52
    invoke-direct/range {v0 .. v6}, Lio/objectbox/sync/SyncClientImpl;->nativeSetLoginInfoUserPassword(JJLjava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void

    .line 56
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 57
    .line 58
    const-string v0, "credentials is not a supported type"

    .line 59
    .line 60
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    const-string v0, "credentials must not be null"

    .line 67
    .line 68
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public p1(JLjava/lang/String;)Lea/d;
    .locals 7
    .param p3    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    new-instance v6, Lio/objectbox/sync/SyncClientImpl$b;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, v6

    .line 5
    move-object v1, p0

    .line 6
    move-wide v2, p1

    .line 7
    move-object v4, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Lio/objectbox/sync/SyncClientImpl$b;-><init>(Lio/objectbox/sync/SyncClientImpl;JLjava/lang/String;Lio/objectbox/sync/SyncClientImpl$a;)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public declared-synchronized start()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeStart(J)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lio/objectbox/sync/SyncClientImpl;->k:Z

    .line 11
    .line 12
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->d:Lea/a;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lea/a;->e(Lea/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit p0

    .line 25
    throw v0
.end method

.method public declared-synchronized stop()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl;->d:Lea/a;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lea/a;->d()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-direct {p0, v0, v1}, Lio/objectbox/sync/SyncClientImpl;->nativeStop(J)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lio/objectbox/sync/SyncClientImpl;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :goto_1
    monitor-exit p0

    .line 25
    throw v0
.end method

.method public final u()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lio/objectbox/sync/SyncClientImpl;->e:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "SyncClient already closed"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public w2()Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lio/objectbox/sync/SyncClientImpl;->j:J

    .line 2
    .line 3
    const-wide/16 v2, 0x14

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public x(Lio/objectbox/sync/listener/SyncChangeListener;)V
    .locals 2
    .param p1    # Lio/objectbox/sync/listener/SyncChangeListener;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, v0, v1, p1}, Lio/objectbox/sync/SyncClientImpl;->nativeSetSyncChangesListener(JLio/objectbox/sync/listener/SyncChangeListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public z0()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl;->u()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {p0, v0, v1, v2}, Lio/objectbox/sync/SyncClientImpl;->nativeRequestUpdates(JZ)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method
