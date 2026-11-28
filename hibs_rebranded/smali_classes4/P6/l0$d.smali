.class public LP6/l0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->C(ILjava/lang/String;IILH4/k;LP6/l0$x;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LH4/k;

.field public final synthetic e:LP6/l0$x;

.field public final synthetic f:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;IIILH4/k;LP6/l0$x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$d;->f:LP6/l0;

    .line 2
    .line 3
    iput p2, p0, LP6/l0$d;->a:I

    .line 4
    .line 5
    iput p3, p0, LP6/l0$d;->b:I

    .line 6
    .line 7
    iput p4, p0, LP6/l0$d;->c:I

    .line 8
    .line 9
    iput-object p5, p0, LP6/l0$d;->d:LH4/k;

    .line 10
    .line 11
    iput-object p6, p0, LP6/l0$d;->e:LP6/l0$x;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget p1, p0, LP6/l0$d;->a:I

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, LP6/l0$d;->f:LP6/l0;

    .line 10
    .line 11
    iget v0, p0, LP6/l0$d;->c:I

    .line 12
    .line 13
    iget-object v1, p0, LP6/l0$d;->d:LH4/k;

    .line 14
    .line 15
    iget v2, p0, LP6/l0$d;->b:I

    .line 16
    .line 17
    iget-object v3, p0, LP6/l0$d;->e:LP6/l0$x;

    .line 18
    .line 19
    invoke-virtual {p1, v0, v1, v2, v3}, LP6/l0;->N(ILH4/k;ILP6/l0$x;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object p1, p0, LP6/l0$d;->f:LP6/l0;

    .line 24
    .line 25
    iget v0, p0, LP6/l0$d;->b:I

    .line 26
    .line 27
    invoke-static {p1, v0}, LP6/l0;->t(LP6/l0;I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
