.class public final Lbc/w;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lbc/f;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Lbc/f;

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    int-to-float v1, v1

    .line 6
    move v2, v1

    .line 7
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/16 v3, 0x1c

    .line 12
    .line 13
    int-to-float v3, v3

    .line 14
    move v4, v2

    .line 15
    invoke-static {v3}, La0/h;->a(F)La0/g;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/16 v5, 0xc

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-static {v3, v3, v6, v6, v5}, La0/h;->b(FFFFI)La0/g;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/16 v5, 0x8

    .line 27
    .line 28
    int-to-float v5, v5

    .line 29
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const/4 v6, 0x3

    .line 34
    int-to-float v6, v6

    .line 35
    invoke-static {v6}, La0/h;->a(F)La0/g;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const/4 v7, 0x5

    .line 40
    int-to-float v7, v7

    .line 41
    invoke-static {v7}, La0/h;->a(F)La0/g;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    const/4 v8, 0x7

    .line 46
    int-to-float v8, v8

    .line 47
    invoke-static {v8}, La0/h;->a(F)La0/g;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    const/16 v9, 0xa

    .line 52
    .line 53
    int-to-float v9, v9

    .line 54
    invoke-static {v9}, La0/h;->a(F)La0/g;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    const/16 v10, 0xe

    .line 59
    .line 60
    int-to-float v10, v10

    .line 61
    invoke-static {v10}, La0/h;->a(F)La0/g;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-static {v4}, La0/h;->a(F)La0/g;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const/16 v11, 0x50

    .line 70
    .line 71
    int-to-float v11, v11

    .line 72
    invoke-static {v11}, La0/h;->a(F)La0/g;

    .line 73
    .line 74
    .line 75
    move-result-object v11

    .line 76
    move-object v12, v10

    .line 77
    move-object v10, v4

    .line 78
    move-object v4, v5

    .line 79
    move-object v5, v6

    .line 80
    move-object v6, v7

    .line 81
    move-object v7, v8

    .line 82
    move-object v8, v9

    .line 83
    move-object v9, v12

    .line 84
    invoke-direct/range {v0 .. v11}, Lbc/f;-><init>(La0/g;La0/g;La0/g;La0/g;La0/g;La0/g;La0/g;La0/g;La0/g;La0/g;La0/g;)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lbc/w;->a:Lbc/f;

    .line 88
    .line 89
    return-void
.end method
