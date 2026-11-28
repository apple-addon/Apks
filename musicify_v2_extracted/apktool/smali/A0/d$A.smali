.class public final LA0/d$A;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "A"
.end annotation


# static fields
.field public static final c:LA0/d$A;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA0/d$A;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v2}, LA0/d;-><init>(III)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LA0/d$A;->c:LA0/d$A;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    check-cast p0, Loi/a;

    .line 7
    .line 8
    iget-object p1, p4, LH0/o;->g:LB0/c;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
