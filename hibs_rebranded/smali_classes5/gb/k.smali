.class public Lgb/k;
.super Lgb/l$c;
.source "SourceFile"


# instance fields
.field public d:Z


# direct methods
.method public constructor <init>(Lgb/l$c;Z)V
    .locals 1

    .line 3
    invoke-direct {p0}, Lgb/l$c;-><init>()V

    .line 4
    iget-short v0, p1, Lgb/l$c;->a:S

    iput-short v0, p0, Lgb/l$c;->a:S

    .line 5
    iget-short v0, p1, Lgb/l$c;->b:S

    iput-short v0, p0, Lgb/l$c;->b:S

    .line 6
    iget-object p1, p1, Lgb/l$c;->c:[S

    iput-object p1, p0, Lgb/l$c;->c:[S

    .line 7
    iput-boolean p2, p0, Lgb/k;->d:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 5

    .line 8
    invoke-direct {p0}, Lgb/l$c;-><init>()V

    .line 9
    iput-boolean p2, p0, Lgb/k;->d:Z

    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    add-int v1, v0, p2

    mul-int/lit8 v2, v1, 0x2

    int-to-short v2, v2

    .line 11
    iput-short v2, p0, Lgb/l$c;->b:S

    iput-short v2, p0, Lgb/l$c;->a:S

    .line 12
    new-array v1, v1, [S

    iput-object v1, p0, Lgb/l$c;->c:[S

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    .line 13
    iget-object v3, p0, Lgb/l$c;->c:[S

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    int-to-short v4, v4

    aput-short v4, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    .line 14
    iget-object p1, p0, Lgb/l$c;->c:[S

    aput-short v1, p1, v2

    :cond_1
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgb/l$c;-><init>()V

    .line 2
    iput-boolean p1, p0, Lgb/k;->d:Z

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-short v0, p0, Lgb/l$c;->a:S

    .line 2
    .line 3
    div-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iget-boolean v1, p0, Lgb/k;->d:Z

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    new-array v1, v0, [C

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v0, :cond_0

    .line 13
    .line 14
    iget-object v4, p0, Lgb/l$c;->c:[S

    .line 15
    .line 16
    aget-short v4, v4, v3

    .line 17
    .line 18
    int-to-char v4, v4

    .line 19
    aput-char v4, v1, v3

    .line 20
    .line 21
    add-int/lit8 v3, v3, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v3, Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {v3, v1, v2, v0}, Ljava/lang/String;-><init>([CII)V

    .line 27
    .line 28
    .line 29
    return-object v3
.end method
