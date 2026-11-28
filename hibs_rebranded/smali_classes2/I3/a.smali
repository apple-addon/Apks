.class public final LI3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final l:Ljava/util/TimeZone;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LO3/t;

.field public final b:LG3/b;

.field public final c:LG3/z;

.field public final d:LZ3/n;

.field public final e:LS3/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS3/g<",
            "*>;"
        }
    .end annotation
.end field

.field public final f:LS3/c;

.field public final g:Ljava/text/DateFormat;

.field public final h:LI3/g;

.field public final i:Ljava/util/Locale;

.field public final j:Ljava/util/TimeZone;

.field public final k:Lcom/fasterxml/jackson/core/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UTC"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LI3/a;->l:Ljava/util/TimeZone;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/t;",
            "LG3/b;",
            "LG3/z;",
            "LZ3/n;",
            "LS3/g<",
            "*>;",
            "Ljava/text/DateFormat;",
            "LI3/g;",
            "Ljava/util/Locale;",
            "Ljava/util/TimeZone;",
            "Lcom/fasterxml/jackson/core/a;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v11, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    .line 2
    invoke-direct/range {v0 .. v11}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    return-void
.end method

.method public constructor <init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/t;",
            "LG3/b;",
            "LG3/z;",
            "LZ3/n;",
            "LS3/g<",
            "*>;",
            "Ljava/text/DateFormat;",
            "LI3/g;",
            "Ljava/util/Locale;",
            "Ljava/util/TimeZone;",
            "Lcom/fasterxml/jackson/core/a;",
            "LS3/c;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LI3/a;->a:LO3/t;

    .line 5
    iput-object p2, p0, LI3/a;->b:LG3/b;

    .line 6
    iput-object p3, p0, LI3/a;->c:LG3/z;

    .line 7
    iput-object p4, p0, LI3/a;->d:LZ3/n;

    .line 8
    iput-object p5, p0, LI3/a;->e:LS3/g;

    .line 9
    iput-object p6, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 10
    iput-object p7, p0, LI3/a;->h:LI3/g;

    .line 11
    iput-object p8, p0, LI3/a;->i:Ljava/util/Locale;

    .line 12
    iput-object p9, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 13
    iput-object p10, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 14
    iput-object p11, p0, LI3/a;->f:LS3/c;

    return-void
.end method


# virtual methods
.method public A(LS3/g;)LI3/a;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/g<",
            "*>;)",
            "LI3/a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/a;->e:LS3/g;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 13
    .line 14
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 15
    .line 16
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 17
    .line 18
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 19
    .line 20
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v6, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public final a(Ljava/text/DateFormat;Ljava/util/TimeZone;)Ljava/text/DateFormat;
    .locals 1

    .line 1
    instance-of v0, p1, La4/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, La4/A;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, La4/A;->B(Ljava/util/TimeZone;)La4/A;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/text/DateFormat;->clone()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/text/DateFormat;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public b()LI3/a;
    .locals 13

    .line 1
    new-instance v12, LI3/a;

    .line 2
    .line 3
    iget-object v0, p0, LI3/a;->a:LO3/t;

    .line 4
    .line 5
    invoke-virtual {v0}, LO3/t;->a()LO3/t;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LI3/a;->b:LG3/b;

    .line 10
    .line 11
    iget-object v3, p0, LI3/a;->c:LG3/z;

    .line 12
    .line 13
    iget-object v4, p0, LI3/a;->d:LZ3/n;

    .line 14
    .line 15
    iget-object v5, p0, LI3/a;->e:LS3/g;

    .line 16
    .line 17
    iget-object v6, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 18
    .line 19
    iget-object v7, p0, LI3/a;->h:LI3/g;

    .line 20
    .line 21
    iget-object v8, p0, LI3/a;->i:Ljava/util/Locale;

    .line 22
    .line 23
    iget-object v9, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 24
    .line 25
    iget-object v10, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 26
    .line 27
    iget-object v11, p0, LI3/a;->f:LS3/c;

    .line 28
    .line 29
    move-object v0, v12

    .line 30
    invoke-direct/range {v0 .. v11}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v12
.end method

.method public c()LG3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->b:LG3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Lcom/fasterxml/jackson/core/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LO3/t;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->a:LO3/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/text/DateFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LI3/g;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->h:LI3/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->i:Ljava/util/Locale;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LS3/c;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->f:LS3/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LG3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->c:LG3/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Ljava/util/TimeZone;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LI3/a;->l:Ljava/util/TimeZone;

    .line 6
    .line 7
    :cond_0
    return-object v0
.end method

