.class public Ll9/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll9/m;


# static fields
.field public static final c:[C


# instance fields
.field public a:I

.field public b:Lj9/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Ll9/r;->c:[C

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 2
        0x52s
        0x46s
        0x43s
        0x38s
        0x32s
        0x32s
    .end array-data
.end method

.method public constructor <init>(Ll9/g;)V
    .locals 1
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
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Ll9/r;->a:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lj9/m;->t()Lj9/e;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Ll9/r;->b:Lj9/e;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public a()Lj9/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/r;->b:Lj9/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/io/ByteArrayInputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/r;->b:Lj9/e;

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
