.class public Lba/X;
.super Lba/Q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lba/Q<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lda/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lda/a<",
            "TT;*>;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method public constructor <init>(Lda/a;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lda/a<",
            "TT;*>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lba/Q;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lba/X;->a:Lda/a;

    .line 5
    .line 6
    iput p2, p0, Lba/X;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lba/Q;->a(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lba/Q;->b(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Lio/objectbox/query/QueryBuilder;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lba/X;->a:Lda/a;

    .line 2
    .line 3
    iget v1, p0, Lba/X;->b:I

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Lio/objectbox/query/QueryBuilder;->D0(Lda/a;I)Lio/objectbox/query/QueryBuilder;

    .line 6
    .line 7
    .line 8
    return-void
.end method
