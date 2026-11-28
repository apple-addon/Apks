.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/viewmodel/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$a;,
        Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f4\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010%\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008)\n\u0002\u0010#\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0007\u0018\u0000 \u0080\u00032\u00020\u00012\u00020\u0002:\u0002\u0081\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u00120\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008!\u0010\"J\'\u0010\'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010-\u001a\u00020\u00162\u0008\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\u0008-\u0010.J5\u00103\u001a\u00020\u00162\u0008\u0008\u0002\u0010/\u001a\u00020\u001b2\u0008\u0008\u0002\u00100\u001a\u00020\u001b2\u0008\u0008\u0002\u00101\u001a\u00020\u001b2\u0008\u0008\u0002\u00102\u001a\u00020\u001b\u00a2\u0006\u0004\u00083\u00104J\r\u00105\u001a\u00020\u0016\u00a2\u0006\u0004\u00085\u0010\u0018J\r\u00106\u001a\u00020\u001b\u00a2\u0006\u0004\u00086\u00107J)\u0010;\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u00120:2\u0006\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b\u00a2\u0006\u0004\u0008;\u0010<J\r\u0010=\u001a\u00020\u0016\u00a2\u0006\u0004\u0008=\u0010\u0018J\u001d\u0010@\u001a\u00020\u001b2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010B\u00a2\u0006\u0004\u0008C\u0010DJ\r\u0010E\u001a\u00020\u0016\u00a2\u0006\u0004\u0008E\u0010\u0018J\r\u0010F\u001a\u00020\u0016\u00a2\u0006\u0004\u0008F\u0010\u0018J\r\u0010G\u001a\u00020\u0016\u00a2\u0006\u0004\u0008G\u0010\u0018J\u001f\u0010K\u001a\u00020\u001b2\u0008\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$\u00a2\u0006\u0004\u0008K\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008M\u0010NJ\u0019\u0010P\u001a\u00020\u001b2\u0008\u0010O\u001a\u0004\u0018\u00010HH\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010P\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020RH\u0016\u00a2\u0006\u0004\u0008P\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008V\u0010WJ\u0017\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010[\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008[\u0010\\J\u001b\u0010^\u001a\u0004\u0018\u00010\u00132\u0008\u0010]\u001a\u0004\u0018\u00010HH\u0016\u00a2\u0006\u0004\u0008^\u0010_J!\u0010`\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>2\u0008\u0010]\u001a\u0004\u0018\u00010HH\u0016\u00a2\u0006\u0004\u0008`\u0010aJ\u0017\u0010d\u001a\u00020\u00162\u0006\u0010c\u001a\u00020bH\u0016\u00a2\u0006\u0004\u0008d\u0010eJ\"\u0010f\u001a\u00020\u00162\u0008\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0096@\u00a2\u0006\u0004\u0008f\u0010gJ!\u0010h\u001a\u00020\u00162\u0008\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008h\u0010*J\u0019\u0010j\u001a\u00020\u001b2\u0008\u0010i\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008j\u0010kJ!\u0010l\u001a\u00020\u00162\u0008\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008l\u0010*J!\u0010m\u001a\u00020\u00162\u0008\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008m\u0010*J\u000f\u0010n\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008n\u00107J\u0017\u0010p\u001a\u00020\u00162\u0008\u0010o\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008p\u0010qJ\u000f\u0010r\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008r\u0010\u0018J\r\u0010s\u001a\u00020\u0016\u00a2\u0006\u0004\u0008s\u0010\u0018J\u000f\u0010t\u001a\u00020\u0016H\u0014\u00a2\u0006\u0004\u0008t\u0010\u0018J\u0017\u0010v\u001a\u00020\u00162\u0006\u0010u\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008v\u0010\u001eJ\u0017\u0010x\u001a\u00020\u00162\u0008\u0010w\u001a\u0004\u0018\u00010H\u00a2\u0006\u0004\u0008x\u0010yJ\r\u0010z\u001a\u00020\u0016\u00a2\u0006\u0004\u0008z\u0010\u0018J\u000f\u0010{\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008{\u0010\u0018J\u0011\u0010|\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008|\u0010}J\u0019\u0010~\u001a\u00020\u00162\u0008\u0010#\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008~\u0010qJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007fH\u0016\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00162\u0008\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\u0016H\u0016\u00a2\u0006\u0005\u0008\u0086\u0001\u0010\u0018J\u000f\u0010\u0087\u0001\u001a\u00020\u001b\u00a2\u0006\u0005\u0008\u0087\u0001\u00107J\"\u0010\u008a\u0001\u001a\u00020\u00162\u0007\u0010\u0088\u0001\u001a\u00020H2\u0007\u0010\u0089\u0001\u001a\u00020\u001b\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u0016\u00a2\u0006\u0005\u0008\u008c\u0001\u0010\u0018J\u0011\u0010\u008d\u0001\u001a\u00020\u0016H\u0016\u00a2\u0006\u0005\u0008\u008d\u0001\u0010\u0018J\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u008e\u0001\u001a\u00020HH\u0016\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u0016\u00a2\u0006\u0005\u0008\u0091\u0001\u0010\u0018J\u000f\u0010\u0092\u0001\u001a\u00020\u0016\u00a2\u0006\u0005\u0008\u0092\u0001\u0010\u0018J\u001e\u0010\u0095\u0001\u001a\u00030\u0094\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0006\u0008\u0095\u0001\u0010\u0096\u0001J\u0015\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002\u00a2\u0006\u0006\u0008\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u009a\u0001\u0010\u0018J\u001c\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010#\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0006\u0008\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0013H\u0002\u00a2\u0006\u0005\u0008\u009e\u0001\u0010qJ!\u0010\u009f\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0005\u0008\u009f\u0001\u0010*J!\u0010\u00a0\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0005\u0008\u00a0\u0001\u0010*J(\u0010\u00a5\u0001\u001a\u00020\u00162\n\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u00a1\u00012\u0008\u0010\u00a4\u0001\u001a\u00030\u00a3\u0001H\u0002\u00a2\u0006\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001J(\u0010\u00a7\u0001\u001a\u00020\u00162\n\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u00a1\u00012\u0008\u0010\u00a4\u0001\u001a\u00030\u00a3\u0001H\u0002\u00a2\u0006\u0006\u0008\u00a7\u0001\u0010\u00a6\u0001J)\u0010\u00ab\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u00010\u00112\u0008\u0010\u00a9\u0001\u001a\u00030\u00a8\u0001H\u0002\u00a2\u0006\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001J\u001c\u0010\u00ae\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002\u00a2\u0006\u0005\u0008\u00ae\u0001\u0010QJ\u0013\u0010\u00b0\u0001\u001a\u00030\u00af\u0001H\u0002\u00a2\u0006\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001J\u0013\u0010\u00b2\u0001\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001J*\u0010\u00b6\u0001\u001a\u00030\u00a3\u00012\t\u0008\u0002\u0010\u00b4\u0001\u001a\u00020\u001b2\t\u0008\u0002\u0010\u00b5\u0001\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001J\u001c\u0010\u00b8\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002\u00a2\u0006\u0005\u0008\u00b8\u0001\u0010QJ#\u0010\u00b9\u0001\u001a\u00020\u001b2\u0008\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$H\u0002\u00a2\u0006\u0005\u0008\u00b9\u0001\u0010LJ!\u0010\u00bb\u0001\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010\u00ba\u0001H\u0002\u00a2\u0006\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001J$\u0010\u00bd\u0001\u001a\u00020\u00162\u0008\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010i\u001a\u00020\u0013H\u0002\u00a2\u0006\u0006\u0008\u00bd\u0001\u0010\u00be\u0001J\u0011\u0010\u00bf\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u00bf\u0001\u0010\u0018J\u0011\u0010\u00c0\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u00c0\u0001\u0010\u0018J\u0011\u0010\u00c1\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u00c1\u0001\u0010\u0018J\u0015\u0010\u00c2\u0001\u001a\u0005\u0018\u00010\u00a1\u0001H\u0002\u00a2\u0006\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001J\u0011\u0010\u00c4\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u00c4\u0001\u0010\u0018J\u0013\u0010\u00c6\u0001\u001a\u00030\u00c5\u0001H\u0002\u00a2\u0006\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001J\"\u0010\u00ca\u0001\u001a\u00020\u00162\u000e\u0010\u00c9\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u00c8\u0001H\u0002\u00a2\u0006\u0006\u0008\u00ca\u0001\u0010\u00cb\u0001J\u0011\u0010\u00cc\u0001\u001a\u00020\u001bH\u0002\u00a2\u0006\u0005\u0008\u00cc\u0001\u00107J\"\u0010\u00cd\u0001\u001a\u00020\u00162\u000e\u0010\u00c9\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u00c8\u0001H\u0002\u00a2\u0006\u0006\u0008\u00cd\u0001\u0010\u00cb\u0001J\u0011\u0010\u00ce\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u00ce\u0001\u0010\u0018J\u0011\u0010\u00cf\u0001\u001a\u00020\u0016H\u0002\u00a2\u0006\u0005\u0008\u00cf\u0001\u0010\u0018R\u001b\u0010\u00d0\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001R\u001c\u0010\u00d3\u0001\u001a\u0005\u0018\u00010\u00d2\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001R\u001c\u0010\u00d5\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R\u001c\u0010\u00d8\u0001\u001a\u0005\u0018\u00010\u00d7\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d8\u0001\u0010\u00d9\u0001R\u001e\u0010\u00da\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00da\u0001\u0010\u00db\u0001R)\u0010\u00dd\u0001\u001a\u00020\u001b2\u0007\u0010\u00dc\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e\u00a2\u0006\u000f\n\u0006\u0008\u00dd\u0001\u0010\u00de\u0001\u001a\u0005\u0008\u00df\u0001\u00107R)\u0010\u00e0\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00e0\u0001\u0010\u00e1\u0001\u001a\u0005\u0008\u00e2\u0001\u0010}\"\u0005\u0008\u00e3\u0001\u0010qR+\u0010\u00e4\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00e4\u0001\u0010\u00e5\u0001\u001a\u0006\u0008\u00e6\u0001\u0010\u0081\u0001\"\u0006\u0008\u00e7\u0001\u0010\u00e8\u0001R(\u0010]\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0005\u0008]\u0010\u00e9\u0001\u001a\u0006\u0008\u00ea\u0001\u0010\u00eb\u0001\"\u0005\u0008\u00ec\u0001\u0010yR+\u0010\u00ed\u0001\u001a\u0004\u0018\u00010R8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ed\u0001\u0010\u00d1\u0001\u001a\u0006\u0008\u00ee\u0001\u0010\u00ef\u0001\"\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001R*\u0010\u00f2\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f2\u0001\u0010\u00e9\u0001\u001a\u0006\u0008\u00f3\u0001\u0010\u00eb\u0001\"\u0005\u0008\u00f4\u0001\u0010yR*\u0010\u00ad\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00ad\u0001\u0010\u00e9\u0001\u001a\u0006\u0008\u00f5\u0001\u0010\u00eb\u0001\"\u0005\u0008\u00f6\u0001\u0010yR0\u0010\u00f7\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u001f\n\u0006\u0008\u00f7\u0001\u0010\u00f8\u0001\u0012\u0005\u0008\u00fd\u0001\u0010\u0018\u001a\u0006\u0008\u00f9\u0001\u0010\u00fa\u0001\"\u0006\u0008\u00fb\u0001\u0010\u00fc\u0001R\'\u0010\u00fe\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00fe\u0001\u0010\u00de\u0001\u001a\u0005\u0008\u00ff\u0001\u00107\"\u0005\u0008\u0080\u0002\u0010\u001eR&\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020H0\u0081\u00028\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0082\u0002\u0010\u0083\u0002\u001a\u0006\u0008\u0084\u0002\u0010\u0085\u0002R\'\u0010\u0086\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0086\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u0086\u0002\u00107\"\u0005\u0008\u0087\u0002\u0010\u001eR*\u0010\u0088\u0002\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0088\u0002\u0010\u00e9\u0001\u001a\u0006\u0008\u0089\u0002\u0010\u00eb\u0001\"\u0005\u0008\u008a\u0002\u0010yR\'\u0010\u008b\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u008b\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u008b\u0002\u00107\"\u0005\u0008\u008c\u0002\u0010\u001eR\'\u0010\u008d\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u008d\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u008d\u0002\u00107\"\u0005\u0008\u008e\u0002\u0010\u001eR\'\u0010\u008f\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u008f\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u0090\u0002\u00107\"\u0005\u0008\u0091\u0002\u0010\u001eR\'\u0010\u0092\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0092\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u0092\u0002\u00107\"\u0005\u0008\u0093\u0002\u0010\u001eR\'\u0010\u0094\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0094\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u0094\u0002\u00107\"\u0005\u0008\u0095\u0002\u0010\u001eR)\u0010\u0096\u0002\u001a\u00020$8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0096\u0002\u0010\u00f8\u0001\u001a\u0006\u0008\u0097\u0002\u0010\u00fa\u0001\"\u0006\u0008\u0098\u0002\u0010\u00fc\u0001R\u0019\u0010\u0099\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0099\u0002\u0010\u00de\u0001R\"\u0010\u009a\u0002\u001a\u0008\u0012\u0004\u0012\u00020b0:8\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009a\u0002\u0010\u009b\u0002\u001a\u0006\u0008\u009c\u0002\u0010\u009d\u0002R#\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a1\u00010:8\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009e\u0002\u0010\u009b\u0002\u001a\u0006\u0008\u009f\u0002\u0010\u009d\u0002R\"\u0010\u00a0\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u001b0:8\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a0\u0002\u0010\u009b\u0002\u001a\u0006\u0008\u00a1\u0002\u0010\u009d\u0002R#\u0010\u00a3\u0002\u001a\t\u0012\u0004\u0012\u00020\u001b0\u00a2\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a3\u0002\u0010\u00a4\u0002\u001a\u0006\u0008\u00a5\u0002\u0010\u00a6\u0002R*\u0010\u00a7\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u00010\u00a2\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a7\u0002\u0010\u00a4\u0002\u001a\u0006\u0008\u00a8\u0002\u0010\u00a6\u0002R\"\u0010\u00aa\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a9\u00020\u00118\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00aa\u0002\u0010\u00ab\u0002\u001a\u0005\u0008\u00ac\u0002\u0010\u0015R\u001b\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ad\u0002\u0010\u00ae\u0002R+\u0010\u00af\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u00010\u00110\u0081\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00af\u0002\u0010\u0083\u0002R8\u0010\u00b1\u0002\u001a\u0005\u0018\u00010\u00b0\u00022\n\u0010\u00dc\u0001\u001a\u0005\u0018\u00010\u00b0\u00028\u0016@VX\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b1\u0002\u0010\u00b2\u0002\u001a\u0006\u0008\u00b3\u0002\u0010\u00b4\u0002\"\u0006\u0008\u00b5\u0002\u0010\u00b6\u0002R?\u0010\u00b8\u0002\u001a\u0018\u0012\u0004\u0012\u00020H\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020$0\u0081\u0002\u0018\u00010\u00b7\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b8\u0002\u0010\u00b9\u0002\u001a\u0006\u0008\u00ba\u0002\u0010\u00bc\u0001\"\u0006\u0008\u00bb\u0002\u0010\u00bc\u0002R\u001a\u0010\u00be\u0002\u001a\u00030\u00bd\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00be\u0002\u0010\u00bf\u0002R,\u0010\u00c3\u0002\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\u00120:8BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00c0\u0002\u0010\u00c1\u0002\u001a\u0006\u0008\u00c2\u0002\u0010\u009d\u0002R\u0019\u0010\u00c4\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c4\u0002\u0010\u00de\u0001R\u001c\u0010\u00c5\u0002\u001a\u0005\u0018\u00010\u00a8\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c5\u0002\u0010\u00c6\u0002R\u001a\u0010\u00c8\u0002\u001a\u00030\u00c7\u00028\u0002@\u0002X\u0082.\u00a2\u0006\u0008\n\u0006\u0008\u00c8\u0002\u0010\u00c9\u0002R(\u0010\u00ca\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ca\u0002\u0010\u00ab\u0002R*\u0010\u00cb\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00cb\u0002\u0010\u00e9\u0001\u001a\u0006\u0008\u00cc\u0002\u0010\u00eb\u0001\"\u0005\u0008\u00cd\u0002\u0010yR!\u0010\u00ce\u0002\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ce\u0002\u0010\u00db\u0001R(\u0010\u00cf\u0002\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010\u00ba\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cf\u0002\u0010\u00b9\u0002R\u001c\u0010\u00d0\u0002\u001a\u0005\u0018\u00010\u00d7\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d0\u0002\u0010\u00d9\u0001R#\u0010\u00d3\u0002\u001a\u000c\u0012\u0005\u0012\u00030\u00d2\u0002\u0018\u00010\u00d1\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d3\u0002\u0010\u00d4\u0002R\'\u0010\u00d5\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00d5\u0002\u0010\u00de\u0001\u001a\u0005\u0008\u00d6\u0002\u00107\"\u0005\u0008\u00d7\u0002\u0010\u001eR\u0019\u0010\u00d8\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d8\u0002\u0010\u00de\u0001R\u0019\u0010\u00d9\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d9\u0002\u0010\u00de\u0001R$\u0010\u00db\u0002\u001a\n\u0012\u0005\u0012\u00030\u00da\u00020\u00a2\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00db\u0002\u0010\u00a4\u0002\u001a\u0006\u0008\u00dc\u0002\u0010\u00a6\u0002R%\u0010\u00dd\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010\u00da\u0002\u0018\u00010\u00d1\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00dd\u0002\u0010\u00d4\u0002R\u001d\u0010\u00de\u0002\u001a\u0008\u0012\u0004\u0012\u00020H0\u00128\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00de\u0002\u0010\u00db\u0001R&\u0010\u00df\u0002\u001a\u000f\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0\u00ba\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00df\u0002\u0010\u00b9\u0002R\u0019\u0010M\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008M\u0010\u00e0\u0002R#\u0010\u00e1\u0002\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020H0>0:8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e1\u0002\u0010\u009b\u0002R!\u0010\u00e2\u0002\u001a\u0008\u0012\u0004\u0012\u00020R0\u00118\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00e2\u0002\u0010\u00ab\u0002\u001a\u0005\u0008\u00e3\u0002\u0010\u0015R\u001f\u0010\u00e6\u0002\u001a\n\u0012\u0005\u0012\u00030\u00e5\u00020\u00e4\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e6\u0002\u0010\u00c1\u0002R(\u0010\u00e7\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e7\u0002\u0010\u00ab\u0002R \u0010\u00e8\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u00b0\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e8\u0002\u0010\u009b\u0002R$\u0010\u00e9\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u00b0\u00020\u00118\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00e9\u0002\u0010\u00ab\u0002\u001a\u0005\u0008\u00ea\u0002\u0010\u0015R\u0018\u0010\u00ec\u0002\u001a\u00030\u00eb\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ec\u0002\u0010\u00ed\u0002R\u0018\u0010\u00ef\u0002\u001a\u00030\u00ee\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ef\u0002\u0010\u00f0\u0002R%\u0010\u00f1\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u00010\u00d1\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00f1\u0002\u0010\u00d4\u0002R%\u0010\u00f2\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130\u00aa\u00010\u00d1\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00f2\u0002\u0010\u00d4\u0002R*\u0010\u00f3\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00f3\u0002\u0010\u00e9\u0001\u001a\u0006\u0008\u00f4\u0002\u0010\u00eb\u0001\"\u0005\u0008\u00f5\u0002\u0010yR\u0019\u0010\u00f8\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00f6\u0002\u0010\u00f7\u0002R\u0019\u0010\u00fa\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00f9\u0002\u0010\u00f7\u0002R!\u0010\u00ff\u0002\u001a\u00030\u00e5\u00028BX\u0082\u0084\u0002\u00a2\u0006\u0010\u001a\u0006\u0008\u00fb\u0002\u0010\u00fc\u0002*\u0006\u0008\u00fd\u0002\u0010\u00fe\u0002\u00a8\u0006\u0082\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;",
        "Lcom/apple/android/music/common/BaseViewModel;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "pageRenderEvent",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "sessionType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "Landroidx/lifecycle/H;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getSuggestedTracksResult",
        "()Landroidx/lifecycle/H;",
        "",
        "recreatedSearchSessionIfNeeded",
        "()V",
        "refreshData",
        "refreshState",
        "",
        "forceCatalogQuery",
        "reloadData",
        "(Z)V",
        "Lm7/f;",
        "scheme",
        "updateColorScheme",
        "(Lm7/f;)V",
        "item",
        "",
        "uiIndex",
        "isPlaylistItemRemovedFromLibrary",
        "removeItemFromEntities",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V",
        "addItemToEntities",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "Landroid/os/Bundle;",
        "arguments",
        "withArguments",
        "(Landroid/os/Bundle;)V",
        "isItemRemovedFromPlaylist",
        "refreshEntirePlaylist",
        "forceCatalogRequery",
        "isFromReloadData",
        "getPlaylistData",
        "(ZZZZ)V",
        "checkForCollabLink",
        "needSuggestedSongsPicker",
        "()Z",
        "shouldAppend",
        "shouldRefresh",
        "Landroidx/lifecycle/MutableLiveData;",
        "getUserPlaylistSuggestions",
        "(ZZ)Landroidx/lifecycle/MutableLiveData;",
        "saveSuggestedItemsImpressions",
        "",
        "sources",
        "isPersonalMixError",
        "(Ljava/util/Set;)Z",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "updatePlaylistIfNeeded",
        "observeUserPlaylistUpdate",
        "onPageDataSourceInitiated",
        "",
        "storeId",
        "playbackState",
        "updatePlaybackItemState",
        "(Ljava/lang/String;I)Z",
        "metricsPageRenderEvent",
        "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "collectionId",
        "isCurrentCollection",
        "(Ljava/lang/String;)Z",
        "",
        "collectionPid",
        "(J)Z",
        "pos",
        "getItemAtPos",
        "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getSearchResultItems",
        "()Ljava/util/List;",
        "mediaEntity",
        "getSearchItemPos",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "id",
        "getItemById",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getItemIndexesById",
        "(Ljava/lang/String;)Ljava/util/Set;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
        "error",
        "postError",
        "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V",
        "onTrackAddedToLibrary",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateItemInViewModelWhenRemovedFromLibrary",
        "newItem",
        "updateItemInViewModel",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "updateItemWithDownloadStateInViewModel",
        "updateItemAtPosition",
        "isUserCreatedPlaylist",
        "contentItem",
        "isDownloadingCollection",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "invalidateOptionsMenu",
        "syncPlaylistToCloud",
        "onCleared",
        "offlineBannerVisible",
        "setOfflineBannerVisible",
        "searchTerm",
        "getPlaylistWithSearchTermData",
        "(Ljava/lang/String;)V",
        "resetPlaylistSearchMode",
        "reloadFromCloudServiceEvent",
        "getPreviewPlaybackItem",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "updatePreviewPlaybackItem",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "getSuggestedSongsImpressionData",
        "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "",
        "progress",
        "updatePreviewPlayProgress",
        "(F)V",
        "updateCollectionPageExtraSection",
        "isPreviewPlaybackInProgress",
        "socialProfileId",
        "approve",
        "actOnCollabRequest",
        "(Ljava/lang/String;Z)V",
        "clonePlWithNonCollaboratableContent",
        "onCollectionAddedToMediaLibrary",
        "viewKey",
        "isDirectlyRelatedContent",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "checkForCollaborationPlaylistsInMediaLibrary",
        "runPlaylistDownloadsAudit",
        "collection",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "getActionButtonState",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;",
        "getPlaylistSearchSession",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;",
        "refreshPlaylistSearchDataSource",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        "addSuggestedItemToPlaylist",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "removeItemFromSearchPlaylistItems",
        "removeItemFromMainPlaylistItemsWithIndex",
        "addItemToMainPlaylistItemsWithIndex",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "playlistMediaApiResponse",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "queryCmd",
        "submitPlaylistResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V",
        "submitResponse",
        "Lp7/c;",
        "playlistDataSourceFactory",
        "Landroidx/paging/T;",
        "buildPlaylistPageList",
        "(Lp7/c;)Landroidx/lifecycle/H;",
        "url",
        "collabApproveLink",
        "Landroidx/paging/T$d;",
        "getPagedListConfig",
        "()Landroidx/paging/T$d;",
        "resolveFavoritesPlaylistId",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "itemRemovedFromPlaylist",
        "forceRefresh",
        "getQueryCommand",
        "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isCollabJoinLink",
        "updatePlaybackItemStateForSearchResults",
        "",
        "getSearchIdsToIndexForSearch",
        "()Ljava/util/Map;",
        "updateItemAtPositionInSearchResults",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "removePageLiveDataObservers",
        "cancelSearchJobListeners",
        "registerPlaylistSearchPageListener",
        "getPlaylistMediaApiResponse",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "registerPlaylistSearchListener",
        "Lcom/apple/android/music/mediaapi/models/Song;",
        "getEmptyMediaEntity",
        "()Lcom/apple/android/music/mediaapi/models/Song;",
        "",
        "searchEntities",
        "mapSearchResultsIdsToIndex",
        "(Ljava/util/List;)V",
        "hasAdditionalPages",
        "createSearchPagedList",
        "registerSearchPageLiveDataObserver",
        "registerNormalPageLiveDataObserver",
        "newlyClonedPid",
        "Ljava/lang/Long;",
        "LAh/b;",
        "playlistUpdateDisposable",
        "LAh/b;",
        "searchSession",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;",
        "LNj/r0;",
        "populateLibraryArtwork",
        "LNj/r0;",
        "viewsDirectlyRelatedContent",
        "Ljava/util/List;",
        "value",
        "existCollaborationPlaylists",
        "Z",
        "getExistCollaborationPlaylists",
        "itemPreviewed",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getItemPreviewed",
        "setItemPreviewed",
        "suggestionsDataImpressions",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "getSuggestionsDataImpressions",
        "setSuggestionsDataImpressions",
        "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "setId",
        "persistentId",
        "getPersistentId",
        "()Ljava/lang/Long;",
        "setPersistentId",
        "(Ljava/lang/Long;)V",
        "cloudId",
        "getCloudId",
        "setCloudId",
        "getUrl",
        "setUrl",
        "launchMode",
        "I",
        "getLaunchMode",
        "()I",
        "setLaunchMode",
        "(I)V",
        "getLaunchMode$annotations",
        "forceCacheReload",
        "getForceCacheReload",
        "setForceCacheReload",
        "",
        "selectedItemIds",
        "Ljava/util/Set;",
        "getSelectedItemIds",
        "()Ljava/util/Set;",
        "isShowOfflineContentOnly",
        "setShowOfflineContentOnly",
        "highlightedTrackId",
        "getHighlightedTrackId",
        "setHighlightedTrackId",
        "isPlayableOnLoad",
        "setPlayableOnLoad",
        "isAutomaticPlay",
        "setAutomaticPlay",
        "shouldSyncPlaylistToCloud",
        "getShouldSyncPlaylistToCloud",
        "setShouldSyncPlaylistToCloud",
        "isContainerSelected",
        "setContainerSelected",
        "isAddMusicMode",
        "setAddMusicMode",
        "filteredOutItemCount",
        "getFilteredOutItemCount",
        "setFilteredOutItemCount",
        "queryCollaborationData",
        "errorLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getErrorLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "playlistLoadLiveData",
        "getPlaylistLoadLiveData",
        "invalidateOptionMenuLiveData",
        "getInvalidateOptionMenuLiveData",
        "Landroidx/lifecycle/MediatorLiveData;",
        "searchBottomLoadingAnimationLiveData",
        "Landroidx/lifecycle/MediatorLiveData;",
        "getSearchBottomLoadingAnimationLiveData",
        "()Landroidx/lifecycle/MediatorLiveData;",
        "result",
        "getResult",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;",
        "collabUpsellLiveData",
        "Landroidx/lifecycle/H;",
        "getCollabUpsellLiveData",
        "_artworkColorScheme",
        "Lm7/f;",
        "playlistSources",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "data",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "getData",
        "()Lcom/apple/android/music/mediaapi/models/Playlist;",
        "setData",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;)V",
        "",
        "idsToIndex",
        "Ljava/util/Map;",
        "getIdsToIndex",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
        "Lw9/a;",
        "mediaApi",
        "Lw9/a;",
        "mTrackSuggestionsResult$delegate",
        "Lai/k;",
        "getMTrackSuggestionsResult",
        "mTrackSuggestionsResult",
        "isSearchingInPlaylist",
        "dataSourceFactory",
        "Lp7/c;",
        "Lp7/e;",
        "searchDataSourceFactory",
        "Lp7/e;",
        "playlistSearchLiveData",
        "playlistSearchTerm",
        "getPlaylistSearchTerm",
        "setPlaylistSearchTerm",
        "searchItemsResult",
        "idsToIndexSearch",
        "jobSearchResults",
        "Landroidx/lifecycle/K;",
        "LA9/a;",
        "searchPageObserver",
        "Landroidx/lifecycle/K;",
        "hasPendingInvitees",
        "getHasPendingInvitees",
        "setHasPendingInvitees",
        "isEditingCollaborativePlaylist",
        "playlistUpdatedLocally",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "searchResultsMediatorLiveData",
        "getSearchResultsMediatorLiveData",
        "searchResultObserver",
        "views",
        "extraMap",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "selectedItemSateLiveData",
        "plClonedMutableLiveData",
        "getPlClonedMutableLiveData",
        "Lai/k;",
        "LAh/a;",
        "generalDisposableDelegate",
        "playlistLiveData",
        "rawPlaylistLiveData",
        "observablePlaylist",
        "getObservablePlaylist",
        "LZj/a;",
        "mutex",
        "LZj/a;",
        "LNj/D;",
        "getPlaylistErrorHandler",
        "LNj/D;",
        "liveDataObserver",
        "liveSearchDataObserver",
        "playbackStoreId",
        "getPlaybackStoreId",
        "setPlaybackStoreId",
        "getArtworkColorScheme",
        "()Lm7/f;",
        "artworkColorScheme",
        "getColorScheme",
        "colorScheme",
        "getGeneralDisposable",
        "()LAh/a;",
        "getGeneralDisposable$delegate",
        "(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/lang/Object;",
        "generalDisposable",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$a;

