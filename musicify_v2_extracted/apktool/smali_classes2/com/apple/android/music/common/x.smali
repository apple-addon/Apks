.class public Lcom/apple/android/music/common/x;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:I

.field public b:Lcom/apple/android/music/L1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7f0d0214

    .line 2
    iput v0, p0, Lcom/apple/android/music/common/x;->a:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/apple/android/music/common/x;->a:I

    return-void
.end method


# virtual methods
.method public a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/x;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public b(I)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/common/x;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public c(Lcom/apple/android/music/common/w0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 2
    .line 3
    return-void
.end method

.method public d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/L1;->f(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method
