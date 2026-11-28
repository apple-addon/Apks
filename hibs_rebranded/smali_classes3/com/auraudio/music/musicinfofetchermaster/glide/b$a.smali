.class public Lcom/auraudio/music/musicinfofetchermaster/glide/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/musicinfofetchermaster/glide/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LT2/m<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LT2/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/k<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LT2/k;

    .line 5
    .line 6
    const/16 v1, 0x1f4

    .line 7
    .line 8
    invoke-direct {v0, v1}, LT2/k;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/b$a;->a:LT2/k;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;LT2/c;)LT2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LT2/c;",
            ")",
            "LT2/l<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/auraudio/music/musicinfofetchermaster/glide/b;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/glide/b$a;->a:LT2/k;

    .line 4
    .line 5
    invoke-direct {p1, p2}, Lcom/auraudio/music/musicinfofetchermaster/glide/b;-><init>(LT2/k;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method
