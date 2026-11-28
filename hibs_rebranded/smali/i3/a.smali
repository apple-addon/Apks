.class public Li3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li3/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li3/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/graphics/drawable/Drawable;",
        ">",
        "Ljava/lang/Object;",
        "Li3/d<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final e:I = 0x12c


# instance fields
.field public final a:Li3/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/g<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:I

.field public c:Li3/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public d:Li3/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/b<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/16 v0, 0x12c

    .line 2
    invoke-direct {p0, v0}, Li3/a;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 3
    new-instance v0, Li3/g;

    new-instance v1, Li3/a$a;

    invoke-direct {v1, p1}, Li3/a$a;-><init>(I)V

    invoke-direct {v0, v1}, Li3/g;-><init>(Li3/f$a;)V

    invoke-direct {p0, v0, p1}, Li3/a;-><init>(Li3/g;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;II)V
    .locals 1

    .line 4
    new-instance v0, Li3/g;

    invoke-direct {v0, p1, p2}, Li3/g;-><init>(Landroid/content/Context;I)V

    invoke-direct {p0, v0, p3}, Li3/a;-><init>(Li3/g;I)V

    return-void
.end method

.method public constructor <init>(Landroid/view/animation/Animation;I)V
    .locals 1

    .line 5
    new-instance v0, Li3/g;

    invoke-direct {v0, p1}, Li3/g;-><init>(Landroid/view/animation/Animation;)V

    invoke-direct {p0, v0, p2}, Li3/a;-><init>(Li3/g;I)V

    return-void
.end method

.method public constructor <init>(Li3/g;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li3/g<",
            "TT;>;I)V"
        }
    .end annotation

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Li3/a;->a:Li3/g;

    .line 8
    iput p2, p0, Li3/a;->b:I

    return-void
.end method


# virtual methods
.method public a(ZZ)Li3/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Li3/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Li3/e;->c()Li3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Li3/a;->b()Li3/c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-virtual {p0}, Li3/a;->c()Li3/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final b()Li3/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li3/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li3/a;->c:Li3/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Li3/a;->a:Li3/g;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, Li3/g;->a(ZZ)Li3/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Li3/b;

    .line 14
    .line 15
    iget v2, p0, Li3/a;->b:I

    .line 16
    .line 17
    invoke-direct {v1, v0, v2}, Li3/b;-><init>(Li3/c;I)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Li3/a;->c:Li3/b;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Li3/a;->c:Li3/b;

    .line 23
    .line 24
    return-object v0
.end method

.method public final c()Li3/c;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Li3/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li3/a;->d:Li3/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Li3/a;->a:Li3/g;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1, v1}, Li3/g;->a(ZZ)Li3/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Li3/b;

    .line 13
    .line 14
    iget v2, p0, Li3/a;->b:I

    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, Li3/b;-><init>(Li3/c;I)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Li3/a;->d:Li3/b;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Li3/a;->d:Li3/b;

    .line 22
    .line 23
    return-object v0
.end method
