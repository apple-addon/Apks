.class public final Lcom/apple/android/music/common/views/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/views/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/views/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/views/b;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/gms/internal/cast/d0;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v0, Lcom/google/android/gms/internal/cast/b0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/cast/b0;-><init>(Lcom/google/android/gms/internal/cast/d0;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/d0;->g:Lce/j;

    .line 19
    .line 20
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const-class v1, Lce/e;

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Lce/j;->a(Lce/k;Ljava/lang/Class;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/b;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->W:Landroid/text/Spanned;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
