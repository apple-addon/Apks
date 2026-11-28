.class public final LSb/B5$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LSb/B5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static a(Lz0/n;I)LSb/B5$a;
    .locals 4

    .line 1
    const p1, 0x458d9bb2

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, p1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p1, LRb/n;->e:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lbc/g;

    .line 14
    .line 15
    iget-object v0, v0, Lbc/g;->q:Lg8/a;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p0, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lbc/g;

    .line 26
    .line 27
    iget-object p1, p1, Lbc/g;->w:Lg8/a;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const v1, 0x147d5467

    .line 34
    .line 35
    .line 36
    invoke-interface {p0, v1}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->n(Lz0/n;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v1, 0x1

    .line 48
    :goto_0
    invoke-interface {p0}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    const v2, 0x7311b091

    .line 52
    .line 53
    .line 54
    invoke-interface {p0, v2}, Lz0/n;->P(I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-interface {p0, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    or-int/2addr v2, v3

    .line 66
    invoke-interface {p0, v1}, Lz0/n;->e(I)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    or-int/2addr v2, v3

    .line 71
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    if-nez v2, :cond_1

    .line 76
    .line 77
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 78
    .line 79
    if-ne v3, v2, :cond_2

    .line 80
    .line 81
    :cond_1
    new-instance v3, LSb/B5$a;

    .line 82
    .line 83
    invoke-direct {v3, v0, p1, v1, v1}, LSb/B5$a;-><init>(Lz1/X;Lz1/X;II)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p0, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    check-cast v3, LSb/B5$a;

    .line 90
    .line 91
    invoke-interface {p0}, Lz0/n;->J()V

    .line 92
    .line 93
    .line 94
    invoke-interface {p0}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    return-object v3
.end method
