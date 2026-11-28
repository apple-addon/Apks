.class public final LZg/x;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LZg/x;

.field public static final b:LCk/q0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LZg/x;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZg/x;->a:LZg/x;

    .line 7
    .line 8
    new-instance v0, LKg/d;

    .line 9
    .line 10
    invoke-direct {v0}, LKg/d;-><init>()V

    .line 11
    .line 12
    .line 13
    sget-object v1, LZg/g;->a:LZg/g;

    .line 14
    .line 15
    const-class v2, LZg/w;

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1}, LKg/d;->a(Ljava/lang/Class;LIg/d;)LJg/b;

    .line 18
    .line 19
    .line 20
    sget-object v1, LZg/h;->a:LZg/h;

    .line 21
    .line 22
    const-class v2, LZg/D;

    .line 23
    .line 24
    invoke-virtual {v0, v2, v1}, LKg/d;->a(Ljava/lang/Class;LIg/d;)LJg/b;

    .line 25
    .line 26
    .line 27
    sget-object v1, LZg/e;->a:LZg/e;

    .line 28
    .line 29
    const-class v2, LZg/j;

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, LKg/d;->a(Ljava/lang/Class;LIg/d;)LJg/b;

    .line 32
    .line 33
    .line 34
    sget-object v1, LZg/d;->a:LZg/d;

    .line 35
    .line 36
    const-class v2, LZg/b;

    .line 37
    .line 38
    invoke-virtual {v0, v2, v1}, LKg/d;->a(Ljava/lang/Class;LIg/d;)LJg/b;

    .line 39
    .line 40
    .line 41
    sget-object v1, LZg/c;->a:LZg/c;

    .line 42
    .line 43
    const-class v2, LZg/a;

    .line 44
    .line 45
    invoke-virtual {v0, v2, v1}, LKg/d;->a(Ljava/lang/Class;LIg/d;)LJg/b;

    .line 46
    .line 47
    .line 48
    sget-object v1, LZg/f;->a:LZg/f;

    .line 49
    .line 50
    const-class v2, LZg/q;

    .line 51
    .line 52
    invoke-virtual {v0, v2, v1}, LKg/d;->a(Ljava/lang/Class;LIg/d;)LJg/b;

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    iput-boolean v1, v0, LKg/d;->d:Z

    .line 57
    .line 58
    new-instance v1, LCk/q0;

    .line 59
    .line 60
    invoke-direct {v1, v0}, LCk/q0;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sput-object v1, LZg/x;->b:LCk/q0;

    .line 64
    .line 65
    return-void
.end method

.method public static a(Lkg/f;)LZg/b;
    .locals 13

    .line 1
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 2
    .line 3
    .line 4
    const-string v0, "firebaseApp.applicationContext"

    .line 5
    .line 6
    iget-object v1, p0, Lkg/f;->a:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v3, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    new-instance v8, LZg/b;

    .line 33
    .line 34
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 35
    .line 36
    .line 37
    iget-object v4, p0, Lkg/f;->c:Lkg/g;

    .line 38
    .line 39
    iget-object v9, v4, Lkg/g;->b:Ljava/lang/String;

    .line 40
    .line 41
    const-string v4, "firebaseApp.options.applicationId"

    .line 42
    .line 43
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 47
    .line 48
    const-string v6, "MODEL"

    .line 49
    .line 50
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object v4, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 54
    .line 55
    const-string v6, "RELEASE"

    .line 56
    .line 57
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-object v10, LZg/p;->LOG_ENVIRONMENT_PROD:LZg/p;

    .line 61
    .line 62
    move v4, v2

    .line 63
    new-instance v2, LZg/a;

    .line 64
    .line 65
    const-string v6, "packageName"

    .line 66
    .line 67
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 71
    .line 72
    if-nez v0, :cond_0

    .line 73
    .line 74
    move-object v0, v5

    .line 75
    :cond_0
    sget-object v6, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 76
    .line 77
    const-string v7, "MANUFACTURER"

    .line 78
    .line 79
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    invoke-static {v1}, LZg/r;->a(Landroid/content/Context;)Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    :cond_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    if-eqz v11, :cond_2

    .line 102
    .line 103
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    move-object v12, v11

    .line 108
    check-cast v12, LZg/q;

    .line 109
    .line 110
    iget v12, v12, LZg/q;->b:I

    .line 111
    .line 112
    if-ne v12, v6, :cond_1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    const/4 v11, 0x0

    .line 116
    :goto_0
    check-cast v11, LZg/q;

    .line 117
    .line 118
    if-nez v11, :cond_6

    .line 119
    .line 120
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 121
    .line 122
    const/16 v11, 0x21

    .line 123
    .line 124
    if-lt v7, v11, :cond_3

    .line 125
    .line 126
    invoke-static {}, Lsg/f;->a()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    const-string v11, "myProcessName()"

    .line 131
    .line 132
    invoke-static {v7, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_3
    invoke-static {}, Landroid/app/Application;->getProcessName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    if-eqz v7, :cond_4

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_4
    invoke-static {}, Lse/f;->a()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    if-eqz v7, :cond_5

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_5
    const-string v7, ""

    .line 151
    .line 152
    :goto_1
    new-instance v11, LZg/q;

    .line 153
    .line 154
    invoke-direct {v11, v7, v6, v4, v4}, LZg/q;-><init>(Ljava/lang/String;IIZ)V

    .line 155
    .line 156
    .line 157
    :cond_6
    move-object v6, v11

    .line 158
    invoke-virtual {p0}, Lkg/f;->a()V

    .line 159
    .line 160
    .line 161
    invoke-static {v1}, LZg/r;->a(Landroid/content/Context;)Ljava/util/ArrayList;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    move-object v4, v0

    .line 166
    invoke-direct/range {v2 .. v7}, LZg/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LZg/q;Ljava/util/ArrayList;)V

    .line 167
    .line 168
    .line 169
    invoke-direct {v8, v9, v10, v2}, LZg/b;-><init>(Ljava/lang/String;LZg/p;LZg/a;)V

    .line 170
    .line 171
    .line 172
    return-object v8
.end method
