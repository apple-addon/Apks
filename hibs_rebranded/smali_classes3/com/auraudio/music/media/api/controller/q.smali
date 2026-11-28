.class public final synthetic Lcom/auraudio/music/media/api/controller/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LA7/e;


# direct methods
.method public synthetic constructor <init>(LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/q;->a:LA7/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/q;->a:LA7/e;

    invoke-static {v0}, Lcom/auraudio/music/media/api/controller/LocalController$2;->c(LA7/e;)V

    return-void
.end method
