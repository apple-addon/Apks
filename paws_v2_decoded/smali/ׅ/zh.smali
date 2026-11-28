.class public final Lׅ/zh;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Lׅ/fq0;

.field public final synthetic x:I

.field public final synthetic y:Lcom/maxmpz/audioplayer/data/external/BrowserService;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/data/external/BrowserService;ILׅ/fq0;II)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/zh;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/zh;->y:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 4
    .line 5
    iput p2, p0, Lׅ/zh;->A:I

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/zh;->X:Lׅ/fq0;

    .line 8
    .line 9
    iput p4, p0, Lׅ/zh;->x:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/zh;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/zh;->x:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iget-object v2, p0, Lׅ/zh;->y:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 10
    .line 11
    iget v3, p0, Lׅ/zh;->A:I

    .line 12
    .line 13
    iget-object v4, p0, Lׅ/zh;->X:Lׅ/fq0;

    .line 14
    .line 15
    invoke-virtual {v2, v3, v4, v0, v1}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->К(ILׅ/fq0;IZ)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget v0, p0, Lׅ/zh;->x:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iget-object v2, p0, Lׅ/zh;->y:Lcom/maxmpz/audioplayer/data/external/BrowserService;

    .line 23
    .line 24
    iget v3, p0, Lׅ/zh;->A:I

    .line 25
    .line 26
    iget-object v4, p0, Lׅ/zh;->X:Lׅ/fq0;

    .line 27
    .line 28
    invoke-virtual {v2, v3, v4, v0, v1}, Lcom/maxmpz/audioplayer/data/external/BrowserService;->К(ILׅ/fq0;IZ)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
