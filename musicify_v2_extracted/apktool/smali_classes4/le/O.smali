.class public final Lle/O;
.super LTe/d;
.source "MusicApp"

# interfaces
.implements Lke/g$a;
.implements Lke/g$b;


# static fields
.field public static final m:LSe/b;


# instance fields
.field public final f:Landroid/content/Context;

.field public final g:LGe/f;

.field public final h:LSe/b;

.field public final i:Ljava/util/Set;

.field public final j:Lne/d;

.field public k:LSe/f;

.field public l:Lle/B;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LSe/e;->a:LSe/b;

    .line 2
    .line 3
    sput-object v0, Lle/O;->m:LSe/b;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LGe/f;Lne/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "com.google.android.gms.signin.internal.ISignInCallbacks"

    .line 5
    .line 6
    invoke-virtual {p0, p0, v0}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lle/O;->f:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lle/O;->g:LGe/f;

    .line 12
    .line 13
    iput-object p3, p0, Lle/O;->j:Lne/d;

    .line 14
    .line 15
    iget-object p1, p3, Lne/d;->b:Ljava/util/Set;

    .line 16
    .line 17
    iput-object p1, p0, Lle/O;->i:Ljava/util/Set;

    .line 18
    .line 19
    sget-object p1, Lle/O;->m:LSe/b;

    .line 20
    .line 21
    iput-object p1, p0, Lle/O;->h:LSe/b;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lle/O;->l:Lle/B;

    .line 2
    .line 3
    iget-object v0, p0, Lle/B;->f:Lle/e;

    .line 4
    .line 5
    iget-object v0, v0, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    iget-object p0, p0, Lle/B;->b:Lle/a;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lle/y;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lle/y;->n:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    new-instance p1, Lje/b;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    const/16 v1, 0x11

    .line 25
    .line 26
    invoke-direct {p1, v1, v0, v0}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lle/y;->l(Lje/b;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p0, p1}, Lle/y;->A(I)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final j1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lle/O;->k:LSe/f;

    .line 2
    .line 3
    invoke-interface {v0, p0}, LSe/f;->p(Lle/O;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Lje/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lle/O;->l:Lle/B;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lle/B;->b(Lje/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
