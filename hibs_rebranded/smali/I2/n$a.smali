.class public LI2/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI2/n$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/n;-><init>(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LI2/n$c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI2/n;


# direct methods
.method public constructor <init>(LI2/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/n$a;->a:LI2/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/n$a;->a:LI2/n;

    .line 2
    .line 3
    add-int/lit8 v1, p1, 0x1

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LI2/n;->c(II)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b(Ljava/lang/Object;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "LI2/h;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/n$a;->a:LI2/n;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI2/n;->d(Ljava/lang/Object;)LI2/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
