.class public final LAa/U;
.super Lja/B;
.source "SourceFile"

# interfaces
.implements Lua/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lja/B<",
        "Ljava/lang/Object;",
        ">;",
        "Lua/m<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/B<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAa/U;

    .line 2
    .line 3
    invoke-direct {v0}, LAa/U;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAa/U;->a:Lja/B;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public call()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public subscribeActual(Lja/I;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lsa/e;->g(Lja/I;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
