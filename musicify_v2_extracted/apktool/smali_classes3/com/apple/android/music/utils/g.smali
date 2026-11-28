.class public final Lcom/apple/android/music/utils/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Lcom/apple/android/music/utils/StoreLoc;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/g;->a:Lcom/apple/android/music/utils/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getContext()Lei/e;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Lcom/apple/android/music/utils/StoreLoc;

    .line 2
    .line 3
    const-string v0, "FUSE.Android.Download.Url"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/utils/g;->a:Lcom/apple/android/music/utils/f;

    .line 17
    .line 18
    iget-object v3, v2, Lcom/apple/android/music/utils/f;->a:Landroid/content/Context;

    .line 19
    .line 20
    const v4, 0x7f140b89

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-direct {v1, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 35
    .line 36
    const v3, 0x7f140b88

    .line 37
    .line 38
    .line 39
    iget-object v4, v2, Lcom/apple/android/music/utils/f;->a:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v5, Lcom/apple/android/music/utils/g$a;

    .line 46
    .line 47
    invoke-direct {v5, p0, p1}, Lcom/apple/android/music/utils/g$a;-><init>(Lcom/apple/android/music/utils/g;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v1, v3, v5}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const p1, 0x7f140b8b

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 69
    .line 70
    const p1, 0x7f140b8a

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-static {p0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    iget-object p1, v2, Lcom/apple/android/music/utils/f;->b:Landroidx/fragment/app/H;

    .line 86
    .line 87
    const-string v0, "b"

    .line 88
    .line 89
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
