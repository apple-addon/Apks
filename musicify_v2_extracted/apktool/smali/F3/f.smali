.class public interface abstract LF3/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/f$a;
    }
.end annotation


# virtual methods
.method public abstract a(LF3/C;)V
.end method

.method public abstract b(LF3/n;)J
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract close()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public getResponseHeaders()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getUri()Landroid/net/Uri;
.end method
