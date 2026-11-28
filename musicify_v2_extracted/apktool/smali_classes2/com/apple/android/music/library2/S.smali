.class public final Lcom/apple/android/music/library2/S;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/J;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/J;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library2/S;->a:Lcom/apple/android/music/library2/J;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/S;->a:Lcom/apple/android/music/library2/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->g0()V

    .line 7
    .line 8
    .line 9
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->canLoadContent()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    xor-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->K(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
