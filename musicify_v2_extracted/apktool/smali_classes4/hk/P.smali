.class public final Lhk/P;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "kotlinx.serialization.json.internal.JsonTreeReader"
    f = "JsonTreeReader.kt"
    l = {
        0x18
    }
    m = "readObject"
.end annotation


# instance fields
.field public a:Lai/b;

.field public b:Lhk/Q;

.field public c:Ljava/util/LinkedHashMap;

.field public d:Ljava/lang/String;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lhk/Q;

.field public g:I


# direct methods
.method public constructor <init>(Lhk/Q;Lgi/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhk/P;->f:Lhk/Q;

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
    iput-object p1, p0, Lhk/P;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lhk/P;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lhk/P;->g:I

    .line 9
    .line 10
    iget-object p1, p0, Lhk/P;->f:Lhk/Q;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lhk/Q;->a(Lhk/Q;Lai/b;Lgi/a;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
