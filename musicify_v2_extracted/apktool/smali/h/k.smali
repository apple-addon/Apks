.class public final Lh/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Li/c$f;

.field public b:Li/c$b;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Li/c$c;->a:Li/c$c;

    .line 5
    .line 6
    iput-object v0, p0, Lh/k;->a:Li/c$f;

    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-lt v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/16 v0, 0x1e

    .line 17
    .line 18
    invoke-static {v0}, Landroid/os/ext/SdkExtensions;->getExtensionVersion(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x2

    .line 23
    if-lt v0, v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-eqz v2, :cond_2

    .line 28
    .line 29
    invoke-static {}, Li/b;->a()I

    .line 30
    .line 31
    .line 32
    :cond_2
    sget-object v0, Li/c$b$a;->a:Li/c$b$a;

    .line 33
    .line 34
    iput-object v0, p0, Lh/k;->b:Li/c$b;

    .line 35
    .line 36
    return-void
.end method
