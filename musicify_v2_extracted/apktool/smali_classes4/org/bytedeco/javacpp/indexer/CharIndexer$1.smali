.class Lorg/bytedeco/javacpp/indexer/CharIndexer$1;
.super Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/bytedeco/javacpp/indexer/CharIndexer;->create(Lorg/bytedeco/javacpp/CharPointer;Lorg/bytedeco/javacpp/indexer/Index;Z)Lorg/bytedeco/javacpp/indexer/CharIndexer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$pointer:Lorg/bytedeco/javacpp/CharPointer;

.field final synthetic val$position:J


# direct methods
.method public constructor <init>([CLorg/bytedeco/javacpp/indexer/Index;Lorg/bytedeco/javacpp/CharPointer;J)V
    .locals 0

    .line 1
    iput-object p3, p0, Lorg/bytedeco/javacpp/indexer/CharIndexer$1;->val$pointer:Lorg/bytedeco/javacpp/CharPointer;

    .line 2
    .line 3
    iput-wide p4, p0, Lorg/bytedeco/javacpp/indexer/CharIndexer$1;->val$position:J

    .line 4
    .line 5
    invoke-direct {p0, p1, p2}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;-><init>([CLorg/bytedeco/javacpp/indexer/Index;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public release()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/indexer/CharIndexer$1;->val$pointer:Lorg/bytedeco/javacpp/CharPointer;

    .line 2
    .line 3
    iget-wide v1, p0, Lorg/bytedeco/javacpp/indexer/CharIndexer$1;->val$position:J

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lorg/bytedeco/javacpp/CharPointer;->position(J)Lorg/bytedeco/javacpp/CharPointer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->array:[C

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/CharPointer;->put([C)Lorg/bytedeco/javacpp/CharPointer;

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Lorg/bytedeco/javacpp/indexer/CharArrayIndexer;->release()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
