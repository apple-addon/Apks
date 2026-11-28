.class public final synthetic Lcom/auraudio/music/Activity/E2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/E2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    return-void
.end method


# virtual methods
.method public final onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/E2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->C3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method
