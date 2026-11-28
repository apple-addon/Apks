.class public final Lf/d$d;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf/d;->a(ZLoi/a;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf/d$d;->d:Lz0/t0;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Le/t;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    iget-object p0, p0, Lf/d$d;->d:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loi/a;

    .line 8
    .line 9
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method
