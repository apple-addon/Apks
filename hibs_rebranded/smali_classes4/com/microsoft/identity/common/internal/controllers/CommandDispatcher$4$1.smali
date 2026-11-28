.class Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4$1;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4$1;->this$0:Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher$4;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-static {p2}, Lcom/microsoft/identity/common/internal/controllers/CommandDispatcher;->access$800(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
