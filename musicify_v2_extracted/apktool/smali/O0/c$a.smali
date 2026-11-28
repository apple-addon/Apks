.class public final LO0/c$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LO0/e;

.field public static final b:LO0/e;

.field public static final c:LO0/e;

.field public static final d:LO0/e;

.field public static final e:LO0/e;

.field public static final f:LO0/e;

.field public static final g:LO0/e;

.field public static final h:LO0/e;

.field public static final i:LO0/e;

.field public static final j:LO0/e$b;

.field public static final k:LO0/e$b;

.field public static final l:LO0/e$b;

.field public static final m:LO0/e$a;

.field public static final n:LO0/e$a;

.field public static final o:LO0/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LO0/e;

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, LO0/e;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LO0/c$a;->a:LO0/e;

    .line 9
    .line 10
    new-instance v0, LO0/e;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v2, v1}, LO0/e;-><init>(FF)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LO0/c$a;->b:LO0/e;

    .line 17
    .line 18
    new-instance v0, LO0/e;

    .line 19
    .line 20
    const/high16 v3, 0x3f800000    # 1.0f

    .line 21
    .line 22
    invoke-direct {v0, v3, v1}, LO0/e;-><init>(FF)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LO0/c$a;->c:LO0/e;

    .line 26
    .line 27
    new-instance v0, LO0/e;

    .line 28
    .line 29
    invoke-direct {v0, v1, v2}, LO0/e;-><init>(FF)V

    .line 30
    .line 31
    .line 32
    sput-object v0, LO0/c$a;->d:LO0/e;

    .line 33
    .line 34
    new-instance v0, LO0/e;

    .line 35
    .line 36
    invoke-direct {v0, v2, v2}, LO0/e;-><init>(FF)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LO0/c$a;->e:LO0/e;

    .line 40
    .line 41
    new-instance v0, LO0/e;

    .line 42
    .line 43
    invoke-direct {v0, v3, v2}, LO0/e;-><init>(FF)V

    .line 44
    .line 45
    .line 46
    sput-object v0, LO0/c$a;->f:LO0/e;

    .line 47
    .line 48
    new-instance v0, LO0/e;

    .line 49
    .line 50
    invoke-direct {v0, v1, v3}, LO0/e;-><init>(FF)V

    .line 51
    .line 52
    .line 53
    sput-object v0, LO0/c$a;->g:LO0/e;

    .line 54
    .line 55
    new-instance v0, LO0/e;

    .line 56
    .line 57
    invoke-direct {v0, v2, v3}, LO0/e;-><init>(FF)V

    .line 58
    .line 59
    .line 60
    sput-object v0, LO0/c$a;->h:LO0/e;

    .line 61
    .line 62
    new-instance v0, LO0/e;

    .line 63
    .line 64
    invoke-direct {v0, v3, v3}, LO0/e;-><init>(FF)V

    .line 65
    .line 66
    .line 67
    sput-object v0, LO0/c$a;->i:LO0/e;

    .line 68
    .line 69
    new-instance v0, LO0/e$b;

    .line 70
    .line 71
    invoke-direct {v0, v1}, LO0/e$b;-><init>(F)V

    .line 72
    .line 73
    .line 74
    sput-object v0, LO0/c$a;->j:LO0/e$b;

    .line 75
    .line 76
    new-instance v0, LO0/e$b;

    .line 77
    .line 78
    invoke-direct {v0, v2}, LO0/e$b;-><init>(F)V

    .line 79
    .line 80
    .line 81
    sput-object v0, LO0/c$a;->k:LO0/e$b;

    .line 82
    .line 83
    new-instance v0, LO0/e$b;

    .line 84
    .line 85
    invoke-direct {v0, v3}, LO0/e$b;-><init>(F)V

    .line 86
    .line 87
    .line 88
    sput-object v0, LO0/c$a;->l:LO0/e$b;

    .line 89
    .line 90
    new-instance v0, LO0/e$a;

    .line 91
    .line 92
    invoke-direct {v0, v1}, LO0/e$a;-><init>(F)V

    .line 93
    .line 94
    .line 95
    sput-object v0, LO0/c$a;->m:LO0/e$a;

    .line 96
    .line 97
    new-instance v0, LO0/e$a;

    .line 98
    .line 99
    invoke-direct {v0, v2}, LO0/e$a;-><init>(F)V

    .line 100
    .line 101
    .line 102
    sput-object v0, LO0/c$a;->n:LO0/e$a;

    .line 103
    .line 104
    new-instance v0, LO0/e$a;

    .line 105
    .line 106
    invoke-direct {v0, v3}, LO0/e$a;-><init>(F)V

    .line 107
    .line 108
    .line 109
    sput-object v0, LO0/c$a;->o:LO0/e$a;

    .line 110
    .line 111
    return-void
.end method
