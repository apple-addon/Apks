.class public final Ljk/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Cloneable;
.implements Ljk/e$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljk/y$a;
    }
.end annotation


# static fields
.field public static final f0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/z;",
            ">;"
        }
    .end annotation
.end field

.field public static final g0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/k;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final H:Ljava/net/ProxySelector;

.field public final L:Ljk/b;

.field public final M:Ljavax/net/SocketFactory;

.field public final Q:Ljavax/net/ssl/SSLSocketFactory;

.field public final T:Ljavax/net/ssl/X509TrustManager;

.field public final U:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/k;",
            ">;"
        }
    .end annotation
.end field

.field public final V:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/z;",
            ">;"
        }
    .end annotation
.end field

.field public final W:Ljavax/net/ssl/HostnameVerifier;

.field public final X:Ljk/g;

.field public final Y:Lvk/c;

.field public final Z:I

.field public final a:Ljk/n;

.field public final a0:I

.field public final b:LI/k1;

.field public final b0:I

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/v;",
            ">;"
        }
    .end annotation
.end field

.field public final c0:I

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljk/v;",
            ">;"
        }
    .end annotation
.end field

.field public final d0:J

.field public final e:LJ4/R2;

.field public final e0:LV0/m0;

.field public final f:Z

.field public final g:Ljk/b;

.field public final h:Z

.field public final j:Z

.field public final k:Ljk/m;

.field public final l:Ljk/c;

.field public final x:Ljk/o;

