.class public final synthetic Lcom/auraudio/music/Activity/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;

.field public final synthetic b:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

.field public final synthetic c:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/s1;->a:Lcom/auraudio/music/Activity/EqActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/s1;->b:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    iput-object p3, p0, Lcom/auraudio/music/Activity/s1;->c:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/s1;->a:Lcom/auraudio/music/Activity/EqActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/s1;->b:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    iget-object v2, p0, Lcom/auraudio/music/Activity/s1;->c:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/EqActivity;->d4(Lcom/auraudio/music/Activity/EqActivity;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    return-void
.end method
