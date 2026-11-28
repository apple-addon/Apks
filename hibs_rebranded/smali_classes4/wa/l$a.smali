.class public final Lwa/l$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwa/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Lja/f;

.field public final synthetic b:Lwa/l;


# direct methods
.method public constructor <init>(Lwa/l;Lja/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/l$a;->b:Lwa/l;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lwa/l$a;->a:Lja/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lwa/l$a;->b:Lwa/l;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/l;->b:Lra/g;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lwa/l$a;->a:Lja/f;

    .line 10
    .line 11
    invoke-interface {v0}, Lja/f;->onComplete()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lwa/l$a;->a:Lja/f;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lwa/l$a;->b:Lwa/l;

    .line 2
    .line 3
    iget-object v0, v0, Lwa/l;->b:Lra/g;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lpa/a;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    new-array v2, v2, [Ljava/lang/Throwable;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object p1, v2, v3

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    aput-object v0, v2, p1

    .line 23
    .line 24
    invoke-direct {v1, v2}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    move-object p1, v1

    .line 28
    :goto_0
    iget-object v0, p0, Lwa/l$a;->a:Lja/f;

    .line 29
    .line 30
    invoke-interface {v0, p1}, Lja/f;->onError(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/l$a;->a:Lja/f;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lja/f;->onSubscribe(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
