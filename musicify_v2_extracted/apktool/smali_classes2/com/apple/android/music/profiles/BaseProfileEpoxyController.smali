.class public Lcom/apple/android/music/profiles/BaseProfileEpoxyController;
.super Lcom/airbnb/epoxy/Typed3EpoxyController;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/profiles/X;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/profiles/BaseProfileEpoxyController$a;,
        Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed3EpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/Boolean;",
        "Ljava/util/Set<",
        "Ljava/lang/String;",
        ">;>;",
        "Lcom/apple/android/music/profiles/X;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0010\t\n\u0002\u0008\u0012\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001f\n\u0002\u0018\u0002\n\u0002\u0008$\u0008\u0017\u0018\u0000 \u00c7\u00012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0004\u00c8\u0001\u00c9\u0001B/\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00032\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ3\u0010 \u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0004\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0004\u00a2\u0006\u0004\u0008\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u000b2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u00020\'2\u0006\u0010&\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014\u00a2\u0006\u0004\u0008.\u0010-J\u0017\u00101\u001a\u00020\u00142\u0008\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\u00083\u00104J\u001f\u00108\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00088\u00109J\u0019\u0010;\u001a\u00020\u00032\u0008\u0010:\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008;\u0010<J1\u0010=\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0004\u0008=\u0010!J\u0019\u0010>\u001a\u00020\u00142\u0008\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u001f\u0010A\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u0019\u0010C\u001a\u00020\u00142\u0008\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0004\u0008C\u0010?J\u0017\u0010D\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u0019\u0010F\u001a\u00020\u00142\u0008\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0004\u0008F\u0010?J\u0017\u0010G\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008G\u0010HJA\u0010L\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u000b2\n\u0008\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010N\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008N\u0010OJ\u001f\u0010Q\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ\u0017\u0010S\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u000f\u0010U\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008U\u0010VJ3\u0010W\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0002\u00a2\u0006\u0004\u0008W\u0010!J\u001f\u0010[\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002\u00a2\u0006\u0004\u0008^\u0010_J\u0017\u0010`\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002\u00a2\u0006\u0004\u0008`\u0010_J\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008a\u0010bJ9\u0010f\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00182\u0006\u0010d\u001a\u0002062\u0008\u0008\u0002\u0010e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008f\u0010gJ\u001f\u0010i\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010h\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008i\u0010jJI\u0010l\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000b2\n\u0008\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008l\u0010mJC\u0010n\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0008\u0008\u0002\u0010e\u001a\u00020\u000b2\n\u0008\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008n\u0010MJ\u001b\u0010q\u001a\u0004\u0018\u00010\u00052\u0008\u0010p\u001a\u0004\u0018\u00010oH\u0002\u00a2\u0006\u0004\u0008q\u0010rJ7\u0010s\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0008\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008s\u0010tJ7\u0010u\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0008\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008u\u0010tJ7\u0010v\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0008\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008v\u0010tJ7\u0010w\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0008\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008w\u0010tJ\u001f\u0010x\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008x\u0010BJA\u0010{\u001a\u00020\u00142\u0006\u0010y\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010:\u001a\u00020\u00022\u0006\u0010z\u001a\u00020\u000b2\u0008\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008{\u0010|J \u0010\u007f\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\u00022\u0006\u0010~\u001a\u00020\u0003H\u0002\u00a2\u0006\u0005\u0008\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\u00032\u0006\u0010}\u001a\u00020\u0002H\u0002\u00a2\u0006\u0005\u0008\u0081\u0001\u0010<J,\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010\u0082\u00012\u0008\u0010J\u001a\u0004\u0018\u00010\u0005H\u0002\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u0015\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001J4\u0010\u0089\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u00012\u0008\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010z\u001a\u00020\u000bH\u0002\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\u0008\u001a\u00020\u00078\u0004X\u0084\u0004\u00a2\u0006\u000f\n\u0005\u0008\u0008\u0010\u008b\u0001\u001a\u0006\u0008\u008c\u0001\u0010\u008d\u0001R)\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\n\u0010\u008e\u0001\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001\"\u0006\u0008\u0091\u0001\u0010\u0092\u0001R&\u0010\u000c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0005\u0008\u000c\u0010\u0093\u0001\u001a\u0005\u0008\u0094\u0001\u0010V\"\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0004X\u0084\u0004\u00a2\u0006\u000f\n\u0005\u0008\u000e\u0010\u0097\u0001\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u0093\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009b\u0001\u0010\u0093\u0001R\u001f\u0010\u009c\u0001\u001a\u0002068\u0004X\u0084\u0004\u00a2\u0006\u0010\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001\u001a\u0006\u0008\u009e\u0001\u0010\u009f\u0001R\u001b\u0010\u00a0\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R\u001b\u0010\u00a2\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R\u001b\u0010\u00a4\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001R\u0018\u0010\u00a7\u0001\u001a\u00030\u00a6\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001R \u0010\u00ad\u0001\u001a\u00020\'8DX\u0084\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001\u001a\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001R(\u0010\u00ae\u0001\u001a\u00020\u00028\u0004@\u0004X\u0084.\u00a2\u0006\u0017\n\u0006\u0008\u00ae\u0001\u0010\u00af\u0001\u001a\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001\"\u0005\u0008\u00b2\u0001\u0010ER/\u0010\u0012\u001a\u00020\u00032\u0007\u0010\u00b3\u0001\u001a\u00020\u00038\u0004@DX\u0084\u000e\u00a2\u0006\u0016\n\u0005\u0008\u0012\u0010\u00b4\u0001\u001a\u0005\u0008\u0012\u0010\u00b5\u0001\"\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001R-\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0013\u0010\u00b8\u0001\u001a\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001\"\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001R*\u0010\u00bd\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00bd\u0001\u0010\u00a3\u0001\u001a\u0006\u0008\u00be\u0001\u0010\u00bf\u0001\"\u0005\u0008\u00c0\u0001\u0010?R\u0017\u0010\u00c1\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c1\u0001\u0010\u0093\u0001R\u0017\u0010\u00c2\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c2\u0001\u0010\u0093\u0001R(\u0010\u00c3\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00c3\u0001\u0010\u0093\u0001\u001a\u0005\u0008\u00c4\u0001\u0010V\"\u0006\u0008\u00c5\u0001\u0010\u0096\u0001R\u0019\u0010\u00c6\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c6\u0001\u0010\u00b4\u0001\u00a8\u0006\u00ca\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;",
        "Lcom/airbnb/epoxy/Typed3EpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "",
        "",
        "Lcom/apple/android/music/profiles/X;",
        "Landroid/content/Context;",
        "ctx",
        "LJ9/a;",
        "editSession",
        "",
        "numOfFragmentsToPop",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;",
        "controllerCallbacks",
        "<init>",
        "(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V",
        "data",
        "isAddMusicMode",
        "selectedItemIds",
        "",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V",
        "key",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "relationship",
        "shelfIndex",
        "populateViews",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V",
        "addAboutSection",
        "()V",
        "titleToOverride",
        "configureHeaderImpressions",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V",
        "configureAboutImpression",
        "id",
        "onOptionSelectedToolbar",
        "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "context",
        "Lcom/apple/android/music/common/t0;",
        "getViewController",
        "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "LN8/d;",
        "metricImpressionLogger",
        "setImpressionLogger",
        "(LN8/d;)V",
        "getImpressionLogger",
        "()LN8/d;",
        "targetViewId",
        "",
        "percentage",
        "onTitleScrolled",
        "(IF)V",
        "entity",
        "isActionbarOverlay",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "onConfigureHeaderImpressions",
        "onLogItemDurationOnScreenById",
        "(Ljava/lang/String;)V",
        "relationshipKey",
        "onConfigureImpressions",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "onAddToCurrentlyVisibleIds",
        "onLogItemDurationOnScreen",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "onRemoveFromCurrentlyVisibleIds",
        "getConcertItemsToDisplay",
        "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "itemIndex",
        "relationshipTitle",
        "Lcom/airbnb/epoxy/w;",
        "addConcertModel",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;",
        "showViewHeader",
        "(Ljava/lang/String;)Z",
        "relationships",
        "isChevronVisible",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z",
        "hasMoreConcertsThanDisplayLimit",
        "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z",
        "getMaxConcertDisplayCount",
        "()I",
        "addViewHeader",
        "Landroid/view/View;",
        "view",
        "roomUrl",
        "onConcertHeaderClicked",
        "(Landroid/view/View;Ljava/lang/String;)V",
        "v",
        "adjustForSimilarArtistHeader",
        "(Landroid/view/View;)V",
        "undoSimilarArtistHeaderAdjustments",
        "bottomPadding",
        "(Ljava/lang/String;)I",
        "relationshipValue",
        "numViewsToShowOnScreen",
        "numRows",
        "addAbsolutePeekCarousel",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V",
        "endSpacing",
        "getPeek",
        "(Ljava/lang/String;I)I",
        "index",
        "addSwipingChartItemA2",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;",
        "addLargeListD3BindingModel",
        "",
        "durationInMilliseconds",
        "getVideoDuration",
        "(Ljava/lang/Long;)Ljava/lang/String;",
        "addStackedGridFVideoBindingModel",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;",
        "addSwipingGridACatalogOnlyModel",
        "addSwipingGridBBindingModel",
        "addFeatureBindingModel",
        "configureImpressions",
        "relationShipKey",
        "position",
        "setOnClickListeners",
        "(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V",
        "item",
        "isAdded",
        "addItemToEditSession",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V",
        "isItemInEditSession",
        "",
        "",
        "getActionDetails",
        "(Ljava/lang/String;)Ljava/util/Map;",
        "LZ6/f;",
        "getTopSongsDataSource",
        "()LZ6/f;",
        "getParentLocationMetrics",
        "(Ljava/lang/String;I)Ljava/util/Map;",
        "Landroid/content/Context;",
        "getCtx",
        "()Landroid/content/Context;",
        "LJ9/a;",
        "getEditSession",
        "()LJ9/a;",
        "setEditSession",
        "(LJ9/a;)V",
        "I",
        "getNumOfFragmentsToPop",
        "setNumOfFragmentsToPop",
        "(I)V",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;",
        "getControllerCallbacks",
        "()Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;",
        "numberOfColumnWideForAboutSection",
        "standardSwooshItemCountOnScreen",
        "widthRatio",
        "F",
        "getWidthRatio",
        "()F",
        "latestReleaseRelationship",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "latestReleaseKey",
        "Ljava/lang/String;",
        "impressionLogger",
        "LN8/d;",
        "Ljava/text/Format;",
        "RELEASE_YEAR_FORMAT",
        "Ljava/text/Format;",
        "profilePageViewController$delegate",
        "Lai/k;",
        "getProfilePageViewController",
        "()Lcom/apple/android/music/common/t0;",
        "profilePageViewController",
        "currentData",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getCurrentData",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setCurrentData",
        "value",
        "Z",
        "()Z",
        "setAddMusicMode",
        "(Z)V",
        "Ljava/util/Set;",
        "getSelectedItemIds",
        "()Ljava/util/Set;",
        "setSelectedItemIds",
        "(Ljava/util/Set;)V",
        "recommendationId",
        "getRecommendationId",
        "()Ljava/lang/String;",
        "setRecommendationId",
        "itemSpacing",
        "peek",
        "firstConcertShelfEpoxyIndex",
        "getFirstConcertShelfEpoxyIndex",
        "setFirstConcertShelfEpoxyIndex",
        "firstConcertShelfIsReached",
        "Companion",
        "b",
        "a",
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

.field public static final ABOUT_SECTION_IMPRESSION_METRIC_ID:Ljava/lang/String; = "notes"

.field public static final ALL_UPCOMING_CONCERTS:Ljava/lang/String; = "all-upcoming-concerts"

.field public static final APPEARS_ON_ALBUMS:Ljava/lang/String; = "appears-on-albums"

.field public static final ARTISTS_TOP_SONGS_VIEW_LIMIT:I = 0x18

.field public static final COMPILATION_ALBUMS:Ljava/lang/String; = "compilation-albums"

.field public static final Companion:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$a;

.field public static final FEATURED_ALBUMS:Ljava/lang/String; = "featured-albums"

.field public static final FEATURED_PLAYLISTS:Ljava/lang/String; = "featured-playlists"

.field public static final FEATURED_RELEASE:Ljava/lang/String; = "featured-release"

.field public static final FULL_ALBUMS:Ljava/lang/String; = "full-albums"

.field public static final LATEST_RELEASE:Ljava/lang/String; = "latest-release"

.field public static final LIVE_ALBUMS:Ljava/lang/String; = "live-albums"

.field public static final MORE_TO_HEAR:Ljava/lang/String; = "more-to-hear"

.field public static final MORE_TO_SEE:Ljava/lang/String; = "more-to-see"

.field public static final MUSIC_VIDEOS:Ljava/lang/String; = "music-videos"

.field public static final NEARBY_UPCOMING_CONCERTS:Ljava/lang/String; = "nearby-upcoming-concerts"

.field public static final PHONE_LAYOUT_CONCERTS_PER_ROW:I = 0x5

.field public static final PLAYLISTS:Ljava/lang/String; = "playlists"

.field private static final PLAYLIST_FLOW_TRACK_SWOOSH_COLUMNS_ON_SCREEN:I = 0x1

.field public static final RADIO_SHOWS:Ljava/lang/String; = "radio-shows"

.field public static final RL_LATEST_RELEASES:Ljava/lang/String; = "latest-releases"

.field public static final RL_TOP_RELEASES:Ljava/lang/String; = "top-releases"

.field public static final SIMILAR_ARTISTS:Ljava/lang/String; = "similar-artists"

.field public static final SINGLES:Ljava/lang/String; = "singles"

.field public static final TABLET_LAYOUT_CONCERTS_PER_ROW:I = 0x4

.field private static final TAG:Ljava/lang/String; = "BaseProfileEpoxyController"

.field public static final TOP_MUSIC_VIDEOS:Ljava/lang/String; = "top-music-videos"

.field public static final TOP_SONGS:Ljava/lang/String; = "top-songs"


# instance fields
.field private final RELEASE_YEAR_FORMAT:Ljava/text/Format;

.field private final controllerCallbacks:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;

.field private final ctx:Landroid/content/Context;

.field protected currentData:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private editSession:LJ9/a;

.field private firstConcertShelfEpoxyIndex:I

.field private firstConcertShelfIsReached:Z

.field private impressionLogger:LN8/d;

.field private isAddMusicMode:Z

.field private final itemSpacing:I

.field private latestReleaseKey:Ljava/lang/String;

.field private latestReleaseRelationship:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field private numOfFragmentsToPop:I

.field private final numberOfColumnWideForAboutSection:I

.field private final peek:I

.field private final profilePageViewController$delegate:Lai/k;

.field private recommendationId:Ljava/lang/String;

.field private selectedItemIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private standardSwooshItemCountOnScreen:I

