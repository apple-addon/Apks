.class public final LOi/m;
.super LOi/c;
.source "MusicApp"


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
.field public final g:Ltj/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LOi/m;

    .line 4
    .line 5
    const-string v2, "allValueArguments"

    .line 6
    .line 7
    const-string v3, "getAllValueArguments()Ljava/util/Map;"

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
    sput-object v1, LOi/m;->h:[Lvi/l;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(LUi/a;LQi/i;)V
    .locals 1

    .line 1
    const-string v0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "c"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LBi/s$a;->t:Ldj/c;

    .line 12
    .line 13
    invoke-direct {p0, p2, p1, v0}, LOi/c;-><init>(LQi/i;LUi/a;Ldj/c;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p2, LQi/i;->a:LQi/c;

    .line 17
    .line 18
    iget-object p1, p1, LQi/c;->a:Ltj/c;

    .line 19
    .line 20
    new-instance p2, LOi/l;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-direct {p2, p0, v0}, LOi/l;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v0, Ltj/c$h;

    .line 30
    .line 31
    invoke-direct {v0, p1, p2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, LOi/m;->g:Ltj/i;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ldj/f;",
            "Lij/g<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LOi/m;->h:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LOi/m;->g:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Map;

    .line 13
    .line 14
    return-object p0
.end method
