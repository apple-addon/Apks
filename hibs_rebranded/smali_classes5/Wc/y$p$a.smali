.class public final LWc/y$p$a;
.super Lmc/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/y$p;->e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lmc/f;
    c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$reduce$2"
    f = "Reduce.kt"
    i = {}
    l = {
        0x19
    }
    m = "emit"
    n = {}
    s = {}
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LWc/y$p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/y$p<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public constructor <init>(LWc/y$p;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/y$p<",
            "-TT;>;",
            "Ljc/d<",
            "-",
            "LWc/y$p$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWc/y$p$a;->c:LWc/y$p;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lmc/d;-><init>(Ljc/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iput-object p1, p0, LWc/y$p$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LWc/y$p$a;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LWc/y$p$a;->d:I

    .line 9
    .line 10
    iget-object p1, p0, LWc/y$p$a;->c:LWc/y$p;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LWc/y$p;->e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
