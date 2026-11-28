.class public final Lu7/H$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu7/H;->f(Ljava/util/List;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu7/C<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lu7/Y;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Ljava/util/List;Lu7/Y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu7/H$a;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    iput-object p2, p0, Lu7/H$a;->c:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lu7/H$a;->d:Lu7/Y;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput p1, p0, Lu7/H$a;->a:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lu7/H$a;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lu7/H$a;->a:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lu7/H$a;->a:I

    .line 11
    .line 12
    iget-object p2, p0, Lu7/H$a;->c:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-ge p1, p2, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lu7/H$a;->c:Ljava/util/List;

    .line 21
    .line 22
    iget p2, p0, Lu7/H$a;->a:I

    .line 23
    .line 24
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lu7/B;

    .line 29
    .line 30
    invoke-interface {p1, p0}, Lu7/B;->N0(Lu7/C;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p0, Lu7/H$a;->d:Lu7/Y;

    .line 35
    .line 36
    iget-object p2, p0, Lu7/H$a;->b:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method
