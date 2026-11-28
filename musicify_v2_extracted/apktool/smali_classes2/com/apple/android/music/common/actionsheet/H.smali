.class public final synthetic Lcom/apple/android/music/common/actionsheet/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/data/emoji/db/entities/Emoji;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/H;->a:Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/H;->b:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/H;->a:Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/H;->b:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->c(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
