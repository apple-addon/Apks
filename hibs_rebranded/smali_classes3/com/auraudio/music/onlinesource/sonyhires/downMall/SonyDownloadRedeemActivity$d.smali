.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->B3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$d;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
