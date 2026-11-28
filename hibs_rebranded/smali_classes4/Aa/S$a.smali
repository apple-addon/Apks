.class public final LAa/S$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/S;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/I<",
        "TT;>;",
        "Loa/c;"
    }
.end annotation


# instance fields
.field public final a:Lja/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public c:Loa/c;

.field public d:J

.field public e:Z


# direct methods
.method public constructor <init>(Lja/v;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/S$a;->a:Lja/v;

    .line 5
    .line 6
    iput-wide p2, p0, LAa/S$a;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/S$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, LAa/S$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/S$a;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LAa/S$a;->e:Z

    .line 7
    .line 8
    iget-object v0, p0, LAa/S$a;->a:Lja/v;

    .line 9
    .line 10
    invoke-interface {v0}, Lja/v;->onComplete()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LAa/S$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LAa/S$a;->e:Z

    .line 11
    .line 12
    iget-object v0, p0, LAa/S$a;->a:Lja/v;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lja/v;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LAa/S$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-wide v0, p0, LAa/S$a;->d:J

    .line 7
    .line 8
    iget-wide v2, p0, LAa/S$a;->b:J

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-nez v4, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, LAa/S$a;->e:Z

    .line 16
    .line 17
    iget-object v0, p0, LAa/S$a;->c:Loa/c;

    .line 18
    .line 19
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LAa/S$a;->a:Lja/v;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lja/v;->onSuccess(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    const-wide/16 v2, 0x1

    .line 29
    .line 30
    add-long/2addr v0, v2

    .line 31
    iput-wide v0, p0, LAa/S$a;->d:J

    .line 32
    .line 33
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/S$a;->c:Loa/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LAa/S$a;->c:Loa/c;

    .line 10
    .line 11
    iget-object p1, p0, LAa/S$a;->a:Lja/v;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
