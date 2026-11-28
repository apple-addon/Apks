.class Lcom/hiby/music/roon/RoonServer$2;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/roon/RoonServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/roon/RoonServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/roon/RoonServer;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer$2;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$2;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->updateSingepath()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
