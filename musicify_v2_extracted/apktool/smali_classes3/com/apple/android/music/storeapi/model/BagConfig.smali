.class public final Lcom/apple/android/music/storeapi/model/BagConfig;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;,
        Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;,
        Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;,
        Lcom/apple/android/music/storeapi/model/BagConfig$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0003\u0008\u008a\u0001\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0008-\n\u0002\u0018\u0002\n\u0002\u0008N\u0018\u0000 \u009e\u00022\u00020\u0001:\u0008\u009e\u0002\u009f\u0002\u00a0\u0002\u00a1\u0002B\u0011\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u00f1\u0001\u001a\u0005\u0018\u00010\u00d4\u00012\u0007\u0010\u00f2\u0001\u001a\u00020\tJ&\u0010\u0094\u0002\u001a\u0018\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00a6\u0001\u0018\u00010\u00a5\u00012\u0007\u0010\u0095\u0002\u001a\u00020\tJ\u0010\u0010\u0096\u0002\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00a5\u0001J\u0007\u0010\u0097\u0002\u001a\u00020\u001aJ\u0007\u0010\u0098\u0002\u001a\u00020\u001aJ\u0007\u0010\u0099\u0002\u001a\u00020\u001aJ\u0007\u0010\u009a\u0002\u001a\u00020\u001aJ\u0007\u0010\u009b\u0002\u001a\u00020\u001aJ\u0007\u0010\u009c\u0002\u001a\u00020\u001aJ\u0007\u0010\u009d\u0002\u001a\u00020\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0018\u0010\u0008\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\u000c\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001d\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010\u000eR\u0011\u0010!\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\"\u0010\u000eR\u0011\u0010#\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010\u000eR\u0011\u0010%\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008&\u0010\u000eR\u0011\u0010\'\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010\u000eR\u0011\u0010)\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008*\u0010\u000eR\u0011\u0010+\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008,\u0010\u000eR\u0011\u0010-\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008.\u0010\u000eR\u0011\u0010/\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008/\u0010\u001cR\u0011\u00100\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00080\u0010\u001cR\u0011\u00101\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00082\u0010\u001cR\u0011\u00103\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00084\u0010\u000eR\u0011\u00105\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00086\u0010\u000eR\u0011\u00107\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00088\u0010\u000eR\u0011\u00109\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008:\u0010\u001cR\u0011\u0010;\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008<\u0010\u000eR\u0011\u0010=\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008>\u0010\u000eR\u0011\u0010?\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008@\u0010\u000eR\u0011\u0010A\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008A\u0010\u001cR\u0011\u0010B\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008C\u0010\u001cR\u0011\u0010D\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008D\u0010\u001cR\u0011\u0010E\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008E\u0010\u001cR\u0011\u0010F\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008G\u0010\u0016R\u0011\u0010H\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008I\u0010\u0016R\u0011\u0010J\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008K\u0010\u0016R\u0011\u0010L\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008M\u0010\u0016R\u0011\u0010N\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008O\u0010\u0016R\u0011\u0010P\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008Q\u0010\u0016R\u0011\u0010R\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008R\u0010\u001cR\u0013\u0010S\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008T\u0010\u000eR\u0013\u0010U\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008V\u0010\u000eR\u0013\u0010W\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008X\u0010\u000eR\u0013\u0010Y\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008Z\u0010\u000eR\u0013\u0010[\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\\\u0010\u000eR\u0013\u0010]\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008^\u0010\u000eR\u0013\u0010_\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008`\u0010\u000eR\u0013\u0010a\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008b\u0010\u000eR\u0013\u0010c\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008d\u0010\u000eR\u0013\u0010e\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008f\u0010\u000eR\u0013\u0010g\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008h\u0010\u000eR\u0013\u0010i\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008j\u0010\u000eR\u0013\u0010k\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008l\u0010\u000eR\u0011\u0010m\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008m\u0010\u001cR\u0011\u0010n\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008n\u0010\u001cR\u0011\u0010o\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008p\u0010\u001cR\u0011\u0010q\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008r\u0010\u0016R\u0011\u0010s\u001a\u00020\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008t\u0010\u0016R\u0011\u0010u\u001a\u00020\u001a\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008u\u0010\u001cR\u0011\u0010v\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008w\u0010\u000eR\u0011\u0010x\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008y\u0010\u000eR\u0011\u0010z\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008{\u0010\u000eR\u0011\u0010|\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008}\u0010\u000eR\u0011\u0010~\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u007f\u0010\u000eR\u0013\u0010\u0080\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0081\u0001\u0010\u000eR\u0013\u0010\u0082\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0082\u0001\u0010\u001cR\u0013\u0010\u0083\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0084\u0001\u0010\u000eR\u0013\u0010\u0085\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0086\u0001\u0010\u0016R\u0015\u0010\u0087\u0001\u001a\u0004\u0018\u00010\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0088\u0001\u0010\u000eR\u0013\u0010\u0089\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u008a\u0001\u0010\u001cR\u0013\u0010\u008b\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u008c\u0001\u0010\u001cR\u0013\u0010\u008d\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u008e\u0001\u0010\u000eR\u0013\u0010\u008f\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0090\u0001\u0010\u001cR\u0013\u0010\u0091\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0092\u0001\u0010\u001cR\u0013\u0010\u0093\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0094\u0001\u0010\u000eR\u0013\u0010\u0095\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0095\u0001\u0010\u001cR\u0013\u0010\u0096\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0097\u0001\u0010\u000eR\u0013\u0010\u0098\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0099\u0001\u0010\u000eR\u0013\u0010\u009a\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u009b\u0001\u0010\u001cR\u0013\u0010\u009c\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u009d\u0001\u0010\u000eR\u0013\u0010\u009e\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u009f\u0001\u0010\u000eR\u0013\u0010\u00a0\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00a1\u0001\u0010\u0016R\u0013\u0010\u00a2\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00a3\u0001\u0010\u001cR(\u0010\u00a4\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00a6\u00010\u00a5\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00a7\u0001\u0010\u00a8\u0001R\u0013\u0010\u00a9\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00a9\u0001\u0010\u001cR\u0011\u0010\u00aa\u0001\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u00ab\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u00a5\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00ac\u0001\u0010\u00a8\u0001R\u001b\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u00a5\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00ae\u0001\u0010\u00a8\u0001R\u001b\u0010\u00af\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u00a5\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00b0\u0001\u0010\u00a8\u0001R\u0013\u0010\u00b1\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00b2\u0001\u0010\u000eR\u0013\u0010\u00b3\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00b4\u0001\u0010\u000eR\u0013\u0010\u00b5\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00b6\u0001\u0010\u0016R\u0013\u0010\u00b7\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00b8\u0001\u0010\u0016R\u0013\u0010\u00b9\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00ba\u0001\u0010\u001cR\u0013\u0010\u00bb\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00bc\u0001\u0010\u000eR\u0013\u0010\u00bd\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00be\u0001\u0010\u000eR\u0013\u0010\u00bf\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00c0\u0001\u0010\u000eR\u0013\u0010\u00c1\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00c2\u0001\u0010\u000eR\u0013\u0010\u00c3\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00c4\u0001\u0010\u000eR\u0013\u0010\u00c5\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00c6\u0001\u0010\u000eR\u0013\u0010\u00c7\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00c8\u0001\u0010\u000eR\u0013\u0010\u00c9\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00ca\u0001\u0010\u000eR\u0013\u0010\u00cb\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00cc\u0001\u0010\u000eR\u0013\u0010\u00cd\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00ce\u0001\u0010\u000eR\u0013\u0010\u00cf\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00d0\u0001\u0010\u000eR\u0013\u0010\u00d1\u0001\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00d2\u0001\u0010\u000eR\u0017\u0010\u00d3\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R\u0017\u0010\u00d7\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00d8\u0001\u0010\u00d6\u0001R\u0017\u0010\u00d9\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00da\u0001\u0010\u00d6\u0001R\u0017\u0010\u00db\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00dc\u0001\u0010\u00d6\u0001R\u0017\u0010\u00dd\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00de\u0001\u0010\u00d6\u0001R\u0017\u0010\u00df\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00e0\u0001\u0010\u00d6\u0001R\u0013\u0010\u00e1\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00e2\u0001\u0010\u0016R\u0017\u0010\u00e3\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00e4\u0001\u0010\u00d6\u0001R\u0017\u0010\u00e5\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00e6\u0001\u0010\u00d6\u0001R\u0015\u0010\u00e7\u0001\u001a\u0004\u0018\u00010\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00e8\u0001\u0010\u000eR\u001d\u0010\u00e9\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00a5\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00ea\u0001\u0010\u00a8\u0001R\u0013\u0010\u00eb\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00ec\u0001\u0010\u0016R\u0017\u0010\u00ed\u0001\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00ee\u0001\u0010\u00d6\u0001R\u0013\u0010\u00ef\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00f0\u0001\u0010\u001cR\u0013\u0010\u00f3\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00f3\u0001\u0010\u001cR\u0013\u0010\u00f4\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00f4\u0001\u0010\u001cR\u0013\u0010\u00f5\u0001\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00f6\u0001\u0010\u0016R\u0013\u0010\u00f7\u0001\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u00f7\u0001\u0010\u001cR\"\u0010\u00f8\u0001\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\u0011\n\u0000\u0012\u0006\u0008\u00f9\u0001\u0010\u00fa\u0001\u001a\u0005\u0008\u00fb\u0001\u0010\u000eR!\u0010\u00fc\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00a6\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001R\u0015\u0010\u00ff\u0001\u001a\u0004\u0018\u00010\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0080\u0002\u0010\u000eR*\u0010\u0081\u0002\u001a\u0018\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00a6\u0001\u0018\u00010\u00a5\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u0082\u0002\u0010\u00a8\u0001R\u001e\u0010\u0083\u0002\u001a\u0011\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00a6\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0084\u0002\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00a5\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0085\u0002\u001a\u00020\u001a\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0085\u0002\u0010\u001cR\u0013\u0010\u0086\u0002\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0087\u0002\u0010\u0016R\u0013\u0010\u0088\u0002\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u0089\u0002\u0010\u0016R\u0013\u0010\u008a\u0002\u001a\u00020\u0014\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u008b\u0002\u0010\u0016R\u0017\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u008d\u0002\u0010\u00d6\u0001R\u0013\u0010\u008e\u0002\u001a\u00020\t\u00a2\u0006\t\n\u0000\u001a\u0005\u0008\u008f\u0002\u0010\u000eR\u0017\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u0091\u0002\u0010\u00d6\u0001R\u0017\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u00d4\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\u0008\u0093\u0002\u0010\u00d6\u0001\u00a8\u0006\u00a2\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/BagConfig;",
        "",
        "bag",
        "Lcom/apple/android/music/storeapi/model/Bag;",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/Bag;)V",
        "getBag",
        "()Lcom/apple/android/music/storeapi/model/Bag;",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "toString",
        "getToString",
        "()Ljava/lang/String;",
        "setToString",
        "(Ljava/lang/String;)V",
        "storeVersionCode",
        "getStoreVersionCode",
        "playActivityPostFrequency",
        "",
        "getPlayActivityPostFrequency",
        "()I",
        "playActivityPostURL",
        "getPlayActivityPostURL",
        "playActivityPostAllPlayStarts",
        "",
        "getPlayActivityPostAllPlayStarts",
        "()Z",
        "isExplicitOffCountryFlag",
        "isExplicitAgeVerificationRequired",
        "explicitBadgeTreatment",
        "getExplicitBadgeTreatment",
        "studentVerificationURL",
        "getStudentVerificationURL",
        "storeFrontLanguage",
        "getStoreFrontLanguage",
        "storeFrontId",
        "getStoreFrontId",
        "bookkeeperGetUrl",
        "getBookkeeperGetUrl",
        "bookkeeperGetAllUrl",
        "getBookkeeperGetAllUrl",
        "bookkeeperPutUrl",
        "getBookkeeperPutUrl",
        "bookkeeperSyncUrl",
        "getBookkeeperSyncUrl",
        "isSearchLyricsEnabled",
        "isReplayInAppWebViewEnabled",
        "containsRadioKey",
        "getContainsRadioKey",
        "radioBaseUrl",
        "getRadioBaseUrl",
        "fetchMetaDataUrl",
        "getFetchMetaDataUrl",
        "likeEventUrl",
        "getLikeEventUrl",
        "containsRadioTabHeroKey",
        "getContainsRadioTabHeroKey",
        "hlsPrefetchKeyUrl",
        "getHlsPrefetchKeyUrl",
        "hlsServerUrl",
        "getHlsServerUrl",
        "fpsCertUrl",
        "getFpsCertUrl",
        "isConnectEnabled",
        "hasConnectRestrictions",
        "getHasConnectRestrictions",
        "isReportAConcernEnabled",
        "isResourceCacheEnabled",
        "searchResultsLimit",
        "getSearchResultsLimit",
        "searchSocialResultLimit",
        "getSearchSocialResultLimit",
        "searchSuggestionsLimit",
        "getSearchSuggestionsLimit",
        "searchResultsParseCount",
        "getSearchResultsParseCount",
        "searchSuggestionsTopResultsLimit",
        "getSearchSuggestionsTopResultsLimit",
        "searchSuggestionsTermsLimit",
        "getSearchSuggestionsTermsLimit",
        "isNaturalLanguageAvailable",
        "mediaApiDefaultDomain",
        "getMediaApiDefaultDomain",
        "mediaApiListenNowDomain",
        "getMediaApiListenNowDomain",
        "mediaApiSearchDomain",
        "getMediaApiSearchDomain",
        "mediaApiSearchHintsDomain",
        "getMediaApiSearchHintsDomain",
        "mediaApiSearchLandingDomain",
        "getMediaApiSearchLandingDomain",
        "mediaApiSearchQueryDomain",
        "getMediaApiSearchQueryDomain",
        "mediaApiLibraryDomain",
        "getMediaApiLibraryDomain",
        "mediaApiCatalogDomain",
        "getMediaApiCatalogDomain",
        "mediaApiSocialDomain",
        "getMediaApiSocialDomain",
        "mediaApiRadioDomain",
        "getMediaApiRadioDomain",
        "mediaApiBrowseDomain",
        "getMediaApiBrowseDomain",
        "mediaApiIntelligentPlaylistEdit",
        "getMediaApiIntelligentPlaylistEdit",
        "mediaApiConcertsHubDomain",
        "getMediaApiConcertsHubDomain",
        "isVideoSupported",
        "isAMFEnabled",
        "AMF_HasRestrictions",
        "getAMF_HasRestrictions",
        "partialHashMatchLength",
        "getPartialHashMatchLength",
        "AMF_FriendsDiscoveryInterval",
        "getAMF_FriendsDiscoveryInterval",
        "isAMF_FriendsDiscoveryEnabled",
        "financeAppBaseUrl",
        "getFinanceAppBaseUrl",
        "receiptsUrl",
        "getReceiptsUrl",
        "invoiceReductionSrv",
        "getInvoiceReductionSrv",
        "countryCode",
        "getCountryCode",
        "timeSyncedLyricsUrl",
        "getTimeSyncedLyricsUrl",
        "staticLyricsUrl",
        "getStaticLyricsUrl",
        "isDefaultLyricsOnDisabled",
        "lyricsShareSignaturePrefix",
        "getLyricsShareSignaturePrefix",
        "lyricsShareCharLimit",
        "getLyricsShareCharLimit",
        "lyricsLargerTextDefaultSetting",
        "getLyricsLargerTextDefaultSetting",
        "lyricsTranslationsEnabledByDefault",
        "getLyricsTranslationsEnabledByDefault",
        "lyricsTransliterationsEnabledByDefault",
        "getLyricsTransliterationsEnabledByDefault",
        "offlineLyricsTTL",
        "getOfflineLyricsTTL",
        "containsAndroidCommerceUrlsKey",
        "getContainsAndroidCommerceUrlsKey",
        "consumptionOnlyMode",
        "getConsumptionOnlyMode",
        "accountFlagsUrl",
        "getAccountFlagsUrl",
        "isAppleTVAvailable",
        "unsubscribedUpsellMarketingBaseUrl",
        "getUnsubscribedUpsellMarketingBaseUrl",
        "unsubscribedUpsellMarketingUrl",
        "getUnsubscribedUpsellMarketingUrl",
        "classicalExperienceEnabled",
        "getClassicalExperienceEnabled",
        "classicalExperienceAppBundleId",
        "getClassicalExperienceAppBundleId",
        "ratingWarningTitle",
        "getRatingWarningTitle",
        "ratingWarningThreshold",
        "getRatingWarningThreshold",
        "hasSignedActions",
        "getHasSignedActions",
        "signedActions",
        "",
        "",
        "getSignedActions",
        "()Ljava/util/List;",
        "isMliEnabled",
        "mliAppName",
        "mliAllowedUrls",
        "getMliAllowedUrls",
        "mliAppDomains",
        "getMliAppDomains",
        "mliDomainsToRedirectToBrowser",
        "getMliDomainsToRedirectToBrowser",
        "mliEntryUrl",
        "getMliEntryUrl",
        "mliReviewMatchesUrl",
        "getMliReviewMatchesUrl",
        "mliReviewDays",
        "getMliReviewDays",
        "mliBannerDays",
        "getMliBannerDays",
        "mliShowInitialBanner",
        "getMliShowInitialBanner",
        "mliKBArticleLink",
        "getMliKBArticleLink",
        "directAuthorizationCodeUrl",
        "getDirectAuthorizationCodeUrl",
        "mliEntryBannerTitle",
        "getMliEntryBannerTitle",
        "mliReviewDismissTitle",
        "getMliReviewDismissTitle",
        "mliReviewDismissMessage",
        "getMliReviewDismissMessage",
        "mliReviewDismissNegativeButton",
        "getMliReviewDismissNegativeButton",
        "mliReviewDismissPositiveButton",
        "getMliReviewDismissPositiveButton",
        "mliEntrySettingsTitle",
        "getMliEntrySettingsTitle",
        "mliEntrySettingsSummary",
        "getMliEntrySettingsSummary",
        "mliReviewSettingsTitle",
        "getMliReviewSettingsTitle",
        "mliReviewSettingsSummary",
        "getMliReviewSettingsSummary",
        "mliProgressText",
        "getMliProgressText",
        "redeemOfferUrl",
        "Landroid/net/Uri;",
        "getRedeemOfferUrl",
        "()Landroid/net/Uri;",
        "verifyEligibilityUrl",
        "getVerifyEligibilityUrl",
        "updateTokenUrl",
        "getUpdateTokenUrl",
        "musicOffersUrl",
        "getMusicOffersUrl",
        "changeSkuUrl",
        "getChangeSkuUrl",
        "deviceOffers",
        "getDeviceOffers",
        "subscriptionStatusRefreshIntervalInSeconds",
        "getSubscriptionStatusRefreshIntervalInSeconds",
        "redeemCodeSrvUrl",
        "getRedeemCodeSrvUrl",
        "radioGroupingUrl",
        "getRadioGroupingUrl",
        "affiliatesProcessRedirectUrl",
        "getAffiliatesProcessRedirectUrl",
        "affiliatesWhitelistedQueryParams",
        "getAffiliatesWhitelistedQueryParams",
        "hatTokenRefreshInterval",
        "getHatTokenRefreshInterval",
        "forgottenPasswordUrl",
        "getForgottenPasswordUrl",
        "encryptedLicense",
        "getEncryptedLicense",
        "getUrlFromBagKey",
        "key",
        "isAnthemEnabled",
        "isPlaylistEditFeatureInBeta",
        "playlistEditRevisionStackMaxSize",
        "getPlaylistEditRevisionStackMaxSize",
        "isConcertsEnabled",
        "reportConcernUrl",
        "getReportConcernUrl$annotations",
        "()V",
        "getReportConcernUrl",
        "externalAppIntegrity",
        "getExternalAppIntegrity",
        "()Ljava/util/Map;",
        "storefrontHeaderSuffix",
        "getStorefrontHeaderSuffix",
        "mobileNetworkConstraints",
        "getMobileNetworkConstraints",
        "reportConcernDictionary",
        "disabledQuickActionsDictionary",
        "isMusicChannelsSubscriptionEnabled",
        "musicChannelsFetchEndOffsetInSeconds",
        "getMusicChannelsFetchEndOffsetInSeconds",
        "musicChannelsFetchStartOffsetInSeconds",
        "getMusicChannelsFetchStartOffsetInSeconds",
        "musicChannelsMaxChannelSubscriptions",
        "getMusicChannelsMaxChannelSubscriptions",
        "pushRegisterUrl",
        "getPushRegisterUrl",
        "pushEnvironment",
        "getPushEnvironment",
        "pushAllowExplicitUrl",
        "getPushAllowExplicitUrl",
        "pushMusicEnableUrl",
        "getPushMusicEnableUrl",
        "getReportConcernCategories",
        "concernTypeKey",
        "getDisabledQuickActionsDictionary",
        "isMliEnabledServerSide",
        "hasBeats1",
        "isReceiptsEnabled",
        "isInvoiceSettingsEnabled",
        "isDefaultLyricsOn",
        "isPanamaEnabledServerSide",
        "isEnhancedAudioEnabled",
        "Companion",
        "BagValueReader",
        "BagContainsKey",
        "BagUrlReader",
        "StoreApi_musicRelease"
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/BagConfig$Companion;

