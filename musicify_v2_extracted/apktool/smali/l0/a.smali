.class public final synthetic Ll0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LE1/L;

.field public final synthetic b:Ll0/c;

.field public final synthetic c:LE1/q;

.field public final synthetic d:Lb0/r1;

.field public final synthetic e:LBa/a0;


# direct methods
.method public synthetic constructor <init>(LE1/L;Ll0/c;LE1/q;Lb0/r1;LBa/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/a;->a:LE1/L;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/a;->b:Ll0/c;

    .line 7
    .line 8
    iput-object p3, p0, Ll0/a;->c:LE1/q;

    .line 9
    .line 10
    iput-object p4, p0, Ll0/a;->d:Lb0/r1;

    .line 11
    .line 12
    iput-object p5, p0, Ll0/a;->e:LBa/a0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ll0/C0;

    .line 2
    .line 3
    iget-object v0, p0, Ll0/a;->b:Ll0/c;

    .line 4
    .line 5
    iget-object v0, v0, Ll0/A0;->a:Ll0/w0;

    .line 6
    .line 7
    iget-object v1, p0, Ll0/a;->a:LE1/L;

    .line 8
    .line 9
    iput-object v1, p1, Ll0/C0;->h:LE1/L;

    .line 10
    .line 11
    iget-object v1, p0, Ll0/a;->c:LE1/q;

    .line 12
    .line 13
    iput-object v1, p1, Ll0/C0;->i:LE1/q;

    .line 14
    .line 15
    iget-object v1, p0, Ll0/a;->d:Lb0/r1;

    .line 16
    .line 17
    iput-object v1, p1, Ll0/C0;->c:Loi/l;

    .line 18
    .line 19
    iget-object p0, p0, Ll0/a;->e:LBa/a0;

    .line 20
    .line 21
    iput-object p0, p1, Ll0/C0;->d:Loi/l;

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v1, v0, Ll0/w0;->M:Lb0/U0;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v1, p0

    .line 30
    :goto_0
    iput-object v1, p1, Ll0/C0;->e:Lb0/U0;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v1, v0, Ll0/w0;->Q:Lp0/p0;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object v1, p0

    .line 38
    :goto_1
    iput-object v1, p1, Ll0/C0;->f:Lp0/p0;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    sget-object p0, Lp1/o0;->s:Lz0/E1;

    .line 43
    .line 44
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lp1/p1;

    .line 49
    .line 50
    :cond_2
    iput-object p0, p1, Ll0/C0;->g:Lp1/p1;

    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0
.end method
