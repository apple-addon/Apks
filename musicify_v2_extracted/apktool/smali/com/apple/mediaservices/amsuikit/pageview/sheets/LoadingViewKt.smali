.class public final Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "LO0/i;",
        "modifier",
        "",
        "LoadingView",
        "(LO0/i;Lz0/n;II)V",
        "LoadingViewPreview",
        "(Lz0/n;I)V",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final LoadingView(LO0/i;Lz0/n;II)V
    .locals 12

    .line 1
    const v0, 0x7b97b2af

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    and-int/lit8 p1, p3, 0x1

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    or-int/lit8 v1, p2, 0x6

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    and-int/lit8 v1, p2, 0x6

    .line 17
    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {v9, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v1, v0

    .line 29
    :goto_0
    or-int/2addr v1, p2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move v1, p2

    .line 32
    :goto_1
    and-int/lit8 v1, v1, 0x3

    .line 33
    .line 34
    if-ne v1, v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_3
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_4
    :goto_2
    if-eqz p1, :cond_5

    .line 48
    .line 49
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 50
    .line 51
    :cond_5
    sget-object p1, LO0/c$a;->e:LO0/e;

    .line 52
    .line 53
    const-string v0, "loading-view"

    .line 54
    .line 55
    invoke-static {p0, v0}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-static {p1, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-wide v1, v9, Lz0/q;->T:J

    .line 65
    .line 66
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v0, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 84
    .line 85
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 86
    .line 87
    .line 88
    iget-boolean v4, v9, Lz0/q;->S:Z

    .line 89
    .line 90
    if-eqz v4, :cond_6

    .line 91
    .line 92
    invoke-virtual {v9, v3}, Lz0/q;->H(Loi/a;)V

    .line 93
    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_6
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 97
    .line 98
    .line 99
    :goto_3
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 100
    .line 101
    invoke-static {p1, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    sget-object p1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 105
    .line 106
    invoke-static {v2, p1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 114
    .line 115
    invoke-static {v9, p1, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 116
    .line 117
    .line 118
    sget-object p1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 119
    .line 120
    invoke-static {v9, p1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 121
    .line 122
    .line 123
    sget-object p1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 124
    .line 125
    invoke-static {v0, p1, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 126
    .line 127
    .line 128
    const/4 v7, 0x0

    .line 129
    const/4 v8, 0x0

    .line 130
    const/4 v1, 0x0

    .line 131
    const-wide/16 v2, 0x0

    .line 132
    .line 133
    const/4 v4, 0x0

    .line 134
    const-wide/16 v5, 0x0

    .line 135
    .line 136
    const/4 v10, 0x0

    .line 137
    const/16 v11, 0x3f

    .line 138
    .line 139
    invoke-static/range {v1 .. v11}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 140
    .line 141
    .line 142
    const/4 p1, 0x1

    .line 143
    invoke-virtual {v9, p1}, Lz0/q;->Y(Z)V

    .line 144
    .line 145
    .line 146
    :goto_4
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_7

    .line 151
    .line 152
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/j;

    .line 153
    .line 154
    invoke-direct {v0, p2, p3, p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/j;-><init>(IILO0/i;)V

    .line 155
    .line 156
    .line 157
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 158
    .line 159
    :cond_7
    return-void
.end method

.method private static final LoadingView$lambda$1(LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p3, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;->LoadingView(LO0/i;Lz0/n;II)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final LoadingViewPreview(Lz0/n;I)V
    .locals 14

    .line 1
    const v0, 0xcc6d196

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v11

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 22
    .line 23
    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    .line 25
    invoke-static {p0, v0}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$LoadingViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$LoadingViewKt;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$LoadingViewKt;->getLambda$-448083407$AMSUIKit_release()Loi/p;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v9, 0x0

    .line 37
    const/4 v2, 0x0

    .line 38
    const-wide/16 v3, 0x0

    .line 39
    .line 40
    const-wide/16 v5, 0x0

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    const v12, 0xc00006

    .line 44
    .line 45
    .line 46
    const/16 v13, 0x7e

    .line 47
    .line 48
    invoke-static/range {v1 .. v13}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 49
    .line 50
    .line 51
    :goto_1
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_2

    .line 56
    .line 57
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/k;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/k;-><init>(II)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method private static final LoadingViewPreview$lambda$2(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;->LoadingViewPreview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;->LoadingViewPreview$lambda$2(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LO0/i;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/LoadingViewKt;->LoadingView$lambda$1(LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
