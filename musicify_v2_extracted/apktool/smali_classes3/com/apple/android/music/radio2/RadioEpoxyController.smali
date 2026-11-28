.class public final Lcom/apple/android/music/radio2/RadioEpoxyController;
.super Lcom/airbnb/epoxy/Typed4EpoxyController;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/radio2/RadioEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed4EpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        ">;[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/utils/t0<",
        "+",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        ">;>;>;",
        "Lcom/apple/android/music/common/w0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a4\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0002\u0008\u0002\n\u0002\u0008\u0006*\u0002\u00a0\u0001\u0008\u0007\u0018\u0000 \u00a3\u00012N\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0002\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0002\u00a4\u0001B/\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00172\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0014\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0014\u00a2\u0006\u0004\u0008$\u0010#Jc\u0010)\u001a\u00020\u00172\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0002\u0018\u00010\u00062\u0008\u0010(\u001a\u0004\u0018\u00010\nH\u0014\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\'\u00103\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u00083\u00104JQ\u00106\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u00032(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u00086\u00107JA\u0010B\u001a\u0004\u0018\u00010A2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00052\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ!\u0010E\u001a\u00020\u00172\u0006\u00109\u001a\u0002082\u0008\u0010D\u001a\u0004\u0018\u00010AH\u0002\u00a2\u0006\u0004\u0008E\u0010FJ/\u0010K\u001a\u00020>2\n\u0010H\u001a\u0006\u0012\u0002\u0008\u00030G2\n\u0010I\u001a\u0006\u0012\u0002\u0008\u00030G2\u0006\u0010J\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008K\u0010LJa\u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0S2\u0008\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\u0008\u0010P\u001a\u0004\u0018\u00010\u00072\u0008\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020>H\u0002\u00a2\u0006\u0004\u0008V\u0010WJO\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020U0S2\u0006\u0010;\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\u0008\u0010P\u001a\u0004\u0018\u00010\u00072\u0008\u0010Q\u001a\u0004\u0018\u00010\u00072\u0006\u0010R\u001a\u00020>H\u0002\u00a2\u0006\u0004\u0008Y\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010;\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\\\u0010]Jc\u0010`\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0010\u0008\u0002\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008`\u0010aJQ\u0010b\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00080\u0002\u0018\u00010\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008b\u00107J\u001f\u0010c\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008c\u0010dJ!\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010^\u001a\u00020\u00032\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u0008f\u0010gJ!\u0010j\u001a\u0002012\u0006\u0010h\u001a\u00020\u000b2\u0008\u0010i\u001a\u0004\u0018\u00010\u0005H\u0002\u00a2\u0006\u0004\u0008j\u0010kJ\u0017\u0010l\u001a\u00020\u00172\u0006\u0010N\u001a\u00020MH\u0002\u00a2\u0006\u0004\u0008l\u0010mJ)\u0010o\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\u0008\u0010n\u001a\u0004\u0018\u00010eH\u0002\u00a2\u0006\u0004\u0008o\u0010pJ\u001f\u0010r\u001a\u00020\u00072\u0006\u0010;\u001a\u00020q2\u0006\u0010N\u001a\u00020MH\u0002\u00a2\u0006\u0004\u0008r\u0010sJ~\u0010|\u001a\u00020\u0017*\u00020t2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00170u2\u0014\u0008\u0004\u0010x\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00170u2\u0014\u0008\u0004\u0010y\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00170u2(\u0008\u0004\u0010{\u001a\"\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030G\u0012\u0004\u0012\u00020U\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030G\u0012\u0004\u0012\u00020\u00170zH\u0082\u0008\u00a2\u0006\u0004\u0008|\u0010}R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010~R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u007fR\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0010\u0010\u0080\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0012\u0010\u0081\u0001R\u0017\u0010\u0082\u0001\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\u0017\u0010\u0084\u0001\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0084\u0001\u0010\u0083\u0001R\u0017\u0010\u0085\u0001\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0083\u0001R\u0017\u0010\u0086\u0001\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0001\u0010\u0083\u0001R\u0017\u0010\u0087\u0001\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0087\u0001\u0010\u0083\u0001R\u0017\u0010\u0088\u0001\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0088\u0001\u0010\u0083\u0001R8\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001\"\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020 0\u009d\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001R\u0018\u0010\u00a1\u0001\u001a\u00030\u00a0\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001\u00a8\u0006\u00a5\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/radio2/RadioEpoxyController;",
        "Lcom/airbnb/epoxy/Typed4EpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "Lcom/apple/android/music/common/w0;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/radio2/RadioViewModel;",
        "mViewModel",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "floatingElementsViewModel",
        "LXa/b;",
        "mSocialBadging",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;LXa/b;Landroidx/lifecycle/C;)V",
        "",
        "pauseMotion",
        "()V",
        "restartMotion",
        "Ljava/lang/RuntimeException;",
        "Lkotlin/RuntimeException;",
        "exception",
        "onExceptionSwallowed",
        "(Ljava/lang/RuntimeException;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "data",
        "radioRecents",
        "badgingMap",
        "banner",
        "buildModels",
        "(Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/common/w0;)V",
        "idStr",
        "addDivider",
        "(Ljava/lang/String;)V",
        "heroRadioList",
        "",
        "index",
        "Lcom/apple/android/music/common/S0;",
        "viewCtrl",
        "buildLegacyRadioHeroList",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V",
        "galileoRadioList",
        "buildGalileoRadioStations",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V",
        "Landroidx/databinding/ViewDataBinding;",
        "viewBinding",
        "multiplyLiveRadio",
        "station",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;",
        "videoFlavor",
        "",
        "doCenterCrop",
        "eventLocationType",
        "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
        "prepareVideoForStation",
        "(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
        "compEvent",
        "cleanupVideoForStation",
        "(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V",
        "Lcom/airbnb/epoxy/w;",
        "currentModel",
        "previouslyBoundModel",
        "binding",
        "modelNeedsVideoPreparation",
        "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z",
        "Lcom/apple/android/music/mediaapi/models/StationEvent;",
        "show",
        "multiplyRadioList",
        "cardHeading",
        "cardDescription",
        "isMotionAvailable",
        "Lcom/airbnb/epoxy/b0;",
        "Lcom/apple/android/music/C0;",
        "Lcom/airbnb/epoxy/l$a;",
        "createMultiplyStationModelBoundListener",
        "(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;",
        "Lcom/apple/android/music/z0;",
        "createGalileoStationModelBoundListener",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;",
        "Landroid/os/Bundle;",
        "createGalileoStationLongClickExtras",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;",
        "element",
        "contentsOverride",
        "buildStandardSwoosh",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V",
        "buildExpandedSwoosh",
        "buildLinksList",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V",
        "LN8/c$b;",
        "addSectionHeader",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;",
        "ctx",
        "parent",
        "getViewController",
        "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;",
        "determineNextUpdateTime",
        "(Lcom/apple/android/music/mediaapi/models/StationEvent;)V",
        "seeAllImpression",
        "logEditorialElementImpression",
        "(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V",
        "Lcom/apple/android/music/mediaapi/models/RadioStation;",
        "getCaption",
        "(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;)Ljava/lang/String;",
        "Lcom/airbnb/epoxy/X;",
        "Lkotlin/Function1;",
        "",
        "modelInitializer",
        "handleViewAttached",
        "handleViewDetached",
        "Lkotlin/Function3;",
        "handleBind",
        "multiplyRadioShowcaseParamBasicTypes",
        "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/radio2/RadioViewModel;",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "LXa/b;",
        "STANDARD_SWOOSH_ITEMS_ON_SCREEN",
        "I",
        "EXPANDED_SWOOSH_COLUMNS_ON_SCREEN",
        "EXPANDED_SWOOSH_ROWS_ON_SCREEN",
        "endSpacing",
        "itemSpacing",
        "peek",
        "LN8/d;",
        "logger",
        "impressionLogger",
        "LN8/d;",
        "getImpressionLogger",
        "()LN8/d;",
        "setImpressionLogger",
        "(LN8/d;)V",
        "Lq8/W2;",
        "mBindingComp",
        "Lq8/W2;",
        "LY7/b;",
        "mMotionMgrRegistry",
        "LY7/b;",
        "Lc8/c;",
        "mEpoxyVisRegistry",
        "Lc8/c;",
        "Lcom/airbnb/epoxy/M;",
        "mParentVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "",
        "mImpressionRecyclerViews",
        "Ljava/util/Set;",
        "com/apple/android/music/radio2/RadioEpoxyController$Q",
        "mRecyclerViewAttachStateChangeListener",
        "Lcom/apple/android/music/radio2/RadioEpoxyController$Q;",
        "Companion",
        "b",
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

.field private static final Companion:Lcom/apple/android/music/radio2/RadioEpoxyController$b;

.field public static final DEBUG:Z = false
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final MOTION_START_HEIGHT_PERCENT:F = 99.0f
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final MOTION_START_WIDTH_PERCENT:F = 60.0f
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "RadioEpoxyController"


# instance fields
.field private final EXPANDED_SWOOSH_COLUMNS_ON_SCREEN:I

.field private final EXPANDED_SWOOSH_ROWS_ON_SCREEN:I

.field private final STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

.field private final endSpacing:I

.field private final floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

.field private impressionLogger:LN8/d;

.field private final itemSpacing:I

.field private final mBindingComp:Lq8/W2;

.field private final mCtx:Landroid/content/Context;

.field private final mEpoxyVisRegistry:Lc8/c;

.field private final mImpressionRecyclerViews:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;"
        }
    .end annotation
.end field

.field private final mMotionMgrRegistry:LY7/b;

.field private final mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

.field private final mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/radio2/RadioEpoxyController$Q;

.field private final mSocialBadging:LXa/b;

.field private final mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

