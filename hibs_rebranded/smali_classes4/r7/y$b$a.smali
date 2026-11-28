.class public Lr7/y$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/z;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/y$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/nio/channels/ServerSocketChannel;

.field public final synthetic b:Lr7/X;

.field public final synthetic c:Ljava/nio/channels/SelectionKey;

.field public final synthetic d:Lr7/y$b;


# direct methods
.method public constructor <init>(Lr7/y$b;Ljava/nio/channels/ServerSocketChannel;Lr7/X;Ljava/nio/channels/SelectionKey;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/y$b$a;->d:Lr7/y$b;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/y$b$a;->a:Ljava/nio/channels/ServerSocketChannel;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/y$b$a;->b:Lr7/X;

    .line 6
    .line 7
    iput-object p4, p0, Lr7/y$b$a;->c:Ljava/nio/channels/SelectionKey;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getLocalPort()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/y$b$a;->a:Ljava/nio/channels/ServerSocketChannel;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/ServerSocketChannel;->socket()Ljava/net/ServerSocket;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public stop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/y$b$a;->b:Lr7/X;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/io/Closeable;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 8
    .line 9
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, Lr7/y$b$a;->c:Ljava/nio/channels/SelectionKey;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->cancel()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    :catch_0
    return-void
.end method
