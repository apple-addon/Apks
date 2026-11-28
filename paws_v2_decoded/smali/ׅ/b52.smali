.class public final synthetic Lׅ/b52;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/wy1;


# instance fields
.field public final synthetic A:Lׅ/ob;

.field public final synthetic B:Lׅ/e52;

.field public final synthetic X:I


# direct methods
.method public synthetic constructor <init>(Lׅ/e52;Lׅ/ob;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/b52;->B:Lׅ/e52;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/b52;->A:Lׅ/ob;

    .line 7
    .line 8
    iput p3, p0, Lׅ/b52;->X:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final execute()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/b52;->B:Lׅ/e52;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/e52;->A:Lׅ/ls0;

    .line 4
    .line 5
    iget v1, p0, Lׅ/b52;->X:I

    .line 6
    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, Lׅ/b52;->A:Lׅ/ob;

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lׅ/ls0;->M(Lׅ/ob;IZ)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method
