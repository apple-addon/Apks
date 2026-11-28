.class public final synthetic Lq8/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lj7/a;

.field public final synthetic b:I

.field public final synthetic c:Lq8/w0;

.field public final synthetic d:Landroid/view/View;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lj7/a;ILq8/w0;Landroid/view/View;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq8/F0;->a:Lj7/a;

    .line 5
    .line 6
    iput p2, p0, Lq8/F0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lq8/F0;->c:Lq8/w0;

    .line 9
    .line 10
    iput-object p4, p0, Lq8/F0;->d:Landroid/view/View;

    .line 11
    .line 12
    iput-object p5, p0, Lq8/F0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput p6, p0, Lq8/F0;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 8

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lq8/F0;->a:Lj7/a;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lq8/F0;->b:I

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    move-object v5, p1

    .line 17
    iget-object p1, p0, Lq8/F0;->d:Landroid/view/View;

    .line 18
    .line 19
    move-object v1, p1

    .line 20
    check-cast v1, Lcom/apple/android/music/common/b;

    .line 21
    .line 22
    sget-object v7, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 23
    .line 24
    iget v4, p0, Lq8/F0;->f:I

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    iget-object v0, p0, Lq8/F0;->c:Lq8/w0;

    .line 28
    .line 29
    iget-object v2, p0, Lq8/F0;->e:Ljava/lang/String;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/common/G;->f(Lq8/w0;Lcom/apple/android/music/common/b;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;ILj7/a;Lq8/G0$c;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 33
    .line 34
    .line 35
    const p0, 0x7f0a03dd

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p1, p0, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
