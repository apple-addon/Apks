.class public final synthetic Lcom/apple/android/music/ui/modal/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LO1/c;

.field public final synthetic b:F

.field public final synthetic c:Loi/a;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LO1/c;FLoi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/d0;->a:LO1/c;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/ui/modal/d0;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/d0;->c:Loi/a;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/ui/modal/d0;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-float v0, v0

    .line 3
    iget v1, p0, Lcom/apple/android/music/ui/modal/d0;->b:F

    .line 4
    .line 5
    invoke-static {v1, v0}, LO1/f;->a(FF)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/d0;->a:LO1/c;

    .line 10
    .line 11
    if-lez v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/d0;->c:Loi/a;

    .line 14
    .line 15
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-interface {v3, v0}, LO1/c;->q1(I)F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    :cond_0
    iget p0, p0, Lcom/apple/android/music/ui/modal/d0;->d:I

    .line 30
    .line 31
    invoke-interface {v3, p0}, LO1/c;->q1(I)F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    add-float/2addr p0, v1

    .line 36
    add-float/2addr p0, v0

    .line 37
    new-instance v0, LO1/f;

    .line 38
    .line 39
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
