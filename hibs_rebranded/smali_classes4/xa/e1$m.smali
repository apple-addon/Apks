.class public final Lxa/e1$m;
.super Lxa/e1$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "m"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/e1$a<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x51dae9f17ccbb88eL


# instance fields
.field public final d:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lxa/e1$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lxa/e1$m;->d:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public o()V
    .locals 2

    .line 1
    iget v0, p0, Lxa/e1$a;->b:I

    .line 2
    .line 3
    iget v1, p0, Lxa/e1$m;->d:I

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lxa/e1$a;->k()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
