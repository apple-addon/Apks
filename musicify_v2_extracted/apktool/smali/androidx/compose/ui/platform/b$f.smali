.class public final Landroidx/compose/ui/platform/b$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw1/L;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/b;->u(Lw1/y;Landroid/graphics/Rect;LV0/f0;)LU0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:LV0/f0;


# direct methods
.method public constructor <init>(LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/b$f;->b:LV0/f0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Lw1/K;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lw1/K<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/b$f;->b:LV0/f0;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Landroidx/compose/ui/platform/b$f;->a:Z

    .line 7
    .line 8
    :cond_0
    return-void
.end method
