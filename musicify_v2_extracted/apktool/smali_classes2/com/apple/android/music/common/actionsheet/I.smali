.class public final synthetic Lcom/apple/android/music/common/actionsheet/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/data/emoji/db/entities/Emoji;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/I;->a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/I;->b:Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/I;->a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/I;->b:Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->a(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
