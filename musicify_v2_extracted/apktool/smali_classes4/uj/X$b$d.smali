.class public final Luj/X$b$d;
.super Luj/X$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Luj/X$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# static fields
.field public static final a:Luj/X$b$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Luj/X$b$d;

    .line 2
    .line 3
    invoke-direct {v0}, Luj/X$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luj/X$b$d;->a:Luj/X$b$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Luj/X;Lxj/f;)Lxj/g;
    .locals 0

    .line 1
    const-string p0, "state"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "type"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p1, Luj/X;->c:Lvj/b;

    .line 12
    .line 13
    invoke-interface {p0, p2}, Lxj/m;->U(Lxj/f;)Luj/H;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
