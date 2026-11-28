.class public final LD3/b$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:[Ljava/lang/String;

.field public final d:[LD3/b$a;


# direct methods
.method public constructor <init>(II[Ljava/lang/String;[LD3/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LD3/b$b;->a:I

    .line 3
    iput p2, p0, LD3/b$b;->b:I

    .line 4
    iput-object p3, p0, LD3/b$b;->c:[Ljava/lang/String;

    .line 5
    iput-object p4, p0, LD3/b$b;->d:[LD3/b$a;

    return-void
.end method

.method public constructor <init>(LD3/b;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    invoke-static {p1}, LD3/b;->f(LD3/b;)I

    move-result v0

    iput v0, p0, LD3/b$b;->a:I

    .line 8
    invoke-static {p1}, LD3/b;->g(LD3/b;)I

    move-result v0

    iput v0, p0, LD3/b$b;->b:I

    .line 9
    invoke-static {p1}, LD3/b;->h(LD3/b;)[Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LD3/b$b;->c:[Ljava/lang/String;

    .line 10
    invoke-static {p1}, LD3/b;->i(LD3/b;)[LD3/b$a;

    move-result-object p1

    iput-object p1, p0, LD3/b$b;->d:[LD3/b$a;

    return-void
.end method

.method public static a(I)LD3/b$b;
    .locals 3

    .line 1
    new-instance v0, LD3/b$b;

    .line 2
    .line 3
    new-array v1, p0, [Ljava/lang/String;

    .line 4
    .line 5
    shr-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    new-array p0, p0, [LD3/b$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v2, v2, v1, p0}, LD3/b$b;-><init>(II[Ljava/lang/String;[LD3/b$a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
