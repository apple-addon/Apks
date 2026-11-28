.class public LP6/F1$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/F1;->t(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/kyleduo/switchbutton/SwitchButton;

.field public final synthetic b:LP6/F1;


# direct methods
.method public constructor <init>(LP6/F1;Lcom/kyleduo/switchbutton/SwitchButton;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/F1$h;->b:LP6/F1;

    .line 2
    .line 3
    iput-object p2, p0, LP6/F1$h;->a:Lcom/kyleduo/switchbutton/SwitchButton;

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
    iget-object p1, p0, LP6/F1$h;->a:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, LP6/F1$h;->a:Lcom/kyleduo/switchbutton/SwitchButton;

    .line 8
    .line 9
    xor-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
