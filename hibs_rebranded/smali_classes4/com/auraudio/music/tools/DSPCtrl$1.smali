.class Lcom/auraudio/music/tools/DSPCtrl$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO6/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/DSPCtrl;->creatView(ILE4/b;Landroid/content/Context;LP6/A;Z)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/DSPCtrl;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/DSPCtrl;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DSPCtrl$1;->this$0:Lcom/auraudio/music/tools/DSPCtrl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/DSPCtrl$1;->val$mDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Onclick()Ljava/lang/Void;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DSPCtrl$1;->val$mDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    .line 8
    const-string v1, "DspButtonView Onclick"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return-object v0
.end method
