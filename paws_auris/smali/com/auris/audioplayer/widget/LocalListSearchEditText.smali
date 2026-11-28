.class public final Lcom/auris/audioplayer/widget/LocalListSearchEditText;
.super Lׅ/jm0;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jm0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/jm0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lׅ/jm0;->с:Z

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/jm0;->О:Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/jm0;->A()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
