.class public final Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;
.super Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Item"
.end annotation


# instance fields
.field public final В:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;->В:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getItem()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/reactive/backpressure/buffer/BufferItemType$Item;->В:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
