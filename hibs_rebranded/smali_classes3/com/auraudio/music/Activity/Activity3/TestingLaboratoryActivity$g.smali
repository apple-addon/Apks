.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->G3(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;->b:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;->b:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->A3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$g;->a:Z

    .line 12
    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