.field public final y:Ljava/net/Proxy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ljk/z;->HTTP_2:Ljk/z;

    .line 2
    .line 3
    sget-object v1, Ljk/z;->HTTP_1_1:Ljk/z;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljk/z;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkk/b;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Ljk/y;->f0:Ljava/util/List;

    .line 14
    .line 15
    sget-object v0, Ljk/k;->e:Ljk/k;

    .line 16
    .line 17
    sget-object v1, Ljk/k;->f:Ljk/k;

    .line 18
    .line 19
    filled-new-array {v0, v1}, [Ljk/k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lkk/b;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Ljk/y;->g0:Ljava/util/List;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 107
    new-instance v0, Ljk/y$a;

    invoke-direct {v0}, Ljk/y$a;-><init>()V

    invoke-direct {p0, v0}, Ljk/y;-><init>(Ljk/y$a;)V

    return-void
.end method

.method public constructor <init>(Ljk/y$a;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object v0, p1, Ljk/y$a;->a:Ljk/n;

    .line 3
    iput-object v0, p0, Ljk/y;->a:Ljk/n;

    .line 4
    iget-object v0, p1, Ljk/y$a;->b:LI/k1;

    .line 5
    iput-object v0, p0, Ljk/y;->b:LI/k1;

    .line 6
    iget-object v0, p1, Ljk/y$a;->c:Ljava/util/ArrayList;

    .line 7
    invoke-static {v0}, Lkk/b;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Ljk/y;->c:Ljava/util/List;

    .line 8
    iget-object v0, p1, Ljk/y$a;->d:Ljava/util/ArrayList;

    .line 9
    invoke-static {v0}, Lkk/b;->x(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Ljk/y;->d:Ljava/util/List;

    .line 10
    iget-object v0, p1, Ljk/y$a;->e:LJ4/R2;

    .line 11
    iput-object v0, p0, Ljk/y;->e:LJ4/R2;

    .line 12
    iget-boolean v0, p1, Ljk/y$a;->f:Z

    .line 13
    iput-boolean v0, p0, Ljk/y;->f:Z

    .line 14
    iget-object v0, p1, Ljk/y$a;->g:Ljk/b;

    .line 15
    iput-object v0, p0, Ljk/y;->g:Ljk/b;

    .line 16
    iget-boolean v0, p1, Ljk/y$a;->h:Z

    .line 17
    iput-boolean v0, p0, Ljk/y;->h:Z

    .line 18
    iget-boolean v0, p1, Ljk/y$a;->i:Z

    .line 19
    iput-boolean v0, p0, Ljk/y;->j:Z

    .line 20
    iget-object v0, p1, Ljk/y$a;->j:Ljk/m;

    .line 21
    iput-object v0, p0, Ljk/y;->k:Ljk/m;

    .line 22
    iget-object v0, p1, Ljk/y$a;->k:Ljk/c;

    .line 23
    iput-object v0, p0, Ljk/y;->l:Ljk/c;

    .line 24
    iget-object v0, p1, Ljk/y$a;->l:Ljk/o;

    .line 25
    iput-object v0, p0, Ljk/y;->x:Ljk/o;

    .line 26
    iget-object v0, p1, Ljk/y$a;->m:Ljava/net/Proxy;

    .line 27
    iput-object v0, p0, Ljk/y;->y:Ljava/net/Proxy;

    if-eqz v0, :cond_0

    .line 28
    sget-object v0, Luk/a;->a:Luk/a;

    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p1, Ljk/y$a;->n:Ljava/net/ProxySelector;

    if-nez v0, :cond_1

    .line 30
    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    :cond_1
    if-nez v0, :cond_2

    sget-object v0, Luk/a;->a:Luk/a;

    .line 31
    :cond_2
    :goto_0
    iput-object v0, p0, Ljk/y;->H:Ljava/net/ProxySelector;

    .line 32
    iget-object v0, p1, Ljk/y$a;->o:Ljk/b;

    .line 33
    iput-object v0, p0, Ljk/y;->L:Ljk/b;

    .line 34
    iget-object v0, p1, Ljk/y$a;->p:Ljavax/net/SocketFactory;

    .line 35
    iput-object v0, p0, Ljk/y;->M:Ljavax/net/SocketFactory;

    .line 36
    iget-object v0, p1, Ljk/y$a;->s:Ljava/util/List;

    .line 37
    iput-object v0, p0, Ljk/y;->U:Ljava/util/List;

    .line 38
    iget-object v1, p1, Ljk/y$a;->t:Ljava/util/List;

    .line 39
    iput-object v1, p0, Ljk/y;->V:Ljava/util/List;

    .line 40
    iget-object v1, p1, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 41
    iput-object v1, p0, Ljk/y;->W:Ljavax/net/ssl/HostnameVerifier;

    .line 42
    iget v1, p1, Ljk/y$a;->x:I

    .line 43
    iput v1, p0, Ljk/y;->Z:I

    .line 44
    iget v1, p1, Ljk/y$a;->y:I

    .line 45
    iput v1, p0, Ljk/y;->a0:I

    .line 46
    iget v1, p1, Ljk/y$a;->z:I

    .line 47
    iput v1, p0, Ljk/y;->b0:I

    .line 48
    iget v1, p1, Ljk/y$a;->A:I

    .line 49
    iput v1, p0, Ljk/y;->c0:I

    .line 50
    iget-wide v1, p1, Ljk/y$a;->B:J

    .line 51
    iput-wide v1, p0, Ljk/y;->d0:J

    .line 52
    iget-object v1, p1, Ljk/y$a;->C:LV0/m0;

    if-nez v1, :cond_3

    .line 53
    new-instance v1, LV0/m0;

    .line 54
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 55
    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v2, v1, LV0/m0;->a:Ljava/lang/Object;

    .line 56
    :cond_3
    iput-object v1, p0, Ljk/y;->e0:LV0/m0;

    .line 57
    check-cast v0, Ljava/lang/Iterable;

    .line 58
    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto/16 :goto_3

    .line 59
    :cond_4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljk/k;

    .line 60
    iget-boolean v1, v1, Ljk/k;->a:Z

    if-eqz v1, :cond_5

    .line 61
    iget-object v0, p1, Ljk/y$a;->q:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_7

    .line 62
    iput-object v0, p0, Ljk/y;->Q:Ljavax/net/ssl/SSLSocketFactory;

    .line 63
    iget-object v0, p1, Ljk/y$a;->w:Lvk/c;

    .line 64
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    iput-object v0, p0, Ljk/y;->Y:Lvk/c;

    .line 65
    iget-object v1, p1, Ljk/y$a;->r:Ljavax/net/ssl/X509TrustManager;

    .line 66
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    iput-object v1, p0, Ljk/y;->T:Ljavax/net/ssl/X509TrustManager;

    .line 67
    iget-object p1, p1, Ljk/y$a;->v:Ljk/g;

    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    iget-object v1, p1, Ljk/g;->b:Lvk/c;

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_1

    .line 70
    :cond_6
    new-instance v1, Ljk/g;

    iget-object p1, p1, Ljk/g;->a:Ljava/util/Set;

    invoke-direct {v1, p1, v0}, Ljk/g;-><init>(Ljava/util/Set;Lvk/c;)V

    move-object p1, v1

    .line 71
    :goto_1
    iput-object p1, p0, Ljk/y;->X:Ljk/g;

    goto :goto_4

    .line 72
    :cond_7
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 73
    sget-object v0, Lsk/h;->a:Lsk/h;

    .line 74
    invoke-virtual {v0}, Lsk/h;->j()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    iput-object v0, p0, Ljk/y;->T:Ljavax/net/ssl/X509TrustManager;

    .line 75
    sget-object v1, Lsk/h;->a:Lsk/h;

    .line 76
    invoke-virtual {v1, v0}, Lsk/h;->i(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v1

    iput-object v1, p0, Ljk/y;->Q:Ljavax/net/ssl/SSLSocketFactory;

    .line 77
    sget-object v1, Lsk/h;->a:Lsk/h;

    .line 78
    invoke-virtual {v1, v0}, Lsk/h;->b(Ljavax/net/ssl/X509TrustManager;)Lvk/c;

    move-result-object v0

    .line 79
    iput-object v0, p0, Ljk/y;->Y:Lvk/c;

    .line 80
    iget-object p1, p1, Ljk/y$a;->v:Ljk/g;

    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    iget-object v1, p1, Ljk/g;->b:Lvk/c;

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_2

    .line 83
    :cond_8
    new-instance v1, Ljk/g;

    iget-object p1, p1, Ljk/g;->a:Ljava/util/Set;

    invoke-direct {v1, p1, v0}, Ljk/g;-><init>(Ljava/util/Set;Lvk/c;)V

    move-object p1, v1

    .line 84
    :goto_2
    iput-object p1, p0, Ljk/y;->X:Ljk/g;

    goto :goto_4

    .line 85
    :cond_9
    :goto_3
    iput-object v2, p0, Ljk/y;->Q:Ljavax/net/ssl/SSLSocketFactory;

    .line 86
    iput-object v2, p0, Ljk/y;->Y:Lvk/c;

    .line 87
    iput-object v2, p0, Ljk/y;->T:Ljavax/net/ssl/X509TrustManager;

    .line 88
    sget-object p1, Ljk/g;->c:Ljk/g;

    iput-object p1, p0, Ljk/y;->X:Ljk/g;

    .line 89
    :goto_4
    iget-object p1, p0, Ljk/y;->c:Ljava/util/List;

    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    .line 90
    iget-object p1, p0, Ljk/y;->d:Ljava/util/List;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    .line 91
    iget-object p1, p0, Ljk/y;->U:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    .line 92
    instance-of v0, p1, Ljava/util/Collection;

    iget-object v1, p0, Ljk/y;->T:Ljavax/net/ssl/X509TrustManager;

    iget-object v2, p0, Ljk/y;->Y:Lvk/c;

    iget-object v3, p0, Ljk/y;->Q:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_a

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_5

    .line 93
    :cond_a
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljk/k;

    .line 94
    iget-boolean v0, v0, Ljk/k;->a:Z

    if-eqz v0, :cond_b

    if-eqz v3, :cond_e

    if-eqz v2, :cond_d

    if-eqz v1, :cond_c

    goto :goto_6

    .line 95
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "x509TrustManager == null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 96
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "certificateChainCleaner == null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 97
    :cond_e
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "sslSocketFactory == null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 98
    :cond_f
    :goto_5
    const-string p1, "Check failed."

    if-nez v3, :cond_13

    if-nez v2, :cond_12

    if-nez v1, :cond_11

    .line 99
    iget-object p0, p0, Ljk/y;->X:Ljk/g;

    sget-object v0, Ljk/g;->c:Ljk/g;

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_10

    :goto_6
    return-void

    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 100
    :cond_11
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 101
    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 102
    :cond_13
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 103
    :cond_14
    new-instance p0, Ljava/lang/StringBuilder;

    const-string v0, "Null network interceptor: "

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 104
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 105
    :cond_15
    new-instance p0, Ljava/lang/StringBuilder;

    const-string v0, "Null interceptor: "

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 106
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(Ljk/A;)Lnk/e;
    .locals 1

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lnk/e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lnk/e;-><init>(Ljk/y;Ljk/A;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final b()Ljk/y$a;
    .locals 3

    .line 1
    new-instance v0, Ljk/y$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljk/y$a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ljk/y;->a:Ljk/n;

    .line 7
    .line 8
    iput-object v1, v0, Ljk/y$a;->a:Ljk/n;

    .line 9
    .line 10
    iget-object v1, p0, Ljk/y;->b:LI/k1;

    .line 11
    .line 12
    iput-object v1, v0, Ljk/y$a;->b:LI/k1;

    .line 13
    .line 14
    iget-object v1, v0, Ljk/y$a;->c:Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object v2, p0, Ljk/y;->c:Ljava/util/List;

    .line 17
    .line 18
    check-cast v2, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-static {v2, v1}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Ljk/y$a;->d:Ljava/util/ArrayList;

    .line 24
    .line 25
    iget-object v2, p0, Ljk/y;->d:Ljava/util/List;

    .line 26
    .line 27
    check-cast v2, Ljava/lang/Iterable;

    .line 28
    .line 29
    invoke-static {v2, v1}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Ljk/y;->e:LJ4/R2;

    .line 33
    .line 34
    iput-object v1, v0, Ljk/y$a;->e:LJ4/R2;

    .line 35
    .line 36
    iget-boolean v1, p0, Ljk/y;->f:Z

    .line 37
    .line 38
    iput-boolean v1, v0, Ljk/y$a;->f:Z

    .line 39
    .line 40
    iget-object v1, p0, Ljk/y;->g:Ljk/b;

    .line 41
    .line 42
    iput-object v1, v0, Ljk/y$a;->g:Ljk/b;

    .line 43
    .line 44
    iget-boolean v1, p0, Ljk/y;->h:Z

    .line 45
    .line 46
    iput-boolean v1, v0, Ljk/y$a;->h:Z

    .line 47
    .line 48
    iget-boolean v1, p0, Ljk/y;->j:Z

    .line 49
    .line 50
    iput-boolean v1, v0, Ljk/y$a;->i:Z

    .line 51
    .line 52
    iget-object v1, p0, Ljk/y;->k:Ljk/m;

    .line 53
    .line 54
    iput-object v1, v0, Ljk/y$a;->j:Ljk/m;

    .line 55
    .line 56
    iget-object v1, p0, Ljk/y;->l:Ljk/c;

    .line 57
    .line 58
    iput-object v1, v0, Ljk/y$a;->k:Ljk/c;

    .line 59
    .line 60
    iget-object v1, p0, Ljk/y;->x:Ljk/o;

    .line 61
    .line 62
    iput-object v1, v0, Ljk/y$a;->l:Ljk/o;

    .line 63
    .line 64
    iget-object v1, p0, Ljk/y;->y:Ljava/net/Proxy;

    .line 65
    .line 66
    iput-object v1, v0, Ljk/y$a;->m:Ljava/net/Proxy;

    .line 67
    .line 68
    iget-object v1, p0, Ljk/y;->H:Ljava/net/ProxySelector;

    .line 69
    .line 70
    iput-object v1, v0, Ljk/y$a;->n:Ljava/net/ProxySelector;

    .line 71
    .line 72
    iget-object v1, p0, Ljk/y;->L:Ljk/b;

    .line 73
    .line 74
    iput-object v1, v0, Ljk/y$a;->o:Ljk/b;

    .line 75
    .line 76
    iget-object v1, p0, Ljk/y;->M:Ljavax/net/SocketFactory;

    .line 77
    .line 78
    iput-object v1, v0, Ljk/y$a;->p:Ljavax/net/SocketFactory;

    .line 79
    .line 80
    iget-object v1, p0, Ljk/y;->Q:Ljavax/net/ssl/SSLSocketFactory;

    .line 81
    .line 82
    iput-object v1, v0, Ljk/y$a;->q:Ljavax/net/ssl/SSLSocketFactory;

    .line 83
    .line 84
    iget-object v1, p0, Ljk/y;->T:Ljavax/net/ssl/X509TrustManager;

    .line 85
    .line 86
    iput-object v1, v0, Ljk/y$a;->r:Ljavax/net/ssl/X509TrustManager;

    .line 87
    .line 88
    iget-object v1, p0, Ljk/y;->U:Ljava/util/List;

    .line 89
    .line 90
    iput-object v1, v0, Ljk/y$a;->s:Ljava/util/List;

    .line 91
    .line 92
    iget-object v1, p0, Ljk/y;->V:Ljava/util/List;

    .line 93
    .line 94
    iput-object v1, v0, Ljk/y$a;->t:Ljava/util/List;

    .line 95
    .line 96
    iget-object v1, p0, Ljk/y;->W:Ljavax/net/ssl/HostnameVerifier;

    .line 97
    .line 98
    iput-object v1, v0, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 99
    .line 100
    iget-object v1, p0, Ljk/y;->X:Ljk/g;

    .line 101
    .line 102
    iput-object v1, v0, Ljk/y$a;->v:Ljk/g;

    .line 103
    .line 104
    iget-object v1, p0, Ljk/y;->Y:Lvk/c;

    .line 105
    .line 106
    iput-object v1, v0, Ljk/y$a;->w:Lvk/c;

    .line 107
    .line 108
    iget v1, p0, Ljk/y;->Z:I

    .line 109
    .line 110
    iput v1, v0, Ljk/y$a;->x:I

    .line 111
    .line 112
    iget v1, p0, Ljk/y;->a0:I

    .line 113
    .line 114
    iput v1, v0, Ljk/y$a;->y:I

    .line 115
    .line 116
    iget v1, p0, Ljk/y;->b0:I

    .line 117
    .line 118
    iput v1, v0, Ljk/y$a;->z:I

    .line 119
    .line 120
    iget v1, p0, Ljk/y;->c0:I

    .line 121
    .line 122
    iput v1, v0, Ljk/y$a;->A:I

    .line 123
    .line 124
    iget-wide v1, p0, Ljk/y;->d0:J

    .line 125
    .line 126
    iput-wide v1, v0, Ljk/y$a;->B:J

    .line 127
    .line 128
    iget-object p0, p0, Ljk/y;->e0:LV0/m0;

    .line 129
    .line 130
    iput-object p0, v0, Ljk/y$a;->C:LV0/m0;

    .line 131
    .line 132
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
