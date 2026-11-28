.class public final LJ1/d;
.super Landroid/text/style/CharacterStyle;
.source "MusicApp"

# interfaces
.implements Landroid/text/style/UpdateAppearance;


# instance fields
.field public final a:LV0/d0;

.field public final b:F

.field public final c:Lz0/C0;

.field public final d:Lz0/M;


# direct methods
.method public constructor <init>(LV0/d0;F)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ1/d;->a:LV0/d0;

    .line 5
    .line 6
    iput p2, p0, LJ1/d;->b:F

    .line 7
    .line 8
    new-instance p1, LU0/f;

    .line 9
    .line 10
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0, v1}, LU0/f;-><init>(J)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LJ1/d;->c:Lz0/C0;

    .line 23
    .line 24
    new-instance p1, LAa/e;

    .line 25
    .line 26
    const/4 p2, 0x2

    .line 27
    invoke-direct {p1, p0, p2}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LJ1/d;->d:Lz0/M;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    .line 1
    iget v0, p0, LJ1/d;->b:F

    .line 2
    .line 3
    invoke-static {p1, v0}, LFi/i;->k(Landroid/text/TextPaint;F)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ1/d;->d:Lz0/M;

    .line 7
    .line 8
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Landroid/graphics/Shader;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 15
    .line 16
    .line 17
    return-void
.end method
