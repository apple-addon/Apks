.class public final LQ2/b$b;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ2/b;-><init>(LQ2/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:LQ2/c;


# direct methods
.method public constructor <init>(LQ2/c;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LQ2/b$b;->b:LQ2/c;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final W0(Ljava/lang/Object;)F
    .locals 0

    .line 1
    iget-object p0, p0, LQ2/b$b;->b:LQ2/c;

    .line 2
    .line 3
    iget p0, p0, LQ2/c;->a:F

    .line 4
    .line 5
    return p0
.end method

.method public final e1(Ljava/lang/Object;F)V
    .locals 0

    .line 1
    iget-object p0, p0, LQ2/b$b;->b:LQ2/c;

    .line 2
    .line 3
    iput p2, p0, LQ2/c;->a:F

    .line 4
    .line 5
    return-void
.end method
