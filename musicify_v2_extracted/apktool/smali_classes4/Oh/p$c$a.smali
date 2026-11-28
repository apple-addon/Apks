.class public final LOh/p$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/p$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LOh/p$b;

.field public final synthetic b:LOh/p$c;


# direct methods
.method public constructor <init>(LOh/p$c;LOh/p$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOh/p$c$a;->b:LOh/p$c;

    .line 5
    .line 6
    iput-object p2, p0, LOh/p$c$a;->a:LOh/p$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LOh/p$c$a;->a:LOh/p$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, LOh/p$b;->d:Z

    .line 5
    .line 6
    iget-object v0, p0, LOh/p$c$a;->b:LOh/p$c;

    .line 7
    .line 8
    iget-object v0, v0, LOh/p$c;->a:Ljava/util/concurrent/PriorityBlockingQueue;

    .line 9
    .line 10
    iget-object p0, p0, LOh/p$c$a;->a:LOh/p$b;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/util/concurrent/PriorityBlockingQueue;->remove(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
