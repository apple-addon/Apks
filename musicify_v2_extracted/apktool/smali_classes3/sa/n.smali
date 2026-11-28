.class public final Lsa/n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.remoteclient.transport.ProtoTransport$sendWithReply-8Mi8wO0$$inlined$suspendCoroutineWithTimeout-KLykuaI$1"
    f = "ProtoTransport.kt"
    l = {
        0x33
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

.field public final synthetic c:Lsa/l;

.field public final synthetic d:Ljava/util/UUID;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/l;Ljava/util/UUID;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lsa/n;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 2
    .line 3
    iput-object p3, p0, Lsa/n;->c:Lsa/l;

    .line 4
    .line 5
    iput-object p4, p0, Lsa/n;->d:Ljava/util/UUID;

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lsa/n;

    .line 2
    .line 3
    iget-object v0, p0, Lsa/n;->c:Lsa/l;

    .line 4
    .line 5
    iget-object v1, p0, Lsa/n;->d:Ljava/util/UUID;

    .line 6
    .line 7
    iget-object p0, p0, Lsa/n;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 8
    .line 9
    invoke-direct {p1, p2, p0, v0, v1}, Lsa/n;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/l;Ljava/util/UUID;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lsa/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lsa/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lsa/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lsa/n;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput v2, p0, Lsa/n;->a:I

    .line 26
    .line 27
    new-instance p1, LNj/l;

    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-direct {p1, v2, v1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, LNj/l;->s()V

    .line 37
    .line 38
    .line 39
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lsa/n;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Lcom/google/protobuf/b;->writeDelimitedTo(Ljava/io/OutputStream;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lsa/n;->c:Lsa/l;

    .line 50
    .line 51
    monitor-enter v2

    .line 52
    :try_start_0
    iget-object v3, p0, Lsa/n;->c:Lsa/l;

    .line 53
    .line 54
    iget-object v3, v3, Lsa/l;->f:Ljava/util/Map;

    .line 55
    .line 56
    const-string v4, "access$getWaitingReply$p(...)"

    .line 57
    .line 58
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v4, LEi/G;

    .line 62
    .line 63
    const/4 v5, 0x4

    .line 64
    invoke-direct {v4, p1, v5}, LEi/G;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    iget-object v5, p0, Lsa/n;->d:Ljava/util/UUID;

    .line 68
    .line 69
    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    monitor-exit v2

    .line 75
    iget-object p0, p0, Lsa/n;->c:Lsa/l;

    .line 76
    .line 77
    iget-object p0, p0, Lsa/l;->d:Lwc/b;

    .line 78
    .line 79
    if-eqz p0, :cond_3

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v2, "toByteArray(...)"

    .line 86
    .line 87
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p0, v1}, Lwc/b;->a([B)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, v0, :cond_2

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_2
    return-object p0

    .line 101
    :cond_3
    const-string p0, "groupActivities"

    .line 102
    .line 103
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x0

    .line 107
    throw p0

    .line 108
    :catchall_0
    move-exception p0

    .line 109
    monitor-exit v2

    .line 110
    throw p0
.end method
