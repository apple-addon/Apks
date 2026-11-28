.class public final Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;
.super Lcom/apple/android/medialibrary/playlist/events/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;
    }
.end annotation


# instance fields
.field public final b:I

.field public final c:I

.field public final d:Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;


# direct methods
.method public constructor <init>(IILcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->DUPLICATES_DIALOG:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->b:I

    .line 7
    .line 8
    iput p2, p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->c:I

    .line 9
    .line 10
    iput-object p3, p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;->d:Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;

    .line 11
    .line 12
    return-void
.end method
