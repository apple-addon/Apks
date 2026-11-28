.class public final Lׅ/ne0;
.super Lׅ/yw1;
.source "_"


# instance fields
.field public final A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public X:Lcom/maxmpz/widget/app/PseudoAlertDialog;

.field public final x:Lׅ/se0;

.field public final y:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/tm;)V
    .locals 2

    .line 1
    const p2, 0x7f0d03aa

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-direct {p0, p2}, Lׅ/yw1;-><init>(Lcom/maxmpz/widget/MsgBus;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/ne0;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 12
    .line 13
    new-instance p2, Lׅ/t10;

    .line 14
    .line 15
    new-instance v0, Lׅ/О;

    .line 16
    .line 17
    const/16 v1, 0xf

    .line 18
    .line 19
    invoke-direct {v0, v1, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p2, v0}, Lׅ/t10;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Lׅ/se0;

    .line 26
    .line 27
    invoke-direct {v0, p1, p2}, Lׅ/se0;-><init>(Landroid/content/Context;Lׅ/t10;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/ne0;->x:Lׅ/se0;

    .line 31
    .line 32
    new-instance p1, Landroid/os/Handler;

    .line 33
    .line 34
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lׅ/ne0;->y:Landroid/os/Handler;

    .line 42
    .line 43
    return-void
.end method
