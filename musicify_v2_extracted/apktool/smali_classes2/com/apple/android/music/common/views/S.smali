.class public final synthetic Lcom/apple/android/music/common/views/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/views/S;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/views/S;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/views/S;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/apple/android/music/common/views/S;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/views/S;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/views/S;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setSelectedEmoji(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;->f:[Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, p0}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-boolean v0, p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;->j:Z

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->a()V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;->h:Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/common/views/S;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/music/common/views/S;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Lq8/u3;

    .line 54
    .line 55
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->e1(Lq8/u3;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
