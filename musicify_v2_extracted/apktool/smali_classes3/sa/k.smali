.class public final Lsa/k;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.remoteclient.transport.ProtoSession"
    f = "ProtoSession.kt"
    l = {
        0xb0,
        0xb3
    }
    m = "sendWithReplyAsync"
.end annotation


# instance fields
.field public a:Lsa/f;

.field public b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lsa/f;

.field public e:I


# direct methods
.method public constructor <init>(Lsa/f;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsa/k;->d:Lsa/f;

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
    .locals 1

    .line 1
    iput-object p1, p0, Lsa/k;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lsa/k;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lsa/k;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lsa/k;->d:Lsa/f;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lsa/f;->e(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
