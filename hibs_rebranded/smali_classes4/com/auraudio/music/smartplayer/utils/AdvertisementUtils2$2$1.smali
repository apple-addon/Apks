.class Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lretrofit2/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lretrofit2/Callback<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2$1;->this$1:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2$1;->this$1:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;->this$0:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->listener:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;->onFiald()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;",
            "Lretrofit2/Response<",
            "Lokhttp3/ResponseBody;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lokhttp3/ResponseBody;

    .line 6
    .line 7
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->bytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([B)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2$1;->this$1:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;->this$0:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->listener:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;->onResponse(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
