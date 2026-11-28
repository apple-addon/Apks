.class public final LK2/S;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.datastore.core.FileStorageConnection"
    f = "FileStorage.kt"
    l = {
        0xd6,
        0x76
    }
    m = "writeScope"
.end annotation


# instance fields
.field public a:LK2/T;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:LK2/V;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LK2/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/T<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public g:I


# direct methods
.method public constructor <init>(LK2/T;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/S;->f:LK2/T;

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
    iput-object p1, p0, LK2/S;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LK2/S;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LK2/S;->g:I

    .line 9
    .line 10
    iget-object p1, p0, LK2/S;->f:LK2/T;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LK2/T;->a(LK2/J;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
