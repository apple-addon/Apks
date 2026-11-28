.class public final Lcom/apple/android/music/player/Y0;
.super Landroidx/databinding/a;
.source "MusicApp"


# instance fields
.field public H:I

.field public L:I

.field public M:Z

.field public Q:Z

.field public T:I

.field public U:I

.field public V:Ljava/lang/String;

.field public W:I

.field public X:I

.field public Y:Z

.field public Z:Z

.field public a:Z

.field public b:I

.field public c:I

.field public d:I

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public final j:Ljava/lang/StringBuilder;

.field public final k:Ljava/lang/StringBuilder;

.field public l:Z

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroidx/databinding/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    iput v1, p0, Lcom/apple/android/music/player/Y0;->d:I

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const/16 v2, 0x8

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/apple/android/music/player/Y0;->j:Ljava/lang/StringBuilder;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/player/Y0;->k:Ljava/lang/StringBuilder;

    .line 25
    .line 26
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->l:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->x:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->y:Z

    .line 31
    .line 32
    iput v0, p0, Lcom/apple/android/music/player/Y0;->H:I

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    iput v1, p0, Lcom/apple/android/music/player/Y0;->L:I

    .line 36
    .line 37
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->M:Z

    .line 38
    .line 39
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->Q:Z

    .line 40
    .line 41
    iput-boolean v0, p0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final k(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 2
    .line 3
    const/16 p1, 0x113

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