.field public static final NUMBER_OF_SUGGESTED_ITEMS_PER_COLUMN:I = 0x5

.field private static final PLAYLIST_PAGE_SIZE:I = 0x64

.field private static final TAG:Ljava/lang/String; = "PlaylistViewModel"

.field private static final VIEW_COLLABORATORS:Ljava/lang/String; = "collaborators"

.field private static final VIEW_CONTRIBUTORS:Ljava/lang/String; = "contributors"

.field private static final VIEW_FRIENDS_LISTENED:Ljava/lang/String; = "friends-who-listened"


# instance fields
.field private _artworkColorScheme:Lm7/f;

.field private cloudId:Ljava/lang/String;

.field private final collabUpsellLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;",
            ">;"
        }
    .end annotation
.end field

.field private data:Lcom/apple/android/music/mediaapi/models/Playlist;

.field private dataSourceFactory:Lp7/c;

.field private final errorLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
            ">;"
        }
    .end annotation
.end field

.field private existCollaborationPlaylists:Z

.field private extraMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private filteredOutItemCount:I

.field private forceCacheReload:Z

.field private final generalDisposableDelegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "LAh/a;",
            ">;"
        }
    .end annotation
.end field

.field private final getPlaylistErrorHandler:LNj/D;

.field private hasPendingInvitees:Z

