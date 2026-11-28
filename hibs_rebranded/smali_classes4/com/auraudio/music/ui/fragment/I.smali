.class public final synthetic Lcom/auraudio/music/ui/fragment/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Landroid/widget/LinearLayout;

.field public final synthetic c:Landroid/app/Dialog;

.field public final synthetic d:Ljava/lang/Throwable;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Landroid/widget/LinearLayout;Landroid/app/Dialog;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/I;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/I;->b:Landroid/widget/LinearLayout;

    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/I;->c:Landroid/app/Dialog;

    iput-object p4, p0, Lcom/auraudio/music/ui/fragment/I;->d:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/I;->a:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/I;->b:Landroid/widget/LinearLayout;

    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/I;->c:Landroid/app/Dialog;

    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/I;->d:Ljava/lang/Throwable;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/ui/fragment/H$e;->e(Landroid/app/Activity;Landroid/widget/LinearLayout;Landroid/app/Dialog;Ljava/lang/Throwable;)V

    return-void
.end method
