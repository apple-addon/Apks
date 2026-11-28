.class public final Le7/e$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/e;->saveNewAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.bootstrapper.amskit.BasicAccountProvider"
    f = "BasicAccountProvider.kt"
    l = {
        0x43
    }
    m = "saveNewAccount"
.end annotation


# instance fields
.field public a:Le7/e;

.field public b:Lcom/apple/android/music/storeapi/model/Account;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Le7/e;

.field public e:I


# direct methods
.method public constructor <init>(Le7/e;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/e;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Le7/e$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Le7/e$a;->d:Le7/e;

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
    iput-object p1, p0, Le7/e$a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Le7/e$a;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Le7/e$a;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Le7/e$a;->d:Le7/e;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Le7/e;->saveNewAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
