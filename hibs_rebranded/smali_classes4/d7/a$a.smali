.class public Ld7/a$a;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "Ld7/a$b;",
        ">;",
        "Ljava/lang/Comparable<",
        "Ld7/a$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ld7/a$b;

.field public final synthetic b:Ld7/a;


# direct methods
.method public constructor <init>(Ld7/a;Ld7/a$b;)V
    .locals 0
    .param p1    # Ld7/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Ld7/a$a;->b:Ld7/a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Ld7/a$a;->a:Ld7/a$b;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(Ld7/a$a;)I
    .locals 4
    .param p1    # Ld7/a$a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Ld7/a$a;->a:Ld7/a$b;

    .line 2
    .line 3
    invoke-static {v0}, Ld7/a$b;->a(Ld7/a$b;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p1, Ld7/a$a;->a:Ld7/a$b;

    .line 8
    .line 9
    invoke-static {p1}, Ld7/a$b;->a(Ld7/a$b;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    sub-long/2addr v0, v2

    .line 14
    long-to-int p1, v0

    .line 15
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p1, Ld7/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld7/a$a;->a(Ld7/a$a;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
