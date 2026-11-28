.class public abstract Lne/g;
.super Lne/b;
.source "MusicApp"

# interfaces
.implements Lke/a$f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroid/os/IInterface;",
        ">",
        "Lne/b<",
        "TT;>;",
        "Lke/a$f;"
    }
.end annotation


# instance fields
.field public final c0:Lne/d;

.field public final d0:Ljava/util/Set;

.field public final e0:Landroid/accounts/Account;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;ILne/d;Lle/d;Lle/k;)V
    .locals 9

    .line 1
    invoke-static {p1}, Lne/h;->a(Landroid/content/Context;)Lne/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    sget-object v4, Lje/e;->d:Lje/e;

    .line 6
    .line 7
    invoke-static {p5}, Lne/m;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p6}, Lne/m;->h(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    new-instance v6, Lne/y;

    .line 14
    .line 15
    invoke-direct {v6, p5}, Lne/y;-><init>(Lle/d;)V

    .line 16
    .line 17
    .line 18
    new-instance v7, Lne/z;

    .line 19
    .line 20
    invoke-direct {v7, p6}, Lne/z;-><init>(Lle/k;)V

    .line 21
    .line 22
    .line 23
    iget-object v8, p4, Lne/d;->f:Ljava/lang/String;

    .line 24
    .line 25
    move-object v0, p0

    .line 26
    move-object v1, p1

    .line 27
    move-object v2, p2

    .line 28
    move v5, p3

    .line 29
    invoke-direct/range {v0 .. v8}, Lne/b;-><init>(Landroid/content/Context;Landroid/os/Looper;Lne/f0;Lje/f;ILne/b$a;Lne/b$b;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iput-object p4, v0, Lne/g;->c0:Lne/d;

    .line 33
    .line 34
    iget-object p0, p4, Lne/d;->a:Landroid/accounts/Account;

    .line 35
    .line 36
    iput-object p0, v0, Lne/g;->e0:Landroid/accounts/Account;

    .line 37
    .line 38
    iget-object p0, p4, Lne/d;->c:Ljava/util/Set;

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    check-cast p2, Lcom/google/android/gms/common/api/Scope;

    .line 55
    .line 56
    invoke-interface {p0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "Expanding scopes is not permitted, use implied scopes instead"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_1
    iput-object p0, v0, Lne/g;->d0:Ljava/util/Set;

    .line 72
    .line 73
    return-void
.end method


# virtual methods
.method public final i()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/google/android/gms/common/api/Scope;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lne/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lne/g;->d0:Ljava/util/Set;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object p0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 11
    .line 12
    return-object p0
.end method

.method public final t()Landroid/accounts/Account;
    .locals 0

    .line 1
    iget-object p0, p0, Lne/g;->e0:Landroid/accounts/Account;

    .line 2
    .line 3
    return-object p0
.end method

.method public final v()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final y()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/google/android/gms/common/api/Scope;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lne/g;->d0:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method
