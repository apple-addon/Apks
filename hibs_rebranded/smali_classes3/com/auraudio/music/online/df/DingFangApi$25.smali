.class Lcom/auraudio/music/online/df/DingFangApi$25;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/online/df/DingFangApi;->requestTrackInfo(JLcom/auraudio/music/online/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LG2/o$b<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$callback:Lcom/auraudio/music/online/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DingFangApi$25;->val$callback:Lcom/auraudio/music/online/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/online/df/DingFangApi$25;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/online/df/DingFangApi$25;->val$callback:Lcom/auraudio/music/online/e;

    invoke-static {p1}, Lcom/auraudio/music/online/df/DingFangApi;->access$000(Lorg/json/JSONObject;)I

    move-result v1

    invoke-static {p1}, Lcom/auraudio/music/online/df/DingFangApi;->access$100(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/online/e;->onResult(ILjava/lang/Object;)V

    return-void
.end method
