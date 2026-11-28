.class public Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN2/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;->b(Ljava/io/InputStream;II)LN2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN2/c<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/io/InputStream;

.field public final synthetic b:Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;Ljava/io/InputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;->b:Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;->a:Ljava/io/InputStream;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    const-string v1, "PassthroughDataFetcher"

    .line 9
    .line 10
    const-string v2, "Cannot clean up after stream"

    .line 11
    .line 12
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    :goto_0
    return-void
.end method

.method public bridge synthetic b(LI2/p;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;->c(LI2/p;)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(LI2/p;)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object p1
.end method

.method public cancel()V
    .locals 0

    return-void
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;->c(Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$b;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
