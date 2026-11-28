.class public final Lׅ/fb2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/fb2;


# instance fields
.field public final В:Lׅ/eb2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lׅ/db2;->Р:Lׅ/fb2;

    .line 8
    .line 9
    sput-object v0, Lׅ/fb2;->B:Lׅ/fb2;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/16 v1, 0x1e

    .line 13
    .line 14
    if-lt v0, v1, :cond_1

    .line 15
    .line 16
    sget-object v0, Lׅ/bb2;->H:Lׅ/fb2;

    .line 17
    .line 18
    sput-object v0, Lׅ/fb2;->B:Lׅ/fb2;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    sget-object v0, Lׅ/eb2;->B:Lׅ/fb2;

    .line 22
    .line 23
    sput-object v0, Lׅ/fb2;->B:Lׅ/fb2;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v0, Lׅ/eb2;

    invoke-direct {v0, p0}, Lׅ/eb2;-><init>(Lׅ/fb2;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Lׅ/db2;

    invoke-direct {v0, p0, p1}, Lׅ/db2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Lׅ/cb2;

    invoke-direct {v0, p0, p1}, Lׅ/cb2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, Lׅ/bb2;

    invoke-direct {v0, p0, p1}, Lׅ/bb2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void

    :cond_2
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_3

    .line 6
    new-instance v0, Lׅ/ab2;

    invoke-direct {v0, p0, p1}, Lׅ/ab2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void

    :cond_3
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_4

    .line 7
    new-instance v0, Lׅ/za2;

    invoke-direct {v0, p0, p1}, Lׅ/za2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void

    .line 8
    :cond_4
    new-instance v0, Lׅ/ya2;

    invoke-direct {v0, p0, p1}, Lׅ/ya2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    return-void
.end method

.method public static X(Landroid/view/WindowInsets;Landroid/view/View;)Lׅ/fb2;
    .locals 2

    .line 1
    new-instance v0, Lׅ/fb2;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/fb2;-><init>(Landroid/view/WindowInsets;)V

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    sget-object p0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 20
    .line 21
    const/16 v1, 0x17

    .line 22
    .line 23
    if-lt p0, v1, :cond_0

    .line 24
    .line 25
    invoke-static {p1}, Lׅ/l72;->В(Landroid/view/View;)Lׅ/fb2;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {p1}, Lׅ/k72;->х(Landroid/view/View;)Lׅ/fb2;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :goto_0
    iget-object v1, v0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 35
    .line 36
    invoke-virtual {v1, p0}, Lׅ/eb2;->K(Lׅ/fb2;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v1, p0}, Lׅ/eb2;->A(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    invoke-virtual {v1, p0}, Lׅ/eb2;->H(I)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-object v0
.end method


# virtual methods
.method public final A()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/eb2;->x()Lׅ/ag0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lׅ/ag0;->B:I

    .line 8
    .line 9
    return v0
.end method

.method public final B()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/eb2;->x()Lׅ/ag0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lׅ/ag0;->В:I

    .line 8
    .line 9
    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lׅ/fb2;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lׅ/fb2;

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 14
    .line 15
    iget-object p1, p1, Lׅ/fb2;->В:Lׅ/eb2;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lׅ/eb2;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final А()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/eb2;->x()Lׅ/ag0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lׅ/ag0;->А:I

    .line 8
    .line 9
    return v0
.end method

.method public final В()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/eb2;->x()Lׅ/ag0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Lׅ/ag0;->A:I

    .line 8
    .line 9
    return v0
.end method

.method public final Х()Landroid/view/WindowInsets;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fb2;->В:Lׅ/eb2;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/xa2;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lׅ/xa2;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/xa2;->А:Landroid/view/WindowInsets;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public final х(IIII)Lׅ/fb2;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lׅ/va2;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lׅ/va2;-><init>(Lׅ/fb2;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 v1, 0x1f

    .line 14
    .line 15
    if-lt v0, v1, :cond_1

    .line 16
    .line 17
    new-instance v0, Lׅ/ua2;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lׅ/ua2;-><init>(Lׅ/fb2;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/16 v1, 0x1e

    .line 24
    .line 25
    if-lt v0, v1, :cond_2

    .line 26
    .line 27
    new-instance v0, Lׅ/ta2;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lׅ/ta2;-><init>(Lׅ/fb2;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/16 v1, 0x1d

    .line 34
    .line 35
    if-lt v0, v1, :cond_3

    .line 36
    .line 37
    new-instance v0, Lׅ/sa2;

    .line 38
    .line 39
    invoke-direct {v0, p0}, Lׅ/sa2;-><init>(Lׅ/fb2;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    new-instance v0, Lׅ/ra2;

    .line 44
    .line 45
    invoke-direct {v0, p0}, Lׅ/ra2;-><init>(Lׅ/fb2;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-static {p1, p2, p3, p4}, Lׅ/ag0;->В(IIII)Lׅ/ag0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0, p1}, Lׅ/wa2;->A(Lׅ/ag0;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/wa2;->B()Lׅ/fb2;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    return-object p1
.end method
