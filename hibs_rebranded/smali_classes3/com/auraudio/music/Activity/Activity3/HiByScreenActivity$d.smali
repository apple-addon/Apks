.class public Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$d;
.super Landroid/app/KeyguardManager$KeyguardDismissCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->F3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/app/KeyguardManager$KeyguardDismissCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismissSucceeded()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/KeyguardManager$KeyguardDismissCallback;->onDismissSucceeded()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/SystemScreenTool;->getInstance()Lcom/auraudio/music/tools/SystemScreenTool;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemScreenTool;->disableKeyGuard()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
