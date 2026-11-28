.class public final LKh/s$b;
.super Lzh/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/i<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final b:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
            "+TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LDh/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
            "+TR;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lzh/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/s$b;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LKh/s$b;->b:LDh/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LKh/s$b;->b:LDh/g;

    .line 2
    .line 3
    iget-object p0, p0, LKh/s$b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "The mapper returned a null ObservableSource"

    .line 10
    .line 11
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    check-cast p0, Lzh/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    .line 16
    instance-of v0, p0, LDh/i;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    :try_start_1
    check-cast p0, LDh/i;

    .line 21
    .line 22
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 29
    .line 30
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Lzh/k;->b()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance v0, LKh/s$a;

    .line 38
    .line 39
    invoke-direct {v0, p1, p0}, LKh/s$a;-><init>(Lzh/k;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, LKh/s$a;->run()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 54
    .line 55
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-interface {p0, p1}, Lzh/j;->d(Lzh/k;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catchall_1
    move-exception p0

    .line 67
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 71
    .line 72
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    return-void
.end method
