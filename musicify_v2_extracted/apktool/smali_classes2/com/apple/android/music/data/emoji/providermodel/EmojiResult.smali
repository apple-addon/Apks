.class public final Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0003\u00a2\u0006\u0004\u0008\t\u0010\nR \u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR \u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000f\u0010\u000c\"\u0004\u0008\u0010\u0010\u000eR \u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0011\u0010\u000c\"\u0004\u0008\u0012\u0010\u000e\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
        "",
        "emojiGroups",
        "",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
        "emojiSubGroups",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
        "emojiItems",
        "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
        "<init>",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
        "getEmojiGroups",
        "()Ljava/util/List;",
        "setEmojiGroups",
        "(Ljava/util/List;)V",
        "getEmojiSubGroups",
        "setEmojiSubGroups",
        "getEmojiItems",
        "setEmojiItems",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private emojiGroups:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;"
        }
    .end annotation
.end field

.field private emojiItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;"
        }
    .end annotation
.end field

.field private emojiSubGroups:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;)V"
        }
    .end annotation

    const-string v0, "emojiGroups"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "emojiSubGroups"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "emojiItems"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiGroups:Ljava/util/List;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiSubGroups:Ljava/util/List;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiItems:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    .line 6
    sget-object v0, Lbi/x;->a:Lbi/x;

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final getEmojiGroups()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiGroups:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEmojiItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEmojiSubGroups()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiSubGroups:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setEmojiGroups(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiGroups:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setEmojiItems(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiItems:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setEmojiSubGroups(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->emojiSubGroups:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method