.field private final widthRatio:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->Companion:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V
    .locals 1

    const-string v0, "ctx"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed3EpoxyController;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 5
    iput p3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->numOfFragmentsToPop:I

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->controllerCallbacks:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f0b006d

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->numberOfColumnWideForAboutSection:I

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const p4, 0x7f0b001f

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getInteger(I)I

    move-result p3

    iput p3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->standardSwooshItemCountOnScreen:I

    int-to-float p2, p2

    int-to-float p3, p3

    div-float/2addr p2, p3

    .line 9
    iput p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->widthRatio:F

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object p2

    .line 12
    new-instance p3, Lr2/f;

    const/4 p3, 0x0

    .line 13
    invoke-virtual {p2, p3}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object p2

    const/4 p3, 0x1

    .line 14
    invoke-static {p3, p2}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    move-result-object p2

    const-string p3, "getDateInstance(...)"

    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 15
    new-instance p2, LBa/P;

    const/4 p3, 0x5

    invoke-direct {p2, p0, p3}, LBa/P;-><init>(Ljava/lang/Object;I)V

    invoke-static {p2}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->profilePageViewController$delegate:Lai/k;

    .line 16
    new-instance p2, Ljava/util/LinkedHashSet;

    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f07012d

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->itemSpacing:I

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f07012e

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->peek:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    const/4 p3, 0x0

    .line 1
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;-><init>(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V

    return-void
.end method

.method public static synthetic A(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/A1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel$lambda$28(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/A1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners$lambda$49(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic C(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingChartItemA2$lambda$23$lambda$22$lambda$21(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridACatalogOnlyModel$lambda$40(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setOnClickListeners(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v5, p5

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    iget-boolean v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfIsReached:Z

    .line 9
    .line 10
    const/4 v8, 0x1

    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    iget v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfEpoxyIndex:I

    .line 14
    .line 15
    add-int/2addr v3, v8

    .line 16
    iput v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfEpoxyIndex:I

    .line 17
    .line 18
    :cond_0
    const-string v9, "nearby-upcoming-concerts"

    .line 19
    .line 20
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const-string v10, "all-upcoming-concerts"

    .line 25
    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    :cond_1
    iput-boolean v8, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfIsReached:Z

    .line 35
    .line 36
    :cond_2
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    .line 39
    move-result-object v11

    .line 40
    if-eqz v11, :cond_19

    .line 41
    .line 42
    array-length v3, v11

    .line 43
    if-nez v3, :cond_3

    .line 44
    .line 45
    goto/16 :goto_14

    .line 46
    .line 47
    :cond_3
    new-instance v12, Lc8/a;

    .line 48
    .line 49
    invoke-direct {v12}, Lc8/a;-><init>()V

    .line 50
    .line 51
    .line 52
    new-array v3, v8, [Ljava/lang/CharSequence;

    .line 53
    .line 54
    aput-object v1, v3, v2

    .line 55
    .line 56
    const-string v4, "abs"

    .line 57
    .line 58
    invoke-virtual {v12, v4, v3}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v12, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 62
    .line 63
    .line 64
    new-instance v3, LD9/m;

    .line 65
    .line 66
    invoke-direct {v3, v1, v0}, LD9/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v12, v3}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 70
    .line 71
    .line 72
    new-instance v3, LJ3/h;

    .line 73
    .line 74
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v12, v3}, Lc8/a;->I(Lcom/airbnb/epoxy/g0;)Lc8/a;

    .line 78
    .line 79
    .line 80
    iget-object v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-boolean v4, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 87
    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    const v4, 0x7f070527

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    const v4, 0x7f07013a

    .line 95
    .line 96
    .line 97
    :goto_0
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    const-string v7, "top-songs"

    .line 102
    .line 103
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-nez v4, :cond_5

    .line 108
    .line 109
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-nez v4, :cond_5

    .line 114
    .line 115
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-nez v4, :cond_5

    .line 120
    .line 121
    iget v4, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->itemSpacing:I

    .line 122
    .line 123
    move/from16 v18, v4

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_5
    move/from16 v18, v2

    .line 127
    .line 128
    :goto_1
    const-string v6, "latest-release"

    .line 129
    .line 130
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    const-string v13, "featured-release"

    .line 135
    .line 136
    if-nez v4, :cond_7

    .line 137
    .line 138
    invoke-static {v1, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-eqz v4, :cond_6

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_6
    iget-object v4, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 146
    .line 147
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    const v14, 0x7f0705cc

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    :goto_2
    move v15, v4

    .line 159
    goto :goto_4

    .line 160
    :cond_7
    :goto_3
    iget-object v4, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 161
    .line 162
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    const v14, 0x7f0700e6

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    goto :goto_2

    .line 174
    :goto_4
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    const v14, -0x62951e98

    .line 179
    .line 180
    .line 181
    if-eq v4, v14, :cond_a

    .line 182
    .line 183
    const v14, -0x4e4e907a

    .line 184
    .line 185
    .line 186
    if-eq v4, v14, :cond_9

    .line 187
    .line 188
    const v14, 0x538623c1

    .line 189
    .line 190
    .line 191
    if-eq v4, v14, :cond_8

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_8
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    if-eqz v4, :cond_b

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_9
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-nez v4, :cond_c

    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_a
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-nez v4, :cond_c

    .line 213
    .line 214
    :cond_b
    :goto_5
    move v14, v3

    .line 215
    goto :goto_7

    .line 216
    :cond_c
    :goto_6
    iget-object v4, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 217
    .line 218
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    const v14, 0x7f070194

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    sub-int v4, v3, v4

    .line 230
    .line 231
    move v14, v4

    .line 232
    :goto_7
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getPeek(Ljava/lang/String;I)I

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    invoke-virtual {v12, v4}, Lc8/a;->L(I)Lc8/a;

    .line 237
    .line 238
    .line 239
    move-object v4, v13

    .line 240
    new-instance v13, Lcom/airbnb/epoxy/Carousel$b;

    .line 241
    .line 242
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->bottomPadding(Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result v17

    .line 246
    move/from16 v16, v3

    .line 247
    .line 248
    invoke-direct/range {v13 .. v18}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v12, v13}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 252
    .line 253
    .line 254
    move/from16 v13, p4

    .line 255
    .line 256
    invoke-virtual {v12, v13}, Lc8/a;->D(I)Lc8/a;

    .line 257
    .line 258
    .line 259
    move/from16 v3, p3

    .line 260
    .line 261
    invoke-virtual {v12, v3}, Lc8/a;->G(F)Lc8/a;

    .line 262
    .line 263
    .line 264
    new-instance v14, Ljava/util/ArrayList;

    .line 265
    .line 266
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 267
    .line 268
    .line 269
    array-length v15, v11

    .line 270
    move v3, v2

    .line 271
    :goto_8
    if-ge v2, v15, :cond_18

    .line 272
    .line 273
    move/from16 v16, v2

    .line 274
    .line 275
    aget-object v2, v11, v16

    .line 276
    .line 277
    add-int/lit8 v17, v3, 0x1

    .line 278
    .line 279
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 280
    .line 281
    .line 282
    move-result v18

    .line 283
    sparse-switch v18, :sswitch_data_0

    .line 284
    .line 285
    .line 286
    :goto_9
    move-object v13, v6

    .line 287
    move-object/from16 v18, v7

    .line 288
    .line 289
    move/from16 v19, v8

    .line 290
    .line 291
    move-object v8, v4

    .line 292
    goto/16 :goto_11

    .line 293
    .line 294
    :sswitch_0
    const-string v3, "singles"

    .line 295
    .line 296
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    if-nez v3, :cond_f

    .line 301
    .line 302
    goto :goto_9

    .line 303
    :sswitch_1
    const-string v3, "featured-playlists"

    .line 304
    .line 305
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    if-nez v3, :cond_f

    .line 310
    .line 311
    goto :goto_9

    .line 312
    :sswitch_2
    const-string v3, "more-to-see"

    .line 313
    .line 314
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v3

    .line 318
    if-nez v3, :cond_d

    .line 319
    .line 320
    goto :goto_9

    .line 321
    :cond_d
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-direct {v0, v1, v2, v3, v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addStackedGridFVideoBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    :goto_a
    move-object v13, v6

    .line 330
    move-object/from16 v18, v7

    .line 331
    .line 332
    move/from16 v19, v8

    .line 333
    .line 334
    move-object v8, v4

    .line 335
    goto/16 :goto_13

    .line 336
    .line 337
    :sswitch_3
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    if-nez v3, :cond_e

    .line 342
    .line 343
    goto :goto_9

    .line 344
    :cond_e
    move-object v13, v6

    .line 345
    move/from16 v19, v8

    .line 346
    .line 347
    move-object v8, v4

    .line 348
    goto/16 :goto_10

    .line 349
    .line 350
    :sswitch_4
    const-string v3, "full-albums"

    .line 351
    .line 352
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    if-nez v3, :cond_f

    .line 357
    .line 358
    goto :goto_9

    .line 359
    :sswitch_5
    const-string v3, "live-albums"

    .line 360
    .line 361
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-nez v3, :cond_f

    .line 366
    .line 367
    goto :goto_9

    .line 368
    :sswitch_6
    const-string v3, "similar-artists"

    .line 369
    .line 370
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    if-nez v3, :cond_f

    .line 375
    .line 376
    goto :goto_9

    .line 377
    :sswitch_7
    const-string v3, "appears-on-albums"

    .line 378
    .line 379
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    if-nez v3, :cond_f

    .line 384
    .line 385
    goto :goto_9

    .line 386
    :sswitch_8
    const-string v3, "music-videos"

    .line 387
    .line 388
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v3

    .line 392
    if-nez v3, :cond_f

    .line 393
    .line 394
    goto :goto_9

    .line 395
    :sswitch_9
    const-string v3, "latest-releases"

    .line 396
    .line 397
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    if-nez v3, :cond_e

    .line 402
    .line 403
    goto :goto_9

    .line 404
    :sswitch_a
    const-string v3, "more-to-hear"

    .line 405
    .line 406
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v3

    .line 410
    if-nez v3, :cond_f

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :sswitch_b
    const-string v3, "compilation-albums"

    .line 414
    .line 415
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v3

    .line 419
    if-nez v3, :cond_f

    .line 420
    .line 421
    goto/16 :goto_9

    .line 422
    .line 423
    :cond_f
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    invoke-direct {v0, v1, v2, v3, v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridBBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    goto :goto_a

    .line 432
    :sswitch_c
    const-string v3, "top-music-videos"

    .line 433
    .line 434
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    if-nez v3, :cond_10

    .line 439
    .line 440
    goto/16 :goto_9

    .line 441
    .line 442
    :cond_10
    move-object v13, v6

    .line 443
    move/from16 v19, v8

    .line 444
    .line 445
    move-object v8, v4

    .line 446
    goto/16 :goto_f

    .line 447
    .line 448
    :sswitch_d
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v18

    .line 452
    if-nez v18, :cond_11

    .line 453
    .line 454
    goto/16 :goto_9

    .line 455
    .line 456
    :cond_11
    move-object/from16 v18, v4

    .line 457
    .line 458
    goto :goto_b

    .line 459
    :sswitch_e
    const-string v3, "top-releases"

    .line 460
    .line 461
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    if-nez v3, :cond_12

    .line 466
    .line 467
    goto/16 :goto_9

    .line 468
    .line 469
    :cond_12
    move-object v13, v6

    .line 470
    move-object/from16 v18, v7

    .line 471
    .line 472
    move/from16 v19, v8

    .line 473
    .line 474
    move-object v8, v4

    .line 475
    goto/16 :goto_12

    .line 476
    .line 477
    :sswitch_f
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v18

    .line 481
    if-nez v18, :cond_11

    .line 482
    .line 483
    goto/16 :goto_9

    .line 484
    .line 485
    :goto_b
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v4

    .line 489
    move/from16 v19, v8

    .line 490
    .line 491
    move-object/from16 v8, v18

    .line 492
    .line 493
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addConcertModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    move-object/from16 v0, p0

    .line 498
    .line 499
    move/from16 v5, p5

    .line 500
    .line 501
    move-object v13, v6

    .line 502
    :goto_c
    move-object/from16 v18, v7

    .line 503
    .line 504
    goto/16 :goto_13

    .line 505
    .line 506
    :sswitch_10
    move/from16 v19, v8

    .line 507
    .line 508
    move-object v8, v4

    .line 509
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    move-result v0

    .line 513
    if-nez v0, :cond_13

    .line 514
    .line 515
    move-object/from16 v0, p0

    .line 516
    .line 517
    move/from16 v5, p5

    .line 518
    .line 519
    move-object v13, v6

    .line 520
    :goto_d
    move-object/from16 v18, v7

    .line 521
    .line 522
    goto/16 :goto_11

    .line 523
    .line 524
    :cond_13
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v5

    .line 528
    move-object/from16 v0, p0

    .line 529
    .line 530
    move v4, v13

    .line 531
    move-object v13, v6

    .line 532
    move/from16 v6, p5

    .line 533
    .line 534
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingChartItemA2(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    move v5, v6

    .line 539
    goto :goto_c

    .line 540
    :sswitch_11
    move-object v13, v6

    .line 541
    move/from16 v19, v8

    .line 542
    .line 543
    move-object v8, v4

    .line 544
    const-string v3, "radio-shows"

    .line 545
    .line 546
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 547
    .line 548
    .line 549
    move-result v3

    .line 550
    if-nez v3, :cond_14

    .line 551
    .line 552
    :goto_e
    goto :goto_d

    .line 553
    :sswitch_12
    move-object v13, v6

    .line 554
    move/from16 v19, v8

    .line 555
    .line 556
    move-object v8, v4

    .line 557
    const-string v3, "featured-albums"

    .line 558
    .line 559
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    move-result v3

    .line 563
    if-nez v3, :cond_14

    .line 564
    .line 565
    goto :goto_e

    .line 566
    :cond_14
    :goto_f
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v3

    .line 570
    invoke-direct {v0, v1, v2, v3, v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addFeatureBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 571
    .line 572
    .line 573
    move-result-object v2

    .line 574
    goto :goto_c

    .line 575
    :sswitch_13
    move-object v13, v6

    .line 576
    move/from16 v19, v8

    .line 577
    .line 578
    move-object v8, v4

    .line 579
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 580
    .line 581
    .line 582
    move-result v3

    .line 583
    if-nez v3, :cond_15

    .line 584
    .line 585
    goto :goto_e

    .line 586
    :cond_15
    :goto_10
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v4

    .line 590
    move-object v3, v7

    .line 591
    const/4 v7, 0x0

    .line 592
    move-object v6, v3

    .line 593
    const/4 v3, 0x0

    .line 594
    move-object/from16 v18, v6

    .line 595
    .line 596
    const/4 v6, 0x4

    .line 597
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;IILjava/lang/Object;)Lcom/airbnb/epoxy/w;

    .line 598
    .line 599
    .line 600
    move-result-object v2

    .line 601
    goto :goto_13

    .line 602
    :sswitch_14
    move-object v13, v6

    .line 603
    move-object/from16 v18, v7

    .line 604
    .line 605
    move/from16 v19, v8

    .line 606
    .line 607
    move-object v8, v4

    .line 608
    const-string v3, "playlists"

    .line 609
    .line 610
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    move-result v3

    .line 614
    if-nez v3, :cond_16

    .line 615
    .line 616
    :goto_11
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v3

    .line 626
    invoke-direct {v0, v1, v2, v3, v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridBBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 627
    .line 628
    .line 629
    const/4 v2, 0x0

    .line 630
    goto :goto_13

    .line 631
    :cond_16
    :goto_12
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v3

    .line 635
    invoke-direct {v0, v1, v2, v3, v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridACatalogOnlyModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 636
    .line 637
    .line 638
    move-result-object v2

    .line 639
    :goto_13
    if-eqz v2, :cond_17

    .line 640
    .line 641
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 642
    .line 643
    .line 644
    :cond_17
    add-int/lit8 v2, v16, 0x1

    .line 645
    .line 646
    move-object v4, v8

    .line 647
    move-object v6, v13

    .line 648
    move/from16 v3, v17

    .line 649
    .line 650
    move-object/from16 v7, v18

    .line 651
    .line 652
    move/from16 v8, v19

    .line 653
    .line 654
    move/from16 v13, p4

    .line 655
    .line 656
    goto/16 :goto_8

    .line 657
    .line 658
    :cond_18
    invoke-virtual {v12, v14}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 659
    .line 660
    .line 661
    invoke-interface {v0, v12}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 662
    .line 663
    .line 664
    :cond_19
    :goto_14
    return-void

    .line 665
    :sswitch_data_0
    .sparse-switch
        -0x6f36471f -> :sswitch_14
        -0x62951e98 -> :sswitch_13
        -0x59a0999d -> :sswitch_12
        -0x591a7b3c -> :sswitch_11
        -0x4e4e907a -> :sswitch_10
        -0x4aa1c3b0 -> :sswitch_f
        -0x250ab53c -> :sswitch_e
        -0xd07390e -> :sswitch_d
        0x1263a978 -> :sswitch_c
        0x15064b2e -> :sswitch_b
        0x187daf88 -> :sswitch_a
        0x1d3e54d2 -> :sswitch_9
        0x2817b400 -> :sswitch_8
        0x319fa603 -> :sswitch_7
        0x34e5a82a -> :sswitch_6
        0x4e1b67e5 -> :sswitch_5
        0x50ac68e2 -> :sswitch_4
        0x538623c1 -> :sswitch_3
        0x6c253f79 -> :sswitch_2
        0x79aa9e02 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method

.method public static synthetic addAbsolutePeekCarousel$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FIIILjava/lang/Object;)V
    .locals 6

    .line 1
    if-nez p7, :cond_1

    .line 2
    .line 3
    and-int/lit8 p6, p6, 0x8

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x1

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move v4, p4

    .line 13
    move v5, p5

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: addAbsolutePeekCarousel"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method private static final addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V
    .locals 0

    .line 1
    const-string p2, "similar-artists"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p1, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 10
    .line 11
    const p1, 0x7f0603f0

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/content/Context;->getColor(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-virtual {p3, p0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private static final addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$16(Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private final addConcertModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p2, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v3, p2

    .line 8
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v3, v2

    .line 12
    :goto_0
    if-eqz v3, :cond_1

    .line 13
    .line 14
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v3, v2

    .line 20
    :goto_1
    if-eqz v1, :cond_2

    .line 21
    .line 22
    move-object v1, p2

    .line 23
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move-object v1, v2

    .line 27
    :goto_2
    if-eqz v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStructuredAddress()Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getCity()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    move-object v1, v2

    .line 53
    :goto_3
    if-eqz v3, :cond_4

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/time/LocalDateTime;->getMonth()Ljava/time/Month;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    sget-object v5, Ljava/time/format/TextStyle;->SHORT_STANDALONE:Ljava/time/format/TextStyle;

    .line 62
    .line 63
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v4, v5, v6}, Ljava/time/Month;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    move-object v4, v2

    .line 73
    :goto_4
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-static {v5}, Ljava/text/NumberFormat;->getInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    if-eqz v3, :cond_5

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/time/LocalDateTime;->getDayOfMonth()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v5, v3}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    goto :goto_5

    .line 96
    :cond_5
    move-object v3, v2

    .line 97
    :goto_5
    new-instance v5, Lcom/apple/android/music/N;

    .line 98
    .line 99
    invoke-direct {v5}, Lcom/apple/android/music/N;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    new-array v7, v0, [Ljava/lang/CharSequence;

    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    aput-object v6, v7, v8

    .line 110
    .line 111
    invoke-virtual {v5, p1, v7}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 115
    .line 116
    .line 117
    iput-object v1, v5, Lcom/apple/android/music/N;->x:Ljava/lang/String;

    .line 118
    .line 119
    iget-object v1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 120
    .line 121
    const-string v6, "context"

    .line 122
    .line 123
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    instance-of v6, p2, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 127
    .line 128
    if-eqz v6, :cond_6

    .line 129
    .line 130
    move-object v6, p2

    .line 131
    check-cast v6, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_6
    move-object v6, v2

    .line 135
    :goto_6
    if-eqz v6, :cond_7

    .line 136
    .line 137
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    if-eqz v6, :cond_7

    .line 142
    .line 143
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    :cond_7
    invoke-static {v1, p2, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->b(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    new-instance v1, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    if-eqz v2, :cond_9

    .line 157
    .line 158
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-eqz v6, :cond_8

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_8
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    :cond_9
    :goto_7
    if-eqz v0, :cond_c

    .line 169
    .line 170
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_a

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_a
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-lez v2, :cond_b

    .line 182
    .line 183
    const-string v2, " \u2022 "

    .line 184
    .line 185
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    :cond_b
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    :cond_c
    :goto_8
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 196
    .line 197
    .line 198
    iput-object v0, v5, Lcom/apple/android/music/N;->y:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 201
    .line 202
    .line 203
    iput-object v4, v5, Lcom/apple/android/music/N;->H:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 206
    .line 207
    .line 208
    iput-object v3, v5, Lcom/apple/android/music/N;->L:Ljava/lang/String;

    .line 209
    .line 210
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object p3

    .line 214
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 215
    .line 216
    .line 217
    iput-object p3, v5, Lcom/apple/android/music/N;->M:Ljava/lang/Integer;

    .line 218
    .line 219
    new-instance v6, Lcom/apple/android/music/profiles/x;

    .line 220
    .line 221
    move-object v7, p0

    .line 222
    move-object v8, p1

    .line 223
    move-object v9, p2

    .line 224
    move-object/from16 v10, p4

    .line 225
    .line 226
    move/from16 v11, p5

    .line 227
    .line 228
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/profiles/x;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 232
    .line 233
    .line 234
    iput-object v6, v5, Lcom/apple/android/music/N;->k:Lcom/apple/android/music/profiles/x;

    .line 235
    .line 236
    new-instance p3, Lcom/apple/android/music/profiles/y;

    .line 237
    .line 238
    invoke-direct {p3, p2, p0, p1}, Lcom/apple/android/music/profiles/y;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 242
    .line 243
    .line 244
    iput-object p3, v5, Lcom/apple/android/music/N;->l:Lcom/apple/android/music/profiles/y;

    .line 245
    .line 246
    return-object v5
.end method

.method public static synthetic addConcertModel$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;IILjava/lang/Object;)Lcom/airbnb/epoxy/w;
    .locals 6

    .line 1
    if-nez p7, :cond_1

    .line 2
    .line 3
    and-int/lit8 p6, p6, 0x8

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move-object v4, p4

    .line 13
    move v5, p5

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addConcertModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    .line 21
    const-string p1, "Super calls with default arguments not supported in this target, function: addConcertModel"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method private static final addConcertModel$lambda$4(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/N;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/Y1;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/Y1;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_1

    .line 12
    .line 13
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    const-string p6, "getRoot(...)"

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    new-instance p0, Lcom/apple/android/music/listennow/n;

    .line 30
    .line 31
    invoke-direct {p0, v3, v0, v4}, Lcom/apple/android/music/listennow/n;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p5, Lq8/Y1;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 35
    .line 36
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v0, p0

    .line 41
    move-object v1, p1

    .line 42
    move-object v3, p2

    .line 43
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method private static final addConcertModel$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;ILandroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, p0, p3, p2, v0}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static final addConcertModel$lambda$5(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/N;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addFeatureBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lka/d;->a:Lai/t;

    .line 2
    .line 3
    invoke-static {p2}, Lka/d$a;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v1, v2

    .line 26
    :goto_0
    const-string v3, "featured-albums"

    .line 27
    .line 28
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/a0;

    .line 39
    .line 40
    invoke-direct {v4}, Lcom/apple/android/music/a0;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    const/4 v6, 0x1

    .line 48
    new-array v6, v6, [Ljava/lang/CharSequence;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    aput-object v5, v6, v7

    .line 52
    .line 53
    invoke-virtual {v4, p1, v6}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 61
    .line 62
    .line 63
    iput-object v5, v4, Lcom/apple/android/music/a0;->x:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 70
    .line 71
    .line 72
    iput-boolean v5, v4, Lcom/apple/android/music/a0;->U:Z

    .line 73
    .line 74
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 79
    .line 80
    .line 81
    iput-boolean v5, v4, Lcom/apple/android/music/a0;->T:Z

    .line 82
    .line 83
    if-eqz v3, :cond_1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move-object v2, v0

    .line 87
    :goto_1
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 88
    .line 89
    .line 90
    iput-object v2, v4, Lcom/apple/android/music/a0;->y:Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v3, :cond_2

    .line 93
    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_2

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_2
    move-object v0, v1

    .line 104
    :cond_3
    :goto_2
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 105
    .line 106
    .line 107
    iput-object v0, v4, Lcom/apple/android/music/a0;->H:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 114
    .line 115
    .line 116
    iput-object v0, v4, Lcom/apple/android/music/a0;->M:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 127
    .line 128
    .line 129
    iput-object v0, v4, Lcom/apple/android/music/a0;->L:Ljava/lang/Integer;

    .line 130
    .line 131
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 136
    .line 137
    .line 138
    iput v0, v4, Lcom/apple/android/music/a0;->Q:F

    .line 139
    .line 140
    new-instance v5, Lcom/apple/android/music/profiles/z;

    .line 141
    .line 142
    move-object v6, p0

    .line 143
    move-object v7, p1

    .line 144
    move-object v8, p2

    .line 145
    move-object v9, p3

    .line 146
    move v10, p4

    .line 147
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/profiles/z;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 151
    .line 152
    .line 153
    iput-object v5, v4, Lcom/apple/android/music/a0;->k:Lcom/apple/android/music/profiles/z;

    .line 154
    .line 155
    new-instance p0, Lcom/apple/android/music/profiles/e;

    .line 156
    .line 157
    invoke-direct {p0, v6, v7, v8}, Lcom/apple/android/music/profiles/e;-><init>(Lcom/airbnb/epoxy/r;Ljava/io/Serializable;Ljava/io/Serializable;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 161
    .line 162
    .line 163
    iput-object p0, v4, Lcom/apple/android/music/a0;->l:Lcom/apple/android/music/profiles/e;

    .line 164
    .line 165
    return-object v4
.end method

.method private static final addFeatureBindingModel$lambda$45(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/c4;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/c4;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_1

    .line 12
    .line 13
    const-string p6, "getRoot(...)"

    .line 14
    .line 15
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v0, p0

    .line 31
    move-object v1, p1

    .line 32
    move-object v3, p2

    .line 33
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private static final addFeatureBindingModel$lambda$46(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addItemToEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_2

    .line 3
    .line 4
    iget-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    const/16 v1, 0xe

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p2, p1, v0, v2, v1}, LJ9/a;->e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    .line 21
    .line 22
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void

    .line 26
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 27
    .line 28
    if-eqz p2, :cond_3

    .line 29
    .line 30
    invoke-interface {p2, p1, v0}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 31
    .line 32
    .line 33
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    .line 34
    .line 35
    check-cast p0, Ljava/util/Collection;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p0}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private final addLargeListD3BindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v4, 0x1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object v5

    .line 7
    instance-of v5, v5, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 8
    .line 9
    if-eqz v5, :cond_1

    .line 10
    .line 11
    sget-object v5, Lka/d;->a:Lai/t;

    .line 12
    .line 13
    iget-object v5, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {v5, p2}, Lka/d$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    move-object v5, p4

    .line 22
    :cond_0
    new-instance v6, Lcom/apple/android/music/A1;

    .line 23
    .line 24
    invoke-direct {v6}, Lcom/apple/android/music/A1;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    new-array v4, v4, [Ljava/lang/CharSequence;

    .line 32
    .line 33
    aput-object v7, v4, v0

    .line 34
    .line 35
    invoke-virtual {v6, p1, v4}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 39
    .line 40
    .line 41
    iput-object v5, v6, Lcom/apple/android/music/A1;->y:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 48
    .line 49
    .line 50
    iput-object v0, v6, Lcom/apple/android/music/A1;->H:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 57
    .line 58
    .line 59
    iput-boolean v0, v6, Lcom/apple/android/music/A1;->V:Z

    .line 60
    .line 61
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 66
    .line 67
    .line 68
    iput-boolean v0, v6, Lcom/apple/android/music/A1;->U:Z

    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 71
    .line 72
    invoke-static {v0, p2}, Lka/d$a;->i(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 77
    .line 78
    .line 79
    iput-object v0, v6, Lcom/apple/android/music/A1;->L:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 86
    .line 87
    .line 88
    iput-object v0, v6, Lcom/apple/android/music/A1;->M:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 95
    .line 96
    .line 97
    iput-object v0, v6, Lcom/apple/android/music/A1;->Q:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 100
    .line 101
    .line 102
    const/16 v0, 0x64

    .line 103
    .line 104
    iput v0, v6, Lcom/apple/android/music/A1;->T:I

    .line 105
    .line 106
    new-instance v0, Lcom/apple/android/music/profiles/h;

    .line 107
    .line 108
    move-object v1, p0

    .line 109
    move-object v2, p1

    .line 110
    move-object v3, p2

    .line 111
    move-object v4, p4

    .line 112
    move v5, p5

    .line 113
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/h;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 117
    .line 118
    .line 119
    iput-object v0, v6, Lcom/apple/android/music/A1;->k:Lcom/airbnb/epoxy/b0;

    .line 120
    .line 121
    new-instance v0, Lcom/apple/android/music/profiles/i;

    .line 122
    .line 123
    invoke-direct {v0, p2, p0, p1}, Lcom/apple/android/music/profiles/i;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 127
    .line 128
    .line 129
    iput-object v0, v6, Lcom/apple/android/music/A1;->x:Lcom/airbnb/epoxy/i0;

    .line 130
    .line 131
    return-object v6

    .line 132
    :cond_1
    new-instance v7, Lcom/apple/android/music/m0;

    .line 133
    .line 134
    invoke-direct {v7}, Lcom/apple/android/music/m0;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    new-array v4, v4, [Ljava/lang/CharSequence;

    .line 142
    .line 143
    aput-object v5, v4, v0

    .line 144
    .line 145
    invoke-virtual {v7, p1, v4}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 153
    .line 154
    .line 155
    iput-object v0, v7, Lcom/apple/android/music/m0;->L:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 162
    .line 163
    .line 164
    iput-boolean v0, v7, Lcom/apple/android/music/m0;->U:Z

    .line 165
    .line 166
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 171
    .line 172
    .line 173
    iput-boolean v0, v7, Lcom/apple/android/music/m0;->V:Z

    .line 174
    .line 175
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    if-eqz v0, :cond_2

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    if-eqz v0, :cond_2

    .line 186
    .line 187
    iget-object v4, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->RELEASE_YEAR_FORMAT:Ljava/text/Format;

    .line 188
    .line 189
    invoke-virtual {v4, v0}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    goto :goto_0

    .line 194
    :cond_2
    const/4 v0, 0x0

    .line 195
    :goto_0
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 196
    .line 197
    .line 198
    iput-object v0, v7, Lcom/apple/android/music/m0;->H:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 205
    .line 206
    .line 207
    iput-object v0, v7, Lcom/apple/android/music/m0;->M:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 214
    .line 215
    .line 216
    iput-object v0, v7, Lcom/apple/android/music/m0;->x:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 223
    .line 224
    .line 225
    iput-object v0, v7, Lcom/apple/android/music/m0;->y:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 236
    .line 237
    .line 238
    iput-object v0, v7, Lcom/apple/android/music/m0;->Q:Ljava/lang/Integer;

    .line 239
    .line 240
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 245
    .line 246
    .line 247
    iput v0, v7, Lcom/apple/android/music/m0;->T:F

    .line 248
    .line 249
    new-instance v0, Lcom/apple/android/music/profiles/j;

    .line 250
    .line 251
    move-object v4, p0

    .line 252
    move-object v5, p1

    .line 253
    move-object v3, p2

    .line 254
    move v1, p3

    .line 255
    move-object v6, p4

    .line 256
    move v2, p5

    .line 257
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/j;-><init>(IILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 261
    .line 262
    .line 263
    iput-object v0, v7, Lcom/apple/android/music/m0;->k:Lcom/apple/android/music/profiles/j;

    .line 264
    .line 265
    new-instance v0, Lcom/apple/android/music/profiles/k;

    .line 266
    .line 267
    invoke-direct {v0, p2, p0, p1}, Lcom/apple/android/music/profiles/k;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 271
    .line 272
    .line 273
    iput-object v0, v7, Lcom/apple/android/music/m0;->l:Lcom/apple/android/music/profiles/k;

    .line 274
    .line 275
    return-object v7
.end method

.method public static synthetic addLargeListD3BindingModel$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;IILjava/lang/Object;)Lcom/airbnb/epoxy/w;
    .locals 6

    .line 1
    if-nez p7, :cond_2

    .line 2
    .line 3
    and-int/lit8 p7, p6, 0x4

    .line 4
    .line 5
    if-eqz p7, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x1

    .line 8
    :cond_0
    move v3, p3

    .line 9
    and-int/lit8 p3, p6, 0x8

    .line 10
    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    const/4 p4, 0x0

    .line 14
    :cond_1
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move-object v2, p2

    .line 17
    move-object v4, p4

    .line 18
    move v5, p5

    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 25
    .line 26
    const-string p1, "Super calls with default arguments not supported in this target, function: addLargeListD3BindingModel"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
.end method

.method private static final addLargeListD3BindingModel$lambda$28(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/A1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/We;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/We;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_2

    .line 12
    .line 13
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    const-string p6, "getRoot(...)"

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    iget-boolean p0, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 30
    .line 31
    iget-object p1, p5, Lq8/We;->Y:Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    const/16 p0, 0x8

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setMediaEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 46
    .line 47
    .line 48
    new-instance p0, LD9/b;

    .line 49
    .line 50
    const/4 p2, 0x4

    .line 51
    invoke-direct {p0, v0, p2}, LD9/b;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    move-object v0, p0

    .line 59
    move-object v1, p1

    .line 60
    move-object v3, p2

    .line 61
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method private static final addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, v1

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move-object v0, v1

    .line 19
    :goto_1
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move-object v2, v1

    .line 27
    :goto_2
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :cond_3
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/common/r;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private static final addLargeListD3BindingModel$lambda$29(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/A1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private static final addLargeListD3BindingModel$lambda$32(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ILcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p6, p7, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p7, p6, Lq8/Q7;

    .line 4
    .line 5
    if-eqz p7, :cond_0

    .line 6
    .line 7
    check-cast p6, Lq8/Q7;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p6, 0x0

    .line 11
    :goto_0
    if-eqz p6, :cond_2

    .line 12
    .line 13
    rem-int p3, p8, p3

    .line 14
    .line 15
    if-nez p3, :cond_1

    .line 16
    .line 17
    const/16 p3, 0x8

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 p3, 0x0

    .line 21
    :goto_1
    iget-object p7, p6, Lq8/Q7;->Z:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {p7, p3}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    const-string p3, "getRoot(...)"

    .line 27
    .line 28
    iget-object v2, p6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 29
    .line 30
    invoke-static {v2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    move-object v0, p0

    .line 34
    move-object v1, p1

    .line 35
    move-object v3, p2

    .line 36
    move-object v5, p4

    .line 37
    move v6, p5

    .line 38
    move v4, p8

    .line 39
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v0, p0

    .line 44
    move-object v1, p1

    .line 45
    move-object v3, p2

    .line 46
    :goto_2
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private static final addLargeListD3BindingModel$lambda$33(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addStackedGridFVideoBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMilliseconds()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getVideoDuration(Ljava/lang/Long;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/m1;

    .line 24
    .line 25
    invoke-direct {v1}, Lcom/apple/android/music/m1;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x1

    .line 33
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    aput-object v2, v3, v4

    .line 37
    .line 38
    invoke-virtual {v1, p1, v3}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 46
    .line 47
    .line 48
    iput-object v2, v1, Lcom/apple/android/music/m1;->y:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 55
    .line 56
    .line 57
    iput-boolean v2, v1, Lcom/apple/android/music/m1;->Q:Z

    .line 58
    .line 59
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 64
    .line 65
    .line 66
    iput-boolean v2, v1, Lcom/apple/android/music/m1;->T:Z

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 69
    .line 70
    .line 71
    iput-object v0, v1, Lcom/apple/android/music/m1;->H:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 78
    .line 79
    .line 80
    iput-object v0, v1, Lcom/apple/android/music/m1;->L:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 87
    .line 88
    .line 89
    iput-object v0, v1, Lcom/apple/android/music/m1;->M:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 96
    .line 97
    .line 98
    iput v0, v1, Lcom/apple/android/music/m1;->x:F

    .line 99
    .line 100
    new-instance v2, Lcom/apple/android/music/profiles/t;

    .line 101
    .line 102
    move-object v3, p0

    .line 103
    move-object v4, p1

    .line 104
    move-object v5, p2

    .line 105
    move-object v6, p3

    .line 106
    move v7, p4

    .line 107
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/profiles/t;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 111
    .line 112
    .line 113
    iput-object v2, v1, Lcom/apple/android/music/m1;->k:Lcom/apple/android/music/profiles/t;

    .line 114
    .line 115
    new-instance p0, Lcom/apple/android/music/profiles/u;

    .line 116
    .line 117
    invoke-direct {p0, v5, v3, v4}, Lcom/apple/android/music/profiles/u;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 121
    .line 122
    .line 123
    iput-object p0, v1, Lcom/apple/android/music/m1;->l:Lcom/apple/android/music/profiles/u;

    .line 124
    .line 125
    return-object v1
.end method

.method private static final addStackedGridFVideoBindingModel$lambda$36(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/m1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/ge;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/ge;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_1

    .line 12
    .line 13
    const-string p6, "getRoot(...)"

    .line 14
    .line 15
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v0, p0

    .line 31
    move-object v1, p1

    .line 32
    move-object v3, p2

    .line 33
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private static final addStackedGridFVideoBindingModel$lambda$37(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/m1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addSwipingChartItemA2(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "II",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isItemInEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {p2}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    new-instance v6, Lcom/apple/android/music/s1;

    .line 27
    .line 28
    invoke-direct {v6}, Lcom/apple/android/music/s1;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    const/4 v5, 0x1

    .line 36
    new-array v7, v5, [Ljava/lang/CharSequence;

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    aput-object v4, v7, v8

    .line 40
    .line 41
    invoke-virtual {v6, p1, v7}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 49
    .line 50
    .line 51
    iput-object v4, v6, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 58
    .line 59
    .line 60
    iput-boolean v4, v6, Lcom/apple/android/music/s1;->b0:Z

    .line 61
    .line 62
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 67
    .line 68
    .line 69
    iput-boolean v4, v6, Lcom/apple/android/music/s1;->a0:Z

    .line 70
    .line 71
    sget-object v4, Lka/d;->a:Lai/t;

    .line 72
    .line 73
    invoke-static {p2}, Lka/d$a;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 78
    .line 79
    .line 80
    iput-object v4, v6, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 87
    .line 88
    .line 89
    iput-object v4, v6, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 96
    .line 97
    .line 98
    iput-object v4, v6, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 101
    .line 102
    .line 103
    iput-boolean v5, v6, Lcom/apple/android/music/s1;->Y:Z

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 110
    .line 111
    .line 112
    iput v4, v6, Lcom/apple/android/music/s1;->T:I

    .line 113
    .line 114
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    if-eqz v4, :cond_0

    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    goto :goto_0

    .line 125
    :cond_0
    const-wide/16 v4, 0x0

    .line 126
    .line 127
    :goto_0
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 128
    .line 129
    .line 130
    iput-wide v4, v6, Lcom/apple/android/music/s1;->X:J

    .line 131
    .line 132
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 133
    .line 134
    .line 135
    iput v0, v6, Lcom/apple/android/music/s1;->V:I

    .line 136
    .line 137
    iget-boolean v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 138
    .line 139
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 140
    .line 141
    .line 142
    iput-boolean v0, v6, Lcom/apple/android/music/s1;->Z:Z

    .line 143
    .line 144
    invoke-direct {p0, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isItemInEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 153
    .line 154
    .line 155
    iput-object v0, v6, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 162
    .line 163
    .line 164
    iput v0, v6, Lcom/apple/android/music/s1;->U:F

    .line 165
    .line 166
    rem-int v0, p3, p4

    .line 167
    .line 168
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 173
    .line 174
    .line 175
    iput-object v0, v6, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 176
    .line 177
    new-instance v0, Lcom/apple/android/music/profiles/f;

    .line 178
    .line 179
    move-object v1, p0

    .line 180
    move-object v2, p1

    .line 181
    move-object v3, p2

    .line 182
    move-object v4, p5

    .line 183
    move v5, p6

    .line 184
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/f;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 188
    .line 189
    .line 190
    iput-object v0, v6, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 191
    .line 192
    new-instance v0, Lcom/apple/android/music/profiles/g;

    .line 193
    .line 194
    invoke-direct {v0, p0, p1, p2, v8}, Lcom/apple/android/music/profiles/g;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 198
    .line 199
    .line 200
    iput-object v0, v6, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 201
    .line 202
    return-object v6
.end method

.method public static synthetic addSwipingChartItemA2$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;IILjava/lang/Object;)Lcom/airbnb/epoxy/w;
    .locals 7

    .line 1
    if-nez p8, :cond_1

    .line 2
    .line 3
    and-int/lit8 p7, p7, 0x10

    .line 4
    .line 5
    if-eqz p7, :cond_0

    .line 6
    .line 7
    const/4 p5, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move v4, p4

    .line 13
    move-object v5, p5

    .line 14
    move v6, p6

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingChartItemA2(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 21
    .line 22
    const-string p1, "Super calls with default arguments not supported in this target, function: addSwipingChartItemA2"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method private static final addSwipingChartItemA2$lambda$23(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/ye;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/ye;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_1

    .line 12
    .line 13
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    const-string p6, "getRoot(...)"

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p5, Lq8/ye;->g0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 30
    .line 31
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setMediaEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 32
    .line 33
    .line 34
    new-instance p0, Lcom/apple/android/music/profiles/l;

    .line 35
    .line 36
    invoke-direct {p0, v3, v0}, Lcom/apple/android/music/profiles/l;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p5, Lq8/ye;->c0:Landroid/widget/ImageView;

    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, Lcom/apple/android/music/profiles/m;

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    invoke-direct {p0, v0, v3, p1}, Lcom/apple/android/music/profiles/m;-><init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p5, Lq8/ye;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-object v0, p0

    .line 57
    move-object v1, p1

    .line 58
    move-object v3, p2

    .line 59
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method private static final addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, p0, p2, v0, v1}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static final addSwipingChartItemA2$lambda$23$lambda$22$lambda$21(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addItemToEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final addSwipingChartItemA2$lambda$24(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addSwipingGridACatalogOnlyModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    sparse-switch v0, :sswitch_data_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :sswitch_0
    const-string v0, "singles"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :sswitch_1
    const-string v0, "full-albums"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :sswitch_2
    const-string v0, "live-albums"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :sswitch_3
    const-string v0, "more-to-hear"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_1

    .line 63
    :sswitch_4
    const-string v0, "compilation-albums"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    sget-object v0, Lka/d;->a:Lai/t;

    .line 77
    .line 78
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_2

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :cond_2
    invoke-static {v1}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_3
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 99
    .line 100
    .line 101
    new-instance v0, Lcom/apple/android/music/v1;

    .line 102
    .line 103
    invoke-direct {v0}, Lcom/apple/android/music/v1;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    const/4 v3, 0x1

    .line 111
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 112
    .line 113
    const/4 v4, 0x0

    .line 114
    aput-object v2, v3, v4

    .line 115
    .line 116
    invoke-virtual {v0, p1, v3}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 124
    .line 125
    .line 126
    iput-object v2, v0, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 133
    .line 134
    .line 135
    iput-boolean v2, v0, Lcom/apple/android/music/v1;->Y:Z

    .line 136
    .line 137
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 142
    .line 143
    .line 144
    iput-boolean v2, v0, Lcom/apple/android/music/v1;->Z:Z

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 147
    .line 148
    .line 149
    iput-object v1, v0, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 156
    .line 157
    .line 158
    iput-object v1, v0, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 165
    .line 166
    .line 167
    iput-object v1, v0, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 178
    .line 179
    .line 180
    iput-object v1, v0, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 181
    .line 182
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    const/4 v2, 0x6

    .line 187
    if-ne v1, v2, :cond_4

    .line 188
    .line 189
    sget-object v1, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_4
    sget-object v1, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 193
    .line 194
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 195
    .line 196
    .line 197
    iput-object v1, v0, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 198
    .line 199
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 204
    .line 205
    .line 206
    iput v1, v0, Lcom/apple/android/music/v1;->W:F

    .line 207
    .line 208
    new-instance v2, Lcom/apple/android/music/profiles/n;

    .line 209
    .line 210
    move-object v3, p0

    .line 211
    move-object v4, p1

    .line 212
    move-object v5, p2

    .line 213
    move-object v6, p3

    .line 214
    move v7, p4

    .line 215
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/profiles/n;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 219
    .line 220
    .line 221
    iput-object v2, v0, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 222
    .line 223
    new-instance p0, Lcom/apple/android/music/profiles/o;

    .line 224
    .line 225
    invoke-direct {p0, v5, v3, v4}, Lcom/apple/android/music/profiles/o;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 229
    .line 230
    .line 231
    iput-object p0, v0, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 232
    .line 233
    return-object v0

    .line 234
    nop

    .line 235
    :sswitch_data_0
    .sparse-switch
        0x15064b2e -> :sswitch_4
        0x187daf88 -> :sswitch_3
        0x4e1b67e5 -> :sswitch_2
        0x50ac68e2 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method

.method private static final addSwipingGridACatalogOnlyModel$lambda$39(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/Me;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/Me;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_1

    .line 12
    .line 13
    const-string p6, "getRoot(...)"

    .line 14
    .line 15
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v0, p0

    .line 31
    move-object v1, p1

    .line 32
    move-object v3, p2

    .line 33
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private static final addSwipingGridACatalogOnlyModel$lambda$40(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addSwipingGridBBindingModel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/String;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    sparse-switch v0, :sswitch_data_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :sswitch_0
    const-string v0, "singles"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :sswitch_1
    const-string v0, "full-albums"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :sswitch_2
    const-string v0, "live-albums"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :sswitch_3
    const-string v0, "more-to-hear"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_1

    .line 63
    :sswitch_4
    const-string v0, "compilation-albums"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    sget-object v0, Lka/d;->a:Lai/t;

    .line 77
    .line 78
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_2

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :cond_2
    invoke-static {v1}, Lka/d$a;->f(Ljava/util/Date;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_3
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    :cond_4
    new-instance v0, Lcom/apple/android/music/y1;

    .line 111
    .line 112
    invoke-direct {v0}, Lcom/apple/android/music/y1;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const/4 v3, 0x1

    .line 120
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 121
    .line 122
    const/4 v4, 0x0

    .line 123
    aput-object v2, v3, v4

    .line 124
    .line 125
    invoke-virtual {v0, p1, v3}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 133
    .line 134
    .line 135
    iput-object v2, v0, Lcom/apple/android/music/y1;->Q:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 142
    .line 143
    .line 144
    iput-boolean v2, v0, Lcom/apple/android/music/y1;->X:Z

    .line 145
    .line 146
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 151
    .line 152
    .line 153
    iput-boolean v2, v0, Lcom/apple/android/music/y1;->Y:Z

    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 156
    .line 157
    .line 158
    iput-object v1, v0, Lcom/apple/android/music/y1;->T:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 165
    .line 166
    .line 167
    iput-object v1, v0, Lcom/apple/android/music/y1;->y:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 174
    .line 175
    .line 176
    iput-object v1, v0, Lcom/apple/android/music/y1;->H:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 187
    .line 188
    .line 189
    iput-object v1, v0, Lcom/apple/android/music/y1;->V:Ljava/lang/Integer;

    .line 190
    .line 191
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    const/4 v2, 0x6

    .line 196
    if-ne v1, v2, :cond_5

    .line 197
    .line 198
    sget-object v1, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_5
    sget-object v1, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 202
    .line 203
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 204
    .line 205
    .line 206
    iput-object v1, v0, Lcom/apple/android/music/y1;->M:Lcom/apple/android/music/i0;

    .line 207
    .line 208
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 213
    .line 214
    .line 215
    iput v1, v0, Lcom/apple/android/music/y1;->W:F

    .line 216
    .line 217
    new-instance v2, Lcom/apple/android/music/profiles/p;

    .line 218
    .line 219
    move-object v3, p0

    .line 220
    move-object v4, p1

    .line 221
    move-object v5, p2

    .line 222
    move-object v6, p3

    .line 223
    move v7, p4

    .line 224
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/profiles/p;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 228
    .line 229
    .line 230
    iput-object v2, v0, Lcom/apple/android/music/y1;->k:Lcom/airbnb/epoxy/b0;

    .line 231
    .line 232
    new-instance p0, Lcom/apple/android/music/profiles/q;

    .line 233
    .line 234
    invoke-direct {p0, v5, v3, v4}, Lcom/apple/android/music/profiles/q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 238
    .line 239
    .line 240
    iput-object p0, v0, Lcom/apple/android/music/y1;->x:Lcom/airbnb/epoxy/i0;

    .line 241
    .line 242
    return-object v0

    .line 243
    :sswitch_data_0
    .sparse-switch
        0x15064b2e -> :sswitch_4
        0x187daf88 -> :sswitch_3
        0x4e1b67e5 -> :sswitch_2
        0x50ac68e2 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method

.method private static final addSwipingGridBBindingModel$lambda$42(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/y1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

    .line 1
    iget-object p5, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p6, p5, Lq8/Se;

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    check-cast p5, Lq8/Se;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-eqz p5, :cond_1

    .line 12
    .line 13
    const-string p6, "getRoot(...)"

    .line 14
    .line 15
    iget-object v2, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    invoke-static {v2, p6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v5, p3

    .line 24
    move v6, p4

    .line 25
    move v4, p7

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v0, p0

    .line 31
    move-object v1, p1

    .line 32
    move-object v3, p2

    .line 33
    :goto_1
    invoke-direct {v0, v1, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private static final addSwipingGridBBindingModel$lambda$43(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/y1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p3, 0x4

    .line 2
    if-ne p5, p3, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p1, p2, p3}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final addViewHeader(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V
    .locals 9

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isChevronVisible(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez p4, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object v1, p4

    .line 13
    :goto_0
    invoke-virtual {p2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setTitle(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfIsReached:Z

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    iget v2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfEpoxyIndex:I

    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    iput v2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfEpoxyIndex:I

    .line 25
    .line 26
    :cond_1
    new-instance v2, Lcom/apple/android/music/F0;

    .line 27
    .line 28
    invoke-direct {v2}, Lcom/apple/android/music/F0;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    sget-object v3, Lka/d;->a:Lai/t;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 39
    .line 40
    invoke-static {v3, v1}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    new-instance v3, Landroid/text/SpannableString;

    .line 46
    .line 47
    invoke-direct {v3, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    move-object v1, v3

    .line 51
    :goto_1
    invoke-virtual {v2, v1}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 52
    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-virtual {v2, v1}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 56
    .line 57
    .line 58
    iget-boolean v1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    iget-object v1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const v3, 0x7f070527

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 80
    .line 81
    .line 82
    iput-object v1, v2, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 83
    .line 84
    :cond_3
    const/4 v1, 0x0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    new-instance v0, Lcom/apple/android/music/profiles/v;

    .line 88
    .line 89
    invoke-direct {v0, p2, p0, p1}, Lcom/apple/android/music/profiles/v;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move-object v0, v1

    .line 94
    :goto_2
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 95
    .line 96
    .line 97
    if-nez v0, :cond_5

    .line 98
    .line 99
    iput-object v1, v2, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_5
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 103
    .line 104
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 105
    .line 106
    .line 107
    iput-object v1, v2, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 108
    .line 109
    :goto_3
    new-instance v0, LJ4/M;

    .line 110
    .line 111
    const/4 v1, 0x2

    .line 112
    invoke-direct {v0, p1, v1, p0}, LJ4/M;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 116
    .line 117
    .line 118
    iput-object v0, v2, Lcom/apple/android/music/F0;->k:Lcom/airbnb/epoxy/b0;

    .line 119
    .line 120
    new-instance v0, LJ4/N;

    .line 121
    .line 122
    invoke-direct {v0, p1, p0}, LJ4/N;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 126
    .line 127
    .line 128
    iput-object v0, v2, Lcom/apple/android/music/F0;->l:LJ4/N;

    .line 129
    .line 130
    new-instance v3, Lcom/apple/android/music/profiles/w;

    .line 131
    .line 132
    move-object v4, p0

    .line 133
    move-object v5, p1

    .line 134
    move-object v6, p2

    .line 135
    move v7, p3

    .line 136
    move-object v8, p4

    .line 137
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/profiles/w;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 141
    .line 142
    .line 143
    iput-object v3, v2, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

    .line 144
    .line 145
    invoke-interface {v4, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public static synthetic addViewHeader$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p6, :cond_1

    .line 2
    .line 3
    and-int/lit8 p5, p5, 0x8

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: addViewHeader"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method private static final addViewHeader$lambda$13$lambda$11(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;)V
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
    instance-of v0, p3, Lq8/ua;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/ua;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    const-string p3, "similar-artists"

    .line 18
    .line 19
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    const-string p0, "headerSectionLinked"

    .line 26
    .line 27
    iget-object p2, p2, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->undoSimilarArtistHeaderAdjustments(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method private static final addViewHeader$lambda$13$lambda$12(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p5, 0x4

    .line 2
    if-ne p7, p5, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2, p1}, LN8/d;->j(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 23
    .line 24
    if-eqz p0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method private static final addViewHeader$lambda$13$lambda$7(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 6

    .line 1
    new-instance p3, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p4, "nearby-upcoming-concerts"

    .line 7
    .line 8
    invoke-static {p0, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-nez p4, :cond_1

    .line 13
    .line 14
    const-string p4, "all-upcoming-concerts"

    .line 15
    .line 16
    invoke-static {p0, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    if-eqz p4, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string p4, "top-songs"

    .line 24
    .line 25
    invoke-static {p0, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    const-string p6, "intent_key_is_from_top_songs"

    .line 30
    .line 31
    invoke-virtual {p3, p6, p4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2, p5, p0, p3}, Lcom/apple/android/music/common/t0;->B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance v2, Landroid/os/Bundle;

    .line 54
    .line 55
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string p2, "adamId"

    .line 59
    .line 60
    invoke-virtual {v2, p2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p5}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    const v1, 0x7f0a0107

    .line 73
    .line 74
    .line 75
    const/16 v5, 0xc

    .line 76
    .line 77
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 78
    .line 79
    .line 80
    iget-object p0, p1, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const/4 p2, 0x0

    .line 87
    const/4 p3, 0x0

    .line 88
    invoke-virtual {p1, p3, p2}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-string p3, "seeAll"

    .line 93
    .line 94
    invoke-static {p0, p2, p3, p1}, Lcom/apple/android/music/metrics/b;->K(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method private static final addViewHeader$lambda$13$lambda$9(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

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
    instance-of p4, p3, Lq8/ua;

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/ua;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    const-string p3, "similar-artists"

    .line 18
    .line 19
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    const-string p0, "headerSectionLinked"

    .line 26
    .line 27
    iget-object p2, p2, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->adjustForSimilarArtistHeader(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method private final adjustForSimilarArtistHeader(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 2
    .line 3
    const v0, 0x7f0603f0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel$lambda$33(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final bottomPadding(Ljava/lang/String;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0705c3

    .line 6
    .line 7
    .line 8
    sparse-switch v0, :sswitch_data_0

    .line 9
    .line 10
    .line 11
    goto/16 :goto_0

    .line 12
    .line 13
    :sswitch_0
    const-string v0, "singles"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :sswitch_1
    const-string v0, "featured-playlists"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :sswitch_2
    const-string v0, "more-to-see"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_1

    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :sswitch_3
    const-string v0, "latest-release"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :sswitch_4
    const-string v0, "full-albums"

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :sswitch_5
    const-string v0, "live-albums"

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_0

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :sswitch_6
    const-string v0, "similar-artists"

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :sswitch_7
    const-string v0, "appears-on-albums"

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-nez p1, :cond_1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :sswitch_8
    const-string v0, "music-videos"

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :sswitch_9
    const-string v0, "more-to-hear"

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :sswitch_a
    const-string v0, "compilation-albums"

    .line 108
    .line 109
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_1

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :sswitch_b
    const-string v0, "top-music-videos"

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :sswitch_c
    const-string v0, "top-songs"

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-nez p1, :cond_1

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :sswitch_d
    const-string v0, "featured-albums"

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_1

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :sswitch_e
    const-string v0, "featured-release"

    .line 144
    .line 145
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_1

    .line 150
    .line 151
    :cond_0
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 152
    .line 153
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    return p0

    .line 162
    :cond_1
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 163
    .line 164
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    return p0

    .line 173
    :sswitch_data_0
    .sparse-switch
        -0x62951e98 -> :sswitch_e
        -0x59a0999d -> :sswitch_d
        -0x4e4e907a -> :sswitch_c
        0x1263a978 -> :sswitch_b
        0x15064b2e -> :sswitch_a
        0x187daf88 -> :sswitch_9
        0x2817b400 -> :sswitch_8
        0x319fa603 -> :sswitch_7
        0x34e5a82a -> :sswitch_6
        0x4e1b67e5 -> :sswitch_5
        0x50ac68e2 -> :sswitch_4
        0x538623c1 -> :sswitch_3
        0x6c253f79 -> :sswitch_2
        0x79aa9e02 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method

.method public static synthetic c(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/N;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addConcertModel$lambda$5(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/N;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic configureHeaderImpressions$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p6, :cond_1

    .line 2
    .line 3
    and-int/lit8 p5, p5, 0x8

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: configureHeaderImpressions"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method private final configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "GridItem"

    .line 6
    .line 7
    sparse-switch v0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto :goto_1

    .line 11
    :sswitch_0
    const-string v0, "latest-release"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_2

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :sswitch_1
    const-string v0, "latest-releases"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :sswitch_2
    const-string v0, "top-releases"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    const-string v1, "shelf"

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :sswitch_3
    const-string v0, "featured-release"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    :cond_1
    :goto_1
    const-string v1, "ShelfItem"

    .line 50
    .line 51
    :cond_2
    :goto_2
    new-instance p1, LN8/c$b;

    .line 52
    .line 53
    invoke-direct {p1}, LN8/c$b;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p1, LN8/c$b;->a:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v1, p1, LN8/c$b;->b:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v0, LN8/c;->Companion:LN8/c$c;

    .line 65
    .line 66
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-static {v1}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iput-object v0, p1, LN8/c$b;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p1, LN8/c$b;->i:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 86
    .line 87
    .line 88
    move-result-wide v0

    .line 89
    invoke-virtual {p1, v0, v1}, LN8/c$b;->b(J)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    iput-object p2, p1, LN8/c$b;->h:Ljava/lang/String;

    .line 97
    .line 98
    const/4 p2, 0x0

    .line 99
    iput-boolean p2, p1, LN8/c$b;->m:Z

    .line 100
    .line 101
    iput-boolean p2, p1, LN8/c$b;->l:Z

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 104
    .line 105
    if-eqz p0, :cond_3

    .line 106
    .line 107
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const/4 p2, 0x0

    .line 112
    invoke-virtual {p0, p1, p2}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    :cond_3
    return-void

    .line 116
    nop

    .line 117
    :sswitch_data_0
    .sparse-switch
        -0x62951e98 -> :sswitch_3
        -0x250ab53c -> :sswitch_2
        0x1d3e54d2 -> :sswitch_1
        0x538623c1 -> :sswitch_0
    .end sparse-switch
.end method

.method public static synthetic d(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridACatalogOnlyModel$lambda$39(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingChartItemA2$lambda$23(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader$lambda$13$lambda$11(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getActionDetails(Ljava/lang/String;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p0, "sectionName"

    .line 4
    .line 5
    invoke-static {p0, p1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method private final getConcertItemsToDisplay(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;
    .locals 16

    .line 1
    invoke-direct/range {p0 .. p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getMaxConcertDisplayCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    array-length v1, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 20
    .line 21
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_7

    .line 26
    .line 27
    if-ltz v0, :cond_6

    .line 28
    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_1
    array-length v4, v1

    .line 35
    if-lt v0, v4, :cond_2

    .line 36
    .line 37
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    goto :goto_3

    .line 42
    :cond_2
    const/4 v4, 0x1

    .line 43
    if-ne v0, v4, :cond_3

    .line 44
    .line 45
    aget-object v0, v1, v2

    .line 46
    .line 47
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    new-instance v5, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    .line 56
    .line 57
    array-length v6, v1

    .line 58
    move v7, v2

    .line 59
    move v8, v7

    .line 60
    :goto_1
    if-ge v7, v6, :cond_5

    .line 61
    .line 62
    aget-object v9, v1, v7

    .line 63
    .line 64
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    add-int/2addr v8, v4

    .line 68
    if-ne v8, v0, :cond_4

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    :goto_2
    move-object v0, v5

    .line 75
    :goto_3
    check-cast v0, Ljava/util/Collection;

    .line 76
    .line 77
    new-array v1, v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    :goto_4
    move-object v9, v0

    .line 86
    goto :goto_5

    .line 87
    :cond_6
    const-string v1, "Requested element count "

    .line 88
    .line 89
    const-string v2, " is less than zero."

    .line 90
    .line 91
    invoke-static {v0, v1, v2}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v1

    .line 105
    :cond_7
    const/4 v0, 0x0

    .line 106
    goto :goto_4

    .line 107
    :goto_5
    const/16 v14, 0x3df

    .line 108
    .line 109
    const/4 v15, 0x0

    .line 110
    const/4 v4, 0x0

    .line 111
    const/4 v5, 0x0

    .line 112
    const/4 v6, 0x0

    .line 113
    const/4 v7, 0x0

    .line 114
    const/4 v8, 0x0

    .line 115
    const/4 v10, 0x0

    .line 116
    const/4 v11, 0x0

    .line 117
    const/4 v12, 0x0

    .line 118
    const/4 v13, 0x0

    .line 119
    invoke-direct/range {v3 .. v15}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 120
    .line 121
    .line 122
    return-object v3
.end method

.method private final getMaxConcertDisplayCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f050015

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const v0, 0x7f0b007e

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    mul-int/lit8 p0, p0, 0x4

    .line 30
    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x5

    .line 33
    return p0
.end method

.method private final getParentLocationMetrics(Ljava/lang/String;I)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p2, Lkotlin/Pair;

    .line 6
    .line 7
    const-string v0, "locationPosition"

    .line 8
    .line 9
    invoke-direct {p2, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, Lkotlin/Pair;

    .line 13
    .line 14
    const-string v0, "name"

    .line 15
    .line 16
    invoke-direct {p0, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v0, "locationType"

    .line 22
    .line 23
    const-string v1, "shelf"

    .line 24
    .line 25
    invoke-direct {p1, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    filled-new-array {p2, p0, p1}, [Lkotlin/Pair;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private final getPeek(Ljava/lang/String;I)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x4e4e907a

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_3

    .line 9
    .line 10
    const v1, -0x4aa1c3b0

    .line 11
    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const v1, -0xd07390e

    .line 16
    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "all-upcoming-concerts"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "nearby-upcoming-concerts"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return p2

    .line 40
    :cond_3
    const-string p2, "top-songs"

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_4

    .line 47
    .line 48
    :goto_0
    iget p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->peek:I

    .line 49
    .line 50
    return p0

    .line 51
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const p2, 0x7f070194

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iget p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->peek:I

    .line 65
    .line 66
    add-int/2addr p0, p1

    .line 67
    return p0
.end method

.method private final getTopSongsDataSource()LZ6/f;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Artist;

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
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    const-string v0, "top-songs"

    .line 23
    .line 24
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    new-instance v0, Lp7/a;

    .line 39
    .line 40
    invoke-direct {v0, p0, v1, v1}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    return-object v1
.end method

.method private final getVideoDuration(Ljava/lang/Long;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x3e8

    .line 13
    .line 14
    int-to-long v1, v1

    .line 15
    div-long/2addr p0, v1

    .line 16
    long-to-int p0, p0

    .line 17
    invoke-static {p0, v0}, LBj/a;->d(ILjava/lang/StringBuilder;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader$lambda$13$lambda$7(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final hasMoreConcertsThanDisplayLimit(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getMaxConcertDisplayCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    array-length p1, p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p1, v0

    .line 15
    :goto_0
    if-le p1, p0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_1
    return v0
.end method

.method public static synthetic i(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader$lambda$13$lambda$12(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isChevronVisible(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    sparse-switch v0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :sswitch_0
    const-string p0, "singles"

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_5

    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :sswitch_1
    const-string p0, "featured-playlists"

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_5

    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :sswitch_2
    const-string p0, "more-to-see"

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-nez p0, :cond_5

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_3
    const-string p0, "full-albums"

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_5

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :sswitch_4
    const-string p0, "live-albums"

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_2

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :sswitch_5
    const-string p0, "similar-artists"

    .line 63
    .line 64
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_0

    .line 69
    .line 70
    goto/16 :goto_0

    .line 71
    .line 72
    :cond_0
    return v1

    .line 73
    :sswitch_6
    const-string p0, "appears-on-albums"

    .line 74
    .line 75
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-nez p0, :cond_5

    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :sswitch_7
    const-string p0, "music-videos"

    .line 84
    .line 85
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_5

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :sswitch_8
    const-string p0, "latest-releases"

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_5

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :sswitch_9
    const-string p0, "more-to-hear"

    .line 102
    .line 103
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez p0, :cond_5

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :sswitch_a
    const-string p0, "compilation-albums"

    .line 111
    .line 112
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-nez p0, :cond_5

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :sswitch_b
    const-string p0, "top-music-videos"

    .line 120
    .line 121
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-nez p0, :cond_5

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :sswitch_c
    const-string v0, "all-upcoming-concerts"

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-nez p1, :cond_1

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :sswitch_d
    const-string p0, "top-releases"

    .line 138
    .line 139
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    if-nez p0, :cond_5

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :sswitch_e
    const-string v0, "nearby-upcoming-concerts"

    .line 147
    .line 148
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-nez p1, :cond_1

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_1
    invoke-direct {p0, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->hasMoreConcertsThanDisplayLimit(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    return p0

    .line 160
    :sswitch_f
    const-string p0, "top-songs"

    .line 161
    .line 162
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-nez p0, :cond_5

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :sswitch_10
    const-string p0, "featured-albums"

    .line 170
    .line 171
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-nez p0, :cond_5

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :sswitch_11
    const-string p0, "featured-release"

    .line 179
    .line 180
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    if-nez p0, :cond_5

    .line 185
    .line 186
    :cond_2
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    if-eqz p0, :cond_3

    .line 191
    .line 192
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    if-eqz p0, :cond_4

    .line 197
    .line 198
    :cond_3
    move v1, v2

    .line 199
    :cond_4
    xor-int/lit8 p0, v1, 0x1

    .line 200
    .line 201
    return p0

    .line 202
    :cond_5
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    if-eqz p0, :cond_6

    .line 207
    .line 208
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    if-eqz p0, :cond_7

    .line 213
    .line 214
    :cond_6
    move v1, v2

    .line 215
    :cond_7
    xor-int/lit8 p0, v1, 0x1

    .line 216
    .line 217
    return p0

    .line 218
    nop

    .line 219
    :sswitch_data_0
    .sparse-switch
        -0x62951e98 -> :sswitch_11
        -0x59a0999d -> :sswitch_10
        -0x4e4e907a -> :sswitch_f
        -0x4aa1c3b0 -> :sswitch_e
        -0x250ab53c -> :sswitch_d
        -0xd07390e -> :sswitch_c
        0x1263a978 -> :sswitch_b
        0x15064b2e -> :sswitch_a
        0x187daf88 -> :sswitch_9
        0x1d3e54d2 -> :sswitch_8
        0x2817b400 -> :sswitch_7
        0x319fa603 -> :sswitch_6
        0x34e5a82a -> :sswitch_5
        0x4e1b67e5 -> :sswitch_4
        0x50ac68e2 -> :sswitch_3
        0x6c253f79 -> :sswitch_2
        0x79aa9e02 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method

.method private final isItemInEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-interface {p0, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-ne p0, v1, :cond_1

    .line 26
    .line 27
    :goto_0
    return v1

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public static synthetic j(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/m1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addStackedGridFVideoBindingModel$lambda$37(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/m1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addFeatureBindingModel$lambda$46(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addFeatureBindingModel$lambda$45(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/a0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setOnClickListeners$lambda$48(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final onConcertHeaderClicked(Landroid/view/View;Ljava/lang/String;)V
    .locals 6

    .line 1
    const-string p0, "intent_key_path"

    .line 2
    .line 3
    invoke-static {p0, p2}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {p1}, LHj/d;->b(Landroid/view/View;)LO4/w;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const v1, 0x7f0a0107

    .line 14
    .line 15
    .line 16
    const/16 v5, 0xc

    .line 17
    .line 18
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic p(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/N;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addConcertModel$lambda$4(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/N;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final profilePageViewController_delegate$lambda$0(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)Lcom/apple/android/music/common/t0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getViewController(Landroid/content/Context;)Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    :goto_0
    iget p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->numOfFragmentsToPop:I

    .line 23
    .line 24
    iput p0, v0, Lcom/apple/android/music/common/r;->y:I

    .line 25
    .line 26
    return-object v0
.end method

.method public static synthetic q(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/y1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridBBindingModel$lambda$43(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/y1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ILcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel$lambda$32(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ILcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$16(Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles/r;

    .line 2
    .line 3
    move-object v4, p0

    .line 4
    move-object v6, p1

    .line 5
    move-object v3, p3

    .line 6
    move v2, p4

    .line 7
    move-object v5, p5

    .line 8
    move v1, p6

    .line 9
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/r;-><init>(IILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    move v6, v2

    .line 13
    move-object v2, v4

    .line 14
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 15
    .line 16
    .line 17
    move v4, v1

    .line 18
    new-instance v1, Lcom/apple/android/music/profiles/s;

    .line 19
    .line 20
    move-object v7, v5

    .line 21
    move-object v5, v3

    .line 22
    move-object v3, v7

    .line 23
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/profiles/s;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private static final setOnClickListeners$lambda$48(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 6

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getParentLocationMetrics(Ljava/lang/String;I)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object p2, v0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 10
    .line 11
    const-string p2, "top-songs"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_3

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getTopSongsDataSource()LZ6/f;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-interface {v0, p5}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p3, p5, p2}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget-boolean p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 38
    .line 39
    if-nez p2, :cond_2

    .line 40
    .line 41
    const-string p2, "getItemAtIndex(...)"

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    if-nez p3, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-interface {v0, p5}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 60
    .line 61
    iget-object v3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->recommendationId:Ljava/lang/String;

    .line 62
    .line 63
    new-instance p0, Landroid/util/Pair;

    .line 64
    .line 65
    const-string p2, "sectionName"

    .line 66
    .line 67
    invoke-direct {p0, p2, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    filled-new-array {p0}, [Landroid/util/Pair;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    :goto_0
    invoke-interface {v0, p5}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 86
    .line 87
    iget-object v3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->recommendationId:Ljava/lang/String;

    .line 88
    .line 89
    const/4 p0, 0x0

    .line 90
    new-array v5, p0, [Landroid/util/Pair;

    .line 91
    .line 92
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/player/L0;->v(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    return-void

    .line 96
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getActionDetails(Ljava/lang/String;)Ljava/util/Map;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p2, Lcom/apple/android/music/common/r;->f:Ljava/util/Map;

    .line 105
    .line 106
    new-instance p1, Landroid/os/Bundle;

    .line 107
    .line 108
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string p2, "KEY_RECOMMENDATION_ID"

    .line 112
    .line 113
    iget-object p3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->recommendationId:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, p4, p6, p5, p1}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method private static final setOnClickListeners$lambda$49(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getParentLocationMetrics(Ljava/lang/String;I)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iput-object p1, p2, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 10
    .line 11
    new-instance p1, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string p2, "KEY_RECOMMENDATION_ID"

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->recommendationId:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1, p2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-boolean p2, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 24
    .line 25
    if-nez p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p3, p5, p4, p1}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method private final showViewHeader(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p0, p0, Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const v1, -0x62951e98

    .line 16
    .line 17
    .line 18
    if-eq p0, v1, :cond_3

    .line 19
    .line 20
    const v1, 0x34e5a82a

    .line 21
    .line 22
    .line 23
    if-eq p0, v1, :cond_2

    .line 24
    .line 25
    const v1, 0x538623c1

    .line 26
    .line 27
    .line 28
    if-eq p0, v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-string p0, "latest-release"

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_5

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const-string p0, "similar-artists"

    .line 41
    .line 42
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_4

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    const-string p0, "featured-release"

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_5

    .line 56
    .line 57
    :cond_4
    :goto_0
    return v0

    .line 58
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 59
    return p0
.end method

.method public static synthetic t(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->profilePageViewController_delegate$lambda$0(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addConcertModel$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final undoSimilarArtistHeaderAdjustments(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static synthetic v(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/m1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addStackedGridFVideoBindingModel$lambda$36(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/m1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingChartItemA2$lambda$24(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/s1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader$lambda$13$lambda$9(Ljava/lang/String;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/A1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addLargeListD3BindingModel$lambda$29(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/A1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/y1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addSwipingGridBBindingModel$lambda$42(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/y1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addAboutSection()V
    .locals 0

    .line 1
    return-void
.end method

.method public buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "selectedItemIds"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setCurrentData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setAddMusicMode(Z)V

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    check-cast p3, Ljava/util/Set;

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V

    return-void
.end method

.method public final configureAboutImpression()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->currentData:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LN8/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LN8/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "notes"

    .line 11
    .line 12
    iput-object v1, v0, LN8/c$b;->a:Ljava/lang/String;

    .line 13
    .line 14
    const-string v1, "shelf"

    .line 15
    .line 16
    iput-object v1, v0, LN8/c$b;->b:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v1, LN8/c;->Companion:LN8/c$c;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {v2}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, v0, LN8/c$b;->c:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, v0, LN8/c$b;->i:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    invoke-virtual {v0, v1, v2}, LN8/c$b;->b(J)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, v0, LN8/c$b;->h:Ljava/lang/String;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    iput-boolean v1, v0, LN8/c$b;->m:Z

    .line 66
    .line 67
    iput-boolean v1, v0, LN8/c$b;->l:Z

    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 70
    .line 71
    if-eqz p0, :cond_0

    .line 72
    .line 73
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-virtual {p0, v0, v1}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_0
    return-void
.end method

.method public final configureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "relationship"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LN8/c$b;

    .line 12
    .line 13
    invoke-direct {v0}, LN8/c$b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, v0, LN8/c$b;->a:Ljava/lang/String;

    .line 17
    .line 18
    const-string p1, "shelf"

    .line 19
    .line 20
    iput-object p1, v0, LN8/c$b;->b:Ljava/lang/String;

    .line 21
    .line 22
    iput p3, v0, LN8/c$b;->d:I

    .line 23
    .line 24
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    invoke-virtual {v0, v1, v2}, LN8/c$b;->b(J)V

    .line 29
    .line 30
    .line 31
    if-eqz p4, :cond_0

    .line 32
    .line 33
    invoke-static {p4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p4

    .line 43
    :cond_1
    iput-object p4, v0, LN8/c$b;->h:Ljava/lang/String;

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-boolean p1, v0, LN8/c$b;->m:Z

    .line 47
    .line 48
    iput-boolean p1, v0, LN8/c$b;->l:Z

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 51
    .line 52
    if-eqz p0, :cond_2

    .line 53
    .line 54
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const/4 p2, 0x0

    .line 59
    invoke-virtual {p0, p1, p2}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method public final getControllerCallbacks()Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->controllerCallbacks:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCtx()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->currentData:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "currentData"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getEditSession()LJ9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFirstConcertShelfEpoxyIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfEpoxyIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNumOfFragmentsToPop()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->numOfFragmentsToPop:I

    .line 2
    .line 3
    return p0
.end method

.method public final getProfilePageViewController()Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->profilePageViewController$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/t0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedItemIds()Ljava/util/Set;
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
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public getViewController(Landroid/content/Context;)Lcom/apple/android/music/common/t0;
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public final getWidthRatio()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->widthRatio:F

    .line 2
    .line 3
    return p0
.end method

.method public isActionbarOverlay(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public onAddToCurrentlyVisibleIds(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LN8/d;->b(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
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
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    new-instance p0, Lcom/airbnb/epoxy/M;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/airbnb/epoxy/M;-><init>()V

    .line 16
    .line 17
    .line 18
    const/16 v0, 0x32

    .line 19
    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/airbnb/epoxy/M;->k:Ljava/lang/Integer;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onConfigureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "relationship"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureHeaderImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onConfigureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "relationshipKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "entity"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 12
    .line 13
    .line 14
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
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onLogItemDurationOnScreen(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, p1, v0}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onLogItemDurationOnScreenById(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LN8/d;->j(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onOptionSelectedToolbar(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const v0, 0x7f0a0081

    .line 4
    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Landroid/view/View;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, p2, v0, p0, v1}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public onRemoveFromCurrentlyVisibleIds(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LN8/d;->l(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onTitleScrolled(IF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final populateViews(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    const/4 v10, 0x6

    .line 8
    const/4 v11, 0x0

    .line 9
    const/4 v12, 0x1

    .line 10
    const-string v1, "key"

    .line 11
    .line 12
    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "relationship"

    .line 16
    .line 17
    invoke-static {v9, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v2, 0x7f050002

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iget-boolean v1, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 45
    .line 46
    if-nez v1, :cond_1

    .line 47
    .line 48
    move v7, v12

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move v7, v11

    .line 51
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    instance-of v13, v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 56
    .line 57
    const-string v15, "top-songs"

    .line 58
    .line 59
    const-string v1, "featured-release"

    .line 60
    .line 61
    const-string v2, "latest-release"

    .line 62
    .line 63
    if-eqz v7, :cond_14

    .line 64
    .line 65
    if-eqz v13, :cond_14

    .line 66
    .line 67
    invoke-virtual {v8, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    invoke-virtual {v8, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_3

    .line 78
    .line 79
    :cond_2
    move-object v3, v8

    .line 80
    move-object v5, v9

    .line 81
    goto/16 :goto_10

    .line 82
    .line 83
    :cond_3
    invoke-virtual {v8, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_14

    .line 88
    .line 89
    iget-object v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->latestReleaseRelationship:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 90
    .line 91
    if-eqz v3, :cond_14

    .line 92
    .line 93
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_14

    .line 98
    .line 99
    array-length v3, v3

    .line 100
    if-nez v3, :cond_4

    .line 101
    .line 102
    move v3, v12

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    move v3, v11

    .line 105
    :goto_1
    xor-int/2addr v3, v12

    .line 106
    if-ne v3, v12, :cond_14

    .line 107
    .line 108
    iget-object v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->latestReleaseKey:Ljava/lang/String;

    .line 109
    .line 110
    if-eqz v3, :cond_14

    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-lez v3, :cond_14

    .line 117
    .line 118
    new-instance v13, Lcom/apple/android/music/profiles/c0;

    .line 119
    .line 120
    iget-object v7, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 121
    .line 122
    new-instance v4, Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

    .line 123
    .line 124
    const-string v5, "setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V"

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v1, 0x6

    .line 128
    const-class v3, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 129
    .line 130
    move-object v0, v4

    .line 131
    const-string v4, "setOnClickListeners"

    .line 132
    .line 133
    move-object/from16 v2, p0

    .line 134
    .line 135
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 136
    .line 137
    .line 138
    move-object v4, v0

    .line 139
    move-object v0, v2

    .line 140
    iget-object v1, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->latestReleaseKey:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v5, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->latestReleaseRelationship:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    const-string v2, "context"

    .line 149
    .line 150
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string v2, "profilePageViewController"

    .line 154
    .line 155
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v15, Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 161
    .line 162
    .line 163
    if-eqz v5, :cond_5

    .line 164
    .line 165
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    if-eqz v3, :cond_5

    .line 170
    .line 171
    aget-object v3, v3, v11

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_5
    const/4 v3, 0x0

    .line 175
    :goto_2
    new-instance v2, Lcom/apple/android/music/F0;

    .line 176
    .line 177
    invoke-direct {v2}, Lcom/apple/android/music/F0;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    move/from16 v16, v11

    .line 184
    .line 185
    new-instance v11, Landroid/text/SpannableString;

    .line 186
    .line 187
    if-eqz v5, :cond_6

    .line 188
    .line 189
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v17

    .line 193
    move-object/from16 v14, v17

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_6
    const/4 v14, 0x0

    .line 197
    :goto_3
    invoke-direct {v11, v14}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 201
    .line 202
    .line 203
    iput-object v11, v2, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 204
    .line 205
    new-instance v11, LX8/N;

    .line 206
    .line 207
    invoke-direct {v11, v1, v5, v0}, LX8/N;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 211
    .line 212
    .line 213
    iput-object v11, v2, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

    .line 214
    .line 215
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    new-instance v11, Lcom/apple/android/music/A1;

    .line 219
    .line 220
    invoke-direct {v11}, Lcom/apple/android/music/A1;-><init>()V

    .line 221
    .line 222
    .line 223
    if-eqz v3, :cond_7

    .line 224
    .line 225
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    goto :goto_4

    .line 230
    :cond_7
    const/4 v2, 0x0

    .line 231
    :goto_4
    new-array v14, v12, [Ljava/lang/CharSequence;

    .line 232
    .line 233
    aput-object v2, v14, v16

    .line 234
    .line 235
    invoke-virtual {v11, v1, v14}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    if-eqz v3, :cond_8

    .line 239
    .line 240
    sget-object v2, Lka/d;->a:Lai/t;

    .line 241
    .line 242
    invoke-static {v7, v3}, Lka/d$a;->e(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    goto :goto_5

    .line 247
    :cond_8
    const/4 v2, 0x0

    .line 248
    :goto_5
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 249
    .line 250
    .line 251
    iput-object v2, v11, Lcom/apple/android/music/A1;->y:Ljava/lang/String;

    .line 252
    .line 253
    if-eqz v3, :cond_9

    .line 254
    .line 255
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    goto :goto_6

    .line 260
    :cond_9
    const/4 v2, 0x0

    .line 261
    :goto_6
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 262
    .line 263
    .line 264
    iput-object v2, v11, Lcom/apple/android/music/A1;->H:Ljava/lang/String;

    .line 265
    .line 266
    if-eqz v3, :cond_a

    .line 267
    .line 268
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-ne v2, v12, :cond_a

    .line 273
    .line 274
    move v2, v12

    .line 275
    goto :goto_7

    .line 276
    :cond_a
    move/from16 v2, v16

    .line 277
    .line 278
    :goto_7
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 279
    .line 280
    .line 281
    iput-boolean v2, v11, Lcom/apple/android/music/A1;->V:Z

    .line 282
    .line 283
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 288
    .line 289
    .line 290
    iput-boolean v2, v11, Lcom/apple/android/music/A1;->U:Z

    .line 291
    .line 292
    if-eqz v3, :cond_b

    .line 293
    .line 294
    sget-object v2, Lka/d;->a:Lai/t;

    .line 295
    .line 296
    invoke-static {v7, v3}, Lka/d$a;->i(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    goto :goto_8

    .line 301
    :cond_b
    const/4 v2, 0x0

    .line 302
    :goto_8
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 303
    .line 304
    .line 305
    iput-object v2, v11, Lcom/apple/android/music/A1;->L:Ljava/lang/String;

    .line 306
    .line 307
    if-eqz v3, :cond_c

    .line 308
    .line 309
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    goto :goto_9

    .line 314
    :cond_c
    const/4 v2, 0x0

    .line 315
    :goto_9
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 316
    .line 317
    .line 318
    iput-object v2, v11, Lcom/apple/android/music/A1;->M:Ljava/lang/String;

    .line 319
    .line 320
    if-eqz v3, :cond_d

    .line 321
    .line 322
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    goto :goto_a

    .line 327
    :cond_d
    const/4 v2, 0x0

    .line 328
    :goto_a
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 329
    .line 330
    .line 331
    iput-object v2, v11, Lcom/apple/android/music/A1;->Q:Ljava/lang/String;

    .line 332
    .line 333
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 334
    .line 335
    .line 336
    const/16 v2, 0x64

    .line 337
    .line 338
    iput v2, v11, Lcom/apple/android/music/A1;->T:I

    .line 339
    .line 340
    new-instance v0, Lcom/apple/android/music/profiles/Y;

    .line 341
    .line 342
    move-object v2, v7

    .line 343
    move-object v7, v6

    .line 344
    move-object v6, v2

    .line 345
    move-object v2, v3

    .line 346
    move-object/from16 v3, p0

    .line 347
    .line 348
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/profiles/Y;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/content/Context;Lcom/apple/android/music/common/t0;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v24, v3

    .line 352
    .line 353
    move-object v3, v0

    .line 354
    move-object/from16 v0, v24

    .line 355
    .line 356
    move-object/from16 v24, v7

    .line 357
    .line 358
    move-object v7, v6

    .line 359
    move-object/from16 v6, v24

    .line 360
    .line 361
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 362
    .line 363
    .line 364
    iput-object v3, v11, Lcom/apple/android/music/A1;->k:Lcom/airbnb/epoxy/b0;

    .line 365
    .line 366
    new-instance v3, LJ3/G;

    .line 367
    .line 368
    invoke-direct {v3, v10}, LJ3/G;-><init>(I)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 372
    .line 373
    .line 374
    iput-object v3, v11, Lcom/apple/android/music/A1;->l:LJ3/G;

    .line 375
    .line 376
    new-instance v3, Lcom/apple/android/music/profiles/Z;

    .line 377
    .line 378
    invoke-direct {v3, v2, v0, v1}, Lcom/apple/android/music/profiles/Z;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v11}, Lcom/airbnb/epoxy/w;->t()V

    .line 382
    .line 383
    .line 384
    iput-object v3, v11, Lcom/apple/android/music/A1;->x:Lcom/airbnb/epoxy/i0;

    .line 385
    .line 386
    invoke-virtual {v15, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    new-instance v1, Lcom/apple/android/music/F0;

    .line 390
    .line 391
    invoke-direct {v1}, Lcom/apple/android/music/F0;-><init>()V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v1, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    if-eqz v2, :cond_f

    .line 402
    .line 403
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    if-eqz v2, :cond_e

    .line 408
    .line 409
    goto :goto_b

    .line 410
    :cond_e
    move/from16 v2, v16

    .line 411
    .line 412
    goto :goto_c

    .line 413
    :cond_f
    :goto_b
    move v2, v12

    .line 414
    :goto_c
    if-nez v2, :cond_10

    .line 415
    .line 416
    sget-object v3, Lka/d;->a:Lai/t;

    .line 417
    .line 418
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    invoke-static {v7, v3}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    goto :goto_d

    .line 427
    :cond_10
    new-instance v3, Landroid/text/SpannableString;

    .line 428
    .line 429
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    invoke-direct {v3, v5}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 434
    .line 435
    .line 436
    :goto_d
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 437
    .line 438
    .line 439
    iput-object v3, v1, Lcom/apple/android/music/F0;->y:Landroid/text/SpannableString;

    .line 440
    .line 441
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    const v5, 0x7f070194

    .line 446
    .line 447
    .line 448
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 449
    .line 450
    .line 451
    move-result v3

    .line 452
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 457
    .line 458
    .line 459
    iput-object v3, v1, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 460
    .line 461
    if-nez v2, :cond_11

    .line 462
    .line 463
    new-instance v2, Lcom/apple/android/music/profiles/e;

    .line 464
    .line 465
    invoke-direct {v2, v6, v9, v8}, Lcom/apple/android/music/profiles/e;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 469
    .line 470
    .line 471
    new-instance v3, Lcom/airbnb/epoxy/q0;

    .line 472
    .line 473
    invoke-direct {v3, v2}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 474
    .line 475
    .line 476
    iput-object v3, v1, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 477
    .line 478
    :cond_11
    new-instance v2, Lcom/apple/android/music/profiles/a0;

    .line 479
    .line 480
    invoke-direct {v2, v9, v0, v8}, Lcom/apple/android/music/profiles/a0;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 484
    .line 485
    .line 486
    iput-object v2, v1, Lcom/apple/android/music/F0;->x:Lcom/airbnb/epoxy/i0;

    .line 487
    .line 488
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    const v2, 0x7f0b0080

    .line 496
    .line 497
    .line 498
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 499
    .line 500
    .line 501
    move-result v11

    .line 502
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    const v2, 0x7f0b007f

    .line 507
    .line 508
    .line 509
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 510
    .line 511
    .line 512
    move-result v14

    .line 513
    new-instance v1, Ljava/util/ArrayList;

    .line 514
    .line 515
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    if-eqz v2, :cond_13

    .line 523
    .line 524
    array-length v3, v2

    .line 525
    move/from16 v5, v16

    .line 526
    .line 527
    move/from16 v18, v5

    .line 528
    .line 529
    :goto_e
    if-ge v5, v3, :cond_13

    .line 530
    .line 531
    move/from16 v19, v3

    .line 532
    .line 533
    aget-object v3, v2, v5

    .line 534
    .line 535
    add-int/lit8 v20, v18, 0x1

    .line 536
    .line 537
    sget-object v21, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 538
    .line 539
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 540
    .line 541
    .line 542
    invoke-static {v3}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 543
    .line 544
    .line 545
    move-result v10

    .line 546
    new-instance v12, Lcom/apple/android/music/s1;

    .line 547
    .line 548
    invoke-direct {v12}, Lcom/apple/android/music/s1;-><init>()V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v23

    .line 555
    move-object/from16 p3, v1

    .line 556
    .line 557
    const/4 v0, 0x1

    .line 558
    new-array v1, v0, [Ljava/lang/CharSequence;

    .line 559
    .line 560
    aput-object v23, v1, v16

    .line 561
    .line 562
    invoke-virtual {v12, v8, v1}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 570
    .line 571
    .line 572
    iput-object v0, v12, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 573
    .line 574
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 575
    .line 576
    .line 577
    move-result v0

    .line 578
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 579
    .line 580
    .line 581
    iput-boolean v0, v12, Lcom/apple/android/music/s1;->b0:Z

    .line 582
    .line 583
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 584
    .line 585
    .line 586
    move-result v0

    .line 587
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 588
    .line 589
    .line 590
    iput-boolean v0, v12, Lcom/apple/android/music/s1;->a0:Z

    .line 591
    .line 592
    sget-object v0, Lka/d;->a:Lai/t;

    .line 593
    .line 594
    invoke-static {v3}, Lka/d$a;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 599
    .line 600
    .line 601
    iput-object v0, v12, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 602
    .line 603
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 608
    .line 609
    .line 610
    iput-object v0, v12, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 611
    .line 612
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 617
    .line 618
    .line 619
    iput-object v0, v12, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 620
    .line 621
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 622
    .line 623
    .line 624
    const/4 v0, 0x1

    .line 625
    iput-boolean v0, v12, Lcom/apple/android/music/s1;->Y:Z

    .line 626
    .line 627
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 628
    .line 629
    .line 630
    move-result v0

    .line 631
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 632
    .line 633
    .line 634
    iput v0, v12, Lcom/apple/android/music/s1;->T:I

    .line 635
    .line 636
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 637
    .line 638
    .line 639
    iput v10, v12, Lcom/apple/android/music/s1;->V:I

    .line 640
    .line 641
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 642
    .line 643
    .line 644
    move-result-object v0

    .line 645
    if-eqz v0, :cond_12

    .line 646
    .line 647
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 648
    .line 649
    .line 650
    move-result-wide v0

    .line 651
    goto :goto_f

    .line 652
    :cond_12
    const-wide/16 v0, 0x0

    .line 653
    .line 654
    :goto_f
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 655
    .line 656
    .line 657
    iput-wide v0, v12, Lcom/apple/android/music/s1;->X:J

    .line 658
    .line 659
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 660
    .line 661
    .line 662
    move-result v0

    .line 663
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 664
    .line 665
    .line 666
    iput v0, v12, Lcom/apple/android/music/s1;->U:F

    .line 667
    .line 668
    rem-int v18, v18, v11

    .line 669
    .line 670
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 675
    .line 676
    .line 677
    iput-object v0, v12, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 678
    .line 679
    new-instance v0, Lcom/apple/android/music/profiles/b0;

    .line 680
    .line 681
    move-object/from16 v1, p0

    .line 682
    .line 683
    move v10, v5

    .line 684
    move-object v5, v9

    .line 685
    move-object v9, v2

    .line 686
    move-object v2, v8

    .line 687
    move-object/from16 v8, p3

    .line 688
    .line 689
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/profiles/b0;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/common/t0;)V

    .line 690
    .line 691
    .line 692
    move-object/from16 v24, v2

    .line 693
    .line 694
    move-object v2, v0

    .line 695
    move-object v0, v1

    .line 696
    move-object v1, v3

    .line 697
    move-object/from16 v3, v24

    .line 698
    .line 699
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 700
    .line 701
    .line 702
    iput-object v2, v12, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 703
    .line 704
    new-instance v2, Lcom/apple/android/music/profiles/g;

    .line 705
    .line 706
    move-object/from16 p3, v4

    .line 707
    .line 708
    const/4 v4, 0x1

    .line 709
    invoke-direct {v2, v0, v3, v1, v4}, Lcom/apple/android/music/profiles/g;-><init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v12}, Lcom/airbnb/epoxy/w;->t()V

    .line 713
    .line 714
    .line 715
    iput-object v2, v12, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 716
    .line 717
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 718
    .line 719
    .line 720
    add-int/lit8 v1, v10, 0x1

    .line 721
    .line 722
    move v12, v4

    .line 723
    move-object v2, v9

    .line 724
    move/from16 v18, v20

    .line 725
    .line 726
    const/4 v10, 0x6

    .line 727
    move-object/from16 v4, p3

    .line 728
    .line 729
    move-object v9, v5

    .line 730
    move v5, v1

    .line 731
    move-object v1, v8

    .line 732
    move-object v8, v3

    .line 733
    move/from16 v3, v19

    .line 734
    .line 735
    goto/16 :goto_e

    .line 736
    .line 737
    :cond_13
    move-object v8, v1

    .line 738
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    const v2, 0x7f07012e

    .line 743
    .line 744
    .line 745
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    new-instance v2, Lc8/a;

    .line 750
    .line 751
    invoke-direct {v2}, Lc8/a;-><init>()V

    .line 752
    .line 753
    .line 754
    const-string v3, "latestReleaseAndTopSongsModels"

    .line 755
    .line 756
    invoke-virtual {v2, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 757
    .line 758
    .line 759
    iget-object v3, v2, Lc8/a;->k:Ljava/util/BitSet;

    .line 760
    .line 761
    const/16 v4, 0xa

    .line 762
    .line 763
    invoke-virtual {v3, v4}, Ljava/util/BitSet;->set(I)V

    .line 764
    .line 765
    .line 766
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 767
    .line 768
    .line 769
    iput-object v8, v2, Lc8/a;->W:Ljava/util/ArrayList;

    .line 770
    .line 771
    const/4 v4, 0x3

    .line 772
    invoke-virtual {v3, v4}, Ljava/util/BitSet;->set(I)V

    .line 773
    .line 774
    .line 775
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 776
    .line 777
    .line 778
    iput v11, v2, Lc8/a;->Q:I

    .line 779
    .line 780
    int-to-float v4, v14

    .line 781
    const/4 v8, 0x5

    .line 782
    invoke-virtual {v3, v8}, Ljava/util/BitSet;->set(I)V

    .line 783
    .line 784
    .line 785
    const/4 v5, 0x6

    .line 786
    invoke-virtual {v3, v5}, Ljava/util/BitSet;->clear(I)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 790
    .line 791
    .line 792
    iput v4, v2, Lc8/a;->T:F

    .line 793
    .line 794
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 795
    .line 796
    .line 797
    iput v1, v2, Lc8/a;->M:I

    .line 798
    .line 799
    new-instance v6, Lcom/airbnb/epoxy/Carousel$b;

    .line 800
    .line 801
    const/4 v10, 0x0

    .line 802
    const/4 v11, 0x0

    .line 803
    const/4 v7, 0x0

    .line 804
    const/4 v8, 0x0

    .line 805
    const/4 v9, 0x0

    .line 806
    invoke-direct/range {v6 .. v11}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 807
    .line 808
    .line 809
    invoke-virtual {v2, v6}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    invoke-direct {v13, v15}, Lcom/airbnb/epoxy/A;-><init>(Ljava/util/ArrayList;)V

    .line 816
    .line 817
    .line 818
    const-string v1, "latestReleaseAndTopSongsSection"

    .line 819
    .line 820
    invoke-virtual {v13, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v0, v13}, Lcom/airbnb/epoxy/r;->add(Lcom/airbnb/epoxy/w;)V

    .line 824
    .line 825
    .line 826
    return-void

    .line 827
    :cond_14
    move-object v3, v8

    .line 828
    move-object v5, v9

    .line 829
    move/from16 v16, v11

    .line 830
    .line 831
    move v4, v12

    .line 832
    const/4 v8, 0x5

    .line 833
    goto :goto_11

    .line 834
    :goto_10
    iput-object v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->latestReleaseKey:Ljava/lang/String;

    .line 835
    .line 836
    iput-object v5, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->latestReleaseRelationship:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 837
    .line 838
    return-void

    .line 839
    :goto_11
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 840
    .line 841
    .line 842
    move-result-object v6

    .line 843
    if-eqz v6, :cond_2c

    .line 844
    .line 845
    array-length v6, v6

    .line 846
    if-nez v6, :cond_15

    .line 847
    .line 848
    move v6, v4

    .line 849
    goto :goto_12

    .line 850
    :cond_15
    move/from16 v6, v16

    .line 851
    .line 852
    :goto_12
    const-string v9, "similar-artists"

    .line 853
    .line 854
    if-nez v6, :cond_2b

    .line 855
    .line 856
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->showViewHeader(Ljava/lang/String;)Z

    .line 857
    .line 858
    .line 859
    move-result v6

    .line 860
    const-string v10, "playlists"

    .line 861
    .line 862
    if-eqz v6, :cond_16

    .line 863
    .line 864
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result v6

    .line 868
    if-eqz v6, :cond_17

    .line 869
    .line 870
    iget-object v6, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 871
    .line 872
    const v11, 0x7f14080c

    .line 873
    .line 874
    .line 875
    invoke-virtual {v6, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v6

    .line 879
    move/from16 v11, p3

    .line 880
    .line 881
    invoke-direct {v0, v3, v5, v11, v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V

    .line 882
    .line 883
    .line 884
    :cond_16
    move-object v11, v1

    .line 885
    move-object v12, v2

    .line 886
    move-object v1, v3

    .line 887
    move/from16 v22, v4

    .line 888
    .line 889
    goto :goto_13

    .line 890
    :cond_17
    move/from16 v11, p3

    .line 891
    .line 892
    const/4 v6, 0x0

    .line 893
    move/from16 v22, v4

    .line 894
    .line 895
    const/4 v4, 0x0

    .line 896
    const/16 v5, 0x8

    .line 897
    .line 898
    move v12, v11

    .line 899
    move-object v11, v1

    .line 900
    move-object v1, v3

    .line 901
    move v3, v12

    .line 902
    move-object v12, v2

    .line 903
    move-object/from16 v2, p2

    .line 904
    .line 905
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;ILjava/lang/Object;)V

    .line 906
    .line 907
    .line 908
    :goto_13
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 912
    .line 913
    .line 914
    move-result v0

    .line 915
    const v2, 0x7f0b007e

    .line 916
    .line 917
    .line 918
    sparse-switch v0, :sswitch_data_0

    .line 919
    .line 920
    .line 921
    :cond_18
    :goto_14
    move-object/from16 v0, p0

    .line 922
    .line 923
    goto/16 :goto_21

    .line 924
    .line 925
    :sswitch_0
    const-string v0, "singles"

    .line 926
    .line 927
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 928
    .line 929
    .line 930
    move-result v0

    .line 931
    if-nez v0, :cond_19

    .line 932
    .line 933
    goto :goto_14

    .line 934
    :cond_19
    :goto_15
    move-object/from16 v0, p0

    .line 935
    .line 936
    goto/16 :goto_16

    .line 937
    .line 938
    :sswitch_1
    const-string v0, "featured-playlists"

    .line 939
    .line 940
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 941
    .line 942
    .line 943
    move-result v0

    .line 944
    if-nez v0, :cond_19

    .line 945
    .line 946
    goto :goto_14

    .line 947
    :sswitch_2
    const-string v0, "more-to-see"

    .line 948
    .line 949
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 950
    .line 951
    .line 952
    move-result v0

    .line 953
    if-nez v0, :cond_19

    .line 954
    .line 955
    goto :goto_14

    .line 956
    :sswitch_3
    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 957
    .line 958
    .line 959
    move-result v0

    .line 960
    if-nez v0, :cond_1a

    .line 961
    .line 962
    goto :goto_14

    .line 963
    :cond_1a
    move-object/from16 v0, p0

    .line 964
    .line 965
    goto/16 :goto_1d

    .line 966
    .line 967
    :sswitch_4
    const-string v0, "full-albums"

    .line 968
    .line 969
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 970
    .line 971
    .line 972
    move-result v0

    .line 973
    if-nez v0, :cond_19

    .line 974
    .line 975
    goto :goto_14

    .line 976
    :sswitch_5
    const-string v0, "live-albums"

    .line 977
    .line 978
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 979
    .line 980
    .line 981
    move-result v0

    .line 982
    if-eqz v0, :cond_18

    .line 983
    .line 984
    goto :goto_15

    .line 985
    :sswitch_6
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 986
    .line 987
    .line 988
    move-result v0

    .line 989
    if-nez v0, :cond_1b

    .line 990
    .line 991
    goto :goto_14

    .line 992
    :cond_1b
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAboutSection()V

    .line 993
    .line 994
    .line 995
    const/4 v6, 0x0

    .line 996
    const/4 v4, 0x0

    .line 997
    const/16 v5, 0x8

    .line 998
    .line 999
    move-object/from16 v0, p0

    .line 1000
    .line 1001
    move-object/from16 v2, p2

    .line 1002
    .line 1003
    move/from16 v3, p3

    .line 1004
    .line 1005
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addViewHeader$default(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;ILjava/lang/Object;)V

    .line 1006
    .line 1007
    .line 1008
    iget-object v1, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1009
    .line 1010
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v1

    .line 1014
    const v2, 0x7f0b0021

    .line 1015
    .line 1016
    .line 1017
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 1018
    .line 1019
    .line 1020
    move-result v1

    .line 1021
    int-to-float v3, v1

    .line 1022
    const/4 v4, 0x1

    .line 1023
    move-object/from16 v1, p1

    .line 1024
    .line 1025
    move-object/from16 v2, p2

    .line 1026
    .line 1027
    move/from16 v5, p3

    .line 1028
    .line 1029
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1030
    .line 1031
    .line 1032
    return-void

    .line 1033
    :sswitch_7
    move-object/from16 v0, p0

    .line 1034
    .line 1035
    const-string v2, "appears-on-albums"

    .line 1036
    .line 1037
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v2

    .line 1041
    if-nez v2, :cond_1c

    .line 1042
    .line 1043
    goto/16 :goto_21

    .line 1044
    .line 1045
    :sswitch_8
    move-object/from16 v0, p0

    .line 1046
    .line 1047
    const-string v2, "music-videos"

    .line 1048
    .line 1049
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1050
    .line 1051
    .line 1052
    move-result v2

    .line 1053
    if-nez v2, :cond_1c

    .line 1054
    .line 1055
    goto/16 :goto_21

    .line 1056
    .line 1057
    :sswitch_9
    move-object/from16 v0, p0

    .line 1058
    .line 1059
    const-string v2, "latest-releases"

    .line 1060
    .line 1061
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1062
    .line 1063
    .line 1064
    move-result v2

    .line 1065
    if-nez v2, :cond_27

    .line 1066
    .line 1067
    goto/16 :goto_21

    .line 1068
    .line 1069
    :sswitch_a
    move-object/from16 v0, p0

    .line 1070
    .line 1071
    const-string v2, "more-to-hear"

    .line 1072
    .line 1073
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1074
    .line 1075
    .line 1076
    move-result v2

    .line 1077
    if-nez v2, :cond_1c

    .line 1078
    .line 1079
    goto/16 :goto_21

    .line 1080
    .line 1081
    :sswitch_b
    move-object/from16 v0, p0

    .line 1082
    .line 1083
    const-string v2, "compilation-albums"

    .line 1084
    .line 1085
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v2

    .line 1089
    if-nez v2, :cond_1c

    .line 1090
    .line 1091
    goto/16 :goto_21

    .line 1092
    .line 1093
    :cond_1c
    :goto_16
    iget v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->standardSwooshItemCountOnScreen:I

    .line 1094
    .line 1095
    int-to-float v3, v2

    .line 1096
    const/4 v4, 0x1

    .line 1097
    move-object/from16 v2, p2

    .line 1098
    .line 1099
    move/from16 v5, p3

    .line 1100
    .line 1101
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1102
    .line 1103
    .line 1104
    return-void

    .line 1105
    :sswitch_c
    move-object/from16 v0, p0

    .line 1106
    .line 1107
    const-string v2, "top-music-videos"

    .line 1108
    .line 1109
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1110
    .line 1111
    .line 1112
    move-result v2

    .line 1113
    if-nez v2, :cond_25

    .line 1114
    .line 1115
    goto/16 :goto_21

    .line 1116
    .line 1117
    :sswitch_d
    move-object/from16 v0, p0

    .line 1118
    .line 1119
    const-string v3, "all-upcoming-concerts"

    .line 1120
    .line 1121
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1122
    .line 1123
    .line 1124
    move-result v3

    .line 1125
    if-nez v3, :cond_1d

    .line 1126
    .line 1127
    goto/16 :goto_21

    .line 1128
    .line 1129
    :cond_1d
    move-object/from16 v5, p2

    .line 1130
    .line 1131
    goto :goto_18

    .line 1132
    :sswitch_e
    move-object/from16 v0, p0

    .line 1133
    .line 1134
    const-string v2, "top-releases"

    .line 1135
    .line 1136
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1137
    .line 1138
    .line 1139
    move-result v2

    .line 1140
    if-nez v2, :cond_1e

    .line 1141
    .line 1142
    goto/16 :goto_21

    .line 1143
    .line 1144
    :cond_1e
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v2

    .line 1148
    instance-of v2, v2, Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 1149
    .line 1150
    if-eqz v2, :cond_1f

    .line 1151
    .line 1152
    iget-object v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1153
    .line 1154
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v2

    .line 1158
    const v3, 0x7f0b007d

    .line 1159
    .line 1160
    .line 1161
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 1162
    .line 1163
    .line 1164
    move-result v12

    .line 1165
    move v4, v12

    .line 1166
    goto :goto_17

    .line 1167
    :cond_1f
    move/from16 v4, v22

    .line 1168
    .line 1169
    :goto_17
    iget v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->standardSwooshItemCountOnScreen:I

    .line 1170
    .line 1171
    int-to-float v3, v2

    .line 1172
    move-object/from16 v2, p2

    .line 1173
    .line 1174
    move/from16 v5, p3

    .line 1175
    .line 1176
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1177
    .line 1178
    .line 1179
    return-void

    .line 1180
    :sswitch_f
    move-object/from16 v0, p0

    .line 1181
    .line 1182
    move-object/from16 v5, p2

    .line 1183
    .line 1184
    const-string v3, "nearby-upcoming-concerts"

    .line 1185
    .line 1186
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v3

    .line 1190
    if-nez v3, :cond_20

    .line 1191
    .line 1192
    goto/16 :goto_21

    .line 1193
    .line 1194
    :cond_20
    :goto_18
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 1195
    .line 1196
    .line 1197
    iget-object v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1198
    .line 1199
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v3

    .line 1203
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 1204
    .line 1205
    .line 1206
    move-result v2

    .line 1207
    int-to-float v3, v2

    .line 1208
    iget-object v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1209
    .line 1210
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v2

    .line 1214
    const v4, 0x7f050015

    .line 1215
    .line 1216
    .line 1217
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 1218
    .line 1219
    .line 1220
    move-result v2

    .line 1221
    if-eqz v2, :cond_21

    .line 1222
    .line 1223
    const/4 v14, 0x4

    .line 1224
    goto :goto_19

    .line 1225
    :cond_21
    move v14, v8

    .line 1226
    :goto_19
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v2

    .line 1230
    if-eqz v2, :cond_22

    .line 1231
    .line 1232
    array-length v11, v2

    .line 1233
    goto :goto_1a

    .line 1234
    :cond_22
    move/from16 v11, v16

    .line 1235
    .line 1236
    :goto_1a
    invoke-static {v14, v11}, Ljava/lang/Math;->min(II)I

    .line 1237
    .line 1238
    .line 1239
    move-result v4

    .line 1240
    invoke-direct {v0, v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getConcertItemsToDisplay(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v2

    .line 1244
    move/from16 v5, p3

    .line 1245
    .line 1246
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1247
    .line 1248
    .line 1249
    return-void

    .line 1250
    :sswitch_10
    move-object/from16 v0, p0

    .line 1251
    .line 1252
    move-object/from16 v5, p2

    .line 1253
    .line 1254
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1255
    .line 1256
    .line 1257
    move-result v3

    .line 1258
    if-nez v3, :cond_23

    .line 1259
    .line 1260
    goto/16 :goto_21

    .line 1261
    .line 1262
    :cond_23
    iget-boolean v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 1263
    .line 1264
    if-eqz v3, :cond_24

    .line 1265
    .line 1266
    move/from16 v12, v22

    .line 1267
    .line 1268
    goto :goto_1b

    .line 1269
    :cond_24
    iget-object v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1270
    .line 1271
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v3

    .line 1275
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 1276
    .line 1277
    .line 1278
    move-result v12

    .line 1279
    :goto_1b
    int-to-float v3, v12

    .line 1280
    const/4 v4, 0x4

    .line 1281
    move-object v2, v5

    .line 1282
    move/from16 v5, p3

    .line 1283
    .line 1284
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1285
    .line 1286
    .line 1287
    return-void

    .line 1288
    :sswitch_11
    move-object/from16 v0, p0

    .line 1289
    .line 1290
    const-string v2, "radio-shows"

    .line 1291
    .line 1292
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v2

    .line 1296
    if-nez v2, :cond_25

    .line 1297
    .line 1298
    goto/16 :goto_21

    .line 1299
    .line 1300
    :sswitch_12
    move-object/from16 v0, p0

    .line 1301
    .line 1302
    const-string v2, "featured-albums"

    .line 1303
    .line 1304
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v2

    .line 1308
    if-nez v2, :cond_25

    .line 1309
    .line 1310
    goto/16 :goto_21

    .line 1311
    .line 1312
    :cond_25
    iget-object v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1313
    .line 1314
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v2

    .line 1318
    iget-boolean v3, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 1319
    .line 1320
    if-eqz v3, :cond_26

    .line 1321
    .line 1322
    const v3, 0x7f0b0078

    .line 1323
    .line 1324
    .line 1325
    goto :goto_1c

    .line 1326
    :cond_26
    const v3, 0x7f0b001e

    .line 1327
    .line 1328
    .line 1329
    :goto_1c
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 1330
    .line 1331
    .line 1332
    move-result v2

    .line 1333
    int-to-float v3, v2

    .line 1334
    const/4 v4, 0x1

    .line 1335
    move-object/from16 v2, p2

    .line 1336
    .line 1337
    move/from16 v5, p3

    .line 1338
    .line 1339
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1340
    .line 1341
    .line 1342
    return-void

    .line 1343
    :sswitch_13
    move-object/from16 v0, p0

    .line 1344
    .line 1345
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1346
    .line 1347
    .line 1348
    move-result v2

    .line 1349
    if-nez v2, :cond_27

    .line 1350
    .line 1351
    goto :goto_21

    .line 1352
    :cond_27
    :goto_1d
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v2

    .line 1356
    instance-of v2, v2, Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 1357
    .line 1358
    if-eqz v2, :cond_28

    .line 1359
    .line 1360
    iget-object v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1361
    .line 1362
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1363
    .line 1364
    .line 1365
    move-result-object v2

    .line 1366
    const v3, 0x7f0b007c

    .line 1367
    .line 1368
    .line 1369
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 1370
    .line 1371
    .line 1372
    move-result v12

    .line 1373
    move v4, v12

    .line 1374
    goto :goto_1e

    .line 1375
    :cond_28
    move/from16 v4, v22

    .line 1376
    .line 1377
    :goto_1e
    if-eqz v13, :cond_29

    .line 1378
    .line 1379
    if-nez v7, :cond_29

    .line 1380
    .line 1381
    iget-object v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1382
    .line 1383
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1384
    .line 1385
    .line 1386
    move-result-object v2

    .line 1387
    sget-object v3, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 1388
    .line 1389
    const v3, 0x7f0701a5

    .line 1390
    .line 1391
    .line 1392
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getFloat(I)F

    .line 1393
    .line 1394
    .line 1395
    move-result v2

    .line 1396
    :goto_1f
    move/from16 v5, p3

    .line 1397
    .line 1398
    move v3, v2

    .line 1399
    move-object/from16 v2, p2

    .line 1400
    .line 1401
    goto :goto_20

    .line 1402
    :cond_29
    iget-object v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 1403
    .line 1404
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v2

    .line 1408
    sget-object v3, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 1409
    .line 1410
    const v3, 0x7f0701ca

    .line 1411
    .line 1412
    .line 1413
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getFloat(I)F

    .line 1414
    .line 1415
    .line 1416
    move-result v2

    .line 1417
    goto :goto_1f

    .line 1418
    :goto_20
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1419
    .line 1420
    .line 1421
    return-void

    .line 1422
    :sswitch_14
    move-object/from16 v0, p0

    .line 1423
    .line 1424
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1425
    .line 1426
    .line 1427
    move-result v2

    .line 1428
    if-nez v2, :cond_2a

    .line 1429
    .line 1430
    :goto_21
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 1431
    .line 1432
    .line 1433
    iget v2, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->standardSwooshItemCountOnScreen:I

    .line 1434
    .line 1435
    int-to-float v3, v2

    .line 1436
    const/4 v4, 0x1

    .line 1437
    move-object/from16 v2, p2

    .line 1438
    .line 1439
    move/from16 v5, p3

    .line 1440
    .line 1441
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1442
    .line 1443
    .line 1444
    return-void

    .line 1445
    :cond_2a
    iget v1, v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->standardSwooshItemCountOnScreen:I

    .line 1446
    .line 1447
    int-to-float v3, v1

    .line 1448
    const/4 v4, 0x2

    .line 1449
    move-object/from16 v1, p1

    .line 1450
    .line 1451
    move-object/from16 v2, p2

    .line 1452
    .line 1453
    move/from16 v5, p3

    .line 1454
    .line 1455
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAbsolutePeekCarousel(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V

    .line 1456
    .line 1457
    .line 1458
    return-void

    .line 1459
    :cond_2b
    move-object v1, v3

    .line 1460
    invoke-virtual {v1, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1461
    .line 1462
    .line 1463
    move-result v0

    .line 1464
    if-eqz v0, :cond_2c

    .line 1465
    .line 1466
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->addAboutSection()V

    .line 1467
    .line 1468
    .line 1469
    :cond_2c
    return-void

    .line 1470
    nop

    .line 1471
    :sswitch_data_0
    .sparse-switch
        -0x6f36471f -> :sswitch_14
        -0x62951e98 -> :sswitch_13
        -0x59a0999d -> :sswitch_12
        -0x591a7b3c -> :sswitch_11
        -0x4e4e907a -> :sswitch_10
        -0x4aa1c3b0 -> :sswitch_f
        -0x250ab53c -> :sswitch_e
        -0xd07390e -> :sswitch_d
        0x1263a978 -> :sswitch_c
        0x15064b2e -> :sswitch_b
        0x187daf88 -> :sswitch_a
        0x1d3e54d2 -> :sswitch_9
        0x2817b400 -> :sswitch_8
        0x319fa603 -> :sswitch_7
        0x34e5a82a -> :sswitch_6
        0x4e1b67e5 -> :sswitch_5
        0x50ac68e2 -> :sswitch_4
        0x538623c1 -> :sswitch_3
        0x6c253f79 -> :sswitch_2
        0x79aa9e02 -> :sswitch_1
        0x7cd8052b -> :sswitch_0
    .end sparse-switch
.end method

.method public final setAddMusicMode(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->ctx:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const p1, 0x7f0b0078

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const p1, 0x7f0b001f

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->standardSwooshItemCountOnScreen:I

    .line 23
    .line 24
    return-void
.end method

.method public final setCurrentData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->currentData:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    return-void
.end method

.method public final setEditSession(LJ9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->editSession:LJ9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setFirstConcertShelfEpoxyIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->firstConcertShelfEpoxyIndex:I

    .line 2
    .line 3
    return-void
.end method

.method public final setImpressionLogger(LN8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-void
.end method

.method public final setNumOfFragmentsToPop(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->numOfFragmentsToPop:I

    .line 2
    .line 3
    return-void
.end method

.method public final setRecommendationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSelectedItemIds(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->selectedItemIds:Ljava/util/Set;

    .line 7
    .line 8
    return-void
.end method
