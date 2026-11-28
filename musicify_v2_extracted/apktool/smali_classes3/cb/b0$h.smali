.class public final Lcb/b0$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/b0;->b(Ldb/b;Landroid/net/Uri;Ljava/lang/String;Loi/a;Loi/a;Loi/l;Loi/a;Lz0/n;I)V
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


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ldb/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Ldb/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Ldb/b;

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Loi/l;LM0/q;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Ldb/b;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/b0$h;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/b0$h;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/b0$h;->c:LM0/q;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/b0$h;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/b0$h;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcb/b0$h;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcb/b0$h;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lcb/b0$h;->h:Ldb/b;

    .line 19
    .line 20
    iput-object p9, p0, Lcb/b0$h;->j:Ljava/util/List;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LS/q;->a:LS/q;

    .line 27
    .line 28
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 29
    .line 30
    sget-object v0, LO0/c$a;->b:LO0/e;

    .line 31
    .line 32
    invoke-virtual {p1, p2, v0}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const p1, -0x385252b0    # -88922.625f

    .line 37
    .line 38
    .line 39
    invoke-interface {v3, p1}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcb/b0$h;->b:Loi/l;

    .line 43
    .line 44
    invoke-interface {v3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iget-object p2, p0, Lcb/b0$h;->c:LM0/q;

    .line 49
    .line 50
    invoke-interface {v3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    or-int/2addr p1, p2

    .line 55
    iget-object p2, p0, Lcb/b0$h;->d:Lz0/t0;

    .line 56
    .line 57
    invoke-interface {v3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    or-int/2addr p1, p2

    .line 62
    iget-object p2, p0, Lcb/b0$h;->e:Lz0/t0;

    .line 63
    .line 64
    invoke-interface {v3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    or-int/2addr p1, p2

    .line 69
    iget-object p2, p0, Lcb/b0$h;->f:Lz0/t0;

    .line 70
    .line 71
    invoke-interface {v3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    or-int/2addr p1, p2

    .line 76
    iget-object p2, p0, Lcb/b0$h;->g:Lz0/t0;

    .line 77
    .line 78
    invoke-interface {v3, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    or-int/2addr p1, p2

    .line 83
    iget-object p2, p0, Lcb/b0$h;->h:Ldb/b;

    .line 84
    .line 85
    invoke-interface {v3, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    or-int/2addr p1, p2

    .line 90
    iget-object p2, p0, Lcb/b0$h;->j:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {v3, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    or-int/2addr p1, p2

    .line 97
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-nez p1, :cond_2

    .line 102
    .line 103
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 104
    .line 105
    if-ne p2, p1, :cond_3

    .line 106
    .line 107
    :cond_2
    new-instance v4, Lcb/f0;

    .line 108
    .line 109
    iget-object v9, p0, Lcb/b0$h;->d:Lz0/t0;

    .line 110
    .line 111
    iget-object v10, p0, Lcb/b0$h;->e:Lz0/t0;

    .line 112
    .line 113
    iget-object v5, p0, Lcb/b0$h;->b:Loi/l;

    .line 114
    .line 115
    iget-object v6, p0, Lcb/b0$h;->c:LM0/q;

    .line 116
    .line 117
    iget-object v7, p0, Lcb/b0$h;->h:Ldb/b;

    .line 118
    .line 119
    iget-object v8, p0, Lcb/b0$h;->j:Ljava/util/List;

    .line 120
    .line 121
    iget-object v11, p0, Lcb/b0$h;->f:Lz0/t0;

    .line 122
    .line 123
    iget-object v12, p0, Lcb/b0$h;->g:Lz0/t0;

    .line 124
    .line 125
    invoke-direct/range {v4 .. v12}, Lcb/f0;-><init>(Loi/l;LM0/q;Ldb/b;Ljava/util/List;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v3, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    move-object p2, v4

    .line 132
    :cond_3
    move-object v2, p2

    .line 133
    check-cast v2, Loi/a;

    .line 134
    .line 135
    invoke-interface {v3}, Lz0/n;->J()V

    .line 136
    .line 137
    .line 138
    const/4 v5, 0x0

    .line 139
    iget-object v0, p0, Lcb/b0$h;->a:Loi/a;

    .line 140
    .line 141
    const/4 v4, 0x0

    .line 142
    invoke-static/range {v0 .. v5}, Lcb/b0;->c(Loi/a;LO0/i;Loi/a;Lz0/n;II)V

    .line 143
    .line 144
    .line 145
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    return-object p0
.end method
