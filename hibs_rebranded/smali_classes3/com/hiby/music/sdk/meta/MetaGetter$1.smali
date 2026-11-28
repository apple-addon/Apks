.class Lcom/hiby/music/sdk/meta/MetaGetter$1;
.super Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/sdk/meta/MetaGetter;->init(Lcom/hiby/music/sdk/meta/MetaGetter$IPersists;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/meta/MetaGetter;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/meta/MetaGetter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$1;->this$0:Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$SimpleMediaEventListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStreamStart(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$1;->this$0:Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->access$200(Lcom/hiby/music/sdk/meta/MetaGetter;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
