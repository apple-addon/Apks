.class public LO2/e$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LO2/l;Z)LO2/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "LO2/l<",
            "TR;>;Z)",
            "LO2/i<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LO2/i;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LO2/i;-><init>(LO2/l;Z)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
