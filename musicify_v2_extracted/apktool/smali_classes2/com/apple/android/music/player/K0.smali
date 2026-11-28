.class public final synthetic Lcom/apple/android/music/player/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/player/K0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/K0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/player/K0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/player/K0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/K0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/K0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lw0/i6;

    .line 9
    .line 10
    invoke-virtual {v0}, Lw0/i6;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    new-instance v1, Lx0/D;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, v0, v2}, Lx0/D;-><init>(Lw0/i6;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x3

    .line 23
    iget-object v3, p0, Lcom/apple/android/music/player/K0;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v3, LNj/G;

    .line 26
    .line 27
    invoke-static {v3, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/K0;->d:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lz0/t0;

    .line 35
    .line 36
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/player/K0;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Ld1/a;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-interface {v0, v1}, Ld1/a;->a(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v1, p0, Lcom/apple/android/music/player/K0;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Loi/p;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/player/K0;->d:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v1, v0, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_1
    iget-object v0, p0, Lcom/apple/android/music/player/K0;->b:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 71
    .line 72
    iget-object v1, p0, Lcom/apple/android/music/player/K0;->c:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 75
    .line 76
    iget-object p0, p0, Lcom/apple/android/music/player/K0;->d:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 79
    .line 80
    invoke-static {v0, v1, p0}, Lcom/apple/android/music/metrics/b;->F(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 81
    .line 82
    .line 83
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
