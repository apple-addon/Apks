.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->F3(Lj6/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lorg/json/JSONArray;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONArray;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->v3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;Lorg/json/JSONArray;)Lorg/json/JSONArray;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-lez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->x3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$a;->a(Lorg/json/JSONArray;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
