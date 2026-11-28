.class public LP6/l0$r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->B(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$r;->b:LP6/l0;

    .line 2
    .line 3
    iput p2, p0, LP6/l0$r;->a:I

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
    .locals 2

    .line 1
    iget-object p1, p0, LP6/l0$r;->b:LP6/l0;

    .line 2
    .line 3
    invoke-static {p1}, LP6/l0;->p(LP6/l0;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/l0$r;->b:LP6/l0;

    .line 11
    .line 12
    iget v0, p0, LP6/l0$r;->a:I

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p1, v0, v1}, LP6/l0;->G(IZ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
