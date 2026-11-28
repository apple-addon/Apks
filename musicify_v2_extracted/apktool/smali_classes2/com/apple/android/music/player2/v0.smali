.class public final Lcom/apple/android/music/player2/v0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/player2/FullScreenVideoViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/player2/v0;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/player2/v0;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LH/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v6, p3

    .line 10
    check-cast v6, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    const-string p3, "$this$AnimatedContent"

    .line 18
    .line 19
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    const p1, -0x22f3a8ea

    .line 25
    .line 26
    .line 27
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 28
    .line 29
    .line 30
    sget p1, Lcom/apple/android/music/player2/H;->a:F

    .line 31
    .line 32
    sget v0, Lcom/apple/android/music/player2/o;->a:F

    .line 33
    .line 34
    const-wide/16 v4, 0x0

    .line 35
    .line 36
    const/16 v7, 0x3a

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iget-wide v2, p0, Lcom/apple/android/music/player2/v0;->a:J

    .line 40
    .line 41
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const p0, 0x7f14025b

    .line 46
    .line 47
    .line 48
    invoke-static {v6, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const/16 v7, 0x30

    .line 53
    .line 54
    const/16 v8, 0x19

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    const v1, 0x7f080659

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    const/4 v4, 0x0

    .line 62
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v6}, Lz0/n;->J()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const p1, -0x22ed1c21

    .line 70
    .line 71
    .line 72
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/android/music/player2/v0;->b:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getVolumeVectorResId()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    sget p2, Lcom/apple/android/music/player2/H;->a:F

    .line 82
    .line 83
    sget v0, Lcom/apple/android/music/player2/o;->b:F

    .line 84
    .line 85
    const-wide/16 v4, 0x0

    .line 86
    .line 87
    const/16 v7, 0x3a

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    iget-wide v2, p0, Lcom/apple/android/music/player2/v0;->a:J

    .line 91
    .line 92
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    const p0, 0x7f14025f

    .line 97
    .line 98
    .line 99
    invoke-static {v6, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    const/4 v7, 0x0

    .line 104
    const/16 v8, 0x19

    .line 105
    .line 106
    const/4 v0, 0x0

    .line 107
    const/4 v3, 0x0

    .line 108
    const/4 v4, 0x0

    .line 109
    move v1, p1

    .line 110
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v6}, Lz0/n;->J()V

    .line 114
    .line 115
    .line 116
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method
