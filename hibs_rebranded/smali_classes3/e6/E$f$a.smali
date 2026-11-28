.class public Le6/E$f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/E$f;->onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le6/E$f;


# direct methods
.method public constructor <init>(Le6/E$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/E$f$a;->a:Le6/E$f;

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
    iget-object v0, p0, Le6/E$f$a;->a:Le6/E$f;

    .line 2
    .line 3
    iget-object v0, v0, Le6/E$f;->a:Le6/E;

    .line 4
    .line 5
    invoke-static {v0}, Le6/E;->N1(Le6/E;)Lf6/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Le6/E$f$a;->a:Le6/E$f;

    .line 12
    .line 13
    iget-object v0, v0, Le6/E$f;->a:Le6/E;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Le6/E;->E1(Le6/E;Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
