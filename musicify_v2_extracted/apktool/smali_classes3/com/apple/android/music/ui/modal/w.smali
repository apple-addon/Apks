.class public final Lcom/apple/android/music/ui/modal/w;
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

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Landroid/content/Context;


# direct methods
.method public constructor <init>(ZLoi/a;Loi/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/ui/modal/w;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/w;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/w;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/w;->d:Landroid/content/Context;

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
    iget-boolean p1, p0, Lcom/apple/android/music/ui/modal/w;->a:Z

    .line 27
    .line 28
    if-eqz p1, :cond_4

    .line 29
    .line 30
    const p1, -0x66fef9fd

    .line 31
    .line 32
    .line 33
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/w;->b:Loi/a;

    .line 37
    .line 38
    invoke-interface {v7, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/w;->c:Loi/a;

    .line 43
    .line 44
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    or-int/2addr p2, v1

    .line 49
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez p2, :cond_2

    .line 54
    .line 55
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 56
    .line 57
    if-ne v1, p2, :cond_3

    .line 58
    .line 59
    :cond_2
    new-instance v1, Lcom/apple/android/music/ui/modal/u;

    .line 60
    .line 61
    invoke-direct {v1, p1, v0}, Lcom/apple/android/music/ui/modal/u;-><init>(Loi/a;Loi/a;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v7, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    move-object v0, v1

    .line 68
    check-cast v0, Loi/a;

    .line 69
    .line 70
    invoke-interface {v7}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    new-instance p1, Lcom/apple/android/music/ui/modal/v;

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/w;->d:Landroid/content/Context;

    .line 76
    .line 77
    invoke-direct {p1, p0}, Lcom/apple/android/music/ui/modal/v;-><init>(Landroid/content/Context;)V

    .line 78
    .line 79
    .line 80
    const p0, 0x5e0cf748

    .line 81
    .line 82
    .line 83
    const/4 p2, 0x1

    .line 84
    invoke-static {p0, p2, p1, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    const/high16 v8, 0x30000000

    .line 89
    .line 90
    const/16 v9, 0x1fe

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    const/4 v2, 0x0

    .line 94
    const/4 v3, 0x0

    .line 95
    const/4 v4, 0x0

    .line 96
    const/4 v5, 0x0

    .line 97
    invoke-static/range {v0 .. v9}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
