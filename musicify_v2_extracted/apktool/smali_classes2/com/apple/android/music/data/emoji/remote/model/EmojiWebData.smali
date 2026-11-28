.class public final Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0014\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u000e\u0008\u0002\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00000\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0006\u0010\u0015\u001a\u00020\u0008J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0008H\u00c6\u0003J\u000f\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00000\nH\u00c6\u0003JA\u0010\u001b\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00082\u000e\u0008\u0002\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00000\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u00082\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0012R\u0017\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00000\n\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;",
        "",
        "codePoint",
        "",
        "status",
        "Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;",
        "name",
        "isVariation",
        "",
        "emojiVariations",
        "",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)V",
        "getCodePoint",
        "()Ljava/lang/String;",
        "getStatus",
        "()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;",
        "getName",
        "()Z",
        "getEmojiVariations",
        "()Ljava/util/List;",
        "isValid",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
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
.field private final codePoint:Ljava/lang/String;

.field private final emojiVariations:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;",
            ">;"
        }
    .end annotation
.end field

.field private final isVariation:Z

.field private final name:Ljava/lang/String;

.field private final status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;",
            ">;)V"
        }
    .end annotation

    const-string v0, "codePoint"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "status"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "emojiVariations"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 5
    iput-boolean p4, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    .line 7
    new-instance p5, Ljava/util/ArrayList;

    invoke-direct {p5}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;-><init>(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 14
    .line 15
    if-eqz p7, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 20
    .line 21
    if-eqz p7, :cond_3

    .line 22
    .line 23
    iget-boolean p4, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 26
    .line 27
    if-eqz p6, :cond_4

    .line 28
    .line 29
    iget-object p5, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 30
    .line 31
    :cond_4
    move p6, p4

    .line 32
    move-object p7, p5

    .line 33
    move-object p4, p2

    .line 34
    move-object p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->copy(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component5()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;",
            ">;)",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;"
        }
    .end annotation

    .line 1
    const-string p0, "codePoint"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "status"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "name"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "emojiVariations"

    .line 17
    .line 18
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    .line 22
    .line 23
    move-object v1, p1

    .line 24
    move-object v2, p2

    .line 25
    move-object v3, p3

    .line 26
    move v4, p4

    .line 27
    move-object v5, p5

    .line 28
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;-><init>(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 45
    .line 46
    if-eq v1, v3, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 52
    .line 53
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    return v0
.end method

.method public final getCodePoint()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEmojiVariations()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatus()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v2, v1, v0}, LJ3/C;->a(IILjava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-boolean v2, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 25
    .line 26
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    add-int/2addr p0, v0

    .line 37
    return p0
.end method

.method public final isValid()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->INSTANCE:Lcom/apple/android/music/data/emoji/util/EmojiFileParser;

    .line 20
    .line 21
    const-string v1, "fully-qualified"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/apple/android/music/data/emoji/util/EmojiFileParser;->getEmojiStatusValue(Ljava/lang/String;)Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-ne p0, v0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final isVariation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->status:Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->name:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->isVariation:Z

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;->emojiVariations:Ljava/util/List;

    .line 10
    .line 11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v5, "EmojiWebData(codePoint="

    .line 14
    .line 15
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ", status="

    .line 22
    .line 23
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ", name="

    .line 30
    .line 31
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", isVariation="

    .line 38
    .line 39
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", emojiVariations="

    .line 46
    .line 47
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p0, ")"

    .line 54
    .line 55
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method
