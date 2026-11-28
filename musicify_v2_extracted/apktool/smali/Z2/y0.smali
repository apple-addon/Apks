.class public final LZ2/y0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.glance.appwidget.LayoutConfiguration$Companion"
    f = "WidgetLayout.kt"
    l = {
        0x5f
    }
    m = "load$glance_appwidget"
    v = 0x1
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LZ2/z0$a;

.field public e:I


# direct methods
.method public constructor <init>(LZ2/z0$a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/y0;->d:LZ2/z0$a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, LZ2/y0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LZ2/y0;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LZ2/y0;->e:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, LZ2/y0;->d:LZ2/z0$a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1, p1, p0}, LZ2/z0$a;->a(Landroid/content/Context;ILgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
