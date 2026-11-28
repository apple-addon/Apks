.class public Lcom/apple/android/music/model/SocialProfileSuggestedHandlesResponse;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field public suggestedHandles:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "suggestions"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/SocialProfileSuggestedHandlesResponse;->suggestedHandles:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getSuggestedHandles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfileSuggestedHandlesResponse;->suggestedHandles:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
