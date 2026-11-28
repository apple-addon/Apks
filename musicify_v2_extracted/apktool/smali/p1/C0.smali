.class public final Lp1/C0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroidx/compose/ui/platform/a$i;

.field public b:I

.field public c:Z

.field public final d:Landroid/view/GestureDetector;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/compose/ui/platform/a$i;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lp1/C0;->a:Landroidx/compose/ui/platform/a$i;

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    iput p2, p0, Lp1/C0;->b:I

    .line 8
    .line 9
    new-instance p2, Landroid/view/GestureDetector;

    .line 10
    .line 11
    new-instance v0, Lp1/B0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lp1/B0;-><init>(Lp1/C0;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p2, p1, v0}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lp1/C0;->d:Landroid/view/GestureDetector;

    .line 20
    .line 21
    return-void
.end method
