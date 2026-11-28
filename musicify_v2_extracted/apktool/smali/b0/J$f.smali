.class public final Lb0/J$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp0/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb0/J;->f(Lm0/q;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm0/q;


# direct methods
.method public constructor <init>(Lm0/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/J$f;->a:Lm0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object p0, p0, Lb0/J$f;->a:Lm0/q;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lm0/q;->p(ZZ)Lm0/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-wide v0, p0, Lm0/e;->b:J

    .line 10
    .line 11
    return-wide v0
.end method
