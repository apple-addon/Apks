.class public LRb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Z

.field public final b:J

.field public final c:Lm7/d;

.field public final d:Lm7/d$a;


# direct methods
.method public constructor <init>(ZJLm7/d;Lm7/d$a;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-boolean p1, p0, LRb/b;->a:Z

    .line 15
    .line 16
    iput-wide p2, p0, LRb/b;->b:J

    .line 17
    .line 18
    iput-object p4, p0, LRb/b;->c:Lm7/d;

    .line 19
    .line 20
    iput-object p5, p0, LRb/b;->d:Lm7/d$a;

    .line 21
    .line 22
    return-void
.end method
