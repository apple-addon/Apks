.class public final Lq9/j;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.collaboration.CollaborationImpl"
    f = "CollaborationImpl.kt"
    l = {
        0x1e0
    }
    m = "resetPlaylistCollaborationInviteUrl"
.end annotation


# instance fields
.field public a:Lq9/l;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lq9/l;

.field public d:I


# direct methods
.method public constructor <init>(Lq9/l;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq9/j;->c:Lq9/l;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, Lq9/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lq9/j;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lq9/j;->d:I

    .line 9
    .line 10
    iget-object p1, p0, Lq9/j;->c:Lq9/l;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1, p0}, Lq9/l;->j(JLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
