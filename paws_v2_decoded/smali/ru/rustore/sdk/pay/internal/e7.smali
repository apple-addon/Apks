.class public final Lru/rustore/sdk/pay/internal/e7;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/e4;

.field public final b:Lru/rustore/sdk/pay/internal/d7;

.field public final c:Lru/rustore/sdk/pay/internal/c7;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/e4;Lru/rustore/sdk/pay/internal/d7;Lru/rustore/sdk/pay/internal/c7;)V
    .locals 1

    .line 1
    const-string v0, "certificateErrorMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fallbackHostProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "fallbackHostDataSource"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/e7;->a:Lru/rustore/sdk/pay/internal/e4;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/e7;->b:Lru/rustore/sdk/pay/internal/d7;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/e7;->c:Lru/rustore/sdk/pay/internal/c7;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/pay/internal/n9;
    .locals 4

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/e7;->c:Lru/rustore/sdk/pay/internal/c7;

    .line 12
    .line 13
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/c7;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/e7;->b:Lru/rustore/sdk/pay/internal/d7;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/d7;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lru/rustore/sdk/pay/internal/n9;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_0
    :try_start_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lru/rustore/sdk/pay/internal/n9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    return-object v0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/e7;->a:Lru/rustore/sdk/pay/internal/e4;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    move-object v2, v0

    .line 49
    :goto_0
    if-eqz v2, :cond_4

    .line 50
    .line 51
    const/16 v3, 0xa

    .line 52
    .line 53
    if-ge v1, v3, :cond_4

    .line 54
    .line 55
    instance-of v3, v2, Ljavax/net/ssl/SSLHandshakeException;

    .line 56
    .line 57
    if-nez v3, :cond_3

    .line 58
    .line 59
    instance-of v3, v2, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 60
    .line 61
    if-nez v3, :cond_3

    .line 62
    .line 63
    instance-of v3, v2, Ljava/security/cert/CertificateException;

    .line 64
    .line 65
    if-nez v3, :cond_3

    .line 66
    .line 67
    instance-of v3, v2, Ljava/security/cert/CertPathValidatorException;

    .line 68
    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    if-ne v3, v2, :cond_2

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 80
    .line 81
    move-object v2, v3

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    :goto_1
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/e7;->b:Lru/rustore/sdk/pay/internal/d7;

    .line 84
    .line 85
    invoke-virtual {v1, p1}, Lru/rustore/sdk/pay/internal/d7;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_4

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :goto_2
    const/4 v1, 0x0

    .line 97
    :goto_3
    if-eqz v1, :cond_5

    .line 98
    .line 99
    :try_start_1
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Lru/rustore/sdk/pay/internal/n9;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    .line 105
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/e7;->c:Lru/rustore/sdk/pay/internal/c7;

    .line 106
    .line 107
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/c7;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 108
    .line 109
    const/4 v0, 0x1

    .line 110
    invoke-virtual {p2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 111
    .line 112
    .line 113
    return-object p1

    .line 114
    :catchall_1
    move-exception p1

    .line 115
    invoke-static {v0, p1}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    throw v0

    .line 119
    :cond_5
    throw v0
.end method
