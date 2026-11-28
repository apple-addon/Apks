.class public Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;->b:Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;->a:Landroid/content/Context;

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
    iget-object v0, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;->b:Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver$c;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;->b(Lcom/auraudio/music/broadcast/MediaButtonIntentReceiver;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->exitApp()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
