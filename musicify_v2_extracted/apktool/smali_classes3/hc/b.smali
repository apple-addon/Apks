.class public final Lhc/b;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/model/CollectionItemView;

.field public final b:Lcom/apple/android/music/model/PageModule;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/PageModule;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhc/b;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput-object p2, p0, Lhc/b;->b:Lcom/apple/android/music/model/PageModule;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lhc/b;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 7
    .line 8
    iget-object p0, p0, Lhc/b;->b:Lcom/apple/android/music/model/PageModule;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lhc/b;->b:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    add-int/lit8 p0, p0, 0x1

    .line 8
    .line 9
    return p0
.end method
