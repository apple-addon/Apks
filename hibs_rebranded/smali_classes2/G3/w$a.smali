.class public final LG3/w$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG3/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final e:LG3/w$a;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lcom/fasterxml/jackson/core/t;

.field public final b:Lcom/fasterxml/jackson/core/d;

.field public final c:LA3/b;

.field public final d:Lcom/fasterxml/jackson/core/u;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG3/w$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1, v1, v1}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LG3/w$a;->e:LG3/w$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 5
    .line 6
    iput-object p2, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 7
    .line 8
    iput-object p3, p0, LG3/w$a;->c:LA3/b;

    .line 9
    .line 10
    iput-object p4, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/u;->getValue()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    return-object v0
.end method

.method public b(Lcom/fasterxml/jackson/core/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v1, LG3/w;->g:Lcom/fasterxml/jackson/core/t;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->P1(Lcom/fasterxml/jackson/core/t;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    instance-of v1, v0, LF3/f;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    check-cast v0, LF3/f;

    .line 19
    .line 20
    invoke-interface {v0}, LF3/f;->i()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/fasterxml/jackson/core/t;

    .line 25
    .line 26
    :cond_1
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->P1(Lcom/fasterxml/jackson/core/t;)Lcom/fasterxml/jackson/core/i;

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    iget-object v0, p0, LG3/w$a;->c:LA3/b;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->A1(LA3/b;)Lcom/fasterxml/jackson/core/i;

    .line 34
    .line 35
    .line 36
    :cond_3
    iget-object v0, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 37
    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->V1(Lcom/fasterxml/jackson/core/d;)V

    .line 41
    .line 42
    .line 43
    :cond_4
    iget-object v0, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->R1(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/i;

    .line 48
    .line 49
    .line 50
    :cond_5
    return-void
.end method

.method public c(LA3/b;)LG3/w$a;
    .locals 4

    .line 1
    iget-object v0, p0, LG3/w$a;->c:LA3/b;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/w$a;

    .line 8
    .line 9
    iget-object v1, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 10
    .line 11
    iget-object v2, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 12
    .line 13
    iget-object v3, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2, p1, v3}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public d(Lcom/fasterxml/jackson/core/d;)LG3/w$a;
    .locals 4

    .line 1
    iget-object v0, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LG3/w$a;

    .line 8
    .line 9
    iget-object v1, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 10
    .line 11
    iget-object v2, p0, LG3/w$a;->c:LA3/b;

    .line 12
    .line 13
    iget-object v3, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 14
    .line 15
    invoke-direct {v0, v1, p1, v2, v3}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public e(Lcom/fasterxml/jackson/core/t;)LG3/w$a;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LG3/w;->g:Lcom/fasterxml/jackson/core/t;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    new-instance v0, LG3/w$a;

    .line 12
    .line 13
    iget-object v1, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 14
    .line 15
    iget-object v2, p0, LG3/w$a;->c:LA3/b;

    .line 16
    .line 17
    iget-object v3, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 18
    .line 19
    invoke-direct {v0, p1, v1, v2, v3}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-object v0
.end method

.method public f(Lcom/fasterxml/jackson/core/u;)LG3/w$a;
    .locals 4

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, LG3/w$a;

    .line 9
    .line 10
    iget-object v0, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 11
    .line 12
    iget-object v1, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 13
    .line 14
    iget-object v2, p0, LG3/w$a;->c:LA3/b;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {p1, v0, v1, v2, v3}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    iget-object v0, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance v0, LG3/w$a;

    .line 31
    .line 32
    iget-object v1, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 33
    .line 34
    iget-object v2, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 35
    .line 36
    iget-object v3, p0, LG3/w$a;->c:LA3/b;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2, v3, p1}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 39
    .line 40
    .line 41
    return-object v0
.end method

.method public g(Ljava/lang/String;)LG3/w$a;
    .locals 5

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, LG3/w$a;->d:Lcom/fasterxml/jackson/core/u;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, LG3/w$a;

    .line 9
    .line 10
    iget-object v0, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 11
    .line 12
    iget-object v1, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 13
    .line 14
    iget-object v2, p0, LG3/w$a;->c:LA3/b;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {p1, v0, v1, v2, v3}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    invoke-virtual {p0}, LG3/w$a;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    new-instance v0, LG3/w$a;

    .line 33
    .line 34
    iget-object v1, p0, LG3/w$a;->a:Lcom/fasterxml/jackson/core/t;

    .line 35
    .line 36
    iget-object v2, p0, LG3/w$a;->b:Lcom/fasterxml/jackson/core/d;

    .line 37
    .line 38
    iget-object v3, p0, LG3/w$a;->c:LA3/b;

    .line 39
    .line 40
    new-instance v4, LA3/m;

    .line 41
    .line 42
    invoke-direct {v4, p1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {v0, v1, v2, v3, v4}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method
