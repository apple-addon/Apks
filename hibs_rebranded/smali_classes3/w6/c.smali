.class public Lw6/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "background"

.field public static final b:Ljava/lang/String; = "switchDrawable"

.field public static final c:Ljava/lang/String; = "checkboxButton"

.field public static final d:Ljava/lang/String; = "checkboxLeftDrawable"

.field public static final e:Ljava/lang/String; = "src"

.field public static final f:Ljava/lang/String; = "textColor"

.field public static final g:Ljava/lang/String; = "imageColor"

.field public static final h:Ljava/lang/String; = "textColorHint"

.field public static final i:Ljava/lang/String; = "listSelector"

.field public static final j:Ljava/lang/String; = "divider"

.field public static final k:Ljava/lang/String; = "thumbDrawable"

.field public static final l:Ljava/lang/String; = "statusBarColor"

.field public static final m:Ljava/lang/String; = "indeterminateDrawable"

.field public static n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LC6/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw6/c;->n:Ljava/util/Map;

    .line 7
    .line 8
    new-instance v0, LB6/b;

    .line 9
    .line 10
    invoke-direct {v0}, LB6/b;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "background"

    .line 14
    .line 15
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 16
    .line 17
    .line 18
    new-instance v0, LB6/j;

    .line 19
    .line 20
    invoke-direct {v0}, LB6/j;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "switchDrawable"

    .line 24
    .line 25
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, LB6/c;

    .line 29
    .line 30
    invoke-direct {v0}, LB6/c;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "checkboxButton"

    .line 34
    .line 35
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LB6/d;

    .line 39
    .line 40
    invoke-direct {v0}, LB6/d;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v1, "checkboxLeftDrawable"

    .line 44
    .line 45
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LB6/f;

    .line 49
    .line 50
    invoke-direct {v0}, LB6/f;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v1, "src"

    .line 54
    .line 55
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, LB6/e;

    .line 59
    .line 60
    invoke-direct {v0}, LB6/e;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v1, "imageColor"

    .line 64
    .line 65
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 66
    .line 67
    .line 68
    new-instance v0, LB6/l;

    .line 69
    .line 70
    invoke-direct {v0}, LB6/l;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v1, "textColor"

    .line 74
    .line 75
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, LB6/k;

    .line 79
    .line 80
    invoke-direct {v0}, LB6/k;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v1, "textColorHint"

    .line 84
    .line 85
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 86
    .line 87
    .line 88
    new-instance v0, LB6/h;

    .line 89
    .line 90
    invoke-direct {v0}, LB6/h;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v1, "listSelector"

    .line 94
    .line 95
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, LB6/g;

    .line 99
    .line 100
    invoke-direct {v0}, LB6/g;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v1, "divider"

    .line 104
    .line 105
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 106
    .line 107
    .line 108
    new-instance v0, LB6/a;

    .line 109
    .line 110
    invoke-direct {v0}, LB6/a;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v1, "statusBarColor"

    .line 114
    .line 115
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, LB6/i;

    .line 119
    .line 120
    invoke-direct {v0}, LB6/i;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v1, "indeterminateDrawable"

    .line 124
    .line 125
    invoke-static {v1, v0}, Lw6/c;->e(Ljava/lang/String;LC6/a;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lw6/c;->c(Ljava/lang/String;)LC6/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    return p0
.end method

.method public static b(Lx6/a;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lw6/c;->d(Lx6/a;)LC6/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    return p0
.end method

.method public static c(Ljava/lang/String;)LC6/a;
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    sget-object v0, Lw6/c;->n:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LC6/a;

    .line 16
    .line 17
    return-object p0
.end method

.method public static d(Lx6/a;)LC6/a;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    iget-object p0, p0, Lx6/a;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p0}, Lw6/c;->c(Ljava/lang/String;)LC6/a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static e(Ljava/lang/String;LC6/a;)V
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lw6/c;->n:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    sget-object v0, Lw6/c;->n:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {v0, p0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string p1, "The attrName has been registed, please rename it"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_2
    :goto_0
    return-void
.end method
