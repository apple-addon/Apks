.class public final Lm7/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Landroid/content/res/ColorStateList;

.field public final g:Landroid/content/res/ColorStateList;

.field public final h:Landroid/content/res/ColorStateList;

.field public final i:Landroid/content/res/ColorStateList;

.field public final j:I


# direct methods
.method public constructor <init>(ILm7/d;ZZ)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget v0, p2, Lm7/d;->a:I

    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    invoke-static {p1, v0, p3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :cond_0
    iput v0, p0, Lm7/d$a;->a:I

    .line 13
    .line 14
    iget p4, p2, Lm7/d;->b:I

    .line 15
    .line 16
    invoke-static {p1, p4, p3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    iput p4, p0, Lm7/d$a;->b:I

    .line 21
    .line 22
    iget v1, p2, Lm7/d;->e:I

    .line 23
    .line 24
    invoke-static {p1, v1, p3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iput v1, p0, Lm7/d$a;->c:I

    .line 29
    .line 30
    iget v1, p2, Lm7/d;->d:I

    .line 31
    .line 32
    invoke-static {p1, v1, p3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, p0, Lm7/d$a;->d:I

    .line 37
    .line 38
    iget v2, p2, Lm7/d;->g:I

    .line 39
    .line 40
    invoke-static {p1, v2, p3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    iput v2, p0, Lm7/d$a;->e:I

    .line 45
    .line 46
    sget-object v2, Lm7/d;->l:[[I

    .line 47
    .line 48
    const v2, 0x3e99999a    # 0.3f

    .line 49
    .line 50
    .line 51
    invoke-static {v2, v0}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    new-instance v4, Landroid/content/res/ColorStateList;

    .line 56
    .line 57
    sget-object v5, Lm7/d;->l:[[I

    .line 58
    .line 59
    filled-new-array {v3, v0}, [I

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-direct {v4, v5, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 64
    .line 65
    .line 66
    iput-object v4, p0, Lm7/d$a;->f:Landroid/content/res/ColorStateList;

    .line 67
    .line 68
    invoke-static {v2, p4}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    new-instance v2, Landroid/content/res/ColorStateList;

    .line 73
    .line 74
    filled-new-array {v0, p4}, [I

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-direct {v2, v5, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 79
    .line 80
    .line 81
    iput-object v2, p0, Lm7/d$a;->g:Landroid/content/res/ColorStateList;

    .line 82
    .line 83
    invoke-static {p4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 84
    .line 85
    .line 86
    move-result-object p4

    .line 87
    const-string v0, "valueOf(...)"

    .line 88
    .line 89
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iput-object p4, p0, Lm7/d$a;->h:Landroid/content/res/ColorStateList;

    .line 93
    .line 94
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 95
    .line 96
    .line 97
    move-result-object p4

    .line 98
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iput-object p4, p0, Lm7/d$a;->i:Landroid/content/res/ColorStateList;

    .line 102
    .line 103
    iget p2, p2, Lm7/d;->k:I

    .line 104
    .line 105
    invoke-static {p1, p2, p3}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    iput p1, p0, Lm7/d$a;->j:I

    .line 110
    .line 111
    return-void
.end method
