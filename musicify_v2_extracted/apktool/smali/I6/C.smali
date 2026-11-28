.class public final LI6/C;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI6/C$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lx6/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/String;


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public final g:LM6/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LI6/C$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LI6/C;->h:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;)V
    .locals 1

    .line 1
    sget-object v0, LI6/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0, p4}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LI6/C;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    iput-object p2, p0, LI6/C;->g:LM6/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final u(Lzh/o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lx6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ResetCollaborationInviteUrlCallback;

    .line 2
    .line 3
    iget-object v1, p0, LI6/V;->d:LAh/b;

    .line 4
    .line 5
    iget-object v2, p0, LI6/V;->c:LG6/g;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ResetCollaborationInviteUrlCallback;-><init>(Lzh/o;LAh/b;LG6/g;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LI6/C;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p0, p0, LI6/C;->g:LM6/d;

    .line 17
    .line 18
    iget-object p0, p0, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 19
    .line 20
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->resetCollaborationInviteUrl(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ResetCollaborationInviteUrlCallback;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
