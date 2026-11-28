.class public final synthetic Lcom/apple/android/music/player/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ2/b$j;


# instance fields
.field public final synthetic a:[Landroid/view/View;

.field public final synthetic b:LQ2/c;


# direct methods
.method public synthetic constructor <init>([Landroid/view/View;LQ2/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/q;->a:[Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/q;->b:LQ2/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LQ2/b;FF)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/q;->a:[Landroid/view/View;

    .line 2
    .line 3
    array-length p2, p1

    .line 4
    const/4 p3, 0x0

    .line 5
    :goto_0
    if-ge p3, p2, :cond_1

    .line 6
    .line 7
    aget-object v0, p1, p3

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/q;->b:LQ2/c;

    .line 12
    .line 13
    iget v1, v1, LQ2/c;->a:F

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 16
    .line 17
    .line 18
    :cond_0
    add-int/lit8 p3, p3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method
