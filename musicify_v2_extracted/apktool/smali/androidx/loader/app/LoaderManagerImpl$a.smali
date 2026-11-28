.class public Landroidx/loader/app/LoaderManagerImpl$a;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/loader/app/LoaderManagerImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final c:Landroidx/loader/app/LoaderManagerImpl$a$a;


# instance fields
.field public final a:LF/c0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/c0<",
            "Landroidx/loader/app/LoaderManagerImpl$LoaderInfo;",
            ">;"
        }
    .end annotation
.end field

.field public b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/loader/app/LoaderManagerImpl$a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/loader/app/LoaderManagerImpl$a;->c:Landroidx/loader/app/LoaderManagerImpl$a$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF/c0;

    .line 5
    .line 6
    invoke-direct {v0}, LF/c0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/loader/app/LoaderManagerImpl$a;->a:LF/c0;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Landroidx/loader/app/LoaderManagerImpl$a;->b:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onCleared()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/loader/app/LoaderManagerImpl$a;->a:LF/c0;

    .line 5
    .line 6
    invoke-virtual {p0}, LF/c0;->h()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    if-ge v2, v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v2}, LF/c0;->i(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Landroidx/loader/app/LoaderManagerImpl$LoaderInfo;

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    invoke-virtual {v3, v4}, Landroidx/loader/app/LoaderManagerImpl$LoaderInfo;->destroy(Z)Lv3/b;

    .line 22
    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v0, p0, LF/c0;->d:I

    .line 28
    .line 29
    iget-object v2, p0, LF/c0;->c:[Ljava/lang/Object;

    .line 30
    .line 31
    move v3, v1

    .line 32
    :goto_1
    if-ge v3, v0, :cond_1

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    aput-object v4, v2, v3

    .line 36
    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iput v1, p0, LF/c0;->d:I

    .line 41
    .line 42
    iput-boolean v1, p0, LF/c0;->a:Z

    .line 43
    .line 44
    return-void
.end method
