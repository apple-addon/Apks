.class public final LOh/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LOh/d$b;

.field public final synthetic b:LOh/d;


# direct methods
.method public constructor <init>(LOh/d;LOh/d$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOh/d$a;->b:LOh/d;

    .line 5
    .line 6
    iput-object p2, p0, LOh/d$a;->a:LOh/d$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LOh/d$a;->a:LOh/d$b;

    .line 2
    .line 3
    iget-object v1, v0, LOh/d$b;->b:LEh/e;

    .line 4
    .line 5
    iget-object p0, p0, LOh/d$a;->b:LOh/d;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LOh/d;->c(Ljava/lang/Runnable;)LAh/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {v1, p0}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
