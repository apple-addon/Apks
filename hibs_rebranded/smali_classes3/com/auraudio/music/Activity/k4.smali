.class public final synthetic Lcom/auraudio/music/Activity/k4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/k4;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/k4;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->z3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/view/View;)V

    return-void
.end method
