.class public Lcom/auraudio/music/onlinesource/sonyhires/c$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;->v(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$i;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->g(Lcom/auraudio/music/onlinesource/sonyhires/c;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Exception;

    .line 12
    .line 13
    const-string v1, "cancel register sony"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/c$l;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
