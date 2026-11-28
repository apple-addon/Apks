.class public Ll9/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll9/m;


# static fields
.field public static final e:[C


# instance fields
.field public a:I

.field public b:Lj9/e;

.field public c:Ljava/lang/String;

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll9/c;->e:[C

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 2
        0x42s
        0x4fs
        0x44s
        0x59s
    .end array-data
.end method

.method public constructor <init>(Ll9/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ll9/c;->d:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Ll9/c;->a:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/16 v1, 0x5d

    .line 21
    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/16 v1, 0x3c

    .line 29
    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Lj9/m;->w()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, Ll9/c;->d:I

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-virtual {p1, v0}, Lj9/m;->B(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p1}, Lj9/m;->t()Lj9/e;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Ll9/c;->b:Lj9/e;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    if-eqz v0, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    new-instance p1, Lj9/j;

    .line 53
    .line 54
    const-string v0, "BODY parse error: missing ``]\'\' at section end"

    .line 55
    .line 56
    invoke-direct {p1, v0}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1
.end method


# virtual methods
.method public a()Lj9/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/c;->b:Lj9/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/io/ByteArrayInputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/c;->b:Lj9/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lj9/e;->g()Ljava/io/ByteArrayInputStream;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method
