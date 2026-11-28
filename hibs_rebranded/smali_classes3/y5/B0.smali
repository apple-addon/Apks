.class public final synthetic Ly5/B0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ly5/C0$a;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ly5/C0$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/B0;->a:Ly5/C0$a;

    .line 5
    .line 6
    iput p2, p0, Ly5/B0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/B0;->a:Ly5/C0$a;

    .line 2
    .line 3
    iget v1, p0, Ly5/B0;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Ly5/C0$a;->m(Ly5/C0$a;ILandroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
