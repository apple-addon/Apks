package com.apple.android.music.commerce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 þ\u00012\u00020\u0001:\u0002ÿ\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010 \u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0019J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u000f2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010+J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010+J\u000f\u00106\u001a\u00020\bH\u0014¢\u0006\u0004\b6\u0010+J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u0010+J\u0017\u00108\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000b¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000b¢\u0006\u0004\b?\u0010=J\u0019\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b@\u00109J1\u0010D\u001a\u00020\b2\"\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H2\u0006\u0010F\u001a\u00020\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bL\u0010\u0019J\u0015\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u001d¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u001d¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u001d¢\u0006\u0004\bS\u0010OJ!\u0010V\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001d2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bV\u0010WJ\u001b\u0010Z\u001a\u00020\b2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\b0X¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\\\u0010]J&\u0010`\u001a\u00020\b2\u0014\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\b0^H\u0082@¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u00020\b2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bc\u0010\u0019J\u001c\u0010e\u001a\u0004\u0018\u00010d2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0082@¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\bH\u0002¢\u0006\u0004\bg\u0010+R$\u0010h\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010\u000eR$\u0010U\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010\u0019R\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u000f0q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR!\u0010w\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030v0q8\u0006¢\u0006\f\n\u0004\bw\u0010s\u001a\u0004\bx\u0010uR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001d0q8\u0006¢\u0006\f\n\u0004\by\u0010s\u001a\u0004\bz\u0010uR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR5\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R5\u0010\u0082\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010mR9\u0010\u0084\u0001\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010Aj\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u0001`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0081\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010mR\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010mR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010mR\u001a\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010mR3\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0081\u0001R%\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010mR\u0017\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0086\u0001R0\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u0099\u0001\u001a\u00020\u001d8\u0014X\u0094D¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0086\u0001\u001a\u0005\b\u0099\u0001\u0010QR+\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R(\u0010§\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010i\u001a\u0005\b¨\u0001\u0010k\"\u0005\b©\u0001\u0010\u000eR,\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R&\u0010±\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010m\u001a\u0005\b²\u0001\u0010o\"\u0005\b³\u0001\u0010\u0019R'\u0010´\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b´\u0001\u0010\u0086\u0001\u001a\u0005\b´\u0001\u0010Q\"\u0005\bµ\u0001\u0010OR'\u0010¶\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010\u0086\u0001\u001a\u0005\b¶\u0001\u0010Q\"\u0005\b·\u0001\u0010OR'\u0010¸\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010\u0086\u0001\u001a\u0005\b¸\u0001\u0010Q\"\u0005\b¹\u0001\u0010OR'\u0010º\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010\u0086\u0001\u001a\u0005\bº\u0001\u0010Q\"\u0005\b»\u0001\u0010OR,\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R(\u0010Ã\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010m\u001a\u0005\bÄ\u0001\u0010o\"\u0005\bÅ\u0001\u0010\u0019R(\u0010Æ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010m\u001a\u0005\bÇ\u0001\u0010o\"\u0005\bÈ\u0001\u0010\u0019R)\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b-\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R&\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0010\u0010m\u001a\u0005\bÎ\u0001\u0010o\"\u0005\bÏ\u0001\u0010\u0019R(\u0010Ð\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010m\u001a\u0005\bÑ\u0001\u0010o\"\u0005\bÒ\u0001\u0010\u0019R'\u0010Ó\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÓ\u0001\u0010\u0086\u0001\u001a\u0005\bÓ\u0001\u0010Q\"\u0005\bÔ\u0001\u0010OR(\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010m\u001a\u0005\bÖ\u0001\u0010o\"\u0005\b×\u0001\u0010\u0019R(\u0010Ø\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010m\u001a\u0005\bÙ\u0001\u0010o\"\u0005\bÚ\u0001\u0010\u0019R(\u0010Û\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010m\u001a\u0005\bÜ\u0001\u0010o\"\u0005\bÝ\u0001\u0010\u0019R(\u0010Þ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÞ\u0001\u0010m\u001a\u0005\bß\u0001\u0010o\"\u0005\bà\u0001\u0010\u0019R(\u0010á\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bá\u0001\u0010m\u001a\u0005\bâ\u0001\u0010o\"\u0005\bã\u0001\u0010\u0019R,\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R,\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R2\u0010ò\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\u0015\n\u0005\bò\u0001\u0010i\u001a\u0005\bó\u0001\u0010k\"\u0005\bô\u0001\u0010\u000eR'\u0010õ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bõ\u0001\u0010\u0086\u0001\u001a\u0005\bõ\u0001\u0010Q\"\u0005\bö\u0001\u0010OR\u001a\u0010÷\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b÷\u0001\u0010mR(\u0010ø\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bø\u0001\u0010m\u001a\u0005\bù\u0001\u0010o\"\u0005\bú\u0001\u0010\u0019R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001¨\u0006\u0080\u0002"}, d2 = {"Lcom/apple/android/music/commerce/WebViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/content/Context;", "context", "", "createWebView", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "extras", "populateParamsFromBundle", "(Landroid/os/Bundle;)V", "", "url", "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;", "listener", "initITunes", "(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V", "updateITunesListener", "(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V", "phoneNumber", "setCarrierBundlePhoneNumber", "(Ljava/lang/String;)V", "Landroidx/fragment/app/o;", "fragment", "carrierCallback", "", "isDeeplink", "isInternalLink", "checkCarrierStatus", "(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V", "adamId", "callback", "getStorePlatformData", "(Ljava/lang/String;Ljava/lang/String;)V", "js", "postJs", "bundle", "makeHttpRequest", "doRequestAfterInitData", "()V", "Lcom/apple/android/music/storeapi/model/Bag;", "bag", "getUrlFromParams", "(Lcom/apple/android/music/storeapi/model/Bag;)Ljava/lang/String;", "requestUrl", "Ltb/c$a;", "getRequest", "(Ljava/lang/String;)Ltb/c$a;", "onPageClosed", "clear", "onCleared", "startListeningForSMS", "getCreateButtonForUrl", "(Ljava/lang/String;)Landroid/os/Bundle;", "originalUrl", "createBtn", "mapOriginalUrlToCreateBtn", "(Ljava/lang/String;Landroid/os/Bundle;)V", "removeBtn", "mapOriginalUrlToRemoveBtn", "getRemoveButtonForUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "cookies", "setCookies", "(Ljava/util/HashMap;)V", "updateWithITunesProtocolString", "protocolString", "", "getCookies", "(ZLjava/lang/String;)Ljava/util/Map;", "subscriptionOffersString", "setSubscriptionOffersString", "update", "updateButtonsOnPageFinished", "(Z)V", "shouldUpdateButtonsOnPageFinished", "()Z", "isNativeBuyFlow", "setIsNativeBuyFlow", "forceCheck", "subscriptionCheckCallback", "checkSubscriptionStatus", "(ZLjava/lang/String;)V", "Lkotlin/Function0;", "onSignOut", "signOut", "(Loi/a;)V", "getJSParameter", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "onTokenReceived", "createIntegrityToken", "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "integrityToken", "initiateRequest", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "createMainRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "releaseWebView", "waitForLatestSubStatusToCloseBundle", "Landroid/os/Bundle;", "getWaitForLatestSubStatusToCloseBundle", "()Landroid/os/Bundle;", "setWaitForLatestSubStatusToCloseBundle", "Ljava/lang/String;", "getSubscriptionCheckCallback", "()Ljava/lang/String;", "setSubscriptionCheckCallback", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "postJsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPostJsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/common/T0;", "urlRequestLiveData", "getUrlRequestLiveData", "loaderLiveData", "getLoaderLiveData", "Landroidx/lifecycle/H;", "cipEligibleLiveResult", "Landroidx/lifecycle/H;", "getCipEligibleLiveResult", "()Landroidx/lifecycle/H;", "originalUrlToRemoveBtn", "Ljava/util/HashMap;", "originalUrlToCreateBtn", "bagKey", "params", "updateJSButtons", "Z", "Lcom/apple/android/music/commerce/jsinterface/ITunes;", "iTunes", "Lcom/apple/android/music/commerce/jsinterface/ITunes;", "getITunes", "()Lcom/apple/android/music/commerce/jsinterface/ITunes;", "setITunes", "(Lcom/apple/android/music/commerce/jsinterface/ITunes;)V", "playItemStorePlatformData", "currentTab", "storeLocString", "Ljava/util/Map;", "pageContext", "LG7/e;", "value", "webView", "LG7/e;", "getWebView", "()LG7/e;", "isIntegrityVerificationNeeded", "targetFragment", "Landroidx/fragment/app/o;", "getTargetFragment", "()Landroidx/fragment/app/o;", "setTargetFragment", "(Landroidx/fragment/app/o;)V", "", "requestCode", "I", "getRequestCode", "()I", "setRequestCode", "(I)V", "httpRequestResumeBundle", "getHttpRequestResumeBundle", "setHttpRequestResumeBundle", "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "currentUpButton", "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "getCurrentUpButton", "()Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "setCurrentUpButton", "(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V", "currentlyLoadedUrl", "getCurrentlyLoadedUrl", "setCurrentlyLoadedUrl", "isPurchaseWasInProcess", "setPurchaseWasInProcess", "isCarrierLinked", "setCarrierLinked", "isCarrierDoubled", "setCarrierDoubled", "isCarrierDoubledExternal", "setCarrierDoubledExternal", "Lcom/apple/android/music/utils/y$c;", "carrierStatus", "Lcom/apple/android/music/utils/y$c;", "getCarrierStatus", "()Lcom/apple/android/music/utils/y$c;", "setCarrierStatus", "(Lcom/apple/android/music/utils/y$c;)V", "externalUrl", "getExternalUrl", "setExternalUrl", "reason", "getReason", "setReason", "Lcom/apple/android/music/storeapi/model/Bag;", "getBag", "()Lcom/apple/android/music/storeapi/model/Bag;", "setBag", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "getUrl", "setUrl", "pageType", "getPageType", "setPageType", "isSubscriptionWasSuccess", "setSubscriptionWasSuccess", "userName", "getUserName", "setUserName", "password", "getPassword", "setPassword", "authenticationCallback", "getAuthenticationCallback", "setAuthenticationCallback", "buyCallback", "getBuyCallback", "setBuyCallback", "buyParams", "getBuyParams", "setBuyParams", "Lcom/apple/android/music/model/subscription/MusicStatus;", "musicStatus", "Lcom/apple/android/music/model/subscription/MusicStatus;", "getMusicStatus", "()Lcom/apple/android/music/model/subscription/MusicStatus;", "setMusicStatus", "(Lcom/apple/android/music/model/subscription/MusicStatus;)V", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "subscriptionStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "setSubscriptionStatus", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V", "toolbarBundle", "getToolbarBundle", "setToolbarBundle", "isAccountCreated", "setAccountCreated", "referrerPackage", "cipAccountType", "getCipAccountType", "setCipAccountType", "Lcom/apple/android/music/utils/y;", "carrierHandler", "Lcom/apple/android/music/utils/y;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class WebViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.commerce.WebViewModel.a Companion = null;
    private static final java.lang.String TAG = "WebViewModel";
    private static com.apple.android.music.commerce.jsinterface.ITunes.CarrierWrapper carrierWrapper;
    private java.lang.String authenticationCallback;
    private com.apple.android.music.storeapi.model.Bag bag;
    private java.lang.String bagKey;
    private java.lang.String buyCallback;
    private java.lang.String buyParams;
    private com.apple.android.music.utils.C4184y carrierHandler;
    private com.apple.android.music.utils.C4184y.c carrierStatus;
    private java.lang.String cipAccountType;
    private final androidx.lifecycle.H<java.lang.String> cipEligibleLiveResult;
    private java.util.HashMap<java.lang.String, java.lang.String> cookies;
    private java.lang.String currentTab;
    private com.apple.android.music.commerce.jsinterface.ITunes.JSButtons currentUpButton;
    private java.lang.String currentlyLoadedUrl;
    private java.lang.String externalUrl;
    private android.os.Bundle httpRequestResumeBundle;
    private com.apple.android.music.commerce.jsinterface.ITunes iTunes;
    private boolean isAccountCreated;
    private boolean isCarrierDoubled;
    private boolean isCarrierDoubledExternal;
    private boolean isCarrierLinked;
    private final boolean isIntegrityVerificationNeeded;
    private boolean isNativeBuyFlow;
    private boolean isPurchaseWasInProcess;
    private boolean isSubscriptionWasSuccess;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> loaderLiveData;
    private com.apple.android.music.model.subscription.MusicStatus musicStatus;
    private java.lang.String originalUrl;
    private java.util.HashMap<java.lang.String, android.os.Bundle> originalUrlToCreateBtn;
    private java.util.HashMap<java.lang.String, android.os.Bundle> originalUrlToRemoveBtn;
    private java.lang.String pageContext;
    private java.lang.String pageType;
    private java.util.HashMap<java.lang.String, java.lang.String> params;
    private java.lang.String password;
    private java.lang.String playItemStorePlatformData;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> postJsLiveData;
    private java.lang.String reason;
    public java.lang.String referrerPackage;
    private int requestCode;
    private java.util.Map<java.lang.String, java.lang.String> storeLocString;
    private java.lang.String subscriptionCheckCallback;
    private java.lang.String subscriptionOffersString;
    private com.apple.android.music.storeapi.model.responses.SubscriptionStatus subscriptionStatus;
    private androidx.fragment.app.ComponentCallbacksC2867o targetFragment;
    private android.os.Bundle toolbarBundle;
    private boolean updateJSButtons;
    private java.lang.String url;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.common.T0<?>> urlRequestLiveData;
    private java.lang.String userName;
    private android.os.Bundle waitForLatestSubStatusToCloseBundle;
    private G7.e webView;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$checkCarrierStatus$1", f = "WebViewModel.kt", l = {230}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f39905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f39907f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39908a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f39909b;

            public a(com.apple.android.music.commerce.WebViewModel r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f39908a = r1
                    r0.f39909b = r2
                    return
            }

            public final void a(com.apple.android.music.utils.C4184y.c r8, java.lang.String r9, boolean r10, java.lang.String r11, java.lang.String r12) {
                    r7 = this;
                    com.apple.android.music.commerce.WebViewModel r0 = r7.f39908a
                    r0.setCarrierStatus(r8)
                    com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                    java.util.Objects.toString(r8)
                    com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper r1 = com.apple.android.music.commerce.WebViewModel.access$getCarrierWrapper$cp()
                    if (r8 == 0) goto L1b
                    java.lang.String r8 = r8.name()
                L15:
                    r2 = r8
                    r3 = r9
                    r4 = r10
                    r5 = r11
                    r6 = r12
                    goto L1d
                L1b:
                    r8 = 0
                    goto L15
                L1d:
                    java.lang.String r8 = com.apple.android.music.commerce.jsinterface.ITunes.getCarrierResponseWrapped(r1, r2, r3, r4, r5, r6)
                    java.lang.String r7 = r7.f39909b
                    if (r7 == 0) goto L32
                    java.lang.String r9 = "javascript:"
                    java.lang.String r10 = "('"
                    java.lang.String r11 = "');"
                    java.lang.String r7 = J3.C1344j.e(r9, r7, r10, r8, r11)
                    r0.postJs(r7)
                L32:
                    return
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0474b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39910a;

            public C0474b(com.apple.android.music.commerce.WebViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39910a = r1
                    return
            }

            public final void a(java.lang.String r3) {
                    r2 = this;
                    if (r3 != 0) goto L4
                    java.lang.String r3 = ""
                L4:
                    com.apple.android.music.commerce.WebViewModel r2 = r2.f39910a
                    com.apple.android.music.commerce.jsinterface.ITunes r0 = r2.getITunes()
                    if (r0 == 0) goto L15
                    com.apple.android.music.commerce.jsinterface.helper.Telephony r0 = r0.getTelephony()
                    if (r0 == 0) goto L15
                    r0.setPhoneNumber(r3)
                L15:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "javascript:Android.carrierPhoneNumberRequestFinished('"
                    r0.<init>(r1)
                    r0.append(r3)
                    java.lang.String r3 = "');"
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    r2.postJs(r3)
                    return
            }

            public final void b(java.lang.String r3) {
                    r2 = this;
                    if (r3 != 0) goto L4
                    java.lang.String r3 = ""
                L4:
                    java.lang.String r0 = "javascript:Android.carrierSMSListenerFinished('"
                    java.lang.String r1 = "');"
                    java.lang.String r3 = F9.j.c(r0, r3, r1)
                    com.apple.android.music.commerce.WebViewModel r2 = r2.f39910a
                    r2.postJs(r3)
                    return
            }
        }

        public b(java.lang.String r1, com.apple.android.music.commerce.WebViewModel r2, boolean r3, boolean r4, androidx.fragment.app.ComponentCallbacksC2867o r5, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.b> r6) {
                r0 = this;
                r0.f39903b = r1
                r0.f39904c = r2
                r0.f39905d = r3
                r0.f39906e = r4
                r0.f39907f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.commerce.WebViewModel$b r0 = new com.apple.android.music.commerce.WebViewModel$b
                boolean r4 = r7.f39906e
                androidx.fragment.app.o r5 = r7.f39907f
                java.lang.String r1 = r7.f39903b
                com.apple.android.music.commerce.WebViewModel r2 = r7.f39904c
                boolean r3 = r7.f39905d
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$b r0 = (com.apple.android.music.commerce.WebViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f39902a
                r2 = 3
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L17
                if (r1 != r4) goto Lf
                p020ai.r.b(r10)
                goto L25
            Lf:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L17:
                p020ai.r.b(r10)
                Qb.a r10 = Qb.a.f15781a
                r9.f39902a = r4
                java.lang.Object r10 = Qb.a.d(r10, r3, r9, r2)
                if (r10 != r0) goto L25
                return r0
            L25:
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r10 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r10
                com.apple.android.music.commerce.WebViewModel r0 = r9.f39904c
                java.lang.String r1 = "javascript:"
                java.lang.String r4 = r9.f39903b
                if (r10 == 0) goto L13c
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r10.toString()
                if (r4 == 0) goto L64
                com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper r5 = new com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper
                com.apple.android.music.commerce.jsinterface.ITunes$SubscriptionWrapper r10 = com.apple.android.music.commerce.jsinterface.ITunes.getSubscriptionWrapper(r10)
                r5.<init>(r10)
                com.apple.android.music.commerce.WebViewModel.access$setCarrierWrapper$cp(r5)
                com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper r10 = com.apple.android.music.commerce.WebViewModel.access$getCarrierWrapper$cp()
                if (r10 == 0) goto L4c
                r10.setFinal(r3)
            L4c:
                com.google.gson.Gson r10 = new com.google.gson.Gson
                r10.<init>()
                com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper r5 = com.apple.android.music.commerce.WebViewModel.access$getCarrierWrapper$cp()
                java.lang.String r10 = r10.toJson(r5)
                java.lang.String r5 = "('"
                java.lang.String r6 = "');"
                java.lang.String r10 = J3.C1344j.e(r1, r4, r5, r10, r6)
                r0.postJs(r10)
            L64:
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                com.apple.android.music.utils.y r10 = new com.apple.android.music.utils.y
                com.apple.android.music.commerce.WebViewModel$b$a r1 = new com.apple.android.music.commerce.WebViewModel$b$a
                r1.<init>(r0, r4)
                com.apple.android.music.commerce.WebViewModel$b$b r4 = new com.apple.android.music.commerce.WebViewModel$b$b
                r4.<init>(r0)
                androidx.fragment.app.o r5 = r9.f39907f
                r10.<init>(r5, r1, r4)
                com.apple.android.music.commerce.WebViewModel.access$setCarrierHandler$p(r0, r10)
                com.apple.android.music.utils.y r10 = com.apple.android.music.commerce.WebViewModel.access$getCarrierHandler$p(r0)
                if (r10 == 0) goto L155
                boolean r0 = r9.f39905d
                r10.f51469g = r0
                com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = p202ja.a1.c()
                com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r4 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNDEFINED
                if (r1 != r4) goto L126
                android.content.Context r1 = r10.f51466d
                java.lang.String r4 = com.apple.android.music.utils.C4184y.d.a(r1)
                java.lang.String r5 = "substring(...)"
                r6 = 0
                if (r4 == 0) goto La7
                java.lang.String r4 = com.apple.android.music.utils.C4184y.d.a(r1)
                kotlin.jvm.internal.l.d(r4)
                java.lang.String r3 = r4.substring(r3, r2)
                kotlin.jvm.internal.l.f(r3, r5)
                goto La8
            La7:
                r3 = r6
            La8:
                java.lang.String r4 = com.apple.android.music.utils.C4184y.d.a(r1)
                if (r4 == 0) goto Lbd
                java.lang.String r4 = com.apple.android.music.utils.C4184y.d.a(r1)
                kotlin.jvm.internal.l.d(r4)
                java.lang.String r2 = r4.substring(r2)
                kotlin.jvm.internal.l.f(r2, r5)
                goto Lbe
            Lbd:
                r2 = r6
            Lbe:
                com.apple.android.music.utils.C r4 = new com.apple.android.music.utils.C
                r4.<init>(r10)
                com.apple.android.music.commerce.WebViewModel$b$b r10 = r10.f51465c
                if (r10 == 0) goto Lce
                com.apple.android.music.commerce.WebViewModel r5 = r10.f39910a
                java.lang.String r7 = "javascript:Android.carrierCheckRequestStarted();"
                r5.postJs(r7)
            Lce:
                P8.a r5 = p242la.C5335f0.z()
                com.apple.android.music.foothill.impl.d r5 = r5.a()
                java.lang.String r5 = r5.a()
                com.apple.android.music.utils.C4184y.d.b(r1)
                android.telephony.TelephonyManager r7 = com.apple.android.music.utils.C4184y.d.b(r1)
                int r7 = r7.getSimState()
                r8 = 5
                if (r7 != r8) goto Lf3
                com.apple.android.music.utils.C4184y.d.b(r1)
                android.telephony.TelephonyManager r1 = com.apple.android.music.utils.C4184y.d.b(r1)
                java.lang.String r6 = r1.getSimOperatorName()
            Lf3:
                java.lang.String r1 = "guid"
                kotlin.jvm.internal.l.g(r5, r1)
                H7.a r1 = new H7.a
                r1.<init>(r3, r2, r5, r6)
                Mh.a r2 = new Mh.a
                r2.<init>(r1)
                zh.l r1 = p502yh.a.a()
                Mh.m r1 = r2.i(r1)
                com.apple.android.music.utils.z r2 = new com.apple.android.music.utils.z
                boolean r9 = r9.f39906e
                r2.<init>(r0, r9, r4, r10)
                com.apple.android.music.common.D0 r9 = new com.apple.android.music.common.D0
                r9.<init>()
                I3.x r10 = new I3.x
                r0 = 6
                r10.<init>(r4, r0)
                r9.f40435a = r10
                com.apple.android.music.common.D0$a r9 = r9.a()
                r1.j(r2, r9)
                goto L155
            L126:
                Qj.y0 r9 = p202ja.a1.f60657H
                java.lang.Object r9 = r9.getValue()
                O2.e r9 = (O2.e) r9
                if (r9 == 0) goto L138
                O2.e$a<java.lang.String> r0 = p202ja.a1.f60660b
                java.lang.Object r9 = r9.c(r0)
                java.lang.String r9 = (java.lang.String) r9
            L138:
                r10.b()
                goto L155
            L13c:
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                if (r4 == 0) goto L155
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>(r1)
                r9.append(r4)
                java.lang.String r10 = "(null);"
                r9.append(r10)
                java.lang.String r9 = r9.toString()
                r0.postJs(r9)
            L155:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$checkSubscriptionStatus$1", f = "WebViewModel.kt", l = {700}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39912b;

        public c(boolean r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.c> r2) {
                r0 = this;
                r0.f39912b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.WebViewModel$c r1 = new com.apple.android.music.commerce.WebViewModel$c
                boolean r0 = r0.f39912b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$c r0 = (com.apple.android.music.commerce.WebViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39911a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L26
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qb.a r4 = Qb.a.f15781a
                r3.f39911a = r2
                boolean r1 = r3.f39912b
                r2 = 2
                java.lang.Object r3 = Qb.a.d(r4, r1, r3, r2)
                if (r3 != r0) goto L26
                return r0
            L26:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel", f = "WebViewModel.kt", l = {492}, m = "createIntegrityToken")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p308oi.l f39913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39916d;

        public d(com.apple.android.music.commerce.WebViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.d> r2) {
                r0 = this;
                r0.f39915c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39914b = r2
                int r2 = r1.f39916d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39916d = r2
                com.apple.android.music.commerce.WebViewModel r2 = r1.f39915c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.commerce.WebViewModel.access$createIntegrityToken(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel", f = "WebViewModel.kt", l = {585}, m = "createMainRequest")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39919c;

        public e(com.apple.android.music.commerce.WebViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.e> r2) {
                r0 = this;
                r0.f39918b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39917a = r2
                int r2 = r1.f39919c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39919c = r2
                com.apple.android.music.commerce.WebViewModel r2 = r1.f39918b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.commerce.WebViewModel.access$createMainRequest(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r2, java.lang.Throwable r3) {
                r1 = this;
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r3.getMessage()
                java.lang.String r1 = com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                java.lang.String r2 = r3.getMessage()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r0 = "Error in doRequestAfterInitData "
                r3.<init>(r0)
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r3 = 0
                R6.b.f(r1, r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$doRequestAfterInitData$1", f = "WebViewModel.kt", l = {479, 482}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.WebViewModel f39920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39922c;

        public g(com.apple.android.music.commerce.WebViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.g> r2) {
                r0 = this;
                r0.f39922c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.WebViewModel$g r1 = new com.apple.android.music.commerce.WebViewModel$g
                com.apple.android.music.commerce.WebViewModel r0 = r0.f39922c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$g r0 = (com.apple.android.music.commerce.WebViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39921b
                com.apple.android.music.commerce.WebViewModel r2 = r6.f39922c
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r7)
                goto L7b
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                com.apple.android.music.commerce.WebViewModel r1 = r6.f39920a
                p020ai.r.b(r7)
                goto L35
            L21:
                p020ai.r.b(r7)
                lb.b r7 = D1.v.e()
                r6.f39920a = r2
                r6.f39921b = r5
                r1 = 3
                java.lang.Object r7 = p243lb.b.b(r7, r3, r6, r1)
                if (r7 != r0) goto L34
                goto L77
            L34:
                r1 = r2
            L35:
                com.apple.android.music.storeapi.model.Bag r7 = (com.apple.android.music.storeapi.model.Bag) r7
                r1.setBag(r7)
                boolean r7 = r2.isIntegrityVerificationNeeded()
                if (r7 == 0) goto L78
                android.app.Application r7 = r2.getApplication()
                android.content.Context r7 = r7.getApplicationContext()
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r7, r1)
                boolean r7 = com.apple.android.music.utils.C4153i.v(r7)
                if (r7 == 0) goto L78
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r2.isIntegrityVerificationNeeded()
                android.app.Application r7 = r2.getApplication()
                android.content.Context r7 = r7.getApplicationContext()
                kotlin.jvm.internal.l.f(r7, r1)
                com.apple.android.music.utils.C4153i.v(r7)
                G7.f r7 = new G7.f
                r1 = 0
                r7.<init>(r2, r1)
                r6.f39920a = r3
                r6.f39921b = r4
                java.lang.Object r6 = com.apple.android.music.commerce.WebViewModel.access$createIntegrityToken(r2, r7, r6)
                if (r6 != r0) goto L7b
            L77:
                return r0
            L78:
                com.apple.android.music.commerce.WebViewModel.initiateRequest$default(r2, r3, r5, r3)
            L7b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$getStorePlatformData$1", f = "WebViewModel.kt", l = {330}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<java.lang.String> f39924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39927e;

        public h(java.util.List<java.lang.String> r1, java.lang.String r2, com.apple.android.music.commerce.WebViewModel r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.h> r5) {
                r0 = this;
                r0.f39924b = r1
                r0.f39925c = r2
                r0.f39926d = r3
                r0.f39927e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.commerce.WebViewModel$h r0 = new com.apple.android.music.commerce.WebViewModel$h
                com.apple.android.music.commerce.WebViewModel r3 = r6.f39926d
                java.lang.String r4 = r6.f39927e
                java.util.List<java.lang.String> r1 = r6.f39924b
                java.lang.String r2 = r6.f39925c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$h r0 = (com.apple.android.music.commerce.WebViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39923a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2a
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                D1.v.e()
                r4.f39923a = r2
                java.util.List<java.lang.String> r5 = r4.f39924b
                java.lang.String r1 = "lockup"
                r2 = 12
                java.lang.Object r5 = p516zb.j.b(r5, r1, r4, r2)
                if (r5 != r0) goto L2a
                return r0
            L2a:
                com.apple.android.music.storeapi.modelprivate.Response r5 = (com.apple.android.music.storeapi.modelprivate.Response) r5
                if (r5 == 0) goto L33
                java.io.InputStream r5 = r5.bodyAsInputStream()
                goto L34
            L33:
                r5 = 0
            L34:
                if (r5 == 0) goto L9f
                com.google.gson.Gson r0 = com.apple.android.music.model.serialization.GsonFactory.createLockupGson()     // Catch: java.lang.Throwable -> L98
                java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L98
                java.lang.String r2 = "UTF-8"
                r1.<init>(r5, r2)     // Catch: java.lang.Throwable -> L98
                java.lang.Class<com.apple.android.music.model.BaseStorePlatformResponse> r2 = com.apple.android.music.model.BaseStorePlatformResponse.class
                java.lang.Object r0 = r0.fromJson(r1, r2)     // Catch: java.lang.Throwable -> L98
                com.apple.android.music.model.BaseStorePlatformResponse r0 = (com.apple.android.music.model.BaseStorePlatformResponse) r0     // Catch: java.lang.Throwable -> L98
                java.util.Map r0 = r0.getStorePlatformData()     // Catch: java.lang.Throwable -> L98
                if (r0 != 0) goto L51
                bi.y r0 = p042bi.y.f36259a     // Catch: java.lang.Throwable -> L98
            L51:
                r5.close()
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                boolean r5 = r0.isEmpty()
                java.lang.String r1 = r4.f39927e
                com.apple.android.music.commerce.WebViewModel r2 = r4.f39926d
                java.lang.String r3 = "javascript:"
                if (r5 != 0) goto L83
                java.lang.String r4 = r4.f39925c
                java.lang.Object r4 = r0.get(r4)
                com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
                com.google.gson.Gson r5 = new com.google.gson.Gson
                r5.<init>()
                java.lang.String r4 = r5.toJson(r4)
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                java.lang.String r5 = "('"
                java.lang.String r0 = "')"
                java.lang.String r4 = J3.C1344j.e(r3, r1, r5, r4, r0)
                r2.postJs(r4)
                goto L9f
            L83:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>(r3)
                r4.append(r1)
                java.lang.String r5 = "('')"
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                r2.postJs(r4)
                goto L9f
            L98:
                r4 = move-exception
                throw r4     // Catch: java.lang.Throwable -> L9a
            L9a:
                r0 = move-exception
                Bd.c.g(r5, r4)
                throw r0
            L9f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39928a;

        public i(com.apple.android.music.commerce.WebViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f39928a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                com.apple.android.music.commerce.WebViewModel r2 = r2.f39928a
                com.apple.android.music.viewmodel.SingleLiveEventObservable r2 = r2.getUrlRequestLiveData()
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$initiateRequest$1", f = "WebViewModel.kt", l = {515, 519}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39930b;

        public j(com.apple.android.music.commerce.WebViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.j> r2) {
                r0 = this;
                r0.f39930b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.WebViewModel$j r1 = new com.apple.android.music.commerce.WebViewModel$j
                com.apple.android.music.commerce.WebViewModel r0 = r0.f39930b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$j r0 = (com.apple.android.music.commerce.WebViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39929a
                com.apple.android.music.commerce.WebViewModel r2 = r5.f39930b
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2c
            L1e:
                p020ai.r.b(r6)
                com.apple.android.music.utils.I0 r6 = com.apple.android.music.utils.I0.f51136a
                r5.f39929a = r4
                java.lang.Object r6 = r6.i(r5)
                if (r6 != r0) goto L2c
                goto L44
            L2c:
                java.util.Map r6 = (java.util.Map) r6
                com.apple.android.music.commerce.WebViewModel.access$setStoreLocString$p(r2, r6)
                com.apple.android.music.storeapi.model.Bag r6 = r2.getBag()
                java.lang.String r6 = r2.getUrlFromParams(r6)
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r5.f39929a = r3
                java.lang.Object r6 = com.apple.android.music.commerce.WebViewModel.access$createMainRequest(r2, r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                com.apple.android.music.storeapi.modelprivate.Response r6 = (com.apple.android.music.storeapi.modelprivate.Response) r6
                r5 = 0
                if (r6 == 0) goto L5c
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r2.getUrlRequestLiveData()
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r6, r5)
                r0.postValue(r1)
                goto L6a
            L5c:
                com.apple.android.music.viewmodel.SingleLiveEventObservable r6 = r2.getUrlRequestLiveData()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r5, r5)
                r6.postValue(r0)
            L6a:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f39932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39933c;

        public k(com.apple.android.music.commerce.WebViewModel r2, android.os.Bundle r3, java.lang.String r4) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f39931a = r2
                r1.f39932b = r3
                r1.f39933c = r4
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                com.apple.android.music.commerce.WebViewModel r3 = r2.f39931a
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r3.getLoaderLiveData()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                r0.postValue(r1)
                boolean r0 = r4 instanceof p400tb.g
                if (r0 == 0) goto L7f
                r0 = r4
                tb.g r0 = (p400tb.g) r0
                int r0 = r0.f76212a
                r1 = 401(0x191, float:5.62E-43)
                if (r0 == r1) goto L47
                r1 = 403(0x193, float:5.65E-43)
                if (r0 == r1) goto L47
                java.lang.String r4 = r4.getMessage()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "javascript:"
                r0.<init>(r1)
                java.lang.String r2 = r2.f39933c
                r0.append(r2)
                java.lang.String r2 = "('"
                r0.append(r2)
                r0.append(r4)
                java.lang.String r2 = "');"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r3.postJs(r2)
                return
            L47:
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                java.util.Objects.toString(r4)
                android.os.Bundle r2 = r2.f39932b
                r3.setHttpRequestResumeBundle(r2)
                java.lang.String r2 = r3.getCipAccountType()
                if (r2 == 0) goto L76
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r3.getCipAccountType()
                java.lang.String r4 = "intent_key_auth_context"
                java.lang.String r0 = r3.getCipAccountType()
                r2.putString(r4, r0)
                java.lang.String r4 = "url"
                java.lang.String r3 = r3.getUrl()
                r2.putString(r4, r3)
                goto L77
            L76:
                r2 = 0
            L77:
                com.apple.android.music.utils.StoreListener$c r3 = new com.apple.android.music.utils.StoreListener$c
                r3.<init>(r2)
                com.apple.android.music.utils.StoreListener.c(r3)
            L7f:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$makeHttpRequest$2", f = "WebViewModel.kt", l = {438}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ tb.c.a f39935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.WebViewModel f39937d;

        public l(tb.c.a r1, java.lang.String r2, com.apple.android.music.commerce.WebViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.l> r4) {
                r0 = this;
                r0.f39935b = r1
                r0.f39936c = r2
                r0.f39937d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.commerce.WebViewModel$l r3 = new com.apple.android.music.commerce.WebViewModel$l
                java.lang.String r0 = r2.f39936c
                com.apple.android.music.commerce.WebViewModel r1 = r2.f39937d
                tb.c$a r2 = r2.f39935b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$l r0 = (com.apple.android.music.commerce.WebViewModel.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                java.lang.String r0 = "('');"
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r7.f39934a
                r3 = 1
                if (r2 == 0) goto L17
                if (r2 != r3) goto Lf
                p020ai.r.b(r8)
                goto L29
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                p020ai.r.b(r8)
                tb.c$a r8 = r7.f39935b
                tb.b r8 = r8.a()
                r7.f39934a = r3
                java.lang.Object r8 = p400tb.c.a(r8, r7)
                if (r8 != r1) goto L29
                return r1
            L29:
                tb.f r8 = (p400tb.f) r8
                H1.n.i(r8)
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                B extends com.apple.android.music.storeapi.modelprivate.Response r8 = r8.f76211b
                java.lang.String r1 = r8.contentType()
                if (r1 != 0) goto L3b
                java.lang.String r1 = ""
            L3b:
                r2 = 0
                java.lang.String r3 = "xml"
                boolean r1 = Gj.A.F(r1, r3, r2)
                com.apple.android.music.commerce.WebViewModel r2 = r7.f39937d
                java.lang.String r3 = "');"
                java.lang.String r4 = "('"
                java.lang.String r7 = r7.f39936c
                java.lang.String r5 = "javascript:"
                if (r1 == 0) goto Lb3
                java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> La0
                byte[] r8 = r8.getBody()     // Catch: java.lang.Exception -> La0
                r1.<init>(r8)     // Catch: java.lang.Exception -> La0
                java.util.Map r8 = Pb.e.e(r1)     // Catch: java.lang.Exception -> La0
                boolean r1 = r8.isEmpty()     // Catch: java.lang.Exception -> La0
                if (r1 != 0) goto L90
                com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> La0
                r1.<init>()     // Catch: java.lang.Exception -> La0
                java.lang.String r8 = r1.toJson(r8)     // Catch: java.lang.Exception -> La0
                java.lang.String r1 = "toJson(...)"
                kotlin.jvm.internal.l.f(r8, r1)     // Catch: java.lang.Exception -> La0
                java.lang.String r1 = "\\n"
                java.lang.String r6 = "\\\\n"
                java.lang.String r8 = Gj.w.B(r8, r1, r6)     // Catch: java.lang.Exception -> La0
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> La0
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La0
                r1.<init>(r5)     // Catch: java.lang.Exception -> La0
                r1.append(r7)     // Catch: java.lang.Exception -> La0
                r1.append(r4)     // Catch: java.lang.Exception -> La0
                r1.append(r8)     // Catch: java.lang.Exception -> La0
                r1.append(r3)     // Catch: java.lang.Exception -> La0
                java.lang.String r7 = r1.toString()     // Catch: java.lang.Exception -> La0
                goto Lbf
            L90:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La0
                r8.<init>(r5)     // Catch: java.lang.Exception -> La0
                r8.append(r7)     // Catch: java.lang.Exception -> La0
                r8.append(r0)     // Catch: java.lang.Exception -> La0
                java.lang.String r7 = r8.toString()     // Catch: java.lang.Exception -> La0
                goto Lbf
            La0:
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>(r5)
                r8.append(r7)
                r8.append(r0)
                java.lang.String r7 = r8.toString()
                goto Lbf
            Lb3:
                java.lang.String r8 = r8.bodyAsString()
                java.lang.String r8 = com.apple.android.music.commerce.WebViewModel.access$getJSParameter(r2, r8)
                java.lang.String r7 = J3.C1344j.e(r5, r7, r4, r8, r3)
            Lbf:
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r2.postJs(r7)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$signOut$1", f = "WebViewModel.kt", l = {707, 710}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f39939b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$signOut$1$2", f = "WebViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p308oi.a<kotlin.Unit> f39940a;

            public a(p308oi.a<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.m.a> r2) {
                    r0 = this;
                    r0.f39940a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.commerce.WebViewModel$m$a r1 = new com.apple.android.music.commerce.WebViewModel$m$a
                    oi.a<kotlin.Unit> r0 = r0.f39940a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.commerce.WebViewModel$m$a r0 = (com.apple.android.music.commerce.WebViewModel.m.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    oi.a<kotlin.Unit> r1 = r1.f39940a
                    r1.invoke()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.n0 f39941a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f39942a;

                /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$signOut$1$invokeSuspend$$inlined$filter$1$2", f = "WebViewModel.kt", l = {50}, m = "emit")
                public static final class C0475a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f39943a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f39944b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.commerce.WebViewModel.m.b.a f39945c;

                    public C0475a(com.apple.android.music.commerce.WebViewModel.m.b.a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f39945c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f39943a = r2
                            int r2 = r1.f39944b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f39944b = r2
                            com.apple.android.music.commerce.WebViewModel$m$b$a r2 = r1.f39945c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f39942a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.commerce.WebViewModel.m.b.a.C0475a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.commerce.WebViewModel$m$b$a$a r0 = (com.apple.android.music.commerce.WebViewModel.m.b.a.C0475a) r0
                        int r1 = r0.f39944b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f39944b = r1
                        goto L18
                    L13:
                        com.apple.android.music.commerce.WebViewModel$m$b$a$a r0 = new com.apple.android.music.commerce.WebViewModel$m$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f39943a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f39944b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L46
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        P9.a r6 = (P9.a) r6
                        com.apple.android.music.viewmodel.e r6 = r6.f15327a
                        com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
                        if (r6 != r2) goto L46
                        r0.f39944b = r3
                        Qj.h r4 = r4.f39942a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.n0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39941a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super P9.a> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.commerce.WebViewModel$m$b$a r0 = new com.apple.android.music.commerce.WebViewModel$m$b$a
                    r0.<init>(r2)
                    Qj.n0 r1 = r1.f39941a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public m(p308oi.a<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.WebViewModel.m> r2) {
                r0 = this;
                r0.f39939b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.WebViewModel$m r1 = new com.apple.android.music.commerce.WebViewModel$m
                oi.a<kotlin.Unit> r0 = r0.f39939b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.WebViewModel$m r0 = (com.apple.android.music.commerce.WebViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39938a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L47
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                X6.e r6 = X6.e.f25863a
                r5.f39938a = r3
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L2a
                goto L46
            L2a:
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.commerce.WebViewModel$m$b r1 = new com.apple.android.music.commerce.WebViewModel$m$b
                r1.<init>(r6)
                com.apple.android.music.commerce.WebViewModel$m$a r6 = new com.apple.android.music.commerce.WebViewModel$m$a
                oi.a<kotlin.Unit> r3 = r5.f39939b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f39938a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            com.apple.android.music.commerce.WebViewModel$a r0 = new com.apple.android.music.commerce.WebViewModel$a
            r0.<init>()
            com.apple.android.music.commerce.WebViewModel.Companion = r0
            return
    }

    public WebViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.postJsLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.urlRequestLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.loaderLiveData = r3
            ja.a1 r3 = p202ja.a1.f60659a
            r3.getClass()
            Qj.g r3 = p202ja.a1.a()
            ja.c1 r0 = new ja.c1
            r0.<init>(r3)
            r3 = 3
            r1 = 0
            androidx.lifecycle.CoroutineLiveData r3 = androidx.lifecycle.C2916n.b(r0, r1, r3)
            r2.cipEligibleLiveResult = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.originalUrlToRemoveBtn = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.originalUrlToCreateBtn = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.cookies = r3
            bi.y r3 = p042bi.y.f36259a
            r2.storeLocString = r3
            java.lang.String r3 = ""
            r2.currentlyLoadedUrl = r3
            return
    }

    public static final /* synthetic */ java.lang.Object access$createIntegrityToken(com.apple.android.music.commerce.WebViewModel r0, p308oi.l r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.createIntegrityToken(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$createMainRequest(com.apple.android.music.commerce.WebViewModel r0, java.lang.String r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.createMainRequest(r1, r2)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.utils.C4184y access$getCarrierHandler$p(com.apple.android.music.commerce.WebViewModel r0) {
            com.apple.android.music.utils.y r0 = r0.carrierHandler
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.commerce.jsinterface.ITunes.CarrierWrapper access$getCarrierWrapper$cp() {
            com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper r0 = com.apple.android.music.commerce.WebViewModel.carrierWrapper
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getJSParameter(com.apple.android.music.commerce.WebViewModel r0, java.lang.String r1) {
            java.lang.String r0 = r0.getJSParameter(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.commerce.WebViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$initiateRequest(com.apple.android.music.commerce.WebViewModel r0, java.lang.String r1) {
            r0.initiateRequest(r1)
            return
    }

    public static final /* synthetic */ void access$setCarrierHandler$p(com.apple.android.music.commerce.WebViewModel r0, com.apple.android.music.utils.C4184y r1) {
            r0.carrierHandler = r1
            return
    }

    public static final /* synthetic */ void access$setCarrierWrapper$cp(com.apple.android.music.commerce.jsinterface.ITunes.CarrierWrapper r0) {
            com.apple.android.music.commerce.WebViewModel.carrierWrapper = r0
            return
    }

    public static final /* synthetic */ void access$setStoreLocString$p(com.apple.android.music.commerce.WebViewModel r0, java.util.Map r1) {
            r0.storeLocString = r1
            return
    }

    public static /* synthetic */ void checkSubscriptionStatus$default(com.apple.android.music.commerce.WebViewModel r0, boolean r1, java.lang.String r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            r0.checkSubscriptionStatus(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: checkSubscriptionStatus"
            r0.<init>(r1)
            throw r0
    }

    private final java.lang.Object createIntegrityToken(p308oi.l<? super java.lang.String, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.commerce.WebViewModel.d
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.commerce.WebViewModel$d r0 = (com.apple.android.music.commerce.WebViewModel.d) r0
            int r1 = r0.f39916d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39916d = r1
            goto L18
        L13:
            com.apple.android.music.commerce.WebViewModel$d r0 = new com.apple.android.music.commerce.WebViewModel$d
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f39914b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f39916d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            oi.l r5 = r0.f39913a
            p020ai.r.b(r4)
            goto L44
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            com.apple.android.music.utils.c r4 = new com.apple.android.music.utils.c
            r4.<init>()
            r0.f39913a = r5
            r0.f39916d = r2
            java.lang.Object r4 = r4.a(r0)
            if (r4 != r6) goto L44
            return r6
        L44:
            java.lang.String r4 = (java.lang.String) r4
            r5.invoke(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private final java.lang.Object createMainRequest(java.lang.String r6, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.modelprivate.Response> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.commerce.WebViewModel.e
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.commerce.WebViewModel$e r0 = (com.apple.android.music.commerce.WebViewModel.e) r0
            int r1 = r0.f39919c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39919c = r1
            goto L18
        L13:
            com.apple.android.music.commerce.WebViewModel$e r0 = new com.apple.android.music.commerce.WebViewModel$e
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f39917a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39919c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r7)
            goto L46
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r7)
            tb.c$a r5 = r5.getRequest(r6)
            if (r5 == 0) goto L49
            tb.b r5 = r5.a()
            r0.f39919c = r3
            java.lang.Object r7 = p400tb.c.a(r5, r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            tb.f r7 = (p400tb.f) r7
            goto L4a
        L49:
            r7 = r4
        L4a:
            if (r7 == 0) goto L4f
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r7.f76211b
            goto L50
        L4f:
            r5 = r4
        L50:
            if (r5 == 0) goto L5f
            if (r7 == 0) goto L5c
            com.apple.android.music.storeapi.modelprivate.Request r6 = r7.f76210a
            if (r6 == 0) goto L5c
            java.lang.String r4 = r6.urlWithParams()
        L5c:
            r5.setRequestUrl(r4)
        L5f:
            return r5
    }

    private final java.lang.String getJSParameter(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "\\"
            java.lang.String r0 = "\\\\"
            java.lang.String r1 = Gj.w.B(r2, r1, r0)
            java.lang.String r2 = "'"
            java.lang.String r0 = "\\'"
            java.lang.String r1 = Gj.w.B(r1, r2, r0)
            return r1
    }

    private final void initiateRequest(java.lang.String r4) {
            r3 = this;
            if (r4 == 0) goto L1e
            lb.b r0 = D1.v.e()
            ai.t r0 = r0.f64308p
            java.lang.Object r0 = r0.getValue()
            jb.s r0 = (p203jb.s) r0
            r0.getClass()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r0 = r0.g()
            java.lang.String r1 = "appIntegrityToken"
            r0.setKey(r1, r4)
        L1e:
            com.apple.android.music.commerce.WebViewModel$i r4 = new com.apple.android.music.commerce.WebViewModel$i
            r4.<init>(r3)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r4 = r1.plus(r4)
            com.apple.android.music.commerce.WebViewModel$j r1 = new com.apple.android.music.commerce.WebViewModel$j
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 2
            Nj.C1699g.c(r0, r4, r2, r1, r3)
            return
    }

    public static /* synthetic */ void initiateRequest$default(com.apple.android.music.commerce.WebViewModel r0, java.lang.String r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lb
            r2 = r2 & 1
            if (r2 == 0) goto L7
            r1 = 0
        L7:
            r0.initiateRequest(r1)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: initiateRequest"
            r0.<init>(r1)
            throw r0
    }

    private final void releaseWebView() {
            r2 = this;
            G7.e r0 = r2.webView
            if (r0 == 0) goto L23
            java.lang.String r1 = "iTunes"
            r0.removeJavascriptInterface(r1)
            java.lang.String r1 = "about:blank"
            r0.loadUrl(r1)
            r1 = 0
            r0.setCustomWebChromeClient(r1)
            r0.setCustomWebViewClient(r1)
            r0.setTag(r1)
            r0.clearHistory()
            r0.removeAllViews()
            r0.destroy()
            r2.webView = r1
        L23:
            r2.toString()
            return
    }

    public final void checkCarrierStatus(androidx.fragment.app.ComponentCallbacksC2867o r9, java.lang.String r10, boolean r11, boolean r12) {
            r8 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.commerce.WebViewModel$b r1 = new com.apple.android.music.commerce.WebViewModel$b
            r7 = 0
            r3 = r8
            r6 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8 = 3
            r9 = 0
            Nj.C1699g.c(r0, r9, r9, r1, r8)
            return
    }

    public final void checkSubscriptionStatus(boolean r4, java.lang.String r5) {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.commerce.WebViewModel$c r1 = new com.apple.android.music.commerce.WebViewModel$c
            r2 = 0
            r1.<init>(r4, r2)
            r4 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r4)
            r3.subscriptionCheckCallback = r5
            return
    }

    public final void clear() {
            r0 = this;
            r0.onCleared()
            return
    }

    public final void createWebView(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            G7.e r0 = new G7.e
            r0.<init>(r2)
            r1.webView = r0
            return
    }

    public final void doRequestAfterInitData() {
            r4 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.commerce.WebViewModel$f r1 = new com.apple.android.music.commerce.WebViewModel$f
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r1 = r2.plus(r1)
            com.apple.android.music.commerce.WebViewModel$g r2 = new com.apple.android.music.commerce.WebViewModel$g
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final java.lang.String getAuthenticationCallback() {
            r0 = this;
            java.lang.String r0 = r0.authenticationCallback
            return r0
    }

    public final com.apple.android.music.storeapi.model.Bag getBag() {
            r0 = this;
            com.apple.android.music.storeapi.model.Bag r0 = r0.bag
            return r0
    }

    public final java.lang.String getBuyCallback() {
            r0 = this;
            java.lang.String r0 = r0.buyCallback
            return r0
    }

    public final java.lang.String getBuyParams() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public final com.apple.android.music.utils.C4184y.c getCarrierStatus() {
            r0 = this;
            com.apple.android.music.utils.y$c r0 = r0.carrierStatus
            return r0
    }

    public final java.lang.String getCipAccountType() {
            r0 = this;
            java.lang.String r0 = r0.cipAccountType
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getCipEligibleLiveResult() {
            r0 = this;
            androidx.lifecycle.H<java.lang.String> r0 = r0.cipEligibleLiveResult
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getCookies(boolean r3, java.lang.String r4) {
            r2 = this;
            if (r3 == 0) goto L4e
            if (r4 == 0) goto L4e
            int r3 = r4.length()
            if (r3 != 0) goto Lb
            goto L4e
        Lb:
            com.apple.android.music.storeapi.modelprivate.Response r3 = new com.apple.android.music.storeapi.modelprivate.Response
            r3.<init>()
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r4 = r4.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r3.setBody(r4)
            com.apple.android.music.storeapi.modelprivate.Headers r3 = r3.headersIncludingBodyEmbedded()
            java.util.List r3 = r3.getEntries()
            java.util.Iterator r3 = r3.iterator()
        L2a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4e
            java.lang.Object r4 = r3.next()
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r0 = r4.getSecond()
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L41
            java.lang.String r0 = (java.lang.String) r0
            goto L42
        L41:
            r0 = 0
        L42:
            if (r0 == 0) goto L2a
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r2.cookies
            java.lang.Object r4 = r4.getFirst()
            r1.put(r4, r0)
            goto L2a
        L4e:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r2.cookies
            return r2
    }

    public final android.os.Bundle getCreateButtonForUrl(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.HashMap<java.lang.String, android.os.Bundle> r1 = r1.originalUrlToCreateBtn
            java.lang.Object r1 = r1.get(r2)
            android.os.Bundle r1 = (android.os.Bundle) r1
            return r1
    }

    public final com.apple.android.music.commerce.jsinterface.ITunes.JSButtons getCurrentUpButton() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r0 = r0.currentUpButton
            return r0
    }

    public final java.lang.String getCurrentlyLoadedUrl() {
            r0 = this;
            java.lang.String r0 = r0.currentlyLoadedUrl
            return r0
    }

    public final java.lang.String getExternalUrl() {
            r0 = this;
            java.lang.String r0 = r0.externalUrl
            return r0
    }

    public final android.os.Bundle getHttpRequestResumeBundle() {
            r0 = this;
            android.os.Bundle r0 = r0.httpRequestResumeBundle
            return r0
    }

    public final com.apple.android.music.commerce.jsinterface.ITunes getITunes() {
            r0 = this;
            com.apple.android.music.commerce.jsinterface.ITunes r0 = r0.iTunes
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> getLoaderLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = r0.loaderLiveData
            return r0
    }

    public final com.apple.android.music.model.subscription.MusicStatus getMusicStatus() {
            r0 = this;
            com.apple.android.music.model.subscription.MusicStatus r0 = r0.musicStatus
            return r0
    }

    public final java.lang.String getPageType() {
            r0 = this;
            java.lang.String r0 = r0.pageType
            return r0
    }

    public final java.lang.String getPassword() {
            r0 = this;
            java.lang.String r0 = r0.password
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> getPostJsLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> r0 = r0.postJsLiveData
            return r0
    }

    public final java.lang.String getReason() {
            r0 = this;
            java.lang.String r0 = r0.reason
            return r0
    }

    public final android.os.Bundle getRemoveButtonForUrl(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto Lb
            java.util.HashMap<java.lang.String, android.os.Bundle> r0 = r0.originalUrlToRemoveBtn
            java.lang.Object r0 = r0.get(r1)
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public tb.c.a getRequest(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L1c
            tb.c$a r0 = new tb.c$a
            r0.<init>()
            java.lang.String r1 = r1.url
            if (r1 != 0) goto Lc
            goto Ld
        Lc:
            r2 = r1
        Ld:
            r0.f(r2)
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r0.e(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Builder r1 = r0.f76198j
            r2 = 0
            r1.followRedirects(r2)
            return r0
        L1c:
            r1 = 0
            return r1
    }

    public final int getRequestCode() {
            r0 = this;
            int r0 = r0.requestCode
            return r0
    }

    public final void getStorePlatformData(java.lang.String r8, java.lang.String r9) {
            r7 = this;
            java.lang.String r0 = "adamId"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.List r2 = Bd.c.l(r8)
            u3.a r0 = androidx.lifecycle.c0.a(r7)
            com.apple.android.music.commerce.WebViewModel$h r1 = new com.apple.android.music.commerce.WebViewModel$h
            r6 = 0
            r4 = r7
            r3 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }

    public final java.lang.String getSubscriptionCheckCallback() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionCheckCallback
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus getSubscriptionStatus() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r0 = r0.subscriptionStatus
            return r0
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o getTargetFragment() {
            r0 = this;
            androidx.fragment.app.o r0 = r0.targetFragment
            return r0
    }

    public final android.os.Bundle getToolbarBundle() {
            r1 = this;
            android.os.Bundle r0 = r1.toolbarBundle
            java.util.Objects.toString(r0)
            android.os.Bundle r1 = r1.toolbarBundle
            return r1
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public java.lang.String getUrlFromParams(com.apple.android.music.storeapi.model.Bag r7) {
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Le7
            com.apple.android.music.utils.J0 r1 = new com.apple.android.music.utils.J0
            r1.<init>()
            java.lang.String r1 = r6.bagKey
            if (r1 == 0) goto L85
            G7.e r1 = r6.webView
            if (r1 == 0) goto L19
            android.content.Context r1 = r1.getContext()
            if (r1 == 0) goto L19
            r1.getApplicationContext()
        L19:
            java.lang.String r1 = r6.bagKey
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r6.params
            java.lang.String r3 = "korAgeVerificationUrl"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L76
            java.lang.String r3 = "forgottenPassword"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L2e
            goto L76
        L2e:
            java.lang.String r3 = "musicDeeplinks"
            java.lang.String r4 = "financeApp"
            java.lang.String r5 = "urlPath"
            java.lang.String[] r3 = new java.lang.String[]{r4, r5, r3, r1}
            java.lang.Object r3 = r7.valueFromPath(r0, r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L4d
            java.lang.String r3 = "musicInternal"
            java.lang.String[] r3 = new java.lang.String[]{r4, r5, r3, r1}
            java.lang.Object r0 = r7.valueFromPath(r0, r3)
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3
        L4d:
            if (r3 != 0) goto L58
            java.lang.String r0 = "contextualUpsell"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L58
            r3 = r0
        L58:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "baseUrl"
            java.lang.String[] r1 = new java.lang.String[]{r4, r1}
            java.lang.String r7 = r7.urlFromPath(r1)
            r0.append(r7)
            r0.append(r3)
            java.lang.String r7 = r0.toString()
            java.lang.String r7 = com.apple.android.music.utils.J0.g(r7, r2)
            goto L82
        L76:
            java.lang.String[] r0 = new java.lang.String[]{r1}
            java.lang.String r7 = r7.urlFromPath(r0)
            java.lang.String r7 = com.apple.android.music.utils.J0.g(r7, r2)
        L82:
            r6.url = r7
            goto Le4
        L85:
            java.lang.String r1 = r6.url
            if (r1 == 0) goto Le4
            android.net.Uri r1 = android.net.Uri.parse(r1)
            if (r1 == 0) goto Lda
            java.lang.String r2 = r1.getPath()
            if (r2 == 0) goto Lda
            java.lang.String r3 = "subscription/link"
            r4 = 0
            boolean r2 = Gj.A.F(r2, r3, r4)
            r3 = 1
            if (r2 != r3) goto Lda
            java.lang.String r2 = r6.url
            if (r2 == 0) goto Lda
            java.lang.String r5 = "https://music.apple.com/"
            boolean r2 = Gj.A.F(r2, r5, r4)
            if (r2 != r3) goto Lda
            java.lang.String r2 = "commerceAppBaseUrl"
            java.lang.String r7 = r7.urlFromKey(r2)
            java.lang.String r2 = r6.url
            if (r7 == 0) goto Lbd
            if (r2 == 0) goto Lbb
            java.lang.String r0 = Gj.w.B(r2, r5, r7)
        Lbb:
            r6.url = r0
        Lbd:
            java.lang.String r7 = "ch"
            java.lang.String r7 = r1.getQueryParameter(r7)
            java.lang.String r0 = "carrier"
            boolean r7 = r0.equalsIgnoreCase(r7)
            java.lang.String r0 = "cipCarrier"
            if (r7 == 0) goto Ld0
            r6.cipAccountType = r0
            goto Lda
        Ld0:
            java.lang.String r7 = "token"
            java.lang.String r7 = r1.getQueryParameter(r7)
            if (r7 == 0) goto Lda
            r6.cipAccountType = r0
        Lda:
            java.lang.String r7 = r6.url
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.params
            java.lang.String r7 = com.apple.android.music.utils.J0.g(r7, r0)
            r6.url = r7
        Le4:
            java.lang.String r6 = r6.url
            return r6
        Le7:
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.common.T0<?>> getUrlRequestLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.common.T0<?>> r0 = r0.urlRequestLiveData
            return r0
    }

    public final java.lang.String getUserName() {
            r0 = this;
            java.lang.String r0 = r0.userName
            return r0
    }

    public final android.os.Bundle getWaitForLatestSubStatusToCloseBundle() {
            r0 = this;
            android.os.Bundle r0 = r0.waitForLatestSubStatusToCloseBundle
            return r0
    }

    public final G7.e getWebView() {
            r0 = this;
            G7.e r0 = r0.webView
            return r0
    }

    public final void initITunes(java.lang.String r2, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r3) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.commerce.jsinterface.ITunes r0 = new com.apple.android.music.commerce.jsinterface.ITunes
            r0.<init>(r2, r3)
            r1.iTunes = r0
            java.util.Map<java.lang.String, java.lang.String> r2 = r1.storeLocString
            r0.setStoreLocString(r2)
            java.lang.String r2 = r1.playItemStorePlatformData
            if (r2 == 0) goto L18
            r0.setStorePlatformData(r2)
        L18:
            java.lang.String r2 = r1.currentTab
            if (r2 == 0) goto L1f
            r0.setCurrentTab(r2)
        L1f:
            java.lang.String r2 = r1.reason
            if (r2 == 0) goto L26
            r0.setReason(r2)
        L26:
            java.lang.String r2 = r1.originalUrl
            if (r2 == 0) goto L2d
            r0.setOriginalUrl(r2)
        L2d:
            java.lang.String r2 = r1.subscriptionOffersString
            if (r2 == 0) goto L34
            r0.setSubscriptionOffers(r2)
        L34:
            com.apple.android.music.storeapi.model.Bag r2 = r1.bag
            if (r2 == 0) goto L3b
            r0.setBag(r2)
        L3b:
            r0.init()
            G7.e r1 = r1.webView
            if (r1 == 0) goto L47
            java.lang.String r2 = "iTunes"
            r1.addJavascriptInterface(r0, r2)
        L47:
            return
    }

    public final boolean isAccountCreated() {
            r0 = this;
            boolean r0 = r0.isAccountCreated
            return r0
    }

    public final boolean isCarrierDoubled() {
            r0 = this;
            boolean r0 = r0.isCarrierDoubled
            return r0
    }

    public final boolean isCarrierDoubledExternal() {
            r0 = this;
            boolean r0 = r0.isCarrierDoubledExternal
            return r0
    }

    public final boolean isCarrierLinked() {
            r0 = this;
            boolean r0 = r0.isCarrierLinked
            return r0
    }

    public boolean isIntegrityVerificationNeeded() {
            r0 = this;
            boolean r0 = r0.isIntegrityVerificationNeeded
            return r0
    }

    public final boolean isPurchaseWasInProcess() {
            r0 = this;
            boolean r0 = r0.isPurchaseWasInProcess
            return r0
    }

    public final boolean isSubscriptionWasSuccess() {
            r0 = this;
            boolean r0 = r0.isSubscriptionWasSuccess
            return r0
    }

    public final void makeHttpRequest(android.os.Bundle r10) {
            r9 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "key_url"
            r1 = 0
            java.lang.String r0 = r10.getString(r0, r1)
            java.lang.String r2 = "key_data"
            java.lang.String r2 = r10.getString(r2, r1)
            java.lang.String r3 = "key_method"
            java.lang.String r3 = r10.getString(r3, r1)
            java.lang.String r4 = "key_string_callback"
            java.lang.String r4 = r10.getString(r4, r1)
            tb.c$a r5 = new tb.c$a
            r5.<init>()
            kotlin.jvm.internal.l.d(r0)
            r5.f(r0)
            java.lang.String r0 = "POST"
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L71
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r5.e(r0)
            if (r2 == 0) goto L84
            java.lang.String r0 = "key_post_method_type"
            java.lang.String r0 = r10.getString(r0, r1)
            java.lang.String r3 = "Content-Type"
            java.lang.String r6 = "getBytes(...)"
            if (r0 == 0) goto L5d
            java.lang.String r7 = "application/json"
            r8 = 1
            boolean r7 = Gj.w.E(r0, r7, r8)
            if (r7 == 0) goto L5d
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            byte[] r2 = r2.getBytes(r7)
            kotlin.jvm.internal.l.f(r2, r6)
            r5.b(r2)
            r5.c(r3, r0)
            goto L84
        L5d:
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b
            byte[] r2 = r2.getBytes(r7)
            kotlin.jvm.internal.l.f(r2, r6)
            r5.b(r2)
            if (r0 != 0) goto L6d
            java.lang.String r0 = "application/x-www-form-urlencoded; charset=UTF-8"
        L6d:
            r5.c(r3, r0)
            goto L84
        L71:
            java.lang.String r0 = "HEAD"
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L7f
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head
            r5.e(r0)
            goto L84
        L7f:
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r0)
        L84:
            android.app.Application r0 = r9.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            boolean r0 = com.apple.android.music.utils.C4153i.v(r0)
            if (r0 == 0) goto L9e
            java.lang.String r0 = "x-android-apple-music-source"
            java.lang.String r2 = "GooglePlay"
            r5.c(r0, r2)
        L9e:
            com.apple.android.music.commerce.WebViewModel$k r0 = new com.apple.android.music.commerce.WebViewModel$k
            r0.<init>(r9, r10, r4)
            u3.a r10 = androidx.lifecycle.c0.a(r9)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.commerce.WebViewModel$l r2 = new com.apple.android.music.commerce.WebViewModel$l
            r2.<init>(r5, r4, r9, r1)
            r9 = 2
            Nj.C1699g.c(r10, r0, r1, r2, r9)
            return
    }

    public final void mapOriginalUrlToCreateBtn(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "originalUrl"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "createBtn"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.HashMap<java.lang.String, android.os.Bundle> r1 = r1.originalUrlToCreateBtn
            r1.put(r2, r3)
            return
    }

    public final void mapOriginalUrlToRemoveBtn(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "originalUrl"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "removeBtn"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.HashMap<java.lang.String, android.os.Bundle> r1 = r1.originalUrlToRemoveBtn
            r1.put(r2, r3)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            r1.releaseWebView()
            com.apple.android.music.storeapi.model.Bag r0 = r1.bag
            if (r0 == 0) goto Ld
            r0 = 0
            r1.bag = r0
        Ld:
            return
    }

    public final void onPageClosed() {
            r2 = this;
            com.apple.android.music.utils.y r2 = r2.carrierHandler
            if (r2 == 0) goto Le
            r0 = 0
            android.content.Context r1 = r2.f51466d
            if (r1 == 0) goto Lc
            r1.unregisterReceiver(r0)     // Catch: java.lang.Exception -> Lc
        Lc:
            r2.f51465c = r0
        Le:
            return
    }

    public void populateParamsFromBundle(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "url"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L13
            java.lang.String r0 = r3.getString(r0)
            r2.url = r0
        L13:
            java.lang.String r0 = "bag_key"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L21
            java.lang.String r0 = r3.getString(r0)
            r2.bagKey = r0
        L21:
            java.lang.String r0 = "page_context"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L2f
            java.lang.String r0 = r3.getString(r0)
            r2.pageContext = r0
        L2f:
            java.lang.String r0 = "page_type"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L3d
            java.lang.String r0 = r3.getString(r0)
            r2.pageType = r0
        L3d:
            java.lang.String r0 = "request_params"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L53
            java.io.Serializable r0 = r3.getSerializable(r0)
            boolean r1 = r0 instanceof java.util.HashMap
            if (r1 == 0) goto L50
            java.util.HashMap r0 = (java.util.HashMap) r0
            goto L51
        L50:
            r0 = 0
        L51:
            r2.params = r0
        L53:
            java.lang.String r0 = "platform_data"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L61
            java.lang.String r0 = r3.getString(r0)
            r2.playItemStorePlatformData = r0
        L61:
            java.lang.String r0 = "current_tab"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L6f
            java.lang.String r0 = r3.getString(r0)
            r2.currentTab = r0
        L6f:
            java.lang.String r0 = "reason"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L7d
            java.lang.String r0 = r3.getString(r0)
            r2.reason = r0
        L7d:
            java.lang.String r0 = "original_url"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L8b
            java.lang.String r0 = r3.getString(r0)
            r2.originalUrl = r0
        L8b:
            java.lang.String r0 = "fragment_requestcode"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L99
            int r0 = r3.getInt(r0)
            r2.requestCode = r0
        L99:
            java.lang.String r0 = "sdk_app_package"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto La7
            java.lang.String r3 = r3.getString(r0)
            r2.referrerPackage = r3
        La7:
            return
    }

    public final void postJs(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "js"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.String> r1 = r1.postJsLiveData
            r1.postValue(r2)
            return
    }

    public final void setAccountCreated(boolean r1) {
            r0 = this;
            r0.isAccountCreated = r1
            return
    }

    public final void setAuthenticationCallback(java.lang.String r1) {
            r0 = this;
            r0.authenticationCallback = r1
            return
    }

    public final void setBag(com.apple.android.music.storeapi.model.Bag r1) {
            r0 = this;
            r0.bag = r1
            return
    }

    public final void setBuyCallback(java.lang.String r1) {
            r0 = this;
            r0.buyCallback = r1
            return
    }

    public final void setBuyParams(java.lang.String r1) {
            r0 = this;
            r0.buyParams = r1
            return
    }

    public final void setCarrierBundlePhoneNumber(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.utils.y r0 = r1.carrierHandler
            java.util.Objects.toString(r0)
            com.apple.android.music.utils.y r1 = r1.carrierHandler
            if (r1 == 0) goto L10
            com.apple.android.music.commerce.WebViewModel$b$b r1 = r1.f51465c
            if (r1 == 0) goto L10
            r1.a(r2)
        L10:
            return
    }

    public final void setCarrierDoubled(boolean r1) {
            r0 = this;
            r0.isCarrierDoubled = r1
            return
    }

    public final void setCarrierDoubledExternal(boolean r1) {
            r0 = this;
            r0.isCarrierDoubledExternal = r1
            return
    }

    public final void setCarrierLinked(boolean r1) {
            r0 = this;
            r0.isCarrierLinked = r1
            return
    }

    public final void setCarrierStatus(com.apple.android.music.utils.C4184y.c r1) {
            r0 = this;
            r0.carrierStatus = r1
            return
    }

    public final void setCipAccountType(java.lang.String r1) {
            r0 = this;
            r0.cipAccountType = r1
            return
    }

    public final void setCookies(java.util.HashMap<java.lang.String, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "cookies"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.cookies = r2
            return
    }

    public final void setCurrentUpButton(com.apple.android.music.commerce.jsinterface.ITunes.JSButtons r1) {
            r0 = this;
            r0.currentUpButton = r1
            return
    }

    public final void setCurrentlyLoadedUrl(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.currentlyLoadedUrl = r2
            return
    }

    public final void setExternalUrl(java.lang.String r1) {
            r0 = this;
            r0.externalUrl = r1
            return
    }

    public final void setHttpRequestResumeBundle(android.os.Bundle r1) {
            r0 = this;
            r0.httpRequestResumeBundle = r1
            return
    }

    public final void setITunes(com.apple.android.music.commerce.jsinterface.ITunes r1) {
            r0 = this;
            r0.iTunes = r1
            return
    }

    public final void setIsNativeBuyFlow(boolean r1) {
            r0 = this;
            r0.isNativeBuyFlow = r1
            return
    }

    public final void setMusicStatus(com.apple.android.music.model.subscription.MusicStatus r1) {
            r0 = this;
            r0.musicStatus = r1
            return
    }

    public final void setPageType(java.lang.String r1) {
            r0 = this;
            r0.pageType = r1
            return
    }

    public final void setPassword(java.lang.String r1) {
            r0 = this;
            r0.password = r1
            return
    }

    public final void setPurchaseWasInProcess(boolean r1) {
            r0 = this;
            r0.isPurchaseWasInProcess = r1
            return
    }

    public final void setReason(java.lang.String r1) {
            r0 = this;
            r0.reason = r1
            return
    }

    public final void setRequestCode(int r1) {
            r0 = this;
            r0.requestCode = r1
            return
    }

    public final void setSubscriptionCheckCallback(java.lang.String r1) {
            r0 = this;
            r0.subscriptionCheckCallback = r1
            return
    }

    public final void setSubscriptionOffersString(java.lang.String r1) {
            r0 = this;
            r0.subscriptionOffersString = r1
            return
    }

    public final void setSubscriptionStatus(com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1) {
            r0 = this;
            r0.subscriptionStatus = r1
            return
    }

    public final void setSubscriptionWasSuccess(boolean r1) {
            r0 = this;
            r0.isSubscriptionWasSuccess = r1
            return
    }

    public final void setTargetFragment(androidx.fragment.app.ComponentCallbacksC2867o r1) {
            r0 = this;
            r0.targetFragment = r1
            return
    }

    public final void setToolbarBundle(android.os.Bundle r1) {
            r0 = this;
            java.util.Objects.toString(r1)
            r0.toolbarBundle = r1
            return
    }

    public final void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public final void setUserName(java.lang.String r1) {
            r0 = this;
            r0.userName = r1
            return
    }

    public final void setWaitForLatestSubStatusToCloseBundle(android.os.Bundle r1) {
            r0 = this;
            r0.waitForLatestSubStatusToCloseBundle = r1
            return
    }

    public final boolean shouldUpdateButtonsOnPageFinished() {
            r0 = this;
            boolean r0 = r0.updateJSButtons
            return r0
    }

    public final void signOut(p308oi.a<kotlin.Unit> r3) {
            r2 = this;
            java.lang.String r0 = "onSignOut"
            kotlin.jvm.internal.l.g(r3, r0)
            u3.a r2 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.commerce.WebViewModel$m r0 = new com.apple.android.music.commerce.WebViewModel$m
            r1 = 0
            r0.<init>(r3, r1)
            r3 = 3
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    public final void startListeningForSMS() {
            r0 = this;
            com.apple.android.music.utils.y r0 = r0.carrierHandler
            if (r0 == 0) goto L7
            r0.g()
        L7:
            return
    }

    public final void updateButtonsOnPageFinished(boolean r1) {
            r0 = this;
            r0.updateJSButtons = r1
            return
    }

    public final void updateITunesListener(com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener r2) {
            r1 = this;
            com.apple.android.music.commerce.jsinterface.ITunes r0 = r1.iTunes
            if (r0 == 0) goto L10
            r0.updateStoreEventsListener(r2)
            G7.e r1 = r1.webView
            if (r1 == 0) goto L10
            java.lang.String r2 = "iTunes"
            r1.addJavascriptInterface(r0, r2)
        L10:
            return
    }
}
