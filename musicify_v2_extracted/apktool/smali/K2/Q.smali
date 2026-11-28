.class public final LK2/Q;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.datastore.core.FileStorageConnection"
    f = "FileStorage.kt"
    l = {
        0x65
    }
    m = "readScope"
.end annotation


# instance fields
.field public a:LK2/T;

.field public b:LK2/M;

.field public c:Z

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:LK2/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/T<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>(LK2/T;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/Q;->e:LK2/T;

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
    iput-object p1, p0, LK2/Q;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LK2/Q;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LK2/Q;->f:I

    .line 9
    .line 10
    iget-object p1, p0, LK2/Q;->e:LK2/T;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LK2/T;->b(LK2/m0;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
