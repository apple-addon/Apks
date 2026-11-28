.class public Lcom/auraudio/music/ui/fragment/Z0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z0;->E1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0$c;->a:Lcom/auraudio/music/ui/fragment/Z0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0$c;->a:Lcom/auraudio/music/ui/fragment/Z0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/Z0;->y1(Lcom/auraudio/music/ui/fragment/Z0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->createplaylistNoAddSong(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
