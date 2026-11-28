.class public final Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bag/BagService;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B)\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\n\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0004\u0010\rJ.\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0097@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J%\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001aH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010!\u001a\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "Lcom/apple/mediaservices/amskit/bindings/BagService;",
        "bag",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/BagService;)V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "",
        "profile",
        "profileVersion",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V",
        "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;",
        "expiredDataUsage",
        "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;",
        "autoUpdatePolicy",
        "",
        "permitPersistedData",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "createBag",
        "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "limitedToKeys",
        "LQj/g;",
        "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
        "addChangeObserver",
        "(Ljava/util/Set;)LQj/g;",
        "",
        "addInvalidatedObserver",
        "()LQj/g;",
        "Lcom/apple/mediaservices/amskit/bindings/BagService;",
        "getBag",
        "()Lcom/apple/mediaservices/amskit/bindings/BagService;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final bag:Lcom/apple/mediaservices/amskit/bindings/BagService;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V
    .locals 2

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profile"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profileVersion"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    .line 4
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v1, p4}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p4

    .line 5
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/BagService;-><init>(Lcom/apple/mediaservices/amskit/bindings/Session;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V

    .line 6
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/BagService;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/BagService;)V
    .locals 1

    const-string v0, "bag"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

    return-void
.end method


# virtual methods
.method public addChangeObserver(Ljava/util/Set;)LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LQj/g<",
            "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p0, v1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addChangeObserver$1;-><init>(Ljava/util/Set;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public addInvalidatedObserver()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;-><init>(Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public createBag(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;",
            "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;-><init>(Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;->label:I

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance p4, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;

    .line 53
    .line 54
    invoke-direct {p4}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;-><init>()V

    .line 55
    .line 56
    .line 57
    sget-object v2, Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;->INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$NotPermitted;

    .line 58
    .line 59
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;->notPermitted()Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    sget-object v2, Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$Permitted;->INSTANCE:Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$Permitted;

    .line 71
    .line 72
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;->permitted()Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    instance-of v2, p1, Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;

    .line 84
    .line 85
    if-eqz v2, :cond_b

    .line 86
    .line 87
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;

    .line 88
    .line 89
    check-cast p1, Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration;->getMaxExpirationDuration-UwyO8pc()J

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    sget p1, LHj/a;->d:I

    .line 96
    .line 97
    sget-object p1, LHj/c;->SECONDS:LHj/c;

    .line 98
    .line 99
    invoke-static {v4, v5, p1}, LHj/a;->t(JLHj/c;)J

    .line 100
    .line 101
    .line 102
    move-result-wide v4

    .line 103
    invoke-direct {v2, v4, v5}, Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;-><init>(J)V

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;->permittedWithMaxExpirationDuration(Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    :goto_1
    invoke-virtual {p4, p1}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;->expiredDataPermission(Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy$ExpiredDataPermission;)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;

    .line 111
    .line 112
    .line 113
    sget-object p1, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 114
    .line 115
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    aget p1, p1, p2

    .line 120
    .line 121
    const/4 p2, 0x2

    .line 122
    if-eq p1, v3, :cond_6

    .line 123
    .line 124
    if-ne p1, p2, :cond_5

    .line 125
    .line 126
    invoke-virtual {p4, v3}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;->mutability(I)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_5
    new-instance p0, Lai/n;

    .line 131
    .line 132
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 133
    .line 134
    .line 135
    throw p0

    .line 136
    :cond_6
    const/4 p1, 0x0

    .line 137
    invoke-virtual {p4, p1}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;->mutability(I)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;

    .line 138
    .line 139
    .line 140
    :goto_2
    if-eqz p3, :cond_7

    .line 141
    .line 142
    const/4 p2, 0x3

    .line 143
    :cond_7
    invoke-virtual {p4, p2}, Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;->permittedDataOrigin(I)Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 147
    .line 148
    invoke-virtual {p1, p4}, Lcom/apple/mediaservices/amskit/bindings/BagService;->getSynchronousBag(Lcom/apple/mediaservices/amskit/bindings/SynchronousBagPolicy;)Lcom/apple/mediaservices/amskit/bindings/IBagTask;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 153
    .line 154
    iput v3, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$createBag$1;->label:I

    .line 155
    .line 156
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p4

    .line 160
    if-ne p4, v1, :cond_8

    .line 161
    .line 162
    return-object v1

    .line 163
    :cond_8
    :goto_3
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 164
    .line 165
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 166
    .line 167
    if-eqz p0, :cond_9

    .line 168
    .line 169
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 170
    .line 171
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IBag;

    .line 176
    .line 177
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 178
    .line 179
    new-instance p2, Lcom/apple/mediaservices/amskit/bag/BagImpl;

    .line 180
    .line 181
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amskit/bag/BagImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/IBag;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    return-object p0

    .line 192
    :cond_9
    instance-of p0, p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 193
    .line 194
    if-eqz p0, :cond_a

    .line 195
    .line 196
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 197
    .line 198
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 203
    .line 204
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0

    .line 209
    :cond_a
    new-instance p0, Lai/n;

    .line 210
    .line 211
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 212
    .line 213
    .line 214
    throw p0

    .line 215
    :cond_b
    new-instance p0, Lai/n;

    .line 216
    .line 217
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 218
    .line 219
    .line 220
    throw p0
.end method

.method public final getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->bag:Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 2
    .line 3
    return-object p0
.end method