.field private highlightedTrackId:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private idsToIndexSearch:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isAddMusicMode:Z

.field private isAutomaticPlay:Z

.field private isContainerSelected:Z

.field private isEditingCollaborativePlaylist:Z

.field private isPlayableOnLoad:Z

.field private isSearchingInPlaylist:Z

.field private isShowOfflineContentOnly:Z

.field private itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private jobSearchResults:LNj/r0;

.field private launchMode:I

.field private final liveDataObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final liveSearchDataObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mTrackSuggestionsResult$delegate:Lai/k;

.field private mediaApi:Lw9/a;

.field private metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

.field private final mutex:LZj/a;

.field private newlyClonedPid:Ljava/lang/Long;

.field private final observablePlaylist:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private persistentId:Ljava/lang/Long;

.field private final plClonedMutableLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private playbackStoreId:Ljava/lang/String;

.field private playlistLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field

.field private playlistSearchLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private playlistSearchTerm:Ljava/lang/String;

.field private final playlistSources:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/lifecycle/H<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private playlistUpdateDisposable:LAh/b;

.field private playlistUpdatedLocally:Z

.field private populateLibraryArtwork:LNj/r0;

.field private queryCollaborationData:Z

.field private final rawPlaylistLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private final result:Landroidx/lifecycle/MediatorLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MediatorLiveData<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MediatorLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private searchDataSourceFactory:Lp7/e;

.field private searchItemsResult:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private searchPageObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "LA9/a;",
            ">;"
        }
    .end annotation
.end field

.field private searchResultObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final searchResultsMediatorLiveData:Landroidx/lifecycle/MediatorLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

.field private final selectedItemIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private shouldSyncPlaylistToCloud:Z

.field private suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

.field private url:Ljava/lang/String;

