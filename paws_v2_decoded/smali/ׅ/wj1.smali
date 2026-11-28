.class public final Lׅ/wj1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Z

.field public final B:Lׅ/qj1;

.field public X:Ljava/lang/Object;

.field public final x:Ljava/util/ArrayList;

.field public final А:Lׅ/ca1;

.field public final В:Lokhttp3/Address;

.field public Х:I

.field public final х:Ljava/util/List;


# direct methods
.method public constructor <init>(Lokhttp3/Address;Lׅ/qj1;Lׅ/ca1;Z)V
    .locals 4

    .line 1
    const-string v0, "address"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "routeDatabase"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/wj1;->В:Lokhttp3/Address;

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/wj1;->B:Lׅ/qj1;

    .line 17
    .line 18
    iput-object p3, p0, Lׅ/wj1;->А:Lׅ/ca1;

    .line 19
    .line 20
    iput-boolean p4, p0, Lׅ/wj1;->A:Z

    .line 21
    .line 22
    sget-object p2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 23
    .line 24
    iput-object p2, p0, Lׅ/wj1;->х:Ljava/util/List;

    .line 25
    .line 26
    iput-object p2, p0, Lׅ/wj1;->X:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance p2, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p2, p0, Lׅ/wj1;->x:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {p1}, Lokhttp3/Address;->url()Lokhttp3/HttpUrl;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1}, Lokhttp3/Address;->proxy()Ljava/net/Proxy;

    .line 40
    .line 41
    .line 42
    move-result-object p4

    .line 43
    iget-object v0, p3, Lׅ/ca1;->y:Lokhttp3/EventListener;

    .line 44
    .line 45
    invoke-virtual {v0, p3, p2}, Lokhttp3/EventListener;->proxySelectStart(Lokhttp3/Call;Lokhttp3/HttpUrl;)V

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz p4, :cond_0

    .line 50
    .line 51
    invoke-static {p4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-virtual {p2}, Lokhttp3/HttpUrl;->uri()Ljava/net/URI;

    .line 57
    .line 58
    .line 59
    move-result-object p4

    .line 60
    invoke-virtual {p4}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const/4 v3, 0x1

    .line 65
    if-nez v2, :cond_1

    .line 66
    .line 67
    new-array p1, v3, [Ljava/net/Proxy;

    .line 68
    .line 69
    sget-object p4, Ljava/net/Proxy;->NO_PROXY:Ljava/net/Proxy;

    .line 70
    .line 71
    aput-object p4, p1, v1

    .line 72
    .line 73
    invoke-static {p1}, Lׅ/vb2;->Н([Ljava/lang/Object;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    invoke-virtual {p1}, Lokhttp3/Address;->proxySelector()Ljava/net/ProxySelector;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1, p4}, Ljava/net/ProxySelector;->select(Ljava/net/URI;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result p4

    .line 92
    if-eqz p4, :cond_2

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    invoke-static {p1}, Lׅ/vb2;->K(Ljava/util/List;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    :goto_0
    new-array p1, v3, [Ljava/net/Proxy;

    .line 101
    .line 102
    sget-object p4, Ljava/net/Proxy;->NO_PROXY:Ljava/net/Proxy;

    .line 103
    .line 104
    aput-object p4, p1, v1

    .line 105
    .line 106
    invoke-static {p1}, Lׅ/vb2;->Н([Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    :goto_1
    iput-object p1, p0, Lׅ/wj1;->х:Ljava/util/List;

    .line 111
    .line 112
    iput v1, p0, Lׅ/wj1;->Х:I

    .line 113
    .line 114
    invoke-virtual {v0, p3, p2, p1}, Lokhttp3/EventListener;->proxySelectEnd(Lokhttp3/Call;Lokhttp3/HttpUrl;Ljava/util/List;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method


# virtual methods
.method public final В()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/wj1;->Х:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/wj1;->х:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/wj1;->x:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return v0
.end method
