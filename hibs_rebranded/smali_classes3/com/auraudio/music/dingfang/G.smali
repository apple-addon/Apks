.class public final synthetic Lcom/auraudio/music/dingfang/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/G;->a:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;

    iput-object p2, p0, Lcom/auraudio/music/dingfang/G;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/G;->a:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/G;->b:Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->a(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;Ljava/util/List;)V

    return-void
.end method
