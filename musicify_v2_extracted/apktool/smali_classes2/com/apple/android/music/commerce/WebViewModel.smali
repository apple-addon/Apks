.class public Lcom/apple/android/music/commerce/WebViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/WebViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0017\u0018\u0000 \u00fe\u00012\u00020\u0001:\u0002\u00ff\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00082\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00082\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J1\u0010 \u001a\u00020\u00082\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d\u00a2\u0006\u0004\u0008 \u0010!J\u001d\u0010$\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010\'\u001a\u00020\u00082\u0006\u0010&\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\'\u0010\u0019J\u0015\u0010)\u001a\u00020\u00082\u0006\u0010(\u001a\u00020\u000b\u00a2\u0006\u0004\u0008)\u0010\u000eJ\r\u0010*\u001a\u00020\u0008\u00a2\u0006\u0004\u0008*\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u000f2\u0008\u0010-\u001a\u0004\u0018\u00010,H\u0014\u00a2\u0006\u0004\u0008.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001012\u0008\u00100\u001a\u0004\u0018\u00010\u000fH\u0014\u00a2\u0006\u0004\u00082\u00103J\r\u00104\u001a\u00020\u0008\u00a2\u0006\u0004\u00084\u0010+J\r\u00105\u001a\u00020\u0008\u00a2\u0006\u0004\u00085\u0010+J\u000f\u00106\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u00086\u0010+J\r\u00107\u001a\u00020\u0008\u00a2\u0006\u0004\u00087\u0010+J\u0017\u00108\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u00088\u00109J\u001d\u0010<\u001a\u00020\u00082\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000b\u00a2\u0006\u0004\u0008<\u0010=J\u001d\u0010?\u001a\u00020\u00082\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000b\u00a2\u0006\u0004\u0008?\u0010=J\u0019\u0010@\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008@\u00109J1\u0010D\u001a\u00020\u00082\"\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B\u00a2\u0006\u0004\u0008D\u0010EJ+\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H2\u0006\u0010F\u001a\u00020\u001d2\u0008\u0010G\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u00020\u00082\u0008\u0010K\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008L\u0010\u0019J\u0015\u0010N\u001a\u00020\u00082\u0006\u0010M\u001a\u00020\u001d\u00a2\u0006\u0004\u0008N\u0010OJ\r\u0010P\u001a\u00020\u001d\u00a2\u0006\u0004\u0008P\u0010QJ\u0015\u0010S\u001a\u00020\u00082\u0006\u0010R\u001a\u00020\u001d\u00a2\u0006\u0004\u0008S\u0010OJ!\u0010V\u001a\u00020\u00082\u0006\u0010T\u001a\u00020\u001d2\n\u0008\u0002\u0010U\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008V\u0010WJ\u001b\u0010Z\u001a\u00020\u00082\u000c\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020\u00080X\u00a2\u0006\u0004\u0008Z\u0010[J\u0017\u0010\\\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\\\u0010]J&\u0010`\u001a\u00020\u00082\u0014\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00080^H\u0082@\u00a2\u0006\u0004\u0008`\u0010aJ\u001b\u0010c\u001a\u00020\u00082\n\u0008\u0002\u0010b\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008c\u0010\u0019J\u001c\u0010e\u001a\u0004\u0018\u00010d2\u0008\u00100\u001a\u0004\u0018\u00010\u000fH\u0082@\u00a2\u0006\u0004\u0008e\u0010fJ\u000f\u0010g\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008g\u0010+R$\u0010h\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010\u000eR$\u0010U\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010m\u001a\u0004\u0008n\u0010o\"\u0004\u0008p\u0010\u0019R\u001d\u0010r\u001a\u0008\u0012\u0004\u0012\u00020\u000f0q8\u0006\u00a2\u0006\u000c\n\u0004\u0008r\u0010s\u001a\u0004\u0008t\u0010uR!\u0010w\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030v0q8\u0006\u00a2\u0006\u000c\n\u0004\u0008w\u0010s\u001a\u0004\u0008x\u0010uR\u001d\u0010y\u001a\u0008\u0012\u0004\u0012\u00020\u001d0q8\u0006\u00a2\u0006\u000c\n\u0004\u0008y\u0010s\u001a\u0004\u0008z\u0010uR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0{8\u0006\u00a2\u0006\u000c\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007fR5\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001R5\u0010\u0082\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0083\u0001\u0010mR9\u0010\u0084\u0001\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010Aj\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u0001`B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0084\u0001\u0010\u0081\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001R,\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0088\u0001\u0010\u0089\u0001\u001a\u0006\u0008\u008a\u0001\u0010\u008b\u0001\"\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u008e\u0001\u0010mR\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010mR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010mR\u001a\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u008f\u0001\u0010mR3\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008C\u0010\u0081\u0001R%\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0092\u0001\u0010mR\u0017\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008R\u0010\u0086\u0001R0\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u0099\u0001\u001a\u00020\u001d8\u0014X\u0094D\u00a2\u0006\u000f\n\u0006\u0008\u0099\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u0099\u0001\u0010QR+\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001\u001a\u0006\u0008\u009c\u0001\u0010\u009d\u0001\"\u0006\u0008\u009e\u0001\u0010\u009f\u0001R*\u0010\u00a1\u0001\u001a\u00030\u00a0\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001\u001a\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001\"\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001R(\u0010\u00a7\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00a7\u0001\u0010i\u001a\u0005\u0008\u00a8\u0001\u0010k\"\u0005\u0008\u00a9\u0001\u0010\u000eR,\u0010\u00ab\u0001\u001a\u0005\u0018\u00010\u00aa\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001\u001a\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001\"\u0006\u0008\u00af\u0001\u0010\u00b0\u0001R&\u0010\u00b1\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00b1\u0001\u0010m\u001a\u0005\u0008\u00b2\u0001\u0010o\"\u0005\u0008\u00b3\u0001\u0010\u0019R\'\u0010\u00b4\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00b4\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u00b4\u0001\u0010Q\"\u0005\u0008\u00b5\u0001\u0010OR\'\u0010\u00b6\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00b6\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u00b6\u0001\u0010Q\"\u0005\u0008\u00b7\u0001\u0010OR\'\u0010\u00b8\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00b8\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u00b8\u0001\u0010Q\"\u0005\u0008\u00b9\u0001\u0010OR\'\u0010\u00ba\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00ba\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u00ba\u0001\u0010Q\"\u0005\u0008\u00bb\u0001\u0010OR,\u0010\u00bd\u0001\u001a\u0005\u0018\u00010\u00bc\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00bd\u0001\u0010\u00be\u0001\u001a\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001\"\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001R(\u0010\u00c3\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00c3\u0001\u0010m\u001a\u0005\u0008\u00c4\u0001\u0010o\"\u0005\u0008\u00c5\u0001\u0010\u0019R(\u0010\u00c6\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00c6\u0001\u0010m\u001a\u0005\u0008\u00c7\u0001\u0010o\"\u0005\u0008\u00c8\u0001\u0010\u0019R)\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008-\u0010\u00c9\u0001\u001a\u0006\u0008\u00ca\u0001\u0010\u00cb\u0001\"\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001R&\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008\u0010\u0010m\u001a\u0005\u0008\u00ce\u0001\u0010o\"\u0005\u0008\u00cf\u0001\u0010\u0019R(\u0010\u00d0\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00d0\u0001\u0010m\u001a\u0005\u0008\u00d1\u0001\u0010o\"\u0005\u0008\u00d2\u0001\u0010\u0019R\'\u0010\u00d3\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00d3\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u00d3\u0001\u0010Q\"\u0005\u0008\u00d4\u0001\u0010OR(\u0010\u00d5\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00d5\u0001\u0010m\u001a\u0005\u0008\u00d6\u0001\u0010o\"\u0005\u0008\u00d7\u0001\u0010\u0019R(\u0010\u00d8\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00d8\u0001\u0010m\u001a\u0005\u0008\u00d9\u0001\u0010o\"\u0005\u0008\u00da\u0001\u0010\u0019R(\u0010\u00db\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00db\u0001\u0010m\u001a\u0005\u0008\u00dc\u0001\u0010o\"\u0005\u0008\u00dd\u0001\u0010\u0019R(\u0010\u00de\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00de\u0001\u0010m\u001a\u0005\u0008\u00df\u0001\u0010o\"\u0005\u0008\u00e0\u0001\u0010\u0019R(\u0010\u00e1\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00e1\u0001\u0010m\u001a\u0005\u0008\u00e2\u0001\u0010o\"\u0005\u0008\u00e3\u0001\u0010\u0019R,\u0010\u00e5\u0001\u001a\u0005\u0018\u00010\u00e4\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001\u001a\u0006\u0008\u00e7\u0001\u0010\u00e8\u0001\"\u0006\u0008\u00e9\u0001\u0010\u00ea\u0001R,\u0010\u00ec\u0001\u001a\u0005\u0018\u00010\u00eb\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00ec\u0001\u0010\u00ed\u0001\u001a\u0006\u0008\u00ee\u0001\u0010\u00ef\u0001\"\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001R2\u0010\u00f2\u0001\u001a\u0004\u0018\u00010\u000b2\u0008\u0010(\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00f2\u0001\u0010i\u001a\u0005\u0008\u00f3\u0001\u0010k\"\u0005\u0008\u00f4\u0001\u0010\u000eR\'\u0010\u00f5\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00f5\u0001\u0010\u0086\u0001\u001a\u0005\u0008\u00f5\u0001\u0010Q\"\u0005\u0008\u00f6\u0001\u0010OR\u001a\u0010\u00f7\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00f7\u0001\u0010mR(\u0010\u00f8\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\u0008\u00f8\u0001\u0010m\u001a\u0005\u0008\u00f9\u0001\u0010o\"\u0005\u0008\u00fa\u0001\u0010\u0019R\u001c\u0010\u00fc\u0001\u001a\u0005\u0018\u00010\u00fb\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00fc\u0001\u0010\u00fd\u0001\u00a8\u0006\u0080\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/WebViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroid/content/Context;",
        "context",
        "",
        "createWebView",
        "(Landroid/content/Context;)V",
        "Landroid/os/Bundle;",
        "extras",
        "populateParamsFromBundle",
        "(Landroid/os/Bundle;)V",
        "",
        "url",
        "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;",
        "listener",
        "initITunes",
        "(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V",
        "updateITunesListener",
        "(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V",
        "phoneNumber",
        "setCarrierBundlePhoneNumber",
        "(Ljava/lang/String;)V",
        "Landroidx/fragment/app/o;",
        "fragment",
        "carrierCallback",
        "",
        "isDeeplink",
        "isInternalLink",
        "checkCarrierStatus",
        "(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V",
        "adamId",
        "callback",
        "getStorePlatformData",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "js",
        "postJs",
        "bundle",
        "makeHttpRequest",
        "doRequestAfterInitData",
        "()V",
        "Lcom/apple/android/music/storeapi/model/Bag;",
        "bag",
        "getUrlFromParams",
        "(Lcom/apple/android/music/storeapi/model/Bag;)Ljava/lang/String;",
        "requestUrl",
        "Ltb/c$a;",
        "getRequest",
        "(Ljava/lang/String;)Ltb/c$a;",
        "onPageClosed",
        "clear",
        "onCleared",
        "startListeningForSMS",
        "getCreateButtonForUrl",
        "(Ljava/lang/String;)Landroid/os/Bundle;",
        "originalUrl",
        "createBtn",
        "mapOriginalUrlToCreateBtn",
        "(Ljava/lang/String;Landroid/os/Bundle;)V",
        "removeBtn",
        "mapOriginalUrlToRemoveBtn",
        "getRemoveButtonForUrl",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "cookies",
        "setCookies",
        "(Ljava/util/HashMap;)V",
        "updateWithITunesProtocolString",
        "protocolString",
        "",
        "getCookies",
        "(ZLjava/lang/String;)Ljava/util/Map;",
        "subscriptionOffersString",
        "setSubscriptionOffersString",
        "update",
        "updateButtonsOnPageFinished",
        "(Z)V",
        "shouldUpdateButtonsOnPageFinished",
        "()Z",
        "isNativeBuyFlow",
        "setIsNativeBuyFlow",
        "forceCheck",
        "subscriptionCheckCallback",
        "checkSubscriptionStatus",
        "(ZLjava/lang/String;)V",
        "Lkotlin/Function0;",
        "onSignOut",
        "signOut",
        "(Loi/a;)V",
        "getJSParameter",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lkotlin/Function1;",
        "onTokenReceived",
        "createIntegrityToken",
        "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "integrityToken",
        "initiateRequest",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "createMainRequest",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "releaseWebView",
        "waitForLatestSubStatusToCloseBundle",
        "Landroid/os/Bundle;",
        "getWaitForLatestSubStatusToCloseBundle",
        "()Landroid/os/Bundle;",
        "setWaitForLatestSubStatusToCloseBundle",
        "Ljava/lang/String;",
        "getSubscriptionCheckCallback",
        "()Ljava/lang/String;",
        "setSubscriptionCheckCallback",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "postJsLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getPostJsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "Lcom/apple/android/music/common/T0;",
        "urlRequestLiveData",
        "getUrlRequestLiveData",
        "loaderLiveData",
        "getLoaderLiveData",
        "Landroidx/lifecycle/H;",
        "cipEligibleLiveResult",
        "Landroidx/lifecycle/H;",
        "getCipEligibleLiveResult",
        "()Landroidx/lifecycle/H;",
        "originalUrlToRemoveBtn",
        "Ljava/util/HashMap;",
        "originalUrlToCreateBtn",
        "bagKey",
        "params",
        "updateJSButtons",
        "Z",
        "Lcom/apple/android/music/commerce/jsinterface/ITunes;",
        "iTunes",
        "Lcom/apple/android/music/commerce/jsinterface/ITunes;",
        "getITunes",
        "()Lcom/apple/android/music/commerce/jsinterface/ITunes;",
        "setITunes",
        "(Lcom/apple/android/music/commerce/jsinterface/ITunes;)V",
        "playItemStorePlatformData",
        "currentTab",
        "storeLocString",
        "Ljava/util/Map;",
        "pageContext",
        "LG7/e;",
        "value",
        "webView",
        "LG7/e;",
        "getWebView",
        "()LG7/e;",
        "isIntegrityVerificationNeeded",
        "targetFragment",
        "Landroidx/fragment/app/o;",
        "getTargetFragment",
        "()Landroidx/fragment/app/o;",
        "setTargetFragment",
        "(Landroidx/fragment/app/o;)V",
        "",
        "requestCode",
        "I",
        "getRequestCode",
        "()I",
        "setRequestCode",
        "(I)V",
        "httpRequestResumeBundle",
        "getHttpRequestResumeBundle",
        "setHttpRequestResumeBundle",
        "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;",
        "currentUpButton",
        "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;",
        "getCurrentUpButton",
        "()Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;",
        "setCurrentUpButton",
        "(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V",
        "currentlyLoadedUrl",
        "getCurrentlyLoadedUrl",
        "setCurrentlyLoadedUrl",
        "isPurchaseWasInProcess",
        "setPurchaseWasInProcess",
        "isCarrierLinked",
        "setCarrierLinked",
        "isCarrierDoubled",
        "setCarrierDoubled",
        "isCarrierDoubledExternal",
        "setCarrierDoubledExternal",
        "Lcom/apple/android/music/utils/y$c;",
        "carrierStatus",
        "Lcom/apple/android/music/utils/y$c;",
        "getCarrierStatus",
        "()Lcom/apple/android/music/utils/y$c;",
        "setCarrierStatus",
        "(Lcom/apple/android/music/utils/y$c;)V",
        "externalUrl",
        "getExternalUrl",
        "setExternalUrl",
        "reason",
        "getReason",
        "setReason",
        "Lcom/apple/android/music/storeapi/model/Bag;",
        "getBag",
        "()Lcom/apple/android/music/storeapi/model/Bag;",
        "setBag",
        "(Lcom/apple/android/music/storeapi/model/Bag;)V",
        "getUrl",
        "setUrl",
        "pageType",
        "getPageType",
        "setPageType",
        "isSubscriptionWasSuccess",
        "setSubscriptionWasSuccess",
        "userName",
        "getUserName",
        "setUserName",
        "password",
        "getPassword",
        "setPassword",
        "authenticationCallback",
        "getAuthenticationCallback",
        "setAuthenticationCallback",
        "buyCallback",
        "getBuyCallback",
        "setBuyCallback",
        "buyParams",
        "getBuyParams",
        "setBuyParams",
        "Lcom/apple/android/music/model/subscription/MusicStatus;",
        "musicStatus",
        "Lcom/apple/android/music/model/subscription/MusicStatus;",
        "getMusicStatus",
        "()Lcom/apple/android/music/model/subscription/MusicStatus;",
        "setMusicStatus",
        "(Lcom/apple/android/music/model/subscription/MusicStatus;)V",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "subscriptionStatus",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "getSubscriptionStatus",
        "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "setSubscriptionStatus",
        "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V",
        "toolbarBundle",
        "getToolbarBundle",
        "setToolbarBundle",
        "isAccountCreated",
        "setAccountCreated",
        "referrerPackage",
        "cipAccountType",
        "getCipAccountType",
        "setCipAccountType",
        "Lcom/apple/android/music/utils/y;",
        "carrierHandler",
        "Lcom/apple/android/music/utils/y;",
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

