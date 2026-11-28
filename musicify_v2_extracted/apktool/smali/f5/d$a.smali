.class public final Lf5/d$a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf5/d;->F0(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.room.coroutines.ConnectionPoolImpl"
    f = "ConnectionPoolImpl.kt"
    l = {
        0x72,
        0x76,
        0x21d,
        0x93
    }
    m = "useConnection"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Lf5/h;

.field public d:Lkotlin/jvm/internal/F;

.field public e:Lei/e;

.field public f:Lkotlin/jvm/internal/F;

.field public g:Z

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic j:Lf5/d;

.field public k:I


# direct methods
.method public constructor <init>(Lf5/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf5/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lf5/d$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf5/d$a;->j:Lf5/d;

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
    iput-object p1, p0, Lf5/d$a;->h:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lf5/d$a;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lf5/d$a;->k:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lf5/d$a;->j:Lf5/d;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p0}, Lf5/d;->F0(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
