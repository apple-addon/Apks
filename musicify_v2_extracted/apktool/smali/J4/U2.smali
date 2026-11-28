.class public final synthetic LJ4/U2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/u;Landroidx/car/app/utils/RemoteUtils$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    const/4 p3, 0x2

    iput p3, p0, LJ4/U2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/U2;->b:Ljava/lang/Object;

    iput-object p2, p0, LJ4/U2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, LJ4/U2;->a:I

    iput-object p1, p0, LJ4/U2;->b:Ljava/lang/Object;

    iput-object p3, p0, LJ4/U2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, LJ4/U2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/U2;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lq8/Me;

    .line 9
    .line 10
    iget-object v1, v0, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/widget/TextView;->getLineCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object p0, p0, LJ4/U2;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/apple/android/music/radio2/RadioEpoxyController$M;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$M;->a:Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController$M;->b:Ljava/lang/Integer;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$M;->a(Lq8/Me;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_0
    iget-object v0, p0, LJ4/U2;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Landroidx/car/app/utils/RemoteUtils$a;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/U2;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Landroidx/lifecycle/u;

    .line 41
    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    :try_start_0
    invoke-virtual {p0}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object v1, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {v0}, Landroidx/car/app/utils/RemoteUtils$a;->a()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch LA/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    :catch_0
    :goto_1
    return-void

    .line 65
    :pswitch_1
    iget-object v0, p0, LJ4/U2;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, LC3/o;

    .line 68
    .line 69
    iget-object p0, p0, LJ4/U2;->c:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-interface {v0, p0}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_2
    iget-object v0, p0, LJ4/U2;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, LZf/q;

    .line 78
    .line 79
    :try_start_1
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, LJ4/v4;

    .line 84
    .line 85
    const-string v1, "SessionResult must not be null"

    .line 86
    .line 87
    invoke-static {v0, v1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 88
    .line 89
    .line 90
    goto :goto_4

    .line 91
    :catch_1
    move-exception v0

    .line 92
    goto :goto_2

    .line 93
    :catch_2
    move-exception v0

    .line 94
    goto :goto_3

    .line 95
    :goto_2
    const-string v1, "Custom command failed"

    .line 96
    .line 97
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    new-instance v0, LJ4/v4;

    .line 101
    .line 102
    const/4 v1, -0x1

    .line 103
    invoke-direct {v0, v1}, LJ4/v4;-><init>(I)V

    .line 104
    .line 105
    .line 106
    goto :goto_4

    .line 107
    :goto_3
    const-string v1, "Custom command cancelled"

    .line 108
    .line 109
    invoke-static {v1, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    new-instance v0, LJ4/v4;

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    invoke-direct {v0, v1}, LJ4/v4;-><init>(I)V

    .line 116
    .line 117
    .line 118
    :goto_4
    iget-object v1, v0, LJ4/v4;->b:Landroid/os/Bundle;

    .line 119
    .line 120
    iget-object p0, p0, LJ4/U2;->c:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast p0, Landroid/os/ResultReceiver;

    .line 123
    .line 124
    iget v0, v0, LJ4/v4;->a:I

    .line 125
    .line 126
    invoke-virtual {p0, v0, v1}, Landroid/os/ResultReceiver;->send(ILandroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
