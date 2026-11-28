.class public final Lw0/T2$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw0/T2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw0/T2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lw0/T2$a;

.field public static final b:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lw0/T2$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/T2$a;->a:Lw0/T2$a;

    .line 7
    .line 8
    const v0, 0x3f666666    # 0.9f

    .line 9
    .line 10
    .line 11
    const/high16 v1, 0x442f0000    # 700.0f

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x4

    .line 15
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sput-object v1, Lw0/T2$a;->b:LI/l0;

    .line 20
    .line 21
    const/high16 v1, 0x44af0000    # 1400.0f

    .line 22
    .line 23
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sput-object v1, Lw0/T2$a;->c:LI/l0;

    .line 28
    .line 29
    const/high16 v1, 0x43960000    # 300.0f

    .line 30
    .line 31
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lw0/T2$a;->d:LI/l0;

    .line 36
    .line 37
    const/high16 v0, 0x3f800000    # 1.0f

    .line 38
    .line 39
    const/high16 v1, 0x44c80000    # 1600.0f

    .line 40
    .line 41
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sput-object v1, Lw0/T2$a;->e:LI/l0;

    .line 46
    .line 47
    const v1, 0x456d8000    # 3800.0f

    .line 48
    .line 49
    .line 50
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sput-object v1, Lw0/T2$a;->f:LI/l0;

    .line 55
    .line 56
    const/high16 v1, 0x44480000    # 800.0f

    .line 57
    .line 58
    invoke-static {v0, v1, v2, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lw0/T2$a;->g:LI/l0;

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final a()LI/l0;
    .locals 1

    .line 1
    sget-object p0, Lw0/T2$a;->c:LI/l0;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final b()LI/l0;
    .locals 1

    .line 1
    sget-object p0, Lw0/T2$a;->e:LI/l0;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final c()LI/l0;
    .locals 1

    .line 1
    sget-object p0, Lw0/T2$a;->d:LI/l0;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final d()LI/l0;
    .locals 1

    .line 1
    sget-object p0, Lw0/T2$a;->g:LI/l0;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final e()LI/l0;
    .locals 1

    .line 1
    sget-object p0, Lw0/T2$a;->f:LI/l0;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final f()LI/l0;
    .locals 1

    .line 1
    sget-object p0, Lw0/T2$a;->b:LI/l0;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
