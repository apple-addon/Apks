.class public final Li7/e$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:Lad/h;

.field public e:Lj7/a;

.field public final f:Lbd/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lbd/i<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public g:Landroid/view/View;

.field public h:Ljava/lang/Object;

.field public final i:Z

.field public j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;IILbd/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 3
    iput p2, p0, Li7/e$c;->b:I

    .line 4
    iput p3, p0, Li7/e$c;->c:I

    .line 5
    iput-object p4, p0, Li7/e$c;->f:Lbd/i;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/view/View;Lbd/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            "Lbd/i<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 8
    iput-object p2, p0, Li7/e$c;->g:Landroid/view/View;

    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Li7/e$c;->i:Z

    .line 10
    iput-object p3, p0, Li7/e$c;->f:Lbd/i;

    return-void
.end method
