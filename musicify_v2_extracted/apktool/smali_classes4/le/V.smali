.class public final Lle/V;
.super Lle/T;
.source "MusicApp"


# instance fields
.field public final c:Lle/J;


# direct methods
.method public constructor <init>(Lle/J;LVe/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0, p2}, Lle/T;-><init>(ILVe/l;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lle/V;->c:Lle/J;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic c(Lle/r;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Lle/y;)[Lje/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lle/V;->c:Lle/J;

    .line 2
    .line 3
    iget-object p0, p0, Lle/J;->a:Lle/K;

    .line 4
    .line 5
    iget-object p0, p0, Lle/l;->b:[Lje/d;

    .line 6
    .line 7
    return-object p0
.end method

.method public final g(Lle/y;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final h(Lle/y;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lle/V;->c:Lle/J;

    .line 2
    .line 3
    iget-object v1, v0, Lle/J;->a:Lle/K;

    .line 4
    .line 5
    iget-object v2, p1, Lle/y;->g:Lke/a$f;

    .line 6
    .line 7
    iget-object p0, p0, Lle/T;->b:LVe/l;

    .line 8
    .line 9
    iget-object v3, v1, Lle/K;->d:Lle/m$a;

    .line 10
    .line 11
    iget-object v3, v3, Lle/m$a;->a:Lle/n;

    .line 12
    .line 13
    invoke-interface {v3, v2, p0}, Lle/n;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, v1, Lle/l;->a:Lle/h;

    .line 17
    .line 18
    iget-object p0, p0, Lle/h;->c:Lle/h$a;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-object p1, p1, Lle/y;->k:Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-virtual {p1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
