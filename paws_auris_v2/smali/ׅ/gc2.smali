.class public final synthetic Lׅ/gc2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/core/tasks/OnCompletionListener;


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/core/Disposable;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lru/rustore/sdk/reactive/core/Disposable;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/gc2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gc2;->A:Lru/rustore/sdk/reactive/core/Disposable;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/gc2;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/gc2;->A:Lru/rustore/sdk/reactive/core/Disposable;

    .line 7
    .line 8
    invoke-interface {p1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object p1, p0, Lׅ/gc2;->A:Lru/rustore/sdk/reactive/core/Disposable;

    .line 13
    .line 14
    invoke-interface {p1}, Lru/rustore/sdk/reactive/core/Disposable;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
