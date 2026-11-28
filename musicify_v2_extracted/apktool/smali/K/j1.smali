.class public final synthetic LK/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LK/m1;ILm1/y0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LK/j1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LK/j1;->c:Ljava/lang/Object;

    iput p2, p0, LK/j1;->b:I

    iput-object p3, p0, LK/j1;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loi/p;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LK/j1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LK/j1;->c:Ljava/lang/Object;

    iput-object p2, p0, LK/j1;->d:Ljava/lang/Object;

    iput p3, p0, LK/j1;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LK/j1;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, LK/j1;->b:I

    .line 4
    .line 5
    iget-object v2, p0, LK/j1;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LK/j1;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/replayinapp/a;

    .line 13
    .line 14
    const-string p0, "assetKind"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Landroid/os/Bundle;

    .line 20
    .line 21
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 22
    .line 23
    .line 24
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    :cond_0
    const-string v2, ""

    .line 35
    .line 36
    :cond_1
    const-string v3, "KEY_RELATIONSHIP_TITLE"

    .line 37
    .line 38
    invoke-virtual {p0, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v2, "KEY_SHELF_INDEX"

    .line 42
    .line 43
    invoke-virtual {p0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    check-cast v0, Loi/p;

    .line 47
    .line 48
    invoke-interface {v0, p1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_0
    check-cast p1, Lm1/y0$a;

    .line 55
    .line 56
    check-cast v0, LK/m1;

    .line 57
    .line 58
    iget-object p0, v0, LK/m1;->L:LK/p1;

    .line 59
    .line 60
    iget-object p0, p0, LK/p1;->a:Lz0/A0;

    .line 61
    .line 62
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    const/4 v3, 0x0

    .line 67
    if-gez p0, :cond_2

    .line 68
    .line 69
    move p0, v3

    .line 70
    :cond_2
    if-le p0, v1, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move v1, p0

    .line 74
    :goto_0
    neg-int p0, v1

    .line 75
    iget-boolean v0, v0, LK/m1;->M:Z

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    move v1, v3

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    move v1, p0

    .line 82
    :goto_1
    if-eqz v0, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    move p0, v3

    .line 86
    :goto_2
    check-cast v2, Lm1/y0;

    .line 87
    .line 88
    const/4 v0, 0x1

    .line 89
    iput-boolean v0, p1, Lm1/y0$a;->a:Z

    .line 90
    .line 91
    invoke-static {p1, v2, v1, p0}, Lm1/y0$a;->l(Lm1/y0$a;Lm1/y0;II)V

    .line 92
    .line 93
    .line 94
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    iput-boolean v3, p1, Lm1/y0$a;->a:Z

    .line 97
    .line 98
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
