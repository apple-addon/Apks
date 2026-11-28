.class public final LVc/b$c;
.super Lcc/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LVc/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcc/h<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final a:Lyc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/p<",
            "TK;TV;TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final synthetic b:LVc/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVc/b<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LVc/b;Lyc/p;)V
    .locals 0
    .param p1    # LVc/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/p<",
            "-TK;-TV;+TE;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LVc/b$c;->b:LVc/b;

    .line 2
    .line 3
    invoke-direct {p0}, Lcc/h;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LVc/b$c;->a:Lyc/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget-object v0, p0, LVc/b$c;->b:LVc/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcc/g;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public add(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, LVc/c;->c()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p1, Lac/y;

    .line 5
    .line 6
    invoke-direct {p1}, Lac/y;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, LVc/b;->n()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LVc/b$c;->b:LVc/b;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LVc/b$a;

    .line 12
    .line 13
    iget-object v1, p0, LVc/b$c;->a:Lyc/p;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LVc/b$a;->g(Lyc/p;)Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method
