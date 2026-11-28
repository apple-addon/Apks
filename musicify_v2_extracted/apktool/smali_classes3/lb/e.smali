.class public final Llb/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.api.StoreApi"
    f = "StoreApi.kt"
    l = {
        0xc7,
        0xce
    }
    m = "signIn"
.end annotation


# instance fields
.field public a:Llb/b;

.field public b:Lcom/apple/android/music/storeapi/model/ErrorCode;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Llb/b;

.field public e:I


# direct methods
.method public constructor <init>(Llb/b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llb/e;->d:Llb/b;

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
    iput-object p1, p0, Llb/e;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Llb/e;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Llb/e;->e:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, Llb/e;->d:Llb/b;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p0}, Llb/b;->j(ZLgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
