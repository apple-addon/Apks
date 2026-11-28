.class public interface abstract Lcom/auraudio/music/online/k;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract auth(Ljava/util/Map;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract authAsync(Ljava/util/Map;Landroid/os/Handler;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/os/Handler;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract authAsync(Ljava/util/Map;Lcom/auraudio/music/online/e;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/e;",
            ")V"
        }
    .end annotation
.end method

.method public abstract getProviderId()Ljava/lang/String;
.end method

.method public abstract query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Landroid/os/Handler;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/os/Handler;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/online/e;",
            ")V"
        }
    .end annotation
.end method

.method public abstract requestPermission(Landroid/net/Uri;Ljava/util/Map;Lcom/auraudio/music/online/c;Landroid/os/Handler;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/c;",
            "Landroid/os/Handler;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract requestPermission(Landroid/net/Uri;Ljava/util/Map;Lcom/auraudio/music/online/e;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/e;",
            ")V"
        }
    .end annotation
.end method
