.class public final Lcom/apple/android/music/player2/A;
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
.field public final synthetic a:Lcom/apple/android/music/player2/H$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/H$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/A;->a:Lcom/apple/android/music/player2/H$a;

    .line 5
    .line 6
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
    iget-object v2, p0, Lcom/apple/android/music/player2/A;->a:Lcom/apple/android/music/player2/H$a;

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    const p0, -0x12fb11e7

    .line 27
    .line 28
    .line 29
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    const p0, 0x7f14025c

    .line 33
    .line 34
    .line 35
    invoke-static {v6, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const/16 v7, 0x30

    .line 40
    .line 41
    const/16 v8, 0x19

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    const v1, 0x7f080651

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v6}, Lz0/n;->J()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const p0, -0x12f76c45

    .line 57
    .line 58
    .line 59
    invoke-interface {v6, p0}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    const p0, 0x7f14025d

    .line 63
    .line 64
    .line 65
    invoke-static {v6, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    const/16 v7, 0x30

    .line 70
    .line 71
    const/16 v8, 0x19

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    const v1, 0x7f080652

    .line 75
    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    const/4 v4, 0x0

    .line 79
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v6}, Lz0/n;->J()V

    .line 83
    .line 84
    .line 85
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
