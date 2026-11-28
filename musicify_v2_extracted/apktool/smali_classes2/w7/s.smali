.class public final synthetic Lw7/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LUa/c;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;LUa/c;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/s;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/s;->b:LUa/c;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/s;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lw7/s;->a:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 8
    .line 9
    iget-object v1, p0, Lw7/s;->b:LUa/c;

    .line 10
    .line 11
    iget-object v2, v1, LUa/c;->a:Loi/a;

    .line 12
    .line 13
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/CharSequence;

    .line 18
    .line 19
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    const/4 v4, 0x0

    .line 25
    if-lez v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v1, v1, LUa/c;->b:Loi/a;

    .line 29
    .line 30
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, LV0/y;

    .line 35
    .line 36
    iget-wide v1, v1, LV0/y;->a:J

    .line 37
    .line 38
    sget-wide v5, LV0/y;->b:J

    .line 39
    .line 40
    const v7, 0x3f19999a    # 0.6f

    .line 41
    .line 42
    .line 43
    invoke-static {v5, v6, v7}, LV0/y;->b(JF)J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    invoke-static {v1, v2, v5, v6}, LV0/y;->c(JJ)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_1

    .line 52
    .line 53
    :goto_0
    move v1, v3

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move v1, v4

    .line 56
    :goto_1
    invoke-static {v0}, LTa/a0;->e(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iget-object p0, p0, Lw7/s;->c:Lz0/t0;

    .line 61
    .line 62
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, LTa/a;

    .line 67
    .line 68
    iget-object p0, p0, LTa/a;->a:Ljava/lang/Enum;

    .line 69
    .line 70
    check-cast p0, LTa/g;

    .line 71
    .line 72
    sget-object v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 73
    .line 74
    if-ne v0, v5, :cond_3

    .line 75
    .line 76
    if-eqz v2, :cond_2

    .line 77
    .line 78
    sget-object v0, LTa/g;->EXIT:LTa/g;

    .line 79
    .line 80
    if-ne p0, v0, :cond_2

    .line 81
    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move v3, v4

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    move v3, v2

    .line 88
    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method
