.class public final LI/l1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/t;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(FF)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, LI/I;

    const v1, 0x3c23d70a    # 0.01f

    .line 5
    invoke-direct {v0, p1, p2, v1}, LI/I;-><init>(FFF)V

    .line 6
    iput-object v0, p0, LI/l1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ll0/C0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI/l1;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public get(I)LI/F;
    .locals 0

    .line 1
    iget-object p0, p0, LI/l1;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LI/I;

    .line 4
    .line 5
    return-object p0
.end method
