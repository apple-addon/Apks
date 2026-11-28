.class Lorg/bytedeco/javacpp/indexer/FloatIndexer$1;
.super Lorg/bytedeco/javacpp/indexer/FloatArrayIndexer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/bytedeco/javacpp/indexer/FloatIndexer;->create(Lorg/bytedeco/javacpp/FloatPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/FloatIndexer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$pointer:Lorg/bytedeco/javacpp/FloatPointer;

.field final synthetic val$position:J


# direct methods
.method public constructor <init>([FLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/FloatPointer;J)V
    .locals 0

    .line 1
    iput-object p3, p0, Lorg/bytedeco/javacpp/indexer/FloatIndexer$1;->val$pointer:Lorg/bytedeco/javacpp/FloatPointer;

    .line 2
    .line 3
    iput-wide p4, p0, Lorg/bytedeco/javacpp/indexer/FloatIndexer$1;->val$position:J

    .line 4
    .line 5
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/FloatArrayIndexer;-><init>([FLorg/bytedeco/javacpp/indexer/Index;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public release()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/FloatIndexer$1;->val$pointer:Lorg/bytedeco/javacpp/FloatPointer;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/FloatIndexer$1;->val$position:J

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lorg/bytedeco/javacpp/FloatPointer;->position(J)Lorg/bytedeco/javacpp/FloatPointer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/FloatArrayIndexer;->array:[F

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/FloatPointer;->put([F)Lorg/bytedeco/javacpp/FloatPointer;

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Lorg/bytedeco/javacpp/indexer/FloatArrayIndexer;->release()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
