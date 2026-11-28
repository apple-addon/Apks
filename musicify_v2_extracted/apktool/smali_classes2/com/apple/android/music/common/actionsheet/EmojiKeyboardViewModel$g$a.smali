.class public final Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$g$a;->a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiGroups()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$g$a;->a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getOnEmojiKeySearchLiveData()Landroidx/lifecycle/H;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiItems()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p0, p2, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->access$post(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
