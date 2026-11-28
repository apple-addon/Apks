.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/base/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/Callable;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Callable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/d;->a:Ljava/util/concurrent/Callable;

    return-void
.end method


# virtual methods
.method public final subscribe(Lja/D;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/d;->a:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->a(Ljava/util/concurrent/Callable;Lja/D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
