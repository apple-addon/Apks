.class public final Lb0/J$d;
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
    iput-object p1, p0, Lb0/J$d;->a:Lm0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object p0, p0, Lb0/J$d;->a:Lm0/q;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0, v0}, Lm0/q;->p(ZZ)Lm0/e;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    iget-wide v0, p0, Lm0/e;->b:J

    .line 9
    .line 10
    return-wide v0
.end method
