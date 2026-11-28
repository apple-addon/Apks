.class public final Lf9/e;
.super Lcom/apple/android/music/model/CommonHeaderCollectionItem;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lf9/f;


# direct methods
.method public constructor <init>(Lf9/f;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/e;->a:Lf9/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getContentType()I
    .locals 0

    .line 1
    const/16 p0, 0x27

    .line 2
    .line 3
    return p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lf9/e;->a:Lf9/f;

    .line 2
    .line 3
    iget-object p0, p0, Lf9/f;->d0:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lf9/e;->a:Lf9/f;

    .line 2
    .line 3
    iget-wide v0, p0, Lf9/f;->c0:J

    .line 4
    .line 5
    return-wide v0
.end method

.method public final getSubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
