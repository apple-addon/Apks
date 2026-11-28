.class public final LZf/b$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZf/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field public final a:LZf/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZf/b<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final b:LZf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZf/q<",
            "+TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZf/b;LZf/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZf/b<",
            "TV;>;",
            "LZf/q<",
            "+TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZf/b$f;->a:LZf/b;

    .line 5
    .line 6
    iput-object p2, p0, LZf/b$f;->b:LZf/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LZf/b$f;->a:LZf/b;

    .line 2
    .line 3
    iget-object v0, v0, LZf/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LZf/b$f;->b:LZf/q;

    .line 9
    .line 10
    invoke-static {v0}, LZf/b;->h(LZf/q;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LZf/b;->f:LZf/b$a;

    .line 15
    .line 16
    iget-object v2, p0, LZf/b$f;->a:LZf/b;

    .line 17
    .line 18
    invoke-virtual {v1, v2, p0, v0}, LZf/b$a;->b(LZf/b;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, LZf/b$f;->a:LZf/b;

    .line 25
    .line 26
    invoke-static {p0}, LZf/b;->e(LZf/b;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method
