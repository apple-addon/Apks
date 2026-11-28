.class public final LE1/X;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation


# instance fields
.field public final a:LE1/N;

.field public final b:LE1/E;


# direct methods
.method public constructor <init>(LE1/N;LE1/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE1/X;->a:LE1/N;

    .line 5
    .line 6
    iput-object p2, p0, LE1/X;->b:LE1/E;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LE1/L;LE1/L;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE1/X;->a:LE1/N;

    .line 2
    .line 3
    iget-object v0, v0, LE1/N;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LE1/X;

    .line 10
    .line 11
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, LE1/X;->b:LE1/E;

    .line 18
    .line 19
    invoke-interface {p0, p1, p2}, LE1/E;->d(LE1/L;LE1/L;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
