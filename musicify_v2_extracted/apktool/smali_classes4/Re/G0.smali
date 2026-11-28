.class public final LRe/G0;
.super LRe/Y3;
.source "MusicApp"

# interfaces
.implements LRe/l;


# instance fields
.field public final H:LF/a;

.field public final d:LF/a;

.field public final e:LF/a;

.field public final f:LF/a;

.field public final g:LF/a;

.field public final h:LF/a;

.field public final j:LF/a;

.field public final k:LRe/J0;

.field public final l:LJi/d;

.field public final x:LF/a;

.field public final y:LF/a;


# direct methods
.method public constructor <init>(LRe/c4;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LRe/Y3;-><init>(LRe/c4;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LF/a;

    .line 5
    .line 6
    invoke-direct {p1}, LF/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LRe/G0;->d:LF/a;

    .line 10
    .line 11
    new-instance p1, LF/a;

    .line 12
    .line 13
    invoke-direct {p1}, LF/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LRe/G0;->e:LF/a;

    .line 17
    .line 18
    new-instance p1, LF/a;

    .line 19
    .line 20
    invoke-direct {p1}, LF/a;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LRe/G0;->f:LF/a;

    .line 24
    .line 25
    new-instance p1, LF/a;

    .line 26
    .line 27
    invoke-direct {p1}, LF/a;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LRe/G0;->g:LF/a;

    .line 31
    .line 32
    new-instance p1, LF/a;

    .line 33
    .line 34
    invoke-direct {p1}, LF/a;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LRe/G0;->h:LF/a;

    .line 38
    .line 39
    new-instance p1, LF/a;

    .line 40
    .line 41
    invoke-direct {p1}, LF/a;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LRe/G0;->x:LF/a;

    .line 45
    .line 46
    new-instance p1, LF/a;

    .line 47
    .line 48
    invoke-direct {p1}, LF/a;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, LRe/G0;->y:LF/a;

    .line 52
    .line 53
    new-instance p1, LF/a;

    .line 54
    .line 55
    invoke-direct {p1}, LF/a;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LRe/G0;->H:LF/a;

    .line 59
    .line 60
    new-instance p1, LF/a;

    .line 61
    .line 62
    invoke-direct {p1}, LF/a;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LRe/G0;->j:LF/a;

    .line 66
    .line 67
    new-instance p1, LRe/J0;

    .line 68
    .line 69
    invoke-direct {p1, p0}, LRe/J0;-><init>(LRe/G0;)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, LRe/G0;->k:LRe/J0;

    .line 73
    .line 74
    new-instance p1, LJi/d;

    .line 75
    .line 76
    invoke-direct {p1, p0}, LJi/d;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, LRe/G0;->l:LJi/d;

    .line 80
    .line 81
    return-void
.end method

.method public static q(Lcom/google/android/gms/internal/measurement/t1;)LF/a;
    .locals 3

    .line 1
    new-instance v0, LF/a;

    .line 2
    .line 3
    invoke-direct {v0}, LF/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t1;->K()Lcom/google/android/gms/internal/measurement/C3;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/google/android/gms/internal/measurement/x1;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/x1;->t()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/x1;->u()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v2, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-object v0
.end method

.method public static r(Lcom/google/android/gms/internal/measurement/q1$e;)LRe/y1$a;
    .locals 1

    .line 1
    sget-object v0, LRe/N0;->b:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p0, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p0, v0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, LRe/y1$a;->zzd:LRe/y1$a;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    sget-object p0, LRe/y1$a;->zzc:LRe/y1$a;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_2
    sget-object p0, LRe/y1$a;->zzb:LRe/y1$a;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_3
    sget-object p0, LRe/y1$a;->zza:LRe/y1$a;

    .line 33
    .line 34
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;LRe/y1$a;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/q1;->v()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/google/android/gms/internal/measurement/q1$a;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/q1$a;->u()Lcom/google/android/gms/internal/measurement/q1$e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, LRe/G0;->r(Lcom/google/android/gms/internal/measurement/q1$e;)LRe/y1$a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-ne p2, v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/q1$a;->t()Lcom/google/android/gms/internal/measurement/q1$d;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, Lcom/google/android/gms/internal/measurement/q1$d;->zzb:Lcom/google/android/gms/internal/measurement/q1$d;

    .line 49
    .line 50
    if-ne p0, p1, :cond_2

    .line 51
    .line 52
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method public final B(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "ecommerce_purchase"

    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-string v0, "purchase"

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_4

    .line 23
    .line 24
    const-string v0, "refund"

    .line 25
    .line 26
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object p0, p0, LRe/G0;->g:LF/a;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Ljava/util/Map;

    .line 40
    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/Boolean;

    .line 48
    .line 49
    if-nez p0, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0

    .line 57
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 58
    return p0

    .line 59
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 60
    return p0
.end method

.method public final C(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "measurement.upload.blacklist_internal"

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "1"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {p2}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string v0, "measurement.upload.blacklist_public"

    .line 29
    .line 30
    invoke-virtual {p0, p1, v0}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-static {p2}, LRe/o4;->o0(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :goto_0
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_1
    iget-object p0, p0, LRe/G0;->f:LF/a;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Ljava/util/Map;

    .line 55
    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Ljava/lang/Boolean;

    .line 63
    .line 64
    if-nez p0, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    return p0

    .line 72
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 73
    return p0
.end method

.method public final D(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LRe/G0;->x:LF/a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    return-object p0
.end method

.method public final E(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LRe/G0;->e:LF/a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/util/Set;

    .line 20
    .line 21
    const-string p1, "app_instance_id"

    .line 22
    .line 23
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final F(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LRe/G0;->e:LF/a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Set;

    .line 20
    .line 21
    const-string v1, "os_version"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Ljava/util/Set;

    .line 34
    .line 35
    const-string p1, "device_info"

    .line 36
    .line 37
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    :cond_0
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_1
    const/4 p0, 0x0

    .line 46
    return p0
.end method

.method public final G(Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRe/G0;->h:LF/a;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, LRe/T3;->i()LRe/o;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, p1}, LRe/o;->i0(Ljava/lang/String;)LRe/q;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, LRe/G0;->H:LF/a;

    .line 27
    .line 28
    iget-object v3, p0, LRe/G0;->y:LF/a;

    .line 29
    .line 30
    iget-object v4, p0, LRe/G0;->x:LF/a;

    .line 31
    .line 32
    iget-object v5, p0, LRe/G0;->d:LF/a;

    .line 33
    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {v5, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    iget-object v5, p0, LRe/G0;->f:LF/a;

    .line 41
    .line 42
    invoke-virtual {v5, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    iget-object v5, p0, LRe/G0;->e:LF/a;

    .line 46
    .line 47
    invoke-virtual {v5, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    iget-object v5, p0, LRe/G0;->g:LF/a;

    .line 51
    .line 52
    invoke-virtual {v5, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    iget-object p0, p0, LRe/G0;->j:LF/a;

    .line 68
    .line 69
    invoke-virtual {p0, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_0
    iget-object v6, v1, LRe/q;->a:[B

    .line 74
    .line 75
    invoke-virtual {p0, p1, v6}, LRe/G0;->t(Ljava/lang/String;[B)Lcom/google/android/gms/internal/measurement/t1;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    check-cast v6, Lcom/google/android/gms/internal/measurement/t1$a;

    .line 84
    .line 85
    invoke-virtual {p0, p1, v6}, LRe/G0;->u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1$a;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    check-cast v7, Lcom/google/android/gms/internal/measurement/t1;

    .line 93
    .line 94
    invoke-static {v7}, LRe/G0;->q(Lcom/google/android/gms/internal/measurement/t1;)LF/a;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-virtual {v5, p1, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Lcom/google/android/gms/internal/measurement/t1;

    .line 106
    .line 107
    invoke-virtual {v0, p1, v5}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 115
    .line 116
    invoke-virtual {p0, p1, v0}, LRe/G0;->v(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1;)V

    .line 117
    .line 118
    .line 119
    iget-object p0, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 120
    .line 121
    check-cast p0, Lcom/google/android/gms/internal/measurement/t1;

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t1;->G()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {v4, p1, p0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    iget-object p0, v1, LRe/q;->b:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v3, p1, p0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    iget-object p0, v1, LRe/q;->c:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v2, p1, p0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    :cond_1
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LRe/G0;->d:LF/a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/util/Map;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/lang/String;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public final o()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(Ljava/lang/String;)J
    .locals 2

    .line 1
    const-string v0, "measurement.account.time_zone_offset_minutes"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LRe/G0;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-wide p0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 28
    .line 29
    const-string v1, "Unable to parse timezone offset. appId"

    .line 30
    .line 31
    invoke-virtual {p0, v1, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    const-wide/16 p0, 0x0

    .line 35
    .line 36
    return-wide p0
.end method

.method public final s(Ljava/lang/String;LRe/y1$a;)LRe/A1;
    .locals 1

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, LRe/G0;->y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget-object p0, LRe/A1;->zza:LRe/A1;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/q1;->x()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_4

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/google/android/gms/internal/measurement/q1$a;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/q1$a;->u()Lcom/google/android/gms/internal/measurement/q1$e;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0}, LRe/G0;->r(Lcom/google/android/gms/internal/measurement/q1$e;)LRe/y1$a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-ne v0, p2, :cond_1

    .line 45
    .line 46
    sget-object p0, LRe/N0;->c:[I

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/q1$a;->t()Lcom/google/android/gms/internal/measurement/q1$d;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    aget p0, p0, p1

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    if-eq p0, p1, :cond_3

    .line 60
    .line 61
    const/4 p1, 0x2

    .line 62
    if-eq p0, p1, :cond_2

    .line 63
    .line 64
    sget-object p0, LRe/A1;->zza:LRe/A1;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_2
    sget-object p0, LRe/A1;->zzd:LRe/A1;

    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_3
    sget-object p0, LRe/A1;->zzc:LRe/A1;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_4
    sget-object p0, LRe/A1;->zza:LRe/A1;

    .line 74
    .line 75
    return-object p0
.end method

.method public final t(Ljava/lang/String;[B)Lcom/google/android/gms/internal/measurement/t1;
    .locals 7

    .line 1
    const-string v0, "Unable to merge remote config. appId"

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t1;->D()Lcom/google/android/gms/internal/measurement/t1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t1;->B()Lcom/google/android/gms/internal/measurement/t1$a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, p2}, LRe/j4;->y(Lcom/google/android/gms/internal/measurement/t3$b;[B)Lcom/google/android/gms/internal/measurement/t3$b;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lcom/google/android/gms/internal/measurement/t1$a;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lcom/google/android/gms/internal/measurement/t1;

    .line 25
    .line 26
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 31
    .line 32
    const-string v2, "Parsed config. version, gmp_app_id"

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->O()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->z()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p2

    .line 51
    goto :goto_1

    .line 52
    :catch_1
    move-exception p2

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    move-object v3, v4

    .line 55
    :goto_0
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->M()Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_2

    .line 60
    .line 61
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->F()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    :cond_2
    invoke-virtual {v1, v2, v3, v4}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/google/android/gms/internal/measurement/B3; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    return-object p2

    .line 69
    :goto_1
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 78
    .line 79
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t1;->D()Lcom/google/android/gms/internal/measurement/t1;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :goto_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 96
    .line 97
    invoke-virtual {p0, v0, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t1;->D()Lcom/google/android/gms/internal/measurement/t1;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
.end method

.method public final u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1$a;)V
    .locals 10

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LF/a;

    .line 7
    .line 8
    invoke-direct {v1}, LF/a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, LF/a;

    .line 12
    .line 13
    invoke-direct {v2}, LF/a;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v3, LF/a;

    .line 17
    .line 18
    invoke-direct {v3}, LF/a;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v4, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 22
    .line 23
    check-cast v4, Lcom/google/android/gms/internal/measurement/t1;

    .line 24
    .line 25
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t1;->I()Lcom/google/android/gms/internal/measurement/C3;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    check-cast v5, Lcom/google/android/gms/internal/measurement/r1;

    .line 48
    .line 49
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/r1;->t()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 v4, 0x0

    .line 58
    :goto_1
    iget-object v5, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 59
    .line 60
    check-cast v5, Lcom/google/android/gms/internal/measurement/t1;

    .line 61
    .line 62
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t1;->x()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-ge v4, v5, :cond_8

    .line 67
    .line 68
    iget-object v5, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 69
    .line 70
    check-cast v5, Lcom/google/android/gms/internal/measurement/t1;

    .line 71
    .line 72
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/measurement/t1;->u(I)Lcom/google/android/gms/internal/measurement/s1;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Lcom/google/android/gms/internal/measurement/s1$a;

    .line 81
    .line 82
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1$a;->m()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    if-eqz v6, :cond_1

    .line 91
    .line 92
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const-string v6, "EventConfig contained null event name"

    .line 97
    .line 98
    iget-object v5, v5, LRe/m0;->j:LRe/o0;

    .line 99
    .line 100
    invoke-virtual {v5, v6}, LRe/o0;->b(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_3

    .line 104
    .line 105
    :cond_1
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1$a;->m()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1$a;->m()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    sget-object v8, LRe/D1;->b:[Ljava/lang/String;

    .line 114
    .line 115
    sget-object v9, LRe/D1;->d:[Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {v7, v8, v9}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-nez v8, :cond_2

    .line 126
    .line 127
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 128
    .line 129
    .line 130
    iget-object v8, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 131
    .line 132
    check-cast v8, Lcom/google/android/gms/internal/measurement/s1;

    .line 133
    .line 134
    invoke-static {v8, v7}, Lcom/google/android/gms/internal/measurement/s1;->u(Lcom/google/android/gms/internal/measurement/s1;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 138
    .line 139
    .line 140
    iget-object v7, p2, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 141
    .line 142
    check-cast v7, Lcom/google/android/gms/internal/measurement/t1;

    .line 143
    .line 144
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    check-cast v8, Lcom/google/android/gms/internal/measurement/s1;

    .line 149
    .line 150
    invoke-static {v7, v4, v8}, Lcom/google/android/gms/internal/measurement/t1;->w(Lcom/google/android/gms/internal/measurement/t1;ILcom/google/android/gms/internal/measurement/s1;)V

    .line 151
    .line 152
    .line 153
    :cond_2
    iget-object v7, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 154
    .line 155
    check-cast v7, Lcom/google/android/gms/internal/measurement/s1;

    .line 156
    .line 157
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/s1;->z()Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_3

    .line 162
    .line 163
    iget-object v7, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 164
    .line 165
    check-cast v7, Lcom/google/android/gms/internal/measurement/s1;

    .line 166
    .line 167
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/s1;->x()Z

    .line 168
    .line 169
    .line 170
    move-result v7

    .line 171
    if-eqz v7, :cond_3

    .line 172
    .line 173
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-virtual {v1, v6, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    :cond_3
    iget-object v6, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 179
    .line 180
    check-cast v6, Lcom/google/android/gms/internal/measurement/s1;

    .line 181
    .line 182
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/s1;->A()Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v6, :cond_4

    .line 187
    .line 188
    iget-object v6, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 189
    .line 190
    check-cast v6, Lcom/google/android/gms/internal/measurement/s1;

    .line 191
    .line 192
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/s1;->y()Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    if-eqz v6, :cond_4

    .line 197
    .line 198
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1$a;->m()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-virtual {v2, v6, v7}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    :cond_4
    iget-object v6, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 208
    .line 209
    check-cast v6, Lcom/google/android/gms/internal/measurement/s1;

    .line 210
    .line 211
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/s1;->B()Z

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    if-eqz v6, :cond_7

    .line 216
    .line 217
    iget-object v6, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 218
    .line 219
    check-cast v6, Lcom/google/android/gms/internal/measurement/s1;

    .line 220
    .line 221
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/s1;->t()I

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    const/4 v7, 0x2

    .line 226
    if-lt v6, v7, :cond_6

    .line 227
    .line 228
    iget-object v6, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 229
    .line 230
    check-cast v6, Lcom/google/android/gms/internal/measurement/s1;

    .line 231
    .line 232
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/s1;->t()I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    const v7, 0xffff

    .line 237
    .line 238
    .line 239
    if-le v6, v7, :cond_5

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_5
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1$a;->m()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 247
    .line 248
    check-cast v5, Lcom/google/android/gms/internal/measurement/s1;

    .line 249
    .line 250
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1;->t()I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-virtual {v3, v6, v5}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    goto :goto_3

    .line 262
    :cond_6
    :goto_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1$a;->m()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 271
    .line 272
    check-cast v5, Lcom/google/android/gms/internal/measurement/s1;

    .line 273
    .line 274
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/s1;->t()I

    .line 275
    .line 276
    .line 277
    move-result v5

    .line 278
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    iget-object v6, v6, LRe/m0;->j:LRe/o0;

    .line 283
    .line 284
    const-string v8, "Invalid sampling rate. Event name, sample rate"

    .line 285
    .line 286
    invoke-virtual {v6, v8, v7, v5}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    :cond_7
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 290
    .line 291
    goto/16 :goto_1

    .line 292
    .line 293
    :cond_8
    iget-object p2, p0, LRe/G0;->e:LF/a;

    .line 294
    .line 295
    invoke-virtual {p2, p1, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    iget-object p2, p0, LRe/G0;->f:LF/a;

    .line 299
    .line 300
    invoke-virtual {p2, p1, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    iget-object p2, p0, LRe/G0;->g:LF/a;

    .line 304
    .line 305
    invoke-virtual {p2, p1, v2}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    iget-object p0, p0, LRe/G0;->j:LF/a;

    .line 309
    .line 310
    invoke-virtual {p0, p1, v3}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    return-void
.end method

.method public final v(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->t()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LRe/G0;->k:LRe/J0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LF/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->t()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 26
    .line 27
    const-string v3, "EES programs found"

    .line 28
    .line 29
    invoke-virtual {v0, v2, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/t1;->J()Lcom/google/android/gms/internal/measurement/C3;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/google/android/gms/internal/measurement/d2;

    .line 42
    .line 43
    :try_start_0
    new-instance v0, Lcom/google/android/gms/internal/measurement/A;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/A;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v2, v0, Lcom/google/android/gms/internal/measurement/A;->a:Lcom/google/android/gms/internal/measurement/U0;

    .line 49
    .line 50
    const-string v3, "internal.remoteConfig"

    .line 51
    .line 52
    new-instance v4, LRe/F0;

    .line 53
    .line 54
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p0, v4, LRe/F0;->a:LRe/G0;

    .line 58
    .line 59
    iput-object p1, v4, LRe/F0;->b:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v5, v2, Lcom/google/android/gms/internal/measurement/U0;->d:Lcom/google/android/gms/internal/measurement/K3;

    .line 62
    .line 63
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/K3;->a:Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    const-string v3, "internal.appMetadata"

    .line 69
    .line 70
    new-instance v4, LRe/I0;

    .line 71
    .line 72
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p0, v4, LRe/I0;->a:LRe/G0;

    .line 76
    .line 77
    iput-object p1, v4, LRe/I0;->b:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v5, v2, Lcom/google/android/gms/internal/measurement/U0;->d:Lcom/google/android/gms/internal/measurement/K3;

    .line 80
    .line 81
    iget-object v5, v5, Lcom/google/android/gms/internal/measurement/K3;->a:Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    const-string v3, "internal.logger"

    .line 87
    .line 88
    new-instance v4, LRe/H0;

    .line 89
    .line 90
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p0, v4, LRe/H0;->a:LRe/G0;

    .line 94
    .line 95
    iget-object v2, v2, Lcom/google/android/gms/internal/measurement/U0;->d:Lcom/google/android/gms/internal/measurement/K3;

    .line 96
    .line 97
    iget-object v2, v2, Lcom/google/android/gms/internal/measurement/K3;->a:Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/measurement/A;->a(Lcom/google/android/gms/internal/measurement/d2;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p1, v0}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 113
    .line 114
    const-string v1, "EES program loaded for appId, activities"

    .line 115
    .line 116
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/d2;->t()Lcom/google/android/gms/internal/measurement/b2;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Lcom/google/android/gms/internal/measurement/b2;->t()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v0, v1, p1, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/d2;->t()Lcom/google/android/gms/internal/measurement/b2;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p2}, Lcom/google/android/gms/internal/measurement/b2;->v()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_1

    .line 148
    .line 149
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Lcom/google/android/gms/internal/measurement/c2;

    .line 154
    .line 155
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 160
    .line 161
    const-string v2, "EES program activity"

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/c2;->t()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v1, v0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Lcom/google/android/gms/internal/measurement/Y; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_1
    return-void

    .line 172
    :catch_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    const-string p2, "Failed to load EES program. appId"

    .line 177
    .line 178
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 179
    .line 180
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    return-void
.end method

.method public final w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 13
    .line 14
    .line 15
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object/from16 v5, p4

    .line 19
    .line 20
    invoke-virtual {v1, v2, v5}, LRe/G0;->t(Ljava/lang/String;[B)Lcom/google/android/gms/internal/measurement/t1;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v6, v0

    .line 29
    check-cast v6, Lcom/google/android/gms/internal/measurement/t1$a;

    .line 30
    .line 31
    invoke-virtual {v1, v2, v6}, LRe/G0;->u(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1$a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 39
    .line 40
    invoke-virtual {v1, v2, v0}, LRe/G0;->v(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/t1;)V

    .line 41
    .line 42
    .line 43
    iget-object v7, v1, LRe/G0;->h:LF/a;

    .line 44
    .line 45
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 50
    .line 51
    invoke-virtual {v7, v2, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    iget-object v0, v1, LRe/G0;->x:LF/a;

    .line 55
    .line 56
    iget-object v8, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 57
    .line 58
    check-cast v8, Lcom/google/android/gms/internal/measurement/t1;

    .line 59
    .line 60
    invoke-virtual {v8}, Lcom/google/android/gms/internal/measurement/t1;->G()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    invoke-virtual {v0, v2, v8}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    iget-object v0, v1, LRe/G0;->y:LF/a;

    .line 68
    .line 69
    invoke-virtual {v0, v2, v3}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    iget-object v0, v1, LRe/G0;->H:LF/a;

    .line 73
    .line 74
    invoke-virtual {v0, v2, v4}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    iget-object v0, v1, LRe/G0;->d:LF/a;

    .line 78
    .line 79
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    check-cast v8, Lcom/google/android/gms/internal/measurement/t1;

    .line 84
    .line 85
    invoke-static {v8}, LRe/G0;->q(Lcom/google/android/gms/internal/measurement/t1;)LF/a;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {v0, v2, v8}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, LRe/T3;->i()LRe/o;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v8, Ljava/util/ArrayList;

    .line 97
    .line 98
    iget-object v9, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 99
    .line 100
    check-cast v9, Lcom/google/android/gms/internal/measurement/t1;

    .line 101
    .line 102
    invoke-virtual {v9}, Lcom/google/android/gms/internal/measurement/t1;->H()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 111
    .line 112
    .line 113
    const-string v9, "app_id=? and audience_id=?"

    .line 114
    .line 115
    const-string v10, "event_filters"

    .line 116
    .line 117
    const-string v11, "app_id=?"

    .line 118
    .line 119
    const-string v12, "property_filters"

    .line 120
    .line 121
    const/4 v14, 0x0

    .line 122
    :goto_0
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 123
    .line 124
    .line 125
    move-result v15

    .line 126
    const/16 v16, 0x1

    .line 127
    .line 128
    if-ge v14, v15, :cond_7

    .line 129
    .line 130
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v15

    .line 134
    check-cast v15, Lcom/google/android/gms/internal/measurement/i1;

    .line 135
    .line 136
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 137
    .line 138
    .line 139
    move-result-object v15

    .line 140
    check-cast v15, Lcom/google/android/gms/internal/measurement/i1$a;

    .line 141
    .line 142
    iget-object v13, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 143
    .line 144
    check-cast v13, Lcom/google/android/gms/internal/measurement/i1;

    .line 145
    .line 146
    invoke-virtual {v13}, Lcom/google/android/gms/internal/measurement/i1;->x()I

    .line 147
    .line 148
    .line 149
    move-result v13

    .line 150
    if-eqz v13, :cond_4

    .line 151
    .line 152
    const/4 v13, 0x0

    .line 153
    :goto_1
    iget-object v5, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 154
    .line 155
    check-cast v5, Lcom/google/android/gms/internal/measurement/i1;

    .line 156
    .line 157
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/i1;->x()I

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    if-ge v13, v5, :cond_4

    .line 162
    .line 163
    iget-object v5, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 164
    .line 165
    check-cast v5, Lcom/google/android/gms/internal/measurement/i1;

    .line 166
    .line 167
    invoke-virtual {v5, v13}, Lcom/google/android/gms/internal/measurement/i1;->u(I)Lcom/google/android/gms/internal/measurement/j1;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    check-cast v5, Lcom/google/android/gms/internal/measurement/j1$a;

    .line 176
    .line 177
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/t3$b;->clone()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v17

    .line 181
    check-cast v17, Lcom/google/android/gms/internal/measurement/t3$b;

    .line 182
    .line 183
    move-object/from16 v18, v7

    .line 184
    .line 185
    move-object/from16 v7, v17

    .line 186
    .line 187
    check-cast v7, Lcom/google/android/gms/internal/measurement/j1$a;

    .line 188
    .line 189
    iget-object v1, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 190
    .line 191
    check-cast v1, Lcom/google/android/gms/internal/measurement/j1;

    .line 192
    .line 193
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/j1;->B()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    sget-object v4, LRe/D1;->b:[Ljava/lang/String;

    .line 198
    .line 199
    sget-object v3, LRe/D1;->d:[Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {v1, v4, v3}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    if-eqz v1, :cond_0

    .line 206
    .line 207
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 208
    .line 209
    .line 210
    iget-object v3, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 211
    .line 212
    check-cast v3, Lcom/google/android/gms/internal/measurement/j1;

    .line 213
    .line 214
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/measurement/j1;->w(Lcom/google/android/gms/internal/measurement/j1;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    move/from16 v1, v16

    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_0
    const/4 v1, 0x0

    .line 221
    :goto_2
    const/4 v3, 0x0

    .line 222
    :goto_3
    iget-object v4, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 223
    .line 224
    check-cast v4, Lcom/google/android/gms/internal/measurement/j1;

    .line 225
    .line 226
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/j1;->t()I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    if-ge v3, v4, :cond_2

    .line 231
    .line 232
    iget-object v4, v5, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 233
    .line 234
    check-cast v4, Lcom/google/android/gms/internal/measurement/j1;

    .line 235
    .line 236
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/measurement/j1;->u(I)Lcom/google/android/gms/internal/measurement/k1;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    move/from16 v17, v1

    .line 241
    .line 242
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/k1;->y()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    move-object/from16 v19, v4

    .line 247
    .line 248
    sget-object v4, LRe/B1;->b:[Ljava/lang/String;

    .line 249
    .line 250
    move-object/from16 v20, v5

    .line 251
    .line 252
    sget-object v5, LRe/B1;->c:[Ljava/lang/String;

    .line 253
    .line 254
    invoke-static {v1, v4, v5}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    if-eqz v1, :cond_1

    .line 259
    .line 260
    invoke-virtual/range {v19 .. v19}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    check-cast v4, Lcom/google/android/gms/internal/measurement/k1$a;

    .line 265
    .line 266
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 267
    .line 268
    .line 269
    iget-object v5, v4, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 270
    .line 271
    check-cast v5, Lcom/google/android/gms/internal/measurement/k1;

    .line 272
    .line 273
    invoke-static {v5, v1}, Lcom/google/android/gms/internal/measurement/k1;->u(Lcom/google/android/gms/internal/measurement/k1;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    check-cast v1, Lcom/google/android/gms/internal/measurement/k1;

    .line 281
    .line 282
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 283
    .line 284
    .line 285
    iget-object v4, v7, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 286
    .line 287
    check-cast v4, Lcom/google/android/gms/internal/measurement/j1;

    .line 288
    .line 289
    invoke-static {v4, v3, v1}, Lcom/google/android/gms/internal/measurement/j1;->v(Lcom/google/android/gms/internal/measurement/j1;ILcom/google/android/gms/internal/measurement/k1;)V

    .line 290
    .line 291
    .line 292
    move/from16 v1, v16

    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_1
    move/from16 v1, v17

    .line 296
    .line 297
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 298
    .line 299
    move-object/from16 v5, v20

    .line 300
    .line 301
    goto :goto_3

    .line 302
    :cond_2
    move/from16 v17, v1

    .line 303
    .line 304
    if-eqz v17, :cond_3

    .line 305
    .line 306
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 307
    .line 308
    .line 309
    iget-object v1, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 310
    .line 311
    check-cast v1, Lcom/google/android/gms/internal/measurement/i1;

    .line 312
    .line 313
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    check-cast v3, Lcom/google/android/gms/internal/measurement/j1;

    .line 318
    .line 319
    invoke-static {v1, v13, v3}, Lcom/google/android/gms/internal/measurement/i1;->v(Lcom/google/android/gms/internal/measurement/i1;ILcom/google/android/gms/internal/measurement/j1;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    check-cast v1, Lcom/google/android/gms/internal/measurement/i1;

    .line 327
    .line 328
    invoke-virtual {v8, v14, v1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    :cond_3
    add-int/lit8 v13, v13, 0x1

    .line 332
    .line 333
    move-object/from16 v1, p0

    .line 334
    .line 335
    move-object/from16 v3, p2

    .line 336
    .line 337
    move-object/from16 v4, p3

    .line 338
    .line 339
    move-object/from16 v7, v18

    .line 340
    .line 341
    goto/16 :goto_1

    .line 342
    .line 343
    :cond_4
    move-object/from16 v18, v7

    .line 344
    .line 345
    iget-object v1, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 346
    .line 347
    check-cast v1, Lcom/google/android/gms/internal/measurement/i1;

    .line 348
    .line 349
    invoke-virtual {v1}, Lcom/google/android/gms/internal/measurement/i1;->z()I

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    if-eqz v1, :cond_6

    .line 354
    .line 355
    const/4 v1, 0x0

    .line 356
    :goto_5
    iget-object v3, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 357
    .line 358
    check-cast v3, Lcom/google/android/gms/internal/measurement/i1;

    .line 359
    .line 360
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/i1;->z()I

    .line 361
    .line 362
    .line 363
    move-result v3

    .line 364
    if-ge v1, v3, :cond_6

    .line 365
    .line 366
    iget-object v3, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 367
    .line 368
    check-cast v3, Lcom/google/android/gms/internal/measurement/i1;

    .line 369
    .line 370
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/measurement/i1;->y(I)Lcom/google/android/gms/internal/measurement/m1;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/m1;->y()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    sget-object v5, LRe/F1;->b:[Ljava/lang/String;

    .line 379
    .line 380
    sget-object v7, LRe/F1;->c:[Ljava/lang/String;

    .line 381
    .line 382
    invoke-static {v4, v5, v7}, LP0/o;->q(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    if-eqz v4, :cond_5

    .line 387
    .line 388
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3;->p()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    check-cast v3, Lcom/google/android/gms/internal/measurement/m1$a;

    .line 393
    .line 394
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 395
    .line 396
    .line 397
    iget-object v5, v3, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 398
    .line 399
    check-cast v5, Lcom/google/android/gms/internal/measurement/m1;

    .line 400
    .line 401
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/measurement/m1;->u(Lcom/google/android/gms/internal/measurement/m1;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 405
    .line 406
    .line 407
    iget-object v4, v15, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 408
    .line 409
    check-cast v4, Lcom/google/android/gms/internal/measurement/i1;

    .line 410
    .line 411
    invoke-virtual {v3}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 412
    .line 413
    .line 414
    move-result-object v3

    .line 415
    check-cast v3, Lcom/google/android/gms/internal/measurement/m1;

    .line 416
    .line 417
    invoke-static {v4, v1, v3}, Lcom/google/android/gms/internal/measurement/i1;->w(Lcom/google/android/gms/internal/measurement/i1;ILcom/google/android/gms/internal/measurement/m1;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v15}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    check-cast v3, Lcom/google/android/gms/internal/measurement/i1;

    .line 425
    .line 426
    invoke-virtual {v8, v14, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 430
    .line 431
    goto :goto_5

    .line 432
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 433
    .line 434
    move-object/from16 v1, p0

    .line 435
    .line 436
    move-object/from16 v3, p2

    .line 437
    .line 438
    move-object/from16 v4, p3

    .line 439
    .line 440
    move-object/from16 v5, p4

    .line 441
    .line 442
    move-object/from16 v7, v18

    .line 443
    .line 444
    goto/16 :goto_0

    .line 445
    .line 446
    :cond_7
    move-object/from16 v18, v7

    .line 447
    .line 448
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 452
    .line 453
    .line 454
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 462
    .line 463
    .line 464
    :try_start_0
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 468
    .line 469
    .line 470
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 474
    .line 475
    .line 476
    move-result-object v3

    .line 477
    filled-new-array {v2}, [Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v4

    .line 481
    invoke-virtual {v3, v12, v11, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 482
    .line 483
    .line 484
    filled-new-array {v2}, [Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    invoke-virtual {v3, v10, v11, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 489
    .line 490
    .line 491
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    :cond_8
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 496
    .line 497
    .line 498
    move-result v4

    .line 499
    if-eqz v4, :cond_12

    .line 500
    .line 501
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    check-cast v4, Lcom/google/android/gms/internal/measurement/i1;

    .line 506
    .line 507
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 511
    .line 512
    .line 513
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    invoke-static {v4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 517
    .line 518
    .line 519
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/i1;->D()Z

    .line 520
    .line 521
    .line 522
    move-result v5

    .line 523
    if-nez v5, :cond_9

    .line 524
    .line 525
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    iget-object v4, v4, LRe/m0;->j:LRe/o0;

    .line 530
    .line 531
    const-string v5, "Audience with no ID. appId"

    .line 532
    .line 533
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 534
    .line 535
    .line 536
    move-result-object v7

    .line 537
    invoke-virtual {v4, v7, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    goto :goto_6

    .line 541
    :catchall_0
    move-exception v0

    .line 542
    goto/16 :goto_d

    .line 543
    .line 544
    :cond_9
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/i1;->t()I

    .line 545
    .line 546
    .line 547
    move-result v5

    .line 548
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/i1;->B()Ljava/util/List;

    .line 549
    .line 550
    .line 551
    move-result-object v7

    .line 552
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 553
    .line 554
    .line 555
    move-result-object v7

    .line 556
    :cond_a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 557
    .line 558
    .line 559
    move-result v11

    .line 560
    if-eqz v11, :cond_b

    .line 561
    .line 562
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v11

    .line 566
    check-cast v11, Lcom/google/android/gms/internal/measurement/j1;

    .line 567
    .line 568
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/j1;->H()Z

    .line 569
    .line 570
    .line 571
    move-result v11

    .line 572
    if-nez v11, :cond_a

    .line 573
    .line 574
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 575
    .line 576
    .line 577
    move-result-object v4

    .line 578
    iget-object v4, v4, LRe/m0;->j:LRe/o0;

    .line 579
    .line 580
    const-string v7, "Event filter with no ID. Audience definition ignored. appId, audienceId"

    .line 581
    .line 582
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 583
    .line 584
    .line 585
    move-result-object v11

    .line 586
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    invoke-virtual {v4, v7, v11, v5}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 591
    .line 592
    .line 593
    goto :goto_6

    .line 594
    :cond_b
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/i1;->C()Ljava/util/List;

    .line 595
    .line 596
    .line 597
    move-result-object v7

    .line 598
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 599
    .line 600
    .line 601
    move-result-object v7

    .line 602
    :cond_c
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 603
    .line 604
    .line 605
    move-result v11

    .line 606
    if-eqz v11, :cond_d

    .line 607
    .line 608
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v11

    .line 612
    check-cast v11, Lcom/google/android/gms/internal/measurement/m1;

    .line 613
    .line 614
    invoke-virtual {v11}, Lcom/google/android/gms/internal/measurement/m1;->C()Z

    .line 615
    .line 616
    .line 617
    move-result v11

    .line 618
    if-nez v11, :cond_c

    .line 619
    .line 620
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 621
    .line 622
    .line 623
    move-result-object v4

    .line 624
    iget-object v4, v4, LRe/m0;->j:LRe/o0;

    .line 625
    .line 626
    const-string v7, "Property filter with no ID. Audience definition ignored. appId, audienceId"

    .line 627
    .line 628
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 629
    .line 630
    .line 631
    move-result-object v11

    .line 632
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 633
    .line 634
    .line 635
    move-result-object v5

    .line 636
    invoke-virtual {v4, v7, v11, v5}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 637
    .line 638
    .line 639
    goto/16 :goto_6

    .line 640
    .line 641
    :cond_d
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/i1;->B()Ljava/util/List;

    .line 642
    .line 643
    .line 644
    move-result-object v7

    .line 645
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 646
    .line 647
    .line 648
    move-result-object v7

    .line 649
    :cond_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 650
    .line 651
    .line 652
    move-result v11

    .line 653
    if-eqz v11, :cond_f

    .line 654
    .line 655
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v11

    .line 659
    check-cast v11, Lcom/google/android/gms/internal/measurement/j1;

    .line 660
    .line 661
    invoke-virtual {v0, v2, v5, v11}, LRe/o;->S(Ljava/lang/String;ILcom/google/android/gms/internal/measurement/j1;)Z

    .line 662
    .line 663
    .line 664
    move-result v11

    .line 665
    if-nez v11, :cond_e

    .line 666
    .line 667
    const/4 v7, 0x0

    .line 668
    goto :goto_7

    .line 669
    :cond_f
    move/from16 v7, v16

    .line 670
    .line 671
    :goto_7
    if-eqz v7, :cond_11

    .line 672
    .line 673
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/i1;->C()Ljava/util/List;

    .line 674
    .line 675
    .line 676
    move-result-object v4

    .line 677
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 678
    .line 679
    .line 680
    move-result-object v4

    .line 681
    :cond_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 682
    .line 683
    .line 684
    move-result v11

    .line 685
    if-eqz v11, :cond_11

    .line 686
    .line 687
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v11

    .line 691
    check-cast v11, Lcom/google/android/gms/internal/measurement/m1;

    .line 692
    .line 693
    invoke-virtual {v0, v2, v5, v11}, LRe/o;->T(Ljava/lang/String;ILcom/google/android/gms/internal/measurement/m1;)Z

    .line 694
    .line 695
    .line 696
    move-result v11

    .line 697
    if-nez v11, :cond_10

    .line 698
    .line 699
    const/4 v7, 0x0

    .line 700
    :cond_11
    if-nez v7, :cond_8

    .line 701
    .line 702
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 703
    .line 704
    .line 705
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 706
    .line 707
    .line 708
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v7

    .line 719
    filled-new-array {v2, v7}, [Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v7

    .line 723
    invoke-virtual {v4, v12, v9, v7}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 724
    .line 725
    .line 726
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v5

    .line 730
    filled-new-array {v2, v5}, [Ljava/lang/String;

    .line 731
    .line 732
    .line 733
    move-result-object v5

    .line 734
    invoke-virtual {v4, v10, v9, v5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 735
    .line 736
    .line 737
    goto/16 :goto_6

    .line 738
    .line 739
    :cond_12
    new-instance v3, Ljava/util/ArrayList;

    .line 740
    .line 741
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 742
    .line 743
    .line 744
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 745
    .line 746
    .line 747
    move-result-object v4

    .line 748
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 749
    .line 750
    .line 751
    move-result v5

    .line 752
    const/4 v7, 0x0

    .line 753
    if-eqz v5, :cond_14

    .line 754
    .line 755
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v5

    .line 759
    check-cast v5, Lcom/google/android/gms/internal/measurement/i1;

    .line 760
    .line 761
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/i1;->D()Z

    .line 762
    .line 763
    .line 764
    move-result v8

    .line 765
    if-eqz v8, :cond_13

    .line 766
    .line 767
    invoke-virtual {v5}, Lcom/google/android/gms/internal/measurement/i1;->t()I

    .line 768
    .line 769
    .line 770
    move-result v5

    .line 771
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 772
    .line 773
    .line 774
    move-result-object v7

    .line 775
    :cond_13
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 776
    .line 777
    .line 778
    goto :goto_8

    .line 779
    :cond_14
    invoke-virtual {v0, v2, v3}, LRe/o;->d0(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 783
    .line 784
    .line 785
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 786
    .line 787
    .line 788
    :try_start_1
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 789
    .line 790
    .line 791
    iget-object v0, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 792
    .line 793
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 794
    .line 795
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/t1;->v(Lcom/google/android/gms/internal/measurement/t1;)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 799
    .line 800
    .line 801
    move-result-object v0

    .line 802
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 803
    .line 804
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 805
    .line 806
    .line 807
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 808
    goto :goto_9

    .line 809
    :catch_0
    move-exception v0

    .line 810
    invoke-virtual/range {p0 .. p0}, LRe/u1;->j()LRe/m0;

    .line 811
    .line 812
    .line 813
    move-result-object v1

    .line 814
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 815
    .line 816
    .line 817
    move-result-object v3

    .line 818
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 819
    .line 820
    const-string v4, "Unable to serialize reduced-size config. Storing full config instead. appId"

    .line 821
    .line 822
    invoke-virtual {v1, v4, v3, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 823
    .line 824
    .line 825
    move-object/from16 v0, p4

    .line 826
    .line 827
    :goto_9
    invoke-virtual/range {p0 .. p0}, LRe/T3;->i()LRe/o;

    .line 828
    .line 829
    .line 830
    move-result-object v1

    .line 831
    invoke-static {v2}, Lne/m;->e(Ljava/lang/String;)V

    .line 832
    .line 833
    .line 834
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 835
    .line 836
    .line 837
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 838
    .line 839
    .line 840
    new-instance v3, Landroid/content/ContentValues;

    .line 841
    .line 842
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 843
    .line 844
    .line 845
    const-string v4, "remote_config"

    .line 846
    .line 847
    invoke-virtual {v3, v4, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 848
    .line 849
    .line 850
    const-string v0, "config_last_modified_time"

    .line 851
    .line 852
    move-object/from16 v4, p2

    .line 853
    .line 854
    invoke-virtual {v3, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 855
    .line 856
    .line 857
    const-string v0, "e_tag"

    .line 858
    .line 859
    move-object/from16 v4, p3

    .line 860
    .line 861
    invoke-virtual {v3, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    :try_start_2
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 865
    .line 866
    .line 867
    move-result-object v0

    .line 868
    const-string v4, "apps"

    .line 869
    .line 870
    const-string v5, "app_id = ?"

    .line 871
    .line 872
    filled-new-array {v2}, [Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v8

    .line 876
    invoke-virtual {v0, v4, v3, v5, v8}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 877
    .line 878
    .line 879
    move-result v0

    .line 880
    int-to-long v3, v0

    .line 881
    const-wide/16 v8, 0x0

    .line 882
    .line 883
    cmp-long v0, v3, v8

    .line 884
    .line 885
    if-nez v0, :cond_15

    .line 886
    .line 887
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 888
    .line 889
    .line 890
    move-result-object v0

    .line 891
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 892
    .line 893
    const-string v3, "Failed to update remote config (got 0). appId"

    .line 894
    .line 895
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 896
    .line 897
    .line 898
    move-result-object v4

    .line 899
    invoke-virtual {v0, v4, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 900
    .line 901
    .line 902
    goto :goto_a

    .line 903
    :catch_1
    move-exception v0

    .line 904
    goto :goto_b

    .line 905
    :cond_15
    :goto_a
    move-object/from16 v1, p0

    .line 906
    .line 907
    goto :goto_c

    .line 908
    :goto_b
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 909
    .line 910
    .line 911
    move-result-object v1

    .line 912
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 913
    .line 914
    .line 915
    move-result-object v3

    .line 916
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 917
    .line 918
    const-string v4, "Error storing remote config. appId"

    .line 919
    .line 920
    invoke-virtual {v1, v4, v3, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 921
    .line 922
    .line 923
    goto :goto_a

    .line 924
    :goto_c
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 925
    .line 926
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 927
    .line 928
    sget-object v1, LRe/I;->n1:LRe/S;

    .line 929
    .line 930
    invoke-virtual {v0, v7, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 931
    .line 932
    .line 933
    move-result v0

    .line 934
    if-eqz v0, :cond_16

    .line 935
    .line 936
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->k()V

    .line 937
    .line 938
    .line 939
    iget-object v0, v6, Lcom/google/android/gms/internal/measurement/t3$b;->b:Lcom/google/android/gms/internal/measurement/t3;

    .line 940
    .line 941
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 942
    .line 943
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/t1;->y(Lcom/google/android/gms/internal/measurement/t1;)V

    .line 944
    .line 945
    .line 946
    :cond_16
    invoke-virtual {v6}, Lcom/google/android/gms/internal/measurement/t3$b;->i()Lcom/google/android/gms/internal/measurement/t3;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 951
    .line 952
    move-object/from16 v1, v18

    .line 953
    .line 954
    invoke-virtual {v1, v2, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    return-void

    .line 958
    :goto_d
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 959
    .line 960
    .line 961
    throw v0
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LRe/G0;->j:LF/a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/util/Map;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/lang/Integer;

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public final y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/q1;
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, LRe/G0;->z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t1;->L()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/t1;->A()Lcom/google/android/gms/internal/measurement/q1;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public final z(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/t1;
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, LRe/G0;->G(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LRe/G0;->h:LF/a;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/google/android/gms/internal/measurement/t1;

    .line 20
    .line 21
    return-object p0
.end method
