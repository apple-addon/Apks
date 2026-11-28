.class public final LCa/d;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/O;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/O<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/O;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/O<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/d;->a:Lja/O;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LCa/d$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LCa/d$a;-><init>(Lja/N;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object p1, p0, LCa/d;->a:Lja/O;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lja/O;->a(Lja/M;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, LCa/d$a;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method
