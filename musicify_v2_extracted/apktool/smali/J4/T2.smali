.class public final synthetic LJ4/T2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;
.implements Landroidx/car/app/utils/RemoteUtils$b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ4/a3;LJ4/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/T2;->a:Ljava/lang/Object;

    iput-object p2, p0, LJ4/T2;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/T2;->a:Ljava/lang/Object;

    iput-object p2, p0, LJ4/T2;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/T2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroidx/car/app/IOnDoneCallback;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/T2;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljava/lang/Exception;

    .line 8
    .line 9
    :try_start_0
    new-instance v1, Landroidx/car/app/FailureResponse;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Landroidx/car/app/FailureResponse;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    new-instance p0, LA/a;

    .line 15
    .line 16
    invoke-direct {p0, v1}, LA/a;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, p0}, Landroidx/car/app/IOnDoneCallback;->onFailure(LA/a;)V
    :try_end_0
    .catch LA/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :catch_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p1, p0, LJ4/T2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LJ4/a3;

    .line 4
    .line 5
    iget-object p1, p1, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/T2;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LJ4/f;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LJ4/f;->h(Lz3/F;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
