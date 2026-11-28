.class Lcom/auraudio/music/tools/AliJsonUtil$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AliJsonUtil;->getArrayListFromCache(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/List<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field final synthetic val$result:Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AliJsonUtil$4;->val$result:Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/AliJsonUtil$4;->accept(Ljava/util/List;)V

    return-void
.end method

.method public accept(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/AliJsonUtil$4;->val$result:Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;

    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;->arrayList(Ljava/util/List;)V

    return-void
.end method
