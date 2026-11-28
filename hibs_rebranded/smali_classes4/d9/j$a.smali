.class public final Ld9/j$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:[Ld9/j$a;

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x100

    .line 2
    new-array v0, v0, [Ld9/j$a;

    iput-object v0, p0, Ld9/j$a;->a:[Ld9/j$a;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Ld9/j$a;->b:I

    .line 4
    iput v0, p0, Ld9/j$a;->c:I

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Ld9/j$a;->a:[Ld9/j$a;

    .line 7
    iput p1, p0, Ld9/j$a;->b:I

    and-int/lit8 p1, p2, 0x7

    if-nez p1, :cond_0

    const/16 p1, 0x8

    .line 8
    :cond_0
    iput p1, p0, Ld9/j$a;->c:I

    return-void
.end method

.method public static synthetic a(Ld9/j$a;)[Ld9/j$a;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/j$a;->a:[Ld9/j$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Ld9/j$a;)I
    .locals 0

    .line 1
    iget p0, p0, Ld9/j$a;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Ld9/j$a;)I
    .locals 0

    .line 1
    iget p0, p0, Ld9/j$a;->c:I

    .line 2
    .line 3
    return p0
.end method
