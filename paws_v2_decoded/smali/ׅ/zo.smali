.class public final Lׅ/zo;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final A:Lׅ/zo;

.field public static final K:Lׅ/zo;

.field public static final X:Lׅ/zo;

.field public static final x:Lׅ/zo;

.field public static final y:Lׅ/zo;


# instance fields
.field public final synthetic B:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zo;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Lׅ/zo;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/zo;->A:Lׅ/zo;

    .line 9
    .line 10
    new-instance v0, Lׅ/zo;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v0, v1, v2}, Lׅ/zo;-><init>(II)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/zo;->X:Lׅ/zo;

    .line 17
    .line 18
    new-instance v0, Lׅ/zo;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-direct {v0, v1, v2}, Lׅ/zo;-><init>(II)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lׅ/zo;->x:Lׅ/zo;

    .line 25
    .line 26
    new-instance v0, Lׅ/zo;

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    invoke-direct {v0, v1, v2}, Lׅ/zo;-><init>(II)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lׅ/zo;->y:Lׅ/zo;

    .line 33
    .line 34
    new-instance v0, Lׅ/zo;

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v2}, Lׅ/zo;-><init>(II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lׅ/zo;->K:Lׅ/zo;

    .line 41
    .line 42
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/zo;->B:I

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/zo;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    .line 7
    .line 8
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :pswitch_0
    check-cast p1, Lׅ/c12;

    .line 16
    .line 17
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 18
    .line 19
    return-object p1

    .line 20
    :pswitch_1
    check-cast p1, Lׅ/x02;

    .line 21
    .line 22
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    instance-of p1, p2, Lׅ/x02;

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    move-object p1, p2

    .line 32
    check-cast p1, Lׅ/x02;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    :goto_0
    return-object p1

    .line 37
    :pswitch_2
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 38
    .line 39
    instance-of v0, p2, Lׅ/x02;

    .line 40
    .line 41
    if-eqz v0, :cond_5

    .line 42
    .line 43
    instance-of v0, p1, Ljava/lang/Integer;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    check-cast p1, Ljava/lang/Integer;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 p1, 0x0

    .line 51
    :goto_1
    const/4 v0, 0x1

    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    const/4 p1, 0x1

    .line 60
    :goto_2
    if-nez p1, :cond_4

    .line 61
    .line 62
    move-object p1, p2

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    add-int/2addr p1, v0

    .line 65
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :cond_5
    :goto_3
    return-object p1

    .line 70
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 76
    .line 77
    return-object p1

    .line 78
    :pswitch_4
    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    .line 79
    .line 80
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 81
    .line 82
    invoke-interface {p1, p2}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
