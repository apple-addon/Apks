.class public final synthetic LSa/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Loi/l;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSa/X;->a:Loi/l;

    .line 5
    .line 6
    iput-boolean p2, p0, LSa/X;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LSa/X;->a:Loi/l;

    .line 2
    .line 3
    iget-boolean p0, p0, LSa/X;->b:Z

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->o(Loi/l;Z)Lkotlin/Unit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
