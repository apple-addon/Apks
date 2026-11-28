.class public final LAa/S0$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAa/S0$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/S0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LAa/S0$b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;


# direct methods
.method public constructor <init>(IJLjava/util/concurrent/TimeUnit;Lja/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LAa/S0$l;->a:I

    .line 5
    .line 6
    iput-wide p2, p0, LAa/S0$l;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LAa/S0$l;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LAa/S0$l;->d:Lja/J;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public call()LAa/S0$h;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LAa/S0$h<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v6, LAa/S0$m;

    .line 2
    .line 3
    iget v1, p0, LAa/S0$l;->a:I

    .line 4
    .line 5
    iget-wide v2, p0, LAa/S0$l;->b:J

    .line 6
    .line 7
    iget-object v4, p0, LAa/S0$l;->c:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-object v5, p0, LAa/S0$l;->d:Lja/J;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    invoke-direct/range {v0 .. v5}, LAa/S0$m;-><init>(IJLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method
