.class public final Ly0/Q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final A:Ly0/m;

.field public static final B:Ly0/m;

.field public static final a:Ly0/m;

.field public static final b:F

.field public static final c:Ly0/m;

.field public static final d:F

.field public static final e:Ly0/m;

.field public static final f:F

.field public static final g:Ly0/m;

.field public static final h:F

.field public static final i:Ly0/m;

.field public static final j:F

.field public static final k:Ly0/m;

.field public static final l:Ly0/m;

.field public static final m:Ly0/J;

.field public static final n:F

.field public static final o:Ly0/m;

.field public static final p:F

.field public static final q:Ly0/m;

.field public static final r:Ly0/m;

.field public static final s:F

.field public static final t:F

.field public static final u:F

.field public static final v:Ly0/J;

.field public static final w:F

.field public static final x:Ly0/m;

.field public static final y:Ly0/m;

.field public static final z:F


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    sget-object v0, Ly0/m;->Surface:Ly0/m;

    .line 2
    .line 3
    sput-object v0, Ly0/Q;->a:Ly0/m;

    .line 4
    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    sput v0, Ly0/Q;->b:F

    .line 8
    .line 9
    sget-object v0, Ly0/m;->OnSurface:Ly0/m;

    .line 10
    .line 11
    sput-object v0, Ly0/Q;->c:Ly0/m;

    .line 12
    .line 13
    const v1, 0x3ec28f5c    # 0.38f

    .line 14
    .line 15
    .line 16
    sput v1, Ly0/Q;->d:F

    .line 17
    .line 18
    sput-object v0, Ly0/Q;->e:Ly0/m;

    .line 19
    .line 20
    const v2, 0x3df5c28f    # 0.12f

    .line 21
    .line 22
    .line 23
    sput v2, Ly0/Q;->f:F

    .line 24
    .line 25
    sput-object v0, Ly0/Q;->g:Ly0/m;

    .line 26
    .line 27
    sput v1, Ly0/Q;->h:F

    .line 28
    .line 29
    sget-object v2, Ly0/m;->SurfaceContainerHighest:Ly0/m;

    .line 30
    .line 31
    sput-object v2, Ly0/Q;->i:Ly0/m;

    .line 32
    .line 33
    sput v1, Ly0/Q;->j:F

    .line 34
    .line 35
    sput-object v2, Ly0/Q;->k:Ly0/m;

    .line 36
    .line 37
    sput-object v0, Ly0/Q;->l:Ly0/m;

    .line 38
    .line 39
    sget-object v0, Ly0/J;->CornerFull:Ly0/J;

    .line 40
    .line 41
    sput-object v0, Ly0/Q;->m:Ly0/J;

    .line 42
    .line 43
    const-wide/high16 v3, 0x403c000000000000L    # 28.0

    .line 44
    .line 45
    double-to-float v1, v3

    .line 46
    sput v1, Ly0/Q;->n:F

    .line 47
    .line 48
    sget-object v1, Ly0/m;->OnPrimaryContainer:Ly0/m;

    .line 49
    .line 50
    sget-object v3, Ly0/m;->Primary:Ly0/m;

    .line 51
    .line 52
    sget-object v4, Ly0/m;->OnPrimary:Ly0/m;

    .line 53
    .line 54
    sput-object v4, Ly0/Q;->o:Ly0/m;

    .line 55
    .line 56
    const-wide/high16 v4, 0x4038000000000000L    # 24.0

    .line 57
    .line 58
    double-to-float v4, v4

    .line 59
    sput v4, Ly0/Q;->p:F

    .line 60
    .line 61
    sput-object v1, Ly0/Q;->q:Ly0/m;

    .line 62
    .line 63
    const-wide/high16 v4, 0x4030000000000000L    # 16.0

    .line 64
    .line 65
    double-to-float v1, v4

    .line 66
    sput-object v3, Ly0/Q;->r:Ly0/m;

    .line 67
    .line 68
    const-wide/high16 v3, 0x4044000000000000L    # 40.0

    .line 69
    .line 70
    double-to-float v3, v3

    .line 71
    sput v3, Ly0/Q;->s:F

    .line 72
    .line 73
    const-wide/high16 v3, 0x4040000000000000L    # 32.0

    .line 74
    .line 75
    double-to-float v3, v3

    .line 76
    sput v3, Ly0/Q;->t:F

    .line 77
    .line 78
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 79
    .line 80
    double-to-float v3, v3

    .line 81
    sput v3, Ly0/Q;->u:F

    .line 82
    .line 83
    sput-object v0, Ly0/Q;->v:Ly0/J;

    .line 84
    .line 85
    const-wide/high16 v3, 0x404a000000000000L    # 52.0

    .line 86
    .line 87
    double-to-float v0, v3

    .line 88
    sput v0, Ly0/Q;->w:F

    .line 89
    .line 90
    sget-object v0, Ly0/m;->Outline:Ly0/m;

    .line 91
    .line 92
    sput-object v0, Ly0/Q;->x:Ly0/m;

    .line 93
    .line 94
    sput-object v0, Ly0/Q;->y:Ly0/m;

    .line 95
    .line 96
    sput v1, Ly0/Q;->z:F

    .line 97
    .line 98
    sput-object v2, Ly0/Q;->A:Ly0/m;

    .line 99
    .line 100
    sput-object v2, Ly0/Q;->B:Ly0/m;

    .line 101
    .line 102
    return-void
.end method