.field public static final DIRECT_AUTHORIZATION_CODE_URL:Ljava/lang/String; = "https://auth.itunes.apple.com/auth/v1/oauth/direct-authorization-code"


# instance fields
.field private final AMF_FriendsDiscoveryInterval:I

.field private final AMF_HasRestrictions:Z

.field private final TAG:Ljava/lang/String;

.field private final accountFlagsUrl:Ljava/lang/String;

.field private final affiliatesProcessRedirectUrl:Ljava/lang/String;

.field private final affiliatesWhitelistedQueryParams:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final transient bag:Lcom/apple/android/music/storeapi/model/Bag;

.field private final bookkeeperGetAllUrl:Ljava/lang/String;

.field private final bookkeeperGetUrl:Ljava/lang/String;

.field private final bookkeeperPutUrl:Ljava/lang/String;

.field private final bookkeeperSyncUrl:Ljava/lang/String;

.field private final changeSkuUrl:Landroid/net/Uri;

.field private final classicalExperienceAppBundleId:Ljava/lang/String;

.field private final classicalExperienceEnabled:Z

.field private final consumptionOnlyMode:Z

.field private final containsAndroidCommerceUrlsKey:Z

.field private final containsRadioKey:Z

.field private final containsRadioTabHeroKey:Z

.field private final countryCode:Ljava/lang/String;

