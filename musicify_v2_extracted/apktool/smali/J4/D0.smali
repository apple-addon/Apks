.class public final synthetic LJ4/D0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LJ4/i4$b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p3, p0, LJ4/D0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iput p1, p0, LJ4/D0;->a:I

    .line 4
    .line 5
    iput p2, p0, LJ4/D0;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(LJ4/n4;LJ4/q2$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/D0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/i4;

    .line 4
    .line 5
    iget v1, p0, LJ4/D0;->a:I

    .line 6
    .line 7
    invoke-virtual {v0, p2, p1, v1}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget p0, p0, LJ4/D0;->b:I

    .line 12
    .line 13
    invoke-virtual {v0, p2, p1, p0}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-virtual {p1, v1, p0}, LJ4/n4;->v(II)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/D0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    iget v1, p0, LJ4/D0;->a:I

    .line 8
    .line 9
    iget p0, p0, LJ4/D0;->b:I

    .line 10
    .line 11
    invoke-interface {p1, v0, p2, v1, p0}, LJ4/r;->H1(LJ4/q;III)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
