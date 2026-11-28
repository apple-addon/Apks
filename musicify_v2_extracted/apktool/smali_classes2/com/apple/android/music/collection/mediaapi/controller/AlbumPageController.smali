.class public final Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"

# interfaces
.implements LHa/a;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "Ljava/util/Set<",
        "+",
        "Ljava/lang/String;",
        ">;>;",
        "LHa/a;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010$\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002*\u0002\u00a8\u0001\u0008\u0007\u0018\u0000 \u00c5\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u00020\u0005:\u0002\u00c6\u0001B=\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J)\u0010\u001a\u001a\u00020\u00142\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\u00142\u0008\u0010%\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008&\u0010\'J\r\u0010(\u001a\u00020\u0014\u00a2\u0006\u0004\u0008(\u0010\u0016J#\u0010+\u001a\u00020\u00142\u0008\u0010*\u001a\u0004\u0018\u00010)2\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010!\u00a2\u0006\u0004\u0008+\u0010,J/\u00105\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\u0008\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203\u00a2\u0006\u0004\u00085\u00106J%\u00109\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00108\u001a\u00020\u0004\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020)\u00a2\u0006\u0004\u0008<\u0010=J!\u0010?\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008?\u0010@J!\u0010A\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008A\u0010@J!\u0010B\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008B\u0010@J!\u0010C\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008C\u0010@J!\u0010D\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008D\u0010@J\u0015\u0010F\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u0002\u00a2\u0006\u0004\u0008F\u0010GJ\r\u0010H\u001a\u00020\u0014\u00a2\u0006\u0004\u0008H\u0010\u0016J\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010I\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u0017\u0010O\u001a\u00020\u00142\u0006\u0010N\u001a\u00020MH\u0002\u00a2\u0006\u0004\u0008O\u0010PJ\u0019\u0010R\u001a\u00020\u00142\u0008\u0010N\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008R\u0010SJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010I\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008T\u0010UJ+\u0010Z\u001a\u00020\u00142\u0006\u0010W\u001a\u00020V2\u0008\u0010X\u001a\u0004\u0018\u00010\u00042\u0008\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008Z\u0010[J\'\u0010\\\u001a\u00020\u0014*\u00020V2\u0008\u0010X\u001a\u0004\u0018\u00010\u00042\u0008\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\\\u0010[J3\u0010b\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0012\u0010a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040`0_H\u0002\u00a2\u0006\u0004\u0008b\u0010cJ-\u0010g\u001a\u0004\u0018\u00010\u00042\u0006\u0010^\u001a\u00020]2\u0008\u0010d\u001a\u0004\u0018\u00010\u00042\u0008\u0010f\u001a\u0004\u0018\u00010eH\u0002\u00a2\u0006\u0004\u0008g\u0010hJ\u0017\u0010i\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008i\u0010GJ\'\u0010k\u001a\u00020!2\u0006\u0010I\u001a\u00020\u00022\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010`H\u0002\u00a2\u0006\u0004\u0008k\u0010lJ\u0017\u0010n\u001a\u00020m2\u0006\u0010I\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008n\u0010oJ\u0019\u0010p\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008p\u0010=J\u0019\u0010q\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008q\u0010=J\u0019\u0010s\u001a\u00020\u00142\u0008\u0010r\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008s\u0010SJ\u0019\u0010t\u001a\u00020\u00142\u0008\u0010r\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008t\u0010SJ\u0017\u0010v\u001a\u00020!2\u0006\u0010u\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008v\u0010wJ\'\u0010}\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u00042\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{H\u0002\u00a2\u0006\u0004\u0008}\u0010~J!\u0010\u007f\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008\u007f\u0010@J\u0012\u0010\u0080\u0001\u001a\u000203H\u0002\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u0002032\u0006\u0010x\u001a\u00020\u0004H\u0002\u00a2\u0006\u0006\u0008\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010>\u001a\u00020!H\u0002\u00a2\u0006\u0005\u0008\u0084\u0001\u0010$J\u0011\u0010\u0085\u0001\u001a\u00020\u0014H\u0002\u00a2\u0006\u0005\u0008\u0085\u0001\u0010\u0016JB\u0010\u008a\u0001\u001a\u00020!2\u0007\u0010\u0086\u0001\u001a\u00020)2\u001c\u0010\u0088\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020!0\u0003\u0018\u00010\u0087\u00012\u0007\u0010\u0089\u0001\u001a\u00020!H\u0002\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0007\u0010\u008c\u0001R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\t\u0010\u008d\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000f\n\u0005\u0008\u000b\u0010\u008e\u0001\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\r\u0010\u0091\u0001R\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u000f\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0001\u0010\u0094\u0001R\u001e\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000e\n\u0005\u0008\"\u0010\u0095\u0001\u0012\u0005\u0008\u0096\u0001\u0010\u0016R\u0017\u0010\u0097\u0001\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0097\u0001\u0010\u0095\u0001R\u0017\u0010\u0098\u0001\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001R$\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0088\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u00a0\u0001R\u0018\u0010\u00a2\u0001\u001a\u00030\u00a1\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R&\u0010\u00a4\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a4\u0001\u0010\u009d\u0001R\u001b\u0010\u00a5\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001R!\u0010a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040`0_8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008a\u0010\u00a7\u0001R\u001a\u0010\u00a9\u0001\u001a\u00030\u00a8\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001R,\u0010\u00ac\u0001\u001a\u0005\u0018\u00010\u00ab\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001\u001a\u0006\u0008\u00ae\u0001\u0010\u00af\u0001\"\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001R(\u0010I\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0005\u0008I\u0010\u00b2\u0001\u001a\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001\"\u0005\u0008\u00b5\u0001\u0010GR\u001b\u0010\u00b6\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001R\u0017\u0010\u00b8\u0001\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0001\u0010\u0095\u0001R\u0017\u0010\u00b9\u0001\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b9\u0001\u0010\u0095\u0001R\u0017\u0010\u00ba\u0001\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ba\u0001\u0010\u0095\u0001R\u0018\u0010\u00be\u0001\u001a\u00030\u00bb\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001R\u0017\u0010\u00bf\u0001\u001a\u0002038BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bf\u0001\u0010\u0081\u0001R\u0017\u0010\u00c2\u0001\u001a\u00020!8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001R\u0018\u0010\u00c4\u0001\u001a\u00030\u00bb\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c3\u0001\u0010\u00bd\u0001\u00a8\u0006\u00c9\u0001\u00b2\u0006\u000e\u0010\u00c8\u0001\u001a\u00030\u00c7\u00018\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "",
        "",
        "LHa/a;",
        "Le/i;",
        "context",
        "Lo7/A;",
        "callbacks",
        "Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "albumPresenter",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "floatingElementsViewModel",
        "Landroid/os/Bundle;",
        "arguments",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "<init>",
        "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V",
        "",
        "pauseMotion",
        "()V",
        "restartMotion",
        "data",
        "data2",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Set;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "",
        "launchMode",
        "setLaunchMode",
        "(I)V",
        "bannerTitle",
        "setUpsellBannerTitle",
        "(Ljava/lang/String;)V",
        "clearCachedHeader",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "albumCollection",
        "onActionButtonClicked",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V",
        "Landroidx/fragment/app/t;",
        "activity",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "item",
        "LF9/a;",
        "filter",
        "",
        "libraryMode",
        "showActionSheet",
        "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V",
        "Landroid/content/Context;",
        "shareTitle",
        "shareItem",
        "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V",
        "track",
        "constructTrackItemId",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "position",
        "onAddToLibraryItemActionSwiped",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "onDownloadItemActionSwiped",
        "onDeleteFromLibraryItemActionSwiped",
        "onPlayNextItemActionSwiped",
        "onAddToQueueItemActionSwiped",
        "autoPlayAlbum",
        "automaticPlay",
        "(Lcom/apple/android/music/mediaapi/models/Album;)V",
        "clear",
        "album",
        "Lcom/airbnb/epoxy/l;",
        "buildHeaderModelInternal",
        "(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;",
        "Lq8/n1;",
        "buttonGroup",
        "setupPlaybackButtonListeners",
        "(Lq8/n1;)V",
        "Landroid/view/ViewGroup;",
        "clearPlaybackButtonListeners",
        "(Landroid/view/ViewGroup;)V",
        "handleAlbumActionButtonClick",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Landroid/view/TextureView;",
        "motionView",
        "videoAssetUrl",
        "albumName",
        "startCatalogHeaderMotionIfNeeded",
        "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V",
        "createAndAssignMotionManager",
        "Lcom/apple/android/music/model/ArtworkVariantType;",
        "artworkTokenFlavor",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "liveImageUrls",
        "populateNonUberArtwork",
        "(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V",
        "libraryArtworkToken",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "editorialVideo",
        "getMotionAssetUrl",
        "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;",
        "buildModelsInternal",
        "albumTracks",
        "getTrackCount",
        "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "",
        "getDurationInMillis",
        "(Lcom/apple/android/music/mediaapi/models/Album;)J",
        "getItemTitle",
        "getTrackSubTitle",
        "container",
        "setAudioBadgingListeners",
        "clearAudioBadgingListeners",
        "entity",
        "getInstanceCount",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "key",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "view",
        "Lm7/j;",
        "style",
        "addExtraSection",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lm7/j;)V",
        "onSwipeItem",
        "isMediaLibraryReady",
        "()Z",
        "isDirectlyRelatedContentSection",
        "(Ljava/lang/String;)Z",
        "putBackSwipedItem",
        "postError",
        "mediaEntity",
        "",
        "idsToIndex",
        "defaultIndex",
        "getMediaEntityIndex",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I",
        "Le/i;",
        "Lo7/A;",
        "Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "getAlbumPresenter",
        "()Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "Landroid/os/Bundle;",
        "staticUpsellBannerTitle",
        "Ljava/lang/String;",
        "I",
        "getLaunchMode$annotations",
        "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT",
        "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT",
        "Lo7/E;",
        "albumPageViewController",
        "Lo7/E;",
        "",
        "Ljava/util/Map;",
        "Lcom/airbnb/epoxy/M;",
        "mVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "LY7/b;",
        "mMotionMgrRegistry",
        "LY7/b;",
        "mDuplicateIds",
        "currentlyPreviewingSuggestedItem",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroidx/lifecycle/MutableLiveData;",
        "com/apple/android/music/collection/mediaapi/controller/AlbumPageController$n",
        "mModelBuildLstnr",
        "Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "pageData",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getPageData",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "setPageData",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "getAlbum",
        "()Lcom/apple/android/music/mediaapi/models/Album;",
        "setAlbum",
        "cachedHeader",
        "Lcom/airbnb/epoxy/l;",
        "endSpacing",
        "itemSpacing",
        "peek",
        "Lm7/f;",
        "getColorScheme",
        "()Lm7/f;",
        "colorScheme",
        "isDarkArtwork",
        "getArtworkBGColor",
        "()I",
        "artworkBGColor",
        "getArtworkColorScheme",
        "artworkColorScheme",
        "Companion",
        "b",
        "Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$b;

.field public static final HEADER_KEY:Ljava/lang/String; = "Header"

.field private static final TAG:Ljava/lang/String; = "AlbumPageController"


# instance fields
.field private final PROFILE_SWOOSH_ITEMS_COLUMN_COUNT:I

.field private final STANDARD_SWOOSH_ITEMS_COLUMN_COUNT:I

.field private album:Lcom/apple/android/music/mediaapi/models/Album;

.field private final albumPageViewController:Lo7/E;

.field private final albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

.field private final arguments:Landroid/os/Bundle;

.field private cachedHeader:Lcom/airbnb/epoxy/l;

.field private callbacks:Lo7/A;

.field private final context:Le/i;

.field private currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final endSpacing:I

.field private final floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

.field private final idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final itemSpacing:I

.field private launchMode:I

.field private final liveImageUrls:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mDuplicateIds:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;

.field private final mMotionMgrRegistry:LY7/b;

.field private final mVisibilityTracker:Lcom/airbnb/epoxy/M;

.field private pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private final peek:I

