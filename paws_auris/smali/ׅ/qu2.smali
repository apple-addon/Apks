.class public final Lׅ/qu2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final А:Lׅ/qu2;


# instance fields
.field public volatile B:Lׅ/qu2;

.field public volatile В:Ljava/lang/Thread;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/qu2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/qu2;->А:Lׅ/qu2;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lׅ/ru2;->P:Lׅ/c22;

    .line 9
    .line 10
    invoke-virtual {v1, p0, v0}, Lׅ/c22;->K(Lׅ/qu2;Ljava/lang/Thread;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
