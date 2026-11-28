.class public abstract LAj/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAj/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAj/y$a;,
        LAj/y$b;,
        LAj/y$c;
    }
.end annotation


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LBi/m;",
            "Luj/z;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAj/y;->a:Loi/l;

    .line 5
    .line 6
    const-string p2, "must return "

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LAj/y;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LPi/e;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LAj/f$a;->a(LAj/f;LPi/e;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final b(LPi/e;)Z
    .locals 1

    .line 1
    iget-object v0, p1, LHi/D;->g:Luj/z;

    .line 2
    .line 3
    iget-object p0, p0, LAj/y;->a:Loi/l;

    .line 4
    .line 5
    invoke-static {p1}, Lkj/d;->e(LEi/k;)LBi/m;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LAj/y;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
