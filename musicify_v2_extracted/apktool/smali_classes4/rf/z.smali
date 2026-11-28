.class public final Lrf/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lrf/A$b;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Lcom/google/android/material/bottomappbar/BottomAppBar$c;


# direct methods
.method public constructor <init>(ZZZLcom/google/android/material/bottomappbar/BottomAppBar$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lrf/z;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lrf/z;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lrf/z;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lrf/z;->d:Lcom/google/android/material/bottomappbar/BottomAppBar$c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lrf/z;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p3, Lrf/A$c;->d:I

    .line 6
    .line 7
    invoke-virtual {p2}, Lx2/V;->a()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v1, v0

    .line 12
    iput v1, p3, Lrf/A$c;->d:I

    .line 13
    .line 14
    :cond_0
    invoke-static {p1}, Lrf/A;->d(Landroid/view/View;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-boolean v1, p0, Lrf/z;->b:Z

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget v1, p3, Lrf/A$c;->c:I

    .line 25
    .line 26
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    add-int/2addr v2, v1

    .line 31
    iput v2, p3, Lrf/A$c;->c:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget v1, p3, Lrf/A$c;->a:I

    .line 35
    .line 36
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    add-int/2addr v2, v1

    .line 41
    iput v2, p3, Lrf/A$c;->a:I

    .line 42
    .line 43
    :cond_2
    :goto_0
    iget-boolean v1, p0, Lrf/z;->c:Z

    .line 44
    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget v0, p3, Lrf/A$c;->a:I

    .line 50
    .line 51
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/2addr v1, v0

    .line 56
    iput v1, p3, Lrf/A$c;->a:I

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    iget v0, p3, Lrf/A$c;->c:I

    .line 60
    .line 61
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    add-int/2addr v1, v0

    .line 66
    iput v1, p3, Lrf/A$c;->c:I

    .line 67
    .line 68
    :cond_4
    :goto_1
    iget v0, p3, Lrf/A$c;->a:I

    .line 69
    .line 70
    iget v1, p3, Lrf/A$c;->c:I

    .line 71
    .line 72
    iget v2, p3, Lrf/A$c;->d:I

    .line 73
    .line 74
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 75
    .line 76
    iget v3, p3, Lrf/A$c;->b:I

    .line 77
    .line 78
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, Lrf/z;->d:Lcom/google/android/material/bottomappbar/BottomAppBar$c;

    .line 82
    .line 83
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/bottomappbar/BottomAppBar$c;->b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;

    .line 84
    .line 85
    .line 86
    return-object p2
.end method
