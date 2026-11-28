.class public final Lsb/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.networking.client.NetClientImpl_OkHttp"
    f = "NetClientImpl_OkHttp.kt"
    l = {
        0x16b
    }
    m = "sendRequest"
.end annotation


# instance fields
.field public a:Lsb/g;

.field public b:Lcom/apple/android/music/storeapi/modelprivate/Request;

.field public c:Ljk/A;

.field public d:Lkotlin/jvm/internal/F;

.field public e:Lkotlin/jvm/internal/F;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lsb/g;

.field public h:I


# direct methods
.method public constructor <init>(Lsb/g;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsb/h;->g:Lsb/g;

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
    iput-object p1, p0, Lsb/h;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lsb/h;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lsb/h;->h:I

    .line 9
    .line 10
    iget-object p1, p0, Lsb/h;->g:Lsb/g;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lsb/g;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
