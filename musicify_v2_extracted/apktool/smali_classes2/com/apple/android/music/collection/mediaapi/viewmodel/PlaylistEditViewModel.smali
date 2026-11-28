.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$a;,
        Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f8\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008%\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0008\u001f\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u00e9\u00022\u00020\u0001:\u0002\u00ea\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J%\u0010\u0018\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u00152\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001a\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJI\u0010\'\u001a\u00020\r2\u0008\u0010 \u001a\u0004\u0018\u00010\u001f2\u0008\u0010!\u001a\u0004\u0018\u00010\u001f2\u0008\u0008\u0002\u0010#\u001a\u00020\"2\n\u0008\u0002\u0010$\u001a\u0004\u0018\u00010\u00102\u0010\u0008\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0014\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010\u00a2\u0006\u0004\u0008/\u0010\u0013J\u0015\u00101\u001a\u00020\u00082\u0006\u00100\u001a\u00020\u0010\u00a2\u0006\u0004\u00081\u00102J\r\u00103\u001a\u00020\r\u00a2\u0006\u0004\u00083\u0010*J\u0015\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020\u001f\u00a2\u0006\u0004\u00085\u00106J\u0015\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u0008\u00a2\u0006\u0004\u00088\u00109J\r\u0010:\u001a\u00020\u0008\u00a2\u0006\u0004\u0008:\u0010\nJ\r\u0010;\u001a\u00020\u0008\u00a2\u0006\u0004\u0008;\u0010\nJ\r\u0010<\u001a\u00020\u0008\u00a2\u0006\u0004\u0008<\u0010\nJ\u0015\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=\u00a2\u0006\u0004\u0008?\u0010@J\r\u0010A\u001a\u00020\u0010\u00a2\u0006\u0004\u0008A\u0010BJ\u0017\u0010D\u001a\u00020\r2\u0008\u0008\u0002\u0010C\u001a\u00020\u0008\u00a2\u0006\u0004\u0008D\u00109J&\u0010G\u001a\u00020\r2\n\u0008\u0002\u0010E\u001a\u0004\u0018\u00010\u00102\u0008\u0008\u0002\u0010F\u001a\u00020\u0008H\u0086@\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010J\u001a\u00020I2\u0008\u00104\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008J\u0010KJ\r\u0010L\u001a\u00020\r\u00a2\u0006\u0004\u0008L\u0010*J\u0015\u0010N\u001a\u00020\r2\u0006\u0010M\u001a\u00020\u0008\u00a2\u0006\u0004\u0008N\u00109J\u0015\u0010Q\u001a\u00020\r2\u0006\u0010P\u001a\u00020O\u00a2\u0006\u0004\u0008Q\u0010RJ\r\u0010S\u001a\u00020\r\u00a2\u0006\u0004\u0008S\u0010*J\r\u0010T\u001a\u00020\r\u00a2\u0006\u0004\u0008T\u0010*J\r\u0010U\u001a\u00020\u0008\u00a2\u0006\u0004\u0008U\u0010\nJ\u000f\u0010V\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008V\u0010WJ\r\u0010X\u001a\u00020\u0008\u00a2\u0006\u0004\u0008X\u0010\nJ\u001d\u0010[\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020\u0010\u00a2\u0006\u0004\u0008[\u0010\\J\u0015\u0010^\u001a\u00020\r2\u0006\u0010]\u001a\u00020\u0010\u00a2\u0006\u0004\u0008^\u0010\u0013J\r\u0010_\u001a\u00020\u0008\u00a2\u0006\u0004\u0008_\u0010\nJ\r\u0010`\u001a\u00020\u0008\u00a2\u0006\u0004\u0008`\u0010\nJ\u0010\u0010b\u001a\u00020aH\u0086@\u00a2\u0006\u0004\u0008b\u0010cJ\r\u0010d\u001a\u00020\r\u00a2\u0006\u0004\u0008d\u0010*J\u001d\u0010f\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u00082\u0006\u00100\u001a\u00020\u0010\u00a2\u0006\u0004\u0008f\u0010gJ\u0015\u0010h\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008h\u00109J\u001f\u0010m\u001a\u00020\r2\u0008\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k\u00a2\u0006\u0004\u0008m\u0010nJ\u000f\u0010o\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008o\u0010pJ\r\u0010q\u001a\u00020\r\u00a2\u0006\u0004\u0008q\u0010*J\u000f\u0010r\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008r\u0010pJ\u000f\u0010s\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008s\u0010pJ\u0015\u0010u\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001f\u00a2\u0006\u0004\u0008u\u00106J\r\u0010v\u001a\u00020\u001f\u00a2\u0006\u0004\u0008v\u0010pJ\u0015\u0010x\u001a\u00020\r2\u0006\u0010w\u001a\u00020\u0008\u00a2\u0006\u0004\u0008x\u00109J\u0015\u0010{\u001a\u00020\r2\u0006\u0010z\u001a\u00020y\u00a2\u0006\u0004\u0008{\u0010|J\u000f\u0010~\u001a\u0004\u0018\u00010}\u00a2\u0006\u0004\u0008~\u0010\u007fJ\u001c\u0010\u0081\u0001\u001a\u00020\r2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0002\u00a2\u0006\u0005\u0008\u0081\u0001\u00106J\u001c\u0010\u0084\u0001\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u0001H\u0002\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0086\u0001\u001a\u00020aH\u0002\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\rH\u0002\u00a2\u0006\u0005\u0008\u008a\u0001\u0010*J\u0019\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u0082\u0001H\u0002\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u0085\u0001J\u0014\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0017H\u0002\u00a2\u0006\u0006\u0008\u008c\u0001\u0010\u008d\u0001J\u0015\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020aH\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001fH\u0002\u00a2\u0006\u0005\u0008\u0093\u0001\u00106J\u0011\u0010\u0094\u0001\u001a\u00020\rH\u0002\u00a2\u0006\u0005\u0008\u0094\u0001\u0010*J\u0011\u0010\u0095\u0001\u001a\u00020\rH\u0002\u00a2\u0006\u0005\u0008\u0095\u0001\u0010*J\u001b\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0096\u0001\u001a\u00020\u0010H\u0002\u00a2\u0006\u0006\u0008\u0097\u0001\u0010\u0098\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\r2\u0007\u0010\u0099\u0001\u001a\u00020}H\u0002\u00a2\u0006\u0006\u0008\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009d\u0001\u001a\u00020\r2\u0007\u0010\u009c\u0001\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0006\u0008\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\rH\u0002\u00a2\u0006\u0005\u0008\u009f\u0001\u0010*J(\u0010\u00a2\u0001\u001a\u00020\r2\t\u0008\u0002\u0010\u00a0\u0001\u001a\u00020\u00082\t\u0008\u0002\u0010\u00a1\u0001\u001a\u00020\u0008H\u0002\u00a2\u0006\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001J\u0019\u0010\u00a4\u0001\u001a\u00020\r2\u0006\u0010P\u001a\u00020OH\u0002\u00a2\u0006\u0005\u0008\u00a4\u0001\u0010RJ\u001b\u0010\u00a6\u0001\u001a\u00020\u001f2\u0007\u0010\u00a5\u0001\u001a\u00020\u0010H\u0002\u00a2\u0006\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001J\u001a\u0010\u00a9\u0001\u001a\u00020\r2\u0007\u0010\u00a8\u0001\u001a\u00020\u001fH\u0002\u00a2\u0006\u0005\u0008\u00a9\u0001\u00106J\u0011\u0010\u00aa\u0001\u001a\u00020\rH\u0002\u00a2\u0006\u0005\u0008\u00aa\u0001\u0010*J\u0011\u0010\u00ab\u0001\u001a\u00020\rH\u0002\u00a2\u0006\u0005\u0008\u00ab\u0001\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000f\n\u0005\u0008\u0003\u0010\u00ac\u0001\u001a\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001R\u001e\u0010\u00af\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u0082\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R\u001e\u0010\u00b1\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u0082\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b1\u0001\u0010\u00b0\u0001R\u001e\u0010\u00b2\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u0082\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00b0\u0001R\u001e\u0010\u00b3\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u0082\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b3\u0001\u0010\u00b0\u0001R#\u0010\u00b5\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001\u001a\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001R$\u0010\u00ba\u0001\u001a\n\u0012\u0005\u0012\u00030\u00b9\u00010\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00ba\u0001\u0010\u00b6\u0001\u001a\u0006\u0008\u00bb\u0001\u0010\u00b8\u0001R#\u0010\u00bd\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00bc\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00bd\u0001\u0010\u00be\u0001\u001a\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001R\u001d\u0010\u00c2\u0001\u001a\u00030\u00c1\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001\u001a\u0006\u0008\u00c4\u0001\u0010\u0092\u0001R\u001f\u0010\u00c6\u0001\u001a\n\u0012\u0005\u0012\u00030\u00c1\u00010\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001R$\u0010\u00c8\u0001\u001a\n\u0012\u0005\u0012\u00030\u00c1\u00010\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00c8\u0001\u0010\u00b6\u0001\u001a\u0006\u0008\u00c9\u0001\u0010\u00b8\u0001R\u001c\u0010\u00cb\u0001\u001a\u0005\u0018\u00010\u00ca\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001R(\u0010\u00cd\u0001\u001a\u0011\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cd\u0001\u0010\u00c7\u0001R+\u0010\u00ce\u0001\u001a\u0011\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00ce\u0001\u0010\u00b6\u0001\u001a\u0006\u0008\u00cf\u0001\u0010\u00b8\u0001R\'\u0010\u00d0\u0001\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001\u001a\u0005\u0008\u00d0\u0001\u0010\n\"\u0005\u0008\u00d2\u0001\u00109R \u0010\u00d3\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d3\u0001\u0010\u00c7\u0001R#\u0010\u00d4\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d4\u0001\u0010\u00b6\u0001\u001a\u0006\u0008\u00d5\u0001\u0010\u00b8\u0001R\u001b\u0010\u00d6\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d6\u0001\u0010\u00d7\u0001R)\u0010\u00d8\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00d8\u0001\u0010\u00d9\u0001\u001a\u0005\u0008\u00da\u0001\u0010p\"\u0005\u0008\u00db\u0001\u00106R)\u0010\u00dc\u0001\u001a\u00020a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00dc\u0001\u0010\u00c3\u0001\u001a\u0006\u0008\u00dd\u0001\u0010\u0092\u0001\"\u0006\u0008\u00de\u0001\u0010\u00df\u0001R\u0019\u0010\u00e0\u0001\u001a\u00020a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e0\u0001\u0010\u00c3\u0001R\u0019\u0010\u00e1\u0001\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e1\u0001\u0010\u00d1\u0001R\u001c\u0010\u00e3\u0001\u001a\u0005\u0018\u00010\u00e2\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e3\u0001\u0010\u00e4\u0001R*\u0010\u00e6\u0001\u001a\u00030\u00e5\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00e6\u0001\u0010\u00e7\u0001\u001a\u0006\u0008\u00e8\u0001\u0010\u00e9\u0001\"\u0006\u0008\u00ea\u0001\u0010\u00eb\u0001R\u001b\u0010\u00ec\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ec\u0001\u0010\u00ed\u0001R+\u0010\u00ee\u0001\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ee\u0001\u0010\u00ef\u0001\u001a\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001\"\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001R*\u0010\u00f4\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0018\n\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001\u001a\u0006\u0008\u00f6\u0001\u0010\u00f7\u0001\"\u0006\u0008\u00f8\u0001\u0010\u00f9\u0001R \u0010\u00fb\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0\u00fa\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fb\u0001\u0010\u00fc\u0001R \u0010\u00fd\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0\u00fa\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00fd\u0001\u0010\u00fc\u0001R!\u0010\u00ff\u0001\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00fe\u00010\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ff\u0001\u0010\u00c7\u0001R&\u0010\u0080\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00fe\u00010\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u0080\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u0081\u0002\u0010\u00b8\u0001R!\u0010\u0083\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0083\u0002\u0010\u00c7\u0001R&\u0010\u0084\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u0084\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u0085\u0002\u0010\u00b8\u0001R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0002\u0010\u00d9\u0001R!\u0010\u0087\u0002\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0002\u0010\u00d1\u0001R\u001f\u0010\u008a\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008a\u0002\u0010\u0088\u0002R\u001b\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0002\u0010\u00d9\u0001R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0002\u0010\u008e\u0002R\u001c\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u008f\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0092\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0092\u0002\u0010\u0093\u0002R\u001f\u0010\u0094\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0002\u0010\u0088\u0002R7\u0010\u0096\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001f0\u0095\u00020\u00fa\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0096\u0002\u0010\u00fc\u0001\u001a\u0006\u0008\u0097\u0002\u0010\u0098\u0002\"\u0006\u0008\u0099\u0002\u0010\u009a\u0002R#\u0010\u009b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100\u00c5\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009b\u0002\u0010\u00c7\u0001\u001a\u0006\u0008\u009c\u0002\u0010\u009d\u0002R\u0019\u0010\u009e\u0002\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009e\u0002\u0010\u00d1\u0001R#\u0010\u009f\u0002\u001a\t\u0012\u0004\u0012\u00020\u00080\u00bc\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009f\u0002\u0010\u00be\u0001\u001a\u0006\u0008\u00a0\u0002\u0010\u00c0\u0001R \u0010\u00a1\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0002\u0010\u00c7\u0001R#\u0010\u00a2\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a2\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00a3\u0002\u0010\u00b8\u0001R \u0010\u00a4\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a4\u0002\u0010\u00c7\u0001R#\u0010\u00a5\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00a5\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00a6\u0002\u0010\u00b8\u0001R \u0010\u00a7\u0002\u001a\t\u0012\u0004\u0012\u00020\"0\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a7\u0002\u0010\u00c7\u0001R\u0019\u0010\u00a8\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a8\u0002\u0010\u0093\u0002R \u0010\u00a9\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a9\u0002\u0010\u00c7\u0001R#\u0010\u00aa\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00aa\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00ab\u0002\u0010\u00b8\u0001R \u0010\u00ac\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ac\u0002\u0010\u00c7\u0001R#\u0010\u00ad\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00ad\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00ae\u0002\u0010\u00b8\u0001R\"\u0010\u00af\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00af\u0002\u0010\u00c7\u0001R%\u0010\u00b0\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00b0\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00b1\u0002\u0010\u00b8\u0001R \u0010\u00b2\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0002\u0010\u00c7\u0001R#\u0010\u00b3\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00b3\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00b4\u0002\u0010\u00b8\u0001R!\u0010\u00b6\u0002\u001a\n\u0012\u0005\u0012\u00030\u00b5\u00020\u00c5\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0002\u0010\u00c7\u0001R$\u0010\u00b7\u0002\u001a\n\u0012\u0005\u0012\u00030\u00b5\u00020\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00b7\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00b8\u0002\u0010\u00b8\u0001R2\u0010\u00b9\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00bc\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00b9\u0002\u0010\u00be\u0001\u001a\u0006\u0008\u00ba\u0002\u0010\u00c0\u0001\"\u0006\u0008\u00bb\u0002\u0010\u00bc\u0002R \u0010\u00be\u0002\u001a\t\u0012\u0005\u0012\u00030\u00bd\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00be\u0002\u0010\u0088\u0002R1\u0010\u00c1\u0002\u001a\n\u0012\u0005\u0012\u00030\u00c0\u00020\u00bf\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00c1\u0002\u0010\u00c2\u0002\u001a\u0006\u0008\u00c3\u0002\u0010\u00c4\u0002\"\u0006\u0008\u00c5\u0002\u0010\u00c6\u0002R\'\u0010\u00c7\u0002\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00c7\u0002\u0010\u0093\u0002\u001a\u0005\u0008\u00c8\u0002\u0010B\"\u0005\u0008\u00c9\u0002\u0010\u0013R!\u0010\u00cb\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00ca\u00020\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cb\u0002\u0010\u00c7\u0001R&\u0010\u00cc\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00ca\u00020\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00cc\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00cd\u0002\u0010\u00b8\u0001R \u0010\u00cf\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00ce\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cf\u0002\u0010\u00d0\u0002R%\u0010\u00d2\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00d1\u00028\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d2\u0002\u0010\u00d3\u0002\u001a\u0006\u0008\u00d4\u0002\u0010\u00d5\u0002R\u001e\u0010\u00d6\u0002\u001a\t\u0012\u0004\u0012\u00020\u00080\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d6\u0002\u0010\u00c7\u0001R#\u0010\u00d7\u0002\u001a\t\u0012\u0004\u0012\u00020\u00080\u00b4\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d7\u0002\u0010\u00b6\u0001\u001a\u0006\u0008\u00d8\u0002\u0010\u00b8\u0001R\u001b\u0010\u00d9\u0002\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d9\u0002\u0010\u00ef\u0001R%\u0010M\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008M\u0010\u00d1\u0001\u001a\u0005\u0008\u00da\u0002\u0010\n\"\u0005\u0008\u00db\u0002\u00109R!\u0010\u00de\u0002\u001a\u000c\u0012\u0007\u0012\u0005\u0018\u00010\u00dd\u00020\u00dc\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00de\u0002\u0010\u00df\u0002R\u001f\u0010\u00e3\u0002\u001a\u00020\u00088FX\u0086\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u00e0\u0002\u0010\u00e1\u0002\u001a\u0005\u0008\u00e2\u0002\u0010\nR\u001c\u0010\u00e6\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e4\u0002\u0010\u00e5\u0002R\u001c\u0010\u00e8\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e7\u0002\u0010\u00e5\u0002\u00a8\u0006\u00eb\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "app",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "hideUndoRedoButtons",
        "()Z",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;",
        "state",
        "",
        "setEditState",
        "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V",
        "",
        "speed",
        "setTypingSpeed",
        "(I)V",
        "refreshButtonClicked",
        "Landroidx/lifecycle/H;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getSuggestedSongs",
        "(Z)Landroidx/lifecycle/H;",
        "isPlaylistTitleEmpty",
        "",
        "Ls7/z;",
        "getQuickActionData",
        "(Z)Ljava/util/List;",
        "",
        "queryText",
        "displayString",
        "LK9/a;",
        "action",
        "indexOfQuerySelected",
        "Lkotlin/Function0;",
        "onCollapseSheet",
        "doAnthemQuery",
        "(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V",
        "onCleared",
        "()V",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "posToRemove",
        "removeItemAtIndex",
        "itemPosition",
        "isTrackSelectedForDeletion",
        "(I)Z",
        "removeSelectedTracks",
        "description",
        "playlistDescriptionUpdated",
        "(Ljava/lang/String;)V",
        "isPublic",
        "playlistPublicStateUpdated",
        "(Z)V",
        "isPlaylistCollaborated",
        "isPlaylistHost",
        "isPlaylistCollaborator",
        "Landroid/content/Context;",
        "context",
        "goToEditCoverFragment",
        "(Landroid/content/Context;)V",
        "getCurrentCoverIndex",
        "()I",
        "customArtworkSet",
        "populateCoversData",
        "selectedArtwork",
        "finalSaveFromCovers",
        "savePlaylist",
        "(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LNj/r0;",
        "onSavePlaylist",
        "(Ljava/lang/String;)LNj/r0;",
        "endSession",
        "endTriggeredExternally",
        "setEndSessionTriggeredExternally",
        "Landroid/net/Uri;",
        "customArtworkUri",
        "updatePlaylistWithCroppedImage",
        "(Landroid/net/Uri;)V",
        "redo",
        "undo",
        "isNewPlaylist",
        "isEmptyState",
        "(Lz0/n;I)Z",
        "isEmpty",
        "from",
        "to",
        "moveItem",
        "(II)V",
        "position",
        "onSuggestedSongClicked",
        "isAnthemEnabled",
        "isFeatureInBeta",
        "",
        "getPlaylistDuration",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "clearSelectedIdsForDeletion",
        "isSelected",
        "selectTrackIndexForDeletion",
        "(ZI)V",
        "selectAllForDeletion",
        "Landroid/os/Bundle;",
        "arguments",
        "LO4/w;",
        "navCtrl",
        "startAddMusicMode",
        "(Landroid/os/Bundle;LO4/w;)V",
        "getMetricsPageId",
        "()Ljava/lang/String;",
        "resetErrorAfterDisplay",
        "getSessionId",
        "getRevisionId",
        "title",
        "setTitleToShow",
        "getDismissDialogTitle",
        "hasFocus",
        "onEditTextFocusChanged",
        "Lw7/q0;",
        "trackInfo",
        "onFirstTrackInfoChanged",
        "(Lw7/q0;)V",
        "Ln7/a$a;",
        "getDefaultCover",
        "()Ln7/a$a;",
        "url",
        "setFirstTrackArtwork",
        "LQj/g;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getPlaylistData",
        "()LQj/g;",
        "persistentId",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "getQueryCommand",
        "(J)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "loadPlaylistAndSession",
        "loadEditSession",
        "createMediaEntityToAdd",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "getExistingPlaylist",
        "()Lcom/apple/android/music/mediaapi/models/Playlist;",
        "getPlaylistPersistentId",
        "()J",
        "playlistTitleUpdated",
        "saveDescriptionToPlaylistSession",
        "savePlaylistPublicState",
        "recipeId",
        "getCoverPositionForRecipeId",
        "(I)I",
        "artworkCover",
        "savePlaylistExpression",
        "(Ln7/a$a;)V",
        "editPlaylistState",
        "onEditPlaylistStateChanged",
        "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateEditStateOnQuerySubmissionEvent",
        "isAnimationInProgress",
        "isDataLoaded",
        "updateEditStateOnQueryProcessingEvent",
        "(ZZ)V",
        "updateCustomArtworkInPlaylistSession",
        "stage",
        "getGenerationLoadingMessage",
        "(I)Ljava/lang/String;",
        "message",
        "setGenerationLoadingMessage",
        "startGeneratingLoadingMessages",
        "resetGenerationLoadingMessage",
        "Landroid/app/Application;",
        "getApp",
        "()Landroid/app/Application;",
        "increaseContrast",
        "LQj/g;",
        "appMotionEnabled",
        "reduceMotionEnabled",
        "systemMotionEnabledFlow",
        "LQj/x0;",
        "motionEnabled",
        "LQj/x0;",
        "getMotionEnabled",
        "()LQj/x0;",
        "LTa/n0;",
        "shaderState",
        "getShaderState",
        "Lz0/t0;",
        "firstTrackArtwork",
        "Lz0/t0;",
        "getFirstTrackArtwork",
        "()Lz0/t0;",
        "LV0/y;",
        "initialBackgroundColor",
        "J",
        "getInitialBackgroundColor-0d7_KjU",
        "LQj/j0;",
        "_firstTrackColor",
        "LQj/j0;",
        "firstTrackColor",
        "getFirstTrackColor",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;",
        "suggestedSongsRepo",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;",
        "_artworkCovers",
        "artworkCovers",
        "getArtworkCovers",
        "isEditMetaDataOnly",
        "Z",
        "setEditMetaDataOnly",
        "_titleToShow",
        "titleToShow",
        "getTitleToShow",
        "playlistBeingEdited",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "newDescription",
        "Ljava/lang/String;",
        "getNewDescription",
        "setNewDescription",
        "pid",
        "getPid",
        "setPid",
        "(J)V",
        "parentPid",
        "isAddItemToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "itemToAddToPlaylist",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "Lcom/apple/android/music/utils/w0;",
        "launchMode",
        "Lcom/apple/android/music/utils/w0;",
        "getLaunchMode",
        "()Lcom/apple/android/music/utils/w0;",
        "setLaunchMode",
        "(Lcom/apple/android/music/utils/w0;)V",
        "playlistEditSession",
        "LJ9/a;",
        "playlistSaveJob",
        "LNj/r0;",
        "getPlaylistSaveJob",
        "()LNj/r0;",
        "setPlaylistSaveJob",
        "(LNj/r0;)V",
        "pageResponse",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getPageResponse",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "setPageResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "_startEditSessionLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "_endEditSessionLiveData",
        "Lcom/apple/android/medialibrary/playlist/events/b;",
        "_errorEventFlow",
        "errorEventFlow",
        "getErrorEventFlow",
        "LK6/b;",
        "_safetyMessage",
        "safetyMessage",
        "getSafetyMessage",
        "playlistImageUrl",
        "playlistImageUrls",
        "Ljava/util/List;",
        "isCollaboratedPlaylist",
        "coversColors",
        "firstItemId",
        "Ln7/a$d;",
        "initState",
        "Ln7/a$d;",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "coverArtworkRecipe",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "currentGeneratedArtRecipeId",
        "I",
        "indicesSelectedForDeletion",
        "",
        "liveImageUrls",
        "getLiveImageUrls",
        "()Landroidx/lifecycle/MutableLiveData;",
        "setLiveImageUrls",
        "(Landroidx/lifecycle/MutableLiveData;)V",
        "numTrackSelectedForDeletion",
        "getNumTrackSelectedForDeletion",
        "()LQj/j0;",
        "initPlaylistPublicState",
        "playlistPublicSwitchState",
        "getPlaylistPublicSwitchState",
        "_numOfItemsInSession",
        "numOfItemsInSession",
        "getNumOfItemsInSession",
        "_anthemUpdate",
        "anthemUpdate",
        "getAnthemUpdate",
        "_anthemAction",
        "containerCollaboratorStatus",
        "_editState",
        "editState",
        "getEditState",
        "_typingSpeed",
        "typingSpeed",
        "getTypingSpeed",
        "_rationaleState",
        "rationaleState",
        "getRationaleState",
        "_generationMessage",
        "generationMessage",
        "getGenerationMessage",
        "LUa/e;",
        "_cpuLoadState",
        "cpuLoadState",
        "getCpuLoadState",
        "loadingText",
        "getLoadingText",
        "setLoadingText",
        "(Lz0/t0;)V",
        "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
        "anthemSuggestions",
        "LM0/q;",
        "Lw7/f;",
        "ideasList",
        "LM0/q;",
        "getIdeasList",
        "()LM0/q;",
        "setIdeasList",
        "(LM0/q;)V",
        "coverSelected",
        "getCoverSelected",
        "setCoverSelected",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;",
        "_queryEventForMetrics",
        "queryEventForMetrics",
        "getQueryEventForMetrics",
        "LQj/i0;",
        "_suggestedSongsMetrics",
        "LQj/i0;",
        "LQj/n0;",
        "suggestedSongsMetrics",
        "LQj/n0;",
        "getSuggestedSongsMetrics",
        "()LQj/n0;",
        "_data",
        "data",
        "getData",
        "generationMessageJob",
        "getEndTriggeredExternally",
        "setEndTriggeredExternally",
        "Landroidx/lifecycle/K;",
        "Lcom/apple/android/medialibrary/playlist/events/f;",
        "sessionObserver",
        "Landroidx/lifecycle/K;",
        "hidePublicSwitch$delegate",
        "Lai/k;",
        "getHidePublicSwitch",
        "hidePublicSwitch",
        "getStartEditSessionLiveData",
        "()Landroidx/lifecycle/H;",
        "startEditSessionLiveData",
        "getEndEditSessionLiveData",
        "endEditSessionLiveData",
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

