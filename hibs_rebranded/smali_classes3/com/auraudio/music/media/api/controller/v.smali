.class public final synthetic Lcom/auraudio/music/media/api/controller/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LA7/e;

.field public final synthetic b:Ljava/io/ByteArrayOutputStream;


# direct methods
.method public synthetic constructor <init>(LA7/e;Ljava/io/ByteArrayOutputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/v;->a:LA7/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/v;->b:Ljava/io/ByteArrayOutputStream;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/v;->a:LA7/e;

    iget-object v1, p0, Lcom/auraudio/music/media/api/controller/v;->b:Ljava/io/ByteArrayOutputStream;

    invoke-static {v0, v1}, Lcom/auraudio/music/media/api/controller/LocalController$3;->d(LA7/e;Ljava/io/ByteArrayOutputStream;)V

    return-void
.end method
