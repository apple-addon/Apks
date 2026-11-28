.class public final Lcom/apple/android/music/ui/modal/V0;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/V0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/ui/modal/V0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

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
    goto :goto_3

    .line 26
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcom/apple/android/music/ui/modal/V0;->b:Z

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    const p1, -0x72567494

    .line 31
    .line 32
    .line 33
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 37
    .line 38
    invoke-interface {v6, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lbc/a;

    .line 43
    .line 44
    iget-wide p1, p1, Lbc/a;->h:J

    .line 45
    .line 46
    invoke-interface {v6}, Lz0/n;->J()V

    .line 47
    .line 48
    .line 49
    :goto_1
    move-wide v3, p1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const p1, -0x72553370

    .line 52
    .line 53
    .line 54
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 55
    .line 56
    .line 57
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 58
    .line 59
    invoke-interface {v6, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lbc/a;

    .line 64
    .line 65
    iget-wide p1, p1, Lbc/a;->z:J

    .line 66
    .line 67
    invoke-interface {v6}, Lz0/n;->J()V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/V0;->a:Ljava/lang/String;

    .line 72
    .line 73
    const/4 v7, 0x0

    .line 74
    const/16 v8, 0x15

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    const/4 v2, 0x0

    .line 78
    const/4 v5, 0x0

    .line 79
    invoke-static/range {v0 .. v8}, Lac/e;->a(LO0/i$a;Ljava/lang/String;Lz1/X;JILz0/n;II)V

    .line 80
    .line 81
    .line 82
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0
.end method
