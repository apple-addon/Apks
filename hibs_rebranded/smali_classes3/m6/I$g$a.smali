.class public Lm6/I$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/I$g;->onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/I$g;


# direct methods
.method public constructor <init>(Lm6/I$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/I$g$a;->a:Lm6/I$g;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/I$g$a;->a:Lm6/I$g;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/I$g;->a:Lm6/I;

    .line 4
    .line 5
    invoke-static {v0}, Lm6/I;->O1(Lm6/I;)Lo6/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lm6/I$g$a;->a:Lm6/I$g;

    .line 12
    .line 13
    iget-object v0, v0, Lm6/I$g;->a:Lm6/I;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Lm6/I;->F1(Lm6/I;Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
