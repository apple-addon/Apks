.class public final Lcom/apple/android/music/common/N$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/N$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/N;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/common/O;

.field public final b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Z

.field public e:Ljava/lang/String;

.field public f:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/O;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/N$b;->a:Lcom/apple/android/music/common/O;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/N$b;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/common/N$b;->d:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/N$b;->c:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/N$b;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-object p0
.end method

.method public final setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/N$b;->c:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/common/N$b;->d:Z

    .line 5
    .line 6
    return-void
.end method

.method public final setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/N$b;->e:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/common/N$b;->f:Z

    .line 5
    .line 6
    return-void
.end method
