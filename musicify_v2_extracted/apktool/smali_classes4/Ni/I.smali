.class public final LNi/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:LNi/I;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LNi/I;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LNi/I;->a:LNi/I;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LEi/b;

    .line 2
    .line 3
    const-string p0, "it"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, LBi/m;->A(LEi/k;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_5

    .line 13
    .line 14
    sget p0, LNi/g;->l:I

    .line 15
    .line 16
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sget-object v0, LNi/K;->e:Ljava/util/Set;

    .line 21
    .line 22
    invoke-interface {v0, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    const/4 v0, 0x0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object p0, LNi/f;->a:LNi/f;

    .line 31
    .line 32
    invoke-static {p1, p0}, Lkj/d;->b(LEi/b;Loi/l;)LEi/b;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_4

    .line 37
    .line 38
    invoke-static {p0}, LWi/y;->b(LEi/a;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-nez p0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    sget-object p1, LNi/K;->b:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    sget-object v0, LNi/K$b;->ONE_COLLECTION_PARAMETER:LNi/K$b;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    sget-object p1, LNi/K;->d:Ljava/util/LinkedHashMap;

    .line 57
    .line 58
    invoke-static {p0, p1}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, LNi/K$c;

    .line 63
    .line 64
    sget-object p1, LNi/K$c;->NULL:LNi/K$c;

    .line 65
    .line 66
    if-ne p0, p1, :cond_3

    .line 67
    .line 68
    sget-object v0, LNi/K$b;->OBJECT_PARAMETER_GENERIC:LNi/K$b;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    sget-object v0, LNi/K$b;->OBJECT_PARAMETER_NON_GENERIC:LNi/K$b;

    .line 72
    .line 73
    :cond_4
    :goto_0
    if-eqz v0, :cond_5

    .line 74
    .line 75
    const/4 p0, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_5
    const/4 p0, 0x0

    .line 78
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method
