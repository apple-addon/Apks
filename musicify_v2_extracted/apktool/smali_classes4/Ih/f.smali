.class public final LIh/f;
.super Lzh/c;
.source "MusicApp"

# interfaces
.implements LTh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzh/c<",
        "Ljava/lang/Object;",
        ">;",
        "LTh/e<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:LIh/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LIh/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lzh/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LIh/f;->b:LIh/f;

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

.method public final h(Lzh/f;)V
    .locals 0

    .line 1
    sget-object p0, LQh/d;->INSTANCE:LQh/d;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lzk/b;->b()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
