.class public Lj6/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static c:I = 0x1

.field public static d:I = 0x2

.field public static e:I = 0x3


# instance fields
.field public a:Ljava/lang/Object;

.field public b:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj6/j;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput p2, p0, Lj6/j;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lj6/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lj6/j;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj6/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lj6/j;->b:I

    .line 2
    .line 3
    return-void
.end method
