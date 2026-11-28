.class public LLb/q0;
.super LLb/O;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = -0x4d656b7ed5d3ea2eL


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "Operation is not supported with the negotiated capabilities"

    invoke-direct {p0, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    return-void
.end method
