.class public Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:I

.field public b:Lcom/apple/android/medialibrary/results/SVMediaError;

.field public c:Lcom/apple/android/medialibrary/results/h;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 3
    new-instance p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    iput-object p1, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    new-instance p1, Lcom/apple/android/medialibrary/results/h;

    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->NoReason:Lcom/apple/android/medialibrary/results/h$a;

    invoke-direct {p1, v0}, Lcom/apple/android/medialibrary/results/h;-><init>(Lcom/apple/android/medialibrary/results/h$a;)V

    iput-object p1, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    return-void
.end method

.method public constructor <init>(ILcom/apple/android/medialibrary/results/SVMediaError;Lcom/apple/android/medialibrary/results/h;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p1, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 7
    iput-object p2, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 8
    iput-object p3, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 4
    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x33

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/16 v0, 0x1e

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x1f

    .line 16
    .line 17
    if-ne p0, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method
