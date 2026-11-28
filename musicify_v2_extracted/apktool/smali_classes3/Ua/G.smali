.class public final synthetic LUa/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:I

.field public final synthetic c:Lz0/q0;

.field public final synthetic d:Lz0/q0;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/E;ILz0/q0;Lz0/q0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/G;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput p2, p0, LUa/G;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LUa/G;->c:Lz0/q0;

    .line 9
    .line 10
    iput-object p4, p0, LUa/G;->d:Lz0/q0;

    .line 11
    .line 12
    iput-object p5, p0, LUa/G;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, LUa/G;->a:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    iget-wide v2, p1, Lkotlin/jvm/internal/E;->a:J

    .line 10
    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    cmp-long v4, v2, v4

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    const-wide/16 v2, 0x3e8

    .line 18
    .line 19
    iget v4, p0, LUa/G;->b:I

    .line 20
    .line 21
    int-to-long v4, v4

    .line 22
    div-long/2addr v2, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sub-long v2, v0, v2

    .line 25
    .line 26
    :goto_0
    iput-wide v0, p1, Lkotlin/jvm/internal/E;->a:J

    .line 27
    .line 28
    iget-object p1, p0, LUa/G;->e:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 35
    .line 36
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 37
    .line 38
    if-eq v0, v1, :cond_2

    .line 39
    .line 40
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 45
    .line 46
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 47
    .line 48
    if-eq v0, v1, :cond_2

    .line 49
    .line 50
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 55
    .line 56
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 57
    .line 58
    if-ne p1, v0, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/high16 p1, -0x40800000    # -1.0f

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    :goto_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 65
    .line 66
    :goto_2
    long-to-float v0, v2

    .line 67
    iget-object v1, p0, LUa/G;->c:Lz0/q0;

    .line 68
    .line 69
    invoke-interface {v1}, Lz0/q0;->a()F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const v2, 0x3b9d4952    # 0.0048f

    .line 74
    .line 75
    .line 76
    mul-float/2addr v0, v2

    .line 77
    mul-float/2addr v0, v1

    .line 78
    iget-object p0, p0, LUa/G;->d:Lz0/q0;

    .line 79
    .line 80
    invoke-interface {p0}, Lz0/q0;->a()F

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    mul-float/2addr v0, p1

    .line 85
    add-float/2addr v0, v1

    .line 86
    invoke-interface {p0, v0}, Lz0/q0;->o(F)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
