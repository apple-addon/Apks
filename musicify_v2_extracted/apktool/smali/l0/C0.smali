.class public final Ll0/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/P0;


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Ll0/t0;

.field public c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "LE1/j;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LE1/p;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lb0/U0;

.field public f:Lp0/p0;

.field public g:Lp1/p1;

.field public h:LE1/L;

.field public i:LE1/q;

.field public final j:Ljava/util/ArrayList;

.field public final k:Ljava/lang/Object;

.field public l:Landroid/graphics/Rect;

.field public final m:Ll0/z0;


# direct methods
.method public constructor <init>(Landroid/view/View;Ll0/b$a$b;Ll0/t0;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/C0;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p3, p0, Ll0/C0;->b:Ll0/t0;

    .line 7
    .line 8
    new-instance p1, LI/h1;

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-direct {p1, v0}, LI/h1;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ll0/C0;->c:Loi/l;

    .line 15
    .line 16
    new-instance p1, LDc/a;

    .line 17
    .line 18
    const/16 v0, 0x9

    .line 19
    .line 20
    invoke-direct {p1, v0}, LDc/a;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Ll0/C0;->d:Loi/l;

    .line 24
    .line 25
    new-instance p1, LE1/L;

    .line 26
    .line 27
    sget-wide v0, Lz1/W;->b:J

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    const-string v3, ""

    .line 31
    .line 32
    invoke-direct {p1, v2, v0, v1, v3}, LE1/L;-><init>(IJLjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Ll0/C0;->h:LE1/L;

    .line 36
    .line 37
    sget-object p1, LE1/q;->g:LE1/q;

    .line 38
    .line 39
    iput-object p1, p0, Ll0/C0;->i:LE1/q;

    .line 40
    .line 41
    new-instance p1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 47
    .line 48
    sget-object p1, Lai/m;->NONE:Lai/m;

    .line 49
    .line 50
    new-instance v0, LCk/D;

    .line 51
    .line 52
    const/4 v1, 0x5

    .line 53
    invoke-direct {v0, p0, v1}, LCk/D;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1, v0}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Ll0/C0;->k:Ljava/lang/Object;

    .line 61
    .line 62
    new-instance p1, Ll0/z0;

    .line 63
    .line 64
    invoke-direct {p1, p2, p3}, Ll0/z0;-><init>(Ll0/b$a$b;Ll0/t0;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Ll0/C0;->m:Ll0/z0;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 8

    .line 1
    iget-object v0, p0, Ll0/C0;->h:LE1/L;

    .line 2
    .line 3
    iget-object v1, v0, LE1/L;->a:Lz1/c;

    .line 4
    .line 5
    iget-object v3, v1, Lz1/c;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v6, p0, Ll0/C0;->i:LE1/q;

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    iget-wide v4, v0, LE1/L;->b:J

    .line 11
    .line 12
    move-object v2, p1

    .line 13
    invoke-static/range {v2 .. v7}, Ll0/G;->a(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLE1/q;[Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Ll0/B0;->a:Ll0/B0$a;

    .line 17
    .line 18
    invoke-static {}, Landroidx/emoji2/text/c;->d()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Landroidx/emoji2/text/c;->a()Landroidx/emoji2/text/c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, v2}, Landroidx/emoji2/text/c;->i(Landroid/view/inputmethod/EditorInfo;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v1, p0, Ll0/C0;->h:LE1/L;

    .line 33
    .line 34
    iget-object p1, p0, Ll0/C0;->i:LE1/q;

    .line 35
    .line 36
    iget-boolean v3, p1, LE1/q;->c:Z

    .line 37
    .line 38
    new-instance v2, LI/l1;

    .line 39
    .line 40
    invoke-direct {v2, p0}, LI/l1;-><init>(Ll0/C0;)V

    .line 41
    .line 42
    .line 43
    iget-object v4, p0, Ll0/C0;->e:Lb0/U0;

    .line 44
    .line 45
    iget-object v5, p0, Ll0/C0;->f:Lp0/p0;

    .line 46
    .line 47
    iget-object v6, p0, Ll0/C0;->g:Lp1/p1;

    .line 48
    .line 49
    new-instance v0, Ll0/F0;

    .line 50
    .line 51
    invoke-direct/range {v0 .. v6}, Ll0/F0;-><init>(LE1/L;LI/l1;ZLb0/U0;Lp0/p0;Lp1/p1;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 55
    .line 56
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 57
    .line 58
    invoke-direct {p1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    return-object v0
.end method
