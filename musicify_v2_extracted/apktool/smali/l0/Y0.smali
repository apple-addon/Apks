.class public final synthetic Ll0/Y0;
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
    iput-boolean p1, p0, Ll0/Y0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Ll0/Y0;->b:Ll0/b1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz1/c;

    .line 2
    .line 3
    iget-boolean v0, p0, Ll0/Y0;->a:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p0, p0, Ll0/Y0;->b:Ll0/b1;

    .line 10
    .line 11
    iget-object p0, p0, Ll0/b1;->Q:Ll0/m1;

    .line 12
    .line 13
    const/16 v0, 0xc

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {p0, p1, v2, v1, v0}, Ll0/m1;->h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
