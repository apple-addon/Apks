.class public final LI/O$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/D1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;",
        "Lz0/D1<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Number;

.field public b:Ljava/lang/Number;

.field public final c:LI/T0;

.field public final d:Lz0/C0;

.field public e:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field public f:LI/w0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/w0<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field public g:Z

.field public h:Z

.field public j:J

.field public final synthetic k:LI/O;


# direct methods
.method public constructor <init>(LI/O;Ljava/lang/Number;Ljava/lang/Number;LI/T0;LI/M;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/O$a;->k:LI/O;

    .line 5
    .line 6
    iput-object p2, p0, LI/O$a;->a:Ljava/lang/Number;

    .line 7
    .line 8
    iput-object p3, p0, LI/O$a;->b:Ljava/lang/Number;

    .line 9
    .line 10
    iput-object p4, p0, LI/O$a;->c:LI/T0;

    .line 11
    .line 12
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LI/O$a;->d:Lz0/C0;

    .line 17
    .line 18
    iput-object p5, p0, LI/O$a;->e:LI/l;

    .line 19
    .line 20
    new-instance v0, LI/w0;

    .line 21
    .line 22
    iget-object v3, p0, LI/O$a;->a:Ljava/lang/Number;

    .line 23
    .line 24
    iget-object v4, p0, LI/O$a;->b:Ljava/lang/Number;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v2, p4

    .line 28
    move-object v1, p5

    .line 29
    invoke-direct/range {v0 .. v5}, LI/w0;-><init>(LI/l;LI/S0;Ljava/lang/Object;Ljava/lang/Object;LI/s;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LI/O$a;->f:LI/w0;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/O$a;->d:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
