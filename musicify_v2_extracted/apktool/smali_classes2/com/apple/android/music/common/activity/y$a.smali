.class public final Lcom/apple/android/music/common/activity/y$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/y;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        ">;"
    }
.end annotation


# virtual methods
.method public final getContext()Lei/e;
    .locals 0

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p0, LUj/q;->a:LOj/e;

    .line 4
    .line 5
    return-object p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 0

    .line 1
    sget p0, Lcom/apple/android/music/common/activity/y;->X0:I

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method
