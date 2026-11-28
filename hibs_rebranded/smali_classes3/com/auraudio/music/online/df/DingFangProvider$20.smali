.class Lcom/auraudio/music/online/df/DingFangProvider$20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/online/df/DingFangProvider;->onRequestBuyProduct(ILjava/util/Map;Lcom/auraudio/music/online/p;)Lcom/auraudio/music/online/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/online/df/DingFangProvider;

.field final synthetic val$trId:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DingFangProvider$20;->this$0:Lcom/auraudio/music/online/df/DingFangProvider;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/online/df/DingFangProvider$20;->val$trId:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/DingFangProvider$20;->this$0:Lcom/auraudio/music/online/df/DingFangProvider;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/online/df/DingFangProvider$20;->val$trId:I

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2}, Lcom/auraudio/music/online/df/DingFangProvider;->access$1900(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
