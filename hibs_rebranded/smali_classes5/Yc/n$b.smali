.class public final LYc/n$b;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LYc/n;->d(LRc/M0;)Ljava/util/concurrent/CompletableFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "Ljava/lang/Throwable;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/concurrent/CompletableFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CompletableFuture<",
            "Lac/T0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/CompletableFuture;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/CompletableFuture<",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LYc/n$b;->a:Ljava/util/concurrent/CompletableFuture;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 4
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, LYc/n$b;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lac/T0;->a:Lac/T0;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, LYc/n$b;->a:Ljava/util/concurrent/CompletableFuture;

    sget-object v0, Lac/T0;->a:Lac/T0;

    invoke-static {p1, v0}, Lcom/facebook/appevents/gps/topics/e;->a(Ljava/util/concurrent/CompletableFuture;Ljava/lang/Object;)Z

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LYc/n$b;->a:Ljava/util/concurrent/CompletableFuture;

    invoke-static {v0, p1}, Lcom/facebook/appevents/gps/topics/b;->a(Ljava/util/concurrent/CompletableFuture;Ljava/lang/Throwable;)Z

    :goto_0
    return-void
.end method
