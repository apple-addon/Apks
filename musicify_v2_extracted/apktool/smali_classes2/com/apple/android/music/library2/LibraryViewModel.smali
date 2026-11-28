.class public final Lcom/apple/android/music/library2/LibraryViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library2/LibraryViewModel$a;,
        Lcom/apple/android/music/library2/LibraryViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010!\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0007\u0018\u0000 \u00e7\u00012\u00020\u0001:\u0002\u00e8\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J#\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0018\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0008\u00a2\u0006\u0004\u0008 \u0010\u001fJ\r\u0010!\u001a\u00020\u0008\u00a2\u0006\u0004\u0008!\u0010\u001fJ\u0013\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00080\"\u00a2\u0006\u0004\u0008#\u0010$J\u0013\u0010&\u001a\u0008\u0012\u0004\u0012\u00020%0\"\u00a2\u0006\u0004\u0008&\u0010$J\u0013\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\'0\"\u00a2\u0006\u0004\u0008(\u0010$J\u0010\u0010\u0018\u001a\u00020\u0008H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010)J#\u0010+\u001a\u00020\n2\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0008\u00a2\u0006\u0004\u0008+\u0010,J3\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020-2\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010/\u001a\u00020-2\u0006\u0010\u0019\u001a\u00020\u0008\u00a2\u0006\u0004\u00080\u00101J\u0010\u00103\u001a\u00020-H\u0080@\u00a2\u0006\u0004\u00082\u0010)J\u0010\u00105\u001a\u00020-H\u0080@\u00a2\u0006\u0004\u00084\u0010)J,\u00109\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0008H\u0080@\u00a2\u0006\u0004\u00087\u00108J\u0010\u0010<\u001a\u00020:H\u0080@\u00a2\u0006\u0004\u0008;\u0010)J\u001a\u0010B\u001a\u0004\u0018\u00010?2\u0006\u0010>\u001a\u00020=H\u0080@\u00a2\u0006\u0004\u0008@\u0010AJ\u0010\u0010D\u001a\u00020:H\u0080@\u00a2\u0006\u0004\u0008C\u0010)J\u001b\u0010G\u001a\u00020\n2\u000c\u0010F\u001a\u0008\u0012\u0004\u0012\u00020\u001b0E\u00a2\u0006\u0004\u0008G\u0010HJ\r\u0010I\u001a\u00020\n\u00a2\u0006\u0004\u0008I\u0010\u0017J\u0015\u0010J\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010E\u00a2\u0006\u0004\u0008J\u0010KJ\u001f\u0010M\u001a\u00020\n2\u0010\u0008\u0002\u0010L\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u00a2\u0006\u0004\u0008M\u0010HJ\u0015\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020N\u00a2\u0006\u0004\u0008P\u0010QJ/\u0010P\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00082\u0006\u0010S\u001a\u00020\u00082\u0006\u0010T\u001a\u00020\u00082\u0008\u0008\u0002\u0010U\u001a\u00020\u0008\u00a2\u0006\u0004\u0008P\u0010VJ\u001b\u0010Y\u001a\u00020\n2\u000c\u0010X\u001a\u0008\u0012\u0004\u0012\u00020W0\u001a\u00a2\u0006\u0004\u0008Y\u0010HJ\u0017\u0010\\\u001a\u00020\n2\u0008\u0010[\u001a\u0004\u0018\u00010Z\u00a2\u0006\u0004\u0008\\\u0010]J\u0017\u0010`\u001a\u00020\n2\u0008\u0010_\u001a\u0004\u0018\u00010^\u00a2\u0006\u0004\u0008`\u0010aJ\u0017\u0010d\u001a\u00020\n2\u0008\u0010c\u001a\u0004\u0018\u00010b\u00a2\u0006\u0004\u0008d\u0010eJ\u0015\u0010g\u001a\u00020\n2\u0006\u0010f\u001a\u00020W\u00a2\u0006\u0004\u0008g\u0010hJ\u001b\u0010j\u001a\u00020\n2\u000c\u0010i\u001a\u0008\u0012\u0004\u0012\u00020W0\u001a\u00a2\u0006\u0004\u0008j\u0010HJ\r\u0010k\u001a\u00020\n\u00a2\u0006\u0004\u0008k\u0010\u0017J3\u0010o\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\u0008\u0008\u0002\u0010l\u001a\u00020\u00082\u0012\u0008\u0002\u0010n\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010m\u00a2\u0006\u0004\u0008o\u0010pJ\u001d\u0010s\u001a\u00020\n2\u0006\u0010f\u001a\u00020W2\u0006\u0010r\u001a\u00020q\u00a2\u0006\u0004\u0008s\u0010tJ\r\u0010u\u001a\u00020\u0008\u00a2\u0006\u0004\u0008u\u0010\u001fJ\u0015\u0010w\u001a\u00020\n2\u0006\u0010v\u001a\u00020\u0008\u00a2\u0006\u0004\u0008w\u0010\u000cJ\u000f\u0010x\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008x\u0010\u0017J\u001d\u0010}\u001a\u00020\n2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{\u00a2\u0006\u0004\u0008}\u0010~J\u001a\u0010\u0080\u0001\u001a\u00020\u00082\u0006\u0010\u007f\u001a\u00020\u001bH\u0002\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u0082\u0001H\u0002\u00a2\u0006\u0006\u0008\u0083\u0001\u0010\u0084\u0001J<\u0010\u0085\u0001\u001a\u00020\n2\u0008\u0010.\u001a\u0004\u0018\u00010-2\u0008\u0010/\u001a\u0004\u0018\u00010-2\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0008H\u0002\u00a2\u0006\u0006\u0008\u0085\u0001\u0010\u0086\u0001J7\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001b0E2\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u00082\u0007\u0010\u0087\u0001\u001a\u00020\u0008H\u0002\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J \u0010\u008b\u0001\u001a\u00020\n2\r\u0010\u008a\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001b0EH\u0002\u00a2\u0006\u0005\u0008\u008b\u0001\u0010HJ \u0010\u008d\u0001\u001a\u00020\n2\r\u0010\u008c\u0001\u001a\u0008\u0012\u0004\u0012\u00020W0\u001aH\u0002\u00a2\u0006\u0005\u0008\u008d\u0001\u0010HJ2\u0010\u0091\u0001\u001a\u00028\u0000\"\u0005\u0008\u0000\u0010\u008e\u0001\"\u0005\u0008\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001J2\u0010\u0093\u0001\u001a\u00028\u0001\"\u0005\u0008\u0000\u0010\u008e\u0001\"\u0005\u0008\u0001\u0010\u008f\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0090\u0001H\u0082\u0002\u00a2\u0006\u0006\u0008\u0093\u0001\u0010\u0092\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0005\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0097\u0001\u0010\u0098\u0001R0\u0010\u009a\u0001\u001a\u00020\u00082\u0007\u0010\u0099\u0001\u001a\u00020\u00088\u0006@FX\u0086\u000e\u00a2\u0006\u0016\n\u0006\u0008\u009a\u0001\u0010\u0096\u0001\u001a\u0005\u0008\u009b\u0001\u0010\u001f\"\u0005\u0008\u009c\u0001\u0010\u000cR\u0017\u0010\u0018\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0018\u0010\u0096\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0001\u0010\u0096\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009e\u0001\u0010\u0096\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u00a0\u0001R\u001b\u0010\u00a1\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001R\u0019\u0010\u00a3\u0001\u001a\u00020q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\u001b\u0010\u00a5\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001R\u001b\u0010\u00a7\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a7\u0001\u0010\u00a6\u0001R\u001b\u0010\u00a8\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a8\u0001\u0010\u00a6\u0001R\u0018\u0010\u00aa\u0001\u001a\u00030\u00a9\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R.\u0010\u00ac\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u00080\u0090\u0001\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001R\'\u0010\u00b0\u0001\u001a\u0012\u0012\r\u0012\u000b \u00af\u0001*\u0004\u0018\u00010\u00130\u00130\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001R$\u0010\u00b2\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001b0E0\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00b1\u0001R\u001f\u0010\u00b4\u0001\u001a\n\u0012\u0005\u0012\u00030\u00b3\u00010\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0001\u0010\u00b1\u0001R$\u0010\u00b5\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020W0\u001a0\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b5\u0001\u0010\u00b1\u0001R \u0010\u00b6\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0001\u0010\u00b1\u0001R\u001e\u0010\u00b7\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b7\u0001\u0010\u00b1\u0001R1\u0010\u00bb\u0001\u001a\u00020\u00082\u0007\u0010\u00b8\u0001\u001a\u00020\u00088F@FX\u0086\u008e\u0002\u00a2\u0006\u0016\n\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001\u001a\u0005\u0008\u00bb\u0001\u0010\u001f\"\u0005\u0008\u00bc\u0001\u0010\u000cR3\u0010\u00c3\u0001\u001a\u00020q2\u0007\u0010\u00b8\u0001\u001a\u00020q8F@FX\u0086\u008e\u0002\u00a2\u0006\u0018\n\u0006\u0008\u00bd\u0001\u0010\u00be\u0001\u001a\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001\"\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001R)\u0010\u00c6\u0001\u001a\u0014\u0012\u0004\u0012\u00020W0\u00c4\u0001j\t\u0012\u0004\u0012\u00020W`\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001R$\u0010\u00c9\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020W0\u001a0\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001R(\u0010\u00cc\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020W0\u001a0\u00cb\u00018\u0006\u00a2\u0006\u000f\n\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001\u001a\u0005\u00085\u0010\u00ce\u0001R\u001e\u0010\u00cf\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cf\u0001\u0010\u00ca\u0001R \u0010v\u001a\t\u0012\u0004\u0012\u00020\u00080\u00cb\u00018\u0006\u00a2\u0006\u000e\n\u0005\u0008v\u0010\u00cd\u0001\u001a\u0005\u0008v\u0010\u00ce\u0001R \u0010\u00d0\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d0\u0001\u0010\u00ca\u0001R%\u0010\u00d1\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010^0\u00cb\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d1\u0001\u0010\u00cd\u0001\u001a\u0006\u0008\u00d2\u0001\u0010\u00ce\u0001R \u0010\u00d3\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d3\u0001\u0010\u00ca\u0001R%\u0010\u00d4\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010b0\u00cb\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d4\u0001\u0010\u00cd\u0001\u001a\u0006\u0008\u00d5\u0001\u0010\u00ce\u0001R\u001e\u0010\u00d6\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u00c8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d6\u0001\u0010\u00ca\u0001R#\u0010\u00d7\u0001\u001a\t\u0012\u0004\u0012\u00020\u00080\u00cb\u00018\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d7\u0001\u0010\u00cd\u0001\u001a\u0006\u0008\u00d8\u0001\u0010\u00ce\u0001R\u001b\u0010\u00dc\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u00d9\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00da\u0001\u0010\u00db\u0001R!\u0010\u00de\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001b0E0\u00d9\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00dd\u0001\u0010\u00db\u0001R!\u0010\u00e0\u0001\u001a\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020W0\u001a0\u00d9\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00df\u0001\u0010\u00db\u0001R\u001c\u0010\u00e2\u0001\u001a\n\u0012\u0005\u0012\u00030\u00b3\u00010\u00d9\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e1\u0001\u0010\u00db\u0001R\u001d\u0010\u00e4\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010Z0\u00d9\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e3\u0001\u0010\u00db\u0001R\u001b\u0010\u00e6\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u00d9\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00e5\u0001\u0010\u00db\u0001\u00a8\u0006\u00e9\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedState",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "isRefreshing",
        "",
        "updatePullToRefreshState",
        "(Z)V",
        "Lcom/apple/android/music/viewmodel/b;",
        "activityAttributesReaderWriter",
        "Lcom/apple/android/music/viewmodel/c;",
        "activityChangesNotifier",
        "init",
        "(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "getCurrentLibraryState",
        "()Lcom/apple/android/music/library/model/LibraryState;",
        "forceNextLibraryRecentsRequery",
        "()V",
        "isLibraryEmpty",
        "isTablet",
        "",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "getUserSelectedSectionHeaders",
        "(ZZ)Ljava/util/List;",
        "hasDownloadedContent",
        "()Z",
        "isAddMusicToPlaylistMode",
        "isDownloadedMusicMode",
        "LQj/g;",
        "getMediaLibraryCreationFlow",
        "()LQj/g;",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        "getMediaLibraryInitializedFlow",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        "getMediaLibraryUpdateFlow",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "librarySections",
        "initializeEmptyLibraryPage",
        "(Ljava/util/List;Z)V",
        "Lcom/apple/android/medialibrary/results/l;",
        "svPinQueryResults",
        "svQueryResults",
        "loadEntirePageContents",
        "(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Z)V",
        "getLibraryRecents$app_fuseRelease",
        "getLibraryRecents",
        "getLibraryPins$app_fuseRelease",
        "getLibraryPins",
        "currentSectionHeaders",
        "getSectionHeaderList$app_fuseRelease",
        "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getSectionHeaderList",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        "reinitializeMediaLibraryInstance$app_fuseRelease",
        "reinitializeMediaLibraryInstance",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "item",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "queryRepresentativeAlbumContent$app_fuseRelease",
        "(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryRepresentativeAlbumContent",
        "recreateMediaLibraryInstance$app_fuseRelease",
        "recreateMediaLibraryInstance",
        "",
        "displayHeaders",
        "notifyHeadersChanged",
        "(Ljava/util/List;)V",
        "refreshHeaders",
        "getCurrentSectionHeaders",
        "()Ljava/util/List;",
        "list",
        "commitChangesToLibrarySections",
        "Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;",
        "interpreterState",
        "notifyModeChanged",
        "(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V",
        "isEditCategoryMode",
        "isAddMusicMode",
        "isDownloadMode",
        "isLibraryPinEditMode",
        "(ZZZZ)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "pins",
        "notifyPinItemsChanged",
        "Lcom/apple/android/music/library2/a;",
        "bannerProgress",
        "notifyProgressBannerChanged",
        "(Lcom/apple/android/music/library2/a;)V",
        "Lcom/apple/android/music/library3/G;",
        "libraryLoaderData",
        "notifyLibraryLoaderDataChanged",
        "(Lcom/apple/android/music/library3/G;)V",
        "Lcom/apple/android/music/library3/H;",
        "libraryLoadingError",
        "notifyLibraryLoadingErrorChanged",
        "(Lcom/apple/android/music/library3/H;)V",
        "mediaEntity",
        "removePinItemFromCache",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "newLibItemPositions",
        "cacheNewItemPositions",
        "updatePinItemNewPositions",
        "inEditMode",
        "Lkotlin/Function0;",
        "onSuccess",
        "unpinItem",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V",
        "",
        "newPinAction",
        "updatePinItemAction",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "isCommitingEditPinChanges",
        "isSubscriberEnabled",
        "setSubscriberEnabled",
        "onCleared",
        "Landroid/content/Context;",
        "context",
        "",
        "parentPid",
        "createNewPlaylist",
        "(Landroid/content/Context;J)V",
        "section",
        "showDownloadedSection",
        "(Lcom/apple/android/music/library/model/LibrarySections;)Z",
        "Lzh/m;",
        "createInstance",
        "()Lzh/m;",
        "updatePage",
        "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V",
        "isLibraryPinsEmpty",
        "generateHeadersToDisplay",
        "(Ljava/util/List;ZZ)Ljava/util/List;",
        "sectionsList",
        "commitPersistedSections",
        "recents",
        "notifyRecentItemsChanged",
        "F",
        "S",
        "Landroid/util/Pair;",
        "component1",
        "(Landroid/util/Pair;)Ljava/lang/Object;",
        "component2",
        "Landroidx/lifecycle/SavedStateHandle;",
        "forceRequeryRecentDownloads",
        "Z",
        "previousLibraryStateObserved",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "value",
        "ignoreAllLibraryImportUpdates",
        "getIgnoreAllLibraryImportUpdates",
        "setIgnoreAllLibraryImportUpdates",
        "isDownloadsEmpty",
        "userStatusUpdatedDirtyFlag",
        "activityLevelAttributesReaderWriterInterface",
        "Lcom/apple/android/music/viewmodel/b;",
        "notifyActivityOfChanges",
        "Lcom/apple/android/music/viewmodel/c;",
        "svQueryResultVersionNumber",
        "I",
        "recentsQueryResult",
        "Lcom/apple/android/medialibrary/results/l;",
        "pinsQueryResult",
        "recentsQueryResultToRelease",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isCommitingEditChanges",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "userSelectedSections",
        "Ljava/util/List;",
        "Landroidx/lifecycle/MutableLiveData;",
        "kotlin.jvm.PlatformType",
        "libraryStateLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "headersLiveData",
        "Lcom/apple/android/music/library2/I;",
        "titlesLiveData",
        "recentItemsLiveData",
        "bannerProgressLiveData",
        "showLibraryBottomSheetEditMenuLiveData",
        "<set-?>",
        "isServiceDownloading$delegate",
        "Lz0/t0;",
        "isServiceDownloading",
        "setServiceDownloading",
        "remainingDownloadsCount$delegate",
        "Lz0/r0;",
        "getRemainingDownloadsCount",
        "()I",
        "setRemainingDownloadsCount",
        "(I)V",
        "remainingDownloadsCount",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "originalPinnedItemList",
        "Ljava/util/ArrayList;",
        "LQj/j0;",
        "_libraryPins",
        "LQj/j0;",
        "LQj/x0;",
        "libraryPins",
        "LQj/x0;",
        "()LQj/x0;",
        "_isSubscriberEnabled",
        "_libraryLoaderState",
        "libraryLoaderState",
        "getLibraryLoaderState",
        "_libraryLoadingErrorState",
        "libraryLoadingErrorState",
        "getLibraryLoadingErrorState",
        "_libraryRefreshingSate",
        "libraryRefreshingState",
        "getLibraryRefreshingState",
        "Landroidx/lifecycle/H;",
        "getLibraryStateLiveResult",
        "()Landroidx/lifecycle/H;",
        "libraryStateLiveResult",
        "getHeadersLiveResult",
        "headersLiveResult",
        "getRecentItemsLiveResult",
        "recentItemsLiveResult",
        "getTitlesLiveResult",
        "titlesLiveResult",
        "getBannerProgressLiveResult",
        "bannerProgressLiveResult",
        "getShowLibraryBottomSheetEditMenuLiveResult",
        "showLibraryBottomSheetEditMenuLiveResult",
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

