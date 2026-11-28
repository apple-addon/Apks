.class public Lcom/auraudio/music/ui/fragment/H$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H;->R3(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 17
    .line 18
    const v1, 0x7f1304fe

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$j;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 26
    .line 27
    const v2, 0x7f130508

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Lcom/auraudio/music/ui/fragment/H$j$a;

    .line 35
    .line 36
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/H$j$a;-><init>(Lcom/auraudio/music/ui/fragment/H$j;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->acquireAndroidSBlueToothPermissions(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
