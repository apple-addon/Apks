.class public final synthetic LX/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;


# direct methods
.method public synthetic constructor <init>(ILoi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LX/W;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LX/W;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LX/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, LX/W;->b:Loi/a;

    .line 5
    .line 6
    iget p0, p0, LX/W;->a:I

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LX/d;-><init>(IFLoi/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
