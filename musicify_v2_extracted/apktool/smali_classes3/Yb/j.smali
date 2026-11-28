.class public final synthetic LYb/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/ui/fragment/WebViewFragment$a;Lz0/r0;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LYb/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LYb/j;->b:I

    iput-object p2, p0, LYb/j;->c:Ljava/lang/Object;

    iput-object p3, p0, LYb/j;->d:Ljava/lang/Object;

    iput-object p4, p0, LYb/j;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LO0/i;ILjava/util/List;Lcom/apple/android/music/radio3/RadioScheduleFragment;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LYb/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYb/j;->c:Ljava/lang/Object;

    iput p2, p0, LYb/j;->b:I

    iput-object p3, p0, LYb/j;->d:Ljava/lang/Object;

    iput-object p4, p0, LYb/j;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v0, p0, LYb/j;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LYb/j;->d:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, p0, LYb/j;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iget v5, p0, LYb/j;->a:I

    .line 10
    .line 11
    packed-switch v5, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    move-object v6, p1

    .line 15
    check-cast v6, LU/E;

    .line 16
    .line 17
    sget p1, Lcom/apple/android/music/radio3/RadioScheduleFragment;->d:I

    .line 18
    .line 19
    const-string p1, "$this$LazyColumn"

    .line 20
    .line 21
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Lcom/apple/android/music/radio3/RadioScheduleFragment$c;

    .line 25
    .line 26
    check-cast v4, Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 27
    .line 28
    invoke-direct {p1, v4}, Lcom/apple/android/music/radio3/RadioScheduleFragment$c;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;)V

    .line 29
    .line 30
    .line 31
    new-instance v5, LH0/h;

    .line 32
    .line 33
    const v7, 0x7c427e95

    .line 34
    .line 35
    .line 36
    invoke-direct {v5, v7, p1, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    invoke-static {v6, v2, v5, p1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 41
    .line 42
    .line 43
    sget-object v5, Loa/a;->b:LH0/h;

    .line 44
    .line 45
    invoke-static {v6, v2, v5, p1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 46
    .line 47
    .line 48
    new-instance v11, Loa/j;

    .line 49
    .line 50
    invoke-direct {v11, v4}, Loa/j;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;)V

    .line 51
    .line 52
    .line 53
    new-instance v12, Lb0/P;

    .line 54
    .line 55
    invoke-direct {v12, v4, v3}, Lb0/P;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    move-object v9, v1

    .line 59
    check-cast v9, Ljava/util/List;

    .line 60
    .line 61
    const/4 v10, 0x0

    .line 62
    move-object v7, v0

    .line 63
    check-cast v7, LO0/i;

    .line 64
    .line 65
    iget v8, p0, LYb/j;->b:I

    .line 66
    .line 67
    const/16 v13, 0x12

    .line 68
    .line 69
    invoke-static/range {v6 .. v13}, LSb/G3;->a(LU/E;LO0/i;ILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;I)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Loa/a;->c:LH0/h;

    .line 73
    .line 74
    invoke-static {v6, v2, p0, p1}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_0
    check-cast p1, Landroid/webkit/WebView;

    .line 81
    .line 82
    sget v3, Lcom/apple/android/music/ui/fragment/WebViewFragment;->a:I

    .line 83
    .line 84
    const-string v3, "webView"

    .line 85
    .line 86
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast v1, Lz0/r0;

    .line 90
    .line 91
    invoke-interface {v1}, Lz0/r0;->p()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    iget p0, p0, LYb/j;->b:I

    .line 96
    .line 97
    if-eq p0, v3, :cond_0

    .line 98
    .line 99
    check-cast v0, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 102
    .line 103
    .line 104
    check-cast v4, Lz0/t0;

    .line 105
    .line 106
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {p1, v0, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v1, p0}, Lz0/r0;->f(I)V

    .line 116
    .line 117
    .line 118
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
