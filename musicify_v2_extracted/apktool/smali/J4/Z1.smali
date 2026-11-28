.class public final synthetic LJ4/Z1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ4/b2;LJ4/q2$e;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LJ4/Z1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/Z1;->c:Ljava/lang/Object;

    iput-object p2, p0, LJ4/Z1;->d:Ljava/lang/Object;

    iput-object p3, p0, LJ4/Z1;->b:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Landroidx/car/app/utils/RemoteUtils$a;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LJ4/Z1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/Z1;->c:Ljava/lang/Object;

    iput-object p2, p0, LJ4/Z1;->b:Ljava/lang/String;

    iput-object p3, p0, LJ4/Z1;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LJ4/Z1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/Z1;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/car/app/IOnDoneCallback;

    .line 9
    .line 10
    iget-object v1, p0, LJ4/Z1;->b:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/Z1;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Landroidx/car/app/utils/RemoteUtils$a;

    .line 15
    .line 16
    :try_start_0
    invoke-interface {p0}, Landroidx/car/app/utils/RemoteUtils$a;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {v0, v1, p0}, Landroidx/car/app/utils/RemoteUtils;->f(Landroidx/car/app/IOnDoneCallback;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch LA/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catch_0
    move-exception p0

    .line 25
    goto :goto_0

    .line 26
    :catch_1
    move-exception p0

    .line 27
    goto :goto_2

    .line 28
    :goto_0
    invoke-static {v0, p0, v1}, Landroidx/car/app/utils/RemoteUtils;->e(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :goto_1
    return-void

    .line 32
    :goto_2
    invoke-static {v0, p0, v1}, Landroidx/car/app/utils/RemoteUtils;->e(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ljava/lang/RuntimeException;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :pswitch_0
    iget-object v0, p0, LJ4/Z1;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, LJ4/b2;

    .line 44
    .line 45
    iget-object v1, p0, LJ4/Z1;->d:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, LJ4/q2$e;

    .line 48
    .line 49
    iget-object p0, p0, LJ4/Z1;->b:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v1, p0}, LJ4/b2;->I(LJ4/q2$e;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
