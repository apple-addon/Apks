.class public Lcom/auraudio/music/Cayin/MainCayinLanActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/MainCayinLanActivity;->K3()Lja/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lcom/auraudio/music/smartplayer/model/ItemModel;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$e;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/MainCayinLanActivity$e;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->F3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onComplete()V
    .locals 0

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity$e;->a(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    return-void
.end method
