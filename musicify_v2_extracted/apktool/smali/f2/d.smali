.class public abstract Lf2/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/lang/String;

.field public d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/widget/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lf2/d;->a:I

    .line 6
    .line 7
    iput v0, p0, Lf2/d;->b:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lf2/d;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/util/HashMap;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Le2/d;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract b()Lf2/d;
.end method

.method public c(Lf2/d;)Lf2/d;
    .locals 1

    .line 1
    iget v0, p1, Lf2/d;->a:I

    .line 2
    .line 3
    iput v0, p0, Lf2/d;->a:I

    .line 4
    .line 5
    iget v0, p1, Lf2/d;->b:I

    .line 6
    .line 7
    iput v0, p0, Lf2/d;->b:I

    .line 8
    .line 9
    iget-object v0, p1, Lf2/d;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lf2/d;->c:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p1, p1, Lf2/d;->d:Ljava/util/HashMap;

    .line 14
    .line 15
    iput-object p1, p0, Lf2/d;->d:Ljava/util/HashMap;

    .line 16
    .line 17
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lf2/d;->b()Lf2/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public abstract d(Ljava/util/HashSet;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract e(Landroid/content/Context;Landroid/util/AttributeSet;)V
.end method

.method public f(Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method
