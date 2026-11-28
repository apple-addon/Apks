.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController;
.super Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowEpoxyController$b;,
        Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;,
        Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        ">;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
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
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
        ">;",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "Lcom/apple/android/music/listennow/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010%\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u0002\u00f3\u0001\u0008\u0007\u0018\u0000 \u0082\u00022d\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0006\u0083\u0002\u0084\u0002\u0085\u0002B5\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014\u00a2\u0006\u0004\u0008$\u0010#J}\u0010+\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0010&\u001a\u0004\u0018\u00010\u00042(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00052\u0008\u0010)\u001a\u0004\u0018\u00010\t2\u0008\u0010*\u001a\u0004\u0018\u00010\nH\u0014\u00a2\u0006\u0004\u0008+\u0010,J\r\u0010-\u001a\u00020\u0010\u00a2\u0006\u0004\u0008-\u0010\u0019J7\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\n\u0008\u0002\u00101\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u00085\u00106Jw\u0010;\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008;\u0010<Jc\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\u0008\u0010>\u001a\u0004\u0018\u00010=H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u0093\u0001\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020228\u0010E\u001a4\u0012\u0004\u0012\u00020B\u0012$\u0012\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060C\u0018\u00010\u0002\u0012\u0004\u0012\u00020D0AH\u0002\u00a2\u0006\u0004\u0008?\u0010FJ\'\u0010J\u001a\u0012\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010I\u0018\u00010H2\u0006\u0010G\u001a\u00020BH\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\u001f\u0010M\u001a\u0002072\u0006\u0010L\u001a\u00020B2\u0006\u0010G\u001a\u00020BH\u0002\u00a2\u0006\u0004\u0008M\u0010NJo\u0010O\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032(\u0010\'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u0010:\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008O\u0010PJ\'\u0010Q\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\'\u0010S\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008S\u0010RJ\'\u0010T\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008T\u0010RJ1\u0010U\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0008\u0010>\u001a\u0004\u0018\u00010=H\u0002\u00a2\u0006\u0004\u0008U\u0010VJ\u0019\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010L\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008X\u0010YJ1\u0010\\\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u0010Z\u001a\u0002022\u0006\u00108\u001a\u0002072\u0008\u0010[\u001a\u0004\u0018\u000104H\u0002\u00a2\u0006\u0004\u0008\\\u0010]J\u000f\u0010^\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008^\u0010\u0019J!\u0010a\u001a\u00020/2\u0006\u0010_\u001a\u00020\u000b2\u0008\u0010`\u001a\u0004\u0018\u00010BH\u0002\u00a2\u0006\u0004\u0008a\u0010bJ\u000f\u0010c\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008c\u0010\u0019J;\u0010e\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u00060d2\u0006\u0010G\u001a\u00020B2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0005H\u0002\u00a2\u0006\u0004\u0008e\u0010fJ\u001d\u0010i\u001a\u00020\u00102\u000c\u0010h\u001a\u0008\u0012\u0004\u0012\u00020\u00060gH\u0002\u00a2\u0006\u0004\u0008i\u0010jJ\u000f\u0010k\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008k\u0010\u0019JB\u0010s\u001a\u00020\u0010\"\u000e\u0008\u0000\u0010m\u0018\u0001*\u0006\u0012\u0002\u0008\u00030l\"\u0008\u0008\u0001\u0010o*\u00020n2\u0006\u0010p\u001a\u00028\u00002\u0006\u0010q\u001a\u00028\u00002\u0006\u0010r\u001a\u00028\u0001H\u0082\u0008\u00a2\u0006\u0004\u0008s\u0010tJ\u001f\u0010x\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010w\u001a\u00020uH\u0002\u00a2\u0006\u0004\u0008x\u0010yJ\'\u0010~\u001a\u00020\u00102\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020\u00062\u0006\u0010}\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020uH\u0002\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001JI\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u0006H\u0002\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001J(\u0010\u008d\u0001\u001a\u00020\u00102\u0008\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001J=\u0010\u0091\u0001\u001a\u0002022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001J,\u0010\u0093\u0001\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0008\u0010[\u001a\u0004\u0018\u000104H\u0002\u00a2\u0006\u0006\u0008\u0093\u0001\u0010\u0094\u0001J\u0016\u0010\u0095\u0001\u001a\u000202*\u00020\u0003H\u0002\u00a2\u0006\u0006\u0008\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002\u00a2\u0006\u0006\u0008\u0098\u0001\u0010\u0099\u0001J\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002\u00a2\u0006\u0006\u0008\u009a\u0001\u0010\u0099\u0001J\u0019\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u0099\u0001J\u0018\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002\u00a2\u0006\u0006\u0008\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002\u00a2\u0006\u0006\u0008\u009e\u0001\u0010\u0099\u0001J\u0018\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002\u00a2\u0006\u0006\u0008\u009f\u0001\u0010\u009d\u0001J\u008e\u0001\u0010\u00a9\u0001\u001a\u00020\u0010*\u00030\u00a0\u00012\u0015\u0010\u00a3\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00a2\u0001\u0012\u0004\u0012\u00020\u00100\u00a1\u00012\u0017\u0008\u0004\u0010\u00a5\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00a4\u0001\u0012\u0004\u0012\u00020\u00100\u00a1\u00012\u0017\u0008\u0004\u0010\u00a6\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00a4\u0001\u0012\u0004\u0012\u00020\u00100\u00a1\u00012+\u0008\u0004\u0010\u00a8\u0001\u001a$\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030l\u0012\u0005\u0012\u00030\u00a4\u0001\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030l\u0012\u0004\u0012\u00020\u00100\u00a7\u0001H\u0082\u0008\u00a2\u0006\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001R\u0015\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u000c\u0010\u00ab\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u000e\u0010\u00ac\u0001R\u001b\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0011\u0010\u00ad\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0013\u0010\u00ae\u0001R\u0017\u0010\u00af\u0001\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R\u0017\u0010\u00b1\u0001\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b1\u0001\u0010\u00b0\u0001R\u0017\u0010\u00b2\u0001\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00b0\u0001R\u0017\u0010\u00b3\u0001\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b3\u0001\u0010\u00b0\u0001R\u0017\u0010\u00b4\u0001\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0001\u0010\u00b0\u0001R8\u0010\u00b7\u0001\u001a\u0005\u0018\u00010\u00b5\u00012\n\u0010\u00b6\u0001\u001a\u0005\u0018\u00010\u00b5\u00018\u0006@FX\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001\u001a\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001\"\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001R\u001b\u0010\u00bd\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00bd\u0001\u0010\u00be\u0001R\u0018\u0010\u00c0\u0001\u001a\u00030\u00bf\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001R&\u0010\u00c3\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u0002070\u00c2\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c3\u0001\u0010\u00c4\u0001R\u001d\u0010\u00c5\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00060g8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001R\u0019\u0010\u00c7\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c7\u0001\u0010\u00c8\u0001R3\u0010\u00cd\u0001\u001a\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060g\u0012\u0004\u0012\u00020\u00100\u00a1\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001RG\u0010\u00d4\u0001\u001a)\u0012\u0005\u0012\u00030\u00ce\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u00cf\u0001\u0012\u0005\u0012\u00030\u00d0\u00010C\u0012\u0004\u0012\u00020\u00100A8BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00d1\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001RO\u0010\u00d7\u0001\u001a:\u00125\u00123\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u00cf\u0001\u0012\u0005\u0012\u00030\u00d0\u0001 \u00d6\u0001*\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u00cf\u0001\u0012\u0005\u0012\u00030\u00d0\u0001\u0018\u00010C0C0\u00d5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001RB\u0010\u00de\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030\u00cf\u0001\u0012\u0005\u0012\u00030\u00d0\u00010C0\u00da\u00010\u00d9\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00db\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00dc\u0001\u0010\u00dd\u0001R&\u0010\u00e2\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00df\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00e0\u0001\u0010\u00e1\u0001R!\u0010\u00e7\u0001\u001a\u00030\u00e3\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00e4\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001R&\u0010\u00ea\u0001\u001a\u0008\u0012\u0004\u0012\u00020 0g8BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00e8\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00e9\u0001\u0010\u00e1\u0001R!\u0010\u00ef\u0001\u001a\u00030\u00eb\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00ec\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00ed\u0001\u0010\u00ee\u0001R&\u0010\u00f2\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00f0\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00f1\u0001\u0010\u00e1\u0001R\u0018\u0010\u00f4\u0001\u001a\u00030\u00f3\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001R\u001c\u0010\u00f7\u0001\u001a\u0005\u0018\u00010\u00f6\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00f7\u0001\u0010\u00f8\u0001R\u0018\u0010\u00fa\u0001\u001a\u00030\u00f9\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fa\u0001\u0010\u00fb\u0001R\u0018\u0010\u00fd\u0001\u001a\u00030\u00fc\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001R\u0018\u0010\u0080\u0002\u001a\u00030\u00ff\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0002\u0010\u0081\u0002\u00a8\u0006\u0086\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController;",
        "Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
        "Lcom/apple/android/music/model/BaseCollectionItemView;",
        "Lcom/apple/android/music/listennow/b;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/listennow/ListenNowViewModel;",
        "mViewModel",
        "Lkotlin/Function0;",
        "",
        "onShowLocationPicker",
        "LXa/b;",
        "mSocialBadging",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V",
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
        "recommendations",
        "userProfile",
        "badgingMap",
        "idToInflectionPtsMap",
        "upsellBanner",
        "config",
        "buildModels",
        "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V",
        "onListenNowTabShown",
        "reco",
        "Lcom/apple/android/music/common/S0;",
        "viewCtrl",
        "headerTitle",
        "",
        "includeBottomMargin",
        "LN8/c$b;",
        "addSectionHeader",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;Z)LN8/c$b;",
        "",
        "index",
        "isMediaLibReady",
        "isMotionEnabled",
        "buildPowerSwoosh",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z",
        "Lj8/B;",
        "concertLocationSnapshot",
        "buildStandardSwoosh",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z",
        "Lkotlin/Function2;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lai/u;",
        "Lcom/airbnb/epoxy/l;",
        "modelCollector",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z",
        "entity",
        "Landroidx/lifecycle/K;",
        "",
        "createMLArtworkObserver",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;",
        "recommendation",
        "getInstanceCount",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "buildSuperHero",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V",
        "buildRecommendedFriendsSwoosh",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V",
        "buildFriendsUpsell",
        "buildCircleCoverShelf",
        "buildInContentConcertTooltip",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;Lj8/B;)V",
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;",
        "getConcertTooltipConfig",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;",
        "hasLocationSet",
        "seeAllImpression",
        "buildConcertTooltip",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;ZILN8/c$b;)V",
        "handleTooltipDismiss",
        "ctx",
        "parent",
        "getViewController",
        "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;",
        "listenToMediaLibraryState",
        "Lkotlin/Pair;",
        "checkForLiveEvent",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;",
        "",
        "ids",
        "lookupInflectionPoints",
        "(Ljava/util/Set;)V",
        "refreshInflectionPoints",
        "Lcom/airbnb/epoxy/w;",
        "T",
        "Landroidx/databinding/ViewDataBinding;",
        "S",
        "currentModel",
        "previouslyBoundModel",
        "binding",
        "checkToAnimateLiveBadging",
        "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V",
        "Landroid/view/View;",
        "appearingView",
        "hiddenView",
        "animateLiveBadgingTransition",
        "(Landroid/view/View;Landroid/view/View;)V",
        "Landroid/widget/TextView;",
        "updateView",
        "previousValue",
        "currentValue",
        "animateLiveBadgingUpdate",
        "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V",
        "expiredView",
        "animateLiveBadgingExpiration",
        "(Landroid/view/View;)V",
        "videoAssetUrl",
        "Landroid/view/TextureView;",
        "videoTexture",
        "cardTitle",
        "entityId",
        "eventLocationType",
        "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
        "prepareVideoForCard",
        "(Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
        "compEvent",
        "cleanupVideoForCard",
        "(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V",
        "currentVideoAssetUrl",
        "previousVideoAssetUrl",
        "cardNeedsVideoPreparation",
        "(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z",
        "logRecommendationImpression",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V",
        "hasExplanations",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Z",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "getChinTitle",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;",
        "getChinSubtitle",
        "getChinDescription",
        "getPowerSwooshSubtitle",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "getChinAccessibilitySubtitle",
        "getMetricsKind",
        "Lcom/airbnb/epoxy/X;",
        "Lkotlin/Function1;",
        "",
        "modelInitializer",
        "Lcom/airbnb/epoxy/l$a;",
        "handleViewAttached",
        "handleViewDetached",
        "Lkotlin/Function3;",
        "handleBind",
        "superHeroContainerA",
        "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/listennow/ListenNowViewModel;",
        "Loi/a;",
        "LXa/b;",
        "POWER_SWOOSH_ITEMS_ON_SCREEN",
        "I",
        "STANDARD_SWOOSH_ITEMS_ON_SCREEN",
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
        "mViewLifecycleOwner",
        "Landroidx/lifecycle/C;",
        "Lq8/W2;",
        "mBindingComp",
        "Lq8/W2;",
        "",
        "duplicateIds",
        "Ljava/util/Map;",
        "mInflectionPtsLookupIds",
        "Ljava/util/Set;",
        "mInflectionPtRefreshRequested",
        "Z",
        "debouncedLookupInflectionPoints$delegate",
        "Lai/k;",
        "getDebouncedLookupInflectionPoints",
        "()Loi/l;",
        "debouncedLookupInflectionPoints",
        "",
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;",
        "Ljava/util/Date;",
        "countDownToLiveEvent$delegate",
        "getCountDownToLiveEvent",
        "()Loi/p;",
        "countDownToLiveEvent",
        "Ljava/util/TreeSet;",
        "kotlin.jvm.PlatformType",
        "mUpcomingLiveEvents",
        "Ljava/util/TreeSet;",
        "Landroidx/lifecycle/MutableLiveData;",
        "Ljava/util/NavigableSet;",
        "mUpcomingEventsLiveData$delegate",
        "getMUpcomingEventsLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "mUpcomingEventsLiveData",
        "mRecommendationsToRefresh$delegate",
        "getMRecommendationsToRefresh",
        "()Ljava/util/Set;",
        "mRecommendationsToRefresh",
        "LAh/a;",
        "mCompDisposable$delegate",
        "getMCompDisposable",
        "()LAh/a;",
        "mCompDisposable",
        "mImpressionRecyclerViews$delegate",
        "getMImpressionRecyclerViews",
        "mImpressionRecyclerViews",
        "LXa/c;",
        "mSocialHelper$delegate",
        "getMSocialHelper",
        "()LXa/c;",
        "mSocialHelper",
        "mRemovedRecommendedFriendIds$delegate",
        "getMRemovedRecommendedFriendIds",
        "mRemovedRecommendedFriendIds",
        "com/apple/android/music/listennow/ListenNowEpoxyController$f0",
        "mRecyclerViewAttachStateChangeListener",
        "Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;",
        "Lcom/airbnb/epoxy/c0;",
        "mModelBuildLstnr",
        "Lcom/airbnb/epoxy/c0;",
        "LY7/b;",
        "mMotionMgrRegistry",
        "LY7/b;",
        "Lc8/c;",
        "mEpoxyVisRegistry",
        "Lc8/c;",
        "Lcom/airbnb/epoxy/M;",
        "mParentVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "Companion",
        "b",
        "c",
        "d",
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

.field public static final Companion:Lcom/apple/android/music/listennow/ListenNowEpoxyController$b;

.field public static final MAX_TEXT_DISPLAY_LENGTH:I = 0xc8

.field public static final MOTION_START_HEIGHT_PERCENT:F = 99.0f

.field public static final MOTION_START_WIDTH_PERCENT:F = 60.0f

.field private static final PARTIAL_IMPRESSION_THRESHOLD:I = 0x14

.field private static final TAG:Ljava/lang/String; = "ListenNowEpoxyController"

.field public static final TOP_PICKS_EXPLICIT_BADGE_ALPHA:F = 0.5f


# instance fields
.field private final POWER_SWOOSH_ITEMS_ON_SCREEN:I

.field private final STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

.field private final countDownToLiveEvent$delegate:Lai/k;

.field private final debouncedLookupInflectionPoints$delegate:Lai/k;

.field private final duplicateIds:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final endSpacing:I

.field private impressionLogger:LN8/d;

.field private final itemSpacing:I

.field private final mBindingComp:Lq8/W2;

.field private final mCompDisposable$delegate:Lai/k;

.field private final mCtx:Landroid/content/Context;

.field private final mEpoxyVisRegistry:Lc8/c;

.field private final mImpressionRecyclerViews$delegate:Lai/k;

.field private mInflectionPtRefreshRequested:Z

.field private final mInflectionPtsLookupIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mModelBuildLstnr:Lcom/airbnb/epoxy/c0;

.field private final mMotionMgrRegistry:LY7/b;

.field private final mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

.field private final mRecommendationsToRefresh$delegate:Lai/k;

.field private final mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;

.field private final mRemovedRecommendedFriendIds$delegate:Lai/k;

.field private final mSocialBadging:LXa/b;

.field private final mSocialHelper$delegate:Lai/k;

.field private final mUpcomingEventsLiveData$delegate:Lai/k;

.field private final mUpcomingLiveEvents:Ljava/util/TreeSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/TreeSet<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;",
            "Ljava/util/Date;",
            ">;>;"
        }
    .end annotation
.end field

.field private mViewLifecycleOwner:Landroidx/lifecycle/C;

.field private final mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

