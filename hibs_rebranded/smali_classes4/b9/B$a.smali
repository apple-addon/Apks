.class public final Lb9/B$a;
.super Lb9/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/B;->k(Lb9/u;JLokio/BufferedSource;)Lb9/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb9/u;

.field public final synthetic c:J

.field public final synthetic d:Lokio/BufferedSource;


# direct methods
.method public constructor <init>(Lb9/u;JLokio/BufferedSource;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/B$a;->b:Lb9/u;

    .line 2
    .line 3
    iput-wide p2, p0, Lb9/B$a;->c:J

    .line 4
    .line 5
    iput-object p4, p0, Lb9/B$a;->d:Lokio/BufferedSource;

    .line 6
    .line 7
    invoke-direct {p0}, Lb9/B;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lb9/B$a;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public j()Lb9/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/B$a;->b:Lb9/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Lokio/BufferedSource;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/B$a;->d:Lokio/BufferedSource;

    .line 2
    .line 3
    return-object v0
.end method
