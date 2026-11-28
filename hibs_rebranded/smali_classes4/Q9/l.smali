.class public LQ9/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ9/q;


# instance fields
.field public final a:LQ9/k;


# direct methods
.method public constructor <init>(LN9/z;Ljava/security/Key;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LQ9/k;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LQ9/k;-><init>(LN9/z;Ljava/security/Key;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LQ9/l;->a:LQ9/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b([B[B)Z
    .locals 1

    .line 1
    iget-object v0, p0, LQ9/l;->a:LQ9/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQ9/k;->a([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1, p2}, Ljava/security/MessageDigest;->isEqual([B[B)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
