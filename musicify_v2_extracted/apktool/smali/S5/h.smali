.class public final synthetic LS5/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LS5/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS5/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LS5/h;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LS5/h;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LS5/h;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LS5/h;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lq8/Me;

    .line 11
    .line 12
    iget-object p0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/widget/TextView;->getLineCount()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;

    .line 23
    .line 24
    iput-object p0, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->a:Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object p0, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->b:Ljava/lang/Integer;

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;->a(Lq8/Me;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_0
    check-cast v0, LX3/I;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    sget p0, LC3/d0;->a:I

    .line 40
    .line 41
    iget-object p0, v0, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 42
    .line 43
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 44
    .line 45
    check-cast v1, Lz3/W;

    .line 46
    .line 47
    iput-object v1, p0, Landroidx/media3/exoplayer/c;->j0:Lz3/W;

    .line 48
    .line 49
    new-instance v0, LC2/c;

    .line 50
    .line 51
    const/4 v2, 0x2

    .line 52
    invoke-direct {v0, v1, v2}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    const/16 v1, 0x19

    .line 56
    .line 57
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 58
    .line 59
    invoke-virtual {p0, v1, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_1
    check-cast v0, Ljava/util/List;

    .line 64
    .line 65
    check-cast v0, Ljava/lang/Iterable;

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, LQ5/a;

    .line 82
    .line 83
    move-object v2, v1

    .line 84
    check-cast v2, LS5/i;

    .line 85
    .line 86
    iget-object v2, v2, LS5/i;->e:Ljava/lang/Object;

    .line 87
    .line 88
    invoke-interface {v0, v2}, LQ5/a;->a(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    return-void

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
