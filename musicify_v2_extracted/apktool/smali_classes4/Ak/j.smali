.class public final synthetic LAk/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LAk/l$a$a;

.field public final synthetic b:LAk/f;

.field public final synthetic c:LAk/E;


# direct methods
.method public synthetic constructor <init>(LAk/l$a$a;LAk/f;LAk/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/j;->a:LAk/l$a$a;

    .line 5
    .line 6
    iput-object p2, p0, LAk/j;->b:LAk/f;

    .line 7
    .line 8
    iput-object p3, p0, LAk/j;->c:LAk/E;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LAk/j;->a:LAk/l$a$a;

    .line 2
    .line 3
    iget-object v0, v0, LAk/l$a$a;->b:LAk/l$a;

    .line 4
    .line 5
    iget-object v1, v0, LAk/l$a;->b:LAk/d;

    .line 6
    .line 7
    invoke-interface {v1}, LAk/d;->isCanceled()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, LAk/j;->b:LAk/f;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance p0, Ljava/io/IOException;

    .line 16
    .line 17
    const-string v1, "Canceled"

    .line 18
    .line 19
    invoke-direct {p0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v2, v0, p0}, LAk/f;->c(LAk/d;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p0, p0, LAk/j;->c:LAk/E;

    .line 27
    .line 28
    invoke-interface {v2, v0, p0}, LAk/f;->g(LAk/d;LAk/E;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
