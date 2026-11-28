.class public final Lg3/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg3/a$a;,
        Lg3/a$b;
    }
.end annotation


# static fields
.field public static final c:Lg3/a;

.field public static final d:Lg3/a;

.field public static final e:Lg3/a;

.field public static final f:Lg3/a;

.field public static final g:Lg3/a;

.field public static final h:Lg3/a;


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lg3/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Lg3/a;-><init>(II)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lg3/a;->c:Lg3/a;

    .line 8
    .line 9
    new-instance v0, Lg3/a;

    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-direct {v0, v2, v1}, Lg3/a;-><init>(II)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lg3/a;->d:Lg3/a;

    .line 16
    .line 17
    new-instance v0, Lg3/a;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v1, v3}, Lg3/a;-><init>(II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lg3/a;->e:Lg3/a;

    .line 24
    .line 25
    new-instance v0, Lg3/a;

    .line 26
    .line 27
    invoke-direct {v0, v3, v3}, Lg3/a;-><init>(II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lg3/a;->f:Lg3/a;

    .line 31
    .line 32
    new-instance v0, Lg3/a;

    .line 33
    .line 34
    invoke-direct {v0, v3, v2}, Lg3/a;-><init>(II)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lg3/a;->g:Lg3/a;

    .line 38
    .line 39
    new-instance v0, Lg3/a;

    .line 40
    .line 41
    invoke-direct {v0, v2, v2}, Lg3/a;-><init>(II)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lg3/a;->h:Lg3/a;

    .line 45
    .line 46
    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lg3/a;->a:I

    .line 5
    .line 6
    iput p2, p0, Lg3/a;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    const/4 v0, 0x0

    .line 12
    :goto_0
    const-class v1, Lg3/a;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_2
    const-string v0, "null cannot be cast to non-null type androidx.glance.layout.Alignment"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p1, Lg3/a;

    .line 27
    .line 28
    iget v0, p0, Lg3/a;->a:I

    .line 29
    .line 30
    iget v1, p1, Lg3/a;->a:I

    .line 31
    .line 32
    if-ne v0, v1, :cond_3

    .line 33
    .line 34
    iget p0, p0, Lg3/a;->b:I

    .line 35
    .line 36
    iget p1, p1, Lg3/a;->b:I

    .line 37
    .line 38
    if-ne p0, p1, :cond_3

    .line 39
    .line 40
    :goto_1
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lg3/a;->a:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget p0, p0, Lg3/a;->b:I

    .line 10
    .line 11
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Alignment(horizontal="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lg3/a;->a:I

    .line 9
    .line 10
    invoke-static {v1}, Lg3/a$a;->b(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ", vertical="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget p0, p0, Lg3/a;->b:I

    .line 23
    .line 24
    invoke-static {p0}, Lg3/a$b;->b(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const/16 p0, 0x29

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method
