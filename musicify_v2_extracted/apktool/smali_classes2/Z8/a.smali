.class public final LZ8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ8/a$c;,
        LZ8/a$b;
    }
.end annotation


# instance fields
.field public final a:LZ8/a$c;

.field public final b:Ljava/util/regex/Pattern;


# direct methods
.method public constructor <init>(LZ8/a$c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ8/a;->a:LZ8/a$c;

    .line 5
    .line 6
    sget-object v0, LZ8/a$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const-string p1, "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%]).{8,20})"

    .line 22
    .line 23
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LZ8/a;->b:Ljava/util/regex/Pattern;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const-string p1, "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"

    .line 31
    .line 32
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, LZ8/a;->b:Ljava/util/regex/Pattern;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LZ8/a$b;
    .locals 2

    .line 1
    iget-object v0, p0, LZ8/a;->a:LZ8/a$c;

    .line 2
    .line 3
    sget-object v1, LZ8/a$c;->ICLOUD_PASSWORD:LZ8/a$c;

    .line 4
    .line 5
    iget-object p0, p0, LZ8/a;->b:Ljava/util/regex/Pattern;

    .line 6
    .line 7
    if-ne v0, v1, :cond_5

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_4

    .line 18
    .line 19
    const-string p0, "(.{8,20})"

    .line 20
    .line 21
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    const-string p0, ".*[A-Z].*"

    .line 36
    .line 37
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    const-string p0, ".*[a-z].*"

    .line 52
    .line 53
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_1

    .line 66
    .line 67
    const-string p0, "(.*\\d.*)"

    .line 68
    .line 69
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_0

    .line 82
    .line 83
    sget-object p0, LZ8/a$b;->SUCCESS:LZ8/a$b;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_0
    sget-object p0, LZ8/a$b;->PASSWORD_NUMBER_MISSING:LZ8/a$b;

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_1
    sget-object p0, LZ8/a$b;->PASSWORD_LOWERCASE_MISSING:LZ8/a$b;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_2
    sget-object p0, LZ8/a$b;->PASSWORD_UPPERCASE_MISSING:LZ8/a$b;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_3
    sget-object p0, LZ8/a$b;->PASSWORD_LENGTH_SHORT:LZ8/a$b;

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_4
    sget-object p0, LZ8/a$b;->SUCCESS:LZ8/a$b;

    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_5
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-eqz p0, :cond_6

    .line 110
    .line 111
    sget-object p0, LZ8/a$b;->SUCCESS:LZ8/a$b;

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_6
    sget-object p0, LZ8/a$b;->FAILURE_GENERIC:LZ8/a$b;

    .line 115
    .line 116
    return-object p0
.end method
