.class public final Lׅ/di;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/z31;


# instance fields
.field public B:Z

.field public final А:Ljava/io/Serializable;

.field public В:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lׅ/di;->А:Ljava/io/Serializable;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p2, p0, Lׅ/di;->В:I

    .line 3
    iput-object p1, p0, Lׅ/di;->А:Ljava/io/Serializable;

    .line 4
    iput-boolean p3, p0, Lׅ/di;->B:Z

    return-void
.end method


# virtual methods
.method public В(Ljava/lang/String;Ljava/lang/String;IZ)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/di;->А:Ljava/io/Serializable;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-boolean v1, p0, Lׅ/di;->B:Z

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    iget v1, p0, Lׅ/di;->В:I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v4, 0x0

    .line 25
    :goto_0
    add-int/2addr v3, v4

    .line 26
    add-int/lit8 v3, v3, 0x40

    .line 27
    .line 28
    add-int/2addr v3, v1

    .line 29
    iput v3, p0, Lׅ/di;->В:I

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/16 v3, 0x4e20

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    if-ge v1, v3, :cond_3

    .line 39
    .line 40
    iget v1, p0, Lׅ/di;->В:I

    .line 41
    .line 42
    const v3, 0xf4240

    .line 43
    .line 44
    .line 45
    if-le v1, v3, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    new-instance v1, Lׅ/y31;

    .line 49
    .line 50
    invoke-direct {v1, p1, p2, p3, p4}, Lׅ/y31;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    return v4

    .line 57
    :cond_3
    :goto_1
    iput-boolean v4, p0, Lׅ/di;->B:Z

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 60
    .line 61
    .line 62
    return v2
.end method
