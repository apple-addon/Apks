.class public final LN6/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final finalize()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 10
    .line 11
    :cond_0
    return-void
.end method
