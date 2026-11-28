.class public LZ/k$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ/k;->f(Ljava/util/concurrent/Callable;LZ/k$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/concurrent/Callable;

.field public final synthetic b:Landroid/os/Handler;

.field public final synthetic c:LZ/k$d;

.field public final synthetic d:LZ/k;


# direct methods
.method public constructor <init>(LZ/k;Ljava/util/concurrent/Callable;Landroid/os/Handler;LZ/k$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ/k$b;->d:LZ/k;

    .line 2
    .line 3
    iput-object p2, p0, LZ/k$b;->a:Ljava/util/concurrent/Callable;

    .line 4
    .line 5
    iput-object p3, p0, LZ/k$b;->b:Landroid/os/Handler;

    .line 6
    .line 7
    iput-object p4, p0, LZ/k$b;->c:LZ/k$d;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LZ/k$b;->a:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, LZ/k$b;->b:Landroid/os/Handler;

    .line 10
    .line 11
    new-instance v2, LZ/k$b$a;

    .line 12
    .line 13
    invoke-direct {v2, p0, v0}, LZ/k$b$a;-><init>(LZ/k$b;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method
