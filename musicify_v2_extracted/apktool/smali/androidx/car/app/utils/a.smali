.class public final synthetic Landroidx/car/app/utils/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/u;

.field public final synthetic b:Landroidx/car/app/IOnDoneCallback;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroidx/car/app/utils/RemoteUtils$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/u;Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/car/app/utils/a;->a:Landroidx/lifecycle/u;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/car/app/utils/a;->b:Landroidx/car/app/IOnDoneCallback;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/car/app/utils/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/car/app/utils/a;->d:Landroidx/car/app/utils/RemoteUtils$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/car/app/utils/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/car/app/utils/a;->d:Landroidx/car/app/utils/RemoteUtils$a;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/car/app/utils/a;->a:Landroidx/lifecycle/u;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/car/app/utils/a;->b:Landroidx/car/app/IOnDoneCallback;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {p0, v0, v1}, Landroidx/car/app/utils/RemoteUtils;->b(Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    :goto_0
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v4, "Lifecycle is not at least created when dispatching "

    .line 33
    .line 34
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p0, v2, v0}, Landroidx/car/app/utils/RemoteUtils;->e(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
