.class public Lcom/auraudio/music/media/api/controller/BaseController$MapPair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/controller/BaseController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MapPair"
.end annotation


# instance fields
.field private key:Ljava/lang/String;

.field private value:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/media/api/controller/BaseController$MapPair;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static of(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/media/api/controller/BaseController$MapPair;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p0, v0, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->key:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, v0, Lcom/auraudio/music/media/api/controller/BaseController$MapPair;->value:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method
