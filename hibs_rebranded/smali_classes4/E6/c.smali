.class public LE6/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE6/c$c;
    }
.end annotation


# instance fields
.field public a:LP6/A;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Landroid/graphics/Bitmap;

.field public f:Lcom/umeng/socialize/media/UMImage;

.field public g:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LE6/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, LE6/c;->d:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, LE6/c;->g:Landroid/app/Activity;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(LE6/c;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, LE6/c;->e:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LE6/c;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/c;->e:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic c(LE6/c;Lcom/umeng/socialize/media/UMImage;)Lcom/umeng/socialize/media/UMImage;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/c;->f:Lcom/umeng/socialize/media/UMImage;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic d(LE6/c;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, LE6/c;->g:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LE6/c;Lcom/umeng/socialize/bean/SHARE_MEDIA;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE6/c;->l(Lcom/umeng/socialize/bean/SHARE_MEDIA;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LE6/c;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, LE6/c;->a:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LE6/c;LP6/A;)LP6/A;
    .locals 0

    .line 1
    iput-object p1, p0, LE6/c;->a:LP6/A;

    .line 2
    .line 3
    return-object p1
.end method

.method public static h(Landroid/content/Context;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static j(Landroid/content/Context;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final synthetic i(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LE6/c;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k()V
    .locals 0

    .line 1
    return-void
.end method

.method public final l(Lcom/umeng/socialize/bean/SHARE_MEDIA;)V
    .locals 0

    .line 1
    return-void
.end method

.method public m(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    iput-object p2, p0, LE6/c;->e:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, LE6/c;->g:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const v0, 0x7f130605

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    new-array v1, v1, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object p1, v1, v2

    .line 25
    .line 26
    invoke-virtual {p2, v0, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LE6/c;->c:Ljava/lang/String;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p0, LE6/c;->g:Landroid/app/Activity;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const p2, 0x7f130606

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, LE6/c;->c:Ljava/lang/String;

    .line 47
    .line 48
    :goto_0
    iget-object p1, p0, LE6/c;->g:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const p2, 0x7f13008a

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, LE6/c;->b:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p1, p0, LE6/c;->e:Landroid/graphics/Bitmap;

    .line 64
    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 72
    .line 73
    :cond_1
    iget-object p1, p0, LE6/c;->g:Landroid/app/Activity;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const p2, 0x7f080490

    .line 80
    .line 81
    .line 82
    invoke-static {p1, p2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, LE6/c;->e:Landroid/graphics/Bitmap;

    .line 87
    .line 88
    :cond_2
    new-instance p1, Ljava/lang/Thread;

    .line 89
    .line 90
    new-instance p2, LE6/c$a;

    .line 91
    .line 92
    invoke-direct {p2, p0}, LE6/c$a;-><init>(LE6/c;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 99
    .line 100
    .line 101
    return-void
.end method
