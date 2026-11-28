.class public final LRc/M$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LRc/M;->a(Ljc/g;Ljc/g;Z)Ljc/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/p<",
        "Ljc/g;",
        "Ljc/g$b;",
        "Ljc/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LRc/M$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LRc/M$a;

    .line 2
    .line 3
    invoke-direct {v0}, LRc/M$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LRc/M$a;->a:LRc/M$a;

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
.method public final c(Ljc/g;Ljc/g$b;)Ljc/g;
    .locals 1
    .param p1    # Ljc/g;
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
    instance-of v0, p2, LRc/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, LRc/K;

    .line 6
    .line 7
    invoke-interface {p2}, LRc/K;->i0()LRc/K;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p1, p2}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-interface {p1, p2}, Ljc/g;->y1(Ljc/g;)Ljc/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljc/g;

    .line 2
    .line 3
    check-cast p2, Ljc/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LRc/M$a;->c(Ljc/g;Ljc/g$b;)Ljc/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