.field private final views:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final viewsDirectlyRelatedContent:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 8

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "contributors"

    .line 20
    .line 21
    const-string p2, "friends-who-listened"

    .line 22
    .line 23
    const-string p3, "collaborators"

    .line 24
    .line 25
    filled-new-array {p2, p3, p1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->viewsDirectlyRelatedContent:Ljava/util/List;

    .line 34
    .line 35
    const-wide/16 p1, 0x0

    .line 36
    .line 37
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->persistentId:Ljava/lang/Long;

    .line 42
    .line 43
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 44
    .line 45
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->selectedItemIds:Ljava/util/Set;

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->queryCollaborationData:Z

    .line 52
    .line 53
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 54
    .line 55
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 66
    .line 67
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 68
    .line 69
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 73
    .line 74
    new-instance p1, Landroidx/lifecycle/MediatorLiveData;

    .line 75
    .line 76
    invoke-direct {p1}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 80
    .line 81
    new-instance p1, Landroidx/lifecycle/MediatorLiveData;

    .line 82
    .line 83
    invoke-direct {p1}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 87
    .line 88
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 89
    .line 90
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->collabUpsellLiveData:Landroidx/lifecycle/H;

    .line 94
    .line 95
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 96
    .line 97
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSources:Ljava/util/Set;

    .line 101
    .line 102
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mediaApi:Lw9/a;

    .line 109
    .line 110
    new-instance p1, LVb/O;

    .line 111
    .line 112
    const/4 p2, 0x1

    .line 113
    invoke-direct {p1, p2}, LVb/O;-><init>(I)V

    .line 114
    .line 115
    .line 116
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mTrackSuggestionsResult$delegate:Lai/k;

    .line 121
    .line 122
    new-instance p1, Landroidx/lifecycle/MediatorLiveData;

    .line 123
    .line 124
    invoke-direct {p1}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 125
    .line 126
    .line 127
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultsMediatorLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 128
    .line 129
    const-string p1, "featured-artists"

    .line 130
    .line 131
    filled-new-array {p1}, [Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-static {p1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 140
    .line 141
    new-instance v0, Lkotlin/Pair;

    .line 142
    .line 143
    const-string p1, "offset"

    .line 144
    .line 145
    const-string p2, "0"

    .line 146
    .line 147
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    new-instance v1, Lkotlin/Pair;

    .line 151
    .line 152
    const-string p1, "limit[tracks]"

    .line 153
    .line 154
    const-string p2, "100"

    .line 155
    .line 156
    invoke-direct {v1, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    const-string p1, "extendedAssetUrls"

    .line 160
    .line 161
    const-string p2, "offers"

    .line 162
    .line 163
    const-string p3, "editorialArtwork"

    .line 164
    .line 165
    const-string p4, "editorialVideo"

    .line 166
    .line 167
    const-string v2, "followState"

    .line 168
    .line 169
    filled-new-array {p1, p2, p3, p4, v2}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    move-object v2, p1

    .line 178
    check-cast v2, Ljava/lang/Iterable;

    .line 179
    .line 180
    const/4 v5, 0x0

    .line 181
    const/4 v6, 0x0

    .line 182
    const-string v3, ","

    .line 183
    .line 184
    const/4 v4, 0x0

    .line 185
    const/16 v7, 0x3e

    .line 186
    .line 187
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    new-instance v2, Lkotlin/Pair;

    .line 192
    .line 193
    const-string p2, "extend"

    .line 194
    .line 195
    invoke-direct {v2, p2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    new-instance v3, Lkotlin/Pair;

    .line 199
    .line 200
    const-string p1, "fields[albums]"

    .line 201
    .line 202
    invoke-direct {v3, p1, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    new-instance v4, Lkotlin/Pair;

    .line 206
    .line 207
    const-string p1, "include[songs]"

    .line 208
    .line 209
    const-string p2, "albums"

    .line 210
    .line 211
    invoke-direct {v4, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    new-instance v5, Lkotlin/Pair;

    .line 215
    .line 216
    const-string p1, "include"

    .line 217
    .line 218
    const-string p2, "tracks,curator"

    .line 219
    .line 220
    invoke-direct {v5, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    new-instance v6, Lkotlin/Pair;

    .line 224
    .line 225
    const-string p1, "omit[resource]"

    .line 226
    .line 227
    const-string p2, "autos"

    .line 228
    .line 229
    invoke-direct {v6, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    filled-new-array/range {v0 .. v6}, [Lkotlin/Pair;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-static {p1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 241
    .line 242
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 243
    .line 244
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    invoke-direct {p1, p2}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 254
    .line 255
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 256
    .line 257
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 258
    .line 259
    .line 260
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->plClonedMutableLiveData:Landroidx/lifecycle/H;

    .line 261
    .line 262
    new-instance p1, Lb9/g;

    .line 263
    .line 264
    const/4 p2, 0x1

    .line 265
    invoke-direct {p1, p2}, Lb9/g;-><init>(I)V

    .line 266
    .line 267
    .line 268
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->generalDisposableDelegate:Lai/k;

    .line 273
    .line 274
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 275
    .line 276
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 277
    .line 278
    .line 279
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->rawPlaylistLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 280
    .line 281
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->observablePlaylist:Landroidx/lifecycle/H;

    .line 282
    .line 283
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mutex:LZj/a;

    .line 288
    .line 289
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 290
    .line 291
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$B;

    .line 292
    .line 293
    invoke-direct {p2, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 294
    .line 295
    .line 296
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistErrorHandler:LNj/D;

    .line 297
    .line 298
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;

    .line 299
    .line 300
    const/4 p2, 0x0

    .line 301
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;-><init>(Ljava/lang/Object;I)V

    .line 302
    .line 303
    .line 304
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->liveDataObserver:Landroidx/lifecycle/K;

    .line 305
    .line 306
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/i;

    .line 307
    .line 308
    const/4 p2, 0x1

    .line 309
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/i;-><init>(Ljava/lang/Object;I)V

    .line 310
    .line 311
    .line 312
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->liveSearchDataObserver:Landroidx/lifecycle/K;

    .line 313
    .line 314
    return-void
.end method

.method public static final synthetic access$addSuggestedItemToPlaylist(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->addSuggestedItemToPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/BaseViewModel;->fetchLibraryArtworksIfNeeded(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mediaApi:Lw9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMutex$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)LZj/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mutex:LZj/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPlaylistUpdatedLocally$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistUpdatedLocally:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getPopulateLibraryArtwork$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->populateLibraryArtwork:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getQueryCommand(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getQueryCommand(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->isCatalogSubmitted()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$resolveFavoritesPlaylistId(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->resolveFavoritesPlaylistId(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setExistCollaborationPlaylists$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->existCollaborationPlaylists:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setNewlyClonedPid$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->newlyClonedPid:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPopulateLibraryArtwork$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->populateLibraryArtwork:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$submitPlaylistResponse(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->submitPlaylistResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final addItemToMainPlaylistItemsWithIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "tracks"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-static {v0}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v2

    .line 36
    :goto_0
    if-gez p2, :cond_1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_1
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-interface {v0, p2, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    if-eqz v0, :cond_3

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    new-array p1, p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    invoke-interface {v0, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    move-object p1, v2

    .line 57
    :goto_1
    invoke-static {p1, v2}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 80
    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setIdsToIndex(Ljava/util/Map;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_5

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-eqz p0, :cond_5

    .line 97
    .line 98
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 103
    .line 104
    if-eqz p0, :cond_5

    .line 105
    .line 106
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 107
    .line 108
    .line 109
    :cond_5
    :goto_2
    return-void
.end method

.method private final addSuggestedItemToPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 52
    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    sget-object v2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->SUGGESTED:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {p2, p1, v2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addSelectedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    sget-object p2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 65
    .line 66
    sget-object v2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-eqz v4, :cond_4

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 75
    .line 76
    .line 77
    move-result-wide v4

    .line 78
    goto :goto_1

    .line 79
    :cond_4
    const-wide/16 v4, 0x0

    .line 80
    .line 81
    :goto_1
    new-instance v6, LM6/d;

    .line 82
    .line 83
    invoke-direct {v6, p2, v2, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 84
    .line 85
    .line 86
    iget-object p2, v6, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 87
    .line 88
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->setFromCollectionLibrary(Z)V

    .line 93
    .line 94
    .line 95
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 96
    .line 97
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-eqz p2, :cond_5

    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    goto :goto_2

    .line 111
    :cond_5
    const-string p2, ""

    .line 112
    .line 113
    :goto_2
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setShouldSyncPlaylistToCloud(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-eqz p0, :cond_8

    .line 121
    .line 122
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-nez v2, :cond_6

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_6
    const/4 v2, 0x0

    .line 132
    invoke-static {p1, v2, v3, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const/4 v2, 0x0

    .line 137
    invoke-virtual {p0, v6, p1, p2, v2}, Lcom/apple/android/medialibrary/library/a;->T(LM6/d;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Z)Lzh/m;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$g;->c:I

    .line 142
    .line 143
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    if-ne p2, v1, :cond_7

    .line 148
    .line 149
    return-object v1

    .line 150
    :cond_7
    :goto_3
    const-string p0, "toSuspendable(...)"

    .line 151
    .line 152
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-object p2

    .line 156
    :cond_8
    :goto_4
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 157
    .line 158
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidMLInstance:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 159
    .line 160
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 161
    .line 162
    .line 163
    return-object p0
.end method

.method public static synthetic b()LAh/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->generalDisposableDelegate$lambda$2()LAh/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final buildPlaylistPageList(Lp7/c;)Landroidx/lifecycle/H;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp7/c;",
            ")",
            "Landroidx/lifecycle/H<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPagedListConfig()Landroidx/paging/T$d;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    const-string v0, "dataSourceFactory"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "config"

    .line 11
    .line 12
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, LNj/k0;->a:LNj/k0;

    .line 16
    .line 17
    sget-object v0, Lr/c;->e:Lr/b;

    .line 18
    .line 19
    invoke-static {v0}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$h;

    .line 24
    .line 25
    invoke-direct {v4, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$h;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)V

    .line 26
    .line 27
    .line 28
    new-instance v5, LT4/x0;

    .line 29
    .line 30
    new-instance p0, Landroidx/paging/i;

    .line 31
    .line 32
    invoke-direct {p0, v7, p1}, Landroidx/paging/i;-><init>(LNj/C;Landroidx/paging/h$b;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v5, v7, p0}, LT4/x0;-><init>(LNj/C;Landroidx/paging/i;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Landroidx/paging/LivePagedList;

    .line 39
    .line 40
    sget-object p0, Lr/c;->d:Lr/a;

    .line 41
    .line 42
    invoke-static {p0}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-direct/range {v0 .. v7}, Landroidx/paging/LivePagedList;-><init>(LNj/G;Ljava/lang/Object;Landroidx/paging/T$d;Landroidx/paging/T$a;Loi/a;LNj/C;LNj/C;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public static synthetic c()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mTrackSuggestionsResult_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final cancelSearchJobListeners()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->jobSearchResults:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->e0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->jobSearchResults:LNj/r0;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->jobSearchResults:LNj/r0;

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMediaApiResponseEventLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchPageObserver:Landroidx/lifecycle/K;

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 42
    .line 43
    invoke-virtual {v2, v0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMediaApiResponseEventLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchPageObserver:Landroidx/lifecycle/K;

    .line 59
    .line 60
    if-eqz v2, :cond_4

    .line 61
    .line 62
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 63
    .line 64
    invoke-virtual {v2, v0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchPageObserver:Landroidx/lifecycle/K;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchPageObserver:Landroidx/lifecycle/K;

    .line 71
    .line 72
    :cond_4
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-interface {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;->searchResultsResponseObservable()Landroidx/lifecycle/H;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultsMediatorLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 85
    .line 86
    invoke-virtual {v2, v0}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 87
    .line 88
    .line 89
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultObserver:Landroidx/lifecycle/K;

    .line 90
    .line 91
    return-void

    .line 92
    :cond_5
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultObserver:Landroidx/lifecycle/K;

    .line 93
    .line 94
    return-void
.end method

.method private final collabApproveLink(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return p0

    .line 5
    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "parse(...)"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "a"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "pending"

    .line 21
    .line 22
    invoke-static {p1, v0, p0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method private final createSearchPagedList(Ljava/util/List;)V
    .locals 10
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
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removePageLiveDataObservers()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lp7/e;

    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, p1, v1}, Lp7/e;-><init>(Ljava/util/List;Lu3/a;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchDataSourceFactory:Lp7/e;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPagedListConfig()Landroidx/paging/T$d;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-string p1, "config"

    .line 20
    .line 21
    invoke-static {v5, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object v3, LNj/k0;->a:LNj/k0;

    .line 25
    .line 26
    sget-object p1, Lr/c;->e:Lr/b;

    .line 27
    .line 28
    invoke-static {p1}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 29
    .line 30
    .line 31
    move-result-object v9

    .line 32
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$o;

    .line 33
    .line 34
    invoke-direct {v6}, Landroidx/paging/T$a;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v7, LT4/x0;

    .line 38
    .line 39
    new-instance p1, Landroidx/paging/i;

    .line 40
    .line 41
    invoke-direct {p1, v9, v0}, Landroidx/paging/i;-><init>(LNj/C;Landroidx/paging/h$b;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v7, v9, p1}, LT4/x0;-><init>(LNj/C;Landroidx/paging/i;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Landroidx/paging/LivePagedList;

    .line 48
    .line 49
    sget-object p1, Lr/c;->d:Lr/a;

    .line 50
    .line 51
    invoke-static {p1}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-direct/range {v2 .. v9}, Landroidx/paging/LivePagedList;-><init>(LNj/G;Ljava/lang/Object;Landroidx/paging/T$d;Landroidx/paging/T$a;Loi/a;LNj/C;LNj/C;)V

    .line 57
    .line 58
    .line 59
    iput-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSearchLiveData:Landroidx/lifecycle/H;

    .line 60
    .line 61
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerSearchPageLiveDataObserver()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->liveSearchDataObserver$lambda$12(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;LA9/a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerPlaylistSearchPageListener$lambda$31(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;LA9/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->liveDataObserver$lambda$11(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerPlaylistSearchListener$lambda$34(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final generalDisposableDelegate$lambda$2()LAh/a;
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

.method private final getEmptyMediaEntity()Lcom/apple/android/music/mediaapi/models/Song;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 2
    .line 3
    const-string v0, "empty_entity_id"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/models/Song;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method private final getGeneralDisposable()LAh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->generalDisposableDelegate:Lai/k;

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

.method private static getGeneralDisposable$delegate(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->generalDisposableDelegate:Lai/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic getLaunchMode$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mTrackSuggestionsResult$delegate:Lai/k;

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

.method private final getPagedListConfig()Landroidx/paging/T$d;
    .locals 1

    .line 1
    new-instance p0, Landroidx/paging/T$d$a;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/paging/T$d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Landroidx/paging/T$d$a;->d:Z

    .line 8
    .line 9
    const/16 v0, 0x28

    .line 10
    .line 11
    iput v0, p0, Landroidx/paging/T$d$a;->c:I

    .line 12
    .line 13
    const/16 v0, 0x3c

    .line 14
    .line 15
    iput v0, p0, Landroidx/paging/T$d$a;->b:I

    .line 16
    .line 17
    const/16 v0, 0x64

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroidx/paging/T$d$a;->b(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/paging/T$d$a;->a()Landroidx/paging/T$d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static synthetic getPlaylistData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZZZILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move p1, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    and-int/lit8 p6, p5, 0x4

    .line 13
    .line 14
    if-eqz p6, :cond_2

    .line 15
    .line 16
    move p3, v0

    .line 17
    :cond_2
    and-int/lit8 p5, p5, 0x8

    .line 18
    .line 19
    if-eqz p5, :cond_3

    .line 20
    .line 21
    move p4, v0

    .line 22
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistData(ZZZZ)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private final getPlaylistMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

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
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->getMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    return-object v1
.end method

.method private final declared-synchronized getPlaylistSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v1, v2, v0, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->createMediaApiPlaylistSearchSession(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return-object v0

    .line 53
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v0
.end method

.method private final getQueryCommand(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p2, p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p3

    .line 6
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;

    .line 7
    .line 8
    iget v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->f:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;

    .line 21
    .line 22
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->f:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-boolean p1, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->c:Z

    .line 37
    .line 38
    iget-object p0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->b:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 39
    .line 40
    iget-object p2, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 41
    .line 42
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    move-object v9, p3

    .line 46
    move-object p3, p0

    .line 47
    move-object p0, p2

    .line 48
    move-object p2, v9

    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-static {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->b(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result p3

    .line 70
    if-eqz p3, :cond_3

    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const-string p3, "filter[personal-mix]"

    .line 82
    .line 83
    invoke-interface {p1, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 87
    .line 88
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 89
    .line 90
    .line 91
    new-instance p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-direct {p2, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-static {p2}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string p2, "playlists"

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withPath(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 111
    .line 112
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    if-eqz p3, :cond_5

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    if-nez p3, :cond_4

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_4
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 135
    .line 136
    .line 137
    move-result-wide v3

    .line 138
    const-wide/16 v5, 0x0

    .line 139
    .line 140
    cmp-long p3, v3, v5

    .line 141
    .line 142
    if-eqz p3, :cond_5

    .line 143
    .line 144
    :goto_1
    new-instance p3, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 154
    .line 155
    .line 156
    move-result-wide v3

    .line 157
    invoke-direct {p3, v3, v4}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(J)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getCloudId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p3

    .line 165
    if-eqz p3, :cond_7

    .line 166
    .line 167
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 168
    .line 169
    .line 170
    move-result p3

    .line 171
    if-nez p3, :cond_6

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_6
    new-instance p3, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getCloudId()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-direct {p3, v1}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_7
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    if-eqz p3, :cond_8

    .line 192
    .line 193
    new-instance p3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 194
    .line 195
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-direct {p3, v1}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_8
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 207
    .line 208
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 209
    .line 210
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 211
    .line 212
    invoke-direct {v1, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p3, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    new-instance p3, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 219
    .line 220
    invoke-direct {p3}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>()V

    .line 221
    .line 222
    .line 223
    :goto_3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 224
    .line 225
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {p3, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    iput-object p0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 233
    .line 234
    iput-object p3, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->b:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 235
    .line 236
    iput-boolean p1, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->c:Z

    .line 237
    .line 238
    iput v2, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$q;->f:I

    .line 239
    .line 240
    invoke-static {p2}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    if-ne p2, v0, :cond_9

    .line 245
    .line 246
    return-object v0

    .line 247
    :cond_9
    :goto_4
    check-cast p2, Ljava/lang/Boolean;

    .line 248
    .line 249
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 250
    .line 251
    .line 252
    move-result p2

    .line 253
    if-eqz p2, :cond_a

    .line 254
    .line 255
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 256
    .line 257
    const-string v0, "friends-who-listened"

    .line 258
    .line 259
    invoke-interface {p2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result p2

    .line 263
    if-nez p2, :cond_a

    .line 264
    .line 265
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 266
    .line 267
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    :cond_a
    iget-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 271
    .line 272
    const/4 v0, 0x0

    .line 273
    if-nez p2, :cond_12

    .line 274
    .line 275
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p2

    .line 279
    if-eqz p2, :cond_f

    .line 280
    .line 281
    invoke-static {p2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_b

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_b
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    invoke-virtual {p2}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 293
    .line 294
    .line 295
    move-result-object p2

    .line 296
    const-string v1, "getPathSegments(...)"

    .line 297
    .line 298
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    check-cast p2, Ljava/lang/Iterable;

    .line 302
    .line 303
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 304
    .line 305
    .line 306
    move-result-object p2

    .line 307
    :cond_c
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    if-eqz v1, :cond_f

    .line 312
    .line 313
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    check-cast v1, Ljava/lang/String;

    .line 318
    .line 319
    const-string v3, "friends-mix"

    .line 320
    .line 321
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    if-nez v3, :cond_d

    .line 326
    .line 327
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    const-string v3, "pl.pm"

    .line 331
    .line 332
    invoke-static {v1, v3, v0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-eqz v1, :cond_c

    .line 337
    .line 338
    :cond_d
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 339
    .line 340
    const-string v1, "contributors"

    .line 341
    .line 342
    invoke-interface {p2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result p2

    .line 346
    if-nez p2, :cond_e

    .line 347
    .line 348
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 349
    .line 350
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    :cond_e
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 354
    .line 355
    const-string v3, "meta[playlists:tracks]"

    .line 356
    .line 357
    invoke-interface {p2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    :cond_f
    :goto_5
    iget-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->queryCollaborationData:Z

    .line 361
    .line 362
    if-eqz p2, :cond_11

    .line 363
    .line 364
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 365
    .line 366
    const-string v1, "collaborators"

    .line 367
    .line 368
    invoke-interface {p2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result p2

    .line 372
    if-nez p2, :cond_10

    .line 373
    .line 374
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 375
    .line 376
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    :cond_10
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 380
    .line 381
    const-string v3, "with"

    .line 382
    .line 383
    const-string v4, "lightProfiles"

    .line 384
    .line 385
    invoke-interface {p2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 389
    .line 390
    const-string v3, "extend[social-profiles]"

    .line 391
    .line 392
    const-string v4, "isOnboarded, followState"

    .line 393
    .line 394
    invoke-interface {p2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 398
    .line 399
    const-string v3, "associate[playlists:tracks]"

    .line 400
    .line 401
    invoke-interface {p2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    :cond_11
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 405
    .line 406
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->views:Ljava/util/List;

    .line 407
    .line 408
    move-object v3, v1

    .line 409
    check-cast v3, Ljava/lang/Iterable;

    .line 410
    .line 411
    const/4 v6, 0x0

    .line 412
    const/4 v7, 0x0

    .line 413
    const-string v4, ","

    .line 414
    .line 415
    const/4 v5, 0x0

    .line 416
    const/16 v8, 0x3e

    .line 417
    .line 418
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    const-string v3, "views"

    .line 423
    .line 424
    invoke-interface {p2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    :cond_12
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 428
    .line 429
    const-string v1, "relate[songs]"

    .line 430
    .line 431
    const-string v3, "artists,albums"

    .line 432
    .line 433
    invoke-interface {p2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 437
    .line 438
    const-string v1, "relate[music-videos]"

    .line 439
    .line 440
    invoke-interface {p2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    new-instance p2, LN6/f$a;

    .line 444
    .line 445
    invoke-direct {p2}, LN6/f$a;-><init>()V

    .line 446
    .line 447
    .line 448
    iput-boolean v0, p2, LN6/h$a;->f:Z

    .line 449
    .line 450
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    if-eqz v1, :cond_13

    .line 455
    .line 456
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 457
    .line 458
    iput-object v1, p2, LN6/h$a;->c:LN6/g$a;

    .line 459
    .line 460
    :cond_13
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isEditingCollaborativePlaylist:Z

    .line 461
    .line 462
    iget-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 463
    .line 464
    if-eqz v1, :cond_14

    .line 465
    .line 466
    if-eqz v3, :cond_14

    .line 467
    .line 468
    move v0, v2

    .line 469
    :cond_14
    iput-boolean v0, p2, LN6/h$a;->l:Z

    .line 470
    .line 471
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 472
    .line 473
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v0, p3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    new-instance v1, LN6/f;

    .line 481
    .line 482
    invoke-direct {v1, p2}, LN6/f;-><init>(LN6/f$a;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 486
    .line 487
    .line 488
    move-result-object p2

    .line 489
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->extraMap:Ljava/util/Map;

    .line 490
    .line 491
    invoke-virtual {p2, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    instance-of p3, p3, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 496
    .line 497
    const/4 v0, 0x2

    .line 498
    if-eqz p3, :cond_17

    .line 499
    .line 500
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    if-nez v1, :cond_16

    .line 505
    .line 506
    if-eqz p1, :cond_15

    .line 507
    .line 508
    goto :goto_6

    .line 509
    :cond_15
    new-instance p1, Ljava/lang/Integer;

    .line 510
    .line 511
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 512
    .line 513
    .line 514
    new-instance v1, Ljava/lang/Integer;

    .line 515
    .line 516
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 517
    .line 518
    .line 519
    filled-new-array {p1, v1}, [Ljava/lang/Integer;

    .line 520
    .line 521
    .line 522
    move-result-object p1

    .line 523
    invoke-static {p1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    goto :goto_7

    .line 528
    :cond_16
    :goto_6
    new-instance p1, Ljava/lang/Integer;

    .line 529
    .line 530
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 531
    .line 532
    .line 533
    invoke-static {p1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 534
    .line 535
    .line 536
    move-result-object p1

    .line 537
    goto :goto_7

    .line 538
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getLaunchMode()I

    .line 539
    .line 540
    .line 541
    move-result p1

    .line 542
    if-nez p1, :cond_18

    .line 543
    .line 544
    new-instance p1, Ljava/lang/Integer;

    .line 545
    .line 546
    invoke-direct {p1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 547
    .line 548
    .line 549
    new-instance v1, Ljava/lang/Integer;

    .line 550
    .line 551
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 552
    .line 553
    .line 554
    filled-new-array {p1, v1}, [Ljava/lang/Integer;

    .line 555
    .line 556
    .line 557
    move-result-object p1

    .line 558
    invoke-static {p1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 559
    .line 560
    .line 561
    move-result-object p1

    .line 562
    goto :goto_7

    .line 563
    :cond_18
    new-instance p1, Ljava/lang/Integer;

    .line 564
    .line 565
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 566
    .line 567
    .line 568
    new-instance v1, Ljava/lang/Integer;

    .line 569
    .line 570
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 571
    .line 572
    .line 573
    filled-new-array {p1, v1}, [Ljava/lang/Integer;

    .line 574
    .line 575
    .line 576
    move-result-object p1

    .line 577
    invoke-static {p1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 578
    .line 579
    .line 580
    move-result-object p1

    .line 581
    :goto_7
    invoke-virtual {p2, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 582
    .line 583
    .line 584
    move-result-object p1

    .line 585
    const/16 p2, 0x8

    .line 586
    .line 587
    const/4 v1, 0x4

    .line 588
    if-eqz p3, :cond_1a

    .line 589
    .line 590
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 591
    .line 592
    .line 593
    move-result p0

    .line 594
    if-eqz p0, :cond_19

    .line 595
    .line 596
    new-instance p0, Ljava/lang/Integer;

    .line 597
    .line 598
    invoke-direct {p0, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 599
    .line 600
    .line 601
    invoke-static {p0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 602
    .line 603
    .line 604
    move-result-object p0

    .line 605
    goto :goto_8

    .line 606
    :cond_19
    new-instance p0, Ljava/lang/Integer;

    .line 607
    .line 608
    invoke-direct {p0, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 609
    .line 610
    .line 611
    new-instance v2, Ljava/lang/Integer;

    .line 612
    .line 613
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 614
    .line 615
    .line 616
    new-instance v0, Ljava/lang/Integer;

    .line 617
    .line 618
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 619
    .line 620
    .line 621
    new-instance v1, Ljava/lang/Integer;

    .line 622
    .line 623
    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 624
    .line 625
    .line 626
    new-instance p2, Ljava/lang/Integer;

    .line 627
    .line 628
    const/16 v3, 0x10

    .line 629
    .line 630
    invoke-direct {p2, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 631
    .line 632
    .line 633
    filled-new-array {p0, v2, v0, v1, p2}, [Ljava/lang/Integer;

    .line 634
    .line 635
    .line 636
    move-result-object p0

    .line 637
    invoke-static {p0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 638
    .line 639
    .line 640
    move-result-object p0

    .line 641
    goto :goto_8

    .line 642
    :cond_1a
    new-instance p0, Ljava/lang/Integer;

    .line 643
    .line 644
    invoke-direct {p0, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 645
    .line 646
    .line 647
    new-instance v2, Ljava/lang/Integer;

    .line 648
    .line 649
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 650
    .line 651
    .line 652
    new-instance v0, Ljava/lang/Integer;

    .line 653
    .line 654
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 655
    .line 656
    .line 657
    new-instance v1, Ljava/lang/Integer;

    .line 658
    .line 659
    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 660
    .line 661
    .line 662
    filled-new-array {p0, v2, v0, v1}, [Ljava/lang/Integer;

    .line 663
    .line 664
    .line 665
    move-result-object p0

    .line 666
    invoke-static {p0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 667
    .line 668
    .line 669
    move-result-object p0

    .line 670
    :goto_8
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 671
    .line 672
    .line 673
    move-result-object p0

    .line 674
    invoke-virtual {p0, p3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 675
    .line 676
    .line 677
    move-result-object p0

    .line 678
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 679
    .line 680
    .line 681
    move-result-object p0

    .line 682
    return-object p0
.end method

.method public static synthetic getQueryCommand$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move p1, v0

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getQueryCommand(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final getSearchIdsToIndexForSearch()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchDataSourceFactory:Lp7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndexSearch:Ljava/util/Map;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method private final hasAdditionalPages()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasAdditionalPages()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_0
    return v1
.end method

.method private final isCollabJoinLink(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return p0

    .line 5
    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "parse(...)"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "a"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "join"

    .line 21
    .line 22
    invoke-static {p1, v0, p0}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method private static final liveDataObserver$lambda$11(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static final liveSearchDataObserver$lambda$12(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isSearchingInPlaylist:Z

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static final mTrackSuggestionsResult_delegate$lambda$1()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final mapSearchResultsIdsToIndex(Ljava/util/List;)V
    .locals 4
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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndexSearch:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndexSearch:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndexSearch:Ljava/util/Map;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 17
    .line 18
    .line 19
    :cond_1
    check-cast p1, Ljava/lang/Iterable;

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_4

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    add-int/lit8 v2, v0, 0x1

    .line 37
    .line 38
    if-ltz v0, :cond_3

    .line 39
    .line 40
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndexSearch:Ljava/util/Map;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/lang/Integer;

    .line 61
    .line 62
    :cond_2
    move v0, v2

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-static {}, Lbi/o;->z()V

    .line 65
    .line 66
    .line 67
    const/4 p0, 0x0

    .line 68
    throw p0

    .line 69
    :cond_4
    return-void
.end method

.method private final refreshPlaylistSearchDataSource()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchItemsResult:Ljava/util/List;

    .line 15
    .line 16
    check-cast v1, Ljava/util/Collection;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-eqz v0, :cond_1

    .line 28
    .line 29
    check-cast v0, Ljava/lang/Iterable;

    .line 30
    .line 31
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->createSearchPagedList(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void

    .line 39
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getEmptyMediaEntity()Lcom/apple/android/music/mediaapi/models/Song;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->createSearchPagedList(Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    return-void
.end method

.method private final registerNormalPageLiveDataObserver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSources:Ljava/util/Set;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSources:Ljava/util/Set;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->liveDataObserver:Landroidx/lifecycle/K;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private final registerPlaylistSearchListener()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultObserver:Landroidx/lifecycle/K;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/j;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/j;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;->searchResultsResponseObservable()Landroidx/lifecycle/H;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultsMediatorLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 35
    .line 36
    invoke-virtual {v2, v1, v0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultObserver:Landroidx/lifecycle/K;

    .line 40
    .line 41
    return-void
.end method

.method private static final registerPlaylistSearchListener$lambda$34(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    :cond_1
    move-object v0, p1

    .line 27
    check-cast v0, Ljava/util/Collection;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchItemsResult:Ljava/util/List;

    .line 43
    .line 44
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mapSearchResultsIdsToIndex(Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->createSearchPagedList(Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    :goto_1
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 52
    .line 53
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchItemsResult:Ljava/util/List;

    .line 58
    .line 59
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mapSearchResultsIdsToIndex(Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getEmptyMediaEntity()Lcom/apple/android/music/mediaapi/models/Song;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->createSearchPagedList(Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private final registerPlaylistSearchPageListener()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchPageObserver:Landroidx/lifecycle/K;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMediaApiResponseEventLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 28
    .line 29
    invoke-virtual {v2, v1, v0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchPageObserver:Landroidx/lifecycle/K;

    .line 33
    .line 34
    return-void
.end method

.method private static final registerPlaylistSearchPageListener$lambda$31(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;LA9/a;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->hasAdditionalPages()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object p1, p1, LA9/a;->a:LA9/b;

    .line 11
    .line 12
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$b;->a:[I

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    aget p1, v1, p1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-eq p1, v1, :cond_3

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    if-eq p1, v1, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    if-eq p1, v0, :cond_1

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    if-ne p1, v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance p0, Lai/n;

    .line 37
    .line 38
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_4

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_4

    .line 77
    .line 78
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 79
    .line 80
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 89
    .line 90
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-nez p1, :cond_4

    .line 101
    .line 102
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    return-void
.end method

.method private final registerSearchPageLiveDataObserver()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSearchLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSources:Ljava/util/Set;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSources:Ljava/util/Set;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->liveSearchDataObserver:Landroidx/lifecycle/K;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p0}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private final removeItemFromMainPlaylistItemsWithIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "tracks"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v0, v2

    .line 30
    :goto_0
    if-eqz v0, :cond_d

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x1

    .line 41
    if-ne v3, v4, :cond_d

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 60
    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    invoke-static {v3}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    move-object v3, v2

    .line 75
    :goto_1
    const/4 v5, 0x0

    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    move v6, v5

    .line 84
    :goto_2
    iget-boolean v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isSearchingInPlaylist:Z

    .line 85
    .line 86
    const/4 v8, -0x1

    .line 87
    if-eqz v7, :cond_7

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    instance-of v6, p2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 94
    .line 95
    if-eqz v6, :cond_3

    .line 96
    .line 97
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_3
    move-object p2, v2

    .line 101
    :goto_3
    if-eqz p2, :cond_4

    .line 102
    .line 103
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    check-cast p2, Ljava/util/Set;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    if-eqz p2, :cond_6

    .line 127
    .line 128
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-ne p1, v4, :cond_6

    .line 137
    .line 138
    if-eqz v3, :cond_5

    .line 139
    .line 140
    invoke-interface {v3, v8}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 145
    .line 146
    :cond_5
    :goto_4
    move p1, v4

    .line 147
    goto :goto_5

    .line 148
    :cond_6
    move p1, v5

    .line 149
    goto :goto_5

    .line 150
    :cond_7
    if-eq p2, v8, :cond_d

    .line 151
    .line 152
    if-lt p2, v6, :cond_8

    .line 153
    .line 154
    goto :goto_8

    .line 155
    :cond_8
    if-eqz v3, :cond_5

    .line 156
    .line 157
    invoke-interface {v3, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :goto_5
    if-eqz v3, :cond_9

    .line 165
    .line 166
    new-array p2, v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 167
    .line 168
    invoke-interface {v3, p2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    check-cast p2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_9
    move-object p2, v2

    .line 176
    :goto_6
    invoke-static {p2, v2}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    if-eqz v2, :cond_a

    .line 187
    .line 188
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    if-eqz v2, :cond_a

    .line 193
    .line 194
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 199
    .line 200
    if-eqz v2, :cond_a

    .line 201
    .line 202
    invoke-virtual {v2, v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setIdsToIndex(Ljava/util/Map;)V

    .line 203
    .line 204
    .line 205
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    if-eqz v0, :cond_b

    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-eqz v0, :cond_b

    .line 216
    .line 217
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 222
    .line 223
    if-eqz v0, :cond_b

    .line 224
    .line 225
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 226
    .line 227
    .line 228
    :cond_b
    if-eqz p1, :cond_c

    .line 229
    .line 230
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isUserCreatedPlaylist()Z

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    if-eqz p1, :cond_c

    .line 235
    .line 236
    goto :goto_7

    .line 237
    :cond_c
    move v4, v5

    .line 238
    :goto_7
    iput-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistUpdatedLocally:Z

    .line 239
    .line 240
    :cond_d
    :goto_8
    return-void
.end method

.method private final removeItemFromSearchPlaylistItems(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchIdsToIndexForSearch()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v2, v3

    .line 30
    :goto_0
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    :goto_1
    if-eqz v2, :cond_4

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    move-object v3, p1

    .line 53
    check-cast v3, Ljava/lang/Integer;

    .line 54
    .line 55
    :cond_2
    if-eqz v3, :cond_3

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/4 p1, -0x1

    .line 63
    :goto_2
    if-ltz p1, :cond_4

    .line 64
    .line 65
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->mapSearchResultsIdsToIndex(Ljava/util/List;)V

    .line 69
    .line 70
    .line 71
    :cond_4
    return-void
.end method

.method private final removePageLiveDataObservers()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSources:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/lifecycle/H;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method private final resolveFavoritesPlaylistId(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_7

    .line 58
    .line 59
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    :try_start_1
    new-instance v2, LN6/i$a;

    .line 69
    .line 70
    invoke-direct {v2}, LN6/i$a;-><init>()V

    .line 71
    .line 72
    .line 73
    sget-object v4, LN6/i$b;->FAVORITES_PLAYLIST:LN6/i$b;

    .line 74
    .line 75
    invoke-virtual {v2, v4}, LN6/i$a;->b(LN6/i$b;)V

    .line 76
    .line 77
    .line 78
    iput-boolean v3, v2, LN6/h$a;->f:Z

    .line 79
    .line 80
    invoke-virtual {v2}, LN6/i$a;->a()LN6/g;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 89
    .line 90
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$y;->d:I

    .line 91
    .line 92
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v1, :cond_4

    .line 97
    .line 98
    return-object v1

    .line 99
    :cond_4
    :goto_1
    const-string v1, "toSuspendable(...)"

    .line 100
    .line 101
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-lez v1, :cond_6

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_6

    .line 122
    .line 123
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_5

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_5
    const/4 v1, 0x0

    .line 131
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setUrl(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setId(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 141
    .line 142
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 143
    .line 144
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 145
    .line 146
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 153
    .line 154
    return-object p0

    .line 155
    :catch_0
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {p1}, LNj/u0;->i(Lei/e;)V

    .line 160
    .line 161
    .line 162
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 163
    .line 164
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 165
    .line 166
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 167
    .line 168
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 175
    .line 176
    return-object p0

    .line 177
    :cond_7
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 178
    .line 179
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 180
    .line 181
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 182
    .line 183
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 190
    .line 191
    return-object p0
.end method

.method private final submitPlaylistResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removePageLiveDataObservers()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->submitResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerNormalPageLiveDataObserver()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final submitResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V
    .locals 3

    .line 1
    new-instance v0, Lp7/c;

    .line 2
    .line 3
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    invoke-direct {v0, v1, p1, p2, v2}, Lp7/c;-><init>(Lu3/a;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Landroidx/lifecycle/MutableLiveData;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->buildPlaylistPageList(Lp7/c;)Landroidx/lifecycle/H;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLiveData:Landroidx/lifecycle/H;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->dataSourceFactory:Lp7/c;

    .line 19
    .line 20
    return-void
.end method

.method private final updateItemAtPositionInSearchResults(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchIdsToIndexForSearch()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/Integer;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isUserCreatedPlaylist()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPositionInPlaylist()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPositionInPlaylist()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-ne p0, p1, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    invoke-interface {v0, p0, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-interface {v0, p0, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_1
    return-void
.end method

.method private final updatePlaybackItemStateForSearchResults(Ljava/lang/String;I)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p2, v1, :cond_1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move p2, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    move p2, v1

    .line 11
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchIdsToIndexForSearch()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_6

    .line 16
    .line 17
    invoke-interface {v2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ne v3, v1, :cond_6

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/lang/Integer;

    .line 32
    .line 33
    if-eqz p1, :cond_6

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 v2, 0x0

    .line 40
    if-eqz p0, :cond_2

    .line 41
    .line 42
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move-object v3, v2

    .line 50
    :goto_2
    if-eqz v3, :cond_3

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-eqz v4, :cond_3

    .line 57
    .line 58
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    move v4, v0

    .line 72
    :goto_3
    if-nez v4, :cond_6

    .line 73
    .line 74
    if-eqz v3, :cond_4

    .line 75
    .line 76
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_4
    if-eqz v2, :cond_6

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaying(Ljava/lang/Boolean;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    invoke-interface {p0, p1, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    return v1

    .line 99
    :cond_6
    return v0
.end method


# virtual methods
.method public final actOnCollabRequest(Ljava/lang/String;Z)V
    .locals 3

    .line 1
    const-string v0, "socialProfileId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/Pair;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object p2, v0

    .line 32
    :goto_0
    if-eqz p2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    if-eqz p2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 48
    .line 49
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$c;

    .line 50
    .line 51
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$d;

    .line 55
    .line 56
    invoke-direct {v1, p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$d;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;[Lkotlin/Pair;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    const/4 p0, 0x2

    .line 60
    invoke-static {p2, v2, v0, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public addItemToEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 9

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    const-string v2, "tracks"

    .line 48
    .line 49
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    array-length v0, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v0, -0x1

    .line 66
    :goto_1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->addItemToMainPlaylistItemsWithIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    move-object v5, v0

    .line 78
    check-cast v5, Ljava/util/List;

    .line 79
    .line 80
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 85
    .line 86
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$e;

    .line 87
    .line 88
    invoke-direct {v8, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 89
    .line 90
    .line 91
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;

    .line 92
    .line 93
    const/4 v7, 0x0

    .line 94
    move-object v3, p0

    .line 95
    move-object v4, p1

    .line 96
    move v6, p2

    .line 97
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;ILkotlin/coroutines/Continuation;)V

    .line 98
    .line 99
    .line 100
    const/4 p0, 0x2

    .line 101
    invoke-static {v0, v8, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final checkForCollabLink()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->newlyClonedPid:Ljava/lang/Long;

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 11
    .line 12
    .line 13
    move-result-wide v3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-wide v3, v1

    .line 16
    :goto_0
    cmp-long v0, v3, v1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    if-lez v0, :cond_1

    .line 20
    .line 21
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->newlyClonedPid:Ljava/lang/Long;

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->collabUpsellLiveData:Landroidx/lifecycle/H;

    .line 26
    .line 27
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->INVITATION_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isCollabJoinLink(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_8

    .line 51
    .line 52
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->y(Landroid/content/Context;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_8

    .line 63
    .line 64
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 65
    .line 66
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_U13:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 67
    .line 68
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isCollabJoinLink(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    invoke-static {}, LA/b;->g()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    sget-object v0, LQb/a;->a:LQb/a;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-static {}, LQb/a;->h()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_3

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    invoke-static {}, LQb/a;->h()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_5

    .line 108
    .line 109
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    const/4 v2, 0x1

    .line 122
    if-ne v0, v2, :cond_4

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_4
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 126
    .line 127
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 128
    .line 129
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_5
    :goto_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 141
    .line 142
    sget-object v2, LXj/b;->b:LXj/b;

    .line 143
    .line 144
    sget-object v3, LNj/D$a;->a:LNj/D$a;

    .line 145
    .line 146
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$i;

    .line 147
    .line 148
    invoke-direct {v4, v3}, Lei/a;-><init>(Lei/e$b;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2, v4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;

    .line 156
    .line 157
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 158
    .line 159
    .line 160
    const/4 p0, 0x2

    .line 161
    invoke-static {v0, v2, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_6
    :goto_2
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 166
    .line 167
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_SHOW_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 168
    .line 169
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->collabApproveLink(Ljava/lang/String;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_8

    .line 185
    .line 186
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 187
    .line 188
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->collabUpsellLiveData:Landroidx/lifecycle/H;

    .line 189
    .line 190
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->APPROVE_COLLAB_REQUEST:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 191
    .line 192
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_8
    return-void
.end method

.method public final checkForCollaborationPlaylistsInMediaLibrary()V
    .locals 4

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
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 23
    .line 24
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$k;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$l;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$l;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x2

    .line 36
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final clonePlWithNonCollaboratableContent()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 6
    .line 7
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$m;

    .line 8
    .line 9
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$n;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$n;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x2

    .line 19
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f140245

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 12
    .line 13
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 14
    .line 15
    invoke-direct {p0, p1, v1, v2, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-eqz v0, :cond_b

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 p1, 0x0

    .line 44
    :goto_0
    if-nez p1, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 53
    .line 54
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 55
    .line 56
    invoke-direct {p0, p1, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 57
    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-eqz p0, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v4, 0x2

    .line 71
    if-ne v0, v4, :cond_4

    .line 72
    .line 73
    move v0, v3

    .line 74
    goto :goto_1

    .line 75
    :cond_4
    move v0, v2

    .line 76
    :goto_1
    sget-object v4, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->o(Lcom/apple/android/music/mediaapi/models/Playlist;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p0, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-ne v4, v3, :cond_5

    .line 92
    .line 93
    move v4, v3

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    move v4, v2

    .line 96
    :goto_2
    if-eqz p0, :cond_6

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    const/4 v5, 0x4

    .line 103
    if-ne p0, v5, :cond_6

    .line 104
    .line 105
    move p0, v3

    .line 106
    goto :goto_3

    .line 107
    :cond_6
    move p0, v2

    .line 108
    :goto_3
    if-eqz p1, :cond_7

    .line 109
    .line 110
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 111
    .line 112
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 113
    .line 114
    const v0, 0x7f140247

    .line 115
    .line 116
    .line 117
    invoke-direct {p0, p1, v0, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_7
    const p1, 0x7f140246

    .line 122
    .line 123
    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 127
    .line 128
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 129
    .line 130
    invoke-direct {p0, v0, p1, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_8
    if-eqz v4, :cond_9

    .line 135
    .line 136
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 137
    .line 138
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->DOWNLOAD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 139
    .line 140
    invoke-direct {p0, v0, p1, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 141
    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_9
    if-eqz p0, :cond_a

    .line 145
    .line 146
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 147
    .line 148
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->LOADING:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 149
    .line 150
    invoke-direct {p0, p1, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_a
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 155
    .line 156
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 157
    .line 158
    invoke-direct {p0, p1, v1, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 159
    .line 160
    .line 161
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    return-object p0

    .line 165
    :cond_b
    :goto_5
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 166
    .line 167
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/a;->ADD:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 168
    .line 169
    invoke-direct {p0, p1, v1, v3, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;IZZ)V

    .line 170
    .line 171
    .line 172
    return-object p0
.end method

.method public getArtworkColorScheme()Lm7/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->_artworkColorScheme:Lm7/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCollabUpsellLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->collabUpsellLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public getColorScheme()Lm7/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->_artworkColorScheme:Lm7/f;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lm7/c;->g:Lm7/c$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p0, Lja/c;->X:Lai/t;

    .line 13
    .line 14
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LQj/x0;

    .line 19
    .line 20
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public bridge synthetic getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    move-result-object p0

    return-object p0
.end method

.method public getData()Lcom/apple/android/music/mediaapi/models/Playlist;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->data:Lcom/apple/android/music/mediaapi/models/Playlist;

    return-object p0
.end method

.method public final getErrorLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExistCollaborationPlaylists()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->existCollaborationPlaylists:Z

    .line 2
    .line 3
    return p0
.end method

.method public getFilteredOutItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->filteredOutItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getForceCacheReload()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->forceCacheReload:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHasPendingInvitees()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->hasPendingInvitees:Z

    .line 2
    .line 3
    return p0
.end method

.method public getHighlightedTrackId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->highlightedTrackId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdsToIndex()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInvalidateOptionMenuLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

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
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    const-string v0, "tracks"

    .line 21
    .line 22
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    aget-object p0, p0, p1

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    return-object v1
.end method

.method public getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    if-eqz p1, :cond_7

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchIdsToIndexForSearch()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-object v3, v0

    .line 25
    check-cast v3, Ljava/util/Collection;

    .line 26
    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/lang/Integer;

    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-ltz v3, :cond_2

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_0
    move-object v0, v1

    .line 71
    :goto_1
    if-nez v0, :cond_3

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const-string v3, "tracks"

    .line 82
    .line 83
    if-eqz v2, :cond_4

    .line 84
    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-eqz v2, :cond_4

    .line 90
    .line 91
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 96
    .line 97
    if-eqz v2, :cond_4

    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    goto :goto_3

    .line 104
    :cond_4
    move-object v2, v1

    .line 105
    :goto_3
    if-nez v0, :cond_6

    .line 106
    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Ljava/util/Set;

    .line 114
    .line 115
    if-eqz p1, :cond_5

    .line 116
    .line 117
    check-cast p1, Ljava/lang/Iterable;

    .line 118
    .line 119
    invoke-static {p1}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Ljava/lang/Integer;

    .line 124
    .line 125
    if-eqz p1, :cond_5

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-eqz p0, :cond_5

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    if-eqz p0, :cond_5

    .line 142
    .line 143
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 148
    .line 149
    if-eqz p0, :cond_5

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_5

    .line 156
    .line 157
    invoke-static {p1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    return-object p0

    .line 164
    :cond_5
    return-object v1

    .line 165
    :cond_6
    return-object v0

    .line 166
    :cond_7
    return-object v1
.end method

.method public getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Set;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    return-object v0
.end method

.method public final getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLaunchMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->launchMode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getObservablePlaylist()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->observablePlaylist:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPersistentId()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->persistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlClonedMutableLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->plClonedMutableLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaybackStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playbackStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistData(ZZZZ)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->canLoadContent()Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->canLoadContent()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v7

    .line 26
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v10, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistErrorHandler:LNj/D;

    .line 31
    .line 32
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    move-object v2, p0

    .line 36
    move v3, p1

    .line 37
    move v4, p2

    .line 38
    move v5, p3

    .line 39
    move v6, p4

    .line 40
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZZZJLkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x2

    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-static {v0, v10, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final getPlaylistLoadLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getPlaylistWithSearchTermData(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->recreatedSearchSessionIfNeeded()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isSearchingInPlaylist:Z

    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSearchTerm:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerPlaylistSearchPageListener()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerPlaylistSearchListener()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-interface {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;->searchPlaylistItems(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    :goto_0
    return-void
.end method

.method public getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResult()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->result:Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchBottomLoadingAnimationLiveData()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchBottomLoadingAnimationLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 2

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, -0x1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    const-string v1, "tracks"

    .line 26
    .line 27
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 32
    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Ljava/util/Set;

    .line 46
    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    check-cast p0, Ljava/lang/Iterable;

    .line 50
    .line 51
    invoke-static {p0}, Lbi/v;->c0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Ljava/lang/Integer;

    .line 56
    .line 57
    if-eqz p0, :cond_0

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0

    .line 64
    :cond_0
    return v0
.end method

.method public getSearchResultItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchDataSourceFactory:Lp7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchItemsResult:Ljava/util/List;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final getSearchResultsMediatorLiveData()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchResultsMediatorLiveData:Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSelectedItemIds()Ljava/util/Set;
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->selectedItemIds:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShouldSyncPlaylistToCloud()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->shouldSyncPlaylistToCloud:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestedTracksResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserPlaylistSuggestions(ZZ)Landroidx/lifecycle/MutableLiveData;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "limit"

    .line 4
    .line 5
    const-string v2, "25"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lkotlin/Pair;

    .line 11
    .line 12
    const-string v2, "types"

    .line 13
    .line 14
    const-string v3, "songs"

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v3, "meta"

    .line 22
    .line 23
    const-string v4, "source"

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lkotlin/Pair;

    .line 29
    .line 30
    const-string v4, "contexts"

    .line 31
    .line 32
    const-string v5, "playlist-suggested-songs"

    .line 33
    .line 34
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v4, Lkotlin/Pair;

    .line 38
    .line 39
    const-string v5, "platform"

    .line 40
    .line 41
    const-string v6, "android"

    .line 42
    .line 43
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    filled-new-array {v0, v1, v2, v3, v4}, [Lkotlin/Pair;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    if-nez p2, :cond_2

    .line 84
    .line 85
    if-nez p1, :cond_2

    .line 86
    .line 87
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 93
    .line 94
    const/4 v7, 0x0

    .line 95
    if-nez p2, :cond_4

    .line 96
    .line 97
    new-instance p2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-eqz v1, :cond_3

    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    goto :goto_0

    .line 116
    :cond_3
    move-object v1, v7

    .line 117
    :goto_0
    new-instance v2, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 118
    .line 119
    const-string v4, "playlists"

    .line 120
    .line 121
    invoke-direct {v2, v0, v4}, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-direct {p2, v1, v2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V

    .line 125
    .line 126
    .line 127
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 128
    .line 129
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 130
    .line 131
    if-eqz p2, :cond_5

    .line 132
    .line 133
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->getRequestBodyWithImpressions()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    goto :goto_1

    .line 138
    :cond_5
    move-object p2, v7

    .line 139
    :goto_1
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    sget-object v0, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 144
    .line 145
    const-string v0, "application/json"

    .line 146
    .line 147
    invoke-static {v0}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {p2, v0}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 160
    .line 161
    sget-object v0, LXj/b;->b:LXj/b;

    .line 162
    .line 163
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 164
    .line 165
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$r;

    .line 166
    .line 167
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;

    .line 175
    .line 176
    const/4 v6, 0x0

    .line 177
    move-object v2, p0

    .line 178
    move v5, p1

    .line 179
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$s;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Ljava/util/LinkedHashMap;Ljk/B;ZLkotlin/coroutines/Continuation;)V

    .line 180
    .line 181
    .line 182
    const/4 p0, 0x2

    .line 183
    invoke-static {p2, v0, v7, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 184
    .line 185
    .line 186
    invoke-direct {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    return-object p0
.end method

.method public invalidateOptionsMenu()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->invalidateOptionMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public isAutomaticPlay()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAutomaticPlay:Z

    .line 2
    .line 3
    return p0
.end method

.method public isContainerSelected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isContainerSelected:Z

    .line 2
    .line 3
    return p0
.end method

.method public isCurrentCollection(J)Z
    .locals 4

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_2

    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long p0, v0, p1

    if-nez p0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_1
    const/4 p0, 0x0

    return p0
.end method

.method public isCurrentCollection(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 2

    .line 1
    const-string v0, "viewKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->viewsDirectlyRelatedContent:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    return-object v1
.end method

.method public final isDownloadingCollection(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    cmp-long p0, v0, v2

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    :goto_0
    const/4 p0, 0x0

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    instance-of v1, p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    move-object v0, p0

    .line 56
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 57
    .line 58
    :cond_1
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->n(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_2

    .line 69
    .line 70
    const/4 p1, 0x2

    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public final isPersonalMixError(Ljava/util/Set;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public isPlayableOnLoad()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isPlayableOnLoad:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPreviewPlaybackInProgress()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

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

.method public isShowOfflineContentOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public isUserCreatedPlaylist()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCanRemoveItems()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_1
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public metricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final needSuggestedSongsPicker()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isUserCreatedPlaylist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final observeUserPlaylistUpdate()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistUpdateDisposable:LAh/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LAh/b;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    :goto_0
    return-void

    .line 19
    :cond_1
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 20
    .line 21
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->s:LXh/b;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$t;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$t;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$u;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$u;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)V

    .line 43
    .line 44
    .line 45
    sget-object v2, LFh/a;->e:LFh/a$j;

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getGeneralDisposable()LAh/a;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, v0}, LAh/a;->c(LAh/b;)Z

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistUpdateDisposable:LAh/b;

    .line 59
    .line 60
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removePageLiveDataObservers()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->cancelSearchJobListeners()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->syncPlaylistToCloud()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->generalDisposableDelegate:Lai/k;

    .line 14
    .line 15
    invoke-interface {v0}, Lai/k;->isInitialized()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getGeneralDisposable()LAh/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, LAh/a;->d()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->release()V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public onCollectionAddedToMediaLibrary()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseViewModel;->updateLibraryAttributesForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onPageDataSourceInitiated()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playbackStoreId:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->getCurrentPlaybackState()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->f:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->c:I

    .line 37
    .line 38
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 41
    .line 42
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const/4 p3, 0x0

    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-virtual {p1, p3, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    move-object v2, p3

    .line 67
    :goto_1
    instance-of v4, v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 68
    .line 69
    if-eqz v4, :cond_4

    .line 70
    .line 71
    move-object p3, v2

    .line 72
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    .line 73
    .line 74
    :cond_4
    invoke-static {p3}, LF9/o;->n(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 79
    .line 80
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    iput p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->c:I

    .line 83
    .line 84
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->f:I

    .line 85
    .line 86
    invoke-static {p3, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    if-ne p3, v1, :cond_5

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_5
    :goto_2
    check-cast p3, Ljava/lang/Long;

    .line 94
    .line 95
    if-eqz p3, :cond_7

    .line 96
    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 106
    .line 107
    .line 108
    move-result-wide v1

    .line 109
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 110
    .line 111
    .line 112
    :cond_6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 113
    .line 114
    .line 115
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method

.method public postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->errorLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final declared-synchronized recreatedSearchSessionIfNeeded()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 3
    .line 4
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 26
    .line 27
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move-object v1, v3

    .line 38
    :goto_0
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->getMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    :cond_1
    if-eqz v0, :cond_2

    .line 45
    .line 46
    if-eq v3, v0, :cond_2

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistLoadLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->cancelSearchJobListeners()V

    .line 66
    .line 67
    .line 68
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly()Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-interface {v1, v2, v0, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->createMediaApiPlaylistSearchSession(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    :cond_2
    monitor-exit p0

    .line 93
    return-void

    .line 94
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    throw v0
.end method

.method public refreshData()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isSearchingInPlaylist:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removePageLiveDataObservers()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerNormalPageLiveDataObserver()V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->dataSourceFactory:Lp7/c;

    .line 28
    .line 29
    if-eqz p0, :cond_4

    .line 30
    .line 31
    iget-object v0, p0, Lp7/c;->c:Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 38
    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-static {v3, v2}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    const-string v3, "tracks"

    .line 63
    .line 64
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 69
    .line 70
    if-eqz v2, :cond_1

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_1

    .line 77
    .line 78
    invoke-static {v2}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    const/4 v2, 0x0

    .line 84
    :goto_0
    new-instance v3, Lp7/b;

    .line 85
    .line 86
    iget-object v4, p0, Lp7/c;->a:Lu3/a;

    .line 87
    .line 88
    invoke-direct {v3, v4, v2, v1}, Lp7/b;-><init>(Lu3/a;Ljava/util/ArrayList;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 89
    .line 90
    .line 91
    iget-object v2, p0, Lp7/c;->d:Landroidx/paging/e0;

    .line 92
    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    invoke-virtual {v2}, Landroidx/paging/h;->c()V

    .line 96
    .line 97
    .line 98
    :cond_2
    iput-object v3, p0, Lp7/c;->d:Landroidx/paging/e0;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_3
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removePageLiveDataObservers()V

    .line 105
    .line 106
    .line 107
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerSearchPageLiveDataObserver()V

    .line 108
    .line 109
    .line 110
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshPlaylistSearchDataSource()V

    .line 111
    .line 112
    .line 113
    :cond_4
    return-void
.end method

.method public refreshState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->selectedItemSateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public reloadData(Z)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setForceCacheReload(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultItems()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isSearchingInPlaylist:Z

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    move-object v1, p0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removePageLiveDataObservers()V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->registerNormalPageLiveDataObserver()V

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v5, 0x1

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v6, 0x3

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v1, p0

    .line 35
    move v4, p1

    .line 36
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZZZILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :goto_0
    invoke-direct {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshPlaylistSearchDataSource()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object v1, p0

    .line 45
    :goto_1
    iget-boolean p0, v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 46
    .line 47
    if-nez p0, :cond_3

    .line 48
    .line 49
    invoke-static {v1}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 54
    .line 55
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$w;

    .line 56
    .line 57
    invoke-direct {v0, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 58
    .line 59
    .line 60
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$x;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-direct {p1, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$x;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    const/4 v1, 0x2

    .line 67
    invoke-static {p0, v0, v2, p1, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isUserCreatedPlaylist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->reloadData(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    const/4 p3, 0x1

    .line 15
    invoke-virtual {p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setShouldSyncPlaylistToCloud(Z)V

    .line 16
    .line 17
    .line 18
    sget-object p3, Lja/Y;->a:Lja/Y;

    .line 19
    .line 20
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    sget-object v0, Lja/Y;->C:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lja/Y;->B:LO2/e$a;

    .line 38
    .line 39
    invoke-virtual {p3, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    check-cast p3, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    invoke-static {}, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->values()[Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-ltz p3, :cond_0

    .line 54
    .line 55
    array-length v2, v1

    .line 56
    if-ge p3, v2, :cond_0

    .line 57
    .line 58
    aget-object v0, v1, p3

    .line 59
    .line 60
    :cond_0
    sget-object p3, Lcom/apple/android/medialibrary/library/MediaLibrary$b;->AddToPlaylistBehaviorAddToPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 61
    .line 62
    if-eq v0, p3, :cond_2

    .line 63
    .line 64
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removeItemFromMainPlaylistItemsWithIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removeItemFromSearchPlaylistItems(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removeItemFromMainPlaylistItemsWithIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 72
    .line 73
    .line 74
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removeItemFromSearchPlaylistItems(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final resetPlaylistSearchMode()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->searchItemsResult:Ljava/util/List;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndexSearch:Ljava/util/Map;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSearchTerm:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isSearchingInPlaylist:Z

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->cancelSearchJobListeners()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final runPlaylistDownloadsAudit()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide v2, v0

    .line 21
    :goto_0
    cmp-long p0, v2, v0

    .line 22
    .line 23
    if-lez p0, :cond_1

    .line 24
    .line 25
    sget-object p0, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object v0, Lcom/apple/android/music/utils/s$a;->PLAYLIST:Lcom/apple/android/music/utils/s$a;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {p0, v0, v2, v3, v1}, Lcom/apple/android/music/utils/s;->f(Lcom/apple/android/music/utils/s$a;JZ)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final saveSuggestedItemsImpressions()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->isSuggestionsDataEmpty()Z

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
    goto :goto_1

    .line 13
    :cond_0
    new-instance v0, Lkotlin/Pair;

    .line 14
    .line 15
    const-string v1, "types"

    .line 16
    .line 17
    const-string v2, "songs"

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lkotlin/Pair;

    .line 23
    .line 24
    const-string v2, "action"

    .line 25
    .line 26
    const-string v3, "save"

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lkotlin/Pair;

    .line 32
    .line 33
    const-string v3, "contexts"

    .line 34
    .line 35
    const-string v4, "playlist-suggested-songs"

    .line 36
    .line 37
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, Lkotlin/Pair;

    .line 41
    .line 42
    const-string v4, "platform"

    .line 43
    .line 44
    const-string v5, "android"

    .line 45
    .line 46
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [Lkotlin/Pair;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->getRequestBodyWithImpressions()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v1, v2

    .line 68
    :goto_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sget-object v3, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 73
    .line 74
    const-string v3, "application/json"

    .line 75
    .line 76
    invoke-static {v3}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v1, v3}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 89
    .line 90
    sget-object v4, LXj/b;->b:LXj/b;

    .line 91
    .line 92
    sget-object v5, LNj/D$a;->a:LNj/D$a;

    .line 93
    .line 94
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$z;

    .line 95
    .line 96
    invoke-direct {v6, v5}, Lei/a;-><init>(Lei/e$b;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v6}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$A;

    .line 104
    .line 105
    invoke-direct {v5, p0, v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$A;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Ljava/util/LinkedHashMap;Ljk/B;Lkotlin/coroutines/Continuation;)V

    .line 106
    .line 107
    .line 108
    const/4 p0, 0x2

    .line 109
    invoke-static {v3, v4, v2, v5, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 110
    .line 111
    .line 112
    :cond_2
    :goto_1
    return-void
.end method

.method public final sessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public setAutomaticPlay(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAutomaticPlay:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setContainerSelected(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isContainerSelected:Z

    .line 2
    .line 3
    return-void
.end method

.method public setData(Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->data:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->rawPlaylistLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setFilteredOutItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->filteredOutItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setForceCacheReload(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->forceCacheReload:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasPendingInvitees(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->hasPendingInvitees:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHighlightedTrackId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->highlightedTrackId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setIdsToIndex(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public setLaunchMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->launchMode:I

    .line 2
    .line 3
    return-void
.end method

.method public setOfflineBannerVisible(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setPersistentId(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->persistentId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayableOnLoad(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isPlayableOnLoad:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaybackStoreId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playbackStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->playlistSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShouldSyncPlaylistToCloud(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->shouldSyncPlaylistToCloud:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShowOfflineContentOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isShowOfflineContentOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSuggestionsDataImpressions(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->suggestionsDataImpressions:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final syncPlaylistToCloud()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getShouldSyncPlaylistToCloud()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    :goto_1
    return-void

    .line 26
    :cond_2
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 27
    .line 28
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$C;

    .line 29
    .line 30
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$D;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$D;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x2

    .line 44
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public updateCollectionPageExtraSection()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final updateColorScheme(Lm7/f;)V
    .locals 1

    .line 1
    const-string v0, "scheme"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p1, Lm7/c;->a:I

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->_artworkColorScheme:Lm7/f;

    .line 12
    .line 13
    return-void
.end method

.method public updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 19
    .line 20
    if-eqz v0, :cond_8

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_0

    .line 30
    :cond_3
    move-object v2, v1

    .line 31
    :goto_0
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v2, 0x1

    .line 36
    if-ne v0, v2, :cond_8

    .line 37
    .line 38
    const/4 v0, -0x1

    .line 39
    if-eq p2, v0, :cond_8

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v2, "tracks"

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    array-length v0, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    const/4 v0, 0x0

    .line 72
    :goto_1
    if-le p2, v0, :cond_5

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_5
    if-eqz p1, :cond_6

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :cond_6
    if-eqz v1, :cond_8

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_7

    .line 94
    .line 95
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 100
    .line 101
    if-eqz v0, :cond_7

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_7

    .line 108
    .line 109
    aput-object v1, v0, p2

    .line 110
    .line 111
    :cond_7
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemAtPositionInSearchResults(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 112
    .line 113
    .line 114
    :cond_8
    :goto_2
    return-void
.end method

.method public updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Ljava/util/Collection;

    .line 15
    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    check-cast p1, Ljava/lang/Iterable;

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    const/4 p0, 0x1

    .line 58
    return p0

    .line 59
    :cond_4
    :goto_2
    const/4 p0, 0x0

    .line 60
    return p0
.end method

.method public updateItemInViewModelWhenRemovedFromLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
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
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isUserCreatedPlaylist()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/4 v0, -0x1

    .line 18
    if-eq p2, v0, :cond_2

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removeItemFromMainPlaylistItemsWithIndex(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->removeItemFromSearchPlaylistItems(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final updatePlaybackItemState(Ljava/lang/String;I)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_c

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaybackItemStateForSearchResults(Ljava/lang/String;I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v2, "tracks"

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 19
    .line 20
    if-eqz v5, :cond_2

    .line 21
    .line 22
    invoke-interface {v5, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-ne v5, v3, :cond_2

    .line 27
    .line 28
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->idsToIndex:Ljava/util/Map;

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    invoke-interface {v5, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Ljava/util/Set;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move-object p1, v4

    .line 40
    :goto_0
    move-object v5, p1

    .line 41
    check-cast v5, Ljava/util/Collection;

    .line 42
    .line 43
    if-eqz v5, :cond_3

    .line 44
    .line 45
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    if-eqz v5, :cond_3

    .line 57
    .line 58
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    if-eqz v5, :cond_3

    .line 63
    .line 64
    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 69
    .line 70
    if-eqz v5, :cond_3

    .line 71
    .line 72
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-eqz v5, :cond_3

    .line 77
    .line 78
    move-object v4, p1

    .line 79
    check-cast v4, Ljava/lang/Iterable;

    .line 80
    .line 81
    invoke-static {v4}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Ljava/lang/Number;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-static {v4, v5}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    move-object p1, v4

    .line 99
    :cond_3
    :goto_1
    if-eqz v4, :cond_b

    .line 100
    .line 101
    if-eqz p1, :cond_b

    .line 102
    .line 103
    if-eq p2, v3, :cond_5

    .line 104
    .line 105
    if-nez p2, :cond_4

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    move p2, v1

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    :goto_2
    move p2, v3

    .line 111
    :goto_3
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    if-eqz v5, :cond_6

    .line 116
    .line 117
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    :cond_6
    if-nez v1, :cond_b

    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-eqz v0, :cond_7

    .line 136
    .line 137
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaying(Ljava/lang/Boolean;)V

    .line 142
    .line 143
    .line 144
    :cond_7
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    check-cast p1, Ljava/lang/Iterable;

    .line 149
    .line 150
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_a

    .line 159
    .line 160
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    check-cast v1, Ljava/lang/Number;

    .line 165
    .line 166
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    if-eqz v5, :cond_8

    .line 175
    .line 176
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-virtual {v5, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPlaying(Ljava/lang/Boolean;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    if-eqz v5, :cond_9

    .line 188
    .line 189
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    if-eqz v5, :cond_9

    .line 194
    .line 195
    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 200
    .line 201
    if-eqz v5, :cond_9

    .line 202
    .line 203
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    if-eqz v5, :cond_9

    .line 208
    .line 209
    aput-object v0, v5, v1

    .line 210
    .line 211
    :cond_9
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->shallowCopy()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    goto :goto_4

    .line 216
    :cond_a
    return v3

    .line 217
    :cond_b
    return v0

    .line 218
    :cond_c
    return v1
.end method

.method public final updatePlaylistIfNeeded()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne v0, v1, :cond_0

    .line 25
    .line 26
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 27
    .line 28
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;

    .line 29
    .line 30
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 38
    .line 39
    sget-object v2, LXj/b;->b:LXj/b;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-direct {v3, p0, v1, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$F;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$E;Lkotlin/coroutines/Continuation;)V

    .line 49
    .line 50
    .line 51
    const/4 p0, 0x2

    .line 52
    invoke-static {v0, v2, v4, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method public updatePreviewPlayProgress(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v1, 0x64

    .line 14
    .line 15
    int-to-float v1, v1

    .line 16
    div-float v1, p1, v1

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const/high16 v0, 0x42c80000    # 100.0f

    .line 26
    .line 27
    cmpl-float p1, p1, v0

    .line 28
    .line 29
    if-ltz p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    const/4 v0, 0x0

    .line 57
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isAddMusicMode:Z

    .line 65
    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getMTrackSuggestionsResult()Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    return-void
.end method

.method public updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->itemPreviewed:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final withArguments(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "adamId"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setId(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const-string v3, "medialibrary_pid"

    .line 20
    .line 21
    invoke-virtual {p1, v3, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v3, v0

    .line 31
    :goto_1
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setPersistentId(Ljava/lang/Long;)V

    .line 32
    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const-string v3, "url"

    .line 37
    .line 38
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object v3, v0

    .line 44
    :goto_2
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setUrl(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    const-string v0, "cloudUId"

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setCloudId(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    const-string v3, "launchMode"

    .line 62
    .line 63
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    move v3, v0

    .line 69
    :goto_3
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setLaunchMode(I)V

    .line 70
    .line 71
    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    const-string v3, "repo_cache_reload"

    .line 75
    .line 76
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    goto :goto_4

    .line 81
    :cond_5
    move v3, v0

    .line 82
    :goto_4
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setForceCacheReload(Z)V

    .line 83
    .line 84
    .line 85
    if-eqz p1, :cond_6

    .line 86
    .line 87
    const-string v3, "intent_key_library_downloaded_music"

    .line 88
    .line 89
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    goto :goto_5

    .line 94
    :cond_6
    move v3, v0

    .line 95
    :goto_5
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setShowOfflineContentOnly(Z)V

    .line 96
    .line 97
    .line 98
    const/4 v3, 0x1

    .line 99
    if-eqz p1, :cond_7

    .line 100
    .line 101
    const-string v4, "query_collaboration_data"

    .line 102
    .line 103
    invoke-virtual {p1, v4, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    :cond_7
    iput-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->queryCollaborationData:Z

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    if-nez v3, :cond_8

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_8
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 117
    .line 118
    .line 119
    move-result-wide v3

    .line 120
    cmp-long v1, v3, v1

    .line 121
    .line 122
    if-nez v1, :cond_9

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setId(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_9
    :goto_6
    if-eqz p1, :cond_a

    .line 140
    .line 141
    const-string v1, "intent_key_is_editing_collaboration_playlist"

    .line 142
    .line 143
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    :cond_a
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isEditingCollaborativePlaylist:Z

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getId()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getCloudId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    return-void
.end method
