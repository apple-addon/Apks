.class public final Ljb/b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.AuthenticationCoordinator"
    f = "AuthenticationCoordinator.kt"
    l = {
        0xbf,
        0xdb,
        0xef,
        0xfd
    }
    m = "authUsingExistingAccount"
.end annotation


# instance fields
.field public a:Ljb/a;

.field public b:Lwb/h;

.field public c:Lcom/apple/android/music/storeapi/model/ErrorCode;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;

.field public g:I

.field public h:I

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljb/a;

.field public x:I


# direct methods
.method public constructor <init>(Ljb/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljb/b;->l:Ljb/a;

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
    iput-object p1, p0, Ljb/b;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ljb/b;->x:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ljb/b;->x:I

    .line 9
    .line 10
    iget-object p1, p0, Ljb/b;->l:Ljb/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Ljb/a;->a(Lwb/h;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
