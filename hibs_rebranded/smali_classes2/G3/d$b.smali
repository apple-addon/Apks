.class public LG3/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG3/d;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/y;

.field public final b:LG3/j;

.field public final c:LG3/y;

.field public final d:LG3/x;

.field public final e:LO3/h;


# direct methods
.method public constructor <init>(LG3/d$b;LG3/j;)V
    .locals 6

    .line 9
    iget-object v1, p1, LG3/d$b;->a:LG3/y;

    iget-object v3, p1, LG3/d$b;->c:LG3/y;

    iget-object v4, p1, LG3/d$b;->e:LO3/h;

    iget-object v5, p1, LG3/d$b;->d:LG3/x;

    move-object v0, p0

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    return-void
.end method

.method public constructor <init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LG3/d$b;->a:LG3/y;

    .line 5
    iput-object p2, p0, LG3/d$b;->b:LG3/j;

    .line 6
    iput-object p3, p0, LG3/d$b;->c:LG3/y;

    .line 7
    iput-object p5, p0, LG3/d$b;->d:LG3/x;

    .line 8
    iput-object p4, p0, LG3/d$b;->e:LO3/h;

    return-void
.end method

.method public constructor <init>(LG3/y;LG3/j;LG3/y;La4/b;LO3/h;LG3/x;)V
    .locals 6
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p5

    move-object v5, p6

    .line 2
    invoke-direct/range {v0 .. v5}, LG3/d$b;-><init>(LG3/y;LG3/j;LG3/y;LO3/h;LG3/x;)V

    return-void
.end method


# virtual methods
.method public a(LI3/i;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;)",
            "Ljava/util/List<",
            "LG3/y;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(LG3/b;)Lv3/n$d;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/d$b;->e:LO3/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LG3/b;->w(LO3/a;)Lv3/n$d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, LG3/d;->B:Lv3/n$d;

    .line 15
    .line 16
    return-object p1
.end method

.method public c()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->a:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(LI3/i;Ljava/lang/Class;)Lv3/u$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/d$b;->b:LG3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/j;->g()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, p2, v0}, LI3/i;->r(Ljava/lang/Class;Ljava/lang/Class;)Lv3/u$b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LG3/d$b;->e:LO3/h;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1, v0}, LG3/b;->V(LO3/a;)Lv3/u$b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    return-object p2

    .line 29
    :cond_1
    invoke-virtual {p2, p1}, Lv3/u$b;->n(Lv3/u$b;)Lv3/u$b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_2
    :goto_0
    return-object p2
.end method

.method public e()LO3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->e:LO3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/d$b;->e:LO3/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0, p1}, LO3/h;->d(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public getMetadata()LG3/x;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->d:LG3/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->a:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/y;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->b:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(LQ3/l;LG3/E;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v0, "Instances of "

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v0, " should not get visited"

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method public i()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->c:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public isRequired()Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/d$b;->d:LG3/x;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/x;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(LI3/i;Ljava/lang/Class;)Lv3/n$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, LI3/i;->v(Ljava/lang/Class;)Lv3/n$d;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, LI3/i;->l()LG3/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, LG3/d$b;->e:LO3/h;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v0}, LG3/b;->w(LO3/a;)Lv3/n$d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    return-object p2

    .line 23
    :cond_1
    invoke-virtual {p2, p1}, Lv3/n$d;->A(Lv3/n$d;)Lv3/n$d;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_2
    :goto_0
    return-object p2
.end method

.method public k(LG3/j;)LG3/d$b;
    .locals 1

    .line 1
    new-instance v0, LG3/d$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LG3/d$b;-><init>(LG3/d$b;LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
