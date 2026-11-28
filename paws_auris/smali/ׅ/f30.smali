.class public final Lׅ/f30;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/f30;->В:Lkotlin/jvm/functions/Function0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 2
    .line 3
    new-instance v1, Lׅ/ka;

    .line 4
    .line 5
    const/16 v2, 0xa

    .line 6
    .line 7
    invoke-direct {v1, p0, v2, p1}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lׅ/eb0;->В(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v0, 0x64

    .line 14
    .line 15
    invoke-static {v0, v1}, Landroid/os/SystemClock;->sleep(J)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final В(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 2
    .line 3
    new-instance v1, Lׅ/m;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-direct {v1, p1, p0, p2, v2}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lׅ/eb0;->В(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
