.class Lcom/auraudio/music/tools/OptionMenuUtils$24;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->createDeletedStyleDialog(Landroid/app/Activity;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$exitAppDialog:LP6/A;

.field final synthetic val$styleName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ljava/lang/String;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$24;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$24;->val$styleName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$24;->val$exitAppDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$24;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$24;->val$styleName:Ljava/lang/String;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/tools/OptionMenuUtils$24$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/OptionMenuUtils$24$1;-><init>(Lcom/auraudio/music/tools/OptionMenuUtils$24;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/tools/AudioItemUtil;->deleteStyle(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/tools/AudioItemUtil$DeleteCallback;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$24;->val$exitAppDialog:LP6/A;

    .line 14
    .line 15
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method
