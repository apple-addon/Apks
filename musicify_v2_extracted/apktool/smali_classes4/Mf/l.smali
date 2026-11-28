.class public LMf/l;
.super LRf/z;
.source "MusicApp"


# instance fields
.field public final f:LVe/l;

.field public final synthetic g:LMf/p;


# direct methods
.method public constructor <init>(LMf/p;LVe/l;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMf/l;->g:LMf/p;

    .line 5
    .line 6
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string p1, "com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback"

    .line 10
    .line 11
    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LMf/l;->f:LVe/l;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public d3(Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LMf/l;->g:LMf/p;

    .line 2
    .line 3
    iget-object p1, p1, LMf/p;->e:LRf/d;

    .line 4
    .line 5
    iget-object p0, p0, LMf/l;->f:LVe/l;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, LRf/d;->c(LVe/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public k(Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LMf/l;->g:LMf/p;

    .line 2
    .line 3
    iget-object p1, p1, LMf/p;->e:LRf/d;

    .line 4
    .line 5
    iget-object p0, p0, LMf/l;->f:LVe/l;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, LRf/d;->c(LVe/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
