.class public final Lde/H;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/HashSet;

.field public final b:J

.field public final c:Lde/G;

.field public d:Z

.field public final synthetic e:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lde/H;->e:Lde/h;

    .line 8
    .line 9
    new-instance p1, Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lde/H;->a:Ljava/util/HashSet;

    .line 15
    .line 16
    const-wide/16 v0, 0x1f4

    .line 17
    .line 18
    iput-wide v0, p0, Lde/H;->b:J

    .line 19
    .line 20
    new-instance p1, Lde/G;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lde/G;-><init>(Lde/H;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lde/H;->c:Lde/G;

    .line 26
    .line 27
    return-void
.end method
