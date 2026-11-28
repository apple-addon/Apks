.class public final Lxa/v1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/v1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final c:J

.field public final d:Ljava/util/concurrent/TimeUnit;

.field public final e:Lja/J;

.field public final f:I

.field public final g:Z


# direct methods
.method public constructor <init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lxa/v1;->c:J

    .line 5
    .line 6
    iput-object p4, p0, Lxa/v1;->d:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Lxa/v1;->e:Lja/J;

    .line 9
    .line 10
    iput p6, p0, Lxa/v1;->f:I

    .line 11
    .line 12
    iput-boolean p7, p0, Lxa/v1;->g:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v9, Lxa/v1$a;

    .line 4
    .line 5
    iget-wide v3, p0, Lxa/v1;->c:J

    .line 6
    .line 7
    iget-object v5, p0, Lxa/v1;->d:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-object v6, p0, Lxa/v1;->e:Lja/J;

    .line 10
    .line 11
    iget v7, p0, Lxa/v1;->f:I

    .line 12
    .line 13
    iget-boolean v8, p0, Lxa/v1;->g:Z

    .line 14
    .line 15
    move-object v1, v9

    .line 16
    move-object v2, p1

    .line 17
    invoke-direct/range {v1 .. v8}, Lxa/v1$a;-><init>(Lorg/reactivestreams/Subscriber;JLjava/util/concurrent/TimeUnit;Lja/J;IZ)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v9}, Lja/l;->d6(Lja/q;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
