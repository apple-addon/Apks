.class public final Le7/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/h$a;
    }
.end annotation


# instance fields
.field public final a:Lob/b;

.field public final b:Lob/b;


# direct methods
.method public constructor <init>(Lob/b;Lob/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/h;->a:Lob/b;

    .line 5
    .line 6
    iput-object p2, p0, Le7/h;->b:Lob/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;",
            "Lkotlin/coroutines/Continuation<",
            "-[B>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p2, p5, Le7/h$b;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p5

    .line 6
    check-cast p2, Le7/h$b;

    .line 7
    .line 8
    iget p3, p2, Le7/h$b;->c:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    and-int v1, p3, v0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sub-int/2addr p3, v0

    .line 17
    iput p3, p2, Le7/h$b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Le7/h$b;

    .line 21
    .line 22
    invoke-direct {p2, p0, p5}, Le7/h$b;-><init>(Le7/h;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, p2, Le7/h$b;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p2, Le7/h$b;->c:I

    .line 30
    .line 31
    const-string v1, "Empty signature"

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    if-eq v0, v3, :cond_2

    .line 38
    .line 39
    if-ne v0, v2, :cond_1

    .line 40
    .line 41
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object p3, Le7/h$a;->a:[I

    .line 61
    .line 62
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result p4

    .line 66
    aget p3, p3, p4

    .line 67
    .line 68
    if-eq p3, v3, :cond_7

    .line 69
    .line 70
    if-ne p3, v2, :cond_6

    .line 71
    .line 72
    iput v2, p2, Le7/h$b;->c:I

    .line 73
    .line 74
    iget-object p0, p0, Le7/h;->a:Lob/b;

    .line 75
    .line 76
    invoke-virtual {p0, p1, p2}, Lob/b;->b([BLgi/c;)Ljava/io/Serializable;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    if-ne p3, p5, :cond_4

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    check-cast p3, [B

    .line 84
    .line 85
    if-eqz p3, :cond_5

    .line 86
    .line 87
    return-object p3

    .line 88
    :cond_5
    new-instance p0, Ljava/lang/RuntimeException;

    .line 89
    .line 90
    invoke-direct {p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p0

    .line 94
    :cond_6
    new-instance p0, Lai/n;

    .line 95
    .line 96
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    :cond_7
    iput v3, p2, Le7/h$b;->c:I

    .line 101
    .line 102
    iget-object p0, p0, Le7/h;->b:Lob/b;

    .line 103
    .line 104
    invoke-virtual {p0, p1, p2}, Lob/b;->b([BLgi/c;)Ljava/io/Serializable;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    if-ne p3, p5, :cond_8

    .line 109
    .line 110
    :goto_2
    return-object p5

    .line 111
    :cond_8
    :goto_3
    check-cast p3, [B

    .line 112
    .line 113
    if-eqz p3, :cond_9

    .line 114
    .line 115
    return-object p3

    .line 116
    :cond_9
    new-instance p0, Ljava/lang/RuntimeException;

    .line 117
    .line 118
    invoke-direct {p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p0
.end method
