.class public final Lk8/M0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/M0;->b(LN8/q;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/s<",
        "LS/A;",
        "LO1/f;",
        "Loi/a<",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN8/q;Ljava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lk8/M0$b;->a:Ljava/util/Set;

    .line 5
    .line 6
    iput-object p4, p0, Lk8/M0$b;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p1, p0, Lk8/M0$b;->c:LN8/q;

    .line 9
    .line 10
    iput-object p3, p0, Lk8/M0$b;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LS/A;

    .line 3
    .line 4
    check-cast p2, LO1/f;

    .line 5
    .line 6
    iget p1, p2, LO1/f;->a:F

    .line 7
    .line 8
    move-object v5, p3

    .line 9
    check-cast v5, Loi/a;

    .line 10
    .line 11
    move-object v7, p4

    .line 12
    check-cast v7, Lz0/n;

    .line 13
    .line 14
    check-cast p5, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    const-string p3, "$this$ModalBottomSheetDialog"

    .line 21
    .line 22
    invoke-static {v0, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p3, "requestDismiss"

    .line 26
    .line 27
    invoke-static {v5, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    and-int/lit8 p3, p2, 0x6

    .line 31
    .line 32
    if-nez p3, :cond_1

    .line 33
    .line 34
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    if-eqz p3, :cond_0

    .line 39
    .line 40
    const/4 p3, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p3, 0x2

    .line 43
    :goto_0
    or-int/2addr p3, p2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move p3, p2

    .line 46
    :goto_1
    and-int/lit8 p4, p2, 0x30

    .line 47
    .line 48
    if-nez p4, :cond_3

    .line 49
    .line 50
    invoke-interface {v7, p1}, Lz0/n;->d(F)Z

    .line 51
    .line 52
    .line 53
    move-result p4

    .line 54
    if-eqz p4, :cond_2

    .line 55
    .line 56
    const/16 p4, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 p4, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr p3, p4

    .line 62
    :cond_3
    and-int/lit16 p2, p2, 0x180

    .line 63
    .line 64
    if-nez p2, :cond_5

    .line 65
    .line 66
    invoke-interface {v7, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    const/16 p2, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/16 p2, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr p3, p2

    .line 78
    :cond_5
    and-int/lit16 p2, p3, 0x493

    .line 79
    .line 80
    const/16 p4, 0x492

    .line 81
    .line 82
    if-ne p2, p4, :cond_7

    .line 83
    .line 84
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-nez p2, :cond_6

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    invoke-interface {v7}, Lz0/n;->I()V

    .line 92
    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_7
    :goto_4
    new-instance v6, LO1/f;

    .line 96
    .line 97
    invoke-direct {v6, p1}, LO1/f;-><init>(F)V

    .line 98
    .line 99
    .line 100
    and-int/lit8 p1, p3, 0xe

    .line 101
    .line 102
    shl-int/lit8 p2, p3, 0x9

    .line 103
    .line 104
    const/high16 p4, 0x70000

    .line 105
    .line 106
    and-int/2addr p2, p4

    .line 107
    or-int/2addr p1, p2

    .line 108
    shl-int/lit8 p2, p3, 0xf

    .line 109
    .line 110
    const/high16 p3, 0x380000

    .line 111
    .line 112
    and-int/2addr p2, p3

    .line 113
    or-int v8, p1, p2

    .line 114
    .line 115
    iget-object v2, p0, Lk8/M0$b;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    iget-object v3, p0, Lk8/M0$b;->c:LN8/q;

    .line 118
    .line 119
    iget-object v1, p0, Lk8/M0$b;->a:Ljava/util/Set;

    .line 120
    .line 121
    iget-object v4, p0, Lk8/M0$b;->d:Loi/l;

    .line 122
    .line 123
    const/4 v9, 0x0

    .line 124
    invoke-static/range {v0 .. v9}, Lk8/M0;->c(LS/A;Ljava/util/Set;[Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/q;Loi/l;Loi/a;LO1/f;Lz0/n;II)V

    .line 125
    .line 126
    .line 127
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
