.class public final Lhd/p$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhd/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final e:Lhd/p$b;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lhd/p$a;

.field public final b:Lhd/p$a;

.field public final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lhd/p$b;

    .line 2
    .line 3
    sget-object v1, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v1, v2, v2}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhd/p$a;",
            "Lhd/p$a;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    sget-object p1, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    sget-object p2, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 13
    .line 14
    :cond_1
    iput-object p2, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    const-class p2, Ljava/lang/Void;

    .line 18
    .line 19
    if-ne p3, p2, :cond_2

    .line 20
    .line 21
    move-object p3, p1

    .line 22
    :cond_2
    iput-object p3, p0, Lhd/p$b;->c:Ljava/lang/Class;

    .line 23
    .line 24
    if-ne p4, p2, :cond_3

    .line 25
    .line 26
    move-object p4, p1

    .line 27
    :cond_3
    iput-object p4, p0, Lhd/p$b;->d:Ljava/lang/Class;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a(Lhd/p$b;)Lhd/p$b;
    .locals 10

    .line 1
    if-eqz p1, :cond_8

    .line 2
    .line 3
    sget-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    iget-object v2, p1, Lhd/p$b;->a:Lhd/p$a;

    .line 11
    .line 12
    iget-object v3, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 13
    .line 14
    if-eq v2, v3, :cond_1

    .line 15
    .line 16
    sget-object v4, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 17
    .line 18
    if-eq v2, v4, :cond_1

    .line 19
    .line 20
    move v4, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v4, v0

    .line 23
    :goto_0
    iget-object v5, p1, Lhd/p$b;->b:Lhd/p$a;

    .line 24
    .line 25
    iget-object v6, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 26
    .line 27
    if-eq v5, v6, :cond_2

    .line 28
    .line 29
    sget-object v7, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 30
    .line 31
    if-eq v5, v7, :cond_2

    .line 32
    .line 33
    move v7, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move v7, v0

    .line 36
    :goto_1
    iget-object v8, p1, Lhd/p$b;->c:Ljava/lang/Class;

    .line 37
    .line 38
    iget-object p1, p1, Lhd/p$b;->d:Ljava/lang/Class;

    .line 39
    .line 40
    iget-object v9, p0, Lhd/p$b;->c:Ljava/lang/Class;

    .line 41
    .line 42
    if-ne v8, v9, :cond_3

    .line 43
    .line 44
    if-eq p1, v9, :cond_4

    .line 45
    .line 46
    :cond_3
    move v0, v1

    .line 47
    :cond_4
    if-eqz v4, :cond_6

    .line 48
    .line 49
    if-eqz v7, :cond_5

    .line 50
    .line 51
    new-instance p0, Lhd/p$b;

    .line 52
    .line 53
    invoke-direct {p0, v2, v5, v8, p1}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_5
    new-instance p0, Lhd/p$b;

    .line 58
    .line 59
    invoke-direct {p0, v2, v6, v8, p1}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 60
    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_6
    if-eqz v7, :cond_7

    .line 64
    .line 65
    new-instance p0, Lhd/p$b;

    .line 66
    .line 67
    invoke-direct {p0, v3, v5, v8, p1}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_7
    if-eqz v0, :cond_8

    .line 72
    .line 73
    new-instance p0, Lhd/p$b;

    .line 74
    .line 75
    invoke-direct {p0, v3, v6, v8, p1}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 76
    .line 77
    .line 78
    :cond_8
    :goto_2
    return-object p0
.end method

.method public final b(Lhd/p$a;)Lhd/p$b;
    .locals 3

    .line 1
    iget-object v0, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lhd/p$b;

    .line 7
    .line 8
    iget-object v1, p0, Lhd/p$b;->c:Ljava/lang/Class;

    .line 9
    .line 10
    iget-object v2, p0, Lhd/p$b;->d:Ljava/lang/Class;

    .line 11
    .line 12
    iget-object p0, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 13
    .line 14
    invoke-direct {v0, p1, p0, v1, v2}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-class v3, Lhd/p$b;

    .line 14
    .line 15
    if-eq v2, v3, :cond_2

    .line 16
    .line 17
    return v1

    .line 18
    :cond_2
    check-cast p1, Lhd/p$b;

    .line 19
    .line 20
    iget-object v2, p1, Lhd/p$b;->a:Lhd/p$a;

    .line 21
    .line 22
    iget-object v3, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 23
    .line 24
    if-ne v2, v3, :cond_3

    .line 25
    .line 26
    iget-object v2, p1, Lhd/p$b;->b:Lhd/p$a;

    .line 27
    .line 28
    iget-object v3, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 29
    .line 30
    if-ne v2, v3, :cond_3

    .line 31
    .line 32
    iget-object v2, p1, Lhd/p$b;->c:Ljava/lang/Class;

    .line 33
    .line 34
    iget-object v3, p0, Lhd/p$b;->c:Ljava/lang/Class;

    .line 35
    .line 36
    if-ne v2, v3, :cond_3

    .line 37
    .line 38
    iget-object p1, p1, Lhd/p$b;->d:Ljava/lang/Class;

    .line 39
    .line 40
    iget-object p0, p0, Lhd/p$b;->d:Ljava/lang/Class;

    .line 41
    .line 42
    if-ne p1, p0, :cond_3

    .line 43
    .line 44
    return v0

    .line 45
    :cond_3
    return v1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    shl-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    iget-object p0, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 2
    .line 3
    iget-object v1, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 4
    .line 5
    if-ne v1, v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lhd/p$b;->c:Ljava/lang/Class;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lhd/p$b;->d:Ljava/lang/Class;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object p0, Lhd/p$b;->e:Lhd/p$b;

    .line 20
    .line 21
    :cond_0
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x50

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "JsonInclude.Value(value="

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lhd/p$b;->a:Lhd/p$a;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ",content="

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lhd/p$b;->b:Lhd/p$a;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, ".class"

    .line 29
    .line 30
    iget-object v2, p0, Lhd/p$b;->c:Ljava/lang/Class;

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const-string v3, ",valueFilter="

    .line 35
    .line 36
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-object p0, p0, Lhd/p$b;->d:Ljava/lang/Class;

    .line 50
    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    const-string v2, ",contentFilter="

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :cond_1
    const/16 p0, 0x29

    .line 69
    .line 70
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method
