.class public LH5/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final synthetic b:LH5/e;


# direct methods
.method public constructor <init>(LH5/e;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH5/e$a;->b:LH5/e;

    .line 2
    .line 3
    iput-object p2, p0, LH5/e$a;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LH5/e$a;->b:LH5/e;

    .line 2
    .line 3
    iget-object v1, p0, LH5/e$a;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-static {v0, v1}, LH5/e;->a(LH5/e;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)J

    .line 6
    .line 7
    .line 8
    return-void
.end method
