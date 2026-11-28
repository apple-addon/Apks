.class public final Lm7/f$b$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm7/f$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Z)Lm7/f$b;
    .locals 5

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object v0, Lbc/i;->a:Lbc/a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lbc/t;->a:Lbc/a;

    .line 7
    .line 8
    :goto_0
    const v1, 0x3ca3d70a    # 0.02f

    .line 9
    .line 10
    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    new-instance p0, Lm7/f$b;

    .line 14
    .line 15
    iget-wide v2, v0, Lbc/a;->a:J

    .line 16
    .line 17
    const v4, 0x3d75c28f    # 0.06f

    .line 18
    .line 19
    .line 20
    invoke-static {v2, v3, v4}, LV0/y;->b(JF)J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    invoke-static {v2, v3}, LF3/m;->L(J)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iget-wide v3, v0, Lbc/a;->a:J

    .line 29
    .line 30
    invoke-static {v3, v4, v1}, LV0/y;->b(JF)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->DARKEN:Landroid/graphics/PorterDuff$Mode;

    .line 39
    .line 40
    invoke-direct {p0, v2, v0, v1}, Lm7/f$b;-><init>(IILandroid/graphics/PorterDuff$Mode;)V

    .line 41
    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_1
    new-instance p0, Lm7/f$b;

    .line 45
    .line 46
    iget-wide v2, v0, Lbc/a;->l:J

    .line 47
    .line 48
    const v4, 0x3d23d70a    # 0.04f

    .line 49
    .line 50
    .line 51
    invoke-static {v2, v3, v4}, LV0/y;->b(JF)J

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    invoke-static {v2, v3}, LF3/m;->L(J)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    iget-wide v3, v0, Lbc/a;->l:J

    .line 60
    .line 61
    invoke-static {v3, v4, v1}, LV0/y;->b(JF)J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->LIGHTEN:Landroid/graphics/PorterDuff$Mode;

    .line 70
    .line 71
    invoke-direct {p0, v2, v0, v1}, Lm7/f$b;-><init>(IILandroid/graphics/PorterDuff$Mode;)V

    .line 72
    .line 73
    .line 74
    return-object p0
.end method
