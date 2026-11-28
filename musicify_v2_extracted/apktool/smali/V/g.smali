.class public final synthetic LV/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILO0/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    iput p1, p0, LV/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LV/g;->b:Ljava/lang/Object;

    iput-object p3, p0, LV/g;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LV/b$a;LS/e$e;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LV/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV/g;->b:Ljava/lang/Object;

    iput-object p2, p0, LV/g;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LV/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, LV/g;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LO0/i;

    .line 21
    .line 22
    iget-object p0, p0, LV/g;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p0, v0, p1, p2}, LD1/v;->b(Ljava/lang/String;LO0/i;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    move-object v1, p1

    .line 33
    check-cast v1, LO1/c;

    .line 34
    .line 35
    check-cast p2, LO1/a;

    .line 36
    .line 37
    iget-wide v2, p2, LO1/a;->a:J

    .line 38
    .line 39
    invoke-static {v2, v3}, LO1/a;->h(J)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const v0, 0x7fffffff

    .line 44
    .line 45
    .line 46
    if-eq p1, v0, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const-string p1, "LazyVerticalGrid\'s width should be bound by parent."

    .line 50
    .line 51
    invoke-static {p1}, LR/d;->a(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iget-wide p1, p2, LO1/a;->a:J

    .line 55
    .line 56
    invoke-static {p1, p2}, LO1/a;->h(J)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iget-object p1, p0, LV/g;->c:Ljava/lang/Object;

    .line 61
    .line 62
    move-object v0, p1

    .line 63
    check-cast v0, LS/e$e;

    .line 64
    .line 65
    invoke-interface {v0}, LS/e$e;->a()F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-interface {v1, p1}, LO1/c;->x0(F)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iget-object p0, p0, LV/g;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, LV/b$a;

    .line 76
    .line 77
    invoke-virtual {p0, v2, p1}, LV/b$a;->a(II)Ljava/util/ArrayList;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    array-length p0, v3

    .line 86
    new-array v5, p0, [I

    .line 87
    .line 88
    sget-object v4, LO1/n;->Ltr:LO1/n;

    .line 89
    .line 90
    invoke-interface/range {v0 .. v5}, LS/e$e;->c(LO1/c;I[ILO1/n;[I)V

    .line 91
    .line 92
    .line 93
    new-instance p0, LV/P;

    .line 94
    .line 95
    invoke-direct {p0, v3, v5}, LV/P;-><init>([I[I)V

    .line 96
    .line 97
    .line 98
    return-object p0

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
