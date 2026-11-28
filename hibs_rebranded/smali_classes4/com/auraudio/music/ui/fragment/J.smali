.class public final synthetic Lcom/auraudio/music/ui/fragment/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Landroid/widget/LinearLayout;

.field public final synthetic c:Landroid/app/Dialog;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Landroid/widget/LinearLayout;Landroid/app/Dialog;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/J;->b:Landroid/widget/LinearLayout;

    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/J;->c:Landroid/app/Dialog;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J;->a:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J;->b:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J;->c:Landroid/app/Dialog;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/ui/fragment/H$e;->f(Landroid/app/Activity;Landroid/widget/LinearLayout;Landroid/app/Dialog;)V

    return-void
.end method
