.class public final LAa/G$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/G$a$a;,
        LAa/G$a$b;,
        LAa/G$a$c;
    }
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
.field public final a:Lja/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/I<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J$c;

.field public final e:Z

.field public f:Loa/c;


# direct methods
.method public constructor <init>(Lja/I;JLjava/util/concurrent/TimeUnit;Lja/J$c;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J$c;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/G$a;->a:Lja/I;

    .line 5
    .line 6
    iput-wide p2, p0, LAa/G$a;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LAa/G$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LAa/G$a;->d:Lja/J$c;

    .line 11
    .line 12
    iput-boolean p6, p0, LAa/G$a;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/G$a;->f:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAa/G$a;->d:Lja/J$c;

    .line 7
    .line 8
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-object v0, p0, LAa/G$a;->d:Lja/J$c;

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
    .locals 5

    .line 1
    iget-object v0, p0, LAa/G$a;->d:Lja/J$c;

    .line 2
    .line 3
    new-instance v1, LAa/G$a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LAa/G$a$a;-><init>(LAa/G$a;)V

    .line 6
    .line 7
    .line 8
    iget-wide v2, p0, LAa/G$a;->b:J

    .line 9
    .line 10
    iget-object v4, p0, LAa/G$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, v3, v4}, Lja/J$c;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object v0, p0, LAa/G$a;->d:Lja/J$c;

    .line 2
    .line 3
    new-instance v1, LAa/G$a$b;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LAa/G$a$b;-><init>(LAa/G$a;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-boolean p1, p0, LAa/G$a;->e:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-wide v2, p0, LAa/G$a;->b:J

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    :goto_0
    iget-object p1, p0, LAa/G$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2, v3, p1}, Lja/J$c;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/G$a;->d:Lja/J$c;

    .line 2
    .line 3
    new-instance v1, LAa/G$a$c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LAa/G$a$c;-><init>(LAa/G$a;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-wide v2, p0, LAa/G$a;->b:J

    .line 9
    .line 10
    iget-object p1, p0, LAa/G$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, v3, p1}, Lja/J$c;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/G$a;->f:Loa/c;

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
    iput-object p1, p0, LAa/G$a;->f:Loa/c;

    .line 10
    .line 11
    iget-object p1, p0, LAa/G$a;->a:Lja/I;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
