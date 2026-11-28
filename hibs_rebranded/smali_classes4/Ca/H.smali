.class public final LCa/H;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/P;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/P<",
            "+TR;-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;Lja/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "TT;>;",
            "Lja/P<",
            "+TR;-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/H;->a:Lja/Q;

    .line 5
    .line 6
    iput-object p2, p0, LCa/H;->b:Lja/P;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LCa/H;->b:Lja/P;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/P;->a(Lja/N;)Lja/N;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The onLift returned a null SingleObserver"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lja/N;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    iget-object p1, p0, LCa/H;->a:Lja/Q;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Lja/Q;->a(Lja/N;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, p1}, Lsa/e;->l(Ljava/lang/Throwable;Lja/N;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
