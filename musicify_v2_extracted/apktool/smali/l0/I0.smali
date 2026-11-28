.class public final Ll0/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz2/c;


# instance fields
.field public final synthetic a:Ll0/K0;


# direct methods
.method public constructor <init>(Ll0/K0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/I0;->a:Ll0/K0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lz2/d;ILandroid/os/Bundle;)Z
    .locals 4

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object p0, p0, Ll0/I0;->a:Ll0/K0;

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    :try_start_0
    iget-object p2, p1, Lz2/d;->a:Lz2/d$a;

    .line 9
    .line 10
    iget-object p2, p2, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/inputmethod/InputContentInfo;->requestPermission()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    iget-object p2, p1, Lz2/d;->a:Lz2/d$a;

    .line 16
    .line 17
    iget-object p2, p2, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 18
    .line 19
    const-string v1, "null cannot be cast to non-null type android.os.Parcelable"

    .line 20
    .line 21
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    if-nez p3, :cond_0

    .line 25
    .line 26
    new-instance p3, Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-direct {v1, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    move-object p3, v1

    .line 38
    :goto_0
    const-string v1, "EXTRA_INPUT_CONTENT_INFO"

    .line 39
    .line 40
    invoke-virtual {p3, v1, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    return v0

    .line 52
    :cond_1
    :goto_1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 53
    .line 54
    new-instance p2, Landroid/content/ClipData;

    .line 55
    .line 56
    iget-object v1, p1, Lz2/d;->a:Lz2/d$a;

    .line 57
    .line 58
    iget-object v1, v1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/view/inputmethod/InputContentInfo;->getDescription()Landroid/content/ClipDescription;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, Landroid/content/ClipData$Item;

    .line 65
    .line 66
    iget-object p1, p1, Lz2/d;->a:Lz2/d$a;

    .line 67
    .line 68
    iget-object v3, p1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/view/inputmethod/InputContentInfo;->getContentUri()Landroid/net/Uri;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-direct {v2, v3}, Landroid/content/ClipData$Item;-><init>(Landroid/net/Uri;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {p2, v1, v2}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 78
    .line 79
    .line 80
    iget-object p2, p1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 81
    .line 82
    invoke-virtual {p2}, Landroid/view/inputmethod/InputContentInfo;->getDescription()Landroid/content/ClipDescription;

    .line 83
    .line 84
    .line 85
    iget-object p1, p1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/view/inputmethod/InputContentInfo;->getLinkUri()Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    if-nez p3, :cond_2

    .line 91
    .line 92
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 93
    .line 94
    :cond_2
    iget-object p0, p0, Ll0/i$c;->e:LM/a;

    .line 95
    .line 96
    if-nez p0, :cond_3

    .line 97
    .line 98
    return v0

    .line 99
    :cond_3
    invoke-virtual {p0}, LM/a;->a()LL/b;

    .line 100
    .line 101
    .line 102
    const/4 p0, 0x0

    .line 103
    throw p0
.end method
