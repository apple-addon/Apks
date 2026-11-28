.class public final LK2/Z$a;
.super LK2/Z;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK2/Z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LK2/Z<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "TT;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LNj/s;

.field public final c:LK2/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/k0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final d:Lei/e;


# direct methods
.method public constructor <init>(Loi/p;LNj/s;LK2/k0;Lei/e;)V
    .locals 1

    .line 1
    const-string v0, "transform"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callerContext"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LK2/Z$a;->a:Loi/p;

    .line 15
    .line 16
    iput-object p2, p0, LK2/Z$a;->b:LNj/s;

    .line 17
    .line 18
    iput-object p3, p0, LK2/Z$a;->c:LK2/k0;

    .line 19
    .line 20
    iput-object p4, p0, LK2/Z$a;->d:Lei/e;

    .line 21
    .line 22
    return-void
.end method
