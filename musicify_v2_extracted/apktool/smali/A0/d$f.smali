.class public final LA0/d$f;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# static fields
.field public static final c:LA0/d$f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA0/d$f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    invoke-direct {v0, v1, v1, v2}, LA0/d;-><init>(III)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LA0/d$f;->c:LA0/d$f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 0

    .line 1
    iget p0, p3, Lz0/o1;->t:I

    .line 2
    .line 3
    new-instance p1, Lz0/t;

    .line 4
    .line 5
    invoke-direct {p1, p4, p3}, Lz0/t;-><init>(LH0/o;Lz0/o1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p3, p0, p1}, Lz0/o1;->n(ILoi/p;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
