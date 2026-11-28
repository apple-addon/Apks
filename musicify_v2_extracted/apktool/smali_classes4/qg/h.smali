.class public final synthetic Lqg/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;

.field public final synthetic b:Lqg/j$a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Runnable;Lqg/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqg/h;->a:Ljava/lang/Runnable;

    .line 5
    .line 6
    iput-object p2, p0, Lqg/h;->b:Lqg/j$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lqg/h;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    iget-object p0, p0, Lqg/h;->b:Lqg/j$a;

    .line 4
    .line 5
    iget-object p0, p0, Lqg/j$a;->a:Lqg/j;

    .line 6
    .line 7
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, LT1/b;->u(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    move-exception v0

    .line 16
    invoke-virtual {p0, v0}, LT1/b;->v(Ljava/lang/Throwable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method
