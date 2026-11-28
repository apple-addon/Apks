.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/g;->a:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/g;->a:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    invoke-static {v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->a(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V

    return-void
.end method
