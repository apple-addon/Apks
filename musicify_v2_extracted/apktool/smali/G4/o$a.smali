.class public final LG4/o$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG4/o$a$a;
    }
.end annotation


# instance fields
.field public final a:LZ3/M;

.field public final b:Z

.field public final c:Z

.field public final d:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LD3/g$m;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LD3/g$l;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LD3/i;

.field public g:[B

.field public h:I

.field public i:I

.field public j:J

.field public k:Z

.field public l:J

.field public m:LG4/o$a$a;

.field public n:LG4/o$a$a;

.field public o:Z

.field public p:J

.field public q:J

.field public r:Z

.field public s:Z


# direct methods
.method public constructor <init>(LZ3/M;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG4/o$a;->a:LZ3/M;

    .line 5
    .line 6
    iput-boolean p2, p0, LG4/o$a;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, LG4/o$a;->c:Z

    .line 9
    .line 10
    new-instance p1, Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LG4/o$a;->d:Landroid/util/SparseArray;

    .line 16
    .line 17
    new-instance p1, Landroid/util/SparseArray;

    .line 18
    .line 19
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LG4/o$a;->e:Landroid/util/SparseArray;

    .line 23
    .line 24
    new-instance p1, LG4/o$a$a;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LG4/o$a;->m:LG4/o$a$a;

    .line 30
    .line 31
    new-instance p1, LG4/o$a$a;

    .line 32
    .line 33
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LG4/o$a;->n:LG4/o$a$a;

    .line 37
    .line 38
    const/16 p1, 0x80

    .line 39
    .line 40
    new-array p1, p1, [B

    .line 41
    .line 42
    iput-object p1, p0, LG4/o$a;->g:[B

    .line 43
    .line 44
    new-instance p2, LD3/i;

    .line 45
    .line 46
    const/4 p3, 0x0

    .line 47
    invoke-direct {p2, p1, p3, p3}, LD3/i;-><init>([BII)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p0, LG4/o$a;->f:LD3/i;

    .line 51
    .line 52
    iput-boolean p3, p0, LG4/o$a;->k:Z

    .line 53
    .line 54
    iput-boolean p3, p0, LG4/o$a;->o:Z

    .line 55
    .line 56
    iget-object p0, p0, LG4/o$a;->n:LG4/o$a$a;

    .line 57
    .line 58
    iput-boolean p3, p0, LG4/o$a$a;->b:Z

    .line 59
    .line 60
    iput-boolean p3, p0, LG4/o$a$a;->a:Z

    .line 61
    .line 62
    return-void
.end method
