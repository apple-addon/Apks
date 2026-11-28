.class Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider$1;
.super Ljava/lang/ThreadLocal;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;-><init>(Ljava/lang/Class;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ThreadLocal<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider$1;->this$0:Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public declared-synchronized initialValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider$1;->this$0:Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;->getInstance()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method
