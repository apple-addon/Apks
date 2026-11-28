.class public final Lk3/c;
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
        0xb0,
        0x8c
    }
    m = "getDataStore"
    v = 0x1
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/String;

.field public d:LZj/c;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lk3/f;

.field public g:I


# direct methods
.method public constructor <init>(Lk3/f;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk3/c;->f:Lk3/f;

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
    iput-object p1, p0, Lk3/c;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lk3/c;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lk3/c;->g:I

    .line 9
    .line 10
    sget-object p1, Lk3/f;->a:Lk3/f;

    .line 11
    .line 12
    iget-object p1, p0, Lk3/c;->f:Lk3/f;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0, v0, v0, p0}, Lk3/f;->c(Landroid/content/Context;Lk3/g;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
