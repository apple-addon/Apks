.class public final Lvg/o;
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
.field public final synthetic a:Lvg/p;


# direct methods
.method public constructor <init>(Lvg/p;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/o;->a:Lvg/p;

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
    iget-object p0, p0, Lvg/o;->a:Lvg/p;

    .line 12
    .line 13
    iget-object p0, p0, Lvg/p;->e:Lvg/u;

    .line 14
    .line 15
    invoke-static {p0}, Lvg/u;->a(Lvg/u;)LVe/F;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v1, p0, Lvg/u;->m:Lvg/S;

    .line 20
    .line 21
    iget-object p0, p0, Lvg/u;->e:Lwg/i;

    .line 22
    .line 23
    iget-object p0, p0, Lwg/i;->a:Lwg/b;

    .line 24
    .line 25
    invoke-virtual {v1, v0, p0}, Lvg/S;->f(Ljava/lang/String;Ljava/util/concurrent/Executor;)LVe/F;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [LVe/k;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    aput-object p1, v0, v1

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    aput-object p0, v0, p1

    .line 37
    .line 38
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/util/List;

    .line 43
    .line 44
    invoke-static {p0}, LVe/n;->f(Ljava/util/List;)LVe/F;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
