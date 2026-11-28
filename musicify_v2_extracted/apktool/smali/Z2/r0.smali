.class public final LZ2/r0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.glance.appwidget.GlanceAppWidgetReceiver"
    f = "GlanceAppWidgetReceiver.kt"
    l = {
        0xb0
    }
    m = "doDelete$glance_appwidget"
    v = 0x1
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:[I

.field public c:I

.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/glance/appwidget/a;

.field public g:I


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/a;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/r0;->f:Landroidx/glance/appwidget/a;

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
    .locals 1

    .line 1
    iput-object p1, p0, LZ2/r0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LZ2/r0;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LZ2/r0;->g:I

    .line 9
    .line 10
    iget-object p1, p0, LZ2/r0;->f:Landroidx/glance/appwidget/a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, v0, p0}, Landroidx/glance/appwidget/a;->a(LNj/G;Landroid/content/Context;[ILgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
