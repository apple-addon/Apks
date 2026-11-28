.class public Ll7/c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:F

.field public e:Z

.field public f:I

.field public g:I

.field public h:Landroid/graphics/Bitmap;

.field public i:Z

.field public j:Z

.field public k:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll7/c$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    const/16 p1, 0x190

    .line 7
    .line 8
    iput p1, p0, Ll7/c$a;->b:I

    .line 9
    .line 10
    invoke-static {}, Ll7/c;->a()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Ll7/c$a;->c:I

    .line 15
    .line 16
    invoke-static {}, Ll7/c;->b()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Ll7/c$a;->d:F

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Ll7/c$a;->e:Z

    .line 24
    .line 25
    const/high16 p1, -0x1000000

    .line 26
    .line 27
    iput p1, p0, Ll7/c$a;->f:I

    .line 28
    .line 29
    const/4 p1, -0x1

    .line 30
    iput p1, p0, Ll7/c$a;->g:I

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iput-boolean p1, p0, Ll7/c$a;->i:Z

    .line 34
    .line 35
    iput-boolean p1, p0, Ll7/c$a;->j:Z

    .line 36
    .line 37
    invoke-static {}, Ll7/c;->c()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    iput p1, p0, Ll7/c$a;->k:I

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public a()Landroid/graphics/Bitmap;
    .locals 11

    .line 1
    iget-object v0, p0, Ll7/c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, Ll7/c$a;->b:I

    .line 4
    .line 5
    iget v2, p0, Ll7/c$a;->c:I

    .line 6
    .line 7
    iget v3, p0, Ll7/c$a;->d:F

    .line 8
    .line 9
    iget v4, p0, Ll7/c$a;->f:I

    .line 10
    .line 11
    iget v5, p0, Ll7/c$a;->g:I

    .line 12
    .line 13
    iget-object v6, p0, Ll7/c$a;->h:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    iget-boolean v7, p0, Ll7/c$a;->i:Z

    .line 16
    .line 17
    iget-boolean v8, p0, Ll7/c$a;->e:Z

    .line 18
    .line 19
    iget-boolean v9, p0, Ll7/c$a;->j:Z

    .line 20
    .line 21
    iget v10, p0, Ll7/c$a;->k:I

    .line 22
    .line 23
    invoke-static/range {v0 .. v10}, Ll7/c;->h(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public b(Z)Ll7/c$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Ll7/c$a;->e:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public c(Landroid/graphics/Bitmap;)Ll7/c$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/c$a;->h:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Z)Ll7/c$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Ll7/c$a;->j:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public e(I)Ll7/c$a;
    .locals 0

    .line 1
    iput p1, p0, Ll7/c$a;->k:I

    .line 2
    .line 3
    return-object p0
.end method

.method public f(I)Ll7/c$a;
    .locals 0

    .line 1
    iput p1, p0, Ll7/c$a;->f:I

    .line 2
    .line 3
    return-object p0
.end method

.method public g(I)Ll7/c$a;
    .locals 0

    .line 1
    iput p1, p0, Ll7/c$a;->g:I

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/String;)Ll7/c$a;
    .locals 0

    .line 1
    iput-object p1, p0, Ll7/c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(F)Ll7/c$a;
    .locals 0

    .line 1
    iput p1, p0, Ll7/c$a;->d:F

    .line 2
    .line 3
    return-object p0
.end method

.method public j(I)Ll7/c$a;
    .locals 0

    .line 1
    iput p1, p0, Ll7/c$a;->c:I

    .line 2
    .line 3
    return-object p0
.end method

.method public k(I)Ll7/c$a;
    .locals 0

    .line 1
    iput p1, p0, Ll7/c$a;->b:I

    .line 2
    .line 3
    return-object p0
.end method

.method public l(Z)Ll7/c$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Ll7/c$a;->i:Z

    .line 2
    .line 3
    return-object p0
.end method
