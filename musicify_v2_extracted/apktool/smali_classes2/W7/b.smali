.class public final LW7/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LW7/b$a;

.field public static final b:LW7/b$b;

.field public static final c:LW7/b$c;

.field public static final d:LW7/b$d;

.field public static final e:LW7/b$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LW7/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW7/b;->a:LW7/b$a;

    .line 7
    .line 8
    new-instance v0, LW7/b$b;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LW7/b;->b:LW7/b$b;

    .line 14
    .line 15
    new-instance v0, LW7/b$c;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, LW7/b;->c:LW7/b$c;

    .line 21
    .line 22
    new-instance v0, LW7/b$d;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, LW7/b;->d:LW7/b$d;

    .line 28
    .line 29
    new-instance v0, LW7/b$e;

    .line 30
    .line 31
    invoke-direct {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, LW7/b;->e:LW7/b$e;

    .line 35
    .line 36
    return-void
.end method

.method public static a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;
    .locals 4

    .line 1
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const v3, 0x7f0d021f

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v3, v1, v2, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lq8/U3;

    .line 17
    .line 18
    const/16 v0, 0x5c

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 p2, 0x17d

    .line 28
    .line 29
    invoke-virtual {p0, p2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    const/16 p2, 0x184

    .line 35
    .line 36
    invoke-virtual {p0, p2, p1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lq8/U3;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 40
    .line 41
    invoke-virtual {p1, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 45
    .line 46
    check-cast p0, Landroid/view/ViewGroup;

    .line 47
    .line 48
    invoke-virtual {p0, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, LW7/a;

    .line 52
    .line 53
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 57
    .line 58
    .line 59
    return-object p0
.end method
