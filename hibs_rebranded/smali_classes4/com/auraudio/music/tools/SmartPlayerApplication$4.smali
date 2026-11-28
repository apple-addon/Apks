.class Lcom/auraudio/music/tools/SmartPlayerApplication$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/SmartPlayerApplication;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/SmartPlayerApplication$4;->this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication$4;->this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->access$000(Lcom/auraudio/music/tools/SmartPlayerApplication;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication$4;->this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->access$000(Lcom/auraudio/music/tools/SmartPlayerApplication;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/String;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/tools/SmartPlayerApplication$4;->this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    invoke-static {v2, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/tools/SmartPlayerApplication$4;->this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->access$000(Lcom/auraudio/music/tools/SmartPlayerApplication;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->access$100()Landroid/os/Handler;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->access$100()Landroid/os/Handler;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-wide/16 v1, 0x7d0

    .line 59
    .line 60
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 61
    .line 62
    .line 63
    :cond_0
    return-void
.end method
