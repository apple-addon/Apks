.class final Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/emoji/EmojiProvider;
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
        "Landroidx/lifecycle/K;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;->INSTANCE:Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Integer;)V
    .locals 0

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p0

    const/4 p1, 0x2

    if-eq p0, p1, :cond_1

    :goto_0
    invoke-static {}, Lcom/apple/android/music/data/emoji/EmojiProvider;->access$getProviderStatus$cp()Landroidx/lifecycle/MutableLiveData;

    move-result-object p0

    const/4 p1, 0x3

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/data/emoji/EmojiProvider$Companion$handler$1$1;->onChanged(Ljava/lang/Integer;)V

    return-void
.end method
