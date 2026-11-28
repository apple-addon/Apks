.class public final Lׅ/u62;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:I


# instance fields
.field public final В:Lׅ/xf0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Lׅ/p31;->о:I

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x7

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x6

    .line 10
    :goto_0
    sput v0, Lׅ/u62;->B:I

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/xf0;

    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lׅ/xf0;-><init>(II)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lׅ/u62;->В:Lׅ/xf0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final B(I)Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/u62;->В:Lׅ/xf0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1}, Lׅ/xf0;->B(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lׅ/tz0;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/tz0;->В()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroid/view/View;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    return-object v1
.end method

.method public final А(Landroid/view/View;I)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/u62;->В:Lׅ/xf0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p2, v1}, Lׅ/xf0;->B(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    check-cast v2, Lׅ/tz0;

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    new-instance v2, Lׅ/tz0;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput v4, v2, Lׅ/tz0;->А:I

    .line 20
    .line 21
    iput v4, v2, Lׅ/tz0;->A:I

    .line 22
    .line 23
    sget v4, Lׅ/u62;->B:I

    .line 24
    .line 25
    shl-int v4, v3, v4

    .line 26
    .line 27
    iput v4, v2, Lׅ/tz0;->Х:I

    .line 28
    .line 29
    add-int/lit8 v5, v4, -0x1

    .line 30
    .line 31
    iput v5, v2, Lׅ/tz0;->х:I

    .line 32
    .line 33
    new-array v5, v4, [Ljava/lang/Object;

    .line 34
    .line 35
    iput-object v5, v2, Lׅ/tz0;->В:[Ljava/lang/Object;

    .line 36
    .line 37
    iput v4, v2, Lׅ/tz0;->B:I

    .line 38
    .line 39
    invoke-virtual {v0, p2, v2}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget p2, v2, Lׅ/tz0;->B:I

    .line 44
    .line 45
    if-gtz p2, :cond_1

    .line 46
    .line 47
    return v4

    .line 48
    :cond_1
    :goto_0
    iget-object p2, v2, Lׅ/tz0;->В:[Ljava/lang/Object;

    .line 49
    .line 50
    iget v0, v2, Lׅ/tz0;->х:I

    .line 51
    .line 52
    iget v4, v2, Lׅ/tz0;->B:I

    .line 53
    .line 54
    if-gtz v4, :cond_3

    .line 55
    .line 56
    invoke-virtual {v2}, Lׅ/tz0;->В()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iget v4, v2, Lׅ/tz0;->B:I

    .line 61
    .line 62
    if-lez v4, :cond_2

    .line 63
    .line 64
    iget v5, v2, Lׅ/tz0;->A:I

    .line 65
    .line 66
    add-int/lit8 v6, v5, 0x1

    .line 67
    .line 68
    iput v6, v2, Lׅ/tz0;->A:I

    .line 69
    .line 70
    and-int/2addr v0, v5

    .line 71
    aput-object p1, p2, v0

    .line 72
    .line 73
    sub-int/2addr v4, v3

    .line 74
    iput v4, v2, Lׅ/tz0;->B:I

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 78
    .line 79
    new-instance v0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    const-string v1, "Can\'t queue item="

    .line 82
    .line 83
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p2

    .line 97
    :cond_3
    iget v5, v2, Lׅ/tz0;->A:I

    .line 98
    .line 99
    add-int/lit8 v6, v5, 0x1

    .line 100
    .line 101
    iput v6, v2, Lׅ/tz0;->A:I

    .line 102
    .line 103
    and-int/2addr v0, v5

    .line 104
    aput-object p1, p2, v0

    .line 105
    .line 106
    sub-int/2addr v4, v3

    .line 107
    iput v4, v2, Lׅ/tz0;->B:I

    .line 108
    .line 109
    :goto_1
    check-cast v1, Landroid/view/View;

    .line 110
    .line 111
    return v3
.end method

.method public final В(Landroid/view/View;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/t62;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lׅ/t62;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lׅ/t62;->a(Lׅ/u62;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const v0, 0x7f0d01d5

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
