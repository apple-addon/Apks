.class public LP6/V$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/V;->c0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/hiby/dlna/dlnaserver/DlnaDevice;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:LP6/V;


# direct methods
.method public constructor <init>(LP6/V;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V$a;->i:LP6/V;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(LP6/V$a;Lcom/hiby/dlna/dlnaserver/DlnaDevice;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP6/V$a;->o(Lcom/hiby/dlna/dlnaserver/DlnaDevice;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LP6/V$a;->n(LL6/c;Lcom/hiby/dlna/dlnaserver/DlnaDevice;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/hiby/dlna/dlnaserver/DlnaDevice;I)V
    .locals 2

    .line 1
    iget-object p3, p2, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->nameString:Ljava/lang/String;

    .line 2
    .line 3
    const v0, 0x7f0a095a

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0, p3}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const p3, 0x7f0a0966

    .line 10
    .line 11
    .line 12
    iget-object v0, p2, Lcom/hiby/dlna/dlnaserver/DlnaDevice;->udnString:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, LP6/V$a;->i:LP6/V;

    .line 18
    .line 19
    invoke-static {p3, p2}, LP6/V;->X(LP6/V;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    const v0, 0x7f0802f1

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const v0, 0x7f0802f5

    .line 30
    .line 31
    .line 32
    :goto_0
    const v1, 0x7f0a0449

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v1, v0}, LL6/c;->m(II)LL6/c;

    .line 36
    .line 37
    .line 38
    if-eqz p3, :cond_1

    .line 39
    .line 40
    const/4 p3, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 p3, 0x4

    .line 43
    :goto_1
    invoke-virtual {p1, v1, p3}, LL6/c;->B(II)LL6/c;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    new-instance p3, LP6/U;

    .line 51
    .line 52
    invoke-direct {p3, p0, p2}, LP6/U;-><init>(LP6/V$a;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final synthetic o(Lcom/hiby/dlna/dlnaserver/DlnaDevice;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, LP6/V$a;->i:LP6/V;

    .line 2
    .line 3
    invoke-static {p2}, LP6/V;->Y(LP6/V;)LP6/V$c;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, LP6/V$a;->i:LP6/V;

    .line 10
    .line 11
    invoke-static {p2}, LP6/V;->Y(LP6/V;)LP6/V$c;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, LP6/V$c;->a(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