.field public static final CLIENT_NETWORKISSUE_IDENTIFIED:Ljava/lang/String; = "client_network"

.field public static final CLIENT_REFRESH_ALL_NO_MIN_COUNT:Ljava/lang/String; = "no_min_count_to_refresh"

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$a;

.field private static final GENERATION_MESSAGE_DURATION:J = 0xbb8L

.field private static final GENERATION_MESSAGE_DURATION_2:J = 0x1b58L

.field private static final METRICS_PLAYLISTEDIT_NEWPLAYLIST_PAGE_ID:Ljava/lang/String; = "NewPlaylist"

.field public static final REFRESH_ALL_MIN_COUNT:I = 0x1

.field private static final TAG:Ljava/lang/String; = "PlaylistEditViewModel"


# instance fields
.field private _anthemAction:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LK9/a;",
            ">;"
        }
    .end annotation
.end field

.field private _anthemUpdate:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private _artworkCovers:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/util/List<",
            "Ln7/a$a;",
            ">;>;"
        }
    .end annotation
.end field

.field private _cpuLoadState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LUa/e;",
            ">;"
        }
    .end annotation
.end field

.field private final _data:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private _editState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;",
            ">;"
        }
    .end annotation
.end field

.field private final _endEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "LJ9/a;",
            ">;"
        }
    .end annotation
