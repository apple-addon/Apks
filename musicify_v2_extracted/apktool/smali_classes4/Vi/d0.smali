.class public final LVi/d0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LVi/d0$a;
    }
.end annotation


# static fields
.field public static final a:LVi/f;

.field public static final b:LVi/f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LVi/f;

    .line 2
    .line 3
    sget-object v1, LNi/B;->p:Ldj/c;

    .line 4
    .line 5
    const-string v2, "ENHANCED_NULLABILITY_ANNOTATION"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, LVi/f;-><init>(Ldj/c;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, LVi/d0;->a:LVi/f;

    .line 14
    .line 15
    new-instance v0, LVi/f;

    .line 16
    .line 17
    sget-object v1, LNi/B;->q:Ldj/c;

    .line 18
    .line 19
    const-string v2, "ENHANCED_MUTABILITY_ANNOTATION"

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1}, LVi/f;-><init>(Ldj/c;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, LVi/d0;->b:LVi/f;

    .line 28
    .line 29
    return-void
.end method
