.class public final LQi/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQi/k;


# instance fields
.field public final a:LQi/i;

.field public final b:LEi/l;

.field public final c:I

.field public final d:Ljava/util/LinkedHashMap;

.field public final e:Ltj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/h<",
            "LUi/x;",
            "LRi/V;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LQi/i;LEi/l;LUi/y;I)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterOwner"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LQi/j;->a:LQi/i;

    .line 15
    .line 16
    iput-object p2, p0, LQi/j;->b:LEi/l;

    .line 17
    .line 18
    iput p4, p0, LQi/j;->c:I

    .line 19
    .line 20
    invoke-interface {p3}, LUi/y;->getTypeParameters()Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 25
    .line 26
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 p3, 0x0

    .line 34
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result p4

    .line 38
    if-eqz p4, :cond_0

    .line 39
    .line 40
    add-int/lit8 p4, p3, 0x1

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    invoke-interface {p2, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move p3, p4

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iput-object p2, p0, LQi/j;->d:Ljava/util/LinkedHashMap;

    .line 56
    .line 57
    iget-object p1, p0, LQi/j;->a:LQi/i;

    .line 58
    .line 59
    iget-object p1, p1, LQi/i;->a:LQi/c;

    .line 60
    .line 61
    iget-object p1, p1, LQi/c;->a:Ltj/c;

    .line 62
    .line 63
    new-instance p2, LHi/a;

    .line 64
    .line 65
    const/4 p3, 0x1

    .line 66
    invoke-direct {p2, p0, p3}, LHi/a;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p2}, Ltj/c;->f(Loi/l;)Ltj/c$j;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, LQi/j;->e:Ltj/h;

    .line 74
    .line 75
    return-void
.end method


# virtual methods
.method public final a(LUi/x;)LEi/g0;
    .locals 1

    .line 1
    const-string v0, "javaTypeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQi/j;->e:Ltj/h;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LRi/V;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    iget-object p0, p0, LQi/j;->a:LQi/i;

    .line 18
    .line 19
    iget-object p0, p0, LQi/i;->b:LQi/k;

    .line 20
    .line 21
    invoke-interface {p0, p1}, LQi/k;->a(LUi/x;)LEi/g0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
