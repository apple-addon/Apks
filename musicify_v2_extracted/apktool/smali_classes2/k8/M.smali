.class public final Lk8/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/l;

.field public final synthetic b:Loi/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/s<",
            "Ljava/lang/String;",
            "Ljava/time/LocalDateTime;",
            "Ljava/time/LocalDateTime;",
            "Ljava/time/ZoneId;",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LN8/q;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/l;Loi/s;LN8/q;Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/concerts/l;",
            "Loi/s<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/time/LocalDateTime;",
            "-",
            "Ljava/time/LocalDateTime;",
            "-",
            "Ljava/time/ZoneId;",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "LN8/q;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/M;->a:Lcom/apple/android/music/concerts/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/M;->b:Loi/s;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/M;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/M;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/M;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v7, p2

    .line 4
    check-cast v7, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_1
    :goto_0
    iget-object p1, p0, Lk8/M;->a:Lcom/apple/android/music/concerts/l;

    .line 36
    .line 37
    move-object p2, p1

    .line 38
    check-cast p2, Lcom/apple/android/music/concerts/l$c;

    .line 39
    .line 40
    iget-object v1, p2, Lcom/apple/android/music/concerts/l$c;->b:Ljava/time/LocalDateTime;

    .line 41
    .line 42
    iget-object v2, p2, Lcom/apple/android/music/concerts/l$c;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    const p3, 0x2f997a76

    .line 45
    .line 46
    .line 47
    invoke-interface {v7, p3}, Lz0/n;->P(I)V

    .line 48
    .line 49
    .line 50
    iget-object p3, p0, Lk8/M;->b:Loi/s;

    .line 51
    .line 52
    invoke-interface {v7, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-interface {v7, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    or-int/2addr v0, v3

    .line 61
    iget-object v3, p0, Lk8/M;->c:LN8/q;

    .line 62
    .line 63
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    or-int/2addr v0, v4

    .line 68
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-nez v0, :cond_2

    .line 75
    .line 76
    if-ne v4, v5, :cond_3

    .line 77
    .line 78
    :cond_2
    new-instance v4, Landroidx/navigation/fragment/f;

    .line 79
    .line 80
    const/4 v0, 0x2

    .line 81
    invoke-direct {v4, p3, p1, v3, v0}, Landroidx/navigation/fragment/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v7, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    check-cast v4, Loi/a;

    .line 88
    .line 89
    invoke-interface {v7}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    const p1, 0x2f99eecc    # 2.8000213E-10f

    .line 93
    .line 94
    .line 95
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lk8/M;->d:Loi/l;

    .line 99
    .line 100
    invoke-interface {v7, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p3

    .line 104
    invoke-interface {v7, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    or-int/2addr p3, v0

    .line 109
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-nez p3, :cond_4

    .line 114
    .line 115
    if-ne v0, v5, :cond_5

    .line 116
    .line 117
    :cond_4
    new-instance v0, Lk8/L;

    .line 118
    .line 119
    invoke-direct {v0, p1, v3}, Lk8/L;-><init>(Loi/l;LN8/q;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    :cond_5
    move-object v5, v0

    .line 126
    check-cast v5, Loi/l;

    .line 127
    .line 128
    invoke-interface {v7}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    iget-object v6, p0, Lk8/M;->e:Loi/l;

    .line 132
    .line 133
    const/4 v8, 0x0

    .line 134
    const/4 v0, 0x0

    .line 135
    iget-object v3, p2, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 136
    .line 137
    invoke-static/range {v0 .. v8}, Lk8/B;->a(LO0/i;Ljava/time/LocalDateTime;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/a;Loi/l;Loi/l;Lz0/n;I)V

    .line 138
    .line 139
    .line 140
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 141
    .line 142
    sget-object p1, LRb/n;->c:Lz0/E1;

    .line 143
    .line 144
    invoke-interface {v7, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    check-cast p1, Lbc/l;

    .line 149
    .line 150
    iget p1, p1, Lbc/l;->h:F

    .line 151
    .line 152
    invoke-static {p0, p1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-static {p0, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    .line 161
    return-object p0
.end method
