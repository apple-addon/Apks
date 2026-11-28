.class public Ly5/I1$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/I1;->k2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Ly5/I1$i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Ly5/I1;


# direct methods
.method public constructor <init>(Ly5/I1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/I1$a;->i:Ly5/I1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/I1$i;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly5/I1$a;->o(Ly5/I1$i;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Ly5/I1$i;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Ly5/I1$i;->c(Ly5/I1$i;)Ly5/I1$i$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Ly5/I1$i;->c(Ly5/I1$i;)Ly5/I1$i$a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1, p0}, Ly5/I1$i$a;->a(Ly5/I1$i;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Ly5/I1$i;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ly5/I1$a;->n(LL6/c;Ly5/I1$i;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Ly5/I1$i;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {p2}, Ly5/I1$i;->a(Ly5/I1$i;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-static {p3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    const v0, 0x7f0a043e

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0, p3}, LL6/c;->m(II)LL6/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p3

    .line 17
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    const p3, 0x7f0a08ed

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Ly5/I1$i;->b(Ly5/I1$i;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, p3, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p3, Ly5/H1;

    .line 35
    .line 36
    invoke-direct {p3, p2}, Ly5/H1;-><init>(Ly5/I1$i;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
