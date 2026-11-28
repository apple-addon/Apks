.class public final Lge/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lge/J;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(Lge/I;Lge/J;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lge/F;->a:Lge/J;

    .line 5
    .line 6
    iput p3, p0, Lge/F;->b:I

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lge/F;->a:Lge/J;

    .line 2
    .line 3
    iget p0, p0, Lge/F;->b:I

    .line 4
    .line 5
    iget-object v0, v0, Lge/J;->h0:Lce/W;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lce/W;->onApplicationDisconnected(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
