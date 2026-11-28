.class public final Lk3/b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.glance.state.GlanceState"
    f = "GlanceStateDefinition.kt"
    l = {
        0xb0
    }
    m = "deleteStore"
    v = 0x1
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lk3/g;

.field public c:Ljava/lang/String;

.field public d:LZj/c;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lk3/f;

.field public g:I


# direct methods
.method public constructor <init>(Lk3/f;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk3/b;->f:Lk3/f;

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
    iput-object p1, p0, Lk3/b;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lk3/b;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lk3/b;->g:I

    .line 9
    .line 10
    iget-object p1, p0, Lk3/b;->f:Lk3/f;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, v0, p0}, Lk3/f;->b(Landroid/content/Context;Lk3/h;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
