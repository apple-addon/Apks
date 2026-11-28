.class public final synthetic Lcb/R0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/SocialProfileStatus;

.field public final synthetic b:Loi/a;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/R0;->a:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/R0;->b:Loi/a;

    .line 7
    .line 8
    iput p3, p0, Lcb/R0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    iget p2, p0, Lcb/R0;->c:I

    .line 9
    .line 10
    or-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget-object v0, p0, Lcb/R0;->a:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 17
    .line 18
    iget-object p0, p0, Lcb/R0;->b:Loi/a;

    .line 19
    .line 20
    invoke-static {v0, p0, p1, p2}, Lcb/Y0;->a(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;Lz0/n;I)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
