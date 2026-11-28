.class public final synthetic Ll0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/P0;


# instance fields
.field public final synthetic a:Ll0/m1;

.field public final synthetic b:LE1/q;

.field public final synthetic c:LM/a;

.field public final synthetic d:Ll0/p;

.field public final synthetic e:Ll0/b1$e$a$a;

.field public final synthetic f:Ll0/B;

.field public final synthetic g:Ll0/l1;

.field public final synthetic h:LBa/i;

.field public final synthetic i:Lp1/p1;

.field public final synthetic j:LS/g0;


# direct methods
.method public synthetic constructor <init>(Ll0/m1;LE1/q;LM/a;Ll0/p;Ll0/b1$e$a$a;Ll0/B;Ll0/l1;LBa/i;Lp1/p1;LS/g0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/g;->a:Ll0/m1;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/g;->b:LE1/q;

    .line 7
    .line 8
    iput-object p3, p0, Ll0/g;->c:LM/a;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/g;->d:Ll0/p;

    .line 11
    .line 12
    iput-object p5, p0, Ll0/g;->e:Ll0/b1$e$a$a;

    .line 13
    .line 14
    iput-object p6, p0, Ll0/g;->f:Ll0/B;

    .line 15
    .line 16
    iput-object p7, p0, Ll0/g;->g:Ll0/l1;

    .line 17
    .line 18
    iput-object p8, p0, Ll0/g;->h:LBa/i;

    .line 19
    .line 20
    iput-object p9, p0, Ll0/g;->i:Lp1/p1;

    .line 21
    .line 22
    iput-object p10, p0, Ll0/g;->j:LS/g0;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;
    .locals 12

    .line 1
    new-instance v1, Ll0/E;

    .line 2
    .line 3
    iget-object v2, p0, Ll0/g;->a:Ll0/m1;

    .line 4
    .line 5
    invoke-direct {v1, v2}, Ll0/E;-><init>(Ll0/m1;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ll0/i$c;

    .line 9
    .line 10
    iget-object v6, p0, Ll0/g;->f:Ll0/B;

    .line 11
    .line 12
    iget-object v9, p0, Ll0/g;->i:Lp1/p1;

    .line 13
    .line 14
    iget-object v10, p0, Ll0/g;->j:LS/g0;

    .line 15
    .line 16
    iget-object v3, p0, Ll0/g;->d:Ll0/p;

    .line 17
    .line 18
    iget-object v4, p0, Ll0/g;->e:Ll0/b1$e$a$a;

    .line 19
    .line 20
    iget-object v5, p0, Ll0/g;->c:LM/a;

    .line 21
    .line 22
    iget-object v7, p0, Ll0/g;->g:Ll0/l1;

    .line 23
    .line 24
    iget-object v8, p0, Ll0/g;->h:LBa/i;

    .line 25
    .line 26
    invoke-direct/range {v0 .. v10}, Ll0/i$c;-><init>(Ll0/E;Ll0/m1;Ll0/p;Ll0/b1$e$a$a;LM/a;Ll0/B;Ll0/l1;LBa/i;Lp1/p1;LS/g0;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v2}, Ll0/m1;->d()Lk0/b;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-wide v8, v1, Lk0/b;->d:J

    .line 38
    .line 39
    if-eqz v5, :cond_0

    .line 40
    .line 41
    sget-object v1, Ll0/j;->a:[Ljava/lang/String;

    .line 42
    .line 43
    :goto_0
    move-object v11, v1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    const/4 v1, 0x0

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    iget-object v10, p0, Ll0/g;->b:LE1/q;

    .line 48
    .line 49
    move-object v6, p1

    .line 50
    invoke-static/range {v6 .. v11}, Ll0/G;->a(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLE1/q;[Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Ll0/K0;

    .line 54
    .line 55
    invoke-direct {p0, v0, v6}, Ll0/K0;-><init>(Ll0/i$c;Landroid/view/inputmethod/EditorInfo;)V

    .line 56
    .line 57
    .line 58
    return-object p0
.end method
