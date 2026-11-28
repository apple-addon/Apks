.class public LRb/m$a;
.super LXb/r0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic d:LRb/m;


# direct methods
.method public constructor <init>(LRb/m;LRb/u$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRb/m$a;->d:LRb/m;

    .line 2
    .line 3
    invoke-direct {p0}, LXb/r0;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p2, LRb/u$g;->j:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, LXb/r0;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget p1, p2, LRb/u$g;->k:I

    .line 11
    .line 12
    iput p1, p0, LXb/r0;->b:I

    .line 13
    .line 14
    iget-object p1, p2, LRb/u$g;->l:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p1, p0, LXb/r0;->c:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method
