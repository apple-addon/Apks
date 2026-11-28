.class public Lcom/auraudio/music/onlinesource/sonyhires/c$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/c;->u(Landroid/content/Context;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V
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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$g;->b:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/c$g;->a:Lcom/auraudio/music/onlinesource/sonyhires/c$l;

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
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x1f4

    .line 2
    .line 3
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/c$g$a;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/c$g$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/c$g;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 31
    .line 32
    .line 33
    return-void
.end method
