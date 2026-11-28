.class public final Lsa/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsa/l$a;,
        Lsa/l$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lsa/l$a;

.field public d:Lwc/b;

.field public final e:Lsa/d;

.field public final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/util/UUID;",
            "Loi/l<",
            "Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public g:Lsa/f;

.field public final h:LNj/O;

.field public final i:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsa/l;->a:Landroid/content/Context;

    .line 5
    .line 6
    const-class p1, Lsa/l;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lsa/l;->b:Ljava/lang/String;

    .line 13
    .line 14
    new-instance p1, Lsa/l$a;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lsa/l$a;-><init>(Lsa/l;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lsa/l;->c:Lsa/l$a;

    .line 20
    .line 21
    new-instance p1, Lsa/d;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p1, v0}, Lsa/d;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lsa/l;->e:Lsa/d;

    .line 28
    .line 29
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lsa/l;->f:Ljava/util/Map;

    .line 39
    .line 40
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 41
    .line 42
    sget-object p1, LXj/b;->b:LXj/b;

    .line 43
    .line 44
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Lsa/l$c;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, p0, v1}, Lsa/l$c;-><init>(Lsa/l;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x3

    .line 55
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lsa/l;->h:LNj/O;

    .line 60
    .line 61
    new-instance p1, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Lsa/l;->i:Ljava/util/ArrayList;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic c(Lsa/l;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/io/Serializable;
    .locals 2

    .line 1
    const/4 v0, 0x7

    .line 2
    sget-object v1, LHj/c;->SECONDS:LHj/c;

    .line 3
    .line 4
    invoke-static {v0, v1}, LGj/a;->u(ILHj/c;)J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    invoke-virtual {p0, p1, v0, v1, p2}, Lsa/l;->b(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;JLgi/c;)Ljava/io/Serializable;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "msg"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setUniqueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/google/protobuf/b;->writeDelimitedTo(Ljava/io/OutputStream;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lsa/l;->d:Lwc/b;

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string v0, "toByteArray(...)"

    .line 46
    .line 47
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0, p1}, Lwc/b;->a([B)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    const-string p0, "groupActivities"

    .line 55
    .line 56
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const/4 p0, 0x0

    .line 60
    throw p0
.end method

.method public final b(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;JLgi/c;)Ljava/io/Serializable;
    .locals 6

    .line 1
    instance-of v0, p4, Lsa/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lsa/m;

    .line 7
    .line 8
    iget v1, v0, Lsa/m;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lsa/m;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lsa/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lsa/m;-><init>(Lsa/l;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lsa/m;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lsa/m;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-wide p2, v0, Lsa/m;->c:J

    .line 37
    .line 38
    iget-object p1, v0, Lsa/m;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 39
    .line 40
    iget-object p0, v0, Lsa/m;->a:Lsa/l;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catch_0
    move-exception p4

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v2, v4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setUniqueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {p4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v2, v4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->setReplyIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    :try_start_1
    new-instance v4, Lsa/n;

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    invoke-direct {v4, v5, v2, p0, p4}, Lsa/n;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lsa/l;Ljava/util/UUID;)V

    .line 98
    .line 99
    .line 100
    iput-object p0, v0, Lsa/m;->a:Lsa/l;

    .line 101
    .line 102
    iput-object p1, v0, Lsa/m;->b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 103
    .line 104
    iput-wide p2, v0, Lsa/m;->c:J

    .line 105
    .line 106
    iput v3, v0, Lsa/m;->f:I

    .line 107
    .line 108
    invoke-static {p2, p3, v4, v0}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p4

    .line 112
    if-ne p4, v1, :cond_3

    .line 113
    .line 114
    return-object v1

    .line 115
    :cond_3
    :goto_1
    check-cast p4, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_0

    .line 116
    .line 117
    return-object p4

    .line 118
    :goto_2
    iget-object v0, p0, Lsa/l;->b:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getType()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {p2, p3}, LHj/a;->u(J)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/google/protobuf/a;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    iget-object p0, p0, Lsa/l;->g:Lsa/f;

    .line 134
    .line 135
    if-eqz p0, :cond_4

    .line 136
    .line 137
    invoke-virtual {p0}, Lsa/f;->c()V

    .line 138
    .line 139
    .line 140
    :cond_4
    throw p4
.end method
