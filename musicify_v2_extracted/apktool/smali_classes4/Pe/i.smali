.class public final LPe/i;
.super LLe/e;
.source "MusicApp"


# instance fields
.field public final synthetic f:LVe/l;


# direct methods
.method public constructor <init>(LVe/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPe/i;->f:LVe/l;

    .line 2
    .line 3
    invoke-direct {p0}, LLe/e;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final N0(LLe/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p1, p1, LLe/b;->a:Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object p0, p0, LPe/i;->f:LVe/l;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Lke/b;

    .line 8
    .line 9
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 10
    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    const-string v2, "Got null status from location service"

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p1, v0}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget v0, p1, Lcom/google/android/gms/common/api/Status;->a:I

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, LVe/l;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-static {p1}, LO2/j;->g(Lcom/google/android/gms/common/api/Status;)Lke/b;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0, p1}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final c()V
    .locals 0

    .line 1
    return-void
.end method
