.class public final Lbc/p$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbc/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbc/p$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LW8/c;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LW8/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lbc/p$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lbc/p$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbc/p$a;->a:Lbc/p$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LW8/c;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const p0, 0x6f269f73

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    sget-object p1, Lbc/l;->H:LW8/c;

    .line 19
    .line 20
    :cond_0
    invoke-static {p2}, LRb/I;->a(Lz0/n;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    sget-object p3, Lbc/p$a$a;->a:[I

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    aget p3, p3, v0

    .line 31
    .line 32
    const/high16 v0, 0x40300000    # 2.75f

    .line 33
    .line 34
    const/high16 v1, 0x40a00000    # 5.0f

    .line 35
    .line 36
    const/high16 v2, 0x40c00000    # 6.0f

    .line 37
    .line 38
    const/high16 v3, 0x40400000    # 3.0f

    .line 39
    .line 40
    const/high16 v4, 0x40000000    # 2.0f

    .line 41
    .line 42
    const/high16 v5, 0x3f800000    # 1.0f

    .line 43
    .line 44
    packed-switch p3, :pswitch_data_0

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    new-instance p0, LW8/b;

    .line 51
    .line 52
    invoke-direct {p0, v4, v5, v4}, LW8/b;-><init>(FFF)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :pswitch_0
    new-instance p0, LW8/b;

    .line 57
    .line 58
    const/high16 p1, 0x40e00000    # 7.0f

    .line 59
    .line 60
    invoke-direct {p0, p1, v5, p1}, LW8/b;-><init>(FFF)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_1
    new-instance p0, LW8/b;

    .line 65
    .line 66
    invoke-direct {p0, v2, v5, v2}, LW8/b;-><init>(FFF)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_2
    new-instance p0, LW8/b;

    .line 71
    .line 72
    invoke-direct {p0, v4, v5, v4}, LW8/b;-><init>(FFF)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_3
    new-instance p0, LW8/b;

    .line 77
    .line 78
    invoke-direct {p0, v4, v5, v4}, LW8/b;-><init>(FFF)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_4
    new-instance p0, LW8/b;

    .line 83
    .line 84
    invoke-direct {p0, v1, v5, v1}, LW8/b;-><init>(FFF)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_5
    new-instance p0, LW8/b;

    .line 89
    .line 90
    invoke-direct {p0, v3, v5, v3}, LW8/b;-><init>(FFF)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_6
    new-instance p0, LW8/b;

    .line 95
    .line 96
    invoke-direct {p0, v2, v5, v2}, LW8/b;-><init>(FFF)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_7
    new-instance p0, LW8/b;

    .line 101
    .line 102
    invoke-direct {p0, v0, v5, v3}, LW8/b;-><init>(FFF)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :pswitch_8
    if-eqz p0, :cond_1

    .line 107
    .line 108
    new-instance p0, LW8/b;

    .line 109
    .line 110
    invoke-direct {p0, v0, v5, v3}, LW8/b;-><init>(FFF)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    new-instance p0, LW8/b;

    .line 115
    .line 116
    invoke-direct {p0, v3, v5, v3}, LW8/b;-><init>(FFF)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :pswitch_9
    new-instance p0, LW8/b;

    .line 121
    .line 122
    invoke-direct {p0, v1, v5, v1}, LW8/b;-><init>(FFF)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :pswitch_a
    new-instance p0, LW8/b;

    .line 127
    .line 128
    const/high16 p1, 0x40800000    # 4.0f

    .line 129
    .line 130
    invoke-direct {p0, p1, v5, p1}, LW8/b;-><init>(FFF)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :pswitch_b
    new-instance p0, LW8/b;

    .line 135
    .line 136
    invoke-direct {p0, v4, v5, v4}, LW8/b;-><init>(FFF)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :pswitch_c
    new-instance p0, LW8/b;

    .line 141
    .line 142
    invoke-direct {p0, v4, v5, v4}, LW8/b;-><init>(FFF)V

    .line 143
    .line 144
    .line 145
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 146
    .line 147
    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
