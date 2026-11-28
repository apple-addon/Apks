.class public final Lla/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lla/m2;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:F

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;FZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lla/H;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lla/H;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lla/H;->c:Lla/m2;

    .line 9
    .line 10
    iput-object p4, p0, Lla/H;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lla/H;->e:F

    .line 13
    .line 14
    iput-boolean p6, p0, Lla/H;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lla/H;->a:Z

    .line 27
    .line 28
    iget-object v5, p0, Lla/H;->c:Lla/m2;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    const p1, 0x1a4d77f8

    .line 33
    .line 34
    .line 35
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 36
    .line 37
    .line 38
    sget-object v4, Lla/i2;->Landscape:Lla/i2;

    .line 39
    .line 40
    iget-object v3, p0, Lla/H;->d:Ljava/lang/String;

    .line 41
    .line 42
    iget v0, p0, Lla/H;->e:F

    .line 43
    .line 44
    iget-object v2, p0, Lla/H;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    const/16 v1, 0xc00

    .line 47
    .line 48
    invoke-static/range {v0 .. v6}, Lla/I;->g(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;Lz0/n;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v6}, Lz0/n;->J()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    iget-boolean p1, p0, Lla/H;->f:Z

    .line 56
    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    const p1, 0x1a4d8a77

    .line 60
    .line 61
    .line 62
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 63
    .line 64
    .line 65
    sget-object v4, Lla/i2;->Portrait:Lla/i2;

    .line 66
    .line 67
    iget-object v3, p0, Lla/H;->d:Ljava/lang/String;

    .line 68
    .line 69
    iget v0, p0, Lla/H;->e:F

    .line 70
    .line 71
    iget-object v2, p0, Lla/H;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    const/16 v1, 0xc00

    .line 74
    .line 75
    invoke-static/range {v0 .. v6}, Lla/I;->g(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;Lz0/n;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v6}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    const p1, 0x1a4d993e

    .line 83
    .line 84
    .line 85
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    iget-object v2, p0, Lla/H;->d:Ljava/lang/String;

    .line 89
    .line 90
    iget v3, p0, Lla/H;->e:F

    .line 91
    .line 92
    iget-object v0, p0, Lla/H;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    iget-object v1, v5, Lla/m2;->a:Ljava/lang/String;

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    move-object v4, v6

    .line 98
    invoke-static/range {v0 .. v5}, Lla/I;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;FLz0/n;I)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v6}, Lz0/n;->J()V

    .line 102
    .line 103
    .line 104
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
