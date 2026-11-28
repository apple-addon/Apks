.class public final Lcom/apple/android/music/ui/modal/w0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH0/h;

.field public final synthetic b:F

.field public final synthetic c:LS/T0;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU/E;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU/E;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH0/h;FLS/T0;Loi/l;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/w0;->a:LH0/h;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/ui/modal/w0;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/w0;->c:LS/T0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/w0;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/w0;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v9, p2

    .line 4
    check-cast v9, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$ModalBottomSheet"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v9}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 35
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iget-object p3, p0, Lcom/apple/android/music/ui/modal/w0;->a:LH0/h;

    .line 40
    .line 41
    invoke-virtual {p3, v9, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 45
    .line 46
    sget v4, Lcom/apple/android/music/ui/modal/H;->a:F

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    const/4 v5, 0x7

    .line 50
    const/4 v2, 0x0

    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object p2, LS/e;->a:LS/e$k;

    .line 57
    .line 58
    iget p2, p0, Lcom/apple/android/music/ui/modal/w0;->b:F

    .line 59
    .line 60
    invoke-static {p2}, LS/e;->g(F)LS/e$j;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const/4 p2, 0x3

    .line 65
    invoke-static {p1, v9, p2}, LU/O;->a(ILz0/n;I)LU/L;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const p1, -0x33b30ec

    .line 70
    .line 71
    .line 72
    invoke-interface {v9, p1}, Lz0/n;->P(I)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/apple/android/music/ui/modal/w0;->d:Loi/l;

    .line 76
    .line 77
    invoke-interface {v9, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    iget-object p3, p0, Lcom/apple/android/music/ui/modal/w0;->e:Loi/l;

    .line 82
    .line 83
    invoke-interface {v9, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    or-int/2addr p2, v2

    .line 88
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-nez p2, :cond_2

    .line 93
    .line 94
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 95
    .line 96
    if-ne v2, p2, :cond_3

    .line 97
    .line 98
    :cond_2
    new-instance v2, LU5/L;

    .line 99
    .line 100
    const/4 p2, 0x2

    .line 101
    invoke-direct {v2, p1, p2, p3}, LU5/L;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v9, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    move-object v8, v2

    .line 108
    check-cast v8, Loi/l;

    .line 109
    .line 110
    invoke-interface {v9}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    iget-object v2, p0, Lcom/apple/android/music/ui/modal/w0;->c:LS/T0;

    .line 114
    .line 115
    const/4 v10, 0x6

    .line 116
    const/16 v11, 0x1e8

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    const/4 v5, 0x0

    .line 120
    const/4 v6, 0x0

    .line 121
    const/4 v7, 0x0

    .line 122
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 123
    .line 124
    .line 125
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method
