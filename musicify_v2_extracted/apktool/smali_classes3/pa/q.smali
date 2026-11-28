.class public final Lpa/q;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.remoteclient.RemoteClient"
    f = "RemoteClient.kt"
    l = {
        0xda,
        0xdb
    }
    m = "previous"
.end annotation


# instance fields
.field public a:Lpa/e;

.field public b:Lpa/e;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lpa/e;

.field public e:I


# direct methods
.method public constructor <init>(Lpa/e;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lpa/q;->d:Lpa/e;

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
    iput-object p1, p0, Lpa/q;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lpa/q;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lpa/q;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lpa/q;->d:Lpa/e;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lpa/e;->n(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
