.class public final LA0/d$k;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# static fields
.field public static final c:LA0/d$k;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LA0/d$k;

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
    sput-object v0, LA0/d$k;->c:LA0/d$k;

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
    invoke-static {p3, p2, p0}, Lk8/V;->c(Lz0/o1;Lz0/c;I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p3}, Lz0/o1;->j()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
