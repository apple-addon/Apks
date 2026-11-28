.class public final Lsa/m;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.remoteclient.transport.ProtoTransport"
    f = "ProtoTransport.kt"
    l = {
        0x100
    }
    m = "sendWithReply-8Mi8wO0"
.end annotation


# instance fields
.field public a:Lsa/l;

.field public b:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

.field public c:J

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lsa/l;

.field public f:I


# direct methods
.method public constructor <init>(Lsa/l;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsa/m;->e:Lsa/l;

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
    .locals 3

    .line 1
    iput-object p1, p0, Lsa/m;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lsa/m;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lsa/m;->f:I

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    iget-object p1, p0, Lsa/m;->e:Lsa/l;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p1, v2, v0, v1, p0}, Lsa/l;->b(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;JLgi/c;)Ljava/io/Serializable;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
