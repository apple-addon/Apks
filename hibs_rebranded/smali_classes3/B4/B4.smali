.class public final synthetic LB4/B4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

.field public final synthetic b:Landroid/widget/EditText;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/B4;->a:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 5
    .line 6
    iput-object p2, p0, LB4/B4;->b:Landroid/widget/EditText;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LB4/B4;->a:Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;

    .line 2
    .line 3
    iget-object v1, p0, LB4/B4;->b:Landroid/widget/EditText;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;->u3(Lcom/auraudio/music/Activity/Activity3/TeenModePasswordActivity;Landroid/widget/EditText;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
