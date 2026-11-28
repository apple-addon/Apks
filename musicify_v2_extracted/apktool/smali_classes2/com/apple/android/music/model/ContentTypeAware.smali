.class public interface abstract Lcom/apple/android/music/model/ContentTypeAware;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/ContentTypeAware$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008f\u0018\u0000 \u00082\u00020\u0001:\u0001\u0008J\u0008\u0010\u0002\u001a\u00020\u0003H&J\u0008\u0010\u0004\u001a\u00020\u0005H&J\u0008\u0010\u0006\u001a\u00020\u0005H&J\u0008\u0010\u0007\u001a\u00020\u0005H&\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/model/ContentTypeAware;",
        "",
        "getContentType",
        "",
        "isFolder",
        "",
        "isSmart",
        "isSmartGenius",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/music/model/ContentTypeAware$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/ContentTypeAware$Companion;->$$INSTANCE:Lcom/apple/android/music/model/ContentTypeAware$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/model/ContentTypeAware;->Companion:Lcom/apple/android/music/model/ContentTypeAware$Companion;

    .line 4
    .line 5
    return-void
.end method

.method public static executeByContentType(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/model/ContentTypeAware;->Companion:Lcom/apple/android/music/model/ContentTypeAware$Companion;

    .line 2
    .line 3
    move v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    move-object/from16 v8, p7

    .line 11
    .line 12
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/model/ContentTypeAware$Companion;->executeByContentType(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static executeByPlaylistType(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/apple/android/music/model/ContentTypeAware;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/model/ContentTypeAware;->Companion:Lcom/apple/android/music/model/ContentTypeAware$Companion;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/model/ContentTypeAware$Companion;->executeByPlaylistType(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method


# virtual methods
.method public abstract getContentType()I
.end method

.method public abstract isFolder()Z
.end method

.method public abstract isSmart()Z
.end method

.method public abstract isSmartGenius()Z
.end method
