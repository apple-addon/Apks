.class public final synthetic Ll0/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ll0/b1;


# direct methods
.method public synthetic constructor <init>(ZLl0/b1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ll0/X0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Ll0/X0;->b:Ll0/b1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz1/c;

    .line 2
    .line 3
    iget-boolean v0, p0, Ll0/X0;->a:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p0, p0, Ll0/X0;->b:Ll0/b1;

    .line 10
    .line 11
    iget-object p0, p0, Ll0/b1;->Q:Ll0/m1;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ll0/m1;->g(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
