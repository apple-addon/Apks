.class public final synthetic Ly5/J1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ly5/I1$c;

.field public final synthetic b:Ly4/d;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ly5/I1$c;Ly4/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/J1;->a:Ly5/I1$c;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/J1;->b:Ly4/d;

    .line 7
    .line 8
    iput p3, p0, Ly5/J1;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ly5/J1;->a:Ly5/I1$c;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/J1;->b:Ly4/d;

    .line 4
    .line 5
    iget v2, p0, Ly5/J1;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Ly5/I1$c;->n(Ly5/I1$c;Ly4/d;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
