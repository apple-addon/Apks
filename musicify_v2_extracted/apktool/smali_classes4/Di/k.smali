.class public final LDi/k;
.super LBi/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LDi/k$a;,
        LDi/k$b;,
        LDi/k$c;
    }
.end annotation


# static fields
.field public static final synthetic h:[Lvi/l;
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
.field public f:LDi/i;

.field public final g:Ltj/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LDi/k;

    .line 4
    .line 5
    const-string v2, "customizer"

    .line 6
    .line 7
    const-string v3, "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"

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
    sput-object v1, LDi/k;->h:[Lvi/l;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Ltj/c;LDi/k$a;)V
    .locals 2

    .line 1
    const-string v0, "kind"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LBi/m;-><init>(Ltj/c;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, LDi/h;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, LDi/h;-><init>(LDi/k;Ltj/c;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Ltj/c$h;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, LDi/k;->g:Ltj/i;

    .line 20
    .line 21
    sget-object p1, LDi/k$c;->a:[I

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    aget p1, p1, p2

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    if-eq p1, p2, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    if-eq p1, v0, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x3

    .line 36
    if-ne p1, v0, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0, p2}, LBi/m;->c(Z)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p0, Lai/n;

    .line 43
    .line 44
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    invoke-virtual {p0, p1}, LBi/m;->c(Z)V

    .line 50
    .line 51
    .line 52
    :cond_2
    return-void
.end method


# virtual methods
.method public final L()LDi/t;
    .locals 2

    .line 1
    sget-object v0, LDi/k;->h:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LDi/k;->g:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LDi/t;

    .line 13
    .line 14
    return-object p0
.end method

.method public final d()LGi/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LDi/k;->L()LDi/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final m()Ljava/lang/Iterable;
    .locals 4

    .line 1
    invoke-super {p0}, LBi/m;->m()Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LDi/g;

    .line 6
    .line 7
    iget-object v2, p0, LBi/m;->d:Ltj/c;

    .line 8
    .line 9
    invoke-virtual {p0}, LBi/m;->l()LHi/N;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v3, "getBuiltInsModule(...)"

    .line 14
    .line 15
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2, p0}, LDi/g;-><init>(Ltj/c;LHi/N;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lbi/v;->t0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final q()LGi/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, LDi/k;->L()LDi/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