.field private final deviceOffers:Landroid/net/Uri;

.field private final directAuthorizationCodeUrl:Ljava/lang/String;

.field private final disabledQuickActionsDictionary:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final encryptedLicense:Z

.field private final explicitBadgeTreatment:Ljava/lang/String;

.field private final externalAppIntegrity:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final fetchMetaDataUrl:Ljava/lang/String;

.field private final financeAppBaseUrl:Ljava/lang/String;

.field private final forgottenPasswordUrl:Landroid/net/Uri;

.field private final fpsCertUrl:Ljava/lang/String;

.field private final hasConnectRestrictions:Z

.field private final hasSignedActions:Z

.field private final hatTokenRefreshInterval:I

.field private final hlsPrefetchKeyUrl:Ljava/lang/String;

.field private final hlsServerUrl:Ljava/lang/String;

.field private final invoiceReductionSrv:Ljava/lang/String;

.field private final isAMFEnabled:Z

.field private final isAMF_FriendsDiscoveryEnabled:Z

.field private final isAnthemEnabled:Z

.field private final isAppleTVAvailable:Z

.field private final isConcertsEnabled:Z

.field private final isConnectEnabled:Z

.field private final isDefaultLyricsOnDisabled:Z

.field private final isExplicitAgeVerificationRequired:Z

.field private final isExplicitOffCountryFlag:Z

.field private final isMliEnabled:Z

.field private final isMusicChannelsSubscriptionEnabled:Z

.field private final isNaturalLanguageAvailable:Z

.field private final isPlaylistEditFeatureInBeta:Z

.field private final isReplayInAppWebViewEnabled:Z

.field private final isReportAConcernEnabled:Z

.field private final isResourceCacheEnabled:Z

.field private final isSearchLyricsEnabled:Z

.field private final isVideoSupported:Z

.field private final likeEventUrl:Ljava/lang/String;

.field private final lyricsLargerTextDefaultSetting:Ljava/lang/String;

.field private final lyricsShareCharLimit:I

.field private final lyricsShareSignaturePrefix:Ljava/lang/String;

.field private final lyricsTranslationsEnabledByDefault:Z

.field private final lyricsTransliterationsEnabledByDefault:Z

.field private final mediaApiBrowseDomain:Ljava/lang/String;

.field private final mediaApiCatalogDomain:Ljava/lang/String;

.field private final mediaApiConcertsHubDomain:Ljava/lang/String;

.field private final mediaApiDefaultDomain:Ljava/lang/String;

.field private final mediaApiIntelligentPlaylistEdit:Ljava/lang/String;

.field private final mediaApiLibraryDomain:Ljava/lang/String;

.field private final mediaApiListenNowDomain:Ljava/lang/String;

.field private final mediaApiRadioDomain:Ljava/lang/String;

.field private final mediaApiSearchDomain:Ljava/lang/String;

.field private final mediaApiSearchHintsDomain:Ljava/lang/String;

.field private final mediaApiSearchLandingDomain:Ljava/lang/String;

.field private final mediaApiSearchQueryDomain:Ljava/lang/String;

.field private final mediaApiSocialDomain:Ljava/lang/String;

.field private final mliAllowedUrls:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mliAppDomains:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final mliAppName:Ljava/lang/String;

.field private final mliBannerDays:I

.field private final mliDomainsToRedirectToBrowser:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mliEntryBannerTitle:Ljava/lang/String;

.field private final mliEntrySettingsSummary:Ljava/lang/String;

.field private final mliEntrySettingsTitle:Ljava/lang/String;

.field private final mliEntryUrl:Ljava/lang/String;

.field private final mliKBArticleLink:Ljava/lang/String;

.field private final mliProgressText:Ljava/lang/String;

.field private final mliReviewDays:I

.field private final mliReviewDismissMessage:Ljava/lang/String;

.field private final mliReviewDismissNegativeButton:Ljava/lang/String;

.field private final mliReviewDismissPositiveButton:Ljava/lang/String;

.field private final mliReviewDismissTitle:Ljava/lang/String;

.field private final mliReviewMatchesUrl:Ljava/lang/String;

.field private final mliReviewSettingsSummary:Ljava/lang/String;

.field private final mliReviewSettingsTitle:Ljava/lang/String;

.field private final mliShowInitialBanner:Z

.field private final mobileNetworkConstraints:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private final musicChannelsFetchEndOffsetInSeconds:I

.field private final musicChannelsFetchStartOffsetInSeconds:I

.field private final musicChannelsMaxChannelSubscriptions:I

.field private final musicOffersUrl:Landroid/net/Uri;

.field private final offlineLyricsTTL:Ljava/lang/String;

.field private final partialHashMatchLength:I

.field private final playActivityPostAllPlayStarts:Z

.field private final playActivityPostFrequency:I

.field private final playActivityPostURL:Ljava/lang/String;

.field private final playlistEditRevisionStackMaxSize:I

.field private final pushAllowExplicitUrl:Landroid/net/Uri;

.field private final pushEnvironment:Ljava/lang/String;

.field private final pushMusicEnableUrl:Landroid/net/Uri;

.field private final pushRegisterUrl:Landroid/net/Uri;

.field private final radioBaseUrl:Ljava/lang/String;

.field private final radioGroupingUrl:Landroid/net/Uri;

.field private final ratingWarningThreshold:I

.field private final ratingWarningTitle:Ljava/lang/String;

.field private final receiptsUrl:Ljava/lang/String;

.field private final redeemCodeSrvUrl:Landroid/net/Uri;

.field private final redeemOfferUrl:Landroid/net/Uri;

.field private final reportConcernDictionary:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final reportConcernUrl:Ljava/lang/String;

.field private final searchResultsLimit:I

.field private final searchResultsParseCount:I

.field private final searchSocialResultLimit:I

.field private final searchSuggestionsLimit:I

.field private final searchSuggestionsTermsLimit:I

.field private final searchSuggestionsTopResultsLimit:I

.field private final signedActions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private final staticLyricsUrl:Ljava/lang/String;

.field private final storeFrontId:Ljava/lang/String;

.field private final storeFrontLanguage:Ljava/lang/String;

.field private final storeVersionCode:Ljava/lang/String;

.field private final storefrontHeaderSuffix:Ljava/lang/String;

.field private final studentVerificationURL:Ljava/lang/String;

.field private final subscriptionStatusRefreshIntervalInSeconds:I

.field private final timeSyncedLyricsUrl:Ljava/lang/String;

.field private toString:Ljava/lang/String;

.field private final unsubscribedUpsellMarketingBaseUrl:Ljava/lang/String;

.field private final unsubscribedUpsellMarketingUrl:Ljava/lang/String;

.field private final updateTokenUrl:Landroid/net/Uri;

