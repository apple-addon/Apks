.class public final LJh/c;
.super Lzh/g;
.source "MusicApp"

# interfaces
.implements LTh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzh/g<",
        "Ljava/lang/Object;",
        ">;",
        "LTh/e<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LJh/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJh/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lzh/g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJh/c;->a:LJh/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lzh/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lzh/h;->a(LAh/b;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lzh/h;->b()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final get()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method
