.class public final synthetic Lcom/apple/android/music/library2/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library2/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library2/q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/q;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/library2/q;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 11
    .line 12
    invoke-virtual {v0}, LYb/f;->dismissAlertDialog()V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    check-cast v0, Llb/b;

    .line 19
    .line 20
    iget-object p0, v0, Llb/b;->i:Lai/t;

    .line 21
    .line 22
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Ljb/s;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_1
    check-cast v0, Ll0/b1;

    .line 30
    .line 31
    invoke-virtual {v0}, LO0/i$c;->f2()LNj/G;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance v1, Ll0/b1$a;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-direct {v1, v0, v2}, Ll0/b1$a;-><init>(Ll0/b1;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_2
    check-cast v0, Le0/g;

    .line 49
    .line 50
    invoke-interface {v0}, Le0/g;->close()V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v1, "Error declining follow request "

    .line 59
    .line 60
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast v0, Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :pswitch_4
    check-cast v0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;

    .line 74
    .line 75
    iget p0, v0, Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;->c:I

    .line 76
    .line 77
    new-instance v0, Lz0/A0;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lz0/A0;-><init>(I)V

    .line 80
    .line 81
    .line 82
    return-object v0

    .line 83
    :pswitch_5
    check-cast v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 84
    .line 85
    invoke-static {v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->w1(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
