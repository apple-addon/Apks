.class public LS3/a;
.super LS3/c$a;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS3/a$a;,
        LS3/a$b;,
        LS3/a$c;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final b:[LS3/a$c;

.field public final c:[LS3/a$b;

.field public final d:[LS3/a$c;


# direct methods
.method public constructor <init>(Ljava/util/Set;[LS3/a$c;[LS3/a$b;[LS3/a$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;[",
            "LS3/a$c;",
            "[",
            "LS3/a$b;",
            "[",
            "LS3/a$c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LS3/c$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS3/a;->a:Ljava/util/Set;

    .line 5
    .line 6
    iput-object p2, p0, LS3/a;->b:[LS3/a$c;

    .line 7
    .line 8
    iput-object p3, p0, LS3/a;->c:[LS3/a$b;

    .line 9
    .line 10
    iput-object p4, p0, LS3/a;->d:[LS3/a$c;

    .line 11
    .line 12
    return-void
.end method

.method public static d()LS3/a$a;
    .locals 1

    .line 1
    new-instance v0, LS3/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, LS3/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a(LI3/i;LG3/j;)LS3/c$b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LS3/a;->a:Ljava/util/Set;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object p1, LS3/c$b;->b:LS3/c$b;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    iget-object p2, p0, LS3/a;->b:[LS3/a$c;

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    array-length v0, p2

    .line 23
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-ge v1, v0, :cond_2

    .line 25
    .line 26
    aget-object v2, p2, v1

    .line 27
    .line 28
    invoke-virtual {v2, p1}, LS3/a$c;->a(Ljava/lang/Class;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    sget-object p1, LS3/c$b;->a:LS3/c$b;

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 41
    .line 42
    return-object p1
.end method

.method public b(LI3/i;LG3/j;Ljava/lang/String;)LS3/c$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "Ljava/lang/String;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LS3/a;->c:[LS3/a$b;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    array-length p2, p1

    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    if-ge v0, p2, :cond_1

    .line 8
    .line 9
    aget-object v1, p1, v0

    .line 10
    .line 11
    invoke-virtual {v1, p3}, LS3/a$b;->a(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object p1, LS3/c$b;->a:LS3/c$b;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 24
    .line 25
    return-object p1
.end method

.method public c(LI3/i;LG3/j;LG3/j;)LS3/c$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LS3/a;->d:[LS3/a$c;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p3}, LG3/j;->g()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p2, p0, LS3/a;->d:[LS3/a$c;

    .line 10
    .line 11
    array-length p3, p2

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-ge v0, p3, :cond_1

    .line 14
    .line 15
    aget-object v1, p2, v0

    .line 16
    .line 17
    invoke-virtual {v1, p1}, LS3/a$c;->a(Ljava/lang/Class;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object p1, LS3/c$b;->a:LS3/c$b;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 30
    .line 31
    return-object p1
.end method
