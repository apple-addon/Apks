.class public final Lxa/U;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/U$a;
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

.field public final d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final e:Z


# direct methods
.method public constructor <init>(Lja/l;JLjava/lang/Object;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;JTT;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lxa/U;->c:J

    .line 5
    .line 6
    iput-object p4, p0, Lxa/U;->d:Ljava/lang/Object;

    .line 7
    .line 8
    iput-boolean p5, p0, Lxa/U;->e:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 8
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
    new-instance v7, Lxa/U$a;

    .line 4
    .line 5
    iget-wide v3, p0, Lxa/U;->c:J

    .line 6
    .line 7
    iget-object v5, p0, Lxa/U;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iget-boolean v6, p0, Lxa/U;->e:Z

    .line 10
    .line 11
    move-object v1, v7

    .line 12
    move-object v2, p1

    .line 13
    invoke-direct/range {v1 .. v6}, Lxa/U$a;-><init>(Lorg/reactivestreams/Subscriber;JLjava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v7}, Lja/l;->d6(Lja/q;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
