.class public final Lcom/apple/android/music/ui/modal/V;
.super Lcom/apple/android/music/ui/modal/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/ui/modal/V$a;,
        Lcom/apple/android/music/ui/modal/V$b;
    }
.end annotation


# instance fields
.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/V$b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lcom/apple/android/music/ui/modal/V$a;

.field public final f:Z


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v5, 0x3f

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V
    .locals 2

    and-int/lit8 v0, p5, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p1, v1

    :cond_0
    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_1

    move-object p2, v1

    :cond_1
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_2

    .line 2
    sget-object p3, Lbi/x;->a:Lbi/x;

    :cond_2
    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_3

    .line 3
    sget-object p4, Lcom/apple/android/music/ui/modal/V$a;->HORIZONTAL:Lcom/apple/android/music/ui/modal/V$a;

    :cond_3
    and-int/lit8 p5, p5, 0x10

    if-eqz p5, :cond_4

    const/4 p5, 0x0

    goto :goto_0

    :cond_4
    const/4 p5, 0x1

    .line 4
    :goto_0
    new-instance v0, LSb/B1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LSb/B1;-><init>(I)V

    .line 5
    const-string v1, "layout"

    invoke-static {p4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 7
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/V;->d:Ljava/util/List;

    .line 8
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/V;->e:Lcom/apple/android/music/ui/modal/V$a;

    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/ui/modal/V;->f:Z

    return-void
.end method
