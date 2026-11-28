.class public final LR3/z$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/z$a$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:LR3/v$b;

.field public final c:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "LR3/z$a$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "LR3/z$a$a;",
            ">;I",
            "LR3/v$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    iput p2, p0, LR3/z$a;->a:I

    .line 7
    .line 8
    iput-object p3, p0, LR3/z$a;->b:LR3/v$b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LC3/o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC3/o<",
            "LR3/z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LR3/z$a$a;

    .line 18
    .line 19
    iget-object v1, v0, LR3/z$a$a;->b:Ljava/lang/Object;

    .line 20
    .line 21
    new-instance v2, LJ4/U2;

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v2, p1, v3, v1}, LJ4/U2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, v0, LR3/z$a$a;->a:Landroid/os/Handler;

    .line 28
    .line 29
    invoke-static {v0, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public final b(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V
    .locals 10

    .line 1
    new-instance v0, LR3/t;

    .line 2
    .line 3
    invoke-static/range {p7 .. p8}, LC3/d0;->e0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, LC3/d0;->e0(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 16
    .line 17
    invoke-direct/range {v0 .. v9}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    .line 20
    new-instance p2, LOd/l;

    .line 21
    .line 22
    invoke-direct {p2, p0, p1, v0}, LOd/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p2}, LR3/z$a;->a(LC3/o;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final c(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V
    .locals 10

    .line 1
    new-instance v0, LR3/t;

    .line 2
    .line 3
    invoke-static/range {p7 .. p8}, LC3/d0;->e0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, LC3/d0;->e0(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 16
    .line 17
    invoke-direct/range {v0 .. v9}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    .line 20
    new-instance p2, LOd/k;

    .line 21
    .line 22
    const/4 p3, 0x1

    .line 23
    invoke-direct {p2, p0, p1, v0, p3}, LOd/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, LR3/z$a;->a(LC3/o;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V
    .locals 10

    .line 1
    new-instance v0, LR3/t;

    .line 2
    .line 3
    invoke-static/range {p7 .. p8}, LC3/d0;->e0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, LC3/d0;->e0(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 16
    .line 17
    invoke-direct/range {v0 .. v9}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    .line 20
    move-object p5, v0

    .line 21
    new-instance p2, LR3/x;

    .line 22
    .line 23
    move-object p3, p0

    .line 24
    move-object p4, p1

    .line 25
    move-object/from16 p6, p11

    .line 26
    .line 27
    move/from16 p7, p12

    .line 28
    .line 29
    invoke-direct/range {p2 .. p7}, LR3/x;-><init>(LR3/z$a;LR3/q;LR3/t;Ljava/io/IOException;Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p2}, LR3/z$a;->a(LC3/o;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final e(LR3/q;IILz3/r;ILjava/lang/Object;JJI)V
    .locals 10

    .line 1
    new-instance v0, LR3/t;

    .line 2
    .line 3
    invoke-static/range {p7 .. p8}, LC3/d0;->e0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v6

    .line 7
    invoke-static/range {p9 .. p10}, LC3/d0;->e0(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v8

    .line 11
    move v1, p2

    .line 12
    move v2, p3

    .line 13
    move-object v3, p4

    .line 14
    move v4, p5

    .line 15
    move-object/from16 v5, p6

    .line 16
    .line 17
    invoke-direct/range {v0 .. v9}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 18
    .line 19
    .line 20
    new-instance p2, LR3/w;

    .line 21
    .line 22
    move/from16 p3, p11

    .line 23
    .line 24
    invoke-direct {p2, p0, p1, v0, p3}, LR3/w;-><init>(LR3/z$a;LR3/q;LR3/t;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p2}, LR3/z$a;->a(LC3/o;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
