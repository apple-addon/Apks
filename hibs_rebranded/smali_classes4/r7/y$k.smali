.class public Lr7/y$k;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu7/Y<",
        "Lr7/b;",
        ">;"
    }
.end annotation


# instance fields
.field public k:Ljava/nio/channels/SocketChannel;

.field public l:Ls7/b;

.field public final synthetic m:Lr7/y;


# direct methods
.method public constructor <init>(Lr7/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/y$k;->m:Lr7/y;

    invoke-direct {p0}, Lu7/Y;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lr7/y;Lr7/y$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lr7/y$k;-><init>(Lr7/y;)V

    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    .line 1
    invoke-super {p0}, Lu7/M;->d()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lr7/y$k;->k:Ljava/nio/channels/SocketChannel;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    :catch_0
    :cond_0
    return-void
.end method
