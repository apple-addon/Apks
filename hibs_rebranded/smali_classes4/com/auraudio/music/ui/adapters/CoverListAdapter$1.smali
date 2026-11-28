.class Lcom/auraudio/music/ui/adapters/CoverListAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/CoverListAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh3/f<",
        "Ljava/io/InputStream;",
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onException(Ljava/lang/Exception;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "Ljava/io/InputStream;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 2
    check-cast p2, Ljava/io/InputStream;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$1;->onException(Ljava/lang/Exception;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;Z)Z

    move-result p1

    return p1
.end method

.method public onResourceReady(LZ2/b;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/b;",
            "Ljava/io/InputStream;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
            ">;ZZ)Z"
        }
    .end annotation

    .line 2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "isFromMemoryCache :"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p2, " ,isFirstResource:"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 1
    check-cast p1, LZ2/b;

    check-cast p2, Ljava/io/InputStream;

    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$1;->onResourceReady(LZ2/b;Ljava/io/InputStream;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