.field private final onShowLocationPicker:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final peek:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->Companion:Lcom/apple/android/music/listennow/ListenNowEpoxyController$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/listennow/ListenNowViewModel;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LXa/b;",
            "Landroidx/lifecycle/C;",
            ")V"
        }
    .end annotation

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
    const-string v0, "onShowLocationPicker"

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
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x3

    .line 28
    invoke-direct {p0, v0, v0, v1, v0}, Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;ILkotlin/jvm/internal/g;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 32
    .line 33
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 34
    .line 35
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->onShowLocationPicker:Loi/a;

    .line 36
    .line 37
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialBadging:LXa/b;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const p3, 0x7f0b0027

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->POWER_SWOOSH_ITEMS_ON_SCREEN:I

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    const p3, 0x7f0b0028

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    iput p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    const p3, 0x7f07013a

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    iput p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    const p3, 0x7f07012d

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    iput p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const p2, 0x7f07012e

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    iput p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->peek:I

    .line 103
    .line 104
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewLifecycleOwner:Landroidx/lifecycle/C;

    .line 105
    .line 106
    new-instance p1, Lq8/W2;

    .line 107
    .line 108
    invoke-direct {p1}, Lq8/W2;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mBindingComp:Lq8/W2;

    .line 112
    .line 113
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 114
    .line 115
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->duplicateIds:Ljava/util/Map;

    .line 119
    .line 120
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 121
    .line 122
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtsLookupIds:Ljava/util/Set;

    .line 126
    .line 127
    new-instance p1, Lb9/d;

    .line 128
    .line 129
    const/4 p2, 0x1

    .line 130
    invoke-direct {p1, p5, p2, p0}, Lb9/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->debouncedLookupInflectionPoints$delegate:Lai/k;

    .line 138
    .line 139
    new-instance p1, LN0/g;

    .line 140
    .line 141
    const/4 p2, 0x2

    .line 142
    invoke-direct {p1, p5, p2, p0}, LN0/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->countDownToLiveEvent$delegate:Lai/k;

    .line 150
    .line 151
    new-instance p1, Ljava/util/TreeSet;

    .line 152
    .line 153
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$g0;

    .line 154
    .line 155
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-direct {p1, p2}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 162
    .line 163
    new-instance p1, Landroidx/work/impl/utils/n;

    .line 164
    .line 165
    const/4 p2, 0x2

    .line 166
    invoke-direct {p1, p5, p2, p0}, Landroidx/work/impl/utils/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingEventsLiveData$delegate:Lai/k;

    .line 174
    .line 175
    new-instance p1, LK/C0;

    .line 176
    .line 177
    const/4 p2, 0x2

    .line 178
    invoke-direct {p1, p2}, LK/C0;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecommendationsToRefresh$delegate:Lai/k;

    .line 186
    .line 187
    new-instance p1, LSa/F;

    .line 188
    .line 189
    const/4 p2, 0x2

    .line 190
    invoke-direct {p1, p2}, LSa/F;-><init>(I)V

    .line 191
    .line 192
    .line 193
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCompDisposable$delegate:Lai/k;

    .line 198
    .line 199
    new-instance p1, LSa/G;

    .line 200
    .line 201
    const/4 p2, 0x5

    .line 202
    invoke-direct {p1, p2}, LSa/G;-><init>(I)V

    .line 203
    .line 204
    .line 205
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mImpressionRecyclerViews$delegate:Lai/k;

    .line 210
    .line 211
    new-instance p1, LF7/i;

    .line 212
    .line 213
    const/4 p2, 0x3

    .line 214
    invoke-direct {p1, p2}, LF7/i;-><init>(I)V

    .line 215
    .line 216
    .line 217
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialHelper$delegate:Lai/k;

    .line 222
    .line 223
    new-instance p1, LI/I0;

    .line 224
    .line 225
    const/4 p2, 0x2

    .line 226
    invoke-direct {p1, p2}, LI/I0;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRemovedRecommendedFriendIds$delegate:Lai/k;

    .line 234
    .line 235
    new-instance p1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;

    .line 236
    .line 237
    invoke-direct {p1, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 238
    .line 239
    .line 240
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;

    .line 241
    .line 242
    new-instance p1, LY7/b;

    .line 243
    .line 244
    invoke-direct {p1}, LY7/b;-><init>()V

    .line 245
    .line 246
    .line 247
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 248
    .line 249
    new-instance p1, Lc8/c;

    .line 250
    .line 251
    invoke-direct {p1}, Lc8/c;-><init>()V

    .line 252
    .line 253
    .line 254
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 255
    .line 256
    new-instance p2, Lc8/b;

    .line 257
    .line 258
    invoke-direct {p2, p1}, Lc8/b;-><init>(Lc8/c;)V

    .line 259
    .line 260
    .line 261
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 262
    .line 263
    invoke-interface {p5}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;

    .line 268
    .line 269
    invoke-direct {p2, p5, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 273
    .line 274
    .line 275
    return-void
.end method

.method public static synthetic a()Ljava/util/Set;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mImpressionRecyclerViews_delegate$lambda$9()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->animateLiveBadgingExpiration(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->animateLiveBadgingTransition(Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$animateLiveBadgingUpdate(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->animateLiveBadgingUpdate(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$cardNeedsVideoPreparation(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->cardNeedsVideoPreparation(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$cleanupVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->cleanupVideoForCard(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getChinAccessibilitySubtitle(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinAccessibilitySubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getDebouncedLookupInflectionPoints(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/l;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getDebouncedLookupInflectionPoints()Loi/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getDuplicateIds$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->duplicateIds:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMCtx$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMEpoxyVisRegistry$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lc8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMImpressionRecyclerViews(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMInflectionPtsLookupIds$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtsLookupIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMRecommendationsToRefresh(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMRecommendationsToRefresh()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMRemovedRecommendedFriendIds(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMRemovedRecommendedFriendIds()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMSocialBadging$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)LXa/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialBadging:LXa/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMSocialHelper(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)LXa/c;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMSocialHelper()LXa/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMUpcomingEventsLiveData(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMUpcomingEventsLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMUpcomingLiveEvents$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/TreeSet;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewLifecycleOwner:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMViewModel$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lcom/apple/android/music/listennow/ListenNowViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMetricsKind(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMetricsKind(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getOnShowLocationPicker$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->onShowLocationPicker:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$handleTooltipDismiss(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->handleTooltipDismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$logRecommendationImpression(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->logRecommendationImpression(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$lookupInflectionPoints(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->lookupInflectionPoints(Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$prepareVideoForCard(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->prepareVideoForCard(Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$refreshInflectionPoints(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->refreshInflectionPoints()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setMViewLifecycleOwner$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewLifecycleOwner:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-void
.end method

.method private final addSectionHeader(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;Z)LN8/c$b;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v9, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v9

    .line 16
    :goto_0
    const-string v2, "concerts-for-you"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object v1, v9

    .line 36
    :goto_1
    const-string v2, "MusicConcertsEmptyShelf"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    :cond_2
    move-object/from16 v3, p1

    .line 45
    .line 46
    move-object/from16 v5, p2

    .line 47
    .line 48
    move-object/from16 v6, p3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    const-string v2, "primary-content"

    .line 58
    .line 59
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 64
    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    move-object v4, v1

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move-object v4, v9

    .line 82
    :goto_2
    sget-object v1, Lka/d;->a:Lai/t;

    .line 83
    .line 84
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 85
    .line 86
    iget-object v2, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mBindingComp:Lq8/W2;

    .line 87
    .line 88
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->hasSeeAll()Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    move-object/from16 v3, p1

    .line 93
    .line 94
    move-object/from16 v5, p2

    .line 95
    .line 96
    move-object/from16 v6, p3

    .line 97
    .line 98
    move/from16 v8, p4

    .line 99
    .line 100
    invoke-static/range {v0 .. v8}, Lka/d$a;->a(Lcom/airbnb/epoxy/r;Landroid/content/Context;Lq8/W2;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/Boolean;Z)V

    .line 101
    .line 102
    .line 103
    return-object v9

    .line 104
    :goto_3
    sget-object v1, Lka/d;->a:Lai/t;

    .line 105
    .line 106
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 107
    .line 108
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;->hasSeeAll()Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    new-instance v4, LF7/m;

    .line 113
    .line 114
    const/4 v7, 0x7

    .line 115
    invoke-direct {v4, v0, v7}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    const-string v7, "ctx"

    .line 119
    .line 120
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string v7, "viewCtrl"

    .line 124
    .line 125
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    if-eqz v7, :cond_5

    .line 133
    .line 134
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    goto :goto_4

    .line 139
    :cond_5
    move-object v7, v9

    .line 140
    :goto_4
    const-string v8, "concerts-for-you"

    .line 141
    .line 142
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    const/4 v8, 0x0

    .line 147
    const/4 v10, 0x1

    .line 148
    if-nez v7, :cond_8

    .line 149
    .line 150
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    if-eqz v7, :cond_6

    .line 155
    .line 156
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    goto :goto_5

    .line 161
    :cond_6
    move-object v7, v9

    .line 162
    :goto_5
    const-string v11, "MusicConcertsEmptyShelf"

    .line 163
    .line 164
    invoke-static {v7, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    if-eqz v7, :cond_7

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_7
    move v7, v8

    .line 172
    goto :goto_7

    .line 173
    :cond_8
    :goto_6
    move v7, v10

    .line 174
    :goto_7
    if-eqz v7, :cond_f

    .line 175
    .line 176
    invoke-static {}, Lja/r;->c()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v11

    .line 180
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 181
    .line 182
    .line 183
    move-result v12

    .line 184
    if-lez v12, :cond_9

    .line 185
    .line 186
    goto :goto_8

    .line 187
    :cond_9
    move-object v11, v9

    .line 188
    :goto_8
    sget-object v12, Lja/r;->o:Ljava/lang/Boolean;

    .line 189
    .line 190
    if-eqz v12, :cond_a

    .line 191
    .line 192
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 193
    .line 194
    .line 195
    move-result v12

    .line 196
    goto :goto_9

    .line 197
    :cond_a
    sget-object v12, Lja/r;->a:Lja/r;

    .line 198
    .line 199
    monitor-enter v12

    .line 200
    :try_start_0
    sget-object v13, Lja/r;->o:Ljava/lang/Boolean;

    .line 201
    .line 202
    if-eqz v13, :cond_b

    .line 203
    .line 204
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 205
    .line 206
    .line 207
    move-result v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 208
    monitor-exit v12

    .line 209
    move v12, v13

    .line 210
    goto :goto_9

    .line 211
    :catchall_0
    move-exception v0

    .line 212
    goto :goto_b

    .line 213
    :cond_b
    :try_start_1
    sget-object v13, LNj/Y;->a:LXj/c;

    .line 214
    .line 215
    sget-object v13, LXj/b;->b:LXj/b;

    .line 216
    .line 217
    new-instance v14, Lja/s;

    .line 218
    .line 219
    const/4 v15, 0x2

    .line 220
    invoke-direct {v14, v15, v9}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v13, v14}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v13

    .line 227
    check-cast v13, Ljava/lang/Boolean;

    .line 228
    .line 229
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 230
    .line 231
    .line 232
    move-result v14

    .line 233
    sput-object v13, Lja/r;->o:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 234
    .line 235
    monitor-exit v12

    .line 236
    move v12, v14

    .line 237
    :goto_9
    if-eqz v12, :cond_e

    .line 238
    .line 239
    sget-object v12, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 240
    .line 241
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    const-string v12, "android.permission.ACCESS_COARSE_LOCATION"

    .line 245
    .line 246
    invoke-static {v1, v12}, Ll2/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 247
    .line 248
    .line 249
    move-result v12

    .line 250
    if-nez v12, :cond_c

    .line 251
    .line 252
    move v12, v10

    .line 253
    goto :goto_a

    .line 254
    :cond_c
    move v12, v8

    .line 255
    :goto_a
    if-eqz v12, :cond_d

    .line 256
    .line 257
    const v8, 0x7f08041e

    .line 258
    .line 259
    .line 260
    goto :goto_c

    .line 261
    :cond_d
    invoke-static {v9, v9}, Lja/r;->h(Lj8/B;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    goto :goto_c

    .line 265
    :cond_e
    const v8, 0x7f08053e

    .line 266
    .line 267
    .line 268
    goto :goto_c

    .line 269
    :goto_b
    monitor-exit v12

    .line 270
    throw v0

    .line 271
    :cond_f
    move-object v11, v9

    .line 272
    :goto_c
    new-instance v12, Lcom/apple/android/music/G0;

    .line 273
    .line 274
    invoke-direct {v12}, Lcom/apple/android/music/G0;-><init>()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v13

    .line 281
    new-instance v14, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    const-string v15, "recommendation:"

    .line 284
    .line 285
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    const-string v13, ":title"

    .line 292
    .line 293
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v13

    .line 300
    invoke-virtual {v12, v13}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 301
    .line 302
    .line 303
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 304
    .line 305
    invoke-static {v2, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v14

    .line 309
    if-eqz v14, :cond_10

    .line 310
    .line 311
    invoke-static {v1, v6}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 312
    .line 313
    .line 314
    move-result-object v6

    .line 315
    goto :goto_d

    .line 316
    :cond_10
    new-instance v14, Landroid/text/SpannableString;

    .line 317
    .line 318
    if-nez v6, :cond_11

    .line 319
    .line 320
    const-string v6, " "

    .line 321
    .line 322
    :cond_11
    invoke-direct {v14, v6}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 323
    .line 324
    .line 325
    move-object v6, v14

    .line 326
    :goto_d
    xor-int/lit8 v10, p4, 0x1

    .line 327
    .line 328
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 329
    .line 330
    .line 331
    iput-boolean v10, v12, Lcom/apple/android/music/G0;->y:Z

    .line 332
    .line 333
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 334
    .line 335
    .line 336
    iput-object v6, v12, Lcom/apple/android/music/G0;->l:Landroid/text/SpannableString;

    .line 337
    .line 338
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getSubtitle()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v6

    .line 342
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 343
    .line 344
    .line 345
    iput-object v6, v12, Lcom/apple/android/music/G0;->x:Ljava/lang/String;

    .line 346
    .line 347
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 348
    .line 349
    .line 350
    iput-object v11, v12, Lcom/apple/android/music/G0;->L:Ljava/lang/String;

    .line 351
    .line 352
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 353
    .line 354
    .line 355
    iput v8, v12, Lcom/apple/android/music/G0;->M:I

    .line 356
    .line 357
    invoke-static {v2, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v6

    .line 361
    if-eqz v6, :cond_12

    .line 362
    .line 363
    new-instance v6, Lcom/apple/android/music/search/fragments/viewpager/r;

    .line 364
    .line 365
    invoke-direct {v6, v3, v5, v1}, Lcom/apple/android/music/search/fragments/viewpager/r;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    goto :goto_e

    .line 369
    :cond_12
    move-object v6, v9

    .line 370
    :goto_e
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 371
    .line 372
    .line 373
    if-nez v6, :cond_13

    .line 374
    .line 375
    iput-object v9, v12, Lcom/apple/android/music/G0;->H:Lcom/airbnb/epoxy/q0;

    .line 376
    .line 377
    goto :goto_f

    .line 378
    :cond_13
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 379
    .line 380
    invoke-direct {v1, v6}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 381
    .line 382
    .line 383
    iput-object v1, v12, Lcom/apple/android/music/G0;->H:Lcom/airbnb/epoxy/q0;

    .line 384
    .line 385
    :goto_f
    new-instance v1, Lka/b;

    .line 386
    .line 387
    invoke-direct {v1, v2, v3, v7, v4}, Lka/b;-><init>(Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/Recommendation;ZLF7/m;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 391
    .line 392
    .line 393
    iput-object v1, v12, Lcom/apple/android/music/G0;->k:Lka/b;

    .line 394
    .line 395
    invoke-interface {v0, v12}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 396
    .line 397
    .line 398
    return-object v9
.end method

.method public static synthetic addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 10
    .line 11
    if-eqz p5, :cond_1

    .line 12
    .line 13
    const/4 p4, 0x1

    .line 14
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;Z)LN8/c$b;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static final addSectionHeader$lambda$24(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->onShowLocationPicker:Loi/a;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private final animateLiveBadgingExpiration(Landroid/view/View;)V
    .locals 12

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    const/high16 v1, 0x40000000    # 2.0f

    .line 11
    .line 12
    div-float/2addr v0, v1

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotX(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-float v0, v0

    .line 21
    div-float/2addr v0, v1

    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotY(F)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 28
    .line 29
    .line 30
    sget-object v1, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const v3, 0x3f8ccccd    # 1.1f

    .line 37
    .line 38
    .line 39
    const/4 v4, 0x2

    .line 40
    new-array v5, v4, [F

    .line 41
    .line 42
    aput v2, v5, p0

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    aput v3, v5, v2

    .line 46
    .line 47
    invoke-static {v1, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    sget-object v6, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    new-array v8, v4, [F

    .line 58
    .line 59
    aput v7, v8, p0

    .line 60
    .line 61
    aput v3, v8, v2

    .line 62
    .line 63
    invoke-static {v6, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    filled-new-array {v5, v3}, [Landroid/animation/PropertyValuesHolder;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {p1, v3}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-instance v5, Landroid/view/animation/PathInterpolator;

    .line 76
    .line 77
    const/high16 v7, 0x3e800000    # 0.25f

    .line 78
    .line 79
    const v8, 0x3dcccccd    # 0.1f

    .line 80
    .line 81
    .line 82
    const/high16 v9, 0x3f800000    # 1.0f

    .line 83
    .line 84
    invoke-direct {v5, v7, v8, v7, v9}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 88
    .line 89
    .line 90
    const-wide/16 v10, 0x2ee

    .line 91
    .line 92
    invoke-virtual {v3, v10, v11}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 93
    .line 94
    .line 95
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    new-array v8, v2, [F

    .line 99
    .line 100
    aput v5, v8, p0

    .line 101
    .line 102
    invoke-static {v1, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    new-array v8, v2, [F

    .line 107
    .line 108
    aput v5, v8, p0

    .line 109
    .line 110
    invoke-static {v6, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    filled-new-array {v1, v6}, [Landroid/animation/PropertyValuesHolder;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {p1, v1}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    new-instance v6, Landroid/view/animation/PathInterpolator;

    .line 123
    .line 124
    const v8, 0x3e4ccccd    # 0.2f

    .line 125
    .line 126
    .line 127
    invoke-direct {v6, v7, v5, v9, v8}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v6}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 131
    .line 132
    .line 133
    const-wide/16 v5, 0xfa

    .line 134
    .line 135
    invoke-virtual {v1, v5, v6}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 136
    .line 137
    .line 138
    new-array v4, v4, [Landroid/animation/Animator;

    .line 139
    .line 140
    aput-object v3, v4, p0

    .line 141
    .line 142
    aput-object v1, v4, v2

    .line 143
    .line 144
    invoke-virtual {v0, v4}, Landroid/animation/AnimatorSet;->playSequentially([Landroid/animation/Animator;)V

    .line 145
    .line 146
    .line 147
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$e;

    .line 148
    .line 149
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$e;-><init>(Landroid/view/View;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 156
    .line 157
    .line 158
    return-void
.end method

.method private final animateLiveBadgingTransition(Landroid/view/View;Landroid/view/View;)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    const v4, 0x7f07013b

    .line 11
    .line 12
    .line 13
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-static {}, Lja/c;->b()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 22
    .line 23
    const v5, 0x7f14091a

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const-wide/16 v4, 0xfa

    .line 35
    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    int-to-float p0, p0

    .line 46
    const/high16 v6, 0x40000000    # 2.0f

    .line 47
    .line 48
    div-float/2addr p0, v6

    .line 49
    invoke-virtual {p2, p0}, Landroid/view/View;->setPivotX(F)V

    .line 50
    .line 51
    .line 52
    int-to-float p0, v2

    .line 53
    div-float/2addr v3, p0

    .line 54
    invoke-virtual {p2, v3}, Landroid/view/View;->setPivotY(F)V

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x4

    .line 58
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    invoke-static {v1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-static {v1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-virtual {p1, p0, v7}, Landroid/view/View;->measure(II)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    int-to-float p0, p0

    .line 77
    div-float/2addr p0, v6

    .line 78
    invoke-virtual {p1, p0}, Landroid/view/View;->setPivotX(F)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v3}, Landroid/view/View;->setPivotY(F)V

    .line 82
    .line 83
    .line 84
    new-instance p0, Landroid/animation/AnimatorSet;

    .line 85
    .line 86
    invoke-direct {p0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 87
    .line 88
    .line 89
    sget-object v3, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 90
    .line 91
    invoke-virtual {p2}, Landroid/view/View;->getScaleX()F

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    const v7, 0x3f8ccccd    # 1.1f

    .line 96
    .line 97
    .line 98
    new-array v8, v2, [F

    .line 99
    .line 100
    aput v6, v8, v1

    .line 101
    .line 102
    aput v7, v8, v0

    .line 103
    .line 104
    invoke-static {v3, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    sget-object v8, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 109
    .line 110
    invoke-virtual {p2}, Landroid/view/View;->getScaleY()F

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    new-array v10, v2, [F

    .line 115
    .line 116
    aput v9, v10, v1

    .line 117
    .line 118
    aput v7, v10, v0

    .line 119
    .line 120
    invoke-static {v8, v10}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    filled-new-array {v6, v7}, [Landroid/animation/PropertyValuesHolder;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-static {p2, v6}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    new-instance v7, Landroid/view/animation/PathInterpolator;

    .line 133
    .line 134
    const/high16 v9, 0x3e800000    # 0.25f

    .line 135
    .line 136
    const v10, 0x3dcccccd    # 0.1f

    .line 137
    .line 138
    .line 139
    const/high16 v11, 0x3f800000    # 1.0f

    .line 140
    .line 141
    invoke-direct {v7, v9, v10, v9, v11}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v6, v7}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v6, v4, v5}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 148
    .line 149
    .line 150
    new-instance v4, Lcom/apple/android/music/listennow/ListenNowEpoxyController$f;

    .line 151
    .line 152
    invoke-direct {v4, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$f;-><init>(Landroid/view/View;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v6, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 156
    .line 157
    .line 158
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    new-array p2, v2, [F

    .line 161
    .line 162
    fill-array-data p2, :array_0

    .line 163
    .line 164
    .line 165
    invoke-static {v3, p2}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    new-array v3, v2, [F

    .line 170
    .line 171
    fill-array-data v3, :array_1

    .line 172
    .line 173
    .line 174
    invoke-static {v8, v3}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    filled-new-array {p2, v3}, [Landroid/animation/PropertyValuesHolder;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-static {p1, p2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    new-instance v3, Landroid/view/animation/OvershootInterpolator;

    .line 187
    .line 188
    const/high16 v4, 0x40800000    # 4.0f

    .line 189
    .line 190
    invoke-direct {v3, v4}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p2, v3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 194
    .line 195
    .line 196
    const-wide/16 v3, 0x145

    .line 197
    .line 198
    invoke-virtual {p2, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 199
    .line 200
    .line 201
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$g;

    .line 202
    .line 203
    invoke-direct {v3, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$g;-><init>(Landroid/view/View;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 207
    .line 208
    .line 209
    new-array p1, v2, [Landroid/animation/Animator;

    .line 210
    .line 211
    aput-object v6, p1, v1

    .line 212
    .line 213
    aput-object p2, p1, v0

    .line 214
    .line 215
    invoke-virtual {p0, p1}, Landroid/animation/AnimatorSet;->playSequentially([Landroid/animation/Animator;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, Landroid/animation/AnimatorSet;->start()V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_0
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p2, v3}, Landroid/view/View;->setPivotY(F)V

    .line 226
    .line 227
    .line 228
    const/4 p0, 0x0

    .line 229
    invoke-virtual {p1, p0}, Landroid/view/View;->setPivotY(F)V

    .line 230
    .line 231
    .line 232
    const/high16 v3, -0x3d4c0000    # -90.0f

    .line 233
    .line 234
    invoke-virtual {p1, v3}, Landroid/view/View;->setRotationX(F)V

    .line 235
    .line 236
    .line 237
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 238
    .line 239
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 240
    .line 241
    .line 242
    sget-object v6, Landroid/view/View;->ROTATION_X:Landroid/util/Property;

    .line 243
    .line 244
    new-array v7, v2, [F

    .line 245
    .line 246
    fill-array-data v7, :array_2

    .line 247
    .line 248
    .line 249
    invoke-static {p2, v6, v7}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    const-wide/16 v8, 0x3e8

    .line 254
    .line 255
    invoke-virtual {v7, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 256
    .line 257
    .line 258
    new-instance v10, Landroid/view/animation/AccelerateInterpolator;

    .line 259
    .line 260
    invoke-direct {v10}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v7, v10}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 264
    .line 265
    .line 266
    sget-object v10, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 267
    .line 268
    invoke-virtual {p1}, Landroid/view/View;->getRotationX()F

    .line 269
    .line 270
    .line 271
    move-result v10

    .line 272
    new-array v11, v2, [F

    .line 273
    .line 274
    aput v10, v11, v1

    .line 275
    .line 276
    aput p0, v11, v0

    .line 277
    .line 278
    invoke-static {p1, v6, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    invoke-virtual {p0, v4, v5}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {p0, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 286
    .line 287
    .line 288
    new-instance p1, Landroid/view/animation/BounceInterpolator;

    .line 289
    .line 290
    invoke-direct {p1}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0, p1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 294
    .line 295
    .line 296
    new-array p1, v2, [Landroid/animation/Animator;

    .line 297
    .line 298
    aput-object v7, p1, v1

    .line 299
    .line 300
    aput-object p0, p1, v0

    .line 301
    .line 302
    invoke-virtual {v3, p1}, Landroid/animation/AnimatorSet;->playSequentially([Landroid/animation/Animator;)V

    .line 303
    .line 304
    .line 305
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$h;

    .line 306
    .line 307
    invoke-direct {p0, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$h;-><init>(Landroid/view/View;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v3}, Landroid/animation/AnimatorSet;->start()V

    .line 314
    .line 315
    .line 316
    return-void

    .line 317
    :array_0
    .array-data 4
        0x3f8ccccd    # 1.1f
        0x3f800000    # 1.0f
    .end array-data

    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    :array_1
    .array-data 4
        0x3f8ccccd    # 1.1f
        0x3f800000    # 1.0f
    .end array-data

    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    :array_2
    .array-data 4
        0x0
        -0x3d4c0000    # -90.0f
    .end array-data
.end method

.method private final animateLiveBadgingUpdate(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x2

    .line 12
    iget-object v7, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    const v8, 0x7f07013b

    .line 19
    .line 20
    .line 21
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    invoke-static {}, Lja/c;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    iget-object v0, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 30
    .line 31
    const v9, 0x7f14091a

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v8, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const-wide/16 v8, 0xfa

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 47
    .line 48
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 49
    .line 50
    .line 51
    sget-object v10, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    const v12, 0x3f8ccccd    # 1.1f

    .line 58
    .line 59
    .line 60
    new-array v13, v6, [F

    .line 61
    .line 62
    aput v11, v13, v5

    .line 63
    .line 64
    aput v12, v13, v4

    .line 65
    .line 66
    invoke-static {v10, v13}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    sget-object v13, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroid/view/View;->getScaleY()F

    .line 73
    .line 74
    .line 75
    move-result v14

    .line 76
    new-array v15, v6, [F

    .line 77
    .line 78
    aput v14, v15, v5

    .line 79
    .line 80
    aput v12, v15, v4

    .line 81
    .line 82
    invoke-static {v13, v15}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 83
    .line 84
    .line 85
    move-result-object v12

    .line 86
    filled-new-array {v11, v12}, [Landroid/animation/PropertyValuesHolder;

    .line 87
    .line 88
    .line 89
    move-result-object v11

    .line 90
    invoke-static {v1, v11}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 91
    .line 92
    .line 93
    move-result-object v11

    .line 94
    new-instance v12, Landroid/view/animation/PathInterpolator;

    .line 95
    .line 96
    const/high16 v14, 0x3e800000    # 0.25f

    .line 97
    .line 98
    const v15, 0x3dcccccd    # 0.1f

    .line 99
    .line 100
    .line 101
    move/from16 v16, v5

    .line 102
    .line 103
    const/high16 v5, 0x3f800000    # 1.0f

    .line 104
    .line 105
    invoke-direct {v12, v14, v15, v14, v5}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v11, v12}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v11, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 112
    .line 113
    .line 114
    new-instance v8, Lcom/apple/android/music/listennow/ListenNowEpoxyController$i;

    .line 115
    .line 116
    invoke-direct {v8, v7, v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$i;-><init>(FLandroid/widget/TextView;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v11, v8}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 120
    .line 121
    .line 122
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    new-array v2, v4, [F

    .line 125
    .line 126
    aput v5, v2, v16

    .line 127
    .line 128
    invoke-static {v10, v2}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    new-array v8, v4, [F

    .line 133
    .line 134
    aput v5, v8, v16

    .line 135
    .line 136
    invoke-static {v13, v8}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    filled-new-array {v2, v5}, [Landroid/animation/PropertyValuesHolder;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-static {v1, v2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    new-instance v5, Landroid/view/animation/OvershootInterpolator;

    .line 149
    .line 150
    const/high16 v8, 0x40800000    # 4.0f

    .line 151
    .line 152
    invoke-direct {v5, v8}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 156
    .line 157
    .line 158
    const-wide/16 v8, 0x145

    .line 159
    .line 160
    invoke-virtual {v2, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 161
    .line 162
    .line 163
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;

    .line 164
    .line 165
    invoke-direct {v5, v7, v1, v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;-><init>(FLandroid/widget/TextView;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v2, v5}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 169
    .line 170
    .line 171
    new-array v1, v6, [Landroid/animation/Animator;

    .line 172
    .line 173
    aput-object v11, v1, v16

    .line 174
    .line 175
    aput-object v2, v1, v4

    .line 176
    .line 177
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playSequentially([Landroid/animation/Animator;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_0
    move/from16 v16, v5

    .line 185
    .line 186
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 187
    .line 188
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 189
    .line 190
    .line 191
    sget-object v5, Landroid/view/View;->ROTATION_X:Landroid/util/Property;

    .line 192
    .line 193
    new-array v10, v6, [F

    .line 194
    .line 195
    fill-array-data v10, :array_0

    .line 196
    .line 197
    .line 198
    invoke-static {v1, v5, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 199
    .line 200
    .line 201
    move-result-object v10

    .line 202
    const-wide/16 v11, 0x3e8

    .line 203
    .line 204
    invoke-virtual {v10, v11, v12}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 205
    .line 206
    .line 207
    new-instance v13, Landroid/view/animation/AccelerateInterpolator;

    .line 208
    .line 209
    invoke-direct {v13}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v10, v13}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 213
    .line 214
    .line 215
    new-instance v13, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;

    .line 216
    .line 217
    invoke-direct {v13, v7, v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$k;-><init>(FLandroid/widget/TextView;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v10, v13}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 221
    .line 222
    .line 223
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    new-array v2, v6, [F

    .line 226
    .line 227
    fill-array-data v2, :array_1

    .line 228
    .line 229
    .line 230
    invoke-static {v1, v5, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {v2, v8, v9}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2, v11, v12}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 238
    .line 239
    .line 240
    new-instance v5, Landroid/view/animation/BounceInterpolator;

    .line 241
    .line 242
    invoke-direct {v5}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v2, v5}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 246
    .line 247
    .line 248
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowEpoxyController$l;

    .line 249
    .line 250
    invoke-direct {v5, v1, v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$l;-><init>(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2, v5}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 254
    .line 255
    .line 256
    new-array v1, v6, [Landroid/animation/Animator;

    .line 257
    .line 258
    aput-object v10, v1, v16

    .line 259
    .line 260
    aput-object v2, v1, v4

    .line 261
    .line 262
    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->playSequentially([Landroid/animation/Animator;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :array_0
    .array-data 4
        0x0
        -0x3d4c0000    # -90.0f
    .end array-data

    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    :array_1
    .array-data 4
        -0x3d4c0000    # -90.0f
        0x0
    .end array-data
.end method

.method public static synthetic b(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/l;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->debouncedLookupInflectionPoints_delegate$lambda$0(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final buildCircleCoverShelf(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
    .locals 16

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/16 v5, 0xc

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    move-object/from16 v0, p0

    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    move-object/from16 v2, p3

    .line 11
    .line 12
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_4

    .line 21
    .line 22
    const-string v2, "contents"

    .line 23
    .line 24
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 29
    .line 30
    if-eqz v1, :cond_4

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    if-eqz v6, :cond_4

    .line 37
    .line 38
    new-instance v7, Lcom/apple/android/music/listennow/ListenNowEpoxyController$n;

    .line 39
    .line 40
    invoke-direct {v7, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$n;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v8, "recommendation:"

    .line 50
    .line 51
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, ":carousel"

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v7, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const v2, 0x7f0b0021

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    int-to-float v1, v1

    .line 83
    invoke-virtual {v7, v1}, Lc8/a;->G(F)Lc8/a;

    .line 84
    .line 85
    .line 86
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->peek:I

    .line 87
    .line 88
    invoke-virtual {v7, v1}, Lc8/a;->L(I)Lc8/a;

    .line 89
    .line 90
    .line 91
    new-instance v9, Lcom/airbnb/epoxy/Carousel$b;

    .line 92
    .line 93
    iget v10, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 94
    .line 95
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 96
    .line 97
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const v2, 0x7f0705cc

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 105
    .line 106
    .line 107
    move-result v11

    .line 108
    iget v12, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 109
    .line 110
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const v2, 0x7f070205

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    iget v14, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    .line 124
    .line 125
    invoke-direct/range {v9 .. v14}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7, v9}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v7, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 136
    .line 137
    .line 138
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 139
    .line 140
    const-string v2, "registry"

    .line 141
    .line 142
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    new-instance v5, Lc8/b;

    .line 146
    .line 147
    invoke-direct {v5, v1}, Lc8/b;-><init>(Lc8/c;)V

    .line 148
    .line 149
    .line 150
    const/16 v1, 0x14

    .line 151
    .line 152
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    iput-object v1, v5, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 157
    .line 158
    new-instance v0, Lcom/apple/android/music/listennow/d;

    .line 159
    .line 160
    move-object/from16 v1, p0

    .line 161
    .line 162
    move-object/from16 v2, p1

    .line 163
    .line 164
    move/from16 v3, p2

    .line 165
    .line 166
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/d;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;)V

    .line 167
    .line 168
    .line 169
    move-object v15, v2

    .line 170
    move-object v2, v0

    .line 171
    move-object v0, v1

    .line 172
    move-object v1, v15

    .line 173
    invoke-virtual {v7, v2}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 174
    .line 175
    .line 176
    new-instance v2, LI6/t;

    .line 177
    .line 178
    const/4 v3, 0x4

    .line 179
    invoke-direct {v2, v5, v3}, LI6/t;-><init>(Ljava/lang/Object;I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7, v2}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 183
    .line 184
    .line 185
    new-instance v2, Lcom/apple/android/music/listennow/e;

    .line 186
    .line 187
    move/from16 v3, p2

    .line 188
    .line 189
    invoke-direct {v2, v0, v1, v3, v4}, Lcom/apple/android/music/listennow/e;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v7, v2}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    new-instance v2, Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 204
    .line 205
    .line 206
    array-length v3, v6

    .line 207
    const/4 v4, 0x0

    .line 208
    :goto_0
    if-ge v4, v3, :cond_3

    .line 209
    .line 210
    aget-object v5, v6, v4

    .line 211
    .line 212
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    if-eqz v9, :cond_1

    .line 217
    .line 218
    new-instance v9, Lcom/apple/android/music/v1;

    .line 219
    .line 220
    invoke-direct {v9}, Lcom/apple/android/music/v1;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    new-instance v12, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    invoke-direct {v12, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    const-string v10, ":relationship:"

    .line 240
    .line 241
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v10

    .line 251
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 259
    .line 260
    .line 261
    iput-object v10, v9, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 264
    .line 265
    .line 266
    move-result v10

    .line 267
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 268
    .line 269
    .line 270
    iput-boolean v10, v9, Lcom/apple/android/music/v1;->Y:Z

    .line 271
    .line 272
    invoke-static {v5}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 273
    .line 274
    .line 275
    move-result v10

    .line 276
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 277
    .line 278
    .line 279
    iput-boolean v10, v9, Lcom/apple/android/music/v1;->Z:Z

    .line 280
    .line 281
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 286
    .line 287
    .line 288
    iput-object v10, v9, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 289
    .line 290
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 295
    .line 296
    .line 297
    iput-object v10, v9, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 298
    .line 299
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 300
    .line 301
    .line 302
    move-result v10

    .line 303
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 308
    .line 309
    .line 310
    iput-object v10, v9, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 311
    .line 312
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 313
    .line 314
    .line 315
    move-result v10

    .line 316
    const/4 v11, 0x6

    .line 317
    if-ne v10, v11, :cond_0

    .line 318
    .line 319
    sget-object v10, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 320
    .line 321
    goto :goto_1

    .line 322
    :cond_0
    sget-object v10, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 323
    .line 324
    :goto_1
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 325
    .line 326
    .line 327
    iput-object v10, v9, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 328
    .line 329
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 330
    .line 331
    .line 332
    move-result v10

    .line 333
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 334
    .line 335
    .line 336
    iput v10, v9, Lcom/apple/android/music/v1;->W:F

    .line 337
    .line 338
    new-instance v10, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;

    .line 339
    .line 340
    move-object/from16 v11, p3

    .line 341
    .line 342
    invoke-direct {v10, v5, v1, v0, v11}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$m;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 346
    .line 347
    .line 348
    iput-object v10, v9, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 349
    .line 350
    new-instance v10, LG8/w;

    .line 351
    .line 352
    const/4 v12, 0x5

    .line 353
    invoke-direct {v10, v0, v12}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 357
    .line 358
    .line 359
    iput-object v10, v9, Lcom/apple/android/music/v1;->l:Lcom/airbnb/epoxy/g0;

    .line 360
    .line 361
    new-instance v10, LJ4/T0;

    .line 362
    .line 363
    invoke-direct {v10, v5, v0, v1}, LJ4/T0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 367
    .line 368
    .line 369
    iput-object v10, v9, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 370
    .line 371
    goto :goto_2

    .line 372
    :cond_1
    move-object/from16 v11, p3

    .line 373
    .line 374
    const/4 v9, 0x0

    .line 375
    :goto_2
    if-eqz v9, :cond_2

    .line 376
    .line 377
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 381
    .line 382
    goto/16 :goto_0

    .line 383
    .line 384
    :cond_3
    invoke-virtual {v7, v2}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 385
    .line 386
    .line 387
    invoke-interface {v0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 388
    .line 389
    .line 390
    :cond_4
    return-void
.end method

.method private static final buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lcom/airbnb/epoxy/M;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V
    .locals 0

    .line 1
    if-eqz p6, :cond_0

    .line 2
    .line 3
    invoke-virtual {p4, p6}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, p6}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->logRecommendationImpression(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static final buildCircleCoverShelf$lambda$87$lambda$84$lambda$75(Lcom/airbnb/epoxy/M;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private static final buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V
    .locals 0

    .line 1
    if-nez p6, :cond_0

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->logRecommendationImpression(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private static final buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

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
    instance-of v0, p2, Lq8/Me;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p1, p2

    .line 13
    check-cast p1, Lq8/Me;

    .line 14
    .line 15
    :cond_1
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object p2, p1, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 18
    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const v0, 0x7f0b000f

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    iput p0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 37
    .line 38
    iget-object p0, p1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method private static final buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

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
    instance-of v0, p4, Lq8/Me;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p4, Lq8/Me;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p4, p3

    .line 16
    :goto_1
    if-eqz p4, :cond_8

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x5

    .line 25
    if-eq p5, v0, :cond_3

    .line 26
    .line 27
    const/4 p3, 0x6

    .line 28
    if-eq p5, p3, :cond_2

    .line 29
    .line 30
    goto :goto_5

    .line 31
    :cond_2
    iget-object p1, p1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 32
    .line 33
    if-eqz p1, :cond_8

    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p1, p0, p2}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    iget-object p5, p1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 44
    .line 45
    if-eqz p5, :cond_4

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p5, p0, v0}, LN8/d;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)LN8/c;

    .line 52
    .line 53
    .line 54
    move-result-object p5

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    move-object p5, p3

    .line 57
    :goto_2
    if-nez p5, :cond_7

    .line 58
    .line 59
    const p5, 0x7f0a0786

    .line 60
    .line 61
    .line 62
    iget-object v0, p4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 63
    .line 64
    invoke-virtual {v0, p5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p5

    .line 68
    instance-of v0, p5, Ljava/lang/Integer;

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    move-object p3, p5

    .line 73
    check-cast p3, Ljava/lang/Integer;

    .line 74
    .line 75
    :cond_5
    if-eqz p3, :cond_6

    .line 76
    .line 77
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    :goto_3
    move v2, p3

    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/4 p3, -0x1

    .line 84
    goto :goto_3

    .line 85
    :goto_4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const-string v3, "ShelfItem"

    .line 90
    .line 91
    const/4 v5, 0x0

    .line 92
    iget-object v1, p4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 93
    .line 94
    const/16 v6, 0x60

    .line 95
    .line 96
    move-object v0, p0

    .line 97
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    iget-object p1, p1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 102
    .line 103
    if-eqz p1, :cond_8

    .line 104
    .line 105
    invoke-virtual {p0}, LN8/c$b;->a()LN8/c;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p1, p0, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_7
    invoke-virtual {p5}, LN8/c;->a()V

    .line 118
    .line 119
    .line 120
    :cond_8
    :goto_5
    return-void
.end method

.method private final buildConcertTooltip(Lcom/apple/android/music/mediaapi/models/Recommendation;ZILN8/c$b;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f07013a

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    int-to-float v0, v0

    .line 15
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getConcertTooltipConfig(Lcom/apple/android/music/mediaapi/models/Recommendation;)Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v2, Lcom/apple/android/music/O;

    .line 23
    .line 24
    invoke-direct {v2}, Lcom/apple/android/music/O;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v3, "concert_tooltip_item"

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 33
    .line 34
    .line 35
    iget-object v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;->b:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v3, v2, Lcom/apple/android/music/O;->y:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 40
    .line 41
    .line 42
    iget-object v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;->c:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v3, v2, Lcom/apple/android/music/O;->H:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 47
    .line 48
    .line 49
    iget-object v1, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;->d:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v1, v2, Lcom/apple/android/music/O;->L:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 54
    .line 55
    const v3, 0x7f0603f2

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v3}, Landroid/content/Context;->getColor(I)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 67
    .line 68
    .line 69
    iput-object v1, v2, Lcom/apple/android/music/O;->x:Ljava/lang/Integer;

    .line 70
    .line 71
    xor-int/lit8 v1, p2, 0x1

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 74
    .line 75
    .line 76
    iput-boolean v1, v2, Lcom/apple/android/music/O;->M:Z

    .line 77
    .line 78
    if-eqz p2, :cond_1

    .line 79
    .line 80
    const/4 p2, 0x0

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    const p2, 0x7f0804fa

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 86
    .line 87
    .line 88
    iput p2, v2, Lcom/apple/android/music/O;->Q:I

    .line 89
    .line 90
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 91
    .line 92
    .line 93
    iput v0, v2, Lcom/apple/android/music/O;->l:F

    .line 94
    .line 95
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$o;

    .line 96
    .line 97
    invoke-direct {p2, p0, p1, p3, p4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$o;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 101
    .line 102
    .line 103
    iput-object p2, v2, Lcom/apple/android/music/O;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$o;

    .line 104
    .line 105
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method private final buildFriendsUpsell(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
    .locals 7

    .line 1
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    sget-object v2, Lja/T0;->d:LO2/e$a;

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$p;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$p;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p3, v0}, Lcom/apple/android/music/common/R0;->l(Lcom/apple/android/music/common/R0$a;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-string v1, "contents"

    .line 36
    .line 37
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    move-object v2, v0

    .line 62
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    if-eqz v2, :cond_0

    .line 65
    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_0

    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/K1;

    .line 73
    .line 74
    invoke-direct {v0}, Lcom/apple/android/music/K1;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    new-instance v4, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v5, "recommendation:"

    .line 88
    .line 89
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v1, ":relationship:"

    .line 96
    .line 97
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 115
    .line 116
    .line 117
    iput-object v1, v0, Lcom/apple/android/music/K1;->x:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 124
    .line 125
    .line 126
    iput-object v1, v0, Lcom/apple/android/music/K1;->y:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 133
    .line 134
    .line 135
    iput-object v1, v0, Lcom/apple/android/music/K1;->H:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAction()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 142
    .line 143
    .line 144
    iput-object v1, v0, Lcom/apple/android/music/K1;->L:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 155
    .line 156
    .line 157
    iput-object v1, v0, Lcom/apple/android/music/K1;->M:Ljava/lang/Integer;

    .line 158
    .line 159
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;

    .line 160
    .line 161
    move-object v5, p0

    .line 162
    move-object v4, p1

    .line 163
    move v3, p2

    .line 164
    move-object v6, p3

    .line 165
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 169
    .line 170
    .line 171
    iput-object v1, v0, Lcom/apple/android/music/K1;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;

    .line 172
    .line 173
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$r;

    .line 174
    .line 175
    invoke-direct {p0, v2, v5, v4, v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$r;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 179
    .line 180
    .line 181
    iput-object p0, v0, Lcom/apple/android/music/K1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$r;

    .line 182
    .line 183
    invoke-interface {v5, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 184
    .line 185
    .line 186
    :cond_0
    return-void
.end method

.method private final buildInContentConcertTooltip(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;Lj8/B;)V
    .locals 8

    .line 1
    invoke-static {}, Lj8/w;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p4, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p4, 0x0

    .line 13
    :goto_0
    sget-object v0, Lja/r;->q:Ljava/lang/Boolean;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    sget-object v1, Lja/r;->a:Lja/r;

    .line 23
    .line 24
    monitor-enter v1

    .line 25
    :try_start_0
    sget-object v0, Lja/r;->q:Ljava/lang/Boolean;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    monitor-exit v1

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p0, v0

    .line 37
    goto :goto_2

    .line 38
    :cond_3
    :try_start_1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 39
    .line 40
    sget-object v0, LXj/b;->b:LXj/b;

    .line 41
    .line 42
    new-instance v2, Lja/t;

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    const/4 v4, 0x0

    .line 46
    invoke-direct {v2, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v0, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    sput-object v0, Lja/r;->q:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    monitor-exit v1

    .line 62
    move v0, v2

    .line 63
    :goto_1
    if-nez p4, :cond_4

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    const/16 v6, 0xc

    .line 69
    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    move-object v1, p0

    .line 74
    move-object v2, p1

    .line 75
    move-object v3, p3

    .line 76
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-direct {v1, v2, p4, p2, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildConcertTooltip(Lcom/apple/android/music/mediaapi/models/Recommendation;ZILN8/c$b;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :goto_2
    monitor-exit v1

    .line 85
    throw p0
.end method

.method private static final buildModels$lambda$22$lambda$17(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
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

.method private static final buildModels$lambda$22$lambda$21(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V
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

.method private final buildPowerSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z
    .locals 50
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;I",
            "Lcom/apple/android/music/common/S0;",
            "ZZ)Z"
        }
    .end annotation

    const/4 v14, 0x1

    .line 1
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->hasExplanations(Lcom/apple/android/music/mediaapi/models/Recommendation;)Z

    move-result v15

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p5

    .line 2
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;

    move-result-object v4

    move-object v1, v0

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_53

    const-string v2, "contents"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v0, :cond_53

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v7

    if-eqz v7, :cond_53

    .line 4
    new-instance v8, Lcom/apple/android/music/listennow/ListenNowEpoxyController$F;

    invoke-direct {v8, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$F;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 5
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v9, "recommendation:"

    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ":carousel"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 6
    invoke-virtual {v8, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 7
    iget v0, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->POWER_SWOOSH_ITEMS_ON_SCREEN:I

    int-to-float v0, v0

    invoke-virtual {v8, v0}, Lc8/a;->G(F)Lc8/a;

    .line 8
    iget-object v0, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 9
    iget v2, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    sub-int/2addr v0, v2

    iget v2, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->peek:I

    sub-int/2addr v0, v2

    iget v2, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    iget v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    mul-int/2addr v3, v2

    sub-int/2addr v0, v3

    int-to-float v0, v0

    int-to-float v2, v2

    div-float/2addr v0, v2

    invoke-static {v0}, Lqi/a;->b(F)I

    move-result v0

    .line 10
    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    .line 11
    iget-object v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f070533

    invoke-virtual {v3, v5, v2, v14}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 12
    invoke-virtual {v2}, Landroid/util/TypedValue;->getFloat()F

    move-result v2

    .line 13
    new-instance v3, Landroid/util/TypedValue;

    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 14
    iget-object v5, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f070532

    invoke-virtual {v5, v6, v3, v14}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 15
    invoke-virtual {v3}, Landroid/util/TypedValue;->getFloat()F

    move-result v3

    .line 16
    iget v5, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->peek:I

    int-to-float v5, v5

    int-to-float v0, v0

    mul-float/2addr v0, v2

    add-float/2addr v0, v5

    iget v2, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    int-to-float v2, v2

    mul-float/2addr v2, v3

    add-float/2addr v2, v0

    .line 17
    invoke-static {v2}, Lqi/a;->b(F)I

    move-result v0

    invoke-virtual {v8, v0}, Lc8/a;->L(I)Lc8/a;

    .line 18
    new-instance v17, Lcom/airbnb/epoxy/Carousel$b;

    .line 19
    iget v0, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 20
    iget-object v2, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f070531

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v19

    .line 21
    iget v2, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 22
    iget-object v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f070530

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v21

    .line 23
    iget v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    move/from16 v18, v0

    move/from16 v20, v2

    move/from16 v22, v3

    .line 24
    invoke-direct/range {v17 .. v22}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    move-object/from16 v0, v17

    .line 25
    invoke-virtual {v8, v0}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 27
    iget-object v0, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 28
    const-string v2, "registry"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    new-instance v5, Lc8/b;

    invoke-direct {v5, v0}, Lc8/b;-><init>(Lc8/c;)V

    const/16 v0, 0x14

    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 31
    iput-object v0, v5, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 32
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;

    move-object/from16 v2, p1

    move/from16 v3, p4

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;)V

    move-object v3, v2

    invoke-virtual {v8, v0}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 33
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$v;

    invoke-direct {v0, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$v;-><init>(Lc8/b;)V

    invoke-virtual {v8, v0}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 34
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;

    move/from16 v2, p4

    invoke-direct {v0, v1, v3, v2, v4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    invoke-virtual {v8, v0}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 35
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 36
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 37
    array-length v2, v7

    const/4 v4, 0x0

    const/16 v17, 0x0

    :goto_0
    if-ge v4, v2, :cond_52

    aget-object v5, v7, v4

    .line 38
    iget-object v6, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialBadging:LXa/b;

    move-object/from16 v13, p2

    invoke-virtual {v6, v5, v13}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    move-result-object v6

    move-object/from16 v10, p3

    .line 39
    invoke-direct {v1, v5, v10}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->checkForLiveEvent(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;

    move-result-object v20

    .line 40
    invoke-virtual/range {v20 .. v20}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v21

    const/16 v22, 0x10

    move-object/from16 v11, v21

    check-cast v11, Ljava/lang/Boolean;

    move-object/from16 v21, v7

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 41
    invoke-virtual/range {v20 .. v20}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v14, v20

    check-cast v14, Ljava/lang/String;

    .line 42
    new-instance v12, Lkotlin/jvm/internal/F;

    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    move-object/from16 v24, v8

    .line 43
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialCard()Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    move-result-object v8

    move-object/from16 p4, v0

    .line 44
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->TALL_3x4:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 45
    invoke-virtual {v5, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z

    move-result v25

    if-nez v25, :cond_1

    move/from16 v25, v2

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v2

    invoke-virtual {v5, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    goto :goto_2

    :cond_1
    move/from16 v25, v2

    :goto_1
    const/4 v2, 0x1

    .line 46
    :goto_2
    const-string v10, ":relationship:"

    const/16 v26, -0x1

    if-nez v8, :cond_2

    if-eqz v2, :cond_3

    :cond_2
    move/from16 v28, v4

    move-object v2, v6

    move/from16 v16, v7

    move-object v6, v9

    move-object v9, v10

    move v13, v15

    const/4 v10, 0x0

    const/4 v15, 0x4

    const/16 v20, 0x8

    move-object/from16 v7, p4

    goto/16 :goto_1c

    .line 47
    :cond_3
    invoke-static {v5}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v0

    if-eqz v0, :cond_5

    if-eqz p6, :cond_4

    goto :goto_3

    :cond_4
    move-object/from16 v11, p4

    move/from16 v28, v4

    move-object/from16 v45, v9

    move v13, v15

    move-object/from16 v10, v24

    const/4 v12, 0x0

    const/16 v17, 0x1

    const/16 v20, 0x8

    goto/16 :goto_3a

    .line 48
    :cond_5
    :goto_3
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    if-eqz v0, :cond_28

    .line 49
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isVideo()Z

    move-result v0

    if-nez v0, :cond_28

    .line 50
    instance-of v0, v5, Lcom/apple/android/music/mediaapi/models/Playlist;

    if-eqz v0, :cond_6

    move-object v2, v5

    check-cast v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-direct {v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinTitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    move-result-object v2

    goto :goto_4

    :cond_6
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v2

    :goto_4
    if-eqz v0, :cond_7

    .line 51
    move-object v8, v5

    check-cast v8, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-direct {v1, v8}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinSubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    move-result-object v8

    goto :goto_5

    :cond_7
    invoke-direct {v1, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getPowerSwooshSubtitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v8

    :goto_5
    if-eqz v0, :cond_8

    .line 52
    move-object v0, v5

    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-direct {v1, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinDescription(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    move-result-object v0

    goto :goto_6

    :cond_8
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getDescription()Ljava/lang/String;

    move-result-object v0

    .line 53
    :goto_6
    filled-new-array {v8, v0}, [Ljava/lang/String;

    move-result-object v27

    new-instance v11, LK/a0;

    const/16 v13, 0x8

    invoke-direct {v11, v13}, LK/a0;-><init>(I)V

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-string v28, " "

    const/16 v32, 0x1e

    move-object/from16 v31, v11

    invoke-static/range {v27 .. v32}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    move-result-object v11

    .line 54
    sget-object v13, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->SQUARE_1x1:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 55
    invoke-virtual {v5, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    move-result-object v27

    if-eqz p7, :cond_9

    if-eqz v27, :cond_9

    .line 56
    invoke-virtual/range {v27 .. v27}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    move-result-object v28

    move-object/from16 v3, v28

    move/from16 v28, v4

    goto :goto_7

    .line 57
    :cond_9
    invoke-virtual {v5, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z

    move-result v28

    if-eqz v28, :cond_a

    .line 58
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v3

    move/from16 v28, v4

    const/4 v4, 0x1

    invoke-virtual {v5, v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    move-result-object v3

    goto :goto_7

    :cond_a
    move/from16 v28, v4

    .line 59
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v3

    .line 60
    :goto_7
    new-instance v4, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {v4}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    if-eqz v3, :cond_b

    .line 61
    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 62
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object/from16 v30, v0

    move-object/from16 v31, v6

    move-object/from16 v29, v11

    goto :goto_9

    .line 63
    :cond_b
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_d

    .line 64
    iget-object v3, v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLocalMLArtworkURLCache()Ljava/util/Map;

    move-result-object v3

    move-object/from16 v29, v11

    new-instance v11, Lkotlin/Pair;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v30

    move-object/from16 v31, v6

    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    move-object/from16 v30, v0

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    invoke-direct {v11, v6, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v3, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v33, v0

    check-cast v33, [Ljava/lang/String;

    .line 65
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    if-eqz v33, :cond_c

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v38, 0x3f

    invoke-static/range {v33 .. v38}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    :cond_c
    move-object/from16 v0, v33

    if-eqz v0, :cond_e

    .line 66
    invoke-virtual {v4, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    goto :goto_8

    :cond_d
    move-object/from16 v30, v0

    move-object/from16 v31, v6

    move-object/from16 v29, v11

    .line 67
    :cond_e
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    :goto_9
    invoke-direct {v1, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->createMLArtworkObserver(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;

    move-result-object v0

    if-eqz p7, :cond_f

    if-eqz v27, :cond_f

    .line 69
    invoke-virtual/range {v27 .. v27}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    move-result-object v3

    goto :goto_a

    .line 70
    :cond_f
    invoke-virtual {v5, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z

    move-result v3

    if-eqz v3, :cond_10

    .line 71
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v3

    const/4 v6, 0x1

    invoke-virtual {v5, v3, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    move-result-object v3

    goto :goto_a

    .line 72
    :cond_10
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    move-result-object v3

    .line 73
    :goto_a
    sget-object v6, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 74
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v3, :cond_11

    .line 75
    invoke-static/range {v26 .. v26}, Lcom/apple/android/music/utils/F;->g(I)Ljava/lang/String;

    move-result-object v6

    goto :goto_b

    :cond_11
    move-object v6, v3

    .line 76
    :goto_b
    const-string v11, "#"

    const-string v13, ""

    invoke-static {v6, v11, v13}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 77
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v13

    move-object/from16 v32, v0

    const/4 v0, 0x3

    move-object/from16 v33, v8

    if-ne v13, v0, :cond_13

    .line 78
    new-instance v13, Ljava/util/ArrayList;

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v0

    invoke-direct {v13, v0}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v0, 0x0

    .line 79
    :goto_c
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v8

    if-ge v0, v8, :cond_12

    invoke-virtual {v11, v0}, Ljava/lang/String;->charAt(I)C

    move-result v8

    move/from16 v34, v0

    .line 80
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 81
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v23, 0x1

    add-int/lit8 v0, v34, 0x1

    goto :goto_c

    :cond_12
    const/16 v37, 0x0

    const/16 v39, 0x3e

    .line 82
    const-string v35, ""

    const/16 v36, 0x0

    const/16 v38, 0x0

    move-object/from16 v34, v13

    invoke-static/range {v34 .. v39}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    move-result-object v11

    const/4 v8, 0x6

    goto :goto_d

    .line 83
    :cond_13
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v8, 0x6

    if-le v0, v8, :cond_14

    .line 84
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v8

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v13

    invoke-virtual {v11, v0, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    const-string v0, "substring(...)"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    :cond_14
    :goto_d
    invoke-static/range {v22 .. v22}, LGj/a;->h(I)V

    move/from16 v0, v22

    invoke-static {v11, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v11

    .line 86
    new-instance v13, Lcom/apple/android/music/utils/F$e;

    shr-int/lit8 v0, v11, 0x10

    const/16 v8, 0xff

    and-int/2addr v0, v8

    move-object/from16 v34, v14

    const/16 v20, 0x8

    shr-int/lit8 v14, v11, 0x8

    and-int/2addr v14, v8

    and-int/2addr v11, v8

    invoke-direct {v13, v0, v14, v11}, Lcom/apple/android/music/utils/F$e;-><init>(III)V

    int-to-float v0, v0

    const/high16 v35, 0x437f0000    # 255.0f

    div-float v0, v0, v35

    int-to-float v14, v14

    div-float v14, v14, v35

    int-to-float v11, v11

    div-float v11, v11, v35

    const v36, 0x3d20e411    # 0.03928f

    cmpg-float v37, v0, v36

    const v8, 0x4019999a    # 2.4f

    const v40, 0x3d6147ae    # 0.055f

    const v41, 0x414eb852    # 12.92f

    if-gtz v37, :cond_15

    div-float v37, v0, v41

    move-object/from16 v43, v3

    move-object/from16 v42, v4

    move-object/from16 v45, v9

    move/from16 v44, v15

    move/from16 v3, v37

    move/from16 v37, v0

    move v0, v14

    goto :goto_e

    :cond_15
    move/from16 v37, v0

    add-float v0, v37, v40

    move-object/from16 v43, v3

    move-object/from16 v42, v4

    float-to-double v3, v0

    move v0, v14

    move/from16 v44, v15

    float-to-double v14, v8

    .line 87
    invoke-static {v3, v4, v14, v15}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    double-to-float v3, v3

    move-object/from16 v45, v9

    const v4, 0x3f870a3d    # 1.055f

    float-to-double v8, v4

    invoke-static {v8, v9, v14, v15}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v8

    double-to-float v4, v8

    div-float/2addr v3, v4

    :goto_e
    cmpg-float v4, v0, v36

    if-gtz v4, :cond_16

    div-float v14, v0, v41

    move v9, v3

    goto :goto_f

    :cond_16
    add-float v14, v0, v40

    float-to-double v8, v14

    const v4, 0x4019999a    # 2.4f

    float-to-double v14, v4

    .line 88
    invoke-static {v8, v9, v14, v15}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v8

    double-to-float v4, v8

    move v9, v3

    move/from16 v47, v4

    const v8, 0x3f870a3d    # 1.055f

    float-to-double v3, v8

    invoke-static {v3, v4, v14, v15}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    double-to-float v3, v3

    div-float v14, v47, v3

    :goto_f
    cmpg-float v3, v11, v36

    if-gtz v3, :cond_17

    div-float v3, v11, v41

    move v15, v9

    goto :goto_10

    :cond_17
    add-float v3, v11, v40

    float-to-double v3, v3

    move v15, v9

    const v8, 0x4019999a    # 2.4f

    float-to-double v8, v8

    .line 89
    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    double-to-float v3, v3

    move/from16 v36, v3

    const v4, 0x3f870a3d    # 1.055f

    float-to-double v3, v4

    invoke-static {v3, v4, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    double-to-float v3, v3

    div-float v3, v36, v3

    :goto_10
    const v4, 0x3e59b3d0    # 0.2126f

    mul-float/2addr v4, v15

    const v8, 0x3f371759    # 0.7152f

    mul-float/2addr v14, v8

    add-float/2addr v14, v4

    const v4, 0x3d93dd98    # 0.0722f

    mul-float/2addr v3, v4

    add-float/2addr v3, v14

    const v4, 0x3d4ccccd    # 0.05f

    add-float/2addr v3, v4

    const v4, 0x3f866666    # 1.05f

    div-float/2addr v4, v3

    .line 90
    new-instance v3, LI/J0;

    const/4 v8, 0x4

    invoke-direct {v3, v8}, LI/J0;-><init>(I)V

    .line 91
    invoke-static/range {v37 .. v37}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LI/J0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    .line 92
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LI/J0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    .line 93
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v3, v9}, LI/J0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const v9, 0x3ed32d7c

    mul-float/2addr v9, v8

    const v11, 0x3eb71437

    mul-float/2addr v11, v0

    add-float/2addr v11, v9

    const v9, 0x3e38c49c

    mul-float/2addr v9, v3

    add-float/2addr v9, v11

    const v11, 0x3e59c6ed

    mul-float/2addr v11, v8

    const v14, 0x3f371437

    mul-float/2addr v14, v0

    add-float/2addr v14, v11

    const v11, 0x3d93d07d

    mul-float/2addr v11, v3

    add-float/2addr v11, v14

    const v14, 0x3c9e6221

    mul-float/2addr v8, v14

    const v14, 0x3df41aef

    mul-float/2addr v0, v14

    add-float/2addr v0, v8

    const v8, 0x3f734721

    mul-float/2addr v3, v8

    add-float/2addr v3, v0

    const v0, 0x3f735200

    div-float/2addr v9, v0

    const/high16 v8, 0x3f800000    # 1.0f

    div-float/2addr v11, v8

    const v14, 0x3f8b5ec8    # 1.08883f

    div-float/2addr v3, v14

    .line 94
    new-instance v15, LO4/x;

    move/from16 v36, v0

    const/4 v0, 0x7

    invoke-direct {v15, v0}, LO4/x;-><init>(I)V

    .line 95
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v15, v0}, LO4/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    .line 96
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v15, v9}, LO4/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    .line 97
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v15, v3}, LO4/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const/16 v11, 0x74

    int-to-float v11, v11

    mul-float v15, v11, v9

    move/from16 v22, v8

    move/from16 v37, v14

    const/16 v14, 0x10

    int-to-float v8, v14

    sub-float/2addr v15, v8

    const/16 v14, 0x1f4

    int-to-float v14, v14

    sub-float/2addr v0, v9

    mul-float/2addr v0, v14

    move/from16 v40, v3

    move/from16 v41, v4

    const/16 v3, 0xc8

    int-to-float v4, v3

    sub-float v9, v9, v40

    mul-float/2addr v9, v4

    mul-float v3, v0, v0

    mul-float v40, v9, v9

    add-float v3, v40, v3

    move/from16 v40, v4

    float-to-double v3, v3

    .line 98
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v3

    double-to-float v3, v3

    move v4, v8

    float-to-double v8, v9

    move-object/from16 v46, v10

    move/from16 v47, v11

    float-to-double v10, v0

    .line 99
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v8

    double-to-float v0, v8

    const v8, 0x42652ee0

    mul-float/2addr v0, v8

    const/4 v8, 0x0

    cmpg-float v9, v0, v8

    if-gez v9, :cond_18

    const/16 v9, 0x168

    int-to-float v9, v9

    add-float/2addr v0, v9

    .line 100
    :cond_18
    new-instance v9, Lcom/apple/android/music/utils/F$c;

    invoke-direct {v9, v0, v3, v15}, Lcom/apple/android/music/utils/F$c;-><init>(FFF)V

    const/4 v10, 0x3

    int-to-float v11, v10

    cmpl-float v10, v41, v11

    if-ltz v10, :cond_19

    .line 101
    new-instance v0, Lcom/apple/android/music/utils/F$a;

    .line 102
    new-instance v3, Lcom/apple/android/music/utils/F$b;

    invoke-direct {v3, v6, v13, v9}, Lcom/apple/android/music/utils/F$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/utils/F$e;Lcom/apple/android/music/utils/F$c;)V

    const/4 v4, 0x0

    .line 103
    invoke-direct {v0, v3, v4}, Lcom/apple/android/music/utils/F$a;-><init>(Lcom/apple/android/music/utils/F$b;Lcom/apple/android/music/utils/F$b;)V

    const/4 v15, 0x4

    goto/16 :goto_16

    .line 104
    :cond_19
    new-instance v10, Lcom/apple/android/music/utils/F$c;

    const/16 v11, 0x41

    int-to-float v11, v11

    div-float v15, v11, v15

    mul-float/2addr v15, v3

    invoke-direct {v10, v0, v15, v11}, Lcom/apple/android/music/utils/F$c;-><init>(FFF)V

    const v3, 0x40490fdb    # (float)Math.PI

    mul-float/2addr v0, v3

    const/16 v3, 0xb4

    int-to-float v3, v3

    div-float/2addr v0, v3

    move-object/from16 v41, v9

    float-to-double v8, v0

    move v0, v4

    .line 105
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    double-to-float v3, v3

    mul-float/2addr v3, v15

    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    double-to-float v4, v8

    mul-float/2addr v15, v4

    add-float/2addr v11, v0

    div-float v11, v11, v47

    div-float/2addr v3, v14

    add-float/2addr v3, v11

    div-float v15, v15, v40

    sub-float v0, v11, v15

    .line 106
    new-instance v4, LCc/a;

    const/16 v8, 0xa

    invoke-direct {v4, v8}, LCc/a;-><init>(I)V

    .line 107
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v4, v3}, LCc/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    mul-float v3, v3, v36

    .line 108
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v4, v8}, LCc/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    mul-float v8, v8, v22

    .line 109
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v4, v0}, LCc/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    mul-float v0, v0, v37

    new-instance v4, Lcom/apple/android/music/player2/A0;

    const/4 v9, 0x2

    invoke-direct {v4, v9}, Lcom/apple/android/music/player2/A0;-><init>(I)V

    const v9, 0x404f639a

    mul-float/2addr v9, v3

    const v11, -0x403b3f0c

    mul-float/2addr v11, v8

    add-float/2addr v11, v9

    const v9, -0x4100c07e

    mul-float/2addr v9, v0

    add-float/2addr v9, v11

    .line 110
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v4, v9}, Lcom/apple/android/music/player2/A0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    const v11, -0x4087de2f

    mul-float/2addr v11, v3

    const v14, 0x3ff0211f

    mul-float/2addr v14, v8

    add-float/2addr v14, v11

    const v11, 0x3d2a36a0    # 0.041556f

    mul-float/2addr v11, v0

    add-float/2addr v11, v14

    .line 111
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v4, v11}, Lcom/apple/android/music/player2/A0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    const v14, 0x3d63ea55

    mul-float/2addr v3, v14

    const v14, -0x41af13d6

    mul-float/2addr v8, v14

    add-float/2addr v8, v3

    const v3, 0x3f875328

    mul-float/2addr v0, v3

    add-float/2addr v0, v8

    .line 112
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v4, v0}, Lcom/apple/android/music/player2/A0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/4 v3, 0x0

    .line 113
    invoke-static {v3, v9}, Ljava/lang/Math;->max(FF)F

    move-result v4

    move/from16 v8, v22

    invoke-static {v4, v8}, Ljava/lang/Math;->min(FF)F

    move-result v4

    const/16 v9, 0xff

    int-to-float v9, v9

    mul-float/2addr v4, v9

    invoke-static {v4}, Lqi/a;->b(F)I

    move-result v4

    .line 114
    invoke-static {v3, v11}, Ljava/lang/Math;->max(FF)F

    move-result v11

    invoke-static {v11, v8}, Ljava/lang/Math;->min(FF)F

    move-result v11

    mul-float/2addr v11, v9

    invoke-static {v11}, Lqi/a;->b(F)I

    move-result v11

    .line 115
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-static {v0, v8}, Ljava/lang/Math;->min(FF)F

    move-result v0

    mul-float/2addr v0, v9

    invoke-static {v0}, Lqi/a;->b(F)I

    move-result v0

    int-to-float v4, v4

    div-float v4, v4, v35

    int-to-float v8, v11

    div-float v8, v8, v35

    int-to-float v0, v0

    div-float v0, v0, v35

    .line 116
    invoke-static {v8, v0}, Ljava/lang/Math;->max(FF)F

    move-result v11

    invoke-static {v4, v11}, Ljava/lang/Math;->max(FF)F

    move-result v11

    .line 117
    invoke-static {v8, v0}, Ljava/lang/Math;->min(FF)F

    move-result v14

    invoke-static {v4, v14}, Ljava/lang/Math;->min(FF)F

    move-result v14

    add-float v15, v11, v14

    move/from16 v22, v0

    const/4 v3, 0x2

    int-to-float v0, v3

    div-float v3, v15, v0

    cmpg-float v35, v11, v14

    const/high16 v36, 0x42700000    # 60.0f

    if-nez v35, :cond_1a

    const/4 v4, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x4

    goto :goto_14

    :cond_1a
    sub-float v35, v11, v14

    const/high16 v37, 0x3f000000    # 0.5f

    cmpl-float v37, v3, v37

    if-lez v37, :cond_1b

    sub-float v15, v0, v11

    sub-float/2addr v15, v14

    :cond_1b
    div-float v14, v35, v15

    cmpg-float v15, v11, v4

    if-nez v15, :cond_1d

    sub-float v4, v8, v22

    div-float v4, v4, v35

    cmpg-float v8, v8, v22

    if-gez v8, :cond_1c

    const/4 v8, 0x6

    goto :goto_11

    :cond_1c
    const/4 v8, 0x0

    :goto_11
    int-to-float v8, v8

    add-float/2addr v4, v8

    :goto_12
    const/4 v15, 0x4

    goto :goto_13

    :cond_1d
    cmpg-float v11, v11, v8

    if-nez v11, :cond_1e

    sub-float v4, v22, v4

    div-float v4, v4, v35

    add-float/2addr v4, v0

    goto :goto_12

    :cond_1e
    sub-float/2addr v4, v8

    div-float v4, v4, v35

    const/4 v15, 0x4

    int-to-float v8, v15

    add-float/2addr v4, v8

    :goto_13
    mul-float v4, v4, v36

    :goto_14
    const/high16 v8, 0x42c80000    # 100.0f

    mul-float/2addr v14, v8

    mul-float/2addr v3, v8

    const/high16 v11, 0x3fc00000    # 1.5f

    mul-float/2addr v14, v11

    .line 118
    invoke-static {v14, v8}, Ljava/lang/Math;->min(FF)F

    move-result v11

    div-float/2addr v11, v8

    div-float/2addr v3, v8

    const/4 v8, 0x1

    int-to-float v14, v8

    mul-float v8, v0, v3

    sub-float/2addr v8, v14

    .line 119
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v8

    sub-float v8, v14, v8

    mul-float/2addr v8, v11

    const/16 v11, 0x3c

    int-to-float v11, v11

    div-float v11, v4, v11

    rem-float/2addr v11, v0

    sub-float/2addr v11, v14

    .line 120
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    move-result v11

    sub-float/2addr v14, v11

    mul-float/2addr v14, v8

    div-float v0, v8, v0

    sub-float/2addr v3, v0

    cmpg-float v0, v4, v36

    if-gez v0, :cond_1f

    .line 121
    new-instance v0, Lai/u;

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    const/16 v48, 0x0

    invoke-static/range {v48 .. v48}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-direct {v0, v4, v8, v11}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_15

    :cond_1f
    const/16 v48, 0x0

    const/high16 v0, 0x42f00000    # 120.0f

    cmpg-float v0, v4, v0

    if-gez v0, :cond_20

    .line 122
    new-instance v0, Lai/u;

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-static/range {v48 .. v48}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-direct {v0, v4, v8, v11}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_15

    :cond_20
    const/high16 v0, 0x43340000    # 180.0f

    cmpg-float v0, v4, v0

    if-gez v0, :cond_21

    .line 123
    new-instance v0, Lai/u;

    invoke-static/range {v48 .. v48}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-direct {v0, v4, v8, v11}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_15

    :cond_21
    const/high16 v0, 0x43700000    # 240.0f

    cmpg-float v0, v4, v0

    if-gez v0, :cond_22

    .line 124
    new-instance v0, Lai/u;

    invoke-static/range {v48 .. v48}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-direct {v0, v4, v11, v8}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_15

    :cond_22
    const/high16 v0, 0x43960000    # 300.0f

    cmpg-float v0, v4, v0

    if-gez v0, :cond_23

    .line 125
    new-instance v0, Lai/u;

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static/range {v48 .. v48}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-direct {v0, v4, v11, v8}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_15

    .line 126
    :cond_23
    new-instance v0, Lai/u;

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static/range {v48 .. v48}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-direct {v0, v4, v8, v11}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    :goto_15
    iget-object v4, v0, Lai/u;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    iget-object v8, v0, Lai/u;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    iget-object v0, v0, Lai/u;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    .line 128
    new-instance v11, Lcom/apple/android/music/utils/F$e;

    add-float/2addr v4, v3

    mul-float/2addr v4, v9

    .line 129
    invoke-static {v4}, Lqi/a;->b(F)I

    move-result v4

    add-float/2addr v8, v3

    mul-float/2addr v8, v9

    .line 130
    invoke-static {v8}, Lqi/a;->b(F)I

    move-result v8

    add-float/2addr v0, v3

    mul-float/2addr v0, v9

    .line 131
    invoke-static {v0}, Lqi/a;->b(F)I

    move-result v0

    .line 132
    invoke-direct {v11, v4, v8, v0}, Lcom/apple/android/music/utils/F$e;-><init>(III)V

    .line 133
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v3, v4, v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v3, 0x3

    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const-string v3, "#%02X%02X%02X"

    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 134
    new-instance v3, Lcom/apple/android/music/utils/F$a;

    .line 135
    new-instance v4, Lcom/apple/android/music/utils/F$b;

    move-object/from16 v8, v41

    invoke-direct {v4, v6, v13, v8}, Lcom/apple/android/music/utils/F$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/utils/F$e;Lcom/apple/android/music/utils/F$c;)V

    .line 136
    new-instance v6, Lcom/apple/android/music/utils/F$b;

    invoke-direct {v6, v0, v11, v10}, Lcom/apple/android/music/utils/F$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/utils/F$e;Lcom/apple/android/music/utils/F$c;)V

    .line 137
    invoke-direct {v3, v4, v6}, Lcom/apple/android/music/utils/F$a;-><init>(Lcom/apple/android/music/utils/F$b;Lcom/apple/android/music/utils/F$b;)V

    move-object v0, v3

    .line 138
    :goto_16
    new-instance v10, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;

    invoke-direct {v10, v12, v1, v2, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$x;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 139
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    move-object/from16 v8, v45

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v9, v46

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 140
    invoke-virtual {v10, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 141
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    move/from16 v13, v44

    .line 142
    iput-boolean v13, v10, Lcom/apple/android/music/M0;->b0:Z

    .line 143
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    move-result-object v3

    .line 144
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 145
    iput-object v3, v10, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

    .line 146
    iget-object v3, v0, Lcom/apple/android/music/utils/F$a;->b:Lcom/apple/android/music/utils/F$b;

    if-eqz v3, :cond_24

    iget-object v0, v3, Lcom/apple/android/music/utils/F$b;->a:Ljava/lang/String;

    goto :goto_17

    .line 147
    :cond_24
    iget-object v0, v0, Lcom/apple/android/music/utils/F$a;->a:Lcom/apple/android/music/utils/F$b;

    iget-object v0, v0, Lcom/apple/android/music/utils/F$b;->a:Ljava/lang/String;

    .line 148
    :goto_17
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 149
    iput-object v0, v10, Lcom/apple/android/music/M0;->T:Ljava/lang/String;

    .line 150
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v3, v43

    .line 151
    iput-object v3, v10, Lcom/apple/android/music/M0;->U:Ljava/lang/String;

    .line 152
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 153
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 154
    iput-object v0, v10, Lcom/apple/android/music/M0;->a0:Ljava/lang/Integer;

    .line 155
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v6, v42

    .line 156
    iput-object v6, v10, Lcom/apple/android/music/M0;->L:Landroidx/lifecycle/MutableLiveData;

    if-eqz p7, :cond_25

    if-eqz v27, :cond_25

    .line 157
    invoke-virtual/range {v27 .. v27}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    move-result-object v0

    goto :goto_18

    :cond_25
    const/4 v0, 0x0

    .line 158
    :goto_18
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 159
    iput-object v0, v10, Lcom/apple/android/music/M0;->V:Ljava/lang/String;

    .line 160
    invoke-static {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v0

    .line 161
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 162
    iput-object v0, v10, Lcom/apple/android/music/M0;->M:Ljava/lang/String;

    .line 163
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_26

    const/4 v0, 0x1

    goto :goto_19

    :cond_26
    const/4 v0, 0x0

    .line 164
    :goto_19
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 165
    iput-boolean v0, v10, Lcom/apple/android/music/M0;->Q:Z

    .line 166
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 167
    iput-boolean v7, v10, Lcom/apple/android/music/M0;->c0:Z

    .line 168
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v14, v34

    .line 169
    iput-object v14, v10, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 170
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 171
    iput-object v2, v10, Lcom/apple/android/music/M0;->W:Ljava/lang/String;

    .line 172
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v0, v33

    .line 173
    iput-object v0, v10, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    if-eqz v30, :cond_27

    move-object/from16 v0, v30

    const/16 v3, 0xc8

    .line 174
    invoke-static {v3, v0}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1a

    :cond_27
    const/4 v0, 0x0

    .line 175
    :goto_1a
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 176
    iput-object v0, v10, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 177
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    move-result v0

    .line 178
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 179
    iput-boolean v0, v10, Lcom/apple/android/music/M0;->Z:Z

    .line 180
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v2, v31

    .line 181
    iput-object v2, v10, Lcom/apple/android/music/M0;->e0:Ljava/util/List;

    .line 182
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

    move-object/from16 v3, p1

    move-object/from16 v11, p4

    move-object v2, v1

    move-object v1, v5

    move-object/from16 v45, v8

    move-object/from16 v5, v27

    move-object/from16 v4, v29

    move-object/from16 v9, v32

    const/16 v16, 0x0

    move-object/from16 v8, p5

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Landroidx/lifecycle/MutableLiveData;ZLcom/apple/android/music/common/S0;Landroidx/lifecycle/K;)V

    move-object/from16 v49, v2

    move-object v2, v1

    move-object/from16 v1, v49

    .line 183
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 184
    iput-object v0, v10, Lcom/apple/android/music/M0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

    .line 185
    new-instance v0, LH6/b;

    const/4 v7, 0x5

    invoke-direct {v0, v9, v7, v6}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 186
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 187
    iput-object v0, v10, Lcom/apple/android/music/M0;->l:LH6/b;

    .line 188
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

    invoke-direct {v0, v2, v3, v4, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 189
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 190
    iput-object v0, v10, Lcom/apple/android/music/M0;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController$z;

    .line 191
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)V

    .line 192
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 193
    iput-object v0, v10, Lcom/apple/android/music/M0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$A;

    goto :goto_1b

    :cond_28
    move-object/from16 v11, p4

    move/from16 v28, v4

    move-object/from16 v45, v9

    move v13, v15

    const/4 v15, 0x4

    const/16 v16, 0x0

    const/16 v20, 0x8

    .line 194
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isVideo()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 195
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    :cond_29
    const/4 v10, 0x0

    :goto_1b
    move-object v12, v10

    move-object/from16 v10, v24

    goto/16 :goto_3a

    :goto_1c
    if-eqz v8, :cond_2a

    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v3

    invoke-virtual {v8, v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;

    move-result-object v3

    goto :goto_1d

    :cond_2a
    const/4 v3, 0x0

    :goto_1d
    if-eqz v8, :cond_2c

    .line 197
    invoke-virtual {v8, v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    move-result-object v4

    if-nez v4, :cond_2b

    goto :goto_1f

    :cond_2b
    :goto_1e
    move-object/from16 v19, v7

    move-object v7, v4

    goto :goto_20

    :cond_2c
    :goto_1f
    if-nez v3, :cond_2d

    .line 198
    invoke-virtual {v5, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    move-result-object v4

    goto :goto_1e

    :cond_2d
    move-object/from16 v19, v7

    const/4 v7, 0x0

    :goto_20
    if-eqz p7, :cond_2e

    if-eqz v7, :cond_2e

    .line 199
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    move-result-object v3

    goto :goto_21

    :cond_2e
    if-nez v3, :cond_2f

    .line 200
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v3

    invoke-virtual {v5, v3, v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    move-result-object v3

    :cond_2f
    :goto_21
    if-eqz p7, :cond_30

    if-eqz v7, :cond_30

    .line 201
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    move-result-object v4

    goto :goto_22

    :cond_30
    if-eqz v8, :cond_31

    .line 202
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v4

    invoke-virtual {v8, v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_32

    .line 203
    :cond_31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v4

    invoke-virtual {v5, v4, v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    move-result-object v4

    :cond_32
    :goto_22
    if-eqz p7, :cond_33

    if-eqz v7, :cond_33

    .line 204
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameTextGradient()[Ljava/lang/String;

    move-result-object v22

    move-object/from16 p4, v0

    move-object/from16 v31, v2

    move-object/from16 v15, v22

    goto :goto_24

    :cond_33
    if-eqz v8, :cond_35

    .line 205
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v15

    invoke-virtual {v8, v15}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkTextGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)[Ljava/lang/String;

    move-result-object v15

    if-nez v15, :cond_34

    goto :goto_23

    :cond_34
    move-object/from16 p4, v0

    move-object/from16 v31, v2

    goto :goto_24

    .line 206
    :cond_35
    :goto_23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v15

    move-object/from16 p4, v0

    move-object/from16 v31, v2

    const/4 v0, 0x0

    const/4 v2, 0x2

    invoke-static {v5, v15, v10, v2, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkTextGradient$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)[Ljava/lang/String;

    move-result-object v15

    :goto_24
    if-eqz v15, :cond_37

    .line 207
    invoke-static {v15}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_37

    .line 208
    sget-object v2, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/apple/android/music/utils/F;->h(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_36

    const/high16 v26, -0x1000000

    .line 209
    :cond_36
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object v15, v0

    goto :goto_25

    :cond_37
    const/4 v15, 0x0

    :goto_25
    if-eqz p7, :cond_3e

    if-eqz v7, :cond_3e

    .line 210
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    move-result-object v0

    if-eqz v0, :cond_3d

    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->getColor()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_39

    if-eqz v15, :cond_38

    .line 212
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    move-result-object v0

    goto :goto_26

    :cond_38
    const/4 v0, 0x0

    .line 213
    :cond_39
    :goto_26
    new-instance v2, Lkotlin/Pair;

    if-eqz v8, :cond_3a

    .line 214
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->hasGradient()Z

    move-result v26

    goto :goto_28

    :cond_3a
    if-eqz v0, :cond_3c

    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v26

    if-eqz v26, :cond_3b

    goto :goto_27

    :cond_3b
    const/16 v26, 0x1

    goto :goto_28

    :cond_3c
    :goto_27
    move/from16 v26, v10

    :goto_28
    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    .line 215
    invoke-direct {v2, v10, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_29
    move-object/from16 v18, v12

    const/4 v10, 0x0

    :goto_2a
    const/4 v12, 0x2

    goto/16 :goto_30

    .line 216
    :cond_3d
    new-instance v2, Lkotlin/Pair;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v10, 0x0

    invoke-direct {v2, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v18, v12

    goto :goto_2a

    :cond_3e
    if-eqz v8, :cond_42

    .line 217
    new-instance v2, Lkotlin/Pair;

    .line 218
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->hasGradient()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 219
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    move-result-object v10

    if-eqz v10, :cond_3f

    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->getColor()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_41

    :cond_3f
    if-eqz v15, :cond_40

    .line 220
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;

    move-result-object v10

    goto :goto_2b

    :cond_40
    const/4 v10, 0x0

    .line 221
    :cond_41
    :goto_2b
    invoke-direct {v2, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_29

    .line 222
    :cond_42
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v0

    move-object/from16 v18, v12

    const/4 v2, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x2

    invoke-static {v5, v0, v10, v12, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkGradient$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    move-result-object v0

    if-eqz v0, :cond_47

    .line 223
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->getColor()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_44

    if-eqz v15, :cond_43

    .line 224
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    move-result-object v0

    invoke-static {v5, v0, v10, v12, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2c

    :cond_43
    const/4 v0, 0x0

    .line 225
    :cond_44
    :goto_2c
    new-instance v2, Lkotlin/Pair;

    if-eqz v0, :cond_46

    .line 226
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_45

    goto :goto_2e

    :cond_45
    const/16 v23, 0x0

    :goto_2d
    const/4 v10, 0x1

    goto :goto_2f

    :cond_46
    :goto_2e
    const/16 v23, 0x1

    goto :goto_2d

    :goto_2f
    xor-int/lit8 v26, v23, 0x1

    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    .line 227
    invoke-direct {v2, v10, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v10, 0x0

    goto :goto_30

    .line 228
    :cond_47
    new-instance v2, Lkotlin/Pair;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v10, 0x0

    invoke-direct {v2, v0, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 229
    :goto_30
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 230
    instance-of v10, v5, Lcom/apple/android/music/mediaapi/models/Playlist;

    if-eqz v10, :cond_48

    move-object v12, v5

    check-cast v12, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-direct {v1, v12}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinTitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    move-result-object v12

    goto :goto_31

    :cond_48
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v12

    :goto_31
    move/from16 p4, v0

    if-eqz v10, :cond_49

    .line 231
    move-object v0, v5

    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-direct {v1, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinSubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    move-result-object v0

    goto :goto_32

    :cond_49
    invoke-direct {v1, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getPowerSwooshSubtitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v0

    :goto_32
    if-eqz v10, :cond_4a

    .line 232
    move-object v10, v5

    check-cast v10, Lcom/apple/android/music/mediaapi/models/Playlist;

    invoke-direct {v1, v10}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinDescription(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    move-result-object v10

    :goto_33
    move-object/from16 v29, v4

    move-object v4, v0

    goto :goto_34

    :cond_4a
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getDescription()Ljava/lang/String;

    move-result-object v10

    goto :goto_33

    .line 233
    :goto_34
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$B;

    move-object/from16 v34, v12

    move/from16 v12, p4

    move-object/from16 p4, v7

    move-object v7, v3

    move-object/from16 v3, v34

    move-object/from16 v34, v14

    move-object v14, v2

    move-object v2, v1

    move-object/from16 v1, v18

    move-object/from16 v18, v8

    move-object/from16 v8, v29

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$B;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    move-object v1, v5

    move-object v5, v3

    .line 234
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v29, v11

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 235
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 236
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 237
    iput-boolean v13, v0, Lcom/apple/android/music/N0;->Y:Z

    .line 238
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_4c

    if-eqz v18, :cond_4b

    .line 239
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    move-result-object v2

    goto :goto_35

    :cond_4b
    const/4 v2, 0x0

    .line 240
    :cond_4c
    :goto_35
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 241
    iput-object v2, v0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 242
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 243
    iput-object v8, v0, Lcom/apple/android/music/N0;->L:Ljava/lang/String;

    .line 244
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 245
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 246
    iput-object v2, v0, Lcom/apple/android/music/N0;->X:Ljava/lang/Integer;

    .line 247
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 248
    iput-object v7, v0, Lcom/apple/android/music/N0;->H:Ljava/lang/String;

    .line 249
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    if-eqz v2, :cond_4d

    goto :goto_36

    :cond_4d
    const/4 v2, 0x0

    :goto_36
    if-eqz v2, :cond_4e

    const/4 v8, 0x1

    .line 250
    invoke-static {v1, v8}, Lq8/W2;->O(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_37

    :cond_4e
    const/4 v2, 0x0

    .line 251
    :goto_37
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 252
    iput-object v2, v0, Lcom/apple/android/music/N0;->c0:Ljava/lang/Integer;

    if-eqz p7, :cond_4f

    if-eqz p4, :cond_4f

    .line 253
    invoke-virtual/range {p4 .. p4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    move-result-object v2

    goto :goto_38

    :cond_4f
    const/4 v2, 0x0

    .line 254
    :goto_38
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 255
    iput-object v2, v0, Lcom/apple/android/music/N0;->M:Ljava/lang/String;

    .line 256
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 257
    iput-object v5, v0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 258
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 259
    iput-object v4, v0, Lcom/apple/android/music/N0;->T:Ljava/lang/String;

    if-eqz v10, :cond_50

    const/16 v3, 0xc8

    .line 260
    invoke-static {v3, v10}, LGj/B;->q0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_39

    :cond_50
    const/4 v2, 0x0

    .line 261
    :goto_39
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 262
    iput-object v2, v0, Lcom/apple/android/music/N0;->U:Ljava/lang/String;

    .line 263
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    move-result v2

    .line 264
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 265
    iput-boolean v2, v0, Lcom/apple/android/music/N0;->V:Z

    .line 266
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 267
    iput-object v15, v0, Lcom/apple/android/music/N0;->W:Ljava/lang/Integer;

    .line 268
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 269
    iput-boolean v12, v0, Lcom/apple/android/music/N0;->Z:Z

    .line 270
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 271
    iput-object v14, v0, Lcom/apple/android/music/N0;->a0:Ljava/lang/String;

    .line 272
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v2, v29

    .line 273
    iput-object v2, v0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 274
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v14, v34

    .line 275
    iput-object v14, v0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 276
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    move-object/from16 v2, v31

    .line 277
    iput-object v2, v0, Lcom/apple/android/music/N0;->e0:Ljava/util/List;

    move-object v2, v0

    .line 278
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

    move-object/from16 v3, p1

    move-object/from16 v7, p4

    move-object/from16 v9, p5

    move-object v12, v2

    move-object/from16 v45, v6

    move/from16 v8, v16

    move-object/from16 v11, v19

    move-object/from16 v10, v24

    move-object/from16 v2, p0

    move-object v6, v4

    move-object/from16 v4, v18

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;ZLcom/apple/android/music/common/S0;)V

    .line 279
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 280
    iput-object v0, v12, Lcom/apple/android/music/N0;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

    .line 281
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    move-object/from16 v2, p1

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move-object/from16 v6, p0

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    move-object v6, v5

    move-object v5, v4

    move-object v4, v3

    .line 282
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 283
    iput-object v0, v12, Lcom/apple/android/music/N0;->x:Lcom/apple/android/music/listennow/ListenNowEpoxyController$D;

    .line 284
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

    move-object/from16 v3, p1

    move-object v2, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)V

    .line 285
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 286
    iput-object v0, v12, Lcom/apple/android/music/N0;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$E;

    :goto_3a
    if-eqz v12, :cond_51

    .line 287
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_51
    const/16 v23, 0x1

    add-int/lit8 v4, v28, 0x1

    move-object/from16 v3, p1

    move-object v8, v10

    move-object v0, v11

    move v15, v13

    move-object/from16 v7, v21

    move/from16 v14, v23

    move/from16 v2, v25

    move-object/from16 v9, v45

    goto/16 :goto_0

    :cond_52
    move-object v11, v0

    move-object v10, v8

    .line 288
    invoke-virtual {v10, v11}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 289
    invoke-interface {v1, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 290
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return v17

    :cond_53
    const/4 v10, 0x0

    return v10
.end method

.method private static final buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-object p0

    .line 11
    :cond_1
    :goto_0
    const-string p0, ""

    .line 12
    .line 13
    return-object p0
.end method

.method private static final buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35(Landroidx/lifecycle/K;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/M0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private final buildRecommendedFriendsSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
    .locals 17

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
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;

    .line 8
    .line 9
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v2, v3}, Lcom/apple/android/music/common/R0;->l(Lcom/apple/android/music/common/R0$a;)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/16 v5, 0xc

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    move-object v6, v2

    .line 25
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    const-string v2, "contents"

    .line 32
    .line 33
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 38
    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    if-eqz v7, :cond_3

    .line 46
    .line 47
    new-instance v8, Lcom/apple/android/music/listennow/ListenNowEpoxyController$M;

    .line 48
    .line 49
    invoke-direct {v8, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$M;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    new-instance v2, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v9, "recommendation:"

    .line 59
    .line 60
    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ":carousel"

    .line 67
    .line 68
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v8, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    .line 79
    .line 80
    int-to-float v1, v1

    .line 81
    invoke-virtual {v8, v1}, Lc8/a;->G(F)Lc8/a;

    .line 82
    .line 83
    .line 84
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->peek:I

    .line 85
    .line 86
    invoke-virtual {v8, v1}, Lc8/a;->L(I)Lc8/a;

    .line 87
    .line 88
    .line 89
    new-instance v10, Lcom/airbnb/epoxy/Carousel$b;

    .line 90
    .line 91
    iget v11, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 92
    .line 93
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const v2, 0x7f0705cc

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    iget v13, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 107
    .line 108
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 109
    .line 110
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const v2, 0x7f070205

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 118
    .line 119
    .line 120
    move-result v14

    .line 121
    iget v15, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    .line 122
    .line 123
    invoke-direct/range {v10 .. v15}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v8, v10}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v8, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 134
    .line 135
    .line 136
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 137
    .line 138
    const-string v2, "registry"

    .line 139
    .line 140
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    new-instance v5, Lc8/b;

    .line 144
    .line 145
    invoke-direct {v5, v1}, Lc8/b;-><init>(Lc8/c;)V

    .line 146
    .line 147
    .line 148
    const/16 v1, 0x14

    .line 149
    .line 150
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iput-object v1, v5, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 155
    .line 156
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$H;

    .line 157
    .line 158
    move-object/from16 v1, p0

    .line 159
    .line 160
    move-object/from16 v2, p1

    .line 161
    .line 162
    move/from16 v3, p2

    .line 163
    .line 164
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$H;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;)V

    .line 165
    .line 166
    .line 167
    move-object/from16 v16, v2

    .line 168
    .line 169
    move-object v2, v0

    .line 170
    move-object v0, v1

    .line 171
    move-object/from16 v1, v16

    .line 172
    .line 173
    invoke-virtual {v8, v2}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 174
    .line 175
    .line 176
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$I;

    .line 177
    .line 178
    invoke-direct {v2, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$I;-><init>(Lc8/b;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v8, v2}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 182
    .line 183
    .line 184
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$J;

    .line 185
    .line 186
    invoke-direct {v2, v0, v1, v3, v4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$J;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v8, v2}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    new-instance v2, Ljava/util/ArrayList;

    .line 199
    .line 200
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 201
    .line 202
    .line 203
    array-length v3, v7

    .line 204
    const/4 v4, 0x0

    .line 205
    :goto_0
    if-ge v4, v3, :cond_2

    .line 206
    .line 207
    aget-object v5, v7, v4

    .line 208
    .line 209
    invoke-direct {v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMRemovedRecommendedFriendIds()Ljava/util/Set;

    .line 210
    .line 211
    .line 212
    move-result-object v10

    .line 213
    check-cast v10, Ljava/lang/Iterable;

    .line 214
    .line 215
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v11

    .line 219
    invoke-static {v10, v11}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v10

    .line 223
    const/4 v11, 0x0

    .line 224
    if-nez v10, :cond_0

    .line 225
    .line 226
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 227
    .line 228
    .line 229
    move-result-object v10

    .line 230
    if-eqz v10, :cond_0

    .line 231
    .line 232
    new-instance v11, Lcom/apple/android/music/B1;

    .line 233
    .line 234
    invoke-direct {v11}, Lcom/apple/android/music/B1;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v12

    .line 245
    new-instance v13, Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-direct {v13, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    const-string v10, ":relationship:"

    .line 254
    .line 255
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v10

    .line 265
    invoke-virtual {v11, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 273
    .line 274
    .line 275
    iput-object v10, v11, Lcom/apple/android/music/B1;->y:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 278
    .line 279
    .line 280
    move-result v10

    .line 281
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 286
    .line 287
    .line 288
    iput-object v10, v11, Lcom/apple/android/music/B1;->Q:Ljava/lang/Integer;

    .line 289
    .line 290
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 295
    .line 296
    .line 297
    iput-object v10, v11, Lcom/apple/android/music/B1;->x:Ljava/lang/String;

    .line 298
    .line 299
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v10

    .line 303
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 304
    .line 305
    .line 306
    iput-object v10, v11, Lcom/apple/android/music/B1;->H:Ljava/lang/String;

    .line 307
    .line 308
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 313
    .line 314
    .line 315
    iput-object v10, v11, Lcom/apple/android/music/B1;->L:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 318
    .line 319
    .line 320
    move-result-object v10

    .line 321
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 322
    .line 323
    .line 324
    iput-object v10, v11, Lcom/apple/android/music/B1;->T:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 325
    .line 326
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAction()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 331
    .line 332
    .line 333
    iput-object v10, v11, Lcom/apple/android/music/B1;->M:Ljava/lang/String;

    .line 334
    .line 335
    new-instance v10, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;

    .line 336
    .line 337
    invoke-direct {v10, v5, v1, v0, v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 341
    .line 342
    .line 343
    iput-object v10, v11, Lcom/apple/android/music/B1;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$K;

    .line 344
    .line 345
    new-instance v10, Lcom/apple/android/music/listennow/ListenNowEpoxyController$L;

    .line 346
    .line 347
    invoke-direct {v10, v5, v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$L;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 351
    .line 352
    .line 353
    iput-object v10, v11, Lcom/apple/android/music/B1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$L;

    .line 354
    .line 355
    :cond_0
    if-eqz v11, :cond_1

    .line 356
    .line 357
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 361
    .line 362
    goto/16 :goto_0

    .line 363
    .line 364
    :cond_2
    invoke-virtual {v8, v2}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 365
    .line 366
    .line 367
    invoke-interface {v0, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 368
    .line 369
    .line 370
    :cond_3
    return-void
.end method

.method private final buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            "Z",
            "Lj8/B;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    const-string v5, "concerts-for-you"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v2

    if-eqz v2, :cond_1

    const-string v5, "contents"

    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v3

    :cond_1
    const/4 v2, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_3

    array-length v3, v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    move v3, v5

    goto :goto_2

    :cond_3
    :goto_1
    move v3, v2

    :goto_2
    if-eqz p6, :cond_4

    goto :goto_3

    :cond_4
    move v2, v5

    :goto_3
    if-nez v3, :cond_5

    .line 3
    invoke-static {}, Lj8/w;->c()Z

    move-result v3

    if-eqz v3, :cond_5

    if-eqz v2, :cond_5

    .line 4
    new-instance v6, Lcom/apple/android/music/listennow/i;

    invoke-direct {v6, p0, p1, p4}, Lcom/apple/android/music/listennow/i;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z

    move-result v0

    return v0

    :cond_5
    return v5

    .line 5
    :cond_6
    new-instance v6, Lcom/apple/android/music/listennow/j;

    invoke-direct {v6, p0, p1, p4}, Lcom/apple/android/music/listennow/j;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z

    move-result v0

    return v0
.end method

.method private final buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;I",
            "Lcom/apple/android/music/common/S0;",
            "Z",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "-",
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;+",
            "Lcom/airbnb/epoxy/l;",
            ">;)Z"
        }
    .end annotation

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    .line 6
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;

    move-result-object v4

    .line 7
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v1

    const/4 v6, 0x0

    if-eqz v1, :cond_5

    const-string v2, "contents"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v7

    if-eqz v7, :cond_5

    .line 8
    new-instance v8, Lcom/apple/android/music/listennow/ListenNowEpoxyController$W;

    invoke-direct {v8, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$W;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 9
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "recommendation:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":carousel"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 10
    invoke-virtual {v8, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 11
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->STANDARD_SWOOSH_ITEMS_ON_SCREEN:I

    int-to-float v1, v1

    invoke-virtual {v8, v1}, Lc8/a;->G(F)Lc8/a;

    .line 12
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->peek:I

    invoke-virtual {v8, v1}, Lc8/a;->L(I)Lc8/a;

    .line 13
    new-instance v9, Lcom/airbnb/epoxy/Carousel$b;

    .line 14
    iget v10, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 15
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0705cc

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v11

    .line 16
    iget v12, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->endSpacing:I

    .line 17
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f070205

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v13

    .line 18
    iget v14, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->itemSpacing:I

    .line 19
    invoke-direct/range {v9 .. v14}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 20
    invoke-virtual {v8, v9}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 21
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v8, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 22
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

    .line 23
    const-string v2, "registry"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    new-instance v5, Lc8/b;

    invoke-direct {v5, v1}, Lc8/b;-><init>(Lc8/c;)V

    const/16 v1, 0x14

    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 26
    iput-object v1, v5, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 27
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$T;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$T;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;)V

    move-object v15, v1

    move-object v1, v0

    move-object v0, v15

    invoke-virtual {v8, v1}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 28
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$U;

    invoke-direct {v1, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$U;-><init>(Lc8/b;)V

    invoke-virtual {v8, v1}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 29
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$V;

    invoke-direct {v1, v0, v2, v3, v4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$V;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    invoke-virtual {v8, v1}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 31
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    array-length v2, v7

    move v3, v6

    :goto_0
    if-ge v6, v2, :cond_4

    aget-object v4, v7, v6

    .line 33
    iget-object v5, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialBadging:LXa/b;

    move-object/from16 v9, p2

    invoke-virtual {v5, v4, v9}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    move-result-object v5

    .line 34
    invoke-static {v4}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v10

    const/4 v11, 0x0

    if-eqz v10, :cond_2

    if-eqz p5, :cond_0

    goto :goto_1

    :cond_0
    const/4 v3, 0x1

    :cond_1
    move-object/from16 v10, p6

    goto :goto_2

    .line 35
    :cond_2
    :goto_1
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v10

    if-eqz v10, :cond_1

    move-object/from16 v10, p6

    .line 36
    invoke-interface {v10, v4, v5}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Lcom/airbnb/epoxy/l;

    :goto_2
    if-eqz v11, :cond_3

    .line 37
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 38
    :cond_4
    invoke-virtual {v8, v1}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 39
    invoke-interface {v0, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    return v3

    :cond_5
    return v6
.end method

.method private static final buildStandardSwoosh$lambda$41(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)Lcom/airbnb/epoxy/l;
    .locals 16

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
    const-string v3, "entity"

    .line 8
    .line 9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    move-object v3, v2

    .line 18
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v3, v4

    .line 22
    :goto_0
    if-eqz v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v5, v4

    .line 30
    :goto_1
    if-eqz v5, :cond_2

    .line 31
    .line 32
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move-object v6, v4

    .line 38
    :goto_2
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    move-object v7, v4

    .line 46
    :goto_3
    if-eqz v7, :cond_4

    .line 47
    .line 48
    invoke-virtual {v7}, Ljava/time/LocalDateTime;->getMonth()Ljava/time/Month;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    if-eqz v8, :cond_4

    .line 53
    .line 54
    sget-object v9, Ljava/time/format/TextStyle;->SHORT_STANDALONE:Ljava/time/format/TextStyle;

    .line 55
    .line 56
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    invoke-virtual {v8, v9, v10}, Ljava/time/Month;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    goto :goto_4

    .line 65
    :cond_4
    move-object v8, v4

    .line 66
    :goto_4
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    invoke-static {v9}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    if-eqz v7, :cond_5

    .line 75
    .line 76
    invoke-virtual {v7}, Ljava/time/LocalDateTime;->getDayOfMonth()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v9, v7}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move-object v7, v4

    .line 90
    :goto_5
    if-eqz v3, :cond_6

    .line 91
    .line 92
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    if-eqz v9, :cond_6

    .line 97
    .line 98
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    goto :goto_6

    .line 103
    :cond_6
    move-object v9, v4

    .line 104
    :goto_6
    iget-object v10, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 105
    .line 106
    const/4 v11, 0x0

    .line 107
    invoke-static {v10, v3, v11}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->b(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    if-eqz v5, :cond_7

    .line 115
    .line 116
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    :cond_7
    new-instance v11, Lcom/apple/android/music/y1;

    .line 120
    .line 121
    invoke-direct {v11}, Lcom/apple/android/music/y1;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v12

    .line 128
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v13

    .line 132
    new-instance v14, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    const-string v15, "recommendation:"

    .line 135
    .line 136
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v12, ":relationship:"

    .line 143
    .line 144
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    invoke-virtual {v11, v12}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    if-eqz v5, :cond_8

    .line 158
    .line 159
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    goto :goto_7

    .line 164
    :cond_8
    move-object v12, v4

    .line 165
    :goto_7
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 166
    .line 167
    .line 168
    iput-object v12, v11, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 171
    .line 172
    .line 173
    move-result v12

    .line 174
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v12

    .line 178
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 179
    .line 180
    .line 181
    iput-object v12, v11, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 182
    .line 183
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 184
    .line 185
    .line 186
    iput-object v6, v11, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 193
    .line 194
    .line 195
    iput v6, v11, Lcom/apple/android/music/y1;->W:F

    .line 196
    .line 197
    const v6, 0x7f080785

    .line 198
    .line 199
    .line 200
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 205
    .line 206
    .line 207
    iput-object v6, v11, Lcom/apple/android/music/y1;->L:Ljava/lang/Integer;

    .line 208
    .line 209
    if-eqz v5, :cond_a

    .line 210
    .line 211
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    if-nez v5, :cond_9

    .line 216
    .line 217
    goto :goto_8

    .line 218
    :cond_9
    move-object v4, v5

    .line 219
    goto :goto_9

    .line 220
    :cond_a
    :goto_8
    if-eqz v3, :cond_b

    .line 221
    .line 222
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    :cond_b
    :goto_9
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 227
    .line 228
    .line 229
    iput-object v4, v11, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 232
    .line 233
    .line 234
    iput-object v7, v11, Lcom/apple/android/music/y1;->a0:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 237
    .line 238
    .line 239
    iput-object v8, v11, Lcom/apple/android/music/y1;->Z:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 242
    .line 243
    .line 244
    iput-object v9, v11, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 247
    .line 248
    .line 249
    iput-object v10, v11, Lcom/apple/android/music/y1;->U:Ljava/lang/String;

    .line 250
    .line 251
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;

    .line 252
    .line 253
    move-object/from16 v4, p2

    .line 254
    .line 255
    invoke-direct {v3, v2, v1, v0, v4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$N;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 259
    .line 260
    .line 261
    iput-object v3, v11, Lcom/apple/android/music/y1;->k:Lcom/airbnb/epoxy/b0;

    .line 262
    .line 263
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

    .line 264
    .line 265
    invoke-direct {v3, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 269
    .line 270
    .line 271
    iput-object v3, v11, Lcom/apple/android/music/y1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$O;

    .line 272
    .line 273
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$P;

    .line 274
    .line 275
    invoke-direct {v3, v2, v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$P;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 279
    .line 280
    .line 281
    iput-object v3, v11, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

    .line 282
    .line 283
    return-object v11
.end method

.method private static final buildStandardSwoosh$lambda$44(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)Lcom/airbnb/epoxy/l;
    .locals 11

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v4, Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-direct {v4}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    filled-new-array {v0}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v4, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLocalMLArtworkURLCache()Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v2, Lkotlin/Pair;

    .line 38
    .line 39
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-direct {v2, v3, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v5, v0

    .line 59
    check-cast v5, [Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    if-eqz v5, :cond_1

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    const/4 v7, 0x0

    .line 76
    const/16 v10, 0x3f

    .line 77
    .line 78
    invoke-static/range {v5 .. v10}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    :cond_1
    if-eqz v5, :cond_2

    .line 82
    .line 83
    invoke-virtual {v4, v5}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    :goto_0
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const/16 v2, 0x9

    .line 91
    .line 92
    if-ne v0, v2, :cond_3

    .line 93
    .line 94
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 95
    .line 96
    const v2, 0x7f14085a

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    :goto_1
    invoke-direct {p0, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->createMLArtworkObserver(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 116
    .line 117
    .line 118
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 119
    .line 120
    .line 121
    new-instance v7, Lcom/apple/android/music/w1;

    .line 122
    .line 123
    invoke-direct {v7}, Lcom/apple/android/music/w1;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    const-string v8, "recommendation:"

    .line 139
    .line 140
    const-string v9, ":relationship:"

    .line 141
    .line 142
    const-string v10, ":"

    .line 143
    .line 144
    invoke-static {v8, v2, v9, v3, v10}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v7, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 163
    .line 164
    .line 165
    iput-object v2, v7, Lcom/apple/android/music/w1;->M:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 176
    .line 177
    .line 178
    iput-object v2, v7, Lcom/apple/android/music/w1;->W:Ljava/lang/Integer;

    .line 179
    .line 180
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 181
    .line 182
    .line 183
    iput-object v4, v7, Lcom/apple/android/music/w1;->y:Landroidx/lifecycle/MutableLiveData;

    .line 184
    .line 185
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 190
    .line 191
    .line 192
    iput v2, v7, Lcom/apple/android/music/w1;->X:F

    .line 193
    .line 194
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mBindingComp:Lq8/W2;

    .line 195
    .line 196
    const/4 v3, 0x0

    .line 197
    const/4 v5, 0x0

    .line 198
    invoke-virtual {p3, v3, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v2, v3}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 211
    .line 212
    .line 213
    iput-object v2, v7, Lcom/apple/android/music/w1;->Q:Ljava/lang/Integer;

    .line 214
    .line 215
    invoke-static {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 220
    .line 221
    .line 222
    iput-object v2, v7, Lcom/apple/android/music/w1;->H:Ljava/lang/String;

    .line 223
    .line 224
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    if-eqz v2, :cond_4

    .line 229
    .line 230
    const/4 v5, 0x1

    .line 231
    :cond_4
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 232
    .line 233
    .line 234
    iput-boolean v5, v7, Lcom/apple/android/music/w1;->L:Z

    .line 235
    .line 236
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 241
    .line 242
    .line 243
    iput-object v2, v7, Lcom/apple/android/music/w1;->U:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 250
    .line 251
    .line 252
    iput-boolean v2, v7, Lcom/apple/android/music/w1;->Z:Z

    .line 253
    .line 254
    invoke-static {p3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 259
    .line 260
    .line 261
    iput-boolean v2, v7, Lcom/apple/android/music/w1;->Y:Z

    .line 262
    .line 263
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 264
    .line 265
    .line 266
    iput-object v0, v7, Lcom/apple/android/music/w1;->V:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 269
    .line 270
    .line 271
    iput-object p4, v7, Lcom/apple/android/music/w1;->a0:Ljava/util/List;

    .line 272
    .line 273
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;

    .line 274
    .line 275
    move-object v3, p0

    .line 276
    move-object v2, p1

    .line 277
    move-object v5, p2

    .line 278
    move-object v1, p3

    .line 279
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/S0;Landroidx/lifecycle/K;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 283
    .line 284
    .line 285
    iput-object v0, v7, Lcom/apple/android/music/w1;->k:Lcom/airbnb/epoxy/b0;

    .line 286
    .line 287
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$R;

    .line 288
    .line 289
    invoke-direct {p2, v6, v4, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$R;-><init>(Landroidx/lifecycle/K;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 293
    .line 294
    .line 295
    iput-object p2, v7, Lcom/apple/android/music/w1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$R;

    .line 296
    .line 297
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;

    .line 298
    .line 299
    invoke-direct {p2, p3, p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$S;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 303
    .line 304
    .line 305
    iput-object p2, v7, Lcom/apple/android/music/w1;->x:Lcom/airbnb/epoxy/i0;

    .line 306
    .line 307
    return-object v7
.end method

.method private final buildSuperHero(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;I",
            "Lcom/apple/android/music/common/S0;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    const-string v1, "contents"

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 14
    .line 15
    if-eqz v0, :cond_7

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_7

    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v7, v0

    .line 34
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    if-eqz v7, :cond_7

    .line 37
    .line 38
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialCard()Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    if-eqz v8, :cond_7

    .line 43
    .line 44
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_0
    move-object v3, v0

    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    const/16 v5, 0x8

    .line 58
    .line 59
    move-object/from16 v0, p0

    .line 60
    .line 61
    move-object/from16 v1, p1

    .line 62
    .line 63
    move-object/from16 v2, p5

    .line 64
    .line 65
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$default(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;ZILjava/lang/Object;)LN8/c$b;

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const v2, 0x7f050017

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->TALL_3x4:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 84
    .line 85
    :goto_0
    move-object v9, v1

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->WIDE_21x9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :goto_1
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 91
    .line 92
    .line 93
    move-result-object v10

    .line 94
    const/4 v1, 0x1

    .line 95
    if-eqz p6, :cond_3

    .line 96
    .line 97
    if-eqz v10, :cond_3

    .line 98
    .line 99
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    :cond_2
    :goto_2
    move-object v11, v2

    .line 104
    goto :goto_3

    .line 105
    :cond_3
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v8, v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-nez v2, :cond_2

    .line 114
    .line 115
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v7, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    goto :goto_2

    .line 124
    :goto_3
    if-eqz p6, :cond_4

    .line 125
    .line 126
    if-eqz v10, :cond_4

    .line 127
    .line 128
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    :goto_4
    move-object v12, v1

    .line 133
    goto :goto_5

    .line 134
    :cond_4
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v8, v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    if-nez v2, :cond_5

    .line 143
    .line 144
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v7, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    goto :goto_4

    .line 153
    :cond_5
    move-object v12, v2

    .line 154
    :goto_5
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialBadging:LXa/b;

    .line 155
    .line 156
    move-object/from16 v2, p2

    .line 157
    .line 158
    invoke-virtual {v1, v7, v2}, LXa/b;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    move-object/from16 v1, p3

    .line 163
    .line 164
    invoke-direct {v0, v7, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->checkForLiveEvent(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    move-object v14, v2

    .line 173
    check-cast v14, Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 176
    .line 177
    .line 178
    move-result v15

    .line 179
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, Ljava/lang/String;

    .line 184
    .line 185
    move-object v2, v1

    .line 186
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 187
    .line 188
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 189
    .line 190
    .line 191
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;

    .line 192
    .line 193
    move-object v5, v1

    .line 194
    move-object v6, v8

    .line 195
    move-object v4, v7

    .line 196
    move-object v7, v1

    .line 197
    move-object v3, v8

    .line 198
    move-object v8, v4

    .line 199
    move-object/from16 v16, v9

    .line 200
    .line 201
    move-object v9, v2

    .line 202
    move-object/from16 v2, p0

    .line 203
    .line 204
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Z;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    new-instance v5, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    const-string v6, "recommendation:"

    .line 218
    .line 219
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v1, ":relationship:"

    .line 226
    .line 227
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 241
    .line 242
    .line 243
    iput-object v12, v0, Lcom/apple/android/music/r1;->y:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 254
    .line 255
    .line 256
    iput-object v1, v0, Lcom/apple/android/music/r1;->M:Ljava/lang/Integer;

    .line 257
    .line 258
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 259
    .line 260
    .line 261
    iput-object v11, v0, Lcom/apple/android/music/r1;->x:Ljava/lang/String;

    .line 262
    .line 263
    const/4 v1, 0x0

    .line 264
    if-eqz p6, :cond_6

    .line 265
    .line 266
    if-eqz v10, :cond_6

    .line 267
    .line 268
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    :cond_6
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 273
    .line 274
    .line 275
    iput-object v1, v0, Lcom/apple/android/music/r1;->H:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getCaption()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 282
    .line 283
    .line 284
    iput-object v1, v0, Lcom/apple/android/music/r1;->L:Ljava/lang/String;

    .line 285
    .line 286
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->hasGradient()Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 291
    .line 292
    .line 293
    iput-boolean v1, v0, Lcom/apple/android/music/r1;->Q:Z

    .line 294
    .line 295
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 296
    .line 297
    .line 298
    iput-object v14, v0, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 301
    .line 302
    .line 303
    iput-object v9, v0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 306
    .line 307
    .line 308
    iput-object v13, v0, Lcom/apple/android/music/r1;->V:Ljava/util/List;

    .line 309
    .line 310
    move-object v1, v0

    .line 311
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;

    .line 312
    .line 313
    move-object/from16 v6, p0

    .line 314
    .line 315
    move/from16 v2, p4

    .line 316
    .line 317
    move-object/from16 v9, p5

    .line 318
    .line 319
    move-object v5, v10

    .line 320
    move v8, v15

    .line 321
    move-object/from16 v7, v16

    .line 322
    .line 323
    move-object v10, v1

    .line 324
    move-object v1, v4

    .line 325
    move-object v4, v3

    .line 326
    move-object/from16 v3, p1

    .line 327
    .line 328
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;ZLcom/apple/android/music/common/S0;)V

    .line 329
    .line 330
    .line 331
    move-object v3, v4

    .line 332
    move-object v4, v1

    .line 333
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 334
    .line 335
    .line 336
    iput-object v0, v10, Lcom/apple/android/music/r1;->k:Lcom/apple/android/music/listennow/ListenNowEpoxyController$X;

    .line 337
    .line 338
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;

    .line 339
    .line 340
    move-object/from16 v1, p0

    .line 341
    .line 342
    move-object v2, v4

    .line 343
    move-object v6, v5

    .line 344
    move/from16 v4, p4

    .line 345
    .line 346
    move-object v5, v3

    .line 347
    move-object/from16 v3, p1

    .line 348
    .line 349
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)V

    .line 350
    .line 351
    .line 352
    move-object/from16 v17, v1

    .line 353
    .line 354
    move-object v1, v0

    .line 355
    move-object/from16 v0, v17

    .line 356
    .line 357
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 358
    .line 359
    .line 360
    iput-object v1, v10, Lcom/apple/android/music/r1;->l:Lcom/apple/android/music/listennow/ListenNowEpoxyController$Y;

    .line 361
    .line 362
    invoke-interface {v0, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 363
    .line 364
    .line 365
    :cond_7
    return-void
.end method

.method public static synthetic c(LY7/d;Landroid/view/View;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->prepareVideoForCard$lambda$131$lambda$128(LY7/d;Landroid/view/View;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final cardNeedsVideoPreparation(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    if-nez p2, :cond_3

    .line 5
    .line 6
    invoke-virtual {p3}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    instance-of v1, p2, LY7/d;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    check-cast p2, LY7/d;

    .line 16
    .line 17
    iget-object v1, p2, LY7/d;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a0;

    .line 26
    .line 27
    invoke-direct {p2, p4, p1, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$a0;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p3, p2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 31
    .line 32
    .line 33
    return v0

    .line 34
    :cond_0
    invoke-virtual {p3}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2, v0}, LY7/d;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object p2, p2, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 44
    .line 45
    invoke-direct {p0, p3, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->cleanupVideoForCard(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V

    .line 46
    .line 47
    .line 48
    new-instance p2, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c0;

    .line 49
    .line 50
    invoke-direct {p2, p3, p4, p1, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c0;-><init>(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p3, p2}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 54
    .line 55
    .line 56
    return v2

    .line 57
    :cond_2
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;

    .line 58
    .line 59
    invoke-direct {v0, p2, p4, p1, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$b0;-><init>(Landroid/view/TextureView$SurfaceTextureListener;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p3, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 63
    .line 64
    .line 65
    return v2

    .line 66
    :cond_3
    return v0
.end method

.method private final checkForLiveEvent(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;)",
            "Lkotlin/Pair<",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAirTime()Lcom/apple/android/music/mediaapi/models/internals/AirTime;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSupportsAirTimeUpdates()Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move v3, v2

    .line 33
    :goto_0
    if-eqz v3, :cond_5

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 46
    .line 47
    if-eqz p2, :cond_3

    .line 48
    .line 49
    iget-boolean v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtRefreshRequested:Z

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {p2, v2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->isDirty(Z)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtsLookupIds:Ljava/util/Set;

    .line 66
    .line 67
    invoke-interface {v3, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    new-instance v0, Ljava/lang/Throwable;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    if-eqz p2, :cond_4

    .line 92
    .line 93
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtsLookupIds:Ljava/util/Set;

    .line 94
    .line 95
    invoke-interface {v3, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    new-instance p2, Ljava/lang/Throwable;

    .line 103
    .line 104
    invoke-direct {p2}, Ljava/lang/Throwable;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 108
    .line 109
    .line 110
    :goto_1
    new-instance p2, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AirTime;->getStart()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AirTime;->getEnd()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-direct {p2, v3, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_5
    new-instance p2, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AirTime;->getStart()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AirTime;->getEnd()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-direct {p2, v3, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_6
    move-object p2, v1

    .line 139
    :goto_2
    if-eqz p2, :cond_11

    .line 140
    .line 141
    :try_start_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->getStartTime()Ljava/util/Date;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->getEndTime()Ljava/util/Date;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    new-instance v4, Ljava/util/Date;

    .line 150
    .line 151
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->isLive()Z

    .line 155
    .line 156
    .line 157
    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 158
    const/4 v6, 0x1

    .line 159
    if-eqz v5, :cond_8

    .line 160
    .line 161
    :try_start_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-eqz p1, :cond_7

    .line 166
    .line 167
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 168
    .line 169
    new-instance v2, Lai/u;

    .line 170
    .line 171
    sget-object v4, Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;->END:Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;

    .line 172
    .line 173
    invoke-direct {v2, p1, v4, v3}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v2}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/util/TreeSet;->size()I

    .line 182
    .line 183
    .line 184
    iget-object v7, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 185
    .line 186
    const/16 v12, 0x3f

    .line 187
    .line 188
    const/4 v8, 0x0

    .line 189
    const/4 v9, 0x0

    .line 190
    const/4 v10, 0x0

    .line 191
    const/4 v11, 0x0

    .line 192
    invoke-static/range {v7 .. v12}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 193
    .line 194
    .line 195
    goto :goto_3

    .line 196
    :catch_0
    move v2, v6

    .line 197
    goto/16 :goto_7

    .line 198
    .line 199
    :cond_7
    :goto_3
    move v2, v6

    .line 200
    goto/16 :goto_8

    .line 201
    .line 202
    :cond_8
    :try_start_2
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->isUpcoming()Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-eqz v5, :cond_f

    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 209
    .line 210
    .line 211
    move-result-wide v7

    .line 212
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    .line 213
    .line 214
    .line 215
    move-result-wide v4

    .line 216
    sub-long/2addr v7, v4

    .line 217
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 218
    .line 219
    invoke-virtual {v4, v7, v8}, Ljava/util/concurrent/TimeUnit;->toDays(J)J

    .line 220
    .line 221
    .line 222
    move-result-wide v4

    .line 223
    const-wide/16 v7, 0x0

    .line 224
    .line 225
    cmp-long v7, v4, v7

    .line 226
    .line 227
    if-nez v7, :cond_9

    .line 228
    .line 229
    sget-object v4, Lcom/apple/android/music/utils/J$a;->SHORT_TIME:Lcom/apple/android/music/utils/J$a;

    .line 230
    .line 231
    goto :goto_6

    .line 232
    :cond_9
    const-wide/16 v7, 0x1

    .line 233
    .line 234
    cmp-long v7, v7, v4

    .line 235
    .line 236
    const-wide/16 v8, 0x8

    .line 237
    .line 238
    if-gtz v7, :cond_a

    .line 239
    .line 240
    cmp-long v7, v4, v8

    .line 241
    .line 242
    if-gez v7, :cond_a

    .line 243
    .line 244
    move v7, v6

    .line 245
    goto :goto_4

    .line 246
    :cond_a
    move v7, v2

    .line 247
    :goto_4
    if-eqz v7, :cond_b

    .line 248
    .line 249
    sget-object v4, Lcom/apple/android/music/utils/J$a;->SHORT_DAY_AND_TIME:Lcom/apple/android/music/utils/J$a;

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_b
    cmp-long v7, v8, v4

    .line 253
    .line 254
    if-gtz v7, :cond_c

    .line 255
    .line 256
    const-wide v7, 0x7fffffffffffffffL

    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    cmp-long v4, v4, v7

    .line 262
    .line 263
    if-gtz v4, :cond_c

    .line 264
    .line 265
    goto :goto_5

    .line 266
    :cond_c
    move v6, v2

    .line 267
    :goto_5
    if-eqz v6, :cond_d

    .line 268
    .line 269
    sget-object v4, Lcom/apple/android/music/utils/J$a;->MONTH_AND_DAY:Lcom/apple/android/music/utils/J$a;

    .line 270
    .line 271
    goto :goto_6

    .line 272
    :cond_d
    move-object v4, v1

    .line 273
    :goto_6
    if-eqz v4, :cond_e

    .line 274
    .line 275
    iget-object v5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    .line 276
    .line 277
    invoke-static {v5, v0, v4, v1}, Lcom/apple/android/music/utils/J;->s(Landroid/content/Context;Ljava/util/Date;Lcom/apple/android/music/utils/J$a;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    if-eqz p1, :cond_10

    .line 286
    .line 287
    iget-object v4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 288
    .line 289
    new-instance v5, Lai/u;

    .line 290
    .line 291
    sget-object v6, Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;->START:Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;

    .line 292
    .line 293
    invoke-direct {v5, p1, v6, v0}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v4, v5}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 300
    .line 301
    new-instance v4, Lai/u;

    .line 302
    .line 303
    sget-object v5, Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;->END:Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;

    .line 304
    .line 305
    invoke-direct {v4, p1, v5, v3}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v4}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 312
    .line 313
    invoke-virtual {p1}, Ljava/util/TreeSet;->size()I

    .line 314
    .line 315
    .line 316
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 317
    .line 318
    const/16 v8, 0x3f

    .line 319
    .line 320
    const/4 v4, 0x0

    .line 321
    const/4 v5, 0x0

    .line 322
    const/4 v6, 0x0

    .line 323
    const/4 v7, 0x0

    .line 324
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    goto :goto_8

    .line 328
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 332
    .line 333
    invoke-virtual {p1}, Ljava/util/TreeSet;->size()I

    .line 334
    .line 335
    .line 336
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    .line 337
    .line 338
    const/16 v8, 0x3f

    .line 339
    .line 340
    const/4 v4, 0x0

    .line 341
    const/4 v5, 0x0

    .line 342
    const/4 v6, 0x0

    .line 343
    const/4 v7, 0x0

    .line 344
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->invalidate()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 348
    .line 349
    .line 350
    goto :goto_8

    .line 351
    :catch_1
    :goto_7
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->getStart()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->getEnd()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    :cond_10
    :goto_8
    new-instance p0, Lkotlin/Pair;

    .line 358
    .line 359
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    invoke-direct {p0, p1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    return-object p0

    .line 367
    :cond_11
    new-instance p0, Lkotlin/Pair;

    .line 368
    .line 369
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 370
    .line 371
    invoke-direct {p0, p1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    return-object p0
.end method

.method private final checkToAnimateLiveBadging(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/airbnb/epoxy/w<",
            "*>;S:",
            "Landroidx/databinding/ViewDataBinding;",
            ">(TT;TT;TS;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/M0;

    .line 2
    .line 3
    const-string v1, "upcomingTime(...)"

    .line 4
    .line 5
    const-string v2, "liveBadge"

    .line 6
    .line 7
    const-string v3, "upcomingText"

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    instance-of v0, p2, Lcom/apple/android/music/M0;

    .line 12
    .line 13
    if-eqz v0, :cond_5

    .line 14
    .line 15
    instance-of v0, p3, Lq8/zb;

    .line 16
    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    check-cast p2, Lcom/apple/android/music/M0;

    .line 20
    .line 21
    iget-object v0, p2, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_0

    .line 30
    .line 31
    move-object v0, p1

    .line 32
    check-cast v0, Lcom/apple/android/music/M0;

    .line 33
    .line 34
    iget-boolean v0, v0, Lcom/apple/android/music/M0;->c0:Z

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    check-cast p3, Lq8/zb;

    .line 39
    .line 40
    iget-object p1, p3, Lq8/zb;->h0:Lq8/D3;

    .line 41
    .line 42
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    iget-object p2, p2, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p3, Lq8/zb;->d0:Landroid/view/View;

    .line 50
    .line 51
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p3, Lq8/zb;->h0:Lq8/D3;

    .line 55
    .line 56
    iget-object p2, p2, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    iget-boolean v0, p2, Lcom/apple/android/music/M0;->c0:Z

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    move-object v0, p1

    .line 70
    check-cast v0, Lcom/apple/android/music/M0;

    .line 71
    .line 72
    iget-object v0, v0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-lez v0, :cond_1

    .line 81
    .line 82
    check-cast p3, Lq8/zb;

    .line 83
    .line 84
    iget-object p1, p3, Lq8/zb;->h0:Lq8/D3;

    .line 85
    .line 86
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p2, p3, Lq8/zb;->d0:Landroid/view/View;

    .line 92
    .line 93
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_1
    iget-boolean v0, p2, Lcom/apple/android/music/M0;->c0:Z

    .line 101
    .line 102
    if-eqz v0, :cond_2

    .line 103
    .line 104
    move-object v0, p1

    .line 105
    check-cast v0, Lcom/apple/android/music/M0;

    .line 106
    .line 107
    iget-boolean v0, v0, Lcom/apple/android/music/M0;->c0:Z

    .line 108
    .line 109
    if-nez v0, :cond_2

    .line 110
    .line 111
    check-cast p3, Lq8/zb;

    .line 112
    .line 113
    iget-object p1, p3, Lq8/zb;->d0:Landroid/view/View;

    .line 114
    .line 115
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_2
    iget-object v0, p2, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 123
    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-lez v0, :cond_4

    .line 131
    .line 132
    move-object v0, p1

    .line 133
    check-cast v0, Lcom/apple/android/music/M0;

    .line 134
    .line 135
    iget-object v0, v0, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v0, :cond_3

    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-nez v0, :cond_4

    .line 144
    .line 145
    :cond_3
    check-cast p3, Lq8/zb;

    .line 146
    .line 147
    iget-object p1, p3, Lq8/zb;->h0:Lq8/D3;

    .line 148
    .line 149
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    iget-object p2, p2, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    iget-object p1, p3, Lq8/zb;->h0:Lq8/D3;

    .line 157
    .line 158
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 159
    .line 160
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_4
    iget-object v0, p2, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 168
    .line 169
    if-eqz v0, :cond_11

    .line 170
    .line 171
    check-cast p1, Lcom/apple/android/music/M0;

    .line 172
    .line 173
    iget-object v2, p1, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 174
    .line 175
    if-eqz v2, :cond_11

    .line 176
    .line 177
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-nez v0, :cond_11

    .line 182
    .line 183
    check-cast p3, Lq8/zb;

    .line 184
    .line 185
    iget-object p3, p3, Lq8/zb;->h0:Lq8/D3;

    .line 186
    .line 187
    iget-object p3, p3, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    iget-object p2, p2, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 193
    .line 194
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    iget-object p1, p1, Lcom/apple/android/music/M0;->d0:Ljava/lang/String;

    .line 198
    .line 199
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-static {p0, p3, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingUpdate(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :cond_5
    instance-of v0, p1, Lcom/apple/android/music/N0;

    .line 207
    .line 208
    if-eqz v0, :cond_b

    .line 209
    .line 210
    instance-of v0, p2, Lcom/apple/android/music/N0;

    .line 211
    .line 212
    if-eqz v0, :cond_b

    .line 213
    .line 214
    instance-of v0, p3, Lq8/Bb;

    .line 215
    .line 216
    if-eqz v0, :cond_b

    .line 217
    .line 218
    check-cast p2, Lcom/apple/android/music/N0;

    .line 219
    .line 220
    iget-object v0, p2, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v0, :cond_6

    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-lez v0, :cond_6

    .line 229
    .line 230
    move-object v0, p1

    .line 231
    check-cast v0, Lcom/apple/android/music/N0;

    .line 232
    .line 233
    iget-object v0, v0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 234
    .line 235
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_6

    .line 240
    .line 241
    check-cast p3, Lq8/Bb;

    .line 242
    .line 243
    iget-object p1, p3, Lq8/Bb;->k0:Lq8/D3;

    .line 244
    .line 245
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 246
    .line 247
    iget-object p2, p2, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    iget-object p1, p3, Lq8/Bb;->g0:Landroid/view/View;

    .line 253
    .line 254
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    iget-object p2, p3, Lq8/Bb;->k0:Lq8/D3;

    .line 258
    .line 259
    iget-object p2, p2, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 260
    .line 261
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_6
    iget-object v0, p2, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 269
    .line 270
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_7

    .line 275
    .line 276
    move-object v0, p1

    .line 277
    check-cast v0, Lcom/apple/android/music/N0;

    .line 278
    .line 279
    iget-object v0, v0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 280
    .line 281
    if-eqz v0, :cond_7

    .line 282
    .line 283
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-lez v0, :cond_7

    .line 288
    .line 289
    check-cast p3, Lq8/Bb;

    .line 290
    .line 291
    iget-object p1, p3, Lq8/Bb;->k0:Lq8/D3;

    .line 292
    .line 293
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 294
    .line 295
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    iget-object p2, p3, Lq8/Bb;->g0:Landroid/view/View;

    .line 299
    .line 300
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :cond_7
    iget-object v0, p2, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 308
    .line 309
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-eqz v0, :cond_8

    .line 314
    .line 315
    move-object v0, p1

    .line 316
    check-cast v0, Lcom/apple/android/music/N0;

    .line 317
    .line 318
    iget-object v0, v0, Lcom/apple/android/music/N0;->b0:Ljava/lang/Boolean;

    .line 319
    .line 320
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-nez v0, :cond_8

    .line 325
    .line 326
    check-cast p3, Lq8/Bb;

    .line 327
    .line 328
    iget-object p1, p3, Lq8/Bb;->g0:Landroid/view/View;

    .line 329
    .line 330
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 334
    .line 335
    .line 336
    return-void

    .line 337
    :cond_8
    iget-object v0, p2, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 338
    .line 339
    if-eqz v0, :cond_a

    .line 340
    .line 341
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-lez v0, :cond_a

    .line 346
    .line 347
    move-object v0, p1

    .line 348
    check-cast v0, Lcom/apple/android/music/N0;

    .line 349
    .line 350
    iget-object v0, v0, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 351
    .line 352
    if-eqz v0, :cond_9

    .line 353
    .line 354
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    if-nez v0, :cond_a

    .line 359
    .line 360
    :cond_9
    check-cast p3, Lq8/Bb;

    .line 361
    .line 362
    iget-object p1, p3, Lq8/Bb;->k0:Lq8/D3;

    .line 363
    .line 364
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 365
    .line 366
    iget-object p2, p2, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 367
    .line 368
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 369
    .line 370
    .line 371
    iget-object p1, p3, Lq8/Bb;->k0:Lq8/D3;

    .line 372
    .line 373
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 374
    .line 375
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 379
    .line 380
    .line 381
    return-void

    .line 382
    :cond_a
    iget-object v0, p2, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 383
    .line 384
    if-eqz v0, :cond_11

    .line 385
    .line 386
    check-cast p1, Lcom/apple/android/music/N0;

    .line 387
    .line 388
    iget-object v2, p1, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 389
    .line 390
    if-eqz v2, :cond_11

    .line 391
    .line 392
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-nez v0, :cond_11

    .line 397
    .line 398
    check-cast p3, Lq8/Bb;

    .line 399
    .line 400
    iget-object p3, p3, Lq8/Bb;->k0:Lq8/D3;

    .line 401
    .line 402
    iget-object p3, p3, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 403
    .line 404
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    iget-object p2, p2, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 408
    .line 409
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    iget-object p1, p1, Lcom/apple/android/music/N0;->d0:Ljava/lang/String;

    .line 413
    .line 414
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    invoke-static {p0, p3, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingUpdate(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    return-void

    .line 421
    :cond_b
    instance-of v0, p1, Lcom/apple/android/music/r1;

    .line 422
    .line 423
    if-eqz v0, :cond_12

    .line 424
    .line 425
    instance-of v0, p2, Lcom/apple/android/music/r1;

    .line 426
    .line 427
    if-eqz v0, :cond_12

    .line 428
    .line 429
    instance-of v0, p3, Lq8/re;

    .line 430
    .line 431
    if-eqz v0, :cond_12

    .line 432
    .line 433
    check-cast p2, Lcom/apple/android/music/r1;

    .line 434
    .line 435
    iget-object v0, p2, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 436
    .line 437
    if-eqz v0, :cond_c

    .line 438
    .line 439
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 440
    .line 441
    .line 442
    move-result v0

    .line 443
    if-lez v0, :cond_c

    .line 444
    .line 445
    move-object v0, p1

    .line 446
    check-cast v0, Lcom/apple/android/music/r1;

    .line 447
    .line 448
    iget-object v0, v0, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 449
    .line 450
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 451
    .line 452
    .line 453
    move-result v0

    .line 454
    if-eqz v0, :cond_c

    .line 455
    .line 456
    check-cast p3, Lq8/re;

    .line 457
    .line 458
    iget-object p1, p3, Lq8/re;->d0:Lq8/D3;

    .line 459
    .line 460
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 461
    .line 462
    iget-object p2, p2, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 463
    .line 464
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 465
    .line 466
    .line 467
    iget-object p1, p3, Lq8/re;->a0:Landroid/view/View;

    .line 468
    .line 469
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    iget-object p2, p3, Lq8/re;->d0:Lq8/D3;

    .line 473
    .line 474
    iget-object p2, p2, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 475
    .line 476
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 480
    .line 481
    .line 482
    return-void

    .line 483
    :cond_c
    iget-object v0, p2, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 484
    .line 485
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    if-eqz v0, :cond_d

    .line 490
    .line 491
    move-object v0, p1

    .line 492
    check-cast v0, Lcom/apple/android/music/r1;

    .line 493
    .line 494
    iget-object v0, v0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 495
    .line 496
    if-eqz v0, :cond_d

    .line 497
    .line 498
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-lez v0, :cond_d

    .line 503
    .line 504
    check-cast p3, Lq8/re;

    .line 505
    .line 506
    iget-object p1, p3, Lq8/re;->d0:Lq8/D3;

    .line 507
    .line 508
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 509
    .line 510
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    iget-object p2, p3, Lq8/re;->a0:Landroid/view/View;

    .line 514
    .line 515
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingTransition(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;Landroid/view/View;)V

    .line 519
    .line 520
    .line 521
    return-void

    .line 522
    :cond_d
    iget-object v0, p2, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 523
    .line 524
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    if-eqz v0, :cond_e

    .line 529
    .line 530
    move-object v0, p1

    .line 531
    check-cast v0, Lcom/apple/android/music/r1;

    .line 532
    .line 533
    iget-object v0, v0, Lcom/apple/android/music/r1;->T:Ljava/lang/Boolean;

    .line 534
    .line 535
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 536
    .line 537
    .line 538
    move-result v0

    .line 539
    if-nez v0, :cond_e

    .line 540
    .line 541
    check-cast p3, Lq8/re;

    .line 542
    .line 543
    iget-object p1, p3, Lq8/re;->a0:Landroid/view/View;

    .line 544
    .line 545
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 549
    .line 550
    .line 551
    return-void

    .line 552
    :cond_e
    iget-object v0, p2, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 553
    .line 554
    if-eqz v0, :cond_10

    .line 555
    .line 556
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    if-lez v0, :cond_10

    .line 561
    .line 562
    move-object v0, p1

    .line 563
    check-cast v0, Lcom/apple/android/music/r1;

    .line 564
    .line 565
    iget-object v0, v0, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 566
    .line 567
    if-eqz v0, :cond_f

    .line 568
    .line 569
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 570
    .line 571
    .line 572
    move-result v0

    .line 573
    if-nez v0, :cond_10

    .line 574
    .line 575
    :cond_f
    check-cast p3, Lq8/re;

    .line 576
    .line 577
    iget-object p1, p3, Lq8/re;->d0:Lq8/D3;

    .line 578
    .line 579
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 580
    .line 581
    iget-object p2, p2, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 582
    .line 583
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 584
    .line 585
    .line 586
    iget-object p1, p3, Lq8/re;->d0:Lq8/D3;

    .line 587
    .line 588
    iget-object p1, p1, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 589
    .line 590
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingExpiration(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/view/View;)V

    .line 594
    .line 595
    .line 596
    return-void

    .line 597
    :cond_10
    iget-object v0, p2, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 598
    .line 599
    if-eqz v0, :cond_11

    .line 600
    .line 601
    check-cast p1, Lcom/apple/android/music/r1;

    .line 602
    .line 603
    iget-object v2, p1, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 604
    .line 605
    if-eqz v2, :cond_11

    .line 606
    .line 607
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    if-nez v0, :cond_11

    .line 612
    .line 613
    check-cast p3, Lq8/re;

    .line 614
    .line 615
    iget-object p3, p3, Lq8/re;->d0:Lq8/D3;

    .line 616
    .line 617
    iget-object p3, p3, Lq8/D3;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 618
    .line 619
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    iget-object p2, p2, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 623
    .line 624
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    iget-object p1, p1, Lcom/apple/android/music/r1;->U:Ljava/lang/String;

    .line 628
    .line 629
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    invoke-static {p0, p3, p2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$animateLiveBadgingUpdate(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    :cond_11
    return-void

    .line 636
    :cond_12
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 637
    .line 638
    .line 639
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 640
    .line 641
    .line 642
    move-result-object p0

    .line 643
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 644
    .line 645
    invoke-virtual {p1, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 646
    .line 647
    .line 648
    move-result-object p0

    .line 649
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 653
    .line 654
    .line 655
    move-result-object p0

    .line 656
    invoke-virtual {p1, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 657
    .line 658
    .line 659
    move-result-object p0

    .line 660
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 664
    .line 665
    .line 666
    move-result-object p0

    .line 667
    invoke-virtual {p1, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 668
    .line 669
    .line 670
    move-result-object p0

    .line 671
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    new-instance p0, Ljava/lang/Throwable;

    .line 675
    .line 676
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 677
    .line 678
    .line 679
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 680
    .line 681
    .line 682
    return-void
.end method

.method private final cleanupVideoForCard(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, LY7/d;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, LY7/d;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v1

    .line 14
    :goto_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, LY7/d;->e()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 20
    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->collectData()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0, p2}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method private static final countDownToLiveEvent_delegate$lambda$2(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/p;
    .locals 2

    .line 1
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, LF7/r;

    .line 6
    .line 7
    const/16 v1, 0x9

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    invoke-direct {p1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/utils/X0;

    .line 18
    .line 19
    invoke-direct {v1, p1, p0, v0}, Lcom/apple/android/music/utils/X0;-><init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/x;LF7/r;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method private static final countDownToLiveEvent_delegate$lambda$2$lambda$1(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lai/u;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;->END:Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;

    .line 7
    .line 8
    iget-object v1, p1, Lai/u;->b:Ljava/lang/Object;

    .line 9
    .line 10
    if-ne v1, v0, :cond_0

    .line 11
    .line 12
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lai/u;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 19
    .line 20
    iget-object v2, p1, Lai/u;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lcom/apple/android/music/listennow/ListenNowViewModel;->invalidateLiveEventInflectionPoints(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lai/u;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->notifyRecommendationsUpdated()V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method

.method private final createMLArtworkObserver(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Landroidx/lifecycle/K<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/listennow/g;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/listennow/g;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return-object p0
.end method

.method private static final createMLArtworkObserver$lambda$51(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLocalMLArtworkURLCache()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Lkotlin/Pair;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)Lcom/airbnb/epoxy/l;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh$lambda$41(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)Lcom/airbnb/epoxy/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final debouncedLookupInflectionPoints_delegate$lambda$0(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/l;
    .locals 10

    .line 1
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$d0;

    .line 6
    .line 7
    const-string v8, "lookupInflectionPoints(Ljava/util/Set;)V"

    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    const-class v6, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 12
    .line 13
    const-string v7, "lookupInflectionPoints"

    .line 14
    .line 15
    move-object v5, p1

    .line 16
    invoke-direct/range {v3 .. v9}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 20
    .line 21
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/music/utils/V0;

    .line 25
    .line 26
    move-object v5, v3

    .line 27
    const-wide/16 v3, 0x7d0

    .line 28
    .line 29
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/V0;-><init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/x;JLoi/l;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public static synthetic e()LAh/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCompDisposable_delegate$lambda$8()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getChinAccessibilitySubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;
    .locals 7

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
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    const-string v2, "personal-mix"

    .line 15
    .line 16
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_4

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_1
    const-string v0, "replay"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isChart()Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    const/4 v0, 0x0

    .line 58
    :goto_1
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinSubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_4
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinSubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    filled-new-array {v0, p0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    new-instance v5, LNj/B;

    .line 79
    .line 80
    const/4 p0, 0x5

    .line 81
    invoke-direct {v5, p0}, LNj/B;-><init>(I)V

    .line 82
    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    const/4 v4, 0x0

    .line 86
    const-string v2, " "

    .line 87
    .line 88
    const/16 v6, 0x1e

    .line 89
    .line 90
    invoke-static/range {v1 .. v6}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0
.end method

.method private static final getChinAccessibilitySubtitle$lambda$140(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-object p0

    .line 11
    :cond_1
    :goto_0
    const-string p0, ""

    .line 12
    .line 13
    return-object p0
.end method

.method private final getChinDescription(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method private final getChinSubtitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->getSubtitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->getDescription()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final getChinTitle(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v0

    .line 14
    :goto_0
    const-string v1, "personal-mix"

    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_1

    .line 34
    :cond_2
    move-object p0, v0

    .line 35
    :goto_1
    const-string v1, "replay"

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isChart()Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    goto :goto_2

    .line 61
    :cond_4
    const/4 p0, 0x0

    .line 62
    :goto_2
    if-eqz p0, :cond_5

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method private final getConcertTooltipConfig(Lcom/apple/android/music/mediaapi/models/Recommendation;)Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;
    .locals 4

    .line 1
    sget-object p0, Lka/d;->a:Lai/t;

    .line 2
    .line 3
    invoke-static {}, Lja/r;->c()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p0, v1

    .line 16
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const-string v0, "contents"

    .line 23
    .line 24
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object p1, v1

    .line 58
    :goto_1
    if-eqz p1, :cond_5

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getTagline()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_2

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    if-eqz v2, :cond_5

    .line 82
    .line 83
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_3

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    if-eqz p1, :cond_5

    .line 91
    .line 92
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_4

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;

    .line 100
    .line 101
    invoke-direct {v1, p0, v0, v2, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_5
    :goto_2
    return-object v1
.end method

.method private final getCountDownToLiveEvent()Loi/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/p<",
            "Ljava/lang/Long;",
            "Lai/u<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;",
            "+",
            "Ljava/util/Date;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->countDownToLiveEvent$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loi/p;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getDebouncedLookupInflectionPoints()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->debouncedLookupInflectionPoints$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loi/l;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p1, p2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->duplicateIds:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :cond_0
    check-cast p2, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    add-int/lit8 p2, p2, 0x1

    .line 33
    .line 34
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->duplicateIds:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    return p2
.end method

.method private final getMCompDisposable()LAh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCompDisposable$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LAh/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMImpressionRecyclerViews()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mImpressionRecyclerViews$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Set;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMRecommendationsToRefresh()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecommendationsToRefresh$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Set;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMRemovedRecommendedFriendIds()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRemovedRecommendedFriendIds$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Set;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMSocialHelper()LXa/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialHelper$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LXa/c;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMUpcomingEventsLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/NavigableSet<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;",
            "Ljava/util/Date;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingEventsLiveData$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMetricsKind(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 v0, 0x1e

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    sget-object p0, LN8/c;->Companion:LN8/c$c;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method private final getPowerSwooshSubtitle(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 2
    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p0

    .line 25
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_2
    const/4 p0, 0x0

    .line 43
    return-object p0

    .line 44
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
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

.method public static synthetic h()Ljava/util/Set;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecommendationsToRefresh_delegate$lambda$7()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final handleTooltipDismiss()V
    .locals 3

    .line 1
    sget-object v0, Lja/r;->a:Lja/r;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 5
    .line 6
    sput-object v1, Lja/r;->q:Ljava/lang/Boolean;

    .line 7
    .line 8
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    invoke-static {}, Lja/r;->f()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v2, Lja/r;->n:LO2/e$a;

    .line 16
    .line 17
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->notifyRecommendationsUpdated()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    monitor-exit v0

    .line 28
    throw p0
.end method

.method private final hasExplanations(Lcom/apple/android/music/mediaapi/models/Recommendation;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplay()Lcom/apple/android/music/mediaapi/models/internals/Display;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Display;->getDecorations()[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    array-length v0, p0

    .line 21
    move v1, p1

    .line 22
    :goto_0
    if-ge v1, v0, :cond_1

    .line 23
    .line 24
    aget-object v2, p0, v1

    .line 25
    .line 26
    const-string v3, "explanation"

    .line 27
    .line 28
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return p1
.end method

.method public static synthetic i(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getChinAccessibilitySubtitle$lambda$140(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j()Ljava/util/Set;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRemovedRecommendedFriendIds_delegate$lambda$11()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic k(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lcom/airbnb/epoxy/M;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lai/u;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->countDownToLiveEvent_delegate$lambda$2$lambda$1(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lai/u;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final listenToMediaLibraryState()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMCompDisposable()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LAh/a;->d()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$e0;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$e0;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {v2, v0}, LF9/o;->l(Lzh/k;Lzh/k;)LKh/o;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    new-instance v3, LJ3/E;

    .line 21
    .line 22
    const/4 v4, 0x4

    .line 23
    invoke-direct {v3, v4}, LJ3/E;-><init>(I)V

    .line 24
    .line 25
    .line 26
    new-instance v4, Lcom/apple/android/music/common/D0;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v2, v3, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMCompDisposable()LAh/a;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2, v0}, LAh/a;->c(LAh/b;)Z

    .line 47
    .line 48
    .line 49
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMCompDisposable()LAh/a;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0, v1}, LAh/a;->c(LAh/b;)Z

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private static final listenToMediaLibraryState$lambda$91(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final logRecommendationImpression(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V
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
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iput-object p2, p1, LN8/c$b;->n:Ljava/lang/String;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p2, p1, v1}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    if-eqz p3, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p3}, LN8/c$b;->a()LN8/c;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method private final lookupInflectionPoints(Ljava/util/Set;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtRefreshRequested:Z

    .line 3
    .line 4
    move-object v0, p1

    .line 5
    check-cast v0, Ljava/util/Collection;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    check-cast v2, Ljava/lang/Iterable;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/16 v7, 0x3f

    .line 21
    .line 22
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/apple/android/music/common/T0;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v1, v1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, Ljava/util/Map;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_1

    .line 54
    .line 55
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 66
    .line 67
    if-eqz v4, :cond_0

    .line 68
    .line 69
    const/4 v5, 0x1

    .line 70
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->isDirty(Z)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_0

    .line 75
    .line 76
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_2

    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    const/4 v6, 0x0

    .line 88
    const/4 v3, 0x0

    .line 89
    const/4 v4, 0x0

    .line 90
    const/16 v7, 0x3f

    .line 91
    .line 92
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 96
    .line 97
    invoke-static {v2}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/util/Collection;

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->lookupInflectionPoints(Ljava/util/Collection;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 107
    .line 108
    .line 109
    :cond_2
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)Lcom/airbnb/epoxy/l;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh$lambda$44(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;)Lcom/airbnb/epoxy/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final mCompDisposable_delegate$lambda$8()LAh/a;
    .locals 1

    .line 1
    new-instance v0, LAh/a;

    .line 2
    .line 3
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mImpressionRecyclerViews_delegate$lambda$9()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mRecommendationsToRefresh_delegate$lambda$7()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mRemovedRecommendedFriendIds_delegate$lambda$11()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mSocialHelper_delegate$lambda$10()LXa/c;
    .locals 1

    .line 1
    new-instance v0, LXa/c;

    .line 2
    .line 3
    invoke-direct {v0}, LXa/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final mUpcomingEventsLiveData_delegate$lambda$6(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/MutableLiveData;
    .locals 2

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/listennow/h;

    .line 7
    .line 8
    invoke-direct {v1, p1}, Lcom/apple/android/music/listennow/h;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method private static final mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/util/NavigableSet;)V
    .locals 12

    .line 1
    const-string v0, "updatedSet"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/NavigableSet;->pollFirst()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lai/u;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v2, v1, Lai/u;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, Ljava/util/Date;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    sub-long/2addr v2, v4

    .line 30
    const/16 v4, 0x3e8

    .line 31
    .line 32
    int-to-long v4, v4

    .line 33
    div-long v4, v2, v4

    .line 34
    .line 35
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 36
    .line 37
    invoke-virtual {v4, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 38
    .line 39
    .line 40
    iget-object v5, v1, Lai/u;->b:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Lai/u;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 49
    .line 50
    .line 51
    const/4 v9, 0x0

    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v8, 0x0

    .line 55
    const/16 v11, 0x3f

    .line 56
    .line 57
    move-object v6, p1

    .line 58
    invoke-static/range {v6 .. v11}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    const-wide/16 v7, 0x0

    .line 62
    .line 63
    cmp-long p1, v2, v7

    .line 64
    .line 65
    if-ltz p1, :cond_0

    .line 66
    .line 67
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getCountDownToLiveEvent()Loi/p;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {p1, v0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x1

    .line 79
    move v0, p1

    .line 80
    goto :goto_1

    .line 81
    :cond_0
    invoke-virtual {v4, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Lai/u;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    :goto_1
    move-object p1, v6

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    return-void
.end method

.method public static synthetic n(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->listenToMediaLibraryState$lambda$91(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/p;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->countDownToLiveEvent_delegate$lambda$2(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/p;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final prepareVideoForCard(Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;
    .locals 6

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    new-instance v3, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 4
    .line 5
    invoke-direct {v3, p4, p5}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide p4

    .line 12
    invoke-virtual {v3, p4, p5}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentPlaceholderAppearTime(J)V

    .line 13
    .line 14
    .line 15
    new-instance v0, LY7/d;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 18
    .line 19
    const/16 v5, 0x30

    .line 20
    .line 21
    move-object v1, p1

    .line 22
    move-object v4, p3

    .line 23
    invoke-direct/range {v0 .. v5}, LY7/d;-><init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    new-instance p0, LU5/G;

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    invoke-direct {p0, v0, p1}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-lez p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-lez p1, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0, p2}, LU5/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->isLaidOut()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p2}, Landroid/view/View;->isLayoutRequested()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {p2}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0, p2}, LU5/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    new-instance p1, Lcom/apple/android/music/listennow/ListenNowEpoxyController$i0;

    .line 71
    .line 72
    invoke-direct {p1, p2, v0, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$i0;-><init>(Landroid/view/TextureView;LY7/d;LU5/G;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_0
    invoke-virtual {p2, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-eqz p0, :cond_3

    .line 86
    .line 87
    invoke-virtual {v0, p0}, LY7/d;->d(Landroid/graphics/SurfaceTexture;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    return-object v3

    .line 91
    :cond_4
    const/4 p0, 0x0

    .line 92
    return-object p0
.end method

.method private static final prepareVideoForCard$lambda$131$lambda$128(LY7/d;Landroid/view/View;)Lkotlin/Unit;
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

.method public static synthetic q(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/util/NavigableSet;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Ljava/util/NavigableSet;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->addSectionHeader$lambda$24(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final refreshInflectionPoints()V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtRefreshRequested:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mViewModel:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Ljava/util/Map;

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/util/Map$Entry;

    .line 49
    .line 50
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 55
    .line 56
    invoke-virtual {v4, v1}, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;->isDirty(Z)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_0

    .line 61
    .line 62
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_2

    .line 75
    .line 76
    const/4 v5, 0x0

    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v3, 0x0

    .line 79
    const/4 v4, 0x0

    .line 80
    const/16 v7, 0x3f

    .line 81
    .line 82
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getDebouncedLookupInflectionPoints()Loi/l;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {p0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_2
    iput-boolean v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtRefreshRequested:Z

    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    iput-boolean v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtRefreshRequested:Z

    .line 97
    .line 98
    return-void
.end method

.method public static synthetic s(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->createMLArtworkObserver$lambda$51(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final superHeroContainerA(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V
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
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j0;

    .line 2
    .line 3
    invoke-direct {p0, p3, p4, p5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j0;-><init>(Loi/l;Loi/l;Loi/q;)V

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

.method public static synthetic t(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildModels$lambda$22$lambda$21(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingEventsLiveData_delegate$lambda$6(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v(Lc8/b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf$lambda$87$lambda$84$lambda$75(Lcom/airbnb/epoxy/M;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildModels$lambda$22$lambda$17(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x()LXa/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mSocialHelper_delegate$lambda$10()LXa/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic y(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Landroidx/lifecycle/K;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/M0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35(Landroidx/lifecycle/K;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/M0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    check-cast p3, Ljava/util/Map;

    check-cast p4, Ljava/util/Map;

    check-cast p5, Lcom/apple/android/music/model/BaseCollectionItemView;

    check-cast p6, Lcom/apple/android/music/listennow/b;

    invoke-virtual/range {p0 .. p6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildModels(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;",
            "Lcom/apple/android/music/model/BaseCollectionItemView;",
            "Lcom/apple/android/music/listennow/b;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p5

    move-object/from16 v8, p6

    .line 2
    iget-object v3, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    const/4 v9, 0x0

    invoke-direct {v0, v3, v9}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    move-result-object v3

    if-eqz v2, :cond_0

    .line 3
    new-instance v4, Lcom/apple/android/music/j0;

    invoke-direct {v4}, Lcom/apple/android/music/j0;-><init>()V

    .line 4
    const-string v5, "banner"

    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 5
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 6
    iput-object v2, v4, Lcom/apple/android/music/j0;->l:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 7
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;

    invoke-direct {v5, v3, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/model/BaseCollectionItemView;)V

    .line 8
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 9
    iput-object v5, v4, Lcom/apple/android/music/j0;->k:Lcom/airbnb/epoxy/b0;

    .line 10
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 11
    :cond_0
    iget-object v2, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v4, 0x7f050015

    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v2

    .line 12
    new-instance v4, Lcom/apple/android/music/x0;

    invoke-direct {v4}, Lcom/apple/android/music/x0;-><init>()V

    .line 13
    const-string v5, "header"

    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    if-nez v2, :cond_1

    .line 14
    iget-object v5, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    const v6, 0x7f140627

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    :cond_1
    move-object v5, v9

    .line 15
    :goto_0
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 16
    iput-object v5, v4, Lcom/apple/android/music/x0;->y:Ljava/lang/String;

    .line 17
    iget-object v5, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    const v6, 0x7f050019

    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v5

    if-eqz v5, :cond_6

    if-eqz v1, :cond_2

    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v5

    goto :goto_1

    :cond_2
    move-object v5, v9

    .line 19
    :goto_1
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 20
    iput-object v5, v4, Lcom/apple/android/music/x0;->H:Ljava/lang/String;

    if-eqz v1, :cond_3

    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_4

    :cond_3
    const-string v5, "#00000000"

    .line 22
    :cond_4
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 23
    iput-object v5, v4, Lcom/apple/android/music/x0;->L:Ljava/lang/String;

    if-eqz v1, :cond_5

    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    move-result-object v5

    goto :goto_2

    :cond_5
    move-object v5, v9

    .line 25
    :goto_2
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 26
    iput-object v5, v4, Lcom/apple/android/music/x0;->M:Ljava/lang/String;

    .line 27
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;

    invoke-direct {v5, v0, v1, v2, v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/SocialProfile;ZLcom/apple/android/music/common/S0;)V

    .line 28
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 29
    iput-object v5, v4, Lcom/apple/android/music/x0;->k:Lcom/airbnb/epoxy/b0;

    goto :goto_3

    .line 30
    :cond_6
    new-instance v1, Lcom/apple/android/music/listennow/c;

    invoke-direct {v1, v2}, Lcom/apple/android/music/listennow/c;-><init>(Z)V

    .line 31
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 32
    iput-object v1, v4, Lcom/apple/android/music/x0;->k:Lcom/airbnb/epoxy/b0;

    .line 33
    :goto_3
    new-instance v1, Lcom/apple/android/music/listennow/f;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/listennow/f;-><init>(ZI)V

    .line 34
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    iput-object v1, v4, Lcom/apple/android/music/x0;->l:Lcom/airbnb/epoxy/g0;

    .line 36
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 37
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v1

    const/4 v10, 0x0

    if-eqz v1, :cond_7

    .line 38
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    move-result v1

    move v5, v1

    goto :goto_4

    :cond_7
    move v5, v10

    .line 39
    :goto_4
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mInflectionPtsLookupIds:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 40
    iget-object v1, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mUpcomingLiveEvents:Ljava/util/TreeSet;

    invoke-virtual {v1}, Ljava/util/TreeSet;->clear()V

    if-eqz p1, :cond_18

    .line 41
    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Iterable;

    .line 42
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    move v4, v10

    move v12, v4

    :goto_5
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_17

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v13, v4, 0x1

    if-ltz v4, :cond_16

    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getDisplayKind()Ljava/lang/String;

    move-result-object v2

    .line 44
    iget-object v3, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mCtx:Landroid/content/Context;

    invoke-direct {v0, v3, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getViewController(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;

    move-result-object v3

    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    const/4 v14, 0x1

    .line 46
    const-string v7, "ShelfItem"

    if-eqz v2, :cond_8

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v6

    const-string v15, "PosterItem"

    sparse-switch v6, :sswitch_data_0

    :cond_8
    move/from16 v16, v5

    :goto_6
    move-object v5, v3

    goto/16 :goto_b

    :sswitch_0
    const-string v6, "MusicNotesHeroShelf"

    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    if-eqz v8, :cond_9

    .line 47
    iget-boolean v2, v8, Lcom/apple/android/music/listennow/b;->a:Z

    if-ne v2, v14, :cond_9

    move-object/from16 v2, p3

    move v6, v5

    move v7, v14

    :goto_7
    move-object v5, v3

    move-object/from16 v3, p4

    goto :goto_8

    :cond_9
    move-object/from16 v2, p3

    move v6, v5

    move v7, v10

    goto :goto_7

    .line 48
    :goto_8
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildPowerSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z

    move-result v7

    move-object/from16 v0, p0

    move/from16 v16, v6

    move v6, v7

    :goto_9
    move-object v7, v15

    goto/16 :goto_e

    :cond_a
    move/from16 v16, v5

    move-object/from16 v0, p0

    goto :goto_6

    :sswitch_1
    move/from16 v16, v5

    move-object v5, v3

    .line 49
    const-string v0, "MusicSuperHeroShelf"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    move-object/from16 v0, p0

    goto :goto_b

    :cond_b
    if-eqz v8, :cond_c

    .line 50
    iget-boolean v0, v8, Lcom/apple/android/music/listennow/b;->a:Z

    if-ne v0, v14, :cond_c

    move-object/from16 v0, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move v6, v14

    goto :goto_a

    :cond_c
    move-object/from16 v0, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move v6, v10

    .line 51
    :goto_a
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildSuperHero(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V

    move v6, v10

    goto :goto_9

    :sswitch_2
    move/from16 v16, v5

    move-object v5, v3

    .line 52
    const-string v3, "MusicCircleCoverShelf"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_b

    .line 53
    :cond_d
    invoke-direct {v0, v1, v4, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildCircleCoverShelf(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V

    :goto_b
    move v6, v10

    goto/16 :goto_e

    :sswitch_3
    move/from16 v16, v5

    move-object v5, v3

    .line 54
    const-string v3, "MusicUpsellShelf"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_b

    .line 55
    :cond_e
    invoke-direct {v0, v1, v4, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildFriendsUpsell(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V

    .line 56
    const-string v7, "EditorialHero"

    goto :goto_b

    :sswitch_4
    move/from16 v16, v5

    move-object v5, v3

    .line 57
    const-string v3, "MusicConcertsEmptyShelf"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto :goto_b

    :cond_f
    if-eqz v8, :cond_10

    .line 58
    iget-object v2, v8, Lcom/apple/android/music/listennow/b;->b:Lj8/B;

    goto :goto_c

    :cond_10
    move-object v2, v9

    .line 59
    :goto_c
    invoke-direct {v0, v1, v4, v5, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildInContentConcertTooltip(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;Lj8/B;)V

    goto :goto_b

    :sswitch_5
    move/from16 v16, v5

    move-object v5, v3

    .line 60
    const-string v3, "MusicCoverShelf"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto :goto_b

    :cond_11
    if-eqz v8, :cond_12

    .line 61
    iget-object v2, v8, Lcom/apple/android/music/listennow/b;->b:Lj8/B;

    move-object v6, v2

    move v3, v4

    move-object v4, v5

    move/from16 v5, v16

    move-object/from16 v2, p3

    goto :goto_d

    :cond_12
    move-object v6, v9

    move-object/from16 v2, p3

    move v3, v4

    move-object v4, v5

    move/from16 v5, v16

    .line 62
    :goto_d
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildStandardSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z

    move-result v6

    move/from16 v16, v5

    move-object v5, v4

    move v4, v3

    goto :goto_e

    :sswitch_6
    move/from16 v16, v5

    move-object v5, v3

    .line 63
    const-string v3, "MusicSocialCardShelf"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_13

    goto :goto_b

    .line 64
    :cond_13
    invoke-direct {v0, v1, v4, v5}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildRecommendedFriendsSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V

    goto :goto_b

    .line 65
    :goto_e
    invoke-interface {v5, v7}, Lcom/apple/android/music/common/S0;->a(Ljava/lang/String;)V

    .line 66
    invoke-static {v1, v4}, Lcom/apple/android/music/metrics/c;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v5, v1}, Lcom/apple/android/music/common/R0;->p(Ljava/util/Map;)V

    if-nez v12, :cond_15

    if-eqz v6, :cond_14

    goto :goto_f

    :cond_14
    move v12, v10

    goto :goto_10

    :cond_15
    :goto_f
    move v12, v14

    :goto_10
    move v4, v13

    move/from16 v5, v16

    goto/16 :goto_5

    .line 67
    :cond_16
    invoke-static {}, Lbi/o;->z()V

    throw v9

    :cond_17
    move v10, v12

    :cond_18
    if-eqz v10, :cond_19

    .line 68
    invoke-direct {v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->listenToMediaLibraryState()V

    :cond_19
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5f3440b8 -> :sswitch_6
        -0x1caa5368 -> :sswitch_5
        0x77fe2f -> :sswitch_4
        0x230db678 -> :sswitch_3
        0x4fa041c8 -> :sswitch_2
        0x5522d27a -> :sswitch_1
        0x67cbc1f4 -> :sswitch_0
    .end sparse-switch
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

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
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mModelBuildLstnr:Lcom/airbnb/epoxy/c0;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$h0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$h0;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mModelBuildLstnr:Lcom/airbnb/epoxy/c0;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;

    .line 52
    .line 53
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const/4 p0, 0x0

    .line 68
    :goto_1
    if-eqz p0, :cond_2

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 72
    .line 73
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
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mModelBuildLstnr:Lcom/airbnb/epoxy/c0;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mModelBuildLstnr:Lcom/airbnb/epoxy/c0;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mParentVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMCompDisposable()LAh/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LAh/a;->d()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 44
    .line 45
    .line 46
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

.method public final onListenNowTabShown()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->refreshInflectionPoints()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final pauseMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mMotionMgrRegistry:LY7/b;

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
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->mEpoxyVisRegistry:Lc8/c;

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
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method
