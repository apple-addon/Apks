.class public final Lcom/apple/android/music/settings/fragment/p;
.super Lcom/apple/android/music/commerce/fragments/b$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings/fragment/p$a;
    }
.end annotation


# instance fields
.field public final g:Lcom/apple/android/music/settings/fragment/p$a;

.field public final h:Landroid/content/Context;

.field public final i:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/settings/fragment/p$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/settings/fragment/p;->i:Z

    .line 6
    .line 7
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/p;->g:Lcom/apple/android/music/settings/fragment/p$a;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/p;->h:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lja/L0;->e:LO2/e$a;

    .line 16
    .line 17
    const-string v0, "-1"

    .line 18
    .line 19
    invoke-virtual {p1, p2, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    xor-int/lit8 p1, p1, 0x1

    .line 30
    .line 31
    iput-boolean p1, p0, Lcom/apple/android/music/settings/fragment/p;->i:Z

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/commerce/fragments/b;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/p;->h:Landroid/content/Context;

    .line 7
    .line 8
    const v2, 0x7f140525

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/settings/fragment/p;->i:Z

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    const v3, 0x7f140938

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const v3, 0x7f140524

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :goto_0
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 35
    .line 36
    new-instance v4, Lcom/apple/android/music/settings/fragment/n;

    .line 37
    .line 38
    invoke-direct {v4, p0}, Lcom/apple/android/music/settings/fragment/n;-><init>(Lcom/apple/android/music/settings/fragment/p;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v3, v2, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 48
    .line 49
    new-instance v3, Lcom/apple/android/music/settings/fragment/o;

    .line 50
    .line 51
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings/fragment/o;-><init>(Lcom/apple/android/music/settings/fragment/p;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v2, v1, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-static {p0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
