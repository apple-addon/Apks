.class public final synthetic Lcom/apple/android/music/common/views/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/X;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/X;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/W;->a:Lcom/apple/android/music/common/views/X;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/common/views/W;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/views/W;->a:Lcom/apple/android/music/common/views/X;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/music/common/views/X;->e:Ljava/util/List;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/common/views/W;->b:I

    .line 8
    .line 9
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getEmojiInUnicode()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-eqz p0, :cond_1

    .line 24
    .line 25
    iget-object p1, p1, Lcom/apple/android/music/common/views/X;->d:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 26
    .line 27
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->updateEmojiKeySelected(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method
