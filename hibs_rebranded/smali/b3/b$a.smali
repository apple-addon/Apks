.class public Lb3/b$a;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final j:I = 0x77


# instance fields
.field public a:LK2/c;

.field public b:[B

.field public c:Landroid/content/Context;

.field public d:LM2/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public e:I

.field public f:I

.field public g:LK2/a$a;

.field public h:LP2/c;

.field public i:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(LK2/c;[BLandroid/content/Context;LM2/g;IILK2/a$a;LP2/c;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK2/c;",
            "[B",
            "Landroid/content/Context;",
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;II",
            "LK2/a$a;",
            "LP2/c;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    if-eqz p9, :cond_0

    .line 2
    iput-object p1, p0, Lb3/b$a;->a:LK2/c;

    .line 3
    iput-object p2, p0, Lb3/b$a;->b:[B

    .line 4
    iput-object p8, p0, Lb3/b$a;->h:LP2/c;

    .line 5
    iput-object p9, p0, Lb3/b$a;->i:Landroid/graphics/Bitmap;

    .line 6
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lb3/b$a;->c:Landroid/content/Context;

    .line 7
    iput-object p4, p0, Lb3/b$a;->d:LM2/g;

    .line 8
    iput p5, p0, Lb3/b$a;->e:I

    .line 9
    iput p6, p0, Lb3/b$a;->f:I

    .line 10
    iput-object p7, p0, Lb3/b$a;->g:LK2/a$a;

    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "The first frame of the GIF must not be null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lb3/b$a;)V
    .locals 1

    .line 12
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    if-eqz p1, :cond_0

    .line 13
    iget-object v0, p1, Lb3/b$a;->a:LK2/c;

    iput-object v0, p0, Lb3/b$a;->a:LK2/c;

    .line 14
    iget-object v0, p1, Lb3/b$a;->b:[B

    iput-object v0, p0, Lb3/b$a;->b:[B

    .line 15
    iget-object v0, p1, Lb3/b$a;->c:Landroid/content/Context;

    iput-object v0, p0, Lb3/b$a;->c:Landroid/content/Context;

    .line 16
    iget-object v0, p1, Lb3/b$a;->d:LM2/g;

    iput-object v0, p0, Lb3/b$a;->d:LM2/g;

    .line 17
    iget v0, p1, Lb3/b$a;->e:I

    iput v0, p0, Lb3/b$a;->e:I

    .line 18
    iget v0, p1, Lb3/b$a;->f:I

    iput v0, p0, Lb3/b$a;->f:I

    .line 19
    iget-object v0, p1, Lb3/b$a;->g:LK2/a$a;

    iput-object v0, p0, Lb3/b$a;->g:LK2/a$a;

    .line 20
    iget-object v0, p1, Lb3/b$a;->h:LP2/c;

    iput-object v0, p0, Lb3/b$a;->h:LP2/c;

    .line 21
    iget-object p1, p1, Lb3/b$a;->i:Landroid/graphics/Bitmap;

    iput-object p1, p0, Lb3/b$a;->i:Landroid/graphics/Bitmap;

    :cond_0
    return-void
.end method


# virtual methods
.method public getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 2
    new-instance v0, Lb3/b;

    invoke-direct {v0, p0}, Lb3/b;-><init>(Lb3/b$a;)V

    return-object v0
.end method

.method public newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lb3/b$a;->newDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method