.method public l()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->d:LZ3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()LS3/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI3/a;->e:LS3/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public o(LS3/c;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->f:LS3/c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 13
    .line 14
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 15
    .line 16
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 17
    .line 18
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 19
    .line 20
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 21
    .line 22
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 23
    .line 24
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 25
    .line 26
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v12, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public p(Lcom/fasterxml/jackson/core/a;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 13
    .line 14
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 15
    .line 16
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 17
    .line 18
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 19
    .line 20
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 21
    .line 22
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 23
    .line 24
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v11, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public q(Ljava/util/Locale;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->i:Ljava/util/Locale;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 13
    .line 14
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 15
    .line 16
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 17
    .line 18
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 19
    .line 20
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v9, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public r(Ljava/util/TimeZone;)LI3/a;
    .locals 13

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 9
    .line 10
    invoke-virtual {p0, v0, p1}, LI3/a;->a(Ljava/text/DateFormat;Ljava/util/TimeZone;)Ljava/text/DateFormat;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    new-instance v0, LI3/a;

    .line 15
    .line 16
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 17
    .line 18
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 19
    .line 20
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 21
    .line 22
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 23
    .line 24
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 25
    .line 26
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 27
    .line 28
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 29
    .line 30
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 31
    .line 32
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 33
    .line 34
    move-object v1, v0

    .line 35
    move-object v10, p1

    .line 36
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public s(LG3/b;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->b:LG3/b;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 11
    .line 12
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 13
    .line 14
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 15
    .line 16
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 17
    .line 18
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 19
    .line 20
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v3, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public t(LG3/b;)LI3/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->b:LG3/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LO3/o;->Q0(LG3/b;LG3/b;)LG3/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/a;->s(LG3/b;)LI3/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public u(LO3/t;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->a:LO3/t;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 9
    .line 10
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 11
    .line 12
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 13
    .line 14
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 15
    .line 16
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 17
    .line 18
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 19
    .line 20
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v2, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public v(Ljava/text/DateFormat;)LI3/a;
    .locals 12

    .line 1
    iget-object v0, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, LI3/a;->n()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, LI3/a;->a(Ljava/text/DateFormat;Ljava/util/TimeZone;)Ljava/text/DateFormat;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_1
    move-object v6, p1

    .line 21
    new-instance p1, LI3/a;

    .line 22
    .line 23
    iget-object v1, p0, LI3/a;->a:LO3/t;

    .line 24
    .line 25
    iget-object v2, p0, LI3/a;->b:LG3/b;

    .line 26
    .line 27
    iget-object v3, p0, LI3/a;->c:LG3/z;

    .line 28
    .line 29
    iget-object v4, p0, LI3/a;->d:LZ3/n;

    .line 30
    .line 31
    iget-object v5, p0, LI3/a;->e:LS3/g;

    .line 32
    .line 33
    iget-object v7, p0, LI3/a;->h:LI3/g;

    .line 34
    .line 35
    iget-object v8, p0, LI3/a;->i:Ljava/util/Locale;

    .line 36
    .line 37
    iget-object v9, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 38
    .line 39
    iget-object v10, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 40
    .line 41
    iget-object v11, p0, LI3/a;->f:LS3/c;

    .line 42
    .line 43
    move-object v0, p1

    .line 44
    invoke-direct/range {v0 .. v11}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 45
    .line 46
    .line 47
    return-object p1
.end method

.method public w(LI3/g;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->h:LI3/g;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 13
    .line 14
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 15
    .line 16
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 17
    .line 18
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 19
    .line 20
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v8, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public x(LG3/b;)LI3/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI3/a;->b:LG3/b;

    .line 2
    .line 3
    invoke-static {p1, v0}, LO3/o;->Q0(LG3/b;LG3/b;)LG3/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LI3/a;->s(LG3/b;)LI3/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public y(LG3/z;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->c:LG3/z;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v5, p0, LI3/a;->d:LZ3/n;

    .line 13
    .line 14
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 15
    .line 16
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 17
    .line 18
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 19
    .line 20
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v4, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public z(LZ3/n;)LI3/a;
    .locals 13

    .line 1
    iget-object v0, p0, LI3/a;->d:LZ3/n;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LI3/a;

    .line 7
    .line 8
    iget-object v2, p0, LI3/a;->a:LO3/t;

    .line 9
    .line 10
    iget-object v3, p0, LI3/a;->b:LG3/b;

    .line 11
    .line 12
    iget-object v4, p0, LI3/a;->c:LG3/z;

    .line 13
    .line 14
    iget-object v6, p0, LI3/a;->e:LS3/g;

    .line 15
    .line 16
    iget-object v7, p0, LI3/a;->g:Ljava/text/DateFormat;

    .line 17
    .line 18
    iget-object v8, p0, LI3/a;->h:LI3/g;

    .line 19
    .line 20
    iget-object v9, p0, LI3/a;->i:Ljava/util/Locale;

    .line 21
    .line 22
    iget-object v10, p0, LI3/a;->j:Ljava/util/TimeZone;

    .line 23
    .line 24
    iget-object v11, p0, LI3/a;->k:Lcom/fasterxml/jackson/core/a;

    .line 25
    .line 26
    iget-object v12, p0, LI3/a;->f:LS3/c;

    .line 27
    .line 28
    move-object v1, v0

    .line 29
    move-object v5, p1

    .line 30
    invoke-direct/range {v1 .. v12}, LI3/a;-><init>(LO3/t;LG3/b;LG3/z;LZ3/n;LS3/g;Ljava/text/DateFormat;LI3/g;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/core/a;LS3/c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method
