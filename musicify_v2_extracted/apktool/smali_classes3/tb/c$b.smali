.class public final Ltb/c$b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.operations.AMOperation"
    f = "AMOperation.kt"
    l = {
        0xad,
        0xc8,
        0xcc,
        0xe5
    }
    m = "execute$suspendImpl"
.end annotation


# instance fields
.field public a:Ltb/c;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Lkotlin/jvm/internal/B;

.field public e:Ljava/util/ArrayList;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ltb/c;

.field public j:I


# direct methods
.method public constructor <init>(Ltb/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ltb/c$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ltb/c$b;->h:Ltb/c;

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
    iput-object p1, p0, Ltb/c$b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Ltb/c$b;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Ltb/c$b;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Ltb/c$b;->h:Ltb/c;

    .line 11
    .line 12
    invoke-static {p1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
