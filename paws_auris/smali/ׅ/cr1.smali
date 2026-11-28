.class public final synthetic Lׅ/cr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/nr1;

.field public final synthetic А:Lׅ/j30;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILׅ/j30;Lׅ/nr1;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/cr1;->В:I

    iput-object p2, p0, Lׅ/cr1;->А:Lׅ/j30;

    iput-object p3, p0, Lׅ/cr1;->B:Lׅ/nr1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/j30;Lׅ/nr1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/cr1;->В:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/cr1;->B:Lׅ/nr1;

    iput-object p1, p0, Lׅ/cr1;->А:Lׅ/j30;

    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 6

    .line 1
    iget v0, p0, Lׅ/cr1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, p2

    .line 12
    check-cast v0, Ljava/lang/Integer;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lׅ/cr1;->А:Lׅ/j30;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lׅ/j30;->e(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lׅ/cr1;->B:Lׅ/nr1;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/nr1;->V:Lׅ/yq1;

    .line 26
    .line 27
    invoke-virtual {v0, p1, p2}, Lׅ/yq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :pswitch_0
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 33
    .line 34
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    move-object v0, p2

    .line 38
    check-cast v0, Ljava/lang/Integer;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v1, p0, Lׅ/cr1;->А:Lׅ/j30;

    .line 45
    .line 46
    iget-object v1, v1, Lׅ/j30;->с:Lׅ/ti0;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Lׅ/qg0;->у(I)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lׅ/cr1;->B:Lׅ/nr1;

    .line 52
    .line 53
    iget-object v0, v0, Lׅ/nr1;->W:Lׅ/yq1;

    .line 54
    .line 55
    invoke-virtual {v0, p1, p2}, Lׅ/yq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    return p1

    .line 60
    :pswitch_1
    new-instance v0, Lׅ/fx;

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    iget-object v1, p0, Lׅ/cr1;->А:Lׅ/j30;

    .line 64
    .line 65
    iget-object v3, p0, Lׅ/cr1;->B:Lׅ/nr1;

    .line 66
    .line 67
    move-object v4, p1

    .line 68
    move-object v2, p2

    .line 69
    invoke-direct/range {v0 .. v5}, Lׅ/fx;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    const p1, 0x7f0809b9

    .line 73
    .line 74
    .line 75
    const p2, 0x7f080072

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, p1, p2, v0}, Lׅ/nr1;->i0(IILkotlin/jvm/functions/Function0;)V

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    return p1

    .line 83
    :pswitch_2
    move-object v4, p1

    .line 84
    move-object v2, p2

    .line 85
    const-string p1, "null cannot be cast to non-null type kotlin.Int"

    .line 86
    .line 87
    invoke-static {v2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    move-object p2, v2

    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    and-int/lit16 p2, p1, 0x3ff0

    .line 98
    .line 99
    if-nez p2, :cond_0

    .line 100
    .line 101
    const/4 p1, 0x0

    .line 102
    goto :goto_0

    .line 103
    :cond_0
    iget-object p2, p0, Lׅ/cr1;->А:Lׅ/j30;

    .line 104
    .line 105
    iget-object p2, p2, Lׅ/j30;->d:Lׅ/ti0;

    .line 106
    .line 107
    invoke-virtual {p2, p1}, Lׅ/qg0;->у(I)V

    .line 108
    .line 109
    .line 110
    const/16 p1, 0x3e8

    .line 111
    .line 112
    iget-object p2, p0, Lׅ/cr1;->B:Lׅ/nr1;

    .line 113
    .line 114
    invoke-virtual {p2, p1, v4}, Lׅ/nr1;->b0(ILandroid/preference/Preference;)V

    .line 115
    .line 116
    .line 117
    const/4 p1, 0x1

    .line 118
    :goto_0
    return p1

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
