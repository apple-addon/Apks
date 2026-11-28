.class public final synthetic Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$c;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->getPreferenceItems(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Ljava/lang/Boolean;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->access$setCellularDataEnabled(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;Z)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
