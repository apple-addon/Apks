.class public final Lcom/apple/android/music/common/actionsheet/lyrics/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/T0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/common/T0<",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/T0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/T0<",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/f;->a:Lcom/apple/android/music/common/T0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/f;->a:Lcom/apple/android/music/common/T0;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Loi/a;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
