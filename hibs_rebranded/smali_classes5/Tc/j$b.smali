.class public final LTc/j$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRc/A1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LTc/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LRc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/p<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final synthetic b:LRc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/q<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRc/p;)V
    .locals 1
    .param p1    # LRc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/p<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTc/j$b;->a:LRc/p;

    .line 5
    .line 6
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, LRc/q;

    .line 12
    .line 13
    iput-object p1, p0, LTc/j$b;->b:LRc/q;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()LRc/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LRc/p<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LTc/j$b;->a:LRc/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(LZc/S;I)V
    .locals 1
    .param p1    # LZc/S;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZc/S<",
            "*>;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LTc/j$b;->b:LRc/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LRc/q;->f(LZc/S;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
