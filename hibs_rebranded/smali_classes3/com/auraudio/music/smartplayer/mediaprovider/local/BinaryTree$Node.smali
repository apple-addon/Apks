.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Node"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field data:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field leftChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

.field rightChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->leftChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->rightChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->data:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method
