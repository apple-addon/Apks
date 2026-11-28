.class public final synthetic Lcom/auraudio/music/Activity/r4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity$f;

.field public final synthetic b:I

.field public final synthetic c:Landroid/widget/CompoundButton;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity$f;ILandroid/widget/CompoundButton;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/r4;->a:Lcom/auraudio/music/Activity/UsbHidActivity$f;

    iput p2, p0, Lcom/auraudio/music/Activity/r4;->b:I

    iput-object p3, p0, Lcom/auraudio/music/Activity/r4;->c:Landroid/widget/CompoundButton;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/r4;->a:Lcom/auraudio/music/Activity/UsbHidActivity$f;

    iget v1, p0, Lcom/auraudio/music/Activity/r4;->b:I

    iget-object v2, p0, Lcom/auraudio/music/Activity/r4;->c:Landroid/widget/CompoundButton;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/UsbHidActivity$f;->b(Lcom/auraudio/music/Activity/UsbHidActivity$f;ILandroid/widget/CompoundButton;)V

    return-void
.end method
