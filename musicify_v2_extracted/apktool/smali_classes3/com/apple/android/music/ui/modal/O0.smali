.class public Lcom/apple/android/music/ui/modal/O0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/Z;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lcom/apple/android/music/ui/modal/y0;

.field public final c:LO0/i;

.field public final d:Lcom/apple/android/music/ui/modal/b1;

.field public final e:Z


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;I)V
    .locals 2

    and-int/lit8 v0, p5, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p2, v1

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    .line 7
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move-object p4, v1

    :cond_2
    const/4 p5, 0x1

    .line 8
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/Z;",
            ">;",
            "Lcom/apple/android/music/ui/modal/y0;",
            "LO0/i;",
            "Lcom/apple/android/music/ui/modal/b1;",
            "Z)V"
        }
    .end annotation

    const-string v0, "modifier"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/O0;->a:Ljava/util/List;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/O0;->b:Lcom/apple/android/music/ui/modal/y0;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/O0;->c:LO0/i;

    .line 5
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/O0;->d:Lcom/apple/android/music/ui/modal/b1;

    .line 6
    iput-boolean p5, p0, Lcom/apple/android/music/ui/modal/O0;->e:Z

    return-void
.end method
