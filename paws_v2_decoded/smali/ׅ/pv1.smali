.class public abstract Lׅ/pv1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:I

.field public final B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public X:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pv1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    iput p2, p0, Lׅ/pv1;->A:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract B(Landroid/net/Uri;)V
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/pv1;->A:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_3

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/pv1;->X:Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object p1, p0, Lׅ/pv1;->B:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->fileDialogResTag(Landroid/app/Activity;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eq p3, p1, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p0}, Lׅ/pv1;->В()V

    .line 20
    .line 21
    .line 22
    instance-of p1, p5, Landroid/net/Uri;

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    check-cast p5, Landroid/net/Uri;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 p5, 0x0

    .line 30
    :goto_0
    invoke-virtual {p0, p5}, Lׅ/pv1;->B(Landroid/net/Uri;)V

    .line 31
    .line 32
    .line 33
    :cond_3
    :goto_1
    return-void
.end method

.method public final В()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pv1;->X:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/pv1;->X:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    return-void
.end method
