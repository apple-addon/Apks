.class public LO3/B$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO3/B$m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO3/B;->n()LO3/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LO3/B$m<",
        "LO3/z;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO3/B;


# direct methods
.method public constructor <init>(LO3/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO3/B$i;->a:LO3/B;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LO3/h;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/B$i;->b(LO3/h;)LO3/z;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(LO3/h;)LO3/z;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/B$i;->a:LO3/B;

    .line 2
    .line 3
    iget-object v0, v0, LO3/B;->d:LG3/b;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LG3/b;->I(LO3/a;)LO3/z;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, LO3/B$i;->a:LO3/B;

    .line 12
    .line 13
    iget-object v1, v1, LO3/B;->d:LG3/b;

    .line 14
    .line 15
    invoke-virtual {v1, p1, v0}, LG3/b;->K(LO3/a;LO3/z;)LO3/z;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    return-object v0
.end method
