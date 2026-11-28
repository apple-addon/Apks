.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment;->w1(Lz0/n;I)V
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
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:LV/Z;

.field public final synthetic d:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public constructor <init>(ZZLV/Z;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->c:LV/Z;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->d:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->a:Z

    .line 27
    .line 28
    if-nez p1, :cond_3

    .line 29
    .line 30
    const p1, 0x4cd29b2

    .line 31
    .line 32
    .line 33
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->e:Lz0/t0;

    .line 37
    .line 38
    iget-boolean p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->b:Z

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->d:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    const p0, 0x4cd9cfa

    .line 46
    .line 47
    .line 48
    invoke-interface {v5, p0}, Lz0/n;->P(I)V

    .line 49
    .line 50
    .line 51
    sget-object p0, LBa/C;->a:LBa/C;

    .line 52
    .line 53
    new-instance p2, Lcom/apple/android/music/library3/m;

    .line 54
    .line 55
    invoke-direct {p2, v0, p1}, Lcom/apple/android/music/library3/m;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;)V

    .line 56
    .line 57
    .line 58
    const p1, 0x5a555afe

    .line 59
    .line 60
    .line 61
    invoke-static {p1, v1, p2, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const/4 p2, 0x0

    .line 66
    const/16 v0, 0x36

    .line 67
    .line 68
    invoke-virtual {p0, p1, v5, v0, p2}, LBa/C;->i(LH0/h;Lz0/n;II)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v5}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    const p2, 0x4d03bd6

    .line 76
    .line 77
    .line 78
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 79
    .line 80
    .line 81
    sget-object p2, LBa/C;->a:LBa/C;

    .line 82
    .line 83
    new-instance v2, Lcom/apple/android/music/library3/n;

    .line 84
    .line 85
    invoke-direct {v2, v0, p1}, Lcom/apple/android/music/library3/n;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;)V

    .line 86
    .line 87
    .line 88
    const p1, -0x65ee5c5a

    .line 89
    .line 90
    .line 91
    invoke-static {p1, v1, v2, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;->c:LV/Z;

    .line 96
    .line 97
    const/16 v0, 0x1b0

    .line 98
    .line 99
    invoke-virtual {p2, p0, p1, v5, v0}, LBa/C;->k(LV/Z;LH0/h;Lz0/n;I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v5}, Lz0/n;->J()V

    .line 103
    .line 104
    .line 105
    :goto_1
    invoke-interface {v5}, Lz0/n;->J()V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    const p0, 0x4d4f381

    .line 110
    .line 111
    .line 112
    invoke-interface {v5, p0}, Lz0/n;->P(I)V

    .line 113
    .line 114
    .line 115
    sget-object v0, LBa/C;->a:LBa/C;

    .line 116
    .line 117
    const/16 v6, 0x6000

    .line 118
    .line 119
    const/16 v7, 0xf

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    const/4 v2, 0x0

    .line 123
    const/4 v3, 0x0

    .line 124
    const/4 v4, 0x0

    .line 125
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v5}, Lz0/n;->J()V

    .line 129
    .line 130
    .line 131
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method
