.class public Ll9/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll9/m;


# static fields
.field public static final c:[C


# instance fields
.field public a:I

.field public b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ll9/s;->c:[C

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 2
        0x52s
        0x46s
        0x43s
        0x38s
        0x32s
        0x32s
        0x2es
        0x53s
        0x49s
        0x5as
        0x45s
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
    iput v0, p0, Ll9/s;->a:I

    .line 9
    .line 10
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lj9/m;->w()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Ll9/s;->b:I

    .line 18
    .line 19
    return-void
.end method
