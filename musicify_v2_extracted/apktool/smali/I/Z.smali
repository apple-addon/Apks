.class public final LI/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/A;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI/Z$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LI/A<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LI/Z$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/Z$a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/Z$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/Z$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/Z;->a:LI/Z$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(LI/S0;)LI/j1;
    .locals 0

    .line 34
    invoke-virtual {p0, p1}, LI/Z;->a(LI/S0;)LI/n1;

    move-result-object p0

    return-object p0
.end method

.method public final a(LI/S0;)LI/n1;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "LI/s;",
            ">(",
            "LI/S0<",
            "TT;TV;>;)",
            "LI/n1<",
            "TV;>;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    iget-object v0, v0, LI/Z;->a:LI/Z$a;

    .line 2
    new-instance v1, LF/A;

    .line 3
    iget-object v2, v0, LI/Y;->c:LF/B;

    iget v3, v2, LF/k;->e:I

    add-int/lit8 v3, v3, 0x2

    .line 4
    invoke-direct {v1, v3}, LF/A;-><init>(I)V

    .line 5
    new-instance v3, LF/B;

    .line 6
    iget v4, v2, LF/k;->e:I

    .line 7
    invoke-direct {v3, v4}, LF/B;-><init>(I)V

    .line 8
    iget-object v4, v2, LF/k;->b:[I

    .line 9
    iget-object v5, v2, LF/k;->c:[Ljava/lang/Object;

    .line 10
    iget-object v6, v2, LF/k;->a:[J

    .line 11
    array-length v7, v6

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_2

    const/4 v9, 0x0

    .line 12
    :goto_0
    aget-wide v10, v6, v9

    not-long v12, v10

    const/4 v14, 0x7

    shl-long/2addr v12, v14

    and-long/2addr v12, v10

    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v12, v14

    cmp-long v12, v12, v14

    if-eqz v12, :cond_3

    sub-int v12, v9, v7

    not-int v12, v12

    ushr-int/lit8 v12, v12, 0x1f

    const/16 v13, 0x8

    rsub-int/lit8 v12, v12, 0x8

    const/4 v14, 0x0

    :goto_1
    if-ge v14, v12, :cond_1

    const-wide/16 v15, 0xff

    and-long/2addr v15, v10

    const-wide/16 v17, 0x80

    cmp-long v15, v15, v17

    if-gez v15, :cond_0

    shl-int/lit8 v15, v9, 0x3

    add-int/2addr v15, v14

    .line 13
    aget v8, v4, v15

    aget-object v15, v5, v15

    check-cast v15, LI/X$a;

    .line 14
    invoke-virtual {v1, v8}, LF/A;->e(I)V

    move/from16 v16, v13

    .line 15
    new-instance v13, Lkotlin/Pair;

    move-object/from16 v17, v4

    invoke-interface/range {p1 .. p1}, LI/S0;->a()Loi/l;

    move-result-object v4

    move-object/from16 v18, v5

    .line 16
    iget-object v5, v15, LAj/C;->a:Ljava/lang/Object;

    .line 17
    invoke-interface {v4, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    .line 18
    iget-object v5, v15, LAj/C;->b:Ljava/lang/Object;

    check-cast v5, LI/B;

    .line 19
    invoke-direct {v13, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v8, v13}, LF/B;->i(ILjava/lang/Object;)V

    goto :goto_2

    :cond_0
    move-object/from16 v17, v4

    move-object/from16 v18, v5

    move/from16 v16, v13

    :goto_2
    shr-long v10, v10, v16

    add-int/lit8 v14, v14, 0x1

    move/from16 v13, v16

    move-object/from16 v4, v17

    move-object/from16 v5, v18

    goto :goto_1

    :cond_1
    move-object/from16 v17, v4

    move-object/from16 v18, v5

    move v4, v13

    if-ne v12, v4, :cond_2

    goto :goto_3

    :cond_2
    const/4 v4, 0x0

    goto :goto_4

    :cond_3
    move-object/from16 v17, v4

    move-object/from16 v18, v5

    :goto_3
    if-eq v9, v7, :cond_2

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v4, v17

    move-object/from16 v5, v18

    goto :goto_0

    .line 20
    :goto_4
    invoke-virtual {v2, v4}, LF/k;->a(I)Z

    move-result v5

    if-nez v5, :cond_4

    .line 21
    invoke-virtual {v1}, LF/A;->d()V

    .line 22
    :cond_4
    iget v4, v0, LI/Y;->a:I

    .line 23
    invoke-virtual {v2, v4}, LF/k;->a(I)Z

    move-result v2

    if-nez v2, :cond_5

    .line 24
    iget v2, v0, LI/Y;->a:I

    .line 25
    invoke-virtual {v1, v2}, LF/A;->e(I)V

    .line 26
    :cond_5
    iget v2, v1, LF/i;->b:I

    if-nez v2, :cond_6

    goto :goto_5

    .line 27
    :cond_6
    iget-object v4, v1, LF/i;->a:[I

    .line 28
    const-string v5, "<this>"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    .line 29
    invoke-static {v4, v5, v2}, Ljava/util/Arrays;->sort([III)V

    .line 30
    :goto_5
    new-instance v2, LI/u1;

    .line 31
    iget v4, v0, LI/Y;->a:I

    .line 32
    iget v0, v0, LI/Y;->b:I

    .line 33
    invoke-direct {v2, v1, v3, v4, v0}, LI/u1;-><init>(LF/A;LF/B;II)V

    return-object v2
.end method
