.class public final Lׅ/p72;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/y3;


# instance fields
.field public B:Lׅ/sf0;

.field public А:Lׅ/sf0;

.field public В:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/y3;

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/y3;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/p72;->A:Lׅ/y3;

    .line 9
    .line 10
    return-void
.end method

.method public static В()Lׅ/p72;
    .locals 1

    .line 1
    sget-object v0, Lׅ/p72;->A:Lׅ/y3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/y3;->B()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/p72;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lׅ/p72;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object v0
.end method
