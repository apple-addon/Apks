.class public LOi/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPi/g;


# static fields
.field public static final synthetic f:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ldj/c;

.field public final b:LEi/b0;

.field public final c:Ltj/i;

.field public final d:LUi/b;

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LOi/c;

    .line 4
    .line 5
    const-string v2, "type"

    .line 6
    .line 7
    const-string v3, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    new-array v1, v1, [Lvi/l;

    .line 21
    .line 22
    aput-object v0, v1, v4

    .line 23
    .line 24
    sput-object v1, LOi/c;->f:[Lvi/l;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(LQi/i;LUi/a;Ldj/c;)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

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
    iput-object p3, p0, LOi/c;->a:Ldj/c;

    .line 15
    .line 16
    iget-object p3, p1, LQi/i;->a:LQi/c;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    iget-object v0, p3, LQi/c;->j:LJi/k;

    .line 21
    .line 22
    invoke-virtual {v0, p2}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object v0, LEi/b0;->a:LEi/b0$a;

    .line 28
    .line 29
    :goto_0
    iput-object v0, p0, LOi/c;->b:LEi/b0;

    .line 30
    .line 31
    iget-object p3, p3, LQi/c;->a:Ltj/c;

    .line 32
    .line 33
    new-instance v0, LOi/b;

    .line 34
    .line 35
    invoke-direct {v0, p1, p0}, LOi/b;-><init>(LQi/i;LOi/c;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance p1, Ltj/c$h;

    .line 42
    .line 43
    invoke-direct {p1, p3, v0}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, LOi/c;->c:Ltj/i;

    .line 47
    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    invoke-interface {p2}, LUi/a;->getArguments()Ljava/util/ArrayList;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {p1}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, LUi/b;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/4 p1, 0x0

    .line 62
    :goto_1
    iput-object p1, p0, LOi/c;->d:LUi/b;

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    iput-boolean p1, p0, LOi/c;->e:Z

    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ldj/f;",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LOi/c;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public final c()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, LOi/c;->a:Ldj/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Luj/z;
    .locals 2

    .line 1
    sget-object v0, LOi/c;->f:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LOi/c;->c:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Luj/H;

    .line 13
    .line 14
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 0

    .line 1
    iget-object p0, p0, LOi/c;->b:LEi/b0;

    .line 2
    .line 3
    return-object p0
.end method
