.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->G3(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;LP6/A;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;->c:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;->a:LP6/A;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;->c:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->A3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$f;->b:Z

    .line 17
    .line 18
    xor-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
