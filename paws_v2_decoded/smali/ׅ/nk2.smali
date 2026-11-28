.class public final Lׅ/nk2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/yl2;


# static fields
.field public static final A:Lׅ/nk2;

.field public static final B:Lׅ/nk2;

.field public static final X:Lׅ/nk2;

.field public static final x:Lׅ/nk2;

.field public static final y:Lׅ/nk2;

.field public static final А:Lׅ/nk2;

.field public static final Х:Lׅ/nk2;

.field public static final х:Lׅ/nk2;


# instance fields
.field public final synthetic В:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/nk2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/nk2;->B:Lׅ/nk2;

    .line 8
    .line 9
    new-instance v0, Lׅ/nk2;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/nk2;->А:Lׅ/nk2;

    .line 16
    .line 17
    new-instance v0, Lׅ/nk2;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/nk2;->A:Lׅ/nk2;

    .line 24
    .line 25
    new-instance v0, Lׅ/nk2;

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lׅ/nk2;->х:Lׅ/nk2;

    .line 32
    .line 33
    new-instance v0, Lׅ/nk2;

    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lׅ/nk2;->Х:Lׅ/nk2;

    .line 40
    .line 41
    new-instance v0, Lׅ/nk2;

    .line 42
    .line 43
    const/4 v1, 0x5

    .line 44
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lׅ/nk2;->X:Lׅ/nk2;

    .line 48
    .line 49
    new-instance v0, Lׅ/nk2;

    .line 50
    .line 51
    const/4 v1, 0x6

    .line 52
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/nk2;->x:Lׅ/nk2;

    .line 56
    .line 57
    new-instance v0, Lׅ/nk2;

    .line 58
    .line 59
    const/4 v1, 0x7

    .line 60
    invoke-direct {v0, v1}, Lׅ/nk2;-><init>(I)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lׅ/nk2;->y:Lׅ/nk2;

    .line 64
    .line 65
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/nk2;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final zza(I)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/nk2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    return v0

    .line 13
    :pswitch_0
    packed-switch p1, :pswitch_data_1

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    goto :goto_0

    .line 18
    :pswitch_1
    const/4 p1, 0x1

    .line 19
    :goto_0
    return p1

    .line 20
    :pswitch_2
    packed-switch p1, :pswitch_data_2

    .line 21
    .line 22
    .line 23
    :pswitch_3
    const/4 p1, 0x0

    .line 24
    goto :goto_1

    .line 25
    :pswitch_4
    const/4 p1, 0x1

    .line 26
    :goto_1
    return p1

    .line 27
    :pswitch_5
    const/4 v0, 0x1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    if-eq p1, v0, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    if-eq p1, v1, :cond_1

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    if-eq p1, v1, :cond_1

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    :cond_1
    return v0

    .line 40
    :pswitch_6
    const/4 v0, 0x1

    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    if-eq p1, v0, :cond_4

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    if-eq p1, v1, :cond_3

    .line 47
    .line 48
    const/4 v1, 0x3

    .line 49
    if-eq p1, v1, :cond_2

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    sget-object p1, Lׅ/ko2;->y:Lׅ/ko2;

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    sget-object p1, Lׅ/ko2;->x:Lׅ/ko2;

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    sget-object p1, Lׅ/ko2;->X:Lׅ/ko2;

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_5
    sget-object p1, Lׅ/ko2;->A:Lׅ/ko2;

    .line 63
    .line 64
    :goto_2
    if-eqz p1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    const/4 v0, 0x0

    .line 68
    :goto_3
    return v0

    .line 69
    :pswitch_7
    invoke-static {p1}, Lׅ/ho2;->В(I)Lׅ/ho2;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_7

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    goto :goto_4

    .line 77
    :cond_7
    const/4 p1, 0x0

    .line 78
    :goto_4
    return p1

    .line 79
    :pswitch_8
    packed-switch p1, :pswitch_data_3

    .line 80
    .line 81
    .line 82
    packed-switch p1, :pswitch_data_4

    .line 83
    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    goto :goto_5

    .line 87
    :pswitch_9
    const/4 p1, 0x1

    .line 88
    :goto_5
    return p1

    .line 89
    :pswitch_a
    packed-switch p1, :pswitch_data_5

    .line 90
    .line 91
    .line 92
    const/4 p1, 0x0

    .line 93
    goto :goto_6

    .line 94
    :pswitch_b
    const/4 p1, 0x1

    .line 95
    :goto_6
    return p1

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_2
        :pswitch_0
    .end packed-switch

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x16
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_b
        :pswitch_b
        :pswitch_b
        :pswitch_b
        :pswitch_b
        :pswitch_b
        :pswitch_b
        :pswitch_b
    .end packed-switch
.end method
