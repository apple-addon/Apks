.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;
.super Lcom/airbnb/epoxy/paging/PagedListEpoxyController;
.source "MusicApp"

# interfaces
.implements LHa/a;
.implements Lc8/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;,
        Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "LHa/a;",
        "Lc8/j;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ee\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010#\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0002\u0008\u0007\u0018\u0000 \u0098\u00022\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0004\u0099\u0002\u009a\u0002B;\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J%\u0010\u001c\u001a\u0006\u0012\u0002\u0008\u00030\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00132\u0010\u0010\u001f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001b0\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014\u00a2\u0006\u0004\u0008&\u0010%J+\u0010+\u001a\u00020\u00132\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010)\u001a\u00020\u00182\n\u0008\u0002\u0010*\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\u0008+\u0010,J!\u0010.\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008.\u0010/J!\u00100\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u00080\u0010/J!\u00101\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u00081\u0010/J!\u00102\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u00082\u0010/J!\u00103\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u00083\u0010/J\u0015\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0018\u00a2\u0006\u0004\u00085\u00106J\r\u00107\u001a\u00020\u0013\u00a2\u0006\u0004\u00087\u0010\u0015J\r\u00109\u001a\u000208\u00a2\u0006\u0004\u00089\u0010:J-\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\u0008\u0008\u0002\u0010=\u001a\u00020<2\n\u0008\u0002\u0010?\u001a\u0004\u0018\u00010>\u00a2\u0006\u0004\u0008A\u0010BJ%\u0010G\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020C2\u0006\u0010\u001a\u001a\u00020D2\u0006\u0010F\u001a\u00020E\u00a2\u0006\u0004\u0008G\u0010HJ\u000f\u0010I\u001a\u000208H\u0016\u00a2\u0006\u0004\u0008I\u0010:J1\u0010P\u001a\u00020N2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00182\n\u0008\u0002\u0010O\u001a\u0004\u0018\u00010N\u00a2\u0006\u0004\u0008P\u0010QJ\u000f\u0010R\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008R\u0010:J!\u0010S\u001a\u0002082\u0010\u0010\u001f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001b0\u001eH\u0002\u00a2\u0006\u0004\u0008S\u0010TJ!\u0010U\u001a\u0002082\u0010\u0010\u001f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001b0\u001eH\u0002\u00a2\u0006\u0004\u0008U\u0010TJ!\u0010V\u001a\u0002082\u0010\u0010\u001f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001b0\u001eH\u0002\u00a2\u0006\u0004\u0008V\u0010TJ\u0019\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010W\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008Y\u0010ZJ!\u0010\\\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\'2\u0008\u0010[\u001a\u0004\u0018\u00010EH\u0002\u00a2\u0006\u0004\u0008\\\u0010]J+\u0010b\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\u0008\u0010`\u001a\u0004\u0018\u00010E2\u0008\u0010a\u001a\u0004\u0018\u00010EH\u0002\u00a2\u0006\u0004\u0008b\u0010cJ\'\u0010d\u001a\u00020\u0013*\u00020^2\u0008\u0010`\u001a\u0004\u0018\u00010E2\u0008\u0010a\u001a\u0004\u0018\u00010EH\u0002\u00a2\u0006\u0004\u0008d\u0010cJ5\u0010k\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020e2\u0008\u0010g\u001a\u0004\u0018\u00010E2\u0008\u0010i\u001a\u0004\u0018\u00010h2\u0006\u0010j\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008k\u0010lJ)\u0010n\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\'2\u0008\u0010m\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020eH\u0002\u00a2\u0006\u0004\u0008n\u0010oJ\'\u0010q\u001a\u0002082\u0006\u0010W\u001a\u00020\'2\u0006\u0010m\u001a\u00020E2\u0006\u0010p\u001a\u00020eH\u0002\u00a2\u0006\u0004\u0008q\u0010rJ\u000f\u0010s\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008s\u0010:J\u0017\u0010u\u001a\u0002082\u0006\u0010t\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008u\u0010vJ9\u0010z\u001a\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y\u0018\u00010\u001e2\u0008\u0010x\u001a\u0004\u0018\u00010wH\u0002\u00a2\u0006\u0004\u0008z\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010EH\u0002\u00a2\u0006\u0004\u0008|\u0010}J&\u0010\u0080\u0001\u001a\u00020\u00132\n\u0010~\u001a\u0006\u0012\u0002\u0008\u00030\u001b2\u0006\u0010\u007f\u001a\u00020>H\u0002\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010EH\u0002\u00a2\u0006\u0005\u0008\u0082\u0001\u0010}J\'\u0010\u0084\u0001\u001a\u0006\u0012\u0002\u0008\u00030\u001b2\u0006\u0010\u001a\u001a\u00020\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u0018H\u0002\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0002H\u0002\u00a2\u0006\u0005\u0008\u0086\u0001\u0010vJ\u0011\u0010\u0087\u0001\u001a\u000208H\u0002\u00a2\u0006\u0005\u0008\u0087\u0001\u0010:J\u0011\u0010\u0088\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u0088\u0001\u0010\u0015J\u0011\u0010\u0089\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u0089\u0001\u0010\u0015J\u0011\u0010\u008a\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u008a\u0001\u0010\u0015J\u0012\u0010\u008b\u0001\u001a\u00020<H\u0002\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030\u008d\u0001H\u0002\u00a2\u0006\u0006\u0008\u008e\u0001\u0010\u008f\u0001J5\u0010\u0091\u0001\u001a\u00020\u00132\u0010\u0010\u001f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001b0\u001e2\u0006\u0010W\u001a\u00020\'2\u0007\u0010\u0090\u0001\u001a\u000208H\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001J5\u0010\u0096\u0001\u001a\u00020\u00132\u0007\u0010\u0093\u0001\u001a\u00020E2\u0006\u0010K\u001a\u00020w2\u0006\u0010W\u001a\u00020\'2\u0008\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002\u00a2\u0006\u0006\u0008\u0096\u0001\u0010\u0097\u0001J\u001a\u0010\u0098\u0001\u001a\u0002082\u0006\u0010K\u001a\u00020wH\u0002\u00a2\u0006\u0006\u0008\u0098\u0001\u0010\u0099\u0001J#\u0010\u009a\u0001\u001a\u00020\u00132\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0002\u00a2\u0006\u0005\u0008\u009a\u0001\u0010/J\u001c\u0010\u009b\u0001\u001a\u00020\u00182\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009c\u0001J#\u0010\u009e\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u009d\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0002\u00a2\u0006\u0006\u0008\u009e\u0001\u0010\u009f\u0001J\u001a\u0010\u00a0\u0001\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002H\u0002\u00a2\u0006\u0006\u0008\u00a0\u0001\u0010\u009c\u0001J\u0019\u0010\u00a1\u0001\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0018H\u0002\u00a2\u0006\u0005\u0008\u00a1\u0001\u00106J\u0011\u0010\u00a2\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00a2\u0001\u0010\u0015J-\u0010\u00a4\u0001\u001a\u00020@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030\u00a3\u00012\u0008\u0008\u0002\u0010=\u001a\u00020<H\u0002\u00a2\u0006\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001J/\u0010\u00a7\u0001\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030\u00a6\u00012\u0008\u0008\u0002\u0010=\u001a\u00020<H\u0002\u00a2\u0006\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001J$\u0010\u00ab\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030\u00a9\u00012\u0007\u0010\u00aa\u0001\u001a\u000208H\u0002\u00a2\u0006\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001J$\u0010\u00ad\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030\u00a9\u00012\u0007\u0010\u00aa\u0001\u001a\u000208H\u0002\u00a2\u0006\u0006\u0008\u00ad\u0001\u0010\u00ac\u0001J(\u0010\u00b0\u0001\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\'2\u000c\u0008\u0002\u0010\u00af\u0001\u001a\u0005\u0018\u00010\u00ae\u0001H\u0002\u00a2\u0006\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001J\u001c\u0010\u00b4\u0001\u001a\u00030\u00b3\u00012\u0007\u0010\u00b2\u0001\u001a\u000208H\u0002\u00a2\u0006\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001J\u0011\u0010\u00b6\u0001\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u00b6\u0001\u0010\u0015J/\u0010\u00ba\u0001\u001a\u00020\u00132\u0008\u0010\u00b7\u0001\u001a\u00030\u008d\u00012\u0008\u0010\u00b8\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u00b9\u0001\u001a\u000208H\u0002\u00a2\u0006\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001J/\u0010\u00bd\u0001\u001a\u00030\u00bc\u00012\u0008\u0010\u00b7\u0001\u001a\u00030\u008d\u00012\u0008\u0010\u00b8\u0001\u001a\u00030\u008d\u00012\u0006\u0010;\u001a\u000208H\u0002\u00a2\u0006\u0006\u0008\u00bd\u0001\u0010\u00be\u0001J\u001d\u0010\u00bf\u0001\u001a\u0004\u0018\u0001082\u0007\u0010\u0093\u0001\u001a\u00020EH\u0002\u00a2\u0006\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0006\u0010\u00c1\u0001R\u0015\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0008\u0010\u00c2\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\n\u0010\u00c3\u0001R\u001a\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000f\n\u0005\u0008\u000c\u0010\u00c4\u0001\u001a\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u000e\u0010\u00c7\u0001R\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0010\u0010\u00c8\u0001R\u0017\u0010\u00c9\u0001\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001R\u0017\u0010\u00cb\u0001\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cb\u0001\u0010\u00ca\u0001R\u0017\u0010\u00cc\u0001\u001a\u00020E8\u0002X\u0082D\u00a2\u0006\u0008\n\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001R\u0018\u0010\u00cf\u0001\u001a\u00030\u00ce\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001R)\u0010W\u001a\u0004\u0018\u00010\'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008W\u0010\u00d1\u0001\u001a\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001\"\u0006\u0008\u00d4\u0001\u0010\u00d5\u0001R,\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d6\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001\u001a\u0006\u0008\u00d9\u0001\u0010\u00da\u0001\"\u0006\u0008\u00db\u0001\u0010\u00dc\u0001R0\u0010\u00dd\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00dd\u0001\u0010\u00de\u0001\u001a\u0006\u0008\u00df\u0001\u0010\u00e0\u0001\"\u0005\u0008\u00e1\u0001\u0010!R\u001b\u0010\u00e2\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e2\u0001\u0010\u00e3\u0001R(\u0010\u00b9\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00b9\u0001\u0010\u00e4\u0001\u001a\u0005\u0008\u00b9\u0001\u0010:\"\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001R(\u0010\u00e7\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00e7\u0001\u0010\u00e4\u0001\u001a\u0005\u0008\u00e8\u0001\u0010:\"\u0006\u0008\u00e9\u0001\u0010\u00e6\u0001R(\u0010\u00ea\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00ea\u0001\u0010\u00ca\u0001\u001a\u0006\u0008\u00eb\u0001\u0010\u00ec\u0001\"\u0005\u0008\u00ed\u0001\u00106R(\u0010\u00ee\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00ee\u0001\u0010\u00e4\u0001\u001a\u0005\u0008\u00ee\u0001\u0010:\"\u0006\u0008\u00ef\u0001\u0010\u00e6\u0001R(\u0010\u00f0\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f0\u0001\u0010\u00e4\u0001\u001a\u0005\u0008\u00f0\u0001\u0010:\"\u0006\u0008\u00f1\u0001\u0010\u00e6\u0001R(\u0010\u00f2\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f2\u0001\u0010\u00e4\u0001\u001a\u0005\u0008\u00f2\u0001\u0010:\"\u0006\u0008\u00f3\u0001\u0010\u00e6\u0001R\u0019\u0010\u00f4\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00f4\u0001\u0010\u00e4\u0001R(\u0010\u00f6\u0001\u001a\u0011\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u000208\u0018\u00010\u00f5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00f6\u0001\u0010\u00f7\u0001R%\u0010\u00fa\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020E0\u00f9\u00010\u00f8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fa\u0001\u0010\u00fb\u0001R\u0018\u0010\u00fd\u0001\u001a\u00030\u00fc\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001R\u0018\u0010\u0080\u0002\u001a\u00030\u00ff\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0082\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0002\u0010\u00e4\u0001R\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0002\u0010\u0087\u0002R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0088\u0002\u0010\u0089\u0002R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0002\u0010\u008c\u0002R\u0017\u0010\u008d\u0002\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0002\u0010\u00ca\u0001R\u0017\u0010\u008e\u0002\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008e\u0002\u0010\u00ca\u0001R\u0017\u0010\u008f\u0002\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008f\u0002\u0010\u00ca\u0001R\u0018\u0010\u0092\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0090\u0002\u0010\u0091\u0002R\u0016\u0010\u0093\u0002\u001a\u0002088BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0093\u0002\u0010:R\u0017\u0010\u0095\u0002\u001a\u00020\u00188BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0094\u0002\u0010\u00ec\u0001R\u0018\u0010\u0097\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0096\u0002\u0010\u0091\u0002\u00a8\u0006\u009f\u0002\u00b2\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002\u00b2\u0006,\u0010\u009e\u0002\u001a!\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y0\u009d\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;",
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "LHa/a;",
        "Lc8/j;",
        "Le/i;",
        "context",
        "Lo7/A;",
        "callbacks",
        "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;",
        "addMusicCallback",
        "Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "playlistPresenter",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "floatingElementsViewModel",
        "Landroid/os/Bundle;",
        "arguments",
        "<init>",
        "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V",
        "",
        "pauseMotion",
        "()V",
        "restartMotion",
        "clearCachedHeader",
        "",
        "currentPosition",
        "item",
        "Lcom/airbnb/epoxy/w;",
        "buildItemModel",
        "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;",
        "",
        "models",
        "addModels",
        "(Ljava/util/List;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "playlistCollection",
        "menuItemId",
        "launchMode",
        "onOptionSelectedToolbar",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;)V",
        "position",
        "onAddToLibraryItemActionSwiped",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "onDownloadItemActionSwiped",
        "onDeleteFromLibraryItemActionSwiped",
        "onPlayNextItemActionSwiped",
        "onAddToQueueItemActionSwiped",
        "dy",
        "onDragOverScroll",
        "(I)V",
        "onDragOverScrollEnded",
        "",
        "isHeaderBound",
        "()Z",
        "isExpand",
        "",
        "animDuration",
        "Landroidx/databinding/ViewDataBinding;",
        "headerBinding",
        "Landroid/animation/Animator;",
        "animateHeader",
        "(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "",
        "shareTitle",
        "shareItem",
        "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V",
        "isBuildingModelsInProgress",
        "Landroid/view/ViewGroup;",
        "view",
        "width",
        "height",
        "Landroid/graphics/Bitmap;",
        "composeBitmap",
        "getBitmapFromLayoutWithComposeView",
        "(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;",
        "isPlaylistEditable",
        "shouldAddNoResultsModel",
        "(Ljava/util/List;)Z",
        "isEmptyFavoritePlaylist",
        "isEmptyItem",
        "playlist",
        "Lcom/airbnb/epoxy/l;",
        "addHeaderModel",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;",
        "flavorArtworkToken",
        "loadUserPlaylistArtworkForTablet",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;)V",
        "Landroid/view/TextureView;",
        "videoTexture",
        "videoAssetUrl",
        "playlistName",
        "startCatalogHeaderMotionIfNeeded",
        "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V",
        "createAndAssignMotionManager",
        "Lcom/apple/android/music/model/ArtworkVariantType;",
        "artworkTokenFlavor",
        "libraryArtworkToken",
        "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;",
        "editorialVideo",
        "isMotionEnabled",
        "getMotionAssetUrl",
        "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;",
        "artworkToken",
        "populateNonUberArtwork",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V",
        "variant",
        "isArtworkCached",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z",
        "hasCollabData",
        "mediaEntity",
        "mediaEntityHasCollabAttributes",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "collabRelationship",
        "Lai/u;",
        "getProfileImageAttributes",
        "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;",
        "getSubtitle",
        "()Ljava/lang/String;",
        "boundModel",
        "binding",
        "checkPendingRestoreHeader",
        "(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V",
        "getNotes",
        "pos",
        "addTrackModel",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Lcom/airbnb/epoxy/w;",
        "isItemAvailable",
        "shouldShowTrackPosition",
        "addBottomLoadingModel",
        "showEmptyFavoritePlaylistMessage",
        "addNoSearchResultsModel",
        "getPlaylistDurationInMillis",
        "()J",
        "Landroid/view/View;",
        "centerViewInRemainingScreenSpace",
        "(Landroid/view/View;)V",
        "forceSquare",
        "addFooterModel",
        "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/Playlist;Z)V",
        "key",
        "Lm7/j;",
        "style",
        "addExtraSection",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lm7/j;)V",
        "showSeeAll",
        "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z",
        "onSwipeItem",
        "getPlaylistItemIndex",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "",
        "getIndexesMapForItem",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/Set;",
        "getItemIndexWithFormerIds",
        "putBackSwipedItem",
        "postError",
        "Lq8/J3;",
        "animateNonUberHeader",
        "(ZLq8/J3;J)Landroid/animation/Animator;",
        "Lq8/M3;",
        "animateUberHeader",
        "(ZLq8/M3;J)Landroid/animation/Animator;",
        "Landroid/widget/ImageView;",
        "isCurrentlyInSearchMode",
        "animateSearchWidgetIcon",
        "(Landroid/widget/ImageView;Z)V",
        "setSearchWidgetIcon",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "savedCoverRecipe",
        "createArtworkRecipeCover",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V",
        "passPlaylistParam",
        "Landroid/view/View$OnClickListener;",
        "createPlaybackButtonClickListener",
        "(Z)Landroid/view/View$OnClickListener;",
        "handlePlaylistActionButtonClick",
        "regularButtons",
        "searchButtons",
        "isInSearchMode",
        "setPlaybackButtonsState",
        "(Landroid/view/View;Landroid/view/View;Z)V",
        "Landroid/animation/ValueAnimator;",
        "createPlaybackButtonCrossFadeAnimation",
        "(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;",
        "isDirectlyRelatedContentSection",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "Le/i;",
        "Lo7/A;",
        "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;",
        "Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "getPlaylistPresenter",
        "()Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "Landroid/os/Bundle;",
        "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT",
        "I",
        "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT",
        "contributors",
        "Ljava/lang/String;",
        "Lo7/E;",
        "playlistPageViewController",
        "Lo7/E;",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "getPlaylist",
        "()Lcom/apple/android/music/mediaapi/models/Playlist;",
        "setPlaylist",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "pageData",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getPageData",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "setPageData",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "suggestedItems",
        "Ljava/util/List;",
        "getSuggestedItems$app_fuseRelease",
        "()Ljava/util/List;",
        "setSuggestedItems$app_fuseRelease",
        "currentlyPreviewingSuggestedItem",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Z",
        "setInSearchMode",
        "(Z)V",
        "hasNoSearchResults",
        "getHasNoSearchResults",
        "setHasNoSearchResults",
        "softKeyboardVisibleHeight",
        "getSoftKeyboardVisibleHeight",
        "()I",
        "setSoftKeyboardVisibleHeight",
        "isLoadingMoreSearchResults",
        "setLoadingMoreSearchResults",
        "isHeaderExpanded",
        "setHeaderExpanded",
        "isHeaderAnimating",
        "setHeaderAnimating",
        "isHeaderExpandRequested",
        "Lkotlin/Pair;",
        "mPendingRestorePropertiesHeader",
        "Lkotlin/Pair;",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "headerLiveImageUrls",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/airbnb/epoxy/M;",
        "mVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "LY7/b;",
        "mMotionMgrRegistry",
        "LY7/b;",
        "isUserPlaylistAndEditable",
        "LNj/r0;",
        "recipeCoverBitmapCreationJob",
        "LNj/r0;",
        "cachedHeader",
        "Lcom/airbnb/epoxy/l;",
        "buildPassCollabEnabled",
        "Ljava/lang/Boolean;",
        "Lm7/f;",
        "buildPassColorScheme",
        "Lm7/f;",
        "endSpacing",
        "itemSpacing",
        "peek",
        "getColorScheme",
        "()Lm7/f;",
        "colorScheme",
        "isDarkArtwork",
        "getArtworkBGColor",
        "artworkBGColor",
        "getArtworkColorScheme",
        "artworkColorScheme",
        "Companion",
        "e",
        "b",
        "Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel",
        "",
        "profileAttribs",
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

.field private static final ADD_MUSIC_TARGET_ID:Ljava/lang/String; = "addMusic"

.field private static final BLEND_MODE_ADD_THRESHOLD:F = 0.01f

.field private static final BLEND_MODE_REMOVE_THRESHOLD:F = 0.99f

.field private static final COVER_ARTWORK_TOKEN_START:Ljava/lang/String; = "rt."

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$e;

.field private static final FILE_SCHEME:Ljava/lang/String; = "file"

.field private static final HEADER_ANIMATION_DURATION:J = 0xfaL

.field private static final HEADER_ANIMATION_INTERPOLATOR:Landroid/view/animation/PathInterpolator;

.field public static final HEADER_KEY:Ljava/lang/String; = "Header"

.field private static final HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

.field private static final IS_STANDARD_ANIMATION_MODE:Z

.field private static final MAG_GLASS_ANIMATION_START_DELAY:J = 0x7dL

.field public static final MEDIA_ENTITY_EMPTY_ID:Ljava/lang/String; = "empty_entity_id"

.field private static final OVERSCROLL_OVERSHOOT_TENSION:F

.field private static final PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$d;

.field private static final REFRESH_SUGGESTED_TARGET_ID:Ljava/lang/String; = "refreshSelectedSongs"

.field private static final STAGGERED_OVERSCROLL_END_ANIM_START_DELAY:I

.field private static final SUGGESTED_LOCATION_NAME:Ljava/lang/String; = "Suggested Songs"

.field private static final SUGGESTED_SECTION_NAME:Ljava/lang/String; = "Suggested"

.field private static final TAG:Ljava/lang/String; = "PlaylistPageController"


# instance fields
.field private final PROFILE_SWOOSH_ITEMS_COLUMN_COUNT:I

.field private final STANDARD_SWOOSH_ITEMS_COLUMN_COUNT:I

.field private final addMusicCallback:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;

.field private final arguments:Landroid/os/Bundle;

.field private buildPassCollabEnabled:Ljava/lang/Boolean;

.field private buildPassColorScheme:Lm7/f;

.field private cachedHeader:Lcom/airbnb/epoxy/l;

.field private final callbacks:Lo7/A;

.field private final context:Le/i;

.field private final contributors:Ljava/lang/String;

.field private currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final endSpacing:I

.field private final floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

.field private hasNoSearchResults:Z

.field private final headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private isHeaderAnimating:Z

.field private isHeaderExpandRequested:Z

.field private isHeaderExpanded:Z

.field private isInSearchMode:Z

.field private isLoadingMoreSearchResults:Z

.field private isUserPlaylistAndEditable:Z

.field private final itemSpacing:I

.field private final mMotionMgrRegistry:LY7/b;

.field private mPendingRestorePropertiesHeader:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final mVisibilityTracker:Lcom/airbnb/epoxy/M;

.field private pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private final peek:I

.field private playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

.field private final playlistPageViewController:Lo7/E;

.field private final playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

.field private recipeCoverBitmapCreationJob:LNj/r0;

.field private softKeyboardVisibleHeight:I

.field private suggestedItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$e;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$d;

    .line 9
    .line 10
    invoke-direct {v0}, Landroidx/recyclerview/widget/m$e;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$d;

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 16
    .line 17
    const-string v1, "height"

    .line 18
    .line 19
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 20
    .line 21
    invoke-direct {v0, v2, v1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 25
    .line 26
    invoke-static {}, Lja/c;->b()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f14091a

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    sput-boolean v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->IS_STANDARD_ANIMATION_MODE:Z

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const v1, 0x3f666666    # 0.9f

    .line 54
    .line 55
    .line 56
    :goto_0
    sput v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->OVERSCROLL_OVERSHOOT_TENSION:F

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const/16 v0, 0x14

    .line 63
    .line 64
    :goto_1
    sput v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->STAGGERED_OVERSCROLL_END_ANIM_START_DELAY:I

    .line 65
    .line 66
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 67
    .line 68
    const/high16 v1, 0x3f800000    # 1.0f

    .line 69
    .line 70
    const/high16 v2, 0x3e800000    # 0.25f

    .line 71
    .line 72
    const v3, 0x3dcccccd    # 0.1f

    .line 73
    .line 74
    .line 75
    invoke-direct {v0, v2, v3, v2, v1}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 76
    .line 77
    .line 78
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEADER_ANIMATION_INTERPOLATOR:Landroid/view/animation/PathInterpolator;

    .line 79
    .line 80
    return-void
.end method

.method public constructor <init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V
    .locals 7

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callbacks"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "addMusicCallback"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playlistPresenter"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "floatingElementsViewModel"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$d;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;ILkotlin/jvm/internal/g;)V

    .line 3
    iput-object p1, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 4
    iput-object p2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 5
    iput-object p3, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addMusicCallback:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;

    .line 6
    iput-object p4, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 7
    iput-object p5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 8
    iput-object p6, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const p3, 0x7f0b001f

    invoke-virtual {p0, p3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result p0

    iput p0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->STANDARD_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const p3, 0x7f0b0021

    invoke-virtual {p0, p3}, Landroid/content/res/Resources;->getInteger(I)I

    move-result p0

    iput p0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->PROFILE_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 11
    const-string p0, "contributors"

    iput-object p0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->contributors:Ljava/lang/String;

    .line 12
    new-instance p0, Lo7/E;

    invoke-direct {p0, p1}, Lo7/E;-><init>(Landroid/content/Context;)V

    iput-object p0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    const/4 p0, 0x1

    .line 13
    iput-boolean p0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 14
    iput-boolean p0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpandRequested:Z

    .line 15
    new-instance p3, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p3}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object p3, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 16
    new-instance p3, Lcom/airbnb/epoxy/M;

    invoke-direct {p3}, Lcom/airbnb/epoxy/M;-><init>()V

    iput-object p3, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 17
    new-instance p3, LY7/b;

    invoke-direct {p3}, LY7/b;-><init>()V

    iput-object p3, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mMotionMgrRegistry:LY7/b;

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const p4, 0x7f07013a

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    iput p3, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->endSpacing:I

    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const p4, 0x7f07012d

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    iput p3, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->itemSpacing:I

    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p3, 0x7f07012e

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    iput p1, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->peek:I

    .line 21
    invoke-virtual {v1, p0}, Lcom/airbnb/epoxy/r;->setDebugLoggingEnabled(Z)V

    .line 22
    invoke-interface {p2}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    move-result-object p0

    invoke-interface {p0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    move-result-object p0

    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$a;

    invoke-direct {p1, v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$a;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)V

    invoke-virtual {p0, p1}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    return-void
.end method

.method public synthetic constructor <init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;ILkotlin/jvm/internal/g;)V
    .locals 7

    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_0

    const/4 p6, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;-><init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V

    return-void
.end method

