.class public Ld9/d$b;
.super Lc9/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld9/d;->P2(IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:Ld9/d;


# direct methods
.method public varargs constructor <init>(Ld9/d;Ljava/lang/String;[Ljava/lang/Object;IJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/d$b;->d:Ld9/d;

    .line 2
    .line 3
    iput p4, p0, Ld9/d$b;->b:I

    .line 4
    .line 5
    iput-wide p5, p0, Ld9/d$b;->c:J

    .line 6
    .line 7
    invoke-direct {p0, p2, p3}, Lc9/f;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ld9/d$b;->d:Ld9/d;

    .line 2
    .line 3
    iget-object v0, v0, Ld9/d;->u:Ld9/c;

    .line 4
    .line 5
    iget v1, p0, Ld9/d$b;->b:I

    .line 6
    .line 7
    iget-wide v2, p0, Ld9/d$b;->c:J

    .line 8
    .line 9
    invoke-interface {v0, v1, v2, v3}, Ld9/c;->windowUpdate(IJ)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    :catch_0
    return-void
.end method
