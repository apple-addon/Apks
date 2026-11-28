.class public Lcom/auraudio/music/ui/fragment/g1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/g1;->onResume()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/g1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/g1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$a;->a:Lcom/auraudio/music/ui/fragment/g1;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1$a;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
