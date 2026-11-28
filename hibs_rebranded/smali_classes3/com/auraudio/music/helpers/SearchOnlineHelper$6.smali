.class Lcom/auraudio/music/helpers/SearchOnlineHelper$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/SearchOnlineHelper;->reload(ILcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

.field final synthetic val$listener:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SearchOnlineHelper;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$6;->this$0:Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$6;->val$listener:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onSearchFailed(ILjava/lang/Object;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$6;->val$listener:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;->onReload(ILjava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSearchResult(ILjava/lang/Object;I)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "SearchOnline      ---------------->   onSearchResult  "

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/helpers/SearchOnlineHelper$6;->val$listener:Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/helpers/SearchOnlineHelper$OnReloadListener;->onReload(ILjava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