.field public static final Companion:Lcom/apple/android/music/library2/LibraryViewModel$a;

.field private static final LOG_DOUBLE_LINE_SEPARATOR:Ljava/lang/String; = "======================================"

.field public static final RECENTLY_ADDED_LIST_SIZE:I = 0x42

.field private static final SAVED_LIBRARY_STATE:Ljava/lang/String; = "LibraryViewModel.SAVED_LIBRARY_STATE"

.field private static final TAG:Ljava/lang/String; = "LibraryViewModel"


# instance fields
.field private final _isSubscriberEnabled:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _libraryLoaderState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/library3/G;",
            ">;"
        }
    .end annotation
.end field

.field private final _libraryLoadingErrorState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/library3/H;",
            ">;"
        }
    .end annotation
.end field

.field private final _libraryPins:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _libraryRefreshingSate:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

.field private final bannerProgressLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library2/a;",
            ">;"
        }
    .end annotation
.end field

.field private forceRequeryRecentDownloads:Z

.field private final headersLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;>;"
        }
    .end annotation
.end field

.field private ignoreAllLibraryImportUpdates:Z

.field private final isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private isDownloadsEmpty:Z

.field private isLibraryEmpty:Z

.field private final isServiceDownloading$delegate:Lz0/t0;

.field private final isSubscriberEnabled:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryLoaderState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/library3/G;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryLoadingErrorState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/library3/H;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryPins:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private final libraryRefreshingState:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ">;"
        }
    .end annotation
