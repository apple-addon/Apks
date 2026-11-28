.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/theme/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

.field public final synthetic d:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

.field public final synthetic e:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

.field public final synthetic f:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

.field public final synthetic g:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

.field public final synthetic h:Loi/p;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->c:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->d:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->e:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->f:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->g:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->h:Loi/p;

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->j:I

    .line 21
    .line 22
    iput p10, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v11

    .line 10
    iget-object v7, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->h:Loi/p;

    .line 11
    .line 12
    iget v8, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->j:I

    .line 13
    .line 14
    iget v9, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->k:I

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->a:Z

    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->b:Z

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->c:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->d:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 23
    .line 24
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->e:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 25
    .line 26
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->f:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 27
    .line 28
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/a;->g:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;

    .line 29
    .line 30
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->a(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;IILz0/n;I)Lkotlin/Unit;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
