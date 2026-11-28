.class public final LZc/b0$c;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZc/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/p<",
        "LZc/h0;",
        "Ljc/g$b;",
        "LZc/h0;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LZc/b0$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZc/b0$c;

    .line 2
    .line 3
    invoke-direct {v0}, LZc/b0$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZc/b0$c;->a:LZc/b0$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lzc/N;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final c(LZc/h0;Ljc/g$b;)LZc/h0;
    .locals 1
    .param p1    # LZc/h0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/g$b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    instance-of v0, p2, LRc/o1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, LRc/o1;

    .line 6
    .line 7
    iget-object v0, p1, LZc/h0;->a:Ljc/g;

    .line 8
    .line 9
    invoke-interface {p2, v0}, LRc/o1;->c1(Ljc/g;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, p2, v0}, LZc/h0;->a(LRc/o1;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LZc/h0;

    .line 2
    .line 3
    check-cast p2, Ljc/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LZc/b0$c;->c(LZc/h0;Ljc/g$b;)LZc/h0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
