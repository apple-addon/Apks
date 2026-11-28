.class public final synthetic LJ4/B3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$c;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LJ4/i4;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/B3;->a:LJ4/i4;

    .line 5
    .line 6
    iput p2, p0, LJ4/B3;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(LJ4/n4;LJ4/q2$e;Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/B3;->a:LJ4/i4;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iget p0, p0, LJ4/B3;->b:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p2, p1, p0}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lz3/w;

    .line 25
    .line 26
    invoke-virtual {p1, p2, p0}, LJ4/n4;->P(Lz3/w;I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {v0, p2, p1, p0}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr p0, v2

    .line 35
    invoke-virtual {v0, p2, p1, p0}, LJ4/i4;->M3(LJ4/q2$e;LJ4/n4;I)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-virtual {p1, v1, p0, p3}, LJ4/n4;->s(IILjava/util/List;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
