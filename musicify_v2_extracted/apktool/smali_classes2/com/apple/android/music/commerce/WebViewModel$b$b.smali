.class public final Lcom/apple/android/music/commerce/WebViewModel$b$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/WebViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/WebViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/WebViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getITunes()Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getTelephony()Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;->setPhoneNumber(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v1, "javascript:Android.carrierPhoneNumberRequestFinished(\'"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, "\');"

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    :cond_0
    const-string v0, "javascript:Android.carrierSMSListenerFinished(\'"

    .line 6
    .line 7
    const-string v1, "\');"

    .line 8
    .line 9
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
