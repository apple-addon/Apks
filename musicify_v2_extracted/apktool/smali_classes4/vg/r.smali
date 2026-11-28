.class public final Lvg/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LVe/j<",
        "LDg/d;",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lvg/s;


# direct methods
.method public constructor <init>(Lvg/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/r;->a:Lvg/s;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)LVe/k;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, LDg/d;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-static {v0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object p0, p0, Lvg/r;->a:Lvg/s;

    .line 12
    .line 13
    iget-object p1, p0, Lvg/s;->b:Lvg/u;

    .line 14
    .line 15
    invoke-static {p1}, Lvg/u;->a(Lvg/u;)LVe/F;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lvg/s;->b:Lvg/u;

    .line 19
    .line 20
    iget-object p1, p0, Lvg/u;->m:Lvg/S;

    .line 21
    .line 22
    iget-object v1, p0, Lvg/u;->e:Lwg/i;

    .line 23
    .line 24
    iget-object v1, v1, Lwg/i;->a:Lwg/b;

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Lvg/S;->f(Ljava/lang/String;Ljava/util/concurrent/Executor;)LVe/F;

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lvg/u;->q:LVe/l;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method
