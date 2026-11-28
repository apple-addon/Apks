.class public abstract Lׅ/wd;
.super Lׅ/rd;
.source "_"


# static fields
.field public static final F0:[Ljava/lang/String;


# instance fields
.field public D0:I

.field public final E0:Lׅ/j;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "playlists.playlist_path"

    .line 2
    .line 3
    const-string v1, "0"

    .line 4
    .line 5
    const-string v2, "playlists._id"

    .line 6
    .line 7
    const-string v3, "playlists.playlist"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/wd;->F0:[Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/be;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 2
    .line 3
    .line 4
    iput p5, p0, Lׅ/wd;->D0:I

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    iput-boolean p2, p0, Lׅ/be;->x0:Z

    .line 8
    .line 9
    const/4 p3, 0x1

    .line 10
    iput p3, p0, Lcom/maxmpz/widget/base/В;->I:I

    .line 11
    .line 12
    iput-boolean p2, p0, Lׅ/be;->y0:Z

    .line 13
    .line 14
    iput-boolean p2, p0, Lׅ/be;->z0:Z

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string p2, "__AAProvider"

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.bitmaps.AAProvider"

    .line 27
    .line 28
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    check-cast p1, Lׅ/i;

    .line 32
    .line 33
    new-instance p2, Lׅ/j;

    .line 34
    .line 35
    invoke-direct {p2, p1}, Lׅ/j;-><init>(Lׅ/i;)V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lׅ/wd;->E0:Lׅ/j;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;
    .locals 6

    .line 1
    new-instance v0, Lׅ/vd;

    .line 2
    .line 3
    iget-object v5, p0, Lׅ/wd;->E0:Lׅ/j;

    .line 4
    .line 5
    move-object v1, p0

    .line 6
    move-object v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lׅ/vd;-><init>(Lׅ/wd;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;Lׅ/j;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final V1(Lׅ/ae1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/gh1;

    .line 2
    .line 3
    return p1
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/wd;->E0:Lׅ/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/j;->В()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/rd;->N1()V

    .line 7
    .line 8
    .line 9
    invoke-super {p0}, Lׅ/be;->onDetachedFromWindow()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
