.class public final Lcom/apple/android/music/common/N0;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/O0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/N0;->a:Lcom/apple/android/music/common/O0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/N0;->a:Lcom/apple/android/music/common/O0;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string p0, ""

    .line 7
    .line 8
    return-object p0
.end method
