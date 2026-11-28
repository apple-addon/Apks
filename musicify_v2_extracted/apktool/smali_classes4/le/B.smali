.class public final Lle/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lne/b$c;


# instance fields
.field public final a:Lke/a$f;

.field public final b:Lle/a;

.field public c:Lne/i;

.field public d:Ljava/util/Set;

.field public e:Z

.field public final synthetic f:Lle/e;


# direct methods
.method public constructor <init>(Lle/e;Lke/a$f;Lle/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lle/B;->f:Lle/e;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lle/B;->c:Lne/i;

    .line 11
    .line 12
    iput-object p1, p0, Lle/B;->d:Ljava/util/Set;

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-boolean p1, p0, Lle/B;->e:Z

    .line 16
    .line 17
    iput-object p2, p0, Lle/B;->a:Lke/a$f;

    .line 18
    .line 19
    iput-object p3, p0, Lle/B;->b:Lle/a;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(Lje/b;)V
    .locals 1

    .line 1
    new-instance v0, Lle/A;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lle/A;-><init>(Lle/B;Lje/b;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lle/B;->f:Lle/e;

    .line 7
    .line 8
    iget-object p0, p0, Lle/e;->H:LGe/f;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final b(Lje/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lle/B;->f:Lle/e;

    .line 2
    .line 3
    iget-object v0, v0, Lle/e;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    iget-object p0, p0, Lle/B;->b:Lle/a;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lle/y;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lle/y;->l(Lje/b;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
