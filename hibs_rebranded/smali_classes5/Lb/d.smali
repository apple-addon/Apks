.class public LLb/d;
.super LLb/O;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x14a192c6891928d6L


# instance fields
.field public final e:Ldb/l;


# direct methods
.method public constructor <init>(Ldb/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LLb/O;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LLb/d;->e:Ldb/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public g()Ldb/l;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/d;->e:Ldb/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/d;->e:Ldb/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
