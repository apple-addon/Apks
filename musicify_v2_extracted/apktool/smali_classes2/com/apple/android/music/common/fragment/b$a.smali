.class public final Lcom/apple/android/music/common/fragment/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/fragment/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/common/fragment/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/fragment/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/fragment/b$a;->a:Lcom/apple/android/music/common/fragment/b$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    and-int/lit8 p0, p0, 0x3

    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    if-ne p0, p2, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    const/high16 p2, 0x3f800000    # 1.0f

    .line 28
    .line 29
    invoke-static {p0, p2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object p2, LS/e;->g:LS/e$h;

    .line 34
    .line 35
    sget-object v0, LO0/c$a;->m:LO0/e$a;

    .line 36
    .line 37
    const/4 v1, 0x6

    .line 38
    invoke-static {p2, v0, p1, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p1}, Lz0/n;->m()J

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {p0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 64
    .line 65
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    invoke-interface {p1}, Lz0/n;->G()V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_2

    .line 79
    .line 80
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 85
    .line 86
    .line 87
    :goto_1
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 88
    .line 89
    invoke-static {p2, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 90
    .line 91
    .line 92
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 93
    .line 94
    invoke-static {v2, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 102
    .line 103
    invoke-static {p1, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 104
    .line 105
    .line 106
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 107
    .line 108
    invoke-static {p1, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 109
    .line 110
    .line 111
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 112
    .line 113
    invoke-static {p0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, LBa/j0;->a:LBa/j0;

    .line 117
    .line 118
    invoke-virtual {p0, p1, v1}, LBa/j0;->b(Lz0/n;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0, p1, v1}, LBa/j0;->a(Lz0/n;I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p1}, Lz0/n;->u()V

    .line 125
    .line 126
    .line 127
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0

    .line 130
    :cond_3
    invoke-static {}, LNj/K;->g()V

    .line 131
    .line 132
    .line 133
    const/4 p0, 0x0

    .line 134
    throw p0
.end method