.field private final verifyEligibilityUrl:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/BagConfig;->Companion:Lcom/apple/android/music/storeapi/model/BagConfig$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/model/Bag;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 5
    .line 6
    const-string p1, "BagConfig"

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->TAG:Ljava/lang/String;

    .line 9
    .line 10
    const-string p1, ""

    .line 11
    .line 12
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->toString:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Llb/a;->k()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    const-string v0, "1626"

    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storeVersionCode:Ljava/lang/String;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "play-activity-feed-post-frequency"

    .line 33
    .line 34
    invoke-direct {v0, p0, v3, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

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
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playActivityPostFrequency:I

    .line 48
    .line 49
    const-string v0, "play-activity-feed-request-post-url"

    .line 50
    .line 51
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Ljava/lang/String;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playActivityPostURL:Ljava/lang/String;

    .line 58
    .line 59
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 60
    .line 61
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 62
    .line 63
    const-string v4, "play-activity-feed-post-all-play-starts"

    .line 64
    .line 65
    invoke-direct {v0, p0, v4, v3}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playActivityPostAllPlayStarts:Z

    .line 79
    .line 80
    const-string v0, "ExplicitOffAndPreferencesEnabled"

    .line 81
    .line 82
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitOffCountryFlag:Z

    .line 93
    .line 94
    const-string v0, "isExplicitContentAgeVerificationRequired"

    .line 95
    .line 96
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired:Z

    .line 107
    .line 108
    const-string v0, "ExplicitContentBadgeTreatment"

    .line 109
    .line 110
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/lang/String;

    .line 115
    .line 116
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->explicitBadgeTreatment:Ljava/lang/String;

    .line 117
    .line 118
    const-string v0, "studentVerificationUrl"

    .line 119
    .line 120
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Ljava/lang/String;

    .line 125
    .line 126
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->studentVerificationURL:Ljava/lang/String;

    .line 127
    .line 128
    const-string v0, "language-tag"

    .line 129
    .line 130
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Ljava/lang/String;

    .line 135
    .line 136
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storeFrontLanguage:Ljava/lang/String;

    .line 137
    .line 138
    const-string v0, "storeFrontId"

    .line 139
    .line 140
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Ljava/lang/String;

    .line 145
    .line 146
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storeFrontId:Ljava/lang/String;

    .line 147
    .line 148
    const-string v0, "kvs-get"

    .line 149
    .line 150
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Ljava/lang/String;

    .line 155
    .line 156
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperGetUrl:Ljava/lang/String;

    .line 157
    .line 158
    const-string v0, "kvs-getall"

    .line 159
    .line 160
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Ljava/lang/String;

    .line 165
    .line 166
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperGetAllUrl:Ljava/lang/String;

    .line 167
    .line 168
    const-string v0, "loader, kvs-put"

    .line 169
    .line 170
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    check-cast v0, Ljava/lang/String;

    .line 175
    .line 176
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperPutUrl:Ljava/lang/String;

    .line 177
    .line 178
    const-string v0, "kvs-sync.com.apple.upp"

    .line 179
    .line 180
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Ljava/lang/String;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperSyncUrl:Ljava/lang/String;

    .line 187
    .line 188
    const-string v0, "search-lyrics-enabled"

    .line 189
    .line 190
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Ljava/lang/Boolean;

    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isSearchLyricsEnabled:Z

    .line 201
    .line 202
    const-string v0, "in-app-web-view-replay"

    .line 203
    .line 204
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Ljava/lang/Boolean;

    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isReplayInAppWebViewEnabled:Z

    .line 215
    .line 216
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 217
    .line 218
    const-string v4, "radio"

    .line 219
    .line 220
    invoke-direct {v0, p0, v4, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsRadioKey:Z

    .line 228
    .line 229
    const-string v0, "radio/base-url"

    .line 230
    .line 231
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    check-cast v0, Ljava/lang/String;

    .line 236
    .line 237
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->radioBaseUrl:Ljava/lang/String;

    .line 238
    .line 239
    const-string v0, "radio/fetchMetadata-url"

    .line 240
    .line 241
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    check-cast v0, Ljava/lang/String;

    .line 246
    .line 247
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->fetchMetaDataUrl:Ljava/lang/String;

    .line 248
    .line 249
    const-string v0, "radio/like-event-url"

    .line 250
    .line 251
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    check-cast v0, Ljava/lang/String;

    .line 256
    .line 257
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->likeEventUrl:Ljava/lang/String;

    .line 258
    .line 259
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 260
    .line 261
    const-string v4, "radioTab/hero"

    .line 262
    .line 263
    invoke-direct {v0, p0, v4, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsRadioTabHeroKey:Z

    .line 271
    .line 272
    const-string v0, "enhanced-audio/hls-prefetch-skd-urls/"

    .line 273
    .line 274
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    check-cast v0, Ljava/lang/String;

    .line 279
    .line 280
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hlsPrefetchKeyUrl:Ljava/lang/String;

    .line 281
    .line 282
    const-string v0, "enhanced-audio/hls-key-server-url"

    .line 283
    .line 284
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Ljava/lang/String;

    .line 289
    .line 290
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hlsServerUrl:Ljava/lang/String;

    .line 291
    .line 292
    const-string v0, "fps-cert"

    .line 293
    .line 294
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    check-cast v0, Ljava/lang/String;

    .line 299
    .line 300
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->fpsCertUrl:Ljava/lang/String;

    .line 301
    .line 302
    const-string v0, "musicConnect2/isConnectEnabled"

    .line 303
    .line 304
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    check-cast v0, Ljava/lang/Boolean;

    .line 309
    .line 310
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isConnectEnabled:Z

    .line 315
    .line 316
    const-string v0, "musicConnect2/hasRestrictions"

    .line 317
    .line 318
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    check-cast v0, Ljava/lang/Boolean;

    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hasConnectRestrictions:Z

    .line 329
    .line 330
    const-string v0, "musicCommon/isReportAConcernEnabled"

    .line 331
    .line 332
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    check-cast v0, Ljava/lang/Boolean;

    .line 337
    .line 338
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isReportAConcernEnabled:Z

    .line 343
    .line 344
    const-string v0, "musicCommon/mediaAPIClientResourceCacheEnabled"

    .line 345
    .line 346
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    check-cast v0, Ljava/lang/Boolean;

    .line 351
    .line 352
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isResourceCacheEnabled:Z

    .line 357
    .line 358
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 359
    .line 360
    const-string v4, "musicCommon/search/resultsLimit"

    .line 361
    .line 362
    invoke-direct {v0, p0, v4, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    check-cast v0, Ljava/lang/Number;

    .line 370
    .line 371
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchResultsLimit:I

    .line 376
    .line 377
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 378
    .line 379
    const-string v4, "musicCommon/search/socialResultsLimit"

    .line 380
    .line 381
    invoke-direct {v0, p0, v4, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    check-cast v0, Ljava/lang/Number;

    .line 389
    .line 390
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 391
    .line 392
    .line 393
    move-result v0

    .line 394
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSocialResultLimit:I

    .line 395
    .line 396
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 397
    .line 398
    const-string v4, "musicCommon/search/suggestionsLimit"

    .line 399
    .line 400
    invoke-direct {v0, p0, v4, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    check-cast v0, Ljava/lang/Number;

    .line 408
    .line 409
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSuggestionsLimit:I

    .line 414
    .line 415
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 416
    .line 417
    const-string v4, "musicCommon/search/resultsSparseCount"

    .line 418
    .line 419
    invoke-direct {v0, p0, v4, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    check-cast v0, Ljava/lang/Number;

    .line 427
    .line 428
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchResultsParseCount:I

    .line 433
    .line 434
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 435
    .line 436
    const-string v4, "musicCommon/search/suggestionsTopResultsLimit"

    .line 437
    .line 438
    invoke-direct {v0, p0, v4, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    check-cast v0, Ljava/lang/Number;

    .line 446
    .line 447
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 448
    .line 449
    .line 450
    move-result v0

    .line 451
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSuggestionsTopResultsLimit:I

    .line 452
    .line 453
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 454
    .line 455
    const-string v4, "musicCommon/search/suggestionsTermsLimit"

    .line 456
    .line 457
    invoke-direct {v0, p0, v4, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    check-cast v0, Ljava/lang/Number;

    .line 465
    .line 466
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 467
    .line 468
    .line 469
    move-result v0

    .line 470
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSuggestionsTermsLimit:I

    .line 471
    .line 472
    const-string v0, "musicCommon/search/naturalLanguageAvailable"

    .line 473
    .line 474
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    check-cast v0, Ljava/lang/Boolean;

    .line 479
    .line 480
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isNaturalLanguageAvailable:Z

    .line 485
    .line 486
    const-string v0, "ampMusicAPIDomains/default"

    .line 487
    .line 488
    const/4 v4, 0x0

    .line 489
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    check-cast v0, Ljava/lang/String;

    .line 494
    .line 495
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiDefaultDomain:Ljava/lang/String;

    .line 496
    .line 497
    const-string v0, "ampMusicAPIDomains/listenNow"

    .line 498
    .line 499
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    check-cast v0, Ljava/lang/String;

    .line 504
    .line 505
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiListenNowDomain:Ljava/lang/String;

    .line 506
    .line 507
    const-string v0, "ampMusicAPIDomains/search"

    .line 508
    .line 509
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    check-cast v0, Ljava/lang/String;

    .line 514
    .line 515
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchDomain:Ljava/lang/String;

    .line 516
    .line 517
    const-string v0, "ampMusicAPIDomains/searchHints"

    .line 518
    .line 519
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    check-cast v0, Ljava/lang/String;

    .line 524
    .line 525
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchHintsDomain:Ljava/lang/String;

    .line 526
    .line 527
    const-string v0, "ampMusicAPIDomains/searchLanding"

    .line 528
    .line 529
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    check-cast v0, Ljava/lang/String;

    .line 534
    .line 535
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchLandingDomain:Ljava/lang/String;

    .line 536
    .line 537
    const-string v0, "ampMusicAPIDomains/searchQuery"

    .line 538
    .line 539
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    check-cast v0, Ljava/lang/String;

    .line 544
    .line 545
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchQueryDomain:Ljava/lang/String;

    .line 546
    .line 547
    const-string v0, "ampMusicAPIDomains/library"

    .line 548
    .line 549
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    check-cast v0, Ljava/lang/String;

    .line 554
    .line 555
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiLibraryDomain:Ljava/lang/String;

    .line 556
    .line 557
    const-string v0, "ampMusicAPIDomains/catalog"

    .line 558
    .line 559
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    check-cast v0, Ljava/lang/String;

    .line 564
    .line 565
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiCatalogDomain:Ljava/lang/String;

    .line 566
    .line 567
    const-string v0, "ampMusicAPIDomains/social"

    .line 568
    .line 569
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    check-cast v0, Ljava/lang/String;

    .line 574
    .line 575
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSocialDomain:Ljava/lang/String;

    .line 576
    .line 577
    const-string v0, "ampMusicAPIDomains/editorialContent"

    .line 578
    .line 579
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v5

    .line 583
    check-cast v5, Ljava/lang/String;

    .line 584
    .line 585
    iput-object v5, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiRadioDomain:Ljava/lang/String;

    .line 586
    .line 587
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    check-cast v0, Ljava/lang/String;

    .line 592
    .line 593
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiBrowseDomain:Ljava/lang/String;

    .line 594
    .line 595
    const-string v0, "ampMusicAPIDomains/intelligentPlaylistEdit"

    .line 596
    .line 597
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 598
    .line 599
    .line 600
    move-result-object v0

    .line 601
    check-cast v0, Ljava/lang/String;

    .line 602
    .line 603
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiIntelligentPlaylistEdit:Ljava/lang/String;

    .line 604
    .line 605
    const-string v0, "ampMusicAPIDomains/concertsHub"

    .line 606
    .line 607
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    check-cast v0, Ljava/lang/String;

    .line 612
    .line 613
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiConcertsHubDomain:Ljava/lang/String;

    .line 614
    .line 615
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 616
    .line 617
    const-string v5, "music-videos"

    .line 618
    .line 619
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isVideoSupported:Z

    .line 627
    .line 628
    const-string v0, "musicFriends/isEnabled"

    .line 629
    .line 630
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v0

    .line 634
    check-cast v0, Ljava/lang/Boolean;

    .line 635
    .line 636
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 637
    .line 638
    .line 639
    move-result v0

    .line 640
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAMFEnabled:Z

    .line 641
    .line 642
    const-string v0, "musicFriends/hasRestrictions"

    .line 643
    .line 644
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    check-cast v0, Ljava/lang/Boolean;

    .line 649
    .line 650
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 651
    .line 652
    .line 653
    move-result v0

    .line 654
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->AMF_HasRestrictions:Z

    .line 655
    .line 656
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 657
    .line 658
    const-string v5, "musicFriends/friendsDiscoveryMatchLength"

    .line 659
    .line 660
    invoke-direct {v0, p0, v5, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 661
    .line 662
    .line 663
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    check-cast v0, Ljava/lang/Number;

    .line 668
    .line 669
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 670
    .line 671
    .line 672
    move-result v0

    .line 673
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->partialHashMatchLength:I

    .line 674
    .line 675
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 676
    .line 677
    const-string v5, "musicFriends/friendsDiscoveryInterval"

    .line 678
    .line 679
    invoke-direct {v0, p0, v5, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 680
    .line 681
    .line 682
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object v0

    .line 686
    check-cast v0, Ljava/lang/Number;

    .line 687
    .line 688
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 689
    .line 690
    .line 691
    move-result v0

    .line 692
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->AMF_FriendsDiscoveryInterval:I

    .line 693
    .line 694
    const-string v0, "musicFriends/friendsDiscoveryEnabled"

    .line 695
    .line 696
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    check-cast v0, Ljava/lang/Boolean;

    .line 701
    .line 702
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAMF_FriendsDiscoveryEnabled:Z

    .line 707
    .line 708
    const-string v0, "financeApp/baseUrl"

    .line 709
    .line 710
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v0

    .line 714
    check-cast v0, Ljava/lang/String;

    .line 715
    .line 716
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->financeAppBaseUrl:Ljava/lang/String;

    .line 717
    .line 718
    const-string v0, "commerce-ui-urls/purchase-history"

    .line 719
    .line 720
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    check-cast v0, Ljava/lang/String;

    .line 725
    .line 726
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->receiptsUrl:Ljava/lang/String;

    .line 727
    .line 728
    const-string v0, "invoiceReductionSrv"

    .line 729
    .line 730
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    check-cast v0, Ljava/lang/String;

    .line 735
    .line 736
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->invoiceReductionSrv:Ljava/lang/String;

    .line 737
    .line 738
    const-string v0, "countryCode"

    .line 739
    .line 740
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    check-cast v0, Ljava/lang/String;

    .line 745
    .line 746
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->countryCode:Ljava/lang/String;

    .line 747
    .line 748
    const-string v0, "musicSubscription/timeSyncedLyrics"

    .line 749
    .line 750
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    check-cast v0, Ljava/lang/String;

    .line 755
    .line 756
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->timeSyncedLyricsUrl:Ljava/lang/String;

    .line 757
    .line 758
    const-string v0, "musicSubscription/lyrics"

    .line 759
    .line 760
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v0

    .line 764
    check-cast v0, Ljava/lang/String;

    .line 765
    .line 766
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->staticLyricsUrl:Ljava/lang/String;

    .line 767
    .line 768
    const-string v0, "musicSubscription/lyricsOnByDefaultDisabled"

    .line 769
    .line 770
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v0

    .line 774
    check-cast v0, Ljava/lang/Boolean;

    .line 775
    .line 776
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 777
    .line 778
    .line 779
    move-result v0

    .line 780
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isDefaultLyricsOnDisabled:Z

    .line 781
    .line 782
    const-string v0, "musicSubscription/lyricsSnippetShareSignaturePrefix"

    .line 783
    .line 784
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    check-cast v0, Ljava/lang/String;

    .line 789
    .line 790
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsShareSignaturePrefix:Ljava/lang/String;

    .line 791
    .line 792
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 793
    .line 794
    const-string v5, "musicSubscription/lyricsSnippetMaxCharacters"

    .line 795
    .line 796
    invoke-direct {v0, p0, v5, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 797
    .line 798
    .line 799
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    check-cast v0, Ljava/lang/Number;

    .line 804
    .line 805
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 806
    .line 807
    .line 808
    move-result v0

    .line 809
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsShareCharLimit:I

    .line 810
    .line 811
    const-string v0, "musicSubscription/lyricsFeatureDefaults/largerTextDefaultSetting"

    .line 812
    .line 813
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v0

    .line 817
    check-cast v0, Ljava/lang/String;

    .line 818
    .line 819
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsLargerTextDefaultSetting:Ljava/lang/String;

    .line 820
    .line 821
    const-string v0, "musicSubscription/lyricsFeatureDefaults/translationsEnabledByDefault"

    .line 822
    .line 823
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    check-cast v0, Ljava/lang/Boolean;

    .line 828
    .line 829
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 830
    .line 831
    .line 832
    move-result v0

    .line 833
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsTranslationsEnabledByDefault:Z

    .line 834
    .line 835
    const-string v0, "musicSubscription/lyricsFeatureDefaults/transliterationsEnabledByDefault"

    .line 836
    .line 837
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 838
    .line 839
    .line 840
    move-result-object v0

    .line 841
    check-cast v0, Ljava/lang/Boolean;

    .line 842
    .line 843
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 844
    .line 845
    .line 846
    move-result v0

    .line 847
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsTransliterationsEnabledByDefault:Z

    .line 848
    .line 849
    const-string v0, "musicSubscription/lyricsFeatureDefaults/offlineTTL"

    .line 850
    .line 851
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v0

    .line 855
    check-cast v0, Ljava/lang/String;

    .line 856
    .line 857
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->offlineLyricsTTL:Ljava/lang/String;

    .line 858
    .line 859
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 860
    .line 861
    const-string v5, "androidCommerceUrls"

    .line 862
    .line 863
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 867
    .line 868
    .line 869
    move-result v0

    .line 870
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsAndroidCommerceUrlsKey:Z

    .line 871
    .line 872
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 873
    .line 874
    const-string v5, "googlePlayConsumptionOnly"

    .line 875
    .line 876
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 880
    .line 881
    .line 882
    move-result v0

    .line 883
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->consumptionOnlyMode:Z

    .line 884
    .line 885
    const-string v0, "account-flags"

    .line 886
    .line 887
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v0

    .line 891
    check-cast v0, Ljava/lang/String;

    .line 892
    .line 893
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->accountFlagsUrl:Ljava/lang/String;

    .line 894
    .line 895
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 896
    .line 897
    const-string v5, "tv-app-enabled"

    .line 898
    .line 899
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 900
    .line 901
    .line 902
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 903
    .line 904
    .line 905
    move-result v0

    .line 906
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAppleTVAvailable:Z

    .line 907
    .line 908
    const-string v0, "marketing-item-media-api-realm-mappings/MUSIC"

    .line 909
    .line 910
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 911
    .line 912
    .line 913
    move-result-object v0

    .line 914
    check-cast v0, Ljava/lang/String;

    .line 915
    .line 916
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->unsubscribedUpsellMarketingBaseUrl:Ljava/lang/String;

    .line 917
    .line 918
    const-string v0, "marketing-item-media-api-path"

    .line 919
    .line 920
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    move-result-object v0

    .line 924
    check-cast v0, Ljava/lang/String;

    .line 925
    .line 926
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->unsubscribedUpsellMarketingUrl:Ljava/lang/String;

    .line 927
    .line 928
    const-string v0, "musicCommon/classicalExperienceLinkEnabled"

    .line 929
    .line 930
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 931
    .line 932
    .line 933
    move-result-object v0

    .line 934
    check-cast v0, Ljava/lang/Boolean;

    .line 935
    .line 936
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 937
    .line 938
    .line 939
    move-result v0

    .line 940
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->classicalExperienceEnabled:Z

    .line 941
    .line 942
    const-string v0, "musicCommon/classicalExperienceAppInfo/bundleId"

    .line 943
    .line 944
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 945
    .line 946
    .line 947
    move-result-object v0

    .line 948
    check-cast v0, Ljava/lang/String;

    .line 949
    .line 950
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->classicalExperienceAppBundleId:Ljava/lang/String;

    .line 951
    .line 952
    const-string v0, "ratingWarningTitle"

    .line 953
    .line 954
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v0

    .line 958
    check-cast v0, Ljava/lang/String;

    .line 959
    .line 960
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->ratingWarningTitle:Ljava/lang/String;

    .line 961
    .line 962
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 963
    .line 964
    const-string v5, "ratingWarningThreshold"

    .line 965
    .line 966
    invoke-direct {v0, p0, v5, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 970
    .line 971
    .line 972
    move-result-object v0

    .line 973
    check-cast v0, Ljava/lang/Number;

    .line 974
    .line 975
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 976
    .line 977
    .line 978
    move-result v0

    .line 979
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->ratingWarningThreshold:I

    .line 980
    .line 981
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;

    .line 982
    .line 983
    const-string v5, "signed-actions"

    .line 984
    .line 985
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V

    .line 986
    .line 987
    .line 988
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;->value()Z

    .line 989
    .line 990
    .line 991
    move-result v0

    .line 992
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hasSignedActions:Z

    .line 993
    .line 994
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 995
    .line 996
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 997
    .line 998
    const-string v5, "fpdi-config/signed-actions"

    .line 999
    .line 1000
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1001
    .line 1002
    .line 1003
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v0

    .line 1007
    check-cast v0, Ljava/util/List;

    .line 1008
    .line 1009
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->signedActions:Ljava/util/List;

    .line 1010
    .line 1011
    const-string v0, "musicSubscription/mli/ismliEnabled"

    .line 1012
    .line 1013
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v0

    .line 1017
    check-cast v0, Ljava/lang/Boolean;

    .line 1018
    .line 1019
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1020
    .line 1021
    .line 1022
    move-result v0

    .line 1023
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isMliEnabled:Z

    .line 1024
    .line 1025
    const-string v0, "musicSubscription/mli/mliAppName"

    .line 1026
    .line 1027
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    check-cast v0, Ljava/lang/String;

    .line 1032
    .line 1033
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliAppName:Ljava/lang/String;

    .line 1034
    .line 1035
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1036
    .line 1037
    const-string v5, "musicSubscription/mli/mliAuthDomains"

    .line 1038
    .line 1039
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1043
    .line 1044
    .line 1045
    move-result-object v0

    .line 1046
    check-cast v0, Ljava/util/List;

    .line 1047
    .line 1048
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliAllowedUrls:Ljava/util/List;

    .line 1049
    .line 1050
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1051
    .line 1052
    const-string v5, "musicSubscription/mli/mliAppDomains"

    .line 1053
    .line 1054
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1055
    .line 1056
    .line 1057
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    check-cast v0, Ljava/util/List;

    .line 1062
    .line 1063
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliAppDomains:Ljava/util/List;

    .line 1064
    .line 1065
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1066
    .line 1067
    const-string v5, "musicSubscription/mli/mliDomainsRedirectingToBrowser"

    .line 1068
    .line 1069
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1070
    .line 1071
    .line 1072
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    check-cast v0, Ljava/util/List;

    .line 1077
    .line 1078
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliDomainsToRedirectToBrowser:Ljava/util/List;

    .line 1079
    .line 1080
    const-string v0, "musicSubscription/mli/mliActionUrls/mliAction"

    .line 1081
    .line 1082
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v0

    .line 1086
    check-cast v0, Ljava/lang/String;

    .line 1087
    .line 1088
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntryUrl:Ljava/lang/String;

    .line 1089
    .line 1090
    const-string v0, "musicSubscription/mli/mliActionUrls/mliReviewAction"

    .line 1091
    .line 1092
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v0

    .line 1096
    check-cast v0, Ljava/lang/String;

    .line 1097
    .line 1098
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewMatchesUrl:Ljava/lang/String;

    .line 1099
    .line 1100
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1101
    .line 1102
    const-string v1, "musicSubscription/mli/mliReviewDurationInDays"

    .line 1103
    .line 1104
    invoke-direct {v0, p0, v1, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1105
    .line 1106
    .line 1107
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v0

    .line 1111
    check-cast v0, Ljava/lang/Number;

    .line 1112
    .line 1113
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1114
    .line 1115
    .line 1116
    move-result v0

    .line 1117
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDays:I

    .line 1118
    .line 1119
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1120
    .line 1121
    const-string v1, "musicSubscription/mli/mliInitialEntryDays"

    .line 1122
    .line 1123
    invoke-direct {v0, p0, v1, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1124
    .line 1125
    .line 1126
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v0

    .line 1130
    check-cast v0, Ljava/lang/Number;

    .line 1131
    .line 1132
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1133
    .line 1134
    .line 1135
    move-result v0

    .line 1136
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliBannerDays:I

    .line 1137
    .line 1138
    const-string v0, "musicSubscription/mli/ismliEnabledForBubbleTips"

    .line 1139
    .line 1140
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v0

    .line 1144
    check-cast v0, Ljava/lang/Boolean;

    .line 1145
    .line 1146
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1147
    .line 1148
    .line 1149
    move-result v0

    .line 1150
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliShowInitialBanner:Z

    .line 1151
    .line 1152
    const-string v0, "musicSubscription/mli/mliKBArticleLink"

    .line 1153
    .line 1154
    const-string v1, "https://support.apple.com/118249"

    .line 1155
    .line 1156
    invoke-static {p0, v0, v1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v0

    .line 1160
    check-cast v0, Ljava/lang/String;

    .line 1161
    .line 1162
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliKBArticleLink:Ljava/lang/String;

    .line 1163
    .line 1164
    const-string v0, "direct-authorization-code-url"

    .line 1165
    .line 1166
    const-string v1, "https://auth.itunes.apple.com/auth/v1/oauth/direct-authorization-code"

    .line 1167
    .line 1168
    invoke-static {p0, v0, v1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v0

    .line 1172
    check-cast v0, Ljava/lang/String;

    .line 1173
    .line 1174
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->directAuthorizationCodeUrl:Ljava/lang/String;

    .line 1175
    .line 1176
    const-string v0, "musicSubscription/mli/mliEntryBannerTitle"

    .line 1177
    .line 1178
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v0

    .line 1182
    check-cast v0, Ljava/lang/String;

    .line 1183
    .line 1184
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntryBannerTitle:Ljava/lang/String;

    .line 1185
    .line 1186
    const-string v0, "musicSubscription/mli/mliReviewDismissSubtitle"

    .line 1187
    .line 1188
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v0

    .line 1192
    check-cast v0, Ljava/lang/String;

    .line 1193
    .line 1194
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissTitle:Ljava/lang/String;

    .line 1195
    .line 1196
    const-string v0, "musicSubscription/mli/mliReviewDismissMessage"

    .line 1197
    .line 1198
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v0

    .line 1202
    check-cast v0, Ljava/lang/String;

    .line 1203
    .line 1204
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissMessage:Ljava/lang/String;

    .line 1205
    .line 1206
    const-string v0, "musicSubscription/mli/mliReviewDismissButtonLeft"

    .line 1207
    .line 1208
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v0

    .line 1212
    check-cast v0, Ljava/lang/String;

    .line 1213
    .line 1214
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissNegativeButton:Ljava/lang/String;

    .line 1215
    .line 1216
    const-string v0, "musicSubscription/mli/mliReviewDismissButtonRight"

    .line 1217
    .line 1218
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v0

    .line 1222
    check-cast v0, Ljava/lang/String;

    .line 1223
    .line 1224
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissPositiveButton:Ljava/lang/String;

    .line 1225
    .line 1226
    const-string v0, "musicSubscription/mli/mliEntryPointText"

    .line 1227
    .line 1228
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v0

    .line 1232
    check-cast v0, Ljava/lang/String;

    .line 1233
    .line 1234
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntrySettingsTitle:Ljava/lang/String;

    .line 1235
    .line 1236
    const-string v0, "musicSubscription/mli/mliEntryPointTitle"

    .line 1237
    .line 1238
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    check-cast v0, Ljava/lang/String;

    .line 1243
    .line 1244
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntrySettingsSummary:Ljava/lang/String;

    .line 1245
    .line 1246
    const-string v0, "musicSubscription/mli/mliReviewCTA"

    .line 1247
    .line 1248
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v0

    .line 1252
    check-cast v0, Ljava/lang/String;

    .line 1253
    .line 1254
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewSettingsTitle:Ljava/lang/String;

    .line 1255
    .line 1256
    const-string v0, "musicSubscription/mli/mliReviewTitle"

    .line 1257
    .line 1258
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v0

    .line 1262
    check-cast v0, Ljava/lang/String;

    .line 1263
    .line 1264
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewSettingsSummary:Ljava/lang/String;

    .line 1265
    .line 1266
    const-string v0, "musicSubscription/mli/mliProgressText"

    .line 1267
    .line 1268
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v0

    .line 1272
    check-cast v0, Ljava/lang/String;

    .line 1273
    .line 1274
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliProgressText:Ljava/lang/String;

    .line 1275
    .line 1276
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1277
    .line 1278
    const-string v1, "androidCommerceUrls/redeemOffer"

    .line 1279
    .line 1280
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1281
    .line 1282
    .line 1283
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v0

    .line 1287
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->redeemOfferUrl:Landroid/net/Uri;

    .line 1288
    .line 1289
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1290
    .line 1291
    const-string v1, "androidCommerceUrls/verifyEligibilityUrl"

    .line 1292
    .line 1293
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1294
    .line 1295
    .line 1296
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v0

    .line 1300
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->verifyEligibilityUrl:Landroid/net/Uri;

    .line 1301
    .line 1302
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1303
    .line 1304
    const-string v1, "androidCommerceUrls/updateTokenUrl"

    .line 1305
    .line 1306
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1307
    .line 1308
    .line 1309
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v0

    .line 1313
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->updateTokenUrl:Landroid/net/Uri;

    .line 1314
    .line 1315
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1316
    .line 1317
    const-string v1, "androidCommerceUrls/musicOffersUrl"

    .line 1318
    .line 1319
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1320
    .line 1321
    .line 1322
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1323
    .line 1324
    .line 1325
    move-result-object v0

    .line 1326
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicOffersUrl:Landroid/net/Uri;

    .line 1327
    .line 1328
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1329
    .line 1330
    const-string v1, "androidCommerceUrls/changeSkuUrl"

    .line 1331
    .line 1332
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1333
    .line 1334
    .line 1335
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v0

    .line 1339
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->changeSkuUrl:Landroid/net/Uri;

    .line 1340
    .line 1341
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1342
    .line 1343
    const-string v1, "deviceOffers"

    .line 1344
    .line 1345
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1346
    .line 1347
    .line 1348
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v0

    .line 1352
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->deviceOffers:Landroid/net/Uri;

    .line 1353
    .line 1354
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1355
    .line 1356
    const v1, 0x15180

    .line 1357
    .line 1358
    .line 1359
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v1

    .line 1363
    const-string v5, "subscription-status-refresh-interval-in-seconds"

    .line 1364
    .line 1365
    invoke-direct {v0, p0, v5, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1366
    .line 1367
    .line 1368
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v0

    .line 1372
    check-cast v0, Ljava/lang/Number;

    .line 1373
    .line 1374
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1375
    .line 1376
    .line 1377
    move-result v0

    .line 1378
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->subscriptionStatusRefreshIntervalInSeconds:I

    .line 1379
    .line 1380
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1381
    .line 1382
    const-string v1, "androidCommerceUrls/redeemCodeSrv"

    .line 1383
    .line 1384
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1385
    .line 1386
    .line 1387
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v0

    .line 1391
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->redeemCodeSrvUrl:Landroid/net/Uri;

    .line 1392
    .line 1393
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1394
    .line 1395
    const-string v1, "radioTab/grouping"

    .line 1396
    .line 1397
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1398
    .line 1399
    .line 1400
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v0

    .line 1404
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->radioGroupingUrl:Landroid/net/Uri;

    .line 1405
    .line 1406
    const-string v0, "processRedirectUrl/endpoint"

    .line 1407
    .line 1408
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1409
    .line 1410
    .line 1411
    move-result-object v0

    .line 1412
    check-cast v0, Ljava/lang/String;

    .line 1413
    .line 1414
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->affiliatesProcessRedirectUrl:Ljava/lang/String;

    .line 1415
    .line 1416
    const-string v0, "processRedirectUrl/whitelistedQueryParams"

    .line 1417
    .line 1418
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v0

    .line 1422
    check-cast v0, Ljava/util/List;

    .line 1423
    .line 1424
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->affiliatesWhitelistedQueryParams:Ljava/util/List;

    .line 1425
    .line 1426
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1427
    .line 1428
    const-string v1, "token-refresh-call-interval-minutes"

    .line 1429
    .line 1430
    invoke-direct {v0, p0, v1, v2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1431
    .line 1432
    .line 1433
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v0

    .line 1437
    check-cast v0, Ljava/lang/Number;

    .line 1438
    .line 1439
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1440
    .line 1441
    .line 1442
    move-result v0

    .line 1443
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hatTokenRefreshInterval:I

    .line 1444
    .line 1445
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1446
    .line 1447
    const-string v1, "forgottenPassword"

    .line 1448
    .line 1449
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1450
    .line 1451
    .line 1452
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1453
    .line 1454
    .line 1455
    move-result-object v0

    .line 1456
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->forgottenPasswordUrl:Landroid/net/Uri;

    .line 1457
    .line 1458
    const-string v0, "encrypted-license"

    .line 1459
    .line 1460
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 1461
    .line 1462
    .line 1463
    move-result-object v0

    .line 1464
    check-cast v0, Ljava/lang/Boolean;

    .line 1465
    .line 1466
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1467
    .line 1468
    .line 1469
    move-result v0

    .line 1470
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->encryptedLicense:Z

    .line 1471
    .line 1472
    const-string v0, "musicCommon/intelligence/playlistEditAvailable"

    .line 1473
    .line 1474
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v0

    .line 1478
    check-cast v0, Ljava/lang/Boolean;

    .line 1479
    .line 1480
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1481
    .line 1482
    .line 1483
    move-result v0

    .line 1484
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAnthemEnabled:Z

    .line 1485
    .line 1486
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1487
    .line 1488
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1489
    .line 1490
    const-string v2, "musicCommon/intelligence/playlistEditBeta"

    .line 1491
    .line 1492
    invoke-direct {v0, p0, v2, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1493
    .line 1494
    .line 1495
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v0

    .line 1499
    check-cast v0, Ljava/lang/Boolean;

    .line 1500
    .line 1501
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1502
    .line 1503
    .line 1504
    move-result v0

    .line 1505
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isPlaylistEditFeatureInBeta:Z

    .line 1506
    .line 1507
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1508
    .line 1509
    const/16 v1, 0x12c

    .line 1510
    .line 1511
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v1

    .line 1515
    const-string v2, "musicCommon/intelligence/playlistEditRevisionStackMaxSize"

    .line 1516
    .line 1517
    invoke-direct {v0, p0, v2, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1518
    .line 1519
    .line 1520
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1521
    .line 1522
    .line 1523
    move-result-object v0

    .line 1524
    check-cast v0, Ljava/lang/Number;

    .line 1525
    .line 1526
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1527
    .line 1528
    .line 1529
    move-result v0

    .line 1530
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playlistEditRevisionStackMaxSize:I

    .line 1531
    .line 1532
    const-string v0, "concert-tours-enabled"

    .line 1533
    .line 1534
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v0

    .line 1538
    check-cast v0, Ljava/lang/Boolean;

    .line 1539
    .line 1540
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1541
    .line 1542
    .line 1543
    move-result v0

    .line 1544
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isConcertsEnabled:Z

    .line 1545
    .line 1546
    const-string v0, "musicCommon/reportConcern/url"

    .line 1547
    .line 1548
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v0

    .line 1552
    check-cast v0, Ljava/lang/String;

    .line 1553
    .line 1554
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->reportConcernUrl:Ljava/lang/String;

    .line 1555
    .line 1556
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1557
    .line 1558
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 1559
    .line 1560
    const-string v2, "externalAppIntegrity"

    .line 1561
    .line 1562
    invoke-direct {v0, p0, v2, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1563
    .line 1564
    .line 1565
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1566
    .line 1567
    .line 1568
    move-result-object v0

    .line 1569
    check-cast v0, Ljava/util/Map;

    .line 1570
    .line 1571
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->externalAppIntegrity:Ljava/util/Map;

    .line 1572
    .line 1573
    const-string v0, "storefront-header-suffix"

    .line 1574
    .line 1575
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1576
    .line 1577
    .line 1578
    move-result-object v0

    .line 1579
    check-cast v0, Ljava/lang/String;

    .line 1580
    .line 1581
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storefrontHeaderSuffix:Ljava/lang/String;

    .line 1582
    .line 1583
    const-string v0, "mobile-network-constraints"

    .line 1584
    .line 1585
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1586
    .line 1587
    .line 1588
    move-result-object v0

    .line 1589
    check-cast v0, Ljava/util/List;

    .line 1590
    .line 1591
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mobileNetworkConstraints:Ljava/util/List;

    .line 1592
    .line 1593
    const-string v0, "musicCommon/reportConcern"

    .line 1594
    .line 1595
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1596
    .line 1597
    .line 1598
    move-result-object v0

    .line 1599
    check-cast v0, Ljava/util/Map;

    .line 1600
    .line 1601
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->reportConcernDictionary:Ljava/util/Map;

    .line 1602
    .line 1603
    const-string v0, "musicCommon/intelligence/playlistEditDisabledQuickActions"

    .line 1604
    .line 1605
    invoke-static {p0, v0, v4}, LA3/f;->b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v0

    .line 1609
    check-cast v0, Ljava/util/List;

    .line 1610
    .line 1611
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->disabledQuickActionsDictionary:Ljava/util/List;

    .line 1612
    .line 1613
    const-string v0, "music-channel-subscriptions/enabled"

    .line 1614
    .line 1615
    invoke-static {p0, v0, v3}, LI/B0;->c(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Object;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v0

    .line 1619
    check-cast v0, Ljava/lang/Boolean;

    .line 1620
    .line 1621
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1622
    .line 1623
    .line 1624
    move-result v0

    .line 1625
    iput-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isMusicChannelsSubscriptionEnabled:Z

    .line 1626
    .line 1627
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1628
    .line 1629
    const/4 v1, -0x1

    .line 1630
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v1

    .line 1634
    const-string v2, "music-channel-subscriptions/fetch-end-offset-seconds"

    .line 1635
    .line 1636
    invoke-direct {v0, p0, v2, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1637
    .line 1638
    .line 1639
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1640
    .line 1641
    .line 1642
    move-result-object v0

    .line 1643
    check-cast v0, Ljava/lang/Number;

    .line 1644
    .line 1645
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1646
    .line 1647
    .line 1648
    move-result v0

    .line 1649
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicChannelsFetchEndOffsetInSeconds:I

    .line 1650
    .line 1651
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1652
    .line 1653
    const-string v2, "music-channel-subscriptions/fetch-start-offset-seconds"

    .line 1654
    .line 1655
    invoke-direct {v0, p0, v2, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1656
    .line 1657
    .line 1658
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1659
    .line 1660
    .line 1661
    move-result-object v0

    .line 1662
    check-cast v0, Ljava/lang/Number;

    .line 1663
    .line 1664
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1665
    .line 1666
    .line 1667
    move-result v0

    .line 1668
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicChannelsFetchStartOffsetInSeconds:I

    .line 1669
    .line 1670
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 1671
    .line 1672
    const-string v2, "music-channel-subscriptions/max-channel-subscriptions"

    .line 1673
    .line 1674
    invoke-direct {v0, p0, v2, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1675
    .line 1676
    .line 1677
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 1678
    .line 1679
    .line 1680
    move-result-object v0

    .line 1681
    check-cast v0, Ljava/lang/Number;

    .line 1682
    .line 1683
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 1684
    .line 1685
    .line 1686
    move-result v0

    .line 1687
    iput v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicChannelsMaxChannelSubscriptions:I

    .line 1688
    .line 1689
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1690
    .line 1691
    const-string v1, "push-notifications/register-success"

    .line 1692
    .line 1693
    invoke-direct {v0, p0, v1, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1694
    .line 1695
    .line 1696
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1697
    .line 1698
    .line 1699
    move-result-object v0

    .line 1700
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushRegisterUrl:Landroid/net/Uri;

    .line 1701
    .line 1702
    const-string v0, "push-notifications/environment"

    .line 1703
    .line 1704
    invoke-static {p0, v0, p1}, LJ3/q;->a(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1705
    .line 1706
    .line 1707
    move-result-object p1

    .line 1708
    check-cast p1, Ljava/lang/String;

    .line 1709
    .line 1710
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushEnvironment:Ljava/lang/String;

    .line 1711
    .line 1712
    new-instance p1, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1713
    .line 1714
    const-string v0, "push-notification-allowexplicit"

    .line 1715
    .line 1716
    invoke-direct {p1, p0, v0, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1717
    .line 1718
    .line 1719
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1720
    .line 1721
    .line 1722
    move-result-object p1

    .line 1723
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushAllowExplicitUrl:Landroid/net/Uri;

    .line 1724
    .line 1725
    new-instance p1, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 1726
    .line 1727
    const-string v0, "push-notification-music-enable"

    .line 1728
    .line 1729
    invoke-direct {p1, p0, v0, v4}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 1730
    .line 1731
    .line 1732
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 1733
    .line 1734
    .line 1735
    move-result-object p1

    .line 1736
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushMusicEnableUrl:Landroid/net/Uri;

    .line 1737
    .line 1738
    return-void
.end method

.method public static synthetic getReportConcernUrl$annotations()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final getAMF_FriendsDiscoveryInterval()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->AMF_FriendsDiscoveryInterval:I

    .line 2
    .line 3
    return p0
.end method

.method public final getAMF_HasRestrictions()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->AMF_HasRestrictions:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getAccountFlagsUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->accountFlagsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAffiliatesProcessRedirectUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->affiliatesProcessRedirectUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAffiliatesWhitelistedQueryParams()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->affiliatesWhitelistedQueryParams:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBag()Lcom/apple/android/music/storeapi/model/Bag;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBookkeeperGetAllUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperGetAllUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBookkeeperGetUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperGetUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBookkeeperPutUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperPutUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBookkeeperSyncUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->bookkeeperSyncUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getChangeSkuUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->changeSkuUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getClassicalExperienceAppBundleId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->classicalExperienceAppBundleId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getClassicalExperienceEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->classicalExperienceEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getConsumptionOnlyMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->consumptionOnlyMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getContainsAndroidCommerceUrlsKey()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsAndroidCommerceUrlsKey:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getContainsRadioKey()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsRadioKey:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getContainsRadioTabHeroKey()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsRadioTabHeroKey:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getCountryCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->countryCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDeviceOffers()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->deviceOffers:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDirectAuthorizationCodeUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->directAuthorizationCodeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDisabledQuickActionsDictionary()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->disabledQuickActionsDictionary:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEncryptedLicense()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->encryptedLicense:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getExplicitBadgeTreatment()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->explicitBadgeTreatment:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExternalAppIntegrity()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->externalAppIntegrity:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFetchMetaDataUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->fetchMetaDataUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFinanceAppBaseUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->financeAppBaseUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getForgottenPasswordUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->forgottenPasswordUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFpsCertUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->fpsCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasConnectRestrictions()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hasConnectRestrictions:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHasSignedActions()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hasSignedActions:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHatTokenRefreshInterval()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hatTokenRefreshInterval:I

    .line 2
    .line 3
    return p0
.end method

.method public final getHlsPrefetchKeyUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hlsPrefetchKeyUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHlsServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hlsServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInvoiceReductionSrv()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->invoiceReductionSrv:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLikeEventUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->likeEventUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLyricsLargerTextDefaultSetting()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsLargerTextDefaultSetting:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLyricsShareCharLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsShareCharLimit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getLyricsShareSignaturePrefix()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsShareSignaturePrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLyricsTranslationsEnabledByDefault()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsTranslationsEnabledByDefault:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLyricsTransliterationsEnabledByDefault()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->lyricsTransliterationsEnabledByDefault:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getMediaApiBrowseDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiBrowseDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiCatalogDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiCatalogDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiConcertsHubDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiConcertsHubDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiDefaultDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiDefaultDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiIntelligentPlaylistEdit()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiIntelligentPlaylistEdit:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiLibraryDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiLibraryDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiListenNowDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiListenNowDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiRadioDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiRadioDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiSearchDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiSearchHintsDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchHintsDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiSearchLandingDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchLandingDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiSearchQueryDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSearchQueryDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiSocialDomain()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mediaApiSocialDomain:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliAllowedUrls()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliAllowedUrls:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliAppDomains()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliAppDomains:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliBannerDays()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliBannerDays:I

    .line 2
    .line 3
    return p0
.end method

.method public final getMliDomainsToRedirectToBrowser()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliDomainsToRedirectToBrowser:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliEntryBannerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntryBannerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliEntrySettingsSummary()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntrySettingsSummary:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliEntrySettingsTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntrySettingsTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliEntryUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliEntryUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliKBArticleLink()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliKBArticleLink:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliProgressText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliProgressText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewDays()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDays:I

    .line 2
    .line 3
    return p0
.end method

.method public final getMliReviewDismissMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewDismissNegativeButton()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissNegativeButton:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewDismissPositiveButton()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissPositiveButton:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewDismissTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewDismissTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewMatchesUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewMatchesUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewSettingsSummary()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewSettingsSummary:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliReviewSettingsTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliReviewSettingsTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMliShowInitialBanner()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mliShowInitialBanner:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getMobileNetworkConstraints()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->mobileNetworkConstraints:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusicChannelsFetchEndOffsetInSeconds()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicChannelsFetchEndOffsetInSeconds:I

    .line 2
    .line 3
    return p0
.end method

.method public final getMusicChannelsFetchStartOffsetInSeconds()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicChannelsFetchStartOffsetInSeconds:I

    .line 2
    .line 3
    return p0
.end method

.method public final getMusicChannelsMaxChannelSubscriptions()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicChannelsMaxChannelSubscriptions:I

    .line 2
    .line 3
    return p0
.end method

.method public final getMusicOffersUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->musicOffersUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfflineLyricsTTL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->offlineLyricsTTL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPartialHashMatchLength()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->partialHashMatchLength:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPlayActivityPostAllPlayStarts()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playActivityPostAllPlayStarts:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getPlayActivityPostFrequency()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playActivityPostFrequency:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPlayActivityPostURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playActivityPostURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylistEditRevisionStackMaxSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->playlistEditRevisionStackMaxSize:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPushAllowExplicitUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushAllowExplicitUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPushEnvironment()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushEnvironment:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPushMusicEnableUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushMusicEnableUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPushRegisterUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->pushRegisterUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRadioBaseUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->radioBaseUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRadioGroupingUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->radioGroupingUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRatingWarningThreshold()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->ratingWarningThreshold:I

    .line 2
    .line 3
    return p0
.end method

.method public final getRatingWarningTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->ratingWarningTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReceiptsUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->receiptsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRedeemCodeSrvUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->redeemCodeSrvUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRedeemOfferUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->redeemOfferUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReportConcernCategories(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string v0, "concernTypeKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->reportConcernDictionary:Ljava/util/Map;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object p0, v0

    .line 17
    :goto_0
    instance-of p1, p0, Ljava/util/List;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    check-cast p0, Ljava/util/List;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    return-object v0
.end method

.method public final getReportConcernUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->reportConcernUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchResultsLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchResultsLimit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSearchResultsParseCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchResultsParseCount:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSearchSocialResultLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSocialResultLimit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSearchSuggestionsLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSuggestionsLimit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSearchSuggestionsTermsLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSuggestionsTermsLimit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSearchSuggestionsTopResultsLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->searchSuggestionsTopResultsLimit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSignedActions()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->signedActions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStaticLyricsUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->staticLyricsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreFrontId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storeFrontId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreFrontLanguage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storeFrontLanguage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreVersionCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storeVersionCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStorefrontHeaderSuffix()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->storefrontHeaderSuffix:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStudentVerificationURL()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->studentVerificationURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionStatusRefreshIntervalInSeconds()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->subscriptionStatusRefreshIntervalInSeconds:I

    .line 2
    .line 3
    return p0
.end method

.method public final getTimeSyncedLyricsUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->timeSyncedLyricsUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getToString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->toString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUnsubscribedUpsellMarketingBaseUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->unsubscribedUpsellMarketingBaseUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUnsubscribedUpsellMarketingUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->unsubscribedUpsellMarketingUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUpdateTokenUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->updateTokenUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrlFromBagKey(Ljava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;->value()Landroid/net/Uri;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final getVerifyEligibilityUrl()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->verifyEligibilityUrl:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasBeats1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsRadioKey:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsRadioTabHeroKey:Z

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final isAMFEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAMFEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAMF_FriendsDiscoveryEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAMF_FriendsDiscoveryEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAnthemEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAnthemEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAppleTVAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isAppleTVAvailable:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isConcertsEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isConcertsEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isConnectEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isConnectEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isDefaultLyricsOn()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isDefaultLyricsOnDisabled:Z

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method

.method public final isDefaultLyricsOnDisabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isDefaultLyricsOnDisabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isEnhancedAudioEnabled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hlsServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->hlsPrefetchKeyUrl:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-lez p0, :cond_1

    .line 17
    .line 18
    :goto_0
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final isExplicitAgeVerificationRequired()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isExplicitOffCountryFlag()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitOffCountryFlag:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isInvoiceSettingsEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->invoiceReductionSrv:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final isMliEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isMliEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isMliEnabledServerSide()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isMliEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isMusicChannelsSubscriptionEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isMusicChannelsSubscriptionEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isNaturalLanguageAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isNaturalLanguageAvailable:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPanamaEnabledServerSide()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->containsAndroidCommerceUrlsKey:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isPlaylistEditFeatureInBeta()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isPlaylistEditFeatureInBeta:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isReceiptsEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->receiptsUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final isReplayInAppWebViewEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isReplayInAppWebViewEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isReportAConcernEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isReportAConcernEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isResourceCacheEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isResourceCacheEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSearchLyricsEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isSearchLyricsEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isVideoSupported()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->isVideoSupported:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setToString(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/BagConfig;->toString:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
