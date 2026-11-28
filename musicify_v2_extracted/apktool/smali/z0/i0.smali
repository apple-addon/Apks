.class public final Lz0/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/I1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lz0/I1<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lai/t;


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lz0/i0;->a:Lai/t;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lz0/J0;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/J0;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/i0;->a:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
