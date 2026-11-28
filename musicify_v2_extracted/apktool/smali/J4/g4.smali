.class public final synthetic LJ4/g4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LJ4/g4;->a:I

    iput-object p1, p0, LJ4/g4;->b:Ljava/lang/Object;

    iput-object p2, p0, LJ4/g4;->c:Ljava/lang/Object;

    iput-object p3, p0, LJ4/g4;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lz3/y;Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LJ4/g4;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/g4;->b:Ljava/lang/Object;

    iput-object p2, p0, LJ4/g4;->c:Ljava/lang/Object;

    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    iput-object p3, p0, LJ4/g4;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LJ4/g4;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/g4;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg0/b;

    .line 9
    .line 10
    iget-object v1, v0, Lg0/b;->a:Landroid/view/View;

    .line 11
    .line 12
    new-instance v2, Lg0/p;

    .line 13
    .line 14
    iget-object v3, p0, LJ4/g4;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Lg0/v;

    .line 17
    .line 18
    invoke-direct {v2, v3}, Lg0/p;-><init>(Lg0/v;)V

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v1, v2, v3}, Landroid/view/View;->startActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v0, v0, Lg0/b;->h:Landroid/view/ActionMode;

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, LJ4/g4;->d:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lg0/b$b;

    .line 36
    .line 37
    invoke-virtual {p0}, Lg0/b$b;->close()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void

    .line 41
    :pswitch_0
    sget-object v0, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, v0, Lcom/apple/android/music/player/e$a;->a:Ljava/lang/String;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 v0, 0x0

    .line 49
    :goto_0
    iget-object v1, p0, LJ4/g4;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    sget-object v0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 60
    .line 61
    iget-object p0, p0, LJ4/g4;->c:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lz3/y;

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Lcom/apple/android/music/player/e;->D(Lz3/y;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    sget-object v0, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 70
    .line 71
    iget-object p0, p0, LJ4/g4;->d:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    :goto_1
    return-void

    .line 85
    :pswitch_1
    iget-object v0, p0, LJ4/g4;->b:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, LJ4/G2;

    .line 88
    .line 89
    invoke-virtual {v0}, LJ4/G2;->p()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_4

    .line 94
    .line 95
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 96
    .line 97
    iget-object v1, p0, LJ4/g4;->c:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v1, LJ4/i4$d;

    .line 100
    .line 101
    iget-object p0, p0, LJ4/g4;->d:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, LJ4/q2$f;

    .line 104
    .line 105
    invoke-interface {v1, v0, p0}, LJ4/i4$d;->a(LJ4/n4;LJ4/q2$f;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    return-void

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
