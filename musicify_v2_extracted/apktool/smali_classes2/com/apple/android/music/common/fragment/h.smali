.class public final synthetic Lcom/apple/android/music/common/fragment/h;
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
    iput p2, p0, Lcom/apple/android/music/common/fragment/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/h;->c:Ljava/lang/Object;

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
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/common/fragment/h;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lo5/a;

    .line 11
    .line 12
    const-string p0, "_connection"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v1, Lp9/h;

    .line 18
    .line 19
    iget-object p0, v1, Lp9/h;->b:Lp9/h$a;

    .line 20
    .line 21
    check-cast v0, Lp9/a;

    .line 22
    .line 23
    invoke-virtual {p0, p1, v0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 30
    .line 31
    const-string p0, "highlightProps"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget v4, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 37
    .line 38
    iget v5, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 39
    .line 40
    move-object v2, v1

    .line 41
    check-cast v2, Lcom/apple/android/music/player/A;

    .line 42
    .line 43
    move-object v3, v0

    .line 44
    check-cast v3, Lcom/apple/android/music/player/A$a;

    .line 45
    .line 46
    iget v6, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 47
    .line 48
    iget-boolean v7, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 49
    .line 50
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/player/A;->W(Lcom/apple/android/music/player/A$a;IIIZ)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_1
    check-cast p1, Leightbitlab/com/blurview/BlurView;

    .line 57
    .line 58
    const-string p0, "<this>"

    .line 59
    .line 60
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast v1, Lq8/Q4;

    .line 64
    .line 65
    iget-object p0, v1, Lq8/Q4;->X:Leightbitlab/com/blurview/BlurTarget;

    .line 66
    .line 67
    invoke-virtual {p1, p0}, Leightbitlab/com/blurview/BlurView;->b(Leightbitlab/com/blurview/BlurTarget;)Lnh/a;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-interface {p0}, Lnh/a;->c()Lnh/a;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast v0, Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-interface {p0, p1}, Lnh/a;->d(Landroid/graphics/drawable/Drawable;)Lnh/a;

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
