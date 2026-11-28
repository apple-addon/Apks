.class public final LR0/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnDragListener;
.implements LR0/e;


# instance fields
.field public final a:LR0/h;

.field public final b:LF/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/b<",
            "LR0/k;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LR0/a;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a$f;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, LR0/h;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {p1, v0, v1}, LR0/h;-><init>(LR0/i;I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LR0/b;->a:LR0/h;

    .line 12
    .line 13
    new-instance p1, LF/b;

    .line 14
    .line 15
    invoke-direct {p1, v0}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LR0/b;->b:LF/b;

    .line 19
    .line 20
    new-instance p1, LR0/a;

    .line 21
    .line 22
    invoke-direct {p1, p0}, LR0/a;-><init>(LR0/b;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LR0/b;->c:LR0/a;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(LR0/h;)V
    .locals 0

    .line 1
    iget-object p0, p0, LR0/b;->b:LF/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/b;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(LR0/h;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LR0/b;->b:LF/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/b;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onDrag(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 4

    .line 1
    new-instance p1, LR0/d;

    .line 2
    .line 3
    invoke-direct {p1, p2}, LR0/d;-><init>(Landroid/view/DragEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/view/DragEvent;->getAction()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, LR0/b;->b:LF/b;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iget-object p0, p0, LR0/b;->a:LR0/h;

    .line 14
    .line 15
    packed-switch p2, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    return v1

    .line 19
    :pswitch_0
    invoke-virtual {p0, p1}, LR0/h;->t1(LR0/d;)V

    .line 20
    .line 21
    .line 22
    return v1

    .line 23
    :pswitch_1
    invoke-virtual {p0, p1}, LR0/h;->z1(LR0/d;)V

    .line 24
    .line 25
    .line 26
    return v1

    .line 27
    :pswitch_2
    invoke-virtual {p0, p1}, LR0/h;->B0(LR0/d;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LF/b;->clear()V

    .line 31
    .line 32
    .line 33
    return v1

    .line 34
    :pswitch_3
    invoke-virtual {p0, p1}, LR0/h;->Q(LR0/d;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :pswitch_4
    invoke-virtual {p0, p1}, LR0/h;->A0(LR0/d;)V

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :pswitch_5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    new-instance p2, Lkotlin/jvm/internal/B;

    .line 47
    .line 48
    invoke-direct {p2}, Lkotlin/jvm/internal/B;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v1, LR0/g;

    .line 52
    .line 53
    invoke-direct {v1, p1, p0, p2}, LR0/g;-><init>(LR0/d;LR0/h;Lkotlin/jvm/internal/B;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p0}, LR0/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    sget-object v3, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 61
    .line 62
    if-eq v2, v3, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-static {p0, v1}, LR6/b;->l(Lo1/L0;Loi/l;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    iget-boolean p0, p2, Lkotlin/jvm/internal/B;->a:Z

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    new-instance p2, LF/b$a;

    .line 74
    .line 75
    invoke-direct {p2, v0}, LF/b$a;-><init>(LF/b;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    invoke-virtual {p2}, LF/e;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_1

    .line 83
    .line 84
    invoke-virtual {p2}, LF/e;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, LR0/k;

    .line 89
    .line 90
    invoke-interface {v0, p1}, LR0/k;->i1(LR0/d;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    return p0

    .line 95
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
