.class public final LKh/d$a$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/Throwable;

.field public final synthetic b:LKh/d$a;


# direct methods
.method public constructor <init>(LKh/d$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/d$a$b;->b:LKh/d$a;

    .line 5
    .line 6
    iput-object p2, p0, LKh/d$a$b;->a:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LKh/d$a$b;->b:LKh/d$a;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LKh/d$a;->a:Lzh/k;

    .line 4
    .line 5
    iget-object p0, p0, LKh/d$a$b;->a:Ljava/lang/Throwable;

    .line 6
    .line 7
    invoke-interface {v1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    iget-object p0, v0, LKh/d$a;->d:Lzh/l$b;

    .line 11
    .line 12
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    iget-object v0, v0, LKh/d$a;->d:Lzh/l$b;

    .line 18
    .line 19
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 20
    .line 21
    .line 22
    throw p0
.end method
