.class public final synthetic Lcom/apple/android/music/common/views/v0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ2/b$j;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/v0;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LQ2/b;FF)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/v0;->a:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 4
    .line 5
    iget-object p0, p0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 6
    .line 7
    invoke-static {p2}, Lqi/a;->b(F)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/MaskingView;->setMaskWidth(Ljava/lang/Integer;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p2}, Lqi/a;->b(F)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/MaskingView;->setMaskHeight(Ljava/lang/Integer;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
