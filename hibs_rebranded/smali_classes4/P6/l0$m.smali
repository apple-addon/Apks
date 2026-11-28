.class public LP6/l0$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->E(Landroid/widget/ListView;LH4/k;LP6/l0$x;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LH4/k;

.field public final synthetic b:I

.field public final synthetic c:LP6/l0$x;

.field public final synthetic d:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;LH4/k;ILP6/l0$x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$m;->d:LP6/l0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l0$m;->a:LH4/k;

    .line 4
    .line 5
    iput p3, p0, LP6/l0$m;->b:I

    .line 6
    .line 7
    iput-object p4, p0, LP6/l0$m;->c:LP6/l0$x;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LP6/l0$m;->a:LH4/k;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LP6/l0$m;->d:LP6/l0;

    .line 8
    .line 9
    iget v1, p0, LP6/l0$m;->b:I

    .line 10
    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string p2, ":"

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, LP6/l0$m;->a:LH4/k;

    .line 22
    .line 23
    invoke-virtual {p2}, LH4/k;->a()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v5, p0, LP6/l0$m;->a:LH4/k;

    .line 45
    .line 46
    iget-object v6, p0, LP6/l0$m;->c:LP6/l0$x;

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    move v4, p3

    .line 50
    invoke-virtual/range {v0 .. v6}, LP6/l0;->C(ILjava/lang/String;IILH4/k;LP6/l0$x;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    const/4 p1, 0x1

    .line 54
    return p1
.end method
