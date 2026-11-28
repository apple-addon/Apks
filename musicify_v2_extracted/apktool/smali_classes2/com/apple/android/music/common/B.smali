.class public final Lcom/apple/android/music/common/B;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:LHh/i;

.field public b:LHh/i;

.field public c:LHh/i;

.field public final d:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/common/B;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/B;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/B;->b:LHh/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/B;->c:LHh/i;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/B;->a:LHh/i;

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 20
    .line 21
    .line 22
    :cond_2
    return-void
.end method

.method public final b(Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lw6/c;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 2
    .line 3
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/apple/android/music/common/B$a;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/common/B$a;-><init>(Lcom/apple/android/music/common/B;Loi/l;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/common/B$b;

    .line 17
    .line 18
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/B$b;-><init>(Lcom/apple/android/music/common/B;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/common/B;->c:LHh/i;

    .line 26
    .line 27
    return-void
.end method
