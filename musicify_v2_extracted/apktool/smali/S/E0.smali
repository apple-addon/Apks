.class public final synthetic LS/E0;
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
    iput p2, p0, LS/E0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS/E0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LS/E0;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LS/E0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS/E0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    iget-object p0, p0, LS/E0;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 15
    .line 16
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->c(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast p1, Lm1/y0$a;

    .line 22
    .line 23
    iget-object v0, p0, LS/E0;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, LS/F0;

    .line 26
    .line 27
    iget-boolean v1, v0, LS/F0;->Q:Z

    .line 28
    .line 29
    iget-object p0, p0, LS/E0;->c:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lm1/y0;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    iget v1, v0, LS/F0;->L:F

    .line 36
    .line 37
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget v0, v0, LS/F0;->M:F

    .line 42
    .line 43
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {p1, p0, v1, v0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget v1, v0, LS/F0;->L:F

    .line 52
    .line 53
    invoke-interface {p1, v1}, LO1/c;->x0(F)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    iget v0, v0, LS/F0;->M:F

    .line 58
    .line 59
    invoke-interface {p1, v0}, LO1/c;->x0(F)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-virtual {p1, p0, v1, v0, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 65
    .line 66
    .line 67
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0

    .line 70
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
