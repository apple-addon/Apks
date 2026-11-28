.class public LP6/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/b;->k(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/b;


# direct methods
.method public constructor <init>(LP6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/b$b;->a:LP6/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, LP6/b$b;->a:LP6/b;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/b;->p()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/b$b;->a:LP6/b;

    .line 7
    .line 8
    invoke-static {p1}, LP6/b;->c(LP6/b;)LP6/b$c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, LP6/b$b;->a:LP6/b;

    .line 15
    .line 16
    invoke-static {p1}, LP6/b;->c(LP6/b;)LP6/b$c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, LP6/b$c;->a()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, LP6/b$b;->a:LP6/b;

    .line 24
    .line 25
    invoke-static {p1}, LP6/b;->a(LP6/b;)Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iget-object v2, p0, LP6/b$b;->a:LP6/b;

    .line 34
    .line 35
    invoke-static {v2}, LP6/b;->b(LP6/b;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    sub-long/2addr v0, v2

    .line 40
    const-wide/16 v2, 0x3e8

    .line 41
    .line 42
    div-long/2addr v0, v2

    .line 43
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->interruptAdvertisement(Landroid/content/Context;J)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
