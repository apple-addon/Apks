.class public final synthetic Lo6/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lo6/c;

.field public final synthetic b:LH4/u;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lo6/c;LH4/u;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo6/b;->a:Lo6/c;

    .line 5
    .line 6
    iput-object p2, p0, Lo6/b;->b:LH4/u;

    .line 7
    .line 8
    iput p3, p0, Lo6/b;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lo6/b;->a:Lo6/c;

    .line 2
    .line 3
    iget-object v1, p0, Lo6/b;->b:LH4/u;

    .line 4
    .line 5
    iget v2, p0, Lo6/b;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lo6/c;->c(Lo6/c;LH4/u;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
