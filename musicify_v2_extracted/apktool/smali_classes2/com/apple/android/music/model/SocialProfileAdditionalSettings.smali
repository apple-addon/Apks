.class public final Lcom/apple/android/music/model/SocialProfileAdditionalSettings;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/SocialProfileAdditionalSettings$$serializer;,
        Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B#\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0002\u0010\nJ\'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0018\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/model/SocialProfileAdditionalSettings;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "hideListeningTo",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IZLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_DataModel_release",
        "(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;Lek/b;Ldk/e;)V",
        "write$Self",
        "isHideListeningTo",
        "()Z",
        "setHideListeningTo",
        "(Z)V",
        "Z",
        "Companion",
        "$serializer",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;


# instance fields
.field public hideListeningTo:Z
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->Companion:Lcom/apple/android/music/model/SocialProfileAdditionalSettings$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(IZLfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    return-void

    :cond_0
    iput-boolean p2, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    return-void
.end method

.method public static final synthetic write$Self$SV_DataModel_release(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;Lek/b;Ldk/e;)V
    .locals 1

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-interface {p1, p2, v0, p0}, Lek/b;->y(Ldk/e;IZ)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method


# virtual methods
.method public final isHideListeningTo()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setHideListeningTo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettings;->hideListeningTo:Z

    .line 2
    .line 3
    return-void
.end method
