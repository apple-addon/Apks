.class public final Lya/l;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;


# direct methods
.method public constructor <init>(Lja/y;JLjava/util/concurrent/TimeUnit;Lja/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lya/l;->b:J

    .line 5
    .line 6
    iput-object p4, p0, Lya/l;->c:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Lya/l;->d:Lja/J;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/a;->a:Lja/y;

    .line 2
    .line 3
    new-instance v7, Lya/l$a;

    .line 4
    .line 5
    iget-wide v3, p0, Lya/l;->b:J

    .line 6
    .line 7
    iget-object v5, p0, Lya/l;->c:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-object v6, p0, Lya/l;->d:Lja/J;

    .line 10
    .line 11
    move-object v1, v7

    .line 12
    move-object v2, p1

    .line 13
    invoke-direct/range {v1 .. v6}, Lya/l$a;-><init>(Lja/v;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v7}, Lja/y;->a(Lja/v;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
