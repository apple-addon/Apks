.class public final Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:Ljava/lang/Boolean;

.field public final g:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 8

    .line 10
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 11
    const-string v1, ""

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;-><init>(Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/Boolean;Ljava/lang/Integer;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/Boolean;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;",
            ">;ZZZ",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->c:Z

    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 7
    iput-boolean p5, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->f:Ljava/lang/Boolean;

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    return-void
.end method

.method public static a(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/Boolean;Ljava/lang/Integer;I)Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;
    .locals 8

    .line 1
    and-int/lit8 v0, p7, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p7, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object p2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 13
    .line 14
    :cond_1
    move-object v2, p2

    .line 15
    and-int/lit8 p1, p7, 0x4

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-boolean p3, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->c:Z

    .line 20
    .line 21
    :cond_2
    move v3, p3

    .line 22
    and-int/lit8 p1, p7, 0x8

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-boolean p4, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 27
    .line 28
    :cond_3
    move v4, p4

    .line 29
    and-int/lit8 p1, p7, 0x10

    .line 30
    .line 31
    if-eqz p1, :cond_4

    .line 32
    .line 33
    iget-boolean p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 34
    .line 35
    :goto_0
    move v5, p1

    .line 36
    goto :goto_1

    .line 37
    :cond_4
    const/4 p1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    and-int/lit8 p1, p7, 0x20

    .line 40
    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    iget-object p5, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->f:Ljava/lang/Boolean;

    .line 44
    .line 45
    :cond_5
    move-object v6, p5

    .line 46
    and-int/lit8 p1, p7, 0x40

    .line 47
    .line 48
    if-eqz p1, :cond_6

    .line 49
    .line 50
    iget-object p6, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    .line 51
    .line 52
    :cond_6
    move-object v7, p6

    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    const-string p0, "searchTerm"

    .line 57
    .line 58
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string p0, "contacts"

    .line 62
    .line 63
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 67
    .line 68
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;-><init>(Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/Boolean;Ljava/lang/Integer;)V

    .line 69
    .line 70
    .line 71
    return-object v0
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
    instance-of v1, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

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
    check-cast p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->c:Z

    .line 36
    .line 37
    iget-boolean v3, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->c:Z

    .line 38
    .line 39
    if-eq v1, v3, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 45
    .line 46
    if-eq v1, v3, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 50
    .line 51
    iget-boolean v3, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 52
    .line 53
    if-eq v1, v3, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->f:Ljava/lang/Boolean;

    .line 57
    .line 58
    iget-object v3, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->f:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    .line 68
    .line 69
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-nez p0, :cond_8

    .line 76
    .line 77
    return v2

    .line 78
    :cond_8
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/i;->d(IILjava/util/List;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->c:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-boolean v2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-boolean v2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v2, 0x0

    .line 35
    iget-object v3, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->f:Ljava/lang/Boolean;

    .line 36
    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    move v3, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    :goto_0
    add-int/2addr v0, v3

    .line 46
    mul-int/2addr v0, v1

    .line 47
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    .line 48
    .line 49
    if-nez p0, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    :goto_1
    add-int/2addr v0, v2

    .line 57
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ContactsUiState(searchTerm="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", contacts="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->b:Ljava/util/List;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", hasContactsPermission="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->c:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", isSearching="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->d:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isContactsPermissionResolved="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->e:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", isRestrictedAccount="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->f:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", remainingMemberSlots="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->g:Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p0, ")"

    .line 74
    .line 75
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0
.end method
