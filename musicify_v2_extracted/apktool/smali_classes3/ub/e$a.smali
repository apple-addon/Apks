.class public final Lub/e$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lub/e;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.operations.decorators.MescalRequestDecorator"
    f = "MescalRequestDecorator.kt"
    l = {
        0x1c,
        0x39,
        0x3c,
        0x48,
        0x54,
        0x64
    }
    m = "apply"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Lkotlin/jvm/internal/F;

.field public d:Lcom/apple/android/music/storeapi/model/Bag;

.field public e:Ljava/lang/Object;

.field public f:Lob/e;

.field public g:Ljava/util/Iterator;

.field public h:Lkotlin/jvm/internal/F;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lub/e;

.field public l:I


# direct methods
.method public constructor <init>(Lub/e;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lub/e$a;->k:Lub/e;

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
    iput-object p1, p0, Lub/e$a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lub/e$a;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lub/e$a;->l:I

    .line 9
    .line 10
    iget-object p1, p0, Lub/e$a;->k:Lub/e;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lub/e;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
