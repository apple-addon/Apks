.class public Ll9/f;
.super Ljavax/mail/Flags;
.source "SourceFile"

# interfaces
.implements Ll9/m;


# static fields
.field public static final b:[C

.field private static final serialVersionUID:J = 0x617d1827c5428feL


# instance fields
.field public a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll9/f;->b:[C

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 2
        0x46s
        0x4cs
        0x41s
        0x47s
        0x53s
    .end array-data
.end method

.method public constructor <init>(Ll9/j;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljavax/mail/Flags;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Ll9/f;->a:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ll9/j;->I()[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_d

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    array-length v2, p1

    .line 22
    if-lt v1, v2, :cond_0

    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_0
    aget-object v2, p1, v1

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/4 v4, 0x2

    .line 33
    if-lt v3, v4, :cond_b

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/16 v5, 0x5c

    .line 40
    .line 41
    if-ne v3, v5, :cond_b

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-static {v3}, Ljava/lang/Character;->toUpperCase(C)C

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/16 v5, 0x2a

    .line 53
    .line 54
    if-eq v3, v5, :cond_a

    .line 55
    .line 56
    const/16 v5, 0x41

    .line 57
    .line 58
    if-eq v3, v5, :cond_9

    .line 59
    .line 60
    const/16 v5, 0x44

    .line 61
    .line 62
    const/16 v6, 0x52

    .line 63
    .line 64
    if-eq v3, v5, :cond_4

    .line 65
    .line 66
    const/16 v4, 0x46

    .line 67
    .line 68
    if-eq v3, v4, :cond_3

    .line 69
    .line 70
    if-eq v3, v6, :cond_2

    .line 71
    .line 72
    const/16 v4, 0x53

    .line 73
    .line 74
    if-eq v3, v4, :cond_1

    .line 75
    .line 76
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_1
    sget-object v2, Ljavax/mail/Flags$Flag;->SEEN:Ljavax/mail/Flags$Flag;

    .line 81
    .line 82
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    sget-object v2, Ljavax/mail/Flags$Flag;->RECENT:Ljavax/mail/Flags$Flag;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_3
    sget-object v2, Ljavax/mail/Flags$Flag;->FLAGGED:Ljavax/mail/Flags$Flag;

    .line 93
    .line 94
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    const/4 v5, 0x3

    .line 103
    if-lt v3, v5, :cond_8

    .line 104
    .line 105
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    const/16 v3, 0x65

    .line 110
    .line 111
    if-eq v2, v3, :cond_7

    .line 112
    .line 113
    const/16 v3, 0x45

    .line 114
    .line 115
    if-ne v2, v3, :cond_5

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    const/16 v3, 0x72

    .line 119
    .line 120
    if-eq v2, v3, :cond_6

    .line 121
    .line 122
    if-ne v2, v6, :cond_c

    .line 123
    .line 124
    :cond_6
    sget-object v2, Ljavax/mail/Flags$Flag;->DRAFT:Ljavax/mail/Flags$Flag;

    .line 125
    .line 126
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_7
    :goto_1
    sget-object v2, Ljavax/mail/Flags$Flag;->DELETED:Ljavax/mail/Flags$Flag;

    .line 131
    .line 132
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_8
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_9
    sget-object v2, Ljavax/mail/Flags$Flag;->ANSWERED:Ljavax/mail/Flags$Flag;

    .line 141
    .line 142
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_a
    sget-object v2, Ljavax/mail/Flags$Flag;->USER:Ljavax/mail/Flags$Flag;

    .line 147
    .line 148
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_b
    invoke-virtual {p0, v2}, Ljavax/mail/Flags;->add(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_c
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_d
    :goto_3
    return-void
.end method
