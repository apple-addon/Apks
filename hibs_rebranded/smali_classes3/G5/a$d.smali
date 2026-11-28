.class public LG5/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG5/a;->B()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LG5/a;


# direct methods
.method public constructor <init>(LG5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG5/a$d;->a:LG5/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG5/a$d;->a:LG5/a;

    .line 2
    .line 3
    invoke-static {v0, p1}, LG5/a;->m(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG5/a$d;->a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
