.class public final LIa/c;
.super LIa/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LIa/b$b<",
        "Lcom/airbnb/epoxy/w<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:Landroid/graphics/drawable/ColorDrawable;

.field public final b:I

.field public c:Z

.field public final synthetic d:LHa/a;


# direct methods
.method public constructor <init>(LHa/a;)V
    .locals 1

    .line 1
    iput-object p1, p0, LIa/c;->d:LHa/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/graphics/drawable/ColorDrawable;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LIa/c;->a:Landroid/graphics/drawable/ColorDrawable;

    .line 12
    .line 13
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const v0, 0x7f0700e6

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    float-to-int p1, p1

    .line 31
    iput p1, p0, LIa/c;->b:I

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    iput-boolean p1, p0, LIa/c;->c:Z

    .line 35
    .line 36
    return-void
.end method
