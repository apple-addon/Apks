.class public final Lru/rustore/sdk/user/profile/model/UserProfile;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/user/profile/model/UserProfile$Companion;
    }
.end annotation


# static fields
.field public static final KEY_USER_ID:Ljava/lang/String; = "userId"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final KEY_VK_ID:Ljava/lang/String; = "vkId"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field public final В:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/user/profile/model/UserProfile;->В:Landroid/os/Bundle;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getUserId()J
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/user/profile/model/UserProfile;->В:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "userId"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getVkId()J
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/user/profile/model/UserProfile;->В:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "vkId"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
