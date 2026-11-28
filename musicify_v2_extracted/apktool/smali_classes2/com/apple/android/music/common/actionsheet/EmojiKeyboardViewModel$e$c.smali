.class public final Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$c;->a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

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
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$c;->a:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiKeysLiveData()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p0, p2, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->access$post(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
