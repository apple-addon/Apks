.class public final synthetic LSb/Y2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSb/Y2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/Y2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSb/Y2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LSb/Y2;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LSb/Y2;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSb/Y2;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lz0/S;

    .line 11
    .line 12
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 13
    .line 14
    const-string p0, "$this$DisposableEffect"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast v1, Lz0/t0;

    .line 20
    .line 21
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lwa/B0;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 30
    .line 31
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$d;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 44
    .line 45
    const-string p0, "_connection"

    .line 46
    .line 47
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast v0, LU5/f;

    .line 51
    .line 52
    iget-object p0, v0, LU5/f;->b:LU5/f$a;

    .line 53
    .line 54
    check-cast v1, LU5/a;

    .line 55
    .line 56
    invoke-virtual {p0, p1, v1}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_1
    check-cast p1, Lw1/L;

    .line 63
    .line 64
    const-string p0, "$this$semantics"

    .line 65
    .line 66
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    check-cast v0, Ljava/lang/String;

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-static {v0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    check-cast v1, Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    invoke-static {v1, p1}, Lw1/H;->p(Ljava/lang/String;Lw1/L;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
