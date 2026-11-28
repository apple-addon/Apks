.class Lcom/auraudio/music/tools/ErrorReporter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ErrorReporter;->showConfirmDialog(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/ErrorReporter;

.field final synthetic val$_context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ErrorReporter;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ErrorReporter$3;->this$0:Lcom/auraudio/music/tools/ErrorReporter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/ErrorReporter$3;->val$_context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/ErrorReporter$3;->this$0:Lcom/auraudio/music/tools/ErrorReporter;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/tools/ErrorReporter$3;->val$_context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ErrorReporter;->access$100(Lcom/auraudio/music/tools/ErrorReporter;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
