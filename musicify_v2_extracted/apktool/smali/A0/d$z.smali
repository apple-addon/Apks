.class public final LA0/d$z;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "z"
.end annotation


# static fields
.field public static final c:LA0/d$z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA0/d$z;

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
    sput-object v0, LA0/d$z;->c:LA0/d$z;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 0

    .line 1
    iget p0, p3, Lz0/o1;->n:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p0, "Cannot reset when inserting"

    .line 7
    .line 8
    invoke-static {p0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {p3}, Lz0/o1;->I()V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    iput p0, p3, Lz0/o1;->t:I

    .line 16
    .line 17
    invoke-virtual {p3}, Lz0/o1;->o()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget p2, p3, Lz0/o1;->h:I

    .line 22
    .line 23
    sub-int/2addr p1, p2

    .line 24
    iput p1, p3, Lz0/o1;->u:I

    .line 25
    .line 26
    iput p0, p3, Lz0/o1;->i:I

    .line 27
    .line 28
    iput p0, p3, Lz0/o1;->j:I

    .line 29
    .line 30
    iput p0, p3, Lz0/o1;->o:I

    .line 31
    .line 32
    return-void
.end method
