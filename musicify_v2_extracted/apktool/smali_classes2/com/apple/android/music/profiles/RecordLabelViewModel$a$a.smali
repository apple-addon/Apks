.class public final Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/profiles/RecordLabelViewModel;

.field public final synthetic b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/RecordLabelViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;->a:Lcom/apple/android/music/profiles/RecordLabelViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;->b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz p1, :cond_0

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
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;->a:Lcom/apple/android/music/profiles/RecordLabelViewModel;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;->b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 15
    .line 16
    invoke-virtual {p2, p1, p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->handleProfileRequestResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
