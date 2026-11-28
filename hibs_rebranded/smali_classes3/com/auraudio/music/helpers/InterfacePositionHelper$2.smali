.class Lcom/auraudio/music/helpers/InterfacePositionHelper$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/InterfacePositionHelper;->setListFragmentPosition(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/InterfacePositionHelper;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/InterfacePositionHelper;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;->this$0:Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;->val$position:I

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;->val$position:I

    .line 10
    .line 11
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setDeleteFragmentName(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;->this$0:Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->access$000(Lcom/auraudio/music/helpers/InterfacePositionHelper;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
