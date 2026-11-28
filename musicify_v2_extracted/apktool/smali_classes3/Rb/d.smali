.class public final LRb/d;
.super LRb/b;
.source "MusicApp"


# instance fields
.field public final e:J

.field public final f:LSb/z5;


# direct methods
.method public constructor <init>(ZJLm7/d;Lm7/d$a;JLSb/z5;)V
    .locals 1

    .line 1
    const-string v0, "raw"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "blended"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct/range {p0 .. p5}, LRb/b;-><init>(ZJLm7/d;Lm7/d$a;)V

    .line 12
    .line 13
    .line 14
    iput-wide p6, p0, LRb/d;->e:J

    .line 15
    .line 16
    iput-object p8, p0, LRb/d;->f:LSb/z5;

    .line 17
    .line 18
    return-void
.end method
