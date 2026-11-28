.class public Lcom/auraudio/music/Activity/Main3Activity$j;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Main3Activity;->Z3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Main3Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity$j;->a:Lcom/auraudio/music/Activity/Main3Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Main3Activity$j;->a:Lcom/auraudio/music/Activity/Main3Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Activity/Main3Activity$j$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Main3Activity$j$a;-><init>(Lcom/auraudio/music/Activity/Main3Activity$j;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
