.class public final Lxa/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method public constructor <init>(Lja/l;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/b;->a:Lja/l;

    .line 5
    .line 6
    iput p2, p0, Lxa/b;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/b$a;

    .line 2
    .line 3
    iget v1, p0, Lxa/b;->b:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lxa/b$a;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lxa/b;->a:Lja/l;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lja/l;->d6(Lja/q;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
