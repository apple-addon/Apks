.class public final Lxh/g;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableKt"
    f = "AnchoredDraggable.kt"
    l = {
        0x2cb
    }
    m = "restartable"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lxh/g;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lxh/g;->b:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lxh/g;->b:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1, p1, p0}, Lcom/google/android/gms/internal/measurement/h0;->b(Loi/a;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
