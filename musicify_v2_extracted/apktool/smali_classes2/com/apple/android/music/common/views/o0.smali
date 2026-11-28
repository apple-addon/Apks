.class public Lcom/apple/android/music/common/views/o0;
.super Lcom/apple/android/music/common/views/p0;
.source "MusicApp"


# static fields
.field public static final synthetic h:I


# instance fields
.field public e:Z

.field public f:Landroid/graphics/Bitmap;

.field public g:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/views/p0;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/o0;->f:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-super {p0, p1}, Lcom/apple/android/music/common/views/p0;->d(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getBitmapName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "stickerBackground.png"

    .line 2
    .line 3
    return-object p0
.end method

.method public getLayoutRes()I
    .locals 0

    .line 1
    const p0, 0x7f0d03ca

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public setSharePlatform(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/o0;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-void
.end method
