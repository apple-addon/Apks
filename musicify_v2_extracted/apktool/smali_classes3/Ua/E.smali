.class public final synthetic LUa/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LTa/e;Ljava/util/Map;Landroid/content/Context;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LUa/E;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUa/E;->c:Ljava/lang/Object;

    iput-object p2, p0, LUa/E;->d:Ljava/lang/Object;

    iput-object p3, p0, LUa/E;->e:Ljava/lang/Object;

    iput p4, p0, LUa/E;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Ld1/a;Loi/p;ILjava/util/List;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LUa/E;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUa/E;->c:Ljava/lang/Object;

    iput-object p2, p0, LUa/E;->d:Ljava/lang/Object;

    iput p3, p0, LUa/E;->b:I

    iput-object p4, p0, LUa/E;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LUa/E;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LUa/E;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, LUa/E;->b:I

    .line 6
    .line 7
    iget-object v3, p0, LUa/E;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget p0, p0, LUa/E;->a:I

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    check-cast v3, Ld1/a;

    .line 16
    .line 17
    invoke-interface {v3, p0}, Ld1/a;->a(I)V

    .line 18
    .line 19
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast v1, Loi/p;

    .line 25
    .line 26
    check-cast v0, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    sget-object p0, LUa/F$g;->a:[I

    .line 35
    .line 36
    check-cast v3, LTa/e;

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    aget p0, p0, v3

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    if-eq p0, v3, :cond_2

    .line 46
    .line 47
    const/4 v3, 0x2

    .line 48
    if-eq p0, v3, :cond_2

    .line 49
    .line 50
    const/4 v3, 0x3

    .line 51
    if-eq p0, v3, :cond_1

    .line 52
    .line 53
    const/4 v3, 0x4

    .line 54
    if-ne p0, v3, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance p0, Lai/n;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_1
    :goto_0
    const p0, 0x7f080491

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const p0, 0x7f080490

    .line 68
    .line 69
    .line 70
    :goto_1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v1, Ljava/util/Map;

    .line 75
    .line 76
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-nez v4, :cond_3

    .line 81
    .line 82
    check-cast v0, Landroid/content/Context;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v4, Landroid/graphics/BitmapFactory$Options;

    .line 89
    .line 90
    invoke-direct {v4}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 91
    .line 92
    .line 93
    const/16 v5, 0x15

    .line 94
    .line 95
    iput v5, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 96
    .line 97
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    invoke-static {v0, p0, v4}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    sget-object v0, LUa/X;->a:Lz0/T;

    .line 107
    .line 108
    sget-object v0, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 109
    .line 110
    const/16 v4, 0x19

    .line 111
    .line 112
    invoke-static {v0, p0, v4}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-static {p0, v2, v2}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    :cond_3
    check-cast v4, Landroid/graphics/Bitmap;

    .line 124
    .line 125
    return-object v4

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
