.class public final synthetic LO6/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LO6/s;

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Landroid/widget/TextView;

.field public final synthetic d:LP6/A1$a;


# direct methods
.method public synthetic constructor <init>(LO6/s;Landroid/app/Activity;Landroid/widget/TextView;LP6/A1$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO6/q;->a:LO6/s;

    .line 5
    .line 6
    iput-object p2, p0, LO6/q;->b:Landroid/app/Activity;

    .line 7
    .line 8
    iput-object p3, p0, LO6/q;->c:Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object p4, p0, LO6/q;->d:LP6/A1$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, LO6/q;->a:LO6/s;

    .line 2
    .line 3
    iget-object v1, p0, LO6/q;->b:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, LO6/q;->c:Landroid/widget/TextView;

    .line 6
    .line 7
    iget-object v3, p0, LO6/q;->d:LP6/A1$a;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, LO6/s;->b(LO6/s;Landroid/app/Activity;Landroid/widget/TextView;LP6/A1$a;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
