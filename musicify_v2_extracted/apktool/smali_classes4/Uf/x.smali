.class public final LUf/x;
.super LUf/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/F<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final g:LUf/x;

.field private static final serialVersionUID:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LUf/x;

    .line 2
    .line 3
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LUf/I;-><init>(LUf/m0;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LUf/x;->g:LUf/x;

    .line 10
    .line 11
    return-void
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, LUf/x;->g:LUf/x;

    .line 2
    .line 3
    return-object p0
.end method
