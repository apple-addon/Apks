.class public final synthetic Lׅ/pp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/zp1;

.field public final synthetic А:Lׅ/x10;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILׅ/x10;Lׅ/zp1;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/pp1;->В:I

    iput-object p2, p0, Lׅ/pp1;->А:Lׅ/x10;

    iput-object p3, p0, Lׅ/pp1;->B:Lׅ/zp1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/x10;Lׅ/zp1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/pp1;->В:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/pp1;->B:Lׅ/zp1;

    iput-object p1, p0, Lׅ/pp1;->А:Lׅ/x10;

    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 9

    .line 1
    iget v0, p0, Lׅ/pp1;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const-string v3, "null cannot be cast to non-null type kotlin.Int"

    .line 6
    .line 7
    iget-object v4, p0, Lׅ/pp1;->B:Lׅ/zp1;

    .line 8
    .line 9
    iget-object v5, p0, Lׅ/pp1;->А:Lׅ/x10;

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    move-object v0, p2

    .line 18
    check-cast v0, Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {v5, v0}, Lׅ/x10;->f(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, v4, Lׅ/zp1;->Y:Lׅ/jp1;

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lׅ/jp1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    return v2

    .line 33
    :pswitch_0
    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    move-object v0, p2

    .line 37
    check-cast v0, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget-object v1, v5, Lׅ/x10;->a:Lׅ/ci0;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 46
    .line 47
    .line 48
    iget-object v0, v4, Lׅ/zp1;->a0:Lׅ/jp1;

    .line 49
    .line 50
    invoke-virtual {v0, p1, p2}, Lׅ/jp1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return v2

    .line 54
    :pswitch_1
    new-instance v3, Lׅ/tv;

    .line 55
    .line 56
    const/4 v8, 0x1

    .line 57
    iget-object v4, p0, Lׅ/pp1;->А:Lׅ/x10;

    .line 58
    .line 59
    iget-object v6, p0, Lׅ/pp1;->B:Lׅ/zp1;

    .line 60
    .line 61
    move-object v7, p1

    .line 62
    move-object v5, p2

    .line 63
    invoke-direct/range {v3 .. v8}, Lׅ/tv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    const p1, 0x7f080a83

    .line 67
    .line 68
    .line 69
    const p2, 0x7f0800d3

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, p1, p2, v3}, Lׅ/zp1;->q0(IILkotlin/jvm/functions/Function0;)V

    .line 73
    .line 74
    .line 75
    return v1

    .line 76
    :pswitch_2
    move-object v7, p1

    .line 77
    move-object p1, p2

    .line 78
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    move-object p2, p1

    .line 82
    check-cast p2, Ljava/lang/Integer;

    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    and-int/lit16 p2, p1, 0x3ff0

    .line 89
    .line 90
    if-nez p2, :cond_0

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    iget-object p2, v5, Lׅ/x10;->e:Lׅ/ci0;

    .line 94
    .line 95
    invoke-virtual {p2, p1}, Lׅ/zf0;->у(I)V

    .line 96
    .line 97
    .line 98
    const/16 p1, 0x3e8

    .line 99
    .line 100
    invoke-virtual {v4, p1, v7}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 101
    .line 102
    .line 103
    const/4 v1, 0x1

    .line 104
    :goto_0
    return v1

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
