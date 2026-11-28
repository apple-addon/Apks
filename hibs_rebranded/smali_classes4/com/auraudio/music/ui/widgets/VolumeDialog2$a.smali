.class public Lcom/auraudio/music/ui/widgets/VolumeDialog2$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/VolumeDialog2;->n()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$a;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$a;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a(Lcom/auraudio/music/ui/widgets/VolumeDialog2;ILandroid/view/KeyEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
