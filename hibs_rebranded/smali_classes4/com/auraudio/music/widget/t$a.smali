.class public Lcom/auraudio/music/widget/t$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/t;->c()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/t;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/t$a;->a:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/t$a;->a:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/widget/t;->e(Lcom/auraudio/music/widget/t;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/widget/t$a;->a:Lcom/auraudio/music/widget/t;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/auraudio/music/widget/t;->h:Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->d(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {p1, v1}, Lcom/auraudio/music/widget/t;->f(Lcom/auraudio/music/widget/t;Ljava/util/List;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SwapItemAdapter;->setData(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
