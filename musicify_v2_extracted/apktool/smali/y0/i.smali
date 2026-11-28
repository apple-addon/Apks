.class public final Ly0/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ly0/m;

.field public static final b:Ly0/m;

.field public static final c:Ly0/m;

.field public static final d:F

.field public static final e:Ly0/m;

.field public static final f:Ly0/m;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, La0/h;->a:La0/g;

    .line 2
    .line 3
    sget-object v0, Ly0/m;->Primary:Ly0/m;

    .line 4
    .line 5
    sput-object v0, Ly0/i;->a:Ly0/m;

    .line 6
    .line 7
    sget-object v0, Ly0/m;->OnSurface:Ly0/m;

    .line 8
    .line 9
    sput-object v0, Ly0/i;->b:Ly0/m;

    .line 10
    .line 11
    sget-object v1, Ly0/m;->OnPrimary:Ly0/m;

    .line 12
    .line 13
    sput-object v1, Ly0/i;->c:Ly0/m;

    .line 14
    .line 15
    sget-object v1, Ly0/J;->CornerExtraExtraLarge:Ly0/J;

    .line 16
    .line 17
    const-wide/high16 v1, 0x4044000000000000L    # 40.0

    .line 18
    .line 19
    double-to-float v1, v1

    .line 20
    sput v1, Ly0/i;->d:F

    .line 21
    .line 22
    sput-object v0, Ly0/i;->e:Ly0/m;

    .line 23
    .line 24
    sget-object v0, Ly0/m;->OnSurfaceVariant:Ly0/m;

    .line 25
    .line 26
    sput-object v0, Ly0/i;->f:Ly0/m;

    .line 27
    .line 28
    return-void
.end method
