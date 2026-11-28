.class public final synthetic LP6/X0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LP6/d1;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LP6/d1;Landroid/widget/EditText;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/X0;->a:LP6/d1;

    .line 5
    .line 6
    iput-object p2, p0, LP6/X0;->b:Landroid/widget/EditText;

    .line 7
    .line 8
    iput-boolean p3, p0, LP6/X0;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/X0;->a:LP6/d1;

    .line 2
    .line 3
    iget-object v1, p0, LP6/X0;->b:Landroid/widget/EditText;

    .line 4
    .line 5
    iget-boolean v2, p0, LP6/X0;->c:Z

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, LP6/d1;->h(LP6/d1;Landroid/widget/EditText;ZLandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
