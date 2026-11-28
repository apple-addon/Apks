.class Lcom/auraudio/music/ui/adapters/CommonBaseAdapter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->jumpToCurrentSongPos()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->getScrollY()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, v0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->currentHeight:I

    .line 8
    .line 9
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "mListView.getScrollY()!!!:"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->getScrollY()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
