.class public final Lcom/google/android/gms/internal/cast/J;
.super Lce/l;
.source "MusicApp"


# instance fields
.field public final d:Lce/c;

.field public final e:Lcom/google/android/gms/internal/cast/Z;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lce/c;Lcom/google/android/gms/internal/cast/Z;)V
    .locals 3

    .line 1
    iget-object v0, p2, Lce/c;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p2, Lce/c;->a:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v1}, Lbe/f;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p2, Lce/c;->b:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    new-instance v2, Lbe/m0;

    .line 31
    .line 32
    check-cast v0, Ljava/util/List;

    .line 33
    .line 34
    invoke-direct {v2, v1, v0}, Lbe/m0;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Lbe/m0;->a()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    :goto_0
    invoke-direct {p0, p1, v0}, Lce/l;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/J;->d:Lce/c;

    .line 45
    .line 46
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/J;->e:Lcom/google/android/gms/internal/cast/Z;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    const-string p1, "namespaces cannot be null"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string p1, "applicationId cannot be null"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lce/e;
    .locals 7

    .line 1
    new-instance v0, Lce/e;

    .line 2
    .line 3
    new-instance v6, Lee/r;

    .line 4
    .line 5
    iget-object v1, p0, Lce/l;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/google/android/gms/internal/cast/J;->d:Lce/c;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/google/android/gms/internal/cast/J;->e:Lcom/google/android/gms/internal/cast/Z;

    .line 10
    .line 11
    invoke-direct {v6, v1, v4, v5}, Lee/r;-><init>(Landroid/content/Context;Lce/c;Lcom/google/android/gms/internal/cast/Z;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lce/l;->a:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v2, p0, Lce/l;->b:Ljava/lang/String;

    .line 17
    .line 18
    move-object v3, p1

    .line 19
    invoke-direct/range {v0 .. v6}, Lce/e;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lce/c;Lcom/google/android/gms/internal/cast/Z;Lee/r;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/J;->d:Lce/c;

    .line 2
    .line 3
    iget-boolean p0, p0, Lce/c;->e:Z

    .line 4
    .line 5
    return p0
.end method
