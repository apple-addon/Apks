.class public final Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/BagConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "BagContainsKey"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u000e\u0010\u000c\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;",
        "",
        "key",
        "",
        "defaultValue",
        "",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V",
        "getKey",
        "()Ljava/lang/String;",
        "getDefaultValue",
        "()Z",
        "containsKey",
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
.field private containsKey:Z

.field private final defaultValue:Z

.field private final key:Ljava/lang/String;

.field final synthetic this$0:Lcom/apple/android/music/storeapi/model/BagConfig;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)V"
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
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->this$0:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->key:Ljava/lang/String;

    .line 12
    .line 13
    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->defaultValue:Z

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getBag()Lcom/apple/android/music/storeapi/model/Bag;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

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
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 p3, 0x1

    .line 29
    :cond_0
    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->containsKey:Z

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getToString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->containsKey:Z

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p2, " -> "

    .line 49
    .line 50
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p0, "\n"

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->setToString(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final getDefaultValue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->defaultValue:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final value()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->containsKey:Z

    .line 2
    .line 3
    return p0
.end method
