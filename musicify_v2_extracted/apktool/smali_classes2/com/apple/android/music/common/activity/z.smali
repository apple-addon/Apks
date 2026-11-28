.class public final Lcom/apple/android/music/common/activity/z;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/common/activity/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/y;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/z;->b:Lcom/apple/android/music/common/activity/y;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/common/activity/z;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getDescription()Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f1401d7

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/common/activity/z;->b:Lcom/apple/android/music/common/activity/y;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/z;->a:Z

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const p0, 0x7f1408be

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    return-object v0
.end method

.method public final getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f1401d8

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/common/activity/z;->b:Lcom/apple/android/music/common/activity/y;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/z;->a:Z

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const p0, 0x7f1408bf

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    return-object v0
.end method
