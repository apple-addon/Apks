.class public final synthetic Ly5/t1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ly5/I1;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Landroid/widget/TextView;

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ly5/I1;Landroid/widget/EditText;Landroid/app/Activity;Landroid/widget/TextView;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/t1;->a:Ly5/I1;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/t1;->b:Landroid/widget/EditText;

    .line 7
    .line 8
    iput-object p3, p0, Ly5/t1;->c:Landroid/app/Activity;

    .line 9
    .line 10
    iput-object p4, p0, Ly5/t1;->d:Landroid/widget/TextView;

    .line 11
    .line 12
    iput-object p5, p0, Ly5/t1;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Ly5/t1;->a:Ly5/I1;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/t1;->b:Landroid/widget/EditText;

    .line 4
    .line 5
    iget-object v2, p0, Ly5/t1;->c:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v3, p0, Ly5/t1;->d:Landroid/widget/TextView;

    .line 8
    .line 9
    iget-object v4, p0, Ly5/t1;->e:LP6/A;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, Ly5/I1;->V1(Ly5/I1;Landroid/widget/EditText;Landroid/app/Activity;Landroid/widget/TextView;LP6/A;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
