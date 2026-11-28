.class public final synthetic Lb9/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lz0/t0;I)V
    .locals 0

    .line 1
    iput p3, p0, Lb9/e0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/e0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb9/e0;->c:Lz0/t0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lb9/e0;->c:Lz0/t0;

    .line 2
    .line 3
    iget-object v1, p0, Lb9/e0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb9/e0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, LU/L;

    .line 11
    .line 12
    invoke-virtual {v1}, LU/L;->h()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/high16 v2, 0x3f800000    # 1.0f

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, LU/L;->i()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    int-to-float p0, p0

    .line 25
    check-cast v0, Lz0/r0;

    .line 26
    .line 27
    invoke-interface {v0}, Lz0/r0;->p()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-float v0, v0

    .line 32
    div-float/2addr p0, v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move p0, v2

    .line 35
    :goto_0
    new-instance v0, Lkotlin/Pair;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-static {p0, v3, v2}, Lui/j;->g(FFF)F

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v1}, LU/L;->i()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    int-to-float v1, v1

    .line 51
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :pswitch_0
    sget p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 60
    .line 61
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/lang/String;

    .line 66
    .line 67
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 68
    .line 69
    invoke-virtual {v1, p0}, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->A1(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
