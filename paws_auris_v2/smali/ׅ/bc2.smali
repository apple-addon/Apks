.class public final synthetic Lׅ/bc2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lru/rustore/sdk/imaging/model/ImageRequest;

.field public final synthetic B:I

.field public final synthetic X:Lru/rustore/sdk/imaging/internal/i;


# direct methods
.method public synthetic constructor <init>(Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/i;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/bc2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/bc2;->A:Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/bc2;->X:Lru/rustore/sdk/imaging/internal/i;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/bc2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/bc2;->A:Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/bc2;->X:Lru/rustore/sdk/imaging/internal/i;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lru/rustore/sdk/imaging/internal/i;->b(Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/i;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lׅ/bc2;->A:Lru/rustore/sdk/imaging/model/ImageRequest;

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/bc2;->X:Lru/rustore/sdk/imaging/internal/i;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lru/rustore/sdk/imaging/internal/i;->a(Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/i;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