.end field

.field private final _errorEventFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/medialibrary/playlist/events/b;",
            ">;"
        }
    .end annotation
.end field

.field private final _firstTrackColor:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field private _generationMessage:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private _numOfItemsInSession:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final _queryEventForMetrics:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;",
            ">;"
        }
    .end annotation
.end field

.field private _rationaleState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _safetyMessage:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LK6/b;",
            ">;"
        }
    .end annotation
.end field

.field private final _startEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "LJ9/a;",
            ">;"
        }
    .end annotation
.end field

.field private final _suggestedSongsMetrics:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private _titleToShow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private _typingSpeed:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private anthemSuggestions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
            ">;"
        }
    .end annotation
.end field

.field private final anthemUpdate:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final app:Landroid/app/Application;

.field private final appMotionEnabled:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final artworkCovers:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/util/List<",
            "Ln7/a$a;",
            ">;>;"
        }
    .end annotation
.end field

.field private containerCollaboratorStatus:I

.field private coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

.field private coverSelected:I

.field private coversColors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final cpuLoadState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LUa/e;",
            ">;"
        }
    .end annotation
.end field

.field private currentGeneratedArtRecipeId:I

.field private final data:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final editState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;",
            ">;"
        }
    .end annotation
.end field

.field private endTriggeredExternally:Z

.field private final errorEventFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/medialibrary/playlist/events/b;",
            ">;"
        }
    .end annotation
.end field

.field private firstItemId:Ljava/lang/String;

.field private final firstTrackArtwork:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final firstTrackColor:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field private final generationMessage:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private generationMessageJob:LNj/r0;

.field private final hidePublicSwitch$delegate:Lai/k;

.field private ideasList:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lw7/f;",
            ">;"
        }
    .end annotation
.end field

.field private final increaseContrast:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private indicesSelectedForDeletion:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private initPlaylistPublicState:Z

.field private initState:Ln7/a$d;

.field private final initialBackgroundColor:J

.field private isAddItemToPlaylist:Z

.field private isCollaboratedPlaylist:Z

.field private isEditMetaDataOnly:Z

.field private itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

.field private launchMode:Lcom/apple/android/music/utils/w0;

.field private liveImageUrls:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private loadingText:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final motionEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private newDescription:Ljava/lang/String;

.field private final numOfItemsInSession:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final numTrackSelectedForDeletion:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private parentPid:J

.field private pid:J

.field private playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private playlistEditSession:LJ9/a;

.field private playlistImageUrl:Ljava/lang/String;

.field private playlistImageUrls:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final playlistPublicSwitchState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private playlistSaveJob:LNj/r0;

.field private final queryEventForMetrics:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;",
            ">;"
        }
    .end annotation
.end field

.field private final rationaleState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final reduceMotionEnabled:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final safetyMessage:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LK6/b;",
            ">;"
        }
    .end annotation
.end field

.field private final sessionObserver:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation
.end field

.field private final shaderState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LTa/n0;",
            ">;"
        }
    .end annotation
.end field

.field private final suggestedSongsMetrics:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private suggestedSongsRepo:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

