.class public final Lcom/airbnb/epoxy/K;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/graphics/Rect;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:I

.field public n:Ljava/lang/Integer;

.field public o:Ljava/lang/Integer;

.field public p:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, v0}, Lcom/airbnb/epoxy/K;-><init>(Ljava/lang/Integer;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/airbnb/epoxy/K;->a:Landroid/graphics/Rect;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/airbnb/epoxy/K;->b:I

    const/16 v0, 0x8

    .line 4
    iput v0, p0, Lcom/airbnb/epoxy/K;->m:I

    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/airbnb/epoxy/K;->j:Z

    .line 7
    iput-boolean v0, p0, Lcom/airbnb/epoxy/K;->k:Z

    .line 8
    iput-boolean v0, p0, Lcom/airbnb/epoxy/K;->l:Z

    .line 9
    iput p1, p0, Lcom/airbnb/epoxy/K;->b:I

    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/airbnb/epoxy/K;->n:Ljava/lang/Integer;

    .line 11
    iput-object p1, p0, Lcom/airbnb/epoxy/K;->o:Ljava/lang/Integer;

    .line 12
    iput-object p1, p0, Lcom/airbnb/epoxy/K;->p:Ljava/lang/Integer;

    :cond_0
    return-void
.end method
