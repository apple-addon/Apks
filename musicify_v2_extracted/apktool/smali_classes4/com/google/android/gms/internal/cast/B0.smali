.class public final synthetic Lcom/google/android/gms/internal/cast/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;
.implements Lqj/i;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 4

    const-string v0, "requestHolderFactory"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    invoke-static {v0, v0}, Lui/j;->n(II)Lui/f;

    move-result-object v0

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    invoke-virtual {v0}, Lui/d;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lui/e;

    .line 6
    iget-boolean v3, v3, Lui/e;->c:Z

    if-nez v3, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0, v2}, Ljava/util/ArrayDeque;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/google/android/gms/internal/cast/B0;->a:Ljava/lang/Object;

    return-void

    .line 8
    :cond_0
    check-cast v0, Lbi/D;

    invoke-virtual {v0}, Lbi/D;->a()I

    .line 9
    throw v1
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/B0;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ldj/b;)Lqj/h;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/B0;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LEi/O;

    .line 9
    .line 10
    iget-object v0, p1, Ldj/b;->a:Ldj/c;

    .line 11
    .line 12
    invoke-static {p0, v0}, LEi/N;->g(LEi/J;Ldj/c;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LEi/I;

    .line 31
    .line 32
    instance-of v1, v0, Lqj/o;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    check-cast v0, Lqj/o;

    .line 37
    .line 38
    invoke-virtual {v0}, Lqj/o;->M0()Lqj/G;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Lqj/G;->a(Ldj/b;)Lqj/h;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return-object p0
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    check-cast p1, Lcom/google/android/gms/internal/cast/U0;

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/cast/A0;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/B0;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/google/android/gms/internal/cast/C0;

    .line 10
    .line 11
    invoke-direct {v0, p0, p2}, Lcom/google/android/gms/internal/cast/A0;-><init>(Lcom/google/android/gms/internal/cast/C0;LVe/l;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/google/android/gms/internal/cast/P0;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/cast/c0;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 25
    .line 26
    .line 27
    const/4 p2, 0x2

    .line 28
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/cast/a;->j1(Landroid/os/Parcel;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
