.class public final synthetic LK/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LK/m;Loi/l;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LK/q;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LK/q;->c:Ljava/lang/Object;

    iput-object p2, p0, LK/q;->d:Ljava/lang/Object;

    iput-boolean p3, p0, LK/q;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lz0/t0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LK/q;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LK/q;->b:Z

    iput-object p2, p0, LK/q;->c:Ljava/lang/Object;

    iput-object p3, p0, LK/q;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LK/q;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-boolean v1, p0, LK/q;->b:Z

    .line 4
    .line 5
    iget-object v2, p0, LK/q;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LK/q;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    const-string p0, "query"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast v2, Lz0/t0;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->PRE_INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 30
    .line 31
    if-ne p0, v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-lez p0, :cond_0

    .line 38
    .line 39
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 40
    .line 41
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    sget p0, Lw7/i0;->a:I

    .line 47
    .line 48
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 53
    .line 54
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_0
    check-cast p1, Landroid/view/TextureView;

    .line 61
    .line 62
    const-wide/16 v3, 0x0

    .line 63
    .line 64
    invoke-static {v3, v4, v3, v4}, LO1/l;->b(JJ)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_1

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eqz p0, :cond_1

    .line 75
    .line 76
    long-to-int v5, v3

    .line 77
    long-to-int v3, v3

    .line 78
    invoke-virtual {p0, v5, v3}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 79
    .line 80
    .line 81
    :cond_1
    check-cast v0, LK/m;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eq p0, v0, :cond_2

    .line 91
    .line 92
    check-cast v2, Loi/l;

    .line 93
    .line 94
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/TextureView;->setOpaque(Z)V

    .line 101
    .line 102
    .line 103
    const/4 p0, 0x0

    .line 104
    invoke-virtual {p1, p0}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
