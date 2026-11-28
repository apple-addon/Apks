.class public final LPe/h;
.super LPe/k;
.source "MusicApp"


# instance fields
.field public final synthetic b:Lle/h;


# direct methods
.method public constructor <init>(LPe/a;Lle/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LPe/h;->b:Lle/h;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, LPe/k;->a:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    check-cast p1, LLe/o;

    .line 2
    .line 3
    check-cast p2, LVe/l;

    .line 4
    .line 5
    iget-boolean v0, p0, LPe/k;->a:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, LPe/i;

    .line 10
    .line 11
    invoke-direct {v0, p2}, LPe/i;-><init>(LVe/l;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object p0, p0, LPe/h;->b:Lle/h;

    .line 15
    .line 16
    iget-object p0, p0, Lle/h;->c:Lle/h$a;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, p0, v0}, LLe/o;->I(Lle/h$a;LPe/i;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {p2, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
