.class public final LGf/i$a;
.super LBf/g$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LGf/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final s:Landroid/graphics/RectF;


# direct methods
.method public constructor <init>(LBf/j;Landroid/graphics/RectF;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LBf/g$b;-><init>(LBf/j;)V

    .line 2
    iput-object p2, p0, LGf/i$a;->s:Landroid/graphics/RectF;

    return-void
.end method

.method public constructor <init>(LGf/i$a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LBf/g$b;-><init>(LBf/g$b;)V

    .line 4
    iget-object p1, p1, LGf/i$a;->s:Landroid/graphics/RectF;

    iput-object p1, p0, LGf/i$a;->s:Landroid/graphics/RectF;

    return-void
.end method


# virtual methods
.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    new-instance v0, LGf/i$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LBf/g;-><init>(LBf/g$b;)V

    .line 4
    .line 5
    .line 6
    iput-object p0, v0, LGf/i;->a0:LGf/i$a;

    .line 7
    .line 8
    invoke-virtual {v0}, LBf/g;->invalidateSelf()V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
