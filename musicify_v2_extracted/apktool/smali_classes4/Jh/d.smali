.class public final LJh/d;
.super Lzh/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/g<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJh/d;->a:Ljava/lang/Throwable;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lzh/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/h<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lzh/h;->a(LAh/b;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJh/d;->a:Ljava/lang/Throwable;

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lzh/h;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
