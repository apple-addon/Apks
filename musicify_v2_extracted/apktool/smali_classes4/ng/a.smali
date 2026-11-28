.class public final Lng/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LUf/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/L<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LUf/l0;

.field public static final c:LUf/l0;

.field public static final d:LUf/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    const-string v5, "_exp_clear"

    .line 2
    .line 3
    const-string v6, "_exp_activate"

    .line 4
    .line 5
    const-string v0, "_ac"

    .line 6
    .line 7
    const-string v1, "campaign_details"

    .line 8
    .line 9
    const-string v2, "_ug"

    .line 10
    .line 11
    const-string v3, "_iapx"

    .line 12
    .line 13
    const-string v4, "_exp_set"

    .line 14
    .line 15
    const-string v7, "_exp_timeout"

    .line 16
    .line 17
    const-string v8, "_exp_expire"

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v15

    .line 23
    const-string v13, "_aa"

    .line 24
    .line 25
    const-string v14, "_ai"

    .line 26
    .line 27
    const-string v9, "_in"

    .line 28
    .line 29
    const-string v10, "_xa"

    .line 30
    .line 31
    const-string v11, "_xu"

    .line 32
    .line 33
    const-string v12, "_aq"

    .line 34
    .line 35
    invoke-static/range {v9 .. v15}, LUf/L;->B(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)LUf/L;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lng/a;->a:LUf/L;

    .line 40
    .line 41
    const-string v1, "_e"

    .line 42
    .line 43
    const-string v2, "_f"

    .line 44
    .line 45
    const-string v3, "_iap"

    .line 46
    .line 47
    const-string v4, "_s"

    .line 48
    .line 49
    const-string v5, "_au"

    .line 50
    .line 51
    const-string v6, "_ui"

    .line 52
    .line 53
    const-string v7, "_cd"

    .line 54
    .line 55
    filled-new-array/range {v1 .. v7}, [Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x7

    .line 60
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/q;->g(I[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v1, v0}, LUf/E;->s(I[Ljava/lang/Object;)LUf/l0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lng/a;->b:LUf/l0;

    .line 68
    .line 69
    const-string v0, "auto"

    .line 70
    .line 71
    const-string v1, "app"

    .line 72
    .line 73
    const-string v2, "am"

    .line 74
    .line 75
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v1, 0x3

    .line 80
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/q;->g(I[Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v1, v0}, LUf/E;->s(I[Ljava/lang/Object;)LUf/l0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lng/a;->c:LUf/l0;

    .line 88
    .line 89
    const-string v0, "_r"

    .line 90
    .line 91
    const-string v1, "_dbg"

    .line 92
    .line 93
    invoke-static {v0, v1}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Lng/a;->d:LUf/l0;

    .line 98
    .line 99
    new-instance v0, LUf/E$a;

    .line 100
    .line 101
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 102
    .line 103
    .line 104
    sget-object v1, LRe/F1;->b:[Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v0, v1}, LUf/C$a;->d([Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    sget-object v1, LRe/F1;->c:[Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v0, v1}, LUf/C$a;->d([Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 115
    .line 116
    .line 117
    const-string v0, "^_ltv_[A-Z]{3}$"

    .line 118
    .line 119
    const-string v1, "^_cc[1-5]{1}$"

    .line 120
    .line 121
    invoke-static {v0, v1}, LUf/E;->F(Ljava/lang/Object;Ljava/lang/Object;)LUf/l0;

    .line 122
    .line 123
    .line 124
    return-void
.end method
