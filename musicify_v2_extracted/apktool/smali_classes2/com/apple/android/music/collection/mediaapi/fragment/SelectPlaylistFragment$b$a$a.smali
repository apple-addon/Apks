.class public final Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$b$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$b$a$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$b$a$a;->a:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
