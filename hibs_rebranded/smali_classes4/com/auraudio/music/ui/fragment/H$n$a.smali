.class public Lcom/auraudio/music/ui/fragment/H$n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/api/protocol/core/base/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H$n;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H$n;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H$n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$n$a;->a:Lcom/auraudio/music/ui/fragment/H$n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    const-string p1, "onSuccess###"

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