.field public static final Companion:Lcom/apple/android/music/commerce/WebViewModel$a;

.field private static final TAG:Ljava/lang/String; = "WebViewModel"

.field private static carrierWrapper:Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;


# instance fields
.field private authenticationCallback:Ljava/lang/String;

.field private bag:Lcom/apple/android/music/storeapi/model/Bag;

.field private bagKey:Ljava/lang/String;

.field private buyCallback:Ljava/lang/String;

.field private buyParams:Ljava/lang/String;

.field private carrierHandler:Lcom/apple/android/music/utils/y;

.field private carrierStatus:Lcom/apple/android/music/utils/y$c;

.field private cipAccountType:Ljava/lang/String;

.field private final cipEligibleLiveResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private cookies:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private currentTab:Ljava/lang/String;

.field private currentUpButton:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

.field private currentlyLoadedUrl:Ljava/lang/String;

.field private externalUrl:Ljava/lang/String;

.field private httpRequestResumeBundle:Landroid/os/Bundle;

.field private iTunes:Lcom/apple/android/music/commerce/jsinterface/ITunes;

.field private isAccountCreated:Z

.field private isCarrierDoubled:Z

.field private isCarrierDoubledExternal:Z

.field private isCarrierLinked:Z

.field private final isIntegrityVerificationNeeded:Z

