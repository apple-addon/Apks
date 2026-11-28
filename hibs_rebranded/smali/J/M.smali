.class public LJ/M;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LI/a;


# direct methods
.method public constructor <init>(LI/a;)V
    .locals 0
    .param p1    # LI/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->a:Lf/c0$a;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ/M;->a:LI/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/M;->a:LI/a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LI/a;->i(ZZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
