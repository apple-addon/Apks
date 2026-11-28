.class public final LY0/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LY0/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY0/k$a;
    }
.end annotation


# static fields
.field public static final a:LY0/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY0/k;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY0/k;->a:LY0/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LY0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY0/e;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p0, LY0/k$a;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LY0/k$a;-><init>(LY0/e;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
