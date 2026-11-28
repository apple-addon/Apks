.class public final Lcom/apple/android/music/profiles2/ArtistViewModel$n$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistViewModel$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n$a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x1

    .line 10
    if-ne p2, v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    array-length p2, p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n$a;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 23
    .line 24
    sget-object p2, Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;->GENERIC_PROFILE:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->handleProfileRequestResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    :goto_0
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
