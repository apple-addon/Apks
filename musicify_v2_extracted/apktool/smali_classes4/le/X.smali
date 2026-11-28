.class public final Lle/X;
.super Lle/T;
.source "MusicApp"


# instance fields
.field public final c:Lle/h$a;


# direct methods
.method public constructor <init>(Lle/h$a;LVe/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0, p2}, Lle/T;-><init>(ILVe/l;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lle/X;->c:Lle/h$a;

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
    iget-object p1, p1, Lle/y;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object p0, p0, Lle/X;->c:Lle/h$a;

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lle/J;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    iget-object p0, p0, Lle/J;->a:Lle/K;

    .line 16
    .line 17
    iget-object p0, p0, Lle/l;->b:[Lje/d;

    .line 18
    .line 19
    return-object p0
.end method

.method public final g(Lle/y;)Z
    .locals 0

    .line 1
    iget-object p1, p1, Lle/y;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object p0, p0, Lle/X;->c:Lle/h$a;

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lle/J;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final h(Lle/y;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lle/y;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v1, p0, Lle/X;->c:Lle/h$a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lle/J;

    .line 10
    .line 11
    iget-object p0, p0, Lle/T;->b:LVe/l;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, v0, Lle/J;->b:Lle/L;

    .line 16
    .line 17
    iget-object v1, v1, Lle/L;->b:Lle/m$a;

    .line 18
    .line 19
    iget-object v1, v1, Lle/m$a;->b:Lle/n;

    .line 20
    .line 21
    iget-object p1, p1, Lle/y;->g:Lke/a$f;

    .line 22
    .line 23
    invoke-interface {v1, p1, p0}, Lle/n;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, v0, Lle/J;->a:Lle/K;

    .line 27
    .line 28
    iget-object p0, p0, Lle/l;->a:Lle/h;

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    iput-object p1, p0, Lle/h;->b:Ljava/lang/Object;

    .line 32
    .line 33
    iput-object p1, p0, Lle/h;->c:Lle/h$a;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
