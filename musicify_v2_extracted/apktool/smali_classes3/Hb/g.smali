.class public final synthetic LHb/g;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/q<",
        "Lcom/apple/android/music/storeapi/modelprivate/Request;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Ljava/util/List<",
        "+",
        "Lxb/d;",
        ">;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LHb/g;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LHb/g;

    .line 2
    .line 3
    const-string v4, "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z"

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    const/4 v1, 0x3

    .line 7
    const-class v2, LHb/h;

    .line 8
    .line 9
    const-string v3, "shouldRetry"

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LHb/g;->a:LHb/g;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 4
    .line 5
    check-cast p3, Ljava/util/List;

    .line 6
    .line 7
    const-string p0, "p0"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p0, "p1"

    .line 13
    .line 14
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p0, "p2"

    .line 18
    .line 19
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p3, Ljava/lang/Iterable;

    .line 23
    .line 24
    instance-of p0, p3, Ljava/util/Collection;

    .line 25
    .line 26
    const/4 p2, 0x1

    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    move-object p0, p3

    .line 31
    check-cast p0, Ljava/util/Collection;

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    :cond_0
    move p0, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    if-eqz p3, :cond_0

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    check-cast p3, Lxb/d;

    .line 56
    .line 57
    invoke-interface {p3}, Lxb/d;->type()Lxb/d$c;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    sget-object v1, Lxb/d$c;->SetStoreFront:Lxb/d$c;

    .line 62
    .line 63
    if-ne p3, v1, :cond_2

    .line 64
    .line 65
    move p0, p2

    .line 66
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getMethod()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Head:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 71
    .line 72
    if-ne p3, v1, :cond_3

    .line 73
    .line 74
    move p3, p2

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    move p3, v0

    .line 77
    :goto_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Llb/b;->k()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-lez v2, :cond_4

    .line 92
    .line 93
    move-object v2, v1

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    const/4 v2, 0x0

    .line 96
    :goto_2
    if-eqz v2, :cond_5

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getParams()Ljava/util/Map;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const-string v3, "storefront"

    .line 103
    .line 104
    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    :cond_5
    sget-object v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 110
    .line 111
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 112
    .line 113
    .line 114
    if-eqz p3, :cond_6

    .line 115
    .line 116
    if-nez p0, :cond_6

    .line 117
    .line 118
    move p1, p2

    .line 119
    goto :goto_3

    .line 120
    :cond_6
    move p1, v0

    .line 121
    :goto_3
    if-nez p0, :cond_8

    .line 122
    .line 123
    if-eqz p1, :cond_7

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_7
    move p2, v0

    .line 127
    :cond_8
    :goto_4
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0
.end method
