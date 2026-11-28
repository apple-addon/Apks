.class public final Lw0/d4;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/d4$a;
    }
.end annotation


# static fields
.field public static final a:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LRb/m;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LRb/m;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/E1;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lw0/d4;->a:Lz0/E1;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Lw0/c4;Ly0/J;)LV0/f0;
    .locals 6

    .line 1
    sget-object v0, Lw0/d4$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p0, Lai/n;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    iget-object v0, p0, Lw0/c4;->d:La0/a;

    .line 19
    .line 20
    sget-object v2, Lw0/b4;->i:La0/c;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/16 v5, 0x9

    .line 25
    .line 26
    move-object v3, v2

    .line 27
    invoke-static/range {v0 .. v5}, La0/a;->c(La0/a;La0/b;La0/b;La0/b;La0/b;I)La0/a;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :pswitch_1
    iget-object p0, p0, Lw0/c4;->b:La0/a;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_2
    sget-object p0, LV0/a0;->a:LV0/a0$a;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_3
    iget-object p0, p0, Lw0/c4;->c:La0/a;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_4
    iget-object p0, p0, Lw0/c4;->d:La0/a;

    .line 42
    .line 43
    invoke-static {p0}, Lw0/d4;->c(La0/a;)La0/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :pswitch_5
    iget-object v0, p0, Lw0/c4;->d:La0/a;

    .line 49
    .line 50
    sget-object v1, Lw0/b4;->i:La0/c;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v5, 0x6

    .line 55
    move-object v4, v1

    .line 56
    invoke-static/range {v0 .. v5}, La0/a;->c(La0/a;La0/b;La0/b;La0/b;La0/b;I)La0/a;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_6
    iget-object p0, p0, Lw0/c4;->f:La0/a;

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_7
    iget-object p0, p0, Lw0/c4;->d:La0/a;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_8
    sget-object p0, La0/h;->a:La0/g;

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_9
    iget-object p0, p0, Lw0/c4;->a:La0/a;

    .line 71
    .line 72
    invoke-static {p0}, Lw0/d4;->c(La0/a;)La0/a;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :pswitch_a
    iget-object p0, p0, Lw0/c4;->a:La0/a;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_b
    iget-object p0, p0, Lw0/c4;->e:La0/a;

    .line 81
    .line 82
    invoke-static {p0}, Lw0/d4;->c(La0/a;)La0/a;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0

    .line 87
    :pswitch_c
    iget-object p0, p0, Lw0/c4;->h:La0/a;

    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_d
    iget-object p0, p0, Lw0/c4;->g:La0/a;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_e
    iget-object p0, p0, Lw0/c4;->e:La0/a;

    .line 94
    .line 95
    return-object p0

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final b(Ly0/J;Lz0/n;)LV0/f0;
    .locals 1

    .line 1
    sget-object v0, Lw0/d4;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lw0/c4;

    .line 8
    .line 9
    invoke-static {p1, p0}, Lw0/d4;->a(Lw0/c4;Ly0/J;)LV0/f0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static c(La0/a;)La0/a;
    .locals 6

    .line 1
    sget-object v3, Lw0/b4;->i:La0/c;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v5, 0x3

    .line 5
    const/4 v1, 0x0

    .line 6
    move-object v4, v3

    .line 7
    move-object v0, p0

    .line 8
    invoke-static/range {v0 .. v5}, La0/a;->c(La0/a;La0/b;La0/b;La0/b;La0/b;I)La0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
