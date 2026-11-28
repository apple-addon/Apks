.class public final Li7/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li7/e$c;,
        Li7/e$d;
    }
.end annotation


# static fields
.field public static final a:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LIc/f;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/regex/Pattern;

.field public static final c:Ljava/util/regex/Pattern;

.field public static final d:[Ljava/util/regex/Pattern;

.field public static e:Lad/h;

.field public static final f:I

.field public static g:[I

.field public static final h:Li7/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    new-instance v1, Ldd/d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-direct {v1, v2}, Ldd/d;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Li7/e;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    const-string v0, "([0-9]+x[0-9]+)"

    .line 19
    .line 20
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Li7/e;->b:Ljava/util/regex/Pattern;

    .line 25
    .line 26
    const-string v0, "([0-9]+x[0-9]+)+[a-z][a-z]"

    .line 27
    .line 28
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Li7/e;->c:Ljava/util/regex/Pattern;

    .line 33
    .line 34
    const-string v0, "cover[0-9]+x[0-9]+\\.jpeg"

    .line 35
    .line 36
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "600x600bb-85\\.jpg"

    .line 41
    .line 42
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "600x600sr\\.jpg"

    .line 47
    .line 48
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    filled-new-array {v0, v1, v2}, [Ljava/util/regex/Pattern;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Li7/e;->d:[Ljava/util/regex/Pattern;

    .line 57
    .line 58
    const/16 v0, 0x2710

    .line 59
    .line 60
    sput v0, Li7/e;->f:I

    .line 61
    .line 62
    new-instance v0, Landroid/os/Handler;

    .line 63
    .line 64
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 65
    .line 66
    .line 67
    new-instance v0, Li7/e$a;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, Li7/e;->h:Li7/e$a;

    .line 73
    .line 74
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Li7/e;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    const-string v0, "{w}"

    .line 7
    .line 8
    const/16 v1, 0x258

    .line 9
    .line 10
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "{h}"

    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static b(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const/16 v0, 0x2f

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    sget-object p1, Li7/e;->c:Ljava/util/regex/Pattern;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    const-string v1, "{w}x{h}{c}"

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Ljava/util/regex/Matcher;->replaceFirst(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_2
    sget-object p1, Li7/e;->b:Ljava/util/regex/Pattern;

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const-string v1, "{w}x{h}"

    .line 77
    .line 78
    invoke-virtual {p1, v1}, Ljava/util/regex/Matcher;->replaceFirst(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    :cond_3
    :goto_0
    return-object p0
.end method

.method public static c(Li7/e$c;)Lcom/bumptech/glide/l;
    .locals 1

    .line 1
    iget-object p0, p0, Li7/e$c;->g:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lcom/bumptech/glide/c;->e(Landroid/view/View;)Lcom/bumptech/glide/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)LXc/i;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p0}, LXc/i;->c(Landroid/content/Context;)Lcom/bumptech/glide/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static d(Landroid/view/View;Lbd/h;)V
    .locals 3

    .line 1
    new-instance v0, Li7/e$b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Li7/e$b;-><init>(Lbd/h;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0b5b

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Li7/k;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    check-cast v1, Li7/k;

    .line 18
    .line 19
    iput-object v0, v1, Li7/k;->b:Li7/k$a;

    .line 20
    .line 21
    invoke-virtual {v1}, Li7/k;->b()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance v1, Li7/k;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v2, -0x1

    .line 31
    iput v2, v1, Li7/k;->c:I

    .line 32
    .line 33
    iput v2, v1, Li7/k;->d:I

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    iput-boolean v2, v1, Li7/k;->e:Z

    .line 37
    .line 38
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 39
    .line 40
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iput-object v2, v1, Li7/k;->a:Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    iput-object v0, v1, Li7/k;->b:Li7/k$a;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Li7/k;->b()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static e(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/16 v1, 0x3f

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ltz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_1
    const/16 v1, 0x2f

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, -0x1

    .line 24
    if-ne v1, v2, :cond_2

    .line 25
    .line 26
    return v0

    .line 27
    :cond_2
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object v1, Li7/e;->d:[Ljava/util/regex/Pattern;

    .line 32
    .line 33
    array-length v2, v1

    .line 34
    move v3, v0

    .line 35
    :goto_0
    if-ge v3, v2, :cond_4

    .line 36
    .line 37
    aget-object v4, v1, v3

    .line 38
    .line 39
    invoke-virtual {v4, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->find()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    return v0

    .line 50
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    const-string v1, "{w}x{h}"

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_6

    .line 60
    .line 61
    sget-object v1, Li7/a;->b:Ljava/util/regex/Pattern;

    .line 62
    .line 63
    invoke-virtual {v1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_5

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    return v0

    .line 75
    :cond_6
    :goto_1
    const/4 p0, 0x1

    .line 76
    return p0
.end method

.method public static f(Li7/e$c;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Li7/e$c;->i:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Li7/e$c;->g:Landroid/view/View;

    .line 7
    .line 8
    const-string v2, "View shouldn\'t be null"

    .line 9
    .line 10
    invoke-static {v0, v2}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iput-object v1, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Li7/e$c;->g:Landroid/view/View;

    .line 24
    .line 25
    new-instance v1, Li7/d;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Li7/d;-><init>(Li7/e$c;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, Li7/e;->d(Landroid/view/View;Lbd/h;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget-object v0, p0, Li7/e$c;->d:Lad/h;

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    new-instance v0, Lad/h;

    .line 39
    .line 40
    invoke-direct {v0}, Lad/h;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Lad/a;->c()Lad/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lad/h;

    .line 48
    .line 49
    :cond_2
    iget v2, p0, Li7/e$c;->b:I

    .line 50
    .line 51
    iget v3, p0, Li7/e$c;->c:I

    .line 52
    .line 53
    invoke-virtual {v0, v2, v3}, Lad/a;->t(II)Lad/a;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Lad/h;

    .line 58
    .line 59
    iput-object v0, p0, Li7/e$c;->d:Lad/h;

    .line 60
    .line 61
    iget-object v0, p0, Li7/e$c;->g:Landroid/view/View;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 66
    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    iput-object v1, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 70
    .line 71
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    invoke-static {p0}, Li7/e;->h(Li7/e$c;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    invoke-static {p0}, Li7/e;->h(Li7/e$c;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public static g(Li7/e$c;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Li7/e$c;->g:Landroid/view/View;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    instance-of v2, v1, Landroidx/lifecycle/C;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    check-cast v1, Landroidx/lifecycle/C;

    .line 21
    .line 22
    invoke-interface {v1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 31
    .line 32
    if-eq v1, v2, :cond_5

    .line 33
    .line 34
    :cond_1
    iget-object v1, p0, Li7/e$c;->d:Lad/h;

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    sget-object v1, Li7/e;->e:Lad/h;

    .line 39
    .line 40
    :cond_2
    sget v2, Li7/e;->f:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Lad/a;->C(I)Lad/a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lad/h;

    .line 47
    .line 48
    iget-object v2, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Li7/e$c;->f:Lbd/i;

    .line 54
    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    move-object v3, v2

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    iget-object v3, p0, Li7/e$c;->g:Landroid/view/View;

    .line 60
    .line 61
    :goto_0
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-static {p0}, Li7/e;->c(Li7/e$c;)Lcom/bumptech/glide/l;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v3}, Lcom/bumptech/glide/l;->j()Lcom/bumptech/glide/k;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    sget-object v4, LIc/b;->PREFER_ARGB_8888:LIc/b;

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Lad/a;->k(LIc/b;)Lad/a;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lcom/bumptech/glide/k;

    .line 79
    .line 80
    iget-object v4, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Lcom/bumptech/glide/k;->S(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v3, v1}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    sget-object v3, Li7/e;->h:Li7/e$a;

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/k;->I(Lad/g;)Lcom/bumptech/glide/k;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v3, Li7/e$d;

    .line 97
    .line 98
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    iput-object v0, v3, Li7/e$d;->a:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v4, p0, Li7/e$c;->j:Ljava/lang/String;

    .line 104
    .line 105
    iput-object v4, v3, Li7/e$d;->a:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/k;->I(Lad/g;)Lcom/bumptech/glide/k;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-eqz v1, :cond_5

    .line 112
    .line 113
    if-eqz v2, :cond_4

    .line 114
    .line 115
    invoke-static {p0}, Li7/e;->i(Li7/e$c;)Lcom/bumptech/glide/k;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {v1, p0}, Lcom/bumptech/glide/k;->N(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    sget-object v1, Led/e;->a:Led/e$a;

    .line 124
    .line 125
    invoke-virtual {p0, v2, v0, p0, v1}, Lcom/bumptech/glide/k;->P(Lbd/i;Lad/f;Lad/a;Ljava/util/concurrent/Executor;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_4
    invoke-static {p0}, Li7/e;->i(Li7/e$c;)Lcom/bumptech/glide/k;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v1, v0}, Lcom/bumptech/glide/k;->N(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iget-object p0, p0, Li7/e$c;->g:Landroid/view/View;

    .line 138
    .line 139
    check-cast p0, Landroid/widget/ImageView;

    .line 140
    .line 141
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/k;->O(Landroid/widget/ImageView;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    return-void
.end method

.method public static h(Li7/e$c;)V
    .locals 5

    .line 1
    iget v0, p0, Li7/e$c;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, Li7/e$c;->c:I

    .line 7
    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    move v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const-string v2, "Dimensions are not valid."

    .line 14
    .line 15
    invoke-static {v2, v0}, LP0/o;->f(Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v0}, Li7/a;->k(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 27
    .line 28
    iget v1, p0, Li7/e$c;->b:I

    .line 29
    .line 30
    iget v2, p0, Li7/e$c;->c:I

    .line 31
    .line 32
    invoke-static {v1, v2, v0}, Li7/h;->a(IILjava/lang/String;)Ljava/io/File;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {v0}, Li7/e;->e(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_6

    .line 49
    .line 50
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    const-string v3, "content"

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_2

    .line 69
    .line 70
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 71
    .line 72
    iput-object v0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    if-eqz v2, :cond_3

    .line 79
    .line 80
    const-string v3, "file"

    .line 81
    .line 82
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_3

    .line 87
    .line 88
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 95
    .line 96
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_3
    iget v2, p0, Li7/e$c;->c:I

    .line 101
    .line 102
    int-to-float v2, v2

    .line 103
    iget v3, p0, Li7/e$c;->b:I

    .line 104
    .line 105
    int-to-float v4, v3

    .line 106
    div-float/2addr v2, v4

    .line 107
    rem-int/lit8 v4, v3, 0x32

    .line 108
    .line 109
    if-eqz v4, :cond_4

    .line 110
    .line 111
    rsub-int/lit8 v4, v4, 0x32

    .line 112
    .line 113
    add-int/2addr v3, v4

    .line 114
    :cond_4
    int-to-float v4, v3

    .line 115
    mul-float/2addr v4, v2

    .line 116
    float-to-int v2, v4

    .line 117
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-nez v4, :cond_5

    .line 126
    .line 127
    invoke-static {v1, v0}, LJ3/x;->b(ILjava/util/List;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Ljava/lang/String;

    .line 132
    .line 133
    const-string v1, "0x0"

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_5

    .line 140
    .line 141
    const-string v4, "{w}x{h}"

    .line 142
    .line 143
    invoke-virtual {v0, v1, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    iget-object v4, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v4, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iput-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 154
    .line 155
    :cond_5
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 156
    .line 157
    iget-object v1, p0, Li7/e$c;->e:Lj7/a;

    .line 158
    .line 159
    invoke-static {v0, v1, v3, v2}, Li7/e;->k(Ljava/lang/String;Lj7/a;II)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iput v3, p0, Li7/e$c;->b:I

    .line 164
    .line 165
    iput v2, p0, Li7/e$c;->c:I

    .line 166
    .line 167
    iput-object v0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 168
    .line 169
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_6
    iget-object v0, p0, Li7/e$c;->a:Ljava/lang/String;

    .line 174
    .line 175
    iput-object v0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 176
    .line 177
    invoke-static {p0}, Li7/e;->g(Li7/e$c;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public static i(Li7/e$c;)Lcom/bumptech/glide/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li7/e$c;",
            ")",
            "Lcom/bumptech/glide/k<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LV8/d;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    check-cast v0, LV8/d;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lja/u0;->h()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-static {p0}, Li7/e;->c(Li7/e$c;)Lcom/bumptech/glide/l;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Lcom/bumptech/glide/l;->j()Lcom/bumptech/glide/k;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v0, LIc/b;->PREFER_ARGB_8888:LIc/b;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lad/a;->k(LIc/b;)Lad/a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lcom/bumptech/glide/k;

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/bumptech/glide/k;->T(Ljava/lang/String;)Lcom/bumptech/glide/k;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    throw v1

    .line 41
    :cond_1
    invoke-static {p0}, Li7/e;->c(Li7/e$c;)Lcom/bumptech/glide/l;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/bumptech/glide/l;->j()Lcom/bumptech/glide/k;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v1, LIc/b;->PREFER_ARGB_8888:LIc/b;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lad/a;->k(LIc/b;)Lad/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lcom/bumptech/glide/k;

    .line 56
    .line 57
    iget-object p0, p0, Li7/e$c;->h:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/k;->S(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string v0, "{c}"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lj7/a;->a()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, v0, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    const-string v0, ".jpg"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, -0x1

    .line 30
    if-eq v1, v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    add-int/lit8 v2, v2, -0x4

    .line 37
    .line 38
    if-ne v1, v2, :cond_2

    .line 39
    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Lj7/a;->a()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1, v0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    add-int/lit8 v1, v1, -0x2

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    :cond_2
    return-object p0
.end method

.method public static k(Ljava/lang/String;Lj7/a;II)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 6
    .line 7
    :cond_0
    int-to-float p3, p3

    .line 8
    int-to-float v0, p2

    .line 9
    div-float/2addr p3, v0

    .line 10
    mul-float/2addr p3, v0

    .line 11
    float-to-int p3, p3

    .line 12
    const-string v0, "{f}"

    .line 13
    .line 14
    const-string v1, "jpg"

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string v0, "{w}"

    .line 21
    .line 22
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p0, v0, p2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string p2, "{h}"

    .line 31
    .line 32
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p0, p2, p3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p2, "{c}"

    .line 41
    .line 42
    invoke-virtual {p1}, Lj7/a;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p2, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :cond_1
    return-object p0
.end method
