.class public Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;->playMusicwillChange()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c$a;->b:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c$a;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c$a;->b:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$c$a;->a:Z

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->v3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
