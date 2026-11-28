.class public final synthetic Lcom/apple/android/music/library/fragments/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LCk/c0;

.field public final synthetic c:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

.field public final synthetic d:Loi/l;

.field public final synthetic e:Loi/a;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;LCk/c0;Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Loi/l;Loi/a;Lz0/t0;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/K;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/K;->b:LCk/c0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/K;->c:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library/fragments/K;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library/fragments/K;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/library/fragments/K;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/library/fragments/K;->g:Landroid/content/Context;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LV/M;

    .line 3
    .line 4
    sget p1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 5
    .line 6
    const-string p1, "$this$LazyVerticalGrid"

    .line 7
    .line 8
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/K;->a:Lz0/t0;

    .line 12
    .line 13
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    move-object v2, p1

    .line 18
    check-cast v2, Ljava/util/List;

    .line 19
    .line 20
    new-instance p1, Lcom/apple/android/music/library/fragments/M;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {p1, v1}, Lcom/apple/android/music/library/fragments/M;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    new-instance v11, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$d;

    .line 31
    .line 32
    invoke-direct {v11, p1, v2}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$d;-><init>(Lcom/apple/android/music/library/fragments/M;Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    new-instance p1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$e;

    .line 36
    .line 37
    invoke-direct {p1, v2}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$e;-><init>(Ljava/util/List;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;

    .line 41
    .line 42
    iget-object v9, p0, Lcom/apple/android/music/library/fragments/K;->g:Landroid/content/Context;

    .line 43
    .line 44
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/K;->b:LCk/c0;

    .line 45
    .line 46
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/K;->c:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 47
    .line 48
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/K;->d:Loi/l;

    .line 49
    .line 50
    iget-object v6, p0, Lcom/apple/android/music/library/fragments/K;->e:Loi/a;

    .line 51
    .line 52
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/K;->f:Lz0/t0;

    .line 53
    .line 54
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$f;-><init>(Ljava/util/List;LCk/c0;Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Loi/l;Loi/a;Lz0/t0;Lz0/t0;Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    move-object p0, v4

    .line 58
    new-instance v5, LH0/h;

    .line 59
    .line 60
    const v2, -0x73c450aa

    .line 61
    .line 62
    .line 63
    const/4 v6, 0x1

    .line 64
    invoke-direct {v5, v2, v1, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 65
    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    move-object v4, p1

    .line 69
    move v1, v10

    .line 70
    move-object v2, v11

    .line 71
    invoke-interface/range {v0 .. v5}, LV/M;->h(ILoi/l;Loi/p;Loi/l;LH0/h;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_0

    .line 85
    .line 86
    new-instance p1, LD1/h;

    .line 87
    .line 88
    const/4 v1, 0x4

    .line 89
    invoke-direct {p1, p0, v1, v9}, LD1/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$b;

    .line 93
    .line 94
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$b;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 95
    .line 96
    .line 97
    new-instance p0, LH0/h;

    .line 98
    .line 99
    const v2, -0x33960cb9    # -6.1328668E7f

    .line 100
    .line 101
    .line 102
    invoke-direct {p0, v2, v1, v6}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 103
    .line 104
    .line 105
    const/4 v1, 0x5

    .line 106
    const/4 v2, 0x0

    .line 107
    invoke-static {v0, v2, p1, p0, v1}, LV/M;->c(LV/M;Ljava/lang/String;Loi/l;LH0/h;I)V

    .line 108
    .line 109
    .line 110
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0
.end method
