.class public final Lru/rustore/sdk/pay/internal/kj$d;
.super Lru/rustore/sdk/pay/internal/kj;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/pay/internal/kj;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Z

.field public final b:Lru/rustore/sdk/pay/internal/ej$b$b;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:Lru/rustore/sdk/pay/internal/nt;


# direct methods
.method public constructor <init>(ZLru/rustore/sdk/pay/internal/ej$b$b;Ljava/lang/String;ZLru/rustore/sdk/pay/internal/nt;)V
    .locals 1

    .line 1
    const-string v0, "failureResult"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bankName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-boolean p1, p0, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 17
    .line 18
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/kj$d;->c:Ljava/lang/String;

    .line 19
    .line 20
    iput-boolean p4, p0, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 21
    .line 22
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/kj$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lru/rustore/sdk/pay/internal/kj$d;

    .line 12
    .line 13
    iget-boolean v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 21
    .line 22
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->c:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/kj$d;->c:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-boolean v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 45
    .line 46
    if-eq v1, v3, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 50
    .line 51
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 52
    .line 53
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x4cf

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 v0, 0x4d5

    .line 9
    .line 10
    :goto_0
    const/16 v1, 0x1f

    .line 11
    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 15
    .line 16
    invoke-virtual {v2}, Lru/rustore/sdk/pay/internal/ej$b$b;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    add-int/2addr v2, v0

    .line 21
    mul-int/lit8 v2, v2, 0x1f

    .line 22
    .line 23
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/kj$d;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v0, v2, v1}, Lru/rustore/sdk/pay/internal/a2;->a(Ljava/lang/String;II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-boolean v2, p0, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 30
    .line 31
    invoke-static {v2, v0, v1}, Lru/rustore/sdk/pay/internal/ip;->a(ZII)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/nt;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    :goto_1
    add-int/2addr v0, v1

    .line 46
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ProductBankAppError(sandboxEnabled="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", failureResult="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->b:Lru/rustore/sdk/pay/internal/ej$b$b;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", bankName="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->c:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", whiteLabelEnabled="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->d:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", user="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kj$d;->e:Lru/rustore/sdk/pay/internal/nt;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const/16 v1, 0x29

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    return-object v0
.end method
