.class public final LN6/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/l$b;,
        LN6/l$a;
    }
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;


# direct methods
.method public constructor <init>(LN6/l$a;LN6/l$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 5
    .line 6
    invoke-virtual {p1}, LN6/l$a;->e()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p2}, LN6/l$b;->a()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    invoke-direct {v0, p1, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;-><init>(II)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 18
    .line 19
    return-void
.end method

.method public static a(LN6/l$a;)LN6/l;
    .locals 2

    .line 1
    sget-object v0, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 2
    .line 3
    sget-object v1, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 4
    .line 5
    if-ne v1, p0, :cond_0

    .line 6
    .line 7
    sget-object v0, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 8
    .line 9
    :cond_0
    new-instance v1, LN6/l;

    .line 10
    .line 11
    invoke-direct {v1, p0, v0}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 12
    .line 13
    .line 14
    return-object v1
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
    iget-object v0, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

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
    iput-object v0, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 10
    .line 11
    :cond_0
    return-void
.end method
