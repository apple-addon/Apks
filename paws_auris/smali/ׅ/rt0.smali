.class public final synthetic Lׅ/rt0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/nk0;


# instance fields
.field public final synthetic A:Lׅ/hu0;

.field public final synthetic B:Lׅ/ft0;


# direct methods
.method public synthetic constructor <init>(Lׅ/ft0;Lׅ/hu0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rt0;->B:Lׅ/ft0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/rt0;->A:Lׅ/hu0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final В(Lׅ/qk0;Lׅ/ik0;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/rt0;->B:Lׅ/ft0;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lׅ/ik0;->ON_DESTROY:Lׅ/ik0;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    iget-object p2, p0, Lׅ/rt0;->A:Lׅ/hu0;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lׅ/ft0;->v(Lׅ/hu0;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