.method public static synthetic A(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$193$lambda$192(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateNonUberHeader$lambda$163([Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(ZLandroid/view/View;Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(ZLandroid/view/View;Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$188([Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F(Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$24(Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$90$lambda$89(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$126$lambda$125(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addNoSearchResultsModel$lambda$102$lambda$99(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$22(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M(Landroid/widget/ImageView;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$196$lambda$195(Landroid/widget/ImageView;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O(Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addNoSearchResultsModel$lambda$102$lambda$101(Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonClickListener$lambda$205(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZLandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)Z
    .locals 1

    .line 1
    move-object v0, p2

    .line 2
    move p2, p0

    .line 3
    move-object p0, p1

    .line 4
    move-object p1, v0

    .line 5
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$85(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;Landroid/view/View;I)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static synthetic S(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addModels$lambda$1$lambda$0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$46(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;ZLjava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;ZLjava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)V
    .locals 1

    .line 1
    move-object v0, p2

    .line 2
    move p2, p0

    .line 3
    move-object p0, p1

    .line 4
    move-object p1, v0

    .line 5
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$84(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic W(Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->showEmptyFavoritePlaylistMessage$lambda$97$lambda$96(Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X(Lq8/M3;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onDragOverScroll$lambda$149$lambda$148$lambda$147(Lq8/M3;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Y(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)V
    .locals 1

    .line 1
    move-object v0, p2

    .line 2
    move p2, p0

    .line 3
    move-object p0, p1

    .line 4
    move-object p1, v0

    .line 5
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$86(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic Z(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$10$lambda$9(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$centerViewInRemainingScreenSpace(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->centerViewInRemainingScreenSpace(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$checkPendingRestoreHeader(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->checkPendingRestoreHeader(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$createAndAssignMotionManager(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Lo7/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Le/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getHEADER_ANIMATION_INTERPOLATOR$cp()Landroid/view/animation/PathInterpolator;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEADER_ANIMATION_INTERPOLATOR:Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getHeaderLiveImageUrls$p(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setPlaybackButtonsState(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setPlaybackButtonsState(Landroid/view/View;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final addBottomLoadingModel()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/P;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/P;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "loading_more_items_from_pages"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final addExtraSection(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lm7/j;)V
    .locals 16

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
    move-object/from16 v3, p4

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    const/4 v5, 0x0

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v4, v5

    .line 24
    :goto_0
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 25
    .line 26
    iget-boolean v6, v6, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-direct {v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->showSeeAll(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    new-instance v7, Lcom/apple/android/music/F0;

    .line 41
    .line 42
    invoke-direct {v7}, Lcom/apple/android/music/F0;-><init>()V

    .line 43
    .line 44
    .line 45
    new-instance v8, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v9, "extra:header:"

    .line 48
    .line 49
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {v7, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    const-string v8, "collaborators"

    .line 63
    .line 64
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_2

    .line 69
    .line 70
    sget-object v8, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    const v9, 0x7f14034d

    .line 77
    .line 78
    .line 79
    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    :goto_1
    if-eqz v6, :cond_3

    .line 89
    .line 90
    sget-object v9, Lka/d;->a:Lai/t;

    .line 91
    .line 92
    iget-object v9, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 93
    .line 94
    invoke-static {v9, v8}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    goto :goto_2

    .line 99
    :cond_3
    new-instance v9, Landroid/text/SpannableString;

    .line 100
    .line 101
    invoke-direct {v9, v8}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    move-object v8, v9

    .line 105
    :goto_2
    invoke-virtual {v7, v8}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 106
    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    invoke-virtual {v7, v8}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 110
    .line 111
    .line 112
    iget v9, v3, Lm7/j;->a:F

    .line 113
    .line 114
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 119
    .line 120
    .line 121
    iput-object v9, v7, Lcom/apple/android/music/F0;->Q:Ljava/lang/Float;

    .line 122
    .line 123
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 124
    .line 125
    .line 126
    iget-object v9, v3, Lm7/j;->d:Ljava/lang/Integer;

    .line 127
    .line 128
    iput-object v9, v7, Lcom/apple/android/music/F0;->U:Ljava/lang/Integer;

    .line 129
    .line 130
    iget v3, v3, Lm7/j;->c:I

    .line 131
    .line 132
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 137
    .line 138
    .line 139
    iput-object v10, v7, Lcom/apple/android/music/F0;->V:Ljava/lang/Integer;

    .line 140
    .line 141
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 150
    .line 151
    .line 152
    iput-object v10, v7, Lcom/apple/android/music/F0;->T:Ljava/lang/Boolean;

    .line 153
    .line 154
    if-eqz v6, :cond_4

    .line 155
    .line 156
    new-instance v6, Lo7/U;

    .line 157
    .line 158
    move-object/from16 v10, p3

    .line 159
    .line 160
    invoke-direct {v6, v1, v10, v0, v2}, Lo7/U;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_4
    move-object v6, v5

    .line 165
    :goto_3
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 166
    .line 167
    .line 168
    if-nez v6, :cond_5

    .line 169
    .line 170
    iput-object v5, v7, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_5
    new-instance v10, Lcom/airbnb/epoxy/q0;

    .line 174
    .line 175
    invoke-direct {v10, v6}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 176
    .line 177
    .line 178
    iput-object v10, v7, Lcom/apple/android/music/F0;->W:Lcom/airbnb/epoxy/q0;

    .line 179
    .line 180
    :goto_4
    invoke-interface {v0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 181
    .line 182
    .line 183
    new-instance v6, Lc8/a;

    .line 184
    .line 185
    invoke-direct {v6}, Lc8/a;-><init>()V

    .line 186
    .line 187
    .line 188
    new-instance v7, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    const-string v10, "extra:carousel:"

    .line 191
    .line 192
    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {v6, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    if-eqz v4, :cond_8

    .line 206
    .line 207
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    const/4 v7, 0x6

    .line 212
    if-eq v1, v7, :cond_7

    .line 213
    .line 214
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    const/16 v7, 0x25

    .line 219
    .line 220
    if-eq v1, v7, :cond_7

    .line 221
    .line 222
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    const/16 v4, 0x34

    .line 227
    .line 228
    if-ne v1, v4, :cond_6

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_6
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->STANDARD_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 232
    .line 233
    int-to-float v1, v1

    .line 234
    invoke-virtual {v6, v1}, Lc8/a;->G(F)Lc8/a;

    .line 235
    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_7
    :goto_5
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->PROFILE_SWOOSH_ITEMS_COLUMN_COUNT:I

    .line 239
    .line 240
    int-to-float v1, v1

    .line 241
    invoke-virtual {v6, v1}, Lc8/a;->G(F)Lc8/a;

    .line 242
    .line 243
    .line 244
    :cond_8
    :goto_6
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->peek:I

    .line 245
    .line 246
    invoke-virtual {v6, v1}, Lc8/a;->L(I)Lc8/a;

    .line 247
    .line 248
    .line 249
    new-instance v10, Lcom/airbnb/epoxy/Carousel$b;

    .line 250
    .line 251
    iget v11, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->endSpacing:I

    .line 252
    .line 253
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 254
    .line 255
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    const v4, 0x7f0705cc

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 263
    .line 264
    .line 265
    move-result v12

    .line 266
    iget v13, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->endSpacing:I

    .line 267
    .line 268
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    const v4, 0x7f070130

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 278
    .line 279
    .line 280
    move-result v14

    .line 281
    iget v15, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->itemSpacing:I

    .line 282
    .line 283
    invoke-direct/range {v10 .. v15}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v6, v10}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 294
    .line 295
    .line 296
    iput v3, v6, Lc8/a;->L:I

    .line 297
    .line 298
    if-eqz v1, :cond_f

    .line 299
    .line 300
    new-instance v2, Ljava/util/ArrayList;

    .line 301
    .line 302
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 303
    .line 304
    .line 305
    array-length v3, v1

    .line 306
    :goto_7
    if-ge v8, v3, :cond_e

    .line 307
    .line 308
    aget-object v4, v1, v8

    .line 309
    .line 310
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    if-eqz v7, :cond_c

    .line 315
    .line 316
    instance-of v7, v4, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 317
    .line 318
    if-eqz v7, :cond_a

    .line 319
    .line 320
    new-instance v7, Lcom/apple/android/music/C1;

    .line 321
    .line 322
    invoke-direct {v7}, Lcom/apple/android/music/C1;-><init>()V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v10

    .line 329
    if-nez v10, :cond_9

    .line 330
    .line 331
    move-object v10, v4

    .line 332
    check-cast v10, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 333
    .line 334
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v10

    .line 338
    :cond_9
    invoke-virtual {v7, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v10

    .line 345
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 346
    .line 347
    .line 348
    iput-object v10, v7, Lcom/apple/android/music/C1;->x:Ljava/lang/String;

    .line 349
    .line 350
    move-object v10, v4

    .line 351
    check-cast v10, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 352
    .line 353
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getContentType()I

    .line 354
    .line 355
    .line 356
    move-result v11

    .line 357
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 358
    .line 359
    .line 360
    move-result-object v11

    .line 361
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 362
    .line 363
    .line 364
    iput-object v11, v7, Lcom/apple/android/music/C1;->Q:Ljava/lang/Integer;

    .line 365
    .line 366
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v11

    .line 370
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 371
    .line 372
    .line 373
    iput-object v11, v7, Lcom/apple/android/music/C1;->l:Ljava/lang/String;

    .line 374
    .line 375
    sget-object v11, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 376
    .line 377
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 378
    .line 379
    .line 380
    iput-object v11, v7, Lcom/apple/android/music/C1;->H:Lcom/apple/android/music/i0;

    .line 381
    .line 382
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 383
    .line 384
    .line 385
    move-result v11

    .line 386
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 387
    .line 388
    .line 389
    iput v11, v7, Lcom/apple/android/music/C1;->T:F

    .line 390
    .line 391
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v11

    .line 395
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 396
    .line 397
    .line 398
    iput-object v11, v7, Lcom/apple/android/music/C1;->L:Ljava/lang/String;

    .line 399
    .line 400
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v10

    .line 404
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 405
    .line 406
    .line 407
    iput-object v10, v7, Lcom/apple/android/music/C1;->M:Ljava/lang/String;

    .line 408
    .line 409
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 410
    .line 411
    .line 412
    move-result v10

    .line 413
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 414
    .line 415
    .line 416
    move-result-object v10

    .line 417
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 418
    .line 419
    .line 420
    iput-object v10, v7, Lcom/apple/android/music/C1;->U:Ljava/lang/Boolean;

    .line 421
    .line 422
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 423
    .line 424
    .line 425
    iput-object v9, v7, Lcom/apple/android/music/C1;->V:Ljava/lang/Integer;

    .line 426
    .line 427
    new-instance v10, LJ3/u;

    .line 428
    .line 429
    invoke-direct {v10, v0, v4}, LJ3/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 433
    .line 434
    .line 435
    iput-object v10, v7, Lcom/apple/android/music/C1;->k:Lcom/airbnb/epoxy/b0;

    .line 436
    .line 437
    goto/16 :goto_8

    .line 438
    .line 439
    :cond_a
    new-instance v7, Lcom/apple/android/music/v1;

    .line 440
    .line 441
    invoke-direct {v7}, Lcom/apple/android/music/v1;-><init>()V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v10

    .line 448
    if-nez v10, :cond_b

    .line 449
    .line 450
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v10

    .line 454
    :cond_b
    invoke-virtual {v7, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v10

    .line 461
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 462
    .line 463
    .line 464
    iput-object v10, v7, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 465
    .line 466
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 467
    .line 468
    .line 469
    move-result v10

    .line 470
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 471
    .line 472
    .line 473
    move-result-object v10

    .line 474
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 475
    .line 476
    .line 477
    iput-object v10, v7, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 478
    .line 479
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v10

    .line 483
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 484
    .line 485
    .line 486
    iput-object v10, v7, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 487
    .line 488
    sget-object v10, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 489
    .line 490
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 491
    .line 492
    .line 493
    iput-object v10, v7, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 494
    .line 495
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 496
    .line 497
    .line 498
    move-result v10

    .line 499
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 500
    .line 501
    .line 502
    iput v10, v7, Lcom/apple/android/music/v1;->W:F

    .line 503
    .line 504
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v10

    .line 508
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 509
    .line 510
    .line 511
    iput-object v10, v7, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 512
    .line 513
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 514
    .line 515
    .line 516
    move-result v10

    .line 517
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 518
    .line 519
    .line 520
    iput-boolean v10, v7, Lcom/apple/android/music/v1;->Y:Z

    .line 521
    .line 522
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 523
    .line 524
    .line 525
    move-result v10

    .line 526
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 527
    .line 528
    .line 529
    iput-boolean v10, v7, Lcom/apple/android/music/v1;->Z:Z

    .line 530
    .line 531
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v10

    .line 535
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 536
    .line 537
    .line 538
    iput-object v10, v7, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 539
    .line 540
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 541
    .line 542
    .line 543
    move-result v10

    .line 544
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 545
    .line 546
    .line 547
    move-result-object v10

    .line 548
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 549
    .line 550
    .line 551
    iput-object v10, v7, Lcom/apple/android/music/v1;->c0:Ljava/lang/Boolean;

    .line 552
    .line 553
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 554
    .line 555
    .line 556
    iput-object v9, v7, Lcom/apple/android/music/v1;->d0:Ljava/lang/Integer;

    .line 557
    .line 558
    new-instance v10, LEa/l;

    .line 559
    .line 560
    const/4 v11, 0x3

    .line 561
    invoke-direct {v10, v0, v11, v4}, LEa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 565
    .line 566
    .line 567
    iput-object v10, v7, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 568
    .line 569
    goto :goto_8

    .line 570
    :cond_c
    move-object v7, v5

    .line 571
    :goto_8
    if-eqz v7, :cond_d

    .line 572
    .line 573
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    :cond_d
    add-int/lit8 v8, v8, 0x1

    .line 577
    .line 578
    goto/16 :goto_7

    .line 579
    .line 580
    :cond_e
    invoke-virtual {v6, v2}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 581
    .line 582
    .line 583
    :cond_f
    invoke-interface {v0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 584
    .line 585
    .line 586
    return-void
.end method

.method private static final addExtraSection$lambda$126$lambda$125(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 2

    .line 1
    const-string p4, "collaborators"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p4

    .line 7
    if-eqz p4, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->hasValidCollaboration()Z

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    if-eqz p4, :cond_1

    .line 14
    .line 15
    iget-object p2, p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 16
    .line 17
    invoke-static {p6}, LA/b;->b(Landroid/view/View;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/16 v0, 0x0

    .line 33
    .line 34
    :goto_0
    const-string p1, "collabroom_playlist_pid"

    .line 35
    .line 36
    invoke-virtual {p4, p1, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    invoke-virtual {p2, p3, p6, p0, p4}, Lcom/apple/android/music/common/t0;->B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object p1, p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 46
    .line 47
    invoke-static {p6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-virtual {p1, p3, p6, p0, p2}, Lcom/apple/android/music/common/t0;->B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private static final addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/C1;Lcom/airbnb/epoxy/l$a;I)V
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
    new-instance p3, Lcom/apple/android/music/search/fragments/viewpager/E;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p3, p0, p1, p4, v0}, Lcom/apple/android/music/search/fragments/viewpager/E;-><init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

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
    new-instance p3, Lo7/T;

    .line 29
    .line 30
    invoke-direct {p3, p4, p0, p1}, Lo7/T;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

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

.method private static final addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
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
    new-instance p3, Lfb/b;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p3, p0, p1, p4, v0}, Lfb/b;-><init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p2, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    new-instance p3, Lo7/n0;

    .line 29
    .line 30
    invoke-direct {p3, p4, p0, p1}, Lo7/n0;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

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

.method private static final addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private final addFooterModel(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/Playlist;Z)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            "Z)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    const-string v6, "tracks"

    .line 15
    .line 16
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 21
    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    if-eqz v5, :cond_0

    .line 29
    .line 30
    array-length v5, v5

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    :goto_0
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistDurationInMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v6

    .line 40
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 41
    .line 42
    invoke-virtual {v8, v5, v6, v7}, Lcom/apple/android/music/collection/mediaapi/controller/b;->c(IJ)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    move-object/from16 v6, p1

    .line 47
    .line 48
    check-cast v6, Ljava/util/Collection;

    .line 49
    .line 50
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    const-string v7, "id: "

    .line 55
    .line 56
    const-string v8, "name: "

    .line 57
    .line 58
    if-nez v6, :cond_1

    .line 59
    .line 60
    new-instance v6, Lcom/apple/android/music/L0;

    .line 61
    .line 62
    invoke-direct {v6}, Lcom/apple/android/music/L0;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    invoke-static {v8, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    invoke-static {v7, v10}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    new-array v11, v2, [Ljava/lang/CharSequence;

    .line 82
    .line 83
    aput-object v9, v11, v3

    .line 84
    .line 85
    aput-object v10, v11, v4

    .line 86
    .line 87
    const-string v9, "footer"

    .line 88
    .line 89
    invoke-virtual {v6, v9, v11}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 93
    .line 94
    .line 95
    iput-object v5, v6, Lcom/apple/android/music/L0;->x:Ljava/lang/String;

    .line 96
    .line 97
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 106
    .line 107
    .line 108
    iput-object v5, v6, Lcom/apple/android/music/L0;->k:Ljava/lang/Boolean;

    .line 109
    .line 110
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 119
    .line 120
    .line 121
    iput-object v5, v6, Lcom/apple/android/music/L0;->l:Ljava/lang/Integer;

    .line 122
    .line 123
    invoke-interface {v0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 124
    .line 125
    .line 126
    :cond_1
    iget-boolean v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isUserPlaylistAndEditable:Z

    .line 127
    .line 128
    const/4 v6, 0x0

    .line 129
    if-eqz v5, :cond_b

    .line 130
    .line 131
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->suggestedItems:Ljava/util/List;

    .line 132
    .line 133
    check-cast v5, Ljava/util/Collection;

    .line 134
    .line 135
    if-eqz v5, :cond_b

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    if-eqz v5, :cond_2

    .line 142
    .line 143
    goto/16 :goto_5

    .line 144
    .line 145
    :cond_2
    new-instance v5, Lcom/apple/android/music/q1;

    .line 146
    .line 147
    invoke-direct {v5}, Lcom/apple/android/music/q1;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    invoke-static {v8, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    invoke-static {v7, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    new-array v2, v2, [Ljava/lang/CharSequence;

    .line 167
    .line 168
    aput-object v8, v2, v3

    .line 169
    .line 170
    aput-object v7, v2, v4

    .line 171
    .line 172
    const-string v7, "suggested Songs"

    .line 173
    .line 174
    invoke-virtual {v5, v7, v2}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 186
    .line 187
    .line 188
    iput-object v2, v5, Lcom/apple/android/music/q1;->l:Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 199
    .line 200
    .line 201
    iput-object v2, v5, Lcom/apple/android/music/q1;->x:Ljava/lang/Integer;

    .line 202
    .line 203
    new-instance v2, LJ4/j1;

    .line 204
    .line 205
    invoke-direct {v2, v0}, LJ4/j1;-><init>(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v5}, Lcom/airbnb/epoxy/w;->t()V

    .line 209
    .line 210
    .line 211
    iput-object v2, v5, Lcom/apple/android/music/q1;->k:LJ4/j1;

    .line 212
    .line 213
    invoke-interface {v0, v5}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->suggestedItems:Ljava/util/List;

    .line 220
    .line 221
    if-eqz v2, :cond_a

    .line 222
    .line 223
    check-cast v2, Ljava/lang/Iterable;

    .line 224
    .line 225
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    move v5, v3

    .line 230
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-eqz v7, :cond_a

    .line 235
    .line 236
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    add-int/lit8 v8, v5, 0x1

    .line 241
    .line 242
    if-ltz v5, :cond_9

    .line 243
    .line 244
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 245
    .line 246
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    if-nez v9, :cond_3

    .line 251
    .line 252
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    goto/16 :goto_4

    .line 256
    .line 257
    :cond_3
    sget-object v9, Lka/d;->a:Lai/t;

    .line 258
    .line 259
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    if-eqz v9, :cond_4

    .line 264
    .line 265
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v9

    .line 269
    if-nez v9, :cond_5

    .line 270
    .line 271
    :cond_4
    const-string v9, ""

    .line 272
    .line 273
    :cond_5
    new-instance v10, Lcom/apple/android/music/Q0;

    .line 274
    .line 275
    invoke-direct {v10}, Lcom/apple/android/music/Q0;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v11

    .line 282
    invoke-virtual {v10, v11}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v11

    .line 289
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 290
    .line 291
    .line 292
    iput-object v11, v10, Lcom/apple/android/music/Q0;->L:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 295
    .line 296
    .line 297
    iput-object v9, v10, Lcom/apple/android/music/Q0;->M:Ljava/lang/String;

    .line 298
    .line 299
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 304
    .line 305
    .line 306
    iput-object v9, v10, Lcom/apple/android/music/Q0;->l:Ljava/lang/String;

    .line 307
    .line 308
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v9

    .line 312
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 313
    .line 314
    .line 315
    iput-object v9, v10, Lcom/apple/android/music/Q0;->x:Ljava/lang/String;

    .line 316
    .line 317
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 318
    .line 319
    .line 320
    move-result v9

    .line 321
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 326
    .line 327
    .line 328
    iput-object v9, v10, Lcom/apple/android/music/Q0;->y:Ljava/lang/Integer;

    .line 329
    .line 330
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 331
    .line 332
    .line 333
    move-result v9

    .line 334
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 335
    .line 336
    .line 337
    iput v9, v10, Lcom/apple/android/music/Q0;->Q:I

    .line 338
    .line 339
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 340
    .line 341
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 342
    .line 343
    .line 344
    iput-object v9, v10, Lcom/apple/android/music/Q0;->T:Ljava/lang/Boolean;

    .line 345
    .line 346
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 347
    .line 348
    .line 349
    move-result v9

    .line 350
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 351
    .line 352
    .line 353
    iput-boolean v9, v10, Lcom/apple/android/music/Q0;->W:Z

    .line 354
    .line 355
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 356
    .line 357
    .line 358
    move-result-object v9

    .line 359
    if-eqz v9, :cond_6

    .line 360
    .line 361
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 362
    .line 363
    .line 364
    move-result-object v9

    .line 365
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 366
    .line 367
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v9

    .line 371
    goto :goto_2

    .line 372
    :cond_6
    move v9, v3

    .line 373
    :goto_2
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 374
    .line 375
    .line 376
    iput-boolean v9, v10, Lcom/apple/android/music/Q0;->U:Z

    .line 377
    .line 378
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 379
    .line 380
    .line 381
    move-result-object v9

    .line 382
    if-eqz v9, :cond_7

    .line 383
    .line 384
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviewProgress()Ljava/lang/Float;

    .line 385
    .line 386
    .line 387
    move-result-object v9

    .line 388
    if-eqz v9, :cond_7

    .line 389
    .line 390
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 391
    .line 392
    .line 393
    move-result v9

    .line 394
    goto :goto_3

    .line 395
    :cond_7
    const/4 v9, 0x0

    .line 396
    :goto_3
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 397
    .line 398
    .line 399
    iput v9, v10, Lcom/apple/android/music/Q0;->V:F

    .line 400
    .line 401
    iget-object v9, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 402
    .line 403
    invoke-interface {v9}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 404
    .line 405
    .line 406
    move-result-object v9

    .line 407
    invoke-interface {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 408
    .line 409
    .line 410
    move-result-object v9

    .line 411
    if-eqz v9, :cond_8

    .line 412
    .line 413
    sget-object v11, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->SUGGESTED:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 414
    .line 415
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v11

    .line 419
    invoke-virtual {v9, v7, v4, v3, v11}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addOfferedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;)V

    .line 420
    .line 421
    .line 422
    :cond_8
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 423
    .line 424
    .line 425
    move-result v9

    .line 426
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 427
    .line 428
    .line 429
    move-result-object v9

    .line 430
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 431
    .line 432
    .line 433
    iput-object v9, v10, Lcom/apple/android/music/Q0;->H:Ljava/lang/Boolean;

    .line 434
    .line 435
    new-instance v9, Lo7/q0;

    .line 436
    .line 437
    invoke-direct {v9, v0, v7, v5, v1}, Lo7/q0;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 441
    .line 442
    .line 443
    iput-object v9, v10, Lcom/apple/android/music/Q0;->k:Lo7/q0;

    .line 444
    .line 445
    invoke-interface {v0, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 446
    .line 447
    .line 448
    :goto_4
    move v5, v8

    .line 449
    goto/16 :goto_1

    .line 450
    .line 451
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    .line 452
    .line 453
    .line 454
    throw v6

    .line 455
    :cond_a
    new-instance v2, Lcom/apple/android/music/p1;

    .line 456
    .line 457
    invoke-direct {v2}, Lcom/apple/android/music/p1;-><init>()V

    .line 458
    .line 459
    .line 460
    const-string v5, "suggestedSongsBottomBackground"

    .line 461
    .line 462
    invoke-virtual {v2, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 463
    .line 464
    .line 465
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 466
    .line 467
    .line 468
    move-result v5

    .line 469
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 474
    .line 475
    .line 476
    iput-object v5, v2, Lcom/apple/android/music/p1;->k:Ljava/lang/Boolean;

    .line 477
    .line 478
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 479
    .line 480
    .line 481
    move-result v5

    .line 482
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 483
    .line 484
    .line 485
    move-result-object v5

    .line 486
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 487
    .line 488
    .line 489
    iput-object v5, v2, Lcom/apple/android/music/p1;->l:Ljava/lang/Integer;

    .line 490
    .line 491
    invoke-interface {v0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 492
    .line 493
    .line 494
    :cond_b
    :goto_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    if-eqz v2, :cond_1f

    .line 499
    .line 500
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-eqz v2, :cond_c

    .line 505
    .line 506
    goto/16 :goto_10

    .line 507
    .line 508
    :cond_c
    new-instance v2, Ljava/util/ArrayList;

    .line 509
    .line 510
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 514
    .line 515
    .line 516
    move-result-object v5

    .line 517
    if-eqz v5, :cond_f

    .line 518
    .line 519
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->contributors:Ljava/lang/String;

    .line 520
    .line 521
    invoke-interface {v5, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v5

    .line 525
    if-ne v5, v4, :cond_f

    .line 526
    .line 527
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 528
    .line 529
    .line 530
    move-result-object v5

    .line 531
    if-eqz v5, :cond_f

    .line 532
    .line 533
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 534
    .line 535
    .line 536
    move-result-object v5

    .line 537
    if-eqz v5, :cond_f

    .line 538
    .line 539
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    if-eqz v5, :cond_f

    .line 544
    .line 545
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->contributors:Ljava/lang/String;

    .line 546
    .line 547
    invoke-static {v5, v7}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v5

    .line 551
    if-nez v5, :cond_f

    .line 552
    .line 553
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 554
    .line 555
    .line 556
    move-result-object v5

    .line 557
    if-eqz v5, :cond_d

    .line 558
    .line 559
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->contributors:Ljava/lang/String;

    .line 560
    .line 561
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v5

    .line 565
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 566
    .line 567
    goto :goto_6

    .line 568
    :cond_d
    move-object v5, v6

    .line 569
    :goto_6
    if-eqz v5, :cond_f

    .line 570
    .line 571
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 572
    .line 573
    .line 574
    move-result-object v7

    .line 575
    if-eqz v7, :cond_f

    .line 576
    .line 577
    array-length v7, v7

    .line 578
    if-nez v7, :cond_e

    .line 579
    .line 580
    goto :goto_7

    .line 581
    :cond_e
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->contributors:Ljava/lang/String;

    .line 582
    .line 583
    new-instance v8, Lkotlin/Pair;

    .line 584
    .line 585
    invoke-direct {v8, v7, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    :cond_f
    :goto_7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 592
    .line 593
    .line 594
    move-result-object v5

    .line 595
    if-eqz v5, :cond_13

    .line 596
    .line 597
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 598
    .line 599
    .line 600
    move-result-object v5

    .line 601
    if-eqz v5, :cond_13

    .line 602
    .line 603
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v5

    .line 607
    if-eqz v5, :cond_13

    .line 608
    .line 609
    array-length v7, v5

    .line 610
    move v8, v3

    .line 611
    :goto_8
    if-ge v8, v7, :cond_13

    .line 612
    .line 613
    aget-object v9, v5, v8

    .line 614
    .line 615
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 616
    .line 617
    .line 618
    move-result-object v10

    .line 619
    if-eqz v10, :cond_12

    .line 620
    .line 621
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v10

    .line 625
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 626
    .line 627
    if-nez v10, :cond_10

    .line 628
    .line 629
    goto :goto_9

    .line 630
    :cond_10
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 631
    .line 632
    .line 633
    move-result-object v11

    .line 634
    if-eqz v11, :cond_12

    .line 635
    .line 636
    array-length v11, v11

    .line 637
    if-nez v11, :cond_11

    .line 638
    .line 639
    goto :goto_9

    .line 640
    :cond_11
    new-instance v11, Lkotlin/Pair;

    .line 641
    .line 642
    invoke-direct {v11, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    :cond_12
    :goto_9
    add-int/2addr v8, v4

    .line 649
    goto :goto_8

    .line 650
    :cond_13
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 651
    .line 652
    .line 653
    move-result-object v5

    .line 654
    move v7, v3

    .line 655
    :goto_a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 656
    .line 657
    .line 658
    move-result v8

    .line 659
    if-eqz v8, :cond_1f

    .line 660
    .line 661
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v8

    .line 665
    add-int/lit8 v9, v7, 0x1

    .line 666
    .line 667
    if-ltz v7, :cond_1e

    .line 668
    .line 669
    check-cast v8, Lkotlin/Pair;

    .line 670
    .line 671
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v10

    .line 675
    check-cast v10, Ljava/lang/String;

    .line 676
    .line 677
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v8

    .line 681
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 682
    .line 683
    iget-object v11, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 684
    .line 685
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 686
    .line 687
    iget-boolean v12, v12, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 688
    .line 689
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 690
    .line 691
    .line 692
    move-result v13

    .line 693
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 694
    .line 695
    .line 696
    move-result-object v14

    .line 697
    if-eqz v12, :cond_15

    .line 698
    .line 699
    :cond_14
    move v15, v3

    .line 700
    goto :goto_b

    .line 701
    :cond_15
    if-nez v7, :cond_14

    .line 702
    .line 703
    move v15, v4

    .line 704
    :goto_b
    if-eqz v12, :cond_16

    .line 705
    .line 706
    move-object v12, v6

    .line 707
    goto :goto_c

    .line 708
    :cond_16
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 709
    .line 710
    :goto_c
    if-eqz v15, :cond_17

    .line 711
    .line 712
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 713
    .line 714
    .line 715
    move-result-object v11

    .line 716
    const v3, 0x7f0700e6

    .line 717
    .line 718
    .line 719
    invoke-virtual {v11, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 720
    .line 721
    .line 722
    move-result v3

    .line 723
    goto :goto_d

    .line 724
    :cond_17
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 725
    .line 726
    .line 727
    move-result-object v3

    .line 728
    const v11, 0x7f0705a3

    .line 729
    .line 730
    .line 731
    invoke-virtual {v3, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 732
    .line 733
    .line 734
    move-result v3

    .line 735
    :goto_d
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 736
    .line 737
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v16

    .line 741
    if-eqz v16, :cond_18

    .line 742
    .line 743
    const/high16 v4, -0x1000000

    .line 744
    .line 745
    move-object/from16 p1, v6

    .line 746
    .line 747
    const v6, 0x3d23d70a    # 0.04f

    .line 748
    .line 749
    .line 750
    invoke-static {v6, v13, v4}, Lcom/apple/android/music/utils/F;->l(FII)I

    .line 751
    .line 752
    .line 753
    move-result v4

    .line 754
    goto :goto_e

    .line 755
    :cond_18
    move-object/from16 p1, v6

    .line 756
    .line 757
    const/4 v4, 0x0

    .line 758
    :goto_e
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 759
    .line 760
    invoke-static {v12, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 761
    .line 762
    .line 763
    move-result v6

    .line 764
    if-nez v6, :cond_1b

    .line 765
    .line 766
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 767
    .line 768
    .line 769
    move-result v6

    .line 770
    if-eqz v6, :cond_19

    .line 771
    .line 772
    goto :goto_f

    .line 773
    :cond_19
    if-nez v12, :cond_1a

    .line 774
    .line 775
    move-object/from16 v14, p1

    .line 776
    .line 777
    goto :goto_f

    .line 778
    :cond_1a
    new-instance v0, Lai/n;

    .line 779
    .line 780
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 781
    .line 782
    .line 783
    throw v0

    .line 784
    :cond_1b
    :goto_f
    new-instance v6, Lm7/j;

    .line 785
    .line 786
    invoke-direct {v6, v3, v15, v4, v14}, Lm7/j;-><init>(FZILjava/lang/Integer;)V

    .line 787
    .line 788
    .line 789
    if-eqz v15, :cond_1c

    .line 790
    .line 791
    new-instance v3, Lcom/apple/android/music/I1;

    .line 792
    .line 793
    invoke-direct {v3}, Lcom/apple/android/music/I1;-><init>()V

    .line 794
    .line 795
    .line 796
    const-string v11, "relatedContentSpacer"

    .line 797
    .line 798
    invoke-virtual {v3, v11}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 799
    .line 800
    .line 801
    iget-object v11, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 802
    .line 803
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 804
    .line 805
    .line 806
    move-result-object v11

    .line 807
    const v12, 0x7f0703c4

    .line 808
    .line 809
    .line 810
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getDimension(I)F

    .line 811
    .line 812
    .line 813
    move-result v11

    .line 814
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 815
    .line 816
    .line 817
    iput v11, v3, Lcom/apple/android/music/I1;->k:F

    .line 818
    .line 819
    invoke-interface {v0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 820
    .line 821
    .line 822
    :cond_1c
    invoke-direct {v0, v10, v8, v1, v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lm7/j;)V

    .line 823
    .line 824
    .line 825
    invoke-static {v2}, Lbi/o;->s(Ljava/util/List;)I

    .line 826
    .line 827
    .line 828
    move-result v3

    .line 829
    if-ne v7, v3, :cond_1d

    .line 830
    .line 831
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 832
    .line 833
    invoke-virtual {v3, v4}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerBottomGradientOverlayColor(I)V

    .line 834
    .line 835
    .line 836
    :cond_1d
    move-object/from16 v6, p1

    .line 837
    .line 838
    move v7, v9

    .line 839
    const/4 v3, 0x0

    .line 840
    const/4 v4, 0x1

    .line 841
    goto/16 :goto_a

    .line 842
    .line 843
    :cond_1e
    move-object/from16 p1, v6

    .line 844
    .line 845
    invoke-static {}, Lbi/o;->z()V

    .line 846
    .line 847
    .line 848
    throw p1

    .line 849
    :cond_1f
    :goto_10
    return-void
.end method

.method private static final addFooterModel$lambda$111$lambda$110(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/q1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/pe;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/pe;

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
    iget-object p1, p1, Lq8/pe;->a0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/r;

    .line 18
    .line 19
    const/4 p3, 0x1

    .line 20
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/r;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method private static final addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addMusicCallback:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;->k0()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 7
    .line 8
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 11
    .line 12
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->REFRESH:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 13
    .line 14
    new-instance v5, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 p1, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    move v4, v3

    .line 26
    const-string v3, "refreshSelectedSongs"

    .line 27
    .line 28
    invoke-static {v3, v4, p0, p1}, Lcom/apple/android/music/metrics/b;->e(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v5, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    const-string p1, "Shelf"

    .line 37
    .line 38
    const-string v4, "Suggested Songs"

    .line 39
    .line 40
    invoke-static {v3, p0, p1, v4}, Lcom/apple/android/music/metrics/b;->e(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v5, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private static final addFooterModel$lambda$118$lambda$117$lambda$116(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/Q0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 6

    .line 1
    const/4 p4, 0x0

    .line 2
    if-eqz p5, :cond_0

    .line 3
    .line 4
    iget-object p5, p5, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p5, p4

    .line 8
    :goto_0
    instance-of v0, p5, Lq8/Qb;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p4, p5

    .line 13
    check-cast p4, Lq8/Qb;

    .line 14
    .line 15
    :cond_1
    move-object v5, p4

    .line 16
    if-eqz v5, :cond_2

    .line 17
    .line 18
    new-instance v0, Lo7/o0;

    .line 19
    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move v3, p2

    .line 23
    move-object v4, p3

    .line 24
    invoke-direct/range {v0 .. v5}, Lo7/o0;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lq8/Qb;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, v5, Lq8/Qb;->Z:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, Lo7/p0;

    .line 33
    .line 34
    invoke-direct {p0, p6, v1, v2}, Lo7/p0;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, Lcom/apple/android/music/common/views/h0;

    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    invoke-direct {p0, v1, p2, v2}, Lcom/apple/android/music/common/views/h0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method private static final addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lq8/Qb;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p6, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 9
    .line 10
    .line 11
    move-result-object p5

    .line 12
    if-eqz p5, :cond_0

    .line 13
    .line 14
    check-cast p5, Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    invoke-virtual {p5}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 17
    .line 18
    .line 19
    move-result p5

    .line 20
    const/4 p6, 0x1

    .line 21
    if-ne p5, p6, :cond_0

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 24
    .line 25
    invoke-interface {p4, p1, p2}, Lo7/A;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-static {p1, p2, p6, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 36
    .line 37
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    const-string p4, "Suggested"

    .line 42
    .line 43
    invoke-static {p0, p1, p4, p2, p3}, Lcom/apple/android/music/metrics/b;->R(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object p1, p4, Lq8/Qb;->Z:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 48
    .line 49
    const/4 p2, 0x0

    .line 50
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/views/CustomCheckBox;->setChecked(Z)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method private static final addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p2, :cond_1

    .line 9
    .line 10
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move p2, v0

    .line 32
    :goto_0
    if-eqz p2, :cond_1

    .line 33
    .line 34
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-virtual {p2, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 50
    .line 51
    invoke-interface {p2, p1}, Lo7/A;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    const/4 v2, 0x1

    .line 58
    invoke-static {p1, v1, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    :cond_2
    if-eqz v0, :cond_3

    .line 79
    .line 80
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PREVIEW:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PAUSE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 84
    .line 85
    :goto_1
    const-string v3, "Suggested"

    .line 86
    .line 87
    invoke-static {p2, v2, v3, v0, v1}, Lcom/apple/android/music/metrics/b;->R(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method private final addHeaderModel(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v9, 0x1

    .line 7
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 8
    .line 9
    iget-boolean v2, v2, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 10
    .line 11
    const-string v10, "Header"

    .line 12
    .line 13
    const-string v11, "tracks"

    .line 14
    .line 15
    const/4 v12, 0x0

    .line 16
    if-eqz v2, :cond_9

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/p;

    .line 19
    .line 20
    invoke-direct {v2}, Lcom/apple/android/music/p;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    const/16 v5, 0x3f

    .line 39
    .line 40
    invoke-static {v4, v5, v12, v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;ILandroid/text/Html$ImageGetter;Landroid/text/Html$TagHandler;)Landroid/text/Spanned;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object v4, v12

    .line 50
    :goto_0
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 51
    .line 52
    .line 53
    iput-object v4, v2, Lcom/apple/android/music/p;->H:Ljava/lang/String;

    .line 54
    .line 55
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 58
    .line 59
    .line 60
    iput-object v4, v2, Lcom/apple/android/music/p;->T:Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object v4, v12

    .line 74
    :goto_1
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 75
    .line 76
    .line 77
    iput-object v4, v2, Lcom/apple/android/music/p;->L:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v4, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-static {v3, v9}, Lcom/apple/android/music/collection/mediaapi/controller/b;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    invoke-static {v3, v9}, Lcom/apple/android/music/collection/mediaapi/controller/b;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iget-object v6, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 100
    .line 101
    .line 102
    iput-object v6, v2, Lcom/apple/android/music/p;->x:Landroidx/lifecycle/H;

    .line 103
    .line 104
    invoke-virtual {v3, v12, v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    if-eqz v4, :cond_2

    .line 109
    .line 110
    iget-object v6, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 111
    .line 112
    filled-new-array {v4}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v6, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    if-eqz v4, :cond_3

    .line 127
    .line 128
    if-eqz v6, :cond_3

    .line 129
    .line 130
    new-instance v4, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 131
    .line 132
    iget-object v7, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 133
    .line 134
    invoke-direct {v4, v6, v7, v9}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    .line 135
    .line 136
    .line 137
    sget-object v6, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 138
    .line 139
    invoke-virtual {v6, v4}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 140
    .line 141
    .line 142
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 143
    .line 144
    :cond_3
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    :goto_2
    if-eqz v5, :cond_4

    .line 147
    .line 148
    invoke-static {v5}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    goto :goto_3

    .line 157
    :cond_4
    move-object v4, v12

    .line 158
    :goto_3
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 159
    .line 160
    .line 161
    iput-object v4, v2, Lcom/apple/android/music/p;->y:Ljava/lang/Integer;

    .line 162
    .line 163
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    if-eqz v4, :cond_5

    .line 168
    .line 169
    invoke-interface {v4, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 174
    .line 175
    if-eqz v4, :cond_5

    .line 176
    .line 177
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    if-eqz v4, :cond_5

    .line 182
    .line 183
    array-length v4, v4

    .line 184
    goto :goto_4

    .line 185
    :cond_5
    move v4, v0

    .line 186
    :goto_4
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 187
    .line 188
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    const v7, 0x7f120030

    .line 201
    .line 202
    .line 203
    invoke-virtual {v5, v7, v4, v6}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 208
    .line 209
    .line 210
    iput-object v5, v2, Lcom/apple/android/music/p;->Q:Ljava/lang/String;

    .line 211
    .line 212
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 213
    .line 214
    invoke-interface {v5}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    invoke-interface {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    if-eqz v5, :cond_6

    .line 223
    .line 224
    invoke-interface {v5}, Ljava/util/Set;->size()I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    goto :goto_5

    .line 229
    :cond_6
    move v5, v0

    .line 230
    :goto_5
    iget-object v6, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 231
    .line 232
    invoke-interface {v6}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    invoke-interface {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isContainerSelected()Z

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    if-nez v6, :cond_7

    .line 241
    .line 242
    iget-object v6, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 243
    .line 244
    invoke-interface {v6}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    invoke-interface {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getFilteredOutItemCount()I

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    add-int/2addr v6, v5

    .line 253
    if-ne v4, v6, :cond_8

    .line 254
    .line 255
    :cond_7
    move v0, v9

    .line 256
    :cond_8
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 257
    .line 258
    .line 259
    iput-boolean v0, v2, Lcom/apple/android/music/p;->M:Z

    .line 260
    .line 261
    new-instance v0, Lo7/X;

    .line 262
    .line 263
    invoke-direct {v0, v1, v3}, Lo7/X;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 267
    .line 268
    .line 269
    iput-object v0, v2, Lcom/apple/android/music/p;->k:Lcom/airbnb/epoxy/b0;

    .line 270
    .line 271
    invoke-interface {v1, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 272
    .line 273
    .line 274
    return-object v12

    .line 275
    :cond_9
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    if-eqz v2, :cond_a

    .line 280
    .line 281
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    move-object v13, v2

    .line 286
    goto :goto_6

    .line 287
    :cond_a
    move-object v13, v12

    .line 288
    :goto_6
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 289
    .line 290
    invoke-virtual {v2, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAllArtworkTokens()Ljava/util/Map;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    const-string v14, ""

    .line 305
    .line 306
    if-eqz v2, :cond_1e

    .line 307
    .line 308
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 309
    .line 310
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    invoke-static {v3, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    invoke-static {}, Lja/u0;->c()Z

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 322
    .line 323
    invoke-virtual {v5, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 324
    .line 325
    .line 326
    move-result-object v5

    .line 327
    iget-object v6, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 328
    .line 329
    invoke-virtual {v6, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v6

    .line 333
    iget-object v7, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 334
    .line 335
    sget-object v8, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 336
    .line 337
    invoke-virtual {v7, v3, v8, v4, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkColorScheme()Lm7/f;

    .line 342
    .line 343
    .line 344
    move-result-object v8

    .line 345
    invoke-virtual {v8}, Lm7/f;->b()I

    .line 346
    .line 347
    .line 348
    move-result v8

    .line 349
    sget-object v15, Lkk/b;->a:[B

    .line 350
    .line 351
    invoke-static {v8}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v15

    .line 355
    const-string v8, "toHexString(this)"

    .line 356
    .line 357
    invoke-static {v15, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    if-eqz v2, :cond_c

    .line 361
    .line 362
    if-eqz v4, :cond_b

    .line 363
    .line 364
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 365
    .line 366
    .line 367
    move-result-object v8

    .line 368
    if-nez v8, :cond_d

    .line 369
    .line 370
    :cond_b
    iget-object v8, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 371
    .line 372
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 373
    .line 374
    .line 375
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 376
    .line 377
    .line 378
    move-result-object v8

    .line 379
    goto :goto_7

    .line 380
    :cond_c
    iget-object v8, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 381
    .line 382
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 383
    .line 384
    .line 385
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 386
    .line 387
    .line 388
    move-result-object v8

    .line 389
    :cond_d
    :goto_7
    move/from16 v16, v0

    .line 390
    .line 391
    if-eqz v8, :cond_e

    .line 392
    .line 393
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getImageTraits()[Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    if-eqz v0, :cond_e

    .line 398
    .line 399
    const-string v9, "hasTitle"

    .line 400
    .line 401
    invoke-static {v0, v9}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    goto :goto_8

    .line 410
    :cond_e
    move-object v0, v12

    .line 411
    :goto_8
    invoke-direct {v1, v5, v6, v4, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getMotionAssetUrl(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    move-object v6, v7

    .line 416
    move-object v7, v2

    .line 417
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 418
    .line 419
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkColorScheme()Lm7/f;

    .line 420
    .line 421
    .line 422
    move-result-object v5

    .line 423
    invoke-virtual {v5}, Lm7/c;->d()Z

    .line 424
    .line 425
    .line 426
    move-result v5

    .line 427
    move-object/from16 v18, v8

    .line 428
    .line 429
    move v8, v5

    .line 430
    move-object/from16 v5, v18

    .line 431
    .line 432
    invoke-virtual/range {v2 .. v8}, Lcom/apple/android/music/collection/mediaapi/controller/b;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Z)I

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$g;

    .line 437
    .line 438
    invoke-direct {v4, v1, v3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$g;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v4, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 442
    .line 443
    .line 444
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 445
    .line 446
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$i;

    .line 447
    .line 448
    invoke-direct {v8, v5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$i;-><init>(Le/i;)V

    .line 449
    .line 450
    .line 451
    new-instance v9, Landroidx/lifecycle/d0;

    .line 452
    .line 453
    sget-object v10, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 454
    .line 455
    const-class v12, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 456
    .line 457
    invoke-virtual {v10, v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 458
    .line 459
    .line 460
    move-result-object v10

    .line 461
    new-instance v12, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$j;

    .line 462
    .line 463
    invoke-direct {v12, v5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$j;-><init>(Le/i;)V

    .line 464
    .line 465
    .line 466
    move/from16 v17, v2

    .line 467
    .line 468
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$k;

    .line 469
    .line 470
    invoke-direct {v2, v5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$k;-><init>(Le/i;)V

    .line 471
    .line 472
    .line 473
    invoke-direct {v9, v10, v12, v8, v2}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 474
    .line 475
    .line 476
    invoke-static {v9}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$11(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;

    .line 477
    .line 478
    .line 479
    move-result-object v2

    .line 480
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 485
    .line 486
    .line 487
    iput-object v2, v4, Lcom/apple/android/music/L;->L:Landroidx/lifecycle/MutableLiveData;

    .line 488
    .line 489
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 494
    .line 495
    .line 496
    iput-object v2, v4, Lcom/apple/android/music/L;->T:Ljava/lang/String;

    .line 497
    .line 498
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 499
    .line 500
    .line 501
    move-result v2

    .line 502
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 503
    .line 504
    .line 505
    iput-boolean v2, v4, Lcom/apple/android/music/L;->e0:Z

    .line 506
    .line 507
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    if-eqz v2, :cond_f

    .line 512
    .line 513
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    goto :goto_9

    .line 518
    :cond_f
    const/4 v2, 0x0

    .line 519
    :goto_9
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 520
    .line 521
    .line 522
    iput-object v2, v4, Lcom/apple/android/music/L;->U:Ljava/lang/String;

    .line 523
    .line 524
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 525
    .line 526
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 527
    .line 528
    .line 529
    move-result-object v5

    .line 530
    if-eqz v5, :cond_10

    .line 531
    .line 532
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLastModifiedDate()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v5

    .line 536
    goto :goto_a

    .line 537
    :cond_10
    const/4 v5, 0x0

    .line 538
    :goto_a
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 539
    .line 540
    .line 541
    if-eqz v5, :cond_13

    .line 542
    .line 543
    invoke-static {v5}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 544
    .line 545
    .line 546
    move-result v8

    .line 547
    if-eqz v8, :cond_11

    .line 548
    .line 549
    goto :goto_b

    .line 550
    :cond_11
    :try_start_0
    sget v8, Lcom/apple/android/music/utils/J;->b:I

    .line 551
    .line 552
    invoke-static {v5}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    invoke-static {v5}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 557
    .line 558
    .line 559
    move-result-object v5

    .line 560
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/time/format/DateTimeParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 561
    .line 562
    .line 563
    iget-object v2, v2, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 564
    .line 565
    invoke-static {v2, v5}, Lcom/apple/android/music/utils/i;->k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    if-nez v2, :cond_12

    .line 570
    .line 571
    goto :goto_b

    .line 572
    :cond_12
    move-object v14, v2

    .line 573
    :catch_0
    :cond_13
    :goto_b
    invoke-static {v14}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    if-nez v2, :cond_14

    .line 578
    .line 579
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 580
    .line 581
    .line 582
    iput-object v14, v4, Lcom/apple/android/music/L;->V:Ljava/lang/String;

    .line 583
    .line 584
    :cond_14
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 585
    .line 586
    .line 587
    iput-object v13, v4, Lcom/apple/android/music/L;->X:Ljava/lang/Integer;

    .line 588
    .line 589
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 590
    .line 591
    iget-boolean v2, v2, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 592
    .line 593
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 598
    .line 599
    .line 600
    iput-object v2, v4, Lcom/apple/android/music/L;->Y:Ljava/lang/Boolean;

    .line 601
    .line 602
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    if-eqz v2, :cond_15

    .line 607
    .line 608
    invoke-interface {v2, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object v2

    .line 612
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 613
    .line 614
    if-eqz v2, :cond_15

    .line 615
    .line 616
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 617
    .line 618
    .line 619
    move-result-object v2

    .line 620
    if-eqz v2, :cond_15

    .line 621
    .line 622
    array-length v2, v2

    .line 623
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    goto :goto_c

    .line 628
    :cond_15
    const/4 v2, 0x0

    .line 629
    :goto_c
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 630
    .line 631
    invoke-interface {v5}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 632
    .line 633
    .line 634
    move-result-object v5

    .line 635
    invoke-interface {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 636
    .line 637
    .line 638
    move-result-object v5

    .line 639
    if-eqz v5, :cond_16

    .line 640
    .line 641
    invoke-interface {v5}, Ljava/util/Set;->size()I

    .line 642
    .line 643
    .line 644
    move-result v5

    .line 645
    goto :goto_d

    .line 646
    :cond_16
    move/from16 v5, v16

    .line 647
    .line 648
    :goto_d
    iget-object v8, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 649
    .line 650
    invoke-interface {v8}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 651
    .line 652
    .line 653
    move-result-object v8

    .line 654
    invoke-interface {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getFilteredOutItemCount()I

    .line 655
    .line 656
    .line 657
    move-result v8

    .line 658
    iget-object v9, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 659
    .line 660
    iget-boolean v9, v9, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 661
    .line 662
    if-eqz v9, :cond_18

    .line 663
    .line 664
    add-int/2addr v8, v5

    .line 665
    if-nez v2, :cond_17

    .line 666
    .line 667
    goto :goto_e

    .line 668
    :cond_17
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 669
    .line 670
    .line 671
    move-result v2

    .line 672
    if-ne v8, v2, :cond_18

    .line 673
    .line 674
    const/4 v2, 0x1

    .line 675
    goto :goto_f

    .line 676
    :cond_18
    :goto_e
    move/from16 v2, v16

    .line 677
    .line 678
    :goto_f
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 679
    .line 680
    .line 681
    iput-boolean v2, v4, Lcom/apple/android/music/L;->Z:Z

    .line 682
    .line 683
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getNotes()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 688
    .line 689
    .line 690
    iput-object v2, v4, Lcom/apple/android/music/L;->W:Ljava/lang/String;

    .line 691
    .line 692
    iget-boolean v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 693
    .line 694
    if-eqz v2, :cond_19

    .line 695
    .line 696
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getColorScheme()Lm7/f;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    goto :goto_10

    .line 701
    :cond_19
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkColorScheme()Lm7/f;

    .line 702
    .line 703
    .line 704
    move-result-object v2

    .line 705
    :goto_10
    invoke-virtual {v2}, Lm7/f;->b()I

    .line 706
    .line 707
    .line 708
    move-result v5

    .line 709
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 710
    .line 711
    .line 712
    move-result-object v5

    .line 713
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 714
    .line 715
    .line 716
    iput-object v5, v4, Lcom/apple/android/music/L;->c0:Ljava/lang/Integer;

    .line 717
    .line 718
    invoke-virtual {v2}, Lm7/c;->d()Z

    .line 719
    .line 720
    .line 721
    move-result v2

    .line 722
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 723
    .line 724
    .line 725
    iput-boolean v2, v4, Lcom/apple/android/music/L;->a0:Z

    .line 726
    .line 727
    invoke-static {v15}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 728
    .line 729
    .line 730
    move-result v2

    .line 731
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 732
    .line 733
    .line 734
    move-result-object v2

    .line 735
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 736
    .line 737
    .line 738
    iput-object v2, v4, Lcom/apple/android/music/L;->d0:Ljava/lang/Integer;

    .line 739
    .line 740
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 741
    .line 742
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 747
    .line 748
    .line 749
    iput-boolean v0, v4, Lcom/apple/android/music/L;->b0:Z

    .line 750
    .line 751
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 752
    .line 753
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 754
    .line 755
    .line 756
    iput-object v0, v4, Lcom/apple/android/music/L;->H:Landroidx/lifecycle/H;

    .line 757
    .line 758
    if-eqz v6, :cond_1a

    .line 759
    .line 760
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 761
    .line 762
    filled-new-array {v6}, [Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v2

    .line 766
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 767
    .line 768
    .line 769
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 770
    .line 771
    :cond_1a
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 776
    .line 777
    .line 778
    iput-object v0, v4, Lcom/apple/android/music/L;->f0:Ljava/lang/Integer;

    .line 779
    .line 780
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Playlist;->getContentType()I

    .line 781
    .line 782
    .line 783
    move-result v0

    .line 784
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 789
    .line 790
    .line 791
    iput-object v0, v4, Lcom/apple/android/music/L;->Q:Ljava/lang/Integer;

    .line 792
    .line 793
    if-eqz v7, :cond_1c

    .line 794
    .line 795
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    if-nez v0, :cond_1b

    .line 800
    .line 801
    goto :goto_11

    .line 802
    :cond_1b
    move-object v2, v7

    .line 803
    goto :goto_12

    .line 804
    :cond_1c
    :goto_11
    const/4 v2, 0x0

    .line 805
    :goto_12
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 806
    .line 807
    .line 808
    iput-object v2, v4, Lcom/apple/android/music/L;->M:Ljava/lang/String;

    .line 809
    .line 810
    iget-boolean v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 811
    .line 812
    if-nez v0, :cond_1d

    .line 813
    .line 814
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 815
    .line 816
    invoke-interface {v0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    invoke-interface {v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 825
    .line 826
    .line 827
    iput-object v0, v4, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 828
    .line 829
    goto :goto_13

    .line 830
    :cond_1d
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 831
    .line 832
    .line 833
    const/4 v0, 0x0

    .line 834
    iput-object v0, v4, Lcom/apple/android/music/L;->g0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 835
    .line 836
    :goto_13
    new-instance v0, LM5/o;

    .line 837
    .line 838
    invoke-direct {v0, v3, v1, v13}, LM5/o;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 842
    .line 843
    .line 844
    iput-object v0, v4, Lcom/apple/android/music/L;->k:Lcom/airbnb/epoxy/b0;

    .line 845
    .line 846
    new-instance v0, LH6/d;

    .line 847
    .line 848
    const/4 v2, 0x4

    .line 849
    invoke-direct {v0, v2}, LH6/d;-><init>(I)V

    .line 850
    .line 851
    .line 852
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 853
    .line 854
    .line 855
    iput-object v0, v4, Lcom/apple/android/music/L;->l:Lcom/airbnb/epoxy/g0;

    .line 856
    .line 857
    new-instance v0, LJ3/x;

    .line 858
    .line 859
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 860
    .line 861
    .line 862
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 863
    .line 864
    .line 865
    iput-object v0, v4, Lcom/apple/android/music/L;->y:Lcom/airbnb/epoxy/h0;

    .line 866
    .line 867
    new-instance v0, LI3/v;

    .line 868
    .line 869
    const/16 v2, 0xa

    .line 870
    .line 871
    invoke-direct {v0, v1, v2}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 875
    .line 876
    .line 877
    iput-object v0, v4, Lcom/apple/android/music/L;->x:Lcom/airbnb/epoxy/i0;

    .line 878
    .line 879
    invoke-interface {v1, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 880
    .line 881
    .line 882
    return-object v4

    .line 883
    :cond_1e
    move/from16 v16, v0

    .line 884
    .line 885
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 886
    .line 887
    instance-of v0, v0, Lcom/apple/android/music/L;

    .line 888
    .line 889
    if-eqz v0, :cond_1f

    .line 890
    .line 891
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 892
    .line 893
    .line 894
    move-result v0

    .line 895
    if-nez v0, :cond_1f

    .line 896
    .line 897
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 898
    .line 899
    const/4 v2, 0x1

    .line 900
    new-array v2, v2, [Lcom/airbnb/epoxy/w;

    .line 901
    .line 902
    aput-object v0, v2, v16

    .line 903
    .line 904
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/r;->add([Lcom/airbnb/epoxy/w;)V

    .line 905
    .line 906
    .line 907
    return-object v0

    .line 908
    :cond_1f
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;

    .line 909
    .line 910
    invoke-direct {v6, v1, v3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 911
    .line 912
    .line 913
    invoke-virtual {v6, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 914
    .line 915
    .line 916
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 917
    .line 918
    .line 919
    move-result-object v0

    .line 920
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 921
    .line 922
    .line 923
    iput-object v0, v6, Lcom/apple/android/music/K;->Q:Ljava/lang/String;

    .line 924
    .line 925
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 926
    .line 927
    .line 928
    move-result v0

    .line 929
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 930
    .line 931
    .line 932
    iput-boolean v0, v6, Lcom/apple/android/music/K;->a0:Z

    .line 933
    .line 934
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getSubtitle()Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v0

    .line 938
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 939
    .line 940
    .line 941
    iput-object v0, v6, Lcom/apple/android/music/K;->T:Ljava/lang/String;

    .line 942
    .line 943
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->hasCollabData()Z

    .line 944
    .line 945
    .line 946
    move-result v0

    .line 947
    if-eqz v0, :cond_21

    .line 948
    .line 949
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 950
    .line 951
    .line 952
    move-result-object v0

    .line 953
    if-eqz v0, :cond_20

    .line 954
    .line 955
    const-string v2, "collaborators"

    .line 956
    .line 957
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 958
    .line 959
    .line 960
    move-result-object v0

    .line 961
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 962
    .line 963
    goto :goto_14

    .line 964
    :cond_20
    const/4 v0, 0x0

    .line 965
    :goto_14
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;

    .line 966
    .line 967
    .line 968
    move-result-object v0

    .line 969
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 970
    .line 971
    .line 972
    iput-object v0, v6, Lcom/apple/android/music/K;->Z:Ljava/util/List;

    .line 973
    .line 974
    :cond_21
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 975
    .line 976
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 977
    .line 978
    .line 979
    move-result-object v2

    .line 980
    if-eqz v2, :cond_22

    .line 981
    .line 982
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLastModifiedDate()Ljava/lang/String;

    .line 983
    .line 984
    .line 985
    move-result-object v2

    .line 986
    goto :goto_15

    .line 987
    :cond_22
    const/4 v2, 0x0

    .line 988
    :goto_15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 989
    .line 990
    .line 991
    if-eqz v2, :cond_24

    .line 992
    .line 993
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 994
    .line 995
    .line 996
    move-result v4

    .line 997
    if-eqz v4, :cond_23

    .line 998
    .line 999
    goto :goto_16

    .line 1000
    :cond_23
    :try_start_1
    sget v4, Lcom/apple/android/music/utils/J;->b:I

    .line 1001
    .line 1002
    invoke-static {v2}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v2

    .line 1006
    invoke-static {v2}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v2

    .line 1010
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/time/format/DateTimeParseException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1011
    .line 1012
    .line 1013
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 1014
    .line 1015
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/i;->k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    if-nez v0, :cond_25

    .line 1020
    .line 1021
    :catch_1
    :cond_24
    :goto_16
    move-object v0, v14

    .line 1022
    :cond_25
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 1023
    .line 1024
    .line 1025
    move-result v2

    .line 1026
    if-nez v2, :cond_26

    .line 1027
    .line 1028
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1029
    .line 1030
    .line 1031
    iput-object v0, v6, Lcom/apple/android/music/K;->U:Ljava/lang/String;

    .line 1032
    .line 1033
    :cond_26
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1034
    .line 1035
    .line 1036
    iput-object v13, v6, Lcom/apple/android/music/K;->Y:Ljava/lang/Integer;

    .line 1037
    .line 1038
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1039
    .line 1040
    iget-boolean v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 1041
    .line 1042
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v0

    .line 1046
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1047
    .line 1048
    .line 1049
    iput-object v0, v6, Lcom/apple/android/music/K;->W:Ljava/lang/Boolean;

    .line 1050
    .line 1051
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v0

    .line 1055
    if-eqz v0, :cond_27

    .line 1056
    .line 1057
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1062
    .line 1063
    if-eqz v0, :cond_27

    .line 1064
    .line 1065
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v0

    .line 1069
    if-eqz v0, :cond_27

    .line 1070
    .line 1071
    array-length v0, v0

    .line 1072
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    goto :goto_17

    .line 1077
    :cond_27
    const/4 v0, 0x0

    .line 1078
    :goto_17
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 1079
    .line 1080
    invoke-interface {v2}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v2

    .line 1084
    invoke-interface {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getSelectedItemIds()Ljava/util/Set;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v2

    .line 1088
    if-eqz v2, :cond_28

    .line 1089
    .line 1090
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 1091
    .line 1092
    .line 1093
    move-result v2

    .line 1094
    goto :goto_18

    .line 1095
    :cond_28
    move/from16 v2, v16

    .line 1096
    .line 1097
    :goto_18
    iget-object v4, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1098
    .line 1099
    iget-boolean v4, v4, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 1100
    .line 1101
    if-eqz v4, :cond_2a

    .line 1102
    .line 1103
    iget-object v4, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 1104
    .line 1105
    invoke-interface {v4}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v4

    .line 1109
    invoke-interface {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getFilteredOutItemCount()I

    .line 1110
    .line 1111
    .line 1112
    move-result v4

    .line 1113
    add-int/2addr v4, v2

    .line 1114
    if-nez v0, :cond_29

    .line 1115
    .line 1116
    goto :goto_19

    .line 1117
    :cond_29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1118
    .line 1119
    .line 1120
    move-result v0

    .line 1121
    if-ne v4, v0, :cond_2a

    .line 1122
    .line 1123
    const/4 v0, 0x1

    .line 1124
    goto :goto_1a

    .line 1125
    :cond_2a
    :goto_19
    move/from16 v0, v16

    .line 1126
    .line 1127
    :goto_1a
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1128
    .line 1129
    .line 1130
    iput-boolean v0, v6, Lcom/apple/android/music/K;->X:Z

    .line 1131
    .line 1132
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getNotes()Ljava/lang/String;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v0

    .line 1136
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1137
    .line 1138
    .line 1139
    iput-object v0, v6, Lcom/apple/android/music/K;->V:Ljava/lang/String;

    .line 1140
    .line 1141
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1142
    .line 1143
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1144
    .line 1145
    .line 1146
    const/4 v2, 0x1

    .line 1147
    invoke-static {v3, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v0

    .line 1151
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1152
    .line 1153
    invoke-virtual {v2, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->h(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v2

    .line 1157
    iget-object v4, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1158
    .line 1159
    invoke-virtual {v4, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v4

    .line 1163
    invoke-static {}, Lja/u0;->c()Z

    .line 1164
    .line 1165
    .line 1166
    move-result v5

    .line 1167
    invoke-direct {v1, v2, v4, v0, v5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getMotionAssetUrl(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v7

    .line 1171
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v8

    .line 1175
    const-wide/16 v9, 0x0

    .line 1176
    .line 1177
    if-eqz v8, :cond_2b

    .line 1178
    .line 1179
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 1180
    .line 1181
    .line 1182
    move-result-wide v11

    .line 1183
    goto :goto_1b

    .line 1184
    :cond_2b
    move-wide v11, v9

    .line 1185
    :goto_1b
    invoke-static {v11, v12, v4, v2}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v8

    .line 1189
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v11

    .line 1193
    if-eqz v11, :cond_2c

    .line 1194
    .line 1195
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 1196
    .line 1197
    .line 1198
    move-result-wide v9

    .line 1199
    :cond_2c
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v11

    .line 1203
    iget-object v12, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 1204
    .line 1205
    invoke-interface {v11, v12}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 1206
    .line 1207
    .line 1208
    move-result v11

    .line 1209
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v12

    .line 1213
    if-eqz v12, :cond_2d

    .line 1214
    .line 1215
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 1216
    .line 1217
    .line 1218
    move-result v12

    .line 1219
    const/4 v15, 0x1

    .line 1220
    if-ne v12, v15, :cond_2d

    .line 1221
    .line 1222
    if-nez v11, :cond_2d

    .line 1223
    .line 1224
    invoke-static {v9, v10}, Li7/a;->i(J)Z

    .line 1225
    .line 1226
    .line 1227
    move-result v11

    .line 1228
    if-eqz v11, :cond_2d

    .line 1229
    .line 1230
    move-object v11, v2

    .line 1231
    move-object v2, v4

    .line 1232
    const/4 v4, 0x1

    .line 1233
    goto :goto_1c

    .line 1234
    :cond_2d
    move-object v11, v2

    .line 1235
    move-object v2, v4

    .line 1236
    move/from16 v4, v16

    .line 1237
    .line 1238
    :goto_1c
    if-eqz v4, :cond_2e

    .line 1239
    .line 1240
    invoke-static {v9, v10}, Li7/a;->f(J)Ljava/lang/String;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v8

    .line 1244
    goto :goto_1d

    .line 1245
    :cond_2e
    if-eqz v8, :cond_2f

    .line 1246
    .line 1247
    sget-object v9, Li7/j;->INSTANCE:Li7/j;

    .line 1248
    .line 1249
    invoke-virtual {v9, v8}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v8

    .line 1253
    goto :goto_1d

    .line 1254
    :cond_2f
    const/4 v8, 0x0

    .line 1255
    :goto_1d
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1256
    .line 1257
    .line 1258
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1259
    .line 1260
    .line 1261
    if-eqz v2, :cond_33

    .line 1262
    .line 1263
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v9

    .line 1267
    invoke-virtual {v9}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 1268
    .line 1269
    .line 1270
    invoke-virtual {v9}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v10

    .line 1274
    if-nez v10, :cond_30

    .line 1275
    .line 1276
    const/4 v10, 0x1

    .line 1277
    goto :goto_1e

    .line 1278
    :cond_30
    move/from16 v10, v16

    .line 1279
    .line 1280
    :goto_1e
    invoke-virtual {v9}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v11

    .line 1284
    const-string v12, "file"

    .line 1285
    .line 1286
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1287
    .line 1288
    .line 1289
    move-result v11

    .line 1290
    if-eqz v11, :cond_32

    .line 1291
    .line 1292
    new-instance v11, Ljava/io/File;

    .line 1293
    .line 1294
    invoke-virtual {v9}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v9

    .line 1298
    if-nez v9, :cond_31

    .line 1299
    .line 1300
    goto :goto_1f

    .line 1301
    :cond_31
    move-object v14, v9

    .line 1302
    :goto_1f
    invoke-direct {v11, v14}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1303
    .line 1304
    .line 1305
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 1306
    .line 1307
    .line 1308
    move-result v9

    .line 1309
    if-eqz v9, :cond_32

    .line 1310
    .line 1311
    const/4 v9, 0x1

    .line 1312
    goto :goto_20

    .line 1313
    :cond_32
    move/from16 v9, v16

    .line 1314
    .line 1315
    goto :goto_20

    .line 1316
    :cond_33
    move/from16 v9, v16

    .line 1317
    .line 1318
    move v10, v9

    .line 1319
    :goto_20
    if-eqz v9, :cond_34

    .line 1320
    .line 1321
    move-object v0, v2

    .line 1322
    goto :goto_22

    .line 1323
    :cond_34
    if-eqz v10, :cond_35

    .line 1324
    .line 1325
    if-nez v4, :cond_35

    .line 1326
    .line 1327
    const/4 v0, 0x0

    .line 1328
    goto :goto_22

    .line 1329
    :cond_35
    if-eqz v4, :cond_37

    .line 1330
    .line 1331
    if-eqz v8, :cond_37

    .line 1332
    .line 1333
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1334
    .line 1335
    .line 1336
    move-result v9

    .line 1337
    if-nez v9, :cond_36

    .line 1338
    .line 1339
    goto :goto_21

    .line 1340
    :cond_36
    move-object v0, v8

    .line 1341
    goto :goto_22

    .line 1342
    :cond_37
    :goto_21
    if-eqz v5, :cond_39

    .line 1343
    .line 1344
    if-eqz v0, :cond_38

    .line 1345
    .line 1346
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v0

    .line 1350
    if-nez v0, :cond_3a

    .line 1351
    .line 1352
    :cond_38
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1353
    .line 1354
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1355
    .line 1356
    .line 1357
    const/4 v15, 0x1

    .line 1358
    invoke-static {v3, v15}, Lcom/apple/android/music/collection/mediaapi/controller/b;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 1359
    .line 1360
    .line 1361
    move-result-object v0

    .line 1362
    goto :goto_22

    .line 1363
    :cond_39
    const/4 v15, 0x1

    .line 1364
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 1365
    .line 1366
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1367
    .line 1368
    .line 1369
    invoke-static {v3, v15}, Lcom/apple/android/music/collection/mediaapi/controller/b;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v0

    .line 1373
    :cond_3a
    :goto_22
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 1374
    .line 1375
    .line 1376
    move-result v5

    .line 1377
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1378
    .line 1379
    .line 1380
    iput-boolean v5, v6, Lcom/apple/android/music/K;->b0:Z

    .line 1381
    .line 1382
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getColorScheme()Lm7/f;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v5

    .line 1386
    iget v5, v5, Lm7/f;->j:I

    .line 1387
    .line 1388
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v5

    .line 1392
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1393
    .line 1394
    .line 1395
    iput-object v5, v6, Lcom/apple/android/music/K;->d0:Ljava/lang/Integer;

    .line 1396
    .line 1397
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 1398
    .line 1399
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1400
    .line 1401
    .line 1402
    iput-object v5, v6, Lcom/apple/android/music/K;->y:Landroidx/lifecycle/H;

    .line 1403
    .line 1404
    move/from16 v8, v16

    .line 1405
    .line 1406
    const/4 v5, 0x0

    .line 1407
    invoke-virtual {v3, v5, v8}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v8

    .line 1411
    if-eqz v0, :cond_3b

    .line 1412
    .line 1413
    iget-object v5, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 1414
    .line 1415
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1416
    .line 1417
    .line 1418
    move-result-object v0

    .line 1419
    invoke-virtual {v5, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 1420
    .line 1421
    .line 1422
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1423
    .line 1424
    goto :goto_2a

    .line 1425
    :cond_3b
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v0

    .line 1429
    if-eqz v0, :cond_44

    .line 1430
    .line 1431
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v0

    .line 1435
    instance-of v5, v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 1436
    .line 1437
    if-eqz v5, :cond_3c

    .line 1438
    .line 1439
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 1440
    .line 1441
    goto :goto_23

    .line 1442
    :cond_3c
    const/4 v0, 0x0

    .line 1443
    :goto_23
    if-eqz v0, :cond_3d

    .line 1444
    .line 1445
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v0

    .line 1449
    goto :goto_24

    .line 1450
    :cond_3d
    const/4 v0, 0x0

    .line 1451
    :goto_24
    if-eqz v0, :cond_3e

    .line 1452
    .line 1453
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getVersion()Ljava/lang/String;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v5

    .line 1457
    goto :goto_25

    .line 1458
    :cond_3e
    const/4 v5, 0x0

    .line 1459
    :goto_25
    if-eqz v0, :cond_3f

    .line 1460
    .line 1461
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v9

    .line 1465
    goto :goto_26

    .line 1466
    :cond_3f
    const/4 v9, 0x0

    .line 1467
    :goto_26
    const-string v10, "0.0"

    .line 1468
    .line 1469
    if-eqz v5, :cond_41

    .line 1470
    .line 1471
    if-nez v9, :cond_41

    .line 1472
    .line 1473
    invoke-virtual {v5, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1474
    .line 1475
    .line 1476
    move-result v9

    .line 1477
    if-eqz v9, :cond_40

    .line 1478
    .line 1479
    goto :goto_27

    .line 1480
    :cond_40
    const/4 v0, 0x2

    .line 1481
    const/4 v5, 0x0

    .line 1482
    invoke-static {v1, v3, v5, v0, v5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createArtworkRecipeCover$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;ILjava/lang/Object;)V

    .line 1483
    .line 1484
    .line 1485
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1486
    .line 1487
    goto :goto_29

    .line 1488
    :cond_41
    :goto_27
    iget-object v9, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->recipeCoverBitmapCreationJob:LNj/r0;

    .line 1489
    .line 1490
    if-eqz v9, :cond_42

    .line 1491
    .line 1492
    invoke-interface {v9}, LNj/r0;->isActive()Z

    .line 1493
    .line 1494
    .line 1495
    move-result v9

    .line 1496
    const/4 v15, 0x1

    .line 1497
    if-ne v9, v15, :cond_42

    .line 1498
    .line 1499
    goto :goto_28

    .line 1500
    :cond_42
    if-nez v2, :cond_43

    .line 1501
    .line 1502
    if-eqz v5, :cond_43

    .line 1503
    .line 1504
    invoke-virtual {v5, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1505
    .line 1506
    .line 1507
    move-result v5

    .line 1508
    if-nez v5, :cond_43

    .line 1509
    .line 1510
    invoke-direct {v1, v3, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createArtworkRecipeCover(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 1511
    .line 1512
    .line 1513
    :cond_43
    :goto_28
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1514
    .line 1515
    :cond_44
    :goto_29
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1516
    .line 1517
    :goto_2a
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 1518
    .line 1519
    .line 1520
    move-result v0

    .line 1521
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1522
    .line 1523
    .line 1524
    move-result-object v0

    .line 1525
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1526
    .line 1527
    .line 1528
    iput-object v0, v6, Lcom/apple/android/music/K;->H:Ljava/lang/Integer;

    .line 1529
    .line 1530
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1531
    .line 1532
    .line 1533
    iput-object v7, v6, Lcom/apple/android/music/K;->L:Ljava/lang/String;

    .line 1534
    .line 1535
    iget-boolean v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 1536
    .line 1537
    if-nez v0, :cond_45

    .line 1538
    .line 1539
    iget-object v0, v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 1540
    .line 1541
    invoke-interface {v0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v0

    .line 1545
    invoke-interface {v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v0

    .line 1549
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1550
    .line 1551
    .line 1552
    iput-object v0, v6, Lcom/apple/android/music/K;->c0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 1553
    .line 1554
    goto :goto_2b

    .line 1555
    :cond_45
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1556
    .line 1557
    .line 1558
    const/4 v5, 0x0

    .line 1559
    iput-object v5, v6, Lcom/apple/android/music/K;->c0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 1560
    .line 1561
    :goto_2b
    new-instance v0, Lq8/W2;

    .line 1562
    .line 1563
    invoke-direct {v0}, Lq8/W2;-><init>()V

    .line 1564
    .line 1565
    .line 1566
    invoke-virtual {v0, v8}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 1567
    .line 1568
    .line 1569
    move-result v0

    .line 1570
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v0

    .line 1574
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1575
    .line 1576
    .line 1577
    iput-object v0, v6, Lcom/apple/android/music/K;->M:Ljava/lang/Integer;

    .line 1578
    .line 1579
    new-instance v0, Lo7/Y;

    .line 1580
    .line 1581
    move-object v5, v13

    .line 1582
    invoke-direct/range {v0 .. v5}, Lo7/Y;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;ZLjava/lang/Integer;)V

    .line 1583
    .line 1584
    .line 1585
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1586
    .line 1587
    .line 1588
    iput-object v0, v6, Lcom/apple/android/music/K;->k:Lcom/airbnb/epoxy/b0;

    .line 1589
    .line 1590
    new-instance v0, LI/B0;

    .line 1591
    .line 1592
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 1593
    .line 1594
    .line 1595
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1596
    .line 1597
    .line 1598
    iput-object v0, v6, Lcom/apple/android/music/K;->l:Lcom/airbnb/epoxy/g0;

    .line 1599
    .line 1600
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$h;

    .line 1601
    .line 1602
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 1603
    .line 1604
    .line 1605
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1606
    .line 1607
    .line 1608
    iput-object v0, v6, Lcom/apple/android/music/K;->x:Lcom/airbnb/epoxy/h0;

    .line 1609
    .line 1610
    invoke-interface {v1, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1611
    .line 1612
    .line 1613
    return-object v6
.end method

.method private static final addHeaderModel$lambda$10$lambda$9(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/p;Lcom/airbnb/epoxy/l$a;I)V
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
    instance-of p4, p3, Lq8/n0;

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/n0;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 18
    .line 19
    invoke-interface {p3}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p2, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 24
    .line 25
    .line 26
    new-instance p3, Lcom/apple/android/music/profiles/m;

    .line 27
    .line 28
    const/4 p4, 0x1

    .line 29
    invoke-direct {p3, p0, p1, p4}, Lcom/apple/android/music/profiles/m;-><init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p2, Lq8/n0;->c0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 33
    .line 34
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p2, Lq8/n0;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    invoke-virtual {p0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method private static final addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V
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
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2, v0, p1}, Lo7/A;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 22
    .line 23
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, v0, p1}, Lo7/A;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 30
    .line 31
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setContainerSelected(Z)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$11(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;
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

.method private static final addHeaderModel$lambda$28$lambda$22(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/Integer;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 4

    .line 1
    const/4 p5, 0x0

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
    move-object p4, p5

    .line 8
    :goto_0
    instance-of v0, p4, Lq8/M3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p5, p4

    .line 13
    check-cast p5, Lq8/M3;

    .line 14
    .line 15
    :cond_1
    if-eqz p5, :cond_6

    .line 16
    .line 17
    iget-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->r(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V

    .line 27
    .line 28
    .line 29
    iget-object p4, p5, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 30
    .line 31
    const v0, 0x7f0a0884

    .line 32
    .line 33
    .line 34
    invoke-virtual {p4, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$l;

    .line 41
    .line 42
    invoke-direct {v0, p0, p3, p5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$l;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/L;Lq8/M3;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p4, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-direct {p0, p3, p5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->checkPendingRestoreHeader(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V

    .line 53
    .line 54
    .line 55
    :goto_1
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 56
    .line 57
    if-eqz p3, :cond_3

    .line 58
    .line 59
    new-instance p3, Lo7/r0;

    .line 60
    .line 61
    invoke-direct {p3, p0, p1}, Lo7/r0;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 62
    .line 63
    .line 64
    iget-object p4, p5, Lq8/M3;->p0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 65
    .line 66
    invoke-virtual {p4, p3}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    new-instance p3, Lcom/apple/android/music/commerce/fragments/s;

    .line 70
    .line 71
    const/4 p4, 0x2

    .line 72
    invoke-direct {p3, p0, p4, p1}, Lcom/apple/android/music/commerce/fragments/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p4, p5, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {p4, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    new-instance p3, Lcom/apple/android/music/common/activity/e;

    .line 81
    .line 82
    const/4 p4, 0x2

    .line 83
    invoke-direct {p3, p0, p4, p1}, Lcom/apple/android/music/common/activity/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p4, p5, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 87
    .line 88
    invoke-virtual {p4, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    const/4 p3, 0x0

    .line 92
    invoke-direct {p0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonClickListener(Z)Landroid/view/View$OnClickListener;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    const/4 p4, 0x1

    .line 97
    invoke-direct {p0, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonClickListener(Z)Landroid/view/View$OnClickListener;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    iget-object v0, p5, Lq8/M3;->n0:Lq8/n1;

    .line 102
    .line 103
    iget-object v1, v0, Lq8/n1;->Z:Lq8/h1;

    .line 104
    .line 105
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 106
    .line 107
    iget-object v2, p5, Lq8/M3;->o0:Lq8/t1;

    .line 108
    .line 109
    iget-object v3, v2, Lq8/t1;->Z:Lq8/h1;

    .line 110
    .line 111
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 112
    .line 113
    filled-new-array {v1, v3}, [Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Ljava/lang/Iterable;

    .line 122
    .line 123
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    if-eqz v3, :cond_4

    .line 132
    .line 133
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    check-cast v3, Landroid/view/View;

    .line 138
    .line 139
    invoke-virtual {v3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_4
    iget-object p4, v0, Lq8/n1;->a0:Lq8/j1;

    .line 144
    .line 145
    iget-object p4, p4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 146
    .line 147
    iget-object v1, v2, Lq8/t1;->b0:Lq8/h1;

    .line 148
    .line 149
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 150
    .line 151
    filled-new-array {p4, v1}, [Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object p4

    .line 155
    invoke-static {p4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object p4

    .line 159
    check-cast p4, Ljava/lang/Iterable;

    .line 160
    .line 161
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object p4

    .line 165
    :goto_3
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    if-eqz v1, :cond_5

    .line 170
    .line 171
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Landroid/view/View;

    .line 176
    .line 177
    invoke-virtual {v1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_5
    iget-object p3, v0, Lq8/n1;->X:Lq8/j1;

    .line 182
    .line 183
    iget-object p3, p3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 184
    .line 185
    new-instance p4, Lcom/apple/android/music/collection/fragment/c;

    .line 186
    .line 187
    const/4 v1, 0x2

    .line 188
    invoke-direct {p4, p0, v1}, Lcom/apple/android/music/collection/fragment/c;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 192
    .line 193
    .line 194
    iget-object p3, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 195
    .line 196
    const-string p4, "getRoot(...)"

    .line 197
    .line 198
    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 202
    .line 203
    invoke-static {v0, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    iget-boolean p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 207
    .line 208
    invoke-direct {p0, p3, v0, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setPlaybackButtonsState(Landroid/view/View;Landroid/view/View;Z)V

    .line 209
    .line 210
    .line 211
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 212
    .line 213
    invoke-interface {p3}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    invoke-virtual {p5, p3}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 218
    .line 219
    .line 220
    iget-object p3, p5, Lq8/M3;->m0:Landroid/view/TextureView;

    .line 221
    .line 222
    const-string p4, "motionView"

    .line 223
    .line 224
    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    iget-object p4, p5, Lq8/M3;->s0:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-direct {p0, p3, p4, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->startCatalogHeaderMotionIfNeeded(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget-object p1, p5, Lq8/M3;->Z:Lcom/google/android/flexbox/FlexboxLayout;

    .line 237
    .line 238
    const-string p3, "captionAndAudioBadgesFlexbox"

    .line 239
    .line 240
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$m;

    .line 244
    .line 245
    invoke-direct {p3, p1, p5, p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$m;-><init>(Lcom/google/android/flexbox/FlexboxLayout;Lq8/M3;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/Integer;)V

    .line 246
    .line 247
    .line 248
    invoke-static {p1, p3}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 249
    .line 250
    .line 251
    :cond_6
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V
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
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 11
    .line 12
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2, p0, p1}, Lo7/A;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 22
    .line 23
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, p0, p1}, Lo7/A;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float p2, p2, v0

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getNotes()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p2, p1, p0}, Lo7/E;->N0(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$19(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->handlePlaylistActionButtonClick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$24(Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;)V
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
    instance-of v0, p1, Lq8/M3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p0, p1

    .line 13
    check-cast p0, Lq8/M3;

    .line 14
    .line 15
    :cond_1
    if-eqz p0, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lq8/M3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lq8/M3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/16 p1, 0x8

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$26(Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 0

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
    instance-of p4, p1, Lq8/M3;

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move-object p0, p1

    .line 13
    check-cast p0, Lq8/M3;

    .line 14
    .line 15
    :cond_1
    if-eqz p0, :cond_5

    .line 16
    .line 17
    iget-object p1, p0, Lq8/M3;->m0:Landroid/view/TextureView;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lq8/M3;->s0:Ljava/lang/String;

    .line 27
    .line 28
    if-eqz p0, :cond_5

    .line 29
    .line 30
    instance-of p0, p1, LY7/d;

    .line 31
    .line 32
    if-eqz p0, :cond_5

    .line 33
    .line 34
    const/high16 p0, 0x42c80000    # 100.0f

    .line 35
    .line 36
    cmpg-float p0, p3, p0

    .line 37
    .line 38
    const/4 p4, 0x0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    cmpg-float p0, p3, p4

    .line 43
    .line 44
    if-nez p0, :cond_3

    .line 45
    .line 46
    :goto_1
    move-object p0, p1

    .line 47
    check-cast p0, LY7/d;

    .line 48
    .line 49
    invoke-virtual {p0}, LY7/d;->c()Z

    .line 50
    .line 51
    .line 52
    :cond_3
    cmpl-float p0, p2, p4

    .line 53
    .line 54
    if-lez p0, :cond_4

    .line 55
    .line 56
    move-object p0, p1

    .line 57
    check-cast p0, LY7/d;

    .line 58
    .line 59
    invoke-virtual {p0}, LY7/d;->c()Z

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    if-nez p3, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0}, LY7/d;->b()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    cmpg-float p0, p2, p4

    .line 70
    .line 71
    if-gtz p0, :cond_5

    .line 72
    .line 73
    check-cast p1, LY7/d;

    .line 74
    .line 75
    invoke-virtual {p1}, LY7/d;->c()Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-eqz p0, :cond_5

    .line 80
    .line 81
    invoke-virtual {p1}, LY7/d;->a()V

    .line 82
    .line 83
    .line 84
    :cond_5
    return-void
.end method

.method private static final addHeaderModel$lambda$28$lambda$27(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->floatingElementsViewModel:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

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

.method private static final addHeaderModel$lambda$53$lambda$50(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;ZLjava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V
    .locals 2

    .line 1
    const/4 p7, 0x0

    .line 2
    if-eqz p6, :cond_0

    .line 3
    .line 4
    iget-object p6, p6, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p6, p7

    .line 8
    :goto_0
    instance-of v0, p6, Lq8/J3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p7, p6

    .line 13
    check-cast p7, Lq8/J3;

    .line 14
    .line 15
    :cond_1
    if-eqz p7, :cond_b

    .line 16
    .line 17
    const/4 p6, 0x0

    .line 18
    iget-object v0, p7, Lq8/J3;->X:Landroid/view/View;

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    move v1, p6

    .line 29
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_3
    iget-object v0, p7, Lq8/J3;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 33
    .line 34
    const v1, 0x7f0a0884

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_4

    .line 42
    .line 43
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$n;

    .line 44
    .line 45
    invoke-direct {v1, p0, p5, p7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$n;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/K;Lq8/J3;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_4
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p0, p5, p7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->checkPendingRestoreHeader(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V

    .line 56
    .line 57
    .line 58
    :goto_2
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAllArtworkTokens()Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object p5

    .line 62
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    if-nez p3, :cond_6

    .line 69
    .line 70
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 71
    .line 72
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    const p5, 0x7f050015

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, p5}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    if-eqz p3, :cond_5

    .line 84
    .line 85
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    if-eqz p3, :cond_5

    .line 90
    .line 91
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->loadUserPlaylistArtworkForTablet(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_5
    sget-object p3, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 96
    .line 97
    invoke-direct {p0, p2, p1, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 101
    .line 102
    if-eqz p1, :cond_7

    .line 103
    .line 104
    new-instance p1, Lo7/P;

    .line 105
    .line 106
    invoke-direct {p1, p0, p2}, Lo7/P;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 107
    .line 108
    .line 109
    iget-object p3, p7, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 110
    .line 111
    invoke-virtual {p3, p1}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 112
    .line 113
    .line 114
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 115
    .line 116
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const p3, 0x7f05000f

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-nez p1, :cond_8

    .line 128
    .line 129
    new-instance p1, Lo7/Q;

    .line 130
    .line 131
    invoke-direct {p1, p0, p2}, Lo7/Q;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 132
    .line 133
    .line 134
    iget-object p3, p7, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 135
    .line 136
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 137
    .line 138
    .line 139
    :cond_8
    new-instance p1, Lcom/apple/android/music/common/actionsheet/b;

    .line 140
    .line 141
    const/4 p3, 0x1

    .line 142
    invoke-direct {p1, p0, p3, p2}, Lcom/apple/android/music/common/actionsheet/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object p3, p7, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 146
    .line 147
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 148
    .line 149
    .line 150
    new-instance p1, Lcom/apple/android/music/common/actionsheet/c;

    .line 151
    .line 152
    const/4 p3, 0x1

    .line 153
    invoke-direct {p1, p0, p3, p2}, Lcom/apple/android/music/common/actionsheet/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    iget-object p3, p7, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 157
    .line 158
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 159
    .line 160
    .line 161
    invoke-direct {p0, p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonClickListener(Z)Landroid/view/View$OnClickListener;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const/4 p3, 0x1

    .line 166
    invoke-direct {p0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonClickListener(Z)Landroid/view/View$OnClickListener;

    .line 167
    .line 168
    .line 169
    move-result-object p3

    .line 170
    iget-object p5, p7, Lq8/J3;->l0:Lq8/n1;

    .line 171
    .line 172
    iget-object p6, p5, Lq8/n1;->Z:Lq8/h1;

    .line 173
    .line 174
    iget-object p6, p6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 175
    .line 176
    iget-object v0, p7, Lq8/J3;->m0:Lq8/t1;

    .line 177
    .line 178
    iget-object v1, v0, Lq8/t1;->Z:Lq8/h1;

    .line 179
    .line 180
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 181
    .line 182
    filled-new-array {p6, v1}, [Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object p6

    .line 186
    invoke-static {p6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 187
    .line 188
    .line 189
    move-result-object p6

    .line 190
    check-cast p6, Ljava/lang/Iterable;

    .line 191
    .line 192
    invoke-interface {p6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 193
    .line 194
    .line 195
    move-result-object p6

    .line 196
    :goto_4
    invoke-interface {p6}, Ljava/util/Iterator;->hasNext()Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_9

    .line 201
    .line 202
    invoke-interface {p6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    check-cast v1, Landroid/view/View;

    .line 207
    .line 208
    invoke-virtual {v1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_9
    iget-object p3, p5, Lq8/n1;->a0:Lq8/j1;

    .line 213
    .line 214
    iget-object p3, p3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 215
    .line 216
    iget-object p6, v0, Lq8/t1;->b0:Lq8/h1;

    .line 217
    .line 218
    iget-object p6, p6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 219
    .line 220
    filled-new-array {p3, p6}, [Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object p3

    .line 224
    invoke-static {p3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object p3

    .line 228
    check-cast p3, Ljava/lang/Iterable;

    .line 229
    .line 230
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object p3

    .line 234
    :goto_5
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result p6

    .line 238
    if-eqz p6, :cond_a

    .line 239
    .line 240
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p6

    .line 244
    check-cast p6, Landroid/view/View;

    .line 245
    .line 246
    invoke-virtual {p6, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 247
    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_a
    iget-object p1, p5, Lq8/n1;->X:Lq8/j1;

    .line 251
    .line 252
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 253
    .line 254
    new-instance p3, Lo7/S;

    .line 255
    .line 256
    invoke-direct {p3, p0}, Lo7/S;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 260
    .line 261
    .line 262
    iget-object p1, p5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 263
    .line 264
    const-string p3, "getRoot(...)"

    .line 265
    .line 266
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    iget-object p5, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 270
    .line 271
    invoke-static {p5, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    iget-boolean p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 275
    .line 276
    invoke-direct {p0, p1, p5, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setPlaybackButtonsState(Landroid/view/View;Landroid/view/View;Z)V

    .line 277
    .line 278
    .line 279
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 280
    .line 281
    invoke-interface {p1}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    invoke-virtual {p7, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 286
    .line 287
    .line 288
    iget-object p1, p7, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 289
    .line 290
    const-string p3, "videoTexture"

    .line 291
    .line 292
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    iget-object p3, p7, Lq8/J3;->s0:Ljava/lang/String;

    .line 296
    .line 297
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p5

    .line 301
    invoke-direct {p0, p1, p3, p5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->startCatalogHeaderMotionIfNeeded(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    const p1, 0x7f0a0a05

    .line 305
    .line 306
    .line 307
    iget-object p3, p7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 308
    .line 309
    invoke-virtual {p3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;

    .line 314
    .line 315
    const/4 p5, 0x2

    .line 316
    invoke-direct {p3, p0, p5, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 320
    .line 321
    .line 322
    iget-object p1, p7, Lq8/J3;->b0:Lcom/google/android/flexbox/FlexboxLayout;

    .line 323
    .line 324
    const-string p2, "captionAndAudioBadgesFlexbox"

    .line 325
    .line 326
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;

    .line 330
    .line 331
    invoke-direct {p2, p1, p7, p0, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$o;-><init>(Lcom/google/android/flexbox/FlexboxLayout;Lq8/J3;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/Integer;)V

    .line 332
    .line 333
    .line 334
    invoke-static {p1, p2}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 335
    .line 336
    .line 337
    :cond_b
    return-void
.end method

.method private static final addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V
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
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 11
    .line 12
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2, p0, p1}, Lo7/A;->g(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 22
    .line 23
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, p0, p1}, Lo7/A;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private static final addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sget-object v4, LB6/a;->Host:LB6/a;

    .line 34
    .line 35
    invoke-virtual {v4}, LB6/a;->a()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-ne v0, v4, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v0, v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    move v0, v3

    .line 45
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    instance-of v5, v4, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-object v4, v6

    .line 58
    :goto_2
    if-eqz v4, :cond_6

    .line 59
    .line 60
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isEditable()Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-ne v4, v3, :cond_6

    .line 65
    .line 66
    if-eqz v0, :cond_6

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    const-string v4, "tracks"

    .line 75
    .line 76
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 81
    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    invoke-static {v2, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    move-object v0, v6

    .line 98
    :goto_3
    iget-object v2, p1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 99
    .line 100
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 104
    .line 105
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, [Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    new-instance v9, Landroid/os/Bundle;

    .line 115
    .line 116
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 117
    .line 118
    .line 119
    const-string v2, "launchMode"

    .line 120
    .line 121
    invoke-virtual {v9, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    goto :goto_4

    .line 135
    :cond_4
    const-wide/16 v4, 0x0

    .line 136
    .line 137
    :goto_4
    const-string v2, "intent_key_edit_playlist_item_id"

    .line 138
    .line 139
    invoke-virtual {v9, v2, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 140
    .line 141
    .line 142
    const-string v2, "artworks_url"

    .line 143
    .line 144
    invoke-virtual {v9, v2, p1}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string p1, "artwork_url"

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v9, p1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    sget-object p1, Lcom/apple/android/music/utils/w0;->COVER_ONLY:Lcom/apple/android/music/utils/w0;

    .line 157
    .line 158
    invoke-static {v9, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCanRemoveItems()Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    xor-int/2addr p1, v3

    .line 175
    const-string v1, "intent_key_edit_title"

    .line 176
    .line 177
    invoke-virtual {v9, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 178
    .line 179
    .line 180
    const-string p1, "playlists_edit_title"

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {v9, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string p0, "mediaentity_item"

    .line 190
    .line 191
    invoke-virtual {v9, p0, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 192
    .line 193
    .line 194
    if-eqz v0, :cond_5

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    goto :goto_5

    .line 201
    :cond_5
    move-object p0, v6

    .line 202
    :goto_5
    const-string p1, "artwork_background_color"

    .line 203
    .line 204
    invoke-virtual {v9, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-static {p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    const-string p0, "intent_destination_id"

    .line 212
    .line 213
    const p1, 0x7f0a02f3

    .line 214
    .line 215
    .line 216
    invoke-virtual {v9, p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 217
    .line 218
    .line 219
    move-result v8

    .line 220
    const/4 v11, 0x0

    .line 221
    const/16 v12, 0xc

    .line 222
    .line 223
    const/4 v10, 0x0

    .line 224
    invoke-static/range {v7 .. v12}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 232
    .line 233
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 234
    .line 235
    const-string v0, "editCover"

    .line 236
    .line 237
    invoke-static {p0, p1, p2, v0, v6}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 238
    .line 239
    .line 240
    :cond_6
    return-void
.end method

.method private static final addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    cmpg-float p2, p2, v0

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getNotes()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p2, p1, p0}, Lo7/E;->N0(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method private static final addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$46(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->handlePlaylistActionButtonClick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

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

.method private static final addHeaderModel$lambda$53$lambda$52(Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V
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
    instance-of v0, p1, Lq8/J3;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p0, p1

    .line 13
    check-cast p0, Lq8/J3;

    .line 14
    .line 15
    :cond_1
    if-eqz p0, :cond_3

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iget-object v0, p0, Lq8/J3;->X:Landroid/view/View;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lq8/J3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lq8/J3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    if-eqz p0, :cond_3

    .line 33
    .line 34
    const/16 p1, 0x8

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void
.end method

.method private static final addModels$lambda$1$lambda$0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 p2, 0x1

    .line 14
    if-ne p1, p2, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addMusicCallback:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;->startAddMusicMode()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 24
    .line 25
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 26
    .line 27
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const-string v3, "addMusic"

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final addNoSearchResultsModel()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/Q;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/Q;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "playlist_no_search_results"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 12
    .line 13
    const v2, 0x7f1408f1

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lcom/apple/android/music/Q;->x:Ljava/lang/String;

    .line 24
    .line 25
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->softKeyboardVisibleHeight:I

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 28
    .line 29
    .line 30
    iput v1, v0, Lcom/apple/android/music/Q;->y:I

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 41
    .line 42
    .line 43
    iput-object v1, v0, Lcom/apple/android/music/Q;->H:Ljava/lang/Boolean;

    .line 44
    .line 45
    new-instance v1, LG8/w;

    .line 46
    .line 47
    const/16 v2, 0x9

    .line 48
    .line 49
    invoke-direct {v1, p0, v2}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 53
    .line 54
    .line 55
    iput-object v1, v0, Lcom/apple/android/music/Q;->k:LG8/w;

    .line 56
    .line 57
    new-instance v1, LJ3/B;

    .line 58
    .line 59
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 63
    .line 64
    .line 65
    iput-object v1, v0, Lcom/apple/android/music/Q;->l:LJ3/B;

    .line 66
    .line 67
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method private static final addNoSearchResultsModel$lambda$102$lambda$101(Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p1, p0, Lq8/w2;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    check-cast p0, Lq8/w2;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_2

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    iput v0, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 31
    .line 32
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_2
    return-void
.end method

.method private static final addNoSearchResultsModel$lambda$102$lambda$99(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Q;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/w2;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/w2;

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
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$p;

    .line 18
    .line 19
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$p;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, p2}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method private final addTrackModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Lcom/airbnb/epoxy/w;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 3
    .line 4
    invoke-interface {v1}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    new-instance v2, Lq7/e;

    .line 9
    .line 10
    invoke-direct {v2, p1}, Lq7/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, v2, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->shouldShowTrackPosition()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v3, 0x0

    .line 42
    if-eqz v1, :cond_5

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    instance-of v4, v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 49
    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v1, v3

    .line 56
    :goto_0
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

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
    goto :goto_1

    .line 67
    :cond_1
    move-object v1, v3

    .line 68
    :goto_1
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 69
    .line 70
    if-eqz v4, :cond_3

    .line 71
    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-lez v4, :cond_2

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 85
    .line 86
    .line 87
    iput v1, v2, Lq7/d;->H:I

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 91
    .line 92
    invoke-interface {v1, p1}, Lo7/A;->getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    add-int/2addr v1, v0

    .line 97
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 98
    .line 99
    .line 100
    iput v1, v2, Lq7/d;->H:I

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    if-eqz v1, :cond_4

    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-lez v4, :cond_4

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 116
    .line 117
    .line 118
    iput v1, v2, Lq7/d;->H:I

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    add-int/lit8 v1, p2, 0x1

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 124
    .line 125
    .line 126
    iput v1, v2, Lq7/d;->H:I

    .line 127
    .line 128
    :cond_5
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-eqz v1, :cond_6

    .line 133
    .line 134
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    if-eqz v1, :cond_6

    .line 139
    .line 140
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 141
    .line 142
    .line 143
    iput-object v1, v2, Lq7/d;->M:Ljava/lang/String;

    .line 144
    .line 145
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-eqz v1, :cond_7

    .line 150
    .line 151
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    if-eqz v1, :cond_7

    .line 156
    .line 157
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 158
    .line 159
    .line 160
    iput-object v1, v2, Lq7/d;->Q:Ljava/lang/String;

    .line 161
    .line 162
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-eqz v1, :cond_8

    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getContentRating()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    goto :goto_3

    .line 173
    :cond_8
    move-object v1, v3

    .line 174
    :goto_3
    const/4 v4, 0x0

    .line 175
    if-eqz v1, :cond_a

    .line 176
    .line 177
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-nez v1, :cond_9

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_9
    move v1, v4

    .line 185
    goto :goto_5

    .line 186
    :cond_a
    :goto_4
    move v1, v0

    .line 187
    :goto_5
    xor-int/2addr v1, v0

    .line 188
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 189
    .line 190
    .line 191
    iput-boolean v1, v2, Lq7/d;->V:Z

    .line 192
    .line 193
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    if-eqz v1, :cond_b

    .line 198
    .line 199
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    if-eqz v1, :cond_b

    .line 204
    .line 205
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 210
    .line 211
    .line 212
    iput-boolean v1, v2, Lq7/d;->U:Z

    .line 213
    .line 214
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    if-eqz v1, :cond_c

    .line 219
    .line 220
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    if-eqz v1, :cond_c

    .line 225
    .line 226
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 231
    .line 232
    .line 233
    iput-boolean v1, v2, Lq7/d;->d0:Z

    .line 234
    .line 235
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    if-eqz v1, :cond_d

    .line 240
    .line 241
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviewProgress()Ljava/lang/Float;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    if-eqz v1, :cond_d

    .line 246
    .line 247
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 252
    .line 253
    .line 254
    iput v1, v2, Lq7/d;->e0:F

    .line 255
    .line 256
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 257
    .line 258
    iget-boolean v1, v1, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 259
    .line 260
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 261
    .line 262
    .line 263
    iput-boolean v1, v2, Lq7/d;->W:Z

    .line 264
    .line 265
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isItemAvailable(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 270
    .line 271
    .line 272
    iput-boolean v1, v2, Lq7/d;->Y:Z

    .line 273
    .line 274
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 279
    .line 280
    .line 281
    iput-boolean v1, v2, Lq7/d;->f0:Z

    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    if-eqz v1, :cond_e

    .line 288
    .line 289
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    if-eqz v1, :cond_e

    .line 294
    .line 295
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 296
    .line 297
    .line 298
    move-result-wide v5

    .line 299
    invoke-static {v5, v6}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->d(J)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 304
    .line 305
    .line 306
    iput-object v1, v2, Lq7/d;->T:Ljava/lang/String;

    .line 307
    .line 308
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 309
    .line 310
    invoke-interface {v1, p1}, Lo7/A;->isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 321
    .line 322
    .line 323
    iput-boolean v1, v2, Lq7/d;->X:Z

    .line 324
    .line 325
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-eqz v1, :cond_17

    .line 330
    .line 331
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    if-eqz v1, :cond_16

    .line 336
    .line 337
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    if-eqz v1, :cond_f

    .line 342
    .line 343
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    goto :goto_6

    .line 352
    :cond_f
    move-object v1, v3

    .line 353
    :goto_6
    if-nez v1, :cond_10

    .line 354
    .line 355
    goto :goto_7

    .line 356
    :cond_10
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 357
    .line 358
    .line 359
    move-result v5

    .line 360
    const/4 v6, 0x4

    .line 361
    if-eq v5, v6, :cond_13

    .line 362
    .line 363
    :goto_7
    if-nez v1, :cond_11

    .line 364
    .line 365
    goto :goto_8

    .line 366
    :cond_11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    const/4 v5, 0x2

    .line 371
    if-ne v1, v5, :cond_12

    .line 372
    .line 373
    goto :goto_9

    .line 374
    :cond_12
    :goto_8
    sget-object v1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 375
    .line 376
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    goto :goto_a

    .line 388
    :cond_13
    :goto_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    if-eqz v1, :cond_14

    .line 393
    .line 394
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    :cond_14
    :goto_a
    if-eqz v3, :cond_15

    .line 403
    .line 404
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    goto :goto_b

    .line 409
    :cond_15
    move v1, v4

    .line 410
    :goto_b
    invoke-virtual {v2, v1}, Lq7/e;->R(I)Lq7/e;

    .line 411
    .line 412
    .line 413
    goto :goto_c

    .line 414
    :cond_16
    invoke-virtual {v2, v4}, Lq7/e;->R(I)Lq7/e;

    .line 415
    .line 416
    .line 417
    goto :goto_c

    .line 418
    :cond_17
    const/16 v1, 0x64

    .line 419
    .line 420
    invoke-virtual {v2, v1}, Lq7/e;->R(I)Lq7/e;

    .line 421
    .line 422
    .line 423
    :goto_c
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    if-eqz v1, :cond_18

    .line 428
    .line 429
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    if-ne v1, v0, :cond_18

    .line 434
    .line 435
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    if-eqz v1, :cond_19

    .line 440
    .line 441
    const/4 v3, 0x0

    .line 442
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    invoke-virtual {v1, v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 447
    .line 448
    .line 449
    goto :goto_d

    .line 450
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    if-eqz v1, :cond_19

    .line 455
    .line 456
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    if-eqz v1, :cond_19

    .line 461
    .line 462
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 467
    .line 468
    .line 469
    iput v1, v2, Lq7/d;->c0:F

    .line 470
    .line 471
    :cond_19
    :goto_d
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 472
    .line 473
    invoke-interface {v1}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.common.BaseViewModel"

    .line 478
    .line 479
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    check-cast v1, Lcom/apple/android/music/common/BaseViewModel;

    .line 483
    .line 484
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseViewModel;->getHasNetworkConnection()Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    xor-int/2addr v1, v0

    .line 489
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 490
    .line 491
    .line 492
    iput-boolean v1, v2, Lq7/d;->a0:Z

    .line 493
    .line 494
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildPassCollabEnabled:Ljava/lang/Boolean;

    .line 495
    .line 496
    if-eqz v1, :cond_1a

    .line 497
    .line 498
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    goto :goto_e

    .line 503
    :cond_1a
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 504
    .line 505
    .line 506
    move-result v1

    .line 507
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildPassCollabEnabled:Ljava/lang/Boolean;

    .line 512
    .line 513
    :goto_e
    if-eqz v1, :cond_1b

    .line 514
    .line 515
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mediaEntityHasCollabAttributes(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    if-eqz v1, :cond_1b

    .line 520
    .line 521
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 522
    .line 523
    iget-boolean v1, v1, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 524
    .line 525
    if-nez v1, :cond_1b

    .line 526
    .line 527
    goto :goto_f

    .line 528
    :cond_1b
    move v0, v4

    .line 529
    :goto_f
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 530
    .line 531
    .line 532
    iput-boolean v0, v2, Lq7/d;->g0:Z

    .line 533
    .line 534
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildPassColorScheme:Lm7/f;

    .line 535
    .line 536
    if-nez v0, :cond_1c

    .line 537
    .line 538
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getColorScheme()Lm7/f;

    .line 539
    .line 540
    .line 541
    move-result-object v0

    .line 542
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildPassColorScheme:Lm7/f;

    .line 543
    .line 544
    :cond_1c
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 545
    .line 546
    .line 547
    iput-object v0, v2, Lq7/d;->Z:Lm7/f;

    .line 548
    .line 549
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 550
    .line 551
    if-eqz v0, :cond_1d

    .line 552
    .line 553
    new-instance v0, Lo7/Z;

    .line 554
    .line 555
    invoke-direct {v0, p2, p0, p1}, Lo7/Z;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 559
    .line 560
    .line 561
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 562
    .line 563
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 564
    .line 565
    .line 566
    iput-object v1, v2, Lq7/d;->h0:Lcom/airbnb/epoxy/q0;

    .line 567
    .line 568
    new-instance v0, LJ4/T1;

    .line 569
    .line 570
    invoke-direct {v0, p0, p1, p2}, LJ4/T1;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 574
    .line 575
    .line 576
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 577
    .line 578
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/f0;)V

    .line 579
    .line 580
    .line 581
    iput-object v1, v2, Lq7/d;->i0:Lcom/airbnb/epoxy/q0;

    .line 582
    .line 583
    new-instance v0, Lo7/a0;

    .line 584
    .line 585
    invoke-direct {v0, p2, p0, p1}, Lo7/a0;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 589
    .line 590
    .line 591
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 592
    .line 593
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 594
    .line 595
    .line 596
    iput-object v1, v2, Lq7/d;->j0:Lcom/airbnb/epoxy/q0;

    .line 597
    .line 598
    new-instance v0, Lo7/b0;

    .line 599
    .line 600
    invoke-direct {v0, p2, p0, p1}, Lo7/b0;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 604
    .line 605
    .line 606
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 607
    .line 608
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 609
    .line 610
    .line 611
    iput-object v1, v2, Lq7/d;->k0:Lcom/airbnb/epoxy/q0;

    .line 612
    .line 613
    new-instance v0, Lo7/c0;

    .line 614
    .line 615
    invoke-direct {v0, p2, p0, p1}, Lo7/c0;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 616
    .line 617
    .line 618
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 619
    .line 620
    .line 621
    iput-object v0, v2, Lq7/e;->m0:Lcom/airbnb/epoxy/b0;

    .line 622
    .line 623
    :cond_1d
    return-object v2
.end method

.method private static final addTrackModel$lambda$91$lambda$84(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;Landroid/view/View;I)V
    .locals 7

    .line 1
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 2
    .line 3
    iget-boolean v1, v1, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    :cond_0
    if-eqz v3, :cond_1

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 54
    .line 55
    invoke-interface {v1, p1}, Lo7/A;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistItemIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 66
    .line 67
    invoke-interface {v1}, Lo7/A;->getSearchResultItems()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-boolean v5, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 77
    .line 78
    if-eqz v5, :cond_6

    .line 79
    .line 80
    move-object v5, v1

    .line 81
    check-cast v5, Ljava/util/Collection;

    .line 82
    .line 83
    const/4 v6, 0x1

    .line 84
    if-eqz v5, :cond_5

    .line 85
    .line 86
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    move v5, v3

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    :goto_0
    move v5, v6

    .line 96
    :goto_1
    if-nez v5, :cond_6

    .line 97
    .line 98
    add-int/lit8 v5, p6, -0x1

    .line 99
    .line 100
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-ge v5, v6, :cond_6

    .line 105
    .line 106
    new-instance v2, Lp7/a;

    .line 107
    .line 108
    check-cast v1, Ljava/util/Collection;

    .line 109
    .line 110
    new-array v4, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 111
    .line 112
    invoke-interface {v1, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 119
    .line 120
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 121
    .line 122
    invoke-direct {v2, v1, v4, v6}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v5}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 130
    .line 131
    new-array v3, v3, [Landroid/util/Pair;

    .line 132
    .line 133
    const/16 v4, 0x18

    .line 134
    .line 135
    const/4 v5, 0x0

    .line 136
    move-object p2, v0

    .line 137
    move-object p1, v1

    .line 138
    move-object p0, v2

    .line 139
    move-object p4, v3

    .line 140
    move p5, v4

    .line 141
    move-object p3, v5

    .line 142
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/player/L0;->x(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;[Landroid/util/Pair;I)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 147
    .line 148
    move-object v3, v1

    .line 149
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 150
    .line 151
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 158
    .line 159
    move-object v2, p1

    .line 160
    move-object v0, v3

    .line 161
    move-object v3, p5

    .line 162
    invoke-virtual/range {v0 .. v5}, Lo7/E;->L0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 163
    .line 164
    .line 165
    return-void
.end method

.method private static final addTrackModel$lambda$91$lambda$85(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;Landroid/view/View;I)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistItemIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 2
    .line 3
    .line 4
    move-object p2, p0

    .line 5
    iget-object p0, p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 6
    .line 7
    move-object p3, p2

    .line 8
    move-object p2, p1

    .line 9
    iget-object p1, p3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 10
    .line 11
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 p4, p6, -0x1

    .line 18
    .line 19
    iget-object p3, p3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 20
    .line 21
    move-object v0, p5

    .line 22
    move-object p5, p3

    .line 23
    move-object p3, v0

    .line 24
    invoke-virtual/range {p0 .. p5}, Lo7/E;->M0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0
.end method

.method private static final addTrackModel$lambda$91$lambda$86(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistItemIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 2
    .line 3
    .line 4
    move-object p2, p0

    .line 5
    iget-object p0, p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 6
    .line 7
    move-object p3, p2

    .line 8
    move-object p2, p1

    .line 9
    iget-object p1, p3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 10
    .line 11
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 p4, p6, -0x1

    .line 18
    .line 19
    iget-object p3, p3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 20
    .line 21
    move-object v0, p5

    .line 22
    move-object p5, p3

    .line 23
    move-object p3, v0

    .line 24
    invoke-virtual/range {p0 .. p5}, Lo7/E;->M0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private static final addTrackModel$lambda$91$lambda$87(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 4
    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const-string p3, "item"

    .line 12
    .line 13
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p3, Lcom/apple/android/music/common/ReactionsFragment;

    .line 17
    .line 18
    invoke-direct {p3}, Lcom/apple/android/music/common/ReactionsFragment;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance p4, Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {p4}, Landroid/os/Bundle;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string p5, "mediaentity_item"

    .line 27
    .line 28
    invoke-virtual {p4, p5, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const-wide/16 p1, 0x0

    .line 43
    .line 44
    :goto_0
    const-string p5, "medialibrary_pid"

    .line 45
    .line 46
    invoke-virtual {p4, p5, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3, p4}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->I()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const-string p1, "reactions"

    .line 61
    .line 62
    invoke-virtual {p3, p0, p1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private static final addTrackModel$lambda$91$lambda$90(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;I)V
    .locals 1

    .line 1
    invoke-virtual {p4}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    new-instance p5, Lcom/apple/android/music/search/fragments/viewpager/w;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p5, v0}, Lcom/apple/android/music/search/fragments/viewpager/w;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p3, p5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p4}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    new-instance p4, Lcom/apple/android/music/search/fragments/viewpager/x;

    .line 19
    .line 20
    invoke-direct {p4, p2, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/x;-><init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p3, p4}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private static final addTrackModel$lambda$91$lambda$90$lambda$88(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final addTrackModel$lambda$91$lambda$90$lambda$89(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p4, :cond_0

    .line 7
    .line 8
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 11
    .line 12
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p3, p1, p0, p2}, Lo7/A;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 22
    .line 23
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p3, p1, p0, p2}, Lo7/A;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static synthetic animateHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZJLandroidx/databinding/ViewDataBinding;ILjava/lang/Object;)Landroid/animation/Animator;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const-wide/16 p2, 0xfa

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final animateHeader$lambda$159(Lkotlin/jvm/internal/F;ZLcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Landroid/view/View;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    const v1, 0x7f0a0676

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroid/widget/ImageView;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setSearchWidgetIcon(Landroid/widget/ImageView;Z)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    iget-object p1, p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 28
    .line 29
    invoke-interface {p1}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$r;

    .line 38
    .line 39
    const/4 v2, 0x2

    .line 40
    invoke-direct {v1, v2, v0}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    invoke-static {p1, v0, v0, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Lo7/d0;

    .line 49
    .line 50
    invoke-direct {v0, p2, p0, p3}, Lo7/d0;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/widget/ImageView;Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :cond_1
    return-object v0
.end method

.method private static final animateHeader$lambda$159$lambda$158$lambda$157(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/widget/ImageView;ZLjava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateSearchWidgetIcon(Landroid/widget/ImageView;Z)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final animateNonUberHeader(ZLq8/J3;J)Landroid/animation/Animator;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 6
    .line 7
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    const v5, 0x7f070578

    .line 12
    .line 13
    .line 14
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 19
    .line 20
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const v6, 0x7f0700e6

    .line 25
    .line 26
    .line 27
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const/4 v6, 0x2

    .line 32
    mul-int/lit8 v7, v5, 0x2

    .line 33
    .line 34
    iget-object v8, v1, Lq8/J3;->l0:Lq8/n1;

    .line 35
    .line 36
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 37
    .line 38
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    instance-of v10, v9, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 46
    .line 47
    if-eqz v10, :cond_0

    .line 48
    .line 49
    check-cast v9, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v9, 0x0

    .line 53
    :goto_0
    if-eqz v9, :cond_1

    .line 54
    .line 55
    iget v9, v9, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v9, 0x0

    .line 59
    :goto_1
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    instance-of v10, v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 64
    .line 65
    if-eqz v10, :cond_2

    .line 66
    .line 67
    check-cast v8, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    const/4 v8, 0x0

    .line 71
    :goto_2
    if-eqz v8, :cond_3

    .line 72
    .line 73
    iget v8, v8, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    const/4 v8, 0x0

    .line 77
    :goto_3
    add-int/2addr v9, v8

    .line 78
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    iget-object v8, v1, Lq8/J3;->l0:Lq8/n1;

    .line 83
    .line 84
    iget-object v9, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    add-int/2addr v9, v7

    .line 91
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    sub-int/2addr v9, v7

    .line 96
    iget-object v7, v1, Lq8/J3;->o0:Lq8/Rd;

    .line 97
    .line 98
    iget-object v7, v7, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 99
    .line 100
    iget-object v10, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 101
    .line 102
    iget-object v12, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 103
    .line 104
    iget-object v13, v1, Lq8/J3;->X:Landroid/view/View;

    .line 105
    .line 106
    iget-object v14, v1, Lq8/J3;->Y:Landroid/view/View;

    .line 107
    .line 108
    iget-object v15, v1, Lq8/J3;->k0:Lcom/google/android/material/card/MaterialCardView;

    .line 109
    .line 110
    iget-object v11, v1, Lq8/J3;->b0:Lcom/google/android/flexbox/FlexboxLayout;

    .line 111
    .line 112
    const/16 v16, 0x0

    .line 113
    .line 114
    iget-object v2, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 115
    .line 116
    const/16 v17, 0x1

    .line 117
    .line 118
    const/16 v3, 0x8

    .line 119
    .line 120
    new-array v3, v3, [Landroid/view/View;

    .line 121
    .line 122
    aput-object v13, v3, v16

    .line 123
    .line 124
    aput-object v14, v3, v17

    .line 125
    .line 126
    aput-object v15, v3, v6

    .line 127
    .line 128
    const/4 v13, 0x3

    .line 129
    aput-object v10, v3, v13

    .line 130
    .line 131
    const/4 v10, 0x4

    .line 132
    aput-object v7, v3, v10

    .line 133
    .line 134
    const/4 v7, 0x5

    .line 135
    aput-object v12, v3, v7

    .line 136
    .line 137
    const/4 v7, 0x6

    .line 138
    aput-object v11, v3, v7

    .line 139
    .line 140
    const/4 v7, 0x7

    .line 141
    aput-object v2, v3, v7

    .line 142
    .line 143
    const/4 v2, 0x0

    .line 144
    new-array v7, v6, [F

    .line 145
    .line 146
    fill-array-data v7, :array_0

    .line 147
    .line 148
    .line 149
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 154
    .line 155
    const-string v10, "ofFloat(...)"

    .line 156
    .line 157
    const-string v11, "getRoot(...)"

    .line 158
    .line 159
    iget-object v12, v1, Lq8/J3;->j0:Landroid/view/View;

    .line 160
    .line 161
    iget-object v13, v1, Lq8/J3;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 162
    .line 163
    iget-object v14, v1, Lq8/J3;->m0:Lq8/t1;

    .line 164
    .line 165
    if-eqz p1, :cond_6

    .line 166
    .line 167
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 168
    .line 169
    const v5, 0x7f0a0884

    .line 170
    .line 171
    .line 172
    invoke-virtual {v13, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    const-string v15, "null cannot be cast to non-null type kotlin.Int"

    .line 177
    .line 178
    invoke-static {v5, v15}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    check-cast v5, Ljava/lang/Integer;

    .line 182
    .line 183
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    filled-new-array {v9, v5}, [I

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-static {v13, v4, v5}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    new-instance v5, Lo7/e0;

    .line 196
    .line 197
    invoke-direct {v5, v3}, Lo7/e0;-><init>([Landroid/view/View;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v7, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 201
    .line 202
    .line 203
    sget-object v3, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 204
    .line 205
    move/from16 v5, v17

    .line 206
    .line 207
    new-array v9, v5, [F

    .line 208
    .line 209
    aput v2, v9, v16

    .line 210
    .line 211
    invoke-static {v8, v3, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 212
    .line 213
    .line 214
    move-result-object v9

    .line 215
    iget-object v13, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 216
    .line 217
    new-array v15, v5, [F

    .line 218
    .line 219
    aput v2, v15, v16

    .line 220
    .line 221
    invoke-static {v13, v3, v15}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    if-eqz v5, :cond_4

    .line 226
    .line 227
    goto :goto_4

    .line 228
    :cond_4
    new-array v5, v6, [F

    .line 229
    .line 230
    fill-array-data v5, :array_1

    .line 231
    .line 232
    .line 233
    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    :goto_4
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    iget-object v6, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 244
    .line 245
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    const/4 v15, 0x1

    .line 249
    invoke-direct {v0, v8, v6, v15}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonCrossFadeAnimation(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    if-eqz v12, :cond_5

    .line 254
    .line 255
    new-array v8, v15, [F

    .line 256
    .line 257
    aput v2, v8, v16

    .line 258
    .line 259
    invoke-static {v12, v3, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 260
    .line 261
    .line 262
    move-result-object v11

    .line 263
    goto/16 :goto_7

    .line 264
    .line 265
    :cond_5
    const/4 v11, 0x0

    .line 266
    goto/16 :goto_7

    .line 267
    .line 268
    :cond_6
    move/from16 v15, v17

    .line 269
    .line 270
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 271
    .line 272
    invoke-virtual {v13}, Landroid/view/View;->getHeight()I

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    filled-new-array {v6, v9}, [I

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    invoke-static {v13, v2, v6}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 281
    .line 282
    .line 283
    move-result-object v2

    .line 284
    new-instance v6, LGf/d;

    .line 285
    .line 286
    invoke-direct {v6, v3, v15}, LGf/d;-><init>(Ljava/lang/Object;I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v7, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 290
    .line 291
    .line 292
    int-to-float v3, v5

    .line 293
    sub-float/2addr v3, v4

    .line 294
    invoke-virtual {v8}, Landroid/view/View;->getY()F

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    sget-object v5, Landroid/view/View;->Y:Landroid/util/Property;

    .line 299
    .line 300
    const/4 v6, 0x2

    .line 301
    new-array v13, v6, [F

    .line 302
    .line 303
    aput v4, v13, v16

    .line 304
    .line 305
    aput v3, v13, v15

    .line 306
    .line 307
    invoke-static {v8, v5, v13}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 308
    .line 309
    .line 310
    move-result-object v13

    .line 311
    move/from16 v17, v15

    .line 312
    .line 313
    iget-object v15, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 314
    .line 315
    move-object/from16 v18, v2

    .line 316
    .line 317
    new-array v2, v6, [F

    .line 318
    .line 319
    aput v4, v2, v16

    .line 320
    .line 321
    aput v3, v2, v17

    .line 322
    .line 323
    invoke-static {v15, v5, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    if-eqz v2, :cond_7

    .line 328
    .line 329
    goto :goto_5

    .line 330
    :cond_7
    new-array v2, v6, [F

    .line 331
    .line 332
    fill-array-data v2, :array_2

    .line 333
    .line 334
    .line 335
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :goto_5
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    iget-object v3, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 346
    .line 347
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    move/from16 v4, v16

    .line 351
    .line 352
    invoke-direct {v0, v8, v3, v4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonCrossFadeAnimation(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;

    .line 353
    .line 354
    .line 355
    move-result-object v6

    .line 356
    if-eqz v12, :cond_8

    .line 357
    .line 358
    invoke-virtual {v12}, Landroid/view/View;->getY()F

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 363
    .line 364
    .line 365
    move-result v8

    .line 366
    sub-int/2addr v9, v8

    .line 367
    int-to-float v8, v9

    .line 368
    const/4 v9, 0x2

    .line 369
    new-array v9, v9, [F

    .line 370
    .line 371
    aput v3, v9, v4

    .line 372
    .line 373
    const/16 v17, 0x1

    .line 374
    .line 375
    aput v8, v9, v17

    .line 376
    .line 377
    invoke-static {v12, v5, v9}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 378
    .line 379
    .line 380
    move-result-object v11

    .line 381
    goto :goto_6

    .line 382
    :cond_8
    const/4 v11, 0x0

    .line 383
    :goto_6
    move-object v5, v2

    .line 384
    move-object v9, v13

    .line 385
    move-object/from16 v4, v18

    .line 386
    .line 387
    :goto_7
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 388
    .line 389
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v2, v4}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-virtual {v3, v7}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    invoke-virtual {v3, v9}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-virtual {v3, v5}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    invoke-virtual {v3, v6}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 409
    .line 410
    .line 411
    move-result-object v3

    .line 412
    if-eqz v11, :cond_9

    .line 413
    .line 414
    invoke-virtual {v3, v11}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 415
    .line 416
    .line 417
    :cond_9
    if-nez p1, :cond_a

    .line 418
    .line 419
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;

    .line 420
    .line 421
    invoke-direct {v3, v1, v9, v5, v11}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$t;-><init>(Lq8/J3;Landroid/animation/ObjectAnimator;Landroid/animation/ValueAnimator;Landroid/animation/ObjectAnimator;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v2, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 425
    .line 426
    .line 427
    :cond_a
    move-wide/from16 v3, p3

    .line 428
    .line 429
    invoke-virtual {v2, v3, v4}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 430
    .line 431
    .line 432
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEADER_ANIMATION_INTERPOLATOR:Landroid/view/animation/PathInterpolator;

    .line 433
    .line 434
    invoke-virtual {v2, v1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 435
    .line 436
    .line 437
    const/4 v15, 0x1

    .line 438
    iput-boolean v15, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderAnimating:Z

    .line 439
    .line 440
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 441
    .line 442
    .line 443
    return-object v2

    .line 444
    nop

    .line 445
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    :array_1
    .array-data 4
        0x0
        0x0
    .end array-data

    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    :array_2
    .array-data 4
        0x0
        0x0
    .end array-data
.end method

.method public static synthetic animateNonUberHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZLq8/J3;JILjava/lang/Object;)Landroid/animation/Animator;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-wide/16 p3, 0xfa

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateNonUberHeader(ZLq8/J3;J)Landroid/animation/Animator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final animateNonUberHeader$lambda$163([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_1

    .line 9
    .line 10
    aget-object v2, p0, v1

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 19
    .line 20
    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-void
.end method

.method private static final animateNonUberHeader$lambda$168([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    int-to-float v0, v0

    .line 8
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    sub-float/2addr v0, p1

    .line 13
    array-length p1, p0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, p1, :cond_1

    .line 16
    .line 17
    aget-object v2, p0, v1

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 22
    .line 23
    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method

.method private final animateSearchWidgetIcon(Landroid/widget/ImageView;Z)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const p2, 0x7f0804da

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const p2, 0x7f0804d9

    .line 12
    .line 13
    .line 14
    :goto_0
    instance-of v0, p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    move-object v0, p0

    .line 19
    check-cast v0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/graphics/drawable/AnimatedVectorDrawable;->start()V

    .line 22
    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$u;

    .line 25
    .line 26
    check-cast p0, Landroid/graphics/drawable/AnimatedVectorDrawable;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$u;-><init>(Landroid/graphics/drawable/AnimatedVectorDrawable;Landroid/widget/ImageView;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/AnimatedVectorDrawable;->registerAnimationCallback(Landroid/graphics/drawable/Animatable2$AnimationCallback;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    instance-of v0, p0, Lw5/d;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    move-object v0, p0

    .line 40
    check-cast v0, Lw5/d;

    .line 41
    .line 42
    invoke-virtual {v0}, Lw5/d;->start()V

    .line 43
    .line 44
    .line 45
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;

    .line 46
    .line 47
    check-cast p0, Lw5/d;

    .line 48
    .line 49
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$v;-><init>(Lw5/d;Landroid/widget/ImageView;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lw5/d;->b(Lw5/c;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method private final animateUberHeader(ZLq8/M3;J)Landroid/animation/Animator;
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v9, 0x2

    .line 6
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 7
    .line 8
    invoke-interface {v12}, Lo7/A;->i()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v12

    .line 12
    if-eqz v12, :cond_b

    .line 13
    .line 14
    iget-object v14, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 15
    .line 16
    invoke-static {v14}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 17
    .line 18
    .line 19
    move-result v14

    .line 20
    const v15, 0x7f0a0281

    .line 21
    .line 22
    .line 23
    invoke-virtual {v12, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v15

    .line 27
    invoke-virtual {v15}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v16

    .line 31
    sub-int v16, v14, v16

    .line 32
    .line 33
    const/16 v17, 0x8

    .line 34
    .line 35
    div-int/lit8 v2, v16, 0x2

    .line 36
    .line 37
    invoke-virtual {v12}, Landroid/view/View;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result v16

    .line 41
    const/16 v18, 0x7

    .line 42
    .line 43
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const/16 v19, 0x6

    .line 48
    .line 49
    instance-of v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 50
    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v3, 0x0

    .line 57
    :goto_0
    if-eqz v3, :cond_1

    .line 58
    .line 59
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const/4 v3, 0x0

    .line 63
    :goto_1
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const/16 v20, 0x5

    .line 68
    .line 69
    instance-of v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 70
    .line 71
    if-eqz v5, :cond_2

    .line 72
    .line 73
    check-cast v4, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/4 v4, 0x0

    .line 77
    :goto_2
    if-eqz v4, :cond_3

    .line 78
    .line 79
    iget v4, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_3
    const/4 v4, 0x0

    .line 83
    :goto_3
    add-int/2addr v3, v4

    .line 84
    add-int v3, v3, v16

    .line 85
    .line 86
    sub-int/2addr v3, v14

    .line 87
    add-int/2addr v3, v2

    .line 88
    iget-object v4, v1, Lq8/M3;->n0:Lq8/n1;

    .line 89
    .line 90
    iget-object v4, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    add-int/2addr v4, v3

    .line 97
    iget-object v5, v1, Lq8/M3;->n0:Lq8/n1;

    .line 98
    .line 99
    const/16 v16, 0x4

    .line 100
    .line 101
    iget-object v6, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 102
    .line 103
    const/16 v21, 0x3

    .line 104
    .line 105
    const-string v7, "getRoot(...)"

    .line 106
    .line 107
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    const/16 v22, 0x0

    .line 115
    .line 116
    instance-of v13, v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 117
    .line 118
    if-eqz v13, :cond_4

    .line 119
    .line 120
    check-cast v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_4
    move-object/from16 v6, v22

    .line 124
    .line 125
    :goto_4
    if-eqz v6, :cond_5

    .line 126
    .line 127
    iget v6, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_5
    const/4 v6, 0x0

    .line 131
    :goto_5
    add-int/2addr v4, v6

    .line 132
    const v6, 0x7f0a0885

    .line 133
    .line 134
    .line 135
    invoke-virtual {v12, v6}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v13

    .line 139
    if-nez v13, :cond_7

    .line 140
    .line 141
    invoke-virtual {v12}, Landroid/view/View;->getPaddingLeft()I

    .line 142
    .line 143
    .line 144
    move-result v13

    .line 145
    const/16 v23, 0x0

    .line 146
    .line 147
    invoke-virtual {v12}, Landroid/view/View;->getPaddingTop()I

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    const/16 v24, 0x1

    .line 152
    .line 153
    invoke-virtual {v12}, Landroid/view/View;->getPaddingRight()I

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    invoke-virtual {v12, v13, v11, v10, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    if-eqz v10, :cond_6

    .line 165
    .line 166
    check-cast v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 167
    .line 168
    iget v11, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 169
    .line 170
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    invoke-virtual {v12, v6, v11}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    iget v6, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 178
    .line 179
    sub-int/2addr v6, v2

    .line 180
    iput v6, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 181
    .line 182
    invoke-virtual {v12, v10}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 183
    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 187
    .line 188
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 189
    .line 190
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v0

    .line 194
    :cond_7
    const/16 v23, 0x0

    .line 195
    .line 196
    const/16 v24, 0x1

    .line 197
    .line 198
    :goto_6
    iget-object v6, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    iget-object v10, v1, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 201
    .line 202
    iget-object v11, v1, Lq8/M3;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 203
    .line 204
    iget-object v13, v1, Lq8/M3;->m0:Landroid/view/TextureView;

    .line 205
    .line 206
    move/from16 v25, v9

    .line 207
    .line 208
    iget-object v9, v1, Lq8/M3;->i0:Landroid/view/View;

    .line 209
    .line 210
    iget-object v8, v1, Lq8/M3;->j0:Landroid/view/View;

    .line 211
    .line 212
    move-object/from16 v26, v6

    .line 213
    .line 214
    iget-object v6, v1, Lq8/M3;->l0:Landroid/view/View;

    .line 215
    .line 216
    move-object/from16 v27, v6

    .line 217
    .line 218
    iget-object v6, v1, Lq8/M3;->Z:Lcom/google/android/flexbox/FlexboxLayout;

    .line 219
    .line 220
    move-object/from16 v28, v6

    .line 221
    .line 222
    iget-object v6, v1, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 223
    .line 224
    move-object/from16 v29, v6

    .line 225
    .line 226
    move-object/from16 v30, v8

    .line 227
    .line 228
    const/16 v6, 0x9

    .line 229
    .line 230
    new-array v8, v6, [Landroid/view/View;

    .line 231
    .line 232
    aput-object v11, v8, v23

    .line 233
    .line 234
    aput-object v13, v8, v24

    .line 235
    .line 236
    aput-object v9, v8, v25

    .line 237
    .line 238
    aput-object v30, v8, v21

    .line 239
    .line 240
    aput-object v27, v8, v16

    .line 241
    .line 242
    aput-object v26, v8, v20

    .line 243
    .line 244
    aput-object v10, v8, v19

    .line 245
    .line 246
    aput-object v28, v8, v18

    .line 247
    .line 248
    aput-object v29, v8, v17

    .line 249
    .line 250
    move/from16 v9, v25

    .line 251
    .line 252
    new-array v10, v9, [F

    .line 253
    .line 254
    fill-array-data v10, :array_0

    .line 255
    .line 256
    .line 257
    invoke-static {v10}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 262
    .line 263
    .line 264
    move-result v10

    .line 265
    invoke-static {v10}, Lm7/f$b$a;->a(Z)Lm7/f$b;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    move/from16 v11, v24

    .line 270
    .line 271
    int-to-float v13, v11

    .line 272
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 273
    .line 274
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 275
    .line 276
    .line 277
    move-result-object v26

    .line 278
    const/16 v27, 0x0

    .line 279
    .line 280
    invoke-virtual/range {v26 .. v26}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 281
    .line 282
    .line 283
    move-result-object v6

    .line 284
    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    .line 285
    .line 286
    mul-float/2addr v13, v6

    .line 287
    float-to-int v6, v13

    .line 288
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 289
    .line 290
    .line 291
    move-result-object v11

    .line 292
    const v13, 0x7f060080

    .line 293
    .line 294
    .line 295
    invoke-virtual {v11, v13}, Landroid/content/Context;->getColor(I)I

    .line 296
    .line 297
    .line 298
    move-result v11

    .line 299
    invoke-virtual {v15}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 300
    .line 301
    .line 302
    move-result-object v13

    .line 303
    instance-of v15, v13, Landroid/graphics/drawable/GradientDrawable;

    .line 304
    .line 305
    if-eqz v15, :cond_8

    .line 306
    .line 307
    check-cast v13, Landroid/graphics/drawable/GradientDrawable;

    .line 308
    .line 309
    goto :goto_7

    .line 310
    :cond_8
    move-object/from16 v13, v22

    .line 311
    .line 312
    :goto_7
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getColorScheme()Lm7/f;

    .line 313
    .line 314
    .line 315
    move-result-object v15

    .line 316
    invoke-virtual {v15}, Lm7/c;->c()Lm7/d$a;

    .line 317
    .line 318
    .line 319
    move-result-object v15

    .line 320
    move/from16 v26, v11

    .line 321
    .line 322
    const v11, 0x7f0a0676

    .line 323
    .line 324
    .line 325
    invoke-virtual {v12, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 326
    .line 327
    .line 328
    move-result-object v11

    .line 329
    check-cast v11, Landroid/widget/ImageView;

    .line 330
    .line 331
    iget-object v5, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 332
    .line 333
    iget v15, v15, Lm7/d$a;->b:I

    .line 334
    .line 335
    const/16 v22, -0x1

    .line 336
    .line 337
    move/from16 v28, v15

    .line 338
    .line 339
    iget-object v15, v1, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 340
    .line 341
    move/from16 v29, v14

    .line 342
    .line 343
    iget-object v14, v1, Lq8/M3;->o0:Lq8/t1;

    .line 344
    .line 345
    iget v1, v10, Lm7/f$b;->a:I

    .line 346
    .line 347
    if-eqz p1, :cond_9

    .line 348
    .line 349
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 350
    .line 351
    const v3, 0x7f0a0884

    .line 352
    .line 353
    .line 354
    invoke-virtual {v15, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    move/from16 v30, v1

    .line 359
    .line 360
    const-string v1, "null cannot be cast to non-null type kotlin.Int"

    .line 361
    .line 362
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    check-cast v3, Ljava/lang/Integer;

    .line 366
    .line 367
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 368
    .line 369
    .line 370
    move-result v1

    .line 371
    filled-new-array {v4, v1}, [I

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    invoke-static {v15, v2, v1}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    new-instance v2, Lo7/f0;

    .line 380
    .line 381
    invoke-direct {v2, v8}, Lo7/f0;-><init>([Landroid/view/View;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v9, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 385
    .line 386
    .line 387
    sget-object v2, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 388
    .line 389
    const/4 v3, 0x1

    .line 390
    new-array v4, v3, [F

    .line 391
    .line 392
    aput v27, v4, v23

    .line 393
    .line 394
    invoke-static {v5, v2, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    iget-object v8, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 399
    .line 400
    new-array v15, v3, [F

    .line 401
    .line 402
    aput v27, v15, v23

    .line 403
    .line 404
    invoke-static {v8, v2, v15}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 405
    .line 406
    .line 407
    move-result-object v8

    .line 408
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    iget-object v14, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 412
    .line 413
    invoke-static {v14, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    invoke-direct {v0, v5, v14, v3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonCrossFadeAnimation(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;

    .line 417
    .line 418
    .line 419
    move-result-object v5

    .line 420
    new-instance v3, Landroid/animation/ArgbEvaluator;

    .line 421
    .line 422
    invoke-direct {v3}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 423
    .line 424
    .line 425
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 426
    .line 427
    .line 428
    move-result-object v7

    .line 429
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 430
    .line 431
    .line 432
    move-result-object v14

    .line 433
    filled-new-array {v7, v14}, [Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    invoke-static {v3, v7}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    new-instance v7, Lo7/g0;

    .line 442
    .line 443
    invoke-direct {v7, v13}, Lo7/g0;-><init>(Landroid/graphics/drawable/GradientDrawable;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v3, v7}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 447
    .line 448
    .line 449
    move/from16 v7, v23

    .line 450
    .line 451
    filled-new-array {v6, v7}, [I

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 456
    .line 457
    .line 458
    move-result-object v6

    .line 459
    new-instance v7, Lo7/h0;

    .line 460
    .line 461
    invoke-direct {v7, v13, v10}, Lo7/h0;-><init>(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v6, v7}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 465
    .line 466
    .line 467
    new-instance v7, Landroid/animation/ArgbEvaluator;

    .line 468
    .line 469
    invoke-direct {v7}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 470
    .line 471
    .line 472
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 473
    .line 474
    .line 475
    move-result-object v10

    .line 476
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 477
    .line 478
    .line 479
    move-result-object v13

    .line 480
    filled-new-array {v10, v13}, [Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v10

    .line 484
    invoke-static {v7, v10}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 485
    .line 486
    .line 487
    move-result-object v7

    .line 488
    new-instance v10, Lo7/i0;

    .line 489
    .line 490
    invoke-direct {v10, v11}, Lo7/i0;-><init>(Landroid/widget/ImageView;)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v7, v10}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 494
    .line 495
    .line 496
    const/4 v11, 0x1

    .line 497
    new-array v10, v11, [F

    .line 498
    .line 499
    const/16 v23, 0x0

    .line 500
    .line 501
    aput v27, v10, v23

    .line 502
    .line 503
    invoke-static {v12, v2, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    const/4 v12, 0x2

    .line 508
    const/16 v23, 0x0

    .line 509
    .line 510
    const/16 v24, 0x1

    .line 511
    .line 512
    goto/16 :goto_8

    .line 513
    .line 514
    :cond_9
    move/from16 v30, v1

    .line 515
    .line 516
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 517
    .line 518
    move-object/from16 v31, v12

    .line 519
    .line 520
    invoke-virtual {v15}, Landroid/view/View;->getHeight()I

    .line 521
    .line 522
    .line 523
    move-result v12

    .line 524
    filled-new-array {v12, v4}, [I

    .line 525
    .line 526
    .line 527
    move-result-object v4

    .line 528
    invoke-static {v15, v1, v4}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    new-instance v4, Lo7/j0;

    .line 533
    .line 534
    invoke-direct {v4, v8}, Lo7/j0;-><init>([Landroid/view/View;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v9, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v5}, Landroid/view/View;->getY()F

    .line 541
    .line 542
    .line 543
    move-result v4

    .line 544
    sget-object v8, Landroid/view/View;->Y:Landroid/util/Property;

    .line 545
    .line 546
    int-to-float v3, v3

    .line 547
    const/4 v12, 0x2

    .line 548
    new-array v15, v12, [F

    .line 549
    .line 550
    const/4 v12, 0x0

    .line 551
    aput v4, v15, v12

    .line 552
    .line 553
    const/16 v24, 0x1

    .line 554
    .line 555
    aput v3, v15, v24

    .line 556
    .line 557
    invoke-static {v5, v8, v15}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 558
    .line 559
    .line 560
    move-result-object v15

    .line 561
    move/from16 v23, v12

    .line 562
    .line 563
    iget-object v12, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 564
    .line 565
    move-object/from16 v32, v1

    .line 566
    .line 567
    move/from16 v33, v3

    .line 568
    .line 569
    const/4 v1, 0x2

    .line 570
    new-array v3, v1, [F

    .line 571
    .line 572
    aput v4, v3, v23

    .line 573
    .line 574
    aput v33, v3, v24

    .line 575
    .line 576
    invoke-static {v12, v8, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 577
    .line 578
    .line 579
    move-result-object v8

    .line 580
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    iget-object v1, v14, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 584
    .line 585
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    move/from16 v12, v23

    .line 589
    .line 590
    invoke-direct {v0, v5, v1, v12}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createPlaybackButtonCrossFadeAnimation(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;

    .line 591
    .line 592
    .line 593
    move-result-object v5

    .line 594
    new-instance v1, Landroid/animation/ArgbEvaluator;

    .line 595
    .line 596
    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 597
    .line 598
    .line 599
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 604
    .line 605
    .line 606
    move-result-object v4

    .line 607
    filled-new-array {v3, v4}, [Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v3

    .line 611
    invoke-static {v1, v3}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 612
    .line 613
    .line 614
    move-result-object v3

    .line 615
    new-instance v1, Lo7/k0;

    .line 616
    .line 617
    invoke-direct {v1, v13, v10}, Lo7/k0;-><init>(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v3, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 621
    .line 622
    .line 623
    filled-new-array {v12, v6}, [I

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 628
    .line 629
    .line 630
    move-result-object v6

    .line 631
    new-instance v1, Lo7/l0;

    .line 632
    .line 633
    invoke-direct {v1, v13, v10}, Lo7/l0;-><init>(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v6, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 637
    .line 638
    .line 639
    new-instance v1, Landroid/animation/ArgbEvaluator;

    .line 640
    .line 641
    invoke-direct {v1}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 642
    .line 643
    .line 644
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 645
    .line 646
    .line 647
    move-result-object v4

    .line 648
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 649
    .line 650
    .line 651
    move-result-object v7

    .line 652
    filled-new-array {v4, v7}, [Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v4

    .line 656
    invoke-static {v1, v4}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 657
    .line 658
    .line 659
    move-result-object v7

    .line 660
    new-instance v1, Lo7/m0;

    .line 661
    .line 662
    invoke-direct {v1, v11}, Lo7/m0;-><init>(Landroid/widget/ImageView;)V

    .line 663
    .line 664
    .line 665
    invoke-virtual {v7, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 666
    .line 667
    .line 668
    sget-object v1, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 669
    .line 670
    int-to-float v2, v2

    .line 671
    move/from16 v4, v29

    .line 672
    .line 673
    int-to-float v4, v4

    .line 674
    sub-float/2addr v2, v4

    .line 675
    const/4 v12, 0x2

    .line 676
    new-array v4, v12, [F

    .line 677
    .line 678
    const/16 v23, 0x0

    .line 679
    .line 680
    aput v27, v4, v23

    .line 681
    .line 682
    const/16 v24, 0x1

    .line 683
    .line 684
    aput v2, v4, v24

    .line 685
    .line 686
    move-object/from16 v2, v31

    .line 687
    .line 688
    invoke-static {v2, v1, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 689
    .line 690
    .line 691
    move-result-object v2

    .line 692
    move-object v4, v15

    .line 693
    move-object/from16 v1, v32

    .line 694
    .line 695
    :goto_8
    new-instance v10, Landroid/animation/AnimatorSet;

    .line 696
    .line 697
    invoke-direct {v10}, Landroid/animation/AnimatorSet;-><init>()V

    .line 698
    .line 699
    .line 700
    const/16 v11, 0x9

    .line 701
    .line 702
    new-array v11, v11, [Landroid/animation/Animator;

    .line 703
    .line 704
    aput-object v1, v11, v23

    .line 705
    .line 706
    aput-object v9, v11, v24

    .line 707
    .line 708
    aput-object v4, v11, v12

    .line 709
    .line 710
    aput-object v8, v11, v21

    .line 711
    .line 712
    aput-object v5, v11, v16

    .line 713
    .line 714
    aput-object v3, v11, v20

    .line 715
    .line 716
    aput-object v6, v11, v19

    .line 717
    .line 718
    aput-object v7, v11, v18

    .line 719
    .line 720
    aput-object v2, v11, v17

    .line 721
    .line 722
    invoke-virtual {v10, v11}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 723
    .line 724
    .line 725
    if-nez p1, :cond_a

    .line 726
    .line 727
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;

    .line 728
    .line 729
    move-object/from16 v2, p2

    .line 730
    .line 731
    invoke-direct {v1, v2, v4, v8}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$x;-><init>(Lq8/M3;Landroid/animation/ObjectAnimator;Landroid/animation/ObjectAnimator;)V

    .line 732
    .line 733
    .line 734
    invoke-virtual {v10, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 735
    .line 736
    .line 737
    :cond_a
    move-wide/from16 v1, p3

    .line 738
    .line 739
    invoke-virtual {v10, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 740
    .line 741
    .line 742
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEADER_ANIMATION_INTERPOLATOR:Landroid/view/animation/PathInterpolator;

    .line 743
    .line 744
    invoke-virtual {v10, v1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 745
    .line 746
    .line 747
    const/4 v11, 0x1

    .line 748
    iput-boolean v11, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderAnimating:Z

    .line 749
    .line 750
    invoke-virtual {v10}, Landroid/animation/AnimatorSet;->start()V

    .line 751
    .line 752
    .line 753
    return-object v10

    .line 754
    :cond_b
    const/16 v22, 0x0

    .line 755
    .line 756
    return-object v22

    .line 757
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static synthetic animateUberHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZLq8/M3;JILjava/lang/Object;)Landroid/animation/Animator;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-wide/16 p3, 0xfa

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader(ZLq8/M3;J)Landroid/animation/Animator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final animateUberHeader$lambda$199$lambda$178([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    aget-object v2, p0, v1

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$181$lambda$180(Landroid/graphics/drawable/GradientDrawable;Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    const-string v0, "animator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Ljava/lang/Integer;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v2

    .line 19
    :goto_0
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const v0, 0x3f7d70a4    # 0.99f

    .line 35
    .line 36
    .line 37
    cmpl-float p1, p1, v0

    .line 38
    .line 39
    if-ltz p1, :cond_2

    .line 40
    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, v2}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$183$lambda$182(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    const-string v0, "animator"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p2, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    iget p1, p1, Lm7/f$b;->b:I

    .line 24
    .line 25
    invoke-virtual {p0, p2, p1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$186$lambda$185(Landroid/widget/ImageView;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    const-string v0, "animator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of v0, p1, Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$188([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    int-to-float v0, v0

    .line 8
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    sub-float/2addr v0, p1

    .line 13
    array-length p1, p0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, p1, :cond_0

    .line 16
    .line 17
    aget-object v2, p0, v1

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$191$lambda$190(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "animator"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Ljava/lang/Integer;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    const v0, 0x3c23d70a    # 0.01f

    .line 34
    .line 35
    .line 36
    cmpl-float p2, p2, v0

    .line 37
    .line 38
    if-ltz p2, :cond_2

    .line 39
    .line 40
    if-eqz p0, :cond_2

    .line 41
    .line 42
    new-instance p2, Landroid/graphics/PorterDuffColorFilter;

    .line 43
    .line 44
    iget v0, p1, Lm7/f$b;->a:I

    .line 45
    .line 46
    iget-object p1, p1, Lm7/f$b;->c:Landroid/graphics/PorterDuff$Mode;

    .line 47
    .line 48
    invoke-direct {p2, v0, p1}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p2}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$193$lambda$192(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    const-string v0, "animator"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p2, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    iget p1, p1, Lm7/f$b;->b:I

    .line 24
    .line 25
    invoke-virtual {p0, p2, p1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private static final animateUberHeader$lambda$199$lambda$196$lambda$195(Landroid/widget/ImageView;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    const-string v0, "animator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of v0, p1, Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b0(Lkotlin/jvm/internal/F;ZLcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader$lambda$159(Lkotlin/jvm/internal/F;ZLcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final centerViewInRemainingScreenSpace(Landroid/view/View;)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [I

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    aget v1, v1, v2

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 11
    .line 12
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$y;

    .line 13
    .line 14
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$y;-><init>(Le/i;)V

    .line 15
    .line 16
    .line 17
    new-instance v4, Landroidx/lifecycle/d0;

    .line 18
    .line 19
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 20
    .line 21
    const-class v6, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 22
    .line 23
    invoke-virtual {v5, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$z;

    .line 28
    .line 29
    invoke-direct {v6, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$z;-><init>(Le/i;)V

    .line 30
    .line 31
    .line 32
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$A;

    .line 33
    .line 34
    invoke-direct {v7, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$A;-><init>(Le/i;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v4, v5, v6, v3, v7}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const v3, 0x7f050007

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x0

    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->centerViewInRemainingScreenSpace$lambda$105(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v5}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Ljava/lang/Integer;

    .line 69
    .line 70
    if-eqz v5, :cond_0

    .line 71
    .line 72
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    move v5, v3

    .line 78
    :goto_0
    if-eqz v2, :cond_1

    .line 79
    .line 80
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->centerViewInRemainingScreenSpace$lambda$105(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Ljava/lang/Integer;

    .line 93
    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    move v2, v3

    .line 102
    :goto_1
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 103
    .line 104
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    iget v6, v6, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 113
    .line 114
    add-int/2addr v6, v5

    .line 115
    add-int/2addr v6, v2

    .line 116
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->centerViewInRemainingScreenSpace$lambda$105(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v5}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Ljava/lang/Integer;

    .line 129
    .line 130
    if-eqz v5, :cond_2

    .line 131
    .line 132
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    goto :goto_2

    .line 137
    :cond_2
    move v5, v3

    .line 138
    :goto_2
    add-int/2addr v2, v5

    .line 139
    invoke-static {v4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->centerViewInRemainingScreenSpace$lambda$105(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    invoke-virtual {v4}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    check-cast v4, Ljava/lang/Integer;

    .line 152
    .line 153
    if-eqz v4, :cond_3

    .line 154
    .line 155
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    :cond_3
    add-int/2addr v2, v3

    .line 160
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 161
    .line 162
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    const v4, 0x7f0701a6

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    if-eqz v4, :cond_5

    .line 178
    .line 179
    sub-int/2addr v6, v1

    .line 180
    sub-int/2addr v6, v3

    .line 181
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->softKeyboardVisibleHeight:I

    .line 182
    .line 183
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    sub-int/2addr v6, v1

    .line 188
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-le v6, v1, :cond_4

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 203
    .line 204
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    const v2, 0x7f0705ab

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    mul-int/2addr p0, v0

    .line 216
    add-int v6, p0, v1

    .line 217
    .line 218
    :goto_3
    iput v6, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 219
    .line 220
    invoke-virtual {p1, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_5
    new-instance p0, Ljava/lang/NullPointerException;

    .line 225
    .line 226
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 227
    .line 228
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw p0
.end method

.method private static final centerViewInRemainingScreenSpace$lambda$105(Lai/k;)Lcom/apple/android/music/common/MainActivityViewModel;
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

.method private final checkPendingRestoreHeader(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;",
            "Landroidx/databinding/ViewDataBinding;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mPendingRestorePropertiesHeader:Lkotlin/Pair;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mPendingRestorePropertiesHeader:Lkotlin/Pair;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-wide v2, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 20
    .line 21
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    cmp-long p1, v2, v4

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const-wide/16 v1, 0x1

    .line 36
    .line 37
    invoke-virtual {p0, v0, v1, v2, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;

    .line 38
    .line 39
    .line 40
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
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mMotionMgrRegistry:LY7/b;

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
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$B;

    .line 103
    .line 104
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$B;-><init>(Landroid/view/TextureView;LY7/d;)V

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

.method private final createArtworkRecipeCover(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p2, :cond_2

    .line 5
    .line 6
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    const-string v3, "tracks"

    .line 13
    .line 14
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v2, v1

    .line 36
    :goto_0
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-static {v2}, Ln7/a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    :goto_1
    move-object v6, v2

    .line 43
    goto :goto_6

    .line 44
    :cond_1
    move-object v6, v1

    .line 45
    goto :goto_6

    .line 46
    :cond_2
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/model/ColorInfo;->getColor1()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move-object v2, v1

    .line 58
    :goto_2
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-eqz v3, :cond_4

    .line 63
    .line 64
    invoke-virtual {v3}, Lcom/apple/android/music/model/ColorInfo;->getColor2()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    move-object v3, v1

    .line 70
    :goto_3
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    if-eqz v4, :cond_5

    .line 75
    .line 76
    invoke-virtual {v4}, Lcom/apple/android/music/model/ColorInfo;->getColor3()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    goto :goto_4

    .line 81
    :cond_5
    move-object v4, v1

    .line 82
    :goto_4
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    if-eqz v5, :cond_6

    .line 87
    .line 88
    invoke-virtual {v5}, Lcom/apple/android/music/model/ColorInfo;->getColor4()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    goto :goto_5

    .line 93
    :cond_6
    move-object v5, v1

    .line 94
    :goto_5
    filled-new-array {v2, v3, v4, v5}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v2}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v2}, Lbi/v;->Z(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    goto :goto_1

    .line 107
    :goto_6
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->recipeCoverBitmapCreationJob:LNj/r0;

    .line 108
    .line 109
    if-eqz v2, :cond_7

    .line 110
    .line 111
    invoke-interface {v2}, LNj/r0;->z()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_7

    .line 116
    .line 117
    goto/16 :goto_8

    .line 118
    .line 119
    :cond_7
    if-eqz v6, :cond_c

    .line 120
    .line 121
    new-instance v11, Lfc/d;

    .line 122
    .line 123
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 124
    .line 125
    const/4 v3, 0x6

    .line 126
    const/4 v14, 0x0

    .line 127
    invoke-direct {v11, v2, v1, v3, v14}, Lfc/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v11, v6}, Lfc/d;->setIncomingColors(Ljava/util/List;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz v2, :cond_8

    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    move-object v4, v2

    .line 144
    goto :goto_7

    .line 145
    :cond_8
    move-object v4, v1

    .line 146
    :goto_7
    sget-object v2, Ln7/a$b;->EXPRESSION_9:Ln7/a$b;

    .line 147
    .line 148
    invoke-virtual {v2}, Ln7/a$b;->a()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    new-instance v3, Ln7/a$a;

    .line 153
    .line 154
    const/4 v2, -0x1

    .line 155
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    const/4 v10, 0x0

    .line 160
    const/4 v12, 0x0

    .line 161
    const/4 v8, 0x0

    .line 162
    const/4 v9, 0x0

    .line 163
    const/16 v13, 0x370

    .line 164
    .line 165
    invoke-direct/range {v3 .. v13}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    .line 166
    .line 167
    .line 168
    const/4 v2, 0x3

    .line 169
    const/4 v4, 0x1

    .line 170
    if-nez p2, :cond_9

    .line 171
    .line 172
    new-instance v15, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 173
    .line 174
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v17

    .line 178
    new-instance v5, Lcom/apple/android/music/model/ColorInfo;

    .line 179
    .line 180
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    check-cast v8, Ljava/lang/String;

    .line 185
    .line 186
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    check-cast v9, Ljava/lang/String;

    .line 191
    .line 192
    const/4 v10, 0x2

    .line 193
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v10

    .line 197
    check-cast v10, Ljava/lang/String;

    .line 198
    .line 199
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    check-cast v6, Ljava/lang/String;

    .line 204
    .line 205
    invoke-direct {v5, v8, v9, v10, v6}, Lcom/apple/android/music/model/ColorInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    const v6, 0xffffff

    .line 209
    .line 210
    .line 211
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    invoke-static {v6, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    const-string v8, "#%06X"

    .line 224
    .line 225
    invoke-static {v8, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v19

    .line 229
    const/16 v21, 0x0

    .line 230
    .line 231
    const/16 v16, 0x0

    .line 232
    .line 233
    const/16 v20, 0x1

    .line 234
    .line 235
    move-object/from16 v18, v5

    .line 236
    .line 237
    invoke-direct/range {v15 .. v21}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 238
    .line 239
    .line 240
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 241
    .line 242
    invoke-interface {v5, v15}, Lo7/A;->l(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v15}, Lcom/apple/android/music/model/CoverArtworkRecipe;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    :cond_9
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 249
    .line 250
    invoke-static {v5}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    sget-object v6, Landroidx/databinding/g;->b:Lq8/W2;

    .line 255
    .line 256
    const v8, 0x7f0d01e7

    .line 257
    .line 258
    .line 259
    invoke-static {v5, v8, v1, v14, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    check-cast v5, Lq8/E2;

    .line 264
    .line 265
    iget-object v6, v5, Lq8/E2;->b0:Landroidx/compose/ui/platform/ComposeView;

    .line 266
    .line 267
    sget-object v8, Lp1/i1$a;->a:Lp1/i1$a;

    .line 268
    .line 269
    invoke-virtual {v6, v8}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 270
    .line 271
    .line 272
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$D;

    .line 273
    .line 274
    invoke-direct {v8, v3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$D;-><init>(Ln7/a$a;)V

    .line 275
    .line 276
    .line 277
    new-instance v9, LH0/h;

    .line 278
    .line 279
    const v10, -0x384a1259

    .line 280
    .line 281
    .line 282
    invoke-direct {v9, v10, v8, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v6, v9}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 286
    .line 287
    .line 288
    iget-object v6, v5, Lq8/E2;->b0:Landroidx/compose/ui/platform/ComposeView;

    .line 289
    .line 290
    invoke-virtual {v6, v14}, Landroid/view/View;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v5, v7}, Lq8/E2;->r0(Ljava/lang/Integer;)V

    .line 294
    .line 295
    .line 296
    iget-object v3, v3, Ln7/a$a;->a:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v5, v3}, Lq8/E2;->setTitle(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v5}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 302
    .line 303
    .line 304
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 305
    .line 306
    invoke-interface {v3}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    invoke-static {v3}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;

    .line 315
    .line 316
    invoke-direct {v6, v11, v5, v0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$C;-><init>(Lfc/d;Lq8/E2;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lkotlin/coroutines/Continuation;)V

    .line 317
    .line 318
    .line 319
    invoke-static {v3, v1, v1, v6, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    iput-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->recipeCoverBitmapCreationJob:LNj/r0;

    .line 324
    .line 325
    const/4 v2, 0x0

    .line 326
    iget-object v3, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 327
    .line 328
    invoke-virtual {v3, v2}, Landroid/view/View;->setAlpha(F)V

    .line 329
    .line 330
    .line 331
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 332
    .line 333
    invoke-interface {v0}, Lo7/A;->getRoot()Landroid/view/View;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    instance-of v2, v0, Landroid/view/ViewGroup;

    .line 338
    .line 339
    if-eqz v2, :cond_a

    .line 340
    .line 341
    move-object v1, v0

    .line 342
    check-cast v1, Landroid/view/ViewGroup;

    .line 343
    .line 344
    :cond_a
    if-eqz v1, :cond_b

    .line 345
    .line 346
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 347
    .line 348
    .line 349
    :cond_b
    invoke-virtual {v11, v4}, Lfc/d;->j(Z)V

    .line 350
    .line 351
    .line 352
    :cond_c
    :goto_8
    return-void
.end method

.method public static synthetic createArtworkRecipeCover$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;ILjava/lang/Object;)V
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
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createArtworkRecipeCover(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final createPlaybackButtonClickListener(Z)Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    new-instance v0, Lo7/W;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lo7/W;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final createPlaybackButtonClickListener$lambda$205(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZLandroid/view/View;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->hasNoSearchResults:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 10
    .line 11
    invoke-interface {v1}, Lo7/A;->getSearchResultItems()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-boolean v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 16
    .line 17
    if-eqz v2, :cond_6

    .line 18
    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Ljava/util/Collection;

    .line 21
    .line 22
    if-eqz v2, :cond_6

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 33
    .line 34
    invoke-static/range {p2 .. p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v0, 0x0

    .line 45
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string v4, "item"

    .line 49
    .line 50
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    const v5, 0x7f0a01a8

    .line 58
    .line 59
    .line 60
    const-string v6, "getContext(...)"

    .line 61
    .line 62
    const/4 v7, 0x0

    .line 63
    if-eq v4, v5, :cond_5

    .line 64
    .line 65
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    const v5, 0x7f0a01ab

    .line 70
    .line 71
    .line 72
    if-eq v4, v5, :cond_5

    .line 73
    .line 74
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    const v5, 0x7f0a01a9

    .line 79
    .line 80
    .line 81
    if-ne v4, v5, :cond_3

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    const v5, 0x7f0a01ad

    .line 89
    .line 90
    .line 91
    if-eq v4, v5, :cond_4

    .line 92
    .line 93
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    const v5, 0x7f0a01af

    .line 98
    .line 99
    .line 100
    if-eq v4, v5, :cond_4

    .line 101
    .line 102
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    const v5, 0x7f0a01ae

    .line 107
    .line 108
    .line 109
    if-ne v4, v5, :cond_7

    .line 110
    .line 111
    :cond_4
    new-instance v8, Lp7/a;

    .line 112
    .line 113
    check-cast v1, Ljava/util/Collection;

    .line 114
    .line 115
    new-array v4, v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    invoke-interface {v1, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    invoke-direct {v8, v1, v3, v0}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v8, v7}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 131
    .line 132
    .line 133
    move-result-object v12

    .line 134
    invoke-static {v12, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    new-array v15, v7, [Landroid/util/Pair;

    .line 138
    .line 139
    const/4 v13, 0x0

    .line 140
    const/16 v17, 0x100

    .line 141
    .line 142
    const/4 v10, 0x1

    .line 143
    const/4 v11, 0x0

    .line 144
    const/4 v14, 0x0

    .line 145
    const/16 v16, 0x0

    .line 146
    .line 147
    invoke-static/range {v8 .. v17}, Lcom/apple/android/music/player/L0;->y(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;ZZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;Lcom/apple/android/music/player/K0;I)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_5
    :goto_1
    new-instance v4, Lp7/a;

    .line 152
    .line 153
    check-cast v1, Ljava/util/Collection;

    .line 154
    .line 155
    new-array v5, v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 156
    .line 157
    invoke-interface {v1, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    invoke-direct {v4, v1, v3, v0}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v7}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 167
    .line 168
    .line 169
    move-result-object v19

    .line 170
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    new-array v1, v7, [Landroid/util/Pair;

    .line 178
    .line 179
    const/16 v23, 0x0

    .line 180
    .line 181
    const/16 v27, 0x100

    .line 182
    .line 183
    const/16 v20, 0x0

    .line 184
    .line 185
    const/16 v21, 0x1

    .line 186
    .line 187
    const/16 v24, 0x0

    .line 188
    .line 189
    const/16 v26, 0x0

    .line 190
    .line 191
    move-object/from16 v22, v0

    .line 192
    .line 193
    move-object/from16 v25, v1

    .line 194
    .line 195
    move-object/from16 v18, v4

    .line 196
    .line 197
    invoke-static/range {v18 .. v27}, Lcom/apple/android/music/player/L0;->y(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;ZZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;Lcom/apple/android/music/player/K0;I)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :cond_6
    :goto_2
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 202
    .line 203
    if-eqz v1, :cond_7

    .line 204
    .line 205
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 206
    .line 207
    invoke-static/range {p2 .. p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 211
    .line 212
    move-object/from16 v3, p2

    .line 213
    .line 214
    invoke-virtual {v2, v1, v3, v0}, Lo7/E;->J0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V

    .line 215
    .line 216
    .line 217
    :cond_7
    :goto_3
    return-void
.end method

.method private final createPlaybackButtonCrossFadeAnimation(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lo7/V;

    .line 12
    .line 13
    invoke-direct {v1, p2, p1, p3}, Lo7/V;-><init>(Landroid/view/View;Landroid/view/View;Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$E;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$E;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;Landroid/view/View;Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    nop

    .line 29
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private static final createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(ZLandroid/view/View;Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    int-to-float v0, v0

    .line 8
    invoke-virtual {p3}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sub-float/2addr v0, v1

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-virtual {p2, p0}, Landroid/view/View;->setAlpha(F)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p3}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-virtual {p1, p0}, Landroid/view/View;->setAlpha(F)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/Q0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel$lambda$118$lambda$117$lambda$116(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/Q0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$191$lambda$190(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e0(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$87(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f0(Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$52(Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/widget/ImageView;ZLjava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader$lambda$159$lambda$158$lambda$157(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/widget/ImageView;ZLjava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getArtworkBGColor()I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getColorScheme()Lm7/f;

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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getArtworkColorScheme()Lm7/f;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget p0, Lm7/f;->k:I

    .line 14
    .line 15
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_0
    return-object p0
.end method

.method public static synthetic getBitmapFromLayoutWithComposeView$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;ILjava/lang/Object;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getBitmapFromLayoutWithComposeView(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getColorScheme()Lm7/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getColorScheme()Lm7/f;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget p0, Lm7/f;->k:I

    .line 14
    .line 15
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_0
    return-object p0
.end method

.method private final getIndexesMapForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const-string v1, "tracks"

    .line 19
    .line 20
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/util/Set;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    return-object v0
.end method

.method private final getItemIndexWithFormerIds(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    array-length v1, v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_4

    .line 16
    .line 17
    aget-object v3, v0, v2

    .line 18
    .line 19
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    const-string v5, "tracks"

    .line 30
    .line 31
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 36
    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/util/Set;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    const/4 v3, 0x0

    .line 53
    :goto_1
    move-object v4, v3

    .line 54
    check-cast v4, Ljava/util/Collection;

    .line 55
    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_1
    check-cast v3, Ljava/lang/Iterable;

    .line 66
    .line 67
    invoke-static {v3}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Ljava/lang/Number;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    return p0

    .line 78
    :cond_2
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    new-instance p0, Ljava/lang/Throwable;

    .line 88
    .line 89
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    new-instance p0, Ljava/lang/Throwable;

    .line 102
    .line 103
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 107
    .line 108
    .line 109
    const/4 p0, -0x1

    .line 110
    return p0
.end method

.method private final getMotionAssetUrl(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    if-nez p4, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 18
    .line 19
    instance-of p4, p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 20
    .line 21
    if-eqz p4, :cond_3

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 24
    .line 25
    if-eq p1, v0, :cond_1

    .line 26
    .line 27
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 28
    .line 29
    if-ne p1, v0, :cond_3

    .line 30
    .line 31
    :cond_1
    if-eqz p0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide p3

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const-wide/16 p3, 0x0

    .line 45
    .line 46
    :goto_0
    invoke-static {p3, p4, p2, p1}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_5

    .line 51
    .line 52
    sget-object p1, Li7/j;->INSTANCE:Li7/j;

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_3
    if-eqz p4, :cond_4

    .line 60
    .line 61
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_4
    if-eqz p3, :cond_5

    .line 66
    .line 67
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_5
    :goto_1
    return-object v1
.end method

.method private final getNotes()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_1
    return-object v1

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move-object v0, v1

    .line 70
    :goto_1
    if-eqz v0, :cond_5

    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 73
    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-eqz p0, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_4
    return-object v1

    .line 94
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 95
    .line 96
    if-eqz p0, :cond_6

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_6

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-eqz p0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_6
    return-object v1
.end method

.method private final getPlaylistDurationInMillis()J
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "tracks"

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    array-length v0, v0

    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, v1

    .line 35
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 36
    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_1
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const-wide/16 v3, 0x1

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isUserPlaylistAndEditable:Z

    .line 58
    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 62
    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-eqz p0, :cond_2

    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    return-wide v0

    .line 82
    :cond_2
    return-wide v3

    .line 83
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 84
    .line 85
    if-eqz p0, :cond_6

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-eqz p0, :cond_6

    .line 92
    .line 93
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 98
    .line 99
    if-eqz p0, :cond_6

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    if-eqz p0, :cond_6

    .line 106
    .line 107
    array-length v0, p0

    .line 108
    const-wide/16 v1, 0x0

    .line 109
    .line 110
    const/4 v3, 0x0

    .line 111
    move-wide v4, v1

    .line 112
    :goto_1
    if-ge v3, v0, :cond_5

    .line 113
    .line 114
    aget-object v6, p0, v3

    .line 115
    .line 116
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    if-eqz v6, :cond_4

    .line 121
    .line 122
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    if-eqz v6, :cond_4

    .line 127
    .line 128
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 129
    .line 130
    .line 131
    move-result-wide v6

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    move-wide v6, v1

    .line 134
    :goto_2
    add-long/2addr v4, v6

    .line 135
    add-int/lit8 v3, v3, 0x1

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    return-wide v4

    .line 139
    :cond_6
    return-wide v3
.end method

.method private final getPlaylistItemIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 2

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
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getFormerIds()[Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    :cond_2
    if-eqz p1, :cond_5

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getIndexesMapForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v1, v0

    .line 29
    check-cast v1, Ljava/util/Collection;

    .line 30
    .line 31
    if-eqz v1, :cond_4

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    check-cast v0, Ljava/lang/Iterable;

    .line 41
    .line 42
    invoke-static {v0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Ljava/lang/Number;

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :cond_4
    :goto_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getItemIndexWithFormerIds(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_5
    invoke-static {}, LC3/k;->e()V

    .line 59
    .line 60
    .line 61
    const/4 p0, -0x1

    .line 62
    return p0
.end method

.method private final getProfileImageAttributes(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ")",
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p0, LCk/p;

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    invoke-direct {p0, v0}, LCk/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_7

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    array-length v1, v1

    .line 22
    const/4 v3, 0x1

    .line 23
    if-ne v1, v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_7

    .line 30
    .line 31
    invoke-static {v2, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    if-eqz p1, :cond_7

    .line 38
    .line 39
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes$lambda$71(Lai/k;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    new-instance v2, Lai/u;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {v2, v3, v4, p1}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_5

    .line 70
    .line 71
    array-length v3, v1

    .line 72
    if-nez v3, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-static {v1}, Lbi/n;->r0([Ljava/lang/Object;)Lbi/B;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Lbi/B;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    :cond_2
    move-object v3, v0

    .line 84
    :goto_0
    move-object v4, v1

    .line 85
    check-cast v4, Lbi/C;

    .line 86
    .line 87
    iget-object v5, v4, Lbi/C;->a:Ljava/util/Iterator;

    .line 88
    .line 89
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_6

    .line 94
    .line 95
    invoke-virtual {v4}, Lbi/C;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Lbi/A;

    .line 100
    .line 101
    iget v5, v4, Lbi/A;->a:I

    .line 102
    .line 103
    iget-object v4, v4, Lbi/A;->b:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    const/4 v6, 0x2

    .line 108
    if-le v5, v6, :cond_3

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    if-nez v5, :cond_4

    .line 112
    .line 113
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    if-eqz v3, :cond_2

    .line 121
    .line 122
    invoke-static {v2, v3}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes$lambda$71(Lai/k;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    new-instance v6, Lai/u;

    .line 137
    .line 138
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-direct {v6, v7, v8, v4}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_5
    :goto_1
    move-object v3, v0

    .line 158
    :cond_6
    :goto_2
    if-eqz v3, :cond_7

    .line 159
    .line 160
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes$lambda$71(Lai/k;)Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes$lambda$71(Lai/k;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    new-instance v2, Lai/u;

    .line 176
    .line 177
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-direct {v2, v4, v5, v3}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {p1, v1, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lai/t;->isInitialized()Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_8

    .line 200
    .line 201
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes$lambda$71(Lai/k;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :cond_8
    return-object v0
.end method

.method private static final getProfileImageAttributes$lambda$70()Ljava/util/List;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final getProfileImageAttributes$lambda$71(Lai/k;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;>;)",
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/List;

    .line 6
    .line 7
    return-object p0
.end method

.method private final getSubtitle()Ljava/lang/String;
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_8

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    const-string v3, "collaborators"

    .line 34
    .line 35
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move-object v0, v1

    .line 43
    :goto_1
    if-eqz v0, :cond_8

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const/4 v4, 0x0

    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    array-length v3, v3

    .line 53
    if-ne v3, v2, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    aget-object v0, v0, v4

    .line 62
    .line 63
    if-eqz v0, :cond_8

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_5

    .line 70
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    if-eqz v3, :cond_8

    .line 75
    .line 76
    array-length v5, v3

    .line 77
    move v6, v4

    .line 78
    move-object v4, v1

    .line 79
    :goto_2
    if-ge v6, v5, :cond_7

    .line 80
    .line 81
    aget-object v7, v3, v6

    .line 82
    .line 83
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    if-eqz v9, :cond_4

    .line 95
    .line 96
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    :cond_4
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    if-eqz v8, :cond_5

    .line 107
    .line 108
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    goto :goto_3

    .line 113
    :cond_5
    move-object v8, v1

    .line 114
    :goto_3
    const-string v9, "Host"

    .line 115
    .line 116
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_6

    .line 121
    .line 122
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 127
    .line 128
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    array-length v8, v8

    .line 140
    sub-int/2addr v8, v2

    .line 141
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    array-length v9, v9

    .line 149
    sub-int/2addr v9, v2

    .line 150
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    filled-new-array {v4, v9}, [Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    const v9, 0x7f120022

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7, v9, v8, v4}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_7
    move-object v0, v4

    .line 169
    goto :goto_5

    .line 170
    :cond_8
    :goto_4
    move-object v0, v1

    .line 171
    :goto_5
    if-eqz v0, :cond_a

    .line 172
    .line 173
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-nez v3, :cond_9

    .line 178
    .line 179
    goto :goto_6

    .line 180
    :cond_9
    return-object v0

    .line 181
    :cond_a
    :goto_6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 182
    .line 183
    if-eqz v0, :cond_b

    .line 184
    .line 185
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isOwner()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-ne v0, v2, :cond_b

    .line 190
    .line 191
    invoke-static {}, Lcom/apple/android/music/utils/i;->j()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0

    .line 196
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 197
    .line 198
    if-eqz p0, :cond_c

    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    if-eqz p0, :cond_c

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    return-object p0

    .line 211
    :cond_c
    return-object v1
.end method

.method public static synthetic h([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$178([Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final handlePlaylistActionButtonClick()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_6

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 17
    .line 18
    if-eqz v0, :cond_5

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x2

    .line 31
    if-ne v2, v3, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 34
    .line 35
    invoke-interface {p0}, Lo7/A;->m()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    sget-object v2, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->o(Lcom/apple/android/music/mediaapi/models/Playlist;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 57
    .line 58
    instance-of v4, v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 59
    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v3, 0x0

    .line 66
    :goto_0
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 67
    .line 68
    invoke-interface {v4}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-interface {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    const/4 v5, 0x0

    .line 77
    if-ne v4, v1, :cond_2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move v1, v5

    .line 81
    :goto_1
    invoke-static {v3, v0, v1, v5}, Lcom/apple/android/music/common/actionsheet/s;->g(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZ)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 89
    .line 90
    new-instance v3, Landroid/os/Bundle;

    .line 91
    .line 92
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 93
    .line 94
    .line 95
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 96
    .line 97
    invoke-interface {v4}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-interface {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    const-string v5, "launch_mode"

    .line 106
    .line 107
    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 108
    .line 109
    .line 110
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    invoke-virtual {v1, v0, v3}, Lo7/E;->I0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V

    .line 113
    .line 114
    .line 115
    if-nez v2, :cond_4

    .line 116
    .line 117
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 118
    .line 119
    invoke-interface {v1, v0}, Lo7/A;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 120
    .line 121
    .line 122
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 123
    .line 124
    invoke-interface {p0, v0}, Lo7/A;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    :goto_2
    return-void

    .line 128
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method private final hasCollabData()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const-string v0, "collaborators"

    .line 12
    .line 13
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    const/4 v0, 0x0

    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    array-length p0, p0

    .line 31
    const/4 v1, 0x1

    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    move p0, v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move p0, v0

    .line 37
    :goto_1
    xor-int/2addr p0, v1

    .line 38
    if-ne p0, v1, :cond_2

    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    return v0
.end method

.method public static synthetic i(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isArtworkCached(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 p0, 0x0

    .line 13
    .line 14
    :goto_0
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 p1, 0x0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    :try_start_0
    sget-object p2, Li7/j;->INSTANCE:Li7/j;

    .line 22
    .line 23
    invoke-virtual {p2, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :catch_0
    :cond_1
    return p1
.end method

.method private final isDarkArtwork()Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getColorScheme()Lm7/f;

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

.method private final isDirectlyRelatedContentSection(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 2
    .line 3
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private final isEmptyFavoritePlaylist(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private final isEmptyItem(Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)Z"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-static {p0, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    check-cast p1, Lcom/airbnb/epoxy/w;

    .line 7
    .line 8
    instance-of p1, p1, Lq7/i;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    :cond_0
    return p0
.end method

.method private final isItemAvailable(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/controller/b;->d:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v2

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->d:Ljava/lang/Boolean;

    .line 29
    .line 30
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_6

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_5

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    move-object v2, p0

    .line 53
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 54
    .line 55
    :cond_2
    if-eqz v2, :cond_4

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-nez p0, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const/4 p1, 0x2

    .line 69
    if-ne p0, p1, :cond_4

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    :goto_1
    const/4 p0, 0x1

    .line 73
    return p0

    .line 74
    :cond_5
    :goto_2
    const/4 p0, 0x0

    .line 75
    return p0

    .line 76
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    return p0
.end method

.method private final isPlaylistEditable()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->canRemoveItems()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 17
    .line 18
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 19
    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static synthetic j(Landroid/widget/ImageView;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$186$lambda$185(Landroid/widget/ImageView;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$183$lambda$182(Landroid/graphics/drawable/GradientDrawable;Lm7/f$b;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/q1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel$lambda$111$lambda$110(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/q1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final loadUserPlaylistArtworkForTablet(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    cmp-long v0, v0, v2

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_0
    if-eqz p2, :cond_3

    .line 26
    .line 27
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 28
    .line 29
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isArtworkCached(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 40
    .line 41
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 49
    .line 50
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :catch_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_4
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public static synthetic m(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$27(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final mediaEntityHasCollabAttributes(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string v0, "collaborators"

    .line 15
    .line 16
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-static {p1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    :goto_0
    if-eqz p0, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-lez p0, :cond_1

    .line 51
    .line 52
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_1
    return p1
.end method

.method public static synthetic n(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$19(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final onDragOverScroll$lambda$149$lambda$148$lambda$147(Lq8/M3;I)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x6

    .line 4
    iget-object v3, p0, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 5
    .line 6
    const-string v4, "collectionPageHeader"

    .line 7
    .line 8
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    if-eqz v4, :cond_4

    .line 16
    .line 17
    iget v5, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 18
    .line 19
    iget-object v6, p0, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    if-gez v5, :cond_2

    .line 22
    .line 23
    const v5, 0x7f0a0884

    .line 24
    .line 25
    .line 26
    invoke-virtual {v6, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    instance-of v7, v5, Ljava/lang/Integer;

    .line 31
    .line 32
    if-eqz v7, :cond_0

    .line 33
    .line 34
    check-cast v5, Ljava/lang/Integer;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v5, 0x0

    .line 38
    :goto_0
    if-eqz v5, :cond_1

    .line 39
    .line 40
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget v5, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 46
    .line 47
    :goto_1
    iput v5, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 48
    .line 49
    :cond_2
    iget v5, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 50
    .line 51
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    add-int/2addr v7, v5

    .line 56
    iput v7, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    .line 60
    .line 61
    iget-object v3, p0, Lq8/M3;->o0:Lq8/t1;

    .line 62
    .line 63
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 64
    .line 65
    iget-object v4, p0, Lq8/M3;->n0:Lq8/n1;

    .line 66
    .line 67
    iget-object v4, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 68
    .line 69
    iget-object v5, p0, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 70
    .line 71
    iget-object v7, p0, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 72
    .line 73
    iget-object v8, p0, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    iget-object p0, p0, Lq8/M3;->Z:Lcom/google/android/flexbox/FlexboxLayout;

    .line 76
    .line 77
    new-array v9, v2, [Landroid/view/View;

    .line 78
    .line 79
    aput-object v7, v9, v1

    .line 80
    .line 81
    aput-object v8, v9, v0

    .line 82
    .line 83
    const/4 v7, 0x2

    .line 84
    aput-object p0, v9, v7

    .line 85
    .line 86
    const/4 p0, 0x3

    .line 87
    aput-object v3, v9, p0

    .line 88
    .line 89
    const/4 p0, 0x4

    .line 90
    aput-object v4, v9, p0

    .line 91
    .line 92
    const/4 p0, 0x5

    .line 93
    aput-object v5, v9, p0

    .line 94
    .line 95
    :goto_2
    if-ge v1, v2, :cond_3

    .line 96
    .line 97
    aget-object p0, v9, v1

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    int-to-float v4, v4

    .line 108
    add-float/2addr v3, v4

    .line 109
    invoke-virtual {p0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 110
    .line 111
    .line 112
    add-int/2addr v1, v0

    .line 113
    goto :goto_2

    .line 114
    :cond_3
    invoke-virtual {v6}, Landroidx/constraintlayout/widget/ConstraintLayout;->requestLayout()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 119
    .line 120
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 121
    .line 122
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p0
.end method

.method public static synthetic onOptionSelectedToolbar$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onOptionSelectedToolbar(Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final onSwipeItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 2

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
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    if-eqz p1, :cond_4

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 35
    .line 36
    invoke-virtual {v0, p1, v1}, Lo7/E;->K0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 41
    .line 42
    .line 43
    :cond_4
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->putBackSwipedItem(I)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic p([Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateNonUberHeader$lambda$168([Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final populateNonUberArtwork(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object v0, v2

    .line 22
    :goto_1
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getVersion()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    move-object v1, v2

    .line 30
    :goto_2
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_3

    .line 37
    :cond_3
    move-object v0, v2

    .line 38
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAllArtworkTokens()Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 43
    .line 44
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/lang/String;

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    const/4 v5, 0x1

    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    const-string v6, "rt."

    .line 55
    .line 56
    invoke-static {v3, v6, v4}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    xor-int/2addr v3, v5

    .line 61
    if-ne v3, v5, :cond_4

    .line 62
    .line 63
    :goto_4
    move p2, v5

    .line 64
    goto :goto_6

    .line 65
    :cond_4
    if-eqz p2, :cond_5

    .line 66
    .line 67
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isArtworkCached(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-eqz p2, :cond_5

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    if-nez v1, :cond_6

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_6
    if-eqz v0, :cond_7

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_7
    const-string p2, "0.0"

    .line 81
    .line 82
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-eqz p2, :cond_8

    .line 87
    .line 88
    :goto_5
    move p2, v4

    .line 89
    goto :goto_6

    .line 90
    :cond_8
    const-string p2, "0.1"

    .line 91
    .line 92
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_5

    .line 96
    :goto_6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->recipeCoverBitmapCreationJob:LNj/r0;

    .line 97
    .line 98
    if-eqz v0, :cond_9

    .line 99
    .line 100
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 101
    .line 102
    .line 103
    :cond_9
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    if-eqz p2, :cond_c

    .line 107
    .line 108
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->recipeCoverBitmapCreationJob:LNj/r0;

    .line 109
    .line 110
    if-eqz p2, :cond_a

    .line 111
    .line 112
    invoke-interface {p2}, LNj/r0;->isActive()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-ne p2, v5, :cond_a

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_a
    invoke-virtual {p1, v2, v4}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-nez p1, :cond_b

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_b
    new-instance p2, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->headerLiveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 129
    .line 130
    invoke-direct {p2, p1, p0, v5}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 134
    .line 135
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 136
    .line 137
    .line 138
    :cond_c
    :goto_7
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
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 19
    .line 20
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 36
    .line 37
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 42
    .line 43
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_SHOW_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 44
    .line 45
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 49
    .line 50
    .line 51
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
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->notifyModelChanged(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static synthetic q(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic r(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lq8/Qb;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lq8/Qb;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s()Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getProfileImageAttributes$lambda$70()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final setPlaybackButtonsState(Landroid/view/View;Landroid/view/View;Z)V
    .locals 1

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    const/4 p3, 0x1

    .line 23
    invoke-virtual {p1, p3}, Landroid/view/View;->setClickable(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private final setSearchWidgetIcon(Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const p0, 0x7f0804da

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const p0, 0x7f0804d9

    .line 8
    .line 9
    .line 10
    :goto_0
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final shouldAddNoResultsModel(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isEmptyItem(Ljava/util/List;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private final shouldShowTrackPosition()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isChart()Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    if-nez v0, :cond_3

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPlaylistType()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    :goto_1
    const-string v0, "replay"

    .line 43
    .line 44
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    return v1

    .line 52
    :cond_3
    :goto_2
    const/4 p0, 0x1

    .line 53
    return p0
.end method

.method private final showEmptyFavoritePlaylistMessage()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/Z;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/Z;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "favorite_playlist_with_no_items"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 12
    .line 13
    const v2, 0x7f140498

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lcom/apple/android/music/Z;->x:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 26
    .line 27
    const v2, 0x7f140497

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    .line 36
    .line 37
    iput-object v1, v0, Lcom/apple/android/music/Z;->y:Ljava/lang/String;

    .line 38
    .line 39
    new-instance v1, LA6/e;

    .line 40
    .line 41
    const/4 v2, 0x4

    .line 42
    invoke-direct {v1, p0, v2}, LA6/e;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 46
    .line 47
    .line 48
    iput-object v1, v0, Lcom/apple/android/music/Z;->k:LA6/e;

    .line 49
    .line 50
    new-instance v1, LA6/f;

    .line 51
    .line 52
    const/4 v2, 0x4

    .line 53
    invoke-direct {v1, v2}, LA6/f;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 57
    .line 58
    .line 59
    iput-object v1, v0, Lcom/apple/android/music/Z;->l:LA6/f;

    .line 60
    .line 61
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method private static final showEmptyFavoritePlaylistMessage$lambda$97$lambda$94(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/X3;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/X3;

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
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;

    .line 18
    .line 19
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1, p2}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method private static final showEmptyFavoritePlaylistMessage$lambda$97$lambda$96(Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p1, p0, Lq8/X3;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    check-cast p0, Lq8/X3;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_2

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const/4 v0, -0x2

    .line 24
    iput v0, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 31
    .line 32
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_2
    return-void
.end method

.method private final showSeeAll(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x1

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    move p0, p1

    .line 18
    :goto_1
    xor-int/2addr p0, p1

    .line 19
    return p0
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
    if-eqz p2, :cond_2

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->restartMotion()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public static synthetic t(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$90$lambda$88(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Landroid/graphics/drawable/GradientDrawable;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader$lambda$199$lambda$181$lambda$180(Landroid/graphics/drawable/GradientDrawable;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->showEmptyFavoritePlaylistMessage$lambda$97$lambda$94(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;FFII)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$28$lambda$26(Lcom/apple/android/music/L;Lcom/airbnb/epoxy/l$a;FFII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel$lambda$91$lambda$90(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/e;Lq7/d$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addModels(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "models"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildPassCollabEnabled:Ljava/lang/Boolean;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildPassColorScheme:Lm7/f;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 20
    .line 21
    :cond_0
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->addModels(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isPlaylistEditable()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isUserPlaylistAndEditable:Z

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/D0;

    .line 33
    .line 34
    invoke-direct {v0}, Lcom/apple/android/music/D0;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v1, "add_music"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isDarkArtwork()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 51
    .line 52
    .line 53
    iput-object v1, v0, Lcom/apple/android/music/D0;->x:Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getArtworkBGColor()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 64
    .line 65
    .line 66
    iput-object v1, v0, Lcom/apple/android/music/D0;->y:Ljava/lang/Integer;

    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const v2, 0x7f1407f4

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 82
    .line 83
    .line 84
    iput-object v1, v0, Lcom/apple/android/music/D0;->k:Ljava/lang/String;

    .line 85
    .line 86
    new-instance v1, LA6/g;

    .line 87
    .line 88
    const/16 v2, 0x8

    .line 89
    .line 90
    invoke-direct {v1, p0, v2}, LA6/g;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 94
    .line 95
    .line 96
    new-instance v2, Lcom/airbnb/epoxy/q0;

    .line 97
    .line 98
    invoke-direct {v2, v1}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 99
    .line 100
    .line 101
    iput-object v2, v0, Lcom/apple/android/music/D0;->l:Lcom/airbnb/epoxy/q0;

    .line 102
    .line 103
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 107
    .line 108
    if-eqz v0, :cond_2

    .line 109
    .line 110
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 111
    .line 112
    if-nez v1, :cond_2

    .line 113
    .line 114
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    xor-int/lit8 v0, v0, 0x1

    .line 121
    .line 122
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 123
    .line 124
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-direct {p0, p1, v1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addFooterModel(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/Playlist;Z)V

    .line 128
    .line 129
    .line 130
    :cond_2
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->shouldAddNoResultsModel(Ljava/util/List;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->hasNoSearchResults:Z

    .line 135
    .line 136
    if-eqz v0, :cond_3

    .line 137
    .line 138
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addNoSearchResultsModel()V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_3
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isEmptyFavoritePlaylist(Ljava/util/List;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_4

    .line 147
    .line 148
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->showEmptyFavoritePlaylistMessage()V

    .line 149
    .line 150
    .line 151
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 152
    .line 153
    if-eqz p1, :cond_5

    .line 154
    .line 155
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 156
    .line 157
    if-eqz p1, :cond_5

    .line 158
    .line 159
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isLoadingMoreSearchResults:Z

    .line 160
    .line 161
    if-eqz p1, :cond_5

    .line 162
    .line 163
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addBottomLoadingModel()V

    .line 164
    .line 165
    .line 166
    :cond_5
    return-void
.end method

.method public final animateHeader(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mPendingRestorePropertiesHeader:Lkotlin/Pair;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    iget-boolean v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpandRequested:Z

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-ne p1, v2, :cond_2

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    return-object v3

    .line 18
    :cond_2
    :goto_1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpandRequested:Z

    .line 19
    .line 20
    if-nez p1, :cond_3

    .line 21
    .line 22
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 23
    .line 24
    :cond_3
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 25
    .line 26
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mPendingRestorePropertiesHeader:Lkotlin/Pair;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    iget v4, v4, Lcom/airbnb/epoxy/s;->l:I

    .line 36
    .line 37
    if-lez v4, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v4}, Lcom/airbnb/epoxy/s;->H()Lcom/airbnb/epoxy/w;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    goto :goto_2

    .line 48
    :cond_4
    move-object v4, v3

    .line 49
    :goto_2
    instance-of v5, v4, Lcom/apple/android/music/K;

    .line 50
    .line 51
    if-eqz v5, :cond_b

    .line 52
    .line 53
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 54
    .line 55
    invoke-interface {v5}, Lo7/A;->h()Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    iput-object v5, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 60
    .line 61
    if-eqz p4, :cond_5

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_5
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    iget-object p4, p4, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 69
    .line 70
    iget-object p4, p4, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 71
    .line 72
    iget-wide v5, v4, Lcom/airbnb/epoxy/w;->a:J

    .line 73
    .line 74
    invoke-virtual {p4, v5, v6}, LF/u;->b(J)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p4

    .line 78
    check-cast p4, Lcom/airbnb/epoxy/J;

    .line 79
    .line 80
    if-eqz p4, :cond_6

    .line 81
    .line 82
    invoke-virtual {p4}, Lcom/airbnb/epoxy/J;->s()V

    .line 83
    .line 84
    .line 85
    iget-object p4, p4, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_6
    move-object p4, v3

    .line 89
    :goto_3
    instance-of v5, p4, Lcom/airbnb/epoxy/l$a;

    .line 90
    .line 91
    if-eqz v5, :cond_7

    .line 92
    .line 93
    check-cast p4, Lcom/airbnb/epoxy/l$a;

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_7
    move-object p4, v3

    .line 97
    :goto_4
    if-eqz p4, :cond_8

    .line 98
    .line 99
    iget-object p4, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    move-object p4, v3

    .line 103
    :goto_5
    instance-of v5, p4, Lq8/J3;

    .line 104
    .line 105
    if-eqz v5, :cond_9

    .line 106
    .line 107
    check-cast p4, Lq8/J3;

    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_9
    move-object p4, v3

    .line 111
    :goto_6
    if-eqz p4, :cond_a

    .line 112
    .line 113
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateNonUberHeader(ZLq8/J3;J)Landroid/animation/Animator;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    goto/16 :goto_b

    .line 118
    .line 119
    :cond_a
    new-instance p2, Lkotlin/Pair;

    .line 120
    .line 121
    check-cast v4, Lcom/apple/android/music/K;

    .line 122
    .line 123
    iget-wide p3, v4, Lcom/airbnb/epoxy/w;->a:J

    .line 124
    .line 125
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object p3

    .line 129
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p4

    .line 133
    invoke-direct {p2, p3, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mPendingRestorePropertiesHeader:Lkotlin/Pair;

    .line 137
    .line 138
    goto :goto_b

    .line 139
    :cond_b
    instance-of v5, v4, Lcom/apple/android/music/L;

    .line 140
    .line 141
    if-eqz v5, :cond_12

    .line 142
    .line 143
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 144
    .line 145
    invoke-interface {v5}, Lo7/A;->i()Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    iput-object v5, v2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 150
    .line 151
    if-eqz p4, :cond_c

    .line 152
    .line 153
    goto :goto_9

    .line 154
    :cond_c
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 155
    .line 156
    .line 157
    move-result-object p4

    .line 158
    iget-object p4, p4, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 159
    .line 160
    iget-object p4, p4, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 161
    .line 162
    iget-wide v5, v4, Lcom/airbnb/epoxy/w;->a:J

    .line 163
    .line 164
    invoke-virtual {p4, v5, v6}, LF/u;->b(J)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p4

    .line 168
    check-cast p4, Lcom/airbnb/epoxy/J;

    .line 169
    .line 170
    if-eqz p4, :cond_d

    .line 171
    .line 172
    invoke-virtual {p4}, Lcom/airbnb/epoxy/J;->s()V

    .line 173
    .line 174
    .line 175
    iget-object p4, p4, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_d
    move-object p4, v3

    .line 179
    :goto_7
    instance-of v5, p4, Lcom/airbnb/epoxy/l$a;

    .line 180
    .line 181
    if-eqz v5, :cond_e

    .line 182
    .line 183
    check-cast p4, Lcom/airbnb/epoxy/l$a;

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_e
    move-object p4, v3

    .line 187
    :goto_8
    if-eqz p4, :cond_f

    .line 188
    .line 189
    iget-object p4, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_f
    move-object p4, v3

    .line 193
    :goto_9
    instance-of v5, p4, Lq8/M3;

    .line 194
    .line 195
    if-eqz v5, :cond_10

    .line 196
    .line 197
    check-cast p4, Lq8/M3;

    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_10
    move-object p4, v3

    .line 201
    :goto_a
    if-eqz p4, :cond_11

    .line 202
    .line 203
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateUberHeader(ZLq8/M3;J)Landroid/animation/Animator;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    goto :goto_b

    .line 208
    :cond_11
    new-instance p2, Lkotlin/Pair;

    .line 209
    .line 210
    check-cast v4, Lcom/apple/android/music/L;

    .line 211
    .line 212
    iget-wide p3, v4, Lcom/airbnb/epoxy/w;->a:J

    .line 213
    .line 214
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 215
    .line 216
    .line 217
    move-result-object p3

    .line 218
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 219
    .line 220
    .line 221
    move-result-object p4

    .line 222
    invoke-direct {p2, p3, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mPendingRestorePropertiesHeader:Lkotlin/Pair;

    .line 226
    .line 227
    goto :goto_b

    .line 228
    :cond_12
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    :goto_b
    if-eqz v3, :cond_14

    .line 232
    .line 233
    invoke-virtual {v3}, Landroid/animation/Animator;->isStarted()Z

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    if-eqz p2, :cond_13

    .line 238
    .line 239
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;

    .line 240
    .line 241
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$q;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v3, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 245
    .line 246
    .line 247
    invoke-static {v2, v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->b0(Lkotlin/jvm/internal/F;ZLcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    return-object v3

    .line 251
    :cond_13
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 252
    .line 253
    iput-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderAnimating:Z

    .line 254
    .line 255
    invoke-static {v2, v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->b0(Lkotlin/jvm/internal/F;ZLcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    return-object v3

    .line 259
    :cond_14
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 260
    .line 261
    iput-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderAnimating:Z

    .line 262
    .line 263
    invoke-static {v2, v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->b0(Lkotlin/jvm/internal/F;ZLcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    return-object v3
.end method

.method public buildItemModel(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p2, :cond_2

    .line 2
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v2

    const-string v3, "empty_entity_id"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v2

    if-nez v2, :cond_1

    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 5
    new-instance p0, Lq7/i;

    invoke-direct {p0}, Lq7/i;-><init>()V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-array p2, v1, [Ljava/lang/Number;

    aput-object p1, p2, v0

    .line 6
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    return-object p0

    .line 7
    :cond_1
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addTrackModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Lcom/airbnb/epoxy/w;

    move-result-object p0

    return-object p0

    .line 8
    :cond_2
    :goto_0
    new-instance p0, Lq7/i;

    invoke-direct {p0}, Lq7/i;-><init>()V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-array p2, v1, [Ljava/lang/Number;

    aput-object p1, p2, v0

    .line 9
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    return-object p0
.end method

.method public bridge synthetic buildItemModel(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->buildItemModel(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;

    move-result-object p0

    return-object p0
.end method

.method public final clearCachedHeader()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->cachedHeader:Lcom/airbnb/epoxy/l;

    .line 3
    .line 4
    return-void
.end method

.method public final getBitmapFromLayoutWithComposeView(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 7
    .line 8
    invoke-static {p2, p3, p0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "createBitmap(...)"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Landroid/graphics/Canvas;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, -0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    move v3, v2

    .line 32
    :goto_0
    if-ge v3, v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    instance-of v5, v4, Landroidx/compose/ui/platform/ComposeView;

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    if-eqz p4, :cond_0

    .line 44
    .line 45
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 46
    .line 47
    invoke-virtual {p4, v4, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    move-object v4, v6

    .line 53
    :goto_1
    if-eqz v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    sub-int/2addr v5, v7

    .line 64
    div-int/lit8 v5, v5, 0x2

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/graphics/Canvas;->getHeight()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    sub-int/2addr v7, v8

    .line 75
    div-int/lit8 v7, v7, 0x2

    .line 76
    .line 77
    int-to-float v5, v5

    .line 78
    int-to-float v7, v7

    .line 79
    invoke-virtual {v0, v4, v5, v7, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_1
    sget-object v5, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 87
    .line 88
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    invoke-static {v4, p2, p3}, Lcom/apple/android/music/utils/i1;->v(Landroid/view/View;II)Landroid/graphics/Bitmap;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    const/4 v5, 0x0

    .line 99
    invoke-virtual {v0, v4, v5, v5, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 103
    .line 104
    .line 105
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    return-object p0
.end method

.method public final getHasNoSearchResults()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->hasNoSearchResults:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getPageData()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSoftKeyboardVisibleHeight()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->softKeyboardVisibleHeight:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSuggestedItems$app_fuseRelease()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->suggestedItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public isBuildingModelsInProgress()Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/airbnb/epoxy/r;->isBuildingModels()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isHeaderAnimating()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderAnimating:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isHeaderBound()Z
    .locals 3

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
    if-lez v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/airbnb/epoxy/s;->H()Lcom/airbnb/epoxy/w;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Lcom/apple/android/music/K;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/music/K;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v2

    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/airbnb/epoxy/s;->H()Lcom/airbnb/epoxy/w;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v1, v0, Lcom/apple/android/music/L;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    move-object v2, v0

    .line 42
    check-cast v2, Lcom/apple/android/music/L;

    .line 43
    .line 44
    :cond_2
    move-object v0, v2

    .line 45
    :goto_1
    if-eqz v0, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 52
    .line 53
    iget-object p0, p0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 54
    .line 55
    iget-wide v0, v0, Lcom/airbnb/epoxy/w;->a:J

    .line 56
    .line 57
    invoke-virtual {p0, v0, v1}, LF/u;->b(J)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lcom/airbnb/epoxy/J;

    .line 62
    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    const/4 p0, 0x1

    .line 66
    return p0

    .line 67
    :cond_3
    const/4 p0, 0x0

    .line 68
    return p0
.end method

.method public final isHeaderExpanded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isInSearchMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isLoadingMoreSearchResults()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isLoadingMoreSearchResults:Z

    .line 2
    .line 3
    return p0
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
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onSwipeItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onAddToQueueItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 1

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
    if-eqz p1, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/r;->X(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->putBackSwipedItem(I)V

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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    if-eqz p0, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public onDeleteFromLibraryItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v7, p2

    .line 4
    .line 5
    const/4 v8, 0x1

    .line 6
    add-int/lit8 v6, v7, -0x1

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_1
    if-eqz p1, :cond_2

    .line 19
    .line 20
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_11

    .line 28
    .line 29
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_11

    .line 36
    .line 37
    if-eqz p1, :cond_12

    .line 38
    .line 39
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v9, 0x0

    .line 43
    if-eqz v1, :cond_b

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Playlist;->canRemoveItems()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-ne v1, v8, :cond_b

    .line 50
    .line 51
    if-ltz v6, :cond_b

    .line 52
    .line 53
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    move-object v1, v9

    .line 63
    :goto_0
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"

    .line 64
    .line 65
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCanRemoveItems()Z

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 74
    .line 75
    if-eqz v1, :cond_9

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_9

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v3

    .line 87
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 88
    .line 89
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 90
    .line 91
    if-eqz v5, :cond_4

    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    move-object v5, v9

    .line 99
    :goto_1
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 106
    .line 107
    .line 108
    move-result-object v10

    .line 109
    if-eqz v10, :cond_5

    .line 110
    .line 111
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 116
    .line 117
    .line 118
    move-result v10

    .line 119
    if-eqz v10, :cond_5

    .line 120
    .line 121
    move v2, v8

    .line 122
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 123
    .line 124
    .line 125
    move-result-object v10

    .line 126
    if-eqz v10, :cond_12

    .line 127
    .line 128
    if-eqz v2, :cond_7

    .line 129
    .line 130
    sget-object v10, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 131
    .line 132
    sget-object v11, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 133
    .line 134
    if-ne v10, v11, :cond_7

    .line 135
    .line 136
    invoke-virtual {v1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 141
    .line 142
    invoke-direct {v3}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v4}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    const v5, 0x7f140702

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    iput-object v4, v3, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 161
    .line 162
    sget-object v4, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 163
    .line 164
    sget-object v5, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 165
    .line 166
    if-ne v4, v5, :cond_6

    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v1}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    const v4, 0x7f140700

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    goto :goto_2

    .line 184
    :cond_6
    invoke-virtual {v1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v1}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    const v4, 0x7f1406fe

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    :goto_2
    iput-object v1, v3, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 202
    .line 203
    .line 204
    goto/16 :goto_5

    .line 205
    .line 206
    :cond_7
    if-eqz v2, :cond_12

    .line 207
    .line 208
    invoke-virtual {v1}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    new-instance v11, Ljava/util/ArrayList;

    .line 213
    .line 214
    const/4 v1, 0x2

    .line 215
    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 216
    .line 217
    .line 218
    sget-object v12, Lcom/apple/android/music/commerce/fragments/b$e;->VERTICAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 219
    .line 220
    const v1, 0x7f14041d

    .line 221
    .line 222
    .line 223
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v13

    .line 227
    new-instance v14, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 228
    .line 229
    const v1, 0x7f14087c

    .line 230
    .line 231
    .line 232
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v15

    .line 236
    new-instance v1, Lcom/apple/android/music/common/actionsheet/d;

    .line 237
    .line 238
    move-object v2, v5

    .line 239
    move-object/from16 v5, p1

    .line 240
    .line 241
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/actionsheet/d;-><init>(Ljava/lang/String;JLcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 242
    .line 243
    .line 244
    invoke-direct {v14, v15, v1}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 251
    .line 252
    const v2, 0x7f140295

    .line 253
    .line 254
    .line 255
    invoke-virtual {v10, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    invoke-direct {v1, v2, v9}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v11, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    iput-object v13, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 267
    .line 268
    iput-object v11, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 269
    .line 270
    iput-boolean v8, v1, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 271
    .line 272
    if-eqz v12, :cond_8

    .line 273
    .line 274
    iput-object v12, v1, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 275
    .line 276
    :cond_8
    invoke-virtual {v10, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 277
    .line 278
    .line 279
    goto :goto_5

    .line 280
    :cond_9
    move-object/from16 v5, p1

    .line 281
    .line 282
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 283
    .line 284
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 285
    .line 286
    if-eqz v3, :cond_a

    .line 287
    .line 288
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    :cond_a
    invoke-virtual {v1, v5, v9, v2}, Lcom/apple/android/music/common/r;->Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    .line 293
    .line 294
    .line 295
    goto :goto_5

    .line 296
    :cond_b
    move-object/from16 v5, p1

    .line 297
    .line 298
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 299
    .line 300
    if-eqz v1, :cond_d

    .line 301
    .line 302
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-ne v1, v8, :cond_d

    .line 307
    .line 308
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 309
    .line 310
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 311
    .line 312
    if-eqz v2, :cond_c

    .line 313
    .line 314
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    :cond_c
    invoke-virtual {v1, v5, v9, v8}, Lcom/apple/android/music/common/r;->Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    .line 319
    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_d
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 323
    .line 324
    instance-of v3, v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 325
    .line 326
    if-eqz v3, :cond_e

    .line 327
    .line 328
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 329
    .line 330
    goto :goto_3

    .line 331
    :cond_e
    move-object v1, v9

    .line 332
    :goto_3
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->callbacks:Lo7/A;

    .line 333
    .line 334
    invoke-interface {v3}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-interface {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getLaunchMode()I

    .line 339
    .line 340
    .line 341
    move-result v3

    .line 342
    if-ne v3, v8, :cond_f

    .line 343
    .line 344
    move v3, v8

    .line 345
    goto :goto_4

    .line 346
    :cond_f
    move v3, v2

    .line 347
    :goto_4
    invoke-static {v1, v5, v3, v8}, Lcom/apple/android/music/common/actionsheet/s;->g(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZ)Z

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-nez v1, :cond_12

    .line 352
    .line 353
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 354
    .line 355
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 356
    .line 357
    if-eqz v3, :cond_10

    .line 358
    .line 359
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v9

    .line 363
    :cond_10
    invoke-virtual {v1, v5, v9, v2}, Lcom/apple/android/music/common/r;->Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    .line 364
    .line 365
    .line 366
    goto :goto_5

    .line 367
    :cond_11
    invoke-direct {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 368
    .line 369
    .line 370
    :cond_12
    :goto_5
    invoke-direct {v0, v7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->putBackSwipedItem(I)V

    .line 371
    .line 372
    .line 373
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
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
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onSwipeItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onDragOverScroll(I)V
    .locals 3

    .line 1
    if-gez p1, :cond_5

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 4
    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 12
    .line 13
    if-lez v0, :cond_5

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/airbnb/epoxy/s;->H()Lcom/airbnb/epoxy/w;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v1, v0, Lcom/apple/android/music/L;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/L;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v0, v2

    .line 32
    :goto_0
    if-eqz v0, :cond_5

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 39
    .line 40
    iget-object p0, p0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 41
    .line 42
    iget-wide v0, v0, Lcom/airbnb/epoxy/w;->a:J

    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, LF/u;->b(J)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lcom/airbnb/epoxy/J;

    .line 49
    .line 50
    if-eqz p0, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->s()V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object p0, v2

    .line 59
    :goto_1
    instance-of v0, p0, Lcom/airbnb/epoxy/l$a;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    check-cast p0, Lcom/airbnb/epoxy/l$a;

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move-object p0, v2

    .line 67
    :goto_2
    if-eqz p0, :cond_3

    .line 68
    .line 69
    iget-object p0, p0, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_3
    move-object p0, v2

    .line 73
    :goto_3
    instance-of v0, p0, Lq8/M3;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    move-object v2, p0

    .line 78
    check-cast v2, Lq8/M3;

    .line 79
    .line 80
    :cond_4
    if-eqz v2, :cond_5

    .line 81
    .line 82
    new-instance p0, Lo7/O;

    .line 83
    .line 84
    invoke-direct {p0, v2, p1}, Lo7/O;-><init>(Lq8/M3;I)V

    .line 85
    .line 86
    .line 87
    iget-object p1, v2, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 88
    .line 89
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 90
    .line 91
    .line 92
    :cond_5
    return-void
.end method

.method public final onDragOverScrollEnded()V
    .locals 13

    .line 1
    const/4 v0, 0x6

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    iget v3, v3, Lcom/airbnb/epoxy/s;->l:I

    .line 9
    .line 10
    if-lez v3, :cond_8

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Lcom/airbnb/epoxy/s;->H()Lcom/airbnb/epoxy/w;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    instance-of v4, v3, Lcom/apple/android/music/L;

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    check-cast v3, Lcom/apple/android/music/L;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v3, v5

    .line 29
    :goto_0
    if-eqz v3, :cond_8

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    iget-object p0, p0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 36
    .line 37
    iget-object p0, p0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 38
    .line 39
    iget-wide v3, v3, Lcom/airbnb/epoxy/w;->a:J

    .line 40
    .line 41
    invoke-virtual {p0, v3, v4}, LF/u;->b(J)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Lcom/airbnb/epoxy/J;

    .line 46
    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/airbnb/epoxy/J;->s()V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move-object p0, v5

    .line 56
    :goto_1
    instance-of v3, p0, Lcom/airbnb/epoxy/l$a;

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    check-cast p0, Lcom/airbnb/epoxy/l$a;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move-object p0, v5

    .line 64
    :goto_2
    if-eqz p0, :cond_3

    .line 65
    .line 66
    iget-object p0, p0, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move-object p0, v5

    .line 70
    :goto_3
    instance-of v3, p0, Lq8/M3;

    .line 71
    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    check-cast p0, Lq8/M3;

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    move-object p0, v5

    .line 78
    :goto_4
    if-eqz p0, :cond_8

    .line 79
    .line 80
    iget-object v3, p0, Lq8/M3;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 81
    .line 82
    const v4, 0x7f0a0884

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    instance-of v6, v4, Ljava/lang/Integer;

    .line 90
    .line 91
    if-eqz v6, :cond_5

    .line 92
    .line 93
    move-object v5, v4

    .line 94
    check-cast v5, Ljava/lang/Integer;

    .line 95
    .line 96
    :cond_5
    if-eqz v5, :cond_8

    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-le v5, v4, :cond_8

    .line 107
    .line 108
    sget-object v5, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->HEIGHT_PROPERTY:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$c;

    .line 109
    .line 110
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    filled-new-array {v6, v4}, [I

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {v3, v5, v4}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    new-array v4, v2, [Landroid/animation/Animator;

    .line 123
    .line 124
    aput-object v3, v4, v1

    .line 125
    .line 126
    invoke-static {v4}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    iget-object v4, p0, Lq8/M3;->n0:Lq8/n1;

    .line 131
    .line 132
    iget-object v4, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 133
    .line 134
    iget-object v5, p0, Lq8/M3;->o0:Lq8/t1;

    .line 135
    .line 136
    iget-object v5, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 137
    .line 138
    iget-object v6, p0, Lq8/M3;->Z:Lcom/google/android/flexbox/FlexboxLayout;

    .line 139
    .line 140
    iget-object v7, p0, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 141
    .line 142
    iget-object v8, p0, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 143
    .line 144
    iget-object p0, p0, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 145
    .line 146
    new-array v9, v0, [Landroid/view/View;

    .line 147
    .line 148
    aput-object v8, v9, v1

    .line 149
    .line 150
    aput-object p0, v9, v2

    .line 151
    .line 152
    const/4 p0, 0x2

    .line 153
    aput-object v6, v9, p0

    .line 154
    .line 155
    const/4 p0, 0x3

    .line 156
    aput-object v4, v9, p0

    .line 157
    .line 158
    const/4 p0, 0x4

    .line 159
    aput-object v7, v9, p0

    .line 160
    .line 161
    const/4 p0, 0x5

    .line 162
    aput-object v5, v9, p0

    .line 163
    .line 164
    move p0, v1

    .line 165
    move v4, p0

    .line 166
    :goto_5
    if-ge p0, v0, :cond_7

    .line 167
    .line 168
    aget-object v5, v9, p0

    .line 169
    .line 170
    sget-object v6, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 171
    .line 172
    new-array v7, v2, [F

    .line 173
    .line 174
    const/4 v8, 0x0

    .line 175
    aput v8, v7, v1

    .line 176
    .line 177
    invoke-static {v5, v6, v7}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-nez v5, :cond_6

    .line 189
    .line 190
    sget v5, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->STAGGERED_OVERSCROLL_END_ANIM_START_DELAY:I

    .line 191
    .line 192
    mul-int/2addr v5, v4

    .line 193
    int-to-float v5, v5

    .line 194
    int-to-float v7, v2

    .line 195
    add-int/lit8 v8, v4, 0x1

    .line 196
    .line 197
    int-to-float v4, v4

    .line 198
    const/high16 v10, 0x41200000    # 10.0f

    .line 199
    .line 200
    div-float/2addr v4, v10

    .line 201
    sub-float/2addr v7, v4

    .line 202
    mul-float/2addr v7, v5

    .line 203
    float-to-double v4, v7

    .line 204
    invoke-static {v4, v5}, Lqi/a;->c(D)J

    .line 205
    .line 206
    .line 207
    move-result-wide v4

    .line 208
    goto :goto_6

    .line 209
    :cond_6
    const-wide/16 v7, 0x0

    .line 210
    .line 211
    move-wide v11, v7

    .line 212
    move v8, v4

    .line 213
    move-wide v4, v11

    .line 214
    :goto_6
    invoke-virtual {v6, v4, v5}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    add-int/2addr p0, v2

    .line 221
    move v4, v8

    .line 222
    goto :goto_5

    .line 223
    :cond_7
    new-instance p0, Landroid/animation/AnimatorSet;

    .line 224
    .line 225
    invoke-direct {p0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, v3}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 229
    .line 230
    .line 231
    const-wide/16 v0, 0xfa

    .line 232
    .line 233
    invoke-virtual {p0, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 234
    .line 235
    .line 236
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    .line 237
    .line 238
    sget v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->OVERSCROLL_OVERSHOOT_TENSION:F

    .line 239
    .line 240
    invoke-direct {v0, v1}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v0}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroid/animation/AnimatorSet;->start()V

    .line 247
    .line 248
    .line 249
    :cond_8
    return-void
.end method

.method public final onOptionSelectedToolbar(Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_4

    .line 4
    .line 5
    :cond_0
    const p3, 0x7f0a007d

    .line 6
    .line 7
    .line 8
    if-ne p2, p3, :cond_6

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const/4 p3, 0x0

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    const-string v0, "tracks"

    .line 18
    .line 19
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 24
    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    invoke-static {p2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object p2, p3

    .line 47
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->arguments:Landroid/os/Bundle;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const-string v3, "intent_key_is_playlist_public"

    .line 57
    .line 58
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move v1, v2

    .line 64
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const/4 v4, 0x1

    .line 75
    if-ne v3, v4, :cond_3

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move v4, v2

    .line 79
    :goto_2
    or-int/2addr v1, v4

    .line 80
    new-instance v3, Landroid/os/Bundle;

    .line 81
    .line 82
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 83
    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    const-string v0, "ARGS_METRICS_TARGET_ID"

    .line 88
    .line 89
    if-eqz v1, :cond_4

    .line 90
    .line 91
    invoke-virtual {v3, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    const-string p2, "FavoriteSongs"

    .line 96
    .line 97
    invoke-virtual {v3, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 101
    .line 102
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 103
    .line 104
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-static {p2, v0, v1, v4, p3}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 111
    .line 112
    .line 113
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 114
    .line 115
    new-instance p3, Landroid/view/View;

    .line 116
    .line 117
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->context:Le/i;

    .line 118
    .line 119
    invoke-direct {p3, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2, p1, p3, v2, v3}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 123
    .line 124
    .line 125
    :cond_6
    :goto_4
    return-void
.end method

.method public onPlayNextItemActionSwiped(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 2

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
    if-eqz p1, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 19
    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 23
    .line 24
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/music/common/r;->e0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->postError()V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->putBackSwipedItem(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final pauseMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mMotionMgrRegistry:LY7/b;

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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/epoxy/M;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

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

.method public final setHasNoSearchResults(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->hasNoSearchResults:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHeaderAnimating(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderAnimating:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHeaderExpanded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setInSearchMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setLoadingMoreSearchResults(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isLoadingMoreSearchResults:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPageData(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pageData:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylist(Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    return-void
.end method

.method public final setSoftKeyboardVisibleHeight(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->softKeyboardVisibleHeight:I

    .line 2
    .line 3
    return-void
.end method

.method public final setSuggestedItems$app_fuseRelease(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->suggestedItems:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final shareItem(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V
    .locals 8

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
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 17
    .line 18
    new-instance v7, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Lcom/apple/android/music/metrics/b;->q(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "kind"

    .line 28
    .line 29
    invoke-virtual {v7, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 33
    .line 34
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SHARE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 35
    .line 36
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    move-object v1, p1

    .line 43
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->playlistPageViewController:Lo7/E;

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    invoke-virtual {p0, v1, p2, p3, p1}, Lcom/apple/android/music/common/r;->j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
