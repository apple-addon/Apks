.class public final Lz3/F$a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/F$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:[I


# instance fields
.field public final a:Lz3/q$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x23

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lz3/F$a$a;->b:[I

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x1f
        0x14
        0x15
        0x16
        0x17
        0x18
        0x19
        0x21
        0x1a
        0x22
        0x23
        0x1b
        0x1c
        0x1d
        0x1e
        0x20
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lz3/q$a;

    invoke-direct {v0}, Lz3/q$a;-><init>()V

    iput-object v0, p0, Lz3/F$a$a;->a:Lz3/q$a;

    return-void
.end method

.method public constructor <init>(Lz3/F$a;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lz3/q$a;

    invoke-direct {v0}, Lz3/q$a;-><init>()V

    iput-object v0, p0, Lz3/F$a$a;->a:Lz3/q$a;

    .line 5
    iget-object p0, p1, Lz3/F$a;->a:Lz3/q;

    .line 6
    invoke-virtual {v0, p0}, Lz3/q$a;->b(Lz3/q;)V

    return-void
.end method


# virtual methods
.method public final a(IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/F$a$a;->a:Lz3/q$a;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz3/q$a;->a(I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final b()Lz3/F$a;
    .locals 1

    .line 1
    new-instance v0, Lz3/F$a;

    .line 2
    .line 3
    iget-object p0, p0, Lz3/F$a$a;->a:Lz3/q$a;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz3/q$a;->d()Lz3/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final c(IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/F$a$a;->a:Lz3/q$a;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-boolean p2, p0, Lz3/q$a;->b:Z

    .line 6
    .line 7
    xor-int/lit8 p2, p2, 0x1

    .line 8
    .line 9
    invoke-static {p2}, LF3/m;->y(Z)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lz3/q$a;->a:Landroid/util/SparseBooleanArray;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    return-void
.end method
