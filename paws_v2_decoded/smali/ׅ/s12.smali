.class public final Lׅ/s12;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/r20;


# instance fields
.field public A:Ljava/lang/Object;

.field public final synthetic B:I

.field public H:Ljava/lang/Object;

.field public K:Ljava/lang/Object;

.field public X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public y:Ljava/lang/Object;

.field public Р:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/s12;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, Lׅ/s12;->B:I

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    iput-object v0, p0, Lׅ/s12;->y:Ljava/lang/Object;

    .line 14
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lׅ/s12;->K:Ljava/lang/Object;

    const/4 v1, 0x2

    .line 15
    new-array v2, v1, [I

    iput-object v2, p0, Lׅ/s12;->H:Ljava/lang/Object;

    .line 16
    new-array v1, v1, [I

    iput-object v1, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 17
    iput-object p1, p0, Lׅ/s12;->A:Ljava/lang/Object;

    .line 18
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f04001f

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    iput-object v1, p0, Lׅ/s12;->X:Ljava/lang/Object;

    const v2, 0x7f0d0236

    .line 19
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lׅ/s12;->x:Ljava/lang/Object;

    .line 20
    const-class v1, Lׅ/s12;

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Landroid/view/WindowManager$LayoutParams;->packageName:Ljava/lang/String;

    const/16 p1, 0x3ea

    .line 22
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->type:I

    const/4 p1, -0x2

    .line 23
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 24
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    const/4 p1, -0x3

    .line 25
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->format:I

    const p1, 0x7f0e0061

    .line 26
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    const/16 p1, 0x18

    .line 27
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/s12;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lׅ/s12;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/j81;Lׅ/j81;Lׅ/j81;Lׅ/ls0;Lׅ/j81;Lׅ/j81;Lׅ/j81;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, Lׅ/s12;->B:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lׅ/s12;->A:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 7
    iput-object p3, p0, Lׅ/s12;->x:Ljava/lang/Object;

    .line 8
    iput-object p4, p0, Lׅ/s12;->y:Ljava/lang/Object;

    .line 9
    iput-object p5, p0, Lׅ/s12;->K:Ljava/lang/Object;

    .line 10
    iput-object p6, p0, Lׅ/s12;->H:Ljava/lang/Object;

    .line 11
    iput-object p7, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public B(Landroid/graphics/Bitmap;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/renderscript/RenderScript;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/s12;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Landroid/renderscript/RenderScript;->create(Landroid/content/Context;)Landroid/renderscript/RenderScript;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Landroid/renderscript/ScriptIntrinsicBlur;

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    invoke-static {v0}, Landroid/renderscript/Element;->U8_4(Landroid/renderscript/RenderScript;)Landroid/renderscript/Element;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Landroid/renderscript/ScriptIntrinsicBlur;->create(Landroid/renderscript/RenderScript;Landroid/renderscript/Element;)Landroid/renderscript/ScriptIntrinsicBlur;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 32
    .line 33
    :cond_1
    sget-object v1, Landroid/renderscript/Allocation$MipmapControl;->MIPMAP_NONE:Landroid/renderscript/Allocation$MipmapControl;

    .line 34
    .line 35
    const/16 v2, 0x83

    .line 36
    .line 37
    invoke-static {v0, p1, v1, v2}, Landroid/renderscript/Allocation;->createFromBitmap(Landroid/renderscript/RenderScript;Landroid/graphics/Bitmap;Landroid/renderscript/Allocation$MipmapControl;I)Landroid/renderscript/Allocation;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroid/renderscript/Allocation;->getType()Landroid/renderscript/Type;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-static {v0, v2}, Landroid/renderscript/Allocation;->createTyped(Landroid/renderscript/RenderScript;Landroid/renderscript/Type;)Landroid/renderscript/Allocation;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v2, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v2, Landroid/renderscript/ScriptIntrinsicBlur;

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Landroid/renderscript/ScriptIntrinsicBlur;->setInput(Landroid/renderscript/Allocation;)V

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, Landroid/renderscript/ScriptIntrinsicBlur;

    .line 59
    .line 60
    const/16 v3, 0x8

    .line 61
    .line 62
    int-to-float v3, v3

    .line 63
    invoke-virtual {v2, v3}, Landroid/renderscript/ScriptIntrinsicBlur;->setRadius(F)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Landroid/renderscript/ScriptIntrinsicBlur;

    .line 69
    .line 70
    invoke-virtual {v2, v0}, Landroid/renderscript/ScriptIntrinsicBlur;->forEach(Landroid/renderscript/Allocation;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1}, Landroid/renderscript/Allocation;->copyTo(Landroid/graphics/Bitmap;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, Landroid/renderscript/Allocation;->destroy()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/renderscript/Allocation;->destroy()V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public finalize()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/s12;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Landroid/renderscript/ScriptIntrinsicBlur;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Landroid/renderscript/RenderScript;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/renderscript/BaseObj;->destroy()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Landroid/renderscript/RenderScript;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/renderscript/RenderScript;->destroy()V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 40
    .line 41
    :cond_2
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public get()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/s12;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/j81;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Landroid/content/Context;

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/j81;

    .line 15
    .line 16
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v3, v0

    .line 21
    check-cast v3, Lׅ/kt0;

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/s12;->x:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lׅ/j81;

    .line 26
    .line 27
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    move-object v4, v0

    .line 32
    check-cast v4, Lׅ/r00;

    .line 33
    .line 34
    iget-object v0, p0, Lׅ/s12;->y:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lׅ/ls0;

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/ls0;->get()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    move-object v5, v0

    .line 43
    check-cast v5, Lׅ/ls0;

    .line 44
    .line 45
    iget-object v0, p0, Lׅ/s12;->K:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lׅ/j81;

    .line 48
    .line 49
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v6, v0

    .line 54
    check-cast v6, Ljava/util/concurrent/Executor;

    .line 55
    .line 56
    iget-object v0, p0, Lׅ/s12;->H:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lׅ/j81;

    .line 59
    .line 60
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    move-object v7, v0

    .line 65
    check-cast v7, Lׅ/xy1;

    .line 66
    .line 67
    new-instance v8, Lׅ/ta0;

    .line 68
    .line 69
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    new-instance v9, Lׅ/fb0;

    .line 73
    .line 74
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lׅ/j81;

    .line 80
    .line 81
    invoke-interface {v0}, Lׅ/j81;->get()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    move-object v10, v0

    .line 86
    check-cast v10, Lׅ/vl;

    .line 87
    .line 88
    new-instance v1, Lׅ/e52;

    .line 89
    .line 90
    invoke-direct/range {v1 .. v10}, Lׅ/e52;-><init>(Landroid/content/Context;Lׅ/kt0;Lׅ/r00;Lׅ/ls0;Ljava/util/concurrent/Executor;Lׅ/xy1;Lׅ/zl;Lׅ/zl;Lׅ/vl;)V

    .line 91
    .line 92
    .line 93
    return-object v1
.end method

.method public В()Landroid/support/v4/media/MediaDescriptionCompat;
    .locals 9

    .line 1
    new-instance v0, Landroid/support/v4/media/MediaDescriptionCompat;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/s12;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/s12;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v4, p0, Lׅ/s12;->y:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v4, Ljava/lang/String;

    .line 18
    .line 19
    iget-object v5, p0, Lׅ/s12;->K:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v5, Landroid/graphics/Bitmap;

    .line 22
    .line 23
    iget-object v6, p0, Lׅ/s12;->H:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v6, Landroid/net/Uri;

    .line 26
    .line 27
    iget-object v7, p0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v7, Landroid/os/Bundle;

    .line 30
    .line 31
    const/4 v8, 0x0

    .line 32
    invoke-direct/range {v0 .. v8}, Landroid/support/v4/media/MediaDescriptionCompat;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method
