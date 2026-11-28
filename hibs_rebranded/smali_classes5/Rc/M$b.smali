.class public final LRc/M$b;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LRc/M;->a(Ljc/g;Ljc/g;Z)Ljc/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/p<",
        "Ljc/g;",
        "Ljc/g$b;",
        "Ljc/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lzc/l0$h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzc/l0$h<",
            "Ljc/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lzc/l0$h;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzc/l0$h<",
            "Ljc/g;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LRc/M$b;->a:Lzc/l0$h;

    .line 2
    .line 3
    iput-boolean p2, p0, LRc/M$b;->b:Z

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(Ljc/g;Ljc/g$b;)Ljc/g;
    .locals 4
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/g$b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    instance-of v0, p2, LRc/K;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, LRc/M$b;->a:Lzc/l0$h;

    .line 11
    .line 12
    iget-object v0, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljc/g;

    .line 15
    .line 16
    invoke-interface {p2}, Ljc/g$b;->getKey()Ljc/g$c;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljc/g;->g(Ljc/g$c;)Ljc/g$b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    iget-boolean v0, p0, LRc/M$b;->b:Z

    .line 27
    .line 28
    check-cast p2, LRc/K;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {p2}, LRc/K;->i0()LRc/K;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    :cond_1
    invoke-interface {p1, p2}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    iget-object v1, p0, LRc/M$b;->a:Lzc/l0$h;

    .line 42
    .line 43
    iget-object v2, v1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Ljc/g;

    .line 46
    .line 47
    invoke-interface {p2}, Ljc/g$b;->getKey()Ljc/g$c;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v2, v3}, Ljc/g;->f(Ljc/g$c;)Ljc/g;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iput-object v2, v1, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p2, LRc/K;

    .line 58
    .line 59
    invoke-interface {p2, v0}, LRc/K;->s(Ljc/g$b;)Ljc/g;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-interface {p1, p2}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljc/g;

    .line 2
    .line 3
    check-cast p2, Ljc/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LRc/M$b;->c(Ljc/g;Ljc/g$b;)Ljc/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
