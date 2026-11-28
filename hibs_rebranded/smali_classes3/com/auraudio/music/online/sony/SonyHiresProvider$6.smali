.class Lcom/auraudio/music/online/sony/SonyHiresProvider$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardReposeBody(Lja/B;Lc6/a;)V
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
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$6;->this$0:Lcom/auraudio/music/online/sony/SonyHiresProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$6;->val$callback:Lc6/a;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider$6;->accept(Ljava/lang/Throwable;)V

    return-void
.end method

.method public accept(Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider$6;->val$callback:Lc6/a;

    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    return-void
.end method
