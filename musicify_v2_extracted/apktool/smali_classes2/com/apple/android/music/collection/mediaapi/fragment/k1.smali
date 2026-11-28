.class public final Lcom/apple/android/music/collection/mediaapi/fragment/k1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;Lz0/t0;Lz0/D1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k1;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k1;->b:Lz0/D1;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k1;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LH/U;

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
    const-string p2, "$this$AnimatedVisibility"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k1;->a:Lz0/t0;

    .line 19
    .line 20
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    move-object v0, p2

    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    const p2, -0x661d0499

    .line 28
    .line 29
    .line 30
    invoke-interface {v7, p2}, Lz0/n;->P(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 38
    .line 39
    if-ne p2, p3, :cond_0

    .line 40
    .line 41
    new-instance p2, LSa/T;

    .line 42
    .line 43
    const/4 p3, 0x5

    .line 44
    invoke-direct {p2, p3}, LSa/T;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v7, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    move-object v2, p2

    .line 51
    check-cast v2, Loi/l;

    .line 52
    .line 53
    invoke-interface {v7}, Lz0/n;->J()V

    .line 54
    .line 55
    .line 56
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/j1;

    .line 57
    .line 58
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k1;->b:Lz0/D1;

    .line 59
    .line 60
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/k1;->c:Lz0/t0;

    .line 61
    .line 62
    invoke-direct {p2, p0, p1, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/j1;-><init>(Lz0/t0;Lz0/t0;Lz0/D1;)V

    .line 63
    .line 64
    .line 65
    const p0, -0x5153c5c4

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x1

    .line 69
    invoke-static {p0, p1, p2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    const v8, 0x180180

    .line 74
    .line 75
    .line 76
    const/16 v9, 0x3a

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    const/4 v3, 0x0

    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    invoke-static/range {v0 .. v9}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