.field private isNativeBuyFlow:Z

.field private isPurchaseWasInProcess:Z

.field private isSubscriptionWasSuccess:Z

.field private final loaderLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private musicStatus:Lcom/apple/android/music/model/subscription/MusicStatus;

.field private originalUrl:Ljava/lang/String;

.field private originalUrlToCreateBtn:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field private originalUrlToRemoveBtn:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation
.end field

.field private pageContext:Ljava/lang/String;

.field private pageType:Ljava/lang/String;

.field private params:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private password:Ljava/lang/String;

.field private playItemStorePlatformData:Ljava/lang/String;

.field private final postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private reason:Ljava/lang/String;

.field public referrerPackage:Ljava/lang/String;

.field private requestCode:I

.field private storeLocString:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private subscriptionCheckCallback:Ljava/lang/String;

.field private subscriptionOffersString:Ljava/lang/String;

.field private subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

.field private targetFragment:Landroidx/fragment/app/o;

.field private toolbarBundle:Landroid/os/Bundle;

.field private updateJSButtons:Z

.field private url:Ljava/lang/String;

.field private final urlRequestLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/common/T0<",
            "*>;>;"
        }
    .end annotation
.end field

.field private userName:Ljava/lang/String;

.field private waitForLatestSubStatusToCloseBundle:Landroid/os/Bundle;