.end field

.field private notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

.field private final originalPinnedItemList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private pinsQueryResult:Lcom/apple/android/medialibrary/results/l;

.field private previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

.field private final recentItemsLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field private recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

.field private recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

.field private final remainingDownloadsCount$delegate:Lz0/r0;

.field private final savedState:Landroidx/lifecycle/SavedStateHandle;

.field private final showLibraryBottomSheetEditMenuLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private svQueryResultVersionNumber:I

.field private final titlesLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/library2/I;",
            ">;"
        }
    .end annotation
.end field

.field private userSelectedSections:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation
.end field

.field private userStatusUpdatedDirtyFlag:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library2/LibraryViewModel;->Companion:Lcom/apple/android/music/library2/LibraryViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 3

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->savedState:Landroidx/lifecycle/SavedStateHandle;

    .line 15
    .line 16
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 19
    .line 20
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 27
    .line 28
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    sget-object v2, Lcom/apple/android/music/library2/LibraryViewModel;->SAVED_LIBRARY_STATE:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v2}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Lcom/apple/android/music/library/model/LibraryState;

    .line 37
    .line 38
    if-nez p2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object p1, p2

    .line 42
    :goto_0
    invoke-direct {v0, p1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->titlesLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 60
    .line 61
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentItemsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 67
    .line 68
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 69
    .line 70
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->bannerProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->showLibraryBottomSheetEditMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 81
    .line 82
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isServiceDownloading$delegate:Lz0/t0;

    .line 89
    .line 90
    new-instance p2, Lz0/A0;

    .line 91
    .line 92
    invoke-direct {p2, v1}, Lz0/A0;-><init>(I)V

    .line 93
    .line 94
    .line 95
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->remainingDownloadsCount$delegate:Lz0/r0;

    .line 96
    .line 97
    new-instance p2, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 103
    .line 104
    sget-object p2, Lbi/x;->a:Lbi/x;

    .line 105
    .line 106
    invoke-static {p2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryPins:LQj/j0;

    .line 111
    .line 112
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryPins:LQj/x0;

    .line 117
    .line 118
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_isSubscriberEnabled:LQj/j0;

    .line 123
    .line 124
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isSubscriberEnabled:LQj/x0;

    .line 129
    .line 130
    const/4 p2, 0x0

    .line 131
    invoke-static {p2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryLoaderState:LQj/j0;

    .line 136
    .line 137
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryLoaderState:LQj/x0;

    .line 142
    .line 143
    invoke-static {p2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryLoadingErrorState:LQj/j0;

    .line 148
    .line 149
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryLoadingErrorState:LQj/x0;

    .line 154
    .line 155
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryRefreshingSate:LQj/j0;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryRefreshingState:LQj/x0;

    .line 166
    .line 167
    return-void
.end method

.method public static final synthetic access$createInstance(Lcom/apple/android/music/library2/LibraryViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->createInstance()Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library2/LibraryViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_libraryPins$p(Lcom/apple/android/music/library2/LibraryViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryPins:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isCommitingEditChanges$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final commitPersistedSections(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    new-instance p0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v1, v0

    .line 23
    check-cast v1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-interface {p0, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 36
    .line 37
    invoke-static {p0, p1}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private final component1(Landroid/util/Pair;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/Pair<",
            "TF;TS;>;)TF;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 7
    .line 8
    return-object p0
.end method

.method private final component2(Landroid/util/Pair;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/Pair<",
            "TF;TS;>;)TS;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 7
    .line 8
    return-object p0
.end method

.method private final createInstance()Lzh/m;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lja/J;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v2

    .line 5
    invoke-static {}, Lja/Y;->o()Z

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    :try_start_0
    invoke-static {}, Lja/c;->g()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/apple/android/music/download/b;

    .line 22
    .line 23
    invoke-direct {v1}, Lcom/apple/android/music/download/b;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->b()Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    iget-object v5, p0, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 35
    .line 36
    new-instance v6, Lcom/apple/android/music/X0;

    .line 37
    .line 38
    invoke-direct {v6}, Lcom/apple/android/music/X0;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lcom/apple/android/music/V0;

    .line 42
    .line 43
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v8, Lcom/apple/android/music/U0;

    .line 47
    .line 48
    invoke-direct {v8}, Lcom/apple/android/music/U0;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v9, Lcom/apple/android/music/W0;

    .line 52
    .line 53
    invoke-direct {v9}, Lcom/apple/android/music/W0;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    invoke-static/range {v0 .. v10}, Lcom/apple/android/medialibrary/library/a;->Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Lcom/apple/android/music/download/b;

    .line 71
    .line 72
    invoke-direct {v1}, Lcom/apple/android/music/download/b;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    iget-object v5, p0, Lcom/apple/android/music/AppleMusicApplication;->L:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 80
    .line 81
    new-instance v6, Lcom/apple/android/music/X0;

    .line 82
    .line 83
    invoke-direct {v6}, Lcom/apple/android/music/X0;-><init>()V

    .line 84
    .line 85
    .line 86
    new-instance v7, Lcom/apple/android/music/V0;

    .line 87
    .line 88
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 89
    .line 90
    .line 91
    new-instance v8, Lcom/apple/android/music/U0;

    .line 92
    .line 93
    invoke-direct {v8}, Lcom/apple/android/music/U0;-><init>()V

    .line 94
    .line 95
    .line 96
    new-instance v9, Lcom/apple/android/music/W0;

    .line 97
    .line 98
    invoke-direct {v9}, Lcom/apple/android/music/W0;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->d()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    sget-object p0, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 106
    .line 107
    const-class p0, Lcom/apple/android/medialibrary/library/a;

    .line 108
    .line 109
    monitor-enter p0
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    const/4 v3, 0x0

    .line 111
    :try_start_1
    invoke-static/range {v0 .. v10}, Lcom/apple/android/medialibrary/library/a;->Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    .line 114
    :try_start_2
    monitor-exit p0

    .line 115
    :goto_0
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 116
    .line 117
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 118
    .line 119
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V
    :try_end_2
    .catch LA6/b; {:try_start_2 .. :try_end_2} :catch_0

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 124
    :try_start_4
    throw v0
    :try_end_4
    .catch LA6/b; {:try_start_4 .. :try_end_4} :catch_0

    .line 125
    :catchall_0
    move-exception v0

    .line 126
    goto :goto_1

    .line 127
    :catch_0
    move-exception v0

    .line 128
    move-object p0, v0

    .line 129
    iget-object p0, p0, LA6/b;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 130
    .line 131
    :goto_2
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0
.end method

.method private final generateHeadersToDisplay(Ljava/util/List;ZZ)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;ZZ)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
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
    check-cast p1, Ljava/util/Collection;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 16
    .line 17
    if-ne p1, v1, :cond_0

    .line 18
    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    if-eqz p2, :cond_3

    .line 33
    .line 34
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 35
    .line 36
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    const/4 v2, 0x0

    .line 46
    if-nez p2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-ne p2, v1, :cond_2

    .line 53
    .line 54
    :cond_1
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-nez p2, :cond_2

    .line 59
    .line 60
    invoke-interface {v0, v2, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->PINS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 64
    .line 65
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    if-nez p3, :cond_4

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-eq p0, v1, :cond_4

    .line 75
    .line 76
    invoke-interface {v0, v2, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->PINS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 81
    .line 82
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 86
    .line 87
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_0
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_5

    .line 99
    .line 100
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 101
    .line 102
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    :cond_5
    return-object v0
.end method

.method public static synthetic notifyModeChanged$default(Lcom/apple/android/music/library2/LibraryViewModel;ZZZZILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(ZZZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final notifyModeChanged$lambda$12(ZZZZLcom/apple/android/music/library2/LibraryViewModel;)Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_1
    if-eqz p2, :cond_3

    .line 12
    .line 13
    if-eqz p3, :cond_2

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_3
    if-eqz p3, :cond_4

    .line 22
    .line 23
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_4
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 27
    .line 28
    :goto_0
    iget-object p1, p4, Lcom/apple/android/music/library2/LibraryViewModel;->savedState:Landroidx/lifecycle/SavedStateHandle;

    .line 29
    .line 30
    sget-object p2, Lcom/apple/android/music/library2/LibraryViewModel;->SAVED_LIBRARY_STATE:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/SavedStateHandle;->c(Ljava/lang/String;Ljava/lang/Comparable;)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method private final notifyRecentItemsChanged(Ljava/util/List;)V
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
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentItemsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final showDownloadedSection(Lcom/apple/android/music/library/model/LibrarySections;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lja/Y;->a:Lja/Y;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    sget-object v1, Lja/Y;->c:LO2/e$a;

    .line 17
    .line 18
    invoke-virtual {p1, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-boolean p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadsEmpty:Z

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    iget-boolean p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isLibraryEmpty:Z

    .line 35
    .line 36
    if-nez p0, :cond_0

    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    return p0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public static synthetic unpinItem$default(Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryViewModel;->unpinItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final updatePage(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/results/l;",
            "Lcom/apple/android/medialibrary/results/l;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, v0

    .line 13
    :goto_0
    invoke-direct {p0, p3, p4, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->generateHeadersToDisplay(Ljava/util/List;ZZ)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p0, p3}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyHeadersChanged(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    new-instance p3, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    if-lez p4, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 34
    .line 35
    .line 36
    move-result p4

    .line 37
    move v1, v0

    .line 38
    :goto_1
    if-ge v1, p4, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-static {v2}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-interface {p3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->originalPinnedItemList:Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p3}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyPinItemsChanged(Ljava/util/List;)V

    .line 70
    .line 71
    .line 72
    new-instance p1, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    if-eqz p2, :cond_4

    .line 78
    .line 79
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    if-lez p3, :cond_4

    .line 84
    .line 85
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    :goto_2
    if-ge v0, p3, :cond_4

    .line 90
    .line 91
    invoke-virtual {p2, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    if-eqz p4, :cond_3

    .line 96
    .line 97
    invoke-static {p4}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    invoke-interface {p1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    invoke-direct {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyRecentItemsChanged(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method


# virtual methods
.method public final cacheNewItemPositions(Ljava/util/List;)V
    .locals 1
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
    const-string v0, "newLibItemPositions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryPins:LQj/j0;

    .line 10
    .line 11
    check-cast p1, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final commitChangesToLibrarySections(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/util/List;

    .line 10
    .line 11
    :cond_0
    if-eqz p1, :cond_3

    .line 12
    .line 13
    check-cast p1, Ljava/util/Collection;

    .line 14
    .line 15
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    const/16 v1, 0xa

    .line 33
    .line 34
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 56
    .line 57
    new-instance v3, Landroid/util/Pair;

    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-direct {v3, v4, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-static {v0}, Lja/Y;->y(Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    invoke-direct {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->commitPersistedSections(Ljava/util/List;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    return-void
.end method

.method public final createNewPlaylist(Landroid/content/Context;J)V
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
    sget-object v0, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 12
    .line 13
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "launchMode"

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const-string v0, "intent_key_new_playlist_parent_pid"

    .line 23
    .line 24
    invoke-virtual {p0, v0, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 25
    .line 26
    .line 27
    const-string p2, "intent_destination_id"

    .line 28
    .line 29
    const p3, 0x7f0a02f3

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    const/4 p3, 0x4

    .line 37
    invoke-static {p1, p2, p0, p3}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final forceNextLibraryRecentsRequery()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->forceRequeryRecentDownloads:Z

    .line 3
    .line 4
    return-void
.end method

.method public final getBannerProgressLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/library2/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->bannerProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getCurrentSectionHeaders()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getHeadersLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIgnoreAllLibraryImportUpdates()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->ignoreAllLibraryImportUpdates:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLibraryLoaderState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/library3/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryLoaderState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryLoadingErrorState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/library3/H;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryLoadingErrorState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryPins()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryPins:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryPins$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/library2/LibraryViewModel$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$c;->c:I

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
    iput v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$c;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel$c;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/library2/LibraryViewModel$c;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$c;->c:I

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
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    invoke-direct {p1, p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPins()Lzh/m;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    iput v3, v0, Lcom/apple/android/music/library2/LibraryViewModel$c;->c:I

    .line 65
    .line 66
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    const-string p0, "toSuspendable(...)"

    .line 74
    .line 75
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object p1
.end method

.method public final getLibraryRecents$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/library2/LibraryViewModel$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel$d;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$d;->c:I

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
    iput v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel$d;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/library2/LibraryViewModel$d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$d;->c:I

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
    goto/16 :goto_6

    .line 40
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 59
    .line 60
    if-ne v2, v4, :cond_3

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_3

    .line 69
    .line 70
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto/16 :goto_5

    .line 75
    .line 76
    :cond_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 83
    .line 84
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->q0()J

    .line 85
    .line 86
    .line 87
    move-result-wide v4

    .line 88
    long-to-int v2, v4

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    const/4 v2, -0x1

    .line 91
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    sget-object v5, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 96
    .line 97
    if-ne v4, v5, :cond_7

    .line 98
    .line 99
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    if-eqz v4, :cond_5

    .line 104
    .line 105
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 106
    .line 107
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->a0()J

    .line 108
    .line 109
    .line 110
    move-result-wide v4

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    const-wide/16 v4, -0x1

    .line 113
    .line 114
    :goto_2
    if-eqz p1, :cond_6

    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->k()I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    goto :goto_3

    .line 121
    :cond_6
    const v6, 0x7fffffff

    .line 122
    .line 123
    .line 124
    :goto_3
    int-to-long v6, v6

    .line 125
    cmp-long v4, v4, v6

    .line 126
    .line 127
    if-lez v4, :cond_7

    .line 128
    .line 129
    iput-boolean v3, p0, Lcom/apple/android/music/library2/LibraryViewModel;->forceRequeryRecentDownloads:Z

    .line 130
    .line 131
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    iget-object v5, p0, Lcom/apple/android/music/library2/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 136
    .line 137
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    iget-boolean v4, p0, Lcom/apple/android/music/library2/LibraryViewModel;->forceRequeryRecentDownloads:Z

    .line 144
    .line 145
    if-nez v4, :cond_9

    .line 146
    .line 147
    if-eqz v2, :cond_9

    .line 148
    .line 149
    iget v4, p0, Lcom/apple/android/music/library2/LibraryViewModel;->svQueryResultVersionNumber:I

    .line 150
    .line 151
    if-ne v4, v2, :cond_9

    .line 152
    .line 153
    if-eqz p1, :cond_9

    .line 154
    .line 155
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-nez v2, :cond_9

    .line 160
    .line 161
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    if-eq v2, v4, :cond_8

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 171
    .line 172
    .line 173
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    goto :goto_5

    .line 178
    :cond_9
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 179
    .line 180
    .line 181
    const/4 p1, 0x0

    .line 182
    iput-boolean p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->forceRequeryRecentDownloads:Z

    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_a

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 195
    .line 196
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    invoke-direct {p1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyDownloaded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    goto :goto_5

    .line 214
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->previousLibraryStateObserved:Lcom/apple/android/music/library/model/LibraryState;

    .line 219
    .line 220
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    invoke-direct {p1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryRecentlyAdded(Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    :goto_5
    iput v3, v0, Lcom/apple/android/music/library2/LibraryViewModel$d;->c:I

    .line 238
    .line 239
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    if-ne p1, v1, :cond_b

    .line 244
    .line 245
    return-object v1

    .line 246
    :cond_b
    :goto_6
    const-string p0, "toSuspendable(...)"

    .line 247
    .line 248
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    return-object p1
.end method

.method public final getLibraryRefreshingState()LQj/x0;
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
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryRefreshingState:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryStateLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/library/model/LibraryState;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaLibraryCreationFlow()LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 2
    .line 3
    const-string v0, "libraryCreationObservable(...)"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$e;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, LQj/K;

    .line 20
    .line 21
    invoke-direct {v1, p0, v0}, LQj/K;-><init>(LQj/g;Loi/p;)V

    .line 22
    .line 23
    .line 24
    return-object v1
.end method

.method public final getMediaLibraryInitializedFlow()LQj/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
            ">;"
        }
    .end annotation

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
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$f;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, LQj/K;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0}, LQj/K;-><init>(LQj/g;Loi/p;)V

    .line 27
    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_0
    sget-object p0, LQj/f;->a:LQj/f;

    .line 31
    .line 32
    return-object p0
.end method

.method public final getMediaLibraryUpdateFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
            ">;"
        }
    .end annotation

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
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, LQj/f;->a:LQj/f;

    .line 19
    .line 20
    return-object p0
.end method

.method public final getRecentItemsLiveResult()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentItemsLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRemainingDownloadsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->remainingDownloadsCount$delegate:Lz0/r0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/r0;->p()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getSectionHeaderList$app_fuseRelease(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/library2/LibraryViewModel$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$g;->c:I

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
    iput v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/library2/LibraryViewModel$g;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/library2/LibraryViewModel$g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$g;->c:I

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    if-eqz p2, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    sget-object p3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 58
    .line 59
    if-ne p2, p3, :cond_3

    .line 60
    .line 61
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    new-instance p2, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 67
    .line 68
    const/4 p3, 0x0

    .line 69
    invoke-direct {p2, p3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p2, p1, p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getSectionsToShow(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)Lzh/m;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    :goto_1
    iput v3, v0, Lcom/apple/android/music/library2/LibraryViewModel$g;->c:I

    .line 81
    .line 82
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    if-ne p3, v1, :cond_4

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_4
    :goto_2
    const-string p0, "toSuspendable(...)"

    .line 90
    .line 91
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-object p3
.end method

.method public final getShowLibraryBottomSheetEditMenuLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->showLibraryBottomSheetEditMenuLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitlesLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/library2/I;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->titlesLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserSelectedSectionHeaders(ZZ)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lja/Y;->l()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userSelectedSections:Ljava/util/List;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userSelectedSections:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userSelectedSections:Ljava/util/List;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_e

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object p2, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 30
    .line 31
    if-ne p1, p2, :cond_6

    .line 32
    .line 33
    new-instance p1, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    move-object p2, v0

    .line 39
    check-cast p2, Ljava/lang/Iterable;

    .line 40
    .line 41
    new-instance v3, Ljava/util/ArrayList;

    .line 42
    .line 43
    const/16 v4, 0xa

    .line 44
    .line 45
    invoke-static {p2, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_0

    .line 61
    .line 62
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Landroid/util/Pair;

    .line 67
    .line 68
    iget-object v4, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v4, Ljava/lang/Integer;

    .line 71
    .line 72
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    invoke-static {v3}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_3

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Landroid/util/Pair;

    .line 95
    .line 96
    invoke-direct {p0, v3}, Lcom/apple/android/music/library2/LibraryViewModel;->component1(Landroid/util/Pair;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    check-cast v4, Ljava/lang/Number;

    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    invoke-direct {p0, v3}, Lcom/apple/android/music/library2/LibraryViewModel;->component2(Landroid/util/Pair;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    check-cast v3, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    invoke-static {v4}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    if-eqz v4, :cond_1

    .line 121
    .line 122
    sget-object v5, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 123
    .line 124
    if-ne v4, v5, :cond_2

    .line 125
    .line 126
    invoke-direct {p0, v4}, Lcom/apple/android/music/library2/LibraryViewModel;->showDownloadedSection(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_2

    .line 131
    .line 132
    invoke-virtual {v4, v1}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_2
    invoke-virtual {v4, v3}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 137
    .line 138
    .line 139
    :goto_2
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_3
    sget-object p0, Lcom/apple/android/music/library2/LibraryViewModel$b;->a:Lhi/b;

    .line 144
    .line 145
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    new-instance v0, Lbi/c$b;

    .line 149
    .line 150
    invoke-direct {v0, p0}, Lbi/c$b;-><init>(Lbi/c;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    :goto_3
    invoke-virtual {v0}, Lbi/c$b;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_5

    .line 158
    .line 159
    invoke-virtual {v0}, Lbi/c$b;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    check-cast p0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-interface {p2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-nez v1, :cond_4

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibrarySections;->isHidden()Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-nez v1, :cond_4

    .line 184
    .line 185
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_5
    return-object p1

    .line 193
    :cond_6
    new-instance p1, Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 203
    .line 204
    if-eq p2, v3, :cond_7

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 211
    .line 212
    if-eq p2, v3, :cond_7

    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 219
    .line 220
    if-ne p2, v3, :cond_8

    .line 221
    .line 222
    :cond_7
    move v2, v1

    .line 223
    :cond_8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    :cond_9
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_d

    .line 232
    .line 233
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Landroid/util/Pair;

    .line 238
    .line 239
    invoke-direct {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->component1(Landroid/util/Pair;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    check-cast v3, Ljava/lang/Number;

    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    invoke-direct {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->component2(Landroid/util/Pair;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    check-cast v0, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    invoke-static {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    if-eqz v3, :cond_9

    .line 264
    .line 265
    if-eqz v2, :cond_a

    .line 266
    .line 267
    if-nez v0, :cond_b

    .line 268
    .line 269
    :cond_a
    if-nez v2, :cond_c

    .line 270
    .line 271
    :cond_b
    invoke-virtual {v3, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_c
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 279
    .line 280
    if-ne v3, v0, :cond_9

    .line 281
    .line 282
    invoke-direct {p0, v3}, Lcom/apple/android/music/library2/LibraryViewModel;->showDownloadedSection(Lcom/apple/android/music/library/model/LibrarySections;)Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-eqz v0, :cond_9

    .line 287
    .line 288
    invoke-virtual {v3, v1}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_d
    return-object p1

    .line 296
    :cond_e
    new-instance v0, Ljava/util/ArrayList;

    .line 297
    .line 298
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 299
    .line 300
    .line 301
    invoke-static {p2}, Lcom/apple/android/music/library/model/LibrarySections;->getDefaultEnabledSections(Z)Ljava/util/Set;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    sget-object v3, Lcom/apple/android/music/library2/LibraryViewModel$b;->a:Lhi/b;

    .line 306
    .line 307
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    .line 309
    .line 310
    new-instance v4, Lbi/c$b;

    .line 311
    .line 312
    invoke-direct {v4, v3}, Lbi/c$b;-><init>(Lbi/c;)V

    .line 313
    .line 314
    .line 315
    :cond_f
    :goto_5
    invoke-virtual {v4}, Lbi/c$b;->hasNext()Z

    .line 316
    .line 317
    .line 318
    move-result v3

    .line 319
    if-eqz v3, :cond_16

    .line 320
    .line 321
    invoke-virtual {v4}, Lbi/c$b;->next()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    check-cast v3, Lcom/apple/android/music/library/model/LibrarySections;

    .line 326
    .line 327
    invoke-interface {p2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v5

    .line 331
    if-nez v5, :cond_10

    .line 332
    .line 333
    invoke-virtual {v3, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 334
    .line 335
    .line 336
    goto :goto_7

    .line 337
    :cond_10
    sget-object v5, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 338
    .line 339
    if-ne v3, v5, :cond_13

    .line 340
    .line 341
    if-nez p1, :cond_12

    .line 342
    .line 343
    iget-boolean v5, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadsEmpty:Z

    .line 344
    .line 345
    if-nez v5, :cond_12

    .line 346
    .line 347
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    if-eqz v5, :cond_11

    .line 352
    .line 353
    goto :goto_6

    .line 354
    :cond_11
    iget-boolean v5, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadsEmpty:Z

    .line 355
    .line 356
    if-nez v5, :cond_13

    .line 357
    .line 358
    invoke-virtual {v3, v1}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 359
    .line 360
    .line 361
    goto :goto_7

    .line 362
    :cond_12
    :goto_6
    invoke-virtual {v3, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 363
    .line 364
    .line 365
    :cond_13
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    sget-object v6, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 370
    .line 371
    if-ne v5, v6, :cond_15

    .line 372
    .line 373
    sget-object v5, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 374
    .line 375
    if-ne v3, v5, :cond_14

    .line 376
    .line 377
    invoke-virtual {v3, v2}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 378
    .line 379
    .line 380
    :cond_14
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->isHidden()Z

    .line 381
    .line 382
    .line 383
    move-result v5

    .line 384
    if-nez v5, :cond_f

    .line 385
    .line 386
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    goto :goto_5

    .line 390
    :cond_15
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    if-eqz v5, :cond_f

    .line 395
    .line 396
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->isHidden()Z

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    if-nez v5, :cond_f

    .line 401
    .line 402
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    goto :goto_5

    .line 406
    :cond_16
    return-object v0
.end method

.method public final hasDownloadedContent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadsEmpty:Z

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method

.method public final init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;
    .locals 1

    .line 1
    const-string v0, "activityAttributesReaderWriter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "activityChangesNotifier"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 14
    .line 15
    return-object p0
.end method

.method public final initializeEmptyLibraryPage(Ljava/util/List;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "librarySections"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v0, v1

    .line 17
    :goto_0
    const/4 v2, 0x0

    .line 18
    if-lez v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 30
    .line 31
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 32
    .line 33
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_5

    .line 38
    .line 39
    sget-object v3, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 40
    .line 41
    if-eq v0, v3, :cond_3

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    :cond_3
    if-eqz v1, :cond_4

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    move-object v0, v2

    .line 48
    :goto_1
    if-eqz v0, :cond_5

    .line 49
    .line 50
    invoke-static {p1, v0}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 51
    .line 52
    .line 53
    :cond_5
    if-nez p2, :cond_6

    .line 54
    .line 55
    iget-boolean v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 56
    .line 57
    if-eqz v0, :cond_6

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 60
    .line 61
    if-eqz v0, :cond_6

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 64
    .line 65
    .line 66
    :cond_6
    invoke-direct {p0, v2, v2, p1, p2}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final isAddMusicToPlaylistMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final isCommitingEditPinChanges()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isCommitingEditChanges:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final isDownloadedMusicMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final isLibraryEmpty(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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
    instance-of v0, p1, Lcom/apple/android/music/library2/LibraryViewModel$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel$h;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->e:I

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
    iput v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel$h;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->e:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 40
    .line 41
    iget-object v0, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_4

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 56
    .line 57
    iget-object v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 58
    .line 59
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_7

    .line 71
    .line 72
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-ne p1, v4, :cond_7

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isRecentlyAddedEmpty()Lzh/m;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p0, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 85
    .line 86
    iput-object p0, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 87
    .line 88
    iput v4, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->e:I

    .line 89
    .line 90
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v1, :cond_4

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_4
    move-object v2, p0

    .line 98
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    iput-boolean p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isLibraryEmpty:Z

    .line 105
    .line 106
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    sget-object v5, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 113
    .line 114
    if-ne p1, v5, :cond_5

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_5
    const/4 v4, 0x0

    .line 118
    :goto_2
    invoke-static {p0, v4}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    iput-object v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->a:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 123
    .line 124
    iput-object v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 125
    .line 126
    iput v3, v0, Lcom/apple/android/music/library2/LibraryViewModel$h;->e:I

    .line 127
    .line 128
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v1, :cond_6

    .line 133
    .line 134
    :goto_3
    return-object v1

    .line 135
    :cond_6
    move-object p0, v2

    .line 136
    move-object v0, p0

    .line 137
    :goto_4
    check-cast p1, Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    iput-boolean p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadsEmpty:Z

    .line 144
    .line 145
    move-object p0, v0

    .line 146
    :cond_7
    iget-boolean p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isLibraryEmpty:Z

    .line 147
    .line 148
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    return-object p0
.end method

.method public final isServiceDownloading()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isServiceDownloading$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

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

.method public final isSubscriberEnabled()LQj/x0;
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
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isSubscriberEnabled:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadEntirePageContents(Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/results/l;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lcom/apple/android/medialibrary/results/l;",
            "Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "svPinQueryResults"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "librarySections"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "svQueryResults"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->h()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 33
    .line 34
    if-eq p3, v0, :cond_0

    .line 35
    .line 36
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 37
    .line 38
    iput-object p3, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 39
    .line 40
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->l()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->svQueryResultVersionNumber:I

    .line 45
    .line 46
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 53
    .line 54
    if-eq v0, v1, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/4 v0, 0x0

    .line 58
    :goto_0
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-static {p2, v0}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-boolean v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 64
    .line 65
    if-nez p4, :cond_4

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 74
    .line 75
    .line 76
    :cond_3
    const/4 v0, 0x0

    .line 77
    iput-boolean v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userStatusUpdatedDirtyFlag:Z

    .line 78
    .line 79
    :cond_4
    invoke-direct {p0, p1, p3, p2, p4}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePage(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Z)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final notifyHeadersChanged(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "displayHeaders"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final notifyLibraryLoaderDataChanged(Lcom/apple/android/music/library3/G;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryLoaderState:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryLoadingErrorState:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V
    .locals 8

    const-string v0, "interpreterState"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isLibrarySectionEditMode()Z

    move-result v2

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    move-result v3

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isDownloadMode()Z

    move-result v4

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    .line 4
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged$default(Lcom/apple/android/music/library2/LibraryViewModel;ZZZZILjava/lang/Object;)V

    return-void
.end method

.method public final notifyModeChanged(ZZZZ)V
    .locals 2

    .line 5
    new-instance v0, Lcom/apple/android/music/library2/I;

    invoke-direct {v0, p1, p2, p4}, Lcom/apple/android/music/library2/I;-><init>(ZZZ)V

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->titlesLiveData:Landroidx/lifecycle/MutableLiveData;

    invoke-static {v1, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->libraryStateLiveData:Landroidx/lifecycle/MutableLiveData;

    invoke-static {p4, p1, p2, p3, p0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged$lambda$12(ZZZZLcom/apple/android/music/library2/LibraryViewModel;)Lcom/apple/android/music/library/model/LibraryState;

    move-result-object p0

    invoke-static {v0, p0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    return-void
.end method

.method public final notifyPinItemsChanged(Ljava/util/List;)V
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
    const-string v0, "pins"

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
    move-result-object v0

    .line 10
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/library2/LibraryViewModel$i;

    .line 13
    .line 14
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/library2/LibraryViewModel$j;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v1, p1, p0, v3}, Lcom/apple/android/music/library2/LibraryViewModel$j;-><init>(Ljava/util/List;Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x2

    .line 24
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final notifyProgressBannerChanged(Lcom/apple/android/music/library2/a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->bannerProgressLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->recentsQueryResultToRelease:Lcom/apple/android/medialibrary/results/l;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->pinsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 28
    .line 29
    .line 30
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->pinsQueryResult:Lcom/apple/android/medialibrary/results/l;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->activityLevelAttributesReaderWriterInterface:Lcom/apple/android/music/viewmodel/b;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->notifyActivityOfChanges:Lcom/apple/android/music/viewmodel/c;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->userSelectedSections:Ljava/util/List;

    .line 37
    .line 38
    return-void
.end method

.method public final queryRepresentativeAlbumContent$app_fuseRelease(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/library2/LibraryViewModel$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel$k;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$k;->c:I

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
    iput v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$k;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/library2/LibraryViewModel$k;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryViewModel$k;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$k;->c:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_3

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-nez p0, :cond_3

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_3
    move-object v1, p0

    .line 60
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_4

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 70
    .line 71
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    instance-of v5, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 78
    .line 79
    if-eqz v5, :cond_5

    .line 80
    .line 81
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_5
    move-object p1, v2

    .line 85
    :goto_1
    if-eqz p1, :cond_6

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getRepresentativeItemPersistentId()J

    .line 88
    .line 89
    .line 90
    move-result-wide v5

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    const-wide/16 v5, 0x0

    .line 93
    .line 94
    :goto_2
    new-instance p1, LM6/d;

    .line 95
    .line 96
    invoke-direct {p1, v1, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 97
    .line 98
    .line 99
    :try_start_1
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 100
    .line 101
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    iput v3, v0, Lcom/apple/android/music/library2/LibraryViewModel$k;->c:I

    .line 106
    .line 107
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-ne p0, p2, :cond_7

    .line 112
    .line 113
    return-object p2

    .line 114
    :cond_7
    :goto_3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    check-cast p0, Lcom/apple/android/medialibrary/results/l;
    :try_end_1
    .catch LA6/b; {:try_start_1 .. :try_end_1} :catch_0

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-ne p1, v3, :cond_8

    .line 124
    .line 125
    const/4 p1, 0x0

    .line 126
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 131
    .line 132
    .line 133
    :catch_0
    :goto_4
    return-object v2
.end method

.method public final recreateMediaLibraryInstance$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->createInstance()Lzh/m;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/apple/android/medialibrary/library/a;->Y(Landroid/content/Context;)Lzh/m;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/apple/android/music/library2/LibraryViewModel$l;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/apple/android/music/library2/LibraryViewModel$l;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :goto_0
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public final refreshHeaders()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->headersLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final reinitializeMediaLibraryInstance$app_fuseRelease(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/library2/LibraryViewModel$m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel$m;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$m;->c:I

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
    iput v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$m;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel$m;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryViewModel$m;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/library2/LibraryViewModel$m;->c:I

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-nez p0, :cond_3

    .line 56
    .line 57
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 58
    .line 59
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidMLInstance:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 60
    .line 61
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 62
    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 72
    .line 73
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/library/a;->c0(Landroid/content/Context;)Lzh/m;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    iput v2, v0, Lcom/apple/android/music/library2/LibraryViewModel$m;->c:I

    .line 78
    .line 79
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-ne p0, p1, :cond_4

    .line 84
    .line 85
    return-object p1

    .line 86
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 87
    .line 88
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-object p0
.end method

.method public final removePinItemFromCache(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryPins:LQj/j0;

    .line 7
    .line 8
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Collection;

    .line 13
    .line 14
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setIgnoreAllLibraryImportUpdates(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->ignoreAllLibraryImportUpdates:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/library2/LibraryViewModel;->ignoreAllLibraryImportUpdates:Z

    .line 6
    .line 7
    :cond_0
    return-void
.end method

.method public final setRemainingDownloadsCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->remainingDownloadsCount$delegate:Lz0/r0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setServiceDownloading(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->isServiceDownloading$delegate:Lz0/t0;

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

.method public final setSubscriberEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_isSubscriberEnabled:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final unpinItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/library2/LibraryViewModel$n;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$o;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v0, p1, p2, p3, v2}, Lcom/apple/android/music/library2/LibraryViewModel$o;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x2

    .line 39
    invoke-static {p0, v1, v2, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final updatePinItemAction(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 3

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/library2/LibraryViewModel$p;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/library2/LibraryViewModel$q;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct {v0, p1, p2, v2}, Lcom/apple/android/music/library2/LibraryViewModel$q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x2

    .line 39
    invoke-static {p0, v1, v2, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final updatePinItemNewPositions()V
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
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/library2/LibraryViewModel$r;

    .line 23
    .line 24
    invoke-direct {v2, v1}, Lei/a;-><init>(Lei/e$b;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lcom/apple/android/music/library2/LibraryViewModel$s;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/library2/LibraryViewModel$s;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x2

    .line 34
    invoke-static {v0, v2, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final updatePullToRefreshState(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel;->_libraryRefreshingSate:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
