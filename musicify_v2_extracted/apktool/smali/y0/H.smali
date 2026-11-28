.class public final Ly0/H;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ly0/m;->OnSurface:Ly0/m;

    .line 2
    .line 3
    const-wide/high16 v0, 0x4034000000000000L    # 20.0

    .line 4
    .line 5
    double-to-float v0, v0

    .line 6
    sput v0, Ly0/H;->a:F

    .line 7
    .line 8
    sget-object v0, Ly0/m;->Primary:Ly0/m;

    .line 9
    .line 10
    sget-object v0, Ly0/m;->OnSurfaceVariant:Ly0/m;

    .line 11
    .line 12
    return-void
.end method
