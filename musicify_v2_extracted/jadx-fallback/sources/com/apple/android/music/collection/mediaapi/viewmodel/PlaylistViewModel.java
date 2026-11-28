package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010#\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 \u0080\u00032\u00020\u00012\u00020\u0002:\u0002\u0081\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J5\u00103\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\u001b2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001b2\b\b\u0002\u00102\u001a\u00020\u001b¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0016¢\u0006\u0004\b5\u0010\u0018J\r\u00106\u001a\u00020\u001b¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120:2\u0006\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020\u001b¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010\u0018J\u001d\u0010@\u001a\u00020\u001b2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0016¢\u0006\u0004\bE\u0010\u0018J\r\u0010F\u001a\u00020\u0016¢\u0006\u0004\bF\u0010\u0018J\r\u0010G\u001a\u00020\u0016¢\u0006\u0004\bG\u0010\u0018J\u001f\u0010K\u001a\u00020\u001b2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\u001b2\b\u0010O\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010P\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bP\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u0013H\u0016¢\u0006\u0004\b[\u0010\\J\u001b\u0010^\u001a\u0004\u0018\u00010\u00132\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b^\u0010_J!\u0010`\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010>2\b\u0010]\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00162\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\"\u0010f\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0096@¢\u0006\u0004\bf\u0010gJ!\u0010h\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\bh\u0010*J\u0019\u0010j\u001a\u00020\u001b2\b\u0010i\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bj\u0010kJ!\u0010l\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bl\u0010*J!\u0010m\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bm\u0010*J\u000f\u0010n\u001a\u00020\u001bH\u0016¢\u0006\u0004\bn\u00107J\u0017\u0010p\u001a\u00020\u00162\b\u0010o\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u0016H\u0016¢\u0006\u0004\br\u0010\u0018J\r\u0010s\u001a\u00020\u0016¢\u0006\u0004\bs\u0010\u0018J\u000f\u0010t\u001a\u00020\u0016H\u0014¢\u0006\u0004\bt\u0010\u0018J\u0017\u0010v\u001a\u00020\u00162\u0006\u0010u\u001a\u00020\u001bH\u0016¢\u0006\u0004\bv\u0010\u001eJ\u0017\u0010x\u001a\u00020\u00162\b\u0010w\u001a\u0004\u0018\u00010H¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020\u0016¢\u0006\u0004\bz\u0010\u0018J\u000f\u0010{\u001a\u00020\u0016H\u0016¢\u0006\u0004\b{\u0010\u0018J\u0011\u0010|\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b|\u0010}J\u0019\u0010~\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b~\u0010qJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00162\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0018J\u000f\u0010\u0087\u0001\u001a\u00020\u001b¢\u0006\u0005\b\u0087\u0001\u00107J\"\u0010\u008a\u0001\u001a\u00020\u00162\u0007\u0010\u0088\u0001\u001a\u00020H2\u0007\u0010\u0089\u0001\u001a\u00020\u001b¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0018J\u0011\u0010\u008d\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0018J\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001b2\u0007\u0010\u008e\u0001\u001a\u00020HH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0018J\u000f\u0010\u0092\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0018J\u001e\u0010\u0095\u0001\u001a\u00030\u0094\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0015\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0018J\u001c\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010#\u001a\u00020\u0013H\u0082@¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u009e\u0001\u0010qJ!\u0010\u009f\u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0005\b\u009f\u0001\u0010*J!\u0010 \u0001\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0005\b \u0001\u0010*J(\u0010¥\u0001\u001a\u00020\u00162\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J(\u0010§\u0001\u001a\u00020\u00162\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00012\b\u0010¤\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0006\b§\u0001\u0010¦\u0001J)\u0010«\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010\u00112\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001c\u0010®\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b®\u0001\u0010QJ\u0013\u0010°\u0001\u001a\u00030¯\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010²\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b²\u0001\u0010³\u0001J*\u0010¶\u0001\u001a\u00030£\u00012\t\b\u0002\u0010´\u0001\u001a\u00020\u001b2\t\b\u0002\u0010µ\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¸\u0001\u001a\u00020\u001b2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0005\b¸\u0001\u0010QJ#\u0010¹\u0001\u001a\u00020\u001b2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u00020$H\u0002¢\u0006\u0005\b¹\u0001\u0010LJ!\u0010»\u0001\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010º\u0001H\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J$\u0010½\u0001\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010i\u001a\u00020\u0013H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0011\u0010¿\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\b¿\u0001\u0010\u0018J\u0011\u0010À\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÀ\u0001\u0010\u0018J\u0011\u0010Á\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÁ\u0001\u0010\u0018J\u0015\u0010Â\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÄ\u0001\u0010\u0018J\u0013\u0010Æ\u0001\u001a\u00030Å\u0001H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\"\u0010Ê\u0001\u001a\u00020\u00162\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130È\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u0011\u0010Ì\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0005\bÌ\u0001\u00107J\"\u0010Í\u0001\u001a\u00020\u00162\u000e\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130È\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010Ë\u0001J\u0011\u0010Î\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÎ\u0001\u0010\u0018J\u0011\u0010Ï\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0005\bÏ\u0001\u0010\u0018R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ò\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001e\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u00020H0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R)\u0010Ý\u0001\u001a\u00020\u001b2\u0007\u0010Ü\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0005\bß\u0001\u00107R)\u0010à\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bà\u0001\u0010á\u0001\u001a\u0005\bâ\u0001\u0010}\"\u0005\bã\u0001\u0010qR+\u0010ä\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010\u0081\u0001\"\u0006\bç\u0001\u0010è\u0001R(\u0010]\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b]\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001\"\u0005\bì\u0001\u0010yR+\u0010í\u0001\u001a\u0004\u0018\u00010R8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010Ñ\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R*\u0010ò\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010é\u0001\u001a\u0006\bó\u0001\u0010ë\u0001\"\u0005\bô\u0001\u0010yR*\u0010\u00ad\u0001\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010é\u0001\u001a\u0006\bõ\u0001\u0010ë\u0001\"\u0005\bö\u0001\u0010yR0\u0010÷\u0001\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u001f\n\u0006\b÷\u0001\u0010ø\u0001\u0012\u0005\bý\u0001\u0010\u0018\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R'\u0010þ\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bþ\u0001\u0010Þ\u0001\u001a\u0005\bÿ\u0001\u00107\"\u0005\b\u0080\u0002\u0010\u001eR&\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u00020H0\u0081\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R'\u0010\u0086\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0086\u0002\u0010Þ\u0001\u001a\u0005\b\u0086\u0002\u00107\"\u0005\b\u0087\u0002\u0010\u001eR*\u0010\u0088\u0002\u001a\u0004\u0018\u00010H8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0088\u0002\u0010é\u0001\u001a\u0006\b\u0089\u0002\u0010ë\u0001\"\u0005\b\u008a\u0002\u0010yR'\u0010\u008b\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008b\u0002\u0010Þ\u0001\u001a\u0005\b\u008b\u0002\u00107\"\u0005\b\u008c\u0002\u0010\u001eR'\u0010\u008d\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008d\u0002\u0010Þ\u0001\u001a\u0005\b\u008d\u0002\u00107\"\u0005\b\u008e\u0002\u0010\u001eR'\u0010\u008f\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u008f\u0002\u0010Þ\u0001\u001a\u0005\b\u0090\u0002\u00107\"\u0005\b\u0091\u0002\u0010\u001eR'\u0010\u0092\u0002\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0092\u0002\u0010Þ\u0001\u001a\u0005\b\u0092\u0002\u00107\"\u0005\b\u0093\u0002\u0010\u001eR'\u0010\u0094\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0094\u0002\u0010Þ\u0001\u001a\u0005\b\u0094\u0002\u00107\"\u0005\b\u0095\u0002\u0010\u001eR)\u0010\u0096\u0002\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010ø\u0001\u001a\u0006\b\u0097\u0002\u0010ú\u0001\"\u0006\b\u0098\u0002\u0010ü\u0001R\u0019\u0010\u0099\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010Þ\u0001R\"\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020b0:8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R#\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030¡\u00010:8\u0006¢\u0006\u0010\n\u0006\b\u009e\u0002\u0010\u009b\u0002\u001a\u0006\b\u009f\u0002\u0010\u009d\u0002R\"\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0:8\u0006¢\u0006\u0010\n\u0006\b \u0002\u0010\u009b\u0002\u001a\u0006\b¡\u0002\u0010\u009d\u0002R#\u0010£\u0002\u001a\t\u0012\u0004\u0012\u00020\u001b0¢\u00028\u0006¢\u0006\u0010\n\u0006\b£\u0002\u0010¤\u0002\u001a\u0006\b¥\u0002\u0010¦\u0002R*\u0010§\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010¢\u00028\u0006¢\u0006\u0010\n\u0006\b§\u0002\u0010¤\u0002\u001a\u0006\b¨\u0002\u0010¦\u0002R\"\u0010ª\u0002\u001a\t\u0012\u0005\u0012\u00030©\u00020\u00118\u0006¢\u0006\u000f\n\u0006\bª\u0002\u0010«\u0002\u001a\u0005\b¬\u0002\u0010\u0015R\u001b\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R+\u0010¯\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010\u00110\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010\u0083\u0002R8\u0010±\u0002\u001a\u0005\u0018\u00010°\u00022\n\u0010Ü\u0001\u001a\u0005\u0018\u00010°\u00028\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0002\u0010²\u0002\u001a\u0006\b³\u0002\u0010´\u0002\"\u0006\bµ\u0002\u0010¶\u0002R?\u0010¸\u0002\u001a\u0018\u0012\u0004\u0012\u00020H\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020$0\u0081\u0002\u0018\u00010·\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010¼\u0001\"\u0006\b»\u0002\u0010¼\u0002R\u001a\u0010¾\u0002\u001a\u00030½\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R,\u0010Ã\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120:8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010\u009d\u0002R\u0019\u0010Ä\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Þ\u0001R\u001c\u0010Å\u0002\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0002\u0010Æ\u0002R\u001a\u0010È\u0002\u001a\u00030Ç\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R(\u0010Ê\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010«\u0002R*\u0010Ë\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bË\u0002\u0010é\u0001\u001a\u0006\bÌ\u0002\u0010ë\u0001\"\u0005\bÍ\u0002\u0010yR!\u0010Î\u0002\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0002\u0010Û\u0001R(\u0010Ï\u0002\u001a\u0011\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010¹\u0002R\u001c\u0010Ð\u0002\u001a\u0005\u0018\u00010×\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010Ù\u0001R#\u0010Ó\u0002\u001a\f\u0012\u0005\u0012\u00030Ò\u0002\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010Ô\u0002R'\u0010Õ\u0002\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÕ\u0002\u0010Þ\u0001\u001a\u0005\bÖ\u0002\u00107\"\u0005\b×\u0002\u0010\u001eR\u0019\u0010Ø\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0002\u0010Þ\u0001R\u0019\u0010Ù\u0002\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010Þ\u0001R$\u0010Û\u0002\u001a\n\u0012\u0005\u0012\u00030Ú\u00020¢\u00028\u0006¢\u0006\u0010\n\u0006\bÛ\u0002\u0010¤\u0002\u001a\u0006\bÜ\u0002\u0010¦\u0002R%\u0010Ý\u0002\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010Ú\u0002\u0018\u00010Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010Ô\u0002R\u001d\u0010Þ\u0002\u001a\b\u0012\u0004\u0012\u00020H0\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010Û\u0001R&\u0010ß\u0002\u001a\u000f\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0002\u0010¹\u0002R\u0019\u0010M\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010à\u0002R#\u0010á\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0>0:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0002\u0010\u009b\u0002R!\u0010â\u0002\u001a\b\u0012\u0004\u0012\u00020R0\u00118\u0006¢\u0006\u000f\n\u0006\bâ\u0002\u0010«\u0002\u001a\u0005\bã\u0002\u0010\u0015R\u001f\u0010æ\u0002\u001a\n\u0012\u0005\u0012\u00030å\u00020ä\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010Á\u0002R(\u0010ç\u0002\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010«\u0002R \u0010è\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00020:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0002\u0010\u009b\u0002R$\u0010é\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010°\u00020\u00118\u0006¢\u0006\u000f\n\u0006\bé\u0002\u0010«\u0002\u001a\u0005\bê\u0002\u0010\u0015R\u0018\u0010ì\u0002\u001a\u00030ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0002\u0010í\u0002R\u0018\u0010ï\u0002\u001a\u00030î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0002\u0010ð\u0002R%\u0010ñ\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0002\u0010Ô\u0002R%\u0010ò\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00130ª\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0002\u0010Ô\u0002R*\u0010ó\u0002\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bó\u0002\u0010é\u0001\u001a\u0006\bô\u0002\u0010ë\u0001\"\u0005\bõ\u0002\u0010yR\u0019\u0010ø\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bö\u0002\u0010÷\u0002R\u0019\u0010ú\u0002\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0002\u0010÷\u0002R!\u0010ÿ\u0002\u001a\u00030å\u00028BX\u0082\u0084\u0002¢\u0006\u0010\u001a\u0006\bû\u0002\u0010ü\u0002*\u0006\bý\u0002\u0010þ\u0002¨\u0006\u0082\u0003"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/g;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSuggestedTracksResult", "()Landroidx/lifecycle/H;", "", "recreatedSearchSessionIfNeeded", "()V", "refreshData", "refreshState", "", "forceCatalogQuery", "reloadData", "(Z)V", "Lm7/f;", "scheme", "updateColorScheme", "(Lm7/f;)V", "item", "", "uiIndex", "isPlaylistItemRemovedFromLibrary", "removeItemFromEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V", "addItemToEntities", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "Landroid/os/Bundle;", "arguments", "withArguments", "(Landroid/os/Bundle;)V", "isItemRemovedFromPlaylist", "refreshEntirePlaylist", "forceCatalogRequery", "isFromReloadData", "getPlaylistData", "(ZZZZ)V", "checkForCollabLink", "needSuggestedSongsPicker", "()Z", "shouldAppend", "shouldRefresh", "Landroidx/lifecycle/MutableLiveData;", "getUserPlaylistSuggestions", "(ZZ)Landroidx/lifecycle/MutableLiveData;", "saveSuggestedItemsImpressions", "", "sources", "isPersonalMixError", "(Ljava/util/Set;)Z", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "updatePlaylistIfNeeded", "observeUserPlaylistUpdate", "onPageDataSourceInitiated", "", "storeId", "playbackState", "updatePlaybackItemState", "(Ljava/lang/String;I)Z", "metricsPageRenderEvent", "()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "collectionId", "isCurrentCollection", "(Ljava/lang/String;)Z", "", "collectionPid", "(J)Z", "pos", "getItemAtPos", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSearchResultItems", "()Ljava/util/List;", "mediaEntity", "getSearchItemPos", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "id", "getItemById", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemIndexesById", "(Ljava/lang/String;)Ljava/util/Set;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/i;", "error", "postError", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemInViewModelWhenRemovedFromLibrary", "newItem", "updateItemInViewModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "updateItemWithDownloadStateInViewModel", "updateItemAtPosition", "isUserCreatedPlaylist", "contentItem", "isDownloadingCollection", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "invalidateOptionsMenu", "syncPlaylistToCloud", "onCleared", "offlineBannerVisible", "setOfflineBannerVisible", "searchTerm", "getPlaylistWithSearchTermData", "(Ljava/lang/String;)V", "resetPlaylistSearchMode", "reloadFromCloudServiceEvent", "getPreviewPlaybackItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "updatePreviewPlaybackItem", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestedSongsImpressionData", "()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "", "progress", "updatePreviewPlayProgress", "(F)V", "updateCollectionPageExtraSection", "isPreviewPlaybackInProgress", "socialProfileId", "approve", "actOnCollabRequest", "(Ljava/lang/String;Z)V", "clonePlWithNonCollaboratableContent", "onCollectionAddedToMediaLibrary", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "checkForCollaborationPlaylistsInMediaLibrary", "runPlaylistDownloadsAudit", "collection", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "getActionButtonState", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "getPlaylistSearchSession", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "refreshPlaylistSearchDataSource", "Lcom/apple/android/medialibrary/results/SVMediaError;", "addSuggestedItemToPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeItemFromSearchPlaylistItems", "removeItemFromMainPlaylistItemsWithIndex", "addItemToMainPlaylistItemsWithIndex", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "playlistMediaApiResponse", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "submitPlaylistResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V", "submitResponse", "Lp7/c;", "playlistDataSourceFactory", "Landroidx/paging/T;", "buildPlaylistPageList", "(Lp7/c;)Landroidx/lifecycle/H;", "url", "collabApproveLink", "Landroidx/paging/T$d;", "getPagedListConfig", "()Landroidx/paging/T$d;", "resolveFavoritesPlaylistId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "itemRemovedFromPlaylist", "forceRefresh", "getQueryCommand", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCollabJoinLink", "updatePlaybackItemStateForSearchResults", "", "getSearchIdsToIndexForSearch", "()Ljava/util/Map;", "updateItemAtPositionInSearchResults", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "removePageLiveDataObservers", "cancelSearchJobListeners", "registerPlaylistSearchPageListener", "getPlaylistMediaApiResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "registerPlaylistSearchListener", "Lcom/apple/android/music/mediaapi/models/Song;", "getEmptyMediaEntity", "()Lcom/apple/android/music/mediaapi/models/Song;", "", "searchEntities", "mapSearchResultsIdsToIndex", "(Ljava/util/List;)V", "hasAdditionalPages", "createSearchPagedList", "registerSearchPageLiveDataObserver", "registerNormalPageLiveDataObserver", "newlyClonedPid", "Ljava/lang/Long;", "LAh/b;", "playlistUpdateDisposable", "LAh/b;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "LNj/r0;", "populateLibraryArtwork", "LNj/r0;", "viewsDirectlyRelatedContent", "Ljava/util/List;", "value", "existCollaborationPlaylists", "Z", "getExistCollaborationPlaylists", "itemPreviewed", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItemPreviewed", "setItemPreviewed", "suggestionsDataImpressions", "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "getSuggestionsDataImpressions", "setSuggestionsDataImpressions", "(Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "persistentId", "getPersistentId", "()Ljava/lang/Long;", "setPersistentId", "(Ljava/lang/Long;)V", "cloudId", "getCloudId", "setCloudId", "getUrl", "setUrl", "launchMode", "I", "getLaunchMode", "()I", "setLaunchMode", "(I)V", "getLaunchMode$annotations", "forceCacheReload", "getForceCacheReload", "setForceCacheReload", "", "selectedItemIds", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "highlightedTrackId", "getHighlightedTrackId", "setHighlightedTrackId", "isPlayableOnLoad", "setPlayableOnLoad", "isAutomaticPlay", "setAutomaticPlay", "shouldSyncPlaylistToCloud", "getShouldSyncPlaylistToCloud", "setShouldSyncPlaylistToCloud", "isContainerSelected", "setContainerSelected", "isAddMusicMode", "setAddMusicMode", "filteredOutItemCount", "getFilteredOutItemCount", "setFilteredOutItemCount", "queryCollaborationData", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "playlistLoadLiveData", "getPlaylistLoadLiveData", "invalidateOptionMenuLiveData", "getInvalidateOptionMenuLiveData", "Landroidx/lifecycle/MediatorLiveData;", "searchBottomLoadingAnimationLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getSearchBottomLoadingAnimationLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "result", "getResult", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "collabUpsellLiveData", "Landroidx/lifecycle/H;", "getCollabUpsellLiveData", "_artworkColorScheme", "Lm7/f;", "playlistSources", "Lcom/apple/android/music/mediaapi/models/Playlist;", "data", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getData", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "setData", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "setIdsToIndex", "(Ljava/util/Map;)V", "Lw9/a;", "mediaApi", "Lw9/a;", "mTrackSuggestionsResult$delegate", "Lai/k;", "getMTrackSuggestionsResult", "mTrackSuggestionsResult", "isSearchingInPlaylist", "dataSourceFactory", "Lp7/c;", "Lp7/e;", "searchDataSourceFactory", "Lp7/e;", "playlistSearchLiveData", "playlistSearchTerm", "getPlaylistSearchTerm", "setPlaylistSearchTerm", "searchItemsResult", "idsToIndexSearch", "jobSearchResults", "Landroidx/lifecycle/K;", "LA9/a;", "searchPageObserver", "Landroidx/lifecycle/K;", "hasPendingInvitees", "getHasPendingInvitees", "setHasPendingInvitees", "isEditingCollaborativePlaylist", "playlistUpdatedLocally", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchResultsMediatorLiveData", "getSearchResultsMediatorLiveData", "searchResultObserver", "views", "extraMap", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "selectedItemSateLiveData", "plClonedMutableLiveData", "getPlClonedMutableLiveData", "Lai/k;", "LAh/a;", "generalDisposableDelegate", "playlistLiveData", "rawPlaylistLiveData", "observablePlaylist", "getObservablePlaylist", "LZj/a;", "mutex", "LZj/a;", "LNj/D;", "getPlaylistErrorHandler", "LNj/D;", "liveDataObserver", "liveSearchDataObserver", "playbackStoreId", "getPlaybackStoreId", "setPlaybackStoreId", "getArtworkColorScheme", "()Lm7/f;", "artworkColorScheme", "getColorScheme", "colorScheme", "getGeneralDisposable", "()LAh/a;", "getGeneralDisposable$delegate", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/lang/Object;", "generalDisposable", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistViewModel extends com.apple.android.music.common.BaseViewModel implements com.apple.android.music.collection.mediaapi.viewmodel.g {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3341a Companion = null;
    public static final int NUMBER_OF_SUGGESTED_ITEMS_PER_COLUMN = 5;
    private static final int PLAYLIST_PAGE_SIZE = 100;
    private static final java.lang.String TAG = "PlaylistViewModel";
    private static final java.lang.String VIEW_COLLABORATORS = "collaborators";
    private static final java.lang.String VIEW_CONTRIBUTORS = "contributors";
    private static final java.lang.String VIEW_FRIENDS_LISTENED = "friends-who-listened";
    private p258m7.f _artworkColorScheme;
    private java.lang.String cloudId;
    private final androidx.lifecycle.H<com.apple.android.music.collection.mediaapi.viewmodel.f> collabUpsellLiveData;
    private com.apple.android.music.mediaapi.models.Playlist data;
    private p318p7.c dataSourceFactory;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> errorLiveData;
    private boolean existCollaborationPlaylists;
    private java.util.Map<java.lang.String, java.lang.String> extraMap;
    private int filteredOutItemCount;
    private boolean forceCacheReload;
    private final p020ai.k<Ah.a> generalDisposableDelegate;
    private final Nj.D getPlaylistErrorHandler;
    private boolean hasPendingInvitees;
    private java.lang.String highlightedTrackId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f39505id;
    private java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> idsToIndex;
    private java.util.Map<java.lang.String, java.lang.Integer> idsToIndexSearch;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> invalidateOptionMenuLiveData;
    private boolean isAddMusicMode;
    private boolean isAutomaticPlay;
    private boolean isContainerSelected;
    private boolean isEditingCollaborativePlaylist;
    private boolean isPlayableOnLoad;
    private boolean isSearchingInPlaylist;
    private boolean isShowOfflineContentOnly;
    private com.apple.android.music.mediaapi.models.MediaEntity itemPreviewed;
    private Nj.InterfaceC1721r0 jobSearchResults;
    private int launchMode;
    private final androidx.lifecycle.K<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> liveDataObserver;
    private final androidx.lifecycle.K<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> liveSearchDataObserver;
    private final p020ai.k mTrackSuggestionsResult$delegate;
    private p455w9.InterfaceC6589a mediaApi;
    private com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent;
    private final Zj.a mutex;
    private java.lang.Long newlyClonedPid;
    private final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Playlist> observablePlaylist;
    private java.lang.Long persistentId;
    private final androidx.lifecycle.H<java.lang.Long> plClonedMutableLiveData;
    private java.lang.String playbackStoreId;
    private androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> playlistLiveData;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> playlistLoadLiveData;
    private androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> playlistSearchLiveData;
    private java.lang.String playlistSearchTerm;
    private final java.util.Set<androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>>> playlistSources;
    private Ah.b playlistUpdateDisposable;
    private boolean playlistUpdatedLocally;
    private Nj.InterfaceC1721r0 populateLibraryArtwork;
    private boolean queryCollaborationData;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.Playlist> rawPlaylistLiveData;
    private final androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> result;
    private final androidx.lifecycle.MediatorLiveData<java.lang.Boolean> searchBottomLoadingAnimationLiveData;
    private p318p7.e searchDataSourceFactory;
    private java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> searchItemsResult;
    private androidx.lifecycle.K<A9.a> searchPageObserver;
    private androidx.lifecycle.K<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultObserver;
    private final androidx.lifecycle.MediatorLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsMediatorLiveData;
    private com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession searchSession;
    private final java.util.Set<java.lang.String> selectedItemIds;
    private final androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> selectedItemSateLiveData;
    private boolean shouldSyncPlaylistToCloud;
    private com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData suggestionsDataImpressions;
    private java.lang.String url;
    private final java.util.List<java.lang.String> views;
    private final java.util.List<java.lang.String> viewsDirectlyRelatedContent;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$saveSuggestedItemsImpressions$2", f = "PlaylistViewModel.kt", l = {1050}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.LinkedHashMap f39508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ jk.B f39509d;

        public A(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, java.util.LinkedHashMap r2, jk.B r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f39507b = r1
                r0.f39508c = r2
                r0.f39509d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$A r3 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$A
                java.util.LinkedHashMap r0 = r2.f39508c
                jk.B r1 = r2.f39509d
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r2.f39507b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$A r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.A) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39506a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r4.f39507b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMediaApi$p(r2)
                r4.f39506a = r3
                java.util.LinkedHashMap r1 = r4.f39508c
                jk.B r3 = r4.f39509d
                java.lang.Object r5 = r5.p(r1, r3, r4)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r5
                if (r5 == 0) goto L3b
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r4 = r2.getSuggestionsDataImpressions()
                if (r4 == 0) goto L3b
                r4.clearSuggestionsData()
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                r2.getMessage()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$syncPlaylistToCloud$1", f = "PlaylistViewModel.kt", l = {1418}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39511b;

        public D(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.D> r2) {
                r0 = this;
                r0.f39511b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$D r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$D
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.f39511b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$D r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.D) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f39510a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r8.f39511b
                r3 = 1
                if (r1 == 0) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r9)
                goto Lbe
            L10:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L18:
                p020ai.r.b(r9)
                java.lang.Long r9 = r2.getPersistentId()
                if (r9 == 0) goto L32
                long r4 = r9.longValue()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r1 = M6.d.b.ID_TYPE_PID
                M6.d r6 = new M6.d
                r6.<init>(r9, r1, r4)
                goto L33
            L32:
                r6 = 0
            L33:
                com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
                if (r9 != 0) goto L3f
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L3f:
                com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
                boolean r1 = r9.isReady()
                if (r1 == 0) goto L9c
                int r1 = I6.J.f7239h
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r9.f37778g
                java.lang.String r4 = "library"
                kotlin.jvm.internal.l.g(r1, r4)
                java.lang.String r4 = "playlist"
                kotlin.jvm.internal.l.g(r6, r4)
                java.lang.String r4 = "operationManager"
                E6.a r5 = r9.f37775d
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = "idGenerator"
                E5.b r7 = r9.f37776e
                kotlin.jvm.internal.l.g(r7, r4)
                I6.J r4 = new I6.J
                java.lang.Object r7 = r7.f3194a
                java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
                int r7 = r7.getAndIncrement()
                r4.<init>(r7, r6, r1, r9)
                java.util.concurrent.ExecutorService r9 = I6.V.f7270e
                Oh.o r1 = Wh.a.f25060a
                Oh.d r1 = new Oh.d
                r1.<init>(r9)
                Mh.o r9 = r4.l(r1)
                G6.i r1 = new G6.i
                r1.<init>(r4, r5)
                Mh.f r6 = new Mh.f
                r6.<init>(r9, r1)
                G6.h r9 = new G6.h
                r9.<init>(r4, r5)
                Mh.d r1 = new Mh.d
                r1.<init>(r6, r9)
                G6.j r9 = new G6.j
                r9.<init>(r4, r5)
                Mh.g r4 = new Mh.g
                r4.<init>(r1, r9)
                goto Lb5
            L9c:
                A6.b r1 = new A6.b
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "syncPlaylistToCloud error, state = "
                r4.<init>(r5)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r9.f37779h
                r4.append(r9)
                java.lang.String r9 = r4.toString()
                r1.<init>(r9)
                Mh.h r4 = p522zh.m.e(r1)
            Lb5:
                r8.f39510a = r3
                java.lang.Object r9 = com.apple.android.music.utils.P0.a(r4, r8)
                if (r9 != r0) goto Lbe
                return r0
            Lbe:
                java.lang.String r8 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r9, r8)
                com.apple.android.medialibrary.results.SVMediaError r9 = (com.apple.android.medialibrary.results.SVMediaError) r9
                com.apple.android.medialibrary.results.SVMediaError$a r8 = r9.code()
                com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r8 == r0) goto Leb
                java.lang.String r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.medialibrary.results.SVMediaError$a r9 = r9.code()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Sync playlist to cloud to error: "
                r0.<init>(r1)
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                int r8 = android.util.Log.e(r8, r9)
                Nj.K.c(r8)
                goto Lf2
            Leb:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                r8 = 0
                r2.setShouldSyncPlaylistToCloud(r8)
            Lf2:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1", f = "PlaylistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class F extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.E f39513b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1$2", f = "PlaylistViewModel.kt", l = {1100}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39514a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.O f39515b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39516c;

            public a(Nj.O r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2, kotlin.coroutines.Continuation r3) {
                    r0 = this;
                    r0.f39515b = r1
                    r0.f39516c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$a r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$a
                    Nj.O r0 = r1.f39515b
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r1.f39516c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$a r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.F.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f39514a
                    Nj.O r2 = r4.f39515b
                    r3 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r3) goto Lf
                    p020ai.r.b(r5)
                    goto L29
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L17:
                    p020ai.r.b(r5)
                    boolean r5 = r2.isActive()
                    if (r5 == 0) goto L29
                    r4.f39514a = r3
                    java.lang.Object r4 = r2.O(r4)
                    if (r4 != r0) goto L29
                    return r0
                L29:
                    boolean r4 = r2.z()
                    if (r4 == 0) goto L34
                    r2.Y()
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L34:
                    java.lang.String r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    java.lang.String r5 = "Pl was updated. false"
                    int r4 = android.util.Log.d(r4, r5)
                    Nj.K.c(r4)
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends p108ei.a implements Nj.D {
            @Override // Nj.D
            public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                    r0 = this;
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$updatePlaylistIfNeeded$1$result$1", f = "PlaylistViewModel.kt", l = {1085}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39517a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f39518b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ M6.d f39519c;

            public c(M6.d r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.F.c> r2) {
                    r0 = this;
                    r0.f39519c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$c r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$c
                    M6.d r1 = r1.f39519c
                    r0.<init>(r1, r3)
                    r0.f39518b = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.F.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r6.f39517a
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    java.lang.Object r6 = r6.f39518b
                    Nj.G r6 = (Nj.G) r6
                    p020ai.r.b(r7)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L5b
                    goto L4a
                L11:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L19:
                    p020ai.r.b(r7)
                    java.lang.Object r7 = r6.f39518b
                    Nj.G r7 = (Nj.G) r7
                    com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    if (r1 != 0) goto L2e
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    return r6
                L2c:
                    r6 = r7
                    goto L4e
                L2e:
                    M6.d r3 = r6.f39519c     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    com.apple.android.medialibrary.library.MediaLibrary$g r4 = com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistTTL     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    zh.m r1 = r1.w0(r3, r4)     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    r6.f39518b = r7     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    r6.f39517a = r2     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    java.lang.Object r6 = com.apple.android.music.utils.P0.a(r1, r6)     // Catch: java.lang.Exception -> L2c java.util.concurrent.CancellationException -> L5b
                    if (r6 != r0) goto L47
                    return r0
                L47:
                    r5 = r7
                    r7 = r6
                    r6 = r5
                L4a:
                    kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> L5b
                    goto L58
                L4e:
                    ei.e r6 = r6.getCoroutineContext()
                    Nj.C1727u0.i(r6)
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                L58:
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
                L5b:
                    r6 = move-exception
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    throw r6
            }
        }

        public F(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.E r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f39512a = r1
                r0.f39513b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r1.f39512a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$E r1 = r1.f39513b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.F) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.f39512a
                com.apple.android.music.mediaapi.models.Playlist r0 = r6.getData()
                M6.d r0 = C9.G.t(r0)
                if (r0 == 0) goto L3d
                u3.a r1 = androidx.lifecycle.c0.a(r6)
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$E r5 = r5.f39513b
                ei.e r5 = r2.plus(r5)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$c r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$c
                r3 = 0
                r2.<init>(r0, r3)
                r0 = 2
                Nj.O r5 = Nj.C1699g.a(r1, r5, r3, r2, r0)
                u3.a r1 = androidx.lifecycle.c0.a(r6)
                Nj.D$a r2 = Nj.D.a.f13561a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$b r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$b
                r4.<init>(r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$a r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F$a
                r2.<init>(r5, r6, r3)
                Nj.C1699g.c(r1, r4, r3, r2, r0)
            L3d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3341a {
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C3342b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39520a = null;

        static {
                A9.b[] r0 = A9.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                A9.b r1 = A9.b.ON_PAGE_LOADING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                A9.b r1 = A9.b.ON_PAGE_LOADED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                A9.b r1 = A9.b.ON_PAGE_LOADING_ERROR     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                A9.b r1 = A9.b.OFF     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3342b.f39520a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3343c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$actOnCollabRequest$2", f = "PlaylistViewModel.kt", l = {1732}, m = "invokeSuspend")
    public static final class C3344d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.Pair<java.lang.String, java.lang.Boolean>[] f39523c;

        public C3344d(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.Pair<java.lang.String, java.lang.Boolean>[] r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3344d> r3) {
                r0 = this;
                r0.f39522b = r1
                r0.f39523c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r1.f39522b
                kotlin.Pair<java.lang.String, java.lang.Boolean>[] r1 = r1.f39523c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3344d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39521a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3d
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                q9.l r6 = new q9.l
                r6.<init>()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r5.f39522b
                com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
                if (r1 == 0) goto L2a
                java.lang.Long r1 = r1.getPersistentId()
                goto L2b
            L2a:
                r1 = 0
            L2b:
                kotlin.jvm.internal.l.d(r1)
                long r3 = r1.longValue()
                r5.f39521a = r2
                kotlin.Pair<java.lang.String, java.lang.Boolean>[] r1 = r5.f39523c
                java.lang.Object r6 = r6.a(r3, r1, r5)
                if (r6 != r0) goto L3d
                return r0
            L3d:
                r9.a r6 = (p359r9.a) r6
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                java.util.Objects.toString(r6)
                com.apple.android.music.mediaapi.models.Error r5 = r6.f74872a
                if (r5 == 0) goto L51
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.Error r5 = r6.f74872a
                java.util.Objects.toString(r5)
            L51:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3345e extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$addItemToEntities$2", f = "PlaylistViewModel.kt", l = {1903, 432}, m = "invokeSuspend")
    public static final class C3346f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zj.a f39524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.List f39525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39527d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39528e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39529f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39530g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f39531h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f39532j;

        public C3346f(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, com.apple.android.music.mediaapi.models.MediaEntity r2, java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3, int r4, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3346f> r5) {
                r0 = this;
                r0.f39529f = r1
                r0.f39530g = r2
                r0.f39531h = r3
                r0.f39532j = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r6.f39531h
                int r4 = r6.f39532j
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r6.f39529f
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.f39530g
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
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3346f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f39528e
                r2 = 2
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.f39530g
                r4 = 1
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r5 = r11.f39529f
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r12)
                goto L8f
            L15:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1d:
                int r1 = r11.f39527d
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r11.f39526c
                java.util.List r7 = r11.f39525b
                java.util.List r7 = (java.util.List) r7
                Zj.a r8 = r11.f39524a
                p020ai.r.b(r12)
                goto L4b
            L2b:
                p020ai.r.b(r12)
                Zj.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMutex$p(r5)
                r11.f39524a = r8
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r11.f39531h
                r12 = r7
                java.util.List r12 = (java.util.List) r12
                r11.f39525b = r12
                r11.f39526c = r5
                int r1 = r11.f39532j
                r11.f39527d = r1
                r11.f39528e = r4
                java.lang.Object r12 = r8.a(r11)
                if (r12 != r0) goto L4a
                goto L8e
            L4a:
                r6 = r5
            L4b:
                r12 = 0
                if (r7 == 0) goto L58
                java.lang.Object r9 = r7.remove(r1)     // Catch: java.lang.Throwable -> L55
                com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9     // Catch: java.lang.Throwable -> L55
                goto L58
            L55:
                r11 = move-exception
                goto Lca
            L58:
                if (r7 == 0) goto L5f
                int r9 = r7.size()     // Catch: java.lang.Throwable -> L55
                goto L60
            L5f:
                r9 = 0
            L60:
                r10 = 5
                if (r9 <= r10) goto L71
                if (r7 == 0) goto L71
                int r9 = r7.size()     // Catch: java.lang.Throwable -> L55
                int r9 = r9 - r4
                java.lang.Object r4 = r7.remove(r9)     // Catch: java.lang.Throwable -> L55
                r7.add(r1, r4)     // Catch: java.lang.Throwable -> L55
            L71:
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMTrackSuggestionsResult(r6)     // Catch: java.lang.Throwable -> L55
                r1.postValue(r7)     // Catch: java.lang.Throwable -> L55
                kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L55
                r8.b(r12)
                r5.refreshData()
                r11.f39524a = r12
                r11.f39525b = r12
                r11.f39526c = r12
                r11.f39528e = r2
                java.lang.Object r12 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$addSuggestedItemToPlaylist(r5, r3, r11)
                if (r12 != r0) goto L8f
            L8e:
                return r0
            L8f:
                com.apple.android.medialibrary.results.SVMediaError r12 = (com.apple.android.medialibrary.results.SVMediaError) r12
                com.apple.android.medialibrary.results.SVMediaError$a r11 = r12.code()
                com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r11 != r0) goto La9
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                r3.getTitle()
                com.apple.android.music.mediaapi.models.Playlist r11 = r5.getData()
                if (r11 == 0) goto Lc7
                r11.getTitle()
                goto Lc7
            La9:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.medialibrary.results.SVMediaError$a r11 = r12.code()
                r3.getTitle()
                com.apple.android.music.mediaapi.models.Playlist r12 = r5.getData()
                if (r12 == 0) goto Lbc
                r12.getTitle()
            Lbc:
                java.util.Objects.toString(r11)
                java.lang.Throwable r11 = new java.lang.Throwable
                r11.<init>()
                r11.fillInStackTrace()
            Lc7:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            Lca:
                r8.b(r12)
                throw r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {458}, m = "addSuggestedItemToPlaylist")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39535c;

        public g(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.g> r2) {
                r0 = this;
                r0.f39534b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39533a = r2
                int r2 = r1.f39535c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39535c = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r1.f39534b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$addSuggestedItemToPlaylist(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends androidx.paging.T.a<com.apple.android.music.mediaapi.models.MediaEntity> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39536a;

        public h(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1) {
                r0 = this;
                r0.f39536a = r1
                r0.<init>()
                return
        }

        @Override // androidx.paging.T.a
        public final void a(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                java.lang.String r0 = "itemAtEnd"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }

        @Override // androidx.paging.T.a
        public final void b(com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r1 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                java.lang.String r0 = "itemAtFront"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r1.f39536a
                r1.getUrl()
                r1.checkForCollabLink()
                r1.invalidateOptionsMenu()
                return
        }

        @Override // androidx.paging.T.a
        public final void c() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.f39536a
                r0.checkForCollabLink()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollabLink$2", f = "PlaylistViewModel.kt", l = {742}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39538b;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f39539a = null;

            static {
                    x6.b[] r0 = p472x6.b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    x6.b r1 = p472x6.b.JOINED     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    x6.b r1 = p472x6.b.PENDING     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    x6.b r1 = p472x6.b.NOT_JOINED     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    x6.b r1 = p472x6.b.UKNOWN     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.j.a.f39539a = r0
                    return
            }
        }

        public j(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.j> r2) {
                r0 = this;
                r0.f39538b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.f39538b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39537a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r5.f39538b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L4d
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.Playlist r6 = r2.getData()
                if (r6 == 0) goto L26
                r6.getId()
            L26:
                r2.getUrl()
                q9.l r6 = new q9.l
                r6.<init>()
                com.apple.android.music.mediaapi.models.Playlist r1 = r2.getData()
                if (r1 == 0) goto L39
                java.lang.String r1 = r1.getId()
                goto L3a
            L39:
                r1 = 0
            L3a:
                kotlin.jvm.internal.l.d(r1)
                java.lang.String r4 = r2.getUrl()
                kotlin.jvm.internal.l.d(r4)
                r5.f39537a = r3
                java.lang.Object r6 = r6.b(r1, r4, r5)
                if (r6 != r0) goto L4d
                return r0
            L4d:
                r9.b r6 = (p359r9.b) r6
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                java.util.Objects.toString(r6)
                com.apple.android.music.mediaapi.models.Error r5 = r6.f74873a
                if (r5 != 0) goto Lad
                int[] r5 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.j.a.f39539a
                x6.b r0 = r6.f74875c
                int r0 = r0.ordinal()
                r5 = r5[r0]
                if (r5 == r3) goto L128
                r0 = 2
                if (r5 == r0) goto L128
                r0 = 3
                if (r5 == r0) goto L83
                r6 = 4
                if (r5 != r6) goto L7d
                java.lang.String r5 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                java.lang.String r6 = "checkForCollabLink: CollabStatus unknown!"
                int r5 = android.util.Log.e(r5, r6)
                Nj.K.c(r5)
                goto L128
            L7d:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L83:
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                java.lang.Boolean r6 = r6.f74874b
                boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
                if (r5 == 0) goto L9d
                com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
                androidx.lifecycle.H r6 = r2.getCollabUpsellLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.f r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_OPENINVITATION
                r5.getClass()
                com.apple.android.music.utils.C4153i.B(r6, r0)
                goto L128
            L9d:
                com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
                androidx.lifecycle.H r6 = r2.getCollabUpsellLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.f r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_CLOSEINVITATION
                r5.getClass()
                com.apple.android.music.utils.C4153i.B(r6, r0)
                goto L128
            Lad:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.Error r5 = r6.f74873a
                r5.getCode()
                java.lang.String r5 = r5.getCode()
                if (r5 == 0) goto L11a
                int r6 = r5.hashCode()
                r0 = -1215942833(0xffffffffb7862f4f, float:-1.5996075E-5)
                if (r6 == r0) goto Lff
                r0 = -840997486(0xffffffffcddf6592, float:-4.6849696E8)
                if (r6 == r0) goto Le7
                r0 = 1353225353(0x50a89489, float:2.2626454E10)
                if (r6 == r0) goto Lcf
                goto L11a
            Lcf:
                java.lang.String r6 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
                boolean r5 = r5.equals(r6)
                if (r5 != 0) goto Ld8
                goto L11a
            Ld8:
                androidx.lifecycle.MutableLiveData r5 = r2.getErrorLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.i r6 = new com.apple.android.music.collection.mediaapi.viewmodel.i
                com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_USERS
                r6.<init>(r0)
                r5.postValue(r6)
                goto L128
            Le7:
                java.lang.String r6 = "COLLABORATION_MAX_PENDING_REQUEST"
                boolean r5 = r5.equals(r6)
                if (r5 != 0) goto Lf0
                goto L11a
            Lf0:
                androidx.lifecycle.MutableLiveData r5 = r2.getErrorLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.i r6 = new com.apple.android.music.collection.mediaapi.viewmodel.i
                com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_PENDING
                r6.<init>(r0)
                r5.postValue(r6)
                goto L128
            Lff:
                java.lang.String r6 = "CAN_JOIN_COLLABORATION_INVITE_EXPIRED"
                boolean r5 = r5.equals(r6)
                if (r5 != 0) goto L108
                goto L11a
            L108:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                androidx.lifecycle.MutableLiveData r5 = r2.getErrorLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.i r6 = new com.apple.android.music.collection.mediaapi.viewmodel.i
                com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_EXPIRED_INVITATION
                r6.<init>(r0)
                r5.postValue(r6)
                goto L128
            L11a:
                androidx.lifecycle.MutableLiveData r5 = r2.getErrorLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.i r6 = new com.apple.android.music.collection.mediaapi.viewmodel.i
                com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC
                r6.<init>(r0)
                r5.postValue(r6)
            L128:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollaborationPlaylistsInMediaLibrary$2", f = "PlaylistViewModel.kt", l = {1790}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39541b;

        public l(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.l> r2) {
                r0 = this;
                r0.f39541b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$l r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$l
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.f39541b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$l r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39540a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                zh.m r4 = com.apple.android.music.library.model.LibraryQueryHelper.isEmptyCollaborationPlaylists()
                r3.f39540a = r2
                java.lang.Object r4 = com.apple.android.music.utils.P0.a(r4, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                r4 = r4 ^ r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r3.f39541b
                boolean r0 = r3.getExistCollaborationPlaylists()
                if (r4 == r0) goto L3d
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$setExistCollaborationPlaylists$p(r3, r4)
                r3.invalidateOptionsMenu()
            L3d:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$clonePlWithNonCollaboratableContent$2", f = "PlaylistViewModel.kt", l = {1749}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39543b;

        public n(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.n> r2) {
                r0 = this;
                r0.f39543b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$n r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$n
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.f39543b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$n r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39542a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r6.f39543b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L39
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                java.lang.Long r7 = r2.getPersistentId()
                if (r7 == 0) goto L61
                q9.l r7 = new q9.l
                r7.<init>()
                java.lang.Long r1 = r2.getPersistentId()
                kotlin.jvm.internal.l.d(r1)
                long r4 = r1.longValue()
                r6.f39542a = r3
                java.lang.Object r7 = r7.d(r4, r6)
                if (r7 != r0) goto L39
                return r0
            L39:
                java.lang.Number r7 = (java.lang.Number) r7
                long r6 = r7.longValue()
                r0 = 0
                int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r0 <= 0) goto L61
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                java.lang.Long r0 = new java.lang.Long
                r0.<init>(r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$setNewlyClonedPid$p(r2, r0)
                com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
                androidx.lifecycle.H r1 = r2.getPlClonedMutableLiveData()
                java.lang.Long r2 = new java.lang.Long
                r2.<init>(r6)
                r0.getClass()
                com.apple.android.music.utils.C4153i.B(r1, r2)
            L61:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends androidx.paging.T.a<com.apple.android.music.mediaapi.models.MediaEntity> {
        @Override // androidx.paging.T.a
        public final void a(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                java.lang.String r0 = "itemAtEnd"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }

        @Override // androidx.paging.T.a
        public final void b(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                java.lang.String r0 = "itemAtFront"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }

        @Override // androidx.paging.T.a
        public final void c() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1", f = "PlaylistViewModel.kt", l = {579, 583, 617}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f39546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f39547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39548e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f39549f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f39550g;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$1", f = "PlaylistViewModel.kt", l = {605, 612}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f39552b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f39553c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f39554d;

            public a(boolean r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.a> r2) {
                    r0 = this;
                    r0.f39554d = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2, com.apple.android.music.mediaapi.repository.MediaApiResponse r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
                    r1 = this;
                    Qj.h r2 = (Qj.InterfaceC1833h) r2
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a
                    boolean r1 = r1.f39554d
                    r0.<init>(r1, r4)
                    r0.f39552b = r2
                    r0.f39553c = r3
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r1 = r0.invokeSuspend(r1)
                    return r1
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f39551a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1d
                    if (r1 == r3) goto L15
                    if (r1 != r2) goto Ld
                    goto L15
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    java.lang.Object r5 = r5.f39552b
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                    p020ai.r.b(r6)
                    goto L3e
                L1d:
                    p020ai.r.b(r6)
                    java.lang.Object r6 = r5.f39552b
                    Qj.h r6 = (Qj.InterfaceC1833h) r6
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r5.f39553c
                    boolean r4 = r5.f39554d
                    if (r4 == 0) goto L40
                    if (r1 == 0) goto L4b
                    boolean r2 = r1.isCommandCompleted()
                    if (r2 != r3) goto L4b
                    r5.f39552b = r1
                    r5.f39551a = r3
                    java.lang.Object r5 = r6.emit(r1, r5)
                    if (r5 != r0) goto L3d
                    goto L4a
                L3d:
                    r5 = r1
                L3e:
                    r1 = r5
                    goto L4b
                L40:
                    r5.f39552b = r1
                    r5.f39551a = r2
                    java.lang.Object r5 = r6.emit(r1, r5)
                    if (r5 != r0) goto L3d
                L4a:
                    return r0
                L4b:
                    r5 = 0
                    if (r1 == 0) goto L55
                    boolean r6 = r1.isCommandCompleted()
                    if (r6 != r3) goto L55
                    r5 = r3
                L55:
                    r5 = r5 ^ r3
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                    return r5
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd f39556b;

            public b(long r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4) {
                    r0 = this;
                    r0.<init>()
                    r0.f39555a = r3
                    r0.f39556b = r4
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                    java.lang.System.currentTimeMillis()
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    if (r5 == 0) goto Ld
                    r5.isCommandCompleted()
                Ld:
                    r6 = 0
                    if (r5 == 0) goto L1d
                    com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r5.getData()
                    if (r0 == 0) goto L1d
                    java.lang.Object r0 = p042bi.n.S(r0)
                    com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
                    goto L1e
                L1d:
                    r0 = r6
                L1e:
                    if (r5 == 0) goto L25
                    boolean r1 = r5.isCommandCompleted()
                    goto L26
                L25:
                    r1 = 0
                L26:
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    if (r5 == 0) goto L2e
                    r5.isCommandCompleted()
                L2e:
                    java.util.Objects.toString(r0)
                    boolean r0 = r0 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
                    com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = r4.f39556b
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r4 = r4.f39555a
                    if (r0 == 0) goto L5d
                    if (r1 != 0) goto L5d
                    Nj.r0 r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getPopulateLibraryArtwork$p(r4)
                    if (r0 == 0) goto L44
                    r0.a(r6)
                L44:
                    u3.a r0 = androidx.lifecycle.c0.a(r4)
                    Nj.D$a r1 = Nj.D.a.f13561a
                    com.apple.android.music.collection.mediaapi.viewmodel.s r3 = new com.apple.android.music.collection.mediaapi.viewmodel.s
                    r3.<init>(r1)
                    com.apple.android.music.collection.mediaapi.viewmodel.r r1 = new com.apple.android.music.collection.mediaapi.viewmodel.r
                    r1.<init>(r4, r5, r2, r6)
                    r5 = 2
                    Nj.J0 r5 = Nj.C1699g.c(r0, r3, r6, r1, r5)
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$setPopulateLibraryArtwork$p(r4, r5)
                    goto L6b
                L5d:
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                    java.util.concurrent.atomic.AtomicBoolean r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$isCatalogSubmitted(r4)
                    r0 = 1
                    r6.set(r0)
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$submitPlaylistResponse(r4, r5, r2)
                L6b:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, boolean r2, boolean r3, boolean r4, boolean r5, long r6, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p> r8) {
                r0 = this;
                r0.f39545b = r1
                r0.f39546c = r2
                r0.f39547d = r3
                r0.f39548e = r4
                r0.f39549f = r5
                r0.f39550g = r6
                r1 = 2
                r0.<init>(r1, r8)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
                r9 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p
                boolean r5 = r9.f39549f
                long r6 = r9.f39550g
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r9.f39545b
                boolean r2 = r9.f39546c
                boolean r3 = r9.f39547d
                boolean r4 = r9.f39548e
                r8 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r8)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39544a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r7.f39545b
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                p020ai.r.b(r8)
                goto Ld4
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                p020ai.r.b(r8)
                goto L68
            L22:
                p020ai.r.b(r8)
                goto L50
            L26:
                p020ai.r.b(r8)
                java.lang.String r8 = r2.getUrl()
                if (r8 == 0) goto L5b
                boolean r1 = Gj.A.Q(r8)
                if (r1 == 0) goto L36
                goto L5b
            L36:
                android.net.Uri r8 = android.net.Uri.parse(r8)
                java.util.List r8 = r8.getPathSegments()
                java.lang.String r1 = "library-mix"
                boolean r8 = r8.contains(r1)
                if (r8 == 0) goto L5b
                r7.f39544a = r5
                java.lang.Object r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$resolveFavoritesPlaylistId(r2, r7)
                if (r8 != r0) goto L50
                goto Ld3
            L50:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L5b
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L5b:
                r7.f39544a = r4
                boolean r8 = r7.f39546c
                boolean r1 = r7.f39547d
                java.lang.Object r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getQueryCommand(r2, r8, r1, r7)
                if (r8 != r0) goto L68
                goto Ld3
            L68:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r8
                boolean r1 = r7.f39548e
                r8.setIgnoreCache(r1)
                r8.setForceRefresh(r1)
                boolean r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getPlaylistUpdatedLocally$p(r2)
                if (r1 == 0) goto La0
                java.util.Set r1 = r8.getSources()
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r5)
                boolean r1 = r1.contains(r4)
                if (r1 == 0) goto La0
                java.util.Set r1 = r8.getSources()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Set r1 = p042bi.v.Q0(r1)
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r5)
                r1.remove(r4)
                java.util.Set r1 = p042bi.v.R0(r1)
                r8.setSources(r1)
            La0:
                java.util.concurrent.atomic.AtomicBoolean r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$isCatalogSubmitted(r2)
                r4 = 0
                r1.set(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                Qj.g r1 = r1.queryEntityWithFlow(r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a
                boolean r5 = r7.f39549f
                r6 = 0
                r4.<init>(r5, r6)
                Qj.M r5 = new Qj.M
                r5.<init>(r1, r4, r6)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r5)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$b r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$b
                long r5 = r7.f39550g
                r4.<init>(r5, r2, r8)
                r7.f39544a = r3
                java.lang.Object r7 = r1.collect(r4, r7)
                if (r7 != r0) goto Ld4
            Ld3:
                return r0
            Ld4:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {903}, m = "getQueryCommand")
    public static final class q extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.Playlist f39558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f39559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39561e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39562f;

        public q(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.q> r2) {
                r0 = this;
                r0.f39561e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39560d = r2
                int r2 = r1.f39562f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39562f = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r1.f39561e
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getQueryCommand(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getUserPlaylistSuggestions$2", f = "PlaylistViewModel.kt", l = {1011, 1903}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse f39563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f39564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Zj.a f39565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39566d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39567e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.util.LinkedHashMap f39568f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ jk.B f39569g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f39570h;

        public s(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, java.util.LinkedHashMap r2, jk.B r3, boolean r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f39567e = r1
                r0.f39568f = r2
                r0.f39569g = r3
                r0.f39570h = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$s r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$s
                jk.B r3 = r6.f39569g
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r6.f39567e
                java.util.LinkedHashMap r2 = r6.f39568f
                boolean r4 = r6.f39570h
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
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$s r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.s) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39566d
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r6.f39567e
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1a
                Zj.a r0 = r6.f39565c
                java.util.ArrayList r1 = r6.f39564b
                com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r6 = r6.f39563a
                p020ai.r.b(r7)
                goto L87
            L1a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L22:
                p020ai.r.b(r7)
                goto L3a
            L26:
                p020ai.r.b(r7)
                w9.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMediaApi$p(r2)
                r6.f39566d = r4
                java.util.LinkedHashMap r1 = r6.f39568f
                jk.B r4 = r6.f39569g
                java.lang.Object r7 = r7.p(r1, r4, r6)
                if (r7 != r0) goto L3a
                goto L84
            L3a:
                com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r7
                if (r7 == 0) goto L43
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r7.getSuggestedEntities()
                goto L44
            L43:
                r1 = r5
            L44:
                if (r1 == 0) goto Lce
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r7.getSuggestedEntities()
                if (r1 == 0) goto L57
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
                goto L58
            L57:
                r1 = r5
            L58:
                if (r1 == 0) goto Lce
                boolean r1 = r6.f39570h
                if (r1 == 0) goto Lae
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMTrackSuggestionsResult(r2)
                java.lang.Object r1 = r1.getValue()
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto L71
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.ArrayList r1 = p042bi.v.O0(r1)
                goto L72
            L71:
                r1 = r5
            L72:
                Zj.a r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMutex$p(r2)
                r6.f39563a = r7
                r6.f39564b = r1
                r6.f39565c = r4
                r6.f39566d = r3
                java.lang.Object r6 = r4.a(r6)
                if (r6 != r0) goto L85
            L84:
                return r0
            L85:
                r6 = r7
                r0 = r4
            L87:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = r6.getSuggestedEntities()     // Catch: java.lang.Throwable -> L9d
                if (r6 == 0) goto L9f
                com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()     // Catch: java.lang.Throwable -> L9d
                if (r6 == 0) goto L9f
                java.util.ArrayList r6 = p042bi.n.p0(r6)     // Catch: java.lang.Throwable -> L9d
                if (r1 == 0) goto L9f
                r1.addAll(r6)     // Catch: java.lang.Throwable -> L9d
                goto L9f
            L9d:
                r6 = move-exception
                goto Laa
            L9f:
                r0.b(r5)
                androidx.lifecycle.MutableLiveData r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMTrackSuggestionsResult(r2)
                r6.postValue(r1)
                goto Lce
            Laa:
                r0.b(r5)
                throw r6
            Lae:
                androidx.lifecycle.MutableLiveData r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getMTrackSuggestionsResult(r2)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r7.getSuggestedEntities()
                if (r7 == 0) goto Lc2
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                if (r7 == 0) goto Lc2
                java.util.ArrayList r5 = p042bi.n.p0(r7)
            Lc2:
                r6.postValue(r5)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r6 = r2.getSuggestionsDataImpressions()
                if (r6 == 0) goto Lce
                r6.clearSuggestionsData()
            Lce:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t<T> implements Dh.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39571a;

        public t(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f39571a = r1
                return
        }

        @Override // Dh.h
        public final boolean test(java.lang.Object r5) {
                r4 = this;
                v6.c r5 = (p434v6.c) r5
                java.lang.String r0 = "libraryEntityChangedEvent"
                kotlin.jvm.internal.l.g(r5, r0)
                r0 = 4
                int r1 = r5.f77403b
                if (r1 != r0) goto L2c
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r4 = r4.f39571a
                com.apple.android.music.mediaapi.models.Playlist r0 = r4.getData()
                if (r0 == 0) goto L2c
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
                if (r0 == 0) goto L2c
                long r0 = r0.getPersistentId()
                long r2 = r5.f77402a
                int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r5 != 0) goto L2c
                com.apple.android.music.mediaapi.models.Playlist r4 = r4.getData()
                if (r4 == 0) goto L2c
                r4 = 1
                return r4
            L2c:
                r4 = 0
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39572a;

        public u(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f39572a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r3) {
                r2 = this;
                v6.c r3 = (p434v6.c) r3
                java.lang.String r0 = "changeEvent"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                r3.toString()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r2.f39572a
                com.apple.android.music.mediaapi.models.Playlist r0 = r2.getData()
                if (r0 == 0) goto L23
                boolean r0 = r0.isCollaborated()
                r1 = 1
                if (r0 != r1) goto L23
                v6.d r0 = p434v6.d.UPDATED_PLAYLIST
                v6.d r3 = r3.f77404c
                if (r3 != r0) goto L23
                goto L24
            L23:
                r1 = 0
            L24:
                r2.reloadData(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {1292}, m = "onTrackAddedToLibrary")
    public static final class v extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f39574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39576d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39577e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39578f;

        public v(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.v> r2) {
                r0 = this;
                r0.f39577e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f39576d = r3
                int r3 = r2.f39578f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f39578f = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r2.f39577e
                java.lang.Object r2 = r1.onTrackAddedToLibrary(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$reloadData$2", f = "PlaylistViewModel.kt", l = {360}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39580b;

        public x(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.x> r2) {
                r0 = this;
                r0.f39580b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$x r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$x
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.f39580b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$x r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.x) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39579a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f39579a = r2
                ja.E0 r4 = p202ja.T0.e()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60562e
                java.lang.Object r4 = r4.e(r2, r1, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 != 0) goto L36
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r3.f39580b
                r3.checkForCollaborationPlaylistsInMediaLibrary()
            L36:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel", f = "PlaylistViewModel.kt", l = {841}, m = "resolveFavoritesPlaylistId")
    public static final class y extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel f39583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39584d;

        public y(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.y> r2) {
                r0 = this;
                r0.f39583c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39582b = r2
                int r2 = r1.f39584d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39584d = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r1.f39583c
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$resolveFavoritesPlaylistId(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.access$getTAG$cp()
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.Companion = r0
            return
    }

    public PlaylistViewModel(com.apple.android.music.viewmodel.a r9, com.apple.android.music.viewmodel.a r10, com.apple.android.music.library2.LibraryViewModel r11, com.apple.android.music.viewmodel.c r12, com.apple.android.music.figarometrics.events.PageRenderEvent r13) {
            r8 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r12, r0)
            r8.<init>(r9, r10, r11, r12)
            java.lang.String r9 = "contributors"
            java.lang.String r10 = "friends-who-listened"
            java.lang.String r11 = "collaborators"
            java.lang.String[] r9 = new java.lang.String[]{r10, r11, r9}
            java.util.List r9 = p042bi.o.t(r9)
            r8.viewsDirectlyRelatedContent = r9
            r9 = 0
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r8.persistentId = r9
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.selectedItemIds = r9
            r9 = 1
            r8.queryCollaborationData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.errorLiveData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.playlistLoadLiveData = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.invalidateOptionMenuLiveData = r9
            androidx.lifecycle.MediatorLiveData r9 = new androidx.lifecycle.MediatorLiveData
            r9.<init>()
            r8.searchBottomLoadingAnimationLiveData = r9
            androidx.lifecycle.MediatorLiveData r9 = new androidx.lifecycle.MediatorLiveData
            r9.<init>()
            r8.result = r9
            com.apple.android.music.viewmodel.SingleLiveEventObservable r9 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r9.<init>()
            r8.collabUpsellLiveData = r9
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.playlistSources = r9
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r9 = r9.getMediaApiWithHTTPCache()
            r8.mediaApi = r9
            Vb.O r9 = new Vb.O
            r10 = 1
            r9.<init>(r10)
            ai.t r9 = p020ai.l.b(r9)
            r8.mTrackSuggestionsResult$delegate = r9
            androidx.lifecycle.MediatorLiveData r9 = new androidx.lifecycle.MediatorLiveData
            r9.<init>()
            r8.searchResultsMediatorLiveData = r9
            java.lang.String r9 = "featured-artists"
            java.lang.String[] r9 = new java.lang.String[]{r9}
            java.util.ArrayList r9 = p042bi.o.v(r9)
            r8.views = r9
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r9 = "offset"
            java.lang.String r10 = "0"
            r0.<init>(r9, r10)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r9 = "limit[tracks]"
            java.lang.String r10 = "100"
            r1.<init>(r9, r10)
            java.lang.String r9 = "extendedAssetUrls"
            java.lang.String r10 = "offers"
            java.lang.String r11 = "editorialArtwork"
            java.lang.String r12 = "editorialVideo"
            java.lang.String r2 = "followState"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10, r11, r12, r2}
            java.util.List r9 = p042bi.o.t(r9)
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r9 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r10 = "extend"
            r2.<init>(r10, r9)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r9 = "fields[albums]"
            r3.<init>(r9, r12)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r9 = "include[songs]"
            java.lang.String r10 = "albums"
            r4.<init>(r9, r10)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r9 = "include"
            java.lang.String r10 = "tracks,curator"
            r5.<init>(r9, r10)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r9 = "omit[resource]"
            java.lang.String r10 = "autos"
            r6.<init>(r9, r10)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r0, r1, r2, r3, r4, r5, r6}
            java.util.LinkedHashMap r9 = p042bi.H.t(r9)
            r8.extraMap = r9
            r8.metricsPageRenderEvent = r13
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            java.util.Set r10 = r8.getSelectedItemIds()
            r9.<init>(r10)
            r8.selectedItemSateLiveData = r9
            com.apple.android.music.viewmodel.SingleLiveEventObservable r9 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r9.<init>()
            r8.plClonedMutableLiveData = r9
            b9.g r9 = new b9.g
            r10 = 1
            r9.<init>(r10)
            ai.t r9 = p020ai.l.b(r9)
            r8.generalDisposableDelegate = r9
            androidx.lifecycle.MutableLiveData r9 = new androidx.lifecycle.MutableLiveData
            r9.<init>()
            r8.rawPlaylistLiveData = r9
            r8.observablePlaylist = r9
            Zj.c r9 = Zj.d.a()
            r8.mutex = r9
            Nj.D$a r9 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$B r10 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$B
            r10.<init>(r9)
            r8.getPlaylistErrorHandler = r10
            com.apple.android.music.collection.mediaapi.viewmodel.q r9 = new com.apple.android.music.collection.mediaapi.viewmodel.q
            r10 = 0
            r9.<init>(r8, r10)
            r8.liveDataObserver = r9
            com.apple.android.music.collection.mediaapi.fragment.i r9 = new com.apple.android.music.collection.mediaapi.fragment.i
            r10 = 1
            r9.<init>(r8, r10)
            r8.liveSearchDataObserver = r9
            return
    }

    public static final /* synthetic */ java.lang.Object access$addSuggestedItemToPlaylist(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.addSuggestedItemToPlaylist(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$fetchLibraryArtworksIfNeeded(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.fetchLibraryArtworksIfNeeded(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMTrackSuggestionsResult(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMTrackSuggestionsResult()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            w9.a r0 = r0.mediaApi
            return r0
    }

    public static final /* synthetic */ Zj.a access$getMutex$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            Zj.a r0 = r0.mutex
            return r0
    }

    public static final /* synthetic */ boolean access$getPlaylistUpdatedLocally$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            boolean r0 = r0.playlistUpdatedLocally
            return r0
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$getPopulateLibraryArtwork$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            Nj.r0 r0 = r0.populateLibraryArtwork
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getQueryCommand(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, boolean r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.getQueryCommand(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$isCatalogSubmitted(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isCatalogSubmitted()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$resolveFavoritesPlaylistId(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.resolveFavoritesPlaylistId(r1)
            return r0
    }

    public static final /* synthetic */ void access$setExistCollaborationPlaylists$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, boolean r1) {
            r0.existCollaborationPlaylists = r1
            return
    }

    public static final /* synthetic */ void access$setNewlyClonedPid$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, java.lang.Long r1) {
            r0.newlyClonedPid = r1
            return
    }

    public static final /* synthetic */ void access$setPopulateLibraryArtwork$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, Nj.InterfaceC1721r0 r1) {
            r0.populateLibraryArtwork = r1
            return
    }

    public static final /* synthetic */ void access$submitPlaylistResponse(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2) {
            r0.submitPlaylistResponse(r1, r2)
            return
    }

    private final void addItemToMainPlaylistItemsWithIndex(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            r3 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.getData()
            java.lang.String r1 = "tracks"
            r2 = 0
            if (r0 == 0) goto L22
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L22
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L22
            java.util.ArrayList r0 = p042bi.n.p0(r0)
            goto L23
        L22:
            r0 = r2
        L23:
            if (r5 >= 0) goto L26
            goto L6c
        L26:
            if (r0 == 0) goto L2b
            r0.add(r5, r4)
        L2b:
            if (r0 == 0) goto L37
            r4 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r4
            goto L38
        L37:
            r4 = r2
        L38:
            java.util.LinkedHashMap r5 = C9.G.h(r4, r2)
            r3.idsToIndex = r5
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.getData()
            if (r0 == 0) goto L55
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L55
            r0.setIdsToIndex(r5)
        L55:
            com.apple.android.music.mediaapi.models.Playlist r3 = r3.getData()
            if (r3 == 0) goto L6c
            java.util.Map r3 = r3.getRelationships()
            if (r3 == 0) goto L6c
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L6c
            r3.setEntities(r4)
        L6c:
            return
    }

    private final java.lang.Object addSuggestedItemToPlaylist(com.apple.android.music.mediaapi.models.MediaEntity r8, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.SVMediaError> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.g
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$g r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.g) r0
            int r1 = r0.f39535c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39535c = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$g r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$g
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f39533a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39535c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r9)
            goto L95
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            p020ai.r.b(r9)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r9 = r7.suggestionsDataImpressions
            if (r9 == 0) goto L3f
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r2 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED
            java.lang.String r2 = r2.getTitle()
            r9.addSelectedSuggestion(r8, r2)
        L3f:
            com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r2 = M6.d.b.ID_TYPE_PID
            java.lang.Long r4 = r7.getPersistentId()
            if (r4 == 0) goto L4e
            long r4 = r4.longValue()
            goto L50
        L4e:
            r4 = 0
        L50:
            M6.d r6 = new M6.d
            r6.<init>(r9, r2, r4)
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r9 = r6.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r9 = r9.get()
            r9.setFromCollectionLibrary(r3)
            com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r9 = Xa.c.c()
            if (r9 == 0) goto L6e
            java.lang.String r9 = r9.getSocialProfileId()
            goto L70
        L6e:
            java.lang.String r9 = ""
        L70:
            r7.setShouldSyncPlaylistToCloud(r3)
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            if (r7 == 0) goto L9b
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            boolean r2 = r7.isReady()
            if (r2 != 0) goto L82
            goto L9b
        L82:
            r2 = 0
            com.apple.android.music.model.CollectionItemView r8 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r8, r2, r3, r2)
            r2 = 0
            zh.m r7 = r7.T(r6, r8, r9, r2)
            r0.f39535c = r3
            java.lang.Object r9 = com.apple.android.music.utils.P0.a(r7, r0)
            if (r9 != r1) goto L95
            return r1
        L95:
            java.lang.String r7 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r9, r7)
            return r9
        L9b:
            com.apple.android.medialibrary.results.SVMediaError r7 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r8 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidMLInstance
            r7.<init>(r8)
            return r7
    }

    public static /* synthetic */ Ah.a b() {
            Ah.a r0 = generalDisposableDelegate$lambda$2()
            return r0
    }

    private final androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> buildPlaylistPageList(p318p7.c r9) {
            r8 = this;
            androidx.paging.T$d r3 = r8.getPagedListConfig()
            java.lang.String r0 = "dataSourceFactory"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r3, r0)
            Nj.k0 r1 = Nj.C1708k0.f13636a
            r.b r0 = p349r.c.f74651e
            Nj.C r7 = Ei.N.d(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$h r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$h
            r4.<init>(r8)
            T4.x0 r5 = new T4.x0
            androidx.paging.i r8 = new androidx.paging.i
            r8.<init>(r7, r9)
            r5.<init>(r7, r8)
            androidx.paging.LivePagedList r0 = new androidx.paging.LivePagedList
            r.a r8 = p349r.c.f74650d
            Nj.C r6 = Ei.N.d(r8)
            r2 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData c() {
            androidx.lifecycle.MutableLiveData r0 = mTrackSuggestionsResult_delegate$lambda$1()
            return r0
    }

    private final void cancelSearchJobListeners() {
            r3 = this;
            Nj.r0 r0 = r3.jobSearchResults
            r1 = 0
            if (r0 == 0) goto L14
            boolean r0 = r0.e0()
            if (r0 != 0) goto L14
            Nj.r0 r0 = r3.jobSearchResults
            if (r0 == 0) goto L12
            r0.a(r1)
        L12:
            r3.jobSearchResults = r1
        L14:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r3.playlistLoadLiveData
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            if (r0 == 0) goto L2d
            androidx.lifecycle.MutableLiveData r0 = r0.getMediaApiResponseEventLiveData()
            if (r0 == 0) goto L2d
            androidx.lifecycle.K<A9.a> r2 = r3.searchPageObserver
            if (r2 == 0) goto L2d
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r2 = r3.searchBottomLoadingAnimationLiveData
            r2.removeSource(r0)
        L2d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r3.getPlaylistMediaApiResponse()
            if (r0 == 0) goto L45
            androidx.lifecycle.MutableLiveData r0 = r0.getMediaApiResponseEventLiveData()
            if (r0 == 0) goto L45
            androidx.lifecycle.K<A9.a> r2 = r3.searchPageObserver
            if (r2 == 0) goto L47
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r2 = r3.searchBottomLoadingAnimationLiveData
            r2.removeSource(r0)
            r3.searchPageObserver = r1
            goto L47
        L45:
            r3.searchPageObserver = r1
        L47:
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r3.getPlaylistSearchSession()
            if (r0 == 0) goto L5b
            androidx.lifecycle.H r0 = r0.searchResultsResponseObservable()
            if (r0 == 0) goto L5b
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r2 = r3.searchResultsMediatorLiveData
            r2.removeSource(r0)
            r3.searchResultObserver = r1
            return
        L5b:
            r3.searchResultObserver = r1
            return
    }

    private final boolean collabApproveLink(java.lang.String r2) {
            r1 = this;
            r1 = 0
            if (r2 != 0) goto L4
            return r1
        L4:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "a"
            java.lang.String r2 = r2.getQueryParameter(r0)
            java.lang.String r0 = "pending"
            boolean r1 = Gj.w.y(r2, r0, r1)
            return r1
    }

    private final void createSearchPagedList(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r11) {
            r10 = this;
            r10.removePageLiveDataObservers()
            p7.e r0 = new p7.e
            u3.a r1 = androidx.lifecycle.c0.a(r10)
            r0.<init>(r11, r1)
            r10.searchDataSourceFactory = r0
            androidx.paging.T$d r5 = r10.getPagedListConfig()
            java.lang.String r11 = "config"
            kotlin.jvm.internal.l.g(r5, r11)
            Nj.k0 r3 = Nj.C1708k0.f13636a
            r.b r11 = p349r.c.f74651e
            Nj.C r9 = Ei.N.d(r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$o r6 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$o
            r6.<init>()
            T4.x0 r7 = new T4.x0
            androidx.paging.i r11 = new androidx.paging.i
            r11.<init>(r9, r0)
            r7.<init>(r9, r11)
            androidx.paging.LivePagedList r2 = new androidx.paging.LivePagedList
            r.a r11 = p349r.c.f74650d
            Nj.C r8 = Ei.N.d(r11)
            r4 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.playlistSearchLiveData = r2
            r10.registerSearchPageLiveDataObserver()
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, androidx.paging.T r1) {
            liveSearchDataObserver$lambda$12(r0, r1)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, A9.a r1) {
            registerPlaylistSearchPageListener$lambda$31(r0, r1)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, androidx.paging.T r1) {
            liveDataObserver$lambda$11(r0, r1)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1) {
            registerPlaylistSearchListener$lambda$34(r0, r1)
            return
    }

    private static final Ah.a generalDisposableDelegate$lambda$2() {
            Ah.a r0 = new Ah.a
            r0.<init>()
            return r0
    }

    private final com.apple.android.music.mediaapi.models.Song getEmptyMediaEntity() {
            r1 = this;
            com.apple.android.music.mediaapi.models.Song r1 = new com.apple.android.music.mediaapi.models.Song
            java.lang.String r0 = "empty_entity_id"
            r1.<init>(r0)
            return r1
    }

    private final Ah.a getGeneralDisposable() {
            r0 = this;
            ai.k<Ah.a> r0 = r0.generalDisposableDelegate
            java.lang.Object r0 = r0.getValue()
            Ah.a r0 = (Ah.a) r0
            return r0
    }

    private static java.lang.Object getGeneralDisposable$delegate(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0) {
            ai.k<Ah.a> r0 = r0.generalDisposableDelegate
            return r0
    }

    public static /* synthetic */ void getLaunchMode$annotations() {
            return
    }

    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getMTrackSuggestionsResult() {
            r0 = this;
            ai.k r0 = r0.mTrackSuggestionsResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.paging.T.d getPagedListConfig() {
            r1 = this;
            androidx.paging.T$d$a r1 = new androidx.paging.T$d$a
            r1.<init>()
            r0 = 0
            r1.f32621d = r0
            r0 = 40
            r1.f32620c = r0
            r0 = 60
            r1.f32619b = r0
            r0 = 100
            r1.b(r0)
            androidx.paging.T$d r1 = r1.a()
            return r1
    }

    public static /* synthetic */ void getPlaylistData$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, boolean r2, boolean r3, boolean r4, boolean r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.getPlaylistData(r2, r3, r4, r5)
            return
    }

    private final com.apple.android.music.mediaapi.repository.MediaApiResponse getPlaylistMediaApiResponse() {
            r2 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r2 = r2.getPlaylistSearchSession()
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r2 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L14
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r2.getMediaApiResponse()
            return r2
        L14:
            return r1
    }

    private final synchronized com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession getPlaylistSearchSession() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r4.searchSession     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L30
            com.apple.android.music.mediaapi.models.Playlist r0 = r4.getData()     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L30
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r4.playlistLoadLiveData     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L2e
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L30
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Throwable -> L2e
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()     // Catch: java.lang.Throwable -> L2e
            u3.a r2 = androidx.lifecycle.c0.a(r4)     // Catch: java.lang.Throwable -> L2e
            boolean r3 = r4.isShowOfflineContentOnly()     // Catch: java.lang.Throwable -> L2e
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L2e
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r1.createMediaApiPlaylistSearchSession(r2, r0, r3)     // Catch: java.lang.Throwable -> L2e
            r4.searchSession = r0     // Catch: java.lang.Throwable -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L34
        L30:
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r4.searchSession     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r4)
            return r0
        L34:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
            throw r0
    }

    private final java.lang.Object getQueryCommand(boolean r11, boolean r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd> r13) {
            r10 = this;
            boolean r12 = r13 instanceof com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.q
            if (r12 == 0) goto L13
            r12 = r13
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$q r12 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.q) r12
            int r0 = r12.f39562f
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r12.f39562f = r0
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$q r12 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$q
            r12.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r12.f39560d
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f39562f
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            boolean r11 = r12.f39559c
            com.apple.android.music.mediaapi.models.Playlist r10 = r12.f39558b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r12 = r12.f39557a
            p020ai.r.b(r13)
            r9 = r13
            r13 = r10
            r10 = r12
            r12 = r9
            goto Lf6
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            p020ai.r.b(r13)
            java.lang.String r13 = r10.getUrl()
            boolean r13 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.b(r13)
            if (r13 == 0) goto L78
            java.util.Map<java.lang.String, java.lang.String> r11 = r10.extraMap
            java.lang.String r12 = r10.getId()
            kotlin.jvm.internal.l.d(r12)
            java.lang.String r13 = "filter[personal-mix]"
            r11.put(r13, r12)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r11 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r11.<init>()
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r2)
            java.util.Set r12 = G.b.m(r12)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r11 = r11.withSources(r12)
            java.lang.String r12 = "playlists"
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r11 = r11.withPath(r12)
            java.util.Map<java.lang.String, java.lang.String> r10 = r10.extraMap
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = r11.withUrlQueryParams(r10)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r10 = r10.build()
            return r10
        L78:
            java.lang.Long r13 = r10.getPersistentId()
            if (r13 == 0) goto La0
            java.lang.Long r13 = r10.getPersistentId()
            if (r13 != 0) goto L85
            goto L8f
        L85:
            long r3 = r13.longValue()
            r5 = 0
            int r13 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r13 == 0) goto La0
        L8f:
            com.apple.android.music.mediaapi.models.LibraryPlaylist r13 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            java.lang.Long r1 = r10.getPersistentId()
            kotlin.jvm.internal.l.d(r1)
            long r3 = r1.longValue()
            r13.<init>(r3)
            goto Lde
        La0:
            java.lang.String r13 = r10.getCloudId()
            if (r13 == 0) goto Lba
            int r13 = r13.length()
            if (r13 != 0) goto Lad
            goto Lba
        Lad:
            com.apple.android.music.mediaapi.models.LibraryPlaylist r13 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            java.lang.String r1 = r10.getCloudId()
            kotlin.jvm.internal.l.d(r1)
            r13.<init>(r1)
            goto Lde
        Lba:
            java.lang.String r13 = r10.getId()
            if (r13 == 0) goto Lcd
            com.apple.android.music.mediaapi.models.Playlist r13 = new com.apple.android.music.mediaapi.models.Playlist
            java.lang.String r1 = r10.getId()
            kotlin.jvm.internal.l.d(r1)
            r13.<init>(r1)
            goto Lde
        Lcd:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r13 = r10.errorLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r3 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY
            r1.<init>(r3)
            r13.postValue(r1)
            com.apple.android.music.mediaapi.models.Playlist r13 = new com.apple.android.music.mediaapi.models.Playlist
            r13.<init>()
        Lde:
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r1 = r1.getType()
            r13.setType(r1)
            r12.f39557a = r10
            r12.f39558b = r13
            r12.f39559c = r11
            r12.f39562f = r2
            java.lang.Object r12 = p202ja.T0.g(r12)
            if (r12 != r0) goto Lf6
            return r0
        Lf6:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L10d
            java.util.List<java.lang.String> r12 = r10.views
            java.lang.String r0 = "friends-who-listened"
            boolean r12 = r12.contains(r0)
            if (r12 != 0) goto L10d
            java.util.List<java.lang.String> r12 = r10.views
            r12.add(r0)
        L10d:
            boolean r12 = r10.isAddMusicMode
            r0 = 0
            if (r12 != 0) goto L1aa
            java.lang.String r12 = r10.getUrl()
            if (r12 == 0) goto L167
            boolean r1 = Gj.A.Q(r12)
            if (r1 == 0) goto L11f
            goto L167
        L11f:
            android.net.Uri r12 = android.net.Uri.parse(r12)
            java.util.List r12 = r12.getPathSegments()
            java.lang.String r1 = "getPathSegments(...)"
            kotlin.jvm.internal.l.f(r12, r1)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L132:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L167
            java.lang.Object r1 = r12.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "friends-mix"
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 != 0) goto L151
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r3 = "pl.pm"
            boolean r1 = Gj.w.E(r1, r3, r0)
            if (r1 == 0) goto L132
        L151:
            java.util.List<java.lang.String> r12 = r10.views
            java.lang.String r1 = "contributors"
            boolean r12 = r12.contains(r1)
            if (r12 != 0) goto L160
            java.util.List<java.lang.String> r12 = r10.views
            r12.add(r1)
        L160:
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.lang.String r3 = "meta[playlists:tracks]"
            r12.put(r3, r1)
        L167:
            boolean r12 = r10.queryCollaborationData
            if (r12 == 0) goto L193
            java.util.List<java.lang.String> r12 = r10.views
            java.lang.String r1 = "collaborators"
            boolean r12 = r12.contains(r1)
            if (r12 != 0) goto L17a
            java.util.List<java.lang.String> r12 = r10.views
            r12.add(r1)
        L17a:
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.lang.String r3 = "with"
            java.lang.String r4 = "lightProfiles"
            r12.put(r3, r4)
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.lang.String r3 = "extend[social-profiles]"
            java.lang.String r4 = "isOnboarded, followState"
            r12.put(r3, r4)
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.lang.String r3 = "associate[playlists:tracks]"
            r12.put(r3, r1)
        L193:
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.util.List<java.lang.String> r1 = r10.views
            r3 = r1
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r6 = 0
            r7 = 0
            java.lang.String r4 = ","
            r5 = 0
            r8 = 62
            java.lang.String r1 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "views"
            r12.put(r3, r1)
        L1aa:
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.lang.String r1 = "relate[songs]"
            java.lang.String r3 = "artists,albums"
            r12.put(r1, r3)
            java.util.Map<java.lang.String, java.lang.String> r12 = r10.extraMap
            java.lang.String r1 = "relate[music-videos]"
            r12.put(r1, r3)
            N6.f$a r12 = new N6.f$a
            r12.<init>()
            r12.f13181f = r0
            boolean r1 = r10.isShowOfflineContentOnly()
            if (r1 == 0) goto L1cb
            N6.g$a r1 = N6.g.a.Downloaded
            r12.f13178c = r1
        L1cb:
            boolean r1 = r10.isEditingCollaborativePlaylist
            boolean r3 = r10.isAddMusicMode
            if (r1 == 0) goto L1d4
            if (r3 == 0) goto L1d4
            r0 = r2
        L1d4:
            r12.l = r0
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r0.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.forEntity(r13)
            N6.f r1 = new N6.f
            r1.<init>(r12)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r12 = r0.withMediaLibraryQueryParams(r1)
            java.util.Map<java.lang.String, java.lang.String> r0 = r10.extraMap
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r12 = r12.withUrlQueryParams(r0)
            boolean r13 = r13 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            r0 = 2
            if (r13 == 0) goto L219
            boolean r1 = r10.isShowOfflineContentOnly()
            if (r1 != 0) goto L20f
            if (r11 == 0) goto L1fc
            goto L20f
        L1fc:
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r0)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r2)
            java.lang.Integer[] r11 = new java.lang.Integer[]{r11, r1}
            java.util.Set r11 = p042bi.n.q0(r11)
            goto L244
        L20f:
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r0)
            java.util.Set r11 = G.b.m(r11)
            goto L244
        L219:
            int r11 = r10.getLaunchMode()
            if (r11 != 0) goto L232
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r2)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            java.lang.Integer[] r11 = new java.lang.Integer[]{r11, r1}
            java.util.Set r11 = p042bi.n.q0(r11)
            goto L244
        L232:
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r0)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r2)
            java.lang.Integer[] r11 = new java.lang.Integer[]{r11, r1}
            java.util.Set r11 = p042bi.n.q0(r11)
        L244:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r11 = r12.withSources(r11)
            r12 = 8
            r1 = 4
            if (r13 == 0) goto L281
            boolean r10 = r10.isShowOfflineContentOnly()
            if (r10 == 0) goto L25d
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r2)
            java.util.Set r10 = G.b.m(r10)
            goto L29d
        L25d:
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r2)
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r12)
            java.lang.Integer r12 = new java.lang.Integer
            r3 = 16
            r12.<init>(r3)
            java.lang.Integer[] r10 = new java.lang.Integer[]{r10, r2, r0, r1, r12}
            java.util.Set r10 = p042bi.n.q0(r10)
            goto L29d
        L281:
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r2)
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r1)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r12)
            java.lang.Integer[] r10 = new java.lang.Integer[]{r10, r2, r0, r1}
            java.util.Set r10 = p042bi.n.q0(r10)
        L29d:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = r11.withMergeStrategy(r10)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = r10.withQueryResults(r13)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r10 = r10.build()
            return r10
    }

    public static /* synthetic */ java.lang.Object getQueryCommand$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, boolean r2, boolean r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r3 = r0
        Lb:
            java.lang.Object r1 = r1.getQueryCommand(r2, r3, r4)
            return r1
    }

    private final java.util.Map<java.lang.String, java.lang.Integer> getSearchIdsToIndexForSearch() {
            r1 = this;
            p7.e r0 = r1.searchDataSourceFactory
            if (r0 == 0) goto L7
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r1.idsToIndexSearch
            return r1
        L7:
            r1 = 0
            return r1
    }

    private final boolean hasAdditionalPages() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.getData()
            r1 = 0
            if (r0 == 0) goto L16
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = r2.playlistLoadLiveData
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            if (r2 == 0) goto L16
            boolean r2 = r2.hasAdditionalPages()
            return r2
        L16:
            return r1
    }

    private final boolean isCollabJoinLink(java.lang.String r2) {
            r1 = this;
            r1 = 0
            if (r2 != 0) goto L4
            return r1
        L4:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "a"
            java.lang.String r2 = r2.getQueryParameter(r0)
            java.lang.String r0 = "join"
            boolean r1 = Gj.w.y(r2, r0, r1)
            return r1
    }

    private static final void liveDataObserver$lambda$11(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, androidx.paging.T r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r1.result
            r1.postValue(r2)
            return
    }

    private static final void liveSearchDataObserver$lambda$12(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1, androidx.paging.T r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isSearchingInPlaylist
            r2.toString()
            androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r1.result
            r1.postValue(r2)
            return
    }

    private static final androidx.lifecycle.MutableLiveData mTrackSuggestionsResult_delegate$lambda$1() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private final void mapSearchResultsIdsToIndex(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r4 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r4.idsToIndexSearch
            if (r0 != 0) goto Lb
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r4.idsToIndexSearch = r0
        Lb:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r4.idsToIndexSearch
            if (r0 == 0) goto L12
            r0.clear()
        L12:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
        L19:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r5.next()
            int r2 = r0 + 1
            if (r0 < 0) goto L3f
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L3d
            java.util.Map<java.lang.String, java.lang.Integer> r3 = r4.idsToIndexSearch
            if (r3 == 0) goto L3d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r3.put(r1, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L3d:
            r0 = r2
            goto L19
        L3f:
            p042bi.o.z()
            r4 = 0
            throw r4
        L44:
            return
    }

    private final void refreshPlaylistSearchDataSource() {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.getData()
            if (r0 == 0) goto L31
            java.util.List r0 = r2.getSearchResultItems()
            java.util.Objects.toString(r0)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.searchItemsResult
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L26
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1a
            goto L26
        L1a:
            if (r0 == 0) goto L25
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.M0(r0)
            r2.createSearchPagedList(r0)
        L25:
            return
        L26:
            com.apple.android.music.mediaapi.models.Song r0 = r2.getEmptyMediaEntity()
            java.util.List r0 = Bd.c.l(r0)
            r2.createSearchPagedList(r0)
        L31:
            return
    }

    private final void registerNormalPageLiveDataObserver() {
            r2 = this;
            androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r2.playlistLiveData
            if (r0 == 0) goto L18
            java.util.Set<androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>>> r1 = r2.playlistSources
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L18
            java.util.Set<androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>>> r1 = r2.playlistSources
            r1.add(r0)
            androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r2.result
            androidx.lifecycle.K<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r2.liveDataObserver
            r1.addSource(r0, r2)
        L18:
            return
    }

    private final void registerPlaylistSearchListener() {
            r3 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r3.getPlaylistSearchSession()
            java.util.Objects.toString(r0)
            androidx.lifecycle.K<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r3.searchResultObserver
            if (r0 == 0) goto Lc
            return
        Lc:
            com.apple.android.music.collection.mediaapi.fragment.j r0 = new com.apple.android.music.collection.mediaapi.fragment.j
            r1 = 1
            r0.<init>(r3, r1)
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r1 = r3.getPlaylistSearchSession()
            if (r1 == 0) goto L26
            androidx.lifecycle.H r1 = r1.searchResultsResponseObservable()
            if (r1 == 0) goto L26
            r1.toString()
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r2 = r3.searchResultsMediatorLiveData
            r2.addSource(r1, r0)
        L26:
            r3.searchResultObserver = r0
            return
    }

    private static final void registerPlaylistSearchListener$lambda$34(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r3) {
            if (r3 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3 = r3.getResults()
            if (r3 == 0) goto L13
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r3.getSong()
            if (r3 == 0) goto L13
            java.util.List r3 = r3.getData()
            goto L14
        L13:
            r3 = 0
        L14:
            if (r3 == 0) goto L19
            r3.size()
        L19:
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L32
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L25
            goto L32
        L25:
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            r2.searchItemsResult = r0
            r2.mapSearchResultsIdsToIndex(r3)
            r2.createSearchPagedList(r3)
            return
        L32:
            bi.x r3 = p042bi.x.f36258a
            java.util.ArrayList r0 = p042bi.v.O0(r3)
            r2.searchItemsResult = r0
            r2.mapSearchResultsIdsToIndex(r3)
            com.apple.android.music.mediaapi.models.Song r3 = r2.getEmptyMediaEntity()
            java.util.List r3 = Bd.c.l(r3)
            r2.createSearchPagedList(r3)
            return
    }

    private final void registerPlaylistSearchPageListener() {
            r3 = this;
            androidx.lifecycle.K<A9.a> r0 = r3.searchPageObserver
            if (r0 == 0) goto L5
            return
        L5:
            com.apple.android.music.collection.mediaapi.viewmodel.p r0 = new com.apple.android.music.collection.mediaapi.viewmodel.p
            r1 = 0
            r0.<init>(r3, r1)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r3.getPlaylistMediaApiResponse()
            if (r1 == 0) goto L1f
            androidx.lifecycle.MutableLiveData r1 = r1.getMediaApiResponseEventLiveData()
            if (r1 == 0) goto L1f
            r1.toString()
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r2 = r3.searchBottomLoadingAnimationLiveData
            r2.addSource(r1, r0)
        L1f:
            r3.searchPageObserver = r0
            return
    }

    private static final void registerPlaylistSearchPageListener$lambda$31(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2, A9.a r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.hasAdditionalPages()
            A9.b r3 = r3.f367a
            java.util.Objects.toString(r3)
            int[] r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.C3342b.f39520a
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 1
            if (r3 == r1) goto L57
            r1 = 2
            if (r3 == r1) goto L3d
            r0 = 3
            if (r3 == r0) goto L29
            r0 = 4
            if (r3 != r0) goto L23
            goto L29
        L23:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L29:
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r3 = r2.searchBottomLoadingAnimationLiveData
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 != 0) goto L6a
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r2 = r2.searchBottomLoadingAnimationLiveData
            r2.postValue(r0)
            return
        L3d:
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r3 = r2.searchBottomLoadingAnimationLiveData
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 != 0) goto L6a
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r2 = r2.searchBottomLoadingAnimationLiveData
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            r2.postValue(r3)
            return
        L57:
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r3 = r2.searchBottomLoadingAnimationLiveData
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 != 0) goto L6a
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r2 = r2.searchBottomLoadingAnimationLiveData
            r2.postValue(r0)
        L6a:
            return
    }

    private final void registerSearchPageLiveDataObserver() {
            r2 = this;
            androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r2.playlistSearchLiveData
            if (r0 == 0) goto L18
            java.util.Set<androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>>> r1 = r2.playlistSources
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L18
            java.util.Set<androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>>> r1 = r2.playlistSources
            r1.add(r0)
            androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r2.result
            androidx.lifecycle.K<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r2.liveSearchDataObserver
            r1.addSource(r0, r2)
        L18:
            return
    }

    private final void removeItemFromMainPlaylistItemsWithIndex(com.apple.android.music.mediaapi.models.MediaEntity r10, int r11) {
            r9 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r9.getData()
            java.lang.String r1 = "tracks"
            r2 = 0
            if (r0 == 0) goto L1c
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L1c
            java.util.Map r0 = r0.getIdsToIndex()
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto Lef
            java.lang.String r3 = r10.getId()
            boolean r3 = r0.containsKey(r3)
            r4 = 1
            if (r3 != r4) goto Lef
            com.apple.android.music.mediaapi.models.Playlist r3 = r9.getData()
            if (r3 == 0) goto L49
            java.util.Map r3 = r3.getRelationships()
            if (r3 == 0) goto L49
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L49
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L49
            java.util.ArrayList r3 = p042bi.n.p0(r3)
            goto L4a
        L49:
            r3 = r2
        L4a:
            r5 = 0
            if (r3 == 0) goto L52
            int r6 = r3.size()
            goto L53
        L52:
            r6 = r5
        L53:
            boolean r7 = r9.isSearchingInPlaylist
            r8 = -1
            if (r7 == 0) goto L95
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r6 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L63
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L64
        L63:
            r11 = r2
        L64:
            if (r11 == 0) goto L6a
            int r8 = r11.getPositionInPlaylist()
        L6a:
            java.lang.String r11 = r10.getId()
            java.lang.Object r11 = r0.get(r11)
            java.util.Set r11 = (java.util.Set) r11
            r10.getTitle()
            r10.getId()
            java.util.Objects.toString(r11)
            if (r11 == 0) goto L93
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            boolean r10 = r11.contains(r10)
            if (r10 != r4) goto L93
            if (r3 == 0) goto L91
            java.lang.Object r10 = r3.remove(r8)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
        L91:
            r10 = r4
            goto La3
        L93:
            r10 = r5
            goto La3
        L95:
            if (r11 == r8) goto Lef
            if (r11 < r6) goto L9a
            goto Lef
        L9a:
            if (r3 == 0) goto L91
            java.lang.Object r10 = r3.remove(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            goto L91
        La3:
            if (r3 == 0) goto Lae
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
            java.lang.Object[] r11 = r3.toArray(r11)
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r11
            goto Laf
        Lae:
            r11 = r2
        Laf:
            java.util.LinkedHashMap r0 = C9.G.h(r11, r2)
            r9.idsToIndex = r0
            com.apple.android.music.mediaapi.models.Playlist r2 = r9.getData()
            if (r2 == 0) goto Lcc
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto Lcc
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto Lcc
            r2.setIdsToIndex(r0)
        Lcc:
            com.apple.android.music.mediaapi.models.Playlist r0 = r9.getData()
            if (r0 == 0) goto Le3
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto Le3
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto Le3
            r0.setEntities(r11)
        Le3:
            if (r10 == 0) goto Lec
            boolean r10 = r9.isUserCreatedPlaylist()
            if (r10 == 0) goto Lec
            goto Led
        Lec:
            r4 = r5
        Led:
            r9.playlistUpdatedLocally = r4
        Lef:
            return
    }

    private final void removeItemFromSearchPlaylistItems(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.util.List r0 = r4.getSearchResultItems()
            if (r0 == 0) goto L46
            java.util.Map r1 = r4.getSearchIdsToIndexForSearch()
            java.lang.String r2 = r5.getId()
            r3 = 0
            if (r2 == 0) goto L24
            if (r1 == 0) goto L1c
            boolean r2 = r1.containsKey(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L1d
        L1c:
            r2 = r3
        L1d:
            if (r2 == 0) goto L24
            boolean r2 = r2.booleanValue()
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 == 0) goto L46
            java.lang.String r5 = r5.getId()
            if (r5 == 0) goto L3d
            if (r1 == 0) goto L36
            java.lang.Object r5 = r1.get(r5)
            r3 = r5
            java.lang.Integer r3 = (java.lang.Integer) r3
        L36:
            if (r3 == 0) goto L3d
            int r5 = r3.intValue()
            goto L3e
        L3d:
            r5 = -1
        L3e:
            if (r5 < 0) goto L46
            r0.remove(r5)
            r4.mapSearchResultsIdsToIndex(r0)
        L46:
            return
    }

    private final void removePageLiveDataObservers() {
            r3 = this;
            java.util.Set<androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>>> r0 = r3.playlistSources
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r3.result
            java.lang.Object r2 = r0.next()
            androidx.lifecycle.H r2 = (androidx.lifecycle.H) r2
            r1.removeSource(r2)
            r0.remove()
            goto L6
        L1b:
            return
    }

    private final java.lang.Object resolveFavoritesPlaylistId(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.y
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$y r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.y) r0
            int r1 = r0.f39584d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39584d = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$y r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$y
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f39582b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39584d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r5 = r0.f39581a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L9a
            goto L62
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto Lb0
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r2 = r6.r()
            if (r2 != 0) goto L43
            goto Lb0
        L43:
            N6.i$a r2 = new N6.i$a     // Catch: java.lang.Exception -> L9a
            r2.<init>()     // Catch: java.lang.Exception -> L9a
            N6.i$b r4 = N6.i.b.FAVORITES_PLAYLIST     // Catch: java.lang.Exception -> L9a
            r2.b(r4)     // Catch: java.lang.Exception -> L9a
            r2.f13181f = r3     // Catch: java.lang.Exception -> L9a
            N6.g r2 = r2.a()     // Catch: java.lang.Exception -> L9a
            zh.m r6 = r6.R(r2)     // Catch: java.lang.Exception -> L9a
            r0.f39581a = r5     // Catch: java.lang.Exception -> L9a
            r0.f39584d = r3     // Catch: java.lang.Exception -> L9a
            java.lang.Object r6 = com.apple.android.music.utils.P0.a(r6, r0)     // Catch: java.lang.Exception -> L9a
            if (r6 != r1) goto L62
            return r1
        L62:
            java.lang.String r1 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r6, r1)     // Catch: java.lang.Exception -> L9a
            com.apple.android.medialibrary.results.l r6 = (com.apple.android.medialibrary.results.l) r6     // Catch: java.lang.Exception -> L9a
            int r1 = r6.getItemCount()     // Catch: java.lang.Exception -> L9a
            if (r1 <= 0) goto L8b
            r1 = 0
            com.apple.android.music.model.CollectionItemView r6 = r6.getItemAtIndex(r1)     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = r6.getId()     // Catch: java.lang.Exception -> L9a
            if (r6 == 0) goto L8b
            int r1 = r6.length()     // Catch: java.lang.Exception -> L9a
            if (r1 != 0) goto L81
            goto L8b
        L81:
            r1 = 0
            r5.setUrl(r1)     // Catch: java.lang.Exception -> L9a
            r5.setId(r6)     // Catch: java.lang.Exception -> L9a
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L9a
            return r5
        L8b:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r6 = r5.errorLiveData     // Catch: java.lang.Exception -> L9a
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i     // Catch: java.lang.Exception -> L9a
            com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY     // Catch: java.lang.Exception -> L9a
            r1.<init>(r2)     // Catch: java.lang.Exception -> L9a
            r6.postValue(r1)     // Catch: java.lang.Exception -> L9a
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L9a
            return r5
        L9a:
            ei.e r6 = r0.getContext()
            Nj.C1727u0.i(r6)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r5 = r5.errorLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.i r6 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY
            r6.<init>(r0)
            r5.postValue(r6)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        Lb0:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r5 = r5.errorLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.i r6 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY
            r6.<init>(r0)
            r5.postValue(r6)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
    }

    private final void submitPlaylistResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2) {
            r0 = this;
            r0.removePageLiveDataObservers()
            r0.submitResponse(r1, r2)
            r0.registerNormalPageLiveDataObserver()
            return
    }

    private final void submitResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r4, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5) {
            r3 = this;
            p7.c r0 = new p7.c
            u3.a r1 = androidx.lifecycle.c0.a(r3)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = r3.playlistLoadLiveData
            r0.<init>(r1, r4, r5, r2)
            androidx.lifecycle.H r4 = r3.buildPlaylistPageList(r0)
            r3.playlistLiveData = r4
            r3.dataSourceFactory = r0
            return
    }

    private final void updateItemAtPositionInSearchResults(com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r3 = this;
            java.util.List r0 = r3.getSearchResultItems()
            java.util.Map r1 = r3.getSearchIdsToIndexForSearch()
            if (r4 == 0) goto L43
            if (r0 == 0) goto L43
            if (r1 == 0) goto L43
            java.lang.String r2 = r4.getId()
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L43
            boolean r3 = r3.isUserCreatedPlaylist()
            if (r3 == 0) goto L3c
            int r3 = r1.intValue()
            java.lang.Object r3 = r0.get(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            int r3 = r3.getPositionInPlaylist()
            int r4 = r4.getPositionInPlaylist()
            if (r3 != r4) goto L43
            int r3 = r1.intValue()
            r0.set(r3, r5)
            return
        L3c:
            int r3 = r1.intValue()
            r0.set(r3, r5)
        L43:
            return
    }

    private final boolean updatePlaybackItemStateForSearchResults(java.lang.String r7, int r8) {
            r6 = this;
            r0 = 0
            r1 = 1
            if (r8 == r1) goto L9
            if (r8 != 0) goto L7
            goto L9
        L7:
            r8 = r0
            goto La
        L9:
            r8 = r1
        La:
            java.util.Map r2 = r6.getSearchIdsToIndexForSearch()
            if (r2 == 0) goto L62
            boolean r3 = r2.containsKey(r7)
            if (r3 != r1) goto L62
            java.util.List r6 = r6.getSearchResultItems()
            java.lang.Object r7 = r2.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L62
            int r7 = r7.intValue()
            r2 = 0
            if (r6 == 0) goto L30
            java.lang.Object r3 = r6.get(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            goto L31
        L30:
            r3 = r2
        L31:
            if (r3 == 0) goto L46
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L46
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
            java.lang.Boolean r4 = r4.isPlaying()
            boolean r4 = r5.equals(r4)
            goto L47
        L46:
            r4 = r0
        L47:
            if (r4 != 0) goto L62
            if (r3 == 0) goto L4f
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.shallowCopy()
        L4f:
            if (r2 == 0) goto L62
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L5e
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r0.setPlaying(r8)
        L5e:
            r6.set(r7, r2)
            return r1
        L62:
            return r0
    }

    public final void actOnCollabRequest(java.lang.String r4, boolean r5) {
            r3 = this;
            java.lang.String r0 = "socialProfileId"
            kotlin.jvm.internal.l.g(r4, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r0.<init>(r4, r5)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r0}
            com.apple.android.music.mediaapi.models.Playlist r5 = r3.getData()
            r0 = 0
            if (r5 == 0) goto L1e
            java.lang.Long r5 = r5.getPersistentId()
            goto L1f
        L1e:
            r5 = r0
        L1f:
            if (r5 == 0) goto L3e
            com.apple.android.music.mediaapi.models.Playlist r5 = r3.getData()
            if (r5 == 0) goto L2a
            r5.getPersistentId()
        L2a:
            u3.a r5 = androidx.lifecycle.c0.a(r3)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$c r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$c
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$d
            r1.<init>(r3, r4, r0)
            r3 = 2
            Nj.C1699g.c(r5, r2, r0, r1, r3)
        L3e:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void addItemToEntities(com.apple.android.music.mediaapi.models.MediaEntity r10, int r11) {
            r9 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r10, r0)
            r10.getTitle()
            r10.getId()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.itemPreviewed
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.getId()
            goto L16
        L15:
            r0 = r1
        L16:
            java.lang.String r2 = r10.getId()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L22
            r9.itemPreviewed = r1
        L22:
            com.apple.android.music.mediaapi.models.Playlist r0 = r9.getData()
            if (r0 == 0) goto L40
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L40
            java.lang.String r2 = "tracks"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L40
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L40
            int r0 = r0.length
            goto L41
        L40:
            r0 = -1
        L41:
            r9.addItemToMainPlaylistItemsWithIndex(r10, r0)
            androidx.lifecycle.H r0 = r9.getSuggestedTracksResult()
            java.lang.Object r0 = r0.getValue()
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            u3.a r0 = androidx.lifecycle.c0.a(r9)
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$e r8 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$e
            r8.<init>(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$f
            r7 = 0
            r3 = r9
            r4 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r9 = 2
            Nj.C1699g.c(r0, r8, r1, r2, r9)
            return
    }

    public final void checkForCollabLink() {
            r5 = this;
            r5.getUrl()
            java.lang.Long r0 = r5.newlyClonedPid
            r1 = 0
            if (r0 == 0) goto Le
            long r3 = r0.longValue()
            goto Lf
        Le:
            r3 = r1
        Lf:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L23
            r5.newlyClonedPid = r1
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            androidx.lifecycle.H<com.apple.android.music.collection.mediaapi.viewmodel.f> r5 = r5.collabUpsellLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL
            r0.getClass()
            com.apple.android.music.utils.C4153i.B(r5, r1)
            return
        L23:
            boolean r0 = com.apple.android.music.utils.C4153i.t()
            if (r0 != 0) goto L4a
            java.lang.String r0 = r5.getUrl()
            boolean r0 = r5.isCollabJoinLink(r0)
            if (r0 == 0) goto Lc5
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.C4153i.y(r0)
            if (r0 == 0) goto Lc5
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_U13
            r0.<init>(r1)
            r5.postError(r0)
            return
        L4a:
            java.lang.String r0 = r5.getUrl()
            boolean r0 = r5.isCollabJoinLink(r0)
            if (r0 == 0) goto Laf
            boolean r0 = A.b.g()
            if (r0 == 0) goto La4
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 != 0) goto L66
            goto La4
        L66:
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L87
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L7c
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r2 = 1
            if (r0 != r2) goto L7c
            goto L87
        L7c:
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY
            r0.<init>(r1)
            r5.postError(r0)
            return
        L87:
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D$a r3 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$i r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$i
            r4.<init>(r3)
            ei.e r2 = r2.plus(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j r3 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$j
            r3.<init>(r5, r1)
            r5 = 2
            Nj.C1699g.c(r0, r2, r1, r3, r5)
            return
        La4:
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL
            r0.<init>(r1)
            r5.postError(r0)
            return
        Laf:
            java.lang.String r0 = r5.getUrl()
            boolean r0 = r5.collabApproveLink(r0)
            if (r0 == 0) goto Lc5
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            androidx.lifecycle.H<com.apple.android.music.collection.mediaapi.viewmodel.f> r5 = r5.collabUpsellLiveData
            com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.APPROVE_COLLAB_REQUEST
            r0.getClass()
            com.apple.android.music.utils.C4153i.B(r5, r1)
        Lc5:
            return
    }

    public final void checkForCollaborationPlaylistsInMediaLibrary() {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Ld
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.r()
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L11
            return
        L11:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$k r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$k
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$l r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$l
            r3 = 0
            r1.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }

    public final void clonePlWithNonCollaboratableContent() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$m r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$m
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$n r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$n
            r3 = 0
            r1.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.collection.mediaapi.viewmodel.C3348b getActionButtonState(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r6 = this;
            boolean r0 = r6.isShowOfflineContentOnly()
            r1 = 2132017733(0x7f140245, float:1.9673753E38)
            r2 = 0
            if (r0 == 0) goto L12
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r6.<init>(r7, r1, r2, r2)
            return r6
        L12:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r3 = 1
            if (r0 == 0) goto La4
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L23
            goto La4
        L23:
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L2a
            com.apple.android.music.mediaapi.models.Playlist r7 = (com.apple.android.music.mediaapi.models.Playlist) r7
            goto L2b
        L2a:
            r7 = 0
        L2b:
            if (r7 != 0) goto L3b
            com.apple.android.music.mediaapi.models.Playlist r7 = r6.getData()
            if (r7 != 0) goto L3b
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r6.<init>(r7, r1, r2, r3)
            return r6
        L3b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r7.getLibraryAttributes()
            if (r6 == 0) goto L4a
            int r0 = r6.getActionButtonState()
            r4 = 2
            if (r0 != r4) goto L4a
            r0 = r3
            goto L4b
        L4a:
            r0 = r2
        L4b:
            com.apple.android.music.download.controller.a r4 = com.apple.android.music.download.controller.a.f43025a
            r4.getClass()
            boolean r7 = com.apple.android.music.download.controller.a.o(r7)
            if (r6 == 0) goto L5e
            boolean r4 = r6.getInMyLibrary()
            if (r4 != r3) goto L5e
            r4 = r3
            goto L5f
        L5e:
            r4 = r2
        L5f:
            if (r6 == 0) goto L6a
            int r6 = r6.getActionButtonState()
            r5 = 4
            if (r6 != r5) goto L6a
            r6 = r3
            goto L6b
        L6a:
            r6 = r2
        L6b:
            if (r7 == 0) goto L78
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED
            r0 = 2132017735(0x7f140247, float:1.9673757E38)
            r6.<init>(r7, r0, r3, r3)
            goto La0
        L78:
            r7 = 2132017734(0x7f140246, float:1.9673755E38)
            if (r0 == 0) goto L85
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING
            r6.<init>(r0, r7, r3, r3)
            goto La0
        L85:
            if (r4 == 0) goto L8f
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD
            r6.<init>(r0, r7, r3, r3)
            goto La0
        L8f:
            if (r6 == 0) goto L99
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING
            r6.<init>(r7, r1, r2, r3)
            goto La0
        L99:
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r6.<init>(r7, r1, r3, r3)
        La0:
            r6.toString()
            return r6
        La4:
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.b
            com.apple.android.music.collection.mediaapi.viewmodel.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD
            r6.<init>(r7, r1, r3, r3)
            return r6
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getArtworkColorScheme() {
            r0 = this;
            m7.f r0 = r0._artworkColorScheme
            return r0
    }

    public java.lang.String getCloudId() {
            r0 = this;
            java.lang.String r0 = r0.cloudId
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.collection.mediaapi.viewmodel.f> getCollabUpsellLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.collection.mediaapi.viewmodel.f> r0 = r0.collabUpsellLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public p258m7.f getColorScheme() {
            r1 = this;
            m7.f r0 = r1._artworkColorScheme
            boolean r1 = r1.isAddMusicMode
            if (r1 != 0) goto L20
            m7.c$a r1 = p258m7.c.f65114g
            r1.getClass()
            ai.t r1 = p202ja.C5107c.f60728X
            java.lang.Object r1 = r1.getValue()
            Qj.x0 r1 = (Qj.x0) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L20
            return r0
        L20:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public /* bridge */ /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity getData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.Playlist getData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.data
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> getErrorLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r0 = r0.errorLiveData
            return r0
    }

    public final boolean getExistCollaborationPlaylists() {
            r0 = this;
            boolean r0 = r0.existCollaborationPlaylists
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getFilteredOutItemCount() {
            r0 = this;
            int r0 = r0.filteredOutItemCount
            return r0
    }

    public boolean getForceCacheReload() {
            r0 = this;
            boolean r0 = r0.forceCacheReload
            return r0
    }

    public final boolean getHasPendingInvitees() {
            r0 = this;
            boolean r0 = r0.hasPendingInvitees
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.String getHighlightedTrackId() {
            r0 = this;
            java.lang.String r0 = r0.highlightedTrackId
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f39505id
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Set<java.lang.Integer>> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r0 = r0.idsToIndex
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getInvalidateOptionMenuLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.invalidateOptionMenuLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getItemAtPos(int r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r2.getData()
            r1 = 0
            if (r0 == 0) goto L26
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            if (r2 == 0) goto L26
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L26
            java.lang.String r0 = "tracks"
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L26
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L26
            r2 = r2[r3]
            return r2
        L26:
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getItemById(java.lang.String r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r4.getData()
            r1 = 0
            if (r0 == 0) goto La5
            if (r5 == 0) goto La5
            java.util.List r0 = r4.getSearchResultItems()
            java.util.Map r2 = r4.getSearchIdsToIndexForSearch()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r2)
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L45
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L23
            goto L45
        L23:
            if (r2 == 0) goto L45
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L2c
            goto L45
        L2c:
            java.lang.Object r2 = r2.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L45
            int r3 = r2.intValue()
            if (r3 < 0) goto L45
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L46
        L45:
            r0 = r1
        L46:
            if (r0 != 0) goto L49
            goto L4c
        L49:
            r0.toString()
        L4c:
            com.apple.android.music.mediaapi.models.Playlist r2 = r4.getData()
            java.lang.String r3 = "tracks"
            if (r2 == 0) goto L67
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L67
            java.util.Map r2 = r2.getIdsToIndex()
            goto L68
        L67:
            r2 = r1
        L68:
            if (r0 != 0) goto La4
            if (r2 == 0) goto La3
            java.lang.Object r5 = r2.get(r5)
            java.util.Set r5 = (java.util.Set) r5
            if (r5 == 0) goto La3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.Object r5 = p042bi.v.c0(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto La3
            int r5 = r5.intValue()
            com.apple.android.music.mediaapi.models.Playlist r4 = r4.getData()
            if (r4 == 0) goto La3
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto La3
            java.lang.Object r4 = r4.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto La3
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto La3
            java.lang.Object r4 = p042bi.n.W(r5, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            return r4
        La3:
            return r1
        La4:
            return r0
        La5:
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.Set<java.lang.Integer> getItemIndexesById(java.lang.String r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto Le
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r1.idsToIndex
            if (r1 == 0) goto Le
            java.lang.Object r1 = r1.get(r2)
            java.util.Set r1 = (java.util.Set) r1
            return r1
        Le:
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getItemPreviewed() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getLaunchMode() {
            r0 = this;
            int r0 = r0.launchMode
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Playlist> getObservablePlaylist() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Playlist> r0 = r0.observablePlaylist
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Long getPersistentId() {
            r0 = this;
            java.lang.Long r0 = r0.persistentId
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Long> getPlClonedMutableLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Long> r0 = r0.plClonedMutableLiveData
            return r0
    }

    public final java.lang.String getPlaybackStoreId() {
            r0 = this;
            java.lang.String r0 = r0.playbackStoreId
            return r0
    }

    public final void getPlaylistData(boolean r12, boolean r13, boolean r14, boolean r15) {
            r11 = this;
            r11.getData()
            r11.canLoadContent()
            com.apple.android.music.mediaapi.models.Playlist r0 = r11.getData()
            if (r0 == 0) goto L15
            boolean r0 = r11.canLoadContent()
            if (r0 != 0) goto L15
            if (r13 != 0) goto L15
            return
        L15:
            long r7 = java.lang.System.currentTimeMillis()
            u3.a r0 = androidx.lifecycle.c0.a(r11)
            Nj.D r10 = r11.getPlaylistErrorHandler
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p
            r9 = 0
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r9)
            r11 = 2
            r12 = 0
            Nj.C1699g.c(r0, r10, r12, r1, r11)
            return
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> getPlaylistLoadLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r0.playlistLoadLiveData
            return r0
    }

    public final java.lang.String getPlaylistSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.playlistSearchTerm
            return r0
    }

    public final J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final void getPlaylistWithSearchTermData(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L20
            boolean r0 = Gj.A.Q(r2)
            if (r0 == 0) goto L9
            goto L20
        L9:
            r1.recreatedSearchSessionIfNeeded()
            r0 = 1
            r1.isSearchingInPlaylist = r0
            r1.playlistSearchTerm = r2
            r1.registerPlaylistSearchPageListener()
            r1.registerPlaylistSearchListener()
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r1 = r1.getPlaylistSearchSession()
            if (r1 == 0) goto L20
            r1.searchPlaylistItems(r2)
        L20:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.models.MediaEntity getPreviewPlaybackItem() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.itemPreviewed
            return r0
    }

    public final androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> getResult() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.result
            return r0
    }

    public final androidx.lifecycle.MediatorLiveData<java.lang.Boolean> getSearchBottomLoadingAnimationLiveData() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r0 = r0.searchBottomLoadingAnimationLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public int getSearchItemPos(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = r3.getId()
            r0 = -1
            if (r3 == 0) goto L3f
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            if (r2 == 0) goto L3f
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L3f
            java.lang.String r1 = "tracks"
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L3f
            java.util.Map r2 = r2.getIdsToIndex()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r2.get(r3)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L3f
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r2 = p042bi.v.c0(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L3f
            int r2 = r2.intValue()
            return r2
        L3f:
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSearchResultItems() {
            r1 = this;
            p7.e r0 = r1.searchDataSourceFactory
            if (r0 == 0) goto L7
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.searchItemsResult
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final androidx.lifecycle.MediatorLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> getSearchResultsMediatorLiveData() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.searchResultsMediatorLiveData
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.util.Set<java.lang.String> getSelectedItemIds() {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.selectedItemIds
            return r0
    }

    public boolean getShouldSyncPlaylistToCloud() {
            r0 = this;
            boolean r0 = r0.shouldSyncPlaylistToCloud
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestedSongsImpressionData() {
            r0 = this;
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r0.suggestionsDataImpressions
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getSuggestedTracksResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMTrackSuggestionsResult()
            return r0
    }

    public final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestionsDataImpressions() {
            r0 = this;
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r0.suggestionsDataImpressions
            return r0
    }

    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getUserPlaylistSuggestions(boolean r9, boolean r10) {
            r8 = this;
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "limit"
            java.lang.String r2 = "25"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "types"
            java.lang.String r3 = "songs"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "meta"
            java.lang.String r4 = "source"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "contexts"
            java.lang.String r5 = "playlist-suggested-songs"
            r3.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "platform"
            java.lang.String r6 = "android"
            r4.<init>(r5, r6)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r3, r4}
            java.util.LinkedHashMap r3 = p042bi.H.t(r0)
            com.apple.android.music.mediaapi.models.Playlist r0 = r8.getData()
            if (r0 == 0) goto L41
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L48
        L41:
            java.lang.String r0 = r8.getId()
            kotlin.jvm.internal.l.d(r0)
        L48:
            androidx.lifecycle.MutableLiveData r1 = r8.getMTrackSuggestionsResult()
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L5b
            if (r10 != 0) goto L5b
            if (r9 != 0) goto L5b
            androidx.lifecycle.MutableLiveData r8 = r8.getMTrackSuggestionsResult()
            return r8
        L5b:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r10 = r8.suggestionsDataImpressions
            r7 = 0
            if (r10 != 0) goto L80
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r10 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData
            com.apple.android.music.mediaapi.models.Playlist r1 = r8.getData()
            if (r1 == 0) goto L73
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L73
            java.lang.String r1 = r1.getName()
            goto L74
        L73:
            r1 = r7
        L74:
            com.apple.android.music.mediaapi.network.adapters.TargetContent r2 = new com.apple.android.music.mediaapi.network.adapters.TargetContent
            java.lang.String r4 = "playlists"
            r2.<init>(r0, r4)
            r10.<init>(r1, r2)
            r8.suggestionsDataImpressions = r10
        L80:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r10 = r8.suggestionsDataImpressions
            if (r10 == 0) goto L89
            java.lang.String r10 = r10.getRequestBodyWithImpressions()
            goto L8a
        L89:
            r10 = r7
        L8a:
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.util.regex.Pattern r0 = jk.w.f61470e
            java.lang.String r0 = "application/json"
            jk.w r0 = jk.w.a.b(r0)
            jk.B r4 = jk.C.a.b(r10, r0)
            u3.a r10 = androidx.lifecycle.c0.a(r8)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$r r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$r
            r2.<init>(r1)
            ei.e r0 = r0.plus(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$s r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$s
            r6 = 0
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r8 = 2
            Nj.C1699g.c(r10, r0, r7, r1, r8)
            androidx.lifecycle.MutableLiveData r8 = r2.getMTrackSuggestionsResult()
            return r8
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void invalidateOptionsMenu() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.invalidateOptionMenuLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
            return
    }

    public final boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode
            return r0
    }

    public boolean isAutomaticPlay() {
            r0 = this;
            boolean r0 = r0.isAutomaticPlay
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isContainerSelected() {
            r0 = this;
            boolean r0 = r0.isContainerSelected
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(long r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r4.getData()
            if (r0 == 0) goto L28
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 != 0) goto Ld
            goto L17
        Ld:
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L28
        L17:
            java.lang.Long r4 = r4.getPersistentId()
            if (r4 != 0) goto L1e
            goto L28
        L1e:
            long r0 = r4.longValue()
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 != 0) goto L28
            r4 = 1
            return r4
        L28:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isCurrentCollection(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r1.getData()
            if (r0 == 0) goto L18
            java.lang.String r0 = r1.getId()
            if (r0 == 0) goto L18
            java.lang.String r1 = r1.getId()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L18
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Boolean isDirectlyRelatedContent(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "viewKey"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.isAddMusicMode
            r1 = 0
            if (r0 == 0) goto Lb
            return r1
        Lb:
            java.util.List<java.lang.String> r2 = r2.viewsDirectlyRelatedContent
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L16
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L16:
            return r1
    }

    public final void isDownloadingCollection(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            if (r5 == 0) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            if (r0 == 0) goto L49
            boolean r0 = r0.getInMyLibrary()
            r1 = 1
            if (r0 != r1) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            if (r0 == 0) goto L49
            boolean r0 = r0.isDownloaded()
            if (r0 != 0) goto L49
            java.lang.Long r4 = r4.getPersistentId()
            if (r4 != 0) goto L22
            goto L2c
        L22:
            long r0 = r4.longValue()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L49
        L2c:
            r4 = 0
            r0 = 0
            com.apple.android.music.model.CollectionItemView r4 = r5.toCollectionItemView(r0, r4)
            boolean r1 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto L39
            r0 = r4
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
        L39:
            boolean r4 = com.apple.android.music.download.controller.a.n(r0)
            if (r4 == 0) goto L49
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r5.getLibraryAttributes()
            if (r4 == 0) goto L49
            r5 = 2
            r4.setActionButtonState(r5)
        L49:
            return
    }

    public final boolean isPersonalMixError(java.util.Set<java.lang.Integer> r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2.contains(r0)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public boolean isPlayableOnLoad() {
            r0 = this;
            boolean r0 = r0.isPlayableOnLoad
            return r0
    }

    public final boolean isPreviewPlaybackInProgress() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.itemPreviewed
            if (r1 == 0) goto L15
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L15
            java.lang.Boolean r1 = r1.isPreviewPlaying()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            return r1
        L15:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isShowOfflineContentOnly() {
            r0 = this;
            boolean r0 = r0.isShowOfflineContentOnly
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean isUserCreatedPlaylist() {
            r1 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r1.getData()
            if (r0 == 0) goto L1d
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto L11
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            goto L12
        L11:
            r1 = 0
        L12:
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto L1d
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            boolean r1 = r1.getCanRemoveItems()
            return r1
        L1d:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent() {
            r0 = this;
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r0.metricsPageRenderEvent
            return r0
    }

    public final boolean needSuggestedSongsPicker() {
            r1 = this;
            boolean r0 = r1.isUserCreatedPlaylist()
            if (r0 == 0) goto L12
            boolean r0 = r1.isAddMusicMode
            if (r0 != 0) goto L12
            boolean r1 = r1.isShowOfflineContentOnly()
            if (r1 != 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void observeUserPlaylistUpdate() {
            r3 = this;
            Ah.b r0 = r3.playlistUpdateDisposable
            if (r0 == 0) goto Lb
            boolean r0 = r0.e()
            if (r0 != 0) goto Lb
            goto L11
        Lb:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L12
        L11:
            return
        L12:
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.l r1 = p502yh.a.a()
            Xh.b r0 = r0.f37789s
            Kh.p r0 = r0.i(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$t r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$t
            r1.<init>(r3)
            Kh.j r0 = r0.f(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$u r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$u
            r1.<init>(r3)
            Fh.a$j r2 = Fh.a.f4432e
            Hh.i r0 = r0.j(r1, r2)
            Ah.a r1 = r3.getGeneralDisposable()
            r1.c(r0)
            r3.playlistUpdateDisposable = r0
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            super.onCleared()
            r1.removePageLiveDataObservers()
            r1.cancelSearchJobListeners()
            r1.syncPlaylistToCloud()
            ai.k<Ah.a> r0 = r1.generalDisposableDelegate
            boolean r0 = r0.isInitialized()
            if (r0 == 0) goto L1b
            Ah.a r0 = r1.getGeneralDisposable()
            r0.d()
        L1b:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r1.playlistLoadLiveData
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r1 == 0) goto L28
            r1.release()
        L28:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void onCollectionAddedToMediaLibrary() {
            r1 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r1.getData()
            if (r0 == 0) goto L9
            r0.getTitle()
        L9:
            com.apple.android.music.mediaapi.models.Playlist r0 = r1.getData()
            if (r0 == 0) goto L12
            r0.getId()
        L12:
            com.apple.android.music.mediaapi.models.Playlist r0 = r1.getData()
            r1.updateLibraryAttributesForItem(r0)
            return
    }

    public final void onPageDataSourceInitiated() {
            r2 = this;
            java.lang.String r0 = r2.getCurrentPlaybackId()
            r2.playbackStoreId = r0
            int r1 = r2.getCurrentPlaybackState()
            r2.updatePlaybackItemState(r0, r1)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Object onTrackAddedToLibrary(com.apple.android.music.mediaapi.models.MediaEntity r6, int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r5 = this;
            boolean r0 = r8 instanceof com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.v
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$v r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.v) r0
            int r1 = r0.f39578f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39578f = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$v r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$v
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f39576d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39578f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r7 = r0.f39575c
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r0.f39574b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r5 = r0.f39573a
            p020ai.r.b(r8)
            goto L5c
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r8)
            r8 = 0
            if (r6 == 0) goto L41
            r2 = 0
            com.apple.android.music.model.CollectionItemView r2 = r6.toCollectionItemView(r8, r2)
            goto L42
        L41:
            r2 = r8
        L42:
            boolean r4 = r2 instanceof com.apple.android.music.model.BaseContentItem
            if (r4 == 0) goto L49
            r8 = r2
            com.apple.android.music.model.BaseContentItem r8 = (com.apple.android.music.model.BaseContentItem) r8
        L49:
            zh.m r8 = F9.o.n(r8)
            r0.f39573a = r5
            r0.f39574b = r6
            r0.f39575c = r7
            r0.f39578f = r3
            java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r0)
            if (r8 != r1) goto L5c
            return r1
        L5c:
            java.lang.Long r8 = (java.lang.Long) r8
            if (r8 == 0) goto L72
            if (r6 == 0) goto L6f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r6.getLibraryAttributes()
            if (r0 == 0) goto L6f
            long r1 = r8.longValue()
            r0.setPersistentId(r1)
        L6f:
            r5.updateItemAtPosition(r6, r7)
        L72:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void postError(com.apple.android.music.collection.mediaapi.viewmodel.i r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.collection.mediaapi.viewmodel.i> r1 = r1.errorLiveData
            r1.postValue(r2)
            return
    }

    public final synchronized void recreatedSearchSessionIfNeeded() {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r4.searchSession     // Catch: java.lang.Throwable -> L22
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r4.searchSession     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L5b
            com.apple.android.music.mediaapi.models.Playlist r0 = r4.getData()     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L5b
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r4.playlistLoadLiveData     // Catch: java.lang.Throwable -> L22
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r1 = r4.searchSession     // Catch: java.lang.Throwable -> L22
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl     // Catch: java.lang.Throwable -> L22
            r3 = 0
            if (r2 == 0) goto L24
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl) r1     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r0 = move-exception
            goto L5d
        L24:
            r1 = r3
        L25:
            if (r1 == 0) goto L2b
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = r1.getMediaApiResponse()     // Catch: java.lang.Throwable -> L22
        L2b:
            if (r0 == 0) goto L5b
            if (r3 == r0) goto L5b
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r1 = r4.searchSession     // Catch: java.lang.Throwable -> L22
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = r4.playlistLoadLiveData     // Catch: java.lang.Throwable -> L22
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L22
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L22
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L22
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L22
            r4.cancelSearchJobListeners()     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()     // Catch: java.lang.Throwable -> L22
            u3.a r2 = androidx.lifecycle.c0.a(r4)     // Catch: java.lang.Throwable -> L22
            boolean r3 = r4.isShowOfflineContentOnly()     // Catch: java.lang.Throwable -> L22
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r1.createMediaApiPlaylistSearchSession(r2, r0, r3)     // Catch: java.lang.Throwable -> L22
            r4.searchSession = r0     // Catch: java.lang.Throwable -> L22
        L5b:
            monitor-exit(r4)
            return
        L5d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L22
            throw r0
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshData() {
            r5 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r5.getData()
            if (r0 == 0) goto L70
            java.util.List r0 = r5.getSearchResultItems()
            java.util.Objects.toString(r0)
            if (r0 != 0) goto L67
            boolean r0 = r5.isSearchingInPlaylist
            if (r0 == 0) goto L14
            goto L67
        L14:
            r5.removePageLiveDataObservers()
            r5.registerNormalPageLiveDataObserver()
            p7.c r5 = r5.dataSourceFactory
            if (r5 == 0) goto L70
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r5.f68134c
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r1 == 0) goto L70
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getData()
            if (r2 == 0) goto L52
            r3 = 0
            java.lang.Object r2 = p042bi.n.W(r3, r2)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto L52
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L52
            java.lang.String r3 = "tracks"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L52
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L52
            java.util.ArrayList r2 = p042bi.n.p0(r2)
            goto L53
        L52:
            r2 = 0
        L53:
            p7.b r3 = new p7.b
            u3.a r4 = r5.f68132a
            r3.<init>(r4, r2, r1)
            androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r5.f68135d
            if (r2 == 0) goto L61
            r2.c()
        L61:
            r5.f68135d = r3
            r0.postValue(r1)
            return
        L67:
            r5.removePageLiveDataObservers()
            r5.registerSearchPageLiveDataObserver()
            r5.refreshPlaylistSearchDataSource()
        L70:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void refreshState() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.util.Set<java.lang.String>> r0 = r1.selectedItemSateLiveData
            java.util.Set r1 = r1.getSelectedItemIds()
            r0.postValue(r1)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void reloadData(boolean r9) {
            r8 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r8.getData()
            if (r0 == 0) goto L2b
            r0 = 1
            r8.setForceCacheReload(r0)
            java.util.List r0 = r8.getSearchResultItems()
            if (r0 != 0) goto L14
            boolean r0 = r8.isSearchingInPlaylist
            if (r0 == 0) goto L16
        L14:
            r1 = r8
            goto L27
        L16:
            r8.removePageLiveDataObservers()
            r8.registerNormalPageLiveDataObserver()
            r3 = 0
            r5 = 1
            r2 = 0
            r6 = 3
            r7 = 0
            r1 = r8
            r4 = r9
            getPlaylistData$default(r1, r2, r3, r4, r5, r6, r7)
            goto L2c
        L27:
            r1.refreshPlaylistSearchDataSource()
            goto L2c
        L2b:
            r1 = r8
        L2c:
            boolean r8 = r1.isAddMusicMode
            if (r8 != 0) goto L45
            u3.a r8 = androidx.lifecycle.c0.a(r1)
            Nj.D$a r9 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$w r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$w
            r0.<init>(r9)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$x r9 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$x
            r2 = 0
            r9.<init>(r1, r2)
            r1 = 2
            Nj.C1699g.c(r8, r0, r2, r9, r1)
        L45:
            return
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
            r1 = this;
            boolean r0 = r1.isUserCreatedPlaylist()
            r1.reloadData(r0)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void removeItemFromEntities(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, boolean r6) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.getTitle()
            r4.getId()
            if (r6 == 0) goto L46
            r6 = 1
            r3.setShouldSyncPlaylistToCloud(r6)
            ja.Y r6 = p202ja.Y.f60604a
            r6.getClass()
            ja.E0 r6 = p202ja.Y.j()
            com.apple.android.medialibrary.library.MediaLibrary$b r0 = p202ja.Y.f60591C
            int r1 = r0.ordinal()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r2 = p202ja.Y.f60590B
            java.lang.Object r6 = r6.d(r2, r1)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.apple.android.medialibrary.library.MediaLibrary$b[] r1 = com.apple.android.medialibrary.library.MediaLibrary.b.values()
            if (r6 < 0) goto L3b
            int r2 = r1.length
            if (r6 >= r2) goto L3b
            r0 = r1[r6]
        L3b:
            com.apple.android.medialibrary.library.MediaLibrary$b r6 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly
            if (r0 == r6) goto L4c
            r3.removeItemFromMainPlaylistItemsWithIndex(r4, r5)
            r3.removeItemFromSearchPlaylistItems(r4)
            goto L4c
        L46:
            r3.removeItemFromMainPlaylistItemsWithIndex(r4, r5)
            r3.removeItemFromSearchPlaylistItems(r4)
        L4c:
            r3.refreshData()
            return
    }

    public final void resetPlaylistSearchMode() {
            r1 = this;
            r0 = 0
            r1.searchItemsResult = r0
            r1.idsToIndexSearch = r0
            r1.playlistSearchTerm = r0
            r0 = 0
            r1.isSearchingInPlaylist = r0
            r1.cancelSearchJobListeners()
            return
    }

    public final void runPlaylistDownloadsAudit() {
            r4 = this;
            com.apple.android.music.mediaapi.models.Playlist r4 = r4.getData()
            r0 = 0
            if (r4 == 0) goto L13
            java.lang.Long r4 = r4.getPersistentId()
            if (r4 == 0) goto L13
            long r2 = r4.longValue()
            goto L14
        L13:
            r2 = r0
        L14:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L24
            com.apple.android.music.utils.s$b r4 = com.apple.android.music.utils.C4172s.f51405c
            com.apple.android.music.utils.s r4 = r4.a()
            com.apple.android.music.utils.s$a r0 = com.apple.android.music.utils.C4172s.a.PLAYLIST
            r1 = 0
            r4.f(r0, r2, r1)
        L24:
            return
    }

    public final void saveSuggestedItemsImpressions() {
            r7 = this;
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r0 = r7.suggestionsDataImpressions
            if (r0 == 0) goto L6f
            boolean r0 = r0.isSuggestionsDataEmpty()
            r1 = 1
            if (r0 != r1) goto Lc
            goto L6f
        Lc:
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "types"
            java.lang.String r2 = "songs"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "action"
            java.lang.String r3 = "save"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "contexts"
            java.lang.String r4 = "playlist-suggested-songs"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "platform"
            java.lang.String r5 = "android"
            r3.<init>(r4, r5)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r3}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r1 = r7.suggestionsDataImpressions
            r2 = 0
            if (r1 == 0) goto L42
            java.lang.String r1 = r1.getRequestBodyWithImpressions()
            goto L43
        L42:
            r1 = r2
        L43:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.util.regex.Pattern r3 = jk.w.f61470e
            java.lang.String r3 = "application/json"
            jk.w r3 = jk.w.a.b(r3)
            jk.B r1 = jk.C.a.b(r1, r3)
            u3.a r3 = androidx.lifecycle.c0.a(r7)
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            Nj.D$a r5 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$z r6 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$z
            r6.<init>(r5)
            ei.e r4 = r4.plus(r6)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$A r5 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$A
            r5.<init>(r7, r0, r1, r2)
            r7 = 2
            Nj.C1699g.c(r3, r4, r2, r5, r7)
        L6f:
            return
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
            return r0
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public void setAutomaticPlay(boolean r1) {
            r0 = this;
            r0.isAutomaticPlay = r1
            return
    }

    public void setCloudId(java.lang.String r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setContainerSelected(boolean r1) {
            r0 = this;
            r0.isContainerSelected = r1
            return
    }

    public void setData(com.apple.android.music.mediaapi.models.Playlist r1) {
            r0 = this;
            r0.data = r1
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.models.Playlist> r0 = r0.rawPlaylistLiveData
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setFilteredOutItemCount(int r1) {
            r0 = this;
            r0.filteredOutItemCount = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setForceCacheReload(boolean r1) {
            r0 = this;
            r0.forceCacheReload = r1
            return
    }

    public final void setHasPendingInvitees(boolean r1) {
            r0 = this;
            r0.hasPendingInvitees = r1
            return
    }

    public void setHighlightedTrackId(java.lang.String r1) {
            r0 = this;
            r0.highlightedTrackId = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f39505id = r1
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }

    public final void setItemPreviewed(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setLaunchMode(int r1) {
            r0 = this;
            r0.launchMode = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setOfflineBannerVisible(boolean r1) {
            r0 = this;
            return
    }

    public void setPersistentId(java.lang.Long r1) {
            r0 = this;
            r0.persistentId = r1
            return
    }

    public void setPlayableOnLoad(boolean r1) {
            r0 = this;
            r0.isPlayableOnLoad = r1
            return
    }

    public final void setPlaybackStoreId(java.lang.String r1) {
            r0 = this;
            r0.playbackStoreId = r1
            return
    }

    public final void setPlaylistSearchTerm(java.lang.String r1) {
            r0 = this;
            r0.playlistSearchTerm = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShouldSyncPlaylistToCloud(boolean r1) {
            r0 = this;
            r0.shouldSyncPlaylistToCloud = r1
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void setShowOfflineContentOnly(boolean r1) {
            r0 = this;
            r0.isShowOfflineContentOnly = r1
            return
    }

    public final void setSuggestionsDataImpressions(com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r1) {
            r0 = this;
            r0.suggestionsDataImpressions = r1
            return
    }

    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }

    public final void syncPlaylistToCloud() {
            r4 = this;
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 != 0) goto L7
            goto L12
        L7:
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L12
            goto L18
        L12:
            boolean r0 = r4.getShouldSyncPlaylistToCloud()
            if (r0 != 0) goto L19
        L18:
            return
        L19:
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$C r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$C
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$D r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$D
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateCollectionPageExtraSection() {
            r1 = this;
            androidx.lifecycle.MutableLiveData r0 = r1.getMTrackSuggestionsResult()
            androidx.lifecycle.MutableLiveData r1 = r1.getMTrackSuggestionsResult()
            java.lang.Object r1 = r1.getValue()
            r0.postValue(r1)
            return
    }

    public final void updateColorScheme(p258m7.f r2) {
            r1 = this;
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.f65116a
            java.lang.Integer.toHexString(r0)
            r1._artworkColorScheme = r2
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemAtPosition(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            r3 = this;
            if (r4 == 0) goto L5
            r4.getId()
        L5:
            if (r4 == 0) goto La
            r4.getTitle()
        La:
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.getData()
            if (r0 != 0) goto L11
            goto L71
        L11:
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r0 = r3.idsToIndex
            if (r0 == 0) goto L71
            r1 = 0
            if (r4 == 0) goto L1d
            java.lang.String r2 = r4.getId()
            goto L1e
        L1d:
            r2 = r1
        L1e:
            boolean r0 = r0.containsKey(r2)
            r2 = 1
            if (r0 != r2) goto L71
            r0 = -1
            if (r5 == r0) goto L71
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.getData()
            java.lang.String r2 = "tracks"
            if (r0 == 0) goto L46
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L46
            int r0 = r0.length
            goto L47
        L46:
            r0 = 0
        L47:
            if (r5 <= r0) goto L4a
            goto L71
        L4a:
            if (r4 == 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.shallowCopy()
        L50:
            if (r1 == 0) goto L71
            com.apple.android.music.mediaapi.models.Playlist r0 = r3.getData()
            if (r0 == 0) goto L6e
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L6e
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L6e
            r0[r5] = r1
        L6e:
            r3.updateItemAtPositionInSearchResults(r4, r1)
        L71:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public boolean updateItemInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            if (r3 == 0) goto L7
            java.lang.String r3 = r3.getId()
            goto L8
        L7:
            r3 = 0
        L8:
            java.util.Set r3 = r2.getItemIndexesById(r3)
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L3a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L18
            goto L3a
        L18:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.getItemAtPos(r0)
            if (r1 == 0) goto L1e
            r2.updateItemAtPosition(r1, r0)
            goto L1e
        L38:
            r2 = 1
            return r2
        L3a:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemInViewModelWhenRemovedFromLibrary(com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r1 = this;
            if (r2 == 0) goto L5
            r2.getTitle()
        L5:
            if (r2 == 0) goto La
            r2.getId()
        La:
            boolean r0 = r1.isUserCreatedPlaylist()
            if (r0 == 0) goto L1c
            r0 = -1
            if (r3 == r0) goto L1c
            if (r2 == 0) goto L1c
            r1.removeItemFromMainPlaylistItemsWithIndex(r2, r3)
            r1.removeItemFromSearchPlaylistItems(r2)
            goto L1f
        L1c:
            r1.updateItemAtPosition(r2, r3)
        L1f:
            r1.refreshData()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updateItemWithDownloadStateInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            r0.updateItemAtPosition(r1, r2)
            return
    }

    public final boolean updatePlaybackItemState(java.lang.String r8, int r9) {
            r7 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r7.getData()
            r1 = 0
            if (r0 == 0) goto Ld9
            boolean r0 = r7.updatePlaybackItemStateForSearchResults(r8, r9)
            java.lang.String r2 = "tracks"
            r3 = 1
            r4 = 0
            if (r8 == 0) goto L61
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r5 = r7.idsToIndex
            if (r5 == 0) goto L61
            boolean r5 = r5.containsKey(r8)
            if (r5 != r3) goto L61
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r5 = r7.idsToIndex
            if (r5 == 0) goto L26
            java.lang.Object r8 = r5.get(r8)
            java.util.Set r8 = (java.util.Set) r8
            goto L27
        L26:
            r8 = r4
        L27:
            r5 = r8
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L62
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L33
            goto L62
        L33:
            com.apple.android.music.mediaapi.models.Playlist r5 = r7.getData()
            if (r5 == 0) goto L62
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto L62
            java.lang.Object r5 = r5.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L62
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L62
            r4 = r8
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.Object r4 = p042bi.v.a0(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r4 = p042bi.n.W(r4, r5)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            goto L62
        L61:
            r8 = r4
        L62:
            if (r4 == 0) goto Ld8
            if (r8 == 0) goto Ld8
            if (r9 == r3) goto L6d
            if (r9 != 0) goto L6b
            goto L6d
        L6b:
            r9 = r1
            goto L6e
        L6d:
            r9 = r3
        L6e:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r4.getAttributes()
            if (r5 == 0) goto L80
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            java.lang.Boolean r5 = r5.isPlaying()
            boolean r1 = r1.equals(r5)
        L80:
            if (r1 != 0) goto Ld8
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            if (r0 == 0) goto L8f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            r0.setPlaying(r1)
        L8f:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.shallowCopy()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L99:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Ld7
            java.lang.Object r1 = r8.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            if (r5 == 0) goto Lb6
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r9)
            r5.setPlaying(r6)
        Lb6:
            com.apple.android.music.mediaapi.models.Playlist r5 = r7.getData()
            if (r5 == 0) goto Ld2
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto Ld2
            java.lang.Object r5 = r5.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto Ld2
            r5[r1] = r0
        Ld2:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.shallowCopy()
            goto L99
        Ld7:
            return r3
        Ld8:
            return r0
        Ld9:
            return r1
    }

    public final void updatePlaylistIfNeeded() {
            r5 = this;
            com.apple.android.music.mediaapi.models.Playlist r0 = r5.getData()
            if (r0 == 0) goto L36
            com.apple.android.music.mediaapi.models.Playlist r0 = r5.getData()
            if (r0 == 0) goto L36
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L36
            boolean r0 = r0.isSubscribed()
            r1 = 1
            if (r0 != r1) goto L36
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$E r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$E
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r2 = r2.plus(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F r3 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$F
            r4 = 0
            r3.<init>(r5, r1, r4)
            r5 = 2
            Nj.C1699g.c(r0, r2, r4, r3, r5)
        L36:
            return
    }

    public void updatePreviewPlayProgress(float r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.itemPreviewed
            if (r0 == 0) goto L5b
            if (r0 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L18
            r1 = 100
            float r1 = (float) r1
            float r1 = r3 / r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setPreviewProgress(r1)
        L18:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto L3f
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.itemPreviewed
            if (r3 == 0) goto L2d
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.setPreviewPlaying(r0)
        L2d:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.itemPreviewed
            if (r3 == 0) goto L3f
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L3f
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r3.setPreviewProgress(r0)
        L3f:
            boolean r3 = r2.isAddMusicMode
            if (r3 == 0) goto L4c
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.itemPreviewed
            r2.updateItemInViewModel(r3)
            r2.refreshData()
            return
        L4c:
            androidx.lifecycle.MutableLiveData r3 = r2.getMTrackSuggestionsResult()
            androidx.lifecycle.MutableLiveData r2 = r2.getMTrackSuggestionsResult()
            java.lang.Object r2 = r2.getValue()
            r3.postValue(r2)
        L5b:
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.viewmodel.g
    public void updatePreviewPlaybackItem(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.itemPreviewed = r1
            return
    }

    public final void withArguments(android.os.Bundle r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto La
            java.lang.String r1 = "adamId"
            java.lang.String r1 = r6.getString(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            r5.setId(r1)
            r1 = 0
            if (r6 == 0) goto L1d
            java.lang.String r3 = "medialibrary_pid"
            long r3 = r6.getLong(r3, r1)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L1e
        L1d:
            r3 = r0
        L1e:
            r5.setPersistentId(r3)
            if (r6 == 0) goto L2a
            java.lang.String r3 = "url"
            java.lang.String r3 = r6.getString(r3)
            goto L2b
        L2a:
            r3 = r0
        L2b:
            r5.setUrl(r3)
            if (r6 == 0) goto L36
            java.lang.String r0 = "cloudUId"
            java.lang.String r0 = r6.getString(r0)
        L36:
            r5.setCloudId(r0)
            r0 = 0
            if (r6 == 0) goto L43
            java.lang.String r3 = "launchMode"
            int r3 = r6.getInt(r3)
            goto L44
        L43:
            r3 = r0
        L44:
            r5.setLaunchMode(r3)
            if (r6 == 0) goto L50
            java.lang.String r3 = "repo_cache_reload"
            boolean r3 = r6.getBoolean(r3)
            goto L51
        L50:
            r3 = r0
        L51:
            r5.setForceCacheReload(r3)
            if (r6 == 0) goto L5d
            java.lang.String r3 = "intent_key_library_downloaded_music"
            boolean r3 = r6.getBoolean(r3)
            goto L5e
        L5d:
            r3 = r0
        L5e:
            r5.setShowOfflineContentOnly(r3)
            r3 = 1
            if (r6 == 0) goto L6a
            java.lang.String r4 = "query_collaboration_data"
            boolean r3 = r6.getBoolean(r4, r3)
        L6a:
            r5.queryCollaborationData = r3
            java.lang.Long r3 = r5.getPersistentId()
            if (r3 != 0) goto L73
            goto L8a
        L73:
            long r3 = r3.longValue()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L8a
            java.lang.String r1 = r5.getUrl()
            java.lang.String r2 = r5.getId()
            java.lang.String r1 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.d(r1, r2)
            r5.setId(r1)
        L8a:
            if (r6 == 0) goto L92
            java.lang.String r1 = "intent_key_is_editing_collaboration_playlist"
            boolean r0 = r6.getBoolean(r1, r0)
        L92:
            r5.isEditingCollaborativePlaylist = r0
            r5.getPersistentId()
            r5.getUrl()
            r5.getId()
            r5.getCloudId()
            return
    }
}
