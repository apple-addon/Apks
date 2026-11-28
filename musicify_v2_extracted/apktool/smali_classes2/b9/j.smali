.class public final synthetic Lb9/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lb9/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb9/j;->c:Ljava/lang/Object;

    iput-object p2, p0, Lb9/j;->b:Lz0/t0;

    return-void
.end method

.method public synthetic constructor <init>(Lz0/t0;Lz0/t0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lb9/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb9/j;->b:Lz0/t0;

    iput-object p2, p0, Lb9/j;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lb9/j;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb9/j;->b:Lz0/t0;

    .line 4
    .line 5
    iget p0, p0, Lb9/j;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    check-cast v0, Lz0/t0;

    .line 23
    .line 24
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 29
    .line 30
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 31
    .line 32
    if-eq p0, v1, :cond_0

    .line 33
    .line 34
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 39
    .line 40
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 41
    .line 42
    if-eq p0, v1, :cond_0

    .line 43
    .line 44
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 49
    .line 50
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 51
    .line 52
    if-ne p0, v0, :cond_1

    .line 53
    .line 54
    :cond_0
    const/4 p0, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :pswitch_0
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->f:I

    .line 63
    .line 64
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Ljava/lang/String;

    .line 69
    .line 70
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;

    .line 71
    .line 72
    invoke-virtual {v0, p0}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->z1(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
