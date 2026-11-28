.class public final synthetic Lcom/auraudio/music/tools/p2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/SmartPlayer$IInstance;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/SmartPlayerApplication;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/p2;->a:Lcom/auraudio/music/tools/SmartPlayerApplication;

    return-void
.end method


# virtual methods
.method public final getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/p2;->a:Lcom/auraudio/music/tools/SmartPlayerApplication;

    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->d(Lcom/auraudio/music/tools/SmartPlayerApplication;)Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    return-object v0
.end method
