.class public Lx7/e$h;
.super Ljava/net/CacheResponse;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public final a:Lx7/e$g;

.field public final b:Ljava/io/FileInputStream;


# direct methods
.method public constructor <init>(Lx7/e$g;Ljava/io/FileInputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/net/CacheResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx7/e$h;->a:Lx7/e$g;

    .line 5
    .line 6
    iput-object p2, p0, Lx7/e$h;->b:Ljava/io/FileInputStream;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/io/FileInputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e$h;->b:Ljava/io/FileInputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getBody()Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lx7/e$h;->a()Ljava/io/FileInputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getHeaders()Ljava/util/Map;
    .locals 1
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
    iget-object v0, p0, Lx7/e$h;->a:Lx7/e$g;

    .line 2
    .line 3
    invoke-static {v0}, Lx7/e$g;->b(Lx7/e$g;)Lx7/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lx7/c;->t()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