.field private final systemMotionEnabledFlow:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final titleToShow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final typingSpeed:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->Companion:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    const-string v3, "app"

    .line 5
    .line 6
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v3, "savedStateHandle"

    .line 10
    .line 11
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->app:Landroid/app/Application;

    .line 18
    .line 19
    sget-object v3, Lja/c;->X:Lai/t;

    .line 20
    .line 21
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, LQj/x0;

    .line 26
    .line 27
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->increaseContrast:LQj/g;

    .line 28
    .line 29
    sget-object v4, Lja/u0;->a:Lja/u0;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lja/u0;->l()LQj/b0;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->appMotionEnabled:LQj/g;

    .line 39
    .line 40
    invoke-static {}, Lja/u0;->k()LQj/b0;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    iput-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->reduceMotionEnabled:LQj/g;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v6, "getApplicationContext(...)"

    .line 51
    .line 52
    invoke-static {p1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v6, LRb/I;->a:Ljava/util/List;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    new-instance v6, LRb/G;

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    invoke-direct {v6, p1, v7}, LRb/G;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v6}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    new-instance v8, LRb/H;

    .line 72
    .line 73
    invoke-direct {v8, p1, v7}, LRb/H;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    new-instance p1, LQj/y;

    .line 77
    .line 78
    invoke-direct {p1, v6, v8}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 79
    .line 80
    .line 81
    const/4 v6, -0x1

    .line 82
    invoke-static {p1, v6}, Lcom/apple/android/music/library3/Q0;->g(LQj/g;I)LQj/g;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->systemMotionEnabledFlow:LQj/g;

    .line 87
    .line 88
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$i;

    .line 89
    .line 90
    invoke-direct {v8, v2, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 91
    .line 92
    .line 93
    new-instance v9, LQj/f0;

    .line 94
    .line 95
    invoke-direct {v9, v4, p1, v8}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 96
    .line 97
    .line 98
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    sget-object v4, LQj/u0$a;->a:LE5/c;

    .line 103
    .line 104
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-static {v9, p1, v4, v8}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->motionEnabled:LQj/x0;

    .line 111
    .line 112
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;

    .line 113
    .line 114
    invoke-direct {v8, p0, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 115
    .line 116
    .line 117
    new-array v9, v2, [LQj/g;

    .line 118
    .line 119
    aput-object v3, v9, v1

    .line 120
    .line 121
    aput-object p1, v9, v0

    .line 122
    .line 123
    const/4 p1, 0x2

    .line 124
    aput-object v5, v9, p1

    .line 125
    .line 126
    new-instance p1, LQj/d0;

    .line 127
    .line 128
    invoke-direct {p1, v9, v8}, LQj/d0;-><init>([LQj/g;Loi/r;)V

    .line 129
    .line 130
    .line 131
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    sget-object v5, LTa/n0$c;->a:LTa/n0$c;

    .line 136
    .line 137
    invoke-static {p1, v3, v4, v5}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->shaderState:LQj/x0;

    .line 142
    .line 143
    const-string v3, ""

    .line 144
    .line 145
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    iput-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->firstTrackArtwork:Lz0/t0;

    .line 150
    .line 151
    sget-wide v8, LV0/y;->b:J

    .line 152
    .line 153
    const v10, 0x3f19999a    # 0.6f

    .line 154
    .line 155
    .line 156
    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    .line 157
    .line 158
    .line 159
    move-result-wide v8

    .line 160
    iput-wide v8, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initialBackgroundColor:J

    .line 161
    .line 162
    new-instance v10, LV0/y;

    .line 163
    .line 164
    invoke-direct {v10, v8, v9}, LV0/y;-><init>(J)V

    .line 165
    .line 166
    .line 167
    invoke-static {v10}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    iput-object v10, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_firstTrackColor:LQj/j0;

    .line 172
    .line 173
    new-instance v11, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$d;

    .line 174
    .line 175
    invoke-direct {v11, v2, v7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 176
    .line 177
    .line 178
    new-instance v12, LQj/f0;

    .line 179
    .line 180
    invoke-direct {v12, v10, p1, v11}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 181
    .line 182
    .line 183
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    new-instance v10, LV0/y;

    .line 188
    .line 189
    invoke-direct {v10, v8, v9}, LV0/y;-><init>(J)V

    .line 190
    .line 191
    .line 192
    invoke-static {v12, p1, v4, v10}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->firstTrackColor:LQj/x0;

    .line 197
    .line 198
    invoke-static {v7}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_artworkCovers:LQj/j0;

    .line 203
    .line 204
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->artworkCovers:LQj/x0;

    .line 209
    .line 210
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 215
    .line 216
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->titleToShow:LQj/x0;

    .line 221
    .line 222
    sget-object p1, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 223
    .line 224
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->launchMode:Lcom/apple/android/music/utils/w0;

    .line 225
    .line 226
    new-instance v4, Landroidx/lifecycle/MutableLiveData;

    .line 227
    .line 228
    invoke-direct {v4}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 229
    .line 230
    .line 231
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_startEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 232
    .line 233
    new-instance v4, Landroidx/lifecycle/MutableLiveData;

    .line 234
    .line 235
    invoke-direct {v4}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 236
    .line 237
    .line 238
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_endEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 239
    .line 240
    invoke-static {v7}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_errorEventFlow:LQj/j0;

    .line 245
    .line 246
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->errorEventFlow:LQj/x0;

    .line 251
    .line 252
    invoke-static {v7}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_safetyMessage:LQj/j0;

    .line 257
    .line 258
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->safetyMessage:LQj/x0;

    .line 263
    .line 264
    sget-object v4, Lbi/x;->a:Lbi/x;

    .line 265
    .line 266
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coversColors:Ljava/util/List;

    .line 267
    .line 268
    sget-object v4, Ln7/a$d;->NONE:Ln7/a$d;

    .line 269
    .line 270
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 271
    .line 272
    iput v6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->currentGeneratedArtRecipeId:I

    .line 273
    .line 274
    new-instance v4, Ljava/util/ArrayList;

    .line 275
    .line 276
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 277
    .line 278
    .line 279
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 280
    .line 281
    new-instance v4, Landroidx/lifecycle/MutableLiveData;

    .line 282
    .line 283
    invoke-direct {v4}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 284
    .line 285
    .line 286
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 287
    .line 288
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 289
    .line 290
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 291
    .line 292
    .line 293
    move-result v4

    .line 294
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numTrackSelectedForDeletion:LQj/j0;

    .line 303
    .line 304
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initPlaylistPublicState:Z

    .line 305
    .line 306
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-static {v4}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistPublicSwitchState:Lz0/t0;

    .line 315
    .line 316
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_numOfItemsInSession:LQj/j0;

    .line 325
    .line 326
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numOfItemsInSession:LQj/x0;

    .line 331
    .line 332
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemUpdate:LQj/j0;

    .line 337
    .line 338
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->anthemUpdate:LQj/x0;

    .line 343
    .line 344
    sget-object v4, LK9/a;->QUERY:LK9/a;

    .line 345
    .line 346
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemAction:LQj/j0;

    .line 351
    .line 352
    sget-object v4, LB6/a;->Undefined:LB6/a;

    .line 353
    .line 354
    invoke-virtual {v4}, LB6/a;->a()I

    .line 355
    .line 356
    .line 357
    move-result v4

    .line 358
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->containerCollaboratorStatus:I

    .line 359
    .line 360
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 361
    .line 362
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 363
    .line 364
    .line 365
    move-result-object v4

    .line 366
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_editState:LQj/j0;

    .line 367
    .line 368
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 369
    .line 370
    .line 371
    move-result-object v4

    .line 372
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->editState:LQj/x0;

    .line 373
    .line 374
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_typingSpeed:LQj/j0;

    .line 383
    .line 384
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->typingSpeed:LQj/x0;

    .line 389
    .line 390
    invoke-static {v7}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_rationaleState:LQj/j0;

    .line 395
    .line 396
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 397
    .line 398
    .line 399
    move-result-object v4

    .line 400
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->rationaleState:LQj/x0;

    .line 401
    .line 402
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_generationMessage:LQj/j0;

    .line 407
    .line 408
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->generationMessage:LQj/x0;

    .line 413
    .line 414
    sget-object v4, LUa/e;->FULL:LUa/e;

    .line 415
    .line 416
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_cpuLoadState:LQj/j0;

    .line 421
    .line 422
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->cpuLoadState:LQj/x0;

    .line 427
    .line 428
    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 429
    .line 430
    .line 431
    move-result-object v4

    .line 432
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 433
    .line 434
    new-instance v4, Ljava/util/ArrayList;

    .line 435
    .line 436
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 437
    .line 438
    .line 439
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->anthemSuggestions:Ljava/util/List;

    .line 440
    .line 441
    new-instance v4, LM0/q;

    .line 442
    .line 443
    invoke-direct {v4}, LM0/q;-><init>()V

    .line 444
    .line 445
    .line 446
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->ideasList:LM0/q;

    .line 447
    .line 448
    invoke-static {v7}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 449
    .line 450
    .line 451
    move-result-object v4

    .line 452
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_queryEventForMetrics:LQj/j0;

    .line 453
    .line 454
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 455
    .line 456
    .line 457
    move-result-object v4

    .line 458
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->queryEventForMetrics:LQj/x0;

    .line 459
    .line 460
    const/4 v4, 0x6

    .line 461
    invoke-static {v0, v1, v7, v4}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_suggestedSongsMetrics:LQj/i0;

    .line 466
    .line 467
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->suggestedSongsMetrics:LQj/n0;

    .line 472
    .line 473
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 474
    .line 475
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_data:LQj/j0;

    .line 480
    .line 481
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->data:LQj/x0;

    .line 486
    .line 487
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/n;

    .line 488
    .line 489
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/n;-><init>(Ljava/lang/Object;I)V

    .line 490
    .line 491
    .line 492
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->sessionObserver:Landroidx/lifecycle/K;

    .line 493
    .line 494
    const-string v0, "intent_key_edit_playlist_item_id"

    .line 495
    .line 496
    invoke-virtual {p2, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    check-cast v0, Ljava/lang/Long;

    .line 501
    .line 502
    const-wide/16 v8, 0x0

    .line 503
    .line 504
    if-eqz v0, :cond_0

    .line 505
    .line 506
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 507
    .line 508
    .line 509
    move-result-wide v10

    .line 510
    goto :goto_0

    .line 511
    :cond_0
    move-wide v10, v8

    .line 512
    :goto_0
    iput-wide v10, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 513
    .line 514
    const-string v0, "pl_edit_launchMode"

    .line 515
    .line 516
    invoke-virtual {p2, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    check-cast v0, Lcom/apple/android/music/utils/w0;

    .line 521
    .line 522
    if-nez v0, :cond_1

    .line 523
    .line 524
    goto :goto_1

    .line 525
    :cond_1
    move-object p1, v0

    .line 526
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->launchMode:Lcom/apple/android/music/utils/w0;

    .line 527
    .line 528
    const-string p1, "artwork_url"

    .line 529
    .line 530
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object p1

    .line 534
    check-cast p1, Ljava/lang/String;

    .line 535
    .line 536
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrl:Ljava/lang/String;

    .line 537
    .line 538
    const-string p1, "artworks_url"

    .line 539
    .line 540
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object p1

    .line 544
    check-cast p1, [Ljava/lang/String;

    .line 545
    .line 546
    if-eqz p1, :cond_2

    .line 547
    .line 548
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 549
    .line 550
    .line 551
    move-result-object v7

    .line 552
    :cond_2
    iput-object v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrls:Ljava/util/List;

    .line 553
    .line 554
    const-string p1, "intent_key_new_playlist_parent_pid"

    .line 555
    .line 556
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object p1

    .line 560
    check-cast p1, Ljava/lang/Long;

    .line 561
    .line 562
    if-eqz p1, :cond_3

    .line 563
    .line 564
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 565
    .line 566
    .line 567
    move-result-wide v8

    .line 568
    :cond_3
    iput-wide v8, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->parentPid:J

    .line 569
    .line 570
    const-string p1, "intent_key_is_editing_collaboration_playlist"

    .line 571
    .line 572
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object p1

    .line 576
    check-cast p1, Ljava/lang/Boolean;

    .line 577
    .line 578
    if-eqz p1, :cond_4

    .line 579
    .line 580
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 581
    .line 582
    .line 583
    move-result p1

    .line 584
    goto :goto_2

    .line 585
    :cond_4
    move p1, v1

    .line 586
    :goto_2
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isCollaboratedPlaylist:Z

    .line 587
    .line 588
    const-string p1, "intent_key_add_item_to_playlist_in_mode"

    .line 589
    .line 590
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object p1

    .line 594
    check-cast p1, Ljava/lang/Boolean;

    .line 595
    .line 596
    if-eqz p1, :cond_5

    .line 597
    .line 598
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 599
    .line 600
    .line 601
    move-result p1

    .line 602
    goto :goto_3

    .line 603
    :cond_5
    move p1, v1

    .line 604
    :goto_3
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isAddItemToPlaylist:Z

    .line 605
    .line 606
    const-string p1, "intent_key_add_item_to_playlist"

    .line 607
    .line 608
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    move-result-object p1

    .line 612
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 613
    .line 614
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 615
    .line 616
    const-string p1, "intent_key_edit_title"

    .line 617
    .line 618
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object p1

    .line 622
    check-cast p1, Ljava/lang/Boolean;

    .line 623
    .line 624
    if-eqz p1, :cond_6

    .line 625
    .line 626
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 627
    .line 628
    .line 629
    move-result v1

    .line 630
    :cond_6
    iput-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEditMetaDataOnly:Z

    .line 631
    .line 632
    const-string p1, "artwork_background_color"

    .line 633
    .line 634
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object p1

    .line 638
    check-cast p1, Ljava/lang/String;

    .line 639
    .line 640
    if-nez p1, :cond_7

    .line 641
    .line 642
    goto :goto_4

    .line 643
    :cond_7
    move-object v3, p1

    .line 644
    :goto_4
    invoke-virtual {v5, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadPlaylistAndSession()V

    .line 648
    .line 649
    .line 650
    new-instance p1, LF5/j;

    .line 651
    .line 652
    invoke-direct {p1, p0, v2}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 653
    .line 654
    .line 655
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 656
    .line 657
    .line 658
    move-result-object p1

    .line 659
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->hidePublicSwitch$delegate:Lai/k;

    .line 660
    .line 661
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onEditPlaylistStateChanged$lambda$10(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$createMediaEntityToAdd(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->createMediaEntityToAdd()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getGenerationLoadingMessage(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getGenerationLoadingMessage(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getItemToAddToPlaylist$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getParentPid$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->parentPid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic access$getPlaylistBeingEdited$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPlaylistData(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/g;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistData()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSessionObserver$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Landroidx/lifecycle/K;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->sessionObserver:Landroidx/lifecycle/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_anthemAction$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemAction:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_anthemUpdate$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemUpdate:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_data$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_data:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_errorEventFlow$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_errorEventFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_numOfItemsInSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_numOfItemsInSession:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_rationaleState$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_rationaleState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_safetyMessage$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_safetyMessage:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_startEditSessionLiveData$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_startEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_suggestedSongsMetrics$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_suggestedSongsMetrics:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_titleToShow$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$loadEditSession(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/g;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadEditSession()LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$onEditPlaylistStateChanged(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->onEditPlaylistStateChanged(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$playlistTitleUpdated(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistTitleUpdated(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setCollaboratedPlaylist$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isCollaboratedPlaylist:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setContainerCollaboratorStatus$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->containerCollaboratorStatus:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setGenerationLoadingMessage(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setGenerationLoadingMessage(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setInitPlaylistPublicState$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initPlaylistPublicState:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPlaylistBeingEdited$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LJ9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LG9/c;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->sessionObserver$lambda$2$lambda$1$lambda$0(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LG9/c;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->hidePublicSwitch_delegate$lambda$13(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final createMediaEntityToAdd()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->itemToAddToPlaylist:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    :try_start_0
    invoke-static {v0}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p0

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    move-object v2, v1

    .line 24
    :goto_0
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    if-ne v3, v4, :cond_1

    .line 38
    .line 39
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isAddItemToPlaylist:Z

    .line 40
    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 v4, 0x0

    .line 45
    :goto_1
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setStrictLibraryInstance(Z)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    :cond_2
    return-object v0

    .line 49
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 50
    .line 51
    .line 52
    :cond_3
    return-object v1
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LK9/a;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getQuickActionData$lambda$4(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LK9/a;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic doAnthemQuery$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p3, LK9/a;->QUERY:LK9/a;

    .line 6
    .line 7
    :cond_0
    move-object v3, p3

    .line 8
    and-int/lit8 p3, p6, 0x8

    .line 9
    .line 10
    const/4 p7, 0x0

    .line 11
    if-eqz p3, :cond_1

    .line 12
    .line 13
    move-object v4, p7

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object v4, p4

    .line 16
    :goto_0
    and-int/lit8 p3, p6, 0x10

    .line 17
    .line 18
    if-eqz p3, :cond_2

    .line 19
    .line 20
    move-object v5, p7

    .line 21
    :goto_1
    move-object v0, p0

    .line 22
    move-object v1, p1

    .line 23
    move-object v2, p2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move-object v5, p5

    .line 26
    goto :goto_1

    .line 27
    :goto_2
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->doAnthemQuery(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->sessionObserver$lambda$2(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getCoverPositionForRecipeId(I)I
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->artworkCovers:LQj/x0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_2

    .line 11
    .line 12
    move-object v1, p0

    .line 13
    check-cast v1, Ljava/lang/Iterable;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    move-object v3, v2

    .line 30
    check-cast v3, Ln7/a$a;

    .line 31
    .line 32
    iget v3, v3, Ln7/a$a;->b:I

    .line 33
    .line 34
    if-ne v3, p1, :cond_0

    .line 35
    .line 36
    move-object v0, v2

    .line 37
    :cond_1
    check-cast v0, Ln7/a$a;

    .line 38
    .line 39
    :cond_2
    if-nez v0, :cond_3

    .line 40
    .line 41
    const/4 p0, 0x0

    .line 42
    return p0

    .line 43
    :cond_3
    invoke-interface {p0, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0
.end method

.method private final getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method private final getGenerationLoadingMessage(I)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->app:Landroid/app/Application;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const p1, 0x7f140634

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const v0, 0x7f140633

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f14062f

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, 0x7f14062e

    .line 42
    .line 43
    .line 44
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    filled-new-array {p1, v0, v1, v2}, [Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/util/Collection;

    .line 57
    .line 58
    sget-object v0, Lsi/c;->a:Lsi/c$a;

    .line 59
    .line 60
    invoke-static {p1, v0}, Lbi/v;->w0(Ljava/util/Collection;Lsi/c$a;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Ljava/lang/Number;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    const p1, 0x7f140631

    .line 83
    .line 84
    .line 85
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const v0, 0x7f140632

    .line 90
    .line 91
    .line 92
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const v1, 0x7f140635

    .line 97
    .line 98
    .line 99
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const v2, 0x7f140630

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    filled-new-array {p1, v0, v1, v2}, [Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Ljava/util/Collection;

    .line 119
    .line 120
    sget-object v0, Lsi/c;->a:Lsi/c$a;

    .line 121
    .line 122
    invoke-static {p1, v0}, Lbi/v;->w0(Ljava/util/Collection;Lsi/c$a;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, Ljava/lang/Number;

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_2
    :goto_0
    const-string p0, ""

    .line 141
    .line 142
    return-object p0
.end method

.method private final getPlaylistData()LQj/g;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-wide v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 30
    .line 31
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getQueryCommand(J)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {v0, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method private final getPlaylistPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method private final getQueryCommand(J)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(J)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, LN6/f$a;

    .line 16
    .line 17
    invoke-direct {p1}, LN6/f$a;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 p2, 0x1

    .line 21
    iput-boolean p2, p1, LN6/h$a;->f:Z

    .line 22
    .line 23
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 24
    .line 25
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance v0, LN6/f;

    .line 33
    .line 34
    invoke-direct {v0, p1}, LN6/f;-><init>(LN6/f$a;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/4 p1, 0x2

    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const/4 p1, 0x0

    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryOnlyEntityMetadata(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method

.method private static final getQuickActionData$lambda$4(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LK9/a;Ljava/lang/String;)Lkotlin/Unit;
    .locals 9

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "displayString"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/16 v7, 0x18

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v1, p0

    .line 18
    move-object v4, p1

    .line 19
    move-object v3, p2

    .line 20
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->doAnthemQuery$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method

.method public static synthetic getSuggestedSongs$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZILjava/lang/Object;)Landroidx/lifecycle/H;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getSuggestedSongs(Z)Landroidx/lifecycle/H;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final hidePublicSwitch_delegate$lambda$13(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v0

    .line 12
    :goto_0
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    move-object v0, p0

    .line 17
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 18
    .line 19
    :cond_1
    invoke-static {}, Lja/T0;->a()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-eqz p0, :cond_5

    .line 25
    .line 26
    invoke-static {}, Lja/T0;->d()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_5

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-ne p0, v1, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-ne p0, v1, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isOwner()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-nez p0, :cond_4

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    const/4 p0, 0x0

    .line 60
    return p0

    .line 61
    :cond_5
    :goto_1
    return v1
.end method

.method private final loadEditSession()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$g;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method private final loadPlaylistAndSession()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$h;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final onEditPlaylistStateChanged(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->e:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->e:I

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
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->resetGenerationLoadingMessage()V

    .line 59
    .line 60
    .line 61
    sget-object p2, LTa/s;->a:LTa/s;

    .line 62
    .line 63
    new-instance v2, LSb/w1;

    .line 64
    .line 65
    const/4 v4, 0x3

    .line 66
    invoke-direct {v2, p0, v4}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 70
    .line 71
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 72
    .line 73
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$j;->e:I

    .line 74
    .line 75
    invoke-virtual {p2, p1, v2, v0}, LTa/s;->m(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;LSb/w1;Lgi/c;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-ne p2, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    sget-object p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$b;->b:[I

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    aget p1, p2, p1

    .line 89
    .line 90
    if-eq p1, v3, :cond_6

    .line 91
    .line 92
    const/4 p2, 0x0

    .line 93
    const/4 v0, 0x2

    .line 94
    const/4 v1, 0x0

    .line 95
    if-eq p1, v0, :cond_5

    .line 96
    .line 97
    const/4 v0, 0x3

    .line 98
    if-eq p1, v0, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    invoke-static {p0, v1, v1, v0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->f:Ljava/util/HashMap;

    .line 106
    .line 107
    invoke-static {p0, p1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0, v1, v1, v0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->startGeneratingLoadingMessages()V

    .line 115
    .line 116
    .line 117
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method

.method private static final onEditPlaylistStateChanged$lambda$10(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->shaderState:LQj/x0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LTa/n0;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    instance-of p0, p0, LTa/n0$b;

    .line 13
    .line 14
    return p0
.end method

.method private final playlistTitleUpdated(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic populateCoversData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->populateCoversData(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final resetGenerationLoadingMessage()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->generationMessageJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->generationMessageJob:LNj/r0;

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setGenerationLoadingMessage(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private final saveDescriptionToPlaylistSession()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->newDescription:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v1, LJ6/f$a;->PLAYLIST_DESCRIPTION:LJ6/f$a;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->newDescription:Ljava/lang/String;

    .line 19
    .line 20
    invoke-interface {v0, v1, p0}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic savePlaylist$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->savePlaylist(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final savePlaylistExpression(Ln7/a$a;)V
    .locals 10

    .line 1
    iget v0, p1, Ln7/a$a;->b:I

    .line 2
    .line 3
    sget-object v1, Ln7/a$b;->EXPRESSION_1:Ln7/a$b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ln7/a$b;->a()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-lt v0, v1, :cond_1

    .line 11
    .line 12
    sget-object v0, Ln7/a;->a:Ln7/a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coversColors:Ljava/util/List;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v0, "adapterColors"

    .line 20
    .line 21
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 25
    .line 26
    iget v0, p1, Ln7/a$a;->b:I

    .line 27
    .line 28
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    new-instance v6, Lcom/apple/android/music/model/ColorInfo;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/String;

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    invoke-static {v4, v0}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    check-cast v7, Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v4, v7}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    const/4 v8, 0x2

    .line 57
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    check-cast v8, Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v4, v8}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    const/4 v9, 0x3

    .line 68
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v4, v1}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-direct {v6, v0, v7, v8, v1}, Lcom/apple/android/music/model/ColorInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p1, Ln7/a$a;->d:Ljava/lang/Integer;

    .line 82
    .line 83
    if-eqz p1, :cond_0

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    invoke-static {p1}, Ln7/a;->a(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v4, p1}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    :cond_0
    move-object v7, v2

    .line 98
    const/4 v4, 0x0

    .line 99
    const/4 v8, 0x1

    .line 100
    const/4 v9, 0x0

    .line 101
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 102
    .line 103
    .line 104
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    sget-object v1, Ln7/a$b;->EXPRESSION_0:Ln7/a$b;

    .line 108
    .line 109
    invoke-virtual {v1}, Ln7/a$b;->a()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-ne v0, v1, :cond_3

    .line 114
    .line 115
    iget-object p1, p1, Ln7/a$a;->i:Ljava/util/List;

    .line 116
    .line 117
    if-eqz p1, :cond_2

    .line 118
    .line 119
    new-instance v0, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 120
    .line 121
    const/4 v3, 0x0

    .line 122
    const/4 v4, 0x0

    .line 123
    const-string v1, "0.0"

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    const/16 v5, 0xc

    .line 127
    .line 128
    const/4 v6, 0x0

    .line 129
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 130
    .line 131
    .line 132
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_2
    new-instance v1, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 136
    .line 137
    const/4 v4, 0x0

    .line 138
    const/4 v5, 0x0

    .line 139
    const-string v2, "0.1"

    .line 140
    .line 141
    const/4 v3, 0x0

    .line 142
    const/16 v6, 0xc

    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 146
    .line 147
    .line 148
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 152
    .line 153
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 154
    .line 155
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 159
    .line 160
    if-eqz p1, :cond_4

    .line 161
    .line 162
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 163
    .line 164
    if-eqz p0, :cond_4

    .line 165
    .line 166
    invoke-interface {p0, p1}, LJ9/a;->w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 167
    .line 168
    .line 169
    :cond_4
    return-void
.end method

.method private final savePlaylistPublicState()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistPublicSwitchState:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0, v0}, LJ9/a;->makePlaylistVisible(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private static final sessionObserver$lambda$2(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/medialibrary/playlist/events/d;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$n;

    .line 15
    .line 16
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$n;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    instance-of v0, p1, LG9/t;

    .line 24
    .line 25
    if-eqz v0, :cond_8

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_rationaleState:LQj/j0;

    .line 28
    .line 29
    move-object v3, p1

    .line 30
    check-cast v3, LG9/t;

    .line 31
    .line 32
    iget-object v4, v3, LG9/t;->e:Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {v0, v4}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_safetyMessage:LQj/j0;

    .line 38
    .line 39
    iget-object v4, v3, LG9/t;->g:LK6/b;

    .line 40
    .line 41
    invoke-interface {v0, v4}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, v3, LG9/t;->b:LK9/b;

    .line 45
    .line 46
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 50
    .line 51
    invoke-interface {v4}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 56
    .line 57
    if-eqz v5, :cond_1

    .line 58
    .line 59
    invoke-interface {v5}, LJ9/a;->s()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    move-object v5, v2

    .line 65
    :goto_0
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-nez v4, :cond_4

    .line 70
    .line 71
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 72
    .line 73
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 74
    .line 75
    if-eqz v5, :cond_2

    .line 76
    .line 77
    invoke-interface {v5}, LJ9/a;->s()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    if-nez v5, :cond_3

    .line 82
    .line 83
    :cond_2
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 84
    .line 85
    invoke-interface {v5}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    check-cast v5, Ljava/lang/String;

    .line 90
    .line 91
    :cond_3
    invoke-interface {v4, v5}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$b;->a:[I

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    aget v0, v4, v0

    .line 101
    .line 102
    iget-object v4, v3, LG9/t;->f:Ljava/lang/String;

    .line 103
    .line 104
    const-string v5, "_"

    .line 105
    .line 106
    const/4 v6, 0x0

    .line 107
    packed-switch v0, :pswitch_data_0

    .line 108
    .line 109
    .line 110
    new-instance p0, Lai/n;

    .line 111
    .line 112
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 113
    .line 114
    .line 115
    throw p0

    .line 116
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemUpdate:LQj/j0;

    .line 117
    .line 118
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 119
    .line 120
    .line 121
    move-result-wide v0

    .line 122
    new-instance v2, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_2

    .line 144
    .line 145
    :pswitch_1
    iget-object p1, v3, LG9/t;->d:Ljava/util/ArrayList;

    .line 146
    .line 147
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->anthemSuggestions:Ljava/util/List;

    .line 148
    .line 149
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$o;

    .line 154
    .line 155
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$o;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 156
    .line 157
    .line 158
    invoke-static {p1, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 159
    .line 160
    .line 161
    goto/16 :goto_2

    .line 162
    .line 163
    :pswitch_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 164
    .line 165
    if-eqz v0, :cond_5

    .line 166
    .line 167
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 168
    .line 169
    .line 170
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 171
    .line 172
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemUpdate:LQj/j0;

    .line 179
    .line 180
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 181
    .line 182
    .line 183
    move-result-wide v0

    .line 184
    new-instance v3, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 206
    .line 207
    invoke-interface {p1, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    const/4 p1, 0x1

    .line 211
    invoke-static {p0, v6, p1, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_2

    .line 215
    .line 216
    :pswitch_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemUpdate:LQj/j0;

    .line 217
    .line 218
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 219
    .line 220
    .line 221
    move-result-wide v7

    .line 222
    new-instance v0, Ljava/lang/StringBuilder;

    .line 223
    .line 224
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    invoke-static {p0, v6, v6, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    goto :goto_2

    .line 247
    :pswitch_4
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_anthemUpdate:LQj/j0;

    .line 248
    .line 249
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 250
    .line 251
    .line 252
    move-result-wide v7

    .line 253
    new-instance v0, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    invoke-static {p0, v6, v6, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    goto :goto_2

    .line 278
    :pswitch_5
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->ideasList:LM0/q;

    .line 279
    .line 280
    iget-object v0, v3, LG9/t;->c:Ljava/util/List;

    .line 281
    .line 282
    check-cast v0, Ljava/lang/Iterable;

    .line 283
    .line 284
    new-instance v1, Ljava/util/ArrayList;

    .line 285
    .line 286
    const/16 v3, 0xa

    .line 287
    .line 288
    invoke-static {v0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 293
    .line 294
    .line 295
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    if-eqz v3, :cond_7

    .line 304
    .line 305
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    add-int/lit8 v4, v6, 0x1

    .line 310
    .line 311
    if-ltz v6, :cond_6

    .line 312
    .line 313
    check-cast v3, LG9/c;

    .line 314
    .line 315
    new-instance v5, Lw7/f;

    .line 316
    .line 317
    iget-object v7, v3, LG9/c;->a:Ljava/lang/String;

    .line 318
    .line 319
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/o;

    .line 320
    .line 321
    invoke-direct {v8, p0, v3, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/o;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LG9/c;I)V

    .line 322
    .line 323
    .line 324
    iget-object v3, v3, LG9/c;->b:Ljava/lang/String;

    .line 325
    .line 326
    invoke-direct {v5, v7, v3, v8}, Lw7/f;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/o;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move v6, v4

    .line 333
    goto :goto_1

    .line 334
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 335
    .line 336
    .line 337
    throw v2

    .line 338
    :cond_7
    invoke-virtual {p1, v1}, LM0/q;->addAll(Ljava/util/Collection;)Z

    .line 339
    .line 340
    .line 341
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->rationaleState:LQj/x0;

    .line 342
    .line 343
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object p0

    .line 347
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    return-void

    .line 351
    :cond_8
    instance-of v0, p1, Lcom/apple/android/medialibrary/playlist/events/b;

    .line 352
    .line 353
    if-eqz v0, :cond_a

    .line 354
    .line 355
    move-object v0, p1

    .line 356
    check-cast v0, Lcom/apple/android/medialibrary/playlist/events/b;

    .line 357
    .line 358
    iget-object v1, v0, Lcom/apple/android/medialibrary/playlist/events/b;->c:LK6/a;

    .line 359
    .line 360
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->ERROR:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 364
    .line 365
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V

    .line 366
    .line 367
    .line 368
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 369
    .line 370
    invoke-interface {v1, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_safetyMessage:LQj/j0;

    .line 374
    .line 375
    invoke-interface {v1, v2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_safetyMessage:LQj/j0;

    .line 379
    .line 380
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    if-nez v1, :cond_9

    .line 385
    .line 386
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_errorEventFlow:LQj/j0;

    .line 387
    .line 388
    invoke-interface {v1, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_rationaleState:LQj/j0;

    .line 392
    .line 393
    iget-object p1, v0, Lcom/apple/android/medialibrary/playlist/events/b;->b:Ljava/lang/String;

    .line 394
    .line 395
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    :cond_a
    return-void

    .line 399
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static final sessionObserver$lambda$2$lambda$1$lambda$0(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LG9/c;I)Lkotlin/Unit;
    .locals 8

    .line 1
    iget-object v1, p1, LG9/c;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    const/16 v6, 0x14

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    iget-object v2, p1, LG9/c;->a:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    move-object v0, p0

    .line 15
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->doAnthemQuery$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method private final setFirstTrackArtwork(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->firstTrackArtwork:Lz0/t0;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->firstTrackArtwork:Lz0/t0;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private final setGenerationLoadingMessage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_generationMessage:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final startGeneratingLoadingMessages()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->generationMessageJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$r;

    .line 14
    .line 15
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$r;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x3

    .line 19
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->generationMessageJob:LNj/r0;

    .line 24
    .line 25
    return-void
.end method

.method private final updateCustomArtworkInPlaylistSession(Landroid/net/Uri;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mounted"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v1, Ljava/io/File;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    sget-object v0, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p0, v0, p1}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method private final updateEditStateOnQueryProcessingEvent(ZZ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_editState:LQj/j0;

    .line 12
    .line 13
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 18
    .line 19
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->IDLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 28
    .line 29
    if-ne v1, v0, :cond_2

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    sget-object p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 37
    .line 38
    if-ne v1, p2, :cond_3

    .line 39
    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 46
    .line 47
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->IDLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 48
    .line 49
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->PRE_INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 50
    .line 51
    sget-object v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 52
    .line 53
    sget-object v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 54
    .line 55
    sget-object v7, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->ERROR:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 56
    .line 57
    filled-new-array/range {v2 .. v7}, [Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    move-object p1, v6

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    move-object p1, v1

    .line 74
    :goto_1
    if-eq p1, v1, :cond_5

    .line 75
    .line 76
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V

    .line 83
    .line 84
    .line 85
    :cond_5
    return-void
.end method

.method public static synthetic updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent(ZZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final updateEditStateOnQuerySubmissionEvent()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final clearSelectedIdsForDeletion()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numTrackSelectedForDeletion:LQj/j0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final doAnthemQuery(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LK9/a;",
            "Ljava/lang/Integer;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v0, v1}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_errorEventFlow:LQj/j0;

    .line 23
    .line 24
    new-instance p1, Lcom/apple/android/medialibrary/playlist/events/b;

    .line 25
    .line 26
    sget-object p2, LK6/a;->ANTHEM_NETWORK:LK6/a;

    .line 27
    .line 28
    const-string p3, "client_network"

    .line 29
    .line 30
    invoke-direct {p1, p2, p3}, Lcom/apple/android/medialibrary/playlist/events/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    sget-object v0, LK9/a;->REFRESH:LK9/a;

    .line 38
    .line 39
    if-ne p3, v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    :goto_0
    const/4 v1, 0x1

    .line 52
    if-ge v0, v1, :cond_2

    .line 53
    .line 54
    new-instance p1, Lcom/apple/android/medialibrary/playlist/events/b;

    .line 55
    .line 56
    sget-object p2, LK6/a;->ANTHEM_QUICK_ACTION_REFRESH:LK6/a;

    .line 57
    .line 58
    const-string p3, "no_min_count_to_refresh"

    .line 59
    .line 60
    invoke-direct {p1, p2, p3}, Lcom/apple/android/medialibrary/playlist/events/b;-><init>(LK6/a;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_errorEventFlow:LQj/j0;

    .line 64
    .line 65
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    sget-object v0, Lja/c;->a:Lja/c;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 79
    .line 80
    sget-object v2, Lja/c;->C:LO2/e$a;

    .line 81
    .line 82
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 86
    .line 87
    invoke-interface {v0, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_safetyMessage:LQj/j0;

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    if-eqz p5, :cond_3

    .line 97
    .line 98
    invoke-interface {p5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    :cond_3
    iget-object p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 102
    .line 103
    invoke-interface {p5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p5

    .line 107
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 111
    .line 112
    .line 113
    move-result-object p5

    .line 114
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;

    .line 115
    .line 116
    const/4 v7, 0x0

    .line 117
    move-object v6, p0

    .line 118
    move-object v3, p1

    .line 119
    move-object v5, p2

    .line 120
    move-object v4, p3

    .line 121
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;-><init>(Ljava/lang/String;LK9/a;Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 122
    .line 123
    .line 124
    const/4 p0, 0x3

    .line 125
    invoke-static {p5, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 126
    .line 127
    .line 128
    invoke-direct {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQuerySubmissionEvent()V

    .line 129
    .line 130
    .line 131
    iget-object p0, v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_queryEventForMetrics:LQj/j0;

    .line 132
    .line 133
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/t;

    .line 134
    .line 135
    invoke-direct {p1, v3, v4, p4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/t;-><init>(Ljava/lang/String;LK9/a;Ljava/lang/Integer;)V

    .line 136
    .line 137
    .line 138
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method public final endSession()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_endEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getAnthemUpdate()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->anthemUpdate:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getApp()Landroid/app/Application;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->app:Landroid/app/Application;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtworkCovers()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/List<",
            "Ln7/a$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->artworkCovers:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCoverSelected()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverSelected:I

    .line 2
    .line 3
    return p0
.end method

.method public final getCpuLoadState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LUa/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->cpuLoadState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentCoverIndex()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverSelected:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 7
    .line 8
    sget-object v1, Ln7/a$d;->FOUR_UP:Ln7/a$d;

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_1
    sget-object v1, Ln7/a$d;->GENERATED_ARTWORK:Ln7/a$d;

    .line 15
    .line 16
    if-ne v0, v1, :cond_2

    .line 17
    .line 18
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->currentGeneratedArtRecipeId:I

    .line 19
    .line 20
    sget-object v1, Ln7/a$b;->EXPRESSION_0:Ln7/a$b;

    .line 21
    .line 22
    invoke-virtual {v1}, Ln7/a$b;->a()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eq v0, v1, :cond_2

    .line 27
    .line 28
    sget-object v0, Ln7/a;->a:Ln7/a;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_artworkCovers:LQj/j0;

    .line 31
    .line 32
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ljava/util/List;

    .line 37
    .line 38
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->currentGeneratedArtRecipeId:I

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1}, Ln7/a;->c(ILjava/util/List;)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_2
    const/4 p0, 0x0

    .line 49
    return p0
.end method

.method public final getData()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->data:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDefaultCover()Ln7/a$a;
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-interface {v0, v1}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    :goto_0
    invoke-static {v0}, Ln7/a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coversColors:Ljava/util/List;

    .line 30
    .line 31
    :cond_1
    sget-object v0, Ln7/a;->a:Ln7/a;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->app:Landroid/app/Application;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-string v3, "getApplicationContext(...)"

    .line 40
    .line 41
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 45
    .line 46
    invoke-interface {v3}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    move-object v5, v3

    .line 51
    check-cast v5, Ljava/lang/String;

    .line 52
    .line 53
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coversColors:Ljava/util/List;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    const-string p0, "colors"

    .line 59
    .line 60
    invoke-static {v7, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    move-object p0, v7

    .line 64
    check-cast p0, Ljava/util/Collection;

    .line 65
    .line 66
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    const/4 v0, 0x0

    .line 71
    if-nez p0, :cond_2

    .line 72
    .line 73
    new-instance v12, Lfc/d;

    .line 74
    .line 75
    const/4 p0, 0x6

    .line 76
    invoke-direct {v12, v2, v0, p0, v1}, Lfc/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v12, v7}, Lfc/d;->setIncomingColors(Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Ln7/a$b;->EXPRESSION_9:Ln7/a$b;

    .line 83
    .line 84
    invoke-virtual {p0}, Ln7/a$b;->a()I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    new-instance v4, Ln7/a$a;

    .line 89
    .line 90
    const/4 p0, -0x1

    .line 91
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    const/4 v11, 0x0

    .line 96
    const/16 v14, 0x370

    .line 97
    .line 98
    const/4 v9, 0x0

    .line 99
    const/4 v10, 0x0

    .line 100
    const/4 v13, 0x0

    .line 101
    invoke-direct/range {v4 .. v14}, Ln7/a$a;-><init>(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lfc/d;Ljava/util/List;I)V

    .line 102
    .line 103
    .line 104
    return-object v4

    .line 105
    :cond_2
    return-object v0
.end method

.method public final getDismissDialogTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/CharSequence;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 16
    .line 17
    const p0, 0x7f1407ee

    .line 18
    .line 19
    .line 20
    const-string v0, "getString(...)"

    .line 21
    .line 22
    invoke-static {p0, v0}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    check-cast p0, Ljava/lang/String;

    .line 27
    .line 28
    return-object p0
.end method

.method public final getEditState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->editState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEndEditSessionLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "LJ9/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_endEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEndTriggeredExternally()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->endTriggeredExternally:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getErrorEventFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/medialibrary/playlist/events/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->errorEventFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFirstTrackArtwork()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->firstTrackArtwork:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFirstTrackColor()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LV0/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->firstTrackColor:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getGenerationMessage()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->generationMessage:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHidePublicSwitch()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->hidePublicSwitch$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getIdeasList()LM0/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM0/q<",
            "Lw7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->ideasList:LM0/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInitialBackgroundColor-0d7_KjU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initialBackgroundColor:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLaunchMode()Lcom/apple/android/music/utils/w0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->launchMode:Lcom/apple/android/music/utils/w0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveImageUrls()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLoadingText()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricsPageId()Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0

    .line 23
    :cond_2
    :goto_0
    const-string p0, "NewPlaylist"

    .line 24
    .line 25
    return-object p0
.end method

.method public final getMotionEnabled()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->motionEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNewDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->newDescription:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNumOfItemsInSession()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numOfItemsInSession:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNumTrackSelectedForDeletion()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numTrackSelectedForDeletion:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "pageResponse"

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

.method public final getPid()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getPlaylistDuration(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;->c:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;->c:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 52
    .line 53
    if-eqz p0, :cond_4

    .line 54
    .line 55
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$e;->c:I

    .line 56
    .line 57
    invoke-interface {p0}, LJ9/a;->i()Ljava/lang/Long;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 67
    .line 68
    .line 69
    move-result-wide p0

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    const-wide/16 p0, 0x0

    .line 72
    .line 73
    :goto_2
    new-instance v0, Ljava/lang/Long;

    .line 74
    .line 75
    invoke-direct {v0, p0, p1}, Ljava/lang/Long;-><init>(J)V

    .line 76
    .line 77
    .line 78
    return-object v0
.end method

.method public final getPlaylistPublicSwitchState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistPublicSwitchState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistSaveJob()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistSaveJob:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getQueryEventForMetrics()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->queryEventForMetrics:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getQuickActionData(Z)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Ls7/z;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getDisabledQuickActionsDictionary()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v1, v2

    .line 19
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, 0x4

    .line 26
    if-lt v3, v4, :cond_1

    .line 27
    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->app:Landroid/app/Application;

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    new-instance v4, LSb/n;

    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    invoke-direct {v4, p0, v5}, LSb/n;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    const-string v5, "getString(...)"

    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    sget-object v7, LK9/a;->ADD:LK9/a;

    .line 48
    .line 49
    invoke-virtual {v7}, LK9/a;->getTitle()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-interface {v1, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-ne v7, v6, :cond_2

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    new-instance v7, Ls7/z;

    .line 61
    .line 62
    const v8, 0x7f140847

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const v9, 0x7f0807df

    .line 73
    .line 74
    .line 75
    sget-object v10, LK9/a;->ADD:LK9/a;

    .line 76
    .line 77
    invoke-direct {v7, v8, v9, v10, v4}, Ls7/z;-><init>(Ljava/lang/String;ILK9/a;LSb/n;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :goto_1
    if-eqz v1, :cond_3

    .line 84
    .line 85
    sget-object v7, LK9/a;->REFRESH:LK9/a;

    .line 86
    .line 87
    invoke-virtual {v7}, LK9/a;->getTitle()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-interface {v1, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-ne v7, v6, :cond_3

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    new-instance v7, Ls7/z;

    .line 99
    .line 100
    const v8, 0x7f140849

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const v9, 0x7f0807e0

    .line 111
    .line 112
    .line 113
    sget-object v10, LK9/a;->REFRESH:LK9/a;

    .line 114
    .line 115
    invoke-direct {v7, v8, v9, v10, v4}, Ls7/z;-><init>(Ljava/lang/String;ILK9/a;LSb/n;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    :goto_2
    const/4 v7, 0x0

    .line 122
    if-eqz v1, :cond_4

    .line 123
    .line 124
    sget-object v8, LK9/a;->REORDER:LK9/a;

    .line 125
    .line 126
    invoke-virtual {v8}, LK9/a;->getTitle()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    invoke-interface {v1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    if-ne v8, v6, :cond_4

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_4
    new-instance v8, Ls7/z;

    .line 138
    .line 139
    const v9, 0x7f14084b

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    invoke-static {v9, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sget-object v5, LK9/a;->REORDER:LK9/a;

    .line 150
    .line 151
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 152
    .line 153
    if-eqz p0, :cond_5

    .line 154
    .line 155
    invoke-interface {p0}, LJ9/a;->numOfItems()I

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    goto :goto_3

    .line 160
    :cond_5
    move p0, v7

    .line 161
    :goto_3
    if-le p0, v6, :cond_6

    .line 162
    .line 163
    move-object v2, v4

    .line 164
    :cond_6
    const p0, 0x7f08079e

    .line 165
    .line 166
    .line 167
    invoke-direct {v8, v9, p0, v5, v2}, Ls7/z;-><init>(Ljava/lang/String;ILK9/a;LSb/n;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    :goto_4
    if-eqz v1, :cond_7

    .line 174
    .line 175
    sget-object p0, LK9/a;->TITLE:LK9/a;

    .line 176
    .line 177
    invoke-virtual {p0}, LK9/a;->getTitle()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-interface {v1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    if-ne p0, v6, :cond_7

    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_7
    move v6, v7

    .line 189
    :goto_5
    if-nez v6, :cond_9

    .line 190
    .line 191
    new-instance p0, Ls7/z;

    .line 192
    .line 193
    if-eqz p1, :cond_8

    .line 194
    .line 195
    const p1, 0x7f140848

    .line 196
    .line 197
    .line 198
    invoke-virtual {v3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    goto :goto_6

    .line 203
    :cond_8
    const p1, 0x7f14084a

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    :goto_6
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    const v1, 0x7f08079d

    .line 214
    .line 215
    .line 216
    sget-object v2, LK9/a;->TITLE:LK9/a;

    .line 217
    .line 218
    invoke-direct {p0, p1, v1, v2, v4}, Ls7/z;-><init>(Ljava/lang/String;ILK9/a;LSb/n;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    :cond_9
    :goto_7
    return-object v0
.end method

.method public final getRationaleState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->rationaleState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRevisionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ9/a;->h()Ljava/lang/String;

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

.method public final getSafetyMessage()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LK6/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->safetyMessage:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSessionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ9/a;->d()Ljava/lang/String;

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

.method public final getShaderState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LTa/n0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->shaderState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStartEditSessionLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "LJ9/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_startEditSessionLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSuggestedSongs(Z)Landroidx/lifecycle/H;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->suggestedSongsRepo:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 6
    .line 7
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;-><init>(Lu3/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->suggestedSongsRepo:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 19
    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$f;

    .line 28
    .line 29
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$f;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x3

    .line 33
    invoke-static {v1, v0, v0, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->suggestedSongsRepo:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 37
    .line 38
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance p0, Lkotlin/Pair;

    .line 42
    .line 43
    const-string v1, "limit"

    .line 44
    .line 45
    const-string v2, "25"

    .line 46
    .line 47
    invoke-direct {p0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lkotlin/Pair;

    .line 51
    .line 52
    const-string v2, "types"

    .line 53
    .line 54
    const-string v3, "songs"

    .line 55
    .line 56
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance v2, Lkotlin/Pair;

    .line 60
    .line 61
    const-string v3, "contexts"

    .line 62
    .line 63
    const-string v4, "playlist-suggested-songs"

    .line 64
    .line 65
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v3, Lkotlin/Pair;

    .line 69
    .line 70
    const-string v4, "platform"

    .line 71
    .line 72
    const-string v6, "android"

    .line 73
    .line 74
    invoke-direct {v3, v4, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    filled-new-array {p0, v1, v2, v3}, [Lkotlin/Pair;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    if-eqz p0, :cond_2

    .line 94
    .line 95
    if-nez p1, :cond_2

    .line 96
    .line 97
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    :cond_2
    iget-object p0, v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    if-eqz p0, :cond_3

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    goto :goto_0

    .line 111
    :cond_3
    move-object v1, v0

    .line 112
    :goto_0
    if-eqz p0, :cond_5

    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-eqz p0, :cond_5

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-eqz p0, :cond_5

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-lez v2, :cond_4

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    move-object p0, v0

    .line 134
    :goto_1
    if-nez p0, :cond_6

    .line 135
    .line 136
    :cond_5
    const-string p0, " "

    .line 137
    .line 138
    :cond_6
    iget-object v2, v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->e:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 139
    .line 140
    if-nez v2, :cond_7

    .line 141
    .line 142
    new-instance v2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 143
    .line 144
    new-instance v3, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 145
    .line 146
    const-string v4, "playlists"

    .line 147
    .line 148
    invoke-direct {v3, v1, v4}, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V

    .line 152
    .line 153
    .line 154
    iput-object v2, v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->e:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 155
    .line 156
    :cond_7
    iget-object p0, v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->e:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 157
    .line 158
    if-eqz p0, :cond_8

    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->getRequestBodyWithImpressions()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    if-eqz p0, :cond_8

    .line 165
    .line 166
    sget-object v1, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 167
    .line 168
    const-string v1, "application/json"

    .line 169
    .line 170
    invoke-static {v1}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-static {p0, v1}, Ljk/C$a;->b(Ljava/lang/String;Ljk/w;)Ljk/B;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 179
    .line 180
    sget-object p0, LXj/b;->b:LXj/b;

    .line 181
    .line 182
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;

    .line 183
    .line 184
    const/4 v9, 0x0

    .line 185
    move v8, p1

    .line 186
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/y;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/z;Ljava/util/LinkedHashMap;Ljk/B;ZLkotlin/coroutines/Continuation;)V

    .line 187
    .line 188
    .line 189
    iget-object p1, v5, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a:Lu3/a;

    .line 190
    .line 191
    const/4 v1, 0x2

    .line 192
    invoke-static {p1, p0, v0, v4, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    return-object p0

    .line 200
    :cond_8
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    return-object p0
.end method

.method public final getSuggestedSongsMetrics()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->suggestedSongsMetrics:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitleToShow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->titleToShow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTypingSpeed()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->typingSpeed:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final goToEditCoverFragment(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/utils/w0;->COVER_ONLY:Lcom/apple/android/music/utils/w0;

    .line 12
    .line 13
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "intent_destination_id"

    .line 17
    .line 18
    const v1, 0x7f0a02f3

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {p1, v0, p0, v1}, LM9/p;->c(Landroid/content/Context;ILandroid/os/Bundle;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final hideUndoRedoButtons()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numOfItemsInSession:LQj/x0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-gtz v0, :cond_3

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, v1

    .line 26
    :goto_0
    if-gtz v0, :cond_3

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0}, LJ9/a;->B()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    move v0, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v0, v1

    .line 46
    :goto_1
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 49
    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-interface {p0}, LJ9/a;->p()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-nez p0, :cond_2

    .line 57
    .line 58
    move p0, v2

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move p0, v1

    .line 61
    :goto_2
    if-eqz p0, :cond_3

    .line 62
    .line 63
    return v2

    .line 64
    :cond_3
    return v1
.end method

.method public final isAnthemEnabled()Z
    .locals 0

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isAnthemEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->y(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public final isEditMetaDataOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEditMetaDataOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numOfItemsInSession:LQj/x0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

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

.method public final isEmptyState(Lz0/n;I)Z
    .locals 0

    .line 1
    const p2, 0x641395c3

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numOfItemsInSession:LQj/x0;

    .line 8
    .line 9
    invoke-static {p0, p1}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/lang/Number;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 29
    .line 30
    .line 31
    return p0
.end method

.method public final isFeatureInBeta()Z
    .locals 2

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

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
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isPlaylistEditFeatureInBeta()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne p0, v1, :cond_0

    .line 14
    .line 15
    move v0, v1

    .line 16
    :cond_0
    return v0
.end method

.method public final isNewPlaylist()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final isPlaylistCollaborated()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isCollaboratedPlaylist:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPlaylistCollaborator()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isCollaboratedPlaylist:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->containerCollaboratorStatus:I

    .line 6
    .line 7
    sget-object v0, LB6/a;->ActiveCollaborator:LB6/a;

    .line 8
    .line 9
    invoke-virtual {v0}, LB6/a;->a()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ne p0, v0, :cond_0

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

.method public final isPlaylistHost()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->containerCollaboratorStatus:I

    .line 2
    .line 3
    sget-object v0, LB6/a;->Host:LB6/a;

    .line 4
    .line 5
    invoke-virtual {v0}, LB6/a;->a()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final isTrackSelectedForDeletion(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final moveItem(II)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, LJ9/a;->moveItemToIdx(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LJ9/a;->sessionLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->sessionObserver:Landroidx/lifecycle/K;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onEditTextFocusChanged(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->editState:LQj/x0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->IDLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 17
    .line 18
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->PRE_INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 19
    .line 20
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->INPUT:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 21
    .line 22
    filled-new-array {v2, v3, v4}, [Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-static {v5}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-interface {v5, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v1, :cond_4

    .line 35
    .line 36
    if-nez v5, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    if-eqz p1, :cond_1

    .line 40
    .line 41
    move-object v2, v3

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-eq v0, v3, :cond_3

    .line 44
    .line 45
    if-ne v0, v4, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move-object v2, v0

    .line 49
    :cond_3
    :goto_0
    if-eq v2, v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V

    .line 52
    .line 53
    .line 54
    :cond_4
    :goto_1
    return-void
.end method

.method public final onFirstTrackInfoChanged(Lw7/q0;)V
    .locals 4

    .line 1
    const-string v0, "trackInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lw7/q0;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setFirstTrackArtwork(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_firstTrackColor:LQj/j0;

    .line 12
    .line 13
    iget-object p1, p1, Lw7/q0;->c:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/utils/ExtensionsKt;->y(Ljava/lang/String;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-wide v0, LV0/y;->b:J

    .line 23
    .line 24
    :goto_0
    const p1, 0x3ecccccd    # 0.4f

    .line 25
    .line 26
    .line 27
    invoke-static {v0, v1, p1}, LV0/y;->b(JF)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    sget-wide v2, LV0/y;->b:J

    .line 32
    .line 33
    const p1, 0x3f19999a    # 0.6f

    .line 34
    .line 35
    .line 36
    invoke-static {v2, v3, p1}, LV0/y;->b(JF)J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    invoke-static {v0, v1, v2, v3}, LF3/m;->A(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    new-instance p1, LV0/y;

    .line 45
    .line 46
    invoke-direct {p1, v0, v1}, LV0/y;-><init>(J)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final onSavePlaylist(Ljava/lang/String;)LNj/r0;
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$k;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$k;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistSaveJob:LNj/r0;

    .line 17
    .line 18
    return-object p1
.end method

.method public final onSuggestedSongClicked(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->suggestedSongsRepo:Lcom/apple/android/music/collection/mediaapi/viewmodel/z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Ljava/util/List;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    check-cast v2, Ljava/util/Collection;

    .line 19
    .line 20
    invoke-static {v2}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-lt p1, v3, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/z;->a()Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    :goto_1
    move-object p1, v1

    .line 55
    :goto_2
    if-eqz p1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$l;

    .line 65
    .line 66
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$l;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x3

    .line 70
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

.method public final playlistDescriptionUpdated(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "description"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->newDescription:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final playlistPublicStateUpdated(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistPublicSwitchState:Lz0/t0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final populateCoversData(Z)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Ln7/a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coversColors:Ljava/util/List;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrl:Ljava/lang/String;

    .line 19
    .line 20
    const-string v2, "error url"

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrl:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->launchMode:Lcom/apple/android/music/utils/w0;

    .line 41
    .line 42
    sget-object v4, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 43
    .line 44
    if-eq v0, v4, :cond_4

    .line 45
    .line 46
    sget-object v4, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST_WITH_TRACKS:Lcom/apple/android/music/utils/w0;

    .line 47
    .line 48
    if-ne v0, v4, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrls:Ljava/util/List;

    .line 52
    .line 53
    if-eqz v0, :cond_9

    .line 54
    .line 55
    invoke-static {v1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_9

    .line 66
    .line 67
    sget-object v0, Ln7/a$d;->FOUR_UP:Ln7/a$d;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-interface {v0}, LJ9/a;->v()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getVersion()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    goto :goto_2

    .line 87
    :cond_5
    move-object v0, v3

    .line 88
    :goto_2
    if-eqz v0, :cond_8

    .line 89
    .line 90
    const-string v1, "1.0"

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_8

    .line 97
    .line 98
    if-eqz p1, :cond_6

    .line 99
    .line 100
    sget-object v0, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    .line 101
    .line 102
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 106
    .line 107
    if-eqz v0, :cond_7

    .line 108
    .line 109
    invoke-interface {v0}, LJ9/a;->v()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_7

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getId()Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-eqz v0, :cond_7

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    goto :goto_3

    .line 126
    :cond_7
    const/4 v0, -0x1

    .line 127
    :goto_3
    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->currentGeneratedArtRecipeId:I

    .line 128
    .line 129
    sget-object v0, Ln7/a$d;->GENERATED_ARTWORK:Ln7/a$d;

    .line 130
    .line 131
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_8
    sget-object v0, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    .line 135
    .line 136
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 137
    .line 138
    :cond_9
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 139
    .line 140
    if-eqz v0, :cond_a

    .line 141
    .line 142
    sget-object v1, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 143
    .line 144
    invoke-interface {v0, v1}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    :cond_a
    if-eqz p1, :cond_b

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrl:Ljava/lang/String;

    .line 152
    .line 153
    if-nez p1, :cond_c

    .line 154
    .line 155
    :goto_5
    move-object v9, v3

    .line 156
    goto :goto_6

    .line 157
    :cond_c
    move-object v9, p1

    .line 158
    :goto_6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_artworkCovers:LQj/j0;

    .line 159
    .line 160
    sget-object v0, Ln7/a;->a:Ln7/a;

    .line 161
    .line 162
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->app:Landroid/app/Application;

    .line 163
    .line 164
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    const-string v1, "getApplicationContext(...)"

    .line 169
    .line 170
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 174
    .line 175
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    move-object v5, v1

    .line 180
    check-cast v5, Ljava/lang/String;

    .line 181
    .line 182
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coversColors:Ljava/util/List;

    .line 183
    .line 184
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 185
    .line 186
    iget-object v8, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 187
    .line 188
    iget-object v10, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistImageUrls:Ljava/util/List;

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isPlaylistCollaborator()Z

    .line 191
    .line 192
    .line 193
    move-result v11

    .line 194
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    invoke-static/range {v4 .. v11}, Ln7/a;->d(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;LJ9/a;Ln7/a$d;Ljava/lang/String;Ljava/util/List;Z)Ljava/util/ArrayList;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 205
    .line 206
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->initState:Ln7/a$d;

    .line 207
    .line 208
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    return-void
.end method

.method public final redo()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$m;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$m;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final removeItemAtIndex(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-ge p1, v0, :cond_3

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, p1}, LJ9/a;->removeItemAtIdx(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_numOfItemsInSession:LQj/j0;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v2}, LJ9/a;->numOfItems()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move v2, v1

    .line 33
    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v0, v2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 46
    .line 47
    .line 48
    :cond_4
    :goto_2
    if-nez p1, :cond_5

    .line 49
    .line 50
    const/4 p1, 0x3

    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-static {p0, v1, v1, p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_5
    return-void
.end method

.method public final removeSelectedTracks()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-static {v0}, Lbi/v;->D0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lbi/s;->F(Ljava/util/List;)Lbi/J;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v1, v0}, LJ9/a;->q(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_numOfItemsInSession:LQj/j0;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-interface {v1}, LJ9/a;->numOfItems()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move v1, v2

    .line 33
    :goto_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 41
    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    const/4 v0, 0x3

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-static {p0, v2, v2, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateEditStateOnQueryProcessingEvent$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;ZZILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numTrackSelectedForDeletion:LQj/j0;

    .line 63
    .line 64
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final resetErrorAfterDisplay()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_errorEventFlow:LQj/j0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final savePlaylist(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_6

    .line 2
    .line 3
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 8
    .line 9
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {p2, v0}, LJ9/a;->F(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->saveDescriptionToPlaylistSession()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->savePlaylistPublicState()V

    .line 22
    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->artworkCovers:LQj/x0;

    .line 27
    .line 28
    invoke-interface {p2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Ljava/util/List;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-static {p1, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Ln7/a$a;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p1, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getDefaultCover()Ln7/a$a;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :goto_0
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->savePlaylistExpression(Ln7/a$a;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    new-instance v0, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    const/4 v4, 0x0

    .line 67
    const-string v1, "0.1"

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    const/16 v5, 0xc

    .line 71
    .line 72
    const/4 v6, 0x0

    .line 73
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, v0}, LJ9/a;->w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 77
    .line 78
    .line 79
    :cond_4
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 80
    .line 81
    if-eqz p0, :cond_6

    .line 82
    .line 83
    invoke-interface {p0, p3}, LJ9/a;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 88
    .line 89
    if-ne p0, p1, :cond_5

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method

.method public final selectAllForDeletion(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numOfItemsInSession:LQj/x0;

    .line 4
    .line 5
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {v0, p1}, Lui/j;->n(II)Lui/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Lbi/v;->P0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numTrackSelectedForDeletion:LQj/j0;

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final selectTrackIndexForDeletion(ZI)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p1, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->numTrackSelectedForDeletion:LQj/j0;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->indicesSelectedForDeletion:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p1, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final setCoverSelected(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->coverSelected:I

    .line 2
    .line 3
    return-void
.end method

.method public final setEditMetaDataOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEditMetaDataOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setEditState(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V
    .locals 3

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->editState:LQj/x0;

    .line 7
    .line 8
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eq p1, v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_editState:LQj/j0;

    .line 18
    .line 19
    invoke-interface {v0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$p;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$p;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final setEndSessionTriggeredExternally(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->endTriggeredExternally:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setEndTriggeredExternally(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->endTriggeredExternally:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setIdeasList(LM0/q;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/q<",
            "Lw7/f;",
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
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->ideasList:LM0/q;

    .line 7
    .line 8
    return-void
.end method

.method public final setLaunchMode(Lcom/apple/android/music/utils/w0;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->launchMode:Lcom/apple/android/music/utils/w0;

    .line 7
    .line 8
    return-void
.end method

.method public final setLiveImageUrls(Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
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
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->liveImageUrls:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    return-void
.end method

.method public final setLoadingText(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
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
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->loadingText:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public final setNewDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->newDescription:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pageResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 7
    .line 8
    return-void
.end method

.method public final setPid(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylistSaveJob(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistSaveJob:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final setTitleToShow(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_titleToShow:LQj/j0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTypingSpeed(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    invoke-static {p1, v0, v1}, Lui/j;->h(III)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_typingSpeed:LQj/j0;

    .line 8
    .line 9
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_typingSpeed:LQj/j0;

    .line 22
    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-interface {v0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->_typingSpeed:LQj/j0;

    .line 31
    .line 32
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final startAddMusicMode(Landroid/os/Bundle;LO4/w;)V
    .locals 6

    .line 1
    const-string v0, "navCtrl"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/os/Bundle;->deepCopy()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    move-object v2, p1

    .line 16
    goto :goto_2

    .line 17
    :cond_1
    :goto_1
    new-instance p1, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :goto_2
    const-string p1, "intent_key_is_dialog_flow"

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-virtual {v2, p1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistPersistentId()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    const-string p1, "intent_key_edit_playlist_item_id"

    .line 34
    .line 35
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v0, "intent_key_edit_playlist_item"

    .line 49
    .line 50
    invoke-virtual {v2, v0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 51
    .line 52
    .line 53
    const-string p1, "intent_key_is_editing_collaboration_playlist"

    .line 54
    .line 55
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isCollaboratedPlaylist:Z

    .line 56
    .line 57
    invoke-virtual {v2, p1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistEditSession:LJ9/a;

    .line 61
    .line 62
    if-eqz p0, :cond_3

    .line 63
    .line 64
    invoke-interface {p0}, LJ9/a;->numOfItems()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const-string p1, "intent_key_playlist_track_count"

    .line 69
    .line 70
    invoke-virtual {v2, p1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    const/4 v3, 0x0

    .line 74
    const/4 v4, 0x0

    .line 75
    const v1, 0x7f0a0057

    .line 76
    .line 77
    .line 78
    const/16 v5, 0xc

    .line 79
    .line 80
    move-object v0, p2

    .line 81
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final undo()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$s;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$s;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final updatePlaylistWithCroppedImage(Landroid/net/Uri;)V
    .locals 5

    .line 1
    const-string v0, "customArtworkUri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->updateCustomArtworkInPlaylistSession(Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    cmp-long v2, v0, v2

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    sget-object v2, Li7/j;->INSTANCE:Li7/j;

    .line 21
    .line 22
    invoke-virtual {v2, v0, v1}, Li7/j;->s(J)V

    .line 23
    .line 24
    .line 25
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 26
    .line 27
    invoke-virtual {v2, v0, v1}, Li7/j;->u(J)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getFetchableArtworkToken()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    :goto_0
    iget-wide v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->pid:J

    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 49
    .line 50
    invoke-static {v3, v4, v0, v1}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2, v0}, Li7/j;->v(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-static {}, LC3/k;->e()V

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistBeingEdited:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string v2, "toString(...)"

    .line 80
    .line 81
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v1, p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    const/4 p1, 0x1

    .line 91
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->populateCoversData(Z)V

    .line 92
    .line 93
    .line 94
    return-void
.end method
