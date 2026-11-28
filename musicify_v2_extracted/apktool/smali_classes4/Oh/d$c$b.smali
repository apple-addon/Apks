.class public final LOh/d$c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:LEh/e;

.field public final b:Ljava/lang/Runnable;

.field public final synthetic c:LOh/d$c;


# direct methods
.method public constructor <init>(LOh/d$c;LEh/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOh/d$c$b;->c:LOh/d$c;

    .line 5
    .line 6
    iput-object p2, p0, LOh/d$c$b;->a:LEh/e;

    .line 7
    .line 8
    iput-object p3, p0, LOh/d$c$b;->b:Ljava/lang/Runnable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LOh/d$c$b;->c:LOh/d$c;

    .line 2
    .line 3
    iget-object v1, p0, LOh/d$c$b;->b:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LOh/d$c;->b(Ljava/lang/Runnable;)LAh/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LOh/d$c$b;->a:LEh/e;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p0, v0}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
