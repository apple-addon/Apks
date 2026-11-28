.class public final Lle/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lle/y;


# direct methods
.method public constructor <init>(Lle/y;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lle/w;->a:I

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lle/w;->b:Lle/y;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lle/w;->b:Lle/y;

    .line 2
    .line 3
    iget p0, p0, Lle/w;->a:I

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lle/y;->b(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