.field private final peek:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->Companion:Lcom/apple/android/music/radio2/RadioEpoxyController$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;LXa/b;Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mViewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "floatingElementsViewModel"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "mSocialBadging"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "viewLifecycleOwner"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed4EpoxyController;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 32
    .line 33
    iput-object p3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 34
    .line 35
    iput-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mSocialBadging:LXa/b;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const p3, 0x7f0b001f

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    iput p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const p3, 0x7f0b001e

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    iput p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->EXPANDED_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    const p3, 0x7f0b0082

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    iput p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->EXPANDED_SWOOSH_ROWS_ON_SCREEN:I

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const p3, 0x7f07013a

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    iput p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 88
    .line 89
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    const p3, 0x7f07012d

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    iput p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->itemSpacing:I

    .line 101
    .line 102
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const p2, 0x7f07012e

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    iput p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->peek:I

    .line 114
    .line 115
    new-instance p1, Lq8/W2;

    .line 116
    .line 117
    invoke-direct {p1}, Lq8/W2;-><init>()V

    .line 118
    .line 119
    .line 120
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mBindingComp:Lq8/W2;

    .line 121
    .line 122
    new-instance p1, LY7/b;

    .line 123
    .line 124
    invoke-direct {p1}, LY7/b;-><init>()V

    .line 125
    .line 126
    .line 127
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 128
    .line 129
    new-instance p1, Lc8/c;

    .line 130
    .line 131
    invoke-direct {p1}, Lc8/c;-><init>()V

    .line 132
    .line 133
    .line 134
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 135
    .line 136
    new-instance p2, Lc8/b;

    .line 137
    .line 138
    invoke-direct {p2, p1}, Lc8/b;-><init>(Lc8/c;)V

    .line 139
    .line 140
    .line 141
    iput-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 142
    .line 143
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 144
    .line 145
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 149
    .line 150
    new-instance p1, Lcom/apple/android/music/radio2/RadioEpoxyController$Q;

    .line 151
    .line 152
    invoke-direct {p1, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$Q;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 153
    .line 154
    .line 155
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/radio2/RadioEpoxyController$Q;

    .line 156
    .line 157
    invoke-interface {p5}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance p2, Lcom/apple/android/music/radio2/RadioEpoxyController$a;

    .line 162
    .line 163
    invoke-direct {p2, p5, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$a;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public static synthetic a(LY7/d;Landroid/view/View;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->prepareVideoForStation$lambda$46(LY7/d;Landroid/view/View;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$cleanupVideoForStation(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->cleanupVideoForStation(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$createGalileoStationLongClickExtras(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationLongClickExtras(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMCtx$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMEpoxyVisRegistry$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Lc8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMImpressionRecyclerViews$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMSocialBadging$p(Lcom/apple/android/music/radio2/RadioEpoxyController;)LXa/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mSocialBadging:LXa/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getViewController(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$logEditorialElementImpression(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->logEditorialElementImpression(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$modelNeedsVideoPreparation(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->modelNeedsVideoPreparation(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$prepareVideoForStation(Lcom/apple/android/music/radio2/RadioEpoxyController;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/radio2/RadioEpoxyController;->prepareVideoForStation(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final addDivider(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/V;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/V;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v1, 0x7f07013a

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {v0, p1}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 26
    .line 27
    .line 28
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private final addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;
    .locals 12

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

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
    const-string v2, "room"

    .line 9
    .line 10
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v0, v1

    .line 32
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    const-string v3, "primary-content"

    .line 39
    .line 40
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 45
    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    move-object v7, v2

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move-object v7, v1

    .line 63
    :goto_1
    sget-object v2, Lka/d;->a:Lai/t;

    .line 64
    .line 65
    iget-object v4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 66
    .line 67
    iget-object v5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mBindingComp:Lq8/W2;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    const/4 v0, 0x0

    .line 78
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    const/4 v11, 0x1

    .line 83
    move-object v3, p0

    .line 84
    move-object v6, p1

    .line 85
    move-object v8, p2

    .line 86
    invoke-static/range {v3 .. v11}, Lka/d$a;->a(Lcom/airbnb/epoxy/r;Landroid/content/Context;Lq8/W2;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/Boolean;Z)V

    .line 87
    .line 88
    .line 89
    return-object v1
.end method

.method public static synthetic b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/z0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationModelBoundListener$lambda$66(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/z0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v6, p4

    .line 6
    .line 7
    invoke-direct {v1, v2, v6}, Lcom/apple/android/music/radio2/RadioEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_7

    .line 16
    .line 17
    const-string v3, "contents"

    .line 18
    .line 19
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 24
    .line 25
    if-eqz v0, :cond_7

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    if-eqz v7, :cond_7

    .line 32
    .line 33
    new-instance v8, Lcom/apple/android/music/radio2/RadioEpoxyController$h;

    .line 34
    .line 35
    invoke-direct {v8, v1}, Lcom/apple/android/music/radio2/RadioEpoxyController$h;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v9, "element:"

    .line 45
    .line 46
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, ":carousel"

    .line 53
    .line 54
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v8, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    iget v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->EXPANDED_SWOOSH_ROWS_ON_SCREEN:I

    .line 65
    .line 66
    array-length v3, v7

    .line 67
    const/4 v5, 0x0

    .line 68
    const/4 v11, 0x0

    .line 69
    :goto_0
    if-ge v5, v3, :cond_1

    .line 70
    .line 71
    aget-object v12, v7, v5

    .line 72
    .line 73
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 74
    .line 75
    .line 76
    move-result-object v12

    .line 77
    if-eqz v12, :cond_0

    .line 78
    .line 79
    add-int/lit8 v11, v11, 0x1

    .line 80
    .line 81
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-static {v0, v11}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    const/4 v11, 0x1

    .line 89
    invoke-static {v11, v0}, Ljava/lang/Math;->max(II)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {v8, v0}, Lc8/a;->D(I)Lc8/a;

    .line 94
    .line 95
    .line 96
    iget v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->EXPANDED_SWOOSH_COLUMNS_ON_SCREEN:I

    .line 97
    .line 98
    int-to-float v0, v0

    .line 99
    invoke-virtual {v8, v0}, Lc8/a;->G(F)Lc8/a;

    .line 100
    .line 101
    .line 102
    iget v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->peek:I

    .line 103
    .line 104
    invoke-virtual {v8, v0}, Lc8/a;->L(I)Lc8/a;

    .line 105
    .line 106
    .line 107
    new-instance v12, Lcom/airbnb/epoxy/Carousel$b;

    .line 108
    .line 109
    iget v13, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 110
    .line 111
    iget-object v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 112
    .line 113
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const v3, 0x7f070130

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 121
    .line 122
    .line 123
    move-result v16

    .line 124
    const/16 v17, 0x0

    .line 125
    .line 126
    const/4 v14, 0x0

    .line 127
    move v15, v13

    .line 128
    invoke-direct/range {v12 .. v17}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v8, v12}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v8, v0}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 139
    .line 140
    .line 141
    iget-object v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 142
    .line 143
    const-string v3, "registry"

    .line 144
    .line 145
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    new-instance v5, Lc8/b;

    .line 149
    .line 150
    invoke-direct {v5, v0}, Lc8/b;-><init>(Lc8/c;)V

    .line 151
    .line 152
    .line 153
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$c;

    .line 154
    .line 155
    move/from16 v3, p3

    .line 156
    .line 157
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$c;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Lc8/b;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v8, v0}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 161
    .line 162
    .line 163
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$d;

    .line 164
    .line 165
    invoke-direct {v0, v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$d;-><init>(Lc8/b;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v8, v0}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 169
    .line 170
    .line 171
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$e;

    .line 172
    .line 173
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/android/music/radio2/RadioEpoxyController$e;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v8, v0}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    new-instance v0, Ljava/util/ArrayList;

    .line 186
    .line 187
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 188
    .line 189
    .line 190
    array-length v3, v7

    .line 191
    const/4 v4, 0x0

    .line 192
    const/4 v5, 0x0

    .line 193
    const/4 v12, 0x0

    .line 194
    :goto_1
    if-ge v4, v3, :cond_6

    .line 195
    .line 196
    aget-object v13, v7, v4

    .line 197
    .line 198
    add-int/lit8 v14, v5, 0x1

    .line 199
    .line 200
    iget-object v15, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mSocialBadging:LXa/b;

    .line 201
    .line 202
    move-object/from16 v11, p2

    .line 203
    .line 204
    invoke-virtual {v15, v13, v11}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v15

    .line 208
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 209
    .line 210
    .line 211
    move-result-object v17

    .line 212
    if-eqz v17, :cond_4

    .line 213
    .line 214
    new-instance v10, Landroidx/lifecycle/MutableLiveData;

    .line 215
    .line 216
    invoke-direct {v10}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v17

    .line 223
    move/from16 v18, v3

    .line 224
    .line 225
    if-eqz v17, :cond_2

    .line 226
    .line 227
    filled-new-array/range {v17 .. v17}, [Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-virtual {v10, v3}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_2
    move/from16 v17, v4

    .line 235
    .line 236
    const/4 v3, 0x0

    .line 237
    const/4 v4, 0x0

    .line 238
    invoke-virtual {v13, v4, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    new-instance v3, Lcom/apple/android/music/l0;

    .line 243
    .line 244
    invoke-direct {v3}, Lcom/apple/android/music/l0;-><init>()V

    .line 245
    .line 246
    .line 247
    move/from16 p3, v5

    .line 248
    .line 249
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    move-object/from16 v19, v7

    .line 254
    .line 255
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v7

    .line 259
    new-instance v11, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v11, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    const-string v5, ":relationship:"

    .line 268
    .line 269
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    invoke-virtual {v3, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v5

    .line 286
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 287
    .line 288
    .line 289
    iput-object v5, v3, Lcom/apple/android/music/l0;->M:Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 300
    .line 301
    .line 302
    iput-object v5, v3, Lcom/apple/android/music/l0;->b0:Ljava/lang/Integer;

    .line 303
    .line 304
    sget-object v5, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 305
    .line 306
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 307
    .line 308
    .line 309
    iput-object v5, v3, Lcom/apple/android/music/l0;->T:Lcom/apple/android/music/i0;

    .line 310
    .line 311
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 312
    .line 313
    .line 314
    iput-object v10, v3, Lcom/apple/android/music/l0;->y:Landroidx/lifecycle/MutableLiveData;

    .line 315
    .line 316
    iget-object v5, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mBindingComp:Lq8/W2;

    .line 317
    .line 318
    invoke-virtual {v5, v4}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 319
    .line 320
    .line 321
    move-result v5

    .line 322
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 327
    .line 328
    .line 329
    iput-object v5, v3, Lcom/apple/android/music/l0;->Q:Ljava/lang/Integer;

    .line 330
    .line 331
    invoke-static {v13}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 336
    .line 337
    .line 338
    iput-object v5, v3, Lcom/apple/android/music/l0;->H:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    if-eqz v5, :cond_3

    .line 345
    .line 346
    const/4 v5, 0x1

    .line 347
    goto :goto_2

    .line 348
    :cond_3
    const/4 v5, 0x0

    .line 349
    :goto_2
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 350
    .line 351
    .line 352
    iput-boolean v5, v3, Lcom/apple/android/music/l0;->L:Z

    .line 353
    .line 354
    iget-object v5, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 355
    .line 356
    invoke-static {v5, v4}, Lq8/H7;->M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 361
    .line 362
    .line 363
    iput-object v5, v3, Lcom/apple/android/music/l0;->U:Ljava/lang/String;

    .line 364
    .line 365
    iget-object v5, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 366
    .line 367
    invoke-static {v5, v4}, Lq8/H7;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)I

    .line 368
    .line 369
    .line 370
    move-result v5

    .line 371
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 372
    .line 373
    .line 374
    move-result-object v5

    .line 375
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 376
    .line 377
    .line 378
    iput-object v5, v3, Lcom/apple/android/music/l0;->V:Ljava/lang/Integer;

    .line 379
    .line 380
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v5

    .line 384
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 385
    .line 386
    .line 387
    iput-object v5, v3, Lcom/apple/android/music/l0;->W:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 390
    .line 391
    .line 392
    move-result v5

    .line 393
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 394
    .line 395
    .line 396
    iput-boolean v5, v3, Lcom/apple/android/music/l0;->c0:Z

    .line 397
    .line 398
    invoke-static {v4}, Lq8/H7;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v5

    .line 402
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 403
    .line 404
    .line 405
    iput-object v5, v3, Lcom/apple/android/music/l0;->X:Ljava/lang/String;

    .line 406
    .line 407
    invoke-static {v4}, Lq8/H7;->L(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 408
    .line 409
    .line 410
    move-result v5

    .line 411
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 412
    .line 413
    .line 414
    move-result-object v5

    .line 415
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 416
    .line 417
    .line 418
    iput-object v5, v3, Lcom/apple/android/music/l0;->Y:Ljava/lang/Integer;

    .line 419
    .line 420
    iget-object v5, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 421
    .line 422
    invoke-static {v4}, Lq8/W2;->B(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v7

    .line 426
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    const v10, 0x7f140ad1

    .line 431
    .line 432
    .line 433
    invoke-virtual {v5, v10, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 438
    .line 439
    .line 440
    iput-object v5, v3, Lcom/apple/android/music/l0;->Z:Ljava/lang/String;

    .line 441
    .line 442
    invoke-static {v4}, Lq8/H7;->K(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 443
    .line 444
    .line 445
    move-result v4

    .line 446
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 447
    .line 448
    .line 449
    move-result-object v4

    .line 450
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 451
    .line 452
    .line 453
    iput-object v4, v3, Lcom/apple/android/music/l0;->a0:Ljava/lang/Integer;

    .line 454
    .line 455
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 456
    .line 457
    .line 458
    iput-object v15, v3, Lcom/apple/android/music/l0;->d0:Ljava/util/List;

    .line 459
    .line 460
    sub-int v5, p3, v12

    .line 461
    .line 462
    iget v4, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->EXPANDED_SWOOSH_ROWS_ON_SCREEN:I

    .line 463
    .line 464
    rem-int/2addr v5, v4

    .line 465
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 466
    .line 467
    .line 468
    iput v5, v3, Lcom/apple/android/music/l0;->x:I

    .line 469
    .line 470
    new-instance v4, Lcom/apple/android/music/radio2/RadioEpoxyController$f;

    .line 471
    .line 472
    invoke-direct {v4, v13, v2, v1, v6}, Lcom/apple/android/music/radio2/RadioEpoxyController$f;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 476
    .line 477
    .line 478
    iput-object v4, v3, Lcom/apple/android/music/l0;->k:Lcom/airbnb/epoxy/b0;

    .line 479
    .line 480
    new-instance v4, Lcom/apple/android/music/radio2/RadioEpoxyController$g;

    .line 481
    .line 482
    invoke-direct {v4, v2, v13, v1}, Lcom/apple/android/music/radio2/RadioEpoxyController$g;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 486
    .line 487
    .line 488
    iput-object v4, v3, Lcom/apple/android/music/l0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$g;

    .line 489
    .line 490
    move-object v10, v3

    .line 491
    goto :goto_3

    .line 492
    :cond_4
    move/from16 v18, v3

    .line 493
    .line 494
    move/from16 v17, v4

    .line 495
    .line 496
    move-object/from16 v19, v7

    .line 497
    .line 498
    const/4 v4, 0x0

    .line 499
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    add-int/lit8 v12, v12, 0x1

    .line 503
    .line 504
    move-object v10, v4

    .line 505
    :goto_3
    if-eqz v10, :cond_5

    .line 506
    .line 507
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    :cond_5
    add-int/lit8 v4, v17, 0x1

    .line 511
    .line 512
    move v5, v14

    .line 513
    move/from16 v3, v18

    .line 514
    .line 515
    move-object/from16 v7, v19

    .line 516
    .line 517
    const/4 v11, 0x1

    .line 518
    goto/16 :goto_1

    .line 519
    .line 520
    :cond_6
    invoke-virtual {v8, v0}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 521
    .line 522
    .line 523
    invoke-interface {v1, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 524
    .line 525
    .line 526
    :cond_7
    return-void
.end method

.method private final buildGalileoRadioStations(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move/from16 v7, p3

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    new-instance v10, Ljava/text/SimpleDateFormat;

    .line 9
    .line 10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "h:mm a"

    .line 15
    .line 16
    invoke-static {v1, v2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v10, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const v2, 0x7f050016

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_1d

    .line 41
    .line 42
    const-string v2, "children"

    .line 43
    .line 44
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 49
    .line 50
    if-eqz v1, :cond_1d

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    if-eqz v11, :cond_1d

    .line 57
    .line 58
    iget-object v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const v2, 0x7f0b0081

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 68
    .line 69
    .line 70
    move-result v12

    .line 71
    new-instance v1, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    array-length v2, v11

    .line 77
    const/4 v3, 0x0

    .line 78
    :goto_0
    const-string v15, "contents"

    .line 79
    .line 80
    if-ge v3, v2, :cond_2

    .line 81
    .line 82
    aget-object v5, v11, v3

    .line 83
    .line 84
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    if-eqz v6, :cond_0

    .line 89
    .line 90
    invoke-interface {v6, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 95
    .line 96
    if-eqz v6, :cond_0

    .line 97
    .line 98
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-eqz v6, :cond_0

    .line 103
    .line 104
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    if-eqz v6, :cond_0

    .line 111
    .line 112
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 113
    .line 114
    .line 115
    move-result-object v14

    .line 116
    goto :goto_1

    .line 117
    :cond_0
    const/4 v14, 0x0

    .line 118
    :goto_1
    if-eqz v14, :cond_1

    .line 119
    .line 120
    invoke-static {v1, v12}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildGalileoRadioStations$lambda$44$lambda$25(Ljava/util/List;I)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    check-cast v6, Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_1
    add-int/2addr v3, v9

    .line 130
    goto :goto_0

    .line 131
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v16

    .line 135
    const/4 v1, 0x0

    .line 136
    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    const-string v3, "registry"

    .line 141
    .line 142
    const-string v5, "element:"

    .line 143
    .line 144
    const-string v6, ":relationship:"

    .line 145
    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    const-string v14, " "

    .line 149
    .line 150
    if-eqz v2, :cond_e

    .line 151
    .line 152
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    add-int/lit8 v18, v1, 0x1

    .line 157
    .line 158
    if-ltz v1, :cond_d

    .line 159
    .line 160
    check-cast v2, Ljava/util/List;

    .line 161
    .line 162
    new-instance v9, Lcom/apple/android/music/radio2/RadioEpoxyController$v;

    .line 163
    .line 164
    invoke-direct {v9, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$v;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    move-object/from16 v20, v2

    .line 172
    .line 173
    new-instance v2, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v5, ":carousel:"

    .line 182
    .line 183
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v9, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    int-to-float v1, v12

    .line 197
    invoke-virtual {v9, v1}, Lc8/a;->G(F)Lc8/a;

    .line 198
    .line 199
    .line 200
    iget-object v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 201
    .line 202
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    const v2, 0x7f070561

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 210
    .line 211
    .line 212
    move-result v25

    .line 213
    iget v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 214
    .line 215
    sub-int v1, v1, v25

    .line 216
    .line 217
    invoke-virtual {v9, v1}, Lc8/a;->L(I)Lc8/a;

    .line 218
    .line 219
    .line 220
    new-instance v21, Lcom/airbnb/epoxy/Carousel$b;

    .line 221
    .line 222
    iget v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 223
    .line 224
    iget-object v2, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 225
    .line 226
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    const v5, 0x7f0700e6

    .line 231
    .line 232
    .line 233
    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 234
    .line 235
    .line 236
    move-result v23

    .line 237
    if-eqz v8, :cond_3

    .line 238
    .line 239
    iget v2, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 240
    .line 241
    move/from16 v24, v2

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_3
    const/16 v24, 0x0

    .line 245
    .line 246
    :goto_3
    move/from16 v26, v25

    .line 247
    .line 248
    move/from16 v22, v1

    .line 249
    .line 250
    invoke-direct/range {v21 .. v26}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 251
    .line 252
    .line 253
    move-object/from16 v1, v21

    .line 254
    .line 255
    invoke-virtual {v9, v1}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {v9, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 263
    .line 264
    .line 265
    iget-object v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 266
    .line 267
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    new-instance v2, Lc8/b;

    .line 271
    .line 272
    invoke-direct {v2, v1}, Lc8/b;-><init>(Lc8/c;)V

    .line 273
    .line 274
    .line 275
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$i;

    .line 276
    .line 277
    invoke-direct {v1, v0, v4, v7, v2}, Lcom/apple/android/music/radio2/RadioEpoxyController$i;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILc8/b;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v9, v1}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 281
    .line 282
    .line 283
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$j;

    .line 284
    .line 285
    invoke-direct {v1, v2}, Lcom/apple/android/music/radio2/RadioEpoxyController$j;-><init>(Lc8/b;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v9, v1}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 289
    .line 290
    .line 291
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$k;

    .line 292
    .line 293
    invoke-direct {v1, v0, v4, v7}, Lcom/apple/android/music/radio2/RadioEpoxyController$k;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v9, v1}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 297
    .line 298
    .line 299
    move-object/from16 v2, v20

    .line 300
    .line 301
    check-cast v2, Ljava/util/Collection;

    .line 302
    .line 303
    const/4 v1, 0x0

    .line 304
    new-array v3, v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 305
    .line 306
    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v13

    .line 310
    new-instance v1, Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 313
    .line 314
    .line 315
    array-length v2, v13

    .line 316
    const/4 v3, 0x0

    .line 317
    :goto_4
    if-ge v3, v2, :cond_c

    .line 318
    .line 319
    aget-object v5, v13, v3

    .line 320
    .line 321
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 322
    .line 323
    move-object/from16 v20, v1

    .line 324
    .line 325
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    if-eqz v1, :cond_a

    .line 330
    .line 331
    invoke-interface {v1, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 336
    .line 337
    if-eqz v1, :cond_a

    .line 338
    .line 339
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    if-eqz v1, :cond_a

    .line 344
    .line 345
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 350
    .line 351
    move/from16 v21, v2

    .line 352
    .line 353
    if-eqz v1, :cond_9

    .line 354
    .line 355
    iget-object v2, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 356
    .line 357
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    invoke-virtual {v2, v0}, Lcom/apple/android/music/radio2/RadioViewModel;->getCurrentlyPlayingShow(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    if-eqz v0, :cond_4

    .line 366
    .line 367
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    invoke-virtual {v10, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-virtual {v10, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    goto :goto_5

    .line 388
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    new-instance v2, Ljava/util/Date;

    .line 392
    .line 393
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v10, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    :goto_5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->BACKGROUND_STATIC_1X1:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 400
    .line 401
    move-object/from16 v22, v0

    .line 402
    .line 403
    move/from16 v23, v3

    .line 404
    .line 405
    const/4 v0, 0x1

    .line 406
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    new-instance v0, Lcom/apple/android/music/z0;

    .line 415
    .line 416
    invoke-direct {v0}, Lcom/apple/android/music/z0;-><init>()V

    .line 417
    .line 418
    .line 419
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v5

    .line 427
    move/from16 v24, v8

    .line 428
    .line 429
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    move/from16 v25, v12

    .line 434
    .line 435
    const-string v12, "galileoRadioList:"

    .line 436
    .line 437
    move-object/from16 v26, v13

    .line 438
    .line 439
    const-string v13, ":galileoLiveRadio:"

    .line 440
    .line 441
    invoke-static {v12, v4, v13, v5, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v4

    .line 452
    invoke-virtual {v0, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 460
    .line 461
    .line 462
    iput-object v4, v0, Lcom/apple/android/music/z0;->x:Ljava/lang/String;

    .line 463
    .line 464
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 465
    .line 466
    .line 467
    iput-object v3, v0, Lcom/apple/android/music/z0;->y:Ljava/lang/String;

    .line 468
    .line 469
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 470
    .line 471
    .line 472
    iput-object v2, v0, Lcom/apple/android/music/z0;->H:Ljava/lang/String;

    .line 473
    .line 474
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v4

    .line 478
    if-eqz v22, :cond_5

    .line 479
    .line 480
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    invoke-virtual/range {v22 .. v22}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    invoke-static {v2, v14, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    :goto_6
    move-object v5, v2

    .line 493
    move-object v2, v6

    .line 494
    goto :goto_8

    .line 495
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 500
    .line 501
    if-eqz v3, :cond_6

    .line 502
    .line 503
    move-object v3, v1

    .line 504
    check-cast v3, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 505
    .line 506
    goto :goto_7

    .line 507
    :cond_6
    move-object/from16 v3, v17

    .line 508
    .line 509
    :goto_7
    if-eqz v3, :cond_7

    .line 510
    .line 511
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getTagline()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v3

    .line 515
    if-nez v3, :cond_8

    .line 516
    .line 517
    :cond_7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    :cond_8
    invoke-static {v2, v14, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    goto :goto_6

    .line 526
    :goto_8
    const/4 v6, 0x0

    .line 527
    move-object/from16 v3, p4

    .line 528
    .line 529
    move-object v8, v0

    .line 530
    move-object v12, v2

    .line 531
    move-object/from16 v13, v20

    .line 532
    .line 533
    move-object/from16 v0, p0

    .line 534
    .line 535
    move-object/from16 v2, p1

    .line 536
    .line 537
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationModelBoundListener(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;

    .line 538
    .line 539
    .line 540
    move-result-object v4

    .line 541
    move-object v6, v2

    .line 542
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 543
    .line 544
    .line 545
    iput-object v4, v8, Lcom/apple/android/music/z0;->k:Lcom/airbnb/epoxy/b0;

    .line 546
    .line 547
    new-instance v2, Lcom/apple/android/music/radio2/RadioEpoxyController$l;

    .line 548
    .line 549
    invoke-direct {v2, v6, v1, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$l;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 553
    .line 554
    .line 555
    iput-object v2, v8, Lcom/apple/android/music/z0;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$l;

    .line 556
    .line 557
    goto :goto_b

    .line 558
    :cond_9
    :goto_9
    move/from16 v23, v3

    .line 559
    .line 560
    move/from16 v24, v8

    .line 561
    .line 562
    move/from16 v25, v12

    .line 563
    .line 564
    move-object/from16 v26, v13

    .line 565
    .line 566
    move-object/from16 v13, v20

    .line 567
    .line 568
    move-object v12, v6

    .line 569
    move-object v6, v4

    .line 570
    goto :goto_a

    .line 571
    :cond_a
    move/from16 v21, v2

    .line 572
    .line 573
    goto :goto_9

    .line 574
    :goto_a
    move-object/from16 v8, v17

    .line 575
    .line 576
    :goto_b
    if-eqz v8, :cond_b

    .line 577
    .line 578
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    :cond_b
    const/16 v19, 0x1

    .line 582
    .line 583
    add-int/lit8 v3, v23, 0x1

    .line 584
    .line 585
    move-object v4, v6

    .line 586
    move-object v6, v12

    .line 587
    move-object v1, v13

    .line 588
    move/from16 v2, v21

    .line 589
    .line 590
    move/from16 v8, v24

    .line 591
    .line 592
    move/from16 v12, v25

    .line 593
    .line 594
    move-object/from16 v13, v26

    .line 595
    .line 596
    goto/16 :goto_4

    .line 597
    .line 598
    :cond_c
    move-object v13, v1

    .line 599
    move-object v6, v4

    .line 600
    move/from16 v24, v8

    .line 601
    .line 602
    move/from16 v25, v12

    .line 603
    .line 604
    invoke-virtual {v9, v13}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 605
    .line 606
    .line 607
    invoke-interface {v0, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 608
    .line 609
    .line 610
    move/from16 v1, v18

    .line 611
    .line 612
    const/4 v9, 0x1

    .line 613
    goto/16 :goto_2

    .line 614
    .line 615
    :cond_d
    invoke-static {}, Lbi/o;->z()V

    .line 616
    .line 617
    .line 618
    throw v17

    .line 619
    :cond_e
    move-object v12, v6

    .line 620
    move-object v6, v4

    .line 621
    new-instance v1, Lcom/apple/android/music/y0;

    .line 622
    .line 623
    invoke-direct {v1}, Lcom/apple/android/music/y0;-><init>()V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    new-instance v4, Ljava/lang/StringBuilder;

    .line 631
    .line 632
    const-string v8, "header:multiplyRadioList:"

    .line 633
    .line 634
    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v2

    .line 644
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 652
    .line 653
    .line 654
    iput-object v2, v1, Lcom/apple/android/music/y0;->k:Ljava/lang/String;

    .line 655
    .line 656
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 657
    .line 658
    .line 659
    move-result-object v2

    .line 660
    if-eqz v2, :cond_f

    .line 661
    .line 662
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSubtitle()Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v2

    .line 666
    goto :goto_c

    .line 667
    :cond_f
    move-object/from16 v2, v17

    .line 668
    .line 669
    :goto_c
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 670
    .line 671
    .line 672
    iput-object v2, v1, Lcom/apple/android/music/y0;->l:Ljava/lang/String;

    .line 673
    .line 674
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 675
    .line 676
    .line 677
    const/4 v2, 0x1

    .line 678
    iput-boolean v2, v1, Lcom/apple/android/music/y0;->x:Z

    .line 679
    .line 680
    invoke-interface {v0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 681
    .line 682
    .line 683
    new-instance v9, Lcom/apple/android/music/radio2/RadioEpoxyController$u;

    .line 684
    .line 685
    invoke-direct {v9, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$u;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v1

    .line 692
    new-instance v2, Ljava/lang/StringBuilder;

    .line 693
    .line 694
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 698
    .line 699
    .line 700
    const-string v1, ":showcase-carousel"

    .line 701
    .line 702
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 703
    .line 704
    .line 705
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object v1

    .line 709
    invoke-virtual {v9, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 710
    .line 711
    .line 712
    iget-object v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 713
    .line 714
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 715
    .line 716
    .line 717
    move-result-object v1

    .line 718
    const v2, 0x7f0b001e

    .line 719
    .line 720
    .line 721
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    int-to-float v1, v1

    .line 726
    invoke-virtual {v9, v1}, Lc8/a;->G(F)Lc8/a;

    .line 727
    .line 728
    .line 729
    iget v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->peek:I

    .line 730
    .line 731
    invoke-virtual {v9, v1}, Lc8/a;->L(I)Lc8/a;

    .line 732
    .line 733
    .line 734
    new-instance v20, Lcom/airbnb/epoxy/Carousel$b;

    .line 735
    .line 736
    iget v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 737
    .line 738
    iget-object v2, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 739
    .line 740
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 741
    .line 742
    .line 743
    move-result-object v2

    .line 744
    const v4, 0x7f070130

    .line 745
    .line 746
    .line 747
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 748
    .line 749
    .line 750
    move-result v24

    .line 751
    iget v2, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->itemSpacing:I

    .line 752
    .line 753
    const/16 v22, 0x0

    .line 754
    .line 755
    move/from16 v23, v1

    .line 756
    .line 757
    move/from16 v21, v1

    .line 758
    .line 759
    move/from16 v25, v2

    .line 760
    .line 761
    invoke-direct/range {v20 .. v25}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 762
    .line 763
    .line 764
    move-object/from16 v1, v20

    .line 765
    .line 766
    invoke-virtual {v9, v1}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 767
    .line 768
    .line 769
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v1

    .line 773
    invoke-virtual {v9, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 774
    .line 775
    .line 776
    iget-object v1, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 777
    .line 778
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 779
    .line 780
    .line 781
    new-instance v2, Lc8/b;

    .line 782
    .line 783
    invoke-direct {v2, v1}, Lc8/b;-><init>(Lc8/c;)V

    .line 784
    .line 785
    .line 786
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$m;

    .line 787
    .line 788
    invoke-direct {v1, v0, v6, v7, v2}, Lcom/apple/android/music/radio2/RadioEpoxyController$m;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILc8/b;)V

    .line 789
    .line 790
    .line 791
    invoke-virtual {v9, v1}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 792
    .line 793
    .line 794
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$n;

    .line 795
    .line 796
    invoke-direct {v1, v2}, Lcom/apple/android/music/radio2/RadioEpoxyController$n;-><init>(Lc8/b;)V

    .line 797
    .line 798
    .line 799
    invoke-virtual {v9, v1}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 800
    .line 801
    .line 802
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$o;

    .line 803
    .line 804
    invoke-direct {v1, v0, v6, v7}, Lcom/apple/android/music/radio2/RadioEpoxyController$o;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 805
    .line 806
    .line 807
    invoke-virtual {v9, v1}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 808
    .line 809
    .line 810
    new-instance v1, Ljava/util/ArrayList;

    .line 811
    .line 812
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 813
    .line 814
    .line 815
    array-length v2, v11

    .line 816
    const/4 v3, 0x0

    .line 817
    :goto_d
    if-ge v3, v2, :cond_13

    .line 818
    .line 819
    aget-object v4, v11, v3

    .line 820
    .line 821
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 822
    .line 823
    .line 824
    move-result-object v5

    .line 825
    if-eqz v5, :cond_12

    .line 826
    .line 827
    invoke-interface {v5, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    move-result-object v5

    .line 831
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 832
    .line 833
    if-eqz v5, :cond_12

    .line 834
    .line 835
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 836
    .line 837
    .line 838
    move-result-object v5

    .line 839
    if-eqz v5, :cond_12

    .line 840
    .line 841
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v5

    .line 845
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 846
    .line 847
    if-eqz v5, :cond_11

    .line 848
    .line 849
    instance-of v7, v5, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 850
    .line 851
    if-eqz v7, :cond_10

    .line 852
    .line 853
    new-instance v7, Lkotlin/Pair;

    .line 854
    .line 855
    invoke-direct {v7, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 859
    .line 860
    .line 861
    goto :goto_e

    .line 862
    :cond_10
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    :cond_11
    :goto_e
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 866
    .line 867
    :cond_12
    const/16 v19, 0x1

    .line 868
    .line 869
    add-int/lit8 v3, v3, 0x1

    .line 870
    .line 871
    goto :goto_d

    .line 872
    :cond_13
    const/4 v13, 0x0

    .line 873
    const/16 v19, 0x1

    .line 874
    .line 875
    new-array v2, v13, [Lkotlin/Pair;

    .line 876
    .line 877
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v11

    .line 881
    new-instance v15, Ljava/util/ArrayList;

    .line 882
    .line 883
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 884
    .line 885
    .line 886
    array-length v7, v11

    .line 887
    move v1, v13

    .line 888
    move v8, v1

    .line 889
    :goto_f
    if-ge v8, v7, :cond_1c

    .line 890
    .line 891
    aget-object v2, v11, v8

    .line 892
    .line 893
    add-int/lit8 v16, v1, 0x1

    .line 894
    .line 895
    check-cast v2, Lkotlin/Pair;

    .line 896
    .line 897
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v3

    .line 901
    move-object v4, v3

    .line 902
    check-cast v4, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 903
    .line 904
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v2

    .line 908
    move-object v3, v2

    .line 909
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 910
    .line 911
    iget-object v2, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mSocialBadging:LXa/b;

    .line 912
    .line 913
    move-object/from16 v5, p2

    .line 914
    .line 915
    invoke-virtual {v2, v4, v5}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 916
    .line 917
    .line 918
    move-result-object v2

    .line 919
    iget-object v13, v0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 920
    .line 921
    move/from16 p3, v1

    .line 922
    .line 923
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v1

    .line 927
    invoke-virtual {v13, v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getCurrentlyPlayingShow(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 928
    .line 929
    .line 930
    move-result-object v13

    .line 931
    const-string v1, ":showcase"

    .line 932
    .line 933
    const-string v6, ":multiplyLiveRadio:"

    .line 934
    .line 935
    move/from16 v18, v7

    .line 936
    .line 937
    const-string v7, "multiplyRadioList:"

    .line 938
    .line 939
    if-eqz v13, :cond_19

    .line 940
    .line 941
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 945
    .line 946
    .line 947
    move-object/from16 v20, v1

    .line 948
    .line 949
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 950
    .line 951
    .line 952
    move-result-object v1

    .line 953
    invoke-virtual {v10, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 957
    .line 958
    .line 959
    move-result-object v1

    .line 960
    invoke-virtual {v10, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    invoke-direct {v0, v13}, Lcom/apple/android/music/radio2/RadioEpoxyController;->determineNextUpdateTime(Lcom/apple/android/music/mediaapi/models/StationEvent;)V

    .line 964
    .line 965
    .line 966
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MEDIUM_16x9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 967
    .line 968
    invoke-virtual {v13, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 969
    .line 970
    .line 971
    move-result-object v21

    .line 972
    invoke-static {}, Lja/u0;->c()Z

    .line 973
    .line 974
    .line 975
    move-result v1

    .line 976
    if-eqz v1, :cond_14

    .line 977
    .line 978
    if-eqz v21, :cond_14

    .line 979
    .line 980
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v1

    .line 984
    goto :goto_10

    .line 985
    :cond_14
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getHeroImageUrl()Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v1

    .line 989
    :goto_10
    invoke-static {}, Lja/u0;->c()Z

    .line 990
    .line 991
    .line 992
    move-result v22

    .line 993
    if-eqz v22, :cond_15

    .line 994
    .line 995
    if-eqz v21, :cond_15

    .line 996
    .line 997
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v22

    .line 1001
    :goto_11
    move/from16 v23, v8

    .line 1002
    .line 1003
    move-object/from16 v8, v22

    .line 1004
    .line 1005
    move-object/from16 v22, v1

    .line 1006
    .line 1007
    goto :goto_12

    .line 1008
    :cond_15
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getHeroArtworkBGColor()Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v22

    .line 1012
    goto :goto_11

    .line 1013
    :goto_12
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 1014
    .line 1015
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 1016
    .line 1017
    .line 1018
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$p;

    .line 1019
    .line 1020
    move-object/from16 v24, v11

    .line 1021
    .line 1022
    move/from16 v11, p3

    .line 1023
    .line 1024
    move-object/from16 p3, v24

    .line 1025
    .line 1026
    move-object/from16 v24, v10

    .line 1027
    .line 1028
    move-object/from16 v10, v22

    .line 1029
    .line 1030
    move-object/from16 v22, v15

    .line 1031
    .line 1032
    move-object/from16 v15, v20

    .line 1033
    .line 1034
    move-object/from16 v20, v9

    .line 1035
    .line 1036
    move-object v9, v2

    .line 1037
    move-object/from16 v2, p0

    .line 1038
    .line 1039
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$p;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v1

    .line 1046
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v5

    .line 1050
    move-object/from16 v25, v3

    .line 1051
    .line 1052
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v3

    .line 1056
    invoke-static {v7, v1, v6, v5, v12}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v1

    .line 1060
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1074
    .line 1075
    .line 1076
    const/4 v1, 0x1

    .line 1077
    iput-boolean v1, v0, Lcom/apple/android/music/C0;->W:Z

    .line 1078
    .line 1079
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1080
    .line 1081
    .line 1082
    iput-boolean v1, v0, Lcom/apple/android/music/C0;->X:Z

    .line 1083
    .line 1084
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1085
    .line 1086
    .line 1087
    iput v11, v0, Lcom/apple/android/music/C0;->U:I

    .line 1088
    .line 1089
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1090
    .line 1091
    .line 1092
    iput-object v8, v0, Lcom/apple/android/music/C0;->y:Ljava/lang/String;

    .line 1093
    .line 1094
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1095
    .line 1096
    .line 1097
    iput-object v10, v0, Lcom/apple/android/music/C0;->H:Ljava/lang/String;

    .line 1098
    .line 1099
    invoke-static {}, Lja/u0;->c()Z

    .line 1100
    .line 1101
    .line 1102
    move-result v1

    .line 1103
    if-eqz v1, :cond_16

    .line 1104
    .line 1105
    if-eqz v21, :cond_16

    .line 1106
    .line 1107
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v1

    .line 1111
    goto :goto_13

    .line 1112
    :cond_16
    move-object/from16 v1, v17

    .line 1113
    .line 1114
    :goto_13
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1115
    .line 1116
    .line 1117
    iput-object v1, v0, Lcom/apple/android/music/C0;->L:Ljava/lang/String;

    .line 1118
    .line 1119
    invoke-direct {v2, v4, v13}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getCaption(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;)Ljava/lang/String;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v1

    .line 1123
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1124
    .line 1125
    .line 1126
    iput-object v1, v0, Lcom/apple/android/music/C0;->M:Ljava/lang/String;

    .line 1127
    .line 1128
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v1

    .line 1132
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1133
    .line 1134
    .line 1135
    iput-object v1, v0, Lcom/apple/android/music/C0;->Q:Ljava/lang/String;

    .line 1136
    .line 1137
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v1

    .line 1141
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1142
    .line 1143
    .line 1144
    iput-object v1, v0, Lcom/apple/android/music/C0;->T:Ljava/lang/String;

    .line 1145
    .line 1146
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1147
    .line 1148
    .line 1149
    iput-object v9, v0, Lcom/apple/android/music/C0;->V:Ljava/util/List;

    .line 1150
    .line 1151
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v6

    .line 1155
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v1

    .line 1159
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v3

    .line 1163
    invoke-static {v1, v14, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v7

    .line 1167
    if-eqz v21, :cond_17

    .line 1168
    .line 1169
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v1

    .line 1173
    goto :goto_14

    .line 1174
    :cond_17
    move-object/from16 v1, v17

    .line 1175
    .line 1176
    :goto_14
    if-eqz v1, :cond_18

    .line 1177
    .line 1178
    const/4 v8, 0x1

    .line 1179
    :goto_15
    move-object/from16 v5, p4

    .line 1180
    .line 1181
    move-object v9, v0

    .line 1182
    move-object v0, v2

    .line 1183
    move-object v2, v4

    .line 1184
    move-object v1, v13

    .line 1185
    move-object/from16 v3, v25

    .line 1186
    .line 1187
    move-object/from16 v4, p1

    .line 1188
    .line 1189
    goto :goto_16

    .line 1190
    :cond_18
    const/4 v8, 0x0

    .line 1191
    goto :goto_15

    .line 1192
    :goto_16
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v3

    .line 1196
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 1197
    .line 1198
    .line 1199
    iput-object v3, v9, Lcom/apple/android/music/C0;->k:Lcom/airbnb/epoxy/b0;

    .line 1200
    .line 1201
    new-instance v3, Lcom/apple/android/music/radio2/RadioEpoxyController$q;

    .line 1202
    .line 1203
    invoke-direct {v3, v2, v4, v1, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$q;-><init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 1204
    .line 1205
    .line 1206
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 1207
    .line 1208
    .line 1209
    iput-object v3, v9, Lcom/apple/android/music/C0;->x:Lcom/apple/android/music/radio2/RadioEpoxyController$q;

    .line 1210
    .line 1211
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$r;

    .line 1212
    .line 1213
    move-object/from16 v5, p0

    .line 1214
    .line 1215
    move-object v3, v1

    .line 1216
    move-object v1, v4

    .line 1217
    move-object/from16 v4, v21

    .line 1218
    .line 1219
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$r;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 1220
    .line 1221
    .line 1222
    move-object v1, v0

    .line 1223
    move-object v0, v5

    .line 1224
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 1225
    .line 1226
    .line 1227
    iput-object v1, v9, Lcom/apple/android/music/C0;->l:Lcom/airbnb/epoxy/i0;

    .line 1228
    .line 1229
    move-object/from16 v4, p1

    .line 1230
    .line 1231
    move-object v13, v9

    .line 1232
    move-object/from16 v11, v17

    .line 1233
    .line 1234
    move-object/from16 v10, v24

    .line 1235
    .line 1236
    :goto_17
    move-object/from16 v1, v22

    .line 1237
    .line 1238
    goto/16 :goto_18

    .line 1239
    .line 1240
    :cond_19
    move-object/from16 v20, v11

    .line 1241
    .line 1242
    move/from16 v11, p3

    .line 1243
    .line 1244
    move-object/from16 p3, v20

    .line 1245
    .line 1246
    move/from16 v23, v8

    .line 1247
    .line 1248
    move-object/from16 v20, v9

    .line 1249
    .line 1250
    move-object/from16 v24, v10

    .line 1251
    .line 1252
    move-object/from16 v22, v15

    .line 1253
    .line 1254
    move-object v15, v1

    .line 1255
    move-object v9, v2

    .line 1256
    move-object v2, v4

    .line 1257
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1258
    .line 1259
    .line 1260
    new-instance v1, Ljava/util/Date;

    .line 1261
    .line 1262
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 1263
    .line 1264
    .line 1265
    invoke-virtual {v10, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 1266
    .line 1267
    .line 1268
    new-instance v13, Lcom/apple/android/music/radio2/RadioEpoxyController$s;

    .line 1269
    .line 1270
    invoke-direct {v13, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$s;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 1271
    .line 1272
    .line 1273
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v1

    .line 1277
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v4

    .line 1281
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v5

    .line 1285
    invoke-static {v7, v1, v6, v4, v12}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v1

    .line 1289
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1290
    .line 1291
    .line 1292
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1293
    .line 1294
    .line 1295
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v1

    .line 1299
    invoke-virtual {v13, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 1300
    .line 1301
    .line 1302
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1303
    .line 1304
    .line 1305
    const/4 v1, 0x1

    .line 1306
    iput-boolean v1, v13, Lcom/apple/android/music/C0;->W:Z

    .line 1307
    .line 1308
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1309
    .line 1310
    .line 1311
    iput-boolean v1, v13, Lcom/apple/android/music/C0;->X:Z

    .line 1312
    .line 1313
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1314
    .line 1315
    .line 1316
    iput v11, v13, Lcom/apple/android/music/C0;->U:I

    .line 1317
    .line 1318
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v1

    .line 1322
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1323
    .line 1324
    .line 1325
    iput-object v1, v13, Lcom/apple/android/music/C0;->y:Ljava/lang/String;

    .line 1326
    .line 1327
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v1

    .line 1331
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1332
    .line 1333
    .line 1334
    iput-object v1, v13, Lcom/apple/android/music/C0;->H:Ljava/lang/String;

    .line 1335
    .line 1336
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1337
    .line 1338
    .line 1339
    move-object/from16 v11, v17

    .line 1340
    .line 1341
    iput-object v11, v13, Lcom/apple/android/music/C0;->L:Ljava/lang/String;

    .line 1342
    .line 1343
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1344
    .line 1345
    .line 1346
    iput-object v11, v13, Lcom/apple/android/music/C0;->M:Ljava/lang/String;

    .line 1347
    .line 1348
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v1

    .line 1352
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1353
    .line 1354
    .line 1355
    iput-object v1, v13, Lcom/apple/android/music/C0;->Q:Ljava/lang/String;

    .line 1356
    .line 1357
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getTagline()Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v1

    .line 1361
    if-nez v1, :cond_1a

    .line 1362
    .line 1363
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getSubtitle()Ljava/lang/String;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v1

    .line 1367
    :cond_1a
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1368
    .line 1369
    .line 1370
    iput-object v1, v13, Lcom/apple/android/music/C0;->T:Ljava/lang/String;

    .line 1371
    .line 1372
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1373
    .line 1374
    .line 1375
    iput-object v9, v13, Lcom/apple/android/music/C0;->V:Ljava/util/List;

    .line 1376
    .line 1377
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v6

    .line 1381
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v1

    .line 1385
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getTagline()Ljava/lang/String;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v4

    .line 1389
    if-nez v4, :cond_1b

    .line 1390
    .line 1391
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/RadioStation;->getSubtitle()Ljava/lang/String;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v4

    .line 1395
    :cond_1b
    invoke-static {v1, v14, v4}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v7

    .line 1399
    const/4 v8, 0x0

    .line 1400
    const/4 v1, 0x0

    .line 1401
    move-object/from16 v4, p1

    .line 1402
    .line 1403
    move-object/from16 v5, p4

    .line 1404
    .line 1405
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v1

    .line 1409
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1410
    .line 1411
    .line 1412
    iput-object v1, v13, Lcom/apple/android/music/C0;->k:Lcom/airbnb/epoxy/b0;

    .line 1413
    .line 1414
    new-instance v1, Lcom/apple/android/music/radio2/RadioEpoxyController$t;

    .line 1415
    .line 1416
    invoke-direct {v1, v0, v2, v4}, Lcom/apple/android/music/radio2/RadioEpoxyController$t;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;)V

    .line 1417
    .line 1418
    .line 1419
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 1420
    .line 1421
    .line 1422
    iput-object v1, v13, Lcom/apple/android/music/C0;->l:Lcom/airbnb/epoxy/i0;

    .line 1423
    .line 1424
    goto/16 :goto_17

    .line 1425
    .line 1426
    :goto_18
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1427
    .line 1428
    .line 1429
    const/16 v19, 0x1

    .line 1430
    .line 1431
    add-int/lit8 v8, v23, 0x1

    .line 1432
    .line 1433
    move-object v15, v1

    .line 1434
    move-object v6, v4

    .line 1435
    move-object/from16 v17, v11

    .line 1436
    .line 1437
    move/from16 v1, v16

    .line 1438
    .line 1439
    move/from16 v7, v18

    .line 1440
    .line 1441
    move-object/from16 v9, v20

    .line 1442
    .line 1443
    const/4 v13, 0x0

    .line 1444
    move-object/from16 v11, p3

    .line 1445
    .line 1446
    goto/16 :goto_f

    .line 1447
    .line 1448
    :cond_1c
    move-object v2, v9

    .line 1449
    move-object v1, v15

    .line 1450
    invoke-virtual {v2, v1}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 1451
    .line 1452
    .line 1453
    invoke-interface {v0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1454
    .line 1455
    .line 1456
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1457
    .line 1458
    :cond_1d
    return-void
.end method

.method private static final buildGalileoRadioStations$lambda$44$lambda$25(Ljava/util/List;I)Ljava/util/List;
    .locals 2

    .line 1
    invoke-static {p0}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/List;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v1, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object v0

    .line 17
    :cond_1
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method private final buildLegacyRadioHeroList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V
    .locals 21

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_11

    .line 12
    .line 13
    const-string v2, "children"

    .line 14
    .line 15
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    if-eqz v1, :cond_11

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_11

    .line 28
    .line 29
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const v3, 0x7f050015

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    const/high16 v2, 0x3f800000    # 1.0f

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 48
    .line 49
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const v3, 0x7f0b001f

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iget-object v3, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 61
    .line 62
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const v5, 0x7f0b0020

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getInteger(I)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    int-to-float v2, v2

    .line 74
    int-to-float v3, v3

    .line 75
    div-float/2addr v2, v3

    .line 76
    :goto_0
    new-instance v7, Lcom/apple/android/music/radio2/RadioEpoxyController$E;

    .line 77
    .line 78
    invoke-direct {v7, v4}, Lcom/apple/android/music/radio2/RadioEpoxyController$E;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    new-instance v5, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v8, "element:"

    .line 88
    .line 89
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v3, ":carousel"

    .line 96
    .line 97
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v7, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x1

    .line 108
    invoke-virtual {v7, v3}, Lc8/a;->D(I)Lc8/a;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7, v2}, Lc8/a;->G(F)Lc8/a;

    .line 112
    .line 113
    .line 114
    iget v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->peek:I

    .line 115
    .line 116
    invoke-virtual {v7, v2}, Lc8/a;->L(I)Lc8/a;

    .line 117
    .line 118
    .line 119
    new-instance v8, Lcom/airbnb/epoxy/Carousel$b;

    .line 120
    .line 121
    iget v9, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 122
    .line 123
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 124
    .line 125
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    const v3, 0x7f0703c4

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    iget v11, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 137
    .line 138
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 139
    .line 140
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    const v3, 0x7f0703c3

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    iget v13, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->itemSpacing:I

    .line 152
    .line 153
    invoke-direct/range {v8 .. v13}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v7, v8}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v7, v2}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 164
    .line 165
    .line 166
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 167
    .line 168
    const-string v3, "registry"

    .line 169
    .line 170
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    new-instance v3, Lc8/b;

    .line 174
    .line 175
    invoke-direct {v3, v2}, Lc8/b;-><init>(Lc8/c;)V

    .line 176
    .line 177
    .line 178
    new-instance v2, Lcom/apple/android/music/radio2/RadioEpoxyController$w;

    .line 179
    .line 180
    invoke-direct {v2, v4, v6, v0, v3}, Lcom/apple/android/music/radio2/RadioEpoxyController$w;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILc8/b;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v7, v2}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 184
    .line 185
    .line 186
    new-instance v2, Lcom/apple/android/music/radio2/RadioEpoxyController$x;

    .line 187
    .line 188
    invoke-direct {v2, v3}, Lcom/apple/android/music/radio2/RadioEpoxyController$x;-><init>(Lc8/b;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v7, v2}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 192
    .line 193
    .line 194
    new-instance v2, Lcom/apple/android/music/radio2/RadioEpoxyController$y;

    .line 195
    .line 196
    invoke-direct {v2, v4, v6, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$y;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v7, v2}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 200
    .line 201
    .line 202
    new-instance v0, Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 205
    .line 206
    .line 207
    array-length v2, v1

    .line 208
    const/4 v8, 0x0

    .line 209
    move v3, v8

    .line 210
    :goto_1
    if-ge v3, v2, :cond_3

    .line 211
    .line 212
    aget-object v5, v1, v3

    .line 213
    .line 214
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    if-eqz v9, :cond_2

    .line 219
    .line 220
    const-string v10, "contents"

    .line 221
    .line 222
    invoke-interface {v9, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v9

    .line 226
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 227
    .line 228
    if-eqz v9, :cond_2

    .line 229
    .line 230
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    if-eqz v9, :cond_2

    .line 235
    .line 236
    invoke-static {v9}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 241
    .line 242
    if-eqz v9, :cond_2

    .line 243
    .line 244
    instance-of v10, v9, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 245
    .line 246
    if-eqz v10, :cond_1

    .line 247
    .line 248
    new-instance v10, Lkotlin/Pair;

    .line 249
    .line 250
    invoke-direct {v10, v9, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_1
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :cond_3
    new-array v1, v8, [Lkotlin/Pair;

    .line 264
    .line 265
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    new-instance v10, Ljava/util/ArrayList;

    .line 270
    .line 271
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 272
    .line 273
    .line 274
    array-length v11, v9

    .line 275
    move v12, v8

    .line 276
    :goto_3
    if-ge v12, v11, :cond_10

    .line 277
    .line 278
    aget-object v0, v9, v12

    .line 279
    .line 280
    check-cast v0, Lkotlin/Pair;

    .line 281
    .line 282
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 283
    .line 284
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    const-string v3, "h:mm a"

    .line 289
    .line 290
    invoke-static {v2, v3}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    check-cast v2, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 302
    .line 303
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    move-object v3, v0

    .line 308
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 309
    .line 310
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    const-string v5, "383"

    .line 315
    .line 316
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    const-string v13, ":relationship:"

    .line 321
    .line 322
    const-string v14, ":heroLiveRadio:"

    .line 323
    .line 324
    const-string v15, "buildLegacyRadioHeroList:"

    .line 325
    .line 326
    const/16 v16, 0x0

    .line 327
    .line 328
    if-eqz v0, :cond_a

    .line 329
    .line 330
    iget-object v0, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 331
    .line 332
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    invoke-virtual {v0, v5}, Lcom/apple/android/music/radio2/RadioViewModel;->getCurrentlyPlayingShow(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    if-eqz v0, :cond_9

    .line 341
    .line 342
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 349
    .line 350
    .line 351
    move-result-object v5

    .line 352
    invoke-virtual {v1, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 356
    .line 357
    .line 358
    move-result-object v5

    .line 359
    invoke-virtual {v1, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    invoke-direct {v4, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->determineNextUpdateTime(Lcom/apple/android/music/mediaapi/models/StationEvent;)V

    .line 363
    .line 364
    .line 365
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MEDIUM_16x9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 366
    .line 367
    invoke-virtual {v0, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 368
    .line 369
    .line 370
    move-result-object v17

    .line 371
    invoke-static {}, Lja/u0;->c()Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-eqz v1, :cond_4

    .line 376
    .line 377
    if-eqz v17, :cond_4

    .line 378
    .line 379
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    goto :goto_4

    .line 384
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getHeroImageUrl()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    :goto_4
    invoke-static {}, Lja/u0;->c()Z

    .line 389
    .line 390
    .line 391
    move-result v18

    .line 392
    if-eqz v18, :cond_5

    .line 393
    .line 394
    if-eqz v17, :cond_5

    .line 395
    .line 396
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v18

    .line 400
    :goto_5
    move-object/from16 v8, v18

    .line 401
    .line 402
    move-object/from16 v18, v1

    .line 403
    .line 404
    goto :goto_6

    .line 405
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getHeroArtworkBGColor()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v18

    .line 409
    goto :goto_5

    .line 410
    :goto_6
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 411
    .line 412
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 413
    .line 414
    .line 415
    move-object/from16 v19, v0

    .line 416
    .line 417
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$z;

    .line 418
    .line 419
    move-object v6, v4

    .line 420
    move-object v4, v2

    .line 421
    move-object v2, v6

    .line 422
    move-object/from16 v6, v18

    .line 423
    .line 424
    move-object/from16 v18, v9

    .line 425
    .line 426
    move-object v9, v6

    .line 427
    move-object/from16 v6, v19

    .line 428
    .line 429
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$z;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)V

    .line 430
    .line 431
    .line 432
    move-object v1, v4

    .line 433
    move-object v4, v2

    .line 434
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    move-object/from16 v19, v3

    .line 443
    .line 444
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v3

    .line 448
    invoke-static {v15, v2, v14, v5, v13}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 460
    .line 461
    .line 462
    invoke-direct {v4, v1, v6}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getCaption(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 467
    .line 468
    .line 469
    iput-object v2, v0, Lcom/apple/android/music/e1;->y:Ljava/lang/String;

    .line 470
    .line 471
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 476
    .line 477
    .line 478
    iput-object v2, v0, Lcom/apple/android/music/e1;->H:Ljava/lang/String;

    .line 479
    .line 480
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 481
    .line 482
    const v3, 0x7f1401d0

    .line 483
    .line 484
    .line 485
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 490
    .line 491
    .line 492
    iput-object v2, v0, Lcom/apple/android/music/e1;->L:Ljava/lang/String;

    .line 493
    .line 494
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 495
    .line 496
    .line 497
    iput-object v8, v0, Lcom/apple/android/music/e1;->Q:Ljava/lang/String;

    .line 498
    .line 499
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 500
    .line 501
    .line 502
    iput-object v9, v0, Lcom/apple/android/music/e1;->M:Ljava/lang/String;

    .line 503
    .line 504
    invoke-static {}, Lja/u0;->c()Z

    .line 505
    .line 506
    .line 507
    move-result v2

    .line 508
    if-eqz v2, :cond_6

    .line 509
    .line 510
    if-eqz v17, :cond_6

    .line 511
    .line 512
    invoke-virtual/range {v17 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    goto :goto_7

    .line 517
    :cond_6
    move-object/from16 v2, v16

    .line 518
    .line 519
    :goto_7
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 520
    .line 521
    .line 522
    iput-object v2, v0, Lcom/apple/android/music/e1;->T:Ljava/lang/String;

    .line 523
    .line 524
    iget-object v2, v4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 525
    .line 526
    const v3, 0x7f140857

    .line 527
    .line 528
    .line 529
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v2

    .line 533
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 534
    .line 535
    .line 536
    iput-object v2, v0, Lcom/apple/android/music/e1;->U:Ljava/lang/String;

    .line 537
    .line 538
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getSubtitle()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v2

    .line 542
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 543
    .line 544
    .line 545
    iput-object v2, v0, Lcom/apple/android/music/e1;->V:Ljava/lang/String;

    .line 546
    .line 547
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    if-eqz v2, :cond_7

    .line 552
    .line 553
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSuppressBeatsOneLogo()Ljava/lang/Boolean;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 558
    .line 559
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    goto :goto_8

    .line 564
    :cond_7
    const/4 v2, 0x0

    .line 565
    :goto_8
    if-eqz v2, :cond_8

    .line 566
    .line 567
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v16

    .line 571
    :cond_8
    move-object/from16 v2, v16

    .line 572
    .line 573
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 574
    .line 575
    .line 576
    iput-object v2, v0, Lcom/apple/android/music/e1;->W:Ljava/lang/String;

    .line 577
    .line 578
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v2

    .line 582
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 583
    .line 584
    .line 585
    iput-object v2, v0, Lcom/apple/android/music/e1;->X:Ljava/lang/String;

    .line 586
    .line 587
    move-object v2, v0

    .line 588
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$A;

    .line 589
    .line 590
    move-object v8, v2

    .line 591
    move-object v3, v6

    .line 592
    move-object/from16 v5, v17

    .line 593
    .line 594
    move-object/from16 v2, p1

    .line 595
    .line 596
    move-object/from16 v6, p3

    .line 597
    .line 598
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/radio2/RadioEpoxyController$A;-><init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/common/S0;)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 602
    .line 603
    .line 604
    iput-object v0, v8, Lcom/apple/android/music/e1;->k:Lcom/airbnb/epoxy/b0;

    .line 605
    .line 606
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$B;

    .line 607
    .line 608
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/android/music/radio2/RadioEpoxyController$B;-><init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 612
    .line 613
    .line 614
    iput-object v0, v8, Lcom/apple/android/music/e1;->x:Lcom/apple/android/music/radio2/RadioEpoxyController$B;

    .line 615
    .line 616
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$C;

    .line 617
    .line 618
    move-object/from16 v20, v2

    .line 619
    .line 620
    move-object v2, v1

    .line 621
    move-object/from16 v1, v20

    .line 622
    .line 623
    move-object/from16 v20, v5

    .line 624
    .line 625
    move-object v5, v4

    .line 626
    move-object/from16 v4, v20

    .line 627
    .line 628
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$C;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 632
    .line 633
    .line 634
    iput-object v0, v8, Lcom/apple/android/music/e1;->l:Lcom/apple/android/music/radio2/RadioEpoxyController$C;

    .line 635
    .line 636
    move-object/from16 v16, v8

    .line 637
    .line 638
    goto :goto_9

    .line 639
    :cond_9
    move-object/from16 v18, v9

    .line 640
    .line 641
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    new-instance v0, Ljava/util/Date;

    .line 645
    .line 646
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v1, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    :goto_9
    move-object/from16 v4, p0

    .line 653
    .line 654
    move-object/from16 v6, v16

    .line 655
    .line 656
    goto/16 :goto_d

    .line 657
    .line 658
    :cond_a
    move-object/from16 v19, v3

    .line 659
    .line 660
    move-object/from16 v18, v9

    .line 661
    .line 662
    new-instance v6, Lcom/apple/android/music/e1;

    .line 663
    .line 664
    invoke-direct {v6}, Lcom/apple/android/music/e1;-><init>()V

    .line 665
    .line 666
    .line 667
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v1

    .line 675
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v3

    .line 679
    invoke-static {v15, v0, v14, v1, v13}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    invoke-virtual {v6, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 691
    .line 692
    .line 693
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 694
    .line 695
    .line 696
    move-result-object v0

    .line 697
    if-eqz v0, :cond_b

    .line 698
    .line 699
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignBadge()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    goto :goto_a

    .line 704
    :cond_b
    move-object/from16 v0, v16

    .line 705
    .line 706
    :goto_a
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 707
    .line 708
    .line 709
    iput-object v0, v6, Lcom/apple/android/music/e1;->y:Ljava/lang/String;

    .line 710
    .line 711
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    if-eqz v0, :cond_c

    .line 716
    .line 717
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDesignTag()Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v0

    .line 721
    goto :goto_b

    .line 722
    :cond_c
    move-object/from16 v0, v16

    .line 723
    .line 724
    :goto_b
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 725
    .line 726
    .line 727
    iput-object v0, v6, Lcom/apple/android/music/e1;->H:Ljava/lang/String;

    .line 728
    .line 729
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v0

    .line 733
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 734
    .line 735
    .line 736
    iput-object v0, v6, Lcom/apple/android/music/e1;->Q:Ljava/lang/String;

    .line 737
    .line 738
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 743
    .line 744
    .line 745
    iput-object v0, v6, Lcom/apple/android/music/e1;->M:Ljava/lang/String;

    .line 746
    .line 747
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 748
    .line 749
    .line 750
    move-result-object v0

    .line 751
    if-eqz v0, :cond_d

    .line 752
    .line 753
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSuppressBeatsOneLogo()Ljava/lang/Boolean;

    .line 754
    .line 755
    .line 756
    move-result-object v0

    .line 757
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 758
    .line 759
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 760
    .line 761
    .line 762
    move-result v0

    .line 763
    goto :goto_c

    .line 764
    :cond_d
    const/4 v0, 0x0

    .line 765
    :goto_c
    if-eqz v0, :cond_e

    .line 766
    .line 767
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v16

    .line 771
    :cond_e
    move-object/from16 v0, v16

    .line 772
    .line 773
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 774
    .line 775
    .line 776
    iput-object v0, v6, Lcom/apple/android/music/e1;->W:Ljava/lang/String;

    .line 777
    .line 778
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 783
    .line 784
    .line 785
    iput-object v0, v6, Lcom/apple/android/music/e1;->X:Ljava/lang/String;

    .line 786
    .line 787
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$D;

    .line 788
    .line 789
    move-object/from16 v4, p0

    .line 790
    .line 791
    move-object/from16 v5, p3

    .line 792
    .line 793
    move-object v1, v2

    .line 794
    move-object/from16 v3, v19

    .line 795
    .line 796
    move-object/from16 v2, p1

    .line 797
    .line 798
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$D;-><init>(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 802
    .line 803
    .line 804
    iput-object v0, v6, Lcom/apple/android/music/e1;->k:Lcom/airbnb/epoxy/b0;

    .line 805
    .line 806
    :goto_d
    if-eqz v6, :cond_f

    .line 807
    .line 808
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    :cond_f
    add-int/lit8 v12, v12, 0x1

    .line 812
    .line 813
    move-object/from16 v6, p1

    .line 814
    .line 815
    move-object/from16 v9, v18

    .line 816
    .line 817
    const/4 v8, 0x0

    .line 818
    goto/16 :goto_3

    .line 819
    .line 820
    :cond_10
    invoke-virtual {v7, v10}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 821
    .line 822
    .line 823
    invoke-interface {v4, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 824
    .line 825
    .line 826
    :cond_11
    return-void
.end method

.method private final buildLinksList(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V
    .locals 11

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getLinks()[Lcom/apple/android/music/mediaapi/models/Link;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    move v8, v2

    .line 13
    :goto_0
    if-ge v2, v1, :cond_0

    .line 14
    .line 15
    aget-object v4, v0, v2

    .line 16
    .line 17
    add-int/lit8 v9, v8, 0x1

    .line 18
    .line 19
    new-instance v3, Lcom/apple/android/music/V;

    .line 20
    .line 21
    invoke-direct {v3}, Lcom/apple/android/music/V;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    new-instance v6, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v7, "divider:link:"

    .line 31
    .line 32
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v3, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    iget-object v5, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const v6, 0x7f07013a

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-virtual {v3, v5}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    .line 59
    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-virtual {v3, v5}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 66
    .line 67
    .line 68
    new-instance v10, Lcom/apple/android/music/r0;

    .line 69
    .line 70
    invoke-direct {v10}, Lcom/apple/android/music/r0;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    new-instance v6, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    const-string v7, "element:"

    .line 84
    .line 85
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v3, ":link:"

    .line 92
    .line 93
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v10, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 111
    .line 112
    .line 113
    iput-object v3, v10, Lcom/apple/android/music/r0;->x:Ljava/lang/String;

    .line 114
    .line 115
    new-instance v3, Lcom/apple/android/music/radio2/RadioEpoxyController$F;

    .line 116
    .line 117
    move-object v6, p0

    .line 118
    move-object v5, p1

    .line 119
    move-object v7, p2

    .line 120
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/radio2/RadioEpoxyController$F;-><init>(Lcom/apple/android/music/mediaapi/models/Link;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 124
    .line 125
    .line 126
    iput-object v3, v10, Lcom/apple/android/music/r0;->k:Lcom/airbnb/epoxy/b0;

    .line 127
    .line 128
    new-instance p0, Lcom/apple/android/music/radio2/RadioEpoxyController$G;

    .line 129
    .line 130
    invoke-direct {p0, v4, v5, v6}, Lcom/apple/android/music/radio2/RadioEpoxyController$G;-><init>(Lcom/apple/android/music/mediaapi/models/Link;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 134
    .line 135
    .line 136
    iput-object p0, v10, Lcom/apple/android/music/r0;->l:Lcom/airbnb/epoxy/i0;

    .line 137
    .line 138
    invoke-interface {v6, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 139
    .line 140
    .line 141
    add-int/lit8 v2, v2, 0x1

    .line 142
    .line 143
    move-object p1, v5

    .line 144
    move-object p0, v6

    .line 145
    move-object p2, v7

    .line 146
    move v8, v9

    .line 147
    goto/16 :goto_0

    .line 148
    .line 149
    :cond_0
    return-void
.end method

.method private static final buildModels$lambda$11$lambda$10(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    if-eqz p3, :cond_1

    .line 3
    .line 4
    if-eq p3, p1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setPageTitleVisible(Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setPageTitleVisible(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static final buildModels$lambda$11$lambda$5(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/S8;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/S8;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_2

    .line 12
    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    iget-object p0, p1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const p3, 0x7f0a0884

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    const-string p2, "headerPageCListenNowContainer"

    .line 32
    .line 33
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    iput p1, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 53
    .line 54
    invoke-virtual {p0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 59
    .line 60
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$11$lambda$9(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/S8;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    check-cast p1, Lq8/S8;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p1, v0

    .line 12
    :goto_0
    if-eqz p1, :cond_3

    .line 13
    .line 14
    if-eqz p0, :cond_3

    .line 15
    .line 16
    const p0, 0x7f0a0884

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of p2, p0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    move-object v0, p0

    .line 30
    check-cast v0, Ljava/lang/Integer;

    .line 31
    .line 32
    :cond_1
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    const-string p2, "headerPageCListenNowContainer"

    .line 39
    .line 40
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    iput p0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 56
    .line 57
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_3
    return-void
.end method

.method private final buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v6, p5

    .line 6
    .line 7
    invoke-direct {v1, v2, v6}, Lcom/apple/android/music/radio2/RadioEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)LN8/c$b;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v3, "contents"

    .line 20
    .line 21
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v8, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v8, 0x0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object/from16 v8, p2

    .line 38
    .line 39
    :goto_0
    if-eqz v8, :cond_5

    .line 40
    .line 41
    new-instance v9, Lcom/apple/android/music/radio2/RadioEpoxyController$P;

    .line 42
    .line 43
    invoke-direct {v9, v1}, Lcom/apple/android/music/radio2/RadioEpoxyController$P;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v3, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v10, "element:"

    .line 53
    .line 54
    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, ":carousel"

    .line 61
    .line 62
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v9, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    iget v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 73
    .line 74
    int-to-float v0, v0

    .line 75
    invoke-virtual {v9, v0}, Lc8/a;->G(F)Lc8/a;

    .line 76
    .line 77
    .line 78
    iget v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->peek:I

    .line 79
    .line 80
    invoke-virtual {v9, v0}, Lc8/a;->L(I)Lc8/a;

    .line 81
    .line 82
    .line 83
    new-instance v11, Lcom/airbnb/epoxy/Carousel$b;

    .line 84
    .line 85
    iget v12, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 86
    .line 87
    iget-object v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const v3, 0x7f0705cc

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    iget v14, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->endSpacing:I

    .line 101
    .line 102
    iget-object v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const v3, 0x7f070130

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 112
    .line 113
    .line 114
    move-result v15

    .line 115
    iget v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->itemSpacing:I

    .line 116
    .line 117
    move/from16 v16, v0

    .line 118
    .line 119
    invoke-direct/range {v11 .. v16}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v9, v11}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v9, v0}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 130
    .line 131
    .line 132
    iget-object v0, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 133
    .line 134
    const-string v3, "registry"

    .line 135
    .line 136
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    new-instance v5, Lc8/b;

    .line 140
    .line 141
    invoke-direct {v5, v0}, Lc8/b;-><init>(Lc8/c;)V

    .line 142
    .line 143
    .line 144
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$J;

    .line 145
    .line 146
    move/from16 v3, p4

    .line 147
    .line 148
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$J;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;Lc8/b;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v9, v0}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 152
    .line 153
    .line 154
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$K;

    .line 155
    .line 156
    invoke-direct {v0, v5}, Lcom/apple/android/music/radio2/RadioEpoxyController$K;-><init>(Lc8/b;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v9, v0}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 160
    .line 161
    .line 162
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$L;

    .line 163
    .line 164
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/apple/android/music/radio2/RadioEpoxyController$L;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9, v0}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    new-instance v0, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 179
    .line 180
    .line 181
    array-length v3, v8

    .line 182
    const/4 v5, 0x0

    .line 183
    :goto_1
    if-ge v5, v3, :cond_4

    .line 184
    .line 185
    aget-object v11, v8, v5

    .line 186
    .line 187
    iget-object v12, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mSocialBadging:LXa/b;

    .line 188
    .line 189
    move-object/from16 v13, p3

    .line 190
    .line 191
    invoke-virtual {v12, v11, v13}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 196
    .line 197
    .line 198
    move-result-object v14

    .line 199
    if-eqz v14, :cond_2

    .line 200
    .line 201
    new-instance v14, Lcom/apple/android/music/v1;

    .line 202
    .line 203
    invoke-direct {v14}, Lcom/apple/android/music/v1;-><init>()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v15

    .line 210
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    new-instance v7, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v15, ":relationship:"

    .line 223
    .line 224
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    invoke-virtual {v14, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 242
    .line 243
    .line 244
    iput-object v4, v14, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 255
    .line 256
    .line 257
    iput-object v4, v14, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 258
    .line 259
    sget-object v4, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 260
    .line 261
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 262
    .line 263
    .line 264
    iput-object v4, v14, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 265
    .line 266
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 271
    .line 272
    .line 273
    iput-object v4, v14, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 280
    .line 281
    .line 282
    iput v4, v14, Lcom/apple/android/music/v1;->W:F

    .line 283
    .line 284
    iget-object v4, v1, Lcom/apple/android/music/radio2/RadioEpoxyController;->mBindingComp:Lq8/W2;

    .line 285
    .line 286
    move/from16 v16, v3

    .line 287
    .line 288
    const/4 v7, 0x0

    .line 289
    const/4 v15, 0x0

    .line 290
    invoke-virtual {v11, v7, v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v4, v3}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 303
    .line 304
    .line 305
    iput-object v3, v14, Lcom/apple/android/music/v1;->L:Ljava/lang/Integer;

    .line 306
    .line 307
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 312
    .line 313
    .line 314
    iput-object v3, v14, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 315
    .line 316
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 321
    .line 322
    .line 323
    iput-boolean v3, v14, Lcom/apple/android/music/v1;->Y:Z

    .line 324
    .line 325
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 330
    .line 331
    .line 332
    iput-object v3, v14, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 333
    .line 334
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 335
    .line 336
    .line 337
    iput-object v12, v14, Lcom/apple/android/music/v1;->X:Ljava/util/List;

    .line 338
    .line 339
    new-instance v3, Lcom/apple/android/music/radio2/RadioEpoxyController$M;

    .line 340
    .line 341
    invoke-direct {v3, v11, v2, v1, v6}, Lcom/apple/android/music/radio2/RadioEpoxyController$M;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 345
    .line 346
    .line 347
    iput-object v3, v14, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 348
    .line 349
    new-instance v3, Lcom/apple/android/music/radio2/RadioEpoxyController$N;

    .line 350
    .line 351
    invoke-direct {v3, v1}, Lcom/apple/android/music/radio2/RadioEpoxyController$N;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 355
    .line 356
    .line 357
    iput-object v3, v14, Lcom/apple/android/music/v1;->l:Lcom/airbnb/epoxy/g0;

    .line 358
    .line 359
    new-instance v3, Lcom/apple/android/music/radio2/RadioEpoxyController$O;

    .line 360
    .line 361
    invoke-direct {v3, v2, v11, v1}, Lcom/apple/android/music/radio2/RadioEpoxyController$O;-><init>(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 365
    .line 366
    .line 367
    iput-object v3, v14, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 368
    .line 369
    goto :goto_2

    .line 370
    :cond_2
    move/from16 v16, v3

    .line 371
    .line 372
    const/4 v7, 0x0

    .line 373
    const/4 v15, 0x0

    .line 374
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-object v14, v7

    .line 378
    :goto_2
    if-eqz v14, :cond_3

    .line 379
    .line 380
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 384
    .line 385
    move/from16 v3, v16

    .line 386
    .line 387
    goto/16 :goto_1

    .line 388
    .line 389
    :cond_4
    invoke-virtual {v9, v0}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 390
    .line 391
    .line 392
    invoke-interface {v1, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 393
    .line 394
    .line 395
    :cond_5
    return-void
.end method

.method public static synthetic buildStandardSwoosh$default(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p6, p6, 0x2

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/C0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p11}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener$lambda$62(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/C0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final cleanupVideoForStation(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V
    .locals 2

    .line 1
    instance-of p0, p1, Lq8/ia;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lq8/ia;

    .line 7
    .line 8
    iget-object p0, p1, Lq8/ia;->l0:Landroid/view/TextureView;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    instance-of p0, p1, Lq8/Kc;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    check-cast p1, Lq8/Kc;

    .line 16
    .line 17
    iget-object p0, p1, Lq8/Kc;->h0:Landroid/view/TextureView;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move-object p0, v0

    .line 21
    :goto_0
    if-eqz p0, :cond_3

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    instance-of v1, p1, LY7/d;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    check-cast p1, LY7/d;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move-object p1, v0

    .line 35
    :goto_1
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, LY7/d;->e()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 41
    .line 42
    .line 43
    if-eqz p2, :cond_3

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->collectData()V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0, p2}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method private final createGalileoStationLongClickExtras(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;
    .locals 1

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel;->getUpcomingShows(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p1, "key_multiply_radio_upcoming_shows"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method private final createGalileoStationModelBoundListener(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/common/S0;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/z0;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/radio2/h;

    .line 2
    .line 3
    move-object v6, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v7, p3

    .line 7
    move-object v3, p4

    .line 8
    move-object v4, p5

    .line 9
    move v5, p6

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/radio2/h;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method private static final createGalileoStationModelBoundListener$lambda$66(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/z0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    move/from16 v2, p9

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p8, :cond_0

    .line 5
    .line 6
    iget-object p7, p8, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p7, v0

    .line 10
    :goto_0
    instance-of v1, p7, Lq8/X8;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    move-object v0, p7

    .line 15
    check-cast v0, Lq8/X8;

    .line 16
    .line 17
    :cond_1
    move-object p7, v0

    .line 18
    if-eqz p7, :cond_3

    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/radio2/c;

    .line 21
    .line 22
    invoke-direct {v0, p6, p0, v2}, Lcom/apple/android/music/radio2/c;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p7, Lq8/X8;->Y:Lcom/google/android/material/card/MaterialCardView;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/apple/android/music/radio2/d;

    .line 31
    .line 32
    invoke-direct {v0, v2, p6, p0, p5}, Lcom/apple/android/music/radio2/d;-><init>(ILcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string v3, "PowerSwooshItem"

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    iget-object v1, p7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 46
    .line 47
    const/16 v6, 0x60

    .line 48
    .line 49
    move-object v0, p0

    .line 50
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    iput-object p2, p0, LN8/c$b;->j:Ljava/lang/String;

    .line 55
    .line 56
    iput-object p3, p0, LN8/c$b;->k:Ljava/lang/String;

    .line 57
    .line 58
    iput-boolean p4, p0, LN8/c$b;->l:Z

    .line 59
    .line 60
    iget-object p2, p5, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 61
    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p2, p0, p1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-static/range {p9 .. p9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    iget-object p1, p7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 80
    .line 81
    const p2, 0x7f0a0786

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    return-void
.end method

.method private static final createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$63(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a0788

    .line 2
    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->card:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p3, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lkotlin/Pair;

    .line 10
    .line 11
    const-string v1, "actionSubType"

    .line 12
    .line 13
    const-string v2, "navigate"

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f0a0782

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-interface {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static final createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$64(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationLongClickExtras(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p2, p1, p4, p3, p0}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private final createMultiplyStationModelBoundListener(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/epoxy/b0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/StationEvent;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/common/S0;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Lcom/airbnb/epoxy/b0<",
            "Lcom/apple/android/music/C0;",
            "Lcom/airbnb/epoxy/l$a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/radio2/k;

    .line 2
    .line 3
    move-object v6, p0

    .line 4
    move-object v9, p1

    .line 5
    move-object v1, p2

    .line 6
    move-object v8, p3

    .line 7
    move-object v2, p4

    .line 8
    move-object v7, p5

    .line 9
    move-object/from16 v3, p6

    .line 10
    .line 11
    move-object/from16 v4, p7

    .line 12
    .line 13
    move/from16 v5, p8

    .line 14
    .line 15
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/radio2/k;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/StationEvent;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method private static final createMultiplyStationModelBoundListener$lambda$62(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/C0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 8

    .line 1
    move-object/from16 v0, p10

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, v0, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, v1

    .line 10
    :goto_0
    instance-of v2, v0, Lq8/ia;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Lq8/ia;

    .line 16
    .line 17
    :cond_1
    move-object v7, v1

    .line 18
    if-eqz v7, :cond_3

    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/radio2/b;

    .line 21
    .line 22
    move-object v4, p0

    .line 23
    move-object v5, p5

    .line 24
    move-object v1, p6

    .line 25
    move-object v2, p7

    .line 26
    move/from16 v3, p11

    .line 27
    .line 28
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/radio2/b;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 29
    .line 30
    .line 31
    move v2, v3

    .line 32
    iget-object v3, v7, Lq8/ia;->Y:Landroid/widget/ImageView;

    .line 33
    .line 34
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/apple/android/music/radio2/e;

    .line 38
    .line 39
    move-object/from16 v3, p8

    .line 40
    .line 41
    invoke-direct {v0, v3, p6, p0, v2}, Lcom/apple/android/music/radio2/e;-><init>(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 42
    .line 43
    .line 44
    iget-object v3, v7, Lq8/ia;->j0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 45
    .line 46
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/radio2/f;

    .line 50
    .line 51
    invoke-direct {v0, v2, p6, p0, p5}, Lcom/apple/android/music/radio2/f;-><init>(ILcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/radio2/g;

    .line 58
    .line 59
    invoke-direct {v0, p6, p0, v2}, Lcom/apple/android/music/radio2/g;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 60
    .line 61
    .line 62
    iget-object p6, v7, Lq8/ia;->g0:Landroid/widget/ImageView;

    .line 63
    .line 64
    invoke-virtual {p6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    const-string v3, "PowerSwooshItem"

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    iget-object v1, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 75
    .line 76
    const/16 v6, 0x60

    .line 77
    .line 78
    move-object v0, p0

    .line 79
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    iput-object p2, p0, LN8/c$b;->j:Ljava/lang/String;

    .line 84
    .line 85
    iput-object p3, p0, LN8/c$b;->k:Ljava/lang/String;

    .line 86
    .line 87
    iput-boolean p4, p0, LN8/c$b;->l:Z

    .line 88
    .line 89
    iget-object p2, p5, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 90
    .line 91
    if-eqz p2, :cond_2

    .line 92
    .line 93
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p2, p0, p1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    invoke-static/range {p11 .. p11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    iget-object p1, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 109
    .line 110
    const p2, 0x7f0a0786

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    return-void
.end method

.method private static final createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$56(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;Landroid/view/View;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p3, v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "KEY_CONTENT_ITEM"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 15
    .line 16
    .line 17
    iget-object p4, p4, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 18
    .line 19
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p4, p3}, Lcom/apple/android/music/radio2/RadioViewModel;->getUpcomingShows(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    const-string p4, "key_multiply_radio_upcoming_shows"

    .line 28
    .line 29
    invoke-virtual {v0, p4, p3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p0, p1, p5, p2, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$58(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a0788

    .line 2
    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->card:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p4, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lkotlin/Pair;

    .line 10
    .line 11
    const-string v1, "actionSubType"

    .line 12
    .line 13
    const-string v2, "navigate"

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f0a0782

    .line 19
    .line 20
    .line 21
    invoke-virtual {p4, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getCurator()Lcom/apple/android/music/mediaapi/models/Curator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    instance-of v1, p1, Lcom/apple/android/music/common/t0;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    move-object v1, p1

    .line 38
    check-cast v1, Lcom/apple/android/music/common/t0;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v1, v0

    .line 42
    :goto_0
    if-eqz v1, :cond_1

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    iput-boolean v2, v1, Lcom/apple/android/music/common/t0;->X:Z

    .line 46
    .line 47
    :cond_1
    invoke-interface {p1, p0, p4, p3, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    invoke-interface {p1, p2, p4, p3, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private static final createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$59(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationLongClickExtras(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p2, p1, p4, p3, p0}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private static final createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$60(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0788

    .line 2
    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p3, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-interface {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$64(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final determineNextUpdateTime(Lcom/apple/android/music/mediaapi/models/StationEvent;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "h:mm a"

    .line 8
    .line 9
    invoke-static {v1, v2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    new-instance v2, Ljava/util/Date;

    .line 43
    .line 44
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_1

    .line 58
    .line 59
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Lcom/apple/android/music/radio2/RadioViewModel;->setNextLiveRadioUpdateTime(Ljava/util/Date;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void

    .line 89
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getTitle()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mViewModel:Lcom/apple/android/music/radio2/RadioViewModel;

    .line 114
    .line 115
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/RadioViewModel;->setNextLiveRadioUpdateTime(Ljava/util/Date;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public static synthetic e(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildModels$lambda$11$lambda$5(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildModels$lambda$11$lambda$10(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createGalileoStationModelBoundListener$lambda$66$lambda$65$lambda$63(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getCaption(Lcom/apple/android/music/mediaapi/models/RadioStation;Lcom/apple/android/music/mediaapi/models/StationEvent;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, " \u00b7 "

    .line 6
    .line 7
    invoke-static {p0, p1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getStartTime()Ljava/util/Date;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getEndTime()Ljava/util/Date;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/16 v1, 0x4000

    .line 42
    .line 43
    filled-new-array {v1}, [I

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {p1, p2, v0, v1}, Lcom/apple/android/music/utils/L0;->d(Ljava/util/Date;Ljava/util/Date;Z[I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p0, p1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_0
    const-string p0, ""

    .line 57
    .line 58
    return-object p0
.end method

.method private final getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$56(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$58(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$59(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildModels$lambda$11$lambda$9(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/radio2/RadioEpoxyController;->createMultiplyStationModelBoundListener$lambda$62$lambda$61$lambda$60(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final logEditorialElementImpression(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILN8/c$b;)V
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v3, "shelf"

    .line 5
    .line 6
    const/16 v6, 0x70

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    move v2, p2

    .line 10
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {p2, p1, v1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz p3, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method private final modelNeedsVideoPreparation(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;",
            "Lcom/airbnb/epoxy/w<",
            "*>;",
            "Landroidx/databinding/ViewDataBinding;",
            ")Z"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/C0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    instance-of v0, p2, Lcom/apple/android/music/C0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    instance-of v0, p3, Lq8/ia;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/C0;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/apple/android/music/C0;->L:Ljava/lang/String;

    .line 17
    .line 18
    check-cast p2, Lcom/apple/android/music/C0;

    .line 19
    .line 20
    iget-object p2, p2, Lcom/apple/android/music/C0;->L:Ljava/lang/String;

    .line 21
    .line 22
    move-object v0, p3

    .line 23
    check-cast v0, Lq8/ia;

    .line 24
    .line 25
    iget-object v0, v0, Lq8/ia;->l0:Landroid/view/TextureView;

    .line 26
    .line 27
    move-object v2, v0

    .line 28
    move-object v0, p2

    .line 29
    move-object p2, v1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/e1;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    instance-of v0, p2, Lcom/apple/android/music/e1;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    instance-of v0, p3, Lq8/Kc;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    check-cast p1, Lcom/apple/android/music/e1;

    .line 44
    .line 45
    iget-object v0, p1, Lcom/apple/android/music/e1;->T:Ljava/lang/String;

    .line 46
    .line 47
    check-cast p2, Lcom/apple/android/music/e1;

    .line 48
    .line 49
    iget-object p2, p2, Lcom/apple/android/music/e1;->T:Ljava/lang/String;

    .line 50
    .line 51
    move-object v2, p3

    .line 52
    check-cast v2, Lq8/Kc;

    .line 53
    .line 54
    iget-object v2, v2, Lq8/Kc;->h0:Landroid/view/TextureView;

    .line 55
    .line 56
    iget-object p1, p1, Lcom/apple/android/music/e1;->H:Ljava/lang/String;

    .line 57
    .line 58
    move-object v5, p2

    .line 59
    move-object p2, p1

    .line 60
    move-object p1, v0

    .line 61
    move-object v0, v5

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move-object p1, v1

    .line 64
    move-object p2, p1

    .line 65
    move-object v0, p2

    .line 66
    move-object v2, v0

    .line 67
    :goto_0
    const/4 v3, 0x0

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    :cond_2
    if-eqz p1, :cond_9

    .line 73
    .line 74
    if-eqz v0, :cond_9

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_9

    .line 81
    .line 82
    :cond_3
    if-eqz v2, :cond_4

    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :cond_4
    instance-of v0, v1, LY7/d;

    .line 89
    .line 90
    const/4 v4, 0x1

    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    check-cast v1, LY7/d;

    .line 94
    .line 95
    iget-object v0, v1, LY7/d;->a:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_5

    .line 102
    .line 103
    new-instance p3, Lcom/apple/android/music/radio2/RadioEpoxyController$R;

    .line 104
    .line 105
    invoke-direct {p3, p2, p1, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$R;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, p3}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 109
    .line 110
    .line 111
    return v3

    .line 112
    :cond_5
    invoke-virtual {v2}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    invoke-virtual {v1, v0}, LY7/d;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z

    .line 119
    .line 120
    .line 121
    :cond_6
    iget-object v0, v1, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 122
    .line 123
    invoke-direct {p0, p3, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->cleanupVideoForStation(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 124
    .line 125
    .line 126
    new-instance p3, Lcom/apple/android/music/radio2/RadioEpoxyController$T;

    .line 127
    .line 128
    invoke-direct {p3, v2, p2, p1, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$T;-><init>(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v2, p3}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 132
    .line 133
    .line 134
    return v4

    .line 135
    :cond_7
    if-eqz v2, :cond_8

    .line 136
    .line 137
    new-instance p3, Lcom/apple/android/music/radio2/RadioEpoxyController$S;

    .line 138
    .line 139
    invoke-direct {p3, v1, p2, p1, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$S;-><init>(Landroid/view/TextureView$SurfaceTextureListener;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, p3}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 143
    .line 144
    .line 145
    :cond_8
    return v4

    .line 146
    :cond_9
    return v3
.end method

.method private final multiplyRadioShowcaseParamBasicTypes(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/X;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/airbnb/epoxy/l$a;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/airbnb/epoxy/l$a;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Lcom/airbnb/epoxy/w<",
            "*>;-",
            "Lcom/airbnb/epoxy/l$a;",
            "-",
            "Lcom/airbnb/epoxy/w<",
            "*>;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/radio2/RadioEpoxyController$U;

    .line 2
    .line 3
    invoke-direct {p0, p3, p4, p5}, Lcom/apple/android/music/radio2/RadioEpoxyController$U;-><init>(Loi/l;Loi/l;Loi/q;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, p0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final prepareVideoForStation(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLjava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;
    .locals 8

    .line 1
    instance-of v0, p1, Lq8/ia;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lq8/ia;

    .line 7
    .line 8
    iget-object v0, p1, Lq8/ia;->q0:Ljava/lang/String;

    .line 9
    .line 10
    const v2, 0x7f0704e5

    .line 11
    .line 12
    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object p1, p1, Lq8/ia;->l0:Landroid/view/TextureView;

    .line 18
    .line 19
    :goto_0
    move-object v3, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    instance-of v0, p1, Lq8/Kc;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p1, Lq8/Kc;

    .line 26
    .line 27
    iget-object v0, p1, Lq8/Kc;->n0:Ljava/lang/String;

    .line 28
    .line 29
    const v2, 0x7f0700e7

    .line 30
    .line 31
    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object p1, p1, Lq8/Kc;->h0:Landroid/view/TextureView;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object p1, v1

    .line 40
    move-object v2, p1

    .line 41
    move-object v3, v2

    .line 42
    :goto_1
    if-eqz v3, :cond_7

    .line 43
    .line 44
    if-eqz p1, :cond_7

    .line 45
    .line 46
    if-eqz v2, :cond_7

    .line 47
    .line 48
    if-eqz p5, :cond_2

    .line 49
    .line 50
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getAspectRatio()F

    .line 51
    .line 52
    .line 53
    move-result p4

    .line 54
    new-instance p5, Landroid/util/TypedValue;

    .line 55
    .line 56
    invoke-direct {p5}, Landroid/util/TypedValue;-><init>()V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    const/4 v2, 0x1

    .line 70
    invoke-virtual {v0, v1, p5, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    invoke-virtual {p5}, Landroid/util/TypedValue;->getFloat()F

    .line 76
    .line 77
    .line 78
    move-result p5

    .line 79
    invoke-static {p1, p4, p5}, Lcom/apple/android/music/utils/i1;->r(Landroid/view/TextureView;FF)V

    .line 80
    .line 81
    .line 82
    :cond_2
    new-instance v5, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 83
    .line 84
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-direct {v5, p2, p6}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 92
    .line 93
    .line 94
    move-result-wide p4

    .line 95
    invoke-virtual {v5, p4, p5}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentPlaceholderAppearTime(J)V

    .line 96
    .line 97
    .line 98
    new-instance v2, LY7/d;

    .line 99
    .line 100
    iget-object v4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 101
    .line 102
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    const/16 v7, 0x30

    .line 107
    .line 108
    invoke-direct/range {v2 .. v7}, LY7/d;-><init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    new-instance p0, LD0/b;

    .line 112
    .line 113
    const/4 p2, 0x5

    .line 114
    invoke-direct {p0, v2, p2}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-lez p2, :cond_3

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-lez p2, :cond_3

    .line 128
    .line 129
    invoke-virtual {p0, p1}, LD0/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-eqz p2, :cond_4

    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    if-nez p2, :cond_4

    .line 144
    .line 145
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    if-ne p2, v2, :cond_5

    .line 150
    .line 151
    invoke-virtual {p0, p1}, LD0/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_4
    new-instance p2, Lcom/apple/android/music/radio2/RadioEpoxyController$V;

    .line 156
    .line 157
    invoke-direct {p2, p1, v2, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$V;-><init>(Landroid/view/TextureView;LY7/d;LD0/b;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, p2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 161
    .line 162
    .line 163
    :cond_5
    :goto_2
    invoke-virtual {p1, v2}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    if-eqz p0, :cond_6

    .line 171
    .line 172
    invoke-virtual {v2, p0}, LY7/d;->d(Landroid/graphics/SurfaceTexture;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    return-object v5

    .line 176
    :cond_7
    return-object v1
.end method

.method private static final prepareVideoForStation$lambda$46(LY7/d;Landroid/view/View;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, v0, p1}, LY7/d;->f(II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    check-cast p3, Ljava/util/Map;

    check-cast p4, Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildModels(Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/common/w0;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/common/w0;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            ">;[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;",
            "Lcom/apple/android/music/common/w0;",
            ")V"
        }
    .end annotation

    .line 2
    sget-object v0, LQ7/n;->a:LQ7/n$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p4}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    if-eqz p4, :cond_0

    .line 3
    invoke-virtual {p4}, Lcom/apple/android/music/common/w0;->getItemCount()I

    move-result v2

    if-lez v2, :cond_0

    .line 4
    invoke-virtual {p4, v1}, Lcom/apple/android/music/common/w0;->f(I)I

    move-result p4

    const/16 v2, 0x458

    if-ne p4, v2, :cond_0

    .line 5
    new-instance p4, Lcom/apple/android/music/o1;

    invoke-direct {p4}, Lcom/apple/android/music/o1;-><init>()V

    .line 6
    const-string v2, "upsell-banner"

    invoke-virtual {p4, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 7
    invoke-virtual {p4}, Lcom/airbnb/epoxy/w;->t()V

    .line 8
    iput-object v0, p4, Lcom/apple/android/music/o1;->l:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 9
    new-instance v0, Lcom/apple/android/music/radio2/RadioEpoxyController$H;

    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/RadioEpoxyController$H;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 10
    invoke-virtual {p4}, Lcom/airbnb/epoxy/w;->t()V

    .line 11
    iput-object v0, p4, Lcom/apple/android/music/o1;->k:Lcom/airbnb/epoxy/b0;

    .line 12
    invoke-interface {p0, p4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_0

    .line 13
    :cond_0
    new-instance p4, Lcom/apple/android/music/j0;

    invoke-direct {p4}, Lcom/apple/android/music/j0;-><init>()V

    .line 14
    const-string v2, "banner"

    invoke-virtual {p4, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 15
    invoke-virtual {p4}, Lcom/airbnb/epoxy/w;->t()V

    .line 16
    iput-object v0, p4, Lcom/apple/android/music/j0;->l:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 17
    new-instance v2, Lcom/apple/android/music/radio2/RadioEpoxyController$I;

    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController$I;-><init>(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/model/BaseCollectionItemView;)V

    .line 18
    invoke-virtual {p4}, Lcom/airbnb/epoxy/w;->t()V

    .line 19
    iput-object v2, p4, Lcom/apple/android/music/j0;->k:Lcom/airbnb/epoxy/b0;

    .line 20
    invoke-interface {p0, p4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 21
    :cond_1
    :goto_0
    iget-object p4, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    const v0, 0x7f050015

    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p4

    .line 22
    new-instance v0, Lcom/apple/android/music/x0;

    invoke-direct {v0}, Lcom/apple/android/music/x0;-><init>()V

    .line 23
    const-string v2, "header"

    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    const/4 v2, 0x0

    if-nez p4, :cond_2

    .line 24
    iget-object v3, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    const v4, 0x7f14084d

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_2
    move-object v3, v2

    .line 25
    :goto_1
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 26
    iput-object v3, v0, Lcom/apple/android/music/x0;->y:Ljava/lang/String;

    .line 27
    new-instance v3, Lcom/apple/android/music/radio2/i;

    invoke-direct {v3, p4}, Lcom/apple/android/music/radio2/i;-><init>(Z)V

    .line 28
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 29
    iput-object v3, v0, Lcom/apple/android/music/x0;->k:Lcom/airbnb/epoxy/b0;

    .line 30
    new-instance v3, Lcom/apple/android/music/radio2/j;

    invoke-direct {v3, p4}, Lcom/apple/android/music/radio2/j;-><init>(Z)V

    .line 31
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 32
    iput-object v3, v0, Lcom/apple/android/music/x0;->l:Lcom/airbnb/epoxy/g0;

    .line 33
    new-instance v3, LG8/w;

    const/4 v4, 0x7

    invoke-direct {v3, p0, v4}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 34
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    iput-object v3, v0, Lcom/apple/android/music/x0;->x:LG8/w;

    .line 36
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    if-nez p4, :cond_3

    .line 37
    const-string p4, "header-divider"

    invoke-direct {p0, p4}, Lcom/apple/android/music/radio2/RadioEpoxyController;->addDivider(Ljava/lang/String;)V

    :cond_3
    if-eqz p1, :cond_14

    .line 38
    check-cast p1, Ljava/lang/Iterable;

    .line 39
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    move v7, v1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_14

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    add-int/lit8 v1, v7, 0x1

    if-ltz v7, :cond_13

    move-object v4, p4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 40
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    move-result-object p4

    if-eqz p4, :cond_4

    invoke-static {p4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p4

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    goto :goto_3

    :cond_4
    move-object p4, v2

    .line 41
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mCtx:Landroid/content/Context;

    invoke-direct {p0, v0, v4}, Lcom/apple/android/music/radio2/RadioEpoxyController;->getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    move-result-object v8

    if-nez p4, :cond_5

    goto :goto_5

    .line 42
    :cond_5
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v3, 0x13c

    if-ne v0, v3, :cond_6

    .line 43
    invoke-direct {p0, v4, v7, v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildLegacyRadioHeroList(Lcom/apple/android/music/mediaapi/models/EditorialElement;ILcom/apple/android/music/common/S0;)V

    .line 44
    const-string p4, "EditorialHero"

    :goto_4
    move-object v3, p0

    move-object p0, p2

    move-object v6, p3

    goto/16 :goto_b

    :cond_6
    :goto_5
    if-nez p4, :cond_7

    goto :goto_6

    .line 45
    :cond_7
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v3, 0x1e8

    if-ne v0, v3, :cond_8

    .line 46
    invoke-direct {p0, v4, p3, v7, v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildGalileoRadioStations(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    .line 47
    const-string p4, "PowerSwooshItem"

    goto :goto_4

    .line 48
    :cond_8
    :goto_6
    const-string v0, "ShelfItem"

    if-nez p4, :cond_a

    :cond_9
    move-object v3, p0

    move-object p0, p2

    move-object v6, p3

    goto :goto_8

    :cond_a
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/16 v5, 0x14c

    if-ne v3, v5, :cond_9

    if-eqz p2, :cond_b

    .line 49
    array-length p4, p2

    if-nez p4, :cond_c

    :cond_b
    move-object v3, p0

    move-object p0, p2

    move-object v6, p3

    goto :goto_a

    :cond_c
    move-object v3, p0

    move-object v5, p2

    move-object v6, p3

    .line 50
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    move-object p0, v5

    :goto_7
    move-object p4, v0

    goto :goto_b

    :goto_8
    if-nez p4, :cond_d

    goto :goto_9

    .line 51
    :cond_d
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p2

    const/16 p3, 0x146

    if-ne p2, p3, :cond_10

    .line 52
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    move-result-object p2

    .line 53
    const-string p3, "compact"

    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_e

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v9, 0x2

    .line 54
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildStandardSwoosh$default(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/EditorialElement;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILcom/apple/android/music/common/S0;ILjava/lang/Object;)V

    goto :goto_7

    .line 55
    :cond_e
    const-string p3, "expanded"

    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_f

    .line 56
    invoke-direct {v3, v4, v6, v7, v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildExpandedSwoosh(Lcom/apple/android/music/mediaapi/models/EditorialElement;Ljava/util/Map;ILcom/apple/android/music/common/S0;)V

    goto :goto_7

    .line 57
    :cond_f
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    goto :goto_a

    :cond_10
    :goto_9
    if-nez p4, :cond_11

    goto :goto_a

    .line 58
    :cond_11
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result p2

    const/16 p3, 0x187

    if-ne p2, p3, :cond_12

    .line 59
    invoke-direct {v3, v4, v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;->buildLinksList(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/S0;)V

    .line 60
    const-string p4, "MenuItem"

    goto :goto_b

    :cond_12
    :goto_a
    move-object p4, v2

    .line 61
    :goto_b
    invoke-interface {v8, p4}, Lcom/apple/android/music/common/S0;->a(Ljava/lang/String;)V

    .line 62
    invoke-static {v4, v7}, Lcom/apple/android/music/metrics/c;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Ljava/util/Map;

    move-result-object p2

    invoke-interface {v8, p2}, Lcom/apple/android/music/common/R0;->p(Ljava/util/Map;)V

    move-object p2, p0

    move-object p0, v3

    move-object p3, v6

    goto/16 :goto_2

    .line 63
    :cond_13
    invoke-static {}, Lbi/o;->z()V

    throw v2

    :cond_14
    return-void
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-object p0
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
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/radio2/RadioEpoxyController$Q;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/radio2/RadioEpoxyController$Q;

    .line 35
    .line 36
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/4 p0, 0x0

    .line 51
    :goto_1
    if-eqz p0, :cond_2

    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 55
    .line 56
    :cond_2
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
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/radio2/RadioEpoxyController$Q;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onExceptionSwallowed(Ljava/lang/RuntimeException;)V
    .locals 1

    .line 1
    const-string v0, "exception"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/r;->onExceptionSwallowed(Ljava/lang/RuntimeException;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final pauseMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LY7/b;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final restartMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lc8/c;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setImpressionLogger(LN8/d;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/radio2/RadioEpoxyController;->mImpressionRecyclerViews:Ljava/util/Set;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method
