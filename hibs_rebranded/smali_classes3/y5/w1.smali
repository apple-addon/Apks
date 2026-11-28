.class public final synthetic Ly5/w1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ly5/I1;

.field public final synthetic b:Ly4/d;

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ly5/I1;Ly4/d;Landroid/app/Activity;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/w1;->a:Ly5/I1;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/w1;->b:Ly4/d;

    .line 7
    .line 8
    iput-object p3, p0, Ly5/w1;->c:Landroid/app/Activity;

    .line 9
    .line 10
    iput-object p4, p0, Ly5/w1;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ly5/w1;->a:Ly5/I1;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/w1;->b:Ly4/d;

    .line 4
    .line 5
    iget-object v2, p0, Ly5/w1;->c:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v3, p0, Ly5/w1;->d:LP6/A;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Ly5/I1;->z1(Ly5/I1;Ly4/d;Landroid/app/Activity;LP6/A;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
