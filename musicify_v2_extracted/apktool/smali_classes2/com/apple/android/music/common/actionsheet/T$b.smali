.class public final Lcom/apple/android/music/common/actionsheet/T$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/actionsheet/T$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/T;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/T;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/T$b;->a:Lcom/apple/android/music/common/actionsheet/T;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/internals/Citation;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/T$b;->a:Lcom/apple/android/music/common/actionsheet/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isRemoving()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isDetached()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-eqz v0, :cond_3

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getUrl()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    :cond_1
    new-instance v1, Lu/a$d;

    .line 40
    .line 41
    invoke-direct {v1}, Lu/a$d;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Lu/a$d;->a()Lu/a;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getUrl()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 p1, 0x0

    .line 56
    :goto_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v1, v0, p1}, Lu/a;->a(Landroid/content/Context;Landroid/net/Uri;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
