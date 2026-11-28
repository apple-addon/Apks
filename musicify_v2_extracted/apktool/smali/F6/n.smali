.class public abstract LF6/n;
.super LD6/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LD6/a<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final e:Ljava/util/concurrent/ExecutorService;


# instance fields
.field public final c:LG6/g;

.field public d:LAh/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;LG6/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LD6/a;-><init>(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LF6/n;->c:LG6/g;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LF6/n;->d:LAh/b;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final k(Lzh/o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF6/n;->c:LG6/g;

    .line 2
    .line 3
    invoke-interface {v0}, LG6/g;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LF6/n;->t(Lzh/o;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, LD6/a;->p()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LF6/n;->d:LAh/b;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, LAh/b;->e()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    new-instance p0, LA6/b;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "ERROR Not Ready to Read state: "

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0}, LG6/g;->state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p0, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final o()Z
    .locals 0

    .line 1
    iget-object p0, p0, LF6/n;->c:LG6/g;

    .line 2
    .line 3
    invoke-interface {p0}, LG6/g;->l()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final q()LAh/b;
    .locals 0

    .line 1
    iget-object p0, p0, LF6/n;->d:LAh/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final s(LAh/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/n;->d:LAh/b;

    .line 2
    .line 3
    return-void
.end method

.method public abstract t(Lzh/o;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-TT;>;)V"
        }
    .end annotation
.end method
