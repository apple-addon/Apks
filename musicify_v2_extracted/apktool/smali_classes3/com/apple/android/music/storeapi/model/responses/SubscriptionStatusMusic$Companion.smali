.class public final Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;",
        "",
        "<init>",
        "()V",
        "getDisabledSubscription",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getDisabledSubscription()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;
    .locals 17

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 2
    .line 3
    const/16 v15, 0x3ffe

    .line 4
    .line 5
    const/16 v16, 0x0

    .line 6
    .line 7
    const-string v1, "Disabled"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v10, 0x0

    .line 18
    const/4 v11, 0x0

    .line 19
    const/4 v12, 0x0

    .line 20
    const/4 v13, 0x0

    .line 21
    const/4 v14, 0x0

    .line 22
    invoke-direct/range {v0 .. v16}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZILkotlin/jvm/internal/g;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method
