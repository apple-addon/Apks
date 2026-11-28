.class public final LI2/q$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/q$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TA;TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LI2/q;


# direct methods
.method public constructor <init>(LI2/q;LT2/l;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/l<",
            "TA;TT;>;",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/q$c;->c:LI2/q;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LI2/q$c;->a:LT2/l;

    .line 7
    .line 8
    iput-object p3, p0, LI2/q$c;->b:Ljava/lang/Class;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(LI2/q$c;)LT2/l;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q$c;->a:LT2/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LI2/q$c;)Ljava/lang/Class;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/q$c;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public c(Ljava/lang/Class;)LI2/q$c$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TA;>;)",
            "LI2/q$c<",
            "TA;TT;>.a;"
        }
    .end annotation

    .line 1
    new-instance v0, LI2/q$c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI2/q$c$a;-><init>(LI2/q$c;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public d(Ljava/lang/Object;)LI2/q$c$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TA;)",
            "LI2/q$c<",
            "TA;TT;>.a;"
        }
    .end annotation

    .line 1
    new-instance v0, LI2/q$c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LI2/q$c$a;-><init>(LI2/q$c;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
