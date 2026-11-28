.class public LLb/f0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/security/PrivilegedExceptionAction;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LLb/f0;->e(LLb/h0;Ljava/lang/String;LBb/f;ZLjavax/security/auth/Subject;)LLb/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/security/PrivilegedExceptionAction<",
        "LLb/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LBb/f;

.field public final synthetic d:Z

.field public final synthetic e:LLb/f0;


# direct methods
.method public constructor <init>(LLb/f0;Ljava/lang/String;Ljava/lang/String;LBb/f;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/f0$b;->e:LLb/f0;

    .line 2
    .line 3
    iput-object p2, p0, LLb/f0$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LLb/f0$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LLb/f0$b;->c:LBb/f;

    .line 8
    .line 9
    iput-boolean p5, p0, LLb/f0$b;->d:Z

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()LLb/G;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/f0$b;->e:LLb/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/f0;->g()LLb/b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v0, p0, LLb/f0$b;->e:LLb/f0;

    .line 8
    .line 9
    invoke-virtual {v0}, LLb/f0;->getContext()Ldb/d;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, p0, LLb/f0$b;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v4, p0, LLb/f0$b;->b:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p0, LLb/f0$b;->c:LBb/f;

    .line 18
    .line 19
    invoke-virtual {v0}, LBb/f;->k1()[B

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    iget-boolean v6, p0, LLb/f0$b;->d:Z

    .line 24
    .line 25
    invoke-interface/range {v1 .. v6}, LLb/b;->X(Ldb/d;Ljava/lang/String;Ljava/lang/String;[BZ)LLb/G;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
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
    invoke-virtual {p0}, LLb/f0$b;->a()LLb/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
