.class public final synthetic LCk/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LCk/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LCk/d;->c:Ljava/lang/Object;

    iput-object p4, p0, LCk/d;->b:Lz0/t0;

    iput-object p5, p0, LCk/d;->d:Ljava/lang/Object;

    iput-object p1, p0, LCk/d;->e:Ljava/lang/Object;

    iput-object p2, p0, LCk/d;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LRb/q;Landroid/view/Surface;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;Lz0/t0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LCk/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCk/d;->c:Ljava/lang/Object;

    iput-object p2, p0, LCk/d;->d:Ljava/lang/Object;

    iput-object p3, p0, LCk/d;->e:Ljava/lang/Object;

    iput-object p4, p0, LCk/d;->f:Ljava/lang/Object;

    iput-object p5, p0, LCk/d;->b:Lz0/t0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, LCk/d;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LCk/d;->e:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LCk/d;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, LCk/d;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget v4, p0, LCk/d;->a:I

    .line 10
    .line 11
    packed-switch v4, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, Landroid/view/Surface;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iget-object p0, p0, LCk/d;->b:Lz0/t0;

    .line 18
    .line 19
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    check-cast v3, LRb/q;

    .line 23
    .line 24
    check-cast v2, Landroid/view/Surface;

    .line 25
    .line 26
    invoke-virtual {v3, v2}, LRb/q;->e(Landroid/view/Surface;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, LRb/q;->f()V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 33
    .line 34
    check-cast v1, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->collectData()V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0, v1}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 44
    .line 45
    .line 46
    check-cast v0, Loi/l;

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    sget-object p0, LSb/P1;->Pause:LSb/P1;

    .line 51
    .line 52
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 59
    .line 60
    const-string v4, "$this$DisposableEffect"

    .line 61
    .line 62
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v5, LCk/j;

    .line 66
    .line 67
    move-object v8, v3

    .line 68
    check-cast v8, Loi/a;

    .line 69
    .line 70
    move-object v6, v1

    .line 71
    check-cast v6, LNj/G;

    .line 72
    .line 73
    move-object v7, v0

    .line 74
    check-cast v7, LQ/k;

    .line 75
    .line 76
    iget-object v9, p0, LCk/d;->b:Lz0/t0;

    .line 77
    .line 78
    move-object v10, v2

    .line 79
    check-cast v10, Lz0/t0;

    .line 80
    .line 81
    invoke-direct/range {v5 .. v10}, LCk/j;-><init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V

    .line 82
    .line 83
    .line 84
    return-object v5

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
