.class public final Le7/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/AndroidBundleInfo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final getBagProfile()Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;
    .locals 3

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;

    .line 2
    .line 3
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Llb/a;->a:LCk/b0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v2, "applicationConnector"

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Llb/a;->a:LCk/b0;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const-string v0, "1"

    .line 23
    .line 24
    const-string v1, "AndroidMusic"

    .line 25
    .line 26
    invoke-direct {p0, v1, v0}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo$BagProfile;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v1
.end method

.method public final getIdentifier()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Llb/a;->a:LCk/b0;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const-string p0, "musicAndroid"

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "applicationConnector"

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->b()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const-string p0, "Music"

    .line 9
    .line 10
    return-object p0
.end method

.method public final getVersion()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->l()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const-string p0, "7.0.3"

    .line 9
    .line 10
    return-object p0
.end method