.field private staticUpsellBannerTitle:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "albumPresenter"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "floatingElementsViewModel"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewLifecycleOwner"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    .line 3
    invoke-static {}, Lcom/airbnb/epoxy/q;->a()Landroid/os/Handler;

    move-result-object v1

    .line 4
    invoke-direct {p0, v0, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 8
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 9
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f0b001f

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->STANDARD_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f0b0021

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->PROFILE_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 12
    new-instance p2, Lo7/E;

    invoke-direct {p2, p1}, Lo7/E;-><init>(Landroid/content/Context;)V

    .line 13
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    instance-of p4, p3, Lo7/B;

    const/4 p5, 0x0

    if-eqz p4, :cond_0

    check-cast p3, Lo7/B;

    goto :goto_0

    :cond_0
    move-object p3, p5

    :goto_0
    if-eqz p3, :cond_1

    iget-object p5, p3, Lo7/B;->d:LJ9/a;

    :cond_1
    if-eqz p5, :cond_2

    .line 14
    iput-object p5, p2, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 15
    :cond_2
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 16
    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->idsToIndex:Ljava/util/Map;

    .line 17
    new-instance p2, Lcom/airbnb/epoxy/M;

    invoke-direct {p2}, Lcom/airbnb/epoxy/M;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 18
    new-instance p2, LY7/b;

    invoke-direct {p2}, LY7/b;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mMotionMgrRegistry:LY7/b;

    .line 19
    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mDuplicateIds:Ljava/util/Map;

    .line 20
    new-instance p2, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p2}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 21
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;

    invoke-direct {p2, p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;

    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f07013a

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->endSpacing:I

    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f07012d

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->itemSpacing:I

    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f07012e

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->peek:I

    const/4 p1, 0x1

    .line 25
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->setDebugLoggingEnabled(Z)V

    .line 26
    invoke-interface {p6}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    move-result-object p1

    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;

    invoke-direct {p2, p6, p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V

    invoke-virtual {p1, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    return-void
.end method

.method public synthetic constructor <init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;ILkotlin/jvm/internal/g;)V
    .locals 7

    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;-><init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V

    return-void
.end method

.method public static synthetic A(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$91$lambda$90$lambda$89(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic E(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/c;Lq7/a;Landroid/view/View;I)Z
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$80(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/c;Lq7/a;Landroid/view/View;I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic H(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/mediaapi/models/Album;Lq7/c;Lq7/a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$79(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/mediaapi/models/Album;Lq7/c;Lq7/a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$44$lambda$41(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setupPlaybackButtonListeners$lambda$53(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$createAndAssignMotionManager(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getAlbumPageViewController$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Lo7/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getArguments$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Lo7/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Le/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMDuplicateIds$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mDuplicateIds:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private final addExtraSection(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lm7/j;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x6

    .line 8
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    const/4 v6, 0x0

    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v5, v6

    .line 23
    :goto_0
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 24
    .line 25
    iget-boolean v7, v7, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 26
    .line 27
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v7, :cond_3

    .line 41
    .line 42
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move v7, v8

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    :goto_1
    const/4 v7, 0x1

    .line 52
    :goto_2
    new-instance v9, Lcom/apple/android/music/F0;

    .line 53
    .line 54
    invoke-direct {v9}, Lcom/apple/android/music/F0;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance v10, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v11, "extra:header:"

    .line 60
    .line 61
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    if-nez v7, :cond_4

    .line 75
    .line 76
    sget-object v10, Lka/d;->a:Lai/t;

    .line 77
    .line 78
    iget-object v10, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 79
    .line 80
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    invoke-static {v10, v11}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    new-instance v10, Landroid/text/SpannableString;

    .line 90
    .line 91
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v11

    .line 95
    invoke-direct {v10, v11}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    :goto_3
    invoke-virtual {v9, v10}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v9, v8}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 102
    .line 103
    .line 104
    iget v10, v2, Lm7/j;->a:F

    .line 105
    .line 106
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 111
    .line 112
    .line 113
    iput-object v10, v9, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 114
    .line 115
    iget v10, v2, Lm7/j;->c:I

    .line 116
    .line 117
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 122
    .line 123
    .line 124
    iput-object v11, v9, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 125
    .line 126
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 127
    .line 128
    .line 129
    iget-object v2, v2, Lm7/j;->d:Ljava/lang/Integer;

    .line 130
    .line 131
    iput-object v2, v9, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 132
    .line 133
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    invoke-static {v11}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 142
    .line 143
    .line 144
    iput-object v11, v9, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 145
    .line 146
    if-nez v7, :cond_5

    .line 147
    .line 148
    new-instance v7, Lo7/z;

    .line 149
    .line 150
    move-object/from16 v11, p2

    .line 151
    .line 152
    invoke-direct {v7, v0, v11, v1}, Lo7/z;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    move-object/from16 v11, p2

    .line 157
    .line 158
    move-object v7, v6

    .line 159
    :goto_4
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 160
    .line 161
    .line 162
    if-nez v7, :cond_6

    .line 163
    .line 164
    iput-object v6, v9, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 165
    .line 166
    goto :goto_5

    .line 167
    :cond_6
    new-instance v12, Lcom/airbnb/epoxy/q0;

    .line 168
    .line 169
    invoke-direct {v12, v7}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 170
    .line 171
    .line 172
    iput-object v12, v9, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 173
    .line 174
    :goto_5
    invoke-interface {v0, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 175
    .line 176
    .line 177
    new-instance v7, Lc8/a;

    .line 178
    .line 179
    invoke-direct {v7}, Lc8/a;-><init>()V

    .line 180
    .line 181
    .line 182
    new-instance v9, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    const-string v12, "extra:carousel:"

    .line 185
    .line 186
    invoke-direct {v9, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-virtual {v7, v9}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 197
    .line 198
    .line 199
    if-eqz v5, :cond_9

    .line 200
    .line 201
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    if-eq v9, v3, :cond_8

    .line 206
    .line 207
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    const/16 v9, 0x25

    .line 212
    .line 213
    if-ne v5, v9, :cond_7

    .line 214
    .line 215
    goto :goto_6

    .line 216
    :cond_7
    iget v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->STANDARD_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 217
    .line 218
    int-to-float v5, v5

    .line 219
    invoke-virtual {v7, v5}, Lc8/a;->G(F)Lc8/a;

    .line 220
    .line 221
    .line 222
    goto :goto_7

    .line 223
    :cond_8
    :goto_6
    iget v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->PROFILE_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 224
    .line 225
    int-to-float v5, v5

    .line 226
    invoke-virtual {v7, v5}, Lc8/a;->G(F)Lc8/a;

    .line 227
    .line 228
    .line 229
    :cond_9
    :goto_7
    iget v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->peek:I

    .line 230
    .line 231
    invoke-virtual {v7, v5}, Lc8/a;->L(I)Lc8/a;

    .line 232
    .line 233
    .line 234
    new-instance v12, Lcom/airbnb/epoxy/Carousel$b;

    .line 235
    .line 236
    iget v13, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->endSpacing:I

    .line 237
    .line 238
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 239
    .line 240
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    const v9, 0x7f0705cc

    .line 245
    .line 246
    .line 247
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 248
    .line 249
    .line 250
    move-result v14

    .line 251
    iget v15, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->endSpacing:I

    .line 252
    .line 253
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 254
    .line 255
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    const v9, 0x7f070130

    .line 260
    .line 261
    .line 262
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 263
    .line 264
    .line 265
    move-result v16

    .line 266
    iget v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->itemSpacing:I

    .line 267
    .line 268
    move/from16 v17, v5

    .line 269
    .line 270
    invoke-direct/range {v12 .. v17}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v7, v12}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 277
    .line 278
    .line 279
    iput v10, v7, Lc8/a;->L:I

    .line 280
    .line 281
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    if-eqz v5, :cond_11

    .line 286
    .line 287
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    if-nez v5, :cond_a

    .line 292
    .line 293
    new-array v5, v8, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 294
    .line 295
    :cond_a
    new-instance v9, Ljava/util/ArrayList;

    .line 296
    .line 297
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 298
    .line 299
    .line 300
    array-length v10, v5

    .line 301
    move v11, v8

    .line 302
    :goto_8
    if-ge v11, v10, :cond_10

    .line 303
    .line 304
    aget-object v12, v5, v11

    .line 305
    .line 306
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 307
    .line 308
    .line 309
    move-result-object v13

    .line 310
    if-eqz v13, :cond_e

    .line 311
    .line 312
    instance-of v13, v12, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 313
    .line 314
    if-eqz v13, :cond_b

    .line 315
    .line 316
    new-instance v13, Lcom/apple/android/music/C1;

    .line 317
    .line 318
    invoke-direct {v13}, Lcom/apple/android/music/C1;-><init>()V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v14

    .line 325
    invoke-virtual {v13, v14}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v14

    .line 332
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 333
    .line 334
    .line 335
    iput-object v14, v13, Lcom/apple/android/music/C1;->x:Ljava/lang/String;

    .line 336
    .line 337
    move-object v14, v12

    .line 338
    check-cast v14, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 339
    .line 340
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getContentType()I

    .line 341
    .line 342
    .line 343
    move-result v15

    .line 344
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v15

    .line 348
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 349
    .line 350
    .line 351
    iput-object v15, v13, Lcom/apple/android/music/C1;->Q:Ljava/lang/Integer;

    .line 352
    .line 353
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v15

    .line 357
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 358
    .line 359
    .line 360
    iput-object v15, v13, Lcom/apple/android/music/C1;->l:Ljava/lang/String;

    .line 361
    .line 362
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 363
    .line 364
    .line 365
    move-result v15

    .line 366
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 367
    .line 368
    .line 369
    iput v15, v13, Lcom/apple/android/music/C1;->T:F

    .line 370
    .line 371
    invoke-static {v12}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 372
    .line 373
    .line 374
    move-result-object v15

    .line 375
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 376
    .line 377
    .line 378
    iput-object v15, v13, Lcom/apple/android/music/C1;->H:Lcom/apple/android/music/i0;

    .line 379
    .line 380
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v15

    .line 384
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 385
    .line 386
    .line 387
    iput-object v15, v13, Lcom/apple/android/music/C1;->L:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v14

    .line 393
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 394
    .line 395
    .line 396
    iput-object v14, v13, Lcom/apple/android/music/C1;->M:Ljava/lang/String;

    .line 397
    .line 398
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 399
    .line 400
    .line 401
    move-result v14

    .line 402
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 403
    .line 404
    .line 405
    move-result-object v14

    .line 406
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 407
    .line 408
    .line 409
    iput-object v14, v13, Lcom/apple/android/music/C1;->U:Ljava/lang/Boolean;

    .line 410
    .line 411
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 412
    .line 413
    .line 414
    iput-object v2, v13, Lcom/apple/android/music/C1;->V:Ljava/lang/Integer;

    .line 415
    .line 416
    new-instance v14, LEa/l;

    .line 417
    .line 418
    const/4 v15, 0x2

    .line 419
    invoke-direct {v14, v0, v15, v12}, LEa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 423
    .line 424
    .line 425
    iput-object v14, v13, Lcom/apple/android/music/C1;->k:Lcom/airbnb/epoxy/b0;

    .line 426
    .line 427
    const/16 v16, 0x1

    .line 428
    .line 429
    goto/16 :goto_b

    .line 430
    .line 431
    :cond_b
    const-string v13, "other-versions"

    .line 432
    .line 433
    invoke-static {v1, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v13

    .line 437
    if-eqz v13, :cond_d

    .line 438
    .line 439
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 440
    .line 441
    .line 442
    move-result-object v13

    .line 443
    if-eqz v13, :cond_c

    .line 444
    .line 445
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 446
    .line 447
    .line 448
    move-result-object v13

    .line 449
    if-eqz v13, :cond_c

    .line 450
    .line 451
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 452
    .line 453
    .line 454
    move-result v13

    .line 455
    goto :goto_9

    .line 456
    :cond_c
    move v13, v8

    .line 457
    :goto_9
    iget-object v14, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 458
    .line 459
    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 460
    .line 461
    .line 462
    move-result-object v14

    .line 463
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 464
    .line 465
    .line 466
    move-result-object v15

    .line 467
    filled-new-array {v15}, [Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v15

    .line 471
    const/16 v16, 0x1

    .line 472
    .line 473
    const v4, 0x7f120030

    .line 474
    .line 475
    .line 476
    invoke-virtual {v14, v4, v13, v15}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    goto :goto_a

    .line 481
    :cond_d
    const/16 v16, 0x1

    .line 482
    .line 483
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v4

    .line 487
    :goto_a
    new-instance v13, Lcom/apple/android/music/v1;

    .line 488
    .line 489
    invoke-direct {v13}, Lcom/apple/android/music/v1;-><init>()V

    .line 490
    .line 491
    .line 492
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v14

    .line 496
    invoke-virtual {v13, v14}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v14

    .line 503
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 504
    .line 505
    .line 506
    iput-object v14, v13, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 507
    .line 508
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 509
    .line 510
    .line 511
    move-result v14

    .line 512
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 513
    .line 514
    .line 515
    move-result-object v14

    .line 516
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 517
    .line 518
    .line 519
    iput-object v14, v13, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 520
    .line 521
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v14

    .line 525
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 526
    .line 527
    .line 528
    iput-object v14, v13, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 529
    .line 530
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 531
    .line 532
    .line 533
    move-result v14

    .line 534
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 535
    .line 536
    .line 537
    iput v14, v13, Lcom/apple/android/music/v1;->W:F

    .line 538
    .line 539
    invoke-static {v12}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 540
    .line 541
    .line 542
    move-result-object v14

    .line 543
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 544
    .line 545
    .line 546
    iput-object v14, v13, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 547
    .line 548
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v14

    .line 552
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 553
    .line 554
    .line 555
    iput-object v14, v13, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 556
    .line 557
    invoke-static {v12}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 558
    .line 559
    .line 560
    move-result v14

    .line 561
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 562
    .line 563
    .line 564
    iput-boolean v14, v13, Lcom/apple/android/music/v1;->Z:Z

    .line 565
    .line 566
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 567
    .line 568
    .line 569
    move-result v14

    .line 570
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 571
    .line 572
    .line 573
    iput-boolean v14, v13, Lcom/apple/android/music/v1;->Y:Z

    .line 574
    .line 575
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 576
    .line 577
    .line 578
    iput-object v4, v13, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 579
    .line 580
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 581
    .line 582
    .line 583
    move-result v14

    .line 584
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 585
    .line 586
    .line 587
    move-result-object v14

    .line 588
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 589
    .line 590
    .line 591
    iput-object v14, v13, Lcom/apple/android/music/v1;->c0:Ljava/lang/Boolean;

    .line 592
    .line 593
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 594
    .line 595
    .line 596
    iput-object v2, v13, Lcom/apple/android/music/v1;->d0:Ljava/lang/Integer;

    .line 597
    .line 598
    new-instance v14, Lo7/g;

    .line 599
    .line 600
    invoke-direct {v14, v0, v12}, Lo7/g;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 604
    .line 605
    .line 606
    iput-object v14, v13, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 607
    .line 608
    new-instance v12, LH6/b;

    .line 609
    .line 610
    invoke-direct {v12, v4, v3, v0}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 614
    .line 615
    .line 616
    iput-object v12, v13, Lcom/apple/android/music/v1;->l:Lcom/airbnb/epoxy/g0;

    .line 617
    .line 618
    goto :goto_b

    .line 619
    :cond_e
    const/16 v16, 0x1

    .line 620
    .line 621
    move-object v13, v6

    .line 622
    :goto_b
    if-eqz v13, :cond_f

    .line 623
    .line 624
    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    :cond_f
    add-int/lit8 v11, v11, 0x1

    .line 628
    .line 629
    goto/16 :goto_8

    .line 630
    .line 631
    :cond_10
    invoke-virtual {v7, v9}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 632
    .line 633
    .line 634
    :cond_11
    invoke-interface {v0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 635
    .line 636
    .line 637
    return-void
.end method

.method private static final addExtraSection$lambda$109$lambda$108(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x0

    .line 7
    invoke-virtual {p0, p1, p5, p2, p3}, Lcom/apple/android/music/common/t0;->B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 1
    const/4 p2, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    iget-object p3, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p3, p2

    .line 8
    :goto_0
    instance-of v0, p3, Lq8/cf;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/cf;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    new-instance p3, LX8/D;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p3, p0, p1, p4, v0}, LX8/D;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p2, Lq8/cf;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    new-instance p3, Lcom/apple/android/music/radio2/o;

    .line 29
    .line 30
    invoke-direct {p3, p0, p1, p4, v0}, Lcom/apple/android/music/radio2/o;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 1
    const/4 p2, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    iget-object p3, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p3, p2

    .line 8
    :goto_0
    instance-of v0, p3, Lq8/Me;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/Me;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    new-instance p3, Lo7/h;

    .line 18
    .line 19
    invoke-direct {p3, p0, p1, p4}, Lo7/h;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p2, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 23
    .line 24
    invoke-virtual {v0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 25
    .line 26
    .line 27
    new-instance p3, Lo7/i;

    .line 28
    .line 29
    invoke-direct {p3, p0, p1, p4}, Lo7/i;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p2, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    const/4 p2, 0x2

    .line 38
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const p2, 0x7f0b000e

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    iput p0, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p3, p2, Lq8/Me;

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    check-cast p2, Lq8/Me;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_2

    .line 12
    .line 13
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 p0, 0x1

    .line 22
    :goto_1
    iget-object p3, p2, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 23
    .line 24
    invoke-virtual {p3, p0}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p2, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const p3, 0x7f0b000f

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iput p1, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/i1;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$95$lambda$94$lambda$93(Lcom/apple/android/music/i1;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildHeaderModelInternal(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 8
    .line 9
    iget-boolean v4, v4, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 10
    .line 11
    const-string v8, "Header"

    .line 12
    .line 13
    const/4 v9, 0x0

    .line 14
    if-eqz v4, :cond_4

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAllArtworkTokens()Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    new-instance v4, Lcom/apple/android/music/p;

    .line 30
    .line 31
    invoke-direct {v4}, Lcom/apple/android/music/p;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v5, v9

    .line 49
    :goto_0
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 50
    .line 51
    .line 52
    iput-object v5, v4, Lcom/apple/android/music/p;->H:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    if-eqz v5, :cond_1

    .line 59
    .line 60
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object v5, v9

    .line 66
    :goto_1
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 67
    .line 68
    .line 69
    iput-object v5, v4, Lcom/apple/android/music/p;->L:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 72
    .line 73
    sget-object v6, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 74
    .line 75
    invoke-virtual {v5, v2, v6, v9, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    if-eqz v3, :cond_2

    .line 80
    .line 81
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    filled-new-array {v3}, [Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-virtual {v5, v6}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 91
    .line 92
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 93
    .line 94
    .line 95
    iput-object v5, v4, Lcom/apple/android/music/p;->x:Landroidx/lifecycle/H;

    .line 96
    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 102
    .line 103
    .line 104
    iput-object v5, v4, Lcom/apple/android/music/p;->y:Ljava/lang/Integer;

    .line 105
    .line 106
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Album;->getTrackEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-direct {v0, v2, v5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getTrackCount(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 115
    .line 116
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    const v8, 0x7f120030

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6, v8, v5, v7}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 136
    .line 137
    .line 138
    iput-object v5, v4, Lcom/apple/android/music/p;->Q:Ljava/lang/String;

    .line 139
    .line 140
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 141
    .line 142
    if-eqz v5, :cond_3

    .line 143
    .line 144
    invoke-interface {v5, v2}, Lo7/A;->d(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/Boolean;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    if-eqz v5, :cond_3

    .line 149
    .line 150
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    :cond_3
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 155
    .line 156
    .line 157
    iput-boolean v1, v4, Lcom/apple/android/music/p;->M:Z

    .line 158
    .line 159
    new-instance v1, Lo7/n;

    .line 160
    .line 161
    invoke-direct {v1, v3, v0, v2}, Lo7/n;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 165
    .line 166
    .line 167
    iput-object v1, v4, Lcom/apple/android/music/p;->k:Lcom/airbnb/epoxy/b0;

    .line 168
    .line 169
    new-instance v1, LG4/f;

    .line 170
    .line 171
    const/4 v2, 0x6

    .line 172
    invoke-direct {v1, v2}, LG4/f;-><init>(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 176
    .line 177
    .line 178
    iput-object v1, v4, Lcom/apple/android/music/p;->l:LG4/f;

    .line 179
    .line 180
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 181
    .line 182
    .line 183
    return-object v9

    .line 184
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    if-eqz v4, :cond_5

    .line 189
    .line 190
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    move-object v10, v4

    .line 195
    goto :goto_2

    .line 196
    :cond_5
    move-object v10, v9

    .line 197
    :goto_2
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 198
    .line 199
    invoke-virtual {v4, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    const-string v11, ""

    .line 210
    .line 211
    if-eqz v4, :cond_f

    .line 212
    .line 213
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    invoke-static {v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 223
    .line 224
    invoke-virtual {v4, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 229
    .line 230
    invoke-virtual {v5, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 235
    .line 236
    sget-object v7, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 237
    .line 238
    invoke-virtual {v6, v2, v7, v3, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    invoke-static {}, Lja/u0;->c()Z

    .line 246
    .line 247
    .line 248
    move-result v6

    .line 249
    if-eqz v6, :cond_7

    .line 250
    .line 251
    if-eqz v3, :cond_6

    .line 252
    .line 253
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    if-nez v6, :cond_8

    .line 258
    .line 259
    :cond_6
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 260
    .line 261
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    goto :goto_3

    .line 269
    :cond_7
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 270
    .line 271
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    :cond_8
    :goto_3
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkColorScheme()Lm7/f;

    .line 279
    .line 280
    .line 281
    move-result-object v7

    .line 282
    invoke-virtual {v7}, Lm7/f;->b()I

    .line 283
    .line 284
    .line 285
    move-result v7

    .line 286
    sget-object v12, Lkk/b;->a:[B

    .line 287
    .line 288
    invoke-static {v7}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v12

    .line 292
    const-string v7, "toHexString(this)"

    .line 293
    .line 294
    invoke-static {v12, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    if-eqz v6, :cond_9

    .line 298
    .line 299
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getImageTraits()[Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v7

    .line 303
    if-eqz v7, :cond_9

    .line 304
    .line 305
    const-string v13, "hasTitle"

    .line 306
    .line 307
    invoke-static {v7, v13}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v7

    .line 311
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    move-object v13, v7

    .line 316
    goto :goto_4

    .line 317
    :cond_9
    move-object v13, v9

    .line 318
    :goto_4
    invoke-direct {v0, v4, v5, v3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getMotionAssetUrl(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    move-object v5, v1

    .line 323
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 324
    .line 325
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkColorScheme()Lm7/f;

    .line 326
    .line 327
    .line 328
    move-result-object v7

    .line 329
    invoke-virtual {v7}, Lm7/c;->d()Z

    .line 330
    .line 331
    .line 332
    move-result v7

    .line 333
    move-object/from16 v16, v6

    .line 334
    .line 335
    move-object v6, v4

    .line 336
    move-object/from16 v4, v16

    .line 337
    .line 338
    invoke-virtual/range {v1 .. v7}, Lcom/apple/android/music/collection/mediaapi/controller/b;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Z)I

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$d;

    .line 343
    .line 344
    invoke-direct {v3, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$d;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 348
    .line 349
    .line 350
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 351
    .line 352
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$g;

    .line 353
    .line 354
    invoke-direct {v7, v4}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$g;-><init>(Le/i;)V

    .line 355
    .line 356
    .line 357
    new-instance v8, Landroidx/lifecycle/d0;

    .line 358
    .line 359
    sget-object v14, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 360
    .line 361
    const-class v15, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 362
    .line 363
    invoke-virtual {v14, v15}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 364
    .line 365
    .line 366
    move-result-object v14

    .line 367
    new-instance v15, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$h;

    .line 368
    .line 369
    invoke-direct {v15, v4}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$h;-><init>(Le/i;)V

    .line 370
    .line 371
    .line 372
    new-instance v9, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$i;

    .line 373
    .line 374
    invoke-direct {v9, v4}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$i;-><init>(Le/i;)V

    .line 375
    .line 376
    .line 377
    invoke-direct {v8, v14, v15, v7, v9}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 378
    .line 379
    .line 380
    invoke-static {v8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$9(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    invoke-virtual {v4}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 389
    .line 390
    .line 391
    iput-object v4, v3, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 392
    .line 393
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 398
    .line 399
    .line 400
    iput-object v4, v3, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 401
    .line 402
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 403
    .line 404
    .line 405
    move-result v4

    .line 406
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 407
    .line 408
    .line 409
    iput-boolean v4, v3, Lcom/apple/android/music/L;->e0:Z

    .line 410
    .line 411
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 412
    .line 413
    .line 414
    move-result-object v4

    .line 415
    if-eqz v4, :cond_a

    .line 416
    .line 417
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v4

    .line 421
    goto :goto_5

    .line 422
    :cond_a
    const/4 v4, 0x0

    .line 423
    :goto_5
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 424
    .line 425
    .line 426
    iput-object v4, v3, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 427
    .line 428
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 429
    .line 430
    invoke-virtual {v4, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->b(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    if-nez v4, :cond_b

    .line 435
    .line 436
    goto :goto_6

    .line 437
    :cond_b
    move-object v11, v4

    .line 438
    :goto_6
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 439
    .line 440
    .line 441
    iput-object v11, v3, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 442
    .line 443
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 444
    .line 445
    iget-boolean v4, v4, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 446
    .line 447
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 448
    .line 449
    .line 450
    move-result-object v4

    .line 451
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 452
    .line 453
    .line 454
    iput-object v4, v3, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 455
    .line 456
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    if-eqz v4, :cond_c

    .line 461
    .line 462
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 463
    .line 464
    .line 465
    move-result-object v4

    .line 466
    if-eqz v4, :cond_c

    .line 467
    .line 468
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    if-eqz v4, :cond_c

    .line 473
    .line 474
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 475
    .line 476
    .line 477
    iput-object v4, v3, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 478
    .line 479
    :cond_c
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkColorScheme()Lm7/f;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    invoke-virtual {v4}, Lm7/f;->b()I

    .line 484
    .line 485
    .line 486
    move-result v4

    .line 487
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 492
    .line 493
    .line 494
    iput-object v4, v3, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 495
    .line 496
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkColorScheme()Lm7/f;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    invoke-virtual {v4}, Lm7/c;->d()Z

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 505
    .line 506
    .line 507
    iput-boolean v4, v3, Lcom/apple/android/music/L;->a0:Z

    .line 508
    .line 509
    invoke-static {v12}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 510
    .line 511
    .line 512
    move-result v4

    .line 513
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 518
    .line 519
    .line 520
    iput-object v4, v3, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 521
    .line 522
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 523
    .line 524
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 525
    .line 526
    .line 527
    iput-object v4, v3, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 528
    .line 529
    if-eqz v5, :cond_d

    .line 530
    .line 531
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 532
    .line 533
    filled-new-array {v5}, [Ljava/lang/String;

    .line 534
    .line 535
    .line 536
    move-result-object v5

    .line 537
    invoke-virtual {v4, v5}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    :cond_d
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 545
    .line 546
    .line 547
    iput-object v1, v3, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 548
    .line 549
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 550
    .line 551
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 556
    .line 557
    .line 558
    iput-boolean v1, v3, Lcom/apple/android/music/L;->b0:Z

    .line 559
    .line 560
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Album;->getContentType()I

    .line 561
    .line 562
    .line 563
    move-result v1

    .line 564
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 569
    .line 570
    .line 571
    iput-object v1, v3, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 572
    .line 573
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 574
    .line 575
    .line 576
    iput-object v6, v3, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 577
    .line 578
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 579
    .line 580
    .line 581
    iput-object v10, v3, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 582
    .line 583
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 584
    .line 585
    if-eqz v1, :cond_e

    .line 586
    .line 587
    invoke-interface {v1}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 588
    .line 589
    .line 590
    move-result-object v1

    .line 591
    if-eqz v1, :cond_e

    .line 592
    .line 593
    invoke-interface {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    goto :goto_7

    .line 598
    :cond_e
    const/4 v9, 0x0

    .line 599
    :goto_7
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 600
    .line 601
    .line 602
    iput-object v9, v3, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 603
    .line 604
    new-instance v1, Lcom/apple/android/music/profiles/e;

    .line 605
    .line 606
    invoke-direct {v1, v0, v2, v10}, Lcom/apple/android/music/profiles/e;-><init>(Lcom/airbnb/epoxy/r;Ljava/io/Serializable;Ljava/io/Serializable;)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 610
    .line 611
    .line 612
    iput-object v1, v3, Lcom/apple/android/music/L;->k:Lcom/airbnb/epoxy/b0;

    .line 613
    .line 614
    new-instance v1, LC2/b;

    .line 615
    .line 616
    const/16 v2, 0x8

    .line 617
    .line 618
    invoke-direct {v1, v0, v2}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 619
    .line 620
    .line 621
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 622
    .line 623
    .line 624
    iput-object v1, v3, Lcom/apple/android/music/L;->l:Lcom/airbnb/epoxy/g0;

    .line 625
    .line 626
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$e;

    .line 627
    .line 628
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 632
    .line 633
    .line 634
    iput-object v1, v3, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

    .line 635
    .line 636
    new-instance v1, LC2/c;

    .line 637
    .line 638
    const/16 v2, 0x9

    .line 639
    .line 640
    invoke-direct {v1, v0, v2}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 644
    .line 645
    .line 646
    iput-object v1, v3, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

    .line 647
    .line 648
    invoke-interface {v0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 649
    .line 650
    .line 651
    return-object v3

    .line 652
    :cond_f
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 653
    .line 654
    instance-of v5, v4, Lcom/apple/android/music/L;

    .line 655
    .line 656
    if-eqz v5, :cond_10

    .line 657
    .line 658
    new-array v2, v3, [Lcom/airbnb/epoxy/w;

    .line 659
    .line 660
    aput-object v4, v2, v1

    .line 661
    .line 662
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/r;->add([Lcom/airbnb/epoxy/w;)V

    .line 663
    .line 664
    .line 665
    return-object v4

    .line 666
    :cond_10
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 667
    .line 668
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 669
    .line 670
    .line 671
    invoke-static {v2, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 672
    .line 673
    .line 674
    move-result-object v1

    .line 675
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->staticUpsellBannerTitle:Ljava/lang/String;

    .line 676
    .line 677
    if-eqz v4, :cond_11

    .line 678
    .line 679
    new-instance v5, Lcom/apple/android/music/o1;

    .line 680
    .line 681
    invoke-direct {v5}, Lcom/apple/android/music/o1;-><init>()V

    .line 682
    .line 683
    .line 684
    const-string v6, "upsell-banner"

    .line 685
    .line 686
    invoke-virtual {v5, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 690
    .line 691
    .line 692
    iput-object v4, v5, Lcom/apple/android/music/o1;->x:Ljava/lang/String;

    .line 693
    .line 694
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 695
    .line 696
    .line 697
    move-result v4

    .line 698
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 699
    .line 700
    .line 701
    move-result-object v4

    .line 702
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 703
    .line 704
    .line 705
    iput-object v4, v5, Lcom/apple/android/music/o1;->y:Ljava/lang/Boolean;

    .line 706
    .line 707
    new-instance v4, LC2/d;

    .line 708
    .line 709
    invoke-direct {v4, v0}, LC2/d;-><init>(Ljava/lang/Object;)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 713
    .line 714
    .line 715
    iput-object v4, v5, Lcom/apple/android/music/o1;->k:Lcom/airbnb/epoxy/b0;

    .line 716
    .line 717
    invoke-interface {v0, v5}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 718
    .line 719
    .line 720
    :cond_11
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$c;

    .line 721
    .line 722
    invoke-direct {v4, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$c;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v4, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 729
    .line 730
    .line 731
    move-result-object v5

    .line 732
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 733
    .line 734
    .line 735
    iput-object v5, v4, Lcom/apple/android/music/K;->Q:Ljava/lang/String;

    .line 736
    .line 737
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 738
    .line 739
    .line 740
    move-result v5

    .line 741
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 742
    .line 743
    .line 744
    iput-boolean v5, v4, Lcom/apple/android/music/K;->a0:Z

    .line 745
    .line 746
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 747
    .line 748
    .line 749
    move-result-object v5

    .line 750
    if-eqz v5, :cond_12

    .line 751
    .line 752
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    goto :goto_8

    .line 757
    :cond_12
    const/4 v5, 0x0

    .line 758
    :goto_8
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 759
    .line 760
    .line 761
    iput-object v5, v4, Lcom/apple/android/music/K;->T:Ljava/lang/String;

    .line 762
    .line 763
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 764
    .line 765
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 766
    .line 767
    .line 768
    move-result-object v5

    .line 769
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 770
    .line 771
    .line 772
    move-result-object v5

    .line 773
    const v6, 0x7f050016

    .line 774
    .line 775
    .line 776
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 777
    .line 778
    .line 779
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 780
    .line 781
    invoke-virtual {v5, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->b(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v5

    .line 785
    if-nez v5, :cond_13

    .line 786
    .line 787
    goto :goto_9

    .line 788
    :cond_13
    move-object v11, v5

    .line 789
    :goto_9
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 790
    .line 791
    .line 792
    iput-object v11, v4, Lcom/apple/android/music/K;->U:Ljava/lang/String;

    .line 793
    .line 794
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 795
    .line 796
    iget-boolean v5, v5, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 797
    .line 798
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 799
    .line 800
    .line 801
    move-result-object v5

    .line 802
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 803
    .line 804
    .line 805
    iput-object v5, v4, Lcom/apple/android/music/K;->W:Ljava/lang/Boolean;

    .line 806
    .line 807
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 808
    .line 809
    .line 810
    move-result-object v5

    .line 811
    if-eqz v5, :cond_14

    .line 812
    .line 813
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 814
    .line 815
    .line 816
    move-result-object v5

    .line 817
    if-eqz v5, :cond_14

    .line 818
    .line 819
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v5

    .line 823
    if-eqz v5, :cond_14

    .line 824
    .line 825
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 826
    .line 827
    .line 828
    iput-object v5, v4, Lcom/apple/android/music/K;->V:Ljava/lang/String;

    .line 829
    .line 830
    :cond_14
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 831
    .line 832
    invoke-virtual {v5, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->h(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 833
    .line 834
    .line 835
    move-result-object v5

    .line 836
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 837
    .line 838
    invoke-virtual {v6, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v6

    .line 842
    invoke-direct {v0, v5, v6, v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getMotionAssetUrl(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v6

    .line 846
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 850
    .line 851
    .line 852
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 853
    .line 854
    sget-object v7, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 855
    .line 856
    invoke-virtual {v5, v2, v7, v1, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    if-eqz v1, :cond_15

    .line 861
    .line 862
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 863
    .line 864
    filled-new-array {v1}, [Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v1

    .line 868
    invoke-virtual {v3, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 869
    .line 870
    .line 871
    :cond_15
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 872
    .line 873
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 874
    .line 875
    .line 876
    iput-object v1, v4, Lcom/apple/android/music/K;->y:Landroidx/lifecycle/H;

    .line 877
    .line 878
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkBGColor()I

    .line 879
    .line 880
    .line 881
    move-result v1

    .line 882
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 883
    .line 884
    .line 885
    move-result-object v1

    .line 886
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 887
    .line 888
    .line 889
    iput-object v1, v4, Lcom/apple/android/music/K;->H:Ljava/lang/Integer;

    .line 890
    .line 891
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 892
    .line 893
    .line 894
    move-result v1

    .line 895
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 896
    .line 897
    .line 898
    iput-boolean v1, v4, Lcom/apple/android/music/K;->b0:Z

    .line 899
    .line 900
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getColorScheme()Lm7/f;

    .line 901
    .line 902
    .line 903
    move-result-object v1

    .line 904
    iget v1, v1, Lm7/f;->j:I

    .line 905
    .line 906
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 907
    .line 908
    .line 909
    move-result-object v1

    .line 910
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 911
    .line 912
    .line 913
    iput-object v1, v4, Lcom/apple/android/music/K;->d0:Ljava/lang/Integer;

    .line 914
    .line 915
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 916
    .line 917
    .line 918
    iput-object v6, v4, Lcom/apple/android/music/K;->L:Ljava/lang/String;

    .line 919
    .line 920
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 921
    .line 922
    .line 923
    iput-object v10, v4, Lcom/apple/android/music/K;->Y:Ljava/lang/Integer;

    .line 924
    .line 925
    const v1, 0x7f08078a

    .line 926
    .line 927
    .line 928
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 929
    .line 930
    .line 931
    move-result-object v1

    .line 932
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 933
    .line 934
    .line 935
    iput-object v1, v4, Lcom/apple/android/music/K;->M:Ljava/lang/Integer;

    .line 936
    .line 937
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 938
    .line 939
    if-eqz v1, :cond_16

    .line 940
    .line 941
    invoke-interface {v1}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 942
    .line 943
    .line 944
    move-result-object v1

    .line 945
    if-eqz v1, :cond_16

    .line 946
    .line 947
    invoke-interface {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 948
    .line 949
    .line 950
    move-result-object v9

    .line 951
    goto :goto_a

    .line 952
    :cond_16
    const/4 v9, 0x0

    .line 953
    :goto_a
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 954
    .line 955
    .line 956
    iput-object v9, v4, Lcom/apple/android/music/K;->c0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 957
    .line 958
    new-instance v1, Lo7/y;

    .line 959
    .line 960
    invoke-direct {v1, v0, v2, v10}, Lo7/y;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;)V

    .line 961
    .line 962
    .line 963
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 964
    .line 965
    .line 966
    iput-object v1, v4, Lcom/apple/android/music/K;->k:Lcom/airbnb/epoxy/b0;

    .line 967
    .line 968
    new-instance v1, LC2/f;

    .line 969
    .line 970
    invoke-direct {v1, v0}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 971
    .line 972
    .line 973
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 974
    .line 975
    .line 976
    iput-object v1, v4, Lcom/apple/android/music/K;->l:Lcom/airbnb/epoxy/g0;

    .line 977
    .line 978
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$f;

    .line 979
    .line 980
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 984
    .line 985
    .line 986
    iput-object v1, v4, Lcom/apple/android/music/K;->x:Lcom/airbnb/epoxy/h0;

    .line 987
    .line 988
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 989
    .line 990
    .line 991
    return-object v4
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$17(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 2

    .line 1
    const/4 p3, 0x0

    .line 2
    if-eqz p4, :cond_0

    .line 3
    .line 4
    iget-object p4, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p4, p3

    .line 8
    :goto_0
    instance-of p5, p4, Lq8/M3;

    .line 9
    .line 10
    if-eqz p5, :cond_1

    .line 11
    .line 12
    check-cast p4, Lq8/M3;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p4, p3

    .line 16
    :goto_1
    if-eqz p4, :cond_6

    .line 17
    .line 18
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->r(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V

    .line 28
    .line 29
    .line 30
    iget-object p5, p4, Lq8/M3;->m0:Landroid/view/TextureView;

    .line 31
    .line 32
    const-string v0, "motionView"

    .line 33
    .line 34
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p4, Lq8/M3;->s0:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {p0, p5, v0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->startCatalogHeaderMotionIfNeeded(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 47
    .line 48
    iget-boolean p5, p5, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 49
    .line 50
    iget-object v0, p4, Lq8/M3;->p0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 51
    .line 52
    if-eqz p5, :cond_3

    .line 53
    .line 54
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 55
    .line 56
    if-eqz p5, :cond_2

    .line 57
    .line 58
    invoke-interface {p5, p1}, Lo7/A;->d(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/Boolean;

    .line 59
    .line 60
    .line 61
    move-result-object p5

    .line 62
    if-eqz p5, :cond_2

    .line 63
    .line 64
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p5

    .line 68
    goto :goto_2

    .line 69
    :cond_2
    const/4 p5, 0x0

    .line 70
    :goto_2
    invoke-virtual {v0, p5}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 74
    .line 75
    if-eqz p5, :cond_4

    .line 76
    .line 77
    new-instance p5, Lo7/k;

    .line 78
    .line 79
    invoke-direct {p5, p0, p1}, Lo7/k;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p5}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    new-instance p5, Lo7/l;

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-direct {p5, p0, v0, p1}, Lo7/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p4, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    invoke-virtual {v0, p5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    iget-object p5, p4, Lq8/M3;->n0:Lq8/n1;

    .line 97
    .line 98
    const-string v0, "playbackButtonsUber"

    .line 99
    .line 100
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setupPlaybackButtonListeners(Lq8/n1;)V

    .line 104
    .line 105
    .line 106
    new-instance p5, Lo7/m;

    .line 107
    .line 108
    const/4 v0, 0x0

    .line 109
    invoke-direct {p5, p0, v0, p1}, Lo7/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p4, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 113
    .line 114
    invoke-virtual {p1, p5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 118
    .line 119
    if-eqz p1, :cond_5

    .line 120
    .line 121
    invoke-interface {p1}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    :cond_5
    invoke-virtual {p4, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p4, Lq8/M3;->X:Lq8/Db;

    .line 129
    .line 130
    iget-object p1, p1, Lq8/Db;->X:Landroid/widget/LinearLayout;

    .line 131
    .line 132
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setAudioBadgingListeners(Landroid/view/ViewGroup;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p4, Lq8/M3;->Z:Lcom/google/android/flexbox/FlexboxLayout;

    .line 136
    .line 137
    const-string p3, "captionAndAudioBadgesFlexbox"

    .line 138
    .line 139
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$j;

    .line 143
    .line 144
    invoke-direct {p3, p1, p4, p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$j;-><init>(Lcom/google/android/flexbox/FlexboxLayout;Lq8/M3;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/Integer;)V

    .line 145
    .line 146
    .line 147
    invoke-static {p1, p3}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 148
    .line 149
    .line 150
    :cond_6
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, p0, p1}, Lo7/A;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 22
    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2, p0, p1}, Lo7/A;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/t0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p2, v0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_1
    invoke-virtual {p0, p2, v0}, Lo7/E;->N0(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$19(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p2, p1

    .line 8
    :goto_0
    instance-of v0, p2, Lq8/M3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p2, Lq8/M3;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p2, p1

    .line 16
    :goto_1
    if-eqz p2, :cond_3

    .line 17
    .line 18
    iget-object v0, p2, Lq8/M3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p2, Lq8/M3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p2, Lq8/M3;->X:Lq8/Db;

    .line 32
    .line 33
    iget-object v0, v0, Lq8/Db;->X:Landroid/widget/LinearLayout;

    .line 34
    .line 35
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->clearAudioBadgingListeners(Landroid/view/ViewGroup;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p2, Lq8/M3;->p0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p2, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p2, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p2, Lq8/M3;->n0:Lq8/n1;

    .line 54
    .line 55
    iget-object v0, v0, Lq8/n1;->Y:Landroid/widget/LinearLayout;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move-object v0, p1

    .line 61
    :goto_2
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->clearPlaybackButtonListeners(Landroid/view/ViewGroup;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$20(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    if-eq p3, p1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$21$lambda$9(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "Lcom/apple/android/music/common/MainActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/common/MainActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final buildHeaderModelInternal$lambda$33$lambda$32$lambda$31(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/o1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/me;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/me;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    new-instance p2, Lcom/apple/android/music/profiles/V;

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/profiles/V;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, Lq8/me;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/r;->h(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$44$lambda$41(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 1
    const/4 p3, 0x0

    .line 2
    if-eqz p4, :cond_0

    .line 3
    .line 4
    iget-object p4, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p4, p3

    .line 8
    :goto_0
    instance-of p5, p4, Lq8/J3;

    .line 9
    .line 10
    if-eqz p5, :cond_1

    .line 11
    .line 12
    check-cast p4, Lq8/J3;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p4, p3

    .line 16
    :goto_1
    if-eqz p4, :cond_6

    .line 17
    .line 18
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 19
    .line 20
    iget-boolean p5, p5, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 21
    .line 22
    iget-object v0, p4, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 23
    .line 24
    if-eqz p5, :cond_3

    .line 25
    .line 26
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 27
    .line 28
    if-eqz p5, :cond_2

    .line 29
    .line 30
    invoke-interface {p5, p1}, Lo7/A;->d(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p5

    .line 34
    if-eqz p5, :cond_2

    .line 35
    .line 36
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p5

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/4 p5, 0x0

    .line 42
    :goto_2
    invoke-virtual {v0, p5}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 46
    .line 47
    if-eqz p5, :cond_4

    .line 48
    .line 49
    new-instance p5, Lo7/w;

    .line 50
    .line 51
    invoke-direct {p5, p0, p1}, Lo7/w;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p5}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 55
    .line 56
    .line 57
    :cond_4
    new-instance p5, Lo7/x;

    .line 58
    .line 59
    invoke-direct {p5, p0, p1}, Lo7/x;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p4, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-virtual {v0, p5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 65
    .line 66
    .line 67
    iget-object p5, p4, Lq8/J3;->l0:Lq8/n1;

    .line 68
    .line 69
    const-string v0, "playbackButtons"

    .line 70
    .line 71
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-direct {p0, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setupPlaybackButtonListeners(Lq8/n1;)V

    .line 75
    .line 76
    .line 77
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 78
    .line 79
    if-eqz p5, :cond_5

    .line 80
    .line 81
    invoke-interface {p5}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    :cond_5
    invoke-virtual {p4, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 86
    .line 87
    .line 88
    sget-object p3, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 89
    .line 90
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 91
    .line 92
    invoke-direct {p0, p1, p3, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V

    .line 93
    .line 94
    .line 95
    new-instance p3, Lfb/a;

    .line 96
    .line 97
    const/4 p5, 0x1

    .line 98
    invoke-direct {p3, p0, p1, p5}, Lfb/a;-><init>(Lcom/airbnb/epoxy/Typed2EpoxyController;Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    iget-object p5, p4, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 102
    .line 103
    invoke-virtual {p5, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
    iget-object p3, p4, Lq8/J3;->Z:Lq8/Db;

    .line 107
    .line 108
    iget-object p3, p3, Lq8/Db;->X:Landroid/widget/LinearLayout;

    .line 109
    .line 110
    invoke-direct {p0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setAudioBadgingListeners(Landroid/view/ViewGroup;)V

    .line 111
    .line 112
    .line 113
    iget-object p3, p4, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 114
    .line 115
    const-string p5, "videoTexture"

    .line 116
    .line 117
    invoke-static {p3, p5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iget-object p5, p4, Lq8/J3;->s0:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-direct {p0, p3, p5, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->startCatalogHeaderMotionIfNeeded(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object p1, p4, Lq8/J3;->b0:Lcom/google/android/flexbox/FlexboxLayout;

    .line 130
    .line 131
    const-string p3, "captionAndAudioBadgesFlexbox"

    .line 132
    .line 133
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;

    .line 137
    .line 138
    invoke-direct {p3, p1, p4, p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$k;-><init>(Lcom/google/android/flexbox/FlexboxLayout;Lq8/J3;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/Integer;)V

    .line 139
    .line 140
    .line 141
    invoke-static {p1, p3}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 142
    .line 143
    .line 144
    :cond_6
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, p0, p1}, Lo7/A;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 22
    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2, p0, p1}, Lo7/A;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/t0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p2, v0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_1
    invoke-virtual {p0, p2, v0}, Lo7/E;->N0(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$44$lambda$43(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p2, p1

    .line 8
    :goto_0
    instance-of v0, p2, Lq8/J3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p2, Lq8/J3;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p2, p1

    .line 16
    :goto_1
    if-eqz p2, :cond_4

    .line 17
    .line 18
    iget-object v0, p2, Lq8/J3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p2, Lq8/J3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v0, p2, Lq8/J3;->Z:Lq8/Db;

    .line 34
    .line 35
    iget-object v0, v0, Lq8/Db;->X:Landroid/widget/LinearLayout;

    .line 36
    .line 37
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->clearAudioBadgingListeners(Landroid/view/ViewGroup;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p2, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p2, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p2, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p2, Lq8/J3;->l0:Lq8/n1;

    .line 56
    .line 57
    iget-object v0, v0, Lq8/n1;->Y:Landroid/widget/LinearLayout;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move-object v0, p1

    .line 63
    :goto_2
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->clearPlaybackButtonListeners(Landroid/view/ViewGroup;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$8$lambda$5(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 1
    const/4 p3, 0x0

    .line 2
    if-eqz p4, :cond_0

    .line 3
    .line 4
    iget-object p4, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p4, p3

    .line 8
    :goto_0
    instance-of p5, p4, Lq8/n0;

    .line 9
    .line 10
    if-eqz p5, :cond_1

    .line 11
    .line 12
    check-cast p4, Lq8/n0;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p4, p3

    .line 16
    :goto_1
    if-eqz p4, :cond_3

    .line 17
    .line 18
    new-instance p5, Lo7/j;

    .line 19
    .line 20
    invoke-direct {p5, p0, p2}, Lo7/j;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p4, Lq8/n0;->c0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 24
    .line 25
    invoke-virtual {v0, p5}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 26
    .line 27
    .line 28
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 29
    .line 30
    if-eqz p5, :cond_2

    .line 31
    .line 32
    invoke-interface {p5}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    :cond_2
    invoke-virtual {p4, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 37
    .line 38
    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    sget-object p1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 42
    .line 43
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 44
    .line 45
    invoke-direct {p0, p2, p1, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, p0, p1}, Lo7/A;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 22
    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2, p0, p1}, Lo7/A;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private static final buildHeaderModelInternal$lambda$8$lambda$7(Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p1, p0

    .line 8
    :goto_0
    instance-of v0, p1, Lq8/n0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p1, Lq8/n0;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p1, p0

    .line 16
    :goto_1
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object v0, p1, Lq8/n0;->c0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p0}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method private final buildModelsInternal(Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v6, 0x1

    .line 4
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "KEY_COLLECTION_ID"

    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v7, 0x0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isMasteredForItunes()Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    move v8, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move v8, v7

    .line 39
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/Album;->getTrackEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const-string v2, "tracks"

    .line 50
    .line 51
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    move-object v3, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v3, 0x0

    .line 66
    :goto_1
    if-eqz v5, :cond_35

    .line 67
    .line 68
    array-length v10, v5

    .line 69
    move v4, v7

    .line 70
    move v11, v4

    .line 71
    :goto_2
    if-ge v11, v10, :cond_34

    .line 72
    .line 73
    aget-object v2, v5, v11

    .line 74
    .line 75
    add-int/lit8 v12, v4, 0x1

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-nez v0, :cond_3

    .line 82
    .line 83
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-object v4, v3

    .line 87
    move-object v9, v5

    .line 88
    :goto_3
    move-object/from16 v3, p1

    .line 89
    .line 90
    goto/16 :goto_1d

    .line 91
    .line 92
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    const/16 v13, 0x23

    .line 97
    .line 98
    if-ne v0, v13, :cond_16

    .line 99
    .line 100
    new-instance v13, Lcom/apple/android/music/J;

    .line 101
    .line 102
    invoke-direct {v13}, Lcom/apple/android/music/J;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    new-instance v15, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string v9, "albumWorkItem:"

    .line 116
    .line 117
    invoke-direct {v15, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v9, "-"

    .line 124
    .line 125
    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v0, ":listItem"

    .line 132
    .line 133
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v13, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    if-eqz v0, :cond_4

    .line 148
    .line 149
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 150
    .line 151
    .line 152
    iput-object v0, v13, Lcom/apple/android/music/J;->x:Ljava/lang/String;

    .line 153
    .line 154
    :cond_4
    invoke-static {v12, v5}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    if-eqz v0, :cond_5

    .line 161
    .line 162
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    if-eqz v0, :cond_5

    .line 167
    .line 168
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    goto :goto_4

    .line 173
    :cond_5
    const/4 v0, 0x0

    .line 174
    :goto_4
    invoke-static {v12, v5}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 179
    .line 180
    if-eqz v9, :cond_6

    .line 181
    .line 182
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    if-eqz v9, :cond_6

    .line 187
    .line 188
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v9

    .line 192
    goto :goto_5

    .line 193
    :cond_6
    const/4 v9, 0x0

    .line 194
    :goto_5
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 195
    .line 196
    .line 197
    move-result-object v14

    .line 198
    if-eqz v14, :cond_7

    .line 199
    .line 200
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v14

    .line 204
    goto :goto_6

    .line 205
    :cond_7
    const/4 v14, 0x0

    .line 206
    :goto_6
    if-nez v14, :cond_8

    .line 207
    .line 208
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 209
    .line 210
    .line 211
    move-result-object v14

    .line 212
    if-eqz v14, :cond_8

    .line 213
    .line 214
    invoke-virtual {v14, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtistName(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    sget-object v14, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    :cond_8
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 220
    .line 221
    .line 222
    move-result-object v14

    .line 223
    if-eqz v14, :cond_9

    .line 224
    .line 225
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v14

    .line 229
    goto :goto_7

    .line 230
    :cond_9
    const/4 v14, 0x0

    .line 231
    :goto_7
    invoke-static {v14, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v14

    .line 235
    const v15, 0x7f14028b

    .line 236
    .line 237
    .line 238
    if-nez v14, :cond_d

    .line 239
    .line 240
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 241
    .line 242
    .line 243
    move-result-object v9

    .line 244
    if-eqz v9, :cond_a

    .line 245
    .line 246
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    goto :goto_8

    .line 251
    :cond_a
    const/4 v9, 0x0

    .line 252
    :goto_8
    if-eqz v9, :cond_c

    .line 253
    .line 254
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 255
    .line 256
    .line 257
    move-result-object v9

    .line 258
    if-eqz v9, :cond_12

    .line 259
    .line 260
    iget-object v14, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 261
    .line 262
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    if-eqz v15, :cond_b

    .line 267
    .line 268
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v15

    .line 272
    goto :goto_9

    .line 273
    :cond_b
    const/4 v15, 0x0

    .line 274
    :goto_9
    filled-new-array {v15, v0}, [Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    const v15, 0x7f1402fe

    .line 279
    .line 280
    .line 281
    invoke-virtual {v14, v15, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v9, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setSubtitle(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 289
    .line 290
    goto :goto_b

    .line 291
    :cond_c
    if-eqz v0, :cond_12

    .line 292
    .line 293
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 294
    .line 295
    .line 296
    move-result-object v9

    .line 297
    if-eqz v9, :cond_12

    .line 298
    .line 299
    iget-object v14, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 300
    .line 301
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-virtual {v14, v15, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {v9, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setSubtitle(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 313
    .line 314
    goto :goto_b

    .line 315
    :cond_d
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    if-eqz v0, :cond_e

    .line 320
    .line 321
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    if-nez v0, :cond_f

    .line 326
    .line 327
    :cond_e
    move-object v0, v9

    .line 328
    :cond_f
    if-eqz v0, :cond_12

    .line 329
    .line 330
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-eqz v0, :cond_12

    .line 335
    .line 336
    iget-object v14, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 337
    .line 338
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 339
    .line 340
    .line 341
    move-result-object v17

    .line 342
    if-eqz v17, :cond_11

    .line 343
    .line 344
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v17

    .line 348
    if-nez v17, :cond_10

    .line 349
    .line 350
    goto :goto_a

    .line 351
    :cond_10
    move-object/from16 v9, v17

    .line 352
    .line 353
    :cond_11
    :goto_a
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v9

    .line 357
    invoke-virtual {v14, v15, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    invoke-virtual {v0, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setSubtitle(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 365
    .line 366
    :cond_12
    :goto_b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    if-eqz v0, :cond_13

    .line 371
    .line 372
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSubtitle()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    goto :goto_c

    .line 377
    :cond_13
    const/4 v0, 0x0

    .line 378
    :goto_c
    if-eqz v0, :cond_15

    .line 379
    .line 380
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    if-eqz v0, :cond_14

    .line 385
    .line 386
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSubtitle()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    goto :goto_d

    .line 391
    :cond_14
    const/4 v0, 0x0

    .line 392
    :goto_d
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 393
    .line 394
    .line 395
    iput-object v0, v13, Lcom/apple/android/music/J;->y:Ljava/lang/String;

    .line 396
    .line 397
    :cond_15
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 406
    .line 407
    .line 408
    iput-object v0, v13, Lcom/apple/android/music/J;->H:Ljava/lang/Boolean;

    .line 409
    .line 410
    new-instance v0, Lo7/r;

    .line 411
    .line 412
    move-object v2, v1

    .line 413
    move v1, v4

    .line 414
    move-object v4, v3

    .line 415
    move-object/from16 v3, p1

    .line 416
    .line 417
    invoke-direct/range {v0 .. v5}, Lo7/r;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 418
    .line 419
    .line 420
    move-object v1, v2

    .line 421
    move-object v3, v4

    .line 422
    move-object v9, v5

    .line 423
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 424
    .line 425
    .line 426
    iput-object v0, v13, Lcom/apple/android/music/J;->k:Lo7/r;

    .line 427
    .line 428
    new-instance v0, LA6/f;

    .line 429
    .line 430
    const/4 v2, 0x3

    .line 431
    invoke-direct {v0, v2}, LA6/f;-><init>(I)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 435
    .line 436
    .line 437
    iput-object v0, v13, Lcom/apple/android/music/J;->l:LA6/f;

    .line 438
    .line 439
    invoke-interface {v1, v13}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 440
    .line 441
    .line 442
    move-object v4, v3

    .line 443
    goto/16 :goto_3

    .line 444
    .line 445
    :cond_16
    move-object v9, v5

    .line 446
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 453
    .line 454
    .line 455
    new-instance v13, Lq7/c;

    .line 456
    .line 457
    invoke-direct {v13, v2}, Lq7/b;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->constructTrackItemId(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-virtual {v13, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    if-eqz v0, :cond_17

    .line 472
    .line 473
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    iget-object v14, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->idsToIndex:Ljava/util/Map;

    .line 478
    .line 479
    invoke-interface {v14, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 480
    .line 481
    .line 482
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 483
    .line 484
    :cond_17
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getItemTitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    if-eqz v0, :cond_18

    .line 489
    .line 490
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 491
    .line 492
    .line 493
    iput-object v0, v13, Lq7/b;->l:Ljava/lang/String;

    .line 494
    .line 495
    :cond_18
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    if-eqz v0, :cond_19

    .line 500
    .line 501
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    goto :goto_e

    .line 506
    :cond_19
    const/4 v0, 0x0

    .line 507
    :goto_e
    if-eqz v0, :cond_1b

    .line 508
    .line 509
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    if-eqz v0, :cond_1a

    .line 514
    .line 515
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    goto :goto_f

    .line 520
    :cond_1a
    const/4 v0, 0x0

    .line 521
    :goto_f
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 526
    .line 527
    .line 528
    iput-object v0, v13, Lq7/b;->L:Ljava/lang/String;

    .line 529
    .line 530
    :cond_1b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    if-eqz v0, :cond_1c

    .line 535
    .line 536
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    if-eqz v0, :cond_1c

    .line 541
    .line 542
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 543
    .line 544
    .line 545
    move-result v0

    .line 546
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 547
    .line 548
    .line 549
    iput-boolean v0, v13, Lq7/b;->H:Z

    .line 550
    .line 551
    :cond_1c
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    if-eqz v0, :cond_1d

    .line 556
    .line 557
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getContentRating()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    goto :goto_10

    .line 562
    :cond_1d
    const/4 v0, 0x0

    .line 563
    :goto_10
    if-eqz v0, :cond_1f

    .line 564
    .line 565
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 566
    .line 567
    .line 568
    move-result v0

    .line 569
    if-nez v0, :cond_1e

    .line 570
    .line 571
    goto :goto_11

    .line 572
    :cond_1e
    move v0, v7

    .line 573
    goto :goto_12

    .line 574
    :cond_1f
    :goto_11
    move v0, v6

    .line 575
    :goto_12
    xor-int/2addr v0, v6

    .line 576
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 577
    .line 578
    .line 579
    iput-boolean v0, v13, Lq7/b;->T:Z

    .line 580
    .line 581
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 582
    .line 583
    .line 584
    move-result v0

    .line 585
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 586
    .line 587
    .line 588
    iput-boolean v0, v13, Lq7/b;->W:Z

    .line 589
    .line 590
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 591
    .line 592
    iget-boolean v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 593
    .line 594
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 595
    .line 596
    .line 597
    iput-boolean v0, v13, Lq7/b;->U:Z

    .line 598
    .line 599
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    if-eqz v0, :cond_20

    .line 604
    .line 605
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    if-eqz v0, :cond_20

    .line 610
    .line 611
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 612
    .line 613
    .line 614
    move-result v0

    .line 615
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 616
    .line 617
    .line 618
    iput-boolean v0, v13, Lq7/b;->b0:Z

    .line 619
    .line 620
    :cond_20
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    if-eqz v0, :cond_21

    .line 625
    .line 626
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviewProgress()Ljava/lang/Float;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    if-eqz v0, :cond_21

    .line 631
    .line 632
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 633
    .line 634
    .line 635
    move-result v0

    .line 636
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 637
    .line 638
    .line 639
    iput v0, v13, Lq7/b;->c0:F

    .line 640
    .line 641
    :cond_21
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 642
    .line 643
    .line 644
    move-result-object v0

    .line 645
    if-eqz v0, :cond_22

    .line 646
    .line 647
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    if-eqz v0, :cond_22

    .line 652
    .line 653
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 654
    .line 655
    .line 656
    move-result-wide v14

    .line 657
    invoke-static {v14, v15}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->d(J)Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v0

    .line 661
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 662
    .line 663
    .line 664
    iput-object v0, v13, Lq7/b;->M:Ljava/lang/String;

    .line 665
    .line 666
    :cond_22
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 667
    .line 668
    if-eqz v0, :cond_23

    .line 669
    .line 670
    invoke-interface {v0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    if-eqz v0, :cond_23

    .line 675
    .line 676
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getHighlightedTrackId()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    goto :goto_13

    .line 681
    :cond_23
    const/4 v0, 0x0

    .line 682
    :goto_13
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 683
    .line 684
    .line 685
    iput-object v0, v13, Lq7/b;->Q:Ljava/lang/String;

    .line 686
    .line 687
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 688
    .line 689
    iget-boolean v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 690
    .line 691
    if-eqz v0, :cond_24

    .line 692
    .line 693
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 694
    .line 695
    if-eqz v0, :cond_24

    .line 696
    .line 697
    invoke-interface {v0, v2}, Lo7/A;->isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    if-eqz v0, :cond_24

    .line 702
    .line 703
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 704
    .line 705
    .line 706
    move-result v0

    .line 707
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 708
    .line 709
    .line 710
    iput-boolean v0, v13, Lq7/b;->V:Z

    .line 711
    .line 712
    :cond_24
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getTrackSubTitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    if-eqz v0, :cond_25

    .line 717
    .line 718
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 719
    .line 720
    .line 721
    iput-object v0, v13, Lq7/b;->x:Ljava/lang/String;

    .line 722
    .line 723
    :cond_25
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    if-eqz v0, :cond_26

    .line 728
    .line 729
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v0

    .line 733
    goto :goto_14

    .line 734
    :cond_26
    const/4 v0, 0x0

    .line 735
    :goto_14
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 736
    .line 737
    .line 738
    move-result-object v5

    .line 739
    if-eqz v5, :cond_27

    .line 740
    .line 741
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v5

    .line 745
    goto :goto_15

    .line 746
    :cond_27
    const/4 v5, 0x0

    .line 747
    :goto_15
    invoke-static {v0, v5, v7}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 748
    .line 749
    .line 750
    move-result v0

    .line 751
    if-nez v0, :cond_2a

    .line 752
    .line 753
    instance-of v0, v2, Lcom/apple/android/music/mediaapi/models/Song;

    .line 754
    .line 755
    if-eqz v0, :cond_28

    .line 756
    .line 757
    move-object v0, v2

    .line 758
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 759
    .line 760
    goto :goto_16

    .line 761
    :cond_28
    const/4 v0, 0x0

    .line 762
    :goto_16
    if-eqz v0, :cond_29

    .line 763
    .line 764
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Song;->getParentEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 765
    .line 766
    .line 767
    move-result-object v0

    .line 768
    goto :goto_17

    .line 769
    :cond_29
    const/4 v0, 0x0

    .line 770
    :goto_17
    instance-of v0, v0, Lcom/apple/android/music/mediaapi/models/Work;

    .line 771
    .line 772
    if-nez v0, :cond_2a

    .line 773
    .line 774
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 775
    .line 776
    .line 777
    iput-boolean v6, v13, Lq7/b;->X:Z

    .line 778
    .line 779
    :cond_2a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    sget-object v5, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 784
    .line 785
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 786
    .line 787
    .line 788
    move-result-object v5

    .line 789
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v0

    .line 793
    if-eqz v0, :cond_2b

    .line 794
    .line 795
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 796
    .line 797
    .line 798
    iput-boolean v6, v13, Lq7/b;->Y:Z

    .line 799
    .line 800
    :cond_2b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 801
    .line 802
    .line 803
    move-result v0

    .line 804
    if-eqz v0, :cond_2e

    .line 805
    .line 806
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    if-eqz v0, :cond_2d

    .line 811
    .line 812
    instance-of v0, v2, Lcom/apple/android/music/mediaapi/models/Song;

    .line 813
    .line 814
    if-nez v0, :cond_2c

    .line 815
    .line 816
    instance-of v0, v2, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 817
    .line 818
    if-eqz v0, :cond_2d

    .line 819
    .line 820
    :cond_2c
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 821
    .line 822
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 823
    .line 824
    .line 825
    invoke-static {v2}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 826
    .line 827
    .line 828
    move-result v0

    .line 829
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 830
    .line 831
    .line 832
    iput v0, v13, Lq7/b;->Z:I

    .line 833
    .line 834
    :cond_2d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 835
    .line 836
    goto :goto_18

    .line 837
    :cond_2e
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 838
    .line 839
    .line 840
    const/16 v0, 0x64

    .line 841
    .line 842
    iput v0, v13, Lq7/b;->Z:I

    .line 843
    .line 844
    :goto_18
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    if-eqz v0, :cond_2f

    .line 849
    .line 850
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 851
    .line 852
    .line 853
    move-result v0

    .line 854
    if-ne v0, v6, :cond_2f

    .line 855
    .line 856
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    if-eqz v0, :cond_30

    .line 861
    .line 862
    const/4 v5, 0x0

    .line 863
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 864
    .line 865
    .line 866
    move-result-object v5

    .line 867
    invoke-virtual {v0, v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 868
    .line 869
    .line 870
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 871
    .line 872
    goto :goto_19

    .line 873
    :cond_2f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 874
    .line 875
    .line 876
    move-result-object v0

    .line 877
    if-eqz v0, :cond_30

    .line 878
    .line 879
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    if-eqz v0, :cond_30

    .line 884
    .line 885
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 886
    .line 887
    .line 888
    move-result v0

    .line 889
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 890
    .line 891
    .line 892
    iput v0, v13, Lq7/b;->a0:F

    .line 893
    .line 894
    :cond_30
    :goto_19
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 895
    .line 896
    if-eqz v0, :cond_31

    .line 897
    .line 898
    invoke-interface {v0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 899
    .line 900
    .line 901
    move-result-object v0

    .line 902
    goto :goto_1a

    .line 903
    :cond_31
    const/4 v0, 0x0

    .line 904
    :goto_1a
    instance-of v5, v0, Lcom/apple/android/music/common/BaseViewModel;

    .line 905
    .line 906
    if-eqz v5, :cond_32

    .line 907
    .line 908
    check-cast v0, Lcom/apple/android/music/common/BaseViewModel;

    .line 909
    .line 910
    goto :goto_1b

    .line 911
    :cond_32
    const/4 v0, 0x0

    .line 912
    :goto_1b
    if-eqz v0, :cond_33

    .line 913
    .line 914
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 915
    .line 916
    .line 917
    move-result v0

    .line 918
    if-nez v0, :cond_33

    .line 919
    .line 920
    move v0, v6

    .line 921
    goto :goto_1c

    .line 922
    :cond_33
    move v0, v7

    .line 923
    :goto_1c
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 924
    .line 925
    .line 926
    iput-boolean v0, v13, Lq7/b;->d0:Z

    .line 927
    .line 928
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isPopular()Z

    .line 929
    .line 930
    .line 931
    move-result v0

    .line 932
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 933
    .line 934
    .line 935
    iput-boolean v0, v13, Lq7/b;->y:Z

    .line 936
    .line 937
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 938
    .line 939
    .line 940
    move-result v0

    .line 941
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 942
    .line 943
    .line 944
    iput-boolean v0, v13, Lq7/b;->e0:Z

    .line 945
    .line 946
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getColorScheme()Lm7/f;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 951
    .line 952
    .line 953
    iput-object v0, v13, Lq7/b;->f0:Lm7/f;

    .line 954
    .line 955
    new-instance v0, Lo7/s;

    .line 956
    .line 957
    move-object/from16 v5, p1

    .line 958
    .line 959
    invoke-direct/range {v0 .. v5}, Lo7/s;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/mediaapi/models/Album;)V

    .line 960
    .line 961
    .line 962
    move-object/from16 v18, v5

    .line 963
    .line 964
    move-object v5, v0

    .line 965
    move v0, v4

    .line 966
    move-object v4, v3

    .line 967
    move-object/from16 v3, v18

    .line 968
    .line 969
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 970
    .line 971
    .line 972
    new-instance v14, Lcom/airbnb/epoxy/q0;

    .line 973
    .line 974
    invoke-direct {v14, v5}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 975
    .line 976
    .line 977
    iput-object v14, v13, Lq7/b;->g0:Lcom/airbnb/epoxy/q0;

    .line 978
    .line 979
    new-instance v5, Lo7/t;

    .line 980
    .line 981
    invoke-direct {v5, v1, v3, v2, v0}, Lo7/t;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 982
    .line 983
    .line 984
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 985
    .line 986
    .line 987
    new-instance v0, Lcom/airbnb/epoxy/q0;

    .line 988
    .line 989
    invoke-direct {v0, v5}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/f0;)V

    .line 990
    .line 991
    .line 992
    iput-object v0, v13, Lq7/b;->h0:Lcom/airbnb/epoxy/q0;

    .line 993
    .line 994
    new-instance v0, Lcom/apple/android/music/common/actionsheet/a0;

    .line 995
    .line 996
    invoke-direct {v0, v6, v3, v1, v2}, Lcom/apple/android/music/common/actionsheet/a0;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 997
    .line 998
    .line 999
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1000
    .line 1001
    .line 1002
    iput-object v0, v13, Lq7/c;->l0:Lcom/apple/android/music/common/actionsheet/a0;

    .line 1003
    .line 1004
    new-instance v0, LG4/A;

    .line 1005
    .line 1006
    const/16 v2, 0x8

    .line 1007
    .line 1008
    invoke-direct {v0, v2}, LG4/A;-><init>(I)V

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1012
    .line 1013
    .line 1014
    iput-object v0, v13, Lq7/c;->m0:LG4/A;

    .line 1015
    .line 1016
    invoke-interface {v1, v13}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1017
    .line 1018
    .line 1019
    :goto_1d
    add-int/2addr v11, v6

    .line 1020
    move-object v3, v4

    .line 1021
    move-object v5, v9

    .line 1022
    move v4, v12

    .line 1023
    goto/16 :goto_2

    .line 1024
    .line 1025
    :cond_34
    move-object/from16 v3, p1

    .line 1026
    .line 1027
    move-object v9, v5

    .line 1028
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1029
    .line 1030
    goto :goto_1e

    .line 1031
    :cond_35
    move-object/from16 v3, p1

    .line 1032
    .line 1033
    move-object v9, v5

    .line 1034
    :goto_1e
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v0

    .line 1038
    if-eqz v0, :cond_36

    .line 1039
    .line 1040
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v0

    .line 1044
    if-eqz v0, :cond_36

    .line 1045
    .line 1046
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1047
    .line 1048
    .line 1049
    move-result v0

    .line 1050
    goto :goto_1f

    .line 1051
    :cond_36
    move v0, v7

    .line 1052
    :goto_1f
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v2

    .line 1056
    instance-of v4, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 1057
    .line 1058
    if-eqz v4, :cond_37

    .line 1059
    .line 1060
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 1061
    .line 1062
    goto :goto_20

    .line 1063
    :cond_37
    const/4 v2, 0x0

    .line 1064
    :goto_20
    if-eqz v2, :cond_38

    .line 1065
    .line 1066
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 1067
    .line 1068
    .line 1069
    move-result v2

    .line 1070
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v2

    .line 1074
    goto :goto_21

    .line 1075
    :cond_38
    const/4 v2, 0x0

    .line 1076
    :goto_21
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v4

    .line 1080
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 1081
    .line 1082
    if-eqz v5, :cond_39

    .line 1083
    .line 1084
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 1085
    .line 1086
    goto :goto_22

    .line 1087
    :cond_39
    const/4 v4, 0x0

    .line 1088
    :goto_22
    if-eqz v4, :cond_3a

    .line 1089
    .line 1090
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 1091
    .line 1092
    .line 1093
    move-result v4

    .line 1094
    goto :goto_23

    .line 1095
    :cond_3a
    move v4, v7

    .line 1096
    :goto_23
    if-eqz v2, :cond_3b

    .line 1097
    .line 1098
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 1099
    .line 1100
    .line 1101
    move-result v2

    .line 1102
    goto :goto_24

    .line 1103
    :cond_3b
    move v2, v0

    .line 1104
    :goto_24
    new-instance v5, Lcom/apple/android/music/q;

    .line 1105
    .line 1106
    invoke-direct {v5}, Lcom/apple/android/music/q;-><init>()V

    .line 1107
    .line 1108
    .line 1109
    const-string v10, "footer"

    .line 1110
    .line 1111
    invoke-virtual {v5, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1115
    .line 1116
    .line 1117
    iput-boolean v8, v5, Lcom/apple/android/music/q;->k:Z

    .line 1118
    .line 1119
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 1120
    .line 1121
    .line 1122
    move-result v8

    .line 1123
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v8

    .line 1127
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1128
    .line 1129
    .line 1130
    iput-object v8, v5, Lcom/apple/android/music/q;->l:Ljava/lang/Boolean;

    .line 1131
    .line 1132
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkBGColor()I

    .line 1133
    .line 1134
    .line 1135
    move-result v8

    .line 1136
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v8

    .line 1140
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1141
    .line 1142
    .line 1143
    iput-object v8, v5, Lcom/apple/android/music/q;->x:Ljava/lang/Integer;

    .line 1144
    .line 1145
    invoke-direct {v1, v3, v9}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getTrackCount(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 1146
    .line 1147
    .line 1148
    move-result v8

    .line 1149
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getDurationInMillis(Lcom/apple/android/music/mediaapi/models/Album;)J

    .line 1150
    .line 1151
    .line 1152
    move-result-wide v9

    .line 1153
    iget-object v11, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1154
    .line 1155
    invoke-virtual {v11, v8, v9, v10}, Lcom/apple/android/music/collection/mediaapi/controller/b;->c(IJ)Ljava/lang/String;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v8

    .line 1159
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1160
    .line 1161
    .line 1162
    iput-object v8, v5, Lcom/apple/android/music/q;->y:Ljava/lang/String;

    .line 1163
    .line 1164
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v8

    .line 1168
    if-eqz v8, :cond_3c

    .line 1169
    .line 1170
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v8

    .line 1174
    if-eqz v8, :cond_3c

    .line 1175
    .line 1176
    iget-object v9, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1177
    .line 1178
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1179
    .line 1180
    .line 1181
    iget-object v9, v9, Lcom/apple/android/music/collection/mediaapi/controller/b;->e:Ljava/text/DateFormat;

    .line 1182
    .line 1183
    invoke-virtual {v9, v8}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v8

    .line 1187
    const-string v9, "format(...)"

    .line 1188
    .line 1189
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1190
    .line 1191
    .line 1192
    goto :goto_25

    .line 1193
    :cond_3c
    const/4 v8, 0x0

    .line 1194
    :goto_25
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1195
    .line 1196
    .line 1197
    iput-object v8, v5, Lcom/apple/android/music/q;->H:Ljava/lang/String;

    .line 1198
    .line 1199
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v8

    .line 1203
    if-eqz v8, :cond_3d

    .line 1204
    .line 1205
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCopyright()Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v8

    .line 1209
    goto :goto_26

    .line 1210
    :cond_3d
    const/4 v8, 0x0

    .line 1211
    :goto_26
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1212
    .line 1213
    .line 1214
    iput-object v8, v5, Lcom/apple/android/music/q;->L:Ljava/lang/String;

    .line 1215
    .line 1216
    iget-object v8, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1217
    .line 1218
    iget-boolean v8, v8, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 1219
    .line 1220
    if-nez v8, :cond_3e

    .line 1221
    .line 1222
    iget v8, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->launchMode:I

    .line 1223
    .line 1224
    if-eqz v8, :cond_3f

    .line 1225
    .line 1226
    if-ne v8, v6, :cond_3e

    .line 1227
    .line 1228
    goto :goto_27

    .line 1229
    :cond_3e
    move/from16 v17, v6

    .line 1230
    .line 1231
    goto/16 :goto_2d

    .line 1232
    .line 1233
    :cond_3f
    :goto_27
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v8

    .line 1237
    if-eqz v8, :cond_40

    .line 1238
    .line 1239
    const-string v9, "record-labels"

    .line 1240
    .line 1241
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v8

    .line 1245
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1246
    .line 1247
    goto :goto_28

    .line 1248
    :cond_40
    const/4 v8, 0x0

    .line 1249
    :goto_28
    if-eqz v8, :cond_41

    .line 1250
    .line 1251
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v9

    .line 1255
    if-eqz v9, :cond_41

    .line 1256
    .line 1257
    array-length v9, v9

    .line 1258
    goto :goto_29

    .line 1259
    :cond_41
    move v9, v7

    .line 1260
    :goto_29
    if-lez v9, :cond_47

    .line 1261
    .line 1262
    new-instance v9, Ljava/util/ArrayList;

    .line 1263
    .line 1264
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1265
    .line 1266
    .line 1267
    if-eqz v8, :cond_42

    .line 1268
    .line 1269
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v10

    .line 1273
    if-eqz v10, :cond_42

    .line 1274
    .line 1275
    array-length v10, v10

    .line 1276
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v10

    .line 1280
    goto :goto_2a

    .line 1281
    :cond_42
    const/4 v10, 0x0

    .line 1282
    :goto_2a
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1283
    .line 1284
    .line 1285
    iput-object v10, v5, Lcom/apple/android/music/q;->M:Ljava/lang/Integer;

    .line 1286
    .line 1287
    if-eqz v8, :cond_46

    .line 1288
    .line 1289
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v8

    .line 1293
    if-eqz v8, :cond_46

    .line 1294
    .line 1295
    array-length v10, v8

    .line 1296
    move v11, v7

    .line 1297
    :goto_2b
    if-ge v11, v10, :cond_45

    .line 1298
    .line 1299
    aget-object v12, v8, v11

    .line 1300
    .line 1301
    iget-object v13, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 1302
    .line 1303
    invoke-static {v13}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v13

    .line 1307
    sget-object v14, Landroidx/databinding/g;->b:Lq8/W2;

    .line 1308
    .line 1309
    const v15, 0x7f0d0053

    .line 1310
    .line 1311
    .line 1312
    move/from16 v17, v6

    .line 1313
    .line 1314
    const/4 v6, 0x0

    .line 1315
    invoke-static {v13, v15, v6, v7, v14}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v13

    .line 1319
    check-cast v13, Lq8/t0;

    .line 1320
    .line 1321
    new-instance v6, Landroid/text/SpannableStringBuilder;

    .line 1322
    .line 1323
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v14

    .line 1327
    if-eqz v14, :cond_43

    .line 1328
    .line 1329
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 1330
    .line 1331
    .line 1332
    move-result-object v14

    .line 1333
    if-nez v14, :cond_44

    .line 1334
    .line 1335
    :cond_43
    const-string v14, ""

    .line 1336
    .line 1337
    :cond_44
    invoke-direct {v6, v14}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 1338
    .line 1339
    .line 1340
    invoke-virtual {v13, v6}, Lq8/t0;->q0(Landroid/text/SpannableStringBuilder;)V

    .line 1341
    .line 1342
    .line 1343
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 1344
    .line 1345
    .line 1346
    move-result v6

    .line 1347
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v6

    .line 1351
    invoke-virtual {v13, v6}, Lq8/t0;->p0(Ljava/lang/Boolean;)V

    .line 1352
    .line 1353
    .line 1354
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkBGColor()I

    .line 1355
    .line 1356
    .line 1357
    move-result v6

    .line 1358
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1359
    .line 1360
    .line 1361
    move-result-object v6

    .line 1362
    invoke-virtual {v13, v6}, Lq8/t0;->o0(Ljava/lang/Integer;)V

    .line 1363
    .line 1364
    .line 1365
    iget-object v6, v13, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1366
    .line 1367
    const-string v13, "getRoot(...)"

    .line 1368
    .line 1369
    invoke-static {v6, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1370
    .line 1371
    .line 1372
    new-instance v13, Lo7/u;

    .line 1373
    .line 1374
    invoke-direct {v13, v1, v12}, Lo7/u;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 1375
    .line 1376
    .line 1377
    invoke-virtual {v6, v13}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1378
    .line 1379
    .line 1380
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1381
    .line 1382
    .line 1383
    add-int/lit8 v11, v11, 0x1

    .line 1384
    .line 1385
    move/from16 v6, v17

    .line 1386
    .line 1387
    goto :goto_2b

    .line 1388
    :cond_45
    move/from16 v17, v6

    .line 1389
    .line 1390
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1391
    .line 1392
    goto :goto_2c

    .line 1393
    :cond_46
    move/from16 v17, v6

    .line 1394
    .line 1395
    :goto_2c
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1396
    .line 1397
    .line 1398
    iput-object v9, v5, Lcom/apple/android/music/q;->Q:Ljava/util/ArrayList;

    .line 1399
    .line 1400
    goto :goto_2d

    .line 1401
    :cond_47
    move/from16 v17, v6

    .line 1402
    .line 1403
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v6

    .line 1407
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 1408
    .line 1409
    .line 1410
    iput-object v6, v5, Lcom/apple/android/music/q;->M:Ljava/lang/Integer;

    .line 1411
    .line 1412
    :goto_2d
    invoke-interface {v1, v5}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1413
    .line 1414
    .line 1415
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 1416
    .line 1417
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1418
    .line 1419
    .line 1420
    if-le v0, v4, :cond_4a

    .line 1421
    .line 1422
    iget-object v4, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 1423
    .line 1424
    if-eqz v4, :cond_49

    .line 1425
    .line 1426
    invoke-interface {v4}, Lo7/A;->isShowOfflineContentOnly()Z

    .line 1427
    .line 1428
    .line 1429
    move-result v4

    .line 1430
    move/from16 v5, v17

    .line 1431
    .line 1432
    if-ne v4, v5, :cond_48

    .line 1433
    .line 1434
    move/from16 v17, v5

    .line 1435
    .line 1436
    goto :goto_2f

    .line 1437
    :cond_48
    :goto_2e
    move/from16 v17, v7

    .line 1438
    .line 1439
    goto :goto_2f

    .line 1440
    :cond_49
    move/from16 v5, v17

    .line 1441
    .line 1442
    goto :goto_2e

    .line 1443
    :goto_2f
    if-nez v17, :cond_4b

    .line 1444
    .line 1445
    goto :goto_30

    .line 1446
    :cond_4a
    move/from16 v5, v17

    .line 1447
    .line 1448
    :goto_30
    if-le v0, v2, :cond_4c

    .line 1449
    .line 1450
    iget v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->launchMode:I

    .line 1451
    .line 1452
    if-ne v0, v5, :cond_4c

    .line 1453
    .line 1454
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1455
    .line 1456
    iget-boolean v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 1457
    .line 1458
    if-nez v0, :cond_4c

    .line 1459
    .line 1460
    :cond_4b
    new-instance v0, Lcom/apple/android/music/i1;

    .line 1461
    .line 1462
    invoke-direct {v0}, Lcom/apple/android/music/i1;-><init>()V

    .line 1463
    .line 1464
    .line 1465
    const-string v2, "showCompleteAlbum"

    .line 1466
    .line 1467
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 1468
    .line 1469
    .line 1470
    new-instance v2, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 1471
    .line 1472
    invoke-direct {v2}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 1473
    .line 1474
    .line 1475
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isDarkArtwork()Z

    .line 1476
    .line 1477
    .line 1478
    move-result v2

    .line 1479
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v2

    .line 1483
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1484
    .line 1485
    .line 1486
    iput-object v2, v0, Lcom/apple/android/music/i1;->x:Ljava/lang/Boolean;

    .line 1487
    .line 1488
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$l;

    .line 1489
    .line 1490
    invoke-direct {v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$l;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V

    .line 1491
    .line 1492
    .line 1493
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1494
    .line 1495
    .line 1496
    iput-object v2, v0, Lcom/apple/android/music/i1;->k:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$l;

    .line 1497
    .line 1498
    new-instance v2, LA6/m;

    .line 1499
    .line 1500
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1501
    .line 1502
    .line 1503
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1504
    .line 1505
    .line 1506
    iput-object v2, v0, Lcom/apple/android/music/i1;->l:LA6/m;

    .line 1507
    .line 1508
    invoke-interface {v1, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1509
    .line 1510
    .line 1511
    :cond_4c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1512
    .line 1513
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v0

    .line 1517
    if-eqz v0, :cond_4e

    .line 1518
    .line 1519
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 1520
    .line 1521
    .line 1522
    move-result v0

    .line 1523
    if-eqz v0, :cond_4d

    .line 1524
    .line 1525
    goto :goto_31

    .line 1526
    :cond_4d
    move v0, v7

    .line 1527
    goto :goto_32

    .line 1528
    :cond_4e
    :goto_31
    const/4 v0, 0x1

    .line 1529
    :goto_32
    if-nez v0, :cond_65

    .line 1530
    .line 1531
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1532
    .line 1533
    .line 1534
    move-result-object v0

    .line 1535
    if-eqz v0, :cond_58

    .line 1536
    .line 1537
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v0

    .line 1541
    if-eqz v0, :cond_58

    .line 1542
    .line 1543
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v0

    .line 1547
    if-eqz v0, :cond_58

    .line 1548
    .line 1549
    new-instance v2, Ljava/util/ArrayList;

    .line 1550
    .line 1551
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1552
    .line 1553
    .line 1554
    array-length v4, v0

    .line 1555
    move v5, v7

    .line 1556
    :goto_33
    if-ge v5, v4, :cond_59

    .line 1557
    .line 1558
    aget-object v6, v0, v5

    .line 1559
    .line 1560
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v8

    .line 1564
    if-eqz v8, :cond_53

    .line 1565
    .line 1566
    invoke-interface {v8, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1567
    .line 1568
    .line 1569
    move-result-object v8

    .line 1570
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1571
    .line 1572
    if-nez v8, :cond_4f

    .line 1573
    .line 1574
    goto :goto_37

    .line 1575
    :cond_4f
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1576
    .line 1577
    .line 1578
    move-result-object v9

    .line 1579
    if-eqz v9, :cond_52

    .line 1580
    .line 1581
    array-length v9, v9

    .line 1582
    if-nez v9, :cond_50

    .line 1583
    .line 1584
    const/4 v9, 0x1

    .line 1585
    goto :goto_34

    .line 1586
    :cond_50
    move v9, v7

    .line 1587
    :goto_34
    if-eqz v9, :cond_51

    .line 1588
    .line 1589
    goto :goto_35

    .line 1590
    :cond_51
    move v9, v7

    .line 1591
    goto :goto_36

    .line 1592
    :cond_52
    :goto_35
    const/4 v9, 0x1

    .line 1593
    :goto_36
    if-eqz v9, :cond_54

    .line 1594
    .line 1595
    :cond_53
    :goto_37
    const/4 v6, 0x0

    .line 1596
    goto :goto_39

    .line 1597
    :cond_54
    iget-object v9, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1598
    .line 1599
    iget-boolean v9, v9, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 1600
    .line 1601
    if-eqz v9, :cond_56

    .line 1602
    .line 1603
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1604
    .line 1605
    .line 1606
    move-result-object v9

    .line 1607
    if-eqz v9, :cond_55

    .line 1608
    .line 1609
    invoke-static {v9}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v9

    .line 1613
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1614
    .line 1615
    if-eqz v9, :cond_55

    .line 1616
    .line 1617
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 1618
    .line 1619
    .line 1620
    move-result v9

    .line 1621
    const/4 v10, 0x6

    .line 1622
    if-ne v9, v10, :cond_55

    .line 1623
    .line 1624
    const/4 v9, 0x1

    .line 1625
    goto :goto_38

    .line 1626
    :cond_55
    move v9, v7

    .line 1627
    :goto_38
    if-eqz v9, :cond_56

    .line 1628
    .line 1629
    goto :goto_37

    .line 1630
    :cond_56
    new-instance v9, Lkotlin/Pair;

    .line 1631
    .line 1632
    invoke-direct {v9, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1633
    .line 1634
    .line 1635
    move-object v6, v9

    .line 1636
    :goto_39
    if-eqz v6, :cond_57

    .line 1637
    .line 1638
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1639
    .line 1640
    .line 1641
    :cond_57
    const/16 v17, 0x1

    .line 1642
    .line 1643
    add-int/lit8 v5, v5, 0x1

    .line 1644
    .line 1645
    goto :goto_33

    .line 1646
    :cond_58
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 1647
    .line 1648
    :cond_59
    move-object v0, v2

    .line 1649
    check-cast v0, Ljava/lang/Iterable;

    .line 1650
    .line 1651
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v0

    .line 1655
    move v3, v7

    .line 1656
    :goto_3a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1657
    .line 1658
    .line 1659
    move-result v4

    .line 1660
    if-eqz v4, :cond_65

    .line 1661
    .line 1662
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v4

    .line 1666
    const/16 v17, 0x1

    .line 1667
    .line 1668
    add-int/lit8 v6, v3, 0x1

    .line 1669
    .line 1670
    if-ltz v3, :cond_64

    .line 1671
    .line 1672
    check-cast v4, Lkotlin/Pair;

    .line 1673
    .line 1674
    invoke-virtual {v4}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v5

    .line 1678
    check-cast v5, Ljava/lang/String;

    .line 1679
    .line 1680
    invoke-virtual {v4}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v4

    .line 1684
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1685
    .line 1686
    iget-object v8, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 1687
    .line 1688
    iget-object v9, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1689
    .line 1690
    iget-boolean v9, v9, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 1691
    .line 1692
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getArtworkBGColor()I

    .line 1693
    .line 1694
    .line 1695
    move-result v10

    .line 1696
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1697
    .line 1698
    .line 1699
    move-result-object v11

    .line 1700
    if-eqz v9, :cond_5b

    .line 1701
    .line 1702
    :cond_5a
    move v12, v7

    .line 1703
    goto :goto_3b

    .line 1704
    :cond_5b
    if-nez v3, :cond_5a

    .line 1705
    .line 1706
    move/from16 v12, v17

    .line 1707
    .line 1708
    :goto_3b
    if-eqz v9, :cond_5c

    .line 1709
    .line 1710
    const/4 v9, 0x0

    .line 1711
    goto :goto_3c

    .line 1712
    :cond_5c
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1713
    .line 1714
    :goto_3c
    if-eqz v12, :cond_5d

    .line 1715
    .line 1716
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1717
    .line 1718
    .line 1719
    move-result-object v8

    .line 1720
    const v13, 0x7f0700e6

    .line 1721
    .line 1722
    .line 1723
    invoke-virtual {v8, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 1724
    .line 1725
    .line 1726
    move-result v8

    .line 1727
    goto :goto_3d

    .line 1728
    :cond_5d
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1729
    .line 1730
    .line 1731
    move-result-object v8

    .line 1732
    const v13, 0x7f0705a3

    .line 1733
    .line 1734
    .line 1735
    invoke-virtual {v8, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 1736
    .line 1737
    .line 1738
    move-result v8

    .line 1739
    :goto_3d
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1740
    .line 1741
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1742
    .line 1743
    .line 1744
    move-result v14

    .line 1745
    if-eqz v14, :cond_5e

    .line 1746
    .line 1747
    const/high16 v14, -0x1000000

    .line 1748
    .line 1749
    const v15, 0x3d23d70a    # 0.04f

    .line 1750
    .line 1751
    .line 1752
    invoke-static {v15, v10, v14}, Lcom/apple/android/music/utils/F;->l(FII)I

    .line 1753
    .line 1754
    .line 1755
    move-result v10

    .line 1756
    goto :goto_3e

    .line 1757
    :cond_5e
    move v10, v7

    .line 1758
    :goto_3e
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1759
    .line 1760
    invoke-static {v9, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1761
    .line 1762
    .line 1763
    move-result v14

    .line 1764
    if-nez v14, :cond_61

    .line 1765
    .line 1766
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1767
    .line 1768
    .line 1769
    move-result v13

    .line 1770
    if-eqz v13, :cond_5f

    .line 1771
    .line 1772
    goto :goto_3f

    .line 1773
    :cond_5f
    if-nez v9, :cond_60

    .line 1774
    .line 1775
    const/4 v11, 0x0

    .line 1776
    goto :goto_3f

    .line 1777
    :cond_60
    new-instance v0, Lai/n;

    .line 1778
    .line 1779
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1780
    .line 1781
    .line 1782
    throw v0

    .line 1783
    :cond_61
    :goto_3f
    new-instance v9, Lm7/j;

    .line 1784
    .line 1785
    invoke-direct {v9, v8, v12, v10, v11}, Lm7/j;-><init>(FZILjava/lang/Integer;)V

    .line 1786
    .line 1787
    .line 1788
    if-eqz v12, :cond_62

    .line 1789
    .line 1790
    new-instance v8, Lcom/apple/android/music/I1;

    .line 1791
    .line 1792
    invoke-direct {v8}, Lcom/apple/android/music/I1;-><init>()V

    .line 1793
    .line 1794
    .line 1795
    const-string v11, "relatedContentSpacer"

    .line 1796
    .line 1797
    invoke-virtual {v8, v11}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 1798
    .line 1799
    .line 1800
    iget-object v11, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 1801
    .line 1802
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1803
    .line 1804
    .line 1805
    move-result-object v11

    .line 1806
    const v12, 0x7f0703c4

    .line 1807
    .line 1808
    .line 1809
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getDimension(I)F

    .line 1810
    .line 1811
    .line 1812
    move-result v11

    .line 1813
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 1814
    .line 1815
    .line 1816
    iput v11, v8, Lcom/apple/android/music/I1;->k:F

    .line 1817
    .line 1818
    invoke-interface {v1, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1819
    .line 1820
    .line 1821
    :cond_62
    invoke-direct {v1, v5, v4, v9}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lm7/j;)V

    .line 1822
    .line 1823
    .line 1824
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 1825
    .line 1826
    .line 1827
    move-result v4

    .line 1828
    if-ne v3, v4, :cond_63

    .line 1829
    .line 1830
    iget-object v3, v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 1831
    .line 1832
    invoke-virtual {v3, v10}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerBottomGradientOverlayColor(I)V

    .line 1833
    .line 1834
    .line 1835
    :cond_63
    move v3, v6

    .line 1836
    goto/16 :goto_3a

    .line 1837
    .line 1838
    :cond_64
    invoke-static {}, Lbi/o;->z()V

    .line 1839
    .line 1840
    .line 1841
    const/16 v16, 0x0

    .line 1842
    .line 1843
    throw v16

    .line 1844
    :cond_65
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$69$lambda$66(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;[Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;I)V
    .locals 6

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/M1;

    .line 4
    .line 5
    const/4 p7, 0x0

    .line 6
    if-eqz p6, :cond_0

    .line 7
    .line 8
    check-cast p5, Lq8/M1;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p5, p7

    .line 12
    :goto_0
    if-eqz p5, :cond_2

    .line 13
    .line 14
    iget-object p6, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 15
    .line 16
    if-eqz p6, :cond_1

    .line 17
    .line 18
    invoke-interface {p6}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 19
    .line 20
    .line 21
    move-result-object p7

    .line 22
    :cond_1
    invoke-virtual {p5, p7}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Lo7/v;

    .line 26
    .line 27
    move-object v2, p0

    .line 28
    move-object v5, p1

    .line 29
    move v1, p2

    .line 30
    move-object v4, p3

    .line 31
    move-object v3, p4

    .line 32
    invoke-direct/range {v0 .. v5}, Lo7/v;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64([Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 6

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    invoke-static {v0, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    move-object v2, p0

    .line 8
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-direct {p2, v2, p3, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getMediaEntityIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v0, p2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 34
    .line 35
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v5, p2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 39
    .line 40
    move-object v1, p4

    .line 41
    move-object v3, p5

    .line 42
    invoke-virtual/range {v0 .. v5}, Lo7/E;->L0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$69$lambda$68(Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p1, p0, Lq8/M1;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    check-cast p0, Lq8/M1;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v0

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$79(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/mediaapi/models/Album;Lq7/c;Lq7/a;Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 2
    .line 3
    iget-boolean p5, p5, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 4
    .line 5
    if-nez p5, :cond_1

    .line 6
    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getMediaEntityIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 24
    .line 25
    invoke-static {p7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 29
    .line 30
    move-object v2, p1

    .line 31
    move-object v1, p4

    .line 32
    move-object v3, p7

    .line 33
    invoke-virtual/range {v0 .. v5}, Lo7/E;->L0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    move-object v2, p1

    .line 38
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const/4 p1, 0x0

    .line 68
    :goto_0
    if-eqz p1, :cond_3

    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-interface {p1, v2}, Lo7/A;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    iput-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$80(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/c;Lq7/a;Landroid/view/View;I)Z
    .locals 0

    .line 1
    move-object p4, p0

    .line 2
    iget-object p0, p4, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 3
    .line 4
    invoke-static {p6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p5, p4, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 8
    .line 9
    move p4, p3

    .line 10
    move-object p3, p6

    .line 11
    invoke-virtual/range {p0 .. p5}, Lo7/E;->M0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$84(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/c;Lq7/a;I)V
    .locals 1

    .line 1
    invoke-virtual {p4}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    new-instance v0, Lo7/o;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p4}, Lq7/a;->c()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    new-instance v0, Lo7/p;

    .line 18
    .line 19
    invoke-direct {v0, p1, p2, p0}, Lo7/p;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p4}, Lq7/a;->d()Landroid/widget/ImageView;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    new-instance v0, Lo7/q;

    .line 30
    .line 31
    invoke-direct {v0, p1, p2, p5}, Lo7/q;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p4, Lq7/a;->m:Landroid/view/View;

    .line 38
    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string p2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout"

    .line 46
    .line 47
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 51
    .line 52
    new-instance p2, Landroidx/constraintlayout/widget/c;

    .line 53
    .line 54
    invoke-direct {p2}, Landroidx/constraintlayout/widget/c;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/widget/c;->e(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-nez p0, :cond_1

    .line 71
    .line 72
    :cond_0
    const/4 p0, 0x0

    .line 73
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-ne p5, p0, :cond_2

    .line 82
    .line 83
    const p0, 0x7f0a0a15

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, p0}, Landroidx/constraintlayout/widget/c;->f(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    const p0, 0x7f0a0ad7

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, p0}, Landroidx/constraintlayout/widget/c;->f(I)V

    .line 94
    .line 95
    .line 96
    :goto_0
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/widget/c;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_3
    const-string p0, "divider"

    .line 101
    .line 102
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const/4 p0, 0x0

    .line 106
    throw p0
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$81(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, -0x1

    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0, p1, p2, p3}, Lo7/A;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-interface {p0, p1, p2, p3}, Lo7/A;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModelsInternal$lambda$87$lambda$86$lambda$85(Lq7/c;Lq7/a;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lq7/a;->h()Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lq7/a;->c()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lq7/a;->d()Landroid/widget/ImageView;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lq7/a;->i()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lq7/a;->i()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private static final buildModelsInternal$lambda$91$lambda$90$lambda$89(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 12

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const-string v0, "item"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/16 v1, 0x2d

    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    new-instance v4, Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v0, "adamId"

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v4, v0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "intent_key_content_type"

    .line 37
    .line 38
    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 46
    .line 47
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    const/4 v9, 0x0

    .line 54
    const/4 v10, 0x0

    .line 55
    const/4 v11, 0x0

    .line 56
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const v3, 0x7f0a02cc

    .line 64
    .line 65
    .line 66
    const/16 v7, 0xc

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 71
    .line 72
    .line 73
    :cond_0
    return-void
.end method

.method private static final buildModelsInternal$lambda$95$lambda$94$lambda$93(Lcom/apple/android/music/i1;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p1, p0

    .line 8
    :goto_0
    instance-of v0, p1, Lq8/O3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p1, Lq8/O3;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p1, p0

    .line 16
    :goto_1
    if-eqz p1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p1, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$17(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final clearAudioBadgingListeners(Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-ge v0, p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method

.method private final clearPlaybackButtonListeners(Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-ge v0, p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method private final createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LY7/d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LY7/d;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, LY7/d;->e()V

    .line 16
    .line 17
    .line 18
    :cond_1
    new-instance v1, LY7/d;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mMotionMgrRegistry:LY7/b;

    .line 21
    .line 22
    const/16 v6, 0x34

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    move-object v2, p2

    .line 26
    move-object v5, p3

    .line 27
    invoke-direct/range {v1 .. v6}, LY7/d;-><init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-lez p0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-lez p0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    invoke-virtual {v1, p0, p2}, LY7/d;->f(II)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    invoke-virtual {v1, p0}, LY7/d;->d(Landroid/graphics/SurfaceTexture;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_3

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v1, :cond_4

    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    invoke-virtual {v1, p0, p2}, LY7/d;->f(II)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-virtual {v1, p0}, LY7/d;->d(Landroid/graphics/SurfaceTexture;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$m;

    .line 103
    .line 104
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$m;-><init>(Landroid/view/TextureView;LY7/d;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 108
    .line 109
    .line 110
    :cond_4
    :goto_1
    invoke-virtual {p1, v1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$8$lambda$5(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$44$lambda$43(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$69$lambda$68(Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getArtworkBGColor()I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getColorScheme()Lm7/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lm7/f;->b()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private final getArtworkColorScheme()Lm7/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getArtworkColorScheme()Lm7/f;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object p0

    .line 19
    :cond_1
    :goto_0
    sget p0, Lm7/f;->k:I

    .line 20
    .line 21
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private final getColorScheme()Lm7/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getColorScheme()Lm7/f;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object p0

    .line 19
    :cond_1
    :goto_0
    sget p0, Lm7/f;->k:I

    .line 20
    .line 21
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private final getDurationInMillis(Lcom/apple/android/music/mediaapi/models/Album;)J
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->launchMode:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 13
    .line 14
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 15
    .line 16
    if-nez p0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    :goto_0
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryDurationInMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide p0

    .line 36
    return-wide p0

    .line 37
    :cond_1
    return-wide v2

    .line 38
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide p0

    .line 54
    return-wide p0

    .line 55
    :cond_3
    return-wide v2
.end method

.method private final getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mDuplicateIds:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    check-cast v0, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mDuplicateIds:Ljava/util/Map;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {p0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    return v0
.end method

.method private final getItemTitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 3

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    move-object p0, p1

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object p0, v0

    .line 11
    :goto_0
    if-eqz p0, :cond_4

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Song;->getParentEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_4

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v1, v0

    .line 31
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    const-string v2, "tracks"

    .line 38
    .line 39
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 44
    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    array-length p0, p0

    .line 54
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    move-object p0, v0

    .line 60
    :goto_2
    if-eqz p0, :cond_4

    .line 61
    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const/4 v2, 0x1

    .line 69
    if-le p0, v2, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    const-string p1, ": "

    .line 78
    .line 79
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p0, p1}, LGj/A;->e0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_3
    return-object v0

    .line 89
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method

.method private static synthetic getLaunchMode$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getMediaEntityIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;I)I"
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    const/4 v0, -0x1

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/util/Set;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v1, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-static {v1}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v1, v0

    .line 31
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v2, 0x0

    .line 43
    :goto_1
    const/4 v3, 0x0

    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    array-length v2, v2

    .line 47
    if-nez v2, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v2, v3

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    :goto_2
    move v2, p0

    .line 53
    :goto_3
    if-ne v1, v0, :cond_8

    .line 54
    .line 55
    if-nez v2, :cond_8

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_8

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eqz p1, :cond_8

    .line 68
    .line 69
    array-length v2, p1

    .line 70
    move v4, v3

    .line 71
    :goto_4
    if-ge v4, v2, :cond_7

    .line 72
    .line 73
    aget-object v5, p1, v4

    .line 74
    .line 75
    if-eqz p2, :cond_4

    .line 76
    .line 77
    invoke-interface {p2, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    goto :goto_5

    .line 82
    :cond_4
    move v6, v3

    .line 83
    :goto_5
    if-eqz v6, :cond_6

    .line 84
    .line 85
    if-eqz v5, :cond_8

    .line 86
    .line 87
    if-eqz p2, :cond_5

    .line 88
    .line 89
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    check-cast p0, Ljava/util/Set;

    .line 94
    .line 95
    if-eqz p0, :cond_5

    .line 96
    .line 97
    check-cast p0, Ljava/lang/Iterable;

    .line 98
    .line 99
    invoke-static {p0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Ljava/lang/Number;

    .line 104
    .line 105
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    move v1, p0

    .line 110
    goto :goto_6

    .line 111
    :cond_5
    move v1, v0

    .line 112
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    goto :goto_7

    .line 115
    :cond_6
    add-int/2addr v4, p0

    .line 116
    goto :goto_4

    .line 117
    :cond_7
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 118
    .line 119
    const-string p1, "Array contains no element matching the predicate."

    .line 120
    .line 121
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_8
    :goto_7
    if-ne v1, v0, :cond_9

    .line 126
    .line 127
    return p3

    .line 128
    :cond_9
    return v1
.end method

.method private final getMotionAssetUrl(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lja/u0;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 10
    .line 11
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 12
    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 16
    .line 17
    if-eq p1, v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 20
    .line 21
    if-ne p1, v0, :cond_4

    .line 22
    .line 23
    :cond_1
    if-eqz p0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const-wide/16 v2, 0x0

    .line 37
    .line 38
    :goto_0
    invoke-static {v2, v3, p2, p1}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    sget-object p1, Li7/j;->INSTANCE:Li7/j;

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_3
    return-object v1

    .line 51
    :cond_4
    instance-of p0, p0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 52
    .line 53
    if-eqz p0, :cond_5

    .line 54
    .line 55
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    return-object v1

    .line 59
    :cond_5
    if-eqz p3, :cond_6

    .line 60
    .line 61
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_6
    return-object v1
.end method

.method private final getTrackCount(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object v2, v4

    .line 33
    :goto_1
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    :cond_2
    iget v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->launchMode:I

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    if-ne v2, v3, :cond_7

    .line 47
    .line 48
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 49
    .line 50
    if-eqz p1, :cond_7

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 53
    .line 54
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 55
    .line 56
    if-nez p0, :cond_7

    .line 57
    .line 58
    if-nez v4, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_5

    .line 66
    .line 67
    if-eqz p2, :cond_4

    .line 68
    .line 69
    array-length p0, p2

    .line 70
    return p0

    .line 71
    :cond_4
    return v1

    .line 72
    :cond_5
    :goto_2
    if-eqz v4, :cond_6

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    return p0

    .line 79
    :cond_6
    return v1

    .line 80
    :cond_7
    return v0
.end method

.method private final getTrackSubTitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, v1

    .line 11
    :goto_0
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_6

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Song;->getParentEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_6

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 39
    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    move-object v0, v1

    .line 63
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_5

    .line 68
    .line 69
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    goto :goto_2

    .line 74
    :cond_5
    move-object v3, v1

    .line 75
    :goto_2
    invoke-static {v0, v3, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_6

    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_7

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    goto :goto_3

    .line 93
    :cond_7
    move-object v0, v1

    .line 94
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 95
    .line 96
    if-eqz p0, :cond_8

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_8

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    goto :goto_4

    .line 109
    :cond_8
    move-object p0, v1

    .line 110
    :goto_4
    invoke-static {v0, p0, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-nez p0, :cond_a

    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-eqz p0, :cond_9

    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    goto :goto_5

    .line 127
    :cond_9
    move-object p0, v1

    .line 128
    :goto_5
    if-eqz p0, :cond_a

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-eqz p0, :cond_b

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    if-eqz p0, :cond_b

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :cond_b
    :goto_6
    return-object v1
.end method

.method public static synthetic h(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/c;Lq7/a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$84(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/c;Lq7/a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final handleAlbumActionButtonClick(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x2

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 21
    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    invoke-interface {p0}, Lo7/A;->m()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-interface {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v0, 0x0

    .line 48
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->onActionButtonClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    invoke-interface {p0, p1}, Lo7/A;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final isDarkArtwork()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getColorScheme()Lm7/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lm7/c;->d()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private final isDirectlyRelatedContentSection(Ljava/lang/String;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private final isMediaLibraryReady()Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public static synthetic j(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$20(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l([Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64([Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$8$lambda$7(Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$19(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic onActionButtonClicked$default(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->onActionButtonClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final onSwipeItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->putBackSwipedItem(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isMediaLibraryReady()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_3

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 30
    .line 31
    invoke-virtual {p2, p1, p0}, Lo7/E;->K0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->postError()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static synthetic p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;[Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$69$lambda$66(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;[Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    new-instance v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x4

    .line 27
    move-object v2, p3

    .line 28
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 38
    .line 39
    invoke-virtual {p0, v0, p2}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private final postError()V
    .locals 2

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->h()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 29
    .line 30
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 40
    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 50
    .line 51
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_SHOW_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method private final putBackSwipedItem(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 6
    .line 7
    if-ltz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 14
    .line 15
    if-ge p1, v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->hasPendingModelBuild()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public static synthetic q(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$109$lambda$108(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final setAudioBadgingListeners(Landroid/view/ViewGroup;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v0, v1}, Lui/j;->n(II)Lui/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    move-object v1, v0

    .line 17
    check-cast v1, Lui/e;

    .line 18
    .line 19
    iget-boolean v1, v1, Lui/e;->c:Z

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    check-cast v1, Lbi/D;

    .line 25
    .line 26
    invoke-virtual {v1}, Lbi/D;->a()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v3, -0x1

    .line 39
    sparse-switch v2, :sswitch_data_0

    .line 40
    .line 41
    .line 42
    move v2, v3

    .line 43
    goto :goto_1

    .line 44
    :sswitch_0
    const/4 v2, 0x2

    .line 45
    goto :goto_1

    .line 46
    :sswitch_1
    const/4 v2, 0x3

    .line 47
    goto :goto_1

    .line 48
    :sswitch_2
    const/4 v2, 0x4

    .line 49
    goto :goto_1

    .line 50
    :sswitch_3
    const/4 v2, 0x1

    .line 51
    :goto_1
    invoke-virtual {v1}, Landroid/view/View;->isEnabled()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_0

    .line 56
    .line 57
    if-eq v2, v3, :cond_0

    .line 58
    .line 59
    new-instance v3, Lo7/f;

    .line 60
    .line 61
    invoke-direct {v3, p0, v2}, Lo7/f;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-void

    .line 69
    :sswitch_data_0
    .sparse-switch
        0x7f0a0300 -> :sswitch_3
        0x7f0a0312 -> :sswitch_2
        0x7f0a0660 -> :sswitch_1
        0x7f0a072c -> :sswitch_0
    .end sparse-switch
.end method

.method private static final setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;ILandroid/view/View;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 12
    .line 13
    const v1, 0x7f0d01ff

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {p2, v1, v2, v3, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lq8/X2;

    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/music/common/s;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/s;-><init>(Lcom/apple/android/music/common/r;)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    const v3, 0x7f1405cd

    .line 31
    .line 32
    .line 33
    if-eq p1, v1, :cond_3

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    const v4, 0x7f0804ff

    .line 37
    .line 38
    .line 39
    if-eq p1, v1, :cond_2

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    if-eq p1, v1, :cond_1

    .line 43
    .line 44
    const/4 v1, 0x4

    .line 45
    if-eq p1, v1, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const p1, 0x7f0804fe

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, p1}, Lq8/X2;->o0(I)V

    .line 52
    .line 53
    .line 54
    const p1, 0x7f14082a

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lq8/X2;->r0(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const v0, 0x7f140829

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p2, p1}, Lq8/X2;->q0(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v0, Lcom/apple/android/music/common/t;

    .line 75
    .line 76
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/t;-><init>(Lcom/apple/android/music/common/r;)V

    .line 77
    .line 78
    .line 79
    const v3, 0x7f140938

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-virtual {p2, v4}, Lq8/X2;->o0(I)V

    .line 84
    .line 85
    .line 86
    const p1, 0x7f1407e8

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, p1}, Lq8/X2;->r0(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const v1, 0x7f14082d

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p2, p1}, Lq8/X2;->q0(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    invoke-virtual {p2, v4}, Lq8/X2;->o0(I)V

    .line 108
    .line 109
    .line 110
    const p1, 0x7f1407e9

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, p1}, Lq8/X2;->r0(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const v1, 0x7f14082f

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p2, p1}, Lq8/X2;->q0(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_3
    const p1, 0x7f0804fd

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p1}, Lq8/X2;->o0(I)V

    .line 135
    .line 136
    .line 137
    const p1, 0x7f14045e

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2, p1}, Lq8/X2;->r0(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const v0, 0x7f140828

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p2, p1}, Lq8/X2;->q0(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance v0, Lcom/apple/android/music/common/u;

    .line 158
    .line 159
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/u;-><init>(Lcom/apple/android/music/common/r;)V

    .line 160
    .line 161
    .line 162
    :goto_0
    new-instance p1, Landroidx/appcompat/app/d$a;

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-direct {p1, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 169
    .line 170
    .line 171
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 172
    .line 173
    invoke-virtual {p1, p2}, Landroidx/appcompat/app/d$a;->setView(Landroid/view/View;)Landroidx/appcompat/app/d$a;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    const p2, 0x7f1400ee

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, p2, v2}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p1, p0, v0}, Landroidx/appcompat/app/d$a;->b(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1}, Landroidx/appcompat/app/d$a;->create()Landroidx/appcompat/app/d;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method private final setupPlaybackButtonListeners(Lq8/n1;)V
    .locals 5

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lq8/n1;->Z:Lq8/h1;

    .line 5
    .line 6
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 7
    .line 8
    iget-object v1, p1, Lq8/n1;->a0:Lq8/j1;

    .line 9
    .line 10
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 11
    .line 12
    filled-new-array {v0, v1}, [Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    const/4 v2, 0x2

    .line 18
    if-ge v1, v2, :cond_0

    .line 19
    .line 20
    aget-object v2, v0, v1

    .line 21
    .line 22
    new-instance v3, Lbb/c;

    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    invoke-direct {v3, p0, v4}, Lbb/c;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p1, Lq8/n1;->X:Lq8/j1;

    .line 35
    .line 36
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 37
    .line 38
    new-instance v0, Lbb/d;

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    invoke-direct {v0, p0, v1}, Lbb/d;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private static final setupPlaybackButtonListeners$lambda$52$lambda$51(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 9
    .line 10
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-virtual {v1, v0, p1, p0}, Lo7/E;->J0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private static final setupPlaybackButtonListeners$lambda$53(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->handleAlbumActionButtonClick(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final startCatalogHeaderMotionIfNeeded(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LY7/d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LY7/d;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const/4 v1, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, LY7/d;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    xor-int/2addr v1, v0

    .line 23
    :cond_1
    if-eqz p2, :cond_3

    .line 24
    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-nez p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->restartMotion()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$o;

    .line 47
    .line 48
    invoke-direct {p2, p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$o;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-void
.end method

.method public static synthetic t(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$81(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Album;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/o1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal$lambda$33$lambda$32$lambda$31(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/o1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Lq7/c;Lq7/a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal$lambda$87$lambda$86$lambda$85(Lq7/c;Lq7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setupPlaybackButtonListeners$lambda$52$lambda$51(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final automaticPlay(Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 3

    .line 1
    const-string v0, "autoPlayAlbum"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p0}, Lo7/E;->G0(Landroid/os/Bundle;)LF9/a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "getContext(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {p1, p0, v0, v2, v1}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public buildModels(Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildHeaderModelInternal(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal(Lcom/apple/android/music/mediaapi/models/Album;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    check-cast p2, Ljava/util/Set;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModels(Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Set;)V

    return-void
.end method

.method public final clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->callbacks:Lo7/A;

    .line 3
    .line 4
    return-void
.end method

.method public final clearCachedHeader()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 3
    .line 4
    return-void
.end method

.method public final constructTrackItemId(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "track"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v1, "albumItem:"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, "-"

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, ":listItem"

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public final getAlbum()Lcom/apple/android/music/mediaapi/models/Album;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAlbumPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageData()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onActionButtonClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x1

    .line 31
    if-ne v0, v1, :cond_3

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 34
    .line 35
    new-instance v0, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p2, 0x0

    .line 48
    :goto_0
    const-string v1, "launch_mode"

    .line 49
    .line 50
    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lo7/E;->I0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->postError()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public onAddToLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->onSwipeItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onAddToQueueItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->putBackSwipedItem(I)V

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/r;->X(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->postError()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    :goto_0
    if-eqz p0, :cond_1

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public onDeleteFromLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->putBackSwipedItem(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->isMediaLibraryReady()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_7

    .line 24
    .line 25
    if-nez p1, :cond_3

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->context:Le/i;

    .line 29
    .line 30
    instance-of v0, p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    if-eqz v0, :cond_4

    .line 34
    .line 35
    check-cast p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_4
    move-object p2, v1

    .line 39
    :goto_0
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->launchMode:I

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x1

    .line 43
    if-ne v0, v3, :cond_5

    .line 44
    .line 45
    move v0, v3

    .line 46
    goto :goto_1

    .line 47
    :cond_5
    move v0, v2

    .line 48
    :goto_1
    invoke-static {p2, p1, v0, v3}, Lcom/apple/android/music/common/actionsheet/s;->g(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZ)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_6

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 55
    .line 56
    invoke-virtual {p0, p1, v1, v2}, Lcom/apple/android/music/common/r;->Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    :cond_6
    return-void

    .line 60
    :cond_7
    :goto_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->postError()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onDownloadItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->onSwipeItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onPlayNextItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    if-eqz p1, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    :cond_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->putBackSwipedItem(I)V

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 24
    .line 25
    invoke-virtual {p2, p1, p0}, Lcom/apple/android/music/common/r;->e0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->postError()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final pauseMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mMotionMgrRegistry:LY7/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LY7/b;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final restartMotion()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/epoxy/M;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/M;->d(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setAlbum(Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->album:Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    return-void
.end method

.method public final setLaunchMode(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->launchMode:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->arguments:Landroid/os/Bundle;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const-string v0, "launchMode"

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final setPageData(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setUpsellBannerTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->staticUpsellBannerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final shareItem(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "shareTitle"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/apple/android/music/common/r;->j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final showActionSheet(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V
    .locals 2

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "filter"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->b:Z

    .line 18
    .line 19
    iput-object p3, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->c:LF9/a;

    .line 20
    .line 21
    iput-boolean p4, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->g:Z

    .line 22
    .line 23
    iput-object p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    iput-boolean p2, v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->i:Z

    .line 27
    .line 28
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d1(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;)Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->albumPageViewController:Lo7/E;

    .line 33
    .line 34
    iput-object p0, p2, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p1, "actionsheet"

    .line 41
    .line 42
    invoke-virtual {p2, p0, p1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
