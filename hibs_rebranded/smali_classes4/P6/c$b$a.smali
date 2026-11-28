.class public LP6/c$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/c$b;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/c$b;


# direct methods
.method public constructor <init>(LP6/c$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/c$b$a;->a:LP6/c$b;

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
    .locals 5

    .line 1
    iget-object v0, p0, LP6/c$b$a;->a:LP6/c$b;

    .line 2
    .line 3
    iget-object v0, v0, LP6/c$b;->a:LP6/c;

    .line 4
    .line 5
    invoke-static {v0}, LP6/c;->b(LP6/c;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iget-object v3, p0, LP6/c$b$a;->a:LP6/c$b;

    .line 14
    .line 15
    iget-object v3, v3, LP6/c$b;->a:LP6/c;

    .line 16
    .line 17
    invoke-static {v3}, LP6/c;->c(LP6/c;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    sub-long/2addr v1, v3

    .line 22
    const-wide/16 v3, 0x3e8

    .line 23
    .line 24
    div-long/2addr v1, v3

    .line 25
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->interruptAdvertisement(Landroid/content/Context;J)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
