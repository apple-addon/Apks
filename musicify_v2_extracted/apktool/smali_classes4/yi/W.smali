.class public final Lyi/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lyi/W;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lyi/W;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lyi/W;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lyi/W;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lz0/I0;

    .line 9
    .line 10
    iget-object v0, p0, Lz0/I0;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    new-instance v1, LF/K;

    .line 17
    .line 18
    invoke-direct {v1, v0}, LF/K;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lz0/I0;->a:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lz0/e0;

    .line 35
    .line 36
    iget-object v4, v3, Lz0/e0;->b:Ljava/lang/Object;

    .line 37
    .line 38
    iget v5, v3, Lz0/e0;->a:I

    .line 39
    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    new-instance v4, Lz0/d0;

    .line 43
    .line 44
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    iget-object v6, v3, Lz0/e0;->b:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-direct {v4, v5, v6}, Lz0/d0;-><init>(Ljava/lang/Comparable;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_0
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    :goto_1
    invoke-static {v1, v4, v3}, LB0/b;->a(LF/K;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    add-int/lit8 v2, v2, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance p0, LB0/b;

    .line 65
    .line 66
    invoke-direct {p0, v1}, LB0/b;-><init>(LF/K;)V

    .line 67
    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_0
    iget-object p0, p0, Lyi/W;->b:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p0, Lyi/X;

    .line 73
    .line 74
    invoke-virtual {p0}, Lyi/a0;->v()Ljava/lang/reflect/Member;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-virtual {p0, v0, v1}, Lyi/a0;->w(Ljava/lang/reflect/Member;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
