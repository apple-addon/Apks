.class public final Lk3/e;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.glance.state.GlanceState"
    f = "GlanceStateDefinition.kt"
    l = {
        0x77,
        0x77
    }
    m = "updateValue"
    v = 0x1
.end annotation


# instance fields
.field public a:Loi/p;

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lk3/f;

.field public d:I


# direct methods
.method public constructor <init>(Lk3/f;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk3/e;->c:Lk3/f;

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
    .locals 6

    .line 1
    iput-object p1, p0, Lk3/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lk3/e;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lk3/e;->d:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v0, p0, Lk3/e;->c:Lk3/f;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, Lk3/f;->d(Landroid/content/Context;Lk3/g;Ljava/lang/String;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
