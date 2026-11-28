.class public final LMh/i$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMh/i$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/o<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:LMh/i$a;

.field public final b:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LMh/i$a;Lzh/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/i$a$a;->a:LMh/i$a;

    .line 5
    .line 6
    iput-object p2, p0, LMh/i$a$a;->b:Lzh/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LMh/i$a$a;->a:LMh/i$a;

    .line 2
    .line 3
    invoke-static {p0, p1}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LMh/i$a$a;->b:Lzh/o;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LMh/i$a$a;->b:Lzh/o;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
