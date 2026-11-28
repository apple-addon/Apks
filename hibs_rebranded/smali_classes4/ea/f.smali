.class public Lea/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LV9/a;
.end annotation


# instance fields
.field public final a:I

.field public final b:[J

.field public final c:[J


# direct methods
.method public constructor <init>(I[J[J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lea/f;->a:I

    .line 3
    iput-object p2, p0, Lea/f;->b:[J

    .line 4
    iput-object p3, p0, Lea/f;->c:[J

    return-void
.end method

.method public constructor <init>(J[J[J)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    long-to-int p2, p1

    .line 6
    iput p2, p0, Lea/f;->a:I

    .line 7
    iput-object p3, p0, Lea/f;->b:[J

    .line 8
    iput-object p4, p0, Lea/f;->c:[J

    return-void
.end method


# virtual methods
.method public a()[J
    .locals 1

    .line 1
    iget-object v0, p0, Lea/f;->b:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lea/f;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public c()[J
    .locals 1

    .line 1
    iget-object v0, p0, Lea/f;->c:[J

    .line 2
    .line 3
    return-object v0
.end method
