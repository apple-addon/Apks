.class public abstract Lcom/apple/android/music/data/emoji/db/EmojiDatabase;
.super Landroidx/room/w;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/EmojiDatabase;",
        "Landroidx/room/w;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;",
        "emojiGroupDao",
        "()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;",
        "emojiSubGroupDao",
        "()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;",
        "emojiDao",
        "()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;",
        "emojiRecentlyUsedDao",
        "()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;",
        "Companion",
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
.field public static final $stable:I = 0x0

.field public static final Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

.field private static final EMOJI_DATABASE_NAME:Ljava/lang/String; = "emoji.db"

.field private static final TAG:Ljava/lang/String;

.field private static volatile instance:Lcom/apple/android/music/data/emoji/db/EmojiDatabase;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->Companion:Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/room/w;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getInstance$cp()Lcom/apple/android/music/data/emoji/db/EmojiDatabase;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->instance:Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setInstance$cp(Lcom/apple/android/music/data/emoji/db/EmojiDatabase;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/data/emoji/db/EmojiDatabase;->instance:Lcom/apple/android/music/data/emoji/db/EmojiDatabase;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public abstract emojiDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;
.end method

.method public abstract emojiGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;
.end method

.method public abstract emojiRecentlyUsedDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;
.end method

.method public abstract emojiSubGroupDao()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;
.end method
