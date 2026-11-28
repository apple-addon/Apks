.class public final Lcom/apple/android/music/ui/modal/t;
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
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Loi/a;Ljava/lang/String;Landroid/content/Context;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/t;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/t;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/t;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/ui/modal/t;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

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
    invoke-interface {v7}, Lz0/n;->j()Z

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
    invoke-interface {v7}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p1, -0x66ff4708

    .line 27
    .line 28
    .line 29
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/t;->a:Loi/a;

    .line 33
    .line 34
    invoke-interface {v7, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez p2, :cond_2

    .line 43
    .line 44
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    if-ne v0, p2, :cond_3

    .line 47
    .line 48
    :cond_2
    new-instance v0, Lcom/apple/android/music/ui/modal/r;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/ui/modal/r;-><init>(ILoi/a;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v7, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    check-cast v0, Loi/a;

    .line 58
    .line 59
    invoke-interface {v7}, Lz0/n;->J()V

    .line 60
    .line 61
    .line 62
    new-instance p1, Lcom/apple/android/music/ui/modal/s;

    .line 63
    .line 64
    iget-object p2, p0, Lcom/apple/android/music/ui/modal/t;->b:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/t;->c:Landroid/content/Context;

    .line 67
    .line 68
    iget-boolean p0, p0, Lcom/apple/android/music/ui/modal/t;->d:Z

    .line 69
    .line 70
    invoke-direct {p1, v1, p2, p0}, Lcom/apple/android/music/ui/modal/s;-><init>(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const p0, 0x4cb7a685    # 9.6285736E7f

    .line 74
    .line 75
    .line 76
    const/4 p2, 0x1

    .line 77
    invoke-static {p0, p2, p1, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    const/high16 v8, 0x30000000

    .line 82
    .line 83
    const/16 v9, 0x1fe

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    const/4 v2, 0x0

    .line 87
    const/4 v3, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    invoke-static/range {v0 .. v9}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 91
    .line 92
    .line 93
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
