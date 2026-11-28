.class public final LKh/d$a$a;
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
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LKh/d$a;


# direct methods
.method public constructor <init>(LKh/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/d$a$a;->a:LKh/d$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, LKh/d$a$a;->a:LKh/d$a;

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p0, LKh/d$a;->a:Lzh/k;

    .line 4
    .line 5
    invoke-interface {v0}, Lzh/k;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LKh/d$a;->d:Lzh/l$b;

    .line 9
    .line 10
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    iget-object p0, p0, LKh/d$a;->d:Lzh/l$b;

    .line 16
    .line 17
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 18
    .line 19
    .line 20
    throw v0
.end method
