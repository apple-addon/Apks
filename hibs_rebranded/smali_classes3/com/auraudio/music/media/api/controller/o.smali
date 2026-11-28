.class public final synthetic Lcom/auraudio/music/media/api/controller/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LA7/e;

.field public final synthetic b:Ljava/io/InputStream;

.field public final synthetic c:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/o;->a:LA7/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/o;->b:Ljava/io/InputStream;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/o;->c:Ljava/lang/Exception;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/o;->a:LA7/e;

    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/o;->b:Ljava/io/InputStream;

    iget-object v2, p0, Lcom/auraudio/music/media/api/controller/o;->c:Ljava/lang/Exception;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/media/api/controller/LocalController$1;->b(LA7/e;Ljava/io/InputStream;Ljava/lang/Exception;)V

    return-void
.end method
