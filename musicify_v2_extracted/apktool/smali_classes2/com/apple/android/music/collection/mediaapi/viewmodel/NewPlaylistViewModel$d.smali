.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->waitForSaveToComplete(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "LDh/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$d;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    check-cast p1, Lw6/c;

    .line 2
    .line 3
    const-string v0, "cloudServiceEvent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, Lw6/c;->a:Lw6/c$a;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, Lw6/c;->a:Lw6/c$a;

    .line 17
    .line 18
    sget-object v1, Lw6/c$a;->ENTITY_CHANGE_EVENT:Lw6/c$a;

    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    instance-of v0, p1, Lw6/b;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    check-cast p1, Lw6/b;

    .line 27
    .line 28
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$d;->a:J

    .line 29
    .line 30
    iget-wide p0, p1, Lw6/b;->b:J

    .line 31
    .line 32
    cmp-long p0, p0, v0

    .line 33
    .line 34
    if-nez p0, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return p0
.end method
