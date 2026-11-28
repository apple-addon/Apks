.class public final Lw9/Q$b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw9/Q;->G(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.MediaApiImpl"
    f = "MediaApiImpl.kt"
    l = {
        0x638,
        0x639,
        0x649,
        0x652,
        0x66c,
        0x674
    }
    m = "getEntityByCustomPath"
.end annotation


# instance fields
.field public a:Loi/l;

.field public b:Lcom/apple/android/music/mediaapi/repository/ErrorResponseFactory;

.field public c:Lw9/a2;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Exception;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lw9/Q;

.field public j:I


# direct methods
.method public constructor <init>(Lw9/Q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw9/Q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw9/Q$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw9/Q$b;->h:Lw9/Q;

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
    iput-object p1, p0, Lw9/Q$b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lw9/Q$b;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lw9/Q$b;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Lw9/Q$b;->h:Lw9/Q;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Lw9/Q;->G(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
