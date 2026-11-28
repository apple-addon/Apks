.class public final Lcom/apple/android/mediaservices/utils/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/mediaservices/utils/a$b;
    }
.end annotation


# instance fields
.field public a:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;


# direct methods
.method public static a(Lcom/apple/android/mediaservices/utils/a$b;)Lcom/apple/android/mediaservices/utils/a;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/mediaservices/utils/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/mediaservices/utils/a$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    aget v1, v1, v2

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v1, v2, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    iget p0, p0, Lcom/apple/android/mediaservices/utils/a$b;->type:I

    .line 19
    .line 20
    invoke-static {p0}, Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporterFactory;->create(I)Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iput-object p0, v0, Lcom/apple/android/mediaservices/utils/a;->a:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 25
    .line 26
    return-object v0
.end method
