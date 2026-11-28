.class public final synthetic LS4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/LineHandler$UpDataCount;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/LineHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/LineHandler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS4/a;->a:Lcom/auraudio/music/tools/LineHandler;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final updataCount(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LS4/a;->a:Lcom/auraudio/music/tools/LineHandler;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/broadcast/LineCtrl;->a(Lcom/auraudio/music/tools/LineHandler;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
