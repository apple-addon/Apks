.class public final synthetic Lׅ/o20;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/q71;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/o20;->B:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;)I
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lׅ/o20;->B:I

    .line 3
    .line 4
    if-ge v1, v0, :cond_1

    .line 5
    .line 6
    sget-object v0, Lׅ/p20;->Н:Lׅ/p20;

    .line 7
    .line 8
    invoke-static {p1}, Lׅ/h0;->Х(Landroid/content/Context;)Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v3, Lׅ/a42;->X:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v3, "_preferences"

    .line 21
    .line 22
    invoke-static {p1, v3}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    sput-object p1, Lׅ/a42;->X:Ljava/lang/String;

    .line 27
    .line 28
    :cond_0
    sget-object p1, Lׅ/a42;->X:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v2, p1}, Lׅ/m30;->C(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 44
    .line 45
    .line 46
    :cond_1
    const/4 p1, 0x2

    .line 47
    if-ge v1, p1, :cond_6

    .line 48
    .line 49
    sget-object v0, Lׅ/p20;->i:Lׅ/h40;

    .line 50
    .line 51
    iget v1, v0, Lׅ/i40;->А:F

    .line 52
    .line 53
    const/high16 v2, -0x40800000    # -1.0f

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    cmpg-float v1, v1, v3

    .line 57
    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 61
    .line 62
    .line 63
    :cond_2
    sget-object v0, Lׅ/p20;->h:Lׅ/h40;

    .line 64
    .line 65
    iget v1, v0, Lׅ/i40;->А:F

    .line 66
    .line 67
    cmpg-float v1, v1, v3

    .line 68
    .line 69
    if-nez v1, :cond_3

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 72
    .line 73
    .line 74
    :cond_3
    sget-object v0, Lׅ/p20;->k:Lׅ/h40;

    .line 75
    .line 76
    iget v1, v0, Lׅ/i40;->А:F

    .line 77
    .line 78
    cmpg-float v1, v1, v3

    .line 79
    .line 80
    if-nez v1, :cond_4

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 83
    .line 84
    .line 85
    :cond_4
    sget-object v0, Lׅ/p20;->g:Lׅ/h40;

    .line 86
    .line 87
    iget v1, v0, Lׅ/i40;->А:F

    .line 88
    .line 89
    cmpg-float v1, v1, v3

    .line 90
    .line 91
    if-nez v1, :cond_5

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 94
    .line 95
    .line 96
    :cond_5
    sget-object v0, Lׅ/p20;->j:Lׅ/h40;

    .line 97
    .line 98
    iget v1, v0, Lׅ/i40;->А:F

    .line 99
    .line 100
    cmpg-float v1, v1, v3

    .line 101
    .line 102
    if-nez v1, :cond_6

    .line 103
    .line 104
    invoke-virtual {v0, v2}, Lׅ/i40;->у(F)V

    .line 105
    .line 106
    .line 107
    :cond_6
    return p1
.end method
