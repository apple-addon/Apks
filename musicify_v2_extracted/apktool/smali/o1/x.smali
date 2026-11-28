.class public final Lo1/x;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lo1/E;

.field public final b:Lz0/C0;


# direct methods
.method public constructor <init>(Lo1/E;Lm1/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/x;->a:Lo1/E;

    .line 5
    .line 6
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lo1/x;->b:Lz0/C0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lm1/a0;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/x;->b:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/a0;

    .line 8
    .line 9
    return-object p0
.end method
