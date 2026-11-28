.class Lcom/auraudio/music/online/sony/SonyHiresProvider$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lja/J;Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Throwable;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/online/sony/SonyHiresProvider;

.field final synthetic val$callback:Lc6/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;->this$0:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;->val$callback:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;->accept(Ljava/lang/Throwable;)V

    return-void
.end method

.method public accept(Ljava/lang/Throwable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;->this$0:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;->val$callback:Lc6/a;

    invoke-static {v0, p1, v1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->access$100(Lcom/auraudio/music/online/sony/SonyHiresProvider;Ljava/lang/Throwable;Lc6/a;)V

    return-void
.end method
