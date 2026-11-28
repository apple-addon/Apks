.class public Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->H3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;->a:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;->z3(Lcom/auraudio/music/Activity/Activity3/TestingLaboratoryActivity;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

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
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
