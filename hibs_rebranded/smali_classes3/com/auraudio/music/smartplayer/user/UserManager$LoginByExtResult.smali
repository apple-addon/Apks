.class public Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/user/UserManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LoginByExtResult"
.end annotation


# instance fields
.field public failedMsg:Ljava/lang/String;

.field public isSuccess:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/user/UserManager$LoginByExtResult;->isSuccess:Z

    .line 6
    .line 7
    return-void
.end method
