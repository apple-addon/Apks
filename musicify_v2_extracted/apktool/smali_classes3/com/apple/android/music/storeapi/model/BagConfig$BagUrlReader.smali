.class public final Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/BagConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "BagUrlReader"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0010\u0010\u000c\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;",
        "",
        "key",
        "",
        "defaultValue",
        "Landroid/net/Uri;",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V",
        "getKey",
        "()Ljava/lang/String;",
        "getDefaultValue",
        "()Landroid/net/Uri;",
        "value",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final defaultValue:Landroid/net/Uri;

.field private final key:Ljava/lang/String;

.field final synthetic this$0:Lcom/apple/android/music/storeapi/model/BagConfig;

.field private value:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/net/Uri;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->this$0:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->key:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->defaultValue:Landroid/net/Uri;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getBag()Lcom/apple/android/music/storeapi/model/Bag;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1, p2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/String;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-static {v0}, Lcom/apple/android/music/storeapi/model/BagConfigKt;->replaceCookie(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object p3, v0

    .line 44
    :cond_1
    :goto_0
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value:Landroid/net/Uri;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getToString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value:Landroid/net/Uri;

    .line 51
    .line 52
    new-instance v0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p2, " -> "

    .line 64
    .line 65
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p0, "\n"

    .line 72
    .line 73
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->setToString(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public final getDefaultValue()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->defaultValue:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final value()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method
