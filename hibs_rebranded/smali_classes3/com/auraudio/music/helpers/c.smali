.class public final synthetic Lcom/auraudio/music/helpers/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/helpers/c;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/auraudio/music/helpers/c;->b:Landroid/view/View;

    iput-object p3, p0, Lcom/auraudio/music/helpers/c;->c:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/c;->a:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/helpers/c;->b:Landroid/view/View;

    iget-object v2, p0, Lcom/auraudio/music/helpers/c;->c:Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->d(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;Ljava/lang/Throwable;)V

    return-void
.end method
