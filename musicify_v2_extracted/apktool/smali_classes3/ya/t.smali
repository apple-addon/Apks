.class public final Lya/t;
.super Lya/k;
.source "MusicApp"


# static fields
.field public static final synthetic o:I


# instance fields
.field public final j:Landroid/content/Context;

.field public final k:Z

.field public final l:Z

.field public final m:LJ9/a;

.field public final n:Ljava/util/LinkedHashSet;


# direct methods
.method public constructor <init>(Landroid/content/Context;ZZLXa/b;Landroidx/lifecycle/C;LJ9/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p4, p5}, Lya/k;-><init>(LXa/b;Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/t;->j:Landroid/content/Context;

    .line 5
    .line 6
    iput-boolean p2, p0, Lya/t;->k:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lya/t;->l:Z

    .line 9
    .line 10
    iput-object p6, p0, Lya/t;->m:LJ9/a;

    .line 11
    .line 12
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lya/t;->n:Ljava/util/LinkedHashSet;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final c(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lya/k;->g:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "MORE_TO_HEAR"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget p0, Lq8/H7;->c:I

    .line 12
    .line 13
    instance-of p0, p1, Lcom/apple/android/music/model/RadioStation;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/music/model/RadioStation;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioStation;->getDescription()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-static {p0, p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :cond_1
    iget-object p0, p0, Lya/t;->j:Landroid/content/Context;

    .line 48
    .line 49
    invoke-static {p0, p1}, Lq8/H7;->M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method
