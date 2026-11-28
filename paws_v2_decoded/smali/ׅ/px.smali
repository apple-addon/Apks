.class public final Lׅ/px;
.super Lׅ/uy1;
.source "_"


# instance fields
.field public final synthetic В:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/px;->В:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final x(Landroid/content/Context;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;I)V
    .locals 1

    .line 1
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string p3, "dialog_msg_on_update"

    .line 4
    .line 5
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    const p3, 0x7f0d015b

    .line 16
    .line 17
    .line 18
    invoke-static {p1, p3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const p3, 0x7f0d0049

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-interface {p1, p3, v0, v0, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final Х(Landroid/content/Context;Lׅ/ae1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Landroid/net/Uri;)V
    .locals 0

    .line 1
    new-instance p1, Lׅ/g52;

    .line 2
    .line 3
    invoke-direct {p1, p4, p2}, Lׅ/g52;-><init>(Landroid/net/Uri;Lׅ/ae1;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lׅ/px;->В:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 7
    .line 8
    const p3, 0x7f0d015b

    .line 9
    .line 10
    .line 11
    invoke-static {p2, p3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const p3, 0x7f0d004b

    .line 16
    .line 17
    .line 18
    const/4 p4, 0x0

    .line 19
    invoke-interface {p2, p3, p4, p4, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
