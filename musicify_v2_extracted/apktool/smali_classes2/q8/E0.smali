.class public final synthetic Lq8/E0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:[Ljava/lang/String;

.field public final synthetic b:Lj7/a;

.field public final synthetic c:I

.field public final synthetic d:Lq8/w0;

.field public final synthetic e:Landroid/view/View;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>([Ljava/lang/String;Lj7/a;ILq8/w0;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq8/E0;->a:[Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lq8/E0;->b:Lj7/a;

    .line 7
    .line 8
    iput p3, p0, Lq8/E0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lq8/E0;->d:Lq8/w0;

    .line 11
    .line 12
    iput-object p5, p0, Lq8/E0;->e:Landroid/view/View;

    .line 13
    .line 14
    iput p6, p0, Lq8/E0;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 13

    .line 1
    check-cast p1, Landroid/util/Pair;

    .line 2
    .line 3
    iget-object v0, p0, Lq8/E0;->a:[Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    iget-object v2, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v2, p0, Lq8/E0;->e:Landroid/view/View;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, [Ljava/lang/String;

    .line 22
    .line 23
    array-length v4, v0

    .line 24
    iget v9, p0, Lq8/E0;->f:I

    .line 25
    .line 26
    const/4 v11, 0x0

    .line 27
    const/4 v5, 0x1

    .line 28
    if-ne v4, v5, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lq8/E0;->b:Lj7/a;

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    iget v0, p0, Lq8/E0;->c:I

    .line 35
    .line 36
    invoke-static {v0}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :cond_0
    move-object v10, v0

    .line 41
    move-object v6, v2

    .line 42
    check-cast v6, Lcom/apple/android/music/common/b;

    .line 43
    .line 44
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, [Ljava/lang/String;

    .line 47
    .line 48
    aget-object v7, p1, v1

    .line 49
    .line 50
    sget-object v12, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 51
    .line 52
    iget-object v5, p0, Lq8/E0;->d:Lq8/w0;

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    invoke-static/range {v5 .. v12}, Lcom/apple/android/music/common/G;->f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    array-length p0, v0

    .line 60
    if-le p0, v5, :cond_2

    .line 61
    .line 62
    move-object p0, v2

    .line 63
    check-cast p0, Lcom/apple/android/music/common/b;

    .line 64
    .line 65
    invoke-static {p0, v0, v3, v9, v11}, Lcom/apple/android/music/common/G;->e(Lcom/apple/android/music/common/b;[Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILq8/G0$c;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_0
    const p0, 0x7f0a03dd

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method
