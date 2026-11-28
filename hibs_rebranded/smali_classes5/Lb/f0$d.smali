.class public LLb/f0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/security/PrivilegedExceptionAction;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LLb/f0;->t0(LLb/h0;Ljava/lang/String;Lpb/c;Lpb/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/security/PrivilegedExceptionAction<",
        "[B>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LLb/G;

.field public final synthetic b:[B

.field public final synthetic c:LLb/f0;


# direct methods
.method public constructor <init>(LLb/f0;LLb/G;[B)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/f0$d;->c:LLb/f0;

    .line 2
    .line 3
    iput-object p2, p0, LLb/f0$d;->a:LLb/G;

    .line 4
    .line 5
    iput-object p3, p0, LLb/f0$d;->b:[B

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/f0$d;->a:LLb/G;

    .line 2
    .line 3
    iget-object v1, p0, LLb/f0$d;->b:[B

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    array-length v3, v1

    .line 11
    :goto_0
    invoke-interface {v0, v1, v2, v3}, LLb/G;->k([BII)[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic run()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/f0$d;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
