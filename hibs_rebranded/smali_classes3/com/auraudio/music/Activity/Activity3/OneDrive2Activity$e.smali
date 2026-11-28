.class public Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->N3()Ljava/lang/Runnable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$e;->a:Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$e;->a:Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
