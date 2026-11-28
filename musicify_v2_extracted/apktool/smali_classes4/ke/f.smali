.class public abstract Lke/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lke/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<O::",
        "Lke/a$d;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:LEe/g;

.field public final d:Lke/a;

.field public final e:Lke/a$d;

.field public final f:Lle/a;

.field public final g:Landroid/os/Looper;

.field public final h:I

.field public final i:Lle/D;

.field public final j:LEi/k0;

.field public final k:Lle/e;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Null context is not permitted."

    invoke-static {p1, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Api must not be null."

    .line 2
    invoke-static {p3, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead."

    .line 3
    invoke-static {p5, v0}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "The provided context did not have an application context."

    .line 5
    invoke-static {v0, v1}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lke/f;->a:Landroid/content/Context;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getAttributionTag()Ljava/lang/String;

    move-result-object v2

    .line 7
    iput-object v2, p0, Lke/f;->b:Ljava/lang/String;

    const/16 v3, 0x1f

    if-lt v1, v3, :cond_0

    .line 8
    new-instance v1, LEe/g;

    invoke-static {p1}, LJ3/n0;->a(Landroid/content/Context;)Landroid/content/AttributionSource;

    move-result-object p1

    invoke-direct {v1, p1}, LEe/g;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-object v1, p0, Lke/f;->c:LEe/g;

    iput-object p3, p0, Lke/f;->d:Lke/a;

    iput-object p4, p0, Lke/f;->e:Lke/a$d;

    .line 9
    iget-object p1, p5, Lke/f$a;->b:Landroid/os/Looper;

    iput-object p1, p0, Lke/f;->g:Landroid/os/Looper;

    .line 10
    new-instance p1, Lle/a;

    invoke-direct {p1, p3, p4, v2}, Lle/a;-><init>(Lke/a;Lke/a$d;Ljava/lang/String;)V

    .line 11
    iput-object p1, p0, Lke/f;->f:Lle/a;

    .line 12
    new-instance p3, Lle/D;

    invoke-direct {p3, p0}, Lle/D;-><init>(Lke/f;)V

    iput-object p3, p0, Lke/f;->i:Lle/D;

    .line 13
    invoke-static {v0}, Lle/e;->d(Landroid/content/Context;)Lle/e;

    move-result-object p3

    iput-object p3, p0, Lke/f;->k:Lle/e;

    .line 14
    iget-object p4, p3, Lle/e;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p4

    .line 16
    iput p4, p0, Lke/f;->h:I

    .line 17
    iget-object p4, p5, Lke/f$a;->a:LEi/k0;

    iput-object p4, p0, Lke/f;->j:LEi/k0;

    if-eqz p2, :cond_a

    instance-of p4, p2, Lcom/google/android/gms/common/api/GoogleApiActivity;

    if-nez p4, :cond_a

    .line 18
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p5

    if-ne p4, p5, :cond_a

    .line 19
    instance-of p4, p2, Landroidx/fragment/app/t;

    if-eqz p4, :cond_4

    .line 20
    check-cast p2, Landroidx/fragment/app/t;

    .line 21
    sget-object p4, Lle/i0;->b:Ljava/util/WeakHashMap;

    .line 22
    const-string p4, "SLifecycleFragmentImpl"

    invoke-virtual {p2}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    move-result-object p5

    sget-object v0, Lle/i0;->b:Ljava/util/WeakHashMap;

    .line 23
    invoke-virtual {v0, p2}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    if-eqz v1, :cond_1

    .line 24
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lle/i0;

    if-eqz v1, :cond_1

    goto/16 :goto_4

    .line 25
    :cond_1
    :try_start_0
    invoke-virtual {p5, p4}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v1

    check-cast v1, Lle/i0;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_2

    .line 26
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isRemoving()Z

    move-result v2

    if-eqz v2, :cond_3

    :cond_2
    new-instance v1, Lle/i0;

    .line 27
    invoke-direct {v1}, Lle/i0;-><init>()V

    .line 28
    new-instance v2, Landroidx/fragment/app/a;

    invoke-direct {v2, p5}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    const/4 p5, 0x0

    const/4 v3, 0x1

    .line 29
    invoke-virtual {v2, p5, v1, p4, v3}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 30
    invoke-virtual {v2, v3}, Landroidx/fragment/app/a;->h(Z)I

    .line 31
    :cond_3
    new-instance p4, Ljava/lang/ref/WeakReference;

    .line 32
    invoke-direct {p4, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, p2, p4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :catch_0
    move-exception p0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl"

    .line 33
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 34
    :cond_4
    const-string p4, "LifecycleFragmentImpl"

    sget-object p5, Lle/g0;->b:Ljava/util/WeakHashMap;

    invoke-virtual {p5, p2}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_5

    .line 35
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lle/g0;

    if-nez v1, :cond_8

    .line 36
    :cond_5
    :try_start_1
    invoke-virtual {p2}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    invoke-virtual {v0, p4}, Landroid/app/FragmentManager;->findFragmentByTag(Ljava/lang/String;)Landroid/app/Fragment;

    move-result-object v0

    check-cast v0, Lle/g0;
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v0, :cond_7

    .line 37
    invoke-virtual {v0}, Landroid/app/Fragment;->isRemoving()Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_2

    :cond_6
    :goto_1
    move-object v1, v0

    goto :goto_3

    :cond_7
    :goto_2
    new-instance v0, Lle/g0;

    .line 38
    invoke-direct {v0}, Lle/g0;-><init>()V

    .line 39
    invoke-virtual {p2}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    move-result-object v1

    invoke-virtual {v1, v0, p4}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    move-result-object p4

    invoke-virtual {p4}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    goto :goto_1

    :goto_3
    new-instance p4, Ljava/lang/ref/WeakReference;

    .line 40
    invoke-direct {p4, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p5, p2, p4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    :cond_8
    :goto_4
    invoke-interface {v1}, Lle/g;->D()Lle/f;

    move-result-object p2

    check-cast p2, Lle/s;

    if-nez p2, :cond_9

    new-instance p2, Lle/s;

    .line 42
    sget-object p4, Lje/e;->d:Lje/e;

    .line 43
    invoke-direct {p2, v1, p3, p4}, Lle/s;-><init>(Lle/g;Lle/e;Lje/e;)V

    .line 44
    :cond_9
    iget-object p4, p2, Lle/s;->f:LF/b;

    .line 45
    invoke-virtual {p4, p1}, LF/b;->add(Ljava/lang/Object;)Z

    .line 46
    invoke-virtual {p3, p2}, Lle/e;->e(Lle/s;)V

    goto :goto_5

    :catch_1
    move-exception p0

    .line 47
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl"

    .line 48
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    .line 49
    :cond_a
    :goto_5
    iget-object p1, p3, Lle/e;->H:LGe/f;

    const/4 p2, 0x7

    .line 50
    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    return-void
.end method


# virtual methods
.method public final a()Lne/d$a;
    .locals 7

    .line 1
    new-instance v0, Lne/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lke/f;->e:Lke/a$d;

    .line 7
    .line 8
    instance-of v2, v1, Lke/a$d$b;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    move-object v4, v1

    .line 14
    check-cast v4, Lke/a$d$b;

    .line 15
    .line 16
    invoke-interface {v4}, Lke/a$d$b;->u()Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    iget-object v4, v4, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->c:Ljava/lang/String;

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v5, Landroid/accounts/Account;

    .line 28
    .line 29
    const-string v6, "com.google"

    .line 30
    .line 31
    invoke-direct {v5, v4, v6}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    instance-of v4, v1, Lke/a$d$a;

    .line 36
    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    move-object v4, v1

    .line 40
    check-cast v4, Lke/a$d$a;

    .line 41
    .line 42
    invoke-interface {v4}, Lke/a$d$a;->S()Landroid/accounts/Account;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_0
    move-object v5, v3

    .line 48
    :goto_1
    iput-object v5, v0, Lne/d$a;->a:Landroid/accounts/Account;

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    check-cast v1, Lke/a$d$b;

    .line 53
    .line 54
    invoke-interface {v1}, Lke/a$d$b;->u()Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-nez v1, :cond_3

    .line 59
    .line 60
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    invoke-virtual {v1}, Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;->a0()Ljava/util/HashSet;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 69
    .line 70
    :goto_2
    iget-object v2, v0, Lne/d$a;->b:LF/b;

    .line 71
    .line 72
    if-nez v2, :cond_5

    .line 73
    .line 74
    new-instance v2, LF/b;

    .line 75
    .line 76
    invoke-direct {v2, v3}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iput-object v2, v0, Lne/d$a;->b:LF/b;

    .line 80
    .line 81
    :cond_5
    iget-object v2, v0, Lne/d$a;->b:LF/b;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, LF/b;->addAll(Ljava/util/Collection;)Z

    .line 84
    .line 85
    .line 86
    iget-object p0, p0, Lke/f;->a:Landroid/content/Context;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v1, v0, Lne/d$a;->d:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    iput-object p0, v0, Lne/d$a;->c:Ljava/lang/String;

    .line 103
    .line 104
    return-object v0
.end method

.method public final b(Lle/m;)LVe/F;
    .locals 5

    .line 1
    iget-object v0, p1, Lle/m;->a:Lle/K;

    .line 2
    .line 3
    iget-object v0, v0, Lle/l;->a:Lle/h;

    .line 4
    .line 5
    iget-object v0, v0, Lle/h;->c:Lle/h$a;

    .line 6
    .line 7
    const-string v1, "Listener has already been released."

    .line 8
    .line 9
    invoke-static {v0, v1}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lle/m;->b:Lle/L;

    .line 13
    .line 14
    iget-object v2, v0, Lle/q;->a:Lle/h$a;

    .line 15
    .line 16
    invoke-static {v2, v1}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lle/m;->a:Lle/K;

    .line 20
    .line 21
    iget-object v1, p0, Lke/f;->k:Lle/e;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    new-instance v2, LVe/l;

    .line 27
    .line 28
    invoke-direct {v2}, LVe/l;-><init>()V

    .line 29
    .line 30
    .line 31
    iget v3, p1, Lle/l;->c:I

    .line 32
    .line 33
    invoke-virtual {v1, v2, v3, p0}, Lle/e;->b(LVe/l;ILke/f;)V

    .line 34
    .line 35
    .line 36
    new-instance v3, Lle/V;

    .line 37
    .line 38
    new-instance v4, Lle/J;

    .line 39
    .line 40
    invoke-direct {v4, p1, v0}, Lle/J;-><init>(Lle/K;Lle/L;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v3, v4, v2}, Lle/V;-><init>(Lle/J;LVe/l;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, v1, Lle/e;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 47
    .line 48
    new-instance v0, Lle/I;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-direct {v0, v3, p1, p0}, Lle/I;-><init>(Lle/Y;ILke/f;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v1, Lle/e;->H:LGe/f;

    .line 58
    .line 59
    const/16 p1, 0x8

    .line 60
    .line 61
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 66
    .line 67
    .line 68
    iget-object p0, v2, LVe/l;->a:LVe/F;

    .line 69
    .line 70
    return-object p0
.end method

.method public final c(Lle/h$a;I)LVe/F;
    .locals 3

    .line 1
    iget-object v0, p0, Lke/f;->k:Lle/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LVe/l;

    .line 7
    .line 8
    invoke-direct {v1}, LVe/l;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1, p2, p0}, Lle/e;->b(LVe/l;ILke/f;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lle/X;

    .line 15
    .line 16
    invoke-direct {p2, p1, v1}, Lle/X;-><init>(Lle/h$a;LVe/l;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, v0, Lle/e;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    new-instance v2, Lle/I;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-direct {v2, p2, p1, p0}, Lle/I;-><init>(Lle/Y;ILke/f;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, v0, Lle/e;->H:LGe/f;

    .line 31
    .line 32
    const/16 p1, 0xd

    .line 33
    .line 34
    invoke-virtual {p0, p1, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 39
    .line 40
    .line 41
    iget-object p0, v1, LVe/l;->a:LVe/F;

    .line 42
    .line 43
    return-object p0
.end method

.method public final d(ILle/P;)LVe/F;
    .locals 4

    .line 1
    new-instance v0, LVe/l;

    .line 2
    .line 3
    invoke-direct {v0}, LVe/l;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lke/f;->k:Lle/e;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget v2, p2, Lle/p;->c:I

    .line 12
    .line 13
    invoke-virtual {v1, v0, v2, p0}, Lle/e;->b(LVe/l;ILke/f;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lle/W;

    .line 17
    .line 18
    iget-object v3, p0, Lke/f;->j:LEi/k0;

    .line 19
    .line 20
    invoke-direct {v2, p1, p2, v0, v3}, Lle/W;-><init>(ILle/P;LVe/l;LEi/k0;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, v1, Lle/e;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    new-instance p2, Lle/I;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-direct {p2, v2, p1, p0}, Lle/I;-><init>(Lle/Y;ILke/f;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, v1, Lle/e;->H:LGe/f;

    .line 35
    .line 36
    const/4 p1, 0x4

    .line 37
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 42
    .line 43
    .line 44
    iget-object p0, v0, LVe/l;->a:LVe/F;

    .line 45
    .line 46
    return-object p0
.end method
