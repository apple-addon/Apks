.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->checklocalSoFileAndReplaceIt(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$1;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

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
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$1;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$000(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f13044f

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$100(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
