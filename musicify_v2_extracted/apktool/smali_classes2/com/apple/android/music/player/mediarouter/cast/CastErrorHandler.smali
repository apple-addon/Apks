.class public Lcom/apple/android/music/player/mediarouter/cast/CastErrorHandler;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public handleError(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p0, v0, p1, v1}, Lxb/c;->b(Llb/b;Ljava/util/Map;Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/J;)LNj/r0;

    .line 12
    .line 13
    .line 14
    return-void
.end method
