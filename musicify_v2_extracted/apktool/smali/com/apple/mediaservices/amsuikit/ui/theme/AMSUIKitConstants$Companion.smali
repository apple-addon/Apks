.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;",
        "default",
        "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final default(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;
    .locals 2

    .line 1
    const p0, -0x473b887e

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Landroid/content/res/Configuration;

    .line 14
    .line 15
    iget p0, p0, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 16
    .line 17
    const/16 p2, 0x2d8

    .line 18
    .line 19
    if-lt p0, p2, :cond_0

    .line 20
    .line 21
    new-instance p0, Lkotlin/Pair;

    .line 22
    .line 23
    const/16 p2, 0x58

    .line 24
    .line 25
    int-to-float p2, p2

    .line 26
    new-instance v0, LO1/f;

    .line 27
    .line 28
    invoke-direct {v0, p2}, LO1/f;-><init>(F)V

    .line 29
    .line 30
    .line 31
    const/16 p2, 0x38

    .line 32
    .line 33
    int-to-float p2, p2

    .line 34
    new-instance v1, LO1/f;

    .line 35
    .line 36
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/16 p2, 0x19e

    .line 44
    .line 45
    const/16 v0, 0x10

    .line 46
    .line 47
    if-lt p0, p2, :cond_1

    .line 48
    .line 49
    new-instance p0, Lkotlin/Pair;

    .line 50
    .line 51
    const/16 p2, 0x2c

    .line 52
    .line 53
    int-to-float p2, p2

    .line 54
    new-instance v1, LO1/f;

    .line 55
    .line 56
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 57
    .line 58
    .line 59
    int-to-float p2, v0

    .line 60
    new-instance v0, LO1/f;

    .line 61
    .line 62
    invoke-direct {v0, p2}, LO1/f;-><init>(F)V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    const/16 p2, 0x177

    .line 70
    .line 71
    if-lt p0, p2, :cond_2

    .line 72
    .line 73
    new-instance p0, Lkotlin/Pair;

    .line 74
    .line 75
    const/16 p2, 0x18

    .line 76
    .line 77
    int-to-float p2, p2

    .line 78
    new-instance v1, LO1/f;

    .line 79
    .line 80
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 81
    .line 82
    .line 83
    int-to-float p2, v0

    .line 84
    new-instance v0, LO1/f;

    .line 85
    .line 86
    invoke-direct {v0, p2}, LO1/f;-><init>(F)V

    .line 87
    .line 88
    .line 89
    invoke-direct {p0, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance p0, Lkotlin/Pair;

    .line 94
    .line 95
    int-to-float p2, v0

    .line 96
    new-instance v0, LO1/f;

    .line 97
    .line 98
    invoke-direct {v0, p2}, LO1/f;-><init>(F)V

    .line 99
    .line 100
    .line 101
    new-instance v1, LO1/f;

    .line 102
    .line 103
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 104
    .line 105
    .line 106
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    invoke-virtual {p0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    check-cast p2, LO1/f;

    .line 114
    .line 115
    iget p2, p2, LO1/f;->a:F

    .line 116
    .line 117
    invoke-virtual {p0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    check-cast p0, LO1/f;

    .line 122
    .line 123
    iget p0, p0, LO1/f;->a:F

    .line 124
    .line 125
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 126
    .line 127
    const/4 v1, 0x0

    .line 128
    invoke-direct {v0, p2, p0, v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;-><init>(FFLkotlin/jvm/internal/g;)V

    .line 129
    .line 130
    .line 131
    invoke-interface {p1}, Lz0/n;->J()V

    .line 132
    .line 133
    .line 134
    return-object v0
.end method
