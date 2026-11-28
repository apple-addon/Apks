.class public final Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy$BufferDropOldest;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "BufferDropOldest"
.end annotation


# instance fields
.field public final В:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy$BufferDropOldest;->В:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lru/rustore/sdk/reactive/backpressure/BackpressureStrategy$BufferDropOldest;->В:I

    .line 2
    .line 3
    return v0
.end method
