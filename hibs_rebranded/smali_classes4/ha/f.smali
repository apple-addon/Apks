.class public final Lha/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/objectbox/BoxStore;

.field public final b:Ljava/net/URI;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lea/i;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public e:Lio/objectbox/sync/listener/SyncChangeListener;

.field public f:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lha/c;",
            ">;"
        }
    .end annotation
.end field

.field public h:I

.field public i:J

.field public j:J

.field public k:I

.field public l:I

.field public m:I

.field public n:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public o:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public p:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public q:Ljava/lang/String;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/objectbox/BoxStore;Ljava/lang/String;Lea/h;)V
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lha/f;->c:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 4
    const-string v0, "BoxStore is required."

    invoke-virtual {p0, p1, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "Sync server URL is required."

    invoke-virtual {p0, p2, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "Authenticator credentials are required."

    invoke-virtual {p0, p3, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-static {}, Lha/f;->k()V

    .line 8
    iput-object p1, p0, Lha/f;->a:Lio/objectbox/BoxStore;

    .line 9
    :try_start_0
    new-instance p1, Ljava/net/URI;

    invoke-direct {p1, p2}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lha/f;->b:Ljava/net/URI;
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    invoke-virtual {p0, p3}, Lha/f;->a(Lea/h;)Lha/f;

    return-void

    :catch_0
    move-exception p1

    .line 11
    new-instance p3, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Sync server URL is invalid: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p3
.end method

.method public constructor <init>(Lio/objectbox/BoxStore;Ljava/lang/String;[Lea/h;)V
    .locals 2
    .annotation build LV9/c;
    .end annotation

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lha/f;->c:Ljava/util/List;

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 15
    const-string v0, "BoxStore is required."

    invoke-virtual {p0, p1, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "Sync server URL is required."

    invoke-virtual {p0, p2, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "Authenticator credentials are required."

    invoke-virtual {p0, p3, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-static {}, Lha/f;->k()V

    .line 19
    iput-object p1, p0, Lha/f;->a:Lio/objectbox/BoxStore;

    .line 20
    :try_start_0
    new-instance p1, Ljava/net/URI;

    invoke-direct {p1, p2}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lha/f;->b:Ljava/net/URI;
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    array-length p1, p3

    const/4 p2, 0x0

    :goto_0
    if-ge p2, p1, :cond_0

    aget-object v0, p3, p2

    .line 22
    invoke-virtual {p0, v0}, Lha/f;->a(Lea/h;)Lha/f;

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    return-void

    :catch_0
    move-exception p1

    .line 23
    new-instance p3, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Sync server URL is invalid: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p3
.end method

.method public static k()V
    .locals 2

    .line 1
    invoke-static {}, Lio/objectbox/BoxStore;->i3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lio/objectbox/exception/FeatureNotAvailableException;

    .line 9
    .line 10
    const-string v1, "This library does not include ObjectBox Sync Server. Please visit https://objectbox.io/sync/ for options."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lio/objectbox/exception/FeatureNotAvailableException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method


# virtual methods
.method public A(I)Lha/f;
    .locals 0

    .line 1
    iput p1, p0, Lha/f;->m:I

    .line 2
    .line 3
    return-object p0
.end method

.method public a(Lea/h;)Lha/f;
    .locals 3

    .line 1
    const-string v0, "Authenticator credentials must not be null."

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lea/i;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Lea/i;

    .line 12
    .line 13
    invoke-virtual {v0}, Lea/h;->b()Lea/h$a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lha/f$a;->a:[I

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    aget v1, v2, v1

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    if-eq v1, v2, :cond_0

    .line 27
    .line 28
    const/4 v2, 0x2

    .line 29
    if-eq v1, v2, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x3

    .line 32
    if-eq v1, v2, :cond_0

    .line 33
    .line 34
    const/4 v2, 0x4

    .line 35
    if-eq v1, v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v0}, Lea/i;->u()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, Lha/f;->c:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v2, "Must not supply a token for a credential of type "

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lea/h;->b()Lea/h$a;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 78
    .line 79
    new-instance v1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v2, "Sync credentials of type "

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lea/h;->b()Lea/h$a;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string p1, " are not supported"

    .line 97
    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v0
.end method

.method public b()Lha/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lha/f;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_5

    .line 8
    .line 9
    invoke-virtual {p0}, Lha/f;->p()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v0, p0, Lha/f;->q:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lha/f;->p:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string v1, "To use JWT authentication, claimIss must be set"

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string v1, "To use JWT authentication, claimAud must be set"

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :cond_2
    :goto_0
    iget-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget v0, p0, Lha/f;->h:I

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    :cond_3
    iget-object v0, p0, Lha/f;->f:Ljava/lang/String;

    .line 53
    .line 54
    const-string v1, "Cluster ID must be set to use cluster features."

    .line 55
    .line 56
    invoke-virtual {p0, v0, v1}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_4
    new-instance v0, Lio/objectbox/sync/server/SyncServerImpl;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lio/objectbox/sync/server/SyncServerImpl;-><init>(Lha/f;)V

    .line 62
    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    const-string v1, "At least one authenticator is required."

    .line 68
    .line 69
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v0
.end method

.method public c()Lha/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lha/f;->b()Lha/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lha/e;->start()V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final d(LX9/i;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lha/f;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v0, v0, [I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget-object v2, p0, Lha/f;->c:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lha/f;->c:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lea/i;

    .line 25
    .line 26
    invoke-virtual {p0, p1, v2}, Lha/f;->f(LX9/i;Lea/i;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    aput v2, v0, v1

    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {p1, v0}, Lha/h;->i0(LX9/i;[I)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method public final e(LX9/i;)I
    .locals 4

    .line 1
    iget-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    new-array v0, v0, [I

    .line 18
    .line 19
    :goto_0
    iget-object v2, p0, Lha/f;->g:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-ge v1, v2, :cond_1

    .line 26
    .line 27
    iget-object v2, p0, Lha/f;->g:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lha/c;

    .line 34
    .line 35
    iget-object v3, v2, Lha/c;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v3}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    iget-object v2, v2, Lha/c;->b:Lea/i;

    .line 42
    .line 43
    invoke-virtual {p0, p1, v2}, Lha/f;->f(LX9/i;Lea/i;)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-static {p1, v3, v2}, Lha/b;->A(LX9/i;II)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    aput v2, v0, v1

    .line 52
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-static {p1, v0}, Lha/h;->j0(LX9/i;[I)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    return p1
.end method

.method public final f(LX9/i;Lea/i;)I
    .locals 3

    .line 1
    invoke-virtual {p2}, Lea/i;->t()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, v0}, Lea/b;->I(LX9/i;[B)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {p1}, Lea/b;->P(LX9/i;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lea/h;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-static {p1, v1, v2}, Lea/b;->A(LX9/i;J)V

    .line 21
    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-static {p1, v0}, Lea/b;->y(LX9/i;I)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-static {p1}, Lea/b;->L(LX9/i;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
.end method

.method public final g(LX9/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 1
    .param p2    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string p2, "Either publicKey or publicKeyUrl must be set"

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1, p2}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    move v0, p2

    .line 22
    const/4 p2, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    invoke-virtual {p1, p3}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    :goto_1
    invoke-virtual {p1, p4}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    invoke-virtual {p1, p5}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 33
    .line 34
    .line 35
    move-result p4

    .line 36
    invoke-static {p1}, Lha/d;->U(LX9/i;)V

    .line 37
    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-static {p1, v0}, Lha/d;->A(LX9/i;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    invoke-static {p1, p2}, Lha/d;->C(LX9/i;I)V

    .line 46
    .line 47
    .line 48
    :goto_2
    invoke-static {p1, p3}, Lha/d;->z(LX9/i;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1, p4}, Lha/d;->y(LX9/i;I)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Lha/d;->K(LX9/i;)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    return p1
.end method

.method public h()[B
    .locals 12

    .line 1
    new-instance v6, LX9/i;

    .line 2
    .line 3
    invoke-direct {v6}, LX9/i;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {v6, v0}, LX9/i;->N(Z)LX9/i;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lha/f;->b:Ljava/net/URI;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v6, v0}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    iget-object v0, p0, Lha/f;->d:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v6, v0}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    move v8, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v8, 0x0

    .line 32
    :goto_0
    iget-object v0, p0, Lha/f;->f:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v6, v0}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    move v9, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v9, 0x0

    .line 43
    :goto_1
    invoke-virtual {p0, v6}, Lha/f;->d(LX9/i;)I

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    invoke-virtual {p0, v6}, Lha/f;->e(LX9/i;)I

    .line 48
    .line 49
    .line 50
    move-result v11

    .line 51
    invoke-virtual {p0}, Lha/f;->p()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-object v2, p0, Lha/f;->n:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p0, Lha/f;->o:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v4, p0, Lha/f;->p:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v5, p0, Lha/f;->q:Ljava/lang/String;

    .line 64
    .line 65
    move-object v0, p0

    .line 66
    move-object v1, v6

    .line 67
    invoke-virtual/range {v0 .. v5}, Lha/f;->g(LX9/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    :cond_2
    iget-object v0, p0, Lha/f;->c:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lea/i;

    .line 88
    .line 89
    invoke-virtual {v2}, Lea/i;->r()V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    iget-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Lha/c;

    .line 110
    .line 111
    iget-object v2, v2, Lha/c;->b:Lea/i;

    .line 112
    .line 113
    invoke-virtual {v2}, Lea/i;->r()V

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_4
    invoke-static {v6}, Lha/h;->E0(LX9/i;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v6, v7}, Lha/h;->L(LX9/i;I)V

    .line 121
    .line 122
    .line 123
    invoke-static {v6, v10}, Lha/h;->A(LX9/i;I)V

    .line 124
    .line 125
    .line 126
    iget v0, p0, Lha/f;->k:I

    .line 127
    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    int-to-long v2, v0

    .line 131
    invoke-static {v6, v2, v3}, Lha/h;->J(LX9/i;J)V

    .line 132
    .line 133
    .line 134
    :cond_5
    iget v0, p0, Lha/f;->l:I

    .line 135
    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    int-to-long v2, v0

    .line 139
    invoke-static {v6, v2, v3}, Lha/h;->J(LX9/i;J)V

    .line 140
    .line 141
    .line 142
    :cond_6
    if-eqz v8, :cond_7

    .line 143
    .line 144
    invoke-static {v6, v8}, Lha/h;->B(LX9/i;I)V

    .line 145
    .line 146
    .line 147
    :cond_7
    iget v0, p0, Lha/f;->m:I

    .line 148
    .line 149
    if-eqz v0, :cond_8

    .line 150
    .line 151
    int-to-long v2, v0

    .line 152
    invoke-static {v6, v2, v3}, Lha/h;->M(LX9/i;J)V

    .line 153
    .line 154
    .line 155
    :cond_8
    iget-wide v2, p0, Lha/f;->i:J

    .line 156
    .line 157
    const-wide/16 v4, 0x0

    .line 158
    .line 159
    cmp-long v0, v2, v4

    .line 160
    .line 161
    if-eqz v0, :cond_9

    .line 162
    .line 163
    invoke-static {v6, v2, v3}, Lha/h;->F(LX9/i;J)V

    .line 164
    .line 165
    .line 166
    :cond_9
    iget-wide v2, p0, Lha/f;->j:J

    .line 167
    .line 168
    cmp-long v0, v2, v4

    .line 169
    .line 170
    if-eqz v0, :cond_a

    .line 171
    .line 172
    invoke-static {v6, v2, v3}, Lha/h;->G(LX9/i;J)V

    .line 173
    .line 174
    .line 175
    :cond_a
    if-eqz v9, :cond_b

    .line 176
    .line 177
    invoke-static {v6, v9}, Lha/h;->D(LX9/i;I)V

    .line 178
    .line 179
    .line 180
    :cond_b
    if-eqz v11, :cond_c

    .line 181
    .line 182
    invoke-static {v6, v11}, Lha/h;->E(LX9/i;I)V

    .line 183
    .line 184
    .line 185
    :cond_c
    iget v0, p0, Lha/f;->h:I

    .line 186
    .line 187
    if-eqz v0, :cond_d

    .line 188
    .line 189
    int-to-long v2, v0

    .line 190
    invoke-static {v6, v2, v3}, Lha/h;->C(LX9/i;J)V

    .line 191
    .line 192
    .line 193
    :cond_d
    if-eqz v1, :cond_e

    .line 194
    .line 195
    invoke-static {v6, v1}, Lha/h;->H(LX9/i;I)V

    .line 196
    .line 197
    .line 198
    :cond_e
    invoke-static {v6}, Lha/h;->m0(LX9/i;)I

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    invoke-virtual {v6, v0}, LX9/i;->G(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v6}, LX9/i;->d0()[B

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    return-object v0
.end method

.method public i(Ljava/lang/String;)Lha/f;
    .locals 1

    .line 1
    const-string v0, "Certificate path must not be null"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lha/f;->d:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public j(Lio/objectbox/sync/listener/SyncChangeListener;)Lha/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lha/f;->e:Lio/objectbox/sync/listener/SyncChangeListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public m(I)Lha/f;
    .locals 0

    .line 1
    iput p1, p0, Lha/f;->h:I

    .line 2
    .line 3
    return-object p0
.end method

.method public n(Ljava/lang/String;)Lha/f;
    .locals 1

    .line 1
    const-string v0, "Cluster ID must not be null"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lha/f;->l(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lha/f;->f:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public o(Ljava/lang/String;Lea/h;)Lha/f;
    .locals 2

    .line 1
    instance-of v0, p2, Lea/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lha/f;->g:Ljava/util/List;

    .line 6
    .line 7
    new-instance v1, Lha/c;

    .line 8
    .line 9
    check-cast p2, Lea/i;

    .line 10
    .line 11
    invoke-direct {v1, p1, p2}, Lha/c;-><init>(Ljava/lang/String;Lea/i;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v1, "Sync credentials of type "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lea/h;->b()Lea/h$a;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p2, " are not supported"

    .line 38
    .line 39
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lha/f;->n:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lha/f;->o:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public q(J)Lha/f;
    .locals 0

    .line 1
    iput-wide p1, p0, Lha/f;->i:J

    .line 2
    .line 3
    return-object p0
.end method

.method public r(J)Lha/f;
    .locals 0

    .line 1
    iput-wide p1, p0, Lha/f;->j:J

    .line 2
    .line 3
    return-object p0
.end method

.method public s(Ljava/lang/String;)Lha/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lha/f;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public t(Ljava/lang/String;)Lha/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lha/f;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public u(Ljava/lang/String;)Lha/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lha/f;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public v(Ljava/lang/String;)Lha/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lha/f;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public w(Ljava/lang/String;)Lha/f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {}, Lea/h;->m()Lea/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lha/f;->o(Ljava/lang/String;Lea/h;)Lha/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public x(Ljava/lang/String;Lea/h;)Lha/f;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lha/f;->o(Ljava/lang/String;Lea/h;)Lha/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y(I)Lha/f;
    .locals 0

    .line 1
    iput p1, p0, Lha/f;->k:I

    .line 2
    .line 3
    return-object p0
.end method

.method public z(I)Lha/f;
    .locals 0

    .line 1
    iput p1, p0, Lha/f;->l:I

    .line 2
    .line 3
    return-object p0
.end method
