.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "DeleteElement"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract key()Ljava/lang/String;
.end method

.method public abstract queryString(Ljava/lang/StringBuilder;)V
.end method
