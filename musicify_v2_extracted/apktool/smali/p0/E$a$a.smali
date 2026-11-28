.class public final Lp0/E$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp0/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/E$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final a:Lp0/E$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp0/E$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp0/E$a$a;->a:Lp0/E$a$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lp0/B;I)J
    .locals 0

    .line 1
    iget-object p0, p1, Lp0/B;->d:Lz1/Q;

    .line 2
    .line 3
    iget-object p0, p0, Lz1/Q;->a:Lz1/P;

    .line 4
    .line 5
    iget-object p0, p0, Lz1/P;->a:Lz1/c;

    .line 6
    .line 7
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p2, p0}, Lni/a;->e(ILjava/lang/CharSequence;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p2, p0}, Lni/a;->d(ILjava/lang/CharSequence;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p1, p0}, LNj/u0;->d(II)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    return-wide p0
.end method
