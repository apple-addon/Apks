.class public final LKa/b;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# instance fields
.field public final synthetic c:Lcom/apple/android/music/settings/fragment/f;

.field public final synthetic d:LKa/c;


# direct methods
.method public constructor <init>(LKa/c;Lcom/apple/android/music/settings/fragment/f;Lcom/apple/android/music/settings/fragment/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LKa/b;->d:LKa/c;

    .line 2
    .line 3
    iput-object p3, p0, LKa/b;->c:Lcom/apple/android/music/settings/fragment/f;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 4
    .line 5
    iget-object p0, p0, LKa/b;->d:LKa/c;

    .line 6
    .line 7
    iget-object p0, p0, LKa/c;->d:Landroid/content/Context;

    .line 8
    .line 9
    const v0, 0x7f14038f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {p1, p0}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object p0, p0, LKa/b;->c:Lcom/apple/android/music/settings/fragment/f;

    .line 21
    .line 22
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LKa/b;->c:Lcom/apple/android/music/settings/fragment/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x2

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method
