.class public Lhd/g;
.super Lhd/a;
.source "SourceFile"

# interfaces
.implements Lid/g;
.implements Lid/b;
.implements Lid/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhd/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lhd/a<",
        "TT;>;",
        "Lid/g<",
        "TT;>;",
        "Lid/b;",
        "Lid/d<",
        "TT;",
        "Lhd/g$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Ljd/a;

    invoke-direct {v0}, Ljd/a;-><init>()V

    invoke-static {}, Ljd/d$c;->a()Ljd/d$c;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljd/a;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    invoke-direct {p0, v0}, Lhd/a;-><init>(Ljd/e;)V

    return-void
.end method

.method public constructor <init>(Ljd/e;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lhd/a;-><init>(Ljd/e;)V

    return-void
.end method

.method public constructor <init>(Lkd/a;)V
    .locals 2

    .line 2
    new-instance v0, Ljd/a;

    invoke-direct {v0}, Ljd/a;-><init>()V

    invoke-static {}, Ljd/d$c;->a()Ljd/d$c;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljd/a;->f(Ljd/d;)Ljd/e;

    move-result-object v0

    invoke-interface {v0, p1}, Ljd/e;->a(Lkd/a;)Ljd/a;

    move-result-object p1

    invoke-direct {p0, p1}, Lhd/a;-><init>(Ljd/e;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Lhd/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lhd/d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lhd/a;->g(Ljava/lang/Object;)Lhd/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    invoke-interface {p1}, Lhd/d;->execute()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-object p1

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    :try_start_1
    new-instance v1, Lkd/e;

    .line 11
    .line 12
    invoke-direct {v1}, Lkd/e;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "Error during publication of message"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lkd/e;->i(Ljava/lang/String;)Lkd/e;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Lkd/e;->f(Ljava/lang/Throwable;)Lkd/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lkd/e;->j(Lhd/d;)Lkd/e;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Lhd/a;->j(Lkd/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 30
    .line 31
    .line 32
    :catchall_1
    return-object p1
.end method

.method public k(Ljava/lang/Object;)Lhd/g$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lhd/g<",
            "TT;>.a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lhd/g$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lhd/g$a;-><init>(Lhd/g;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic post(Ljava/lang/Object;)Lld/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lhd/g;->k(Ljava/lang/Object;)Lhd/g$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
