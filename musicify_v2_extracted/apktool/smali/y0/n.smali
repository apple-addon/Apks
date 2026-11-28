.class public final Ly0/n;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final A:Ly0/m;

.field public static final a:Ly0/m;

.field public static final b:F

.field public static final c:F

.field public static final d:Ly0/J;

.field public static final e:F

.field public static final f:Ly0/V;

.field public static final g:Ly0/m;

.field public static final h:Ly0/m;

.field public static final i:F

.field public static final j:Ly0/m;

.field public static final k:F

.field public static final l:Ly0/m;

.field public static final m:Ly0/m;

.field public static final n:Ly0/m;

.field public static final o:Ly0/m;

.field public static final p:Ly0/V;

.field public static final q:Ly0/m;

.field public static final r:Ly0/m;

.field public static final s:F

.field public static final t:Ly0/V;

.field public static final u:Ly0/m;

.field public static final v:Ly0/V;

.field public static final w:Ly0/m;

.field public static final x:Ly0/V;

.field public static final y:Ly0/m;

.field public static final z:Ly0/m;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    sget-object v0, Ly0/m;->SurfaceContainerHigh:Ly0/m;

    .line 2
    .line 3
    sput-object v0, Ly0/n;->a:Ly0/m;

    .line 4
    .line 5
    sget v0, Ly0/q;->a:F

    .line 6
    .line 7
    sget-object v0, Ly0/J;->CornerExtraExtraLarge:Ly0/J;

    .line 8
    .line 9
    const-wide v0, 0x4076800000000000L    # 360.0

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    double-to-float v0, v0

    .line 15
    sput v0, Ly0/n;->b:F

    .line 16
    .line 17
    const-wide/high16 v0, 0x4044000000000000L    # 40.0

    .line 18
    .line 19
    double-to-float v0, v0

    .line 20
    sput v0, Ly0/n;->c:F

    .line 21
    .line 22
    sget-object v1, Ly0/J;->CornerFull:Ly0/J;

    .line 23
    .line 24
    sput-object v1, Ly0/n;->d:Ly0/J;

    .line 25
    .line 26
    sput v0, Ly0/n;->e:F

    .line 27
    .line 28
    sget-object v1, Ly0/V;->BodyLarge:Ly0/V;

    .line 29
    .line 30
    sput-object v1, Ly0/n;->f:Ly0/V;

    .line 31
    .line 32
    sget-object v2, Ly0/m;->Primary:Ly0/m;

    .line 33
    .line 34
    sput-object v2, Ly0/n;->g:Ly0/m;

    .line 35
    .line 36
    sget-object v3, Ly0/m;->OnPrimary:Ly0/m;

    .line 37
    .line 38
    sput-object v3, Ly0/n;->h:Ly0/m;

    .line 39
    .line 40
    sput v0, Ly0/n;->i:F

    .line 41
    .line 42
    sput-object v2, Ly0/n;->j:Ly0/m;

    .line 43
    .line 44
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 45
    .line 46
    double-to-float v0, v4

    .line 47
    sput v0, Ly0/n;->k:F

    .line 48
    .line 49
    sput-object v2, Ly0/n;->l:Ly0/m;

    .line 50
    .line 51
    sget-object v0, Ly0/m;->OnSurface:Ly0/m;

    .line 52
    .line 53
    sput-object v0, Ly0/n;->m:Ly0/m;

    .line 54
    .line 55
    sget-object v4, Ly0/m;->OnSurfaceVariant:Ly0/m;

    .line 56
    .line 57
    sput-object v4, Ly0/n;->n:Ly0/m;

    .line 58
    .line 59
    sput-object v4, Ly0/n;->o:Ly0/m;

    .line 60
    .line 61
    sget-object v5, Ly0/V;->LabelLarge:Ly0/V;

    .line 62
    .line 63
    sput-object v5, Ly0/n;->p:Ly0/V;

    .line 64
    .line 65
    sget-object v5, Ly0/m;->SecondaryContainer:Ly0/m;

    .line 66
    .line 67
    sput-object v5, Ly0/n;->q:Ly0/m;

    .line 68
    .line 69
    sget-object v5, Ly0/m;->OnSecondaryContainer:Ly0/m;

    .line 70
    .line 71
    sput-object v5, Ly0/n;->r:Ly0/m;

    .line 72
    .line 73
    const-wide/high16 v5, 0x4060000000000000L    # 128.0

    .line 74
    .line 75
    double-to-float v5, v5

    .line 76
    sput v5, Ly0/n;->s:F

    .line 77
    .line 78
    sget-object v5, Ly0/V;->TitleLarge:Ly0/V;

    .line 79
    .line 80
    sput-object v5, Ly0/n;->t:Ly0/V;

    .line 81
    .line 82
    sput-object v4, Ly0/n;->u:Ly0/m;

    .line 83
    .line 84
    sget-object v5, Ly0/V;->TitleSmall:Ly0/V;

    .line 85
    .line 86
    sput-object v5, Ly0/n;->v:Ly0/V;

    .line 87
    .line 88
    sput-object v0, Ly0/n;->w:Ly0/m;

    .line 89
    .line 90
    sput-object v1, Ly0/n;->x:Ly0/V;

    .line 91
    .line 92
    sput-object v2, Ly0/n;->y:Ly0/m;

    .line 93
    .line 94
    sput-object v3, Ly0/n;->z:Ly0/m;

    .line 95
    .line 96
    sput-object v4, Ly0/n;->A:Ly0/m;

    .line 97
    .line 98
    return-void
.end method
