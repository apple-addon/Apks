.class public final synthetic Lׅ/xh;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/ar0;

.field public final synthetic B:I

.field public final synthetic X:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lׅ/ar0;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/xh;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xh;->A:Lׅ/ar0;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/xh;->X:Ljava/util/ArrayList;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/xh;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/xh;->X:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/xh;->A:Lׅ/ar0;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget v0, Lcom/auris/audioplayer/data/external/BrowserService;->e:I

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    sget v0, Lcom/auris/audioplayer/data/external/BrowserService;->e:I

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    sget v0, Lcom/auris/audioplayer/data/external/BrowserService;->e:I

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Lׅ/ar0;->A(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
