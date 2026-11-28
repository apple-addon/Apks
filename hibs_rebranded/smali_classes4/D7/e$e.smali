.class public LD7/e$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public a:[Ljava/io/FileInputStream;

.field public b:[J


# direct methods
.method public constructor <init>([Ljava/io/FileInputStream;[J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD7/e$e;->a:[Ljava/io/FileInputStream;

    .line 5
    .line 6
    iput-object p2, p0, LD7/e$e;->b:[J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LD7/e$e;->a:[Ljava/io/FileInputStream;

    .line 2
    .line 3
    invoke-static {v0}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(I)J
    .locals 3

    .line 1
    iget-object v0, p0, LD7/e$e;->b:[J

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method
