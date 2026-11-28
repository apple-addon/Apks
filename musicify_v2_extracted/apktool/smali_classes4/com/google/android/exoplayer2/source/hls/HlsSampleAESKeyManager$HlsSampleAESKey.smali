.class public Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HlsSampleAESKey"
.end annotation


# instance fields
.field public final aesSampleKey:[B

.field public final encryptionMethodType:I

.field public final persistentKey:Z

.field public final sourceId:I


# direct methods
.method public constructor <init>(I[BIZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->sourceId:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->aesSampleKey:[B

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->encryptionMethodType:I

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/google/android/exoplayer2/source/hls/HlsSampleAESKeyManager$HlsSampleAESKey;->persistentKey:Z

    .line 11
    .line 12
    return-void
.end method