.field private webView:LG7/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/WebViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/WebViewModel;->Companion:Lcom/apple/android/music/commerce/WebViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 15
    .line 16
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 17
    .line 18
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->urlRequestLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 22
    .line 23
    new-instance p1, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 24
    .line 25
    invoke-direct {p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->loaderLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 29
    .line 30
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lja/a1;->a()LQj/g;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v0, Lja/c1;

    .line 40
    .line 41
    invoke-direct {v0, p1}, Lja/c1;-><init>(LQj/g;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x3

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static {v0, v1, p1}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->cipEligibleLiveResult:Landroidx/lifecycle/H;

    .line 51
    .line 52
    new-instance p1, Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrlToRemoveBtn:Ljava/util/HashMap;

    .line 58
    .line 59
    new-instance p1, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrlToCreateBtn:Ljava/util/HashMap;

    .line 65
    .line 66
    new-instance p1, Ljava/util/HashMap;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->cookies:Ljava/util/HashMap;

    .line 72
    .line 73
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 74
    .line 75
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->storeLocString:Ljava/util/Map;

    .line 76
    .line 77
    const-string p1, ""

    .line 78
    .line 79
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentlyLoadedUrl:Ljava/lang/String;

    .line 80
    .line 81
    return-void
.end method

.method public static final synthetic access$createIntegrityToken(Lcom/apple/android/music/commerce/WebViewModel;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->createIntegrityToken(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$createMainRequest(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->createMainRequest(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getCarrierHandler$p(Lcom/apple/android/music/commerce/WebViewModel;)Lcom/apple/android/music/utils/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierHandler:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCarrierWrapper$cp()Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/WebViewModel;->carrierWrapper:Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getJSParameter(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->getJSParameter(Ljava/lang/String;)Ljava/lang/String;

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
    sget-object v0, Lcom/apple/android/music/commerce/WebViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$initiateRequest(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->initiateRequest(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setCarrierHandler$p(Lcom/apple/android/music/commerce/WebViewModel;Lcom/apple/android/music/utils/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierHandler:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setCarrierWrapper$cp(Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierWrapper:Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setStoreLocString$p(Lcom/apple/android/music/commerce/WebViewModel;Ljava/util/Map;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->storeLocString:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic checkSubscriptionStatus$default(Lcom/apple/android/music/commerce/WebViewModel;ZLjava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->checkSubscriptionStatus(ZLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: checkSubscriptionStatus"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method private final createIntegrityToken(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/WebViewModel$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/WebViewModel$d;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->d:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/WebViewModel$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/WebViewModel$d;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->d:I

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
    iget-object p1, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->a:Loi/l;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/music/utils/c;

    .line 54
    .line 55
    invoke-direct {p0}, Lcom/apple/android/music/utils/c;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->a:Loi/l;

    .line 59
    .line 60
    iput v2, v0, Lcom/apple/android/music/commerce/WebViewModel$d;->d:I

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/c;->a(Lgi/c;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-ne p0, p2, :cond_3

    .line 67
    .line 68
    return-object p2

    .line 69
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method

.method private final createMainRequest(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/commerce/WebViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/WebViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/WebViewModel$e;->c:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/WebViewModel$e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/WebViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/commerce/WebViewModel$e;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/commerce/WebViewModel$e;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/WebViewModel$e;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->getRequest(Ljava/lang/String;)Ltb/c$a;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_4

    .line 57
    .line 58
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iput v3, v0, Lcom/apple/android/music/commerce/WebViewModel$e;->c:I

    .line 63
    .line 64
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    if-ne p2, v1, :cond_3

    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_3
    :goto_1
    check-cast p2, Ltb/f;

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    move-object p2, v4

    .line 75
    :goto_2
    if-eqz p2, :cond_5

    .line 76
    .line 77
    iget-object p0, p2, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_5
    move-object p0, v4

    .line 81
    :goto_3
    if-eqz p0, :cond_7

    .line 82
    .line 83
    if-eqz p2, :cond_6

    .line 84
    .line 85
    iget-object p1, p2, Ltb/f;->a:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 86
    .line 87
    if-eqz p1, :cond_6

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->urlWithParams()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    :cond_6
    invoke-virtual {p0, v4}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setRequestUrl(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_7
    return-object p0
.end method

.method private final getJSParameter(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string p0, "\\"

    .line 2
    .line 3
    const-string v0, "\\\\"

    .line 4
    .line 5
    invoke-static {p1, p0, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "\'"

    .line 10
    .line 11
    const-string v0, "\\\'"

    .line 12
    .line 13
    invoke-static {p0, p1, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private final initiateRequest(Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Llb/b;->p:Lai/t;

    .line 8
    .line 9
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljb/s;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "appIntegrityToken"

    .line 27
    .line 28
    invoke-interface {v0, v1, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->setKey(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    new-instance p1, Lcom/apple/android/music/commerce/WebViewModel$i;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/apple/android/music/commerce/WebViewModel$i;-><init>(Lcom/apple/android/music/commerce/WebViewModel;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 41
    .line 42
    sget-object v1, LXj/b;->b:LXj/b;

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v1, Lcom/apple/android/music/commerce/WebViewModel$j;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/WebViewModel$j;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x2

    .line 55
    invoke-static {v0, p1, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static synthetic initiateRequest$default(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    and-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->initiateRequest(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: initiateRequest"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method private final releaseWebView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "iTunes"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->removeJavascriptInterface(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "about:blank"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, LG7/e;->setCustomWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, LG7/e;->setCustomWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearHistory()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final checkCarrierStatus(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V
    .locals 8

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/commerce/WebViewModel$b;

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    move-object v3, p0

    .line 9
    move-object v6, p1

    .line 10
    move-object v2, p2

    .line 11
    move v4, p3

    .line 12
    move v5, p4

    .line 13
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/commerce/WebViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/WebViewModel;ZZLandroidx/fragment/app/o;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final checkSubscriptionStatus(ZLjava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/commerce/WebViewModel$c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/commerce/WebViewModel$c;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionCheckCallback:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public final clear()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final createWebView(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LG7/e;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LG7/e;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 12
    .line 13
    return-void
.end method

.method public final doRequestAfterInitData()V
    .locals 4

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/commerce/WebViewModel$f;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v2, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lcom/apple/android/music/commerce/WebViewModel$g;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/WebViewModel$g;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final getAuthenticationCallback()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->authenticationCallback:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBag()Lcom/apple/android/music/storeapi/model/Bag;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBuyCallback()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->buyCallback:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBuyParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCarrierStatus()Lcom/apple/android/music/utils/y$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierStatus:Lcom/apple/android/music/utils/y$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCipAccountType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->cipAccountType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCipEligibleLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->cipEligibleLiveResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCookies(ZLjava/lang/String;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    new-instance p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 13
    .line 14
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;-><init>()V

    .line 15
    .line 16
    .line 17
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const-string v0, "getBytes(...)"

    .line 24
    .line 25
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setBody([B)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->headersIncludingBodyEmbedded()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->getEntries()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_3

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, Lkotlin/Pair;

    .line 54
    .line 55
    invoke-virtual {p2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    instance-of v1, v0, Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    check-cast v0, Ljava/lang/String;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v0, 0x0

    .line 67
    :goto_1
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel;->cookies:Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-virtual {p2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-interface {v1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->cookies:Ljava/util/HashMap;

    .line 80
    .line 81
    return-object p0
.end method

.method public final getCreateButtonForUrl(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrlToCreateBtn:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Landroid/os/Bundle;

    .line 13
    .line 14
    return-object p0
.end method

.method public final getCurrentUpButton()Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentUpButton:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentlyLoadedUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentlyLoadedUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExternalUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->externalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHttpRequestResumeBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->httpRequestResumeBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getITunes()Lcom/apple/android/music/commerce/jsinterface/ITunes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->iTunes:Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLoaderLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->loaderLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusicStatus()Lcom/apple/android/music/model/subscription/MusicStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->musicStatus:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPassword()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->password:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPostJsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReason()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRemoveButtonForUrl(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrlToRemoveBtn:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroid/os/Bundle;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getRequest(Ljava/lang/String;)Ltb/c$a;
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    new-instance v0, Ltb/c$a;

    .line 4
    .line 5
    invoke-direct {v0}, Ltb/c$a;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 9
    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p1, p0

    .line 14
    :goto_0
    invoke-virtual {v0, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, v0, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 26
    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method public final getRequestCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->requestCode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getStorePlatformData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "adamId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/apple/android/music/commerce/WebViewModel$h;

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v4, p0

    .line 23
    move-object v3, p1

    .line 24
    move-object v5, p2

    .line 25
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/commerce/WebViewModel$h;-><init>(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final getSubscriptionCheckCallback()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionCheckCallback:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTargetFragment()Landroidx/fragment/app/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->targetFragment:Landroidx/fragment/app/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getToolbarBundle()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->toolbarBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->toolbarBundle:Landroid/os/Bundle;

    .line 7
    .line 8
    return-object p0
.end method

.method public final getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrlFromParams(Lcom/apple/android/music/storeapi/model/Bag;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_b

    .line 3
    .line 4
    new-instance v1, Lcom/apple/android/music/utils/J0;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/apple/android/music/utils/J0;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel;->bagKey:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel;->bagKey:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/apple/android/music/commerce/WebViewModel;->params:Ljava/util/HashMap;

    .line 29
    .line 30
    const-string v3, "korAgeVerificationUrl"

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_4

    .line 37
    .line 38
    const-string v3, "forgottenPassword"

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const-string v3, "musicDeeplinks"

    .line 48
    .line 49
    const-string v4, "financeApp"

    .line 50
    .line 51
    const-string v5, "urlPath"

    .line 52
    .line 53
    filled-new-array {v4, v5, v3, v1}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {p1, v0, v3}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Ljava/lang/String;

    .line 62
    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    const-string v3, "musicInternal"

    .line 66
    .line 67
    filled-new-array {v4, v5, v3, v1}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {p1, v0, v3}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    move-object v3, v0

    .line 76
    check-cast v3, Ljava/lang/String;

    .line 77
    .line 78
    :cond_2
    if-nez v3, :cond_3

    .line 79
    .line 80
    const-string v0, "contextualUpsell"

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    move-object v3, v0

    .line 89
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v1, "baseUrl"

    .line 95
    .line 96
    filled-new-array {v4, v1}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromPath([Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {p1, v2}, Lcom/apple/android/music/utils/J0;->g(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    :goto_0
    filled-new-array {v1}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromPath([Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-static {p1, v2}, Lcom/apple/android/music/utils/J0;->g(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 135
    .line 136
    if-eqz v1, :cond_a

    .line 137
    .line 138
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    if-eqz v1, :cond_9

    .line 143
    .line 144
    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    if-eqz v2, :cond_9

    .line 149
    .line 150
    const-string v3, "subscription/link"

    .line 151
    .line 152
    const/4 v4, 0x0

    .line 153
    invoke-static {v2, v3, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    const/4 v3, 0x1

    .line 158
    if-ne v2, v3, :cond_9

    .line 159
    .line 160
    iget-object v2, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 161
    .line 162
    if-eqz v2, :cond_9

    .line 163
    .line 164
    const-string v5, "https://music.apple.com/"

    .line 165
    .line 166
    invoke-static {v2, v5, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-ne v2, v3, :cond_9

    .line 171
    .line 172
    const-string v2, "commerceAppBaseUrl"

    .line 173
    .line 174
    invoke-virtual {p1, v2}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromKey(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    iget-object v2, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 179
    .line 180
    if-eqz p1, :cond_7

    .line 181
    .line 182
    if-eqz v2, :cond_6

    .line 183
    .line 184
    invoke-static {v2, v5, p1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    :cond_6
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 189
    .line 190
    :cond_7
    const-string p1, "ch"

    .line 191
    .line 192
    invoke-virtual {v1, p1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    const-string v0, "carrier"

    .line 197
    .line 198
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    const-string v0, "cipCarrier"

    .line 203
    .line 204
    if-eqz p1, :cond_8

    .line 205
    .line 206
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->cipAccountType:Ljava/lang/String;

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_8
    const-string p1, "token"

    .line 210
    .line 211
    invoke-virtual {v1, p1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    if-eqz p1, :cond_9

    .line 216
    .line 217
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->cipAccountType:Ljava/lang/String;

    .line 218
    .line 219
    :cond_9
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 220
    .line 221
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->params:Ljava/util/HashMap;

    .line 222
    .line 223
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/J0;->g(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 228
    .line 229
    :cond_a
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 230
    .line 231
    return-object p0

    .line 232
    :cond_b
    return-object v0
.end method

.method public final getUrlRequestLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Lcom/apple/android/music/common/T0<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->urlRequestLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->userName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWaitForLatestSubStatusToCloseBundle()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->waitForLatestSubStatusToCloseBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWebView()LG7/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final initITunes(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/commerce/jsinterface/ITunes;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->iTunes:Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->storeLocString:Ljava/util/Map;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setStoreLocString(Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->playItemStorePlatformData:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setStorePlatformData(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentTab:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setCurrentTab(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->reason:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setReason(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrl:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setOriginalUrl(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionOffersString:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setSubscriptionOffers(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 54
    .line 55
    if-eqz p1, :cond_5

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->setBag(Lcom/apple/android/music/storeapi/model/Bag;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->init()V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 64
    .line 65
    if-eqz p0, :cond_6

    .line 66
    .line 67
    const-string p1, "iTunes"

    .line 68
    .line 69
    invoke-virtual {p0, v0, p1}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_6
    return-void
.end method

.method public final isAccountCreated()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isAccountCreated:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isCarrierDoubled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isCarrierDoubledExternal()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isCarrierLinked()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked:Z

    .line 2
    .line 3
    return p0
.end method

.method public isIntegrityVerificationNeeded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isIntegrityVerificationNeeded:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPurchaseWasInProcess()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSubscriptionWasSuccess()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->isSubscriptionWasSuccess:Z

    .line 2
    .line 3
    return p0
.end method

.method public final makeHttpRequest(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key_url"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "key_data"

    .line 14
    .line 15
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "key_method"

    .line 20
    .line 21
    invoke-virtual {p1, v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, "key_string_callback"

    .line 26
    .line 27
    invoke-virtual {p1, v4, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v5, Ltb/c$a;

    .line 32
    .line 33
    invoke-direct {v5}, Ltb/c$a;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5, v0}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v0, "POST"

    .line 43
    .line 44
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 51
    .line 52
    invoke-virtual {v5, v0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 53
    .line 54
    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    const-string v0, "key_post_method_type"

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v3, "Content-Type"

    .line 64
    .line 65
    const-string v6, "getBytes(...)"

    .line 66
    .line 67
    if-eqz v0, :cond_0

    .line 68
    .line 69
    const-string v7, "application/json"

    .line 70
    .line 71
    const/4 v8, 0x1

    .line 72
    invoke-static {v0, v7, v8}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-eqz v7, :cond_0

    .line 77
    .line 78
    sget-object v7, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 79
    .line 80
    invoke-virtual {v2, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, v2}, Ltb/c$a;->b([B)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5, v3, v0}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    sget-object v7, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 95
    .line 96
    invoke-virtual {v2, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5, v2}, Ltb/c$a;->b([B)V

    .line 104
    .line 105
    .line 106
    if-nez v0, :cond_1

    .line 107
    .line 108
    const-string v0, "application/x-www-form-urlencoded; charset=UTF-8"

    .line 109
    .line 110
    :cond_1
    invoke-virtual {v5, v3, v0}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    const-string v0, "HEAD"

    .line 115
    .line 116
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_3

    .line 121
    .line 122
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Head:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 123
    .line 124
    invoke-virtual {v5, v0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_3
    sget-object v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 129
    .line 130
    invoke-virtual {v5, v0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 131
    .line 132
    .line 133
    :cond_4
    :goto_0
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    const-string v2, "getApplicationContext(...)"

    .line 142
    .line 143
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_5

    .line 151
    .line 152
    const-string v0, "x-android-apple-music-source"

    .line 153
    .line 154
    const-string v2, "GooglePlay"

    .line 155
    .line 156
    invoke-virtual {v5, v0, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_5
    new-instance v0, Lcom/apple/android/music/commerce/WebViewModel$k;

    .line 160
    .line 161
    invoke-direct {v0, p0, p1, v4}, Lcom/apple/android/music/commerce/WebViewModel$k;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 169
    .line 170
    sget-object v2, LXj/b;->b:LXj/b;

    .line 171
    .line 172
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    new-instance v2, Lcom/apple/android/music/commerce/WebViewModel$l;

    .line 177
    .line 178
    invoke-direct {v2, v5, v4, p0, v1}, Lcom/apple/android/music/commerce/WebViewModel$l;-><init>(Ltb/c$a;Ljava/lang/String;Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V

    .line 179
    .line 180
    .line 181
    const/4 p0, 0x2

    .line 182
    invoke-static {p1, v0, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 183
    .line 184
    .line 185
    return-void
.end method

.method public final mapOriginalUrlToCreateBtn(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "originalUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "createBtn"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrlToCreateBtn:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final mapOriginalUrlToRemoveBtn(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "originalUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "removeBtn"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrlToRemoveBtn:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/commerce/WebViewModel;->releaseWebView()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onPageClosed()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierHandler:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    :catch_0
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public populateParamsFromBundle(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "extras"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "url"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 19
    .line 20
    :cond_0
    const-string v0, "bag_key"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->bagKey:Ljava/lang/String;

    .line 33
    .line 34
    :cond_1
    const-string v0, "page_context"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->pageContext:Ljava/lang/String;

    .line 47
    .line 48
    :cond_2
    const-string v0, "page_type"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->pageType:Ljava/lang/String;

    .line 61
    .line 62
    :cond_3
    const-string v0, "request_params"

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    instance-of v1, v0, Ljava/util/HashMap;

    .line 75
    .line 76
    if-eqz v1, :cond_4

    .line 77
    .line 78
    check-cast v0, Ljava/util/HashMap;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    const/4 v0, 0x0

    .line 82
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->params:Ljava/util/HashMap;

    .line 83
    .line 84
    :cond_5
    const-string v0, "platform_data"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_6

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->playItemStorePlatformData:Ljava/lang/String;

    .line 97
    .line 98
    :cond_6
    const-string v0, "current_tab"

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_7

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentTab:Ljava/lang/String;

    .line 111
    .line 112
    :cond_7
    const-string v0, "reason"

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->reason:Ljava/lang/String;

    .line 125
    .line 126
    :cond_8
    const-string v0, "original_url"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_9

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iput-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->originalUrl:Ljava/lang/String;

    .line 139
    .line 140
    :cond_9
    const-string v0, "fragment_requestcode"

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_a

    .line 147
    .line 148
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    iput v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->requestCode:I

    .line 153
    .line 154
    :cond_a
    const-string v0, "sdk_app_package"

    .line 155
    .line 156
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_b

    .line 161
    .line 162
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->referrerPackage:Ljava/lang/String;

    .line 167
    .line 168
    :cond_b
    return-void
.end method

.method public final postJs(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "js"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->postJsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setAccountCreated(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isAccountCreated:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setAuthenticationCallback(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->authenticationCallback:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setBag(Lcom/apple/android/music/storeapi/model/Bag;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 2
    .line 3
    return-void
.end method

.method public final setBuyCallback(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->buyCallback:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setBuyParams(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setCarrierBundlePhoneNumber(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierHandler:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierHandler:Lcom/apple/android/music/utils/y;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final setCarrierDoubled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setCarrierDoubledExternal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setCarrierLinked(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setCarrierStatus(Lcom/apple/android/music/utils/y$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierStatus:Lcom/apple/android/music/utils/y$c;

    .line 2
    .line 3
    return-void
.end method

.method public final setCipAccountType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->cipAccountType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setCookies(Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "cookies"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->cookies:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public final setCurrentUpButton(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentUpButton:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentlyLoadedUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->currentlyLoadedUrl:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setExternalUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->externalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setHttpRequestResumeBundle(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->httpRequestResumeBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    return-void
.end method

.method public final setITunes(Lcom/apple/android/music/commerce/jsinterface/ITunes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->iTunes:Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 2
    .line 3
    return-void
.end method

.method public final setIsNativeBuyFlow(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isNativeBuyFlow:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setMusicStatus(Lcom/apple/android/music/model/subscription/MusicStatus;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->musicStatus:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 2
    .line 3
    return-void
.end method

.method public final setPageType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->pageType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPassword(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->password:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPurchaseWasInProcess(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setRequestCode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->requestCode:I

    .line 2
    .line 3
    return-void
.end method

.method public final setSubscriptionCheckCallback(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionCheckCallback:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSubscriptionOffersString(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionOffersString:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSubscriptionStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 2
    .line 3
    return-void
.end method

.method public final setSubscriptionWasSuccess(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->isSubscriptionWasSuccess:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTargetFragment(Landroidx/fragment/app/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->targetFragment:Landroidx/fragment/app/o;

    .line 2
    .line 3
    return-void
.end method

.method public final setToolbarBundle(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->toolbarBundle:Landroid/os/Bundle;

    .line 5
    .line 6
    return-void
.end method

.method public final setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setUserName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->userName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setWaitForLatestSubStatusToCloseBundle(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->waitForLatestSubStatusToCloseBundle:Landroid/os/Bundle;

    .line 2
    .line 3
    return-void
.end method

.method public final shouldUpdateButtonsOnPageFinished()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->updateJSButtons:Z

    .line 2
    .line 3
    return p0
.end method

.method public final signOut(Loi/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onSignOut"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Lcom/apple/android/music/commerce/WebViewModel$m;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/commerce/WebViewModel$m;-><init>(Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x3

    .line 17
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final startListeningForSMS()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->carrierHandler:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->g()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final updateButtonsOnPageFinished(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/WebViewModel;->updateJSButtons:Z

    .line 2
    .line 3
    return-void
.end method

.method public final updateITunesListener(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel;->iTunes:Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->updateStoreEventsListener(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel;->webView:LG7/e;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string p1, "iTunes"

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
