.class public final Lbc/m$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbc/m$a$a;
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
.field public static final a:Lbc/m$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lbc/m$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lbc/m$a;->a:Lbc/m$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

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
    const p0, 0x409dd174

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
    sget-object p3, Lbc/m$a$a;->a:[I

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
    const/high16 v0, 0x40000000    # 2.0f

    .line 33
    .line 34
    const/high16 v1, 0x40400000    # 3.0f

    .line 35
    .line 36
    const/high16 v2, 0x3f800000    # 1.0f

    .line 37
    .line 38
    packed-switch p3, :pswitch_data_0

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    new-instance p0, LW8/b;

    .line 45
    .line 46
    invoke-direct {p0, v0, v2, v0}, LW8/b;-><init>(FFF)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_0
    new-instance p0, LW8/b;

    .line 51
    .line 52
    const/high16 p1, 0x40800000    # 4.0f

    .line 53
    .line 54
    invoke-direct {p0, p1, v2, p1}, LW8/b;-><init>(FFF)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_1
    new-instance p0, LW8/b;

    .line 59
    .line 60
    invoke-direct {p0, v1, v2, v1}, LW8/b;-><init>(FFF)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_2
    new-instance p0, LW8/b;

    .line 65
    .line 66
    invoke-direct {p0, v0, v2, v0}, LW8/b;-><init>(FFF)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_3
    new-instance p0, LW8/b;

    .line 71
    .line 72
    invoke-direct {p0, v2, v2, v2}, LW8/b;-><init>(FFF)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_4
    new-instance p0, LW8/b;

    .line 77
    .line 78
    invoke-direct {p0, v1, v2, v1}, LW8/b;-><init>(FFF)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_5
    new-instance p0, LW8/b;

    .line 83
    .line 84
    invoke-direct {p0, v1, v0, v0}, LW8/b;-><init>(FFF)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_6
    new-instance p0, LW8/b;

    .line 89
    .line 90
    const p1, 0x40533333    # 3.3f

    .line 91
    .line 92
    .line 93
    invoke-direct {p0, p1, v2, v1}, LW8/b;-><init>(FFF)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :pswitch_7
    new-instance p0, LW8/b;

    .line 98
    .line 99
    invoke-direct {p0, v1, v0, v1}, LW8/b;-><init>(FFF)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_8
    if-eqz p0, :cond_1

    .line 104
    .line 105
    new-instance p0, LW8/b;

    .line 106
    .line 107
    invoke-direct {p0, v1, v0, v2}, LW8/b;-><init>(FFF)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_1
    new-instance p0, LW8/b;

    .line 112
    .line 113
    invoke-direct {p0, v2, v2, v2}, LW8/b;-><init>(FFF)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :pswitch_9
    new-instance p0, LW8/b;

    .line 118
    .line 119
    invoke-direct {p0, v1, v2, v1}, LW8/b;-><init>(FFF)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :pswitch_a
    new-instance p0, LW8/b;

    .line 124
    .line 125
    invoke-direct {p0, v0, v2, v0}, LW8/b;-><init>(FFF)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :pswitch_b
    new-instance p0, LW8/b;

    .line 130
    .line 131
    invoke-direct {p0, v2, v2, v2}, LW8/b;-><init>(FFF)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :pswitch_c
    new-instance p0, LW8/b;

    .line 136
    .line 137
    invoke-direct {p0, v2, v2, v2}, LW8/b;-><init>(FFF)V

    .line 138
    .line 139
    .line 140
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 141
    .line 142
    .line 143
    return-object p0

    .line 144
    nop

    .line 145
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
