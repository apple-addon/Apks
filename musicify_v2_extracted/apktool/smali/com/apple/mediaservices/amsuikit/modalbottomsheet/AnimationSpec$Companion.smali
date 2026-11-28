.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\u0008\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;",
        "",
        "<init>",
        "()V",
        "LH/q;",
        "direction",
        "LH/b0;",
        "createSlide-1v-sKlw",
        "(LH/q;I)LH/b0;",
        "createSlide",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic $$INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;->$$INSTANCE:Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LO1/l;LO1/l;)LI/E;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;->createSlide_1v_sKlw$lambda$0(LO1/l;LO1/l;)LI/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$createSlide-1v-sKlw(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;LH/q;I)LH/b0;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;->createSlide-1v-sKlw(LH/q;I)LH/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final createSlide-1v-sKlw(LH/q;I)LH/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/q<",
            "*>;I)",
            "LH/b0;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    int-to-long v0, p0

    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    shl-long v2, v0, v2

    .line 6
    .line 7
    const-wide v4, 0xffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    and-long/2addr v0, v4

    .line 13
    or-long/2addr v0, v2

    .line 14
    new-instance v2, LO1/j;

    .line 15
    .line 16
    invoke-direct {v2, v0, v1}, LO1/j;-><init>(J)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const/high16 v1, 0x43c80000    # 400.0f

    .line 21
    .line 22
    invoke-static {v0, v1, v2, p0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LH/o;->a:LH/o;

    .line 27
    .line 28
    invoke-interface {p1, p2, v0, v1}, LH/q;->c(ILI/l0;Loi/l;)LH/N0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LH/p;->a:LH/p;

    .line 33
    .line 34
    invoke-interface {p1, p2, v0, v2}, LH/q;->a(ILI/l0;Loi/l;)LH/P0;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    sget v0, LH/c;->b:I

    .line 39
    .line 40
    new-instance v0, LH/b0;

    .line 41
    .line 42
    invoke-direct {v0, v1, p2}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 43
    .line 44
    .line 45
    new-instance p2, LQj/s;

    .line 46
    .line 47
    invoke-direct {p2, p0}, LQj/s;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {p2, p0}, LH/c;->c(LQj/s;I)LH/b1;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-interface {p1, v0, p0}, LH/q;->f(LH/b0;LH/b1;)LH/b0;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method

.method private static final createSlide_1v_sKlw$lambda$0(LO1/l;LO1/l;)LI/E;
    .locals 0

    .line 1
    invoke-static {}, LI/m;->d()LI/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
