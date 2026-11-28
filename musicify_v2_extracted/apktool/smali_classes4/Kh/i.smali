.class public final LKh/i;
.super Lzh/i;
.source "MusicApp"

# interfaces
.implements LTh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzh/i<",
        "Ljava/lang/Object;",
        ">;",
        "LTh/e<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LKh/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LKh/i;

    .line 2
    .line 3
    invoke-direct {v0}, Lzh/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LKh/i;->a:LKh/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final k(Lzh/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lzh/k;->b()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
