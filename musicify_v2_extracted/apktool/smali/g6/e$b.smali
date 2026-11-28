.class public final Lg6/e$b;
.super LF/w;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg6/e;-><init>(ILg6/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF/w<",
        "Lg6/b$a;",
        "Lg6/e$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic g:Lg6/e;


# direct methods
.method public constructor <init>(ILg6/e;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lg6/e$b;->g:Lg6/e;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LF/w;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lg6/b$a;

    .line 2
    .line 3
    check-cast p2, Lg6/e$a;

    .line 4
    .line 5
    check-cast p3, Lg6/e$a;

    .line 6
    .line 7
    iget-object p0, p0, Lg6/e$b;->g:Lg6/e;

    .line 8
    .line 9
    iget-object p0, p0, Lg6/e;->a:Lg6/h;

    .line 10
    .line 11
    iget-object p3, p2, Lg6/e$a;->a:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    iget-object v0, p2, Lg6/e$a;->b:Ljava/util/Map;

    .line 14
    .line 15
    iget p2, p2, Lg6/e$a;->c:I

    .line 16
    .line 17
    invoke-interface {p0, p1, p3, v0, p2}, Lg6/h;->c(Lg6/b$a;Landroid/graphics/Bitmap;Ljava/util/Map;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lg6/b$a;

    .line 2
    .line 3
    check-cast p2, Lg6/e$a;

    .line 4
    .line 5
    iget p0, p2, Lg6/e$a;->c:I

    .line 6
    .line 7
    return p0
.end method
