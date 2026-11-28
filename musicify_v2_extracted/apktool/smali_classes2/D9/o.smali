.class public final synthetic LD9/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LC3/w$a;
.implements LJ4/i4$f;
.implements Landroidx/appcompat/widget/SearchView$l;
.implements LC3/o;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LD9/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD9/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget v0, p0, LD9/o;->a:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw4/c;

    .line 7
    .line 8
    iget-object p0, p0, LD9/o;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lw4/k;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    new-instance v0, Lw4/k$a;

    .line 16
    .line 17
    iget-wide v1, p1, Lw4/c;->b:J

    .line 18
    .line 19
    iget-object v3, p1, Lw4/c;->a:LUf/E;

    .line 20
    .line 21
    iget-wide v4, p1, Lw4/c;->c:J

    .line 22
    .line 23
    invoke-static {v3, v4, v5}, Lw4/b;->a(LUf/E;J)[B

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lw4/k$a;-><init>(J[B)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lw4/k;->c:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    iget-wide v1, p0, Lw4/k;->j:J

    .line 36
    .line 37
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    cmp-long v3, v1, v3

    .line 43
    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    iget-wide v3, p1, Lw4/c;->d:J

    .line 47
    .line 48
    cmp-long p1, v3, v1

    .line 49
    .line 50
    if-ltz p1, :cond_1

    .line 51
    .line 52
    :cond_0
    invoke-virtual {p0, v0}, Lw4/k;->f(Lw4/k$a;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void

    .line 56
    :sswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 57
    .line 58
    iget-object p0, p0, LD9/o;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Lcom/apple/android/music/settings/fragment/e;

    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 63
    .line 64
    const/4 v1, 0x2

    .line 65
    invoke-virtual {v0, p1, v1}, LKa/c;->t(Lcom/apple/android/medialibrary/results/l;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->u1()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :sswitch_1
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 73
    .line 74
    iget-object p0, p0, LD9/o;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, LD9/p;

    .line 77
    .line 78
    iget-object p1, p0, LD9/p;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, LD9/e;->c()V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    nop

    .line 91
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_1
        0x5 -> :sswitch_0
    .end sparse-switch
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, LZf/o;->b:LZf/o;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/G2;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p1, LJ4/G2;->t:LJ4/n4;

    .line 11
    .line 12
    iget-object p0, p0, LD9/o;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LJ4/i4$b;

    .line 15
    .line 16
    invoke-interface {p0, v0, p2}, LJ4/i4$b;->a(LJ4/n4;LJ4/q2$e;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, LJ4/v4;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-direct {p0, v0}, LJ4/v4;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, p2, p3, p0}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    sget-object p0, LZf/o;->b:LZf/o;

    .line 29
    .line 30
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LD9/o;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LD9/o;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1$c;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/m4;->q:Lz3/f;

    .line 15
    .line 16
    invoke-interface {p1, p0}, Lz3/F$c;->onAudioAttributesChanged(Lz3/f;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p0, p0, LD9/o;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lz3/f;

    .line 23
    .line 24
    invoke-interface {p1, p0}, Lz3/F$c;->onAudioAttributesChanged(Lz3/f;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
