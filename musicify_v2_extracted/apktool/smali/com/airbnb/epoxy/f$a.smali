.class public final Lcom/airbnb/epoxy/f$a;
.super Landroidx/recyclerview/widget/GridLayoutManager$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/epoxy/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic e:Lcom/airbnb/epoxy/f;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/f$a;->e:Lcom/airbnb/epoxy/f;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/GridLayoutManager$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(I)I
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/f$a;->e:Lcom/airbnb/epoxy/f;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/f;->y(I)Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/airbnb/epoxy/f;->d:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/airbnb/epoxy/f;->d()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v0, v1, p1, v2}, Lcom/airbnb/epoxy/w;->z(III)I

    .line 14
    .line 15
    .line 16
    move-result p0
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return p0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/f;->B(Ljava/lang/RuntimeException;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0
.end method
