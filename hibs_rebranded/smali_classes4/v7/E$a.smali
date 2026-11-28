.class public Lv7/E$a;
.super Lr7/P;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr7/P;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O(Lv7/E$a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;
    .locals 2

    .line 1
    new-instance v0, Lv7/E$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lv7/E$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lv7/E$a$a;

    .line 7
    .line 8
    invoke-direct {v1, v0, p1}, Lv7/E$a$a;-><init>(Lv7/E$a;Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
