.class public final LRi/z;
.super LHi/P;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRi/z$a;
    }
.end annotation


# static fields
.field public static final synthetic H:[Lvi/l;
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
.field public final g:LUi/t;

.field public final h:LQi/i;

.field public final j:Lcj/e;

.field public final k:Ltj/i;

.field public final l:LRi/e;

.field public final x:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/List<",
            "Ldj/c;",
            ">;>;"
        }
    .end annotation
.end field

.field public final y:LFi/g;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LRi/z;

    .line 4
    .line 5
    const-string v2, "binaryClasses"

    .line 6
    .line 7
    const-string v3, "getBinaryClasses$descriptors_jvm()Ljava/util/Map;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "partToFacade"

    .line 20
    .line 21
    const-string v5, "getPartToFacade()Ljava/util/HashMap;"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x2

    .line 28
    new-array v2, v2, [Lvi/l;

    .line 29
    .line 30
    aput-object v0, v2, v4

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    aput-object v1, v2, v0

    .line 34
    .line 35
    sput-object v2, LRi/z;->H:[Lvi/l;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(LQi/i;LUi/t;)V
    .locals 4

    .line 1
    const-string v0, "outerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LQi/i;->a:LQi/c;

    .line 7
    .line 8
    invoke-interface {p2}, LUi/t;->c()Ldj/c;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, v0, LQi/c;->o:LHi/N;

    .line 13
    .line 14
    invoke-direct {p0, v2, v1}, LHi/P;-><init>(LEi/D;Ldj/c;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, LRi/z;->g:LUi/t;

    .line 18
    .line 19
    const/4 v1, 0x6

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p1, p0, v2, v1}, LD1/c;->e(LQi/i;LEi/g;LUi/g;I)LQi/i;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LRi/z;->h:LQi/i;

    .line 26
    .line 27
    iget-object v0, v0, LQi/c;->d:LWi/m;

    .line 28
    .line 29
    invoke-virtual {v0}, LWi/m;->c()Lqj/l;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v0, v0, Lqj/l;->c:Lqj/m;

    .line 34
    .line 35
    invoke-static {v0}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, LRi/z;->j:Lcj/e;

    .line 40
    .line 41
    iget-object v0, p1, LQi/i;->a:LQi/c;

    .line 42
    .line 43
    iget-object v1, v0, LQi/c;->a:Ltj/c;

    .line 44
    .line 45
    new-instance v2, LRi/w;

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-direct {v2, p0, v3}, LRi/w;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    new-instance v3, Ltj/c$h;

    .line 55
    .line 56
    invoke-direct {v3, v1, v2}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 57
    .line 58
    .line 59
    iput-object v3, p0, LRi/z;->k:Ltj/i;

    .line 60
    .line 61
    new-instance v2, LRi/e;

    .line 62
    .line 63
    invoke-direct {v2, p1, p2, p0}, LRi/e;-><init>(LQi/i;LUi/t;LRi/z;)V

    .line 64
    .line 65
    .line 66
    iput-object v2, p0, LRi/z;->l:LRi/e;

    .line 67
    .line 68
    new-instance v2, LRi/x;

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    invoke-direct {v2, p0, v3}, LRi/x;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    new-instance v3, Ltj/d;

    .line 78
    .line 79
    invoke-direct {v3, v1, v2}, Ltj/c$h;-><init>(Ltj/c;Loi/a;)V

    .line 80
    .line 81
    .line 82
    iput-object v3, p0, LRi/z;->x:Ltj/i;

    .line 83
    .line 84
    iget-object v0, v0, LQi/c;->v:LNi/w;

    .line 85
    .line 86
    iget-boolean v0, v0, LNi/w;->c:Z

    .line 87
    .line 88
    if-eqz v0, :cond_0

    .line 89
    .line 90
    sget-object p1, LFi/g$a;->a:LFi/g$a$a;

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    invoke-static {p1, p2}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    :goto_0
    iput-object p1, p0, LRi/z;->y:LFi/g;

    .line 98
    .line 99
    new-instance p1, LRi/y;

    .line 100
    .line 101
    const/4 p2, 0x0

    .line 102
    invoke-direct {p1, p0, p2}, LRi/y;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p1}, Ltj/c;->c(Loi/a;)Ltj/c$h;

    .line 106
    .line 107
    .line 108
    return-void
.end method


# virtual methods
.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/z;->y:LFi/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 1

    .line 1
    new-instance v0, LWi/v;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LWi/v;-><init>(LRi/z;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final l()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/z;->l:LRi/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Lazy Java package fragment: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LHi/P;->e:Ldj/c;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " of module "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LRi/z;->h:LQi/i;

    .line 19
    .line 20
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 21
    .line 22
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method
