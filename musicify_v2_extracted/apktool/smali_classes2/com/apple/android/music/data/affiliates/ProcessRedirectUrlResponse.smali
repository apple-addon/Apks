.class public Lcom/apple/android/music/data/affiliates/ProcessRedirectUrlResponse;
.super Lcom/apple/android/music/model/BaseResponse;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private redirectUrl:Ljava/lang/String;

.field private setCookies:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getRedirectUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/affiliates/ProcessRedirectUrlResponse;->redirectUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSetCookies()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/affiliates/ProcessRedirectUrlResponse;->setCookies:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
