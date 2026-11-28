.class public final Lׅ/j22;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/content/Context;

.field public final B:Lׅ/h22;

.field public final X:Lׅ/xz1;

.field public final x:Lׅ/xz1;

.field public final y:Lׅ/ka1;

.field public volatile А:Z

.field public final В:Ljava/lang/String;

.field public final К:Lׅ/ev0;

.field public final Х:Ljava/lang/Object;

.field public final у:Lׅ/xz1;

.field public final х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/h22;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lׅ/X;

    .line 7
    .line 8
    const/16 v2, 0x10

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Lׅ/h22;->В:Lׅ/X;

    .line 14
    .line 15
    new-instance v1, Lׅ/yu1;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, v0, Lׅ/h22;->B:Lׅ/yu1;

    .line 21
    .line 22
    new-instance v1, Lׅ/h22;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v2, v0, Lׅ/h22;->В:Lׅ/X;

    .line 28
    .line 29
    iput-object v2, v1, Lׅ/h22;->В:Lׅ/X;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/h22;->B:Lׅ/yu1;

    .line 32
    .line 33
    iput-object v0, v1, Lׅ/h22;->B:Lׅ/yu1;

    .line 34
    .line 35
    const-string v0, "context"

    .line 36
    .line 37
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v0, "ru.rustore.sdk.pay"

    .line 44
    .line 45
    iput-object v0, p0, Lׅ/j22;->В:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v1, p0, Lׅ/j22;->B:Lׅ/h22;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lׅ/j22;->A:Landroid/content/Context;

    .line 54
    .line 55
    new-instance v0, Lׅ/i22;

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-direct {v0, p0, v1}, Lׅ/i22;-><init>(Lׅ/j22;I)V

    .line 59
    .line 60
    .line 61
    sget-object v1, Lkotlin/LazyThreadSafetyMode;->PUBLICATION:Lkotlin/LazyThreadSafetyMode;

    .line 62
    .line 63
    invoke-static {v1, v0}, Lkotlin/LazyKt;->B(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lׅ/j22;->х:Ljava/lang/Object;

    .line 68
    .line 69
    new-instance v0, Lׅ/i22;

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-direct {v0, p0, v2}, Lׅ/i22;-><init>(Lׅ/j22;I)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v0}, Lkotlin/LazyKt;->B(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Lׅ/j22;->Х:Ljava/lang/Object;

    .line 80
    .line 81
    new-instance v0, Lׅ/xz1;

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    invoke-direct {v0, v1}, Lׅ/xz1;-><init>(I)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lׅ/j22;->X:Lׅ/xz1;

    .line 88
    .line 89
    new-instance v0, Lׅ/xz1;

    .line 90
    .line 91
    invoke-direct {v0, p1}, Lׅ/xz1;-><init>(Landroid/content/Context;)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lׅ/j22;->x:Lׅ/xz1;

    .line 95
    .line 96
    new-instance v0, Lׅ/ka1;

    .line 97
    .line 98
    const/16 v1, 0xa

    .line 99
    .line 100
    invoke-direct {v0, p1, v1}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lׅ/j22;->y:Lׅ/ka1;

    .line 104
    .line 105
    new-instance v0, Lׅ/xz1;

    .line 106
    .line 107
    const/4 v1, 0x4

    .line 108
    invoke-direct {v0, v1}, Lׅ/xz1;-><init>(I)V

    .line 109
    .line 110
    .line 111
    iput-object v0, p0, Lׅ/j22;->у:Lׅ/xz1;

    .line 112
    .line 113
    new-instance v0, Lׅ/ev0;

    .line 114
    .line 115
    invoke-direct {v0, p1}, Lׅ/ev0;-><init>(Landroid/content/Context;)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lׅ/j22;->К:Lׅ/ev0;

    .line 119
    .line 120
    return-void
.end method


# virtual methods
.method public final В()Lׅ/k22;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j22;->х:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/k22;

    .line 8
    .line 9
    return-object v0
.end method
