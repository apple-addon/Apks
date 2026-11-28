.class public final LJ4/q$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final d:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "TT;J)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LJ4/q$c;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, LJ4/q$c;->b:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LJ4/q$c;->c:Ljava/lang/Object;

    .line 6
    iput-wide p4, p0, LJ4/q$c;->d:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;JLJ4/q$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LJ4/q$c;-><init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;J)V

    return-void
.end method

.method public static synthetic a(LJ4/q$c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/q$c;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LJ4/q$c;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/q$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LJ4/q$c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/q$c;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/q$c;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()J
    .locals 2

    .line 1
    iget-wide v0, p0, LJ4/q$c;->d:J

    .line 2
    .line 3
    return-wide v0
.end method
