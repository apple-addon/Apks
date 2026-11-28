.class public final synthetic Lcom/apple/android/music/player/c;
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
.method public synthetic constructor <init>(Ljava/lang/String;Lz3/y;Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/player/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/c;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/player/c;->c:Ljava/lang/Object;

    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    iput-object p3, p0, Lcom/apple/android/music/player/c;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/player/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/c;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/player/c;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/player/c;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lz0/t0;

    .line 9
    .line 10
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/player/c;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lz0/t0;

    .line 25
    .line 26
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/player/c;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lz0/t0;

    .line 41
    .line 42
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Landroidx/lifecycle/u$b;

    .line 47
    .line 48
    sget-object v0, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const/4 p0, 0x0

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 60
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :pswitch_0
    sget-object v0, Lcom/apple/android/music/player/e;->d:Landroid/os/Handler;

    .line 66
    .line 67
    new-instance v1, LJ4/g4;

    .line 68
    .line 69
    iget-object v2, p0, Lcom/apple/android/music/player/c;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v2, Ljava/lang/String;

    .line 72
    .line 73
    iget-object v3, p0, Lcom/apple/android/music/player/c;->d:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 76
    .line 77
    iget-object p0, p0, Lcom/apple/android/music/player/c;->c:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lz3/y;

    .line 80
    .line 81
    invoke-direct {v1, v2, p0, v3}, LJ4/g4;-><init>(Ljava/lang/String;Lz3/y;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 85
    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
