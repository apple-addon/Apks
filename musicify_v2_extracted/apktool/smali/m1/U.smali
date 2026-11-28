.class public final Lm1/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/M0$a;


# instance fields
.field public final synthetic a:Lm1/P;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lm1/P;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/U;->a:Lm1/P;

    .line 5
    .line 6
    iput-object p2, p0, Lm1/U;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final apply()Lm1/M0$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lm1/U;->a:Lm1/P;

    .line 2
    .line 3
    iget-object p0, p0, Lm1/U;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lm1/P;->f(Ljava/lang/Object;)Lm1/M0$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final b(LW/C0;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final cancel()V
    .locals 0

    .line 1
    return-void
.end method
