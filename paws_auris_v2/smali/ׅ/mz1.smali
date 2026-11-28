.class public final synthetic Lׅ/mz1;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# static fields
.field public static final B:Lׅ/mz1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/mz1;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/FunctionReferenceImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/mz1;->B:Lׅ/mz1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
