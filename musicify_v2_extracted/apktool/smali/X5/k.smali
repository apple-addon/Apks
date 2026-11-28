.class public final LX5/k;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "coil.RealImageLoader"
    f = "RealImageLoader.kt"
    l = {
        0xa2,
        0xae,
        0xb2
    }
    m = "executeMain"
.end annotation


# instance fields
.field public a:LX5/n;

.field public b:Li6/m;

.field public c:Li6/g;

.field public d:LX5/c;

.field public e:Landroid/graphics/Bitmap;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LX5/n;

.field public h:I


# direct methods
.method public constructor <init>(LX5/n;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX5/k;->g:LX5/n;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, LX5/k;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LX5/k;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LX5/k;->h:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iget-object v0, p0, LX5/k;->g:LX5/n;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1, p1, p0}, LX5/n;->c(LX5/n;Li6/g;ILgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
