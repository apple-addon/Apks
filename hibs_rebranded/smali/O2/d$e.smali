.class public LO2/d$e;
.super Ljava/lang/ref/WeakReference;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO2/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/WeakReference<",
        "LO2/i<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:LM2/c;


# direct methods
.method public constructor <init>(LM2/c;LO2/i;Ljava/lang/ref/ReferenceQueue;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            "LO2/i<",
            "*>;",
            "Ljava/lang/ref/ReferenceQueue<",
            "-",
            "LO2/i<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO2/d$e;->a:LM2/c;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LO2/d$e;)LM2/c;
    .locals 0

    .line 1
    iget-object p0, p0, LO2/d$e;->a:LM2/c;

    .line 2
    .line 3
    return-object p0
.end method
