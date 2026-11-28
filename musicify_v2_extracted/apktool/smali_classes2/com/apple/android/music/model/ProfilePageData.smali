.class public Lcom/apple/android/music/model/ProfilePageData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public contentExtras:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public pageModule:Lcom/apple/android/music/model/PageModule;

.field public profileFollowMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/SocialProfileStatus;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/PageModule;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/PageModule;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/SocialProfileStatus;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/model/ProfilePageData;->pageModule:Lcom/apple/android/music/model/PageModule;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/model/ProfilePageData;->profileFollowMap:Ljava/util/Map;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/model/ProfilePageData;->contentExtras:Ljava/util/Map;

    .line 9
    .line 10
    return-void
.end method
