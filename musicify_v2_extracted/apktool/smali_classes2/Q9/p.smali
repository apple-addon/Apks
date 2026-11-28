.class public final synthetic LQ9/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LQ9/n;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, LQ9/p;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ9/p;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LQ9/p;->a:I

    iput-object p1, p0, LQ9/p;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LQ9/p;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LQ9/p;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/lang/Throwable;

    .line 10
    .line 11
    check-cast p2, LNj/G;

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 14
    .line 15
    const-string p0, "cause"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p0, "lifecycleScope"

    .line 21
    .line 22
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p2}, LNj/H;->g(LNj/G;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    check-cast v1, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showNetworkErrorPage()V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    check-cast p2, Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-ltz p0, :cond_2

    .line 66
    .line 67
    check-cast v1, LM0/q;

    .line 68
    .line 69
    invoke-virtual {v1}, LM0/q;->size()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-ge p0, p2, :cond_2

    .line 74
    .line 75
    if-ltz p1, :cond_2

    .line 76
    .line 77
    invoke-virtual {v1}, LM0/q;->size()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-ge p1, p2, :cond_2

    .line 82
    .line 83
    invoke-virtual {v1, p0}, LM0/q;->remove(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v1, p1, p0}, LM0/q;->add(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_1
    check-cast p1, Lz0/n;

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    check-cast v1, LQ9/n;

    .line 105
    .line 106
    invoke-static {v1, p1, p0}, LQ9/q;->a(LQ9/n;Lz0/n;I)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
