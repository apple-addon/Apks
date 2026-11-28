.class public Lcom/auraudio/music/ui/fragment/e1$e$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/e1$e$a;->onCheckHasScan(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e1$e$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1$e$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a$a;->a:Lcom/auraudio/music/ui/fragment/e1$e$a;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$e$a$a;->a:Lcom/auraudio/music/ui/fragment/e1$e$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$e$a$a;->a:Lcom/auraudio/music/ui/fragment/e1$e$a;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const v2, 0x7f1305d0

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$e$a$a;->a:Lcom/auraudio/music/ui/fragment/e1$e$a;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/e1$e$a;->c:Lcom/auraudio/music/ui/fragment/e1$e;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->y1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
